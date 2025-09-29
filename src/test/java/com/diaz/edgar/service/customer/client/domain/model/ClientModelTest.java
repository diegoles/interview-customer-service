package com.diaz.edgar.service.customer.client.domain.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import org.junit.jupiter.api.Test;

class ClientModelTest {

    @Test
    void testClientModelBuilder() {
        ClientModel client =
            ClientModel.builder().clientId("12345").password("password").status(true).build();

        assertNotNull(client);
        assertEquals("12345", client.getClientId());
        assertEquals("password", client.getPassword());
        assertTrue(client.getStatus());
    }

    @Test
    void testNoArgsConstructor() {
        ClientModel client = new ClientModel();

        assertNotNull(client);
        assertNull(client.getClientId());
        assertNull(client.getPassword());
        assertNull(client.getStatus());
    }

    @Test
    void testEqualsAndHashCode() {
        ClientModel client1 =
            ClientModel.builder().clientId("12345").password("password").status(true).build();

        ClientModel client2 =
            ClientModel.builder().clientId("12345").password("password").status(true).build();

        assertEquals(client1, client2);
        assertEquals(client1.hashCode(), client2.hashCode());
    }

    @Test
    void testSerialization() throws IOException, ClassNotFoundException {
        ClientModel client =
            ClientModel.builder().clientId("12345").password("password").status(true).build();

        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
        objectOutputStream.writeObject(client);

        ByteArrayInputStream byteArrayInputStream =
            new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
        ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
        ClientModel deserializedClient = (ClientModel) objectInputStream.readObject();

        assertNotNull(deserializedClient);
        assertEquals(client, deserializedClient);
    }

}
