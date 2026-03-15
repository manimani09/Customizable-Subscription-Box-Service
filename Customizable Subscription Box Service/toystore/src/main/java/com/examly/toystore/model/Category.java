

package com.examly.toystore.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "categories")
public class Category {

    @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
            private Long id;

                private String name;

                    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL)
                        private List<Toy> toys;

                            // Constructors
                                public Category() {}

                                    public Category(String name) {
                                            this.name = name;
                                                }

                                                    // Getters and Setters
                                                        public Long getId() { return id; }
                                                            public void setId(Long id) { this.id = id; }

                                                                public String getName() { return name; }
                                                                    public void setName(String name) { this.name = name; }

                                                                        public List<Toy> getToys() { return toys; }
                                                                            public void setToys(List<Toy> toys) { this.toys = toys; }
                                                                            }



        