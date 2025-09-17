package sang.com.bt6.web;

import sang.com.bt6.entity.Video;
import sang.com.bt6.repo.VideoRepository;
import sang.com.bt6.spec.VideoSpecs;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/videos")
public class VideoController {

    private final VideoRepository repo;

    public VideoController(VideoRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public Page<Video> list(@RequestParam(required = false) String q, Pageable pageable) {
        Specification<Video> spec = VideoSpecs.search(q);
        return repo.findAll(spec, pageable);
    }

    @GetMapping("/{id}")
    public Video get(@PathVariable Long id) {
        return repo.findById(id).orElseThrow();
    }

    @PostMapping
    public Video create(@Valid @RequestBody Video v) {
        v.setId(null);
        return repo.save(v);
    }

    @PutMapping("/{id}")
    public Video update(@PathVariable Long id, @Valid @RequestBody Video v) {
        Video db = repo.findById(id).orElseThrow();
        db.setTitle(v.getTitle());
        db.setDescription(v.getDescription());
        db.setUrl(v.getUrl());
        db.setCategory(v.getCategory()); // {"category":{"id":...}}
        db.setOwner(v.getOwner());       // {"owner":{"id":...}}
        db.setPublishedAt(v.getPublishedAt());
        return repo.save(db);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}
