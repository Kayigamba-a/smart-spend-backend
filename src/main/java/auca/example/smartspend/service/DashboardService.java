package auca.example.smartspend.service;

import java.time.LocalDate;
import java.util.*;
import org.springframework.stereotype.Service;
import auca.example.smartspend.model.*;
import auca.example.smartspend.repository.*;

@Service
public class DashboardService {

    private final EmployeeRepository employeerepo;
    private final FinanceOfficerRepository financeofficerrepo;
    private final CostCentreRepository costcentrerepo;
    private final SpendRequestRepository spendrequestrepo;
    private final ReceiptRepository receiptrepo;

    public DashboardService(
        EmployeeRepository employeerepo,
        FinanceOfficerRepository financeofficerrepo,
        CostCentreRepository costcentrerepo,
        SpendRequestRepository spendrequestrepo,
        ReceiptRepository receiptrepo
    ){
        this.employeerepo = employeerepo;
        this.financeofficerrepo = financeofficerrepo;
        this.costcentrerepo = costcentrerepo;
        this.spendrequestrepo = spendrequestrepo;
        this.receiptrepo = receiptrepo;
    }

    public Map<String, Long> getDashboardSummary(){

        Map<String, Long> summary = new LinkedHashMap<>();

        summary.put("employees", employeerepo.count());
        summary.put("financeOfficers", financeofficerrepo.count());
        summary.put("freeCostCentres", (long) costcentrerepo.findFreeCostCentres().size());
        summary.put("requestsToday", spendrequestrepo.countByRequestDate(LocalDate.now()));
        summary.put("submitted", spendrequestrepo.countByStatus(SpendStatus.SUBMITTED));
        summary.put("receipts", receiptrepo.count());

        return summary;
    }

}