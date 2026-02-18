package CPUFolder;

public abstract class CPU {
    public int cores;
    public int threadMultiplier;
    public int freq;
    public String series;
    public String model;
    public float score = 0;

    public CPU(int cores, int threadMultiplier, int freq, String series, String model){
        this.cores = cores;
        this.threadMultiplier = threadMultiplier;
        this.freq = freq;
        this.series = series;
        this.model = model;
    }

    public abstract float Farm();
}
