INSERT INTO permissions (code, name, resource, action) VALUES
  ('user:read',     '查看用户',   'user',    'read'),
  ('user:write',    '编辑用户',   'user',    'write'),
  ('user:delete',   '删除用户',   'user',    'delete'),
  ('role:read',     '查看角色',   'role',    'read'),
  ('role:write',    '编辑角色',   'role',    'write'),
  ('product:read',  '查看商品',   'product', 'read'),
  ('product:write', '编辑商品',   'product', 'write'),
  ('order:read',    '查看订单',   'order',   'read'),
  ('order:write',   '处理订单',   'order',   'write'),
  ('cart:read',     '查看购物车', 'cart',    'read'),
  ('cart:write',    '操作购物车', 'cart',    'write'),
  ('system:config', '系统配置',   'system',  'config')
ON CONFLICT (code) DO NOTHING;

INSERT INTO roles (code, name, description) VALUES
  ('ADMIN',    '管理员', '系统全部权限'),
  ('EDITOR',   '运营',   '商品与订单管理'),
  ('CUSTOMER', '顾客',   '前台购物用户')
ON CONFLICT (code) DO NOTHING;

-- ADMIN：全部
INSERT INTO role_permissions (role_id, permission_id)
SELECT r.id, p.id FROM roles r CROSS JOIN permissions p WHERE r.code = 'ADMIN'
ON CONFLICT DO NOTHING;

-- EDITOR：商品与订单
INSERT INTO role_permissions (role_id, permission_id)
SELECT r.id, p.id FROM roles r JOIN permissions p ON p.code IN
  ('product:read','product:write','order:read','order:write')
WHERE r.code = 'EDITOR'
ON CONFLICT DO NOTHING;

-- CUSTOMER：前台购物
INSERT INTO role_permissions (role_id, permission_id)
SELECT r.id, p.id FROM roles r JOIN permissions p ON p.code IN
  ('product:read','cart:read','cart:write','order:read','order:write')
WHERE r.code = 'CUSTOMER'
ON CONFLICT DO NOTHING;