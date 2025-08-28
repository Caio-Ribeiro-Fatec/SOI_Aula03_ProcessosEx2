package controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class KillController {

	public KillController() {
		super();
	}

	private String os() {
		return System.getProperty("os.name");
	}
	
	public void listaProcessos() {
		String os = os();
		String comando;
		if (os.contains("Windows")) {
			comando = "tasklist /fo table";
		} else {
			comando = "ps -er";
		}

		String[] procArr = comando.split(" ");
			try {
				Process p = Runtime.getRuntime().exec(procArr);
				InputStream fluxo = p.getInputStream();
				InputStreamReader leitor = new InputStreamReader(fluxo);
				BufferedReader buffer = new BufferedReader(leitor);
				String linha = buffer.readLine();
				while (linha != null) {
					System.out.println(linha);
					linha = buffer.readLine();
				}
				buffer.close();
				leitor.close();
				fluxo.close();
			} catch (Exception e) {
				System.err.println(e.getMessage());
			}
		}
	
	public void mataPid(int pid) {
		String os = os();
		String comando;
		if (os.contains("Windows")) {
			comando = "taskkill /pid";
		} else {
			comando = "kill -9";
		}
		StringBuffer buffer = new StringBuffer();
		buffer.append(comando);
		buffer.append(" ");
		buffer.append(pid);
		String[] matar = buffer.toString().split(" ");
		try {
			Runtime.getRuntime().exec(matar);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
			}
	
	public void mataNome(String valor) {
		String os = os();
		String comando;
		if (os.contains("Windows")) {
			comando = "taskkill /im";
		} else {
			comando = "pkill -f";
		}
		StringBuffer buffer = new StringBuffer();
		buffer.append(comando);
		buffer.append(" ");
		buffer.append(valor);
		String[] matar = buffer.toString().split(" ");
		try {
			Runtime.getRuntime().exec(matar);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
