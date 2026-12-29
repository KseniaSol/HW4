package il.ac.tau.cs.software1.starfleet.model;
import java.util.Objects;
import java.util.Set;

abstract class myShip implements Spaceship{
    private String name;
    private int commissionYear;
    private float maximalSpeed;
    static final int INITIAL_FIRE_POWER = 10;
    private Set<? extends CrewMember> crewMembers;

    protected myShip(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers) {
        this.name = name;
        this.commissionYear = commissionYear;
        this.maximalSpeed = maximalSpeed;
        this.crewMembers = crewMembers;
    }

	public String getName(){
        return this.name;
    }
    public int getCommissionYear(){
        return this.commissionYear;
    }
	public float getMaximalSpeed(){
        return this.maximalSpeed;
    }
	public int getFirePower(){
        return INITIAL_FIRE_POWER;
    }
	public Set<? extends CrewMember> getCrewMembers(){
        return this.crewMembers;
    }

    public abstract int getAnnualMaintenanceCost();

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof myShip)) {
            return false;
        }
        myShip ship = (myShip) object;
        return Objects.equals(this.name, ship.name);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
    int crewSize = (this.crewMembers == null) ? 0 : this.crewMembers.size();
    return getClass().getSimpleName()
            + "\n\tName=" + this.name
            + "\n\tCommissionYear=" + this.commissionYear
            + "\n\tMaximalSpeed=" + this.maximalSpeed
            + "\n\tFirePower=" + getFirePower()
            + "\n\tCrewMembers=" + crewSize
            + "\n\tAnnualMaintenanceCost=" + getAnnualMaintenanceCost();
}
}
