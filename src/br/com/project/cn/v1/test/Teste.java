package br.com.project.cn.v1.test;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class Teste {
    @Test
    void test(){
        assertTrue(true);
    }

    @Test
    void TestarSeIgualADois(){
        int a = 1 + 1;
        assertEquals(2, a);
    }

    @Test
    void testarSeIgualATres(){
        int x = 2 + 10 - 7;
        assertEquals(3, x);
    }

}