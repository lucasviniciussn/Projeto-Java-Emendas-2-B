import java.util.Arrays;
import java.util.Date;
import java.util.List;

public class SistemaEmendas {
    public static void main(String[] args) {

        EmendaIndividual emendaIndividual1 = new EmendaIndividual(
            "26150004", 2024, "FUNDO MUNICIPAL DE SAUDE DE JABOATAO DOS GUARARAPES",
            "Clarissa Tércio (PP)", "Transferência Especial"
        );
        emendaIndividual1.adicionarDocumento(new Documento("EMP-IND-01", new Date(), Fase.empenho, 200000.00));
        emendaIndividual1.adicionarDocumento(new Documento("PAG-IND-01", new Date(), Fase.pagamento, 150000.00));

        EmendaIndividual emendaIndividual2 = new EmendaIndividual(
            "29430006", 2024, "UNIVERSIDADE FEDERAL DE PERNAMBUCO (UFPE)",
            "Teresa Leitão (PT)", "Transferência com Finalidade Definida"
        );
        emendaIndividual2.adicionarDocumento(new Documento("EMP-IND-02", new Date(), Fase.empenho, 500000.00));
        emendaIndividual2.adicionarDocumento(new Documento("LIQ-IND-02", new Date(), Fase.liquidacao, 450000.00));
        emendaIndividual2.adicionarConvenio(new Convenio("CVN-UFPE-24", "Apoio à pesquisa acadêmica", 500000.00));

        EmendaIndividual emendaIndividual3 = new EmendaIndividual(
            "38160007", 2023, "FUNDACAO DE CULTURA CIDADE DO RECIFE",
            "Túlio Gadêlha (REDE)", "Transferência Especial"
        );
        emendaIndividual3.adicionarDocumento(new Documento("EMP-IND-03", new Date(), Fase.empenho, 100000.00));
        emendaIndividual3.adicionarDocumento(new Documento("PAG-IND-03", new Date(), Fase.pagamento, 100000.00));


        List<String> membrosBancadaPE = Arrays.asList("Silvio Costa Filho", "Fernando Dueire", "Humberto Costa", "Teresa Leitão", "Túlio Gadêlha");
        EmendaBancada emendaBancada1 = new EmendaBancada(
            "71050014", 2024, "GOVERNO DO ESTADO DE PERNAMBUCO",
            "Bancada de Pernambuco", membrosBancadaPE, "Augusto Coutinho (Republicanos)", "https://www.congresso.gov.br/atas/bancada-pe-2024-01"
        );
        emendaBancada1.adicionarDocumento(new Documento("EMP-BAN-01", new Date(), Fase.empenho, 25300000.00));

        EmendaBancada emendaBancada2 = new EmendaBancada(
            "71050002", 2023, "COMPANHIA DE DESENVOLVIMENTO DOS VALES DO SAO FRANCISCO E DO PARNAIBA (CODEVASF)",
            "Bancada de Pernambuco", membrosBancadaPE, "Fernando Monteiro (PP)", "https://www.congresso.gov.br/atas/bancada-pe-2023-05"
        );
        emendaBancada2.adicionarDocumento(new Documento("EMP-BAN-02", new Date(), Fase.empenho, 50000000.00));
        emendaBancada2.adicionarDocumento(new Documento("PAG-BAN-02", new Date(), Fase.pagamento, 35000000.00));

        EmendaBancada emendaBancada3 = new EmendaBancada(
            "71050010", 2024, "DEPARTAMENTO NACIONAL DE OBRAS CONTRA AS SECAS (DNOCS)",
            "Bancada de Pernambuco", membrosBancadaPE, "Carlos Veras (PT)", "https://www.congresso.gov.br/atas/bancada-pe-2024-03"
        );
        emendaBancada3.adicionarDocumento(new Documento("EMP-BAN-03", new Date(), Fase.empenho, 10000000.00));


        List<String> membrosComissaoSaude = Arrays.asList("Eduardo da Fonte (PP)", "Iza Arruda (MDB)");
        EmendaComissao emendaComissao1 = new EmendaComissao(
            "82000031", 2023, "FUNDACAO OSWALDO CRUZ (FIOCRUZ)","Comissão de Saúde (CSAUDE)", membrosComissaoSaude,
             "https://www.camara.leg.br/csaude/relatorios/2023","https://www.camara.leg.br/csaude"
        );
        emendaComissao1.adicionarDocumento(new Documento("EMP-COM-01", new Date(), Fase.empenho, 500000.00));

        List<String> membrosComissaoEducacao = Arrays.asList("Renildo Calheiros (PCdoB)", "Teresa Leitão (PT)");
        EmendaComissao emendaComissao2 = new EmendaComissao(
            "81000015", 2024, "INSTITUTO FEDERAL DE EDUCACAO, CIENCIA E TECNOLOGIA DE PERNAMBUCO (IFPE)",
            "Comissão de Educação (CE)", membrosComissaoEducacao,"Renildo Calheiros (PCdoB)",
            "https://www.camara.leg.br/ce/relatorios/2024","https://www.camara.leg.br/ce"
        );
        emendaComissao2.adicionarDocumento(new Documento("EMP-COM-02", new Date(), Fase.empenho, 1000000.00));
        emendaComissao2.adicionarDocumento(new Documento("PAG-COM-02", new Date(), Fase.pagamento, 800000.00));

        List<String> membrosComissaoTransportes = Arrays.asList("Fernando Monteiro (PP)", "Clodoaldo Magalhães (PV)");
        EmendaComissao emendaComissao3 = new EmendaComissao(
            "83000001", 2023, "DEPARTAMENTO NACIONAL DE INFRAESTRUTURA DE TRANSPORTES (DNIT)",
            "Comissão de Viação e Transportes (CVT)", membrosComissaoTransportes,
            "Fernando Monteiro (PP)", "https://www.camara.leg.br/cvt/relatorios/2023", "https://www.camara.leg.br/cvt"
        );
        emendaComissao3.adicionarDocumento(new Documento("EMP-COM-03", new Date(), Fase.empenho, 2500000.00));


        EmendaRelator emendaRelator1 = new EmendaRelator(
            "90123456", 2025, "MINISTERIO DO TURISMO",
            "Senador Marcelo Castro", "Augusto Coutinho (Republicanos)", "Relator-Geral do Orçamento", "Prefeitura Municipal de Olinda"
        );
        emendaRelator1.adicionarDocumento(new Documento("EMP-REL-01", new Date(), Fase.empenho, 1500000.00));

        EmendaRelator emendaRelator2 = new EmendaRelator(
            "90654321", 2025, "MINISTERIO DA INTEGRACAO E DO DESENVOLVIMENTO REGIONAL",
            "Senador Marcelo Castro", "Fernando Coelho Filho (UNIÃO)", "Relator-Geral do Orçamento", "Prefeitura Municipal de Petrolina"
        );
        emendaRelator2.adicionarDocumento(new Documento("EMP-REL-02", new Date(), Fase.empenho, 3000000.00));
        emendaRelator2.adicionarDocumento(new Documento("LIQ-REL-02", new Date(), Fase.liquidacao, 2000000.00));

        EmendaRelator emendaRelator3 = new EmendaRelator(
            "90789012", 2025, "MINISTERIO DO DESENVOLVIMENTO AGRARIO E AGRICULTURA FAMILIAR",
            "Senador Marcelo Castro", "Carlos Veras (PT)", "Relator-Geral do Orçamento", "Prefeitura Municipal de Garanhuns"
        );
        emendaRelator3.adicionarDocumento(new Documento("EMP-REL-03", new Date(), Fase.empenho, 750000.00));
        emendaRelator3.adicionarDocumento(new Documento("PAG-REL-03", new Date(), Fase.pagamento, 500000.00));
        
        emendaIndividual1.mostrarDados();
        emendaIndividual2.mostrarDados();
        emendaIndividual3.mostrarDados();
        
        emendaBancada1.mostrarDados();
        emendaBancada2.mostrarDados();
        emendaBancada3.mostrarDados();
        
        emendaComissao1.mostrarDados();
        emendaComissao2.mostrarDados();
        emendaComissao3.mostrarDados();
        
        emendaRelator1.mostrarDados();
        emendaRelator2.mostrarDados();
        emendaRelator3.mostrarDados();
    }
}
