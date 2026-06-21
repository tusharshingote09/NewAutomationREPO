package utilities;

public class StepManager {

    /*
     * =========================================
     * CURRENT TEST CASE
     * =========================================
     */

    public static String currentTcNo;

    /*
     * =========================================
     * CURRENT STEP
     * =========================================
     */

    public static String currentStepName;

    /*
     * =========================================
     * CURRENT SCREENSHOT PATH
     * =========================================
     */

    public static String currentTempScreenshotPath;

    /*
     * =========================================
     * SET CURRENT STEP
     * =========================================
     */

    public static void startStep(

            String tcNo,

            String stepName) {

        /*
         * MOVE PREVIOUS STEP TO PASS
         */

        if(currentTempScreenshotPath != null) {

            ScreenshotUtils.moveToPassFolder();
        }

        /*
         * STORE CURRENT STEP DETAILS
         */

        currentTcNo = tcNo;

        currentStepName = stepName;
    }
}