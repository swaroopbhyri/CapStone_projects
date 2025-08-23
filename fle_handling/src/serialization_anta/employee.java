package serialization_anta;

import java.io.Serializable;

public class employee implements Serializable {
int id;
String name;
public void employee1(int id,String name) {
	// TODO Auto-generated constructor stub
	this.id=id;
	this.name=name;
}
public String toString() {
	return id+ "  "+name;
}
}
