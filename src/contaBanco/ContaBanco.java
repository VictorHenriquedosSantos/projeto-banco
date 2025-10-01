package contaBanco;


import java.util.Objects;

public class ContaBanco {
    public int numConta;
    protected String tipoConta;
    private String dono;
    private float saldo;
    private boolean status;

    public void estadoAtual(){
        System.out.println("-----------------------------");
        System.out.println("Numero da conta: " + this.getNumConta());
        System.out.println("Tipo: " + this.getTipoConta());
        System.out.println("Dono: " + this.getDono());
        System.out.println("Saldo: " + this.getSaldo());
        System.out.println("Status: " + this.getStatus());
    }

    public void abrirConta(String conta) {
        this.setTipoConta(conta);
        setStatus(true);
        if (Objects.equals(conta, "CC")) {
            this.setSaldo(50f);
        } else if (Objects.equals(conta, "CP")) {
            this.setSaldo(150f);
        }
        System.out.println("Conta aberta com sucesso!");
    }

    public boolean fecharConta() {
        if (this.getSaldo() != 0) {
            System.out.println("Não e posivel fechar a conta, saldo atual: " + saldo);
            return setStatus(false);
        } else {
            System.out.println("Conta fechada com sucesso");
            return setStatus(true);
        }
    }

    public void depositar(float valor) {
        if (this.getStatus()) {
            this.setSaldo(this.getSaldo() + valor);
            System.out.printf("Deposito realizado na conta de %s no valor de %s%n", this.getDono(), valor);
        } else {
            System.out.println("Não é possível depositar em conta fechada");
        }
    }

    public void sacar(float saca) {
        if (this.getStatus()) {
            if (this.getSaldo() >= saca) {
                this.setSaldo(this.getSaldo() - saca);
                System.out.printf("Saque realizado na conta de %s no valor de %s%n", this.getDono(), saca);
            } else {
                System.out.println("Saldo insuficiente");
            }
        } else {
            System.out.println("Impossível sacar, abra uma conta");
        }
    }

    public void pagarMensal() {
        int mensalidade = 0;
        if (this.getTipoConta().equals("CC")) {
            mensalidade = 12;
        } else if (this.getTipoConta().equals("CP")) {
            mensalidade = 20;
        }

        if (this.getStatus()) {
            if (this.getSaldo() > mensalidade) {
                this.setSaldo(this.getSaldo() - mensalidade);
            } else {
                System.out.println("Valor insuficiente");
            }
        } else {
            System.out.println("Impossível pagar");
        }
    }

    public ContaBanco() {
        this.setSaldo(0);
        this.setStatus(false);
    }

    public int getNumConta() {
        return numConta;
    }

    public void setNumConta(int numConta) {
        this.numConta = numConta;
    }

    public String getDono() {
        return dono;
    }

    public void setDono(String dono) {
        this.dono = dono;
    }

    public String getTipoConta() {
        return tipoConta;
    }

    public void setTipoConta(String tipoConta) {
        this.tipoConta = tipoConta;
    }

    public float getSaldo() {
        return saldo;
    }

    public void setSaldo(float saldo) {
        this.saldo = saldo;
    }

    public boolean getStatus() {
        return status;
    }

    public boolean setStatus(boolean status) {
        this.status = status;
        return status;
    }
}
