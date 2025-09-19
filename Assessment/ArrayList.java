package Assessment;

import java.util.Arrays;

    class ArrayList<E> {
        private static final int INITIAL_CAPACITY = 10;
        private Object[] elementData;
        private int size = 0;

        // Constructor to initialize storage
        public void ArrayListCustom() {
            elementData = new Object[INITIAL_CAPACITY];
        }

        // Add element to list
        public void add(E e) {
            if (size == elementData.length) {
                ensureCapacity();
            }
            elementData[size++] = e;
        }

        // Retrieve element at index
        @SuppressWarnings("unchecked")
        public E get(int index) {
            if (index < 0 || index >= size) {
                throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
            }
            return (E) elementData[index];
        }

        // Remove element at index
        public Object remove(int index) {
            if (index < 0 || index >= size) {
                throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
            }
            Object removedElement = elementData[index];
            for (int i = index; i < size - 1; i++) {
                elementData[i] = elementData[i + 1];
            }
            size--;
            return removedElement;
        }

        // Expand internal array when required
        private void ensureCapacity() {
            int newCapacity = elementData.length * 2;
            elementData = Arrays.copyOf(elementData, newCapacity);
        }

        // Display current elements
        public void display() {
            System.out.print("Displaying list: ");
            for (int i = 0; i < size; i++) {
                System.out.print(elementData[i] + " ");
            }
            System.out.println();
        }

        // Get current size
        public int size() {
            return size;
        }
}
