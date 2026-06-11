public final class Figure {
    private final String name;
    private final Point position;

    public Figure(String name, Point position) {
        this.name = name;

        this.position = position.clone();
    }

    public String getName() {
        return name;
    }

    public Point getPosition() {
        // возвращаем копию
        return position.clone();
    }

    @Override
    public String toString(){
        return "ImmutableFigure {name = " + name + ", position = " + position + "}";
    }
}
