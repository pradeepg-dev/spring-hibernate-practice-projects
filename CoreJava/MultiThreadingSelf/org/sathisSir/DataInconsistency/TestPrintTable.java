package org.sathisSir.DataInconsistency;

public class TestPrintTable {
	public static void main(String[] args) {
		Table t = new Table();
		PrintTableThread t1 = new PrintTableThread(t, 2);
		PrintTableThread t2 = new PrintTableThread(t, 3);
		PrintTableThread t3 = new PrintTableThread(t, 5);
		t1.start();
		t2.start();
		t3.start();
	}
}
/*
 * 
 * In the above example the threads t1,t2,t3 are trying to access the same
 * resource ( t) at a time which will result in an incosistence output.
 * 
 */
