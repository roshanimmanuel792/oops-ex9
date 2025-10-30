package exp9;

import java.io.*;
import java.util.Scanner;

public class inventory {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== File and Inventory Management Menu ===");
            System.out.println("1. Create a new file");
            System.out.println("2. Rename a file");
            System.out.println("3. Delete a file");
            System.out.println("4. Create a directory");
            System.out.println("5. Find absolute path of a file");
            System.out.println("6. Display all file names in a directory");
            System.out.println("7. Check low stock products");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter file name to create: ");
                    String createFileName = sc.nextLine();
                    File newFile = new File(createFileName);
                    try {
                        if (newFile.createNewFile()) {
                            System.out.println("File created successfully: " + newFile.getName());
                        } else {
                            System.out.println("File already exists.");
                        }
                    } catch (IOException e) {
                        System.out.println("Error creating file: " + e.getMessage());
                    }
                    break;

                case 2:
                    System.out.print("Enter existing file name to rename: ");
                    String oldName = sc.nextLine();
                    File oldFile = new File(oldName);
                    if (!oldFile.exists()) {
                        System.out.println("File does not exist.");
                        break;
                    }
                    System.out.print("Enter new file name: ");
                    String newName = sc.nextLine();
                    File renamedFile = new File(newName);
                    if (oldFile.renameTo(renamedFile)) {
                        System.out.println("File renamed successfully.");
                    } else {
                        System.out.println("Failed to rename file.");
                    }
                    break;

                case 3:
                    System.out.print("Enter file name to delete: ");
                    String delName = sc.nextLine();
                    File delFile = new File(delName);
                    if (delFile.delete()) {
                        System.out.println("File deleted successfully.");
                    } else {
                        System.out.println("Failed to delete file.");
                    }
                    break;

                case 4:
                    System.out.print("Enter directory name to create: ");
                    String dirName = sc.nextLine();
                    File dir = new File(dirName);
                    if (dir.mkdir()) {
                        System.out.println("Directory created successfully.");
                    } else {
                        System.out.println("Failed to create directory (it may already exist).");
                    }
                    break;

                case 5:
                    System.out.print("Enter file name to find absolute path: ");
                    String pathFile = sc.nextLine();
                    File path = new File(pathFile);
                    if (path.exists()) {
                        System.out.println("Absolute path: " + path.getAbsolutePath());
                    } else {
                        System.out.println("File does not exist.");
                    }
                    break;

                case 6:
                    System.out.print("Enter directory name to list files: ");
                    String listDirName = sc.nextLine();
                    File listDir = new File(listDirName);
                    if (listDir.exists() && listDir.isDirectory()) {
                        String[] files = listDir.list();
                        if (files != null && files.length > 0) {
                            System.out.println("Files in directory:");
                            for (String f : files) {
                                System.out.println(f);
                            }
                        } else {
                            System.out.println("Directory is empty.");
                        }
                    } else {
                        System.out.println("Directory does not exist.");
                    }
                    break;

                case 7:
                    checkLowStock();
                    break;

                case 8:
                    System.out.println("Exiting program. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Please enter a number between 1-8.");
            }

        } while (choice != 8);

        sc.close();
    }

    // Method to check inventory for low stock products
    public static void checkLowStock() {
        File inventoryFile = new File("inventory.txt");
        File lowStockFile = new File("low_stock_alert.txt");

        try (BufferedReader br = new BufferedReader(new FileReader(inventoryFile));
             BufferedWriter bw = new BufferedWriter(new FileWriter(lowStockFile))) {

            String line;
            bw.write(String.format("%-15s %-10s %-10s%n", "ProductName", "Stock", "Price"));
            bw.write("----------------------------------------\n");

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    String name = parts[0].trim();
                    int stock = Integer.parseInt(parts[1].trim());
                    int price = Integer.parseInt(parts[2].trim());

                    if (stock < 5) {
                        bw.write(String.format("%-15s %-10d %-10d%n", name, stock, price));
                    }
                }
            }

            System.out.println("Low stock products written to low_stock_alert.txt successfully!");

        } catch (IOException e) {
            System.out.println("Error processing files: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format in inventory file.");
        }
    }
}
