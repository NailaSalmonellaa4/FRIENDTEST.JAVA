public class Friendtest {
    public static void main(String[] args) {
        String n, s;
        int i;
        char c;

        n = "Dwi Nuraini Juwita";      
        s = "SMK Telkom Malang";
        i = 15;
        c = 'P';
        friend juju = new friend(n, s, i, c);

        n = "Eka Salsabila Putri";
        s = "SMK Telkom Malang";
        i = 15;
        c = 'P';
        friend eka = new friend(n, s, i, c);

        n = "Putri Nayshila Intan Maharani";
        s = "SMK Telkom Malang";
        i = 15;
        c = 'P';
        friend chila = new friend(n, s, i, c);

        n = "Faiza Naila";
        s = "SMK Telkom Malang";
        i = 15;
        c = 'P';
        friend nini = new friend(n, s, i, c);

        n = "Anggun Ayuning Tyas";
        s = "SMK Telkom Malang";
        i = 15;
        c = 'P';
        friend anggun = new friend(n, s, i, c);

        juju.cetak();
        eka.cetak();
        chila.cetak();
        nini.cetak();
        anggun.cetak();
    }
}
