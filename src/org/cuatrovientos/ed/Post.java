package org.cuatrovientos.ed;

public class Post {
	private String title;
    private String body;
    private int id;

    public Post(int id, String title, String body) {
        this.id = id;
        this.title = title;
        this.body = body;
    }

    public void showPost() {
        System.out.println("ID: " + id + " Título: " + title);
        System.out.println("Contenido: " + body);
    }

	@Override
	public String toString() {
		return "Post [title=" + title + ", body=" + body + ", id=" + id + "]";
	}
    
}
