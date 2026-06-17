// =============================================================
// Fichero : src/main/java/de/rwth/idsg/steve/repository/dto/OcppTag.java
// Cambio  : añadir campo 'matricula' al DTO de usuario
// =============================================================
package de.rwth.idsg.steve.repository.dto;

import lombok.Builder;
import lombok.Getter;
import org.joda.time.DateTime;

/**
 * DTO que representa un usuario OCPP (idTag).
 * Se añade el campo 'matricula' para asociar una matrícula de vehículo.
 */
public class OcppTag {

    @Getter
    @Builder
    public static class Overview {
        private final int ocppTagPk;
        private final String idTag;
        private final String parentIdTag;
        private final DateTime expiryDate;
        private final Boolean inTransaction;
        private final Boolean blocked;
        // ── NUEVO CAMPO ──────────────────────────────────────────
        private final String matricula;   // Matrícula del vehículo asignado
        // ─────────────────────────────────────────────────────────
        private final String note;
    }

    @Getter
    @Builder
    public static class Details {
        private final Overview overview;
        private final int transactionCount;
    }
}
