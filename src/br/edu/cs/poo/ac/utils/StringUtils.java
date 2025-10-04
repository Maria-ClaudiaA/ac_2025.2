package br.edu.cs.poo.ac.utils;

// ADICIONE ESTAS DUAS LINHAS:
import java.util.regex.Matcher;
import java.util.regex.Pattern;
// FIM DAS LINHAS A SEREM ADICIONADAS

public class StringUtils {

    // A classe Pattern está sendo usada aqui, exigindo o import
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^(.+)@(.+)$");

    // A classe Pattern está sendo usada aqui, exigindo o import
    private static final Pattern TELEFONE_PATTERN = Pattern.compile("^\\(\\d{2}\\)\\d{8,9}$");

    /**
     * Verifica se a String é nula ou vazia/só com espaços em branco.
     */
    public static boolean estaVazia(String str) {
        return str == null || str.trim().isEmpty();
    }

    /**
     * Verifica se o tamanho da String excede um limite específico.
     */
    public static boolean tamanhoExcedido(String str, int tamanho) {

        // 1. Tratamento da String NULA (conforme exigido pelos testes)
        if (str == null) {
            // (null, 1) -> true, (null, 0) -> false, (null, -1) -> false
            return tamanho > 0;
        }

        // 2. Tratamento do Tamanho Limite Negativo (para strings não nulas)
        // Se o limite for negativo, uma string de tamanho >= 0 não pode ser considerada "excedida"
        if (tamanho < 0) {
            return false;
        }

        // 3. Comparação de Tamanho Padrão (para tamanho >= 0)
        return str.length() > tamanho;
    }

    /**
     * Verifica se o tamanho da String é estritamente menor que um limite específico.
     * Deve ser adicionada para o teste testTamanhoMenor funcionar.
     */
    public static boolean tamanhoMenor(String str, int tamanho) {

        // Se o limite for negativo, nenhuma string com tamanho >= 0 será menor que ele.
        if (tamanho < 0) {
            return false;
        }

        // Trata String NULA como tendo tamanho 0 para fins de comparação.
        if (str == null) {
            return 0 < tamanho; // 0 < tamanho
        }

        // Comparação padrão: tamanho da string é estritamente menor que o limite.
        return str.length() < tamanho;
    }

    /**
     * Verifica se a String corresponde a um padrão básico de e-mail.
     */
    public static boolean emailValido(String email) {
        if (estaVazia(email)) {
            return false;
        }
        // A classe Matcher está sendo usada aqui, exigindo o import
        Matcher matcher = EMAIL_PATTERN.matcher(email);
        return matcher.matches();
    }

    /**
     * Verifica se a String corresponde aos formatos de telefone esperados:
     * (NN)NNNNNNNN ou (NN)NNNNNNNNN.
     */
    public static boolean telefoneValido(String tel) {
        if (estaVazia(tel)) {
            return false;
        }
        // A classe Matcher está sendo usada aqui, exigindo o import
        Matcher matcher = TELEFONE_PATTERN.matcher(tel);
        return matcher.matches();
    }
}