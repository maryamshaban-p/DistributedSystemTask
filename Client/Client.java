import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Client {

    public static void main(String[] args) {
        try {

            String server1IP = "192.168.1.16"; 
            String server2IP = "192.168.1.23"; 
           
            Registry reg1 = LocateRegistry.getRegistry(server1IP, 1099);
            MatrixService s1 = (MatrixService) reg1.lookup("MatrixService1");

           
            Registry reg2 = LocateRegistry.getRegistry(server2IP, 2000);
            MatrixService s2 = (MatrixService) reg2.lookup("MatrixService2");

            int[][] A = {
                {1,2},
                {3,4},
                {5,6},
                {7,8}
            };

            int[][] B = {
                {1,0},
                {0,1}
            };

            
            int[][] part1 = s1.multiplyPart(A, B, 0, 2);
            int[][] part2 = s2.multiplyPart(A, B, 2, 4);

            
            int[][] result = new int[4][2];

            for(int i=0;i<2;i++)
                result[i] = part1[i];

            for(int i=0;i<2;i++)
                result[i+2] = part2[i];

           
            System.out.println("Final Result:");
            for(int[] row : result){
                for(int val : row){
                    System.out.print(val + " ");
                }
                System.out.println();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}



