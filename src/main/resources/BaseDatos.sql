-- Drop the table if it exists
DROP TABLE IF EXISTS clients;

create table clients (
    age integer,
    "status" boolean not null,
    "address" varchar(255),
    client_id varchar(255) not null unique,
    dni varchar(255) not null unique,
    genre varchar(255),
    id varchar(255) not null,
    "name" varchar(255) not null unique,
    "password" varchar(255),
    phone varchar(255),
    primary key (id)
);

INSERT INTO clients (id, "name", "address", phone, "password", dni, genre, age, client_id, "status") VALUES
  ('d0e3b72e-6229-4b8c-bb16-1340f5a7d5a6', 'Edgar Diaz', 'Conocoto', '0987477264', '123456', '1718807058', 'Masculino', 36, 'e3b08eaf-5671-4c7f-9f70-df7d24e3a3bc', true),
  ('2e6b4f02-0de2-4e66-84ec-2f9c2567f468', 'Erika Diaz', 'San Isidro', '0987474444', '654321', '1709858961', 'Femenino', 29, 'c72690f4-8a43-4d89-a214-89734a0d7c9e', true),
  ('7f7bbbd5-493e-4b77-8f7d-73c0841d4318', 'Arturo Diaz', 'Montserrat', '0978450264', '123456', '1711722695', 'Masculino', 42, '7f8dbb92-0e47-4c4e-9c72-e00ffad3b69d', true);