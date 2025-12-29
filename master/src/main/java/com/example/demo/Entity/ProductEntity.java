package com.example.demo.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "products") // Specify the table name in the database
public class ProductEntity {
    
    @Id
    @Column(name = "id")
    private Long id; // Assuming you have a primary key
    
    @Column(name = "name")
    private String name;
    
    @Column(name = "size")
    private String size;
    
    @Column(name = "brand")
    private String brand;
    
    @Column(name = "stock")
    private int stock;
    
    @Column(name = "description")
    private String description;
    
    @Column(name = "color")
    private String color;
    
    @Column(name = "material")
    private String material;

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

	public String getSize() {
		return size;
	}

	public void setSize(String size) {
		this.size = size;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public String getMaterial() {
		return material;
	}

	public void setMaterial(String material) {
		this.material = material;
	}

	public ProductEntity(Long id, String name, String size, String brand, int stock, String description, String color,
			String material) {
		super();
		this.id = id;
		this.name = name;
		this.size = size;
		this.brand = brand;
		this.stock = stock;
		this.description = description;
		this.color = color;
		this.material = material;
	}

	public ProductEntity() {
		super();
		// TODO Auto-generated constructor stub
	}

    // Constructors, Getters and Setters

 
    
    
}