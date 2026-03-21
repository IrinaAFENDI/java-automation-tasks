package com.example;

import org.junit.jupiter.api.Test;




import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
/**
 * Unit test for simple App.
 */
public class SecondMaxFinderTest
{
    private static final Logger log = LoggerFactory.getLogger(SecondMaxFinderTest.class);
    @Test
    public void regularCase(){
        log.info("Запускаем тест regularCase");
        int[] input = {5,3,8,1,9,2};
        log.debug("Входные данные: {}", input);
        int expected = 8;

        int actual = SecondMaxFinder.findSecondMax(input);

        log.info("Ожидали: {}, Получили: {}", expected, actual);

        assertEquals(expected, actual);

        log.info("Тест regularCase успешно завершен");

    }
    @Test
    public void withDuplicates(){
        int[] input = {9,9,8,8,7};
        int expected = 8;
        int actual = SecondMaxFinder.findSecondMax(input);
        assertEquals(expected, actual);
    }
    @Test
    public void allSameThrowsException(){
        int[] input = {1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1};
        assertThrows(IllegalArgumentException.class,
                () -> SecondMaxFinder.findSecondMax(input));


    }
    @Test
    public void singleElemenThrowsException(){
        int[] input = {1};
        assertThrows(IllegalArgumentException.class,
                () -> SecondMaxFinder.findSecondMax(input));


    }

    @Test
    public void emptyArrayThrowsException(){
        int[] input = {};
        assertThrows(IllegalArgumentException.class,
                () -> SecondMaxFinder.findSecondMax(input));


    }
    @Test
    public void nullArrayThrowsException(){

        assertThrows(IllegalArgumentException.class,
                () -> SecondMaxFinder.findSecondMax(null));


    }
}
