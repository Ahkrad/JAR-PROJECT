package app.util;

public class ProcessAnimation {

    MenuUI menuUI = new MenuUI();

    public void loginProcessAnimation(String message, Screen scrn) {
        scrn.clearScreen();

        System.out.println("""
        ╔══════════════════════════════════════╗
        ║            EMPLOYEE LOGIN            ║
        ╚══════════════════════════════════════╝
            """);
        System.out.println();

        for (int i = 0; i <= 100; i += 5) {
            int filled = i / 5;
            String bar = "█".repeat(filled) + "-".repeat(20 - filled);

            System.out.printf("\r%-13s [%s] %d%%", message, bar, i);

            try {
                Thread.sleep(150);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public void logoutProcessAnimation(String message, Screen scrn) {

        scrn.clearScreen();

        menuUI.showMenuUI();

        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void menuProcessAnimation(String message, Screen scrn) {
        
        scrn.clearScreen();

        menuUI.showMenuUI();

        for (int i = 0; i <= 100; i += 5) {
            int filled = i / 5;
            String bar = "█".repeat(filled) + "-".repeat(20 - filled);

            System.out.printf("\r%-13s [%s] %d%%", message, bar, i);

            try {
                Thread.sleep(150);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public void exitProcessAnimation(Screen scrn) {

        menuUI.showMenuUI();

        System.out.print("""
		┌────────────────────────────────────┐
		│   Thank you for banking with us.   │
		└────────────────────────────────────┘
		\n""");

        String[] frames = {
            "S Y S T E M   L O G G I N G   O U T",
            "S y S t e M   L o G G i n G   O U t",
            "S y S t e M   l o G g i n G   O u t",
            "S y s t e M   l o g g i n G   O u t",
            "S y s t e M   l o g g i n g   o u t",
            "S y s t e m   l o g g i n g   o u t",
            "s y s t e m   l o g g i n g   o u t",
            ". . . . . . . . . . . . . . . . . . .",
            "            [ EXITING.  ]             ",
            "            [ EXITING.. ]             ",
            "            [ EXITING...]             "
        };

        for (int i = 0; i < 11; i++) {
            System.out.print("\r" + frames[i % frames.length]);

            try {
                Thread.sleep(500);
            } catch(InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        scrn.clearScreen();
    }
}
