package com.example.middleservice.client;

import com.example.middleservice.dto.ServerDTO;
import com.example.server_monitoring.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.ws.client.core.WebServiceTemplate;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SoapClientService {

    @Autowired
    private WebServiceTemplate webServiceTemplate;

    // Créer un serveur
    public ServerDTO createServer(ServerDTO serverDTO) {
        CreateServerRequest request = new CreateServerRequest();
        request.setName(serverDTO.getName());
        request.setIpAddress(serverDTO.getIpAddress());

        CreateServerResponse response = (CreateServerResponse) webServiceTemplate.marshalSendAndReceive(request);
        return convertToDTO(response.getServer());
    }

    // Lister tous les serveurs
    public List<ServerDTO> listServers() {
        ListServersRequest request = new ListServersRequest();
        ListServersResponse response = (ListServersResponse) webServiceTemplate.marshalSendAndReceive(request);
        
        return response.getServer().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // Récupérer un serveur par ID
    public ServerDTO getServerById(Long id) {
        GetServerByIdRequest request = new GetServerByIdRequest();
        request.setId(id);

        GetServerByIdResponse response = (GetServerByIdResponse) webServiceTemplate.marshalSendAndReceive(request);
        return convertToDTO(response.getServer());
    }

    // Obtenir le statut d'un serveur
    public Boolean getServerStatus(Long id) {
        GetServerStatusRequest request = new GetServerStatusRequest();
        request.setId(id);

        GetServerStatusResponse response = (GetServerStatusResponse) webServiceTemplate.marshalSendAndReceive(request);
        return response.isStatus();
    }

    // Renommer un serveur
    public ServerDTO renameServer(Long id, String newName) {
        RenameServerRequest request = new RenameServerRequest();
        request.setId(id);
        request.setNewName(newName);

        RenameServerResponse response = (RenameServerResponse) webServiceTemplate.marshalSendAndReceive(request);
        return convertToDTO(response.getServer());
    }

    // Démarrer un serveur
    public ServerDTO startServer(Long id) {
        StartServerRequest request = new StartServerRequest();
        request.setId(id);

        StartServerResponse response = (StartServerResponse) webServiceTemplate.marshalSendAndReceive(request);
        return convertToDTO(response.getServer());
    }

    // Arrêter un serveur
    public ServerDTO stopServer(Long id) {
        StopServerRequest request = new StopServerRequest();
        request.setId(id);

        StopServerResponse response = (StopServerResponse) webServiceTemplate.marshalSendAndReceive(request);
        return convertToDTO(response.getServer());
    }

    // Supprimer un serveur
    public String deleteServer(Long id) {
        DeleteServerRequest request = new DeleteServerRequest();
        request.setId(id);

        DeleteServerResponse response = (DeleteServerResponse) webServiceTemplate.marshalSendAndReceive(request);
        return response.getMessage();
    }

    // Convertir Server SOAP en ServerDTO
    private ServerDTO convertToDTO(com.example.server_monitoring.Server server) {
        ServerDTO dto = new ServerDTO();
        dto.setId(server.getId());
        dto.setName(server.getName());
        dto.setIpAddress(server.getIpAddress());
        dto.setStatus(server.isStatus());
        return dto;
    }
}