package COREJAVA;

 abstract class Sub1 {

		int a=10;
		abstract void meth();
		abstract void meth2();
		void me() {
			System.out.println("Normal");
		}
 }
		abstract class Animal{
			abstract void sound() ;
			void eat(){
				System.out.println("This animal eats food");
			}
		}
		class dog extends Animal{
//			void bark() {
				void sound() {
					System.out.println("dog barks");
					
				}
			}

		public class Sub{
			public static void main(String[] args) {
			Animal a = new dog();
	a.sound();
	a.eat();
		
		}
		}

