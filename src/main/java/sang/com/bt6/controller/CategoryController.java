package sang.com.bt6.web;

import sang.com.bt6.entity.Category;
import sang.com.bt6.repo.CategoryRepository;
import sang.com.bt6.spec.CategorySpecs;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryRepository repo;

    public CategoryController(CategoryRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public Page<Category> list(@RequestParam(required = false) String q, Pageable pageable) {
        Specification<Category> spec = CategorySpecs.search(q);
        return repo.findAll(spec, pageable);
    }

    @GetMapping("/{id}")
    public Category get(@PathVariable Long id) {
        return repo.findById(id).orElseThrow();
    }

    @PostMapping
    public Category create(@Valid @RequestBody Category c) {
        c.setId(null);
        return repo.save(c);
    }

    @PutMapping("/{id}")
    public Category update(@PathVariable Long id, @Valid @RequestBody Category c) {
        Category db = repo.findById(id).orElseThrow();
        db.setName(c.getName());
        db.setDescription(c.getDescription());
        db.setCreatedBy(c.getCreatedBy()); // gửi {"createdBy":{"id":...}} nếu muốn set người tạo
        return repo.save(db);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}
