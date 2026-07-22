package Task10p1;

import Task10p1.model.Cache;
import Task10p1.model.LoginLog;
import Task10p1.model.RiskCheckLog;
import Task10p1.model.TransferLog;
import Task10p1.service.impl.Processing;

public class Main {
    public static <T> void main(String[] args) {

        Processing<LoginLog> loginLogger = new Processing<>();
        loginLogger.log(new LoginLog(1, "SUCCESS"));

        Processing<RiskCheckLog> riskLogger = new Processing<>();
        riskLogger.log(new RiskCheckLog(85, "APPROVED"));

        Processing<TransferLog> transferLogger = new Processing<>();
        transferLogger.log(new TransferLog(101, "TX123" ));



         Cache<Integer, String> sessionCache = new Cache<>();
        sessionCache.put(101, "Aishan");
        sessionCache.put(102, "moon");
        System.out.println("Session: " + sessionCache.get(101));
        sessionCache.delete(101);
        System.out.println("Session deleted: " + sessionCache.get(101));

        Cache<String, String> otpCache = new Cache<>();
        otpCache.put("+994501234567", "8842");
        System.out.println("OTP: " + otpCache.get("+994501234567"));
        otpCache.delete("+994501234567");
        System.out.println("OTP deleted: " + otpCache.get("+994501234567"));

        Cache<String, Double> txCache = new Cache<>();
        txCache.put("TX123", 250.0);
        System.out.println("Transaction: " + txCache.get("TX123"));
        txCache.delete("TX123");
        System.out.println("Transaction deleted: " + txCache.get("TX123"));
    }
}
