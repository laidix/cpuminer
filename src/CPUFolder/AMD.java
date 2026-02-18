package CPUFolder;

public class AMD extends CPU {
    public AMD(int cores, int threadMultiplier, int freq, String series, String model) {
        super(cores, threadMultiplier, freq, series, model);
    }

    public float Farm() {
        return(((float)(cores * threadMultiplier) * ((float) freq / 10000)) / 10000);
    }
}
