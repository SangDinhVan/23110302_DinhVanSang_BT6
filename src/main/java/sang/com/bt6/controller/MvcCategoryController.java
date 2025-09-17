package sang.com.bt6.controller;

import sang.com.bt6.entity.Category;
import sang.com.bt6.repo.CategoryRepository;
import sang.com.bt6.repo.UserRepository;
import sang.com.bt6.spec.CategorySpecs;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/ui/categories")
public class MvcCategoryController {

    private final CategoryRepository repo;
    private final UserRepository userRepo;

    public MvcCategoryController(CategoryRepository repo, UserRepository userRepo) {
        this.repo = repo;
        this.userRepo = userRepo;
    }

    @GetMapping
    public String list(@RequestParam(required = false) String q,
                       @PageableDefault(size = 10) Pageable pageable,
                       Model model) {
        Specification<Category> spec = CategorySpecs.search(q);
        Page<Category> page = repo.findAll(spec, pageable);
        model.addAttribute("page", page);
        model.addAttribute("q", q);
        return "category/list"; // -> templates/category/list.html
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("category", new Category());
        model.addAttribute("users", userRepo.findAll()); // chọn createdBy (nếu muốn)
        return "category/form"; // -> templates/category/form.html
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("category") Category c,
                         BindingResult br,
                         Model model) {
        if (br.hasErrors()) {
            model.addAttribute("users", userRepo.findAll());
            return "category/form";
        }
        repo.save(c);
        return "redirect:/ui/categories";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        Category c = repo.findById(id).orElseThrow();
        model.addAttribute("category", c);
        model.addAttribute("users", userRepo.findAll());
        return "category/form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("category") Category in,
                         BindingResult br,
                         Model model) {
        if (br.hasErrors()) {
            model.addAttribute("users", userRepo.findAll());
            return "category/form";
        }
        Category db = repo.findById(id).orElseThrow();
        db.setName(in.getName());
        db.setDescription(in.getDescription());
        db.setCreatedBy(in.getCreatedBy());
        repo.save(db);
        return "redirect:/ui/categories";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        repo.deleteById(id);
        return "redirect:/ui/categories";
    }
}
