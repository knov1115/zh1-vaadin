package hu.pte.mik.zh1vaadin.impl;

import hu.pte.mik.zh1vaadin.entity.Pet;
import hu.pte.mik.zh1vaadin.entity.PetSpecies;
import hu.pte.mik.zh1vaadin.repository.PetRepository;
import hu.pte.mik.zh1vaadin.service.PetService;
import jakarta.annotation.security.RolesAllowed;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.EnumSet;
import java.util.List;

@Service
public class PetServiceImpl implements PetService {

    private final PetRepository repo;

    public PetServiceImpl(@Qualifier("mock") PetRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Pet> listAll() {
        return repo.findAll();
    }

    @RolesAllowed({"REGISTER"})
    @Override
    public Pet save(Pet pet) {
        return repo.save(pet);
    }

    @Override
    public List<PetSpecies> listSpecies() {
        return List.copyOf(EnumSet.allOf(PetSpecies.class));
    }
}
