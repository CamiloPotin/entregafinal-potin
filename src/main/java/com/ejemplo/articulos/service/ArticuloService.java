package com.ejemplo.articulos.service;

import com.ejemplo.articulos.model.Articulo;

import java.util.List;
import java.util.Optional;


public interface ArticuloService {

   public List<Articulo> listarArticulos();

    public Optional<Articulo> obtenerArticuloPorId(Long id);

    public Articulo guardarArticulo(Articulo articulo);

    public Articulo actualizarArticulo(Long id, Articulo articulo);

    public void eliminarArticulo(Long id);

}
