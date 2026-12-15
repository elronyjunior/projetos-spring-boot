CREATE TABLE carta(
    id BIGSERIAL primary key,
    nome varchar(150) not null,
    Custo varchar(50),
    Cores varchar(5),
    Legendary Boolean not null default false,
    Basic Boolean not null default false,
    tipo varchar(150) not null default false, constraint
    uk_carta_nome unique (nome)
);
