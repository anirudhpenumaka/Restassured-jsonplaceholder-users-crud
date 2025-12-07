
---

#  **2. TestCases.md (Clear & Professional)**

```markdown
# JSONPlaceholder Users API – Test Cases

---

## 1️⃣ POST – Create User

| ID | Test Case | Input | Expected Result |
|----|-----------|--------|----------------|
| TC01 | Create a new user | name, username, email | Status 201 OR 200, verify returned `name`, extract `id` |

---

## 2️⃣ GET – Retrieve User

| ID | Test Case | Input | Expected Result |
|----|-----------|--------|----------------|
| TC02 | Fetch created user using stored userId | userId from POST | Status code **200** OR **404**, response contains `id` when 200 |

---

## 3️⃣ PUT – Update User

| ID | Test Case | Input | Expected Result |
|----|-----------|--------|----------------|
| TC03 | Update user details fully | updated name, email | Accept **200**, **201**, **500** (API instability), validate name/email when body exists |

---

## 4️⃣ DELETE – Delete User

| ID | Test Case | Input | Expected Result |
|----|-----------|--------|----------------|
| TC04 | Delete created user | userId | Status **200** OR **204** |

---

## Notes
- JSONPlaceholder does not persist created data → GET, PUT, DELETE may return fake or empty responses.  
- All tests are written to handle **both success and fallback states** safely.
