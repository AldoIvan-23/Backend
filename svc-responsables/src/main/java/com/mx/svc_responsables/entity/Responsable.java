package com.mx.svc_responsables.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Entity
@Table(name = "RESPONSABLES")
@Data
public class Responsable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String nombre;

    @NotBlank
    private String relacion;

    @Pattern(regexp = "^[0-9]+$", message = "El teléfono debe contener solo números.")
    private String telefono;

    @Email
    private String email;
}
