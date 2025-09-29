/**
 *
 */
package com.diaz.edgar.service.customer.client.domain.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

/**
 * @author Edgar Diaz
 */
class PersonModelTest {


    @Test
    void testPersonModelBuilder() {
        TestPersonModel person = TestPersonModel.builder().id("1").name("John Doe").genre("Male")
            .age(30).dni("12345678").address("123 Elm Street").phone("123-456-7890").build();

        assertNotNull(person);
        assertEquals("1", person.getId());
        assertEquals("John Doe", person.getName());
        assertEquals("Male", person.getGenre());
        assertEquals(30, person.getAge());
        assertEquals("12345678", person.getDni());
        assertEquals("123 Elm Street", person.getAddress());
        assertEquals("123-456-7890", person.getPhone());
    }

    @Test
    void testNoArgsConstructor() {
        TestPersonModel person = new TestPersonModel();

        assertNotNull(person);
        assertNull(person.getId());
        assertNull(person.getName());
        assertNull(person.getGenre());
        assertNull(person.getAge());
        assertNull(person.getDni());
        assertNull(person.getAddress());
        assertNull(person.getPhone());
    }

    @Test
    void testEqualsAndHashCode() {
        TestPersonModel person1 = TestPersonModel.builder().id("1").name("John Doe").genre("Male")
            .age(30).dni("12345678").address("123 Elm Street").phone("123-456-7890").build();

        TestPersonModel person2 = TestPersonModel.builder().id("1").name("John Doe").genre("Male")
            .age(30).dni("12345678").address("123 Elm Street").phone("123-456-7890").build();

        assertEquals(person1, person2);
        assertEquals(person1.hashCode(), person2.hashCode());
    }

}
