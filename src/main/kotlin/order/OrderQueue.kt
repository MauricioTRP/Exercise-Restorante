package order

import java.util.ArrayDeque

class OrderQueue {
    private val queue = ArrayDeque<Order>()

    fun addOrder(clientName: String, dish: Dish) {
        val order = Order(
            id = (1..1000).random(),
            clientName = clientName,
            dish = dish
        )

        queue.addLast(order)
    }

    /**
     * Obtiene y remueve la orden pendiente más antigua
     * si no hay pedidos pendientes returna null
     *
     * @return - null si no hay ordenes pendientes, o la orden pendiente más antigua
     */
    fun getOldestOrderPending() : Order? {
        while (queue.isNotEmpty()) {
            val head = queue.peekFirst()
            if (head.status == OrderStatus.PENDING) {
                return queue.removeFirst()
            }

            queue.removeFirst()
        }

        return null
    }

    fun takeSnapshot(): List<Order> = queue.toList()
}