import java.util.Scanner;
class Quiz {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
      
        System.out.println("****** The Computer Quiz ******");
        System.out.println(" ");
         System.out.println("* Instructions *");
        
          System.out.println("A total of 10 question will be given and your knowledge about computers will be tested");
          System.out.println(" ");
          System.out.println(" ");
          int score=0;
           System.out.println("Question 1");
           
            System.out.println("What does CPU stand for?");
            System.out.println("A) Central Process Unit");
            System.out.println("B) Central Processing Unit");
            System.out.println("C) Computer Personal Unit");
            System.out.println("D) Central Program Utility");
            System.out.println(" ");
            char z = sc.next().charAt(0);
          if(z=='B')
          { 
              score++;
          }
    System.out.println(" ");
    System.out.println("Question 2");
    
            System.out.println("Which language is known as the mother of all programming languages?");
            System.out.println("A) C");
            System.out.println("B) Java");
            System.out.println("C) C++");
            System.out.println("D) Python");
            System.out.println(" ");
            char y = sc.next().charAt(0);
          if(y=='A')
          { 
              score++;
          }
    System.out.println(" ");
    System.out.println("Question 3");
    
            System.out.println("Which device is used to store data permanently?");
            System.out.println("A) RAM");
            System.out.println("B) ROM");
            System.out.println("C) Hard disk");
            System.out.println("D) Cache");
            System.out.println(" ");
            char x = sc.next().charAt(0);
          if(x=='C')
          { 
              score++;

}
System.out.println(" ");
System.out.println("Question 4");

            System.out.println("Which of the following is an operating system?");
        
            System.out.println("A) MS Word");
            System.out.println("B) MAC OS");
            System.out.println("C) Java");
            System.out.println("D) MS Paint");
            System.out.println(" ");
            char w = sc.next().charAt(0);
          if(w=='B')
          { 
              score++;
          }
          System.out.println(" ");
          System.out.println("Question 5");
          
            System.out.println("Which symbol is used to end a statement in Java?");
            System.out.println("A) :");
            System.out.println("B) ;");
            System.out.println("C) =");
            System.out.println("D) .");
            System.out.println(" ");
            char v = sc.next().charAt(0);
          if(v=='B')
          { 
              score++;
          }
          System.out.println(" ");
          System.out.println("Question 6");
        
            System.out.println("What is the brain of the computer?");
            System.out.println("A) RAM");
            System.out.println("B) CPU");
            System.out.println("C) Mother Board");
            System.out.println("D) Monitor");
            System.out.println(" ");
            char u = sc.next().charAt(0);
          if(u=='B')
          { 
              score++;
          }
          System.out.println(" ");
          System.out.println("Question 7");
          
            System.out.println("Which company developed Java?");
            System.out.println("A) Microsoft");
            System.out.println("B) Apple");
            System.out.println("C) Sun Microsystems");
            System.out.println("D) Google");
            System.out.println(" ");
            char t = sc.next().charAt(0);
          if(t=='C')
          { 
              score++;
          }
          System.out.println(" ");
          System.out.println("Question 8");
          
            System.out.println("Which of the following is an input device?");
            System.out.println("A) Monitor");
            System.out.println("B) Printer");
            System.out.println("C) Mic");
            System.out.println("D) Mother Board");
            System.out.println(" ");
            char s = sc.next().charAt(0);
          if(s=='C')
          { 
              score++;
          }
          System.out.println(" ");
          System.out.println("Question 9");
          
            System.out.println("Which memory is temporary?");
            System.out.println("A) ROM");
            System.out.println("B) Hard disk");
            System.out.println("C) SSD");
            System.out.println("D) RAM");
            System.out.println(" ");
            char r = sc.next().charAt(0);
          if(r=='D')
          { 
              score++;
          }
          System.out.println(" ");
          System.out.println("Question 10");
          
            System.out.println("What does HTML stand for?");
            System.out.println("A) Hyper Text Markup Language");
            System.out.println("B) High Transfer Machine Language");
            System.out.println("C) Hyperlink Mark Language");
            System.out.println("D) Home Tool Markup Language");
            System.out.println(" ");
            char q = sc.next().charAt(0);
          if(q=='A')
          { 
              score++;
          }
          System.out.println(" ");
         System.out.println("Your Score:"+score+"/10"); 
         if(score==10)
         {
             System.out.println("Excellent");
         }
         else if(score>=8)
         {
             System.out.println("Very Good");
         }
         else if(score>=6)
         {
             System.out.println("Good");
         }
         else if(score>=4)
         {
             System.out.println("Decent Score");
         }
         else if(score<4)
         {
             System.out.println("Not upto the mark");
         }
         sc.close();
    }
}
