package com.projetoUdemy.produtosAPI.repository;

import com.projetoUdemy.produtosAPI.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, String > {

}
