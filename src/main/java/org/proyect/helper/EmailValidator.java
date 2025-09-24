package org.proyect.helper;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.proyect.exception.DangerException;

public class EmailValidator {

    private static final String EMAIL_REGEX = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
    private static final Pattern EMAIL_PATTERN = Pattern.compile(EMAIL_REGEX);

    public static boolean isValidEmail(String email) {
        if (email == null) {
            return false;
        }
        Matcher matcher = EMAIL_PATTERN.matcher(email);
        return matcher.matches();
    }

    public static boolean isValidNamePass(String nombre, String pass) throws DangerException {
        if (nombre == null || nombre.trim().isEmpty() || nombre.trim().length() < 2 || nombre.trim().length() > 12) {
            PRG.error("El nombre debe tener entre 2 y 12 caracteres y solo puede contener letras, números y guiones.",
                    "redirect:/");
        }
        if (pass == null || pass.isEmpty() || pass.trim().length() < 4 || pass.trim().length() > 15) {
            PRG.error("La contraseña no puede estar vacia y debe tener entre 4 y 15 caracteres", "redirect:/");

        }
        return true;
    }
}