package week7.abstrak;

abstract class vehicle {
    abstract void move();
}

class car extends vehicle{
    void move(){
        System.out.println("mobilnya jalan wak");
    };
}

class boat extends vehicle{
    void move(){
        System.out.println("kapalnya jalan wak");
    };
}
