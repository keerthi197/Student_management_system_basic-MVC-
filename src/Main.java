import Model.Student; 
import View.StudentView;
import Controller.StudentController;
public class Main {
	public static void main(String[] args) {
		Student Model=new Student(4228,"Amrutha","Guntur");
		StudentView View=new StudentView();
		StudentController controller=new StudentController(Model,View);
		controller.display();
	}
}
