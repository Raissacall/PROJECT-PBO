public abstract class Tanaman {

    String namaTanaman;
    int masaPanen;

    public Tanaman(String namaTanaman, int masaPanen) {
        this.namaTanaman = namaTanaman;
        this.masaPanen = masaPanen;
    }

    public void infoTanaman() {
        System.out.println("Nama Tanaman : " + namaTanaman);
        System.out.println("Masa Panen   : " + masaPanen + " hari");
    }

    public abstract void jenisTanaman();
}