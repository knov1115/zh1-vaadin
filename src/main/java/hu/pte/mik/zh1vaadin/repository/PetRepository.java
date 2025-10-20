package hu.pte.mik.zh1vaadin.repository;


import hu.pte.mik.zh1vaadin.entity.Pet;
import hu.pte.mik.zh1vaadin.entity.PetSpecies;

import java.util.List;

public interface PetRepository {

    List<Pet> findAll();

    List<Pet> findByName(String name);

    List<Pet> findBySpecies(PetSpecies species);

    Pet save(Pet pet);

}
