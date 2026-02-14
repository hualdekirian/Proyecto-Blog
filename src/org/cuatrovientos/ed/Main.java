package org.cuatrovientos.ed;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner console = new Scanner(System.in);
		Blog blog = new Blog();
		int opt = 0;

		do {
			System.out.println("<--- MENU --->");
			System.out.println("1. Crear Post");
			System.out.println("2. Mostrar Post");
			System.out.println("3. Eliminar Post");
			System.out.println("4. Salir");
			System.out.print("Selecciona una opcion --> ");
			opt = console.nextInt();
			System.out.println();

			switch (opt) {
				case 1:
					
					Post nuevoPost = new Post(1, "Titulo", "Contenido");
					blog.addPost(nuevoPost);
					System.out.println("Post creado.");
					System.out.println("");
					break;

				case 2:

					Post mostrarPost = blog.getPost(0); 
					if (mostrarPost != null) {
						mostrarPost.showPost();
					}
					System.out.println();
					break;

				case 3:

					Post borrarPost = blog.getPost(0);
					if (null != borrarPost) {
						blog.removePost(0);
						System.out.println("Post borrado.");
					}
					System.out.println();
					break;

				case 4:
					break;

				default:
					System.out.println("Error: Opcion no válida. (1..4)");
					System.out.println();
			}
		} while (opt != 4);

		console.close();
	}
}