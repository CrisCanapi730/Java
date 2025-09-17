public class MainTwo {
    public static void main(String[] args){

        // LOOPS
        // FOR LOOP
        for (int i = 0; i<=10; i++){
            System.out.println("i: " + i);
        }
        // WHILE LOOP
        int age = 5;
        while (age<18){
            System.out.println("Current age:" + age);
            age++;
        }
        System.out.println("Now you are an adult " + age);

        int counter = 0;
        do {
            System.out.println(counter);
            counter++;
        }while(counter<5);


    }
}
