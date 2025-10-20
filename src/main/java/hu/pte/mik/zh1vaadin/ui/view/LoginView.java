package hu.pte.mik.zh1vaadin.ui.view;

import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.login.LoginForm;
import com.vaadin.flow.component.login.LoginI18n;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.auth.AnonymousAllowed;
import hu.pte.mik.zh1vaadin.ui.MainLayout;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;

@Route("login")
@AnonymousAllowed
public class LoginView extends VerticalLayout implements BeforeEnterObserver {

    private final LoginForm login;

    public LoginView(MessageSource messageSource) {
        setSizeFull();
        setAlignItems(Alignment.CENTER);
        setJustifyContentMode(JustifyContentMode.CENTER);

        var locale = LocaleContextHolder.getLocale();

        // I18n szövegek betöltése
        var i18n = LoginI18n.createDefault();
        i18n.getForm().setTitle(messageSource.getMessage("login.header.description", null, locale));
        i18n.getForm().setUsername(messageSource.getMessage("login.username", null, locale));
        i18n.getForm().setPassword(messageSource.getMessage("login.password", null, locale));
        i18n.getForm().setSubmit(messageSource.getMessage("login.submit", null, locale));
        i18n.getForm().setForgotPassword(messageSource.getMessage("login.forgotPassword", null, locale));
        i18n.getErrorMessage().setTitle(messageSource.getMessage("login.error.title", null, locale));
        i18n.getErrorMessage().setMessage(messageSource.getMessage("login.error.message", null, locale));

        // LoginForm beállítás
        login = new LoginForm();
        login.setAction("login");
        login.setI18n(i18n);

        // Felirat + űrlap
        add(new H1(messageSource.getMessage("title.login", null, locale)), login);
    }

    @Override
    public void beforeEnter(BeforeEnterEvent event) {
        // Hibás bejelentkezés esetén jelzés
        if (event.getLocation().getQueryParameters().getParameters().containsKey("error")) {
            login.setError(true);
        }
    }
}
