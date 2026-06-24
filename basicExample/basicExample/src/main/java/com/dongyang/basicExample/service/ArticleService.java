package com.dongyang.basicExample.service;

import com.dongyang.basicExample.dto.ArticleDTO;
import com.dongyang.basicExample.entity.ArticleEntity;
import com.dongyang.basicExample.repository.ArticleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class ArticleService {
    @Autowired
    private ArticleRepository articleRepository;

    public void update(Long id, ArticleDTO dto){
        ArticleEntity beforeEntity=dto.toEntity();
        ArticleEntity target=articleRepository.findById(id).orElse(null);

        target.patch(beforeEntity);

        articleRepository.save(beforeEntity);
    }

    @Transactional
    public void transactionTest(List<ArticleDTO> dtos){
        List<ArticleEntity> list=new ArrayList<ArticleEntity>();
        for(int i=0; i<dtos.size(); i++){
            ArticleDTO dto=dtos.get(i);
            list.add(dto.toEntity());
        }
        articleRepository.saveAll(list);

        try{
            articleRepository.findById(-1L).orElseThrow();
        }catch(Exception e){
            throw new RuntimeException(e);
        }
    }

    public void delete(Long id){
        articleRepository.deleteById(id);
    }

    public ArticleEntity show(Long id){
        ArticleEntity result = articleRepository.findById(id).orElse(null);
        return result;
    }

    public ArrayList<ArticleEntity> index(){
        ArrayList<ArticleEntity> listEntity = (ArrayList<ArticleEntity>)articleRepository.findAll();
        return listEntity;
    }

    public void create(ArticleDTO dto){
        ArticleEntity an = dto.toEntity();
        articleRepository.save(an);
    }
}
