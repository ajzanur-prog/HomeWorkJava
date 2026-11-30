package lesson_4.blok2;

    public class Triangle implements Shape {

        private final double a, b, c;
        private final String fillColor;
        private final String borderColor;

        public Triangle(double a, double b, double c,
                        String fillColor, String borderColor) {
            if (a <= 0 || b <= 0 || c <= 0)
                throw new IllegalArgumentException("Стороны должны быть > 0");
            if (a + b <= c || a + c <= b || b + c <= a)
                throw new IllegalArgumentException("Нарушено неравенство треугольника");
            this.a = a; this.b = b; this.c = c;
            this.fillColor = fillColor;
            this.borderColor = borderColor;
        }

        @Override
        public String getFillColor()   { return fillColor; }

        @Override
        public String getBorderColor() { return borderColor; }

        @Override
        public double getPerimeter()   { return a + b + c; }

        @Override
        public double getArea() {
            double p = getPerimeter() / 2.0;
            return Math.sqrt(p * (p - a) * (p - b) * (p - c));
        }
    }

