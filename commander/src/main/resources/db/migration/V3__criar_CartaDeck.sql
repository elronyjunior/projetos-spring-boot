CREATE TABLE carta_deck(
    id BIGSERIAL primary key,
    deck_id bigint not null references deck(id),
    carta_id bigint not null references carta(id),
    quantidade int not null
);
