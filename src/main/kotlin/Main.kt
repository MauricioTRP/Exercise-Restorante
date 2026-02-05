import order.Dish
import order.OrderQueue
import workers.Chef
import workers.Server


fun main() {
    val orderQueue = OrderQueue()

    val waiter = Server("Camilo", orderQueue)
    val chef = Chef("Carmen", orderQueue)

    val karina = Client("Karina")
    val alvaro = Client("Alvaro")
    val ignacia = Client("Ignacia")

    karina.placeOrder(waiter, Dish.PASTEL_DE_CHOCLO)
    alvaro.placeOrder(waiter, Dish.CHILEAN_RAMEN)
    ignacia.placeOrder(waiter, Dish.COMPLETOS)

    println()
    waiter.showPendingOrders()

    println("\n------- Chef trabajando ------\n")
    chef.cookNextOrder()
    chef.cookNextOrder()
    chef.cookNextOrder()
    chef.cookNextOrder()

    waiter.showPendingOrders()

    chef.endShift()
    waiter.endShift()
}