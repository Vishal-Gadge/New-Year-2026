public class newYear {
    public static void loop(int count , String str){
        for(int i=0; i<count; i++){
            System.out.print(str);
        }
    }

    public static void print(String str){
        System.out.print(str);
    }
    public static void main(String[] args) {
        for(int i=0; i<9; i++){
            for(int j=0; j<28; j++){

                //first row
                if(i==0 && j%7 == 0){
                    if(j<7)
                        loop(7, "2 ");
                    if(j>6 && j<14)
                        loop(7, "0 ");
                    if(j>13 && j<21)
                        loop(7, "2 ");
                    if(j>20)
                        loop(7, "6 ");
                }else if(j == 28){                 //to prevent space of next line when i=0
                    continue;
                }else{
                    print(" ");
                }

                //second , third , fourth row are same
                if(i==1 || i == 2 || i == 3){
                    if(j==6 || j==23) {
                        print("2");
                        print("  ");
                    }
                    if(j==9 || j==14) {
                        print("0");
                        print(" ");
                    }
                    if(j==25){
                        print(" 6");
                    }else{
                        if(j==0 || j == 7 ){
                            continue;
                        }
                        if(i!=4){
                            print(" ");
                        }
                    }
                }

                //fifth row
                if(i==4){
                    if(j==0 || j==11){
                        loop(6, "2 ");
                    }if(j==3 || j==8){
                        print("0");
                    }if(j==14){
                        loop(7,"6 ");
                    }else{
                        if(j==2 || j==7 || j==9 || j==10 || j==12){
                            print(" ");
                        }
                        print(" ");
                    }
                }

                //sixth , seventh, eighth row
                if(i==5 || i==6 || i==7){
                    if(j==0 || j==17) {
                        print("2");
                        print("  ");
                    }
                    if(j==9 || j==14) {
                        print("0");
                        print(" ");
                    }
                    if(j==25 || j==27){
                        print(" 6       ");
                    }else{
                        if(j==0 || j == 7 ){
                            continue;
                        }
                        if(i!=4){
                            print(" ");
                        }
                    }
                }

                

                //nineth row
                if(i==8){
                    if(j==0 || j==6){
                        loop(7, "2 ");
                    }
                    if(j==3){
                        loop(7, "0 ");
                    }
                    if(j==9){
                        loop(7, "6 ");
                    }else{
                        if(j==2 ){                   //to skip adding space
                            continue;
                        }
                        print(" ");
                    }
                }
            }
            System.out.println();
        }
    }
}
