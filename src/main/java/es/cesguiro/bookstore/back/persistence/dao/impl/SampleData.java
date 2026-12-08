package es.cesguiro.bookstore.back.persistence.dao.impl;

import es.cesguiro.bookstore.back.persistence.dao.entity.AuthorEntity;
import es.cesguiro.bookstore.back.persistence.dao.entity.PublisherEntity;

// Datos de prueba compartidos por los DAO en memoria
class SampleData {

    static final PublisherEntity MINOTAURO = new PublisherEntity(1, "Minotauro");
    static final PublisherEntity DEBOLSILLO = new PublisherEntity(2, "Debolsillo");

    static final AuthorEntity TOLKIEN =
            new AuthorEntity(1, "J. R. R. Tolkien", "Británica", "Filólogo y escritor.");
    static final AuthorEntity PRATCHETT =
            new AuthorEntity(2, "Terry Pratchett", "Británica", "Creador de Mundodisco.");
    static final AuthorEntity GAIMAN =
            new AuthorEntity(3, "Neil Gaiman", "Británica", "Autor de novelas y cómics.");
    static final AuthorEntity LE_GUIN =
            new AuthorEntity(4, "Ursula K. Le Guin", "Estadounidense", "Autora de Terramar.");
}
