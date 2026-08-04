-- Schema MySQL (compativel com XAMPP) para o sistema da clinica
-- Observacao: campo "senha" no medico foi adicionado por nos (nao existe no
-- diagrama de classes) pois e necessario para a tela de login do medico.

CREATE TABLE IF NOT EXISTS medico (
    crm            VARCHAR(20)  PRIMARY KEY,
    nome           VARCHAR(150) NOT NULL,
    especialidade  VARCHAR(100),
    contato        VARCHAR(100),
    senha          VARCHAR(100) NOT NULL DEFAULT '123456'
);

CREATE TABLE IF NOT EXISTS paciente (
    cpf         VARCHAR(14)  PRIMARY KEY,
    nome        VARCHAR(150) NOT NULL,
    endereco    VARCHAR(200),
    contato     VARCHAR(100),
    plano_saude VARCHAR(100)
);

CREATE TABLE IF NOT EXISTS medicamento (
    codigo        INT AUTO_INCREMENT PRIMARY KEY,
    nome          VARCHAR(150) NOT NULL,
    dosagem       INTEGER,
    tipo_dosagem  VARCHAR(50),
    descricao     VARCHAR(255),
    observacao    VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS consulta (
    codigo          INT AUTO_INCREMENT PRIMARY KEY,
    data_hora       DATETIME NOT NULL,
    data_hora_volta DATETIME,
    observacao      VARCHAR(255),
    medico_crm      VARCHAR(20) NOT NULL,
    paciente_cpf    VARCHAR(14) NOT NULL,
    FOREIGN KEY (medico_crm) REFERENCES medico(crm),
    FOREIGN KEY (paciente_cpf) REFERENCES paciente(cpf)
);

-- 1 consulta -> 0..1 prontuario (consulta "realizada" = possui prontuario)
CREATE TABLE IF NOT EXISTS prontuario (
    codigo          INT AUTO_INCREMENT PRIMARY KEY,
    descricao       VARCHAR(255),
    observacao      VARCHAR(255),
    consulta_codigo INTEGER NOT NULL UNIQUE,
    FOREIGN KEY (consulta_codigo) REFERENCES consulta(codigo)
);

-- 1 prontuario -> 0..1 receituario
CREATE TABLE IF NOT EXISTS receituario (
    codigo            INT AUTO_INCREMENT PRIMARY KEY,
    observacao        VARCHAR(255),
    prontuario_codigo INTEGER NOT NULL UNIQUE,
    FOREIGN KEY (prontuario_codigo) REFERENCES prontuario(codigo)
);

-- 1 receituario -> 1..* itemReceituario ; itemReceituario -> 1 medicamento
CREATE TABLE IF NOT EXISTS item_receituario (
    codigo                 INT AUTO_INCREMENT PRIMARY KEY,
    dosagem                INTEGER,
    intervalo_entre_doses  INTEGER,
    observacao             VARCHAR(255),
    medicamento_codigo     INTEGER NOT NULL,
    receituario_codigo     INTEGER NOT NULL,
    FOREIGN KEY (medicamento_codigo) REFERENCES medicamento(codigo),
    FOREIGN KEY (receituario_codigo) REFERENCES receituario(codigo)
);
