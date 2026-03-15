package learnpath;

import java.util.Scanner;

public class LearnerHashing {

    int learnerID[] = new int[10];
    String learnerName[] = new String[10];

    int hash(int id) {
        return id % 10;
    }

    public void addLearner(Scanner sc) {

        System.out.print("Enter Learner ID -> ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Learner Name -> ");
        String name = sc.nextLine();

        int index = hash(id);

        learnerID[index] = id;
        learnerName[index] = name;

        System.out.println("Learner Stored in Hash Table");
    }

    public void displayLearners() {

        System.out.println("Learners List:");

        for (int i = 0; i < 10; i++) {

            if (learnerName[i] != null)
                System.out.println(learnerID[i] + " -> " + learnerName[i]);
        }
    }

    public void sortLearners() {

        for (int i = 0; i < 9; i++) {

            for (int j = 0; j < 9 - i; j++) {

                if (learnerName[j] != null && learnerName[j + 1] != null) {

                    if (learnerName[j].compareTo(learnerName[j + 1]) > 0) {

                        String temp = learnerName[j];
                        learnerName[j] = learnerName[j + 1];
                        learnerName[j + 1] = temp;
                    }
                }
            }
        }

        System.out.println("Learners Sorted");
    }
}