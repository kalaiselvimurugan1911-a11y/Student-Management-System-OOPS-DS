// StudentReportSystem.java
import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.*;
import java.util.List;
import java.util.concurrent.*;

// ---------------- Student Class ----------------
class Student {
    private int id, age;
    private String name;
    private int m1, m2, m3;

    public Student(int id, String name, int age, int m1, int m2, int m3) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.m1 = m1;
        this.m2 = m2;
        this.m3 = m3;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public int getM1() { return m1; }
    public int getM2() { return m2; }
    public int getM3() { return m3; }

    public int getTotal() { return m1 + m2 + m3; }
    public double getAverage() { return getTotal() / 3.0; }

    public String getGrade() {
        double avg = getAverage();
        if (avg >= 90) return "A+";
        else if (avg >= 80) return "A";
        else if (avg >= 70) return "B+";
        else if (avg >= 60) return "B";
        else return "C";
    }

    @Override
    public String toString() {
        return "ID: " + id +
               "\nName: " + name +
               "\nAge: " + age +
               "\nMarks: " + m1 + ", " + m2 + ", " + m3 +
               "\nTotal: " + getTotal() +
               "\nAverage: " + String.format("%.2f", getAverage()) +
               "\nGrade: " + getGrade();
    }
}

// ---------------- Data / GUI Class ----------------
class StudentReportSystem {

    private JFrame frame;
    private JTextField idField, nameField, ageField, mark1Field, mark2Field, mark3Field;
    private List<Student> students = new ArrayList<>();

    public StudentReportSystem() {
        buildGUI();
    }

    private void buildGUI() {
        frame = new JFrame("Student Report Management System");
        frame.setSize(720, 620);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 12, 10, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title
        JLabel title = new JLabel("STUDENT REPORT MANAGEMENT SYSTEM", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(title, gbc);
        gbc.gridwidth = 1;

        Font labelFont = new Font("Arial", Font.PLAIN, 18);
        Font fieldFont = new Font("Arial", Font.PLAIN, 16);
        Font btnFont = new Font("Arial", Font.BOLD, 16);

        // ID
        gbc.gridx = 0; gbc.gridy = 1;
        JLabel idLabel = new JLabel("ID:"); idLabel.setFont(labelFont);
        panel.add(idLabel, gbc);
        gbc.gridx = 1;
        idField = new JTextField(20); idField.setFont(fieldFont);
        panel.add(idField, gbc);

        // Name
        gbc.gridx = 0; gbc.gridy = 2;
        JLabel nameLabel = new JLabel("Name:"); nameLabel.setFont(labelFont);
        panel.add(nameLabel, gbc);
        gbc.gridx = 1;
        nameField = new JTextField(20); nameField.setFont(fieldFont);
        panel.add(nameField, gbc);

        // Age
        gbc.gridx = 0; gbc.gridy = 3;
        JLabel ageLabel = new JLabel("Age:"); ageLabel.setFont(labelFont);
        panel.add(ageLabel, gbc);
        gbc.gridx = 1;
        ageField = new JTextField(20); ageField.setFont(fieldFont);
        panel.add(ageField, gbc);

        // Marks
        gbc.gridx = 0; gbc.gridy = 4;
        JLabel m1Label = new JLabel("Mark 1:"); m1Label.setFont(labelFont);
        panel.add(m1Label, gbc);
        gbc.gridx = 1;
        mark1Field = new JTextField(20); mark1Field.setFont(fieldFont);
        panel.add(mark1Field, gbc);

        gbc.gridx = 0; gbc.gridy = 5;
        JLabel m2Label = new JLabel("Mark 2:"); m2Label.setFont(labelFont);
        panel.add(m2Label, gbc);
        gbc.gridx = 1;
        mark2Field = new JTextField(20); mark2Field.setFont(fieldFont);
        panel.add(mark2Field, gbc);

        gbc.gridx = 0; gbc.gridy = 6;
        JLabel m3Label = new JLabel("Mark 3:"); m3Label.setFont(labelFont);
        panel.add(m3Label, gbc);
        gbc.gridx = 1;
        mark3Field = new JTextField(20); mark3Field.setFont(fieldFont);
        panel.add(mark3Field, gbc);

        // Buttons
        gbc.gridx = 0; gbc.gridy = 7; gbc.gridwidth = 1;
        JButton addButton = new JButton("Add Student"); addButton.setFont(btnFont);
        panel.add(addButton, gbc);
        gbc.gridx = 1;
        JButton showButton = new JButton("Show Reports"); showButton.setFont(btnFont);
        panel.add(showButton, gbc);

        gbc.gridx = 0; gbc.gridy = 8;
        JButton saveButton = new JButton("Save to File"); saveButton.setFont(btnFont);
        panel.add(saveButton, gbc);
        gbc.gridx = 1;
        JButton loadButton = new JButton("Load from File"); loadButton.setFont(btnFont);
        panel.add(loadButton, gbc);

        gbc.gridx = 0; gbc.gridy = 9;
        JButton threadButton = new JButton("Generate Reports (Threaded)"); threadButton.setFont(btnFont);
        panel.add(threadButton, gbc);
        gbc.gridx = 1;
        JButton overallButton = new JButton("Show Overall Grade"); overallButton.setFont(btnFont);
        panel.add(overallButton, gbc);

        gbc.gridx = 0; gbc.gridy = 10;
        JButton sortButton = new JButton("Sort Students"); sortButton.setFont(btnFont);
        panel.add(sortButton, gbc);
        gbc.gridx = 1;
        JButton searchButton = new JButton("Search Student"); searchButton.setFont(btnFont);
        panel.add(searchButton, gbc);

        gbc.gridx = 0; gbc.gridy = 11;
        JButton deleteButton = new JButton("Delete Student (by ID)"); deleteButton.setFont(btnFont);
        panel.add(deleteButton, gbc);
        gbc.gridx = 1;
        JButton clearButton = new JButton("Clear Fields"); clearButton.setFont(btnFont);
        panel.add(clearButton, gbc);

        frame.add(panel);
        frame.setVisible(true);

        // Action listeners
        addButton.addActionListener(e -> addStudent());
        showButton.addActionListener(e -> showAllReports());
        saveButton.addActionListener(e -> saveToFile());
        loadButton.addActionListener(e -> loadFromFile());
        threadButton.addActionListener(e -> generateReportsThreaded());
        overallButton.addActionListener(e -> showOverallGrade());
        sortButton.addActionListener(e -> sortStudentsDialog());
        searchButton.addActionListener(e -> searchStudentDialog());
        deleteButton.addActionListener(e -> deleteStudentById());
        clearButton.addActionListener(e -> clearFields());
    }

    // ---------------- Student Management Methods ----------------
    private void addStudent() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            String name = nameField.getText().trim();
            if (name.isEmpty()) throw new Exception("Name required");
            int age = Integer.parseInt(ageField.getText().trim());
            int m1 = Integer.parseInt(mark1Field.getText().trim());
            int m2 = Integer.parseInt(mark2Field.getText().trim());
            int m3 = Integer.parseInt(mark3Field.getText().trim());

            for (Student s : students) if (s.getId() == id) {
                JOptionPane.showMessageDialog(frame, "Student with this ID already exists");
                return;
            }

            students.add(new Student(id, name, age, m1, m2, m3));
            JOptionPane.showMessageDialog(frame, "Student added successfully");
            clearFields();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
        }
    }

    private void showAllReports() {
        if (students.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "No students available");
            return;
        }
        String[] cols = {"ID","Name","Age","M1","M2","M3","Total","Average","Grade"};
        Object[][] data = new Object[students.size()][cols.length];
        for (int i=0;i<students.size();i++){
            Student s = students.get(i);
            data[i][0]=s.getId(); data[i][1]=s.getName(); data[i][2]=s.getAge();
            data[i][3]=s.getM1(); data[i][4]=s.getM2(); data[i][5]=s.getM3();
            data[i][6]=s.getTotal(); data[i][7]=String.format("%.2f",s.getAverage()); data[i][8]=s.getGrade();
        }
        JTable table = new JTable(data, cols);
        table.setAutoCreateRowSorter(true);
        JScrollPane sp = new JScrollPane(table);
        sp.setPreferredSize(new Dimension(800,300));
        JOptionPane.showMessageDialog(frame, sp, "All Student Reports", JOptionPane.PLAIN_MESSAGE);
    }

    private void saveToFile() {
        try(BufferedWriter bw = new BufferedWriter(new FileWriter("students.txt"))){
            for(Student s : students){
                bw.write(String.format("%d,%s,%d,%d,%d,%d",
                        s.getId(), s.getName().replace(","," "), s.getAge(),
                        s.getM1(), s.getM2(), s.getM3()));
                bw.newLine();
            }
            JOptionPane.showMessageDialog(frame,"Saved to students.txt");
        }catch(Exception e){JOptionPane.showMessageDialog(frame,"Error saving: "+e.getMessage());}
    }

    private void loadFromFile() {
        File file = new File("students.txt");
        if(!file.exists()){ JOptionPane.showMessageDialog(frame,"students.txt not found"); return; }
        try(BufferedReader br = new BufferedReader(new FileReader(file))){
            students.clear();
            String line;
            while((line=br.readLine())!=null){
                String[] parts = line.split(",",-1);
                if(parts.length<6) continue;
                students.add(new Student(
                        Integer.parseInt(parts[0].trim()),
                        parts[1].trim(),
                        Integer.parseInt(parts[2].trim()),
                        Integer.parseInt(parts[3].trim()),
                        Integer.parseInt(parts[4].trim()),
                        Integer.parseInt(parts[5].trim())
                ));
            }
            JOptionPane.showMessageDialog(frame,"Loaded "+students.size()+" students");
        }catch(Exception e){JOptionPane.showMessageDialog(frame,"Error loading: "+e.getMessage());}
    }

    private void generateReportsThreaded(){
        if(students.isEmpty()){ JOptionPane.showMessageDialog(frame,"No students available"); return; }
        ExecutorService ex = Executors.newFixedThreadPool(3);
        for(Student s: students){
            ex.submit(()->{
                SwingUtilities.invokeLater(()-> JOptionPane.showMessageDialog(frame, s.toString(), "Report - ID:"+s.getId(), JOptionPane.INFORMATION_MESSAGE));
                try{Thread.sleep(100);}catch(InterruptedException ignored){}
            });
        }
        ex.shutdown();
    }

    private void showOverallGrade(){
        if(students.isEmpty()){ JOptionPane.showMessageDialog(frame,"No students available"); return; }
        double averagePerSubject = students.stream().mapToInt(Student::getTotal).sum()/(students.size()*3.0);
        String overallGrade = averagePerSubject>=90?"A+":averagePerSubject>=80?"A":averagePerSubject>=70?"B+":averagePerSubject>=60?"B":"C";
        JOptionPane.showMessageDialog(frame,"Overall average per subject: "+String.format("%.2f",averagePerSubject)
                +"\nOverall Grade: "+overallGrade);
    }

    private void sortStudentsDialog(){
        if(students.isEmpty()){ JOptionPane.showMessageDialog(frame,"No students to sort"); return; }
        String[] options = {"By ID (ascending)","By Name (A-Z)","By Total (descending)","Bubble Sort by Total (descending)"};
        String choice = (String)JOptionPane.showInputDialog(frame,"Choose sort:","Sort Students",JOptionPane.QUESTION_MESSAGE,null,options,options[0]);
        if(choice==null) return;
        switch(choice){
            case "By ID (ascending)":
                students.sort(Comparator.comparingInt(Student::getId)); break;
            case "By Name (A-Z)":
                students.sort(Comparator.comparing(Student::getName,String.CASE_INSENSITIVE_ORDER)); break;
            case "By Total (descending)":
                students.sort((a,b)->Integer.compare(b.getTotal(),a.getTotal())); break;
            case "Bubble Sort by Total (descending)":
                bubbleSortByTotalDesc(); break;
        }
        JOptionPane.showMessageDialog(frame,"Sorting complete ("+choice+")");
    }

    private void bubbleSortByTotalDesc(){
        int n=students.size();
        for(int i=0;i<n-1;i++){
            boolean swapped=false;
            for(int j=0;j<n-1-i;j++){
                if(students.get(j).getTotal()<students.get(j+1).getTotal()){
                    Student tmp=students.get(j);
                    students.set(j,students.get(j+1));
                    students.set(j+1,tmp);
                    swapped=true;
                }
            }
            if(!swapped) break;
        }
    }

    private void searchStudentDialog(){
        if(students.isEmpty()){ JOptionPane.showMessageDialog(frame,"No students to search"); return; }
        String[] options = {"Search by ID (Binary Search)","Search by Name (Linear Search)"};
        String choice = (String)JOptionPane.showInputDialog(frame,"Choose search:","Search Student",JOptionPane.QUESTION_MESSAGE,null,options,options[0]);
        if(choice==null) return;
        switch(choice){
            case "Search by ID (Binary Search)":
                students.sort(Comparator.comparingInt(Student::getId));
                String idStr=JOptionPane.showInputDialog(frame,"Enter ID:");
                if(idStr==null) return;
                try{
                    int id=Integer.parseInt(idStr.trim());
                    int idx=binarySearchById(id);
                    if(idx>=0) JOptionPane.showMessageDialog(frame,students.get(idx).toString(),"Found",JOptionPane.INFORMATION_MESSAGE);
                    else JOptionPane.showMessageDialog(frame,"Student with ID "+id+" not found");
                }catch(NumberFormatException ex){ JOptionPane.showMessageDialog(frame,"Invalid ID"); }
                break;
            case "Search by Name (Linear Search)":
                String name=JOptionPane.showInputDialog(frame,"Enter name (exact or partial):");
                if(name==null) return;
                List<Student> results=linearSearchByName(name.trim());
                if(results.isEmpty()) JOptionPane.showMessageDialog(frame,"No students found with name containing: "+name);
                else{
                    StringBuilder sb=new StringBuilder();
                    for(Student s:results) sb.append(s.toString()).append("\n----------------\n");
                    JTextArea area=new JTextArea(sb.toString());
                    area.setEditable(false);
                    JScrollPane sp=new JScrollPane(area);
                    sp.setPreferredSize(new Dimension(700,300));
                    JOptionPane.showMessageDialog(frame,sp,"Search Results",JOptionPane.PLAIN_MESSAGE);
                }
                break;
        }
    }

    private int binarySearchById(int id){
        int low=0, high=students.size()-1;
        while(low<=high){
            int mid=(low+high)/2;
            int midId=students.get(mid).getId();
            if(midId==id) return mid;
            if(id<midId) high=mid-1;
            else low=mid+1;
        }
        return -1;
    }

    private List<Student> linearSearchByName(String query){
        List<Student> found=new ArrayList<>();
        String q=query.toLowerCase();
        for(Student s:students){
            if(s.getName().toLowerCase().contains(q)) found.add(s);
        }
        return found;
    }

    private void deleteStudentById(){
        String idStr=JOptionPane.showInputDialog(frame,"Enter ID to delete:");
        if(idStr==null) return;
        try{
            int id=Integer.parseInt(idStr.trim());
            Iterator<Student> it=students.iterator();
            boolean removed=false;
            while(it.hasNext()){
                if(it.next().getId()==id){ it.remove(); removed=true; }
            }
            JOptionPane.showMessageDialog(frame,removed?"Student deleted":"Student not found");
        }catch(NumberFormatException e){ JOptionPane.showMessageDialog(frame,"Invalid ID"); }
    }

    private void clearFields(){
        idField.setText(""); nameField.setText(""); ageField.setText("");
        mark1Field.setText(""); mark2Field.setText(""); mark3Field.setText("");
    }

    public static void main(String[] args){
        try{ UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch(Exception ignored){}
        SwingUtilities.invokeLater(StudentReportSystem::new);
    }
}
