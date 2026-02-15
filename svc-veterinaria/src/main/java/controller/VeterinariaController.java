package controller;

import client.ClientesClient;
import entity.Veterinaria;
import repository.VeterinariaRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/veterinaria")
public class VeterinariaController {

    private final VeterinariaRepository repo;
    private final ClientesClient clientesClient;

    public VeterinariaController(VeterinariaRepository repo, ClientesClient clientesClient) {
        this.repo = repo;
        this.clientesClient = clientesClient;
    }

    @GetMapping
    public List<Veterinaria> listar() {
        return repo.findAll();
    }

    @PostMapping
    public ResponseEntity<Veterinaria> crear(@Valid @RequestBody Veterinaria v) {
        Veterinaria nueva = repo.save(v);
        return ResponseEntity.status(HttpStatus.CREATED).body(nueva);
    }

    @GetMapping("/clientes")
    public ResponseEntity<?> obtenerClientes() {
        try {
            return ResponseEntity.ok(clientesClient.obtenerTodos());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                    .body("El servicio de clientes no está disponible.");
        }
    }
}