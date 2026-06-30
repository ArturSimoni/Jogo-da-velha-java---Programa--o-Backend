package velha.servidor;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Component;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

@SpringBootApplication
public class ServidorApplication {

    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(ServidorApplication.class);
        app.setWebApplicationType(WebApplicationType.NONE);
        app.run(args);
    }

    @Component
    static class RmiRunner implements CommandLineRunner {

        @Value("${velha.rmiPort:1099}")
        private int rmiPort;

        @Override
        public void run(String... args) throws Exception {
            VelhaServidorImpl servidor = new VelhaServidorImpl();
            Registry registry = LocateRegistry.createRegistry(rmiPort);
            registry.rebind("Velha", servidor);
            System.out.println("Servidor RMI ativo na porta " + rmiPort);
        }
    }
}
