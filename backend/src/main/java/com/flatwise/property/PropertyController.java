package com.flatwise.property;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/properties")
public class PropertyController { private final PropertyRepository repo; public PropertyController(PropertyRepository repo){this.repo=repo;} @GetMapping public List<Property> all(){return repo.findByActiveTrueOrderByIdAsc();} }
