package com.sho.ecommerce.utils

/*
* 4-Create for — RESOURCE CLASS (VERY IMPORTANT).its also call sealed class.
* */


sealed class Resource<T> {

    class Loading<T> : Resource<T>()
    class Success<T>(val data: T) : Resource<T>()
    class Error<T>(val message: String) : Resource<T>()
}