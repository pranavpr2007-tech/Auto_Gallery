# Auto_Gallery

Auto Gallery is a Java-based car dealership showroom where users can explore vehicle categories and view car details through a simple HTML and CSS interface, demonstrating OOP and the Factory Pattern.

# Auto Gallery – Car Dealership Showroom

Auto Gallery is a simple web-based car dealership showroom application developed using **Java, HTML, and CSS**. It allows users to explore different categories of vehicles and view their specifications through a simple and user-friendly interface.

The project extends a basic Java Factory Pattern lab program into a small showroom application. It uses Java interfaces, classes, objects, and the Factory Pattern to create and manage different types of car objects.

### Key Features

- Simple dealership homepage.
- Browse different vehicle categories, including SUVs, Sedans, and Hatchbacks.
- View car images and specifications.
- Display details such as brand, model, price, mileage, and fuel type.
- Java-based backend connected to an HTML and CSS frontend.

### Technologies Used

- **Java:** Core application logic and car object creation.
- **HTML:** Structure of the web pages.
- **CSS:** Basic styling and layout.
- **Java HttpServer:** Communication between the browser and Java application.

### Project Objective

The main objective is to understand and demonstrate Java programming concepts through a practical application while developing a basic car dealership showroom. The project focuses on simplicity, code readability, and understanding the implementation rather than using complex frameworks.

#Project Structure
Auto_Gallery/
│
├── src/
│ └── main/
│ └── java/
│ ├── Main.java
│ │
│ ├── model/
│ │ ├── Car.java
│ │ ├── SUVCar.java
│ │ ├── SedanCar.java
│ │ └── HatchbackCar.java
│ │
│ ├── factory/
│ │ └── CarFactory.java
│ │
│ └── server/
│ └── WebServer.java
│
├── resources/
│ ├── html/
│ │ ├── index.html
│ │ ├── categories.html
│ │ └── cars.html
│ │
│ ├── css/
│ │ └── style.css
│ │
│ └── images/
│ ├── suv/
│ ├── sedan/
│ └── hatchback/
│
├── README.md
└── .gitignore
