-- Criação do Schema para organizar as tabelas da academia
CREATE SCHEMA IF NOT EXISTS academia;

-- Define o schema padrão para os comandos abaixo
SET search_path TO academia;

-- Criação da tabela Cliente [cite: 78]
CREATE TABLE IF NOT EXISTS cliente (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    cpf VARCHAR(14) UNIQUE NOT NULL,
    data_nascimento DATE,
    email VARCHAR(100),
    fone VARCHAR(20),
    diaDePagamento VARCHAR(20),
    profissao VARCHAR(100)
);

-- Criação da tabela Professor [cite: 78]
CREATE TABLE IF NOT EXISTS professor (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    cpf VARCHAR(14) UNIQUE NOT NULL,
    email VARCHAR(100),
    fone VARCHAR(20),
    data_nascimento DATE
);

-- Inserção de registros de teste (recomendado para a entrega) [cite: 79]
INSERT INTO professor (nome, cpf, email, fone, data_nascimento) VALUES 
('Ana Martins', '111.222.333-44', 'ana@email.com', '47988880001', '1984-02-15'),
('Bruno Almeida', '222.333.444-55', 'bruno@email.com', '47988880002', '1979-08-03'),
('Carla Mendes', '333.444.555-66', 'carla@email.com', '47988880003', '1990-11-22');

INSERT INTO cliente (nome, cpf, data_nascimento, email, fone, diaDePagamento, profissao) VALUES 
('João Silva', '123.456.789-10', '1995-05-20', 'joao@email.com', '47999991111', 'Dia 05', 'Engenheiro'),
('Maria Souza', '098.765.432-11', '1992-10-12', 'maria@email.com', '47999992222', 'Dia 10', 'Designer');