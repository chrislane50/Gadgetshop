public class MP3 extends Gadget {
    private int memory;

    public MP3(String model, double price, int weight, String size, int memory) {
        super(model, price, weight, size);
        this.memory = memory;
    }

    public int getMemory() { return memory; }

    public void downloadMusic(int size) {
        if (size <= memory) {
            memory -= size;
        } else {
            System.out.println("Not enough memory to download that music");
        }
    }

    public void deleteMusic(int size) {
        memory += size;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Available Memory: " + memory + "MB");
    }
}
