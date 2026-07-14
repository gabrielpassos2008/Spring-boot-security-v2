package com.gabriel.Spring_boot_security_v2.controller;

import com.gabriel.Spring_boot_security_v2.dto.produto.ProdutoCreateDTO;
import com.gabriel.Spring_boot_security_v2.dto.produto.ProdutoResponseDTO;
import com.gabriel.Spring_boot_security_v2.model.Produto;
import com.gabriel.Spring_boot_security_v2.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produto")
public class ProdutoController {

    @Autowired
    private ProdutoRepository repository;

    @PostMapping("/criarProduto")
    public ResponseEntity<ProdutoResponseDTO> postCriarProduto(@RequestBody ProdutoCreateDTO dto){
        Produto novoProduto = new Produto();

        novoProduto.setNome(dto.nome());
        novoProduto.setValor(dto.valor());
        this.repository.save(novoProduto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ProdutoResponseDTO(novoProduto.getId()
                                            , novoProduto.getNome()
                                            , novoProduto.getValor()));
    }

    @GetMapping("/listarProdutos")
    public ResponseEntity<List<ProdutoResponseDTO>> getListarProdutos(){
        List<ProdutoResponseDTO> listaProdutos = this.repository.findAll().stream().map(ProdutoResponseDTO::new).toList();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(listaProdutos);
    }

}
