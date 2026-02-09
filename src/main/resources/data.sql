INSERT INTO app_user(id, username, password, role)
VALUES
(UUID(), 'admin',
 '$2a$10$yP5jM5f64Ew7glDacNRZne5B3/.zPlR4HzK0CLVepD.0ZCYwHR5Ne',
 'ROLE_ADMIN'),

(UUID(), 'gamer',
 '$2a$10$Aq8VqS/1mywBdeV2kJ2g/OZQ.r4xQGGLu3h4UlOOmh3J2ezxrjho2',
 'ROLE_USER');