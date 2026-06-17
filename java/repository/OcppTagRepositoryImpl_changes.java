// =============================================================
// Fichero : src/main/java/de/rwth/idsg/steve/repository/impl/OcppTagRepositoryImpl.java
// Cambio  : incluir 'matricula' en SELECT, INSERT y UPDATE
//
// INSTRUCCIONES DE APLICACIÓN:
//   Busca en el fichero original los métodos getOverview(), addOcppTag()
//   y updateOcppTag() y aplica los fragmentos marcados con ── NUEVO ──
// =============================================================
package de.rwth.idsg.steve.repository.impl;

// ─── Fragmento 1: getOverview() ────────────────────────────────────────────
//
// En el SELECT de getOverview(), añade OCPP_TAG.MATRICULA al .select(...)
// y mapéalo en el .map(r -> OcppTag.Overview.builder()...) :
//
//   Antes:
//     .select(
//         OCPP_TAG.OCPP_TAG_PK,
//         OCPP_TAG.ID_TAG,
//         OCPP_TAG.PARENT_ID_TAG,
//         OCPP_TAG.EXPIRY_DATE,
//         OCPP_TAG.IN_TRANSACTION,
//         OCPP_TAG.BLOCKED,
//         OCPP_TAG.NOTE
//     )
//
//   Después:
//     .select(
//         OCPP_TAG.OCPP_TAG_PK,
//         OCPP_TAG.ID_TAG,
//         OCPP_TAG.PARENT_ID_TAG,
//         OCPP_TAG.EXPIRY_DATE,
//         OCPP_TAG.IN_TRANSACTION,
//         OCPP_TAG.BLOCKED,
//         OCPP_TAG.NOTE,
//         OCPP_TAG.MATRICULA          // ── NUEVO ──
//     )
//
//   Y en el .map():
//     .matricula(r.value8())          // ── NUEVO ──  (ajusta el índice value*)


// ─── Fragmento 2: addOcppTag() ─────────────────────────────────────────────
//
//   Antes:
//     ctx.insertInto(OCPP_TAG)
//        .set(OCPP_TAG.ID_TAG,         form.getIdTag())
//        .set(OCPP_TAG.PARENT_ID_TAG,  form.getParentIdTag())
//        .set(OCPP_TAG.EXPIRY_DATE,    toTimestamp(form.getExpiryDate()))
//        .set(OCPP_TAG.NOTE,           form.getNote())
//        .execute();
//
//   Después:
//     ctx.insertInto(OCPP_TAG)
//        .set(OCPP_TAG.ID_TAG,         form.getIdTag())
//        .set(OCPP_TAG.PARENT_ID_TAG,  form.getParentIdTag())
//        .set(OCPP_TAG.EXPIRY_DATE,    toTimestamp(form.getExpiryDate()))
//        .set(OCPP_TAG.NOTE,           form.getNote())
//        .set(OCPP_TAG.MATRICULA,      form.getMatricula())   // ── NUEVO ──
//        .execute();


// ─── Fragmento 3: updateOcppTag() ──────────────────────────────────────────
//
//   Antes:
//     ctx.update(OCPP_TAG)
//        .set(OCPP_TAG.PARENT_ID_TAG,  form.getParentIdTag())
//        .set(OCPP_TAG.EXPIRY_DATE,    toTimestamp(form.getExpiryDate()))
//        .set(OCPP_TAG.NOTE,           form.getNote())
//        .set(OCPP_TAG.BLOCKED,        form.getBlocked())
//        .where(OCPP_TAG.OCPP_TAG_PK.eq(form.getOcppTagPk()))
//        .execute();
//
//   Después:
//     ctx.update(OCPP_TAG)
//        .set(OCPP_TAG.PARENT_ID_TAG,  form.getParentIdTag())
//        .set(OCPP_TAG.EXPIRY_DATE,    toTimestamp(form.getExpiryDate()))
//        .set(OCPP_TAG.NOTE,           form.getNote())
//        .set(OCPP_TAG.BLOCKED,        form.getBlocked())
//        .set(OCPP_TAG.MATRICULA,      form.getMatricula())   // ── NUEVO ──
//        .where(OCPP_TAG.OCPP_TAG_PK.eq(form.getOcppTagPk()))
//        .execute();


// ─── Fragmento 4: método nuevo — buscar por matrícula ──────────────────────
//
// Añade este método al repositorio para poder buscar un usuario por matrícula:
//
//   public Optional<OcppTag.Overview> findByMatricula(String matricula) {
//       return ctx.selectFrom(OCPP_TAG)
//                 .where(OCPP_TAG.MATRICULA.eq(matricula.toUpperCase()))
//                 .fetchOptional()
//                 .map(r -> OcppTag.Overview.builder()
//                         .ocppTagPk(r.getOcppTagPk())
//                         .idTag(r.getIdTag())
//                         .parentIdTag(r.getParentIdTag())
//                         .expiryDate(toDateTime(r.getExpiryDate()))
//                         .inTransaction(r.getInTransaction())
//                         .blocked(r.getBlocked())
//                         .note(r.getNote())
//                         .matricula(r.getMatricula())     // ── NUEVO ──
//                         .build());
//   }

public class OcppTagRepositoryImpl {
    // Ver fragmentos anteriores — este fichero es una guía de cambios,
    // no un reemplazo completo del repositorio original de SteVe.
}
