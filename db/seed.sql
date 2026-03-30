INSERT INTO usuarios (nome, email, senha, setor, perfil, ativo)
VALUES
('Administrador', 'admin@hospital.com', '$2a$10$z5S4xjRzrV2WjGBR7QihEejVutYNprq59WIeOPf66A1VpzwuNFu/2', 'Engenharia Clínica', 'ADMIN', true),
('Colaborador Teste', 'user@hospital.com', '$2a$10$z5S4xjRzrV2WjGBR7QihEejVutYNprq59WIeOPf66A1VpzwuNFu/2', 'UTI', 'USUARIO', true)
ON CONFLICT (email) DO NOTHING;

INSERT INTO tipos_manutencao (nome, descricao)
VALUES
('ELÉTRICA', 'Problemas em instalações elétricas'),
('HIDRÁULICA', 'Vazamentos e ajustes hidráulicos'),
('TI', 'Problemas de rede e computadores'),
('EQUIPAMENTOS_MEDICOS', 'Falhas em equipamentos médicos')
ON CONFLICT (nome) DO NOTHING;
