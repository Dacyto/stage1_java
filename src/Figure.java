public final class Figure {
    private final String name;
    private final Point position;

    public Figure(String name, Point position) {
        this.name = name;

        //создаём новый объект - копию
        this.position = new Point(position.getX(), position.getY());
    }

    public String getName() {return  name; }

    public Point getPosition() {
        // возвращаем копию
        return new Point(position.getX(), position.getY());
    }

    @Override
    public String toString(){
        return "ImmutableFigure {name = " + name + ", position = " + position + "}";
    }
}
