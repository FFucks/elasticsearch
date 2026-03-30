🚀 Spring Boot + Elasticsearch Example

A simple project demonstrating integration between Spring Boot and Elasticsearch using the official Java client.

📋 Prerequisites

Make sure you have the following installed:

Java 24
Maven 4.05
Docker Desktop
Git (optional)

🐳 Running Elasticsearch (Docker)

Run the command below to start Elasticsearch:

docker run -d ^
--name elasticsearch ^
-p 9200:9200 ^
-e "discovery.type=single-node" ^
-e "xpack.security.enabled=false" ^
elasticsearch:8.12.0

👉 Verify it is running:

curl http://localhost:9200

You should see a JSON response with cluster information.

📦 Install Dependencies
mvn clean install
▶️ Run the Application
mvn spring-boot:run

Or run it directly from your IDE (IntelliJ, etc).

The application will be available at:

http://localhost:8080

📁 Project Structure
src/main/java/com/ffucks/
├── config/
├── controller/
├── service/
├── model/
└── Application.java

🧪 API Testing
➕ Create Product
curl -X POST http://localhost:8080/products ^
-H "Content-Type: application/json" ^
-d "{
        \"id\": \"1\",
        \"name\": \"Notebook\",
        \"description\": \"Gaming laptop\",
        \"price\": 5000
    }"


🔍 Get Product by ID
curl http://localhost:8080/products/1

🔎 Search Products (Full-text)
curl "http://localhost:8080/products/search?q=notebook"

❌ Delete Product
curl -X DELETE http://localhost:8080/products/1

⚙️ Configuration
Elasticsearch is configured to run locally at:

localhost:9200
