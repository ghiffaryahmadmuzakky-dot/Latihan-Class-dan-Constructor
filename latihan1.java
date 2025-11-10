package com.latihan;

import java.util.Scanner;

class Segitiga{
    double a, tinggi, b, c;

    void setSegitiga(double a,double tinggi, double b, double c){
        this.a = a;
        this.tinggi = tinggi;
        this.b = b;
        this.c = c;
    }
    double getKeliling(){
        return a+b+c;
    }
    double getLuas(){
        return a*tinggi*0.5;
    }
    Segitiga(){}
    Segitiga (double a,double tinggi, double b, double c){
        setSegitiga(a,tinggi,b,c);
        getLuas();
        getKeliling();
    }
}
class Persegi{
    double a, b;

    void setPersegi(double a,double b){
        this.a = a;
        this.b = b;
    }
    double getKeliling(){
        return (a+b)*2;
    }
    double getLuas(){
        return a*b;
    }
    Persegi(){}
    Persegi(double a, double b){
        setPersegi(a,b);
        getLuas();
        getKeliling();
    }
}
class Lingkaran{
    double r;
    void setLingkaran(double r){
        this.r = r;
    }
    double getKeliling(){
        return Math.PI * 2 * r;
    }
    double getLuas(){
        return Math.PI * r * r;
    }
    Lingkaran(){}
    Lingkaran(double r){
        setLingkaran(r);
        getLuas();
        getKeliling();
    }
}

public class latihan1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("----Segitiga----");
        System.out.print("Masukkan alas segitiga: ");
        double alas = in.nextDouble();
        System.out.print("Masukkan tinggi segitiga: ");
        double tinggi = in.nextDouble();
        System.out.print("Masukkan miring sisi kiri segitiga: ");
        double miringKiri = in.nextDouble();
        System.out.print("Masukkan miring sisi kanan segitiga: ");
        double miringKanan = in.nextDouble();
        Segitiga segitiga = new Segitiga(alas,tinggi,miringKiri,miringKanan);

        System.out.println("----Persegi----");
        System.out.print("Masukkan alas persegi: ");
        double a = in.nextDouble();
        System.out.print("Masukkan tinggi persegi: ");
        double b = in.nextDouble();
        Persegi persegi = new Persegi(a,b);

        System.out.println("----Lingkaran----");
        System.out.print("Masukkan jari-jari lingkaran: ");
        double r = in.nextDouble();
        Lingkaran lingkaran = new Lingkaran(r);

        System.out.printf("""
                Segitiga:
                Alas: %.2f,Tinggi: %.2f,Sisi Kiri: %.2f,Sisi Kanan: %.2f
                Luas: %.2f
                Keliling: %.2f%n%n""", segitiga.a ,segitiga.tinggi ,segitiga.b ,segitiga.c ,segitiga.getLuas() , segitiga.getKeliling());
        System.out.printf("""
                Persegi:
                Panjang: %.2f, Tinggi: %.2f
                Luas: %.2f
                Keliling: %.2f%n%n""",persegi.a, persegi.b, persegi.getLuas(), persegi.getKeliling());
        System.out.printf("""
                Lingkaran:
                Jari-jari: %.2f
                Luas: %.2f
                Keliling: %.2f%n%n""",lingkaran.r , lingkaran.getLuas(), lingkaran.getKeliling());
    }
}
