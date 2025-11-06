package com.mbc.structures.linkedlist

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class LinkedListTestExercise1 {
    @Test
    fun `an empty linked list has size 0`() {
        val linkedList = emptyClassLinkedList()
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

    @Test
    fun `a linked list can access an element`() {
        val linkedList = linkedListOf("foo", "bar")
        assertEquals("foo", linkedList.get(0))
        assertEquals("bar", linkedList.get(1))
        assertThrows<IndexOutOfBoundsException> { linkedList.get(2) }
    }
}