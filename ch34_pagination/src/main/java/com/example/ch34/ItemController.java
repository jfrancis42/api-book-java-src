package com.example.ch34;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/items")
public class ItemController {
    private final ItemRepository items;
    public ItemController(ItemRepository items) { this.items = items; }
    @GetMapping
    public ResponseEntity<List<String>> list(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(name = "per_page", defaultValue = "10") int perPage) {
        var pageable = PageRequest.of(page - 1, Math.min(perPage, 100), Sort.by("name"));
        var result = items.findAll(pageable);
        var headers = new HttpHeaders();
        if (result.hasNext()) {
            headers.set("Link", "<http://localhost/items?page=" + (page+1) + ">; rel=\"next\"");
        }
        headers.set("X-Total-Count", String.valueOf(result.getTotalElements()));
        return ResponseEntity.ok().headers(headers).body(result.getContent().stream().map(Item::getName).toList());
    }
}
