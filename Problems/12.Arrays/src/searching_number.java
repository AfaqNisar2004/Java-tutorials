public class searching_number {
    public static void main(String[] args) {

        int[] search_num = {1, 2, 4, 5, 7, 9, 6};

        int target = 10;
        boolean isfound = false;

        for (int i = 0; i < search_num.length; i++) {
            if (target == search_num[i]) {
                System.out.print("The number is at index: " + i);
                isfound = true;
                break;
            }
        }
        if (!isfound) {
            System.out.println("Number is not found");
        }
    }
}
