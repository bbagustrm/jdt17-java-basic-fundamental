package org.indivaragroup;

import org.indivaragroup.calculation.registration.identity.CalculationRegistrationIdentity;
import org.indivaragroup.calculation.report.students.service.ScoringStudents;
import org.indivaragroup.convertion.data.number.ConvertionNumber;
import org.indivaragroup.convertion.data.character.ConvertionCharacter;
import org.indivaragroup.elseIfStatement.ElseIfStatement;
import org.indivaragroup.expression.Expression;
import org.indivaragroup.expression.Statement;
import org.indivaragroup.ifStatement.ifStatement;
import org.indivaragroup.operator.augmentedAssignment.AugmentedAssignment;
import org.indivaragroup.operator.bitwiseOperator.BitwiseOperator;
import org.indivaragroup.operator.booleanOperator.BooleanOperator;
import org.indivaragroup.operator.compareOperator.CompareOperator;
import org.indivaragroup.operator.instanceOf.InstanceOf;
import org.indivaragroup.operator.unaryOperator.UnaryOperator;
import org.indivaragroup.tugas.Parkir.ParkirApp;
import org.indivaragroup.tugas.tugasIf.TugasIf;
import org.indivaragroup.type.data.array.TypeDataArray;
import org.indivaragroup.type.data.primitive.TypeDataNonPrimitive;
import org.indivaragroup.movie.service.MyFavoritePlayList;
import org.indivaragroup.house.floor.service.CheckCeramicMaterial;
import org.indivaragroup.todolist.dto.SubtaskDTO;
import org.indivaragroup.todolist.dto.TaskDTO;
import org.indivaragroup.todolist.sample.SampleTasks;
import org.indivaragroup.todolist.service.ProductivityService;
import org.indivaragroup.todolist.service.ProgressService;
import org.indivaragroup.todolist.service.WorkloadService;
import org.indivaragroup.tugas.creditRumah.CreditRumah;


import java.time.LocalDate;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // 1. keramik

        CheckCeramicMaterial checkCeramicMaterial = new CheckCeramicMaterial();
        checkCeramicMaterial.getCheckCeramicMarmer();
        checkCeramicMaterial.getCheckCeramicBatu();

        System.out.println();
        System.out.println();
        System.out.println();

        // 2. ktp
        CalculationRegistrationIdentity calculationRegistrationIdentity = new CalculationRegistrationIdentity();
        calculationRegistrationIdentity.getCalculation();

        System.out.println();
        System.out.println();
        System.out.println();

        // 3. scoring student
        ScoringStudents scoringStudents = new ScoringStudents();

        scoringStudents.getScoring();

        System.out.println();
        System.out.println();
        System.out.println();

        // 4. narrowing / casting data number
        ConvertionNumber convertionNumber = new ConvertionNumber();
        convertionNumber.getWideningCasting();
        convertionNumber.getNarrowingCasting();

        System.out.println();

        ConvertionCharacter convertionCharacter = new ConvertionCharacter();
        convertionCharacter.getWideningCasting();
        convertionCharacter.getNarrowingCasting();

        System.out.println();
        System.out.println();
        System.out.println();

        // 5. primitive data
        TypeDataNonPrimitive typeDataNonPrimitive = new TypeDataNonPrimitive();
        typeDataNonPrimitive.getDataNonPrimitive();

        System.out.println();
        System.out.println();
        System.out.println();

        // 6. type data array

        TypeDataArray typeDataArray = new TypeDataArray();
        typeDataArray.getDataArray();

        System.out.println();
        System.out.println();
        System.out.println();

        // 7. type data array
        MyFavoritePlayList myFavoritePlayList = new MyFavoritePlayList();
        myFavoritePlayList.getMyPlayList();

        System.out.println();
        System.out.println();
        System.out.println();

        // 8. to do activity
        runTodoListSimulation();

        System.out.println();
        System.out.println();
        System.out.println();

        // 9. augmentedAssignemnt
        AugmentedAssignment augmentedAssignment = new AugmentedAssignment();
        augmentedAssignment.getAugmentedAssignment();

        System.out.println();
        System.out.println();
        System.out.println();

        // 10. Augmented Assignemnt
        UnaryOperator unaryOperator = new UnaryOperator();
        unaryOperator.getUnaryOperator();

        System.out.println();
        System.out.println();
        System.out.println();

        // 11. Compatation Operator
        CompareOperator compareOperator = new CompareOperator();
        compareOperator.getCompateOperator();

        System.out.println();
        System.out.println();
        System.out.println();

        // 12. Bitwise Operator
        BitwiseOperator bitwiseOperator = new BitwiseOperator();
        bitwiseOperator.getBitwiseOperator();

        System.out.println();
        System.out.println();
        System.out.println();

        // 13. Boolean Operator
        BooleanOperator booleanOperator = new BooleanOperator();
        booleanOperator.getBooleanOperator();

        System.out.println();
        System.out.println();
        System.out.println();

        // 13. Boolean Operator
        InstanceOf instanceOf = new InstanceOf();
        instanceOf.getInstanceOf();

        System.out.println();
        System.out.println();
        System.out.println();

        // 14. Expression
        Expression expression = new Expression();
        expression.getExpression();

        System.out.println();
        System.out.println();
        System.out.println();

        // 15. Statement
        Statement statement = new Statement();
        statement.getStatement();

        System.out.println();
        System.out.println();
        System.out.println();

        // 16. If Statement
        ifStatement ifStatement = new ifStatement();
        ifStatement.getIfStatement();

        System.out.println();
        System.out.println();
        System.out.println();

        // 17. Tugas If Statement
        TugasIf tugasIf = new TugasIf();
        System.out.println(tugasIf.getKelulusan(30,40,50));

        System.out.println();
        System.out.println();
        System.out.println();

        // 18. Else If Statement
        ElseIfStatement elseIfStatement = new ElseIfStatement();
        elseIfStatement.getElseIfStatement();

        System.out.println();
        System.out.println();
        System.out.println();

        // 19. Parkir App
        ParkirApp parkirApp = new ParkirApp();
        parkirApp.getHargaParkir();

        // 20. Tugas Credit Rumah
        CreditRumah creditRumah = new CreditRumah();
        creditRumah.getStatusCredit();

    }












    // ===================== TODO LIST SIMULATION =====================

    private static void runTodoListSimulation() {
        printBanner("TO DO LIST CALCULATION SIMULATION");
        printTaskOverview();

        ProgressService progressService = new ProgressService();
        WorkloadService workloadService = new WorkloadService();
        ProductivityService productivityService = new ProductivityService();

        printSection("1. Progress by Status",
                "Persen progres tiap task berdasarkan status (Done=100, Ready Review=80, In Progress=50, Open=0, Cancelled=excluded)");
        progressService.getProgressByStatus();

        printSection("2. Progress by Subtask",
                "Persen progres tiap task = (subtask done / total subtask) x 100");
        progressService.getProgressBySubtask();

        printSection("3. Project Progress (Weighted)",
                "Progress project = sum(weight x statusPercent) / sum(weight); task Cancelled di-skip");
        progressService.getProjectProgress();

        printSection("4. SLA / Overdue Check (Rule 6)",
                "Task yang lewat due date dan belum Done -> Overdue. Done/Cancelled tidak dihitung.");
        progressService.getOverdueTasks();

        printSection("5. Reviewer Approval Check (Rule 8)",
                "Task ber-status Done WAJIB punya reviewerApproved = TRUE. Lainnya akan tampil sebagai violation.");
        progressService.getApprovalCheck();

        printSection("6. Assignee Workload",
                "Total estimated hour per assignee untuk task aktif (Open / In Progress / Ready Review)");
        workloadService.getAssigneeWorkload();

        printSection("7. Capacity Warning (Rule 7)",
                "Workload assignee tidak boleh melebihi kapasitas mingguan. Threshold demo = 10 jam/minggu.");
        workloadService.getCapacityWarning();

        printSection("8. Task Variance",
                "Variance = actualHour - estimatedHour. Positif = Over Estimate, negatif = Under Estimate.");
        productivityService.getVariance();

        printSection("9. Task Productivity",
                "Productivity = (estimatedHour x 100) / actualHour. ActualHour 0 -> Cannot calculate.");
        productivityService.getProductivity();

        printBanner("END OF SIMULATION");
    }

    private static void printTaskOverview() {
        TaskDTO[] tasks = SampleTasks.build();
        System.out.println("Today: " + LocalDate.now());
        System.out.println("Sample dataset (" + tasks.length + " tasks):");
        System.out.println("------------------------------------------------------------");
        System.out.printf("%-3s %-10s %-7s %-9s %-13s %-10s %-4s %-4s %-4s %-7s%n",
                "ID", "Project", "Title", "Assignee", "Status", "DueDate", "Est", "Act", "Wgt", "ApprovD");
        System.out.println("------------------------------------------------------------");
        for (TaskDTO task : tasks) {
            String approved;
            if (task.getReviewerApproved() == null) {
                approved = "-";
            } else {
                approved = task.getReviewerApproved() ? "yes" : "no";
            }
            System.out.printf("%-3d %-10s %-7s %-9s %-13s %-10s %-4d %-4d %-4d %-7s%n",
                    task.getId(),
                    task.getProjectName(),
                    task.getTitle(),
                    task.getAssignee(),
                    task.getStatus(),
                    task.getEndDate(),
                    task.getEstimatedHour(),
                    task.getActualHour(),
                    task.getWeight(),
                    approved);
            List<SubtaskDTO> subs = task.getSubtasks();
            if (subs != null && !subs.isEmpty()) {
                int doneCount = 0;
                for (SubtaskDTO s : subs) {
                    if (s.getIsDone() == Boolean.TRUE) {
                        doneCount++;
                    }
                }
                System.out.println("    subtasks: " + doneCount + "/" + subs.size() + " done");
            }
        }
        System.out.println("------------------------------------------------------------");
    }

    private static void printBanner(String title) {
        String line = "============================================================";
        System.out.println();
        System.out.println(line);
        System.out.println("  " + title);
        System.out.println(line);
    }

    private static void printSection(String title, String description) {
        System.out.println();
        System.out.println("--- " + title + " ---");
        System.out.println("(" + description + ")");
        System.out.println();
    }


}