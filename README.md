# Week 5 lecture exercise

## Tic tac toe

The simple tic tac toe game in the `tictactoe` package uses MVC, but has a composition dependency between controller and view that we'd like to get rid of. This dependency exists because the controller needs to tells the view to repaint.

Instead, do the following steps to introduce the observer pattern:

1. Implement an interface for "things that have a `repaint()`" method, and make `View` implement this interface.
2. Give `Model` an attribute whose declared type is this interface.
3. Give `Model` a public setter method for updating this attribute.
4. Update `Model` so that it calls the `repaint()` method of this attribute whenever the board state is updated.
5. Remove the `view` attribute, and the call to `repaint()`, from the `Controller`.
6. In `TicTacToe`, use the setter to to connect the view and model.
7. (If you want) give the interface method a better name than repaint, since not every observer will want to repaint. Change `View` as necessary.
8. (If you want) change `Model` to allow multiple observers by having an `ArrayList` of listeners instead of just one.

How is this better than Model depending directly on View? And is it better than the previous solution, where Controller notified View?

## DrawPolygons

Our polygon code has been updated to include the factories from last week, and now includes the ability to click out new polygons.

### Adapters

We have introduced classes and interfaces to make the different interface that `drawpolygons.polygonModel.shapes` exposes compatible with `DrawPolygons`, using the Adapter Pattern.
These can be found in a separate package `drawpolygons.polygonModel.adapter`.

As a follow-up to last week, read and understand how our adapter works, and why we need to use it. Then switch the import statements in `DrawPolygons`, and se that it "just works".

### Separating concerns

What is our model? What is our view? What is our controller? These parts are not clearly separated.

The biggest offender is `DrawPolygons`, which has aspects of all three legs of MVC. (Or if you prefer, all four legs of MVC(A)).  Go through `DrawPolygons` and discuss which parts you think belong in the model, view, controller and application, respectively.

## Refactoring to use MVC

Refactor the code to use MVC, moving from `DrawPolygons` into the subpackages as needed. Consider how (classes in) the subpackages should communicate with each other. Who needs to depend on who? How do we best achieve High Cohesion, Low Coupling?

With the changes you have implemented (or plan to implement), is the system well partitioned into M, V, C and A now? The answer is not obvious, no matter how you solve it. Consider arguments for and against.
