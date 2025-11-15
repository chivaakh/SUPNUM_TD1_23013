package com.example.server_monitoring.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.server_monitoring.model.Server;
import com.example.server_monitoring.service.ServerService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/servers")
@Tag(name = "Server Management", description = "API pour la gestion des serveurs")
public class ServerController {
    
    @Autowired
    private ServerService serverService;
    
    @PostMapping
    @Operation(summary = "Créer un nouveau serveur")
    public ResponseEntity<Server> createServer(@Valid @RequestBody Server server) {
        Server createdServer = serverService.createServer(server);
        return new ResponseEntity<>(createdServer, HttpStatus.CREATED);
    }
    
    @GetMapping
    @Operation(summary = "Lister tous les serveurs")
    public ResponseEntity<List<Server>> listServers() {
        List<Server> servers = serverService.listServers();
        return ResponseEntity.ok(servers);
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un serveur par ID")
    public ResponseEntity<Server> getServerById(@PathVariable Long id) {
        Server server = serverService.getServerById(id);
        return ResponseEntity.ok(server);
    }
    
    @PatchMapping("/{id}/rename")
    @Operation(summary = "Renommer un serveur")
    public ResponseEntity<Server> renameServer(@PathVariable Long id, @RequestBody Map<String, String> request) {
        String newName = request.get("name");
        Server server = serverService.renameServer(id, newName);
        return ResponseEntity.ok(server);
    }
    
    @GetMapping("/{id}/status")
    @Operation(summary = "Récupérer le statut d'un serveur")
    public ResponseEntity<Map<String, Object>> getServerStatus(@PathVariable Long id) {
        Boolean status = serverService.getServerStatus(id);
        return ResponseEntity.ok(Map.of(
            "id", id,
            "status", status,
            "statusText", status ? "En cours d'exécution" : "Arrêté"
        ));
    }
    
    @PatchMapping("/{id}/start")
    @Operation(summary = "Démarrer un serveur")
    public ResponseEntity<Server> startServer(@PathVariable Long id) {
        Server server = serverService.startServer(id);
        return ResponseEntity.ok(server);
    }
    
    @PatchMapping("/{id}/stop")
    @Operation(summary = "Arrêter un serveur")
    public ResponseEntity<Server> stopServer(@PathVariable Long id) {
        Server server = serverService.stopServer(id);
        return ResponseEntity.ok(server);
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un serveur")
    public ResponseEntity<Map<String, String>> deleteServer(@PathVariable Long id) {
        serverService.deleteServer(id);
        return ResponseEntity.ok(Map.of("message", "Serveur supprimé avec succès"));
    }
}