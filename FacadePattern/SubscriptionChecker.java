package FacadePattern;

public class SubscriptionChecker {
    public SubscriptionType checkPayment(int amount){
        // apply conditon
        if(amount == 0){
            return SubscriptionType.NORMAL;
        }else if(amount <1000){
            return SubscriptionType.PREMIUM;
        }else{
            return SubscriptionType.PLATINAM;
        }
    }
}
