public class Cinema{
    private String name;
    private String location;

    public Cinema(String name,String location){
        this.name=name;
        this.location=location;
    }
    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name=name;
    }

    public String getLocation(){
        return location;
    }

    public void setLocation(String location){
        this.location=location;
    }

    public void displayDetails(){
        System.out.println("Cinema Name: "+name);
        System.out.println("Location: "+location);
    }

    public void showMovieDetails(Movie movie){
        System.out.println("Showing movie at " + name + " located at " + location);
        movie.displayDetails();
    }
}
