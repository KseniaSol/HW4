package il.ac.tau.cs.software1.starfleet.model;
import java.util.List;
import java.util.Set;

abstract class myBattleShip extends myShip{
    private List<Weapon> weapons;

     protected myBattleShip(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers, List<Weapon> weapons) {
        super(name, commissionYear, maximalSpeed, crewMembers);
        this.weapons = weapons;
    }

    public List<Weapon> getWeapon() {
        return this.weapons;
    }

    @Override
    public int getFirePower() {
        int totalFirePower = super.getFirePower();
        if (this.weapons != null) {
            for (Weapon weapon : this.weapons) {
                if (weapon != null) {
                    totalFirePower += weapon.getFirePower();
                }
            }
        }
        return totalFirePower;
    }

    protected int getWeaponsMaintenanceCost() {
        int total = 0;
        if (this.weapons != null) {
            for (Weapon weapon : this.weapons) {
                total += weapon.getAnnualMaintenanceCost();
            }
        }
        return total;
    }

    @Override
    public String toString() {
        return super.toString() + "\n\tWeaponArray=" + this.weapons;
    }
}