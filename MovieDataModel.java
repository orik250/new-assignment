import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class MovieDataModel {
    private String title;
    private String cast;
    private String director;
    private String overview;
    private int runtime;
    private double userRating;
    public MovieDataModel(String title, String cast, String director, String overview, int runtime, double userRating){
        this.title = title;
        this.cast = cast;
        this.director = director;
        this.overview = overview;
        this.runtime = runtime;
        this.userRating = userRating;
    }
    public String getTitle(){
        return title;
    }
    public String getCast(){
        return cast;
    }
    public String getDirector(){
        return director;
    }
    public String getOverview(){
        return overview;
    }
    public int getRuntime(){
        return runtime;
    }
    public double getUserRating(){
        return userRating;
    }

    @Override
    public String toString() {
        return "TITLE: "+getTitle()+"\nCAST: "+getCast()+"\nDIRECTOR: "+getDirector()+"\nOVERVIEW: "+getOverview()+"\nRUNTIME: "+getRuntime()+"\nUSER RATING: "+getUserRating();
    }
    public static void main(String[] args){
        ArrayList<MovieDataModel> movies = new ArrayList<>();
        try(Scanner scanner = new Scanner(new File("/src/movies_data - movies_data.csv"))){
            while(scanner.hasNextLine()){
                String line = scanner.nextLine();
                String[] moviedata = line.split(",");
                new MovieDataModel(moviedata[0], moviedata[1], moviedata[2], moviedata[3], Integer.parseInt(moviedata[4]), )

            }
        }
    }
}
