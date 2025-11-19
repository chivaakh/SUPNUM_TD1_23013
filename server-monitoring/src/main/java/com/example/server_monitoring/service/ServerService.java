package com.example.server_monitoring.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.server_monitoring.model.Server;
import com.example.server_monitoring.repository.ServerRepository;

@Service
public class ServerService {
    
    @Autowired
    private ServerRepository serverRepository;
    
    // Créer un serveur
    public Server createServer(Server server) {
        server.setStatus(false);
        return serverRepository.save(server);
    }
    
    // Lister tous les serveurs
    public List<Server> listServers() {
        return serverRepository.findAll();
    }
    
    // Récupérer un serveur par ID
    public Server getServerById(Long id) {
        return serverRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Serveur non trouvé avec l'ID: " + id));
    }
    
    // Renommer un serveur
    public Server renameServer(Long id, String newName) {
        Server server = getServerById(id);
        server.setName(newName);
        return serverRepository.save(server);
    }
    
    // Récupérer le statut d'un serveur
    public Boolean getServerStatus(Long id) {
        Server server = getServerById(id);
        return server.getStatus();
    }
    
    // Démarrer un serveur
    public Server startServer(Long id) {
        Server server = getServerById(id);
        server.setStatus(true);
        return serverRepository.save(server);
    }
    
    // Arrêter un serveur
    public Server stopServer(Long id) {
        Server server = getServerById(id);
        server.setStatus(false);
        return serverRepository.save(server);
    }
    
    // Supprimer un serveur
    public void deleteServer(Long id) {
        Server server = getServerById(id);
        if (server.getStatus()) {
            throw new RuntimeException("Impossible de supprimer un serveur en cours d'exécution");
        }
        serverRepository.delete(server);
    }
}