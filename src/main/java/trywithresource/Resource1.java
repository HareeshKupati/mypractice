package trywithresource;

public class Resource1 implements AutoCloseable {
    @Override
    public void close() throws Exception {
        System.out.println("inside close of Resource1");
    }

    public void doTask() {
        System.out.println("Inside do task Resource1");
    }
}
