 class Garbage_Collection {

    public static void main(String[] args) {
        Garbage_Collection c1 = new Garbage_Collection();
        Garbage_Collection c2 =  new Garbage_Collection();
        c1 = null;
        c2 = null;
        System.gc();
    }
    public void Collage() {
        System.out.println("Garbage collector ");
        
    }
}
