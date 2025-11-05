package com.mbc.structures.linkedlist

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class LinkedListTestExercise1 {
    @Test
    fun `an empty linked list has size 0`() {
        val linkedList = emptyLinkedList()
        assertEquals(0, linkedList.size)
    }

    @Test
    fun `a linked list with an element has size 1`() {
        val linkedList = linkedListOf("foo")
        assertEquals(1, linkedList.size)
    }

    @Test
    fun `a linked list does not contain an element`() {
        val linkedList = linkedListOf("foo")
        assertFalse(linkedList.contains("bar"))
    }

    @Test
    fun `a linked list contains an element`() {
        val linkedList = linkedListOf("foo")
        assertTrue(linkedList.contains("foo"))
    }
}