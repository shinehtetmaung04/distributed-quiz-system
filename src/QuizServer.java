import java.rmi.*;
import java.rmi.registry.LocateRegistry;
import java.rmi.server.UnicastRemoteObject;
import java.util.*;

public class QuizServer extends UnicastRemoteObject implements QuizInterface {

    private static class Question {
        String text;
        String[] options;
        int correctIndex;

        Question(String text, String[] options, int correctIndex) {
            this.text = text;
            this.options = options;
            this.correctIndex = correctIndex;
        }
    }

    private List<Question> questionBank = new ArrayList<>();

    private Map<String, Integer> scores = new HashMap<>();
    private Map<String, Integer> currentQuestion = new HashMap<>();
    private Map<String, List<Integer>> userAnswers = new HashMap<>();
    private Map<String, Long> questionStartTime = new HashMap<>();

    
    private Map<String, List<Integer>> userQuestionOrder = new HashMap<>(); //qo

    private static final int QUESTIONS_PER_USER = 10;

    protected QuizServer() throws RemoteException {

        questionBank.add(new Question("Why is the absence of a global clock a challenge in distributed systems?",
                new String[]{"It prevents message passing between components",
                 "It makes it difficult to coordinate events across different machines", 
                 "It increases hardware cost",
                  "It stops independent failures"}, 1));

        questionBank.add(new Question("The failure model in distributed systems mainly describes ",
                new String[]{
                "How processes communicate over networks",
                "How systems ensure data encryption",
                "The ways in which system components may fail",
                "The structure of middleware services"}, 2));

        questionBank.add(new Question("What is the primary role of Internet protocols in distributed systems?",
                new String[]{
                    " Managing database transactions",
                    "Standardizing communication between heterogeneous networks",
                     "Controlling operating system processes",
                      "Providing graphical user interfaces"}, 1));

        questionBank.add(new Question("Which statement best describes multicast communication?",
                new String[]{
                    "Communication between exactly two processes",
                    "Sending a message to all processes in a network automatically",
                    "Sending a message from one process to multiple selected processes",
                    "Communication only within a single computer"}, 2));

        questionBank.add(new Question("What is a key advantage of Remote Method Invocation (RMI) over basic message passing?",
                new String[]{
                    "It removes the need for network communication",
                    "It allows direct access to hardware resources", 
                    "It enables invoking methods on remote objects as if they were local",
                     "It prevents system failures"}, 2));
    
         questionBank.add(new Question("In a publish–subscribe system, what is the main benefit of decoupling publishers and subscribers?",
                new String[]{
                    "Reduced security requirements",
                    "Direct synchronization between processes",
                    "Improved scalability and flexibility",
                    "Elimination of message transmission"}, 2));
          questionBank.add(new Question("Why are threads commonly used in distributed systems?",
                new String[]{
                    "They replace network protocols",
                    "They allow concurrent execution within a process",
                    "They eliminate process failures",
                    "They reduce memory to zero"}, 1));
             questionBank.add(new Question("What is the primary motivation for constructing distributed systems?",
                new String[]{
                    "Reducing software complexity",
                    "Resource sharing among users and applications",
                    "Eliminating network communication",
                    " Increasing processor clock speed"}, 1)); 
            questionBank.add(new Question(". The interaction model in distributed systems mainly focuses on ",
                new String[]{
                    "Data storage techniques",
                    "Timing and message delays between processes",
                    "File system design",
                    " User authentication methods"}, 1));
                    
                
            questionBank.add(new Question(
                "Which of the following best describes a Local Area Network (LAN)?",
                new String[]{
                "A network covering a large geographical region",
                "A network connecting computers within a limited area",
                "A network used only for wireless communication",
                 "A network designed only for mobile devices"
                     }, 1));

            questionBank.add(new Question(
    "What is the main purpose of external data representation in communication?",
    new String[]{
        "To increase network bandwidth",
        "To ensure data compatibility between different systems",
        "To reduce hardware cost",
        "To prevent process execution"
    }, 1));

questionBank.add(new Question(
    "In request–reply communication, what does the reply message typically contain?",
    new String[]{
        "Network configuration data",
        "The result of the requested operation",
        "Operating system information",
        "Hardware specifications"
    }, 1));

questionBank.add(new Question(
    "Which communication method uses message queues to store messages until they are processed?",
    new String[]{
        "Direct socket communication",
        "Remote procedure call",
        "Message-oriented middleware",
        "Shared memory communication"
    }, 2));

questionBank.add(new Question(
    "What is the main function of protection mechanisms in operating systems?",
    new String[]{
        "Increasing processor speed",
        "Preventing unauthorized access to system resources",
        "Managing network routing",
        "Storing multimedia data"
    }, 1));    
                
                
    questionBank.add(new Question(
    "Which characteristic of distributed systems makes failure detection difficult?",
    new String[]{
        "High processing speed",
        "Independent failures of components",
        "Centralized control",
        "Shared global memory"
    }, 1));

questionBank.add(new Question(
    "Which of the following best describes concurrency in distributed systems?",
    new String[]{
        "All processes execute at the same speed",
        "Multiple components execute simultaneously and share resources",
        "Only one process runs at a time",
        "Processes cannot communicate with each other"
    }, 1));

questionBank.add(new Question(
    "Which system model helps designers reason about possible security threats?",
    new String[]{
        "Physical model",
        "Architectural model",
        "Security model",
        "Interaction model"
    }, 2));

questionBank.add(new Question(
    "What does the security model in distributed systems mainly address?",
    new String[]{
        "Message transmission speed",
        "Protection of data and resources against threats",
        "Hardware performance improvement",
        "Network topology design"
    }, 1));

questionBank.add(new Question(
    "What is the main purpose of packet switching in networks?",
    new String[]{
        "To dedicate a fixed path for communication",
        "To transmit data in large continuous streams",
        "To efficiently share network resources among users",
        "To eliminate transmission delays"
    }, 2));

questionBank.add(new Question(
    "What is the main function of a router in a network?",
    new String[]{
        "Storing files",
        "Converting programming languages",
        "Forwarding data packets between networks",
        "Managing operating system processes"
    }, 2));

questionBank.add(new Question(
    "Which problem arises if sender and receiver use different data representations?",
    new String[]{
        "Increased CPU speed",
        "Data inconsistency during communication",
        "Reduced network security",
        "Faster message delivery"
    }, 1));

questionBank.add(new Question(
    "What is the main purpose of an Application Programming Interface (API) for Internet protocols?",
    new String[]{
        "To replace hardware components",
        "To provide a standard way for programs to communicate over networks",
        "To increase processor speed",
        "To store multimedia files"
    }, 1));

questionBank.add(new Question(
    "Which component in RPC handles communication between client and server by hiding network details?",
    new String[]{
        "Thread scheduler",
        "Stub procedure",
        "Cache memory",
        "Firewall"
    }, 1));

questionBank.add(new Question(
    "Which component in RPC is responsible for hiding communication details from the programmer?",
    new String[]{
        "Network interface card",
        "Client and server stubs",
        "Operating system kernel",
        "Database manager"
    }, 1));

questionBank.add(new Question(
    "Group communication is especially useful when:",
    new String[]{
        "Only one sender and one receiver exist",
        "Processes need tightly coupled shared memory",
        "Messages must be delivered to multiple members consistently",
        "Network latency must be ignored"
    }, 2));

questionBank.add(new Question(
    "Which of the following is an advantage of group communication?",
    new String[]{
        "Messages are sent only to one process",
        "No network is required",
        "Efficient communication with multiple processes simultaneously",
        "It removes system failures"
    }, 2));

questionBank.add(new Question(
    "What is the main difference between a process and a thread?",
    new String[]{
        "A process shares memory with other processes automatically",
        "A thread runs independently without a process",
        "Threads share the same memory space within a process",
        "Processes cannot execute programs"
    }, 2));

questionBank.add(new Question(
    "Why is virtualization important in distributed operating systems?",
    new String[]{
        "It removes the need for middleware",
        "It allows better resource isolation and flexibility",
        "It increases hardware failures",
        "It prevents concurrent execution"
    }, 1));            
                
                
                
                
                
                
                
                
                
                
                }


   

  
    @Override
public synchronized String registerClient(String username) throws RemoteException {

    if (scores.containsKey(username))
        throw new RemoteException("Username already exists!");

    scores.put(username, 0);
    currentQuestion.put(username, 0);
    userAnswers.put(username, new ArrayList<>());
    questionStartTime.put(username, System.currentTimeMillis());

    
    List<Integer> indices = new ArrayList<>();
    for (int i = 0; i < questionBank.size(); i++) {
        indices.add(i);
    }

    Collections.shuffle(indices);
    userQuestionOrder.put(username,
            new ArrayList<>(indices.subList(0, QUESTIONS_PER_USER)));

    
    System.out.println("--------------------------------------");
    System.out.println("User registered: " + username);
    System.out.println("Active users: " + scores.keySet());
    System.out.println("--------------------------------------");

    return username;
}
    @Override
    public int getTotalQuestions() throws RemoteException {
    return QUESTIONS_PER_USER;
    }

    @Override
    public String getQuestion(String username) throws RemoteException {
        int pos = currentQuestion.get(username);
        int qIndex = userQuestionOrder.get(username).get(pos);

        questionStartTime.put(username, System.currentTimeMillis());
        return questionBank.get(qIndex).text;
    }

    @Override
    public String[] getOptions(String username) throws RemoteException {
        int pos = currentQuestion.get(username);
        int qIndex = userQuestionOrder.get(username).get(pos);
        return questionBank.get(qIndex).options;
    }

    @Override
    public synchronized void submitAnswer(String username, int selectedIndex) throws RemoteException {

        if (!hasMoreQuestions(username))
            throw new RemoteException("Quiz finished!");

        if (selectedIndex < 0 || selectedIndex >= 4)
            throw new RemoteException("Invalid option!");

        int pos = currentQuestion.get(username);
        int qIndex = userQuestionOrder.get(username).get(pos);
        Question q = questionBank.get(qIndex);

        long timeTaken = System.currentTimeMillis() - questionStartTime.get(username);

        if (timeTaken <= 15000) {
            userAnswers.get(username).add(selectedIndex);
            if (selectedIndex == q.correctIndex) {
                scores.put(username, scores.get(username) + 1);
            }
        } else {
            userAnswers.get(username).add(-1);
        }

        currentQuestion.put(username, pos + 1);
        if (!hasMoreQuestions(username)) {
    int finalScore = scores.get(username);
    System.out.println("--------------------------------------");
System.out.println("User: " + username);
System.out.println("Final Score: " + finalScore + " / " + QUESTIONS_PER_USER);
System.out.println("--------------------------------------");
}
    }

    @Override
    public int getScore(String username) throws RemoteException {
        return scores.get(username);
    }

    @Override
    public boolean hasMoreQuestions(String username) throws RemoteException {
        return currentQuestion.get(username) < QUESTIONS_PER_USER;
    }

    @Override
    public String getWrongQuestions(String username) throws RemoteException {

        StringBuilder sb = new StringBuilder();
        List<Integer> answers = userAnswers.get(username);

        for (int i = 0; i < answers.size(); i++) {
            int qIndex = userQuestionOrder.get(username).get(i);
            Question q = questionBank.get(qIndex);
            int sel = answers.get(i);

            if (sel != q.correctIndex) {
                sb.append("Q: ").append(q.  text).append("\n");
                sb.append(sel == -1
                        ? "Your answer: Time Exceeded\n"
                        : "Your answer: " + q.options[sel] + "\n");
                sb.append("Correct answer: ")
                        .append(q.options[q.correctIndex])
                        .append("\n\n");
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        try {
            LocateRegistry.createRegistry(2090);
            Naming.rebind("rmi://10.181.247.186:2090/QuizService", new QuizServer());
            System.out.println("Server running on port 2090");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}