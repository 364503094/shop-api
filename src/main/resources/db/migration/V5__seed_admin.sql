INSERT INTO users (username, email, password_hash, display_name, status, email_verified_at)
SELECT 'admin', 'admin@shop.local',
       '$2b$12$eTO5M/kHsBd2K2zYGehs6.f9h3K9tkjDwVZazwLF002G4BAfNtOOy',
       '系统管理员', 'ACTIVE', now()
WHERE NOT EXISTS (
  SELECT 1 FROM users WHERE lower(username) = 'admin' AND deleted_at IS NULL
);

INSERT INTO user_roles (user_id, role_id)
SELECT u.id, r.id FROM users u CROSS JOIN roles r
WHERE lower(u.username) = 'admin' AND r.code = 'ADMIN'
ON CONFLICT DO NOTHING;