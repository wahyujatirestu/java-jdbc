package com.mandiri;

import com.mandiri.config.Config;
import com.mandiri.model.Product;
import com.mandiri.repository.ProductRepository;

import java.sql.*;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws SQLException {
        Config config = new Config();
        Connection connection = config.startConnection();
        ProductRepository productRepository = new ProductRepository(connection);

        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        while (running) {
            System.out.println("=== Menu Product===");
            System.out.println("1. Tampilkan semua produk");
            System.out.println("2. Cari produk berdasarkan ID");
            System.out.println("3. Tambah produk baru");
            System.out.println("4. Update produk");
            System.out.println("5. Hapus produk");
            System.out.println("0. Keluar dari program");
            System.out.print("Pilih Menu : ");
            int pilihan = scanner.nextInt();
            scanner.nextLine();

            switch (pilihan) {
                case 1 -> {
                    List<Product> products = productRepository.getAll();
                    for (Product p : products) {
                        System.out.println(p);
                    }
                }
                case 2 -> {
                    System.out.println("Masukkan ID produk : ");
                    Integer id = scanner.nextInt();
                    Product product = productRepository.getById(id);
                    System.out.println("Produk ditemukan : " + product);
                }
                case 3 -> {
                    System.out.println("Masukkan ID produk : ");
                    Integer id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Masukkan nama produk : ");
                    String name = scanner.nextLine();
                    System.out.println("Masukkan harga produk : ");
                    Integer price = scanner.nextInt();
                    System.out.println("Masukkan stok produk : ");
                    Integer stock = scanner.nextInt();
                    System.out.println("Masukkan store ID : ");
                    Integer store_id = scanner.nextInt();

                    Product product = new Product(id, price, stock, name);
                    product.setStore_id(store_id);
                    productRepository.createNewData(product);

                    System.out.println("Produk created successfully");
                }
                case 4 -> {
                    System.out.println("Masukkan ID produk : ");
                    Integer id = scanner.nextInt();
                    scanner.nextLine();

                    Product existing = productRepository.getById(id);
                    if (existing == null) {
                        System.out.println("Produk tidak ditemukan!");
                        continue;
                    }
                    System.out.println("Produk lama : " + existing);
                    System.out.println("Masukkan nama produk (kosongkan jika tidak diubah) : ");
                    String name = scanner.nextLine();
                    if (!name.isEmpty()) existing.setProductName(name);

                    System.out.println("Masukkan harga produk terbaru (ketik -1 jika tidak diubah) : ");
                    Integer price = scanner.nextInt();
                    if (price != -1) existing.setProductPrice(price);

                    System.out.println("Masukkan stok produk terbaru (ketik -1 jika tidak ubah) : ");
                    Integer stock = scanner.nextInt();
                    if (stock != -1) existing.setStock(stock);

                    productRepository.updateData(existing, id);
                }
                case 5 -> {
                    System.out.println("Masukkan ID yang ingin dihapus : ");
                    Integer id = scanner.nextInt();

                    boolean deleted = productRepository.deleteData(id);
                    if (deleted) {
                        System.out.println("Data deleted successfully");
                    } else System.out.println("Produk tidak ditemukan!");
                }
                case 0 -> {
                    System.out.println("Keluar dari program...");
                    running = false;
                    continue;
                }
                default -> System.out.println("Menu tidak tersedia!");
            }
            System.out.println("\nKetik 1 untuk kembali ke menu utama, atau 0 untuk keluar");
            int lanjut = scanner.nextInt();
            if (lanjut == 0) {
                System.out.println("Terimakasih. Program selesai");
                break;
            }
        }

        connection.close();
        scanner.close();
    }
}