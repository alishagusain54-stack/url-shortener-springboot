package com.reshu.urlshortener;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Controller
public class UrlController {

    @Autowired
    private UrlRepository urlRepository;

    @GetMapping("/")
    public String home(Model model) {

        List<Url> urls = urlRepository.findAll();
        model.addAttribute("urls", urls);

        return "index";
    }

    @PostMapping("/shorten")
    public String shorten(@RequestParam String originalUrl) {

        Url url = new Url();

        url.setOriginalUrl(originalUrl);

        String shortCode = UUID.randomUUID()
                .toString()
                .substring(0, 6);

        url.setShortCode(shortCode);

        url.setClickCount(0);

        urlRepository.save(url);

        return "redirect:/";
    }

    @GetMapping("/go/{code}")
    public String redirect(@PathVariable String code) {

        Url url = urlRepository.findByShortCode(code);

        if (url != null) {

            url.setClickCount(url.getClickCount() + 1);

            urlRepository.save(url);

            return "redirect:" + url.getOriginalUrl();
        }

        return "redirect:/";
    }
}