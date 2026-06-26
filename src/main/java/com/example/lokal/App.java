package com.example.lokal;

import io.fluxzero.proxy.ProxyServer;
import io.fluxzero.sdk.configuration.ApplicationProperties;
import io.fluxzero.testserver.TestServer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.IOException;
import java.net.ServerSocket;

import static io.fluxzero.sdk.configuration.ApplicationProperties.getProperty;

@SpringBootApplication
@Slf4j
public class App {

    public static void main(String[] args) {
        System.setProperty("FLUX_PORT", getProperty("FLUX_PORT", "8888"));
        int fluxPort = ApplicationProperties.getIntegerProperty("FLUX_PORT");
        if (availablePort(fluxPort)) {
            TestServer.startServer();
        }

        System.setProperty("PROXY_PORT", getProperty("PROXY_PORT", "8080"));
        int proxyPort = ApplicationProperties.getIntegerProperty("PROXY_PORT");
        if (availablePort(proxyPort)) {
            ProxyServer.start();
        }

        SpringApplication.run(App.class, args);
        log.info("Lokal started — open http://localhost:{}/", proxyPort);
    }

    private static boolean availablePort(int port) {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            serverSocket.setReuseAddress(true);
            return true;
        } catch (IOException e) {
            return false;
        }
    }
}
