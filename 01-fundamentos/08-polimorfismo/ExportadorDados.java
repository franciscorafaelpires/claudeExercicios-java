/**
 * Exemplo: Exportador de Dados - Polimorfismo com desacoplamento
 *
 * Conceitos ensinados:
 * - Código desacoplado: quem usa não sabe qual implementação está rodando
 * - Trocar implementação sem mudar o código cliente
 * - Polimorfismo como base para extensibilidade
 *
 * CENÁRIO: Sistema que exporta dados em diferentes formatos (CSV, JSON, XML).
 */
public class ExportadorDados {
    public static void main(String[] args) {
        System.out.println("=== EXPORTADOR DE DADOS ===\n");

        // Dados a exportar
        String[][] dados = {
            {"Nome", "Idade", "Cidade"},
            {"João", "30", "São Paulo"},
            {"Maria", "25", "Rio de Janeiro"},
            {"Pedro", "35", "Belo Horizonte"}
        };

        // Criando diferentes exportadores
        Exportador csvExporter = new ExportadorCSV();
        Exportador jsonExporter = new ExportadorJSON();
        Exportador xmlExporter = new ExportadorXML();

        // POLIMORFISMO: O mesmo método "exportar" gera saídas totalmente diferentes!
        System.out.println("--- Exportação CSV ---");
        csvExporter.exportar(dados);

        System.out.println("\n--- Exportação JSON ---");
        jsonExporter.exportar(dados);

        System.out.println("\n--- Exportação XML ---");
        xmlExporter.exportar(dados);

        // DESACOPLAMENTO: Podemos trocar o formato sem mudar o processamento!
        System.out.println("\n--- Processamento genérico ---");
        processarRelatorio(csvExporter, dados);
        processarRelatorio(jsonExporter, dados);
    }

    // Método que aceita QUALQUER exportador (desacoplado do tipo concreto)
    static void processarRelatorio(Exportador exportador, String[][] dados) {
        System.out.println("\n  Gerando relatório em formato: " + exportador.getFormato());
        exportador.exportar(dados);
        System.out.println("  ✅ Relatório gerado!\n");
    }
}

// Classe base
class Exportador {
    public void exportar(String[][] dados) {
        System.out.println("Exportando dados genéricos...");
    }

    public String getFormato() {
        return "Genérico";
    }
}

// Exportador CSV
class ExportadorCSV extends Exportador {
    @Override
    public void exportar(String[][] dados) {
        for (String[] linha : dados) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < linha.length; i++) {
                sb.append(linha[i]);
                if (i < linha.length - 1) sb.append(",");
            }
            System.out.println("  " + sb);
        }
    }

    @Override
    public String getFormato() { return "CSV"; }
}

// Exportador JSON
class ExportadorJSON extends Exportador {
    @Override
    public void exportar(String[][] dados) {
        if (dados.length < 2) return;
        String[] headers = dados[0];

        System.out.println("  [");
        for (int i = 1; i < dados.length; i++) {
            System.out.print("    {");
            for (int j = 0; j < headers.length; j++) {
                System.out.printf(" \"%s\": \"%s\"", headers[j], dados[i][j]);
                if (j < headers.length - 1) System.out.print(",");
            }
            System.out.print(" }");
            if (i < dados.length - 1) System.out.println(",");
            else System.out.println();
        }
        System.out.println("  ]");
    }

    @Override
    public String getFormato() { return "JSON"; }
}

// Exportador XML
class ExportadorXML extends Exportador {
    @Override
    public void exportar(String[][] dados) {
        if (dados.length < 2) return;
        String[] headers = dados[0];

        System.out.println("  <registros>");
        for (int i = 1; i < dados.length; i++) {
            System.out.println("    <registro>");
            for (int j = 0; j < headers.length; j++) {
                System.out.printf("      <%s>%s</%s>%n",
                        headers[j].toLowerCase(), dados[i][j], headers[j].toLowerCase());
            }
            System.out.println("    </registro>");
        }
        System.out.println("  </registros>");
    }

    @Override
    public String getFormato() { return "XML"; }
}
