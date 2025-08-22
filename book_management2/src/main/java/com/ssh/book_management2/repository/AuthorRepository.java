package com.ssh.book_management2.repository;


import com.ssh.book_management2.model.Author;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

@Repository

public class AuthorRepository {

    private final Map<Integer, Author> store = new LinkedHashMap<>();
    private final AtomicInteger seq = new AtomicInteger(0);

    //List 형식으로 변환시켜서 출력하려고 List 로 저장
    public List<Author> findAll() {
        return new ArrayList<>(store.values());
//        store.values() => < - , Author > 니까 Author 값 이 List 에 채워지는것
    }

    public Optional<Author> findById(Integer id) {
        return Optional.ofNullable(store.get(id));
        //null 값이 있을수도있기때문에 Optinal로
    }


    public Author save(Author author) {
        if (author.getId() == null) {
            author.setId(seq.incrementAndGet());
        }
        store.put(author.getId(), author);

        return author;
    }

    public Author update(Integer id, Author updatedAuthor) {
        if (!store.containsKey(id)) {
            throw new NoSuchElementException(id + "의 저자가 없습니다.");
        }
        updatedAuthor.setId(id);
        store.put(id, updatedAuthor);

        return updatedAuthor;
    }

    public void delete(Integer id) {
        store.remove(id);

    }

}
