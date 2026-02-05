package order

data class Order(
    val id: Int,
    val clientName: String,
    val dish: Dish,
    var status: OrderStatus = OrderStatus.PENDING
)
