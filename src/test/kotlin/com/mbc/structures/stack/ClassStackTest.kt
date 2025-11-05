package com.mbc.structures.stack

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

class ClassStackTest {
    @Disabled
    fun `class stack pop returns null on an empty stack`() {
        assertNull(emptyClassStack().pop())
    }

    @Disabled
    fun `class stack pops elements in the reverse order they are pushed (LIFO)`() {
        val stack = emptyClassStack()
        stack.push("foo")
        stack.push("bar")

        assertEquals("bar", stack.pop())
        assertEquals("foo", stack.pop())
        assertNull(stack.pop())
    }
}