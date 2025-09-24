package com.example.project.repository;

import com.example.project.model.Product;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class ProductRepository {

	private final JdbcTemplate jdbcTemplate;
 

	public ProductRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	public List<Product> findAll() {
		return jdbcTemplate.query("SELECT id, name, price, quantity FROM product",
				new BeanPropertyRowMapper<>(Product.class));
	}

	public Optional<Product> findById(Long id) {
		List<Product> results = jdbcTemplate.query(
				"SELECT id, name, price, quantity FROM product WHERE id = ?",
				new BeanPropertyRowMapper<>(Product.class),
				id);
		return results.stream().findFirst();
	}

	public Long create(Product product) {
		String sql = "INSERT INTO product(name, price, quantity) VALUES(?, ?, ?)";
		KeyHolder keyHolder = new GeneratedKeyHolder();
		jdbcTemplate.update(con -> {
			java.sql.PreparedStatement ps = con.prepareStatement(sql, java.sql.Statement.RETURN_GENERATED_KEYS);
			ps.setString(1, product.getName());
			ps.setObject(2, product.getPrice());
			ps.setObject(3, product.getQuantity());
			return ps;
		}, keyHolder);
		Number key = keyHolder.getKey();
		return key == null ? null : key.longValue();
	}

	public int update(Long id, Product product) {
		return jdbcTemplate.update(
				"UPDATE product SET name = ?, price = ?, quantity = ? WHERE id = ?",
				product.getName(), product.getPrice(), product.getQuantity(), id);
	}

	public int delete(Long id) {
		return jdbcTemplate.update("DELETE FROM product WHERE id = ?", id);
	}
}


