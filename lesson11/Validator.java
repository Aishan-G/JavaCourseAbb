package lesson11;

class Validator<T> {
    private final String name;
    private final Rule<T> rule;

    public Validator(String name, Rule<T> rule) {
        this.name = name;
        this.rule = rule;
    }

    public boolean check(T data) {
        return rule.suitable(data);
    }

    public String getName() {
        return name;
    }
}
