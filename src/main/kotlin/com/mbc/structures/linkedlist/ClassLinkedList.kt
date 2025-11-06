package com.mbc.structures.linkedlist

fun emptyClassLinkedList() = ClassLinkedList()

fun linkedListOf(vararg elements: String): ClassLinkedList =
    emptyClassLinkedList().apply { elements.forEach { add(it) } }

class ClassLinkedList {
    fun add(element: String): Boolean = TODO()
    val size: Int = 0
    fun contains(element: String): Boolean = TODO()
    fun get(index: Int): String = TODO()
}
