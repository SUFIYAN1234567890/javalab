class defaultPrimitiveType {

    byte b;
    short s;
    int i;
    long l;
    float f;
    double d;
    char c;
    boolean flag;

    public static void main(String[] args) {
        defaultPrimitiveType obj = new defaultPrimitiveType();

        System.out.println("byte default value: " + obj.b);
        System.out.println("short default value: " + obj.s);
        System.out.println("int default value: " + obj.i);
        System.out.println("long default value: " + obj.l);
        System.out.println("float default value: " + obj.f);
        System.out.println("double default value: " + obj.d);
        System.out.println("char default value: " + obj.c);
        System.out.println("boolean default value: " + obj.flag);
    }
}
