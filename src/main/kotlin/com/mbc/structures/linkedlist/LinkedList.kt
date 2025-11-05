package com.mbc.structures.linkedlist

fun emptyLinkedList() =
    LinkedList(null)

fun linkedListOf(vararg elements: String): LinkedList =
    emptyLinkedList().apply { elements.forEach { add(it) } }

class LinkedList(
    var firstElement: LinkedListElement?
) {
    fun add(element: String): Boolean = TODO()
    val size: Int = 0
    fun contains(element: String): Boolean = TODO()
}

class LinkedListElement(
    val value: String,
    var next: LinkedListElement?
)