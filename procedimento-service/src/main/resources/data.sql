-- Inserir Procedimentos (IDs fixos sincronizados com microsserviço de sintomas/doenças)
INSERT IGNORE INTO procedimento (id, nome, duracao_min, tipo_procedimento, is_high_complexity) VALUES
-- Laboratório de Exames (LE)
(2, 'Exame de sangue', 15, 'LE', false),
(3, 'Raio-X', 20, 'LE', false),
(4, 'Tomografia', 40, 'LE', true),
(5, 'Ultrassom', 30, 'LE', false),
(6, 'Eletrocardiograma', 20, 'LE', false),
(7, 'Endoscopia', 45, 'LE', true),
(8, 'Ressonância magnética', 60, 'LE', true),

-- Centro Cirúrgico (CC)
(11, 'Inalação', 20, 'CC', false),
(14, 'Cirurgia de pequeno porte', 90, 'CC', true),
(15, 'Cirurgia de médio porte', 180, 'CC', true),
(16, 'Cirurgia de grande porte', 360, 'CC', true),
(18, 'Oxigenoterapia', 60, 'CC', false),
(19, 'Sutura', 30, 'CC', false),
(20, 'Curativos', 20, 'CC', false);