public class Main {
    public static void main(String[] args){
        Point point = new Point(10,10);

        Figure figure = new Figure("Square", point);
        System.out.println("До изменений: " + figure);

        //попытка поменять точку
        point.setX(25);
        point.setY(80);
        System.out.println("исходная точка " + point);
        System.out.println("Figure после изменения точки: " + figure);

        //попытка изменить через геттер
        Point p = figure.getPosition();
        p.setX(222);
        System.out.println("После изменения копии из геттера: " + figure);

        //System.out.println(p);
        //System.out.println(figure);
    }
}
