package LearningCategory; 
public class ProgrammingLanguageSelect  
{ 
    String option; 
    String[] languages = new String[4]; 
    Scanner sc = new Scanner(System.in); 
    public String selectProgrammingLanguage()  
   { 
        System.out.println("Available Programming Languages:"); 
        languages[0] = "C"; 
        languages[1] = "Java"; 
        languages[2] = "C++"; 
        languages[3] = "Python"; 
        for (int i = 0; i < 4; i++)  
        { 
            System.out.print((i + 1) + "." + languages[i]+"\t"); 
        }