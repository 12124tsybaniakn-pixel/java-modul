using System;
using System.Collections.Generic;
using System.IO;

class Matrix
{
    public double[,] data;
    public int rows;
    public int cols;

    public Matrix(int r, int c)
    {
        rows = r;
        cols = c;
        data = new double[r, c];
    }

    public Matrix Multiply(Matrix b)
    {
        if (cols != b.rows)
            throw new Exception("Матриці неможливо перемножити");

        Matrix result = new Matrix(rows, b.cols);

        for (int i = 0; i < rows; i++)
            for (int j = 0; j < b.cols; j++)
                for (int k = 0; k < cols; k++)
                    result.data[i, j] += data[i, k] * b.data[k, j];

        return result;
    }

    public Matrix Multiply(double number)
    {
        Matrix result = new Matrix(rows, cols);
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                result.data[i, j] = data[i, j] * number;
        return result;
    }

    public void Print()
    {
        for (int i = 0; i < rows; i++)
        {
            for (int j = 0; j < cols; j++)
                Console.Write(data[i, j] + " ");
            Console.WriteLine();
        }
    }

    public override string ToString()
    {
        string s = "";
        for (int i = 0; i < rows; i++)
        {
            for (int j = 0; j < cols; j++)
                s += data[i, j] + " ";
            s += "\n";
        }
        return s;
    }
}

class Program
{
    static void Main()
    {
        List<string> info = new List<string>();

        Matrix A = new Matrix(2, 2);
        A.data[0, 0] = 1; A.data[0, 1] = 2;
        A.data[1, 0] = 3; A.data[1, 1] = 4;

        Matrix B = new Matrix(2, 2);
        B.data[0, 0] = 5; B.data[0, 1] = 6;
        B.data[1, 0] = 7; B.data[1, 1] = 8;

        Matrix C = A.Multiply(B);
        Matrix D = A.Multiply(2);

        info.Add("Матриця A:\n" + A);
        info.Add("Матриця B:\n" + B);
        info.Add("A * B:\n" + C);
        info.Add("A * 2:\n" + D);

        File.WriteAllLines("matrices.txt", info);

        Console.WriteLine("Записано у файл matrices.txt");
    }
}
