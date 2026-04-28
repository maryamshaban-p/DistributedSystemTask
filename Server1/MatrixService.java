import java.rmi.Remote;
import java.rmi.RemoteException;

public interface MatrixService extends Remote {
    int[][] multiplyPart(int[][] A, int[][] B, int startRow, int endRow) throws RemoteException;
}