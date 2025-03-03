import java.io.File;

public class FileDemo {
    public static void main(String[] args) {
        // Create a File object for "Main54.java"
        File f = new File("Main54.java");

        // Print various file details
        System.out.println("File Name: " + f.getName());  // Name of the file
        System.out.println("File Path: " + f.getPath());  // Relative path
        System.out.println("Absolute Path: " + f.getAbsolutePath());  // Absolute path
        System.out.println("Can Read: " + f.canRead());  // Check if the file is readable
        System.out.println("Can Write: " + f.canWrite());  // Check if the file is writable
        System.out.println("Is Directory: " + f.isDirectory());  // Check if it's a directory
        System.out.println("Is File: " + f.isFile());  // Check if it's a regular file
        System.out.println("Last Modified: " + f.lastModified());  // Last modified timestamp

        // These methods work on directories, not individual files
        File parentDir = f.getParentFile();
        if (parentDir != null) {
            System.out.println("Free Space: " + parentDir.getFreeSpace());  // Space available in the directory
            System.out.println("Total Space: " + parentDir.getTotalSpace());  // Total space in the directory
        }

        // Set the file as read-only
        boolean readOnly = f.setReadOnly();
        System.out.println("Set Read-Only: " + readOnly);
    }
}
