package com.management.pizzaria.repository;

import com.management.pizzaria.model.ItemPedido;
import com.management.pizzaria.model.pk.ItemPedidoPK;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Note que aqui passamos ItemPedidoPK no lugar de Long
@Repository
public interface ItemPedidoRepository extends JpaRepository<ItemPedido, ItemPedidoPK> {
}