import java.util.*;
public class Quiz
{
    public static void main(String[] args)
    {
        Scanner obj=new Scanner(System.in);
        Random rand=new Random();
        HashSet<Integer> visited = new HashSet<>();
        int score=0;
        char answer;
        System.out.println("\n-----------------------");
        System.out.println("Quiz Game Application");
        System.out.println("-----------------------");
        for(int i=0;i<5;i++)
        {
            int random=rand.nextInt(10)+1;
            if(visited.contains(random))
            {
                i--;
                continue;
            }
            else
            {
                visited.add(random);
                switch(random)
                {
                    case 1:
                    System.out.println("\nWhich statement is TRUE about Strings in Java?");
                    System.out.println("a) Strings are mutable");
                    System.out.println("b) Strings are immutable");
                    System.out.println("c) Strings can be changed directly");
                    System.out.println("d) Strings are stored only in stack");
                    answer=obj.next().charAt(0);
                    if(answer=='b')
                    {
                        score++;
                    }
                    break;
                    
                    case 2:
                    System.out.println("\nWhich statement is CORRECT about Arrays in Java?");
                    System.out.println("a) Arrays can grow dynamically");
                    System.out.println("b) Arrays store elements of different types");
                    System.out.println("c) Array size is fixed after creation");
                    System.out.println("d) Arrays are stored in stack only");
                    answer=obj.next().charAt(0);
                    if(answer=='c')
                    {
                        score++;
                    }
                    break;

                    case 3:
                    System.out.println("\nWhich feature allows one class to acquire properties of another class?");
                    System.out.println("a) Abstraction");
                    System.out.println("b) Encapsulation");
                    System.out.println("c) Polymorphism");
                    System.out.println("d) Inheritance");
                    answer=obj.next().charAt(0);
                    if(answer=='d')
                    {
                        score++;
                    }
                    break;

                    case 4:
                    System.out.println("\nWhich keyword is used to prevent inheritance?");
                    System.out.println("a) static");
                    System.out.println("b) final");
                    System.out.println("c) private");
                    System.out.println("d) abstract");
                    answer=obj.next().charAt(0);
                    if(answer=='b')
                    {
                        score++;
                    }
                    break;

                    case 5:
                    System.out.println("\nWhere are objects stored in Java?");
                    System.out.println("a) Stack");
                    System.out.println("b) Heap");
                    System.out.println("c) Register");
                    System.out.println("d) Cache");
                    answer=obj.next().charAt(0);
                    if(answer=='b')
                    {
                        score++;
                    }
                    break;

                    case 6:
                    System.out.println("\nWhich statement is TRUE?");
                    System.out.println("a) Instance variables are stored in heap");
                    System.out.println("b) Objects are stored in stack");
                    System.out.println("c) All variables are stored in stack");
                    System.out.println("d) Local variables are stored in heap");
                    answer=obj.next().charAt(0);
                    if(answer=='a')
                    {
                        score++;
                    }
                    break;

                    case 7:
                    System.out.println("\nWhich statement is TRUE?");
                    System.out.println("a) final prevents method overriding");
                    System.out.println("b) finally is used to destroy objects");
                    System.out.println("c) finally is used to declare constants");
                    System.out.println("d) finalize() is guaranteed to run before garbage collection");
                    answer=obj.next().charAt(0);
                    if(answer=='a')
                    {
                        score++;
                    }
                    break;

                    case 8:
                    System.out.println("\nWhich access modifier allows visibility only within the same package?");
                    System.out.println("a) public");
                    System.out.println("b) private");
                    System.out.println("c) protected");
                    System.out.println("d) default");
                    answer=obj.next().charAt(0);
                    if(answer=='d')
                    {
                        score++;
                    }
                    break;

                    case 9:
                    System.out.println("\nWhich of the following is NOT a wrapper class in Java?");
                    System.out.println("a) Integer");
                    System.out.println("b) Double");
                    System.out.println("c) Float");
                    System.out.println("d) String");
                    answer=obj.next().charAt(0);
                    if(answer=='d')
                    {
                        score++;
                    }
                    break;

                    case 10:
                    System.out.println("\nWhich component is responsible for converting bytecode to machine code?");
                    System.out.println("a) Class Loader");
                    System.out.println("b) Interpreter");
                    System.out.println("c) Garbage Collector");
                    System.out.println("d) JDK");
                    answer=obj.next().charAt(0);
                    if(answer=='b')
                    {
                        score++;
                    }//if
                }//switch
            }//else
        }//for
        System.out.println("\n--------------------------------------");
        System.out.println("Your final score is: " + score + "/5");
        System.out.println("--------------------------------------\n");
    }
}