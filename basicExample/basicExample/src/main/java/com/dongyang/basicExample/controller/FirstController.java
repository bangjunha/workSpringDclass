package com.dongyang.basicExample.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class FirstController {
    @GetMapping("/")
    public String firstPage(){
        return "index";
    }

    @GetMapping("/hi")
    public String hello(Model mo){
        mo.addAttribute("userName","방준하");
        return "hi";
    }

    @GetMapping("/quote")
    public String quoteMethod(Model model) {
        String[] varQuotes = {
                "삶이 있는 한 희망은 있다.",
                "오늘이 당신의 남은 인생의 첫날이다.",
                "지금 이 순간을 사랑하라.",
                "먼저 자신을 믿어라.",
                "행운은 준비가 기회를 만났을 때 찾아온다."
        };
        int ranNum=(int)(Math.random() * varQuotes.length);
        model.addAttribute("quoteResult",varQuotes[ranNum]);

        return "quote";
    }

}
