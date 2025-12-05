import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.net.*;

public class UDPClientServerGUI extends JFrame {
    private JTextArea clientReceiveArea, serverReceiveArea;
    private JTextField clientSendField, serverSendField;
    private JButton clientSendButton, serverSendButton;

    private DatagramSocket clientSocket, serverSocket;
    private final int CLIENT_PORT = 5000;
    private final int SERVER_PORT = 6000;
    private final String LOCALHOST = "127.0.0.1";

    public UDPClientServerGUI() {
        setTitle("UDP Client-Server Demo");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(2, 1));

        // CLIENT PANEL
        JPanel clientPanel = new JPanel();
        clientPanel.setBorder(BorderFactory.createTitledBorder("Client"));
        clientPanel.setLayout(new BorderLayout());

        clientReceiveArea = new JTextArea();
        clientReceiveArea.setEditable(false);
        clientPanel.add(new JScrollPane(clientReceiveArea), BorderLayout.CENTER);

        JPanel clientInputPanel = new JPanel();
        clientSendField = new JTextField(20);
        clientSendButton = new JButton("Send");
        clientInputPanel.add(clientSendField);
        clientInputPanel.add(clientSendButton);
        clientPanel.add(clientInputPanel, BorderLayout.SOUTH);

        // SERVER PANEL
        JPanel serverPanel = new JPanel();
        serverPanel.setBorder(BorderFactory.createTitledBorder("Server"));
        serverPanel.setLayout(new BorderLayout());

        serverReceiveArea = new JTextArea();
        serverReceiveArea.setEditable(false);
        serverPanel.add(new JScrollPane(serverReceiveArea), BorderLayout.CENTER);

        JPanel serverInputPanel = new JPanel();
        serverSendField = new JTextField(20);
        serverSendButton = new JButton("Send");
        serverInputPanel.add(serverSendField);
        serverInputPanel.add(serverSendButton);
        serverPanel.add(serverInputPanel, BorderLayout.SOUTH);

        add(clientPanel);
        add(serverPanel);

        try {
            clientSocket = new DatagramSocket(CLIENT_PORT);
            serverSocket = new DatagramSocket(SERVER_PORT);
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Start threads to listen for messages
        new Thread(this::listenClient).start();
        new Thread(this::listenServer).start();

        // Action for Client Send
        clientSendButton.addActionListener(e -> {
            String message = clientSendField.getText();
            sendMessage(message, SERVER_PORT);
            clientSendField.setText("");
        });

        // Action for Server Send
        serverSendButton.addActionListener(e -> {
            String message = serverSendField.getText();
            sendMessage(message, CLIENT_PORT);
            serverSendField.setText("");
        });

        setVisible(true);
    }

    private void sendMessage(String message, int port) {
        try {
            byte[] buffer = message.getBytes();
            InetAddress address = InetAddress.getByName(LOCALHOST);
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length, address, port);
            if (port == SERVER_PORT) {
                clientSocket.send(packet);
            } else {
                serverSocket.send(packet);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void listenClient() {
        try {
            byte[] buffer = new byte[1024];
            while (true) {
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                clientSocket.receive(packet);
                String message = new String(packet.getData(), 0, packet.getLength());
                clientReceiveArea.append("Server: " + message + "\n");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    private void listenServer() {
        try {
            byte[] buffer = new byte[1024];
            while (true) {
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                serverSocket.receive(packet);
                String message = new String(packet.getData(), 0, packet.getLength());
                serverReceiveArea.append("Client: " + message + "\n");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(UDPClientServerGUI::new);
    }
}
