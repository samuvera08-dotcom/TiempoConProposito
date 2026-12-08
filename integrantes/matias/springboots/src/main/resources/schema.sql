CREATE TABLE IF NOT EXISTS recordatorio (
    recordatorio_id BIGINT NOT NULL AUTO_INCREMENT,
    ev_id BIGINT NOT NULL,
    minutos_antes INT UNSIGNED NOT NULL,
    PRIMARY KEY (recordatorio_id),
    FOREIGN KEY (ev_id) REFERENCES evento (ev_id),
    UNIQUE (ev_id, minutos_antes)
) ENGINE=InnoDB;
