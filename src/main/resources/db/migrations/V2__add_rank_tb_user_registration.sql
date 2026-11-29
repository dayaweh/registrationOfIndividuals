-- V2: Migration for add column rank in the tb_registration

ALTER TABLE tb_user_registration
ADD COLUMN rank VARCHAR(255);