package com.Vijay.Client_Hub.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.Vijay.Client_Hub.model.Client;
import com.Vijay.Client_Hub.service.ClientService;

@Controller
@RequestMapping("/clients")
public class ClientController {

    @Autowired
    private ClientService clientService;

  

    // Dashboard
    @GetMapping("/home")
    public String homePage() {
        return "dashboard";
    }

    // Display all clients
    @GetMapping
    public String listClients(Model model) {
        model.addAttribute("clients", clientService.getAllClient());
        return "clients";
    }

    // Open Add Client Page
    @GetMapping("/add")
    public String addClient(Model model) {
        model.addAttribute("client", new Client());
        return "add-client";
    }

    // Save Client
    @PostMapping("/save")
    public String saveClient(@ModelAttribute Client client) {
        clientService.saveClient(client);
        return "redirect:/clients";
    }

    // Open Edit Page
    @GetMapping("/edit/{id}")
    public String editClient(@PathVariable Integer id, Model model) {
        model.addAttribute("client", clientService.getCLientById(id));
        return "update-client";
    }

    // Update Client
    @PostMapping("/update")
    public String updateClient(@ModelAttribute Client client) {
        clientService.updateClient(client, client.getClientid());
        return "redirect:/clients";
    }

    // Delete Client
    @GetMapping("/delete/{id}")
    public String deleteClient(@PathVariable Integer id) {
        clientService.deleteClient(id);
        return "redirect:/clients";
    }
}