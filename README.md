# 📝 Quiz Application – Spring Boot REST API

A backend-only **Quiz Application** built with **Java and Spring Boot**. It provides REST APIs to manage quiz questions (full CRUD), create quizzes from random questions, and submit answers to get a score.

Built by **Vetrivel Balakrishnan** ([@Vetri-45](https://github.com/Vetri-45)).

## ✨ Features

- **Question CRUD:** create, read, update and delete quiz questions
- Filter questions by **category**
- **Create a quiz** with a random set of questions from a category
- **Get quiz questions** without revealing the right answers
- **Submit answers** and get the score back
- Layered architecture: Controller → Service → Repository
- JSON request and response bodies

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| Java 17 | Programming language |
| Spring Boot 3 | Application framework |
| Spring Web | REST APIs |
| Spring Data JPA | Database access |
| MySQL / H2 | Database |
| Maven | Build tool |
| Postman | API testing |

## 📁 Project Structure

```
quiz-app/
├── src/main/java/com/example/quizapp/
│   ├── QuizAppApplication.java
│   ├── controller/
│   │   ├── QuestionController.java
│   │   └── QuizController.java
│   ├── service/
│   │   ├── QuestionService.java
│   │   └── QuizService.java
│   ├── repository/
│   │   ├── QuestionRepository.java
│   │   └── QuizRepository.java
│   └── model/
│       ├── Question.java
│       ├── Quiz.java
│       ├── QuestionWrapper.java
│       └── Response.java
├── src/main/resources/
│   └── application.properties
└── pom.xml
```

## 🗄️ Data Model

**Question**

| Field | Type | Example |
|---|---|---|
| id | Integer | 1 |
| questionTitle | String | Which keyword creates an object in Java? |
| option1 | String | class |
| option2 | String | new |
| option3 | String | this |
| option4 | String | void |
| rightAnswer | String | new |
| difficultyLevel | String | Easy |
| category | String | Java |

**Quiz**

| Field | Type |
|---|---|
| id | Integer |
| title | String |
| questions | List&lt;Question&gt; (many-to-many) |

## 🔗 API Endpoints

Base URL: `http://localhost:8080`

### Questions (CRUD)

| Method | Endpoint | Description |
|---|---|---|
| GET | `/question/allQuestions` | Get all questions |
| GET | `/question/category/{category}` | Get questions by category |
| POST | `/question/add` | Add a new question |
| PUT | `/question/update/{id}` | Update a question |
| DELETE | `/question/delete/{id}` | Delete a question |

### Quiz

| Method | Endpoint | Description |
|---|---|---|
| POST | `/quiz/create?category=Java&numQ=5&title=JavaQuiz` | Create a quiz with random questions |
| GET | `/quiz/get/{id}` | Get the quiz questions (no answers) |
| POST | `/quiz/submit/{id}` | Submit answers and get the score |

## 📬 Example Requests

**Add a question**: `POST /question/add`
```json
{
  "questionTitle": "Which keyword creates an object in Java?",
  "option1": "class",
  "option2": "new",
  "option3": "this",
  "option4": "void",
  "rightAnswer": "new",
  "difficultyLevel": "Easy",
  "category": "Java"
}
```

**Get quiz questions**: `GET /quiz/get/1` returns
```json
[
  {
    "id": 1,
    "questionTitle": "Which keyword creates an object in Java?",
    "option1": "class",
    "option2": "new",
    "option3": "this",
    "option4": "void"
  }
]
```

**Submit answers**: `POST /quiz/submit/1`
```json
[
  { "id": 1, "response": "new" },
  { "id": 4, "response": "int" }
]
```
Response:
```json
2
```
(the number of correct answers)

## ⚙️ Setup and Run

### Prerequisites
- JDK 17 or newer
- Maven (or use the included `mvnw` wrapper)
- MySQL (optional; H2 works without installing anything)

### 1. Clone the repository
```bash
git clone https://github.com/Vetri-45/quiz-app.git
cd quiz-app
```

### 2. Configure the database
Edit `src/main/resources/application.properties`.

**MySQL**
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/quizdb
spring.datasource.username=root
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```
Create the database first:
```sql
CREATE DATABASE quizdb;
```

**H2 (in-memory, no install)**
```properties
spring.datasource.url=jdbc:h2:mem:quizdb
spring.jpa.hibernate.ddl-auto=update
spring.h2.console.enabled=true
```
The H2 console is at <http://localhost:8080/h2-console>.

### 3. Run the application
```bash
# Windows
mvnw.cmd spring-boot:run

# Linux / Mac
./mvnw spring-boot:run
```

The API starts at **http://localhost:8080**.

## 🧪 Testing the API

Use **Postman** or **curl**:

```bash
curl http://localhost:8080/question/allQuestions
```

1. Add a few questions with `POST /question/add`.
2. Create a quiz with `POST /quiz/create?category=Java&numQ=5&title=JavaQuiz`.
3. Get the questions with `GET /quiz/get/1`.
4. Submit answers with `POST /quiz/submit/1` and check your score.

## 🔮 Future Improvements

- User registration and login (Spring Security + JWT)
- Timer for each quiz
- Leaderboard and score history
- Input validation and global exception handling
- Swagger / OpenAPI documentation
- Frontend with React or Angular

## 📄 License

This project is open source under the [MIT License](LICENSE).
