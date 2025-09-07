interface AnonyInter{
    void impleIt();
}

class NormalClass{
    // Anonymous Interface implementation
    AnonyInter ai = new AnonyInter() {
        public void impleIt(){
            System.out.println("Interface to Anonymous Inner Class!");
        }
    };
    // Anonymous Inner Class
    NormalClass anony = new NormalClass(){
        void anonymeth(){
            System.out.println("Class to Anonymous Inner Class!");
        }
    };
    void meth() {
        ai.impleIt();
        anony.anonymeth();
    }
}

class AnonyTest{
    public static void main(String[] args) {
        NormalClass nc = new NormalClass();
        nc.meth();
    }
}