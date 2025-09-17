package sang.com.bt6.spec;

import sang.com.bt6.entity.User;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

public class UserSpecs {
    public static Specification<User> search(String q) {
        return (root, query, cb) -> {
            if (q == null || q.isBlank()) return cb.conjunction();
            String like = "%" + q.toLowerCase() + "%";
            Predicate p1 = cb.like(cb.lower(root.get("username")), like);
            Predicate p2 = cb.like(cb.lower(root.get("fullName")), like);
            Predicate p3 = cb.like(cb.lower(root.get("role")), like);
            return cb.or(p1, p2, p3);
        };
    }
}
