package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/")
class MainController {

    @Autowired
    private BrowserRepository browserRepository;

    @GetMapping("/browser/all")
    public @ResponseBody Iterable<Browser> getAllBrowsers()
    {
        return browserRepository.findAll();
    }

    @PatchMapping(path="/browser/add")
    public @ResponseBody String addnewBrowser(@requestParam integer bid, @requestParam string name){
        Browser browser = new Browser();
        browser.setBid();
    }

    @GetMapping(path="/")
    public String index()
    {
        return "index";
    }
}
