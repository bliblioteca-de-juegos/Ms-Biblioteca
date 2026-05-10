CREATE TABLE biblioteca_items (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    usuario_id BIGINT NOT NULL,
    juego_id BIGINT NOT NULL,
    agregado_en DATETIME NOT NULL,
    origen VARCHAR(50) NOT NULL,
    CONSTRAINT uk_biblioteca_usuario_juego UNIQUE (usuario_id, juego_id)
);
