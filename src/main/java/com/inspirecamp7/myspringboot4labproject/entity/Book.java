package com.inspirecamp7.myspringboot4labproject.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.DynamicUpdate;

import java.time.LocalDate;

@Entity
@Table(name = "Book")
@NoArgsConstructor//기본생성자
@AllArgsConstructor//모든엔티티 함께 초기화
@Builder
@Getter @Setter
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String title;

    @Column
    private String author;

    @Column(unique = true)
    private String isbn;

    @Column
    private LocalDate publishDate;

    @Column
    private Integer price;
}
