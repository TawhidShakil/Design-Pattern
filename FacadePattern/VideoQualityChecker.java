package FacadePattern;

public class VideoQualityChecker {
    // Quality: Low, Medium, High
    public VideoQualityType checkSpeed(int speed){
        //apply condition
        if(speed < 5){
            return VideoQualityType.LOW;
        }else if(speed >= 5 && speed <= 15){
            return VideoQualityType.MEDIUM;
        }else{
            return VideoQualityType.HIGH;
        }
    }
}
