package проекти_відео;

import java.util.Scanner;

class java6_2 {

    public static void main(String[] args){
        System.out.println("Enter num>");
        Scanner scan = new Scanner (System.in);
        int user_num = scan.nextInt();

        short[] nums=new short [user_num];
        for(int i = 0; i < user_num;i++) {
            System.out.println("Enter elment" + (i+1) + ":");
            nums[i] = scan.nextShort();
        }

        short max_num = nums [0];
        for(int i = 0; i <user_num;i++){
            if(nums[i]>max_num)
                max_num=nums[i];
        }
        System.out.println("Max element:"+max_num);

        for(int i = 0; i < nums.length;i++)
            System.out.println(nums[i]);
    }
}
