package Task3;
public class TypeCastingExperiment {
    public static void main(String[] args) {
        System.out.println("=== EKSPERIMEN TYPE CASTING ===");

        int intValue = 100;
        long longValue = intValue;        // int -> long
        double doubleValue = longValue;   // long -> double

        System.out.println("\nImplicit Casting:");
        System.out.println("int: " + intValue + " -> long: " + longValue + " -> double: " + doubleValue);

        double preciseValue = 123.0;
        int convertedInt = (int) preciseValue;

        System.out.println("\nExplicit Casting (no data loss):");
        System.out.println("double: " + preciseValue + " -> int: " + convertedInt);

        double decimalValue = 123.789;
        int truncatedInt = (int) decimalValue;

        System.out.println("\nExplicit Casting (with data loss):");
        System.out.println("double: " + decimalValue + " -> int: " + truncatedInt);

        int largeInt = 300;
        byte overflowByte = (byte) largeInt; // data hilang karena byte hanya -128..127

        System.out.println("\nOverflow Example:");
        System.out.println("int: " + largeInt + " -> byte: " + overflowByte);

        long bigLong = 2_147_483_700L; // melebihi batas int
        int downcastInt = (int) bigLong;

        System.out.println("\nConvert long ke int:");
        System.out.println("long: " + bigLong + " -> int: " + downcastInt);

        float floatValue = 45.99f;
        int intFromFloat = (int) floatValue;

        System.out.println("\nConvert float ke int:");
        System.out.println("float: " + floatValue + " -> int: " + intFromFloat);

        double bigDouble = 123456789.123456789;
        float floatFromDouble = (float) bigDouble;

        System.out.println("\nConvert double ke float:");
        System.out.println("double: " + bigDouble + " -> float: " + floatFromDouble);
    }
}
