package com.example.javersdemo.controller;

import com.example.javersdemo.model.Account;
import com.example.javersdemo.repository.AccountRepository;
import org.javers.core.Javers;
import org.javers.repository.jql.QueryBuilder;
import org.javers.core.diff.Change;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.javers.core.json.JsonConverter;
import org.javers.core.metamodel.object.CdoSnapshot;
import java.util.List;

@Controller
@RequestMapping("/audit")
public class AuditController {

    private final Javers javers;
    private final AccountRepository accountRepository;

    @Autowired
    public AuditController(Javers javers, AccountRepository accountRepository) {
        this.javers = javers;
        this.accountRepository = accountRepository;
    }

    @GetMapping
    public String showAuditPage() {
        return "audit";
    }

    @GetMapping("/email-changes")
    public String getEmailChanges(Model model) {
        QueryBuilder jqlQuery = QueryBuilder.byClass(Account.class)
                .withChangedProperty("email");
        List<Change> changes = javers.findChanges(jqlQuery.build());
        JsonConverter jsonConverter = javers.getJsonConverter();
        model.addAttribute("changes", jsonConverter.toJson(changes));
        return "audit";
    }

    @GetMapping("/by-email")
    public String getAccountAudit(@RequestParam String email, Model model) {
        accountRepository.findByEmail(email).ifPresent(account -> {
            List<CdoSnapshot> snapshots = javers.findSnapshots(QueryBuilder.byInstanceId(account.getId(), Account.class).build());
            JsonConverter jsonConverter = javers.getJsonConverter();
            model.addAttribute("snapshots", jsonConverter.toJson(snapshots));
        });
        return "audit";
    }
}
