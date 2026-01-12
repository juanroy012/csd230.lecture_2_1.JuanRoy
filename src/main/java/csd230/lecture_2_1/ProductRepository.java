package csd230.lecture_2_1;

import module java.base;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
    Product findFirstByName(String name);

    List<Product> findAllByName(String name);
}