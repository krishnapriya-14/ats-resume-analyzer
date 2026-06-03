package com.resume.resume.analyzer.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.resume.resume.analyzer.model.AnalysisResult;
import com.resume.resume.analyzer.service.ResumeAnalyzerService;

@Controller
public class HomeController {

    @Autowired
    private ResumeAnalyzerService service;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @PostMapping("/analyze")
    public String analyze(
            @RequestParam String resume,
            @RequestParam String jobDescription,
            Model model) {

        AnalysisResult result =
                service.analyze(
                        resume,
                        jobDescription);

        model.addAttribute(
                "result",
                result);

        return "index";
    }
}