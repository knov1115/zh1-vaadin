package hu.pte.mik.zh1vaadin.service;


import hu.pte.mik.zh1vaadin.entity.Pet;
import hu.pte.mik.zh1vaadin.entity.PetSpecies;

import java.util.List;

public interface PetService {

    List<Pet> listAll();

    Pet save(Pet pet);

    List<PetSpecies> listSpecies();
}
