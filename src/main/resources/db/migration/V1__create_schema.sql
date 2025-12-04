
    create table articoli (
        id bigint not null auto_increment,
        titolo varchar(500),
        contenuto LONGTEXT,
        primary key (id)
    ) engine=InnoDB;

    create table pagine (
        id bigint not null auto_increment,
        titolo varchar(500),
        contenuto LONGTEXT,
        primary key (id)
    ) engine=InnoDB;

    create table utenti (
        id bigint not null auto_increment,
        inserito_il datetime(6),
        cognome varchar(50),
        nome varchar(50),
        codice_fiscale varchar(255),
        indirizzo varchar(255),
        primary key (id)
    ) engine=InnoDB;
