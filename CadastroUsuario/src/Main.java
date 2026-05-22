import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Date;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Usuario> lista = new ArrayList<>();
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        sdf.setLenient(false); // Impede datas inexistentes como 31/02
        int op = 0;

        do {
            try {
                System.out.println("\n--- SISTEMA ACADÊMICO ---");
                System.out.println("1 - Cadastrar | 2 - Editar | 3 - Listar | 4 - Remover | 5 - Sair");
                System.out.print("Opção: ");
                op = Integer.parseInt(sc.nextLine()); // Usar parseInt evita erros de buffer

                switch (op) {
                    case 1: // CADASTRO
                        System.out.print("1-Aluno ou 2-Professor: ");
                        int tipo = Integer.parseInt(sc.nextLine());

                        // CPF com validação de duplicata e obrigatório
                        String cpfNovo;
                        boolean cpfJaExiste;
                        do {
                            cpfNovo = lerStringObrigatoria(sc, "CPF");
                            cpfJaExiste = false;
                            for (Usuario u : lista) {
                                if (u.getCpf().equals(cpfNovo)) {
                                    cpfJaExiste = true;
                                    System.out.println("[ERRO] CPF já cadastrado!");
                                    break;
                                }
                            }
                        } while (cpfJaExiste);

                        String nome = lerStringObrigatoria(sc, "Nome");
                        Date dataNasc = lerDataObrigatoria(sc, sdf, "Data de Nascimento (dd/mm/aaaa)");

                        if (tipo == 1) {
                            Aluno a = new Aluno();
                            a.setCpf(cpfNovo);
                            a.setNome(nome);
                            a.setDataNascimento(dataNasc);
                            
                            // Campos específicos de Aluno obrigatórios
                            a.setMatricula(lerLongObrigatorio(sc, "Matrícula"));
                            a.setCre(lerDoubleObrigatorio(sc, "CRE"));
                            
                            lista.add(a);
                            System.out.println("Aluno cadastrado com sucesso!");
                        } else {
                            Professor p = new Professor();
                            p.setCpf(cpfNovo);
                            p.setNome(nome);
                            p.setDataNascimento(dataNasc);
                            
                            // Campos específicos de Professor obrigatórios
                            p.setSiape(lerLongObrigatorio(sc, "SIAPE"));
                            p.setCargaHoraria((int) lerLongObrigatorio(sc, "Carga Horária"));
                            
                            lista.add(p);
                            System.out.println("Professor cadastrado com sucesso!");
                        }
                        break;

                    case 2: // EDIÇÃO (Exemplo simplificado usando os mesmos métodos)
                        if (lista.isEmpty()) {
                            System.out.println("\n[AVISO] Lista vazia.");
                        } else {
                            System.out.print("CPF para editar: ");
                            String cpfBusca = sc.nextLine();
                            Usuario encontrado = null;
                            for (Usuario u : lista) {
                                if (u.getCpf().equals(cpfBusca)) {
                                    encontrado = u;
                                    break;
                                }
                            }

                            if (encontrado != null) {
                                System.out.println("Editando: " + encontrado.getNome());
                                encontrado.setNome(lerStringObrigatoria(sc, "Novo Nome"));
                                encontrado.setCpf(lerStringObrigatoria(sc, "Novo CPF"));
                                
                                if (encontrado instanceof Aluno) {
                                    ((Aluno) encontrado).setMatricula(lerLongObrigatorio(sc, "Nova Matrícula"));
                                    ((Aluno) encontrado).setCre(lerDoubleObrigatorio(sc, "Novo CRE"));
                                } else {
                                    ((Professor) encontrado).setSiape(lerLongObrigatorio(sc, "Novo SIAPE"));
                                    ((Professor) encontrado).setCargaHoraria((int) lerLongObrigatorio(sc, "Nova Carga"));
                                }
                                System.out.println("Dados atualizados!");
                            } else {
                                System.out.println("Usuário não encontrado.");
                            }
                        }
                        break;

1                    case 3: // LISTAR
                        if (lista.isEmpty()) System.out.println("Lista vazia.");
                        else for (Usuario u : lista) u.exibir();
                        break;

                    case 4: // REMOVER
                        System.out.print("Nome para remover: ");
                        String nomeRem = sc.nextLine();
                        lista.removeIf(u -> u.getNome().equalsIgnoreCase(nomeRem));
                        break;
                }
            } catch (Exception e) {
                System.out.println("[ERRO] Entrada inválida. Tente novamente.");
            }
        } while (op != 5);
        sc.close();
    }

    // --- MÉTODOS DE VALIDAÇÃO ---

    public static String lerStringObrigatoria(Scanner sc, String campo) {
        String res;
        do {
            System.out.print(campo + ": ");
            res = sc.nextLine().trim();
            if (res.isEmpty()) System.out.println("[ERRO] " + campo + " não pode ser vazio!");
        } while (res.isEmpty());
        return res;
    }

    public static long lerLongObrigatorio(Scanner sc, String campo) {
        while (true) {
            try {
                System.out.print(campo + ": ");
                return Long.parseLong(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("[ERRO] Digite apenas números para " + campo + "!");
            }
        }
    }

    public static double lerDoubleObrigatorio(Scanner sc, String campo) {
        while (true) {
            try {
                System.out.print(campo + ": ");
                return Double.parseDouble(sc.nextLine().replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("[ERRO] Digite um valor numérico válido (ex: 8.5)!");
            }
        }
    }

    public static Date lerDataObrigatoria(Scanner sc, SimpleDateFormat sdf, String campo) {
        while (true) {
            try {
                System.out.print(campo + ": ");
                return sdf.parse(sc.nextLine());
            } catch (Exception e) {
                System.out.println("[ERRO] Formato de data inválido! Use dd/mm/aaaa.");
            }
        }
    }
}