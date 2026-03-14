/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Student
 */
public class ygabyga {

    public static void main(String[] args) {
        //формирование двухмрного массива в консоль
        int[][] array = new int[4][3];

        array[0][0] = 1;
        array[0][1] = 2;
        array[1][0] = 3;
        array[1][1] = 4;
        array[2][2] = 998;

        //вывод двухмерного массива в консоль
        //print - после вывода элемента КУРСОР на следующую строку
        //НЕ ПЕРЕВОДИТСЯ
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                System.out.print(array[i][j] + "\t");
            }
            System.out.println();
        }

    }
}
