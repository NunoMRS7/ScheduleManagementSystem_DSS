package UI;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import LN.GestaoHorariosLN;
import LN.SubSistemaAlunos.Aluno;
import LN.SubSistemaUnidadesCurriculares.Turno;
import LN.SubSistemaUnidadesCurriculares.UnidadeCurricular;
import UI.utils.CSVReader;
import java.util.Scanner;


public class Menu {
    private GestaoHorariosLN gestaoHorariosLN = new GestaoHorariosLN();
    private Scanner scanner = new Scanner(System.in);

    public Menu() {
    }

    public void run() {
        menuInicial();
    }

    public void menuInicial() {
        boolean saiu = false;
        while(!saiu) {
            System.out.println("========== MENU INICIAL ==========");
            System.out.println("1. Entrar como aluno");
            System.out.println("2. Entrar como diretor de curso");
            System.out.println("3. Sair");
            System.out.print("Opção: ");
            int opcao = scanner.nextInt();
            switch (opcao) {
                case 1:
                    System.out.print("Insira o seu código de aluno: ");
                    String codAluno = scanner.next();
                    menuAluno(codAluno);
                    break;
                case 2:
                    menuDiretorCurso();
                    break;
                case 3:
                    System.out.println("A sair...");
                    saiu = true;
                    break;
                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        }
    }

    public void menuAluno(String codAluno) {
        boolean saiu = false;
        while(!saiu) {
            System.out.println("========== MENU ALUNO ==========");
            System.out.println("1. Consultar horário");
            System.out.println("2. Sair");
            System.out.print("Opção: ");
            int opcao = scanner.nextInt();
            switch (opcao) {
                case 1:
                    if (this.gestaoHorariosLN.horarioDisponivel(codAluno))
                        System.out.println(this.gestaoHorariosLN.getHorario(codAluno).toString());
                    else
                        System.out.println("Horário indisponível");
                    break;
                case 2:
                    System.out.println("A sair...");
                    saiu = true;
                    break;
                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        }
    }

    public void menuDiretorCurso() {
        boolean saiu = false;
        while(!saiu) {
            System.out.println("========== MENU DIRETOR DE CURSO ==========");
            System.out.println("1. Importar lista de alunos");
            System.out.println("2. Alocar alunos aos turnos automaticamente");
            System.out.println("3. Alocar aluno a um turno manualmente");
            System.out.println("4. Sair");
            System.out.print("Opção: ");
            int opcao = scanner.nextInt();
            switch (opcao) {
                case 1:
                    System.out.print("Indique o caminho para o ficheiro com a lista de alunos: ");
                    String caminhoFicheiro = scanner.next();
                    try {
                        processCSV(caminhoFicheiro);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    break;
                case 2:
                    List<UnidadeCurricular> ucs = this.gestaoHorariosLN.exibirUnidadesCurriculares();
                    List<String> ucsComPoliticas = new ArrayList<>();

                    System.out.println("Escolha as UC's que pretende aplicar as políticas:");
                    for (UnidadeCurricular uc : ucs) {
                        if(uc.getPolitica().getNome().equals("Sem política")) {
                            continue;
                        }

                        System.out.print("UC: " + uc.getNome() + " -> " + uc.getPolitica().getNome() + " (y/n): ");
                        String resposta = scanner.next().toLowerCase();
                        if (resposta.equals("y")) {
                            ucsComPoliticas.add(uc.getCodUC());
                        }
                    }

                    this.gestaoHorariosLN.alocarAlunosAutomaticamente(ucsComPoliticas);
                    break;
                case 3:
                    List<UnidadeCurricular> listaUCs = this.gestaoHorariosLN.exibirUnidadesCurriculares();

                    System.out.println("UC's disponíveis:");
                    for (UnidadeCurricular uc : listaUCs) {
                        System.out.println("UC: " + uc.getNome() + "-> Código da UC: " + uc.getCodUC());
                    }

                    System.out.println("Em qual UC vão ser aplicadas as alterações?");
                    System.out.print("Código da UC: ");
                    String codUC = scanner.next();
                
                    System.out.println("Em seguida, apresentam-se todos os alunos que não possuem turno e quais os turnos disponíveis da UC");
                    System.out.println("Alunos sem turno na UC:");
                    System.out.println(this.gestaoHorariosLN.exibirAlunosSemTurno(codUC).toString());
                    System.out.println("Turnos disponíveis na UC:");
                    System.out.println(this.gestaoHorariosLN.exibirTurnosUC(codUC).toString());
                
                    System.out.println("Selecione um aluno da lista apresentada e um turno específico para alocá-lo");
                    System.out.print("Código do aluno: ");
                    String codAluno = scanner.next();
                    System.out.print("Código do turno: ");
                    String codTurno = scanner.next();
                
                    if (this.gestaoHorariosLN.turnoDisponivel(codUC, codTurno)) {
                        Turno turnoAtualizado = this.gestaoHorariosLN.alocarAlunoTurno(codAluno, codUC, codTurno);
                        System.out.println("Turno após a alocação realizada:");
                        System.out.println(turnoAtualizado.toString());
                    } else {
                        System.out.println("Turno indisponível");
                    }
                    break;
                case 4:
                    System.out.println("A sair...");
                    saiu = true;
                    break;
                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        }
    }
    
    public void processCSV(String filePath) throws IOException {
        CSVReader csvReader = new CSVReader();
        List<Aluno> alunos = csvReader.readAlunos(filePath);
        Map<String, List<String>> alunosPorUC = csvReader.readAlunosPorUC(filePath);
        List<UnidadeCurricular> unidadesCurriculares = csvReader.readUnidadesCurriculares(filePath);

        System.out.println("A inserção de alunos começou, por favor aguarde...");

        if (gestaoHorariosLN.validaListaAlunos(alunos)) {
            gestaoHorariosLN.registaListaAlunos(alunos);

            System.out.println("A inserção de alunos terminou com sucesso!");
            System.out.println("A inserção de unidades curriculares e alunos por UC começou, por favor aguarde...");

            gestaoHorariosLN.registaAlunosPorUC(unidadesCurriculares, alunosPorUC);

            System.out.println("A inserção de unidades curriculares e alunos por UC terminou com sucesso!");
        }
    }
}
