package kz.kaznu.muratExceptions;

public class MainApplication {
    public static void main(String[] args) {
        String[][] array = {
                {"1", "2", "3"},
                {"4", "6", "7"},
                {"8", "9", "10"}
        };

        String[][] array1 = {
                {"1", "2", "3", "4"},
                {"5", "6", "7e", "8"},
                {"9", "10", "11", "12"},
                {"13", "14", "15", "16"}
        };

        try {
            int sum = ArraySum(array1);
            System.out.println("Sum: " + sum);
        } catch (AppArraySizeException e) {
            System.out.println("Array size error: " + e.getMessage());
        } catch (AppArrayDataException e) {
            System.out.println("Array data error: " + e.getMessage());
        }
    }

    public static int ArraySum(String[][] array) throws AppArraySizeException, AppArrayDataException {
        if (array.length != 4) {
            throw new AppArraySizeException("Invalid array row count: " + array.length);
        }

        for (int i = 0; i < array.length; i++) {
            if (array[i].length != 4) {
                throw new AppArraySizeException("Invalid column count at row " + (i + 1) + ": " + array[i].length);
            }
        }

        int sum = 0;

        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                try {
                    sum += Integer.parseInt(array[i][j]);
                } catch (NumberFormatException e) {
                    throw new AppArrayDataException("Invalid data at cell [" + i + "][" + j + "]: " + array[i][j]);
                }
            }
        }

        return sum;
    }
}
