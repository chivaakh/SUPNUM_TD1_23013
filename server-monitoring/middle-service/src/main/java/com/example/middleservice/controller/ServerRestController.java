package com.example.middleservice.controller;

import com.example.middleservice.client.SoapClientService;
import com.example.middleservice.dto.ServerDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/servers")
@Tag(name = "Server Management", description = "REST API for server management (consumes SOAP)")
public class ServerRestController {

    @Autowired
    private SoapClientService soapClient;

    @PostMapping
    @Operation(summary = "Create a new server")
    public ResponseEntity<ServerDTO> createServer(@RequestBody ServerDTO serverDTO) {
        ServerDTO createdServer = soapClient.createServer(serverDTO);
        return ResponseEntity.ok(createdServer);
    }

    @GetMapping
    @Operation(summary = "List all servers")
    public ResponseEntity<List<ServerDTO>> listServers() {
        List<ServerDTO> servers = soapClient.listServers();
        return ResponseEntity.ok(servers);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get server by ID")
    public ResponseEntity<ServerDTO> getServerById(@PathVariable Long id) {
        ServerDTO server = soapClient.getServerById(id);
        return ResponseEntity.ok(server);
    }

    @GetMapping("/{id}/status")
    @Operation(summary = "Get server status")
    public ResponseEntity<Boolean> getServerStatus(@PathVariable Long id) {
        Boolean status = soapClient.getServerStatus(id);
        return ResponseEntity.ok(status);
    }

    @PutMapping("/{id}/rename")
    @Operation(summary = "Rename a server")
    public ResponseEntity<ServerDTO> renameServer(
            @PathVariable Long id, 
            @RequestParam String newName) {
        ServerDTO updatedServer = soapClient.renameServer(id, newName);
        return ResponseEntity.ok(updatedServer);
    }

    @PutMapping("/{id}/start")
    @Operation(summary = "Start a server")
    public ResponseEntity<ServerDTO> startServer(@PathVariable Long id) {
        ServerDTO server = soapClient.startServer(id);
        return ResponseEntity.ok(server);
    }

    @PutMapping("/{id}/stop")
    @Operation(summary = "Stop a server")
    public ResponseEntity<ServerDTO> stopServer(@PathVariable Long id) {
        ServerDTO server = soapClient.stopServer(id);
        return ResponseEntity.ok(server);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a server")
    public ResponseEntity<String> deleteServer(@PathVariable Long id) {
        String message = soapClient.deleteServer(id);
        return ResponseEntity.ok(message);
    }
}