package com.dongyang.basicExample.api;

import com.dongyang.basicExample.dto.ArticleDTO;
import com.dongyang.basicExample.entity.ArticleEntity;
import com.dongyang.basicExample.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class ArticleApiController {
    @Autowired
    private ArticleService articleService;

    @PatchMapping("/api/articles/{id}")
    public ResponseEntity update(@PathVariable Long id, @RequestBody ArticleDTO dto){
        articleService.update(id, dto);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @DeleteMapping("/api/articles/{id}")
    public ResponseEntity delete(@PathVariable Long id){
        articleService.delete(id);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @PostMapping("/api/transaction")
    public ResponseEntity transactoinTest(@RequestBody List<ArticleDTO> dtos){
        articleService.transactionTest(dtos);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
    }

    @GetMapping("/api/articles/{id}")
    public ArticleEntity show(@PathVariable Long id){
        return articleService.show(id);
    }

    @GetMapping("/api/articles")
    public ArrayList<ArticleEntity> index(){
        return articleService.index();
    }

    @PostMapping("/api/articles")
    public ResponseEntity create(@RequestBody ArticleDTO form){
        articleService.create(form);
        return ResponseEntity.status(HttpStatus.OK).body(null);
    }
}
