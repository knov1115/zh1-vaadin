package hu.pte.mik.zh1vaadin.ui.view;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.radiobutton.RadioButtonGroup;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.router.Route;
import hu.pte.mik.zh1vaadin.entity.Pet;
import hu.pte.mik.zh1vaadin.entity.PetSpecies;
import hu.pte.mik.zh1vaadin.service.PetService;
import hu.pte.mik.zh1vaadin.ui.MainLayout;
import jakarta.annotation.security.PermitAll;
import jakarta.annotation.security.RolesAllowed;
import org.atmosphere.config.service.Message;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;


import java.util.List;


@Route(value = "register", layout = MainLayout.class)
@RolesAllowed({"REGISTER"})
public class RegisterView extends VerticalLayout {

    private final TextField name = new TextField("Name");
    private final RadioButtonGroup<PetSpecies> species = new RadioButtonGroup<>("Species");
    private final Button registerBtn = new Button();

    private final PetService petService;


    public RegisterView(MessageSource ms, PetService petService) {
        this.petService = petService;

//     ----MEGJELENÍTÉS----
        setSizeFull();
        setPadding(true);
        setSpacing(true);
        setAlignItems(Alignment.START); // balra zárt, mint a képen
        setMaxWidth("720px");




//      ---── Feliratok / címkék I18n-ből----
        var locale = LocaleContextHolder.getLocale();
        String titlePetRegister = ms.getMessage("title.pet.register", null, locale);
        String nameLabel     = ms.getMessage("pet.name", null, locale);
        String speciesLabel  = ms.getMessage("pet.species", null, locale);
        String registerLabel = ms.getMessage("register.submit", null, locale);
        String registerValidationError = ms.getMessage("register.validation.error", null, locale);



//      ----MEZŐK----
//      ---ÁLLAT NEVE---
        name.setRequiredIndicatorVisible(true);
        name.setWidth("320px");
        name.setLabel(nameLabel);
        name.setRequired(true);
//      ---FAJTA NEVE---
        species.setLabel(speciesLabel);
        species.setRequired(true);
        species.setRequiredIndicatorVisible(true);
        species.setWidthFull();

        species.setItems(petService.listSpecies());
        species.setItemLabelGenerator(s ->
                ms.getMessage("species." + s.name().toLowerCase(), null, s.name(), locale)
        );

        registerBtn.setText(registerLabel);


//      ----FormLayout A CÍMKÉZETT MEGJELENÍTÉSHEZ----
        FormLayout form = new FormLayout();
        form.setResponsiveSteps(
                new FormLayout.ResponsiveStep("0", 1)
        );
        form.add(name);
        form.add(species);



//      ----GOMB HOZZÁADÁSA----
        registerBtn.addClickListener(event -> {
            String n = name.getValue() ==  null ? "" : name.getValue().trim();
            PetSpecies s = species.getValue();

//          ----VALIDÁCIÓ----
            if (n.isEmpty() || s == null) {
                Notification.show(registerValidationError, 3000, Notification.Position.MIDDLE);
                name.focus();
                return;
            }


//          ----MENTÉS, HIBAKEZELÉS----
            try {
                Pet pet = new Pet();          // ha nálad builder van, ahhoz igazítsd
                pet.setName(n);
                pet.setSpecies(s);            // enum mező esetén
                // ha a Pet.species String típusú: pet.setSpecies(s.name().toLowerCase());

                petService.save(pet);       // vagy save(), ahogy hívjátok

                Notification.show("Registered", 2000, Notification.Position.TOP_CENTER);
                name.clear();
                species.clear();
            } catch (Exception ex) {
                Notification.show("Save failed: " + ex.getMessage(),
                        4000, Notification.Position.MIDDLE);
            }
        });


//      ----FEJLÉC + KOMPONENSEK HOZZÁADÁSA----
        add(
                new H1(titlePetRegister),
                form,
                registerBtn
        );
    }
}



