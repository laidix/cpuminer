import CPUFolder.*;

Intel[] intels = {new Intel(16, 2, 3200000, "Example CPU", "12345HX")};
AMD[] amds = {};
Dec[] decs = {};
Apple[] apples = {};
boolean adding = false;
boolean done = false;

void main() {
    UpdateLoop();
}

void UpdateLoop(){
    new Thread(() -> {
        Scanner scanner = new Scanner(System.in);
        String input;
        while(true){
            input = scanner.next();
            if (Objects.equals(input, "Add") || Objects.equals(input, "add")) {
                System.out.println("Adding is equal true");
                adding = true;
                try {
                    AddCPUTUI();
                } catch (IOException | InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }).start();
    while(!adding){
        try {
            UpdateCPUTUI(intels, amds, decs, apples);
        } catch (InterruptedException | IOException e) {
            throw new RuntimeException(e);
        }
    }
}

void ClearTerminal() throws IOException, InterruptedException {
    if(GetOSName().startsWith("Windows")){
        new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
    }
    else{
        System.out.print("\033\143");
    }
}

String GetOSName(){
    return(System.getProperty("os.name"));
}

void UpdateCPUTUI(Intel[] intelCpus, AMD[] amdCpus, Dec[] decCpus, Apple[] appleCpus) throws InterruptedException, IOException {
    //Intel Cpus List
    System.out.println("#############################################\n#                Intel CPUs                 #\n#############################################\n");
    for (Intel cpu : intelCpus) {
        cpu.score = cpu.score + (cpu.Farm() * 2.5f);
        System.out.println("CPU: Intel Core " + cpu.series + " " + cpu.model + ", " + cpu.cores + " Cores and " + cpu.cores * cpu.threadMultiplier + " Threads, Frequency: " + cpu.freq + "Mhz, Score: " + cpu.score + "\n");
    }
    //AMD Cpus List
    System.out.println("#############################################\n#                  AMD CPUs                 #\n#############################################\n");
    for (AMD cpu : amdCpus) {
        cpu.score = cpu.score + (cpu.Farm() * 2.5f);
        System.out.println("CPU: AMD " + cpu.series + " " + cpu.model + ", " + cpu.cores + " Cores and " + cpu.cores * cpu.threadMultiplier + " Threads, Frequency: " + cpu.freq + "Mhz, Score: " + cpu.score + "\n");
    }
    //Dec Cpus List
    System.out.println("#############################################\n#                  Dec CPUs                 #\n#############################################\n");
    for (Dec cpu : decCpus) {
        cpu.score = cpu.score + (cpu.Farm() * 2.5f);
        System.out.println("CPU: Dec " + cpu.series + " " + cpu.model + ", " + cpu.cores + " Cores and " + cpu.cores * cpu.threadMultiplier + " Threads, Frequency: " + cpu.freq + "Mhz, Score: " + cpu.score + "\n");
    }
    //Apple Cpus List
    System.out.println("#############################################\n#                 Apple CPUs                #\n#############################################\n");
    for (Apple cpu : appleCpus) {
        cpu.score = cpu.score + (cpu.Farm() * 2.5f);
        System.out.println("CPU: Apple " + cpu.series + " " + cpu.model + ", " + cpu.cores + " Cores and " + cpu.cores * cpu.threadMultiplier + " Threads, Frequency: " + cpu.freq + "Mhz, Score: " + cpu.score + "\n");
    }

    //Command Line Text
    System.out.println("To add a new CPU, please type [Add], confirm with enter and wait max. 2.5 seconds to get into add menu.\n");
    System.out.print("Command line >>> ");

    Thread.sleep(2500);
    ClearTerminal();
}

void AddCPUTUI() throws IOException, InterruptedException {
    Thread.sleep(2500);
    ClearTerminal();
    Scanner scanner = new Scanner(System.in);
    String company = AskString("Which CPU company do you want:\n1.Intel\n2.AMD\n3.Dec\n4.Apple\nCompany (String)>>> ", scanner);
    int cores = AskInt("How much cores do you want in your CPU: \nCores (Integer)>>> ", scanner);
    int threadsMultiplier = AskInt("What multiplier do you want to use for threads:\nThread multiplier (Integer)>>> ", scanner);
    int freq = AskInt("Which frequency will your CPU be:\nCalculate frequencies: 1 Ghz = 1000000Mhz; For example: 2.2Ghz = 2200000\nFrequency in Mhz (Integer)>>> ", scanner);
    String series = AskString("Which series will your CPU be (i5, i3, Ryzen 7, etc.)\nSeries (String)>>> ", scanner);
    String model = AskString("Which model will your CPU be (10210u, 6800H, etc.)\nModel (String)>>> ", scanner);

    switch(company){
        case "Intel":
        case "intel":
            intels = AddIntel(intels, new Intel(cores, threadsMultiplier, freq, series, model));
            break;
        case "AMD":
        case "amd":
            amds = AddAMD(amds, new AMD(cores, threadsMultiplier, freq, series, model));
            break;
        case "Dec":
        case "dec":
            decs = AddDec(decs, new Dec(cores, threadsMultiplier, freq, series, model));
            break;
        case "Apple":
        case "apple":
            apples = AddApple(apples, new Apple(cores, threadsMultiplier, freq, series, model));
            break;
    }

    System.out.print("Processor successfully added! Type [Add] to another CPU or type [Quit] to quit to the main menu.\nCommand line >>> ");
    String input = scanner.next();

    if(Objects.equals(input, "Add") || Objects.equals(input, "add")){
        AddCPUTUI();
    }
    else if(Objects.equals(input, "Quit") || Objects.equals(input, "quit")){
        adding = false;
        UpdateLoop();
    }
}

String AskString(String q, Scanner scanner) throws IOException, InterruptedException {
    System.out.print(q);
    String input = scanner.next();
    ClearTerminal();
    return(input);
}

float AskFloat(String q, Scanner scanner) throws IOException, InterruptedException {
    System.out.print(q);
    float input = scanner.nextFloat();
    ClearTerminal();
    return(input);
}

int AskInt(String q, Scanner scanner) throws IOException, InterruptedException {
    System.out.print(q);
    int input = scanner.nextInt();
    ClearTerminal();
    return(input);
}

public static Intel[] AddIntel(Intel[] intelArray, Intel intelToAdd) {
    Intel[] newArray = new Intel[intelArray.length + 1];
    for(int i = 0; i < intelArray.length; i++)
        newArray[i] = intelArray[i];
    newArray[intelArray.length] = intelToAdd;
    return newArray;
}

public static AMD[] AddAMD(AMD[] amdArray, AMD amdToAdd) {
    AMD[] newArray = new AMD[amdArray.length + 1];
    for(int i = 0; i < amdArray.length; i++)
        newArray[i] = amdArray[i];
    newArray[amdArray.length] = amdToAdd;
    return newArray;
}
public static Dec[] AddDec(Dec[] decArray, Dec decToAdd) {
    Dec[] newArray = new Dec[decArray.length + 1];
    for(int i = 0; i < decArray.length; i++)
        newArray[i] = decArray[i];
    newArray[decArray.length] = decToAdd;
    return newArray;
}
public static Apple[] AddApple(Apple[] appleArray, Apple appleToAdd) {
    Apple[] newArray = new Apple[appleArray.length + 1];
    for(int i = 0; i < appleArray.length; i++)
        newArray[i] = appleArray[i];
    newArray[appleArray.length] = appleToAdd;
    return newArray;
}
