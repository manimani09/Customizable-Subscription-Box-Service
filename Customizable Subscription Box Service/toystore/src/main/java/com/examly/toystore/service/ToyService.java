package com.examly.toystore.service;

import com.examly.toystore.model.Toy;
import com.examly.toystore.repository.ToyRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ToyService {

    private final ToyRepository toyRepository;

        // Constructor-based Dependency Injection
            public ToyService(ToyRepository toyRepository) {
                    this.toyRepository = toyRepository;
                        }

                            public List<Toy> getAllToys() {
                                    return toyRepository.findAll();
                                        }

                                            public Optional<Toy> getToyById(Long id) {
                                                    return toyRepository.findById(id);
                                                        }

                                                            public Toy saveToy(Toy toy) {
                                                                    return toyRepository.save(toy);
                                                                        }
                                                                        public boolean isToyListEmpty() {
                                                                            return toyRepository.count()==0;
                                                                        }

   public Toy updateToy(Long id, Toy updatedToy) {
                                                                                    return toyRepository.findById(id).map(toy -> {
                                                                                                toy.setName(updatedToy.getName());
                                                                                                            toy.setPrice(updatedToy.getPrice());
                                                                                                                        toy.setCategory(updatedToy.getCategory());
                                                                                                                                    return toyRepository.save(toy);
                                                                                                                                            }).orElse(null);
                                                                                                                                                }

                                                                                                                                                    public boolean deleteToy(Long id) {
                                                                                                                                                            if (toyRepository.existsById(id)) {
                                                                                                                                                                        toyRepository.deleteById(id);
                                                                                                                                                                                    return true;
                                                                                                                                                                                            }
                                                                                                                                                                                                    return false;
                                                                                                                                                                                                        }

                                                                                                                                                                                                            public List<Toy> getToysByCategory(Long categoryId) {
                                                                                                                                                                                                                    return toyRepository.findByCategoryId(categoryId);
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        }





