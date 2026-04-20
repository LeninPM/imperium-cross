-- Inserts para roles iniciales
-- Nota: Estos inserts se ejecutan automáticamente si Spring Boot encuentra data.sql
-- Asegúrate de que spring.jpa.hibernate.ddl-auto=update o create en application.properties

-- Insert para rol ADMINISTRADOR
INSERT INTO roles (nombreRol) VALUES ('ADMINISTRADOR')
ON DUPLICATE KEY UPDATE nombreRol = nombreRol;

-- Insert para rol CLIENTE
INSERT INTO roles (nombreRol) VALUES ('CLIENTE')
ON DUPLICATE KEY UPDATE nombreRol = nombreRol;

-- Insert para rol REGISTRADOR
INSERT INTO roles (nombreRol) VALUES ('REGISTRADOR')
ON DUPLICATE KEY UPDATE nombreRol = nombreRol;

-- Segundo insert para rol admin (ejemplo adicional si necesitas otro tipo de admin)
-- INSERT INTO roles (nombreRol) VALUES ('SUPER_ADMIN')
-- ON DUPLICATE KEY UPDATE nombreRol = nombreRol;
