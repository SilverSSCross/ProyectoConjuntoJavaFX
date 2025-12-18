create table if not exists pelicula
(
    id          int auto_increment
        primary key,
    title       varchar(255) null,
    genre       varchar(255) null,
    year        int          null,
    description varchar(255) null,
    director    varchar(255) null
);

create table if not exists usuario
(
    id        int auto_increment
        primary key,
    user_name varchar(255) null,
    password  varchar(255) null,
    isAdmin   tinyint(1)   not null
);

create table if not exists copia
(
    id          int auto_increment
        primary key,
    id_pelicula int          null,
    id_usuario  int          null,
    status      varchar(255) null,
    platform    varchar(255) null,
    constraint fk__pelicula
        foreign key (id_pelicula) references pelicula (id),
    constraint fk_usuario
        foreign key (id_usuario) references usuario (id)
);


