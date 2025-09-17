package sang.com.bt6.web;

import sang.com.bt6.entity.User;
import sang.com.bt6.repo.UserRepository;
import sang.com.bt6.spec.UserSpecs;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserRepository repo;

    public UserController(UserRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public Page<User> list(@RequestParam(required = false) String q, Pageable pageable) {
        Specification<User> spec = UserSpecs.search(q);
        return repo.findAll(spec, pageable);
    }

    @GetMapping("/{id}")
    public User get(@PathVariable Long id) {
        return repo.findById(id).orElseThrow();
    }

    @PostMapping
    public User create(@Valid @RequestBody User u) {
        u.setId(null);
        // KHÔNG mã hoá password vì không dùng security
        return repo.save(u);
    }

    @PutMapping("/{id}")
    public User update(@PathVariable Long id, @Valid @RequestBody User u) {
        User db = repo.findById(id).orElseThrow();
        db.setFullName(u.getFullName());
        db.setRole(u.getRole());
        db.setEnabled(u.isEnabled());
        if (u.getPassword() != null && !u.getPassword().isBlank()) {
            db.setPassword(u.getPassword());
        }
        return repo.save(db);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}
