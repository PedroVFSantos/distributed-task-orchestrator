package com.orchestrator.service.infrastructure.web;

import com.orchestrator.service.infrastructure.messaging.TaskConsumer;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("metrics", TaskConsumer.metricsHistory);
        return "index";
    }
}