#!/bin/bash
# =============================================================
# Script : regenerate-jooq.sh
# Uso    : ejecutar desde la raíz del proyecto SteVe tras aplicar
#          el script SQL V1__add_matricula_to_ocpp_tag.sql
#
# JOOQ genera automáticamente las clases Java a partir del esquema
# de la base de datos. Al añadir la columna 'matricula' a ocpp_tag,
# hay que regenerar para que el campo OCPP_TAG.MATRICULA esté
# disponible en los queries JOOQ.
# =============================================================

echo "==> Regenerando clases JOOQ desde el esquema de MariaDB..."

# Asegúrate de que la BD tiene ya el cambio aplicado antes de ejecutar esto
mvn generate-sources -Pjooq

echo ""
echo "==> Hecho. Comprueba que se ha generado:"
echo "    src/main/generated/jooq/tables/OcppTag.java"
echo "    y que contiene el campo MATRICULA"
echo ""
echo "==> A continuación compila el proyecto completo:"
echo "    mvn package -DskipTests"
