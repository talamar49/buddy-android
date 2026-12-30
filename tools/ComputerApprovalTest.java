package app.buddy.assistant;

/** Run with bash tools/computer-approval-test.sh. */
public final class ComputerApprovalTest {
    public static void main(String[] args) {
        check(true, "each", "chat");
        check(true, null, "chat");
        check(true, "unknown", "chat");
        check(true, "trusted", null);
        check(true, "trusted", "");
        check(false, "trusted", "chat");
        check(true, "each", "chat"); // another computer in the same chat
        System.out.println("Computer approval checks passed");
    }

    private static void check(boolean expected, String mode, String chat) {
        if (ComputerApproval.ask(mode, chat) != expected)
            throw new AssertionError("Unexpected approval for mode=" + mode + ", chat=" + chat);
    }
}
