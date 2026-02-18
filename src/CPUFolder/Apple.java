package CPUFolder;

public class Apple extends CPU {
    public Apple(int cores, int threadMultiplier, int freq, String series, String model) {
        super(cores, threadMultiplier, freq, series, model);
    }

    public float Farm() {
        return(((float)(cores * threadMultiplier) * ((float) freq / 10000)) / 10000);
    }
}
