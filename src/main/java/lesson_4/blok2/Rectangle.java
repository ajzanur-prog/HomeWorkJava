package lesson_4.blok2;

    public class Rectangle implements Shape {

        private final double width;
        private final double height;
        private final String fillColor;
        private final String borderColor;

        public Rectangle(double width, double height, String fillColor, String borderColor) {
            if (width <= 0 || height <= 0)
                throw new IllegalArgumentException("Стороны должны быть > 0");
            this.width = width;
            this.height = height;
            this.fillColor = fillColor;
            this.borderColor = borderColor;
        }

        @Override
        public String getFillColor()   { return fillColor; }

        @Override
        public String getBorderColor() { return borderColor; }

        @Override
        public double getArea()        { return width * height; }

        @Override
        public double getPerimeter()   { return 2 * (width + height); }
    }

