# RestAssured JSONPlaceholder Users CRUD Automation

This project demonstrates **API Testing using RestAssured and TestNG** by automating CRUD operations for the `/users` endpoint of the JSONPlaceholder API.

Since JSONPlaceholder is a fake API and does not truly create or store users, the test suite intelligently handles **dynamic responses**, **unexpected status codes**, and **empty response bodies**.

---

##  Features Covered

### ✔ POST – Create User  
- Sends user details  
- Extracts dynamic `id` for further tests  
- Validates response name  

### ✔ GET – Retrieve User  
- Fetches user using `userId` stored from POST  
- Accepts both **200 OK** or **404 Not Found** (because JSONPlaceholder does not persist created users)

### ✔ PUT – Update User  
- Updates user name & email  
- Accepts **200** or **201** responses  
- Handles **500 errors gracefully**, which are common in fake APIs  

### ✔ DELETE – Delete User  
- Deletes the created user  
- Accepts **200** or **204 No Content**

---

##  Project Structure

src/test/java
└── tests
├── CreateUserTest.java
├── GetUserTest.java
├── UpdateUserTest.java
└── DeleteUserTest.java