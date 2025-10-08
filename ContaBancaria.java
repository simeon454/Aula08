package aula08;

public class ContaBancaria {

	private double saldo;

	public ContaBancaria(double saldoInicial) {
		// TODO Auto-generated constructor stub
	}

	public double getSaldo() {
	return saldo;
	}

	public void depositar(double valor) {
	if (valor > 0) {
	saldo += valor;
	} else {
	System.out.println("Valor de depósito inválido");
	}
	}

	public void sacar(double valor) {
	if (valor > 0 && valor <= saldo) {
	saldo -= valor;
	} else {
	System.out.println("Saque inválido! Verifique o valor");
	}
	}
	}