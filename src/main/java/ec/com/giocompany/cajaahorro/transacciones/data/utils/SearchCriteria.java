package ec.com.giocompany.cajaahorro.transacciones.data.utils;
import ec.com.giocompany.cajaahorro.transacciones.model.pojo.TransaccionCajaAhorro;
import org.springframework.data.jpa.domain.Specification;

import jakarta.persistence.criteria.*;
import java.util.ArrayList;
import java.util.List;

public class SearchCriteria<T> implements Specification<T> {

    private List<SearchStatement> searchStatements = new ArrayList<>();

    public void add(SearchStatement statement) {
        searchStatements.add(statement);
    }

    @Override
    public Predicate toPredicate(Root<T> root, CriteriaQuery<?> query, CriteriaBuilder builder) {

        // Fetch join para que Ciclo se traiga junto


       // root.fetch("cicloDTO", JoinType.LEFT);
        //query.distinct(true); // Evita duplicados por el join

        // Solo aplicar el fetch si la entidad raíz es TransaccionCajaAhorro
        if (TransaccionCajaAhorro.class.equals(root.getJavaType())) {
            root.fetch("cicloDTO", JoinType.LEFT);
            query.distinct(true); // Evita duplicados por el join
        }

        List<Predicate> predicates = new ArrayList<>();

        for (SearchStatement criteria : searchStatements) {
            Path<?> path = getPath(root, criteria.getKey());

            switch (criteria.getOperation()) {
                case GREATER_THAN:
                    predicates.add(builder.greaterThan(path.as(String.class), criteria.getValue().toString()));
                    break;
                case LESS_THAN:
                    predicates.add(builder.lessThan(path.as(String.class), criteria.getValue().toString()));
                    break;
                case GREATER_THAN_EQUAL:
                    predicates.add(builder.greaterThanOrEqualTo(path.as(String.class), criteria.getValue().toString()));
                    break;
                case LESS_THAN_EQUAL:
                    predicates.add(builder.lessThanOrEqualTo(path.as(String.class), criteria.getValue().toString()));
                    break;
                case NOT_EQUAL:
                    predicates.add(builder.notEqual(path, criteria.getValue()));
                    break;
                case EQUAL:
                    predicates.add(builder.equal(path, criteria.getValue()));
                    break;
                case MATCH:
                    predicates.add(builder.like(builder.lower(path.as(String.class)),
                            "%" + criteria.getValue().toString().toLowerCase() + "%"));
                    break;
                case MATCH_END:
                    predicates.add(builder.like(builder.lower(path.as(String.class)),
                            criteria.getValue().toString().toLowerCase() + "%"));
                    break;
            }
        }
        return builder.and(predicates.toArray(new Predicate[0]));
    }



    @SuppressWarnings("unchecked")
    private Path<?> getPath(From<?, ?> root, String key) {
        String[] parts = key.split("\\.");
        Path<?> path = root;

        for (int i = 0; i < parts.length; i++) {
            String part = parts[i];

            if (i < parts.length - 1) {
                // ⚠️ hacemos join SOLO si no es el último elemento
                path = ((From<?, ?>) path).join(part, JoinType.LEFT);
            } else {
                // último elemento: solo get()
                path = path.get(part);
            }
        }

        return path;
    }
}