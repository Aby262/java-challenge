public class SecondOne {

    public static void main(String[] args) {
        System.out.println("hi");

        boolean isAlien = true;
        if (isAlien == true) {
            System.out.println("it is not an alien");
            System.out.println("hey, hey");
        }

        int topScore = 90;
        if (topScore >= 100) {
            System.out.println("excellent");
        }

        int secondScore = 110;
        if ((topScore > secondScore) && (topScore <= 100)) {
            System.out.println("you got the high score");
        }

        if ((topScore > secondScore) || (topScore == 90)) {
            System.out.println("your score is ninety");
        }

        int newValue = 50;
        if (newValue == 50) {
            System.out.println("error");
        }

        boolean isACar = false;
        if (!isACar == true) {
            System.out.println("UUGG");
        }

        String makeOfCar = "volks";
        boolean isDomestic = makeOfCar == "volks" ? false : true;
        System.out.println(isDomestic); // Why is the output false?

        if (isDomestic) {
            System.out.println("it is domestic");
        }

        String s = (isDomestic) ? "yes it is domestic" : "it is not domestic";
        System.out.println(s);

        double myD = 20.00d;
        double mySecondD = 80.00d;
        double bothNumbersM = myD + mySecondD * 100.00d;
        System.out.println(bothNumbersM);

        double remainder = bothNumbersM % 40.00d;
        System.out.println(remainder);

        boolean assign2 = (remainder == 0) ? false : true;
        System.out.println(assign2);

        String gotRemain = (assign2 == false) ? "got some remain" : "no remain";

        System.out.println(gotRemain);

        int myvar = 50;

        myvar++;
        myvar--;
        System.out.println("this is test");

        System.out.println("this" +
                " another" +
                "still more");

        int anotherVar = 50;
        myvar--;
        System.out.println("another");


    }
}


