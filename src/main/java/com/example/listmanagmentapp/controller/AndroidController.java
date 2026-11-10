package com.example.listmanagmentapp.controller;

import com.example.listmanagmentapp.config.DbRepository;
import com.example.listmanagmentapp.service.ListsCreationOrganizerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/android")
@RestController
public class AndroidController {

    private final DbRepository dbRepository;
    private final ListsCreationOrganizerService listsCreationOrganizerService;

    public AndroidController(DbRepository dbRepository,  ListsCreationOrganizerService listsCreationOrganizerService) {
        this.dbRepository = dbRepository;
        this.listsCreationOrganizerService = listsCreationOrganizerService;
    }

    @GetMapping("/getAllRecords")
    public ResponseEntity<?> getAllRecords() {
        try {
            return ResponseEntity.ok(dbRepository.readJson());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Błąd: "  + e.getMessage());
        }
    }

    @GetMapping("/getJsonByID")
    public ResponseEntity<?> getJsonByID(@RequestParam String nrZleceniaiPudla) {
        try {
            return ResponseEntity.ok(dbRepository.getJsonByID(nrZleceniaiPudla));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Błąd: " + e.getMessage());
        }
    }

    @GetMapping("/createLists")
    public ResponseEntity<?> createLists() {
        try {
            if (dbRepository.dbRecordsCount() > 0) {
                listsCreationOrganizerService.createLists();
                dbRepository.deleteZatwierdzone();
                return ResponseEntity.ok("Utworzono liste");
            }
            else
                return ResponseEntity.ok("Brak pozycji w bazie danych!");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Błąd: " + e.getMessage());
        }
    }

    @PostMapping("addJsonFromAndroid")
    public ResponseEntity<?> addJsonFromAndroid(@RequestBody String json) {
        try {
            dbRepository.addJsonFromAndroid(json);
            return ResponseEntity.ok("Dodano pozycje");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Błąd: "  + e.getMessage());
        }
    }

    @PostMapping("/addPDFRecords")
    public ResponseEntity<?> addPDFRecords() {
        try {
            dbRepository.addRecordsFromPDF();
            return ResponseEntity.ok("Dodano pozycje");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Błąd: "  + e.getMessage());
        }
    }

    @PostMapping("/addJson")
    public ResponseEntity<?> addJson(@RequestBody String json) {
        try {
            dbRepository.addJson(json);
            return ResponseEntity.ok("Dodano Json");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Błąd: "  + e.getMessage());
        }
    }

    @PutMapping("/updateRecords")
    public ResponseEntity<?> updateRecords(@RequestBody String json) {
        try {
            dbRepository.updateRecords(json);
            return ResponseEntity.ok("Zaktualizowano pozycje");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Błąd: " + e.getMessage());
        }
    }

    @DeleteMapping("/deleteRecords")
    public ResponseEntity<?> deleteRecords(@RequestBody String json) {
        try {
            dbRepository.deleteRecords(json);
            return ResponseEntity.ok("Usunięto pozycje");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Błąd: " + e.getMessage());
        }
    }

    @DeleteMapping("/usun")
    public ResponseEntity<?> deleteAll() {
        try {
            dbRepository.deleteAll();
            return ResponseEntity.ok("Usunięto wszystkie wpisy");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Błąd: " + e.getMessage());
        }
    }

    @DeleteMapping("/usun/{id}")
    public ResponseEntity<?> deleteById(@PathVariable String id) {
        try {
            dbRepository.deleteOne(id);
            return ResponseEntity.ok("Usunięto wpis");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Błąd: " + e.getMessage());
        }
    }
}
