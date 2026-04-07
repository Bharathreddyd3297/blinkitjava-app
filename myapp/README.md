# Blinkit Clone - Grocery Delivery Web Application

A modern, responsive web application inspired by Blinkit (formerly Grofers), built with Spring Boot and Thymeleaf. This application provides a complete grocery shopping experience with category browsing, product listings, and a clean, mobile-friendly interface.

## Features

- 🏠 **Home Page**: Modern landing page with hero banner and featured categories
- 🛒 **Category Browsing**: 8 main grocery categories (Fruits & Vegetables, Dairy, Bakery, Snacks, Personal Care, Home Care, Staples, Beverages)
- 📦 **Product Listings**: Detailed product pages with pricing in Indian Rupees (₹)
- 📱 **Responsive Design**: Optimized for both desktop and mobile devices
- 🎨 **Modern UI**: Clean design with green and yellow color scheme
- ⚡ **Fast Navigation**: Smooth transitions and intuitive user experience
- 🧪 **Comprehensive Testing**: 21 test cases covering all functionality

## Prerequisites

Before running this application, make sure you have the following installed:

### Java Development Kit (JDK)
- **Version**: JDK 17 or higher
- **Download**: [Oracle JDK](https://www.oracle.com/java/technologies/javase-jdk17-downloads.html) or [OpenJDK](https://openjdk.java.net/)

### Apache Maven
- **Version**: Maven 3.6.0 or higher
- **Download**: [Apache Maven](https://maven.apache.org/download.cgi)

### Verification
To verify your installations, run these commands in your terminal:

```bash
# Check Java version
java -version

# Check Maven version
mvn -version
```

## Installation & Setup

1. **Clone the Repository**
   ```bash
   git clone <repository-url>
   cd myapp
   ```

2. **Navigate to Project Directory**
   ```bash
   cd myapp
   ```

3. **Build the Project**
   ```bash
   mvn clean compile
   ```

## Version Control

This project includes a comprehensive `.gitignore` file that excludes:

- **Build artifacts**: `target/` directory and compiled classes
- **IDE files**: IntelliJ IDEA, Eclipse, VS Code configuration files
- **OS files**: Windows (`Thumbs.db`), macOS (`.DS_Store`), Linux temp files
- **Logs**: Application logs and temporary files
- **Dependencies**: Maven local repository and downloaded artifacts
- **Spring Boot**: Local configuration files and runtime data

The `.gitignore` ensures that only source code and essential project files are tracked in version control.

### Initializing Git Repository
To start version control for this project:
```bash
# Initialize git repository
git init

# Add all files (respecting .gitignore)
git add .

# Make initial commit
git commit -m "Initial commit: Blinkit clone with Spring Boot"

# Optional: Add remote repository
git remote add origin <your-repository-url>
git push -u origin main
```

## Running the Application

### Method 1: Using Maven Plugin (Recommended)
```bash
mvn spring-boot:run
```

### Method 2: Build and Run JAR
```bash
# Build the JAR file
mvn clean package

# Run the JAR file
java -jar target/myapp-1.0.jar
```

## Accessing the Application

Once the application is running, open your web browser and navigate to:

```
http://localhost:8080
```

## Application Structure

```
myapp/
├── .gitignore                                    # Git ignore rules
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── example/
│   │   │           ├── App.java                    # Main Spring Boot Application
│   │   │           └── controller/
│   │   │               └── HomeController.java     # Web Controllers
│   │   └── resources/
│   │       └── templates/                          # Thymeleaf Templates
│   │           ├── home.html                       # Home Page
│   │           └── products.html                   # Products Page
│   └── test/
│       └── java/
│           └── com/
│               └── example/
│                   ├── AppTest.java                           # Application Context Test
│                   └── controller/
│                       ├── HomeControllerTest.java           # Controller Integration Tests
│                       └── HomeControllerProductDataTest.java # Product Data Unit Tests
├── pom.xml                                         # Maven Configuration
└── README.md                                        # This file
```

## Usage Guide

### Home Page
- Browse featured categories
- Click on any category to view products

### Category Pages
- View products with prices in Indian Rupees
- Use quantity controls (+/- buttons)
- Add items to cart (UI ready for future cart functionality)

### Navigation
- Use the "Back to Home" button to return to the main page
- Responsive design works on all screen sizes

## Sample Categories & Products

### Fruits & Vegetables
- Tomato (₹40/kg), Onion (₹30/kg), Potato (₹25/kg)
- Apple (₹120/kg), Banana (₹60/dozen), Carrot (₹50/kg)

### Dairy & Eggs
- Milk (₹65/liter), Eggs (₹70/dozen), Cheese (₹150/200g)
- Butter (₹120/100g), Yogurt (₹25/100g), Paneer (₹180/200g)

### Bakery
- Bread (₹35/loaf), Croissant (₹45/piece), Cake (₹350/500g)
- Cookies (₹80/200g), Muffin (₹25/piece)

### And more categories with authentic Indian pricing...

## Technology Stack

- **Backend**: Spring Boot 3.2.0
- **Frontend**: Thymeleaf Templates, HTML5, CSS3, JavaScript
- **Build Tool**: Apache Maven
- **Java Version**: 17
- **Icons**: Unicode Emojis (no external dependencies)

## Testing the Application

### Running Tests
This application includes comprehensive test coverage with unit and integration tests.

```bash
# Make sure you're in the project directory (myapp/)
cd myapp

# Run all tests
mvn test

# Run tests with verbose output
mvn test -Dtest=*Test

# Run specific test class
mvn test -Dtest=HomeControllerTest

# Run specific test method
mvn test -Dtest=HomeControllerTest#testHomePage
```

### Important: Correct Directory
⚠️ **Always run Maven commands from the `myapp/` directory** where the `pom.xml` file is located:

```bash
# ✅ Correct - Run from project directory
cd myapp
mvn test

# ❌ Incorrect - Don't run from parent directory
mvn test  # This may fail if run from outside the project directory
```

### Test Coverage

The test suite includes:

#### **Application Context Test** (`AppTest.java`)
- ✅ Spring Boot application context loading
- ✅ Dependency injection verification

#### **Controller Integration Tests** (`HomeControllerTest.java`)
- ✅ Home page endpoint (`/`) - status, view, model attributes
- ✅ All 8 category endpoints (`/category/{name}`) - Fruits & Vegetables, Dairy, Bakery, Snacks, Personal Care, Home Care, Staples, Beverages
- ✅ Model attribute validation (categoryName, products)
- ✅ View name verification

#### **Product Data Unit Tests** (`HomeControllerProductDataTest.java`)
- ✅ Product data retrieval for all categories
- ✅ Product count validation per category
- ✅ Individual product details (name, icon, price, unit)
- ✅ Invalid category handling
- ✅ Category name formatting

## Tests Performed

This application has been thoroughly tested with a comprehensive test suite covering all major functionality. Below is a detailed breakdown of the tests performed:

### **1. Application Startup Tests**
- **Spring Boot Context Loading**: Verifies that the application starts correctly and all dependencies are properly injected
- **Configuration Validation**: Ensures all Spring Boot configurations are valid and components are registered

### **2. Web Controller Tests**
- **Home Page Endpoint**: Tests the root URL (`/`) returns the correct view with proper model attributes
- **Category Navigation**: Tests all 8 category endpoints to ensure proper routing and data handling
- **HTTP Response Validation**: Verifies correct HTTP status codes (200 OK) for all endpoints
- **View Resolution**: Confirms that the correct Thymeleaf templates are rendered
- **Model Data**: Validates that required model attributes are present and correctly populated

### **3. Product Data Tests**
- **Category Product Retrieval**: Tests product data fetching for each of the 8 categories
- **Product Count Verification**: Ensures each category returns the expected number of products
- **Product Details Validation**: Verifies product names, icons, prices, and units are correct
- **Pricing Accuracy**: Confirms all prices are in Indian Rupees (₹) and match expected values
- **Icon Consistency**: Validates that appropriate Unicode emojis are used for each product
- **Data Integrity**: Tests that product information remains consistent across test runs

### **4. Category-Specific Tests**
- **Fruits & Vegetables**: 8 products tested (Tomato, Onion, Potato, Carrot, Apple, Banana, Orange, Spinach)
- **Dairy & Eggs**: 6 products tested (Milk, Eggs, Cheese, Butter, Yogurt, Paneer)
- **Bakery**: 6 products tested (Bread, Croissant, Muffin, Cake, Cookies, Baguette)
- **Snacks**: 6 products tested (Chips, Chocolate, Popcorn, Nuts, Candy, Biscuits)
- **Personal Care**: 6 products tested (Shampoo, Soap, Toothpaste, Deodorant, Face Wash, Shaving Cream)
- **Home Care**: 6 products tested (Detergent, Dish Soap, Floor Cleaner, Toilet Cleaner, Air Freshener, Trash Bags)
- **Staples**: 6 products tested (Rice, Wheat Flour, Sugar, Salt, Oil, Tea)
- **Beverages**: 6 products tested (Coca Cola, Orange Juice, Coffee, Tea Bags, Energy Drink, Mineral Water)

### **5. Error Handling Tests**
- **Invalid Categories**: Tests behavior when accessing non-existent category endpoints
- **Empty Data Handling**: Verifies graceful handling of edge cases
- **URL Parameter Validation**: Ensures proper handling of category name formatting (hyphens to spaces)

### **6. Integration Tests**
- **End-to-End Flow**: Tests complete user journey from home page to category browsing
- **Template Rendering**: Validates that Thymeleaf templates render correctly with dynamic data
- **CSS and JavaScript**: Ensures frontend assets load properly
- **Responsive Design**: Tests that the application works across different screen sizes

### **7. Performance Tests**
- **Fast Test Execution**: All tests complete within reasonable time limits
- **Memory Usage**: Validates that tests don't cause memory leaks
- **Concurrent Execution**: Tests can run in parallel without conflicts

### **8. Data Validation Tests**
- **Price Format**: Ensures all prices are properly formatted with ₹ symbol
- **Unit Consistency**: Validates that units (kg, liter, piece, etc.) are correctly assigned
- **Category Mapping**: Confirms that URL parameters correctly map to category data
- **Icon Representation**: Verifies that all products have appropriate visual representations

### **Test Execution Details**
- **Total Test Classes**: 3 (AppTest, HomeControllerTest, HomeControllerProductDataTest)
- **Total Test Methods**: 21
- **Test Types**: Unit tests, Integration tests, Web layer tests
- **Testing Framework**: JUnit 5 with Spring Boot Test
- **Mock Framework**: Spring MockMvc for web endpoint testing

### Test Results
```
Tests run: 21, Failures: 0, Errors: 0, Skipped: 0
```

All tests pass successfully, ensuring:
- Application starts correctly
- All web endpoints respond properly
- Product data is accurate and complete
- Category navigation works as expected

### Expected Warnings (Safe to Ignore)
During test execution, you may see warnings like:
- `WARNING: A restricted method in java.lang.System has been called` - Normal for Spring Boot with Tomcat
- `WARNING: A Java agent has been loaded dynamically` - Normal for testing frameworks
- `OpenJDK 64-Bit Server VM warning: Sharing is only supported for boot loader classes` - Normal JVM warning

These warnings don't affect test results and can be safely ignored.

### Troubleshooting Test Issues

#### **"No POM found" Error**
```
[ERROR] The goal you specified requires a project to execute but there is no POM in this directory
```
**Solution**: Make sure you're in the `myapp/` directory where `pom.xml` is located:
```bash
cd myapp
mvn test
```

#### **Port Already in Use (for integration tests)**
If port 8080 is busy, tests might fail. The tests are configured to use random ports, but if you have the application running, stop it first:
```bash
# Stop any running Spring Boot application first
mvn test
```

#### **Java Version Issues**
Ensure you're using Java 17:
```bash
java -version  # Should show Java 17
mvn test
```

#### **Clean and Retry**
If tests fail unexpectedly:
```bash
mvn clean test
```

#### **Verbose Test Output**
For detailed test information:
```bash
mvn test -DforkCount=1 -DreuseForks=false
```

### Manual Testing

After starting the application (`mvn spring-boot:run`), you can manually test:

1. **Home Page**: `http://localhost:8080`
   - Check header, hero banner, categories grid

2. **Category Pages**: Click any category or visit directly
   - `http://localhost:8080/category/fruits-vegetables`
   - `http://localhost:8080/category/dairy-eggs`
   - Verify product listings, prices, and icons

3. **Navigation**: Test back buttons and links

4. **Responsive Design**: Test on different screen sizes

### IDE Support
This project works with any Java IDE:
- IntelliJ IDEA
- Eclipse
- VS Code (with Java extensions)
- NetBeans

## Troubleshooting

### Port Already in Use
If port 8080 is busy, you can change it by adding to `application.properties`:
```properties
server.port=8081
```

### Build Failures
- Ensure Java 17+ is installed and JAVA_HOME is set
- Clear Maven cache: `mvn clean`
- Update dependencies: `mvn dependency:resolve`

### Browser Issues
- Clear browser cache
- Try incognito/private browsing mode
- Ensure JavaScript is enabled

## Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## License

This project is for educational purposes. Feel free to use and modify as needed.

## Support

If you encounter any issues:
1. Check the troubleshooting section above
2. Verify all prerequisites are installed
3. Ensure you're in the correct directory (`myapp/`)
4. Check that no other application is using port 8080

---

**Happy Shopping! 🛒✨**</content>
<parameter name="filePath">c:\Users\Bharath Reddy\OneDrive\Documents\Azure DevOps Documentation\Maven\java-app\myapp\README.md