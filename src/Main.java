public class Main {
     public static void main (String[] args) throws ImpossibleTriangle {
          try {
               Triangle triangle = new Triangle(100,100,100,0,0,0);
               
               System.out.println(TriangleCalculator.getCase(triangle));
          } catch(ImpossibleTriangle e) {
               e.printStackTrace();
          }
     }    
}