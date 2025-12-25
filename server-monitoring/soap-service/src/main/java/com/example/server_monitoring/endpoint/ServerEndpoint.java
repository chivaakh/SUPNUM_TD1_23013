package com.example.server_monitoring.endpoint;

import com.example.server_monitoring.*;
import com.example.server_monitoring.service.ServerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import java.util.List;

@Endpoint
public class ServerEndpoint {
    
    private static final String NAMESPACE_URI = "http://example.com/server-monitoring";
    
    @Autowired
    private ServerService serverService;
    
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "createServerRequest")
    @ResponsePayload
    public CreateServerResponse createServer(@RequestPayload CreateServerRequest request) {
        com.example.server_monitoring.model.Server server = new com.example.server_monitoring.model.Server();
        server.setName(request.getName());
        server.setIpAddress(request.getIpAddress());
        
        com.example.server_monitoring.model.Server createdServer = serverService.createServer(server);
        
        CreateServerResponse response = new CreateServerResponse();
        Server soapServer = mapToSoapServer(createdServer);
        response.setServer(soapServer);
        
        return response;
    }
    
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "listServersRequest")
    @ResponsePayload
    public ListServersResponse listServers(@RequestPayload ListServersRequest request) {
        List<com.example.server_monitoring.model.Server> servers = serverService.listServers();
        
        ListServersResponse response = new ListServersResponse();
        for (com.example.server_monitoring.model.Server server : servers) {
            response.getServers().add(mapToSoapServer(server));
        }
        
        return response;
    }
    
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getServerByIdRequest")
    @ResponsePayload
    public GetServerByIdResponse getServerById(@RequestPayload GetServerByIdRequest request) {
        com.example.server_monitoring.model.Server server = serverService.getServerById(request.getId());
        
        GetServerByIdResponse response = new GetServerByIdResponse();
        response.setServer(mapToSoapServer(server));
        
        return response;
    }
    
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "renameServerRequest")
    @ResponsePayload
    public RenameServerResponse renameServer(@RequestPayload RenameServerRequest request) {
        com.example.server_monitoring.model.Server server = serverService.renameServer(request.getId(), request.getNewName());
        
        RenameServerResponse response = new RenameServerResponse();
        response.setServer(mapToSoapServer(server));
        
        return response;
    }
    
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getServerStatusRequest")
    @ResponsePayload
    public GetServerStatusResponse getServerStatus(@RequestPayload GetServerStatusRequest request) {
        Boolean status = serverService.getServerStatus(request.getId());
        
        GetServerStatusResponse response = new GetServerStatusResponse();
        response.setStatus(status);
        
        return response;
    }
    
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "startServerRequest")
    @ResponsePayload
    public StartServerResponse startServer(@RequestPayload StartServerRequest request) {
        com.example.server_monitoring.model.Server server = serverService.startServer(request.getId());
        
        StartServerResponse response = new StartServerResponse();
        response.setServer(mapToSoapServer(server));
        
        return response;
    }
    
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "stopServerRequest")
    @ResponsePayload
    public StopServerResponse stopServer(@RequestPayload StopServerRequest request) {
        com.example.server_monitoring.model.Server server = serverService.stopServer(request.getId());
        
        StopServerResponse response = new StopServerResponse();
        response.setServer(mapToSoapServer(server));
        
        return response;
    }
    
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "deleteServerRequest")
    @ResponsePayload
    public DeleteServerResponse deleteServer(@RequestPayload DeleteServerRequest request) {
        serverService.deleteServer(request.getId());
        
        DeleteServerResponse response = new DeleteServerResponse();
        response.setMessage("Serveur supprimé avec succès");
        
        return response;
    }
    
    // Méthode utilitaire pour mapper Server JPA vers Server SOAP
    private Server mapToSoapServer(com.example.server_monitoring.model.Server jpaServer) {
        Server soapServer = new Server();
        soapServer.setId(jpaServer.getId());
        soapServer.setName(jpaServer.getName());
        soapServer.setIpAddress(jpaServer.getIpAddress());
        soapServer.setStatus(jpaServer.getStatus());
        return soapServer;
    }
}