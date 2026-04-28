import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;

public class MatrixServiceImpl extends UnicastRemoteObject implements MatrixService {

    protected MatrixServiceImpl() throws RemoteException {
        super();
    }

    public int[][] multiplyPart(int[][] A, int[][] B, int startRow, int endRow) {

        System.out.println("Processing rows from " + startRow + " to " + endRow);

        int cols = B[0].length;
        int[][] result = new int[endRow - startRow][cols];

        for (int i = startRow; i < endRow; i++) {
            for (int j = 0; j < cols; j++) {
                for (int k = 0; k < B.length; k++) {
                    result[i - startRow][j] += A[i][k] * B[k][j];
                }
            }
        }
        return result;
    }
}


