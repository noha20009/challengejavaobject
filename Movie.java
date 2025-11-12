public class Movie {
    String titre;
    int note;

    public Movie(String titre,int note){
        this.titre=titre;
        this.note=note;
    }
    public void displayRating() {
        if (note > 8) {
            System.out.println("Excellent");
        } else if (note > 5 && note < 8) {
            System.out.println("Good");
        } else {
            System.out.println("Poor");
        }
    }
    public static void main(String[] args) {
        Movie m1 = new Movie("Inception", 3);
        m1.displayRating();

        Movie m2 = new Movie("Avatar", 7);
        m2.displayRating();

        Movie m3 = new Movie("Cats", 8);
        m3.displayRating();
    }
}



