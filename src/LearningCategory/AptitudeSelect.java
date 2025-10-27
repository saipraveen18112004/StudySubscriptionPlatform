package LearningCategory;  
public class AptitudeSelect  
{ 
    String option; 
    String[] aptitude = new String[3]; 
    Scanner sc = new Scanner(System.in); 
    public String selectAptitude()  
    { 
        System.out.println("Available Aptitude Options:"); 
        aptitude[0] = "Logical Reasoning"; 
        aptitude[1] = "Verbal Reasoning"; 
        aptitude[2] = "Quantitative Analysis"; 
        for (int i = 0; i < 3; i++)  
        { 
            System.out.print((i + 1) + "." + aptitude[i]+"\t"); 
        }