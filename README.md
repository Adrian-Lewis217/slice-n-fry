# Slice 'N' Fry

<!-- HOW TO USE THIS TEMPLATE
     Save it as README.md at the root of your project, next to pom.xml. Replace every comment like this one
     with your own text; comments do not show on GitHub, so what you leave untouched shows as an empty heading.
     Two sections are optional and say so: Class Diagram, and Data and configuration. When your project does not
     need one, delete the whole section, heading included. Every other section stays. -->

<!-- One sentence under the title: what the app is, for whom.
     Example: A console app that keeps a store's inventory in a csv file and lets a clerk search it. -->
A console app that lets the customer build their own order.
## Description of the Project

<!-- Three to five sentences. What the application does, who uses it, what problem it solves.
     Write it for someone who has never seen the workbook: a recruiter, a classmate, you in six months. -->
This is an application for a pizza store that stores the orders to a receipts folder. 
The customer will build their specific order and the app will send a receipt named by the date and time the order was created.
This will help the store keep up with old and new orders to help keep the workflow steady.
## Class Diagram

<!-- OPTIONAL. Only when the project asks for one (Capstone 2 onward). Export the diagram as a PNG into the
     images folder and keep the line below. If your project has no class diagram, delete this whole section,
     heading included. -->

![pizza-class-diagram.png](images/pizza-class-diagram.png)

## Features

<!-- One bullet per thing the app can do, in the order of your menu. Mark bonuses.
     For an API (Capstone 3), one line per endpoint instead: method, path, what it does.
     Be honest: list what works. If something is half done, say so under Future Work instead.
     Example:
     - Shows every product in the store
     - Searches products by name (bonus) -->

- add any product to the receipt
- shows the cost of products and toppings
- can view all receipts made in the folder

## User Stories

<!-- The stories you worked from, one per bullet, in the format you learned in Workbook 3b:
     As a [type of user], I want [some goal] so that [some reason].
     Same text as the cards on your GitHub project board. -->

- As a customer, I want to build my own pizza, so that I can enjoy my own custom order
- As a customer, I want to have an order without pizza, so that I can only order a drink and/or garlic knot
- As a customer, I want to add any amount of items to my order, so that I can share with others
- As a customer, I want to add a drink or garlic knot to my order, so that I can fully enjoy my order
- As a customer, I want to be told if I'm doing something worry, so that I have a easier time ordering from the app
- As a customer, I want to view my orders before checking out, so that I can confirm my order before paying

## Setup

### Prerequisites

- Java 17 (Amazon Corretto), the version used in class.
- IntelliJ IDEA Community Edition: <https://www.jetbrains.com/idea/download/>

### Running the application

1. Clone this repository, or download it as a zip and unzip it.
2. In IntelliJ: File > Open, pick the project folder (the one that holds `pom.xml`), press Open.
3. Wait for IntelliJ to finish indexing (progress bar at the bottom).
4. Open `src/main/java/com/pluralsight/YourMainClassName.java`. <!-- replace YourMainClassName with the class that has main -->
5. Right-click inside the file and choose Run 'YourMainClassName.main()'.

### Data and configuration

<!-- OPTIONAL. Anything the program needs that is not code: data files and where they must sit, files the
     program creates, a database script to run first, a settings file to edit (connection, port).
     If there is nothing, delete this subsection, heading included.
     Example:
     - `inventory.csv` sits at the project root, next to `pom.xml`. The program reads it at start.
     - `logs.txt` is created by the program at the project root on the first run. -->

- The program need a receipts folder to store the dateTime.txt made in the program

## Technologies Used

- Java 17
- IntelliJ IDEA
<!-- Add anything else you used: a library, Maven plugins, an external tool. For a console app this list is short. That is fine. -->

## Demo

<!-- Pictures of the app running: the console for a console app, Insomnia or Swagger for an API.
     Screenshots are enough; a GIF is a bonus.
     1. Create a folder named `images` at the project root, next to `pom.xml`.
     2. Take screenshots of the app in the IntelliJ console (the menu, one feature, one error message):
          Windows: Win + Shift + S, drag a rectangle, then paste into Paint and save as PNG, or open the
                   notification and save. Save into the `images` folder.
          Mac:     Shift + Cmd + 4, drag a rectangle. The file lands on the Desktop; move it into `images`.
     3. Name the files by what they show: `images/menu.png`, `images/search.png`.
     4. Reference each one below with a relative path. No spaces in file names.
     5. Commit the images with the rest of your work (Git > Commit shows them as unversioned files: tick them).
     Optional GIF: LICEcap (free, Windows and Mac, <https://www.cockos.com/licecap/>) records a region of the
     screen straight to a .gif. Keep it under 10 seconds and under 10 MB, save it into `images`. -->

![Main menu](images/menu.png)![homescreen.png](images/homescreen.png)

![One feature in action](images/menu.png)![checkout-1.png](images/checkout-1.png)

![One feature in action](images/menu.png)![checkout-2.png](images/checkout-2.png)

## A piece of code I am proud of

<!-- Paste one short block of your own code (5 to 15 lines) between the three backticks, then write two
     or three sentences: what it does and why you chose to write it that way. This is what you show on
     demo day and what you talk about in an interview. -->

```java
for (Product product : order.getProducts()) {
            if (product instanceof Pizza pizza) {
                receipt.append("Pizza\n");
                receipt.append("--------\n");
                receipt.append("Size: ").append(pizza.getSize()).append("\n");
                receipt.append("Crust: ").append(pizza.getCrust()).append("\n");
                receipt.append("Stuffed Crust: ").append(pizza.isStuffedCrust() ? "(Yes)" : "(No)").append("\n");
                for (Topping topping : pizza.getToppings()) {
                    if (topping instanceof Meat meat) {
                        receipt.append(topping.getName()).append(meat.isExtra() ? " (Extra)" : "").append("\n");
                        receipt.append("Price: $").append(topping.getPrice(pizza.getSize()).setScale(2)).append("\n");
                    } else if (topping instanceof Cheese cheese) {
                        receipt.append(topping.getName()).append(cheese.isExtra() ? " (Extra)" : "").append("\n");
                        receipt.append("Price: $").append(topping.getPrice(pizza.getSize()).setScale(2)).append("\n");
                    } else {
                        receipt.append(topping.getName()).append("\n");
                        receipt.append("Price: $").append(topping.getPrice(pizza.getSize()).setScale(2)).append("\n");
                    }
```
This code build the receipt into a file so it can be added to the folder. I chose to use a StringBuilder because I wanted to practice more with it, and better my understanding of when it would be used when coding.
## Future Work

<!-- What you would add or fix next, one bullet each. Unfinished bonuses belong here. -->

- create images and add color for each of my screens
- use streams to make my code look cleaner
- use unit testing for my methods

## Resources

<!-- What helped you: the workbook, the week's hub pages, a tutorial, a documentation page. Real links. -->

- Java YearUp Fall 2026 hub: <https://raymaroun.github.io/yearup-java-fall2026/>
- CoPilot AI Agent: <https://copilot.cloud.microsoft/chat/agent/T_20b53e3f-d488-d128-27fc-440ed32e7a02.eade2051-4773-4cb0-aa3e-b17cdf11ebd4.gpt.17fde386-a7a1-4dd0-a089-a0b0a70bb567?lhredirected=1&fromcode=cmm5vstpudj&es=AutoSignIn&redirfrom=[%22userTypeCookie%22%2C%22cosmicRingCookie%22]>

## Author

<!-- Your name and, if you like, your GitHub profile link. For a team workshop, one line per person with what each one built. -->

- **Adrian Lewis**

## Thanks

<!-- Optional. The people who helped: the instructor, a classmate who debugged with you, a mentor. -->

- Thank you to Raymond for the many resources he created to help with this project