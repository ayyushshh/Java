package ClassesAndObjects;

public class Interfaces {
    public static void main(String[] args) {
        Queen q = new Queen();
        q.moves();
    }
}

interface chess{
    void moves();
}

class Queen implements chess{
    public void moves(){
        System.out.println("up, down, left, right, diagonal(on all directions)");
    }
}
class Rook implements chess {
    public void moves() {
        System.out.println("up, down, left, right");
    }
}
class King implements chess {
    public void moves() {
        System.out.println("up, down, left, right, diagonal(by one step only)");
    }
}