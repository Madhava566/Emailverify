package com.Library.Management.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.util.Set;

@Entity
public class Author {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Author name is mandatory")
    private String name;

    @Lob
    private String biography;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getBiography() {
		return biography;
	}

	public void setBiography(String biography) {
		this.biography = biography;
	}

	public Author(Long id, @NotBlank(message = "Author name is mandatory") String name, String biography) {
		super();
		this.id = id;
		this.name = name;
		this.biography = biography;
	}

	public Author() {
		super();
		// TODO Auto-generated constructor stub
	}

    // Getters and Setters
    
}