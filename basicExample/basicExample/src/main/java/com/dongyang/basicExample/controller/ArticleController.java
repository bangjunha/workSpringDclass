package com.dongyang.basicExample.controller;

import com.dongyang.basicExample.dto.ArticleDTO;
import com.dongyang.basicExample.entity.ArticleEntity;
import com.dongyang.basicExample.repository.ArticleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.Optional;

@RequestMapping("/articles")
@Controller
public class ArticleController {

    @Autowired
    private ArticleRepository articleRepository;

    @GetMapping("/new")
    public String newArticleForm(){
        return "article/new";
    }

    @PostMapping("/create")
    public String newArticleForm(ArticleDTO dto){
        //1. 파라미터 받기
        //2. DTO 만들어서 -> setter setting
        // 1~2번은 우리가 할 필요 없음
        //System.out.println("title:"+dto.getTitle());
        //System.out.println("contents:"+dto.getContents());
        //3. DAO 만들어서 2번 DTO 전달
        //-----------------------------------------------------

        //1. dto 값을 ArticleEntity의 객체 생성해서 값을 넣어줌
        //방법1
        //ArticleEntity an=new ArticleEntity(null, dto.getTitle(), dto.getContents());

        //방법2
        ArticleEntity an = dto.toEntity();
        //2. ArticleRepository객체생성 후 save(1번결과) 호출해서 insert
        ArticleEntity successEntity=articleRepository.save(an);
//        return "forward:/articles/1";
        return "redirect:/articles/" + successEntity.getId();
    }

    @GetMapping("/{id}")
    public String show(@PathVariable("id") Long id, Model model){
        // System.out.println("path value: "+id);
        ArticleEntity result = articleRepository.findById(id).orElse(null);
        model.addAttribute("showEntity", result);
        return "article/show";
    }

    @GetMapping("/{id}/delete")
    public String delete(@PathVariable("id") Long id, RedirectAttributes ra){
        boolean result = articleRepository.existsById(id);
        if(result){
            articleRepository.deleteById(id);
            ra.addFlashAttribute("msg","삭제되었다!");
        }
        else {
            ra.addFlashAttribute("msg","해당 게시물이 없습니다.");
        }
        return "redirect:/";
    }

    @GetMapping
    public String index(Model mo){
        ArrayList<ArticleEntity> listEntity = (ArrayList<ArticleEntity>)articleRepository.findAll();
//        Iterable<ArticleEntity> result = articleRepository.findAll();
        mo.addAttribute("listItem",listEntity);
        return "article/index";
    }

    @GetMapping("{id}/edit")
    public String edit(@PathVariable("id") Long id, Model model){
        ArticleEntity editEntity = articleRepository.findById(id).orElse(null);
        model.addAttribute("editItem",editEntity);
        return "/article/edit";
    }

    @PostMapping("/update")
    public String update(ArticleDTO form){
        ArticleEntity editEntity = form.toEntity();
        articleRepository.save(editEntity);
        return "redirect:/articles/" + editEntity.getId();
    }

//    @PostMapping("/update")
//    public String update(@RequestParam("editId") Long id, ArticleDTO dto, RedirectAttributes ra){
//        ArticleEntity an = dto.toEntity();
//        ArticleEntity result = articleRepository.save(an);
//        ra.addFlashAttribute("update",result);
//        return "redirect:/articles/" + result.getId();
//    }

}
