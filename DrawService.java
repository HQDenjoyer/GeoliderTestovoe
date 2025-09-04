import java.util.*;

public class DrawService {

    public List<Athlete> conductDraw(List<Athlete> athletes) {
        Map<String, Queue<Athlete>> teams = new HashMap<>();
        for (Athlete athlete : athletes) {
            teams.computeIfAbsent(athlete.getTeam(), k -> new LinkedList<>()).add(athlete);
        }
        
        PriorityQueue<Map.Entry<String, Queue<Athlete>>> queue = 
            new PriorityQueue<>((a, b) -> Integer.compare(b.getValue().size(), a.getValue().size()));
        queue.addAll(teams.entrySet());

        List<Athlete> result = new ArrayList<>();
        String lastTeam = null;

        while (!queue.isEmpty()) {
            Map.Entry<String, Queue<Athlete>> current = queue.poll();
            
            if (current.getKey().equals(lastTeam)) {
                Map.Entry<String, Queue<Athlete>> next = queue.poll();
                if (next == null) {
                    result.add(current.getValue().poll());
                    break;
                }
                
                result.add(next.getValue().poll());
                if (!next.getValue().isEmpty()) {
                    queue.offer(next);
                }
                queue.offer(current);
                lastTeam = next.getKey();
            } else {
                result.add(current.getValue().poll());
                if (!current.getValue().isEmpty()) {
                    queue.offer(current);
                }
                lastTeam = current.getKey();
            }
        }

        return result;
    }
}