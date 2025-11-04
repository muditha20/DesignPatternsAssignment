public class BuilderPatternDemo { // build computers here
    public static void main(String[] args) {
        Computer studentPC = new Computer.Builder()
                .setCPU("Intel i7")
                .setRAM(32)
                .setRAM(64)
                .setStorage(2048)
                .setGraphicsCard("RTX 3070")
                .build();

        Computer officePC = new Computer.Builder()
                .setCPU("Intel i5")
                .setRAM(16)
                .setRAM(32)
                .setStorage(1024)
                .setGraphicsCard("RTX 1080")
                .build();

        System.out.println("Student PC");
        studentPC.showSpecs();

        System.out.println("Office Pc");
        officePC.showSpecs();

    }
}

class Computer{
    private String CPU;
    private int RAM;
    private int storage;
    private String graphicsCard;

    private Computer(Builder builder){ // private constructor
        this.CPU = builder.CPU;
        this.RAM = builder.RAM;
        this.storage = builder.storage;
        this.graphicsCard = builder.graphicsCard;
    }

    public static class Builder { // static nested Builder class
        private String CPU;
        private int RAM;
        private int storage;
        private String graphicsCard;

        public Builder setCPU(String CPU){
            this.CPU = CPU;
            return this;
        }

        public Builder setRAM(int RAM){
            this.RAM = RAM;
            return this;
        }

        public Builder setStorage(int storage){
            this.storage = storage;
            return this;
        }

        public Builder setGraphicsCard(String graphicsCard){
            this.graphicsCard = graphicsCard;
            return this;
        }

        public Computer build(){
            return new Computer(this);
        }
    }

    public void showSpecs(){   // method to display details
        System.out.println("--- Pc Specs ---");
        System.out.println("CPU " + CPU);
        System.out.println("RAM " + RAM);
        System.out.println("Storage " + storage);
        System.out.println("Graphic Card " + graphicsCard);
        System.out.println("-----------------");

    }
}