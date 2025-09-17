package sang.com.bt6.spec;

import sang.com.bt6.entity.Video;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

public class VideoSpecs {
    public static Specification<Video> search(String q) {
        return (root, query, cb) -> {
            if (q == null || q.isBlank()) return cb.conjunction();
            String like = "%" + q.toLowerCase() + "%";
            var category = root.join("category", JoinType.LEFT);
            var owner = root.join("owner", JoinType.LEFT);
            Predicate p1 = cb.like(cb.lower(root.get("title")), like);
            Predicate p2 = cb.like(cb.lower(root.get("description")), like);
            Predicate p3 = cb.like(cb.lower(root.get("url")), like);
            Predicate p4 = cb.like(cb.lower(category.get("name")), like);
            Predicate p5 = cb.like(cb.lower(owner.get("username")), like);
            return cb.or(p1, p2, p3, p4, p5);
        };
    }
}
