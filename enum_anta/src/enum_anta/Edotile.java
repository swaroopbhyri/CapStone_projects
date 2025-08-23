package enum_anta;

interface hospital {
 void doctor();
 void nurse();
 
}

enum patient implements hospital {
 treat {
     public void doctor() {
         System.out.println("Doctor will treat" );
     }

	public void nurse() {
		System.out.println("Nurse will also treat");
		
	}
     
 };


public class Edotile {
 public static void main(String[] args) {
     patient pa = patient.treat;
     pa.doctor(); 
 }
}
}