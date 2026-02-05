import order.Dish
import workers.Server

class Client(
    val name: String
) {
    fun placeOrder(server: Server, dish: Dish) {
        server.takeOrder(this, dish)
    }
}