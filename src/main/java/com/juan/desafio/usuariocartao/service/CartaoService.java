package com.juan.desafio.usuariocartao.service;

import com.juan.desafio.usuariocartao.entity.Cartao;
import com.juan.desafio.usuariocartao.entity.Usuario;
import com.juan.desafio.usuariocartao.repository.CartaoRepository;
import com.juan.desafio.usuariocartao.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartaoService {

    private final CartaoRepository cartaoRepository;
    private final UsuarioRepository usuarioRepository;

    public CartaoService(CartaoRepository cartaoRepository, UsuarioRepository usuarioRepository) {
        this.cartaoRepository = cartaoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public Cartao criarCartao(Long usuarioId, Cartao cartao) {
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        cartao.setUsuario(usuario);
        cartao.setStatus(true); // inicia ativo

        return cartaoRepository.save(cartao);
    }

    public List<Cartao> listarPorUsuario(Long usuarioId) {
        return cartaoRepository.findByUsuarioId(usuarioId);
    }

    public void removerCartao(Long cartaoId) {
        cartaoRepository.deleteById(cartaoId);
    }

    public Cartao alterarStatus(Long cartaoId) {
        Cartao cartao = cartaoRepository.findById(cartaoId)
                .orElseThrow(() -> new RuntimeException("Cartão não encontrado"));

        cartao.setStatus(!cartao.getStatus());

        return cartaoRepository.save(cartao);
    }
}
