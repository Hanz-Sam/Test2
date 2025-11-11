package pojo;

public class Student{
	private int id;
	private String name;
	private Integer age;
	
	public Student(int id, String name, Integer age){
		this.id = id;
		this.name = name;
		this.age = age;
	}
	
	public Student(String name, Integer age){
		this.name = name;
		this.age = age;
	}
	
	public void setId(int id){
		this.id = id;
	}
	
	public int getId(){
		return id;
	}
	
	public void setName(String name){
		this.name = name;
	}
	
	public String getName(){
		return name;
	}
	
	public void setAge(Integer age){
		this.age = age;
	}
	
	public Integer getAge(){
		return age;
	}
	
	@Override
	public String toString(){
		return "Student[id=" + id + ",name=" + name + "]";
	}
	
}