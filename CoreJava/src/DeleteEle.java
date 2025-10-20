class DeleteEle {
	public static void main(String[] args) {
		int arr[] = { 10, 20, 30, 40, 50 };
		int nar[] = new int[arr.length - 1];
		int del = 2, index = 0;
		for (int i = 0; i < arr.length; i++) {
			if (del != i) {
				nar[index] = arr[i];
				index++;
			}
		}
		for (int i : nar) {
			System.out.print(i);//10204050
		}
	}
}
