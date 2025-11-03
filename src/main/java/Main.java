  public class Main {
      public static void main(String[] args) {
          int rozmiar = 5; // bok kwadratu

          for (int i = 0; i < rozmiar; i++) {
              for (int j = 0; j < rozmiar; j++) {
                  // rysujemy gwiazdkę na krawędziach kwadratu
                  if (i == 0 || i == rozmiar - 1 || j == 0 || j == rozmiar - 1) {
                      System.out.print("*");
                  } else {
                      System.out.print(" ");
                  }
              }
              System.out.println(); // przejście do nowej linii
          }
      }
  }
