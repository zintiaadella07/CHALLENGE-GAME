import java.util.Scanner;

public class ArenaPertarungann {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Musuhh[] gelombangMonster = new Musuhh[4];
        gelombangMonster[0] = new Slimee();
        gelombangMonster[1] = new Nagaa();
        gelombangMonster[2] = new Slimee();
        gelombangMonster[3] = new Zombiee();

        System.out.println("===================");
        System.out.println(" ARENA RPG: GELOMBANG MONSTER ");
        System.out.println("===================\n");
        System.out.println(" AWAS! Sekelompok monster menghadang Anda!");

        boolean isBermainn = true;

        while (isBermainn) {
            System.out.println("\n--- STATUS MONSTER ---");
            for (int i = 0; i < gelombangMonster.length; i++) {
                System.out.println((i + 1) + ". "
                + gelombangMonster[i].namaMusuhh + " (HP: "
                + gelombangMonster[i].healthPointt + ")");
            }
            System.out.println("5. Kabur dari pertarungan");
            System.out.print("\npilih target monster yang ingin diserang (1/2/3/4) atau 5 untuk kabur: ");
            int pilihanTargett = input.nextInt();

            if (pilihanTargett == 5) {
                System.out.println("Anda lari terbirit-birit dari arena...");
                isBermainn = false;
                continue;
            }  
            if (pilihanTargett < 1 || pilihanTargett > 4) {
                System.out.println("Pilihan tidak valid! Anda membuang giliran.");
                continue;
            }
                System.out.print("Masukkan power serangan: ");
                int power = input.nextInt();

                System.out.print("\n>>> HASIL SERANGAN ANDA <<<");
                int indeksMonster = pilihanTargett - 1;
                gelombangMonster[indeksMonster].terima_Damage(power);
                if (gelombangMonster[indeksMonster].healthPointt <= 0) {
                    System.out.println(gelombangMonster[indeksMonster].namaMusuhh + " berhasil dikalahkan!");
                    if (gelombangMonster[indeksMonster] instanceof BisaLoot) {
                        BisaLoot monsterLoot = (BisaLoot) gelombangMonster[indeksMonster];
                        monsterLoot.jatuhkanItem();
                    }
                }
            
                System.out.println("\n<<< GILIRAN MONSTER MEMBALAS >>>");
                for (int i = 0; i < gelombangMonster.length; i++) {
                    if (gelombangMonster[i].healthPointt > 0) {
                        Musuhh monsterAktif = gelombangMonster[i];
                        monsterAktif.suaraKhas();

                        if (monsterAktif instanceof BisaTerbang) {
                            System.out.println("[PERINGATAN! SERANGAN UDARA TERDETEKSI]");
                            BisaTerbang monsterTerbang = (BisaTerbang) monsterAktif;
                            monsterTerbang.lepasLandas();
                            monsterTerbang.seranganUdara();
                    }
                    } else {
                        System.out.println(gelombangMonster[i].namaMusuhh + "sudah mati dan tidak bisa menyerang.");
                    }
                }
                System.out.println("---------------------");
            }
        
        boolean semuaMati = true;
        for (int i = 0; i < gelombangMonster.length; i++) {
            if (gelombangMonster[i].healthPointt > 0) {
                semuaMati = false;
                break;
            }
        }
        if (semuaMati) {
            System.out.println("\nSELAMAT! Anda telah menyapu bersih gelombang monster ini!");
            isBermainn = false;
        }
            input.close();
            System.out.println("Permainan Berakhir.");
            }
        }
        1