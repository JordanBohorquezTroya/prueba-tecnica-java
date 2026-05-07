package com.prueba.prueba.repository;

import com.prueba.prueba.model.Factura;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FacturaRepository extends JpaRepository<Factura, Integer> {

    boolean existsByNumeroFactura(String numeroFactura);

    @Query("""
            SELECT DISTINCT f
            FROM Factura f
            JOIN FETCH f.cliente
            JOIN FETCH f.detalles
            """)
    List<Factura> findAllWithDetalle();

    @Query("""
            SELECT DISTINCT f
            FROM Factura f
            JOIN FETCH f.cliente
            JOIN FETCH f.detalles
            WHERE f.cliente.id = :clienteId
            """)
    List<Factura> findByClienteIdWithDetalle(@Param("clienteId") Integer clienteId);
}
