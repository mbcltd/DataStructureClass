package com.mbc.structures.linkedlist

class LinkedList(
    val firstElement: LinkedListElement?
) {
    fun add(element: String): Boolean = TODO()
    fun remove(element: String): Boolean = TODO()
    fun addAll(elements: Collection<String>): Boolean = TODO()
    fun removeAll(elements: Collection<String>): Boolean = TODO()
    fun retainAll(elements: Collection<String>): Boolean = TODO()
    fun clear(): Unit = TODO()

    val size: Int = 0
    fun isEmpty(): Boolean = TODO()
    fun contains(element: String): Boolean = TODO()
    fun iterator(): Iterator<String> = TODO()
    fun containsAll(elements: Collection<String>): Boolean = TODO()
}

class LinkedListElement(
    val value: String,
    val next: LinkedListElement?
)