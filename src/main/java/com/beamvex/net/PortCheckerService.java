package com.beamvex.net;

import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketAddress;

@Service
public class PortCheckerService {

    public boolean isPortListening(String host, int port, int timeout) {
        try (Socket socket = new Socket()) {
            SocketAddress socketAddress = new InetSocketAddress(host, port);
            socket.connect(socketAddress, timeout); // Attempt connection with timeout
            return true; // Connection successful, port is open
        } catch (IOException e) {
            e.printStackTrace();
            return false; // Connection failed, port is closed or unreachable
        }
    }
}
