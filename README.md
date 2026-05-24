# Distributed Quiz System (Java RMI)

A multi-client, centralized distributed testing application built using **Java Remote Method Invocation (RMI)**. The architecture leverages network-transparent communication to establish a secure link between a central evaluation server and multiple concurrent client graphical interfaces over a dedicated port network.

## 📡 System Architecture & RMI Flow
The system implements a classic client-server distributed topology:
1. **RMI Registry Initialization:** The server bootstraps the distributed environment by instantiating a local RMI registry on a dedicated communication port (`2090`) and binding the remote quiz service instance.
2. **Dynamic Remote Lookup:** The client application initializes, connects across the network, and queries the remote registry to obtain a stub reference to the centralized remote object.
3. **Session Management:** Users register with a unique username via a remote method invocation. The server tracks live user sessions and handles unique client state variables on the backend.
4. **Distributed State Evaluation:** Question polling, randomized test tracking, timed answer submissions, real-time score calculation, and post-exam breakdown reviews are executed securely on the central server machine.

## 🛠️ Tech Stack
* **Language:** Java (JDK 8 or higher)
* **Core API:** Java Remote Method Invocation (RMI)
* **User Interface:** Java Swing / AWT (Graphical Client Layout)

## 📂 Project Structure
```text
distributed-quiz-system/
├─ src/
│  ├─ QuizInterface.java       # The Remote Interface defining shared methods
│  ├─ QuizServer.java          # Server implementation & RMI Registry engine
│  └─ QuizClient.java          # Client GUI & remote object lookup engine
├─ Distributed_Quiz_System.pptx # Architecture & design presentation slide deck
└─ README.md                   # System documentation

1. Compilation
Navigate into your source directory containing the Java files and compile all assets:
javac *.java

2. Start the Server Component
Launch the server entry point to spin up the RMI registry on port 2090 and bind the active quiz service interface:
java QuizServer

3. Launch the Client GUI
Open a separate terminal window (or multiple windows to test multi-client concurrency) and execute the client application interface:
java QuizClient