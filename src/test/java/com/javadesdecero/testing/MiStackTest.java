package com.javadesdecero.testing;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.EmptyStackException;
import java.util.LinkedList;

import static org.junit.jupiter.api.Assertions.*;

/**
 * TDD: Implementar y testear una estructura Stack genérica.
 */
class MiStackTest {

    // Implementación mínima para los tests (inner class)
    static class MiStack<T> {
        private final LinkedList<T> elementos = new LinkedList<>();

        void push(T item) { elementos.addFirst(item); }

        T pop() {
            if (isEmpty()) throw new EmptyStackException();
            return elementos.removeFirst();
        }

        T peek() {
            if (isEmpty()) throw new EmptyStackException();
            return elementos.getFirst();
        }

        boolean isEmpty() { return elementos.isEmpty(); }

        int size() { return elementos.size(); }
    }

    private final MiStack<Integer> stack = new MiStack<>();

    @Test
    @DisplayName("Stack recién creado está vacío")
    void stackVacio() {
        assertTrue(stack.isEmpty());
        assertEquals(0, stack.size());
    }

    @Test
    @DisplayName("Push agrega elementos y actualiza size")
    void pushAgregaElementos() {
        stack.push(10);
        stack.push(20);
        assertFalse(stack.isEmpty());
        assertEquals(2, stack.size());
    }

    @Test
    @DisplayName("Pop remueve y retorna el último elemento (LIFO)")
    void popRetornaUltimo() {
        stack.push(1);
        stack.push(2);
        stack.push(3);
        assertEquals(3, stack.pop());
        assertEquals(2, stack.pop());
        assertEquals(1, stack.size());
    }

    @Test
    @DisplayName("Peek retorna el tope sin removerlo")
    void peekNoRemueve() {
        stack.push(42);
        assertEquals(42, stack.peek());
        assertEquals(42, stack.peek()); // sigue ahí
        assertEquals(1, stack.size());
    }

    @Test
    @DisplayName("Pop en stack vacío lanza EmptyStackException")
    void popVacioLanzaExcepcion() {
        assertThrows(EmptyStackException.class, () -> stack.pop());
    }

    @Test
    @DisplayName("Peek en stack vacío lanza EmptyStackException")
    void peekVacioLanzaExcepcion() {
        assertThrows(EmptyStackException.class, () -> stack.peek());
    }
}
