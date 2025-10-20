package org.sathisSir.DataInconsistency;

public class PrintTableThread extends Thread {

	Table t;
	int n;

	PrintTableThread(Table t, int n) {
		this.t = t;
		this.n = n;
	}

	public void run() {
		t.printTable(n);
	}

}
