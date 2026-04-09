package com.epm.produtos.service;

import com.epm.produtos.model.ProdutoModel;
import com.epm.produtos.repository.ProdutorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    @Autowired
    private ProdutorRepository produtoRepository;

    public ProdutoModel criarProduto(ProdutoModel produtoModel){
        return produtoRepository.save(produtoModel);
    }

    public List<ProdutoModel> findAll(){
        return produtoRepository.findAll();
    }

    public ProdutoModel buscarProdutoPorId(Long id){
        return produtoRepository.findById(id).get();
    }

    public void deletarProduto(Long id){
        produtoRepository.deleteById(id);
    }

    public ProdutoModel atualizarProdutoPorId(Long id, ProdutoModel produtoModel){
        ProdutoModel produto = produtoRepository.findById(id).get();
        produto.setNome(produtoModel.getNome());
        produto.setDescricao(produtoModel.getDescricao());
        produto.setPreco(produtoModel.getPreco());
        produto.setStatus(produtoModel.getStatus());
        return produtoRepository.save(produto);
    }

}
