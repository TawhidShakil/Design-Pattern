package FacadePattern;
public class Client {
    public static void main(String[] args) {
        StreamingServiceFacade facade = new StreamingServiceFacade();
        System.out.println(facade.checkVideoQualityType(0, 4));
        System.out.println(facade.checkVideoQualityType(600, 7));
        System.out.println(facade.checkVideoQualityType(1200, 15));

    }
}
