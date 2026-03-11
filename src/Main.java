//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //task 1
        var dog = 8.0;
        var cat = 3.6;
        var paper = 763789;
        System.out.println("dog: " + dog);
        System.out.println("cat: " + cat);
        System.out.println("paper: " + paper);
        //task 2
        dog = dog + 4;
        cat = cat + 4;
        paper = paper + 4;
        System.out.println("dog + 4: " + dog);
        System.out.println("cat + 4: " + cat);
        System.out.println("paper + 4: " + paper);
        //task 3
        dog = dog - 3.5;
        cat = cat - 1.6;
        paper = paper - 7639;
        System.out.println("dog - 3.5: " + dog);
        System.out.println("cat - 1.6: " + cat);
        System.out.println("paper - 7639: " + paper);
        //task 4
        var friend = 19;
        System.out.println("friend: " + friend);
        friend = friend + 2;
        System.out.println("friend + 2: " + friend);
        friend = friend / 7;
        System.out.println("friend / 7: " + friend);
        //task 5
        var frog = 3.5;
        System.out.println("frog: " + frog);
        frog = frog * 10;
        System.out.println("frog * 10: " + frog);
        frog = frog / 3.5;
        System.out.println("frog / 3.5: " + frog);
        frog = frog + 4;
        System.out.println("frog + 4: " + frog);
        //task 6
        var firstBoxerWeight = 78.2;
        var secondBoxerWeigt = 82.7;
        var totalBoxerWeight = firstBoxerWeight + secondBoxerWeigt;
        System.out.println("Общий вес боксёров: " + totalBoxerWeight);
        var diffBoxerWeight = secondBoxerWeigt - firstBoxerWeight;
        System.out.println("Разница в весе между боксёрами: " + diffBoxerWeight);
        //task 7
        var remainsWeights = secondBoxerWeigt % firstBoxerWeight;
        System.out.println("Остаток от деления между двумя весами: " + remainsWeights);
        //task 8.1
        var workHours = 640;
        var workHoursPerWorker = 8;
        var workers = workHours / workHoursPerWorker;
        System.out.println("Всего работников в компании — " + workers + " человек.");
        //task 8.2
        workers = workers + 94;
        workHours = workers * workHoursPerWorker;
        System.out.println("Если в компании работает " + workers + " человек, то всего " + workHours + " часов работы может быть поделено между сотрудниками");

    }
}