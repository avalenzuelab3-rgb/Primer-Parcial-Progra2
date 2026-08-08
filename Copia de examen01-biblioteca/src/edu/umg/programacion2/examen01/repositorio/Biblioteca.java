package edu.umg.programacion2.examen01.repositorio;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import edu.umg.programacion2.examen01.excepciones.LibroNoDisponibleException;
import edu.umg.programacion2.examen01.modelo.Libro;


public class Biblioteca {

	private final List<Libro> libros = new ArrayList<>();
	private final Map<String, Libro> librosPorIsbn = new HashMap<>();
	private final Set<String> categorias = new HashSet<>();

	public void agregar(Libro libro) {
		libros.add(libro);
		librosPorIsbn.put(libro.getIsbn(), libro);
		categorias.add(libro.getCategoria());
	}

	public void cargarTodos(List<Libro> librosACargar) {
		for (Libro libro : librosACargar) {
			agregar(libro);
		}
	}

	public List<Libro> listarTodos() {
		return libros;
	}

	public Libro buscarPorIsbn(String isbn) {
		return librosPorIsbn.get(isbn);
	}

	public Set<String> listarCategorias() {
		return categorias;
	}

	public int total() {
		return libros.size();
	}


	public void prestarPorIsbn(String isbn) throws LibroNoDisponibleException {
		Libro libro = buscarPorIsbn(isbn);
		if (libro == null) {
			throw new LibroNoDisponibleException("No existe ningún libro con ISBN " + isbn);
		}
		libro.prestar();
	}


	public Map<String, Integer> contarLibrosPorCategoria() {
	    Map<String, Integer> conteo = new HashMap<>();

	    for (Libro libro : libros) {
	        String categoria = libro.getCategoria();
	        int cantidadActual = conteo.getOrDefault(categoria, 0);
	        conteo.put(categoria, cantidadActual + 1);
	    }

	    return conteo;
	}

	
	
	public List<Libro> buscarPorTituloParcial(String texto) {
	    List<Libro> resultado = new ArrayList<>();

	    for (Libro libro : libros) {
	        if (libro.getTitulo().toLowerCase().contains(texto.toLowerCase())) {
	            resultado.add(libro);
	        }
	    }

	    return resultado;
	}

	
	public Libro libroMasAntiguoDeCategoria(String categoria) {
	    List<Libro> librosCategoria = new ArrayList<>();

	    for (Libro libro : libros) {
	        if (libro.getCategoria().equals(categoria)) {
	            librosCategoria.add(libro);
	        }
	    }

	    Libro masAntiguo = null;

	    for (Libro libro : librosCategoria) {
	        if (masAntiguo == null
	                || libro.getAnioPublicacion() < masAntiguo.getAnioPublicacion()) {
	            masAntiguo = libro;
	        }
	    }

	    return masAntiguo;
	}
	
	public Libro prestarPrimerDisponibleDeCategoria(String categoria)
	        throws LibroNoDisponibleException {

	    for (Libro libro : libros) {
	        if (libro.getCategoria().equals(categoria)
	                && libro.estaDisponible()) {

	            libro.prestar();
	            return libro;
	        }
	    }

	    throw new LibroNoDisponibleException(
	            "No hay libros disponibles en la categoría " + categoria);
	}
}