package com.mbc.structures.queue

import com.mbc.structures.linkedlist.LinkedList
import com.mbc.structures.linkedlist.emptyLinkedList

fun emptyClassQueue(): ClassQueue = ClassQueue(emptyLinkedList())

class ClassQueue(
    private val elements: LinkedList
) {
    fun push(element: String): Unit = TODO()
    fun pop(): String? = TODO()
}