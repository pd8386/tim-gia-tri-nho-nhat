import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int n;
		System.out.print("Nhap kich thuoc mang: ");
		n = sc.nextInt();
		int[] a = new int[n];
		System.out.println("Nhap vao mang: ");
		for(int i = 0; i < n; i++) {
			System.out.print("a[" + i + "] = ");
			a[i] = sc.nextInt();
		}
		
		System.out.println("\nMang vua nhap: ");
		for(int i = 0; i < n; i++) {
			System.out.println("a[" + i + "] = " + a[i] + " ");
		}
		
		int min = a[0];
		int tmp = 0;
		for(int i = 1; i < n; i++) {
			if(a[i] < min) {
				min = a[i];
				tmp = i;
			}
		}
		
		System.out.print("\nMin = " + min + "\nVi tri = " + tmp);
	}
}
