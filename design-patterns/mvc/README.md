# MVC Pattern - Simple Java Example

A straightforward Model-View-Controller demonstration using plain Java 17.

## Classes

- `UserModel`: stores the user's name and email.
- `UserView`: displays user information on the console.
- `UserController`: updates the Model and asks the View to display its data.
- `MVCDemo`: creates the objects and demonstrates their interaction.

## Requirements

- Java 17 or later
- Apache Maven

## Build

```bash
mvn clean package
```

## Run

```bash
java -cp target/classes com.clockwise.mvc.MVCDemo
```

## Expected output

```text
User Details
------------
Name : Alice
Email: alice@example.com

User Details
------------
Name : Bob
Email: bob@example.com
```

## GitHub

https://github.com/knowledgebase21st/Software-Engineering/tree/dev/design-patterns/mvc

```bash
git clone -b dev https://github.com/knowledgebase21st/Software-Engineering.git
cd Software-Engineering/design-patterns/mvc
mvn clean package
java -cp target/classes com.clockwise.mvc.MVCDemo
```
