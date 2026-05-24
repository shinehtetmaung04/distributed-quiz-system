    import java.rmi.Remote;
    import java.rmi.RemoteException;

    public interface QuizInterface extends Remote {

        String registerClient(String username) throws RemoteException;

        String getQuestion(String username) throws RemoteException;

        String[] getOptions(String username) throws RemoteException;

        void submitAnswer(String username, int selectedIndex) throws RemoteException;

        int getScore(String username) throws RemoteException;

        boolean hasMoreQuestions(String username) throws RemoteException;

        String getWrongQuestions(String username) throws RemoteException;

        int getTotalQuestions() throws RemoteException;
    }