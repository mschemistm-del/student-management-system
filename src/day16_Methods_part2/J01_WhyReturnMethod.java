package day16_Methods_part2;

public class J01_WhyReturnMethod {
    public static void main(String[] args) {
        //bana bir alet(metot)lazım ki, iki tane sayı alsın ve bana toplamını versin

                int i = 6;
                // İlk metodu çağırıyoruz
                int result = getAddTwoNumbersAndReturn(5, 6);
                System.out.println("Toplam: " + result);

                // İkinci metodu çağırıyoruz
                multiplyResultWithAnyNumber(result, 3);
            }

            // Birinci Metot: Sayıları toplar ve sonucu döndürür (return)
            private static int getAddTwoNumbersAndReturn(int num1, int num2) {
                return num1 + num2;
            }

            // İkinci Metot: Sayıları çarpar ve ekrana yazdırır (void)
            public static void multiplyResultWithAnyNumber(int result, int number) {
                System.out.println("Çarpım Sonucu: " + (result * number));
            }
        }
