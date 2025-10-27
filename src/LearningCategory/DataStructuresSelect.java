package LearningCategory; 
public class DataStructuresSelect  
{ 
    String option; 
    String[] dataStructures = new String[4]; 
    Scanner sc = new Scanner(System.in); 
    public String selectDataStructures()  
    { 
        System.out.println("Available Data Structures Options:"); 
        dataStructures[0] = "Arrays"; 
        dataStructures[1] = "Linked Lists"; 
        dataStructures[2] = "Stacks"; 
        dataStructures[3] = "Queues"; 
        for (int i = 0; i < 4; i++) { 
            System.out.print((i + 1) + "." + dataStructures[i]+"\t"); 
        }