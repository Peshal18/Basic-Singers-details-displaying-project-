public class SingersDriver {
    public static void main(String[] args) {

        System.out.println("               Singers");
        System.out.println("*************************************");

        // calling defualt constructor
        Singers singer1 = new Singers();
        System.out.println(singer1);

        // calling setAll to set all field value at once and display using displaySinger() method.
        Singers singer2 = new Singers();
        singer2.setAll(1, "Peshal Sitoula", "Kathmandu, Nepal","2005-10-19", 10);
        System.out.println(singer2);
        System.out.println();

        // using set to assign values individually to all fields
        singer1.setSingerID(2);
        singer1.setSingerName("Nabin K bhattarai");
        singer1.setSingerAddress("Kathmandu, Nepal");
        singer1.setSingerDateOfBirth("1980-01-19");
        singer1.setNoOfAlbumsPublished(60);

        // displaying values using get individually.
          System.out.println("Singer ID: " + singer1.getSingerID());
          System.out.println("Singer Name: " + singer1.getSingerName());
          System.out.println("Singer Address: " + singer1.getSingerAddress());
          System.out.println("Singer Date of Birth: " + singer1.getSingerDateOfBirth());
          System.out.println("No of Albums Published: " + singer1.getNoOfAlbumsPublished());
    }
}