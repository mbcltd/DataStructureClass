package com.mbc.structures.linkedlist

fun emptyLinkedList() =
    LinkedList(null)

fun linkedListOf(vararg elements: String): LinkedList =
    emptyLinkedList().apply { elements.forEach { add(it) } }

class LinkedList(
    val firstElement: LinkedListElement?
) {
    fun add(element: String): Boolean = TODO()
    val size: Int = 0
    fun contains(element: String): Boolean = TODO()

    /* Exercise 2 - implement Iterator */
    fun iterator(): Iterator<String> = TODO()

    /* Exercise 3 - implement Collection */
    fun isEmpty(): Boolean = TODO()
    fun containsAll(elements: Collection<String>): Boolean = TODO()

    /* Stretch Goal - implement MutableCollection */
    fun remove(element: String): Boolean = TODO()
    fun addAll(elements: Collection<String>): Boolean = TODO()
    fun removeAll(elements: Collection<String>): Boolean = TODO()
    fun retainAll(elements: Collection<String>): Boolean = TODO()
    fun clear(): Unit = TODO()
}

class LinkedListElement(
    val value: String,
    val next: LinkedListElement?
)