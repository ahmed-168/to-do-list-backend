#to-do-list(Backend)

- Created the necessary package structure for a clean and modular codebase.

- Developed an Entity class for the to_do_list table to map database records.

- Implemented a DAO (Data Access Object) class to interact with the database.

- Created a Request DTO class to handle incoming API request payloads.

- Defined a Service interface with method signatures and implemented the business logic in a corresponding Service implementation class.

- Built a Controller class to expose RESTAPI endpoints.

- Implemented the following API functionalities:
  - Create a to-do item
  - ️Delete a to-do item 
  - Fetch all to-do items

- Added @CrossOrigin annotation in the Controller to prevent CORS origin errors when accessing the APIs from a frontend application.