package designpattern.Proxy;

public class Proxy {
    public static void main(String[] args) {
        System.out.println("Hello from Proxy!");

        // Creating the proxies is cheap: nothing is loaded yet
        Image photo = new ImageProxy("photo.png");
        Image poster = new ImageProxy("poster.png");
        System.out.println("Proxies created, no image loaded yet");

        photo.display(); // first time: loads, then displays
        photo.display(); // second time: only displays
        System.out.println(poster.getFilename() + " was never displayed, so it was never loaded");
    }
}

// Subject interface: the client uses only this
interface Image {
    void display();

    String getFilename();
}

// Real subject: slow to create, because it loads the file
class RealImage implements Image {
    private final String filename;

    public RealImage(String filename) {
        this.filename = filename;
        loadFromDisk();
    }

    private void loadFromDisk() {
        System.out.println("Loading " + filename + " from disk");
    }

    @Override
    public void display() {
        System.out.println("Displaying " + filename);
    }

    @Override
    public String getFilename() {
        return filename;
    }
}

// Proxy: same interface, creates the real image only when it is needed
class ImageProxy implements Image {
    private final String filename;
    private RealImage realImage;

    public ImageProxy(String filename) {
        this.filename = filename;
    }

    @Override
    public void display() {
        if (realImage == null) {
            realImage = new RealImage(filename);
        }
        realImage.display();
    }

    @Override
    public String getFilename() {
        return filename;
    }
}
