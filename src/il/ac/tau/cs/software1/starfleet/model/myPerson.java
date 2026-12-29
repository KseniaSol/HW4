package il.ac.tau.cs.software1.starfleet.model;
import java.util.Objects;

abstract class myPerson implements CrewMember {
    private int age;
    private int yearsInService;
    private String name;

    protected void setName(String name) { 
        this.name = name; 
    }
    protected void setAge(int age) { 
        this.age = age; 
    }
    protected void setYearsInService(int yearsInService) { 
        this.yearsInService = yearsInService; 
    }

	public String getName(){
        return this.name;
    }

	public int getAge(){
        return this.age;
    }

    public int getYearsInService(){
        return this.yearsInService;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof myPerson)) {
            return false;
        }
        myPerson person = (myPerson) object;
        return Objects.equals(this.name, person.name);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

}
