CREATE TABLE cartao (
                        id BIGINT AUTO_INCREMENT PRIMARY KEY,
                        nome VARCHAR(100) NOT NULL,
                        tipo_cartao VARCHAR(30) NOT NULL,
                        status BOOLEAN NOT NULL,
                        usuario_id BIGINT NOT NULL,

                        CONSTRAINT fk_cartao_usuario
                            FOREIGN KEY (usuario_id)
                                REFERENCES usuario(id)
);