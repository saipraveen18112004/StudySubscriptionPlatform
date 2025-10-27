package LearningCategory; 
public class WebDevelopmentSelect  
{ 
    String option; 
    String[] webTech = new String[4]; 
    Scanner sc = new Scanner(System.in); 
    public String selectWebDevelopmentTechnology()  
   { 
        System.out.println("Available Web Development Technologies:"); 
        webTech[0] = "HTML"; 
        webTech[1] = "CSS"; 
        webTech[2] = "JavaScript"; 
        webTech[3] = "SQL"; 
        for (int i = 0; i < 4; i++)  
 
{ 
            System.out.print((i + 1) + "." + webTech[i]+"\t"); 
        }