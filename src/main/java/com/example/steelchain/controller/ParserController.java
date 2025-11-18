package com.example.steelchain.controller;

import com.example.steelchain.model.FieldParseResult;
import com.example.steelchain.service.MessageParserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class ParserController {

    private final MessageParserService parserService;

    public ParserController(MessageParserService parserService) {
        this.parserService = parserService;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("layoutSpec", sampleLayout());
        model.addAttribute("rawData", "TX0001234520231118HONG GIL DONG       0000");
        model.addAttribute("results", List.of());
        return "index";
    }

    @PostMapping("/parse")
    public String parse(@ModelAttribute("layoutSpec") String layoutSpec,
                        @ModelAttribute("rawData") String rawData,
                        Model model) {
        List<FieldParseResult> results = parserService.parseMessage(layoutSpec, rawData);
        model.addAttribute("layoutSpec", layoutSpec);
        model.addAttribute("rawData", rawData);
        model.addAttribute("results", results);
        model.addAttribute("hasResult", !results.isEmpty());
        model.addAttribute("totalLength", results.stream().mapToInt(r -> r.getSpec().length()).sum());
        return "index";
    }

    private String sampleLayout() {
        return String.join("\n",
                "전문ID, 10",
                "전송일자, 8",
                "고객명, 20",
                "응답코드, 4");
    }
}
