package trywithresource;

public class Client {

    public static void main(String[] args) {

        try(Resource1 resource1 = new Resource1(); Resource2 resource2 = new Resource2()){
            resource1.doTask();
            resource2.doTask();
        } catch (Exception e) {
            System.out.println("inside catch");
        } finally {
            System.out.println("finally");
        }
        System.out.println("-----------------------------------------------------------");
        try(Resource1 resource1 = new Resource1(); Resource2 resource2 = new Resource2()){
            System.out.println(10/0);
            resource1.doTask();
            resource2.doTask();
        } catch (Exception e) {
            System.out.println("inside catch");
        } finally {
            System.out.println("finally");
        }

    }
}
