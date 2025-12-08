package com.petfriends.transporte.repository;

import com.petfriends.transporte.domain.EntregaPedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface EntregaPedidoRepository extends JpaRepository<EntregaPedido, UUID> {
    Optional<EntregaPedido> findByPedidoId(UUID pedidoId);
}

