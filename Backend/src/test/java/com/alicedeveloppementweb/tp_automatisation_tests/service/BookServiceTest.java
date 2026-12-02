package com.alicedeveloppementweb.tp_automatisation_tests.service;

import com.alicedeveloppementweb.tp_automatisation_tests.model.Book;
import com.alicedeveloppementweb.tp_automatisation_tests.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    private BookRepository repository;

    @InjectMocks
    private BookService service;

    @BeforeEach
    void setup() {
        repository.deleteAll();
    }

    @Test
    void should_create_book() {
        // ARRANGE
        Book book = new Book(null, "1984", "Orwell", 1948);

        // ACT
        when(repository.save(book)).thenReturn(
                new Book(1L, "1984", "Orwell", 1948)
        );

        Book saved = service.create(book);

        // ASSERT
        assertNotNull(saved.getId());
        assertEquals("1984", saved.getTitre());
        verify(repository).save(book);
    }

    @Test
    void should_get_all_books() {
        List<Book> books = List.of(
                new Book(1L, "1984", "Orwell", 1948),
                new Book(2L, "Le Hobbit", "JRR Tolkien", 1937),
                new Book(3L, "Le Seigneur des Anneaux : La Communauté de l'Anneau", "JRR Tolkien", 1954),
                new Book(4L, "Le Seigneur des Anneaux : Les Deux Tours", "JRR Tolkien", 1954),
                new Book(5L, "Le Seigneur des Anneaux : Le Retour du Roi", "JRR Tolkien", 1955)
        );

        when(repository.findAll()).thenReturn(books);

        List<Book> getBooks = service.getAll();

        assertEquals(books.size(), getBooks.size());
        assertEquals(books, getBooks);
    }

    @Test
    void should_be_get_by_id() {
        Book book = new Book(3L, "Le Seigneur des Anneaux : La Communauté de l'Anneau", "JRR Tolkien", 1954);

        when(repository.findById(3L)).thenReturn(
                Optional.of(book)
        );

        Book bookFound = service.getById(3L);

        assertEquals(book, bookFound);
    }

    @Test
    void should_be_updated() {
        Book original = new Book(1L, "L'appel de Cthulhu", "HP Lovecraft", 1926);
        Book modified = new Book(null, "L'appel 2 Cthulhu", "HP Lovecraft", 1926);
        Book expectedSaved = new Book(1L, "L'appel 2 Cthulhu", "HP Lovecraft", 1926);

        repository.findById(1L);
        when(repository.save(any(Book.class))).thenReturn(
                expectedSaved
        );

        Book book = service.update(original.getId(), modified);

        assertEquals(expectedSaved, book);
        verify(repository).save(any(Book.class));
    }


}
