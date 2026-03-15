package com.examly.toystore.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.toystore.model.Toy;
import com.examly.toystore.service.ToyService;

@RestController
@RequestMapping("/toys")

public class ToyController {

@Autowired
private ToyService toyService;

@GetMapping
public List<Toy> getAllToys() {
    return toyService.getAllToys();
}

@GetMapping("/{id}")
public ResponseEntity<Toy> getToyById(@PathVariable Long id) {
    Optional<Toy> toy=toyService.getToyById(id);
    return toy.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());

}

@PostMapping
public ResponseEntity<Toy> createToy(@RequestBody Toy toy) {
    Toy savedToy = toyService.saveToy(toy);
    return ResponseEntity.status(201).body(savedToy);
}

@PutMapping("/{id}")
public ResponseEntity<Toy> updateToy(@PathVariable Long id, @RequestBody Toy toy) {
    Toy updatedToy= toyService.updateToy(id, toy);
    return updatedToy != null ? ResponseEntity.ok(updatedToy) : ResponseEntity.notFound().build();
}

@DeleteMapping("/{id}")
public ResponseEntity<String> deleteToy(@PathVariable Long id) {
    if(toyService.deleteToy(id)) {
        return ResponseEntity.noContent().build();
    }
    return ResponseEntity.status(404).body("Toy not found");
}

@GetMapping("/checkEmpty")
public ResponseEntity<String> checkIfToylistIsEmpty() {
    if(toyService.isToyListEmpty()) {
        return ResponseEntity.noContent().build();
    }
    return ResponseEntity.ok("Toy list is not empty");
}

@GetMapping("/category/{categoryId}")

public List<Toy> getToysByCategory(@PathVariable Long categoryId) {
    return toyService.getToysByCategory(categoryId);
}
}
