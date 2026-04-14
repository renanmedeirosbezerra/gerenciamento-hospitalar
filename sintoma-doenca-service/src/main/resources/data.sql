-- Inserir Sintomas (INSERT IGNORE para evitar erro na segunda execução)
INSERT IGNORE INTO sintoma (id, nome, prioridade) VALUES
-- Prioridade 1 (Baixa)
(1, 'Tosse seca', 1),
(2, 'Coriza', 1),
(3, 'Espirros frequentes', 1),
(4, 'Dor de garganta leve', 1),
(5, 'Fadiga', 1),
(6, 'Dor de cabeça leve', 1),
(7, 'Náusea', 1),
(8, 'Mal-estar geral', 1),

-- Prioridade 2 (Moderada)
(9, 'Febre moderada (38-39°C)', 2),
(10, 'Vômito', 2),
(11, 'Diarreia persistente', 2),
(12, 'Dor abdominal intensa', 2),
(13, 'Falta de ar moderada', 2),
(14, 'Dor no peito', 2),
(15, 'Tontura severa', 2),
(16, 'Sangramento anormal', 2),
(17, 'Confusão mental', 2),

-- Prioridade 3 (Emergencial)
(18, 'Febre alta (>39.5°C)', 3),
(19, 'Falta de ar severa', 3),
(20, 'Dor no peito intensa', 3),
(21, 'Desmaio/Perda de consciência', 3),
(22, 'Convulsões', 3),
(23, 'Sangramento intenso', 3),
(24, 'Paralisia ou fraqueza súbita', 3);

-- Inserir Procedimentos (IDs fixos para sincronização com microsserviço de procedimentos)
INSERT IGNORE INTO procedimento (id, nome) VALUES
(2, 'Exame de sangue'),
(3, 'Raio-X'),
(4, 'Tomografia'),
(5, 'Ultrassom'),
(6, 'Eletrocardiograma'),
(7, 'Endoscopia'),
(8, 'Ressonância magnética'),
(11, 'Inalação'),
(14, 'Cirurgia de pequeno porte'),
(15, 'Cirurgia de médio porte'),
(16, 'Cirurgia de grande porte'),
(18, 'Oxigenoterapia'),
(19, 'Sutura'),
(20, 'Curativos');

-- Inserir Doenças
INSERT IGNORE INTO doenca (id, nome) VALUES
(1, 'Gripe'),
(2, 'Pneumonia'),
(3, 'Gastroenterite'),
(4, 'Apendicite'),
(5, 'Infarto Agudo do Miocárdio'),
(6, 'AVC (Acidente Vascular Cerebral)'),
(7, 'Asma'),
(8, 'COVID-19'),
(9, 'Dengue'),
(10, 'Úlcera gástrica'),
(11, 'Bronquite'),
(12, 'Sinusite');

-- Relacionamento Doença-Sintoma
INSERT IGNORE INTO doenca_sintoma (doenca_id, sintoma_id) VALUES
-- Gripe (1)
(1, 1), (1, 2), (1, 3), (1, 5), (1, 6), (1, 9),

-- Pneumonia (2)
(2, 1), (2, 9), (2, 13), (2, 14), (2, 18), (2, 19),

-- Gastroenterite (3)
(3, 7), (3, 10), (3, 11), (3, 12), (3, 9),

-- Apendicite (4)
(4, 7), (4, 10), (4, 12), (4, 9), (4, 18),

-- Infarto Agudo do Miocárdio (5)
(5, 14), (5, 20), (5, 7), (5, 13), (5, 19), (5, 21),

-- AVC (6)
(6, 15), (6, 17), (6, 21), (6, 24), (6, 6),

-- Asma (7)
(7, 1), (7, 13), (7, 19), (7, 14),

-- COVID-19 (8)
(8, 1), (8, 2), (8, 5), (8, 6), (8, 9), (8, 13), (8, 18), (8, 19),

-- Dengue (9)
(9, 5), (9, 6), (9, 18), (9, 9), (9, 12), (9, 16),

-- Úlcera gástrica (10)
(10, 7), (10, 12), (10, 10), (10, 16),

-- Bronquite (11)
(11, 1), (11, 13), (11, 9), (11, 5),

-- Sinusite (12)
(12, 6), (12, 2), (12, 4), (12, 9);

-- Relacionamento Doença-Procedimento
INSERT IGNORE INTO doenca_procedimento (doenca_id, procedimento_id) VALUES
-- Gripe (1)
(1, 2), (1, 11),

-- Pneumonia (2)
(2, 3), (2, 2), (2, 18),

-- Gastroenterite (3)
(3, 2), (3, 5),

-- Apendicite (4)
(4, 2), (4, 5), (4, 15),

-- Infarto Agudo do Miocárdio (5)
(5, 6), (5, 2), (5, 4), (5, 16),

-- AVC (6)
(6, 4), (6, 8), (6, 2),

-- Asma (7)
(7, 3), (7, 11), (7, 18),

-- COVID-19 (8)
(8, 2), (8, 3), (8, 18),

-- Dengue (9)
(9, 2), (9, 5),

-- Úlcera gástrica (10)
(10, 7), (10, 2), (10, 15),

-- Bronquite (11)
(11, 3), (11, 2), (11, 11),

-- Sinusite (12)
(12, 3), (12, 2);