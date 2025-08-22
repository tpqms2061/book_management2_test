package com.ssh.book_management2.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookDto {

    private Integer id;

    @NotBlank(message = "제목을 입력하세요")
    private String title;

    @NotNull(message = "저자 Id를 입력하세여")
    private Integer authorId;
}
