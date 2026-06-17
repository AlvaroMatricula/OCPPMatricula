-- =============================================================
-- Mejora SteVe EJGV: asociar matrícula a usuario (idTag)
-- Fichero : V1__add_matricula_to_ocpp_tag.sql
-- Aplicar : mysql -u steve -p stevedb < V1__add_matricula_to_ocpp_tag.sql
-- =============================================================

-- 1. Añadir columna matricula a la tabla de usuarios OCPP
ALTER TABLE ocpp_tag
    ADD COLUMN matricula VARCHAR(10) DEFAULT NULL COMMENT 'Matrícula del vehículo asignado al idTag'
    AFTER note;

-- 2. Índice para búsquedas rápidas por matrícula
CREATE INDEX idx_ocpp_tag_matricula ON ocpp_tag (matricula);

-- 3. (Opcional) Ver el resultado
-- SELECT ocpp_tag_pk, id_tag, matricula, note FROM ocpp_tag LIMIT 10;
