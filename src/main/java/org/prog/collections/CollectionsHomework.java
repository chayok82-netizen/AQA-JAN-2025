package org.prog.collections;

//TODO: write collection of cars (MAP/SET/LIST)
//TODO: WHERE: CAR CAN HAVE NO OWNER
//TODO: WHERE: CAR CAN HAVE 1 OR MORE OWNERS
//TODO: Write method that will print all owners sharing car

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * Car1 -> John
 * Car2 -> John, Jane
 * Car3 -> Jane
 * Car4 ->
 * Car5 -> Sarah, Peter
 * Car6 -> Peter
 * Car7 -> Bob
 * Car8 -> Ivy
 * expected result: Peter, Sarah, John, Jane
 */

public class CollectionsHomework {

    public static void main(String[] args) {

                Map<String, Set<String>> cars = new HashMap<>();

                cars.put("Car1", Set.of("John"));
                cars.put("Car2", Set.of("John", "Jane"));
                cars.put("Car3", Set.of("Jane"));
                cars.put("Car4", Set.of()); // без владельцев
                cars.put("Car5", Set.of("Sarah", "Peter"));
                cars.put("Car6", Set.of("Peter"));
                cars.put("Car7", Set.of("Bob"));
                cars.put("Car8", Set.of("Ivy"));

                System.out.println(cars);
                printSharedOwners(cars);
            }

            public static void printSharedOwners(Map<String, Set<String>> cars) {
                Set<String> result = new HashSet<>();
                for (Set<String> owners : cars.values()) {
                    if (owners.size() > 1) {
                        result.addAll(owners);
                    }
                }
                System.out.println(result);
            }
        }