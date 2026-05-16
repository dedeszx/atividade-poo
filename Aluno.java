// Davi Augusto Domingos da SIlva Alves
//1261944157
public class Aluno {
    public String nome;
    public String matricula;
    public double nota1;
    public double nota2;
    public Aluno() {
    }
    public double calcularMedia() {
        return (nota1 + nota2) / 2;
    }
    public boolean aprovado() {
        return calcularMedia() >= 6;
        }
    public void exibirBoletim() {
        System.out.println("Nome: " + nome);
        System.out.println("Matrícula: " + matricula);
        System.out.println("Nota 1: " + nota1);
        System.out.println("Nota 2: " + nota2);
        System.out.println("Média: " + calcularMedia());
        System.out.println(" "+aprovado());
    }
}

