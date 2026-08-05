alter table proprietario
rename column telefone to fone;

INSERT INTO proprietario (nome, email, fone)
VALUES
    ('Maria Oliveira', 'maria.oliveira@gmail.com', '(95) 98412-5678'),
    ('João Pereira', 'joao.pereira@gmail.com', '(95) 99234-8765'),
    ('Ana Souza', 'ana.souza@gmail.com', '(95) 98123-4567'),
    ('Carlos Mendes', 'carlos.mendes@gmail.com', '(95) 99111-2233'),
    ('Fernanda Lima', 'fernanda.lima@gmail.com', '(95) 98456-7890'),
    ('Ricardo Alves', 'ricardo.alves@gmail.com', '(95) 99654-3210'),
    ('Juliana Costa', 'juliana.costa@gmail.com', '(95) 98222-3344'),
    ('Gabriel Rocha', 'gabriel.rocha@gmail.com', '(95) 99333-4455'),
    ('Patrícia Martins', 'patricia.martins@gmail.com', '(95) 98555-6677'),
    ('Lucas Ferreira', 'lucas.ferreira@gmail.com', '(95) 99777-8899');