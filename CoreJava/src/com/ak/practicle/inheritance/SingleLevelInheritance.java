package com.ak.practicle.inheritance;

class TemparayEmployee
{
protected int id;
protected String name;
protected double salary;
public TemparayEmployee(int id, String name,double salary)
{
super();
this.id=id;
this.name=name;
this.salary=salary;

}
}

class PermantEmployee extends TemparayEmployee
{
protected String department;
protected String designtion;

public PermantEmployee(int id, String name,double salary,String department,String designtion)
{
super(id,name,salary);
this.department=department;
this.designtion=designtion;
}

@Override
public String toString() {
	return "PermantEmployee [id=" + id + ", name=" + name + ", salary=" + salary + ", department=" + department
			+ ", designtion=" + designtion + "]";
}


}
public class SingleLevelInheritance {

	public static void main(String[] args) {
		
		PermantEmployee permant=new PermantEmployee(01,"Scott",9000,"it","Devloper");
		System.out.println(permant);
	}

}
