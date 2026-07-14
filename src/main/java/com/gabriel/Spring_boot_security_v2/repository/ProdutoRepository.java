package com.gabriel.Spring_boot_security_v2.repository;

import com.gabriel.Spring_boot_security_v2.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto,Long> {
}
