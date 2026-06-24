package com.dongyang.basicExample.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor // 기본생성자 추가해주는 어노테이션
@AllArgsConstructor // id, title, contents의 값을 받아서 세팅해주는 역할을 해주는 생성자 만들어주는 어노테이션
@Getter
@Entity
public class ArticleEntity {
    @Id
    @GeneratedValue
    private Long id;
    @Column
    private String title;
    @Column
    private String contents;

    public void patch(ArticleEntity before){
        if(before.title != null){
            this.title = before.title;
        }
        if(before.contents != null){
            this.contents = before.contents;
        }
    }

//    public ArticleEntity() {
//    }
//
//    public ArticleEntity(Long id, String title, String contents) {
//        this.id = id;
//        this.title = title;
//        this.contents = contents;
//    }

}
