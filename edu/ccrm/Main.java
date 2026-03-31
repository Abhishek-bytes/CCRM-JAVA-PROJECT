package edu.ccrm;

import edu.ccrm.cli.CliController;

/**
 * Main entry point for the Campus Course & Records Manager (CCRM) application.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=====================================================");
        System.out.println(" Welcome to Campus Course & Records Manager (CCRM)");
        System.out.println("=====================================================");

        // The CliController handles the entire application lifecycle.
        CliController cliController = new CliController();
        cliController.start();
    }
}

