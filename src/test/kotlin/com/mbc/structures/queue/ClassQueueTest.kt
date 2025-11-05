package com.mbc.structures.queue

import com.mbc.structures.stack.emptyClassStack
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

class ClassQueueTest {
    @Disabled
    fun `class queue pop returns null on an empty stack`() {
        assertNull(emptyClassStack().pop())
    }

    @Disabled
    fun `class queue pops elements in the order they are pushed (FIFO)`() {
        val stack = emptyClassStack()
        stack.push("foo")
        stack.push("bar")

        assertEquals("foo", stack.pop())
        assertEquals("bar", stack.pop())
        assertNull(stack.pop())
    }
}