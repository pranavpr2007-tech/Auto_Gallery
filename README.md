Auto Gallery -- Car Dealership Showroom
Auto Gallery is a beginner-friendly mini project that presents a simple
car dealership showroom website and demonstrates the Factory Design
Pattern using Java.
Project Features

- Homepage introducing the Auto Gallery showroom.
- Categories page with SUV, Sedan and Hatchback options.
- Car listing page with sample vehicles, images and basic details.
- Category-based filtering using a URL query parameter and JavaScript.
- Java Factory Pattern demonstration that creates different car
  objects.
- A lightweight Java HTTP server to serve the website locally.
  Technologies Used
- Java -- Factory Pattern demonstration and local web server.
- HTML -- Website structure.
- CSS -- Website styling.
- JavaScript -- Category-based car filtering.
  No frontend framework or database is required.
  Sample Cars
  Car Category
  Hyundai Creta SUV
  Honda City Sedan
  Maruti Swift Hatchback

The car information shown on the website is sample frontend content.
Project Structure
Auto_Gallery/
├── src/
│ └── main/
│ └── java/
│ ├── Main.java
│ ├── FactoryPatternDemo.java
│ ├── model/
│ │ ├── Car.java
│ │ ├── SedanCar.java
│ │ ├── SuvCar.java
│ │ └── HatchbackCar.java
│ ├── factory/
│ │ └── CarFactory.java
│ └── server/
│ └── WebServer.java
└── resources/
├── html/
│ ├── index.html
│ ├── categories.html
│ └── cars.html
├── css/
│ └── style.css
└── images/
├── creta.png
├── city.png
└── swift.png
The structure above describes the intended layout. If your actual
project has a slightly different entry-point arrangement, follow the
files and packages present in your project.

Design Pattern Used: Factory Pattern
The Java part demonstrates the Factory Design Pattern.

- Car.java is the common interface.
- SedanCar, SuvCar and HatchbackCar implement the Car
  interface.
- CarFactory.java creates the requested car object based on the
  supplied car type.
- FactoryPatternDemo.java requests the different car objects and
  calls displaySpecifications().
  The factory centralizes object creation, so the client does not need to
  create each concrete car class directly.
  How to Run

1. Compile the Java files
   Open a terminal in the project root directory and run the following
   PowerShell commands:
   New-Item -ItemType Directory -Force out
   $files = Get-ChildItem -Path src -Recurse -Filter \*.java
   javac -d out $files.FullName
2. Run the website
   Run the Java class that starts WebServer (for example, Main if it
   calls WebServer.startServer()):
   java -cp out Main
   Then open:
   http://localhost:8080
   Keep the terminal running while using the website.
3. Run the Factory Pattern demonstration
   In a separate terminal, run:
   java -cp out FactoryPatternDemo
   Expected output:
   Sedan Car: Comfortable, 4 doors, good mileage.
   SUV Car: Spacious, high ground clearance, suitable for off-road.
   Hatchback Car: Compact, economical, city-friendly.
   If your Main class or package arrangement is different, use the
   correct fully qualified class name for your project.
   Important Note About the Two Parts
   The website and the Factory Pattern demonstration are separate parts of
   this mini project:

- WebServer.java serves the HTML, CSS and image files locally.
- FactoryPatternDemo.java demonstrates the Java Factory Pattern.
  The website does not send requests to CarFactory; the car information
  displayed on the website is sample content.
  Learning Outcomes
- Understanding Java interfaces and classes.
- Creating objects and calling methods.
- Understanding how a factory centralizes object creation.
- Building simple web pages with HTML and CSS.
- Using JavaScript to filter displayed content.
- Running a local website using Java.
  Future Improvements
  Possible future improvements include adding more cars, search
  functionality, price details and a database. These are not required for
  the current basic demonstration.
  Project: Auto Gallery -- Car Dealership Showroom
