/**
 * This is the ChatThread class
 */
public class ChatThread implements Runnable {
    /**
     * Task: Simulate concurrent actions like sending friend requests and chatting between students.
     *
     * Details:
     *
     * Use threads to manage these interactions concurrently, simulating real-time behavior.
     * Ensure thread-safe operations when updating shared resources such as chatHistory.
     * Steps:
     *
     * Use ExecutorService to manage multiple threads efficiently.
     * Implement thread-safe methods using synchronized blocks or concurrent data structures to handle:
     * Friend requests: Add students to each other’s friend lists.
     * Messaging: Update chat histories between students.
     * Log interactions (e.g., "Alice sent a friend request to Bob") for debugging and verification.
     * Testing:
     *
     * Test with overlapping friend requests and chat threads to ensure thread safety and proper synchronization.
     * Verify that all friend requests and messages are processed without data corruption or missed updates.
     * @param sender sending student
     * @param receiver receiving student
     * @param message message 
     */
    public ChatThread(UniversityStudent sender, UniversityStudent receiver, String message) {
        // Constructor
    }

    @Override
    public void run() {
        // Method signature only
    }
}
