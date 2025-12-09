# Dependências das Telas GUI

Este diretório contém todas as dependências necessárias para executar as telas GUI do sistema de Ordem de Serviço.

## Dependências Necessárias

As seguintes bibliotecas JAR são necessárias:

1. **lombok-1.18.30.jar** (ou versão mais recente)
    - Usado nas entidades Desktop, Notebook, Equipamento, etc.
    - Download: https://projectlombok.org/downloads/lombok.jar

2. **Swing** (Já incluído no JDK)
    - Não requer download separado
    - Faz parte do Java SE

## Como Adicionar as Dependências no IntelliJ IDEA

### Opção 1: Adicionar JARs Manualmente ao Projeto

1. Copie os arquivos `.jar` deste diretório para uma pasta no seu projeto (ex: `lib/`)

2. No IntelliJ, abra a estrutura do projeto:
    - Menu: `File` → `Project Structure` (ou pressione `Ctrl+Alt+Shift+S`)

3. Na janela que abrir:
    - Selecione `Modules` no menu à esquerda
    - Clique na aba `Dependencies`
    - Clique no botão `+` (Add) → `JARs or directories...`
    - Navegue até a pasta `dependenciasTelas` ou `lib/`
    - Selecione o arquivo `lombok-1.18.30.jar`
    - Clique em `OK`

4. Clique em `Apply` e depois `OK`

### Opção 2: Adicionar via Maven (se estiver usando)

Adicione ao seu `pom.xml`:

```xml
<dependencies>
    <dependency>
        <groupId>org.projectlombok</groupId>
        <artifactId>lombok</artifactId>
        <version>1.18.30</version>
        <scope>provided</scope>
    </dependency>
</dependencies>
```

### Opção 3: Adicionar via Gradle (se estiver usando)

Adicione ao seu `build.gradle`:

```gradle
dependencies {
    compileOnly 'org.projectlombok:lombok:1.18.30'
    annotationProcessor 'org.projectlombok:lombok:1.18.30'
}
```

## Configurar o Plugin Lombok no IntelliJ

1. Instale o plugin Lombok:
    - Menu: `File` → `Settings` (ou `Ctrl+Alt+S`)
    - Vá em `Plugins`
    - Busque por "Lombok"
    - Clique em `Install` e reinicie o IntelliJ

2. Habilite o processamento de anotações:
    - Menu: `File` → `Settings`
    - Vá em `Build, Execution, Deployment` → `Compiler` → `Annotation Processors`
    - Marque a opção `Enable annotation processing`
    - Clique em `Apply` e `OK`

## Como Executar as Telas

### Tela de Clientes (ClienteFrame)

```bash
java -cp ".:lombok-1.18.30.jar:bin" br.edu.cs.poo.ac.ordem.telas.ClienteFrame
```

Ou no IntelliJ:
1. Abra o arquivo `ClienteFrame.java`
2. Clique com botão direito no método `main`
3. Selecione `Run 'ClienteFrame.main()'`

### Tela de Equipamentos (EquipamentoFrame)

```bash
java -cp ".:lombok-1.18.30.jar:bin" br.edu.cs.poo.ac.ordem.telas.EquipamentoFrame
```

Ou no IntelliJ:
1. Abra o arquivo `EquipamentoFrame.java`
2. Clique com botão direito no método `main`
3. Selecione `Run 'EquipamentoFrame.main()'`

### Tela de Ordem de Serviço (OrdemServicoFrame)

```bash
java -cp ".:lombok-1.18.30.jar:bin" br.edu.cs.poo.ac.ordem.telas.OrdemServicoFrame
```

Ou no IntelliJ:
1. Abra o arquivo `OrdemServicoFrame.java`
2. Clique com botão direito no método `main`
3. Selecione `Run 'OrdemServicoFrame.main()'`

## Ordem de Execução Recomendada

Para testar o sistema completo:

1. **Primeiro:** Execute `ClienteFrame` e cadastre um cliente
    - CPF (11 dígitos) ou CNPJ (14 dígitos)
    - Exemplo: `12345678901`

2. **Segundo:** Execute `EquipamentoFrame` e cadastre um equipamento
    - Escolha o tipo (DE - Desktop ou NO - Notebook)
    - Exemplo: Serial `001` → ID completo `DE001`

3. **Terceiro:** Execute `OrdemServicoFrame` e crie uma ordem de serviço
    - Use o CPF/CNPJ cadastrado
    - Use o ID do equipamento cadastrado (ex: `DE001`)
    - **Atenção:** Preço Base 3 (Revisão) só funciona com CNPJ!

## Observações Importantes

- **Java Version:** Certifique-se de estar usando Java 8 ou superior
- **Encoding:** Os arquivos usam UTF-8, configure seu IDE adequadamente
- **Swing:** Não requer instalação adicional, faz parte do JDK padrão
- **Lombok:** É essencial para compilar as entidades (Desktop, Notebook, etc.)

## Estrutura das Telas

### ClienteFrame
- CRUD completo de clientes
- Validação de CPF/CNPJ
- Formatação automática de máscaras
- Validação de contatos (email, telefone)

### EquipamentoFrame
- CRUD de Desktop e Notebook
- Seleção de tipo de equipamento
- Propriedades específicas por tipo
- Validação de valores

### OrdemServicoFrame
- **Aba Incluir:** Criar nova ordem de serviço
- **Aba Cancelar:** Cancelar ordem existente (máximo 2 dias após abertura)
- **Aba Fechar:** Fechar ordem com relatório final
- Busca de ordens por número
- Exibição de informações completas

## Solução de Problemas

### Erro: "Cannot resolve symbol 'Lombok'"
- Verifique se o plugin Lombok está instalado
- Verifique se o processamento de anotações está habilitado
- Verifique se o JAR do Lombok está nas dependências

### Erro: "ClassNotFoundException"
- Verifique se todos os JARs estão no classpath
- Recompile o projeto completamente (`Build` → `Rebuild Project`)

### Tela não abre
- Verifique se há erros no console
- Certifique-se de que o Java Swing está disponível (JDK, não JRE)
- Teste executar outras telas simples do Swing primeiro

## Suporte

Para dúvidas ou problemas, verifique:
1. Se todas as dependências estão corretamente adicionadas
2. Se o plugin Lombok está instalado e configurado
3. Se o processamento de anotações está habilitado
4. Os logs de erro no console do IntelliJ