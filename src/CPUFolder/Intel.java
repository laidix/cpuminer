package CPUFolder;

public class Intel extends CPU {

    public Intel(int cores, int threadMultiplier, int freq, String series, String model) {
        super(cores, threadMultiplier, freq, series, model);
    }

    public float Farm() {
        return(((float)(cores * threadMultiplier) * ((float) freq / 10000)) / 10000);
    }
}
