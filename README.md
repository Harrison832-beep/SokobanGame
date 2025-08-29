# AE2DMS-CW-20125919

**Word count**: 494

**Picture**: 1



A Sokoban game project is required to be maintained in order to achieve higher comprehensive level for any future developers or users.

## Main Code Refactorization

Several refactoring activities were conducted in order to clean up the code:

* Class ```GameObject``` was changed from **enumeration** to an **abstract class** to allow more flexibility.
  * Making ```GameObject``` an abstract class and creating subsequent child classes for  ```Keeper```, ```Crate```, ```Diamond```, ```Wall```, and ```Floor```,  allows only one objects grid to be iterated. If want to check if a ```Crate``` is on a ```Diamond```, calls method ```isOnDiamond()``` will be enough instead of getting the two ```GameGrid``` from ```Level``` every time.
    * ```Keeper``` and ```Crate``` belongs to another abstract child class of ```GameObject``` called ```MovableObject```, which has the methods ```setOnDiamond()``` and ```isOnDiamond()```.
  * And for the sake of cleanness in *Level*'s constructor, a ```GameObjectFactory``` was created. 
  * It can be furthered refactored to have *Level* holds only one ```GameGrid```, the ```objectsGrid```. But due to time issue, this idea was not implemented.

* The operation of reading game files and constructing ```Level```  objects was **extracted** from ```GameEngine``` to  ```LevelFactory```. 
* Also a ```LevelManager``` was created to **store all ```Level``` objects** and perform operation such as ```getNextLevel()``` on them.
  * This is useful for the "Reset Level" function, saving game status, and "Undo" function.

* The responsibility of **moving game objects** on the game board was also extracted from ```GameEngine``` to a new class ```GridMover``` that is associated with each ```Level``` object.
  * ```GameEngine``` will use ```GridMover``` instead when a user presses the keyboard.

* And Other small refactoring activities include:
  * Removing unused iterator in ```GameGrid```.
  * Making the ```Point``` object access consistent.
    * In the original code, some places use ```(column, row)``` to access object in ```GameGrid``` while some other places use ```(row, column)```.
    * Applying singleton pattern on ```GameEngine``` class.



## MVC Patterns

To separate the user interface with the main code, MVC pattern was also applied to the code:

* A ```GamePaneController``` and its corresponding FXML file ```gamePane.fxml```  was added, all the menus and menu items originally in ```Main``` are all moved to this controller and ```gamePane.fxml``` file.
* A ```MenuPageController``` and ```menuPage.fxml``` was added, this is now the first page the user will see when the program starts.
* A ```DialogController``` and ```dialog.fxml``` was added. This is for showing the high score board, the victory message was changed to be shown in an alert window.
* Above these 3 controllers, a ```SceneManager``` was created to be in charge of **switching the scenes** such as switch from menu page to the game pane.



## New Features

New features are added to improve the game's outlook, apart from implementing ```Undo```, ```Save Game```, ```Toggle Music```:

* ```GraphicObject``` was replaced by class ```GraphicGrid```, which loads images to the game pane.

* ```GraphicGrid``` also allows the functionality of changing theme of the game, that is, change the entire look of the game.
* A permanent **high score board** was added when the game is finished.
* A **menu page** that allows user to choose whether to start new game or load game was added.



## Class Diagram

Finally, a class diagram that shows the relationships between classes:

![Sokoban class diagram](./diagram/Sokoban class.jpg)

