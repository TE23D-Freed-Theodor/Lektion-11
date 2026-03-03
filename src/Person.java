public class Person {
    private String namn;
    private int födelseår;

    public Person(String namn, int födelseår) {
        this.namn = namn;
        this.födelseår = födelseår;
    }

    public String getNamn() {
        return namn;
    }

    public int getFödelseår() {
        return födelseår;
    }

    @Override
    public String toString() {
        return namn + " " + födelseår;
    }
}
