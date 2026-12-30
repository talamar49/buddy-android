package app.buddy.assistant;

/** Only a Buddy chat can record the command in its history. External sessions still need a card. */
final class ComputerApproval {
    private ComputerApproval() {
    }

    static boolean ask(String mode, String chat) {
        return chat == null || chat.isEmpty() || !"trusted".equals(mode);
    }
}
