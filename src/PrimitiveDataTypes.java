public static void main() {

    byte minimumNumber = 12; //from -128 to 127
    System.out.print(minimumNumber);

    short smallNumber = 20; //from -32.768 to 32.767
    System.out.print(smallNumber);

    int number = 12938; //from -2.147.483.648 to 2.147.483.647
    System.out.print(number);

    long bigNumber = 1982374; //from -9.223.372.036.854.775.808 to 9.223.372.854.775.807
    System.out.print(bigNumber);

    float floatNumber = 3.18f; //after the number follows 'f'
    System.out.print(floatNumber);

    double doubleNumber = 5.13; //does not require any letter after the number
    System.out.print("\n" + doubleNumber);

    char oneCharacter = 'a'; //just for one character, can be number or letter
    System.out.print("\n" + oneCharacter);

    boolean trueFalse = true; //true or false
    System.out.print(trueFalse);
}
