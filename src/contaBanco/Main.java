package contaBanco;

public class Main {
        public static void main(String[] args) {
            ContaBanco joao = new ContaBanco();

            joao.setNumConta(202501);
            joao.setDono("João");
            joao.abrirConta("CP");
            joao.depositar(1500.00f);
            joao.sacar(280.00f);
            joao.sacar(1370.00f);
            joao.fecharConta();
            joao.estadoAtual();
        }
}
