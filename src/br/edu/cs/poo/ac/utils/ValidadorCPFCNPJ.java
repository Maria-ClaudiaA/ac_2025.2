package br.edu.cs.poo.ac.utils;

import java.util.regex.Pattern;

public class ValidadorCPFCNPJ {

    // Regex para checar se há caracteres que não são dígitos (0-9)
    private static final Pattern CARACTERES_NAO_DIGITOS_PATTERN = Pattern.compile("[^0-9]");

    // Constantes de tamanho
    private static final int TAMANHO_CPF = 11;
    private static final int TAMANHO_CNPJ = 14;

    /**
     * Valida um CPF ou CNPJ, retornando o tipo (CPF ou CNPJ) e o erro de validação (se houver).
     *
     * @param cpfCnpj A string contendo o CPF ou CNPJ (pode conter caracteres não-dígitos).
     * @return Um objeto ResultadoValidacaoCPFCNPJ.
     */
    public static ResultadoValidacaoCPFCNPJ validarCPFCNPJ(String cpfCnpj) {
        // Limpa a string, removendo caracteres não-dígitos
        String limpo = (cpfCnpj == null) ? "" : cpfCnpj.replaceAll("\\D", "");

        // Verifica se está vazio ou com tamanho inválido
        if (limpo.isEmpty() || (limpo.length() != TAMANHO_CPF && limpo.length() != TAMANHO_CNPJ)) {
            return new ResultadoValidacaoCPFCNPJ(false, false, ErroValidacaoCPFCNPJ.CPF_CNPJ_NAO_E_CPF_NEM_CNPJ);
        }

        // Valida como CPF ou CNPJ baseado no tamanho
        boolean ehCPF = limpo.length() == TAMANHO_CPF;
        ErroValidacaoCPFCNPJ erro = validarDocumento(limpo, ehCPF);

        if (erro == null) {
            return new ResultadoValidacaoCPFCNPJ(ehCPF, !ehCPF, null);
        }
        return new ResultadoValidacaoCPFCNPJ(false, false, erro);
    }

    /**
     * Valida um documento (CPF ou CNPJ).
     *
     * @param documento O documento limpo (apenas dígitos).
     * @param ehCPF true se for CPF, false se for CNPJ.
     * @return O ErroValidacaoCPFCNPJ se for inválido, ou null se for válido.
     */
    private static ErroValidacaoCPFCNPJ validarDocumento(String documento, boolean ehCPF) {
        if (documento == null || documento.trim().isEmpty()) {
            return ErroValidacaoCPFCNPJ.CPF_CNPJ_NULO_OU_BRANCO;
        }

        int tamanhoEsperado = ehCPF ? TAMANHO_CPF : TAMANHO_CNPJ;

        // Checa se tem o tamanho correto
        if (documento.length() != tamanhoEsperado) {
            return ErroValidacaoCPFCNPJ.CPF_CNPJ_COM_TAMANHO_INVALIDO;
        }

        // Checa se contém caracteres não-dígitos
        if (CARACTERES_NAO_DIGITOS_PATTERN.matcher(documento).find()) {
            return ErroValidacaoCPFCNPJ.CPF_CNPJ_COM_CARACTERES_INVALIDOS;
        }

        // Checa documentos com todos os dígitos iguais
        String regex = ehCPF ? "(\\d)\\1{10}" : "(\\d)\\1{13}";
        if (documento.matches(regex)) {
            return ErroValidacaoCPFCNPJ.CPF_CNPJ_COM_DV_INVALIDO;
        }

        // Valida dígitos verificadores
        boolean dvValido = ehCPF ? isDigitoVerificadorValidoCPF(documento) : isDigitoVerificadorValidoCNPJ(documento);
        if (!dvValido) {
            return ErroValidacaoCPFCNPJ.CPF_CNPJ_COM_DV_INVALIDO;
        }

        return null; // Válido
    }

    // --- Métodos Privados para Cálculo de Dígitos Verificadores ---

    /**
     * Verifica a validade dos dígitos verificadores de um CPF.
     * @param cpf O CPF com 11 dígitos.
     * @return true se os DVs forem válidos.
     */
    private static boolean isDigitoVerificadorValidoCPF(String cpf) {
        // Validação do primeiro dígito verificador
        int soma = 0;
        int peso = 10;
        for (int i = 0; i < 9; i++) {
            soma += (cpf.charAt(i) - '0') * peso--;
        }
        int primeiroDigito = 11 - (soma % 11);
        if (primeiroDigito > 9) primeiroDigito = 0;

        if ((cpf.charAt(9) - '0') != primeiroDigito) return false;

        // Validação do segundo dígito verificador
        soma = 0;
        peso = 11;
        for (int i = 0; i < 10; i++) {
            soma += (cpf.charAt(i) - '0') * peso--;
        }
        int segundoDigito = 11 - (soma % 11);
        if (segundoDigito > 9) segundoDigito = 0;

        return (cpf.charAt(10) - '0') == segundoDigito;
    }

    /**
     * Verifica a validade dos dígitos verificadores de um CNPJ.
     * @param cnpj O CNPJ com 14 dígitos.
     * @return true se os DVs forem válidos.
     */
    private static boolean isDigitoVerificadorValidoCNPJ(String cnpj) {
        int[] pesos1 = {5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2};
        int[] pesos2 = {6, 5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2};

        // Validação do primeiro dígito verificador
        int soma = 0;
        for (int i = 0; i < 12; i++) {
            soma += (cnpj.charAt(i) - '0') * pesos1[i];
        }
        int primeiroDigito = 11 - (soma % 11);
        if (primeiroDigito > 9) primeiroDigito = 0;

        if ((cnpj.charAt(12) - '0') != primeiroDigito) return false;

        // Validação do segundo dígito verificador
        soma = 0;
        for (int i = 0; i < 13; i++) {
            soma += (cnpj.charAt(i) - '0') * pesos2[i];
        }
        int segundoDigito = 11 - (soma % 11);
        if (segundoDigito > 9) segundoDigito = 0;

        return (cnpj.charAt(13) - '0') == segundoDigito;
    }
}