# Mejora SteVe — Asociar matrícula a usuario (idTag)
## TFG UNIR: Implementación de una red de cargadores para vehículos eléctricos
## Proyecto: EJGV Parque Móvil · Servidor OCPP

Esta mejora añade el campo `matricula` a los usuarios OCPP de SteVe,
permitiendo vincular cada tarjeta RFID (idTag) con la matrícula del
vehículo eléctrico asignado a ese conductor.

---

## Ficheros incluidos en este parche

```
steve-matricula/
├── sql/
│   └── V1__add_matricula_to_ocpp_tag.sql     ← Migración de BD
├── java/
│   ├── model/
│   │   ├── OcppTag.java                       ← DTO actualizado
│   │   └── OcppTagForm.java                   ← Form bean actualizado
│   ├── repository/
│   │   └── OcppTagRepositoryImpl_changes.java ← Guía de cambios en el repo
│   └── web/
│       └── ocppTags_matricula_changes.html    ← Fragmentos HTML (Thymeleaf)
└── regenerate-jooq.sh                         ← Script para regenerar JOOQ
```

---

## Pasos de aplicación (en orden)

### Paso 1 — Aplicar la migración SQL

```bash
mysql -u steve -p stevedb < sql/V1__add_matricula_to_ocpp_tag.sql
```

Verifica el resultado:
```sql
DESCRIBE ocpp_tag;
-- Debe aparecer la columna 'matricula' VARCHAR(10) DEFAULT NULL
```

---

### Paso 2 — Actualizar el DTO (OcppTag.java)

Fichero destino:
`src/main/java/de/rwth/idsg/steve/repository/dto/OcppTag.java`

Añade en la clase `Overview` (dentro del `@Builder`):
```java
private final String matricula;   // Matrícula del vehículo asignado
```

---

### Paso 3 — Actualizar el Form Bean (OcppTagForm.java)

Fichero destino:
`src/main/java/de/rwth/idsg/steve/web/dto/OcppTagForm.java`

Añade el campo con su validación:
```java
@Length(max = 10, message = "La matrícula no puede superar 10 caracteres")
@Pattern(
    regexp = "^$|^[A-Z0-9]{4,10}$",
    message = "Introduce la matrícula sin espacios ni guiones (ej: 1234ABC)"
)
private String matricula;
```
(con su getter y setter, o usa Lombok `@Getter @Setter` a nivel de clase)

---

### Paso 4 — Regenerar las clases JOOQ

```bash
bash regenerate-jooq.sh
```

Esto regenera `src/main/generated/jooq/tables/OcppTag.java` con el
nuevo campo `MATRICULA` disponible para los queries.

---

### Paso 5 — Actualizar el repositorio

Fichero destino:
`src/main/java/de/rwth/idsg/steve/repository/impl/OcppTagRepositoryImpl.java`

Aplica los **4 fragmentos** descritos en `OcppTagRepositoryImpl_changes.java`:

- **Fragmento 1** → añadir `OCPP_TAG.MATRICULA` al SELECT de `getOverview()`
  y `.matricula(r.value8())` en el mapper (ajusta el índice según posición).
- **Fragmento 2** → añadir `.set(OCPP_TAG.MATRICULA, form.getMatricula())`
  en `addOcppTag()`.
- **Fragmento 3** → añadir `.set(OCPP_TAG.MATRICULA, form.getMatricula())`
  en `updateOcppTag()`.
- **Fragmento 4** → añadir el método `findByMatricula(String matricula)`
  para búsquedas por matrícula.

---

### Paso 6 — Actualizar la plantilla HTML

Fichero destino:
`src/main/resources/templates/data-man/ocppTags.html`

Aplica los **4 fragmentos** descritos en `ocppTags_matricula_changes.html`:

- **Parte 1** → columna "Matrícula" en la tabla de listado.
- **Parte 2** → campo de texto en el formulario de alta.
- **Parte 3** → campo de texto en el formulario de edición.
- **Parte 4** → fila de detalle en la página de usuario.

---

### Paso 7 — Compilar y reiniciar SteVe

```bash
mvn package -DskipTests
sudo systemctl restart steve
```

---

## Resultado esperado

Tras aplicar el parche, en la interfaz web de SteVe (Data Management → Users):

- La tabla de usuarios mostrará una columna **Matrícula**.
- Los formularios de alta y edición incluirán un campo **Matrícula del vehículo**.
- El campo acepta hasta 10 caracteres alfanuméricos en mayúsculas, sin guiones.
- La matrícula es opcional: si no se rellena, el idTag sigue funcionando con normalidad.
- Es posible buscar a qué usuario pertenece un vehículo mediante
  `findByMatricula("1234ABC")` desde cualquier servicio del backend.

---

## Ejemplo de uso tras la implantación

| idTag | Matrícula | Nota |
|---|---|---|
| 04A3F2BC | 1234ABC | Conductor: Jon Lopetegi — Renault Zoe |
| 04B7C1DA | 5678DEF | Conductor: Amaia Etxeberria — Nissan Leaf |
| 04C9E3FA | — | Tarjeta de administración — sin vehículo asignado |
