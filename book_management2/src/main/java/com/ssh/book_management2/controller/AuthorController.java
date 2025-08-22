package com.ssh.book_management2.controller;


import ch.qos.logback.core.model.Model;
import com.ssh.book_management2.dto.AuthorDto;
import com.ssh.book_management2.model.Author;
import com.ssh.book_management2.service.AuthorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.properties.bind.BindResult;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/authors")
@RequiredArgsConstructor
public class AuthorController {

    private final AuthorService authorService;

    @GetMapping
    public List<Author> List() {
        return authorService.getAll();
    }


//    위에 GetMapping 과 같음 => 원래 이것이 맞음
//    @GetMapping
//    public ResponseEntity<List<Author>> List() {
//        List<Author> authors = authorService.getAll();
//
//        return ResponseEntity.ok(authors);
//    }

    @GetMapping("/{id}")

    public Author get(@PathVariable Integer id) {
        return authorService.getById(id);
    }

    @PostMapping
    public Author create(@Valid @RequestBody AuthorDto authorDto ) {

        Author author = new Author();
        author.setName(authorDto.getName());

        return authorService.create(author);
    }


//    @PostMappoing
//    public ResponseEntity<Author> create(@Valid @RequestBody AuthorDto authorDto) {
//        Author author = new Author();
//
//        Author saved = authorService.create();
//
//        return ResponseEntity.create(URI.create("/api/authors/" + saved.getId())).body(saved);
//    }

    @PutMapping("/{id}")
    public ResponseEntity<Author> update(
            @PathVariable Integer id,
            @RequestBody AuthorDto authorDto
    ) {

        Author author = new Author();
        author.setName(authorDto.getName());

        Author updated = authorService.update(id, author);
        return ResponseEntity.ok(author);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        authorService.delete(id);

        /*원래 원칙적으로 전부다  ResponseEntity<Author> 로 반환해야되는데 스프링부트 내부 기능으로 Author라고 한것이고
        delete는 반환해야될것이 없기때문에   ResponseEntity<Void> 표현한 것*/
        return ResponseEntity.noContent().build();
    }
}
