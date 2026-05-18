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
           
            System.out.println("What does CPU stand for? \n A) Central Process Unit \n B) Central Processing Unit \n C) Computer Personal Unit \n D) Central Program Utility");
            System.out.println(" ");
            char z = sc.next().charAt(0);
          if(z=='B'||z=='b')
          { 
              score++;
          }
    System.out.println(" ");
    System.out.println("Question 2");
    
            System.out.println("Which language is known as the mother of all programming languages? \n A) C \n B) Java \n C) C++ \n D) Python");
            System.out.println(" ");
            char y = sc.next().charAt(0);
          if(y=='A'||y=='a')
          { 
              score++;
          }
    System.out.println(" ");
    System.out.println("Question 3");
    
            System.out.println("Which device is used to store data permanently? \n A) RAM \n B) ROM  \n C) Hard disk \n D) Cache");
            System.out.println(" ");
            char x = sc.next().charAt(0);
          if(x=='C'||x=='c')
          { 
              score++;

}
System.out.println(" ");
System.out.println("Question 4");

            System.out.println("Which of the following is an operating system? \n A) MS Word \n B) MAC OS \n C) Java \n D) MS Paint");
            System.out.println(" ");
            char w = sc.next().charAt(0);
          if(w=='B'||w=='b')
          { 
              score++;
          }
          System.out.println(" ");
          System.out.println("Question 5");
          
            System.out.println("Which symbol is used to end a statement in Java? \n A) : \n B) ; \n C) = \n D) .");
            System.out.println(" ");
            char v = sc.next().charAt(0);
          if(v=='B'||v=='b')
          { 
              score++;
          }
          System.out.println(" ");
          System.out.println("Question 6");
        
            System.out.println("What is the brain of the computer? \n A) RAM \n B) CPU \n C) Mother Board \n D) Monitor");
            System.out.println(" ");
            char u = sc.next().charAt(0);
          if(u=='B'||u=='b')
          { 
              score++;
          }
          System.out.println(" ");
          System.out.println("Question 7");
          
            System.out.println("Which company developed Java? \n A) Microsoft \n B) Apple \n C) Sun Microsystems \n D) Google");
            System.out.println(" ");
            char t = sc.next().charAt(0);
          if(t=='C'||t=='c')
          { 
              score++;
          }
          System.out.println(" ");
          System.out.println("Question 8");
          
            System.out.println("Which of the following is an input device? \n A) Monitor \n B) Printer \n C) Mic \n D) Mother Board");
            System.out.println(" ");
            char s = sc.next().charAt(0);
          if(s=='C'||s=='c')
          { 
              score++;
          }
          System.out.println(" ");
          System.out.println("Question 9");
          
            System.out.println("Which memory is temporary? \n A) ROM \n B) Hard disk \n C) SSD \n D) RAM");
            System.out.println(" ");
            char r = sc.next().charAt(0);
          if(r=='D'||r=='d')
          { 
              score++;
          }
          System.out.println(" ");
          System.out.println("Question 10");
          
            System.out.println("What does HTML stand for? \n A) Hyper Text Markup Language \n B) High Transfer Machine Language \n C) Hyperlink Mark Language \n D) Home Tool Markup Language");
            System.out.println(" ");
            char q = sc.next().charAt(0);
          if(q=='A'||q=='a')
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
