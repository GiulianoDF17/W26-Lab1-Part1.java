//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main{
    public static void main(String[] args) {
        int[] example1 = {1, 10, 6, 2, 5, 4, 8, 3, 7, 9, 12, 10, 12};
        int[] example2 = {1, 1};

        System.out.println("Example 1: " + Part1.maxArea(example1));
        System.out.println("Example 2: " + Part1.maxArea(example2));

        int[] example3 = {-1, 2, 1, -4};
        int target = 1;

        System.out.println("Example 1: " + Part1.closestToTarget(example3, target));
    }
}