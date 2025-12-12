package COREJAVA;
import java.util.Scanner;
import java.util.ArrayList;
class student {
int id;
String name;
double percentage;
student(int id, String name, double percentage){
	this.id=id;
	this.name=name;
	this.percentage=percentage;
}

}
public class CampusDriveCheck{
	public static void main(String[]args) {
		ArrayList<student> eligibleList= new ArrayList<>();
		ArrayList<student> noteligibleList= new ArrayList<>();
		System.out.print("Enter number of student:");
		 Scanner sc = new Scanner(System.in);
		int n= sc.nextInt();
		sc.nextLine();
		for(int i=0;i<n;i++) {
			System.out.println("\n Enter Details for student"+(i+1));
			System.out.print("enter id:");
			int id= sc.nextInt();
			sc.nextLine();
			System.out.print("Enter the name:");
			String name= sc.nextLine();
			System.out.print("Enter percentage:");
			double percentage= sc.nextDouble();
			 student s= new  student(id, name, percentage);
			 if(percentage>=60) {
				 eligibleList.add(s);
			 }
			 else {
				 noteligibleList.add(s);
			 }
		}
		System.out.println("/n eligible student list");
		for(student s: eligibleList) {
			System.out.println("Id:"+s.id+"\name:"+s.name +"\n percentage:"+s.percentage);
		}
		System.out.println("\n not eligible student list");
		for(student s: noteligibleList) {
			sc.close();
		}
	}
}