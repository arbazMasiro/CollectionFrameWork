package ahusain.collection.edigest.generics.enums;


enum Operation {
    ADD, SUBTRACT, DIVIDE, MULTIPLY;

    public <T extends Number> double apply(T a, T b) {
        switch (this) {
            case ADD -> {
                return a.doubleValue() + b.doubleValue();
            }
            case SUBTRACT -> {
                return a.doubleValue() - b.doubleValue();
            }
            case DIVIDE -> {
                return a.doubleValue() / b.doubleValue();
            }
            case MULTIPLY -> {
                return a.doubleValue() * b.doubleValue();
            }
            default -> throw new AssertionError("Unknown Error ");
        }
    }
}

class Test {
    public static void main(String[] args) {
        double apply = Operation.ADD.apply(2, 3);
        double apply1 = Operation.SUBTRACT.apply(4, 3);
        double apply2 = Operation.MULTIPLY.apply(4, 3);
        double apply3 = Operation.DIVIDE.apply(4, 3);
        System.out.println(apply);
        System.out.println(apply1);
        System.out.println(apply2);
        System.out.println(apply3);
    }
}