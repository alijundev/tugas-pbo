package com.manajemenbuku;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;


public class Main {

    static Scanner input = new Scanner(System.in);

    public static void tambahBuku() {

        try (
            Connection conn = DatabaseConnection.getConnection()
        ) {

            System.out.print("Judul: ");
            String judul = input.nextLine();

            System.out.print("Penulis: ");
            String penulis = input.nextLine();

            System.out.print("Tahun Terbit: ");
            int tahun = input.nextInt();
            input.nextLine();

            String sql =
                "INSERT INTO buku(judul, penulis, tahun_terbit) VALUES (?, ?, ?)";

            PreparedStatement stmt =
                conn.prepareStatement(sql);

            stmt.setString(1, judul);
            stmt.setString(2, penulis);
            stmt.setInt(3, tahun);

            stmt.executeUpdate();

            System.out.println("Data berhasil ditambahkan.");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void lihatBuku() {

        try (
            Connection conn = DatabaseConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs =
                stmt.executeQuery("SELECT * FROM buku")
        ) {

            System.out.println("\n=== DAFTAR BUKU ===");

            while (rs.next()) {

                System.out.println(
                    rs.getInt("id")
                    + " | "
                    + rs.getString("judul")
                    + " | "
                    + rs.getString("penulis")
                    + " | "
                    + rs.getInt("tahun_terbit")
                );
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void updateBuku() {

        try (
            Connection conn = DatabaseConnection.getConnection()
        ) {

            System.out.print("ID Buku: ");
            int id = input.nextInt();
            input.nextLine();

            System.out.print("Judul Baru: ");
            String judul = input.nextLine();

            System.out.print("Penulis Baru: ");
            String penulis = input.nextLine();

            System.out.print("Tahun Baru: ");
            int tahun = input.nextInt();
            input.nextLine();

            String sql =
                "UPDATE buku SET judul=?, penulis=?, tahun_terbit=? WHERE id=?";

            PreparedStatement stmt =
                conn.prepareStatement(sql);

            stmt.setString(1, judul);
            stmt.setString(2, penulis);
            stmt.setInt(3, tahun);
            stmt.setInt(4, id);

            int hasil = stmt.executeUpdate();

            if (hasil > 0) {
                System.out.println("Data berhasil diupdate.");
            } else {
                System.out.println("ID tidak ditemukan.");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void hapusBuku() {

        try (
            Connection conn = DatabaseConnection.getConnection()
        ) {

            System.out.print("ID Buku: ");
            int id = input.nextInt();
            input.nextLine();

            String sql =
                "DELETE FROM buku WHERE id=?";

            PreparedStatement stmt =
                conn.prepareStatement(sql);

            stmt.setInt(1, id);

            int hasil = stmt.executeUpdate();

            if (hasil > 0) {
                System.out.println("Data berhasil dihapus.");
            } else {
                System.out.println("ID tidak ditemukan.");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void main(String[] args) {
        int pilihan;
        do {
            System.out.println("\n===== CRUD BUKU =====");
            System.out.println("1. Tambah Buku");
            System.out.println("2. Lihat Buku");
            System.out.println("3. Update Buku");
            System.out.println("4. Hapus Buku");
            System.out.println("5. Buat report");
            System.out.println("6. Keluar");
            System.out.print("Pilih: ");
            pilihan = input.nextInt();
            input.nextLine();
            switch (pilihan) {
                case 1:
                    tambahBuku();
                    break;
                case 2:
                    lihatBuku();
                    break;
                case 3:
                    updateBuku();
                    break;
                case 4:
                    hapusBuku();
                    break;
                case 5:
                    ReportBuku.generateReport();
                    break;
                case 6:
                    System.out.println("Program selesai.");
                    hapusBuku();
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 5);
        input.close();
    }
}
