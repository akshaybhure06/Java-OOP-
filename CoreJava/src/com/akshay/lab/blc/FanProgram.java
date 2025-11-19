package com.akshay.lab.blc;

public class FanProgram {
 public String FanName;
public String CoilName;
public int FanWings;

public void SwitchOn()
{
System.out.println("Fan Name :"+FanName);
System.out.println("Fan Coil :"+CoilName);
System.out.println("Fan Wing :"+FanWings);
System.out.println("Fan is switched ON");
}

public void SwitchOFF()
{
	System.out.println("Fan is switched OFF");
}

}
