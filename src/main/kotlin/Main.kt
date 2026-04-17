import menu.MenuController
import repository.TaskRepository

fun main() {
    println("Welcome to Task Manager!")
    println("Loading application...")

    val repository = TaskRepository()
    val menuController = MenuController(repository)

    menuController.showMainMenu()
}