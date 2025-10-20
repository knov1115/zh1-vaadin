package hu.pte.mik.zh1vaadin.ui;

import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.router.Layout;
import com.vaadin.flow.router.ParentLayout;
import com.vaadin.flow.router.RouteAlias;
import com.vaadin.flow.router.RouterLink;
import com.vaadin.flow.server.VaadinServletRequest;
import com.vaadin.flow.server.auth.AccessAnnotationChecker;
import hu.pte.mik.zh1vaadin.ui.view.ListView;
import hu.pte.mik.zh1vaadin.ui.view.LoginView;
import hu.pte.mik.zh1vaadin.ui.view.RegisterView;
import jakarta.servlet.ServletException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;


public class MainLayout extends AppLayout {

    private final AccessAnnotationChecker accessAnnotationChecker;

    public MainLayout(AccessAnnotationChecker accessAnnotationChecker) {
        this.accessAnnotationChecker = accessAnnotationChecker;

        // 🔹 1. Lekérjük a bejelentkezett felhasználó nevét
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = (authentication != null) ? authentication.getName() : "Guest";


        // Fejléc cím
        H3 title = new H3("username: " + username);

        // Menüpontok RouterLink-kel
        RouterLink petListLink = new RouterLink("List pets", ListView.class);
        RouterLink petRegisterLink = new RouterLink("Register pets", RegisterView.class);

        petRegisterLink.setVisible(accessAnnotationChecker.hasAccess(RegisterView.class));

        // Navigációs sor
        HorizontalLayout menu = new HorizontalLayout(petListLink, petRegisterLink);
        menu.setSpacing(true);


        // 🔹 Kijelentkezés gomb
        Button logoutButton = new Button("Kijelentkezés", e -> {
            try {
                // Meghívja a Spring Security beépített logoutját
                VaadinServletRequest.getCurrent().getHttpServletRequest().logout();
                // Visszairányít a login oldalra
                getUI().ifPresent(ui -> ui.navigate("login"));
            } catch (ServletException ex) {
                ex.printStackTrace();
            }
        });


        // Fejléc elrendezés
        HorizontalLayout header = new HorizontalLayout(title, menu, logoutButton);
        header.setWidthFull();
        header.setAlignItems(FlexComponent.Alignment.CENTER);
        header.setJustifyContentMode(FlexComponent.JustifyContentMode.START);

        // Fejléc hozzáadása az AppLayout-hoz
        addToNavbar(header);
    }
}


