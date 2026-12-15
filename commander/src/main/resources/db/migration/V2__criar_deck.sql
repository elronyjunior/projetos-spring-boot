
CREATE TABLE deck(
    id BIGSERIAL primary key,
    Nome varchar(50) not null,
    comandante bigint references carta(Id)
);
