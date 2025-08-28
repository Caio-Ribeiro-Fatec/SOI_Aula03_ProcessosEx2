package view;

import controller.KillController;

public class Main {

	public static void main(String[] args) {
		KillController kill = new KillController();
//		kill.mataPid(); //insira um PID aqui
		kill.mataNome("notepad.exe");
	}
}
