import java.util.Comparator;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
      List<Integer> numbers= List.of(2,5,7,5,10,3);
      var max=numbers.stream().max(Comparator.comparing(num->num)).
              orElse(0);
      System.out.println(max);
      numbers.stream().sorted(Comparator.comparing(num->num)).
              forEach(num-> System.out.println("numbers = "+num));


    }
}