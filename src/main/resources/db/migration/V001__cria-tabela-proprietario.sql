create table proprietario (
    id BIGINT primary key,
    nome VARCHAR(60) not null,
    email VARCHAR(255) not null,
    telefone varchar(20) not null
);

alter table proprietario
    add constraint uk_proprietario unique(email);