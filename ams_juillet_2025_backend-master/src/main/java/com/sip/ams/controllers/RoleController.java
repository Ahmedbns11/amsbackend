package com.sip.ams.controllers;

import com.sip.ams.entities.ERole;
import com.sip.ams.entities.Role;
import com.sip.ams.services.RoleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/roles")
@Tag(name = "Roles", description = "API pour la gestion des rôles utilisateurs")
public class RoleController {

    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    @Operation(summary = "Lister tous les rôles", description = "Retourne la liste complète des rôles disponibles dans le système")
    @GetMapping
    public ResponseEntity<List<Role>> getAllRoles() {
        return ResponseEntity.ok(roleService.getAllRoles());
    }

    @Operation(summary = "Obtenir un rôle par son nom", description = "Cherche un rôle via son nom (SUPER_ADMIN, ADMIN, USER)")
    @GetMapping("/{roleName}")
    public ResponseEntity<Role> getRoleByName(
            @Parameter(description = "Nom du rôle (SUPER_ADMIN, ADMIN, USER)", example = "ADMIN")
            @PathVariable String roleName) {
        try {
            ERole eRole = ERole.valueOf(roleName.toUpperCase());
            return roleService.findByName(eRole)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(null); // Si nom invalide
        }
    }

    @Operation(summary = "Créer un nouveau rôle", description = "Ajoute un rôle dans la base de données")
    @PostMapping
    public ResponseEntity<Role> createRole(
            @Parameter(description = "Objet Role à créer", required = true)
            @RequestBody Role role) {
        return ResponseEntity.ok(roleService.saveRole(role));
    }
}
