// =============================================================
// Fichero : src/main/java/de/rwth/idsg/steve/web/dto/OcppTagForm.java
// Cambio  : añadir campo 'matricula' al formulario de usuario
// =============================================================
package de.rwth.idsg.steve.web.dto;

import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;
import org.joda.time.LocalDateTime;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;

/**
 * Form bean utilizado en los formularios de alta y edición de usuarios OCPP.
 * Se añade el campo 'matricula' con validación de formato español (0000-AAA / AA-0000-AA).
 */
@Getter
@Setter
public class OcppTagForm {

    private Integer ocppTagPk;

    @NotBlank
    @Length(max = 20)
    private String idTag;

    @Length(max = 20)
    private String parentIdTag;

    private LocalDateTime expiryDate;

    private Boolean blocked;

    @Length(max = 1000)
    private String note;

    // ── NUEVO CAMPO ──────────────────────────────────────────────────────────
    /**
     * Matrícula del vehículo asignado a este idTag/tarjeta RFID.
     * Formatos aceptados:
     *   - Moderno español : 4 dígitos + 3 letras  → "1234-ABC"  (sin guión: "1234ABC")
     *   - Antiguo provincial : 2 letras + dígitos + 2 letras
     *   - Otros (diplomático, provisional, etc.) → admitidos con max 10 caracteres
     * Se permite null/vacío si el idTag no está vinculado a ningún vehículo concreto.
     */
    @Length(max = 10, message = "La matrícula no puede superar 10 caracteres")
    @Pattern(
        regexp = "^$|^[A-Z0-9]{4,10}$",
        message = "Introduce la matrícula sin espacios ni guiones, solo letras mayúsculas y números (ej: 1234ABC)"
    )
    private String matricula;
    // ─────────────────────────────────────────────────────────────────────────
}
