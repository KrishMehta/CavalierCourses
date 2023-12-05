[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-24ddc0f5d75046c5622901739e7c5dd533143b0c8e959d652212380cedb1ea36.svg)](https://classroom.github.com/a/DC1SF4uZ)
# Homework 6 - CRUDdy Course Reviews

## Authors
1) Krish Mehta, kvm3jp, [KrishMehta]
2) Darren Amona, tvs3rd, [darrenamona]
3) Grant Garland, ups7sm, [Grant-B-Garland]
4) Thomas DeCanio, nxp2xq, [thomasdecan]

## To Run

To run the application, first ensure you are using JDK 17.0.9 and JavaFX 17.0.9. \
\
Next, add the following VM arguments to the run configurations: \
`--module-path [PATH_TO_JAVAFX_LIB_FOLDER] --add-modules javafx.controls,javafx.fxml` \
Note you will need to fill in [PATH_TO_JAVAFX_LIB_FOLDER] with the path to your own JavaFX lib folder. \
\
The application can then be run from the `CourseReviewsApplication.java` file.

## Contributions

List the primary contributions of each author. It is recommended to update this with your contributions after each coding session.:

### [Author 1 - Krish Mehta]

* Created CourseReviewsApplication class to run application
* Configured and integrated Hibernate
* Created FXML for Login scene
* Created FXML for Create New User scene
* Created FXML for Course Search scene
* Created FXML for Course Reviews scene
* Worked on FXML for My Reviews scene
* Worked on LoginController class to handle backend of Login scene
* Worked on CreateNewUserController class to handle backend of Create New User scene
* Worked on CourseSearchController class to handle backend of Course Search scene
* Worked on CourseReviewsController class to handle backend of Course Reviews scene
* Worked on MyReviewsController class to handle backend of My Reviews scene
* Created User class using Jakarta Persistence
* Edited Course class using Jakarta Persistence
* Edited Review class using Jakarta Persistence
* Implemented `logInUser`, `createNewUser`, and `getUser` in UserService class
* Worked on `addCourse` and `getCourse` in CourseService class
* Implemented `saveReview`, `deleteReview` and `getReview` in ReviewService class
* Created custom Alert class for displaying alert messages
* Created SceneUtil class for handling scene switching
* Refactored and reformatted
* Tested application

### [Author 2 - Darren Amona]

* Added the constraints and error popups for creating a username and password: password < 8, the username must be unique and nonnull
* Made the login logic that checks if the user enters the correct credentials it changes the scene, if not it displays an error popup
* Did the HQL for the Course and Review classes
* Wrote the ReviewService which was the logic behind the Review database
* Did some of the FXML using Scene Builder for the Course Review and did the whole scene for the My Review Scenes
* Implemented wrap text for course reviews as well as deleting a review
* Did some refactoring

### [Author 3 - Grant Garland]

* Helped implement scene switching
* Implemented show password checkbox and added TextField beneath PasswordField to hide/show
* Created pop-ups for successfully creating account or errors for creating new account and login
* Implemented the addCourse method in CourseService and checks to see if the course already exists
* Initialized tableView with courses in course search and updates after new course is added
* Helped refactor and test application
* Redesigned the entire UI in Scene Builder

### [Author 4 - Thomas DeCanio]

* Implemented the handleSearchButton, matching subject and number exactly and matching to substrings of title
* Fixed error messages for the popups in UserService not fully displaying 
* Edited course reviews scene so that course information does not overlap with buttons
* Edited course reviews scene so that average rating is better positioned
* Bugfixed issue where courses in my reviews table were unclickable
* Edited buttons to better match function and vice versa
* Tested application and general bigfixing


## Issues

None found at time of submission