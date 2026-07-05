class FunctionalShoppingCart {

        data class Product(
            val id: Int,
            val name: String,
            val price: Double,
            val category: String
        )

        private val cart = mutableListOf<Product>()

        fun addProduct(product: Product) {
            cart.add(product)
            println("${product.name} added to cart.")
        }

        fun removeProduct(id: Int) {
            val product = cart.find { it.id == id }

            if (product != null) {
                cart.remove(product)
                println("${product.name} removed from cart.")
            } else {
                println("Product not found.")
            }
        }

        fun displayCart() {
            if (cart.isEmpty()) {
                println("\nCart is empty.")
                return
            }

            println("\n========== SHOPPING CART ==========")
            cart.forEach {
                println("${it.id}. ${it.name} | ${it.category} | Ksh ${it.price}")
            }
        }

        fun calculateTotal() {
            val total = cart.sumOf { it.price }
            println("\nTotal Cost: Ksh $total")
        }

        fun filterByCategory(category: String) {
            println("\nProducts in $category category:")

            val filtered = cart.filter {
                it.category.equals(category, ignoreCase = true)
            }

            if (filtered.isEmpty()) {
                println("No products found.")
            } else {
                filtered.forEach {
                    println("${it.name} - Ksh ${it.price}")
                }
            }
        }

        fun sortByPrice() {
            println("\nProducts Sorted by Price:")

            cart.sortedBy { it.price }
                .forEach {
                    println("${it.name} - Ksh ${it.price}")
                }
        }

        fun searchProduct(name: String) {
            val product = cart.find {
                it.name.equals(name, ignoreCase = true)
            }

            if (product != null) {
                println("\nProduct Found:")
                println("${product.name} | ${product.category} | Ksh ${product.price}")
            } else {
                println("\nProduct not found.")
            }
        }

        fun expensiveProducts(amount: Double) {
            println("\nProducts costing above Ksh $amount")

            val expensive = cart.filter {
                it.price > amount
            }

            if (expensive.isEmpty()) {
                println("None found.")
            } else {
                expensive.forEach {
                    println("${it.name} - Ksh ${it.price}")
                }
            }
        }

        fun cartStatistics() {
            println("\n========== CART STATISTICS ==========")
            println("Number of Products: ${cart.count()}")
            println("Contains Electronics: ${cart.any { it.category == "Electronics" }}")
            println("Total Cost: Ksh ${cart.sumOf { it.price }}")
        }
    }

    fun main() {

        val shoppingCart = FunctionalShoppingCart()

        shoppingCart.addProduct(
            FunctionalShoppingCart.Product(
                1,
                "Laptop",
                85000.0,
                "Electronics"
            )
        )

        shoppingCart.addProduct(
            FunctionalShoppingCart.Product(
                2,
                "Headphones",
                4500.0,
                "Electronics"
            )
        )

        shoppingCart.addProduct(
            FunctionalShoppingCart.Product(
                3,
                "Coffee",
                650.0,
                "Groceries"
            )
        )

        shoppingCart.addProduct(
            FunctionalShoppingCart.Product(
                4,
                "Notebook",
                250.0,
                "Stationery"
            )
        )

        shoppingCart.addProduct(
            FunctionalShoppingCart.Product(
                5,
                "Phone",
                42000.0,
                "Electronics"
            )
        )

        shoppingCart.displayCart()

        shoppingCart.calculateTotal()

        shoppingCart.filterByCategory("Electronics")

        shoppingCart.sortByPrice()

        shoppingCart.searchProduct("Phone")

        shoppingCart.expensiveProducts(5000.0)

        shoppingCart.cartStatistics()

        shoppingCart.removeProduct(3)

        shoppingCart.displayCart()

        shoppingCart.calculateTotal()
    }