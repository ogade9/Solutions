public class Lasagna {
    // TODO: define the 'expectedMinutesInOven()' method
    public int expectedMinutesInOven(){
        return 40;
    }
    

    // TODO: define the 'remainingMinutesInOven()' method
    public int remainingMinutesInOven(int minutes){
        int remaining= expectedMinutesInOven()-minutes;
        return remaining;        
    }

    // TODO: define the 'preparationTimeInMinutes()' method
    public int preparationTimeInMinutes(int layers){
        int timeOfOneLayer= 2;
        int prepTime= layers*timeOfOneLayer;
        return prepTime;
        
    }

    // TODO: define the 'totalTimeInMinutes()' method
    public int totalTimeInMinutes(int layers,int numberOfMinutes){
        int totalTime=  preparationTimeInMinutes(layers)+ numberOfMinutes;
        return totalTime;
    }
}
