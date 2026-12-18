package graph;

import org.junit.runner.Description;
import org.junit.runner.JUnitCore;
import org.junit.runner.Result;
import org.junit.runner.notification.Failure;
import org.junit.runner.notification.RunListener;

/**
 * Runs the given JUnit test classes and prints the result of every test.
 */
public class TestRunner {

    public static void main(String[] args) throws ClassNotFoundException {
        JUnitCore core = new JUnitCore();
        core.addListener(new RunListener() {
            private boolean failed;

            @Override
            public void testStarted(Description d) {
                failed = false;
            }

            @Override
            public void testFailure(Failure f) {
                failed = true;
                System.out.println("  FAIL  " + f.getDescription().getMethodName()
                        + " : " + f.getMessage());
            }

            @Override
            public void testFinished(Description d) {
                if (!failed) {
                    System.out.println("  PASS  " + d.getMethodName());
                }
            }
        });
        for (String name : args) {
            System.out.println(name.replace("graph.", ""));
            Result r = core.run(Class.forName(name));
            System.out.println("  Tests run: " + r.getRunCount()
                    + ", Failures: " + r.getFailureCount() + "\n");
        }
    }
}
