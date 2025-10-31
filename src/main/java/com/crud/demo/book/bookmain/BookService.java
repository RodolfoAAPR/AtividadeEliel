package com.crud.demo.book.bookmain;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    @Autowired
     private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<BookModel> findAll(){
        return  bookRepository.findAll();
    }

    public BookModel criarLivro(BookModel bookModel){
        return bookRepository.save(bookModel);
    }

    public void deletarLivro(Long id){
        bookRepository.deleteById(id);
    }

    public BookModel update(Long id, BookModel bookMode){
       BookModel newbook =  bookRepository.findById(id).get();
       newbook.setCategoria(bookMode.getCategoria());
       newbook.setNome(bookMode.getNome());
       return bookRepository.save(newbook);

    }

}
