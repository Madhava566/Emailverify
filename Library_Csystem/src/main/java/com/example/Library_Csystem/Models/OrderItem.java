package com.example.Library_Csystem.Models;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "order_items")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "order_id")
    private Order order;

    @Column(name = "product_id", nullable = false)
    private Long productId;

    @Column(name = "productname", nullable = false)
    private String productName; // snapshot of product name

    @Column(nullable = false)
    private int quantity;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price; // snapshot of the price at ordering time

	

	public OrderItem(Long id, Order order, Long productId, String productName, int quantity, BigDecimal price) {
		super();
		this.id = id;
		this.order = order;
		this.productId = productId;
		this.productName = productName;
		this.quantity = quantity;
		this.price = price;
	}

	

	public OrderItem() {
		super();
	}



	public void setOrder(Order savedOrder) {
		// TODO Auto-generated method stub
		
	}
	 // ✅ Manual builder class
    public static class Builder {
        private Long id;
        private Order order;
        private Long productId;
        private String productName;
        private int quantity;
        private BigDecimal price;

        public Builder() {}

        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        public Builder order(Order order) {
            this.order = order;
            return this;
        }

        public Builder productId(Long productId) {
            this.productId = productId;
            return this;
        }

        public Builder productName(String productName) {
            this.productName = productName;
            return this;
        }

        public Builder quantity(int quantity) {
            this.quantity = quantity;
            return this;
        }

        public Builder price(BigDecimal price) {
            this.price = price;
            return this;
        }

        public OrderItem build() {
            return new OrderItem(id, order, productId, productName, quantity, price);
        }
    }

    // 🔹 Static builder method
    public static Builder builder() {
        return new Builder();
    }


}
