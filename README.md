# Name: Cedrick Rukundo
# ID: 27946
# Course Name: Web Technology and Internet
# Project Name: Construction Site Attendance and Payment System

## What this project does
On a construction site, workers come every day, and someone has to keep track of who came, who supervised them, and how much they were paid. This API does that.
- A foreman leads one project and can hold several trades (bricklaying, welding, plumbing...).
- Every day a worker gets an attendance signed off by a foreman. The attendance moves from "CLOCKED_IN" to "ON_SITE", and ends as "CLOCKED_OUT" or "ABSENT".
- Once a worker has clocked out, the foreman records the wage payments for that day.
  
## Built with
- Java 17
- Spring Boot (Spring Web, Spring Data JPA)
- PostgreSQL
- Postman for testing

## How to run it
1. Make sure you have Java 17, Maven and PostgreSQL installed.
2. In PostgreSQL, create an empty database called (construction_site_db).
3. Open (src/main/resources/application.properties) and put your own PostgreSQL username and password:
   
         spring.datasource.username=your_username
         spring.datasource.password=your_password

5. Open a terminal in the project folder (the one with: pom.xml) and run:

       mvn clean spring-boot:run

6. When you see (Tomcat started on port 8083), the API is ready at:

       http://localhost:8083

The tables are created automatically the first time it runs.

## How to test it

1. Open Postman and click Import.
2. Choose the file (construction-site-attendanceand-payment-system-midterm.postman_collection.json) from this repository.
3. Every request is named after the requirement it tests (A2, B1, C4, D2, ...), and some requirements also have an error case next to them (for example: D1 - 409).

### Start with the seed data
Your database starts empty, so first run the requests in the **0 - Seed data** folder, from top to bottom. They create the trades, projects, workers, foremen and attendances that the other tests need.

### Replace the ids before sending

Many requests have an id inside their URL, for example a foreman's id or an attendance's id. The ids in this collection are the ones from my database. On your computer, every record gets a new id when you save it, so you must put your own id in their place:

1. Run the all request of that entity (for example: GET /api/foremen/all).
2. In the response, find the record you want and copy its "id".
3. Open the test request, **paste** that id in place of the old one in the URL, and click Send.

### Example: C4 (workers of a foreman)

1. Send: GET http://localhost:8083/api/foremen/all.
2. In the response, copy the "id" of a foreman, for example Jean:


       "firstName": "Jean",
       "id": "8718f60b-8816-4819-b64e-6017dd0d1ba2",

3. Open the request **C4** and put that id at the end of the URL:

       GET http://localhost:8083/api/workers/of-foreman/8718f60b-8816-4819-b64e-6017dd0d1ba2


4. Click Send. You get (200 OK) with the workers who have at least one attendance with Jean, each listed once.
5. To see the error case, open (C4 - 404). It uses a foreman id that does not exist (00000000-0000-0000-0000-000000000000) and returns 404 with "The foreman with that id does not exist"`.

The same steps work for every request that needs an id: get all -> copy the id -> paste it in the URL -> send.