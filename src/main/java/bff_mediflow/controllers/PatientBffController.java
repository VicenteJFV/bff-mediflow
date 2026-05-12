package bff_mediflow.controllers;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/bff")
@CrossOrigin(origins = "http://localhost:5173") // Permite que tu React local se conecte
public class PatientBffController {

    @GetMapping("/patients")
    public List<Map<String, Object>> getPatientsSummary() {
        // Por ahora, el BFF devuelve datos mockeados.
        // En el siguiente paso, haremos que el BFF le pida esto al Microservicio HCE.
        return List.of(
                Map.of("id", 1, "name", "Ana Silva", "lastVisit", "2025-10-12"),
                Map.of("id", 2, "name", "Carlos Gomez", "lastVisit", "2025-11-05"),
                Map.of("id", 3, "name", "Laura Perez", "lastVisit", "2026-01-20"),
                Map.of("id", 4, "name", "Vicente Farías", "lastVisit", "2026-01-20"));
    }
}
