package br.edu.cs.poo.ac.utils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringUtils {

    private static final Pattern EMAIL_PATTERN = Pattern.compile("^(.+)@(.+)$");

    private static final Pattern TELEFONE_PATTERN = Pattern.compile("^\\(\\d{2}\\)\\d{8,9}$");

    public static boolean estaVazia(String str) {
        return str == null || str.trim().isEmpty();
    }

    public static boolean tamanhoExcedido(String str, int tamanho) {

        if (str == null) {
            return tamanho > 0;
        }

        if (tamanho < 0) {
            return false;
        }

        return str.length() > tamanho;
    }

    public static boolean tamanhoMenor(String str, int tamanho) {

        if (tamanho < 0) {
            return false;
        }

        if (str == null) {
            return 0 < tamanho; // 0 < tamanho
        }

        return str.length() < tamanho;
    }

    public static boolean emailValido(String email) {
        if (estaVazia(email)) {
            return false;
        }
        Matcher matcher = EMAIL_PATTERN.matcher(email);
        return matcher.matches();
    }

    public static boolean telefoneValido(String tel) {
        if (estaVazia(tel)) {
            return false;
        }
        Matcher matcher = TELEFONE_PATTERN.matcher(tel);
        return matcher.matches();
    }
}