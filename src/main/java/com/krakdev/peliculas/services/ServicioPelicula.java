package com.krakdev.peliculas.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.krakdev.peliculas.entidades.Pelicula;
import com.krakdev.peliculas.repository.PeliculaRepository;

@Service
public class ServicioPelicula {

	private final PeliculaRepository repository;

	public ServicioPelicula(PeliculaRepository repository) {
		this.repository = repository;
	}

	public Pelicula crear(Pelicula pelicula) {
		return repository.save(pelicula);
	}

	public List<Pelicula> listar() {
		return repository.findAll();
	}

	public Pelicula buscarPorId(Long id) {

		Optional<Pelicula> resultado = repository.findById(id);

		return resultado.orElse(null);
	}

	public List<Pelicula> buscarPorGenero(String genero) {
		return repository.findByGenero(genero);
	}

	public List<Pelicula> buscarPorDisponible(boolean disponible) {
		return repository.findByDisponible(disponible);
	}

	public Pelicula actualizar(Long id, Pelicula peliculaActualizada) {
		Pelicula encontrada = buscarPorId(id);

		if (encontrada == null) {
			return null;
		}

		encontrada.setNombre(peliculaActualizada.getNombre());
		encontrada.setDirector(peliculaActualizada.getDirector());
		encontrada.setGenero(peliculaActualizada.getGenero());
		encontrada.setDuracion(peliculaActualizada.getDuracion());
		encontrada.setDisponible(peliculaActualizada.isDisponible());

		return repository.save(encontrada);

	}

	public boolean eliminar(Long id) {
		Pelicula encontrada = buscarPorId(id);

		if (encontrada == null) {
			return false;
		}

		repository.deleteById(id);
		return true;
	}
}
