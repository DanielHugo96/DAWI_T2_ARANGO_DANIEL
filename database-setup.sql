-- Ejecutar una sola vez en MySQL si la base aún no existe.
CREATE DATABASE IF NOT EXISTS db_docentes
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

CREATE USER IF NOT EXISTS 'cibertec'@'localhost' IDENTIFIED BY 'Cibertec2026!';
CREATE USER IF NOT EXISTS 'cibertec'@'127.0.0.1' IDENTIFIED BY 'Cibertec2026!';

GRANT ALL PRIVILEGES ON db_docentes.* TO 'cibertec'@'localhost';
GRANT ALL PRIVILEGES ON db_docentes.* TO 'cibertec'@'127.0.0.1';
FLUSH PRIVILEGES;

USE db_docentes;

-- La tabla docentes se genera con JPA (spring.jpa.hibernate.ddl-auto=update).
