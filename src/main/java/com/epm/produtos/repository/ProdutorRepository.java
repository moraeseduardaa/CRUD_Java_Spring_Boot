package com.epm.produtos.repository;

import com.epm.produtos.model.ProdutoModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutorRepository extends JpaRepository<ProdutoModel, Long> {
}
