package Strings;

//displacement formula is under-root of (x2 - x1)^2 + (y2 - y1)^2
public class shortestPath {
    public static void main(String[] args) {
        String str = "NWSEWESNNNNW";
        int x = 0; int y = 0;
        for (int i=0; i<str.length(); i++){
            char dir = str.charAt(i);
            //south
            if(dir == 'S'){
                y--;
            }else if(dir == 'N'){
                y++;
            }else if(dir == 'W'){
                x--;
            }else{
                x++;
            }
        }
        float x2 = x*x;
        float y2 = y*y;
        System.out.println(Math.sqrt((x2 + y2)));
    }
}
