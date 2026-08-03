package com.sho.ecommerce.data.mapper

import com.sho.ecommerce.data.local.entity.CartEntity
import com.sho.ecommerce.data.model.Cart as DataCart
import com.sho.ecommerce.data.model.CartProduct as DataCartProduct
import com.sho.ecommerce.data.model.Product as DataProduct
import com.sho.ecommerce.data.model.User as DataUser
import com.sho.ecommerce.domain.model.*

fun DataProduct.toDomain(): Product {
    return Product(
        id = id,
        title = title,
        price = price,
        description = description,
        category = category,
        image = image
    )
}

fun DataUser.toDomain(): User {
    return User(
        id = id,
        email = email,
        firstName = firstName,
        lastName = lastName,
        username = username,
        avatar = avatar
    )
}

fun DataCart.toDomain(): Cart {
    return Cart(
        id = id,
        userId = userId,
        date = date,
        products = products.map { it.toDomain() }
    )
}

fun DataCartProduct.toDomain(): CartProduct {
    return CartProduct(
        productId = productId,
        quantity = quantity
    )
}

fun CartEntity.toDomain(): CartItem {
    return CartItem(
        productId = productId,
        title = title,
        price = price,
        image = image,
        quantity = quantity,
        category = category
    )
}

fun CartItem.toEntity(): CartEntity {
    return CartEntity(
        productId = productId,
        title = title,
        price = price,
        image = image,
        quantity = quantity,
        category = category
    )
}
