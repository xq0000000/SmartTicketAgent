package cn.wang.boot.smart.vector;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * pg
 */
@Repository
public class VectorRepository {

    private final JdbcTemplate jdbcTemplate;

    public VectorRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

//    public void save(Long ticketId, String content, float[] embedding) {
//        jdbcTemplate.update(
//                "INSERT INTO ticket_vector(ticket_id, content, embedding) VALUES (?, ?, ?::vector)",
//                ticketId, content, toVector(embedding)
//        );
//    }
//
//    public List<String> search(float[] queryVector, int topK) {
//        String vector = toVector(queryVector);
//        return jdbcTemplate.query(
//                """
//                SELECT content
//                FROM ticket_vector
//                ORDER BY embedding <=> ?::vector
//                LIMIT ?
//                """,
//                ps -> {
//                    ps.setString(1, vector);
//                    ps.setInt(2, topK);
//                },
//                (rs, i) -> rs.getString("content")
//        );
//    }
//
//    private String toVector(float[] v) {
//        return Arrays.stream(v)
//                .mapToObj(String::valueOf)
//                .collect(Collectors.joining(",", "[", "]"));
//    }
}
