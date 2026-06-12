FROM eclipse-temurin:21-jdk

WORKDIR /app

COPY . .

RUN javac -d . src/ToDoList.java

CMD ["java", "todolist.ToDoList"]


