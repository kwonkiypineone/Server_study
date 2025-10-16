public class Demo {
	public static void main(String[] args){
		App app = new App();
		app.run();
	}
}

class App {
	void print(String text){ System.out.println(text); }

	void run(){
		printAll();
	}
	
	void printAll(){
		print("Hello World");
		print("Hello World");
		print("Hello World");
		print("Hello World");
		print("Hello World");
    print("Hello World");
		print("Hello World");
		print("Hello World");
		print("Hello World");
		print("Hello World");
	}	
}
