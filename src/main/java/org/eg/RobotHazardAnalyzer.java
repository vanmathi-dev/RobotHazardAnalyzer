package org.eg;

import java.util.Scanner;

public class RobotHazardAnalyzer {

    public static double armPrecision;
    public static int workerDensity;
    public static String machineryState;

    public double riskScore;

    public double CalculateHazardRisk(double armPrecision, int workerDensity, String machineryState) throws RobotSafetyException {

        double machineRiskFactor = 0;

        switch (machineryState.toLowerCase()) {
            case "worn":
                machineRiskFactor = 1.3;
                break;
            case "faulty":
                machineRiskFactor = 2.0;
                break;
            case "critical":
                machineRiskFactor = 3.0;
                break;
            default:
                throw new RobotSafetyException("Error: Unsupported Machinery State");
        }

        riskScore =((1.0 - armPrecision) * 15.0) + (workerDensity * machineRiskFactor);


        return riskScore;
    }

    public static void main(String[] args) throws RobotSafetyException {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Arm Precision (0.0 - 1.0):");
        armPrecision = sc.nextDouble();


        if (armPrecision < 0.0 || armPrecision > 1.0) {
            throw new RobotSafetyException("Error: Arm precision must be between 0.0 and 1.0");
        }

        System.out.println("Enter Worker Density (1 - 20):");
        workerDensity = sc.nextInt();
        sc.nextLine();

        if (workerDensity < 1 || workerDensity > 20) {
            throw new RobotSafetyException("Error: Worker density must be between 1 and 20");
        }


        System.out.println("Enter Machinery State (Worn/Faulty/Critical):");
        machineryState = sc.nextLine();

        RobotHazardAnalyzer analyzer = new RobotHazardAnalyzer();
        double finalRiskScore = analyzer.CalculateHazardRisk(armPrecision, workerDensity, machineryState);
        System.out.println("Robot Hazard Risk Score: "+ finalRiskScore);

    }
}
