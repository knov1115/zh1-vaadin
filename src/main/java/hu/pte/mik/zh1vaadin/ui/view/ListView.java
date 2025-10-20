package hu.pte.mik.zh1vaadin.ui.view;

import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;
import hu.pte.mik.zh1vaadin.entity.Pet;
import hu.pte.mik.zh1vaadin.service.PetService;
import hu.pte.mik.zh1vaadin.service.SecurityService;
import hu.pte.mik.zh1vaadin.ui.MainLayout;
import jakarta.annotation.security.PermitAll;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;

import java.util.List;


@Route(value = "list", layout = MainLayout.class)
@PermitAll
public class ListView extends VerticalLayout {


    private PetService petService; // 👈 Ezt a Spring tölti be
    Grid<Pet> grid = new Grid<>(Pet.class, false);
    private SecurityService securityService;

    public ListView(MessageSource ms, PetService petService, SecurityService securityService) {
        this.petService = petService;
        this.securityService = securityService;


        var locale = LocaleContextHolder.getLocale();
        String listViewTitle     = ms.getMessage("title.pet.list", null, locale);
        String identifierLabel     = ms.getMessage("pet.id", null, locale);
        String nameLabel     = ms.getMessage("pet.name", null, locale);
        String speciesLabel = ms.getMessage("pet.species", null, locale);


        Grid.Column<Pet> idCol = grid.addColumn(Pet::getUid).setHeader("Identifier");
        grid.addColumn(Pet::getName).setHeader("Name");
        grid.addColumn(Pet::getSpecies).setHeader("Species");


        idCol.setVisible(securityService.getRolesAsString().contains("ADMIN"));

        List<Pet> pets = petService.listAll();
        grid.setItems(pets);

        add(new H1(speciesLabel), grid);
    }




}


