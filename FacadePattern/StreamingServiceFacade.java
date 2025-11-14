package FacadePattern;

public class StreamingServiceFacade {
    private SubscriptionChecker subscriptionChecker;
    private VideoQualityChecker videoQualityChecker;

    public StreamingServiceFacade(){
        this.subscriptionChecker = new SubscriptionChecker();
        this.videoQualityChecker = new VideoQualityChecker();
    }

    public VideoQualityType checkVideoQualityType(int payAmount, int netSpeed){
        SubscriptionType subscriptionType = subscriptionChecker.checkPayment(payAmount);
        VideoQualityType videoQualityType = videoQualityChecker.checkSpeed(netSpeed);

        // apply actual logic here
        if(subscriptionType == SubscriptionType.NORMAL){
            return VideoQualityType.LOW;
        }else if(subscriptionType == SubscriptionType.PREMIUM){
            return VideoQualityType.MEDIUM;
        }else{
            return VideoQualityType.HIGH;
        }
    }
}
