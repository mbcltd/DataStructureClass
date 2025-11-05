package com.mbc.structures.stack

import com.mbc.structures.linkedlist.LinkedList
import com.mbc.structures.linkedlist.emptyLinkedList

fun emptyClassStack(): ClassStack = ClassStack(emptyLinkedList())

class ClassStack(
    private val elements: LinkedList
) {
    fun push(element: String): Unit = TODO()
    fun pop(): String? = TODO()
}