package com.example.whattodo;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class NewTaskModelTest {

    @Test
    public void newTaskDefaultsAndMutations() {
        NewTaskModel task = new NewTaskModel("Buy milk", "2 liters");
        assertEquals("Buy milk", task.getTitle());
        assertEquals("2 liters", task.getContent());
        assertFalse(task.isChecked());

        task.setChecked(true);
        task.setTitle("Buy oat milk");
        task.setContent("1 liter");

        assertTrue(task.isChecked());
        assertEquals("Buy oat milk", task.getTitle());
        assertEquals("1 liter", task.getContent());
    }
}
