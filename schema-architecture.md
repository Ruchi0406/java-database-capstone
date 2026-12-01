# Smart Clinic - Schema & Architecture

## Section 1: Architecture Summary
This Spring Boot application uses both MVC and REST controllers. Thymeleaf templates are used for the Admin and Doctor dashboards, while REST APIs serve all other modules. The application interacts with two databases - MySQL (for patient, doctor, appointment, and admin data) and MongoDB (for prescriptions). All controllers route requests through a common service layer, which in turn delegates to the appropriate repositories. MySQL uses JPA entities while MongoDB uses document models.

## Section 2: Numbered Flow of Data and Control
1. User accesses AdminDashboard or Appointment pages via Thymeleaf or REST API.
2. The action is routed to the appropriate Thymeleaf or REST controller.
3. The controller calls the service layer for business logic.
4. The service layer checks rules like doctor availability before scheduling appointment.
5. The service layer calls the Repository layer - MySQL Repositories or MongoDB Repository.
6. Repository interacts with MySQL or MongoDB. Data is mapped into JPA entities (@Entity) and document models (@Document).
7. Finally, bound models are used - In MVC flow models go to Thymeleaf templates to render HTML, in REST flow models are serialized into JSON.
