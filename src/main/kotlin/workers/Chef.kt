package workers

import order.OrderQueue
import order.OrderStatus

class Chef(
    override val name: String,
    private val orderQueue: OrderQueue
) : Worker {
    override fun startShift() = println("Chef $name comienza el turno")
    override fun endShift() = println("Chef $name termina el turno")

    fun cookNextOrder() {
        val pendingOrder = orderQueue.getOldestOrderPending()

        if (pendingOrder == null) {
            println("Chef $name dice que no hay ordenes pendientes")
            return
        }

        pendingOrder.status = OrderStatus.COOKING
        println("${pendingOrder.dish.displayName} se está cocinando")

        pendingOrder.status = OrderStatus.DONE
        println("El plato de ${pendingOrder.clientName} está listo")

    }
}