package view;

import QuickSort.QuickSort;

public class index {

	public static void main(String[] args) {
		QuickSort sort = new QuickSort();
		int[] v1 = {74, 20, 74, 87, 81, 16, 25, 99, 44, 58};
		int[] v2 = {44, 43, 42, 41, 40, 39, 38};
		int[] v3 = {31, 31, 33, 34, 99, 98, 97, 96};
		
		v1 = sort.quickSort(v1, 0, v1.length - 1);
		v2 = sort.quickSort(v2, 0, v2.length - 1);
		v3 = sort.quickSort(v3, 0, v3.length - 1);
		
		for(int i : v1) {
			System.out.print(i + " ");
		}
		System.out.println("\n");
		for(int i : v2) {
			System.out.print(i + " ");
		}
		System.out.println("\n");
		for(int i : v3) {
			System.out.print(i + " ");
		}

	}

}
