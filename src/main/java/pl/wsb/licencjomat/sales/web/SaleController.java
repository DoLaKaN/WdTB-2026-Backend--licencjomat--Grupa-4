package pl.wsb.licencjomat.sales.web;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import pl.wsb.licencjomat.sales.application.SaleService;
import pl.wsb.licencjomat.sales.dto.NewSaleRequestDTO;
import pl.wsb.licencjomat.sales.dto.SaleResponseDTO;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/sales")
public class SaleController {

    private final SaleService service;

    public SaleController(SaleService service) {
        this.service = service;
    }

    @GetMapping
    public List<SaleResponseDTO> all() {
        return service.all();
    }

    @PostMapping
    public ResponseEntity<SaleResponseDTO> create(@Valid @RequestBody NewSaleRequestDTO request) {
        SaleResponseDTO saved = service.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequestUri()
                .path("/{id}").buildAndExpand(saved.getId()).toUri();
        return ResponseEntity.created(location).body(saved);
    }
}
