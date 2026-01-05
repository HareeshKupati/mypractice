package trywithresource;

public class Resource2 implements AutoCloseable {
    @Override
    public void close() throws Exception {
        System.out.println("inside close of Resource2");
    }

    public void doTask() {
        System.out.println("Inside do task Resource2");
    }
}
