package com.tp3.foodie.model

private fun detalle(
    id: String, nombre: String, categoryId: String, categoryName: String,
    descripcion: String, rating: Double, s: Double, m: Double, l: Double
) = DishDetail(
    id = id, name = nombre, categoryId = categoryId, categoryName = categoryName,
    description = descripcion, imageUrl = "", rating = rating,
    sizes = listOf(SizeOption("S", s), SizeOption("M", m), SizeOption("L", l))
)

val detallesEjemplo = listOf(
    detalle("d01", "Prawn Mix Salad", "seafood", "Seafood",
        "Chilled prawns with avocado, red onion and mixed greens, finished with a light citrus dressing.",
        4.0, 7.49, 8.99, 10.49),
    detalle("d02", "BBQ Chicken", "bbq", "BBQ",
        "Grilled chicken with a smoky barbecue glaze, served with roasted vegetables and lime.",
        4.6, 5.49, 6.99, 8.49),
    detalle("d03", "Grill Chicken", "bbq", "BBQ",
        "Roast chicken with crisp skin and herbs, served with grilled vegetables.",
        4.4, 9.99, 11.99, 13.99),
    detalle("d04", "Prawn mix rice", "rice", "Rice",
        "Rice tossed with prawns, egg and vegetables.",
        4.2, 4.99, 5.99, 7.49),
    detalle("d05", "Burger", "fast_food", "Fast food",
        "Beef burger with cheese, lettuce and sauce on a toasted bun.",
        4.3, 5.49, 6.99, 8.49),
    detalle("d06", "Vanilla Ice Cream", "ice_cream", "Ice cream",
        "A scoop of vanilla ice cream.",
        4.7, 3.5, 4.5, 5.5),
    detalle("d07", "Garden Bowl", "vegetarian", "Vegetarian",
        "A bowl of seasonal vegetables, grains and herbs.",
        4.5, 6.5, 7.5, 8.5),
    detalle("d08", "Fried Chicken", "fast_food", "Fast food",
        "Crispy fried chicken with a savory coating.",
        4.1, 8.5, 9.5, 11.5)
)

private val idsDestacados = setOf("d01", "d02", "d03")
private val idsPopulares = setOf("d04", "d05", "d06", "d07", "d08")

val platosEjemplo: List<Dish> = detallesEjemplo.map { d ->
    Dish(
        id = d.id, name = d.name, categoryId = d.categoryId, categoryName = d.categoryName,
        price = d.precio("M"), imageUrl = d.imageUrl, rating = d.rating,
        featured = d.id in idsDestacados, popular = d.id in idsPopulares
    )
}