package oops;

class hospital_ {
 void name(String name) {
	 System.out.println("Hospital name is"+ name);
 }
}

class Doctor extends hospital_{
	void doc_name(String doc_name) {
		System.out.println("Doctor name is"+doc_name);
	}
	void doc_task(String doc_task) {
		System.out.println("Doctor task is"+doc_task);
	}
}
class Nurse extends hospital_{
	void nurse_name(String nurse_name) {
		System.out.println("Nurse name is"+nurse_name);
	}
	void Nur_task(String Nur_task) {
		System.out.println("nurse task is"+Nur_task);
	}
}
class accountant extends hospital_{
	void acc_name(String acc_name) {
		System.out.println("Accountant  name is"+ acc_name);
	}
	void acc_task(String acc_task) {
		System.out.println("Accountant name is"+acc_task);
		}
}
class Gynac extends Doctor{
	void gyno_name(String gyno_name) {
		System.out.println("Gyno name is"+gyno_name);
	}
}
class Endo extends Doctor{
	void endo(String endo) {
		System.out.println("Endo name is "+ endo);
	}
}
class Cardic extends Doctor{
	void cardic_nam(String cardic_nam ){
		System.out.println("Cardic name is "+ cardic_nam);
	}
}
class payments extends accountant{
	void acc_name(String acc_name) {
		System.out.println("acc_name is"+acc_name);
	}
}
class doccumentation extends accountant{
	void docc_details(String docc_details) {
		System.out.println("doc type is "+docc_details);
	}
}
public class hospital{
	public static void main(String[] args) {
		Gynac gyn=new Gynac();
		gyn.doc_name("Ram");
		gyn.name("Apollo");
	    gyn.doc_name("Dr. Ram");
	    gyn.doc_task("Gynecology");
	    gyn.gyno_name("Dr. Ramani");
		
	}
}