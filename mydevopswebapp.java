import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

public class DevOpsWebApp {

    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        server.createContext("/", new HomeHandler());
        server.createContext("/jenkins", new JenkinsHandler());
        server.createContext("/docker", new DockerHandler());
        server.createContext("/kubernetes", new KubeHandler());

        server.setExecutor(null);
        server.start();

        System.out.println("Server running at http://localhost:8080");
    }

    // 🏠 Home Page
    static class HomeHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            String response =
                "<html><body style='font-family:Arial;text-align:center'>" +
                "<h1>Welcome to DevOps World 🚀</h1>" +
                "<h2>Select a Tool</h2>" +
                "<a href='/jenkins'><button>Jenkins</button></a><br><br>" +
                "<a href='/docker'><button>Docker</button></a><br><br>" +
                "<a href='/kubernetes'><button>Kubernetes</button></a>" +
                "</body></html>";

            sendResponse(exchange, response);
        }
    }

    // ⚙️ Jenkins Page
    static class JenkinsHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            String response =
                "<html><body>" +
                "<h1>Jenkins Commands</h1>" +
                "<pre>" +
                "sudo systemctl start jenkins\n" +
                "sudo systemctl status jenkins\n" +
                "sudo systemctl stop jenkins\n" +
                "</pre>" +
                "<a href='/'>Back</a>" +
                "</body></html>";

            sendResponse(exchange, response);
        }
    }

    // 🐳 Docker Page
    static class DockerHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            String response =
                "<html><body>" +
                "<h1>Docker Commands</h1>" +
                "<pre>" +
                "docker build -t myapp .\n" +
                "docker run -d -p 8080:80 myapp\n" +
                "docker ps\n" +
                "</pre>" +
                "<a href='/'>Back</a>" +
                "</body></html>";

            sendResponse(exchange, response);
        }
    }

    // ☸️ Kubernetes Page
    static class KubeHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            String response =
                "<html><body>" +
                "<h1>Kubernetes Commands</h1>" +
                "<pre>" +
                "kubectl get pods\n" +
                "kubectl apply -f deployment.yaml\n" +
                "kubectl delete pod <pod-name>\n" +
                "</pre>" +
                "<a href='/'>Back</a>" +
                "</body></html>";

            sendResponse(exchange, response);
        }
    }

    // 🔁 Common Response Method
    static void sendResponse(HttpExchange exchange, String response) throws IOException {
        exchange.sendResponseHeaders(200, response.length());
        OutputStream os = exchange.getResponseBody();
        os.write(response.getBytes());
        os.close();
    }
}
