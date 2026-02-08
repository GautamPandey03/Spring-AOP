package com.prectice.aop.entity;

import jakarta.persistence.*;

@Entity
    @Table(name = "product")
    public class Product {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "id")
        private Long id;

        @Column(name = "name", nullable = false, length = 100)
        private String name;

        @Column(name = "price", nullable = false)
        private double price;

        @Column(name = "active", nullable = false)
        private boolean active;

        // Default constructor (required by JPA)
        public Product() {
        }

        public Product(Long id, String name, double price, boolean active) {
            this.id = id;
            this.name = name;
            this.price = price;
            this.active = active;
        }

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

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            this.price = price;
        }

        public boolean isActive() {
            return active;
        }

        public void setActive(boolean active) {
            this.active = active;
        }
}
