package task1;

public class Pizza {
    private final String size;
    private final boolean cheese;
    private final boolean pepperoni;
    private final boolean bacon;
    private final boolean mushrooms;
    private final boolean extraSauce;

    private Pizza(Builder builder) {
        this.size = builder.size;
        this.cheese = builder.cheese;
        this.pepperoni = builder.pepperoni;
        this.bacon = builder.bacon;
        this.mushrooms = builder.mushrooms;
        this.extraSauce = builder.extraSauce;
    }

    public String getSize() { return size; }
    public boolean hasCheese() { return cheese; }
    public boolean hasPepperoni() { return pepperoni; }
    public boolean hasBacon() { return bacon; }
    public boolean hasMushrooms() { return mushrooms; }
    public boolean hasExtraSauce() { return extraSauce; }

    @Override
    public String toString() {
        return "task1.Pizza {" +
                "size='" + size + '\'' +
                ", cheese=" + cheese +
                ", pepperoni=" + pepperoni +
                ", bacon=" + bacon +
                ", mushrooms=" + mushrooms +
                ", extraSauce=" + extraSauce +
                '}';
    }

    public static class Builder {
        private final String size;
        private boolean cheese;
        private boolean pepperoni;
        private boolean bacon;
        private boolean mushrooms;
        private boolean extraSauce;

        public Builder(String size) {
            if (size == null || size.isBlank()) {
                throw new IllegalArgumentException("Size must not be empty.");
            }
            this.size = size;
        }

        public Builder cheese(boolean value) {
            this.cheese = value;
            return this;
        }

        public Builder pepperoni(boolean value) {
            this.pepperoni = value;
            return this;
        }

        public Builder bacon(boolean value) {
            this.bacon = value;
            return this;
        }

        public Builder mushrooms(boolean value) {
            this.mushrooms = value;
            return this;
        }

        public Builder extraSauce(boolean value) {
            this.extraSauce = value;
            return this;
        }

        public Pizza build() {
            return new Pizza(this);
        }
    }
}
