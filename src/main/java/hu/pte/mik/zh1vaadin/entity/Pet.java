package hu.pte.mik.zh1vaadin.entity;

import java.util.Objects;

public class Pet {

    private String uid;
    private String name;
    private PetSpecies species;

    public Pet(String uid, String name, PetSpecies species) {
        this.uid = uid;
        this.name = name;
        this.species = species;
    }

    public Pet() {
    }

    public String getUid() {
        return this.uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public PetSpecies getSpecies() {
        return this.species;
    }

    public void setSpecies(PetSpecies species) {
        this.species = species;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        Pet pet = (Pet) o;
        return Objects.equals(this.uid, pet.uid) && Objects.equals(this.name, pet.name) && this.species == pet.species;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.uid, this.name, this.species);
    }
}
