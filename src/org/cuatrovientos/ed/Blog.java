package org.cuatrovientos.ed;

import java.util.ArrayList;

public class Blog {
	
	private ArrayList<Post> posts = new ArrayList<>();
	
	public void addPost(Post post) {
		posts.add(post);
	}
	
	public void removePost(int id) {
		posts.remove(id);
	}
	
	public Post getPost (int id) {
		return posts.get(id);
	}
	
}
