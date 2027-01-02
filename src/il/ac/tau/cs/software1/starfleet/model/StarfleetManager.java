package il.ac.tau.cs.software1.starfleet.model;


import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;


public class StarfleetManager {

	/**
	 * Returns a list containing string representation of all fleet ships, sorted in descending order by
	 * fire power, and then in descending order by commission year, and finally in ascending order by
	 * name
	 */

	public static List<String> getShipDescriptionsSortedByFirePowerAndCommissionYear (Collection<Spaceship> fleet) {
		List<Spaceship> ships = new ArrayList<>(fleet);

    	Collections.sort(ships, new Comparator<Spaceship>() {
        	@Override
        	public int compare(Spaceship s1, Spaceship s2) {
            	int firePowerCompare = Integer.compare(s2.getFirePower(), s1.getFirePower()); //comparing fire power
            	if (firePowerCompare != 0) {
                	return firePowerCompare; //return their order
            	}
			//same fire power, moving to comparing:
            int yearCompare = Integer.compare(s2.getCommissionYear(), s1.getCommissionYear());
            if (yearCompare != 0) {
                return yearCompare;
            }
			//same year, then:
            String name1 = s1.getName();
            String name2 = s2.getName();
            if (name1 == null && name2 == null) { 
                return 0; //avoid null exception
            }
            if (name1 == null) {
                return -1;
            }
            if (name2 == null) {
                return 1;
            }
            return name1.compareTo(name2);
        	}
    	}
		);

    	List<String> descriptions = new ArrayList<>(ships.size());
    	for (Spaceship ship : ships) {
        	descriptions.add(ship.toString());
    		}
    	return descriptions;
	}

	/**
	 * Returns a map containing ship type names as keys (the class name) and the number of instances created for each type as values
	 */
	public static Map<String, Integer> getInstanceNumberPerClass(Collection<Spaceship> fleet) {
		Map<String, Integer> count = new HashMap<>();

		for (Spaceship ship : fleet){
			String className = ship.getClass().getSimpleName();
			if (count.containsKey(className)){
				count.put(className, count.get(className) + 1);
			} 
			else {
    			count.put(className, 1);
			} 
		}
		return count;
	}


	/**
	 * Returns the total annual maintenance cost of the fleet (which is the sum of maintenance costs of all the fleet's ships)
	 */
	public static int getTotalMaintenanceCost (Collection<Spaceship> fleet) {
		int count = 0;

		for (Spaceship ship : fleet){
			count += ship.getAnnualMaintenanceCost();
		}
		return count;
	}


	/**
	 * Returns a set containing the names of all the fleet's weapons installed on any ship
	 */
	public static Set<String> getFleetWeaponNames(Collection<Spaceship> fleet) {
		Set<String> allWeapons = new HashSet<>();

		if (fleet == null) {
        	return allWeapons;
    	}

		for (Spaceship ship : fleet) {
        	if (ship instanceof myBattleShip) {
            	myBattleShip battleShip = (myBattleShip) ship;
            	List<Weapon> weapons = battleShip.getWeapon(); 
            	if (weapons != null) {
                	for (Weapon weapon : weapons) {
                    	if (weapon != null && weapon.getName() != null) {
                        	allWeapons.add(weapon.getName());
                    	}
                	}
            	}
        	}
    	}
		return allWeapons;
	}

	/*
	 * Returns the total number of crew-members serving on board of the given fleet's ships.
	 * This method is given to you as an example. Do not change it.
	 */
	public static int getTotalNumberOfFleetCrewMembers(Collection<Spaceship> fleet) {
		int numberOfCrewMembers = 0;
		for (Spaceship ship : fleet) {
			numberOfCrewMembers += ship.getCrewMembers().size();
		}
		return numberOfCrewMembers;

	}

	/*
	 * Returns the average age of all officers serving on board of the given fleet's ships.
	 * This method is given to you as well, but it has a bug: see Question 10.
	 */
	public static float getAverageAgeOfFleetOfficers(Collection<Spaceship> fleet) {
		int sumOfAges = 0;
		int numberOfOfficers = 0;
		for (Spaceship ship : fleet) {
			for (CrewMember crewMember : ship.getCrewMembers()) {
				if (crewMember instanceof Officer) {
					sumOfAges += crewMember.getAge();
					numberOfOfficers++;
				}
			}
		}
		return (float) sumOfAges / numberOfOfficers;
	}

	/*
	 * Returns a map mapping the highest ranking officer on each ship (as keys), to his ship (as values).
	 * Ships that have no officers are ignored.
	 */
	public static Map<Officer, Spaceship> getHighestRankingOfficerPerShip(Collection<Spaceship> fleet) {
		Map<Officer, Spaceship> highestOfficers = new HashMap<>();

		if (fleet == null) {
        		return highestOfficers;
    			}

		for (Spaceship ship : fleet){
			Set<? extends CrewMember> crew = ship.getCrewMembers();
			if (crew == null || crew.isEmpty()) {
            	continue;
        	}
        	Officer highestOfficer = null;
        	for (CrewMember member : crew) {
            	if (member instanceof Officer) {
                	Officer officer = (Officer) member;
                	if (highestOfficer == null || officer.getRank().compareTo(highestOfficer.getRank()) > 0) {
                    	highestOfficer = officer;
                	}
            	}
        	}

        	if (highestOfficer != null) {
            	highestOfficers.put(highestOfficer, ship);
        	}
		}
		return highestOfficers;
	}

	/*
	 * Returns a List of entries representing ranks and their occurrences.
	 * Each entry represents a pair composed of an officer rank, and the number of its occurrences among starfleet personnel.
	 * The returned list is sorted ascendingly based on the number of occurrences, and ranks with the same
	 * number of occurrences are sorted ascendingly by rank. Ranks that no officer has are not included.
	 */
	public static List<Map.Entry<OfficerRank, Integer>> getOfficerRanksSortedByPopularity(Collection<Spaceship> fleet) {
		Map<OfficerRank, Integer> officerPopularity = new HashMap<>();
    	
		if (fleet == null) {
        	return new ArrayList<>();
    	}

    	for (Spaceship ship : fleet) {
        	if (ship == null || ship.getCrewMembers() == null) {
            	continue;
        	}
        	for (CrewMember member : ship.getCrewMembers()) {
            	if (member instanceof Officer) {
                	Officer officer = (Officer) member;
                	OfficerRank rank = officer.getRank();
                	if (rank != null) {
                    	officerPopularity.put(rank, officerPopularity.getOrDefault(rank, 0) + 1);
                	}
            	}
        	}
    	}

    	List<Map.Entry<OfficerRank, Integer>> sortedRanks = new ArrayList<>(officerPopularity.entrySet());

    	Collections.sort(sortedRanks, new Comparator<Map.Entry<OfficerRank, Integer>>() {
        	@Override
        	public int compare(Map.Entry<OfficerRank, Integer> e1, Map.Entry<OfficerRank, Integer> e2) {
            	int countCompare = Integer.compare(e1.getValue(), e2.getValue());
            	if (countCompare != 0) {
                	return countCompare;
            	}
            	return e1.getKey().compareTo(e2.getKey());
        		}
    		});

    	return sortedRanks;
		}

	}


