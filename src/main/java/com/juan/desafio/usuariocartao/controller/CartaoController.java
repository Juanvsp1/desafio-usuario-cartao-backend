package com.juan.desafio.usuariocartao.controller;

import com.juan.desafio.usuariocartao.entity.Cartao;
import com.juan.desafio.usuariocartao.service.CartaoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cartoes")
public class CartaoController {

    private final CartaoService cartaoService;

    public CartaoController(CartaoService cartaoService) {
        this.cartaoService = cartaoService;
    }

    @PostMapping("/usuario/{usuarioId}")
    public ResponseEntity<Cartao> criar(
            @PathVariable Long usuarioId,
            @RequestBody Cartao cartao
    ) {
        return ResponseEntity.ok(cartaoService.criarCartao(usuarioId, cartao));
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<?> listarPorUsuario(@PathVariable Long usuarioId) {
        return ResponseEntity.ok(cartaoService.listarPorUsuario(usuarioId));
    }

    @DeleteMapping("/{cartaoId}")
    public ResponseEntity<Void> remover(@PathVariable Long cartaoId) {
        cartaoService.removerCartao(cartaoId);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{cartaoId}/status")
    public ResponseEntity<Cartao> alterarStatus(@PathVariable Long cartaoId) {
        return ResponseEntity.ok(cartaoService.alterarStatus(cartaoId));
    }
}
