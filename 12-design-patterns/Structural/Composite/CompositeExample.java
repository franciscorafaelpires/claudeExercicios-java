
import java.util.*;

interface Component {
    void showDetails();
}

class File implements Component {
    private String name;
    public File(String name) { this.name = name; }
    public void showDetails() { System.out.println("File: " + name); }
}

class Directory implements Component {
    private String name;
    private List<Component> children = new ArrayList<>();

    public Directory(String name) { this.name = name; }
    public void add(Component c) { children.add(c); }
    public void showDetails() {
        System.out.println("Directory: " + name);
        for (Component c : children) c.showDetails();
    }
}

public class CompositeExample {
    public static void main(String[] args) {
        Directory root = new Directory("root");
        Directory bin = new Directory("bin");
        File file1 = new File("bash.exe");
        File file2 = new File("ls.exe");
        
        bin.add(file1);
        bin.add(file2);
        root.add(bin);
        root.add(new File("config.txt"));
        
        root.showDetails();
    }
}
