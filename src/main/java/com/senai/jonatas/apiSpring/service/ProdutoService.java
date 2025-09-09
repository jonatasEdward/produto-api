package com.senai.jonatas.apiSpring.service;

import com.senai.jonatas.apiSpring.entity.Produto;
import com.senai.jonatas.apiSpring.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    public List<Produto> findAll() {
        return produtoRepository.findAll();
    }

    public Produto findById(Long id) {
        return produtoRepository.findById(id).get();
    }

    public Produto save(Produto produto) {
        return produtoRepository.save(produto);
    }

    public void deleteById(Long id) {
        produtoRepository.deleteById(id);
    }

    public Produto update(Produto produto) throws Exception {

        if (produtoRepository.findById(produto.getId()).isPresent()) {
            return produtoRepository.save(produto);
        } else {
            throw new RuntimeException("ID do produto não encontrado");
        }
    }
}
