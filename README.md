# Simple GUI CRM App

This is a simple, graphical Customer Relationship Management (CRM) application built in Java. It provides a basic interface for managing customer information, including adding new records and viewing a list of existing customers.

## Features

* **Data Persistence**: Records are saved to a `customers.csv` file, ensuring data is kept even after the application is closed.
* **Professional Table View**: Utilizes `JTable` for a clean, organized, and spreadsheet-like display of customer information.
* **Full CRUD Operations**: Users can add new customers and delete existing records directly from the interface.
* **Input Validation**: Ensures all fields (Name, Email, Phone) are populated before saving.

## Technologies Used

* **Java**: Core logic and object-oriented structure.
* **Swing**: Graphical user interface components.
* **File I/O**: For CSV-based data storage and retrieval.

### Application Preview
![SimpleJavaCRM.png](Images/SimpleJavaCRM.png)

## How to Run the App
You can run this application without needing an IDE like IntelliJ:

1. Navigate to the `out/artifacts/GUIDForSimpleCRM_jar/` folder.
2. Double-click **`GUIDForSimpleCRM.jar`**.
3. Ensure the `customers.csv` file remains in the same directory to keep your data synchronized.