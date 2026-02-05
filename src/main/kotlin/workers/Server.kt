package workers

import Client
import order.Dish
import order.Order
import order.OrderQueue

class Server(
    override val name: String,
    private val orderQueue: OrderQueue
) : Worker {
    override fun startShift() = println("Server $name starting shift")
    override fun endShift() = println("Server $name ending shift")

    fun takeOrder(client: Client, dish: Dish) {
        orderQueue.addOrder(client.name, dish)

        println("Server $name take order of client ${client.name}: ${dish.displayName}")
    }

    fun showPendingOrders() {
        val orders = orderQueue.takeSnapshot()

        if(orders.isEmpty()) {
            println("No hay ordenes pendientes")
        } else {
            println("Pedidos en cola")
            for (order in orders) {
                println("\t ${order.dish.displayName} from ${order.clientName} status ${order.status}")
            }
        }
    }
}