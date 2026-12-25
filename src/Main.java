//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    IO.println("Задача 1");

    var dog = 8.0;
    IO.println("dog 8.0");
    var cat = 3.6;
    IO.println("cat 3.6");
    var paper = 763789;
    IO.println("paper 763789");

    IO.println("Задача 2");

    dog += 4;
    IO.println("dog -4="+dog);
    cat += 4;
    IO.println("cat -4="+cat);
    paper += 4;
    IO.println("paper -4="+paper);

    IO.println("Задача 3");

    dog -= 3.5;
    IO.println("dog -3.5="+dog);
    cat -= 1.6;
    IO.println("cat -1.6="+cat);
    paper -= 7639;
    IO.println("paper -7639="+paper);

    IO.println("Задача 4");

    var friend = 19;
    IO.println("friend"+friend);
    friend += 2;
    IO.println("friend +2="+friend);
    friend /= 7;
    IO.println("friend /7="+friend);

    IO.println("Задача 5");

    var frog = 3.5;
    IO.println("frog "+frog);
    frog *= 10;
    IO.println("frog *5="+frog);
    frog /= 3.5;
    IO.println("frog /3.5="+frog);
    frog += 4;
    IO.println("frog +4="+frog);

    IO.println("Задача 6");

    var boxer1 = 78.2;
    IO.println("boxer1 = "+boxer1);
    var boxer2 = 82.7;
    IO.println("boxer2 = "+boxer2);
    var weight = boxer1 + boxer2;
    IO.println("weight = "+weight);
    var difference = boxer1 - boxer2;
    IO.println("difference = "+difference);

    IO.println("Задача 7");
    var remainder = boxer2 - boxer1;
    IO.println("remainder = "+remainder);

    IO.println("Задача 8");
    var hours = 640;
    IO.println("hours = "+hours);
    var each = 8;
    IO.println("each = "+each);
    var employee = hours/each;
    IO.println("employee = "+employee);
    var newEmployee = 94;
    IO.println("newEmployee = "+newEmployee);
    var totalEmployee = newEmployee + employee;
    IO.println("totalEmployee = "+totalEmployee);
    var totalHours = totalEmployee * each;
    IO.println("totalHours = "+totalHours);
    IO.println("Если в компании работает 174 человек, то всего 1392 часа работы может быть поделено между сотрудниками");
}
