

package com.examly.toystore.model;

import jakarta.persistence.*;

@Entity
public class Toy {
        
        @Id
            @GeneratedValue(strategy = GenerationType.IDENTITY)
                private Long id;
                    
                        private String name;
                            private double price;
                                
                                    @ManyToOne
                                        @JoinColumn(name = "category_id")
                                            private Category category;

                                                // Constructors
                                                    public Toy() {}

                                                        public Toy(String name, double price, Category category) {
                                                                this.name = name;
                                                                        this.price = price;
                                                                                this.category = category;
                                                                                    }

                                                                                        // Getters and Setters
                                                                                            public Long getId() { return id; }

                                                                                                public void setId(Long id) { this.id = id; }

                                                                                                    public String getName() { return name; }

                                                                                                        public void setName(String name) { this.name = name; }

                                                                                                            public double getPrice() { return price; }

                                                                                                                public void setPrice(double price) { this.price = price; }

                                                                                                                    public Category getCategory() { return category; }

                                                                                                                        public void setCategory(Category category) { this.category = category; }
                                                                                                                        }


                                                
                                        
                                                