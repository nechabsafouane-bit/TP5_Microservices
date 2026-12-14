package hai704i.onboarding;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class PayrollClient {

    private record Account(String employeeId, BigDecimal monthlySalary) { }

    private final RestClient client;

    PayrollClient(ClientFactory factory, @Value("${payroll.base}") String base) {
        this.client = factory.create(base);
    }

    /** POST /api/v1/payroll-accounts */
    public void open(String employeeId, BigDecimal monthlySalary) {
        // TODO 1A
        throw new UnsupportedOperationException("TODO 1A");
    }

    /** DELETE /api/v1/payroll-accounts/{employeeId} */
    public void close(String employeeId) {
        // TODO 1B
        throw new UnsupportedOperationException("TODO 1B");
    }
}
