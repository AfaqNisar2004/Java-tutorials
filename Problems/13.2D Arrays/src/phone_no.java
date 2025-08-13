public class phone_no {
    public static void main(String []args){


        char[][] nums= {{'1','2','3'},
                       {'4','5','6'},
                       {'7','8','9'},
                       {'*','0','#'}};

        for(char[] telephone:nums){
            for(char tel:telephone){

                System.out.print(tel+" ");
            }
            System.out.println(" ");
        }


    }
}
