-- V2: Migration que adiciona a coluna experiência na tabela tb_profissoes
ALTER TABLE tb_profissoes
ADD COLUMN experiencia VARCHAR(255);