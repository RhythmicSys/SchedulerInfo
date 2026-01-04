package simplexity.schedulerInfo;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitScheduler;
import org.bukkit.scheduler.BukkitTask;
import org.bukkit.scheduler.BukkitWorker;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SchedulerInfo extends JavaPlugin implements CommandExecutor {


    @Override
    public void onEnable() {
        this.getCommand("tasks").setExecutor(this);
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!sender.hasPermission("tasks.list")) {
            sender.sendRichMessage("<red>You do not have permission to run this command!</red>");
            return true;
        }
        if (args.length > 0 && args[0].equalsIgnoreCase("list")) {
            BukkitScheduler scheduler = getServer().getScheduler();
            Map<String, Integer> taskCount = new HashMap<>();
            for (BukkitTask task : scheduler.getPendingTasks()) {
                taskCount.merge(task.getOwner().getName(), 1, Integer::sum);
            }
            for (String taskOwner : taskCount.keySet()) {
                sender.sendRichMessage("Plugin: <yellow>" + taskOwner + "</yellow>, Tasks: <aqua>" + taskCount.get(taskOwner) + "</aqua>");
            }
            for (BukkitWorker worker : scheduler.getActiveWorkers()) {
                sender.sendMessage(worker.getOwner().getName() + " running task " + worker.getTaskId());
            }

            return true;
        }

        sender.sendMessage("Usage: /tasks list");
        return true;
    }
}
