public class Jagung extends Tanaman implements AktivitasPertanian {

    public Jagung(String namaTanaman, int masaPanen) {
        super(namaTanaman, masaPanen);
    }

    public void tanam() {
        System.out.println("Jagung ditanam di lahan kering.");
    }

    public void siram() {
        System.out.println("Jagung disiram setiap pagi.");
    }

    public void panen() {
        System.out.println("Jagung dipanen setelah tongkol matang.");
    }

    public void jenisTanaman() {
        System.out.println("Jenis Tanaman : Tanaman Palawija");
    }
}