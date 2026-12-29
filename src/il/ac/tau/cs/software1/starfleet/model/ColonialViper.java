package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

/*
 * A colonial viper: a fast battleship whose crew members are all human.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class ColonialViper extends myBattleShip {
	private static final int INITIAL_MAITENENCE_COST = 4000;
	private static final int ENGINE_MAINTENANCE_RATE = 500;
	private static final int PASSENGER_MAINTENANCE_RATE = 500;

	public ColonialViper(String name, int commissionYear, float maximalSpeed, Set<CrewWoman> crewMembers,
			List<Weapon> weapons) {
		super(name, commissionYear, maximalSpeed, crewMembers, weapons);
	}

	@Override
	public int getAnnualMaintenanceCost() {
		Set<? extends CrewMember> crew = getCrewMembers();
		int crewCount = (crew == null) ? 0 : crew.size();
		int engineCost = (int) (ENGINE_MAINTENANCE_RATE * getMaximalSpeed());
		return INITIAL_MAITENENCE_COST + getWeaponsMaintenanceCost() + crewCount*PASSENGER_MAINTENANCE_RATE + engineCost;
	}

}
