package com.example.consumerservice.client;

import com.example.consumerservice.dto.ServerDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class MiddleServiceClient {

    @Autowired
    private RestTemplate restTemplate;

    @Value("${middle.service.url}")
    private String baseUrl;

    // Créer un serveur
    public ServerDTO createServer(ServerDTO serverDTO) {
        return restTemplate.postForObject(baseUrl, serverDTO, ServerDTO.class);
    }

    // Lister tous les serveurs
    public List<ServerDTO> getAllServers() {
        ResponseEntity<List<ServerDTO>> response = restTemplate.exchange(
            baseUrl,
            HttpMethod.GET,
            null,
            new ParameterizedTypeReference<List<ServerDTO>>() {}
        );
        return response.getBody();
    }

    // Récupérer un serveur par ID
    public ServerDTO getServerById(Long id) {
        String url = baseUrl + "/" + id;
        return restTemplate.getForObject(url, ServerDTO.class);
    }

    // Obtenir le statut d'un serveur
    public Boolean getServerStatus(Long id) {
        String url = baseUrl + "/" + id + "/status";
        return restTemplate.getForObject(url, Boolean.class);
    }

    // Renommer un serveur
    public ServerDTO renameServer(Long id, String newName) {
        String url = baseUrl + "/" + id + "/rename?newName=" + newName;
        return restTemplate.exchange(url, HttpMethod.PUT, null, ServerDTO.class).getBody();
    }

    // Démarrer un serveur
    public ServerDTO startServer(Long id) {
        String url = baseUrl + "/" + id + "/start";
        return restTemplate.exchange(url, HttpMethod.PUT, null, ServerDTO.class).getBody();
    }

    // Arrêter un serveur
    public ServerDTO stopServer(Long id) {
        String url = baseUrl + "/" + id + "/stop";
        return restTemplate.exchange(url, HttpMethod.PUT, null, ServerDTO.class).getBody();
    }

    // Supprimer un serveur
    public String deleteServer(Long id) {
        String url = baseUrl + "/" + id;
        return restTemplate.exchange(url, HttpMethod.DELETE, null, String.class).getBody();
    }
}