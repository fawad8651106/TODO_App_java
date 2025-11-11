package todoapp.view;

import todoapp.model.Task;
import javax.swing.table.AbstractTableModel;
import java.util.List;

public class TaskTableModel extends AbstractTableModel {

    private final String[] columns = {"Title", "Description", "Category", "Priority", "Date", "Status"};
    private final List<Task> tasks;

    public TaskTableModel(List<Task> tasks) { this.tasks = tasks; }

    @Override
    public int getRowCount() { return tasks.size(); }

    @Override
    public int getColumnCount() { return columns.length; }

    @Override
    public String getColumnName(int column) { return columns[column]; }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Task task = tasks.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> task.getTitle();
            case 1 -> task.getDescription();
            case 2 -> task.getCategory();
            case 3 -> task.getPriority();
            case 4 -> task.getDate();
            case 5 -> task.getStatus();
            default -> null;
        };
    }
}
