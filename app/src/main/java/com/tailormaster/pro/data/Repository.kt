package com.tailormaster.pro.data

class Repository(private val db: AppDatabase) {
    // Customers
    fun getAllCustomers() = db.customerDao().getAll()
    fun searchCustomers(query: String) = db.customerDao().search(query)
    suspend fun getCustomerById(id: Long) = db.customerDao().getById(id)
    fun getCustomerCount() = db.customerDao().getCount()
    suspend fun insertCustomer(customer: Customer) = db.customerDao().insert(customer)
    suspend fun updateCustomer(customer: Customer) = db.customerDao().update(customer)
    suspend fun deleteCustomer(customer: Customer) = db.customerDao().delete(customer)

    suspend fun generateCustomerCode(name: String): String {
        val existing = db.customerDao().countByName(name)
        val cleanName = name.trim().replaceFirstChar { it.uppercase() }.split(" ").firstOrNull() ?: name
        val number = (existing + 1).toString().padStart(3, '0')
        return "$cleanName-$number"
    }

    // Orders
    fun getAllOrders() = db.orderDao().getAll()
    fun getOrdersByStatus(status: OrderStatus) = db.orderDao().getByStatus(status)
    fun getOrdersByCustomer(customerId: Long) = db.orderDao().getByCustomer(customerId)
    fun countOrdersByStatus(status: OrderStatus) = db.orderDao().countByStatus(status)
    suspend fun insertOrder(order: Order) = db.orderDao().insert(order)
    suspend fun updateOrder(order: Order) = db.orderDao().update(order)
    suspend fun deleteOrder(order: Order) = db.orderDao().delete(order)
}
