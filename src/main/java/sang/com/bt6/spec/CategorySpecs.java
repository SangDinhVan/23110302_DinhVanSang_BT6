package sang.com.bt6.spec;

import sang.com.bt6.entity.Category;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

public class CategorySpecs {
    public static Specification<Category> search(String q) {
        return (root, query, cb) -> {
            if (q == null || q.isBlank()) return cb.conjunction();
            String like = "%" + q.toLowerCase() + "%";
            var createdBy = root.join("createdBy", JoinType.LEFT);
            Predicate p1 = cb.like(cb.lower(root.get("name")), like);
            Predicate p2 = cb.like(cb.lower(root.get("description")), like);
            Predicate p3 = cb.like(cb.lower(createdBy.get("username")), like);
            return cb.or(p1, p2, p3);
        };
    }
}
