package com.example.consumerservice.controller;

import com.example.consumerservice.client.MiddleServiceClient;
import com.example.consumerservice.dto.ServerDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/")
public class ServerConsumerController {

    @Autowired
    private MiddleServiceClient middleServiceClient;

    @GetMapping
    public String index(Model model) {
        List<ServerDTO> servers = middleServiceClient.getAllServers();
        model.addAttribute("servers", servers);
        return "index";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("server", new ServerDTO());
        return "create";
    }

    @PostMapping("/create")
    public String createServer(@ModelAttribute ServerDTO serverDTO) {
        middleServiceClient.createServer(serverDTO);
        return "redirect:/";
    }

    @GetMapping("/start/{id}")
    public String startServer(@PathVariable Long id) {
        middleServiceClient.startServer(id);
        return "redirect:/";
    }

    @GetMapping("/stop/{id}")
    public String stopServer(@PathVariable Long id) {
        middleServiceClient.stopServer(id);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deleteServer(@PathVariable Long id) {
        middleServiceClient.deleteServer(id);
        return "redirect:/";
    }

    // REST endpoints (optionnel pour tests)
    @GetMapping("/api/servers")
    @ResponseBody
    public List<ServerDTO> getAllServers() {
        return middleServiceClient.getAllServers();
    }
}