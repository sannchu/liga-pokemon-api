INSERT INTO entrenador (nombre, ciudad) VALUES ('Lucía', 'Pueblo Paleta');
INSERT INTO entrenador (nombre, ciudad) VALUES ('Mateo', 'Ciudad Celeste');
INSERT INTO entrenador (nombre, ciudad) VALUES ('Sara', 'Ciudad Plateada');
INSERT INTO entrenador (nombre, ciudad) VALUES ('Hugo', 'Ciudad Azulona');

INSERT INTO pokemon (especie, apodo, nivel, fecha_captura, entrenador_id) VALUES ('pikachu', 'Chispa', 25, '2026-09-15', 1);
INSERT INTO pokemon (especie, apodo, nivel, fecha_captura, entrenador_id) VALUES ('bulbasaur', NULL, 12, '2026-09-20', 1);
INSERT INTO pokemon (especie, apodo, nivel, fecha_captura, entrenador_id) VALUES ('charmander', 'Brasa', 18, '2026-10-02', 1);
INSERT INTO pokemon (especie, apodo, nivel, fecha_captura, entrenador_id) VALUES ('squirtle', 'Burbuja', 22, '2026-09-18', 2);
INSERT INTO pokemon (especie, apodo, nivel, fecha_captura, entrenador_id) VALUES ('psyduck', NULL, 15, '2026-10-10', 2);
INSERT INTO pokemon (especie, apodo, nivel, fecha_captura, entrenador_id) VALUES ('geodude', 'Roca', 20, '2026-09-25', 3);
INSERT INTO pokemon (especie, apodo, nivel, fecha_captura, entrenador_id) VALUES ('onix', NULL, 30, '2026-11-03', 3);


INSERT INTO rol (nombre) VALUES ('ADMIN');
INSERT INTO rol (nombre) VALUES ('USER');

-- Contraseña de todos los usuarios: 1234 (cifrada con BCrypt)
INSERT INTO usuario (username, password, activo) VALUES ('admin', '$2a$10$yDIgCIVCfk9/PHoHmNNEDeYDSXql0VTJFjktLD2y9sfoeIf8OWDj.', TRUE);
INSERT INTO usuario (username, password, activo) VALUES ('lucia', '$2a$10$0xgT51Zd9YLkfscuYXNzzOOPCVK5sXr/jxCyAYUswWUsbm/jdnAnO', TRUE);
INSERT INTO usuario (username, password, activo) VALUES ('mateo', '$2a$10$uVbra4G9YqE3ps2olcsqNeqnE7UsVDONcKVFuJg.z7RXD6butbt6i', TRUE);
INSERT INTO usuario (username, password, activo) VALUES ('hugo', '$2a$10$pvV5FaKUBTFlq7LAJDr4d.E/Glf5hriGEJfgoBQf1LxcmBkr1dgLS', FALSE);

-- admin tiene los dos roles; el resto, solo USER
INSERT INTO usuario_rol (usuario_id, rol_id) VALUES (1, 1);
INSERT INTO usuario_rol (usuario_id, rol_id) VALUES (1, 2);
INSERT INTO usuario_rol (usuario_id, rol_id) VALUES (2, 2);
INSERT INTO usuario_rol (usuario_id, rol_id) VALUES (3, 2);
INSERT INTO usuario_rol (usuario_id, rol_id) VALUES (4, 2);