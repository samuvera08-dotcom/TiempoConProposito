CREATE TABLE IF NOT EXISTS recordatorio (
    recordatorio_id BIGINT NOT NULL AUTO_INCREMENT,
    ev_id BIGINT NOT NULL,
    minutos_antes INT UNSIGNED NOT NULL,
    PRIMARY KEY (recordatorio_id),
    FOREIGN KEY (ev_id) REFERENCES evento (ev_id),
    UNIQUE (ev_id, minutos_antes)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS categoria_evento (
    categoria_id BIGINT NOT NULL AUTO_INCREMENT,
    us_id BIGINT NOT NULL,
    nombre VARCHAR(100) NOT NULL,
    PRIMARY KEY (categoria_id),
    FOREIGN KEY (us_id) REFERENCES usuario (us_id),
    UNIQUE (us_id, nombre)
) ENGINE=InnoDB;

ALTER TABLE evento
    ADD COLUMN IF NOT EXISTS categoria_id BIGINT NULL,
    ADD FOREIGN KEY IF NOT EXISTS fk_evento_categoria_id (categoria_id)
        REFERENCES categoria_evento (categoria_id) ON DELETE SET NULL;

CREATE TABLE IF NOT EXISTS lugar_estudio (
    lugar_id BIGINT NOT NULL AUTO_INCREMENT,
    us_id BIGINT NOT NULL,
    nombre VARCHAR(150) NOT NULL,
    ubicacion VARCHAR(255) NULL,
    PRIMARY KEY (lugar_id),
    FOREIGN KEY (us_id) REFERENCES usuario (us_id)
) ENGINE=InnoDB;

ALTER TABLE evento
    ADD COLUMN IF NOT EXISTS lugar_id BIGINT NULL,
    ADD FOREIGN KEY IF NOT EXISTS fk_evento_lugar_id (lugar_id)
        REFERENCES lugar_estudio (lugar_id) ON DELETE SET NULL;

CREATE TABLE IF NOT EXISTS regla_repeticion (
    regla_id BIGINT NOT NULL AUTO_INCREMENT,
    ev_id BIGINT NOT NULL,
    frecuencia VARCHAR(12) NOT NULL,
    intervalo INT UNSIGNED NOT NULL,
    fecha_fin DATE NULL,
    PRIMARY KEY (regla_id),
    FOREIGN KEY (ev_id) REFERENCES evento (ev_id),
    UNIQUE (ev_id),
    CHECK (frecuencia IN ('diaria', 'semanal', 'mensual', 'anual')),
    CHECK (intervalo > 0)
) ENGINE=InnoDB;
