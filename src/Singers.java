public class Singers
{
        private int singerID;
        private String singerName;
        private String singerAddress;
        private String singerDateOfBirth;
        private int noOfAlbumsPublished;

        public Singers() {
            this.singerID = 0;
            this.singerName = "";
            this.singerAddress = "";
            this.singerDateOfBirth = "";
            this.noOfAlbumsPublished = 0;
        }

        public Singers(int Id, String Name, String Address, String DateOfBirth, int AlbumsPublished) {
            this.singerID = Id;
            this.singerName = Name;
            this.singerAddress = Address;
            this.singerDateOfBirth = DateOfBirth;
            this.noOfAlbumsPublished = AlbumsPublished;

        }

        public void setSingerID(int id) {
            this.singerID = id;
        }

        public void setSingerName(String name) {
            this.singerName = name;
        }

        public void setSingerAddress(String address) {
            this.singerAddress = address;
        }

        public void setSingerDateOfBirth(String dateOfBirth) {
            this.singerDateOfBirth = dateOfBirth;
        }

        public void setNoOfAlbumsPublished(int albumsPublished) {
            this.noOfAlbumsPublished = albumsPublished;
        }

        public int getSingerID() {
            return singerID;
        }

        public String getSingerName() {
            return singerName;
        }

        public String getSingerAddress() {
            return singerAddress;
        }

        public String getSingerDateOfBirth() {
            return singerDateOfBirth;
        }

        public int getNoOfAlbumsPublished() {
            return noOfAlbumsPublished;
        }

        public void setAll(int singerID, String singerName, String singerAddress, String singerDateOfBirth, int albumsPublished) {
            this.singerID = singerID;
            this.singerName = singerName;
            this.singerAddress = singerAddress;
            this.singerDateOfBirth = singerDateOfBirth;
            this.noOfAlbumsPublished = albumsPublished;
        }

    public String toString() {
        return "\nSinger ID: " + singerID +
                "\nSinger Name: " + singerName +
                "\nSinger Address: " + singerAddress +
                "\nSinger Date of Birth: " + singerDateOfBirth +
                "\nNo of Albums Published: " + noOfAlbumsPublished +
                "\n**************************************";
    }
}
