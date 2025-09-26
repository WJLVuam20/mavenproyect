package models;

import java.time.LocalDateTime;

public class Visit {
    private Long id;
    private String visitorName;
    private String visitorDocument;
    private String visitorEmail;
    private String hostname;
    private String reason;
    private LocalDateTime visitEntry;
    private LocalDateTime visitExit;

    public Visit() {}

    public Visit(String visitorName, String visitorDocument, String visitorEmail, String hostname, String reason) {
        this.visitorName = visitorName;
        this.visitorDocument = visitorDocument;
        this.visitorEmail = visitorEmail;
        this.hostname = hostname;
        this.reason = reason;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getVisitorName() {
        return visitorName;
    }

    public void setVisitorName(String visitorName) {
        this.visitorName = visitorName;
    }

    public String getVisitorDocument() {
        return visitorDocument;
    }

    public void setVisitorDocument(String visitorDocument) {
        this.visitorDocument = visitorDocument;
    }

    public String getVisitorEmail() {
        return visitorEmail;
    }

    public void setVisitorEmail(String visitorEmail) {
        this.visitorEmail = visitorEmail;
    }

    public String getHostname() {
        return hostname;
    }

    public void setHostname(String hostname) {
        this.hostname = hostname;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public LocalDateTime getVisitEntry() {
        return visitEntry;
    }

    public void setVisitEntry(LocalDateTime visitEntry) {
        this.visitEntry = visitEntry;
    }

    public LocalDateTime getVisitExit() {
        return visitExit;
    }

    public void setVisitExit(LocalDateTime visitExit) {
        this.visitExit = visitExit;
    }

    @Override
    public String toString() {
        return "Visit{" +
                "id=" + id +
                ", visitorName='" + visitorName + '\'' +
                ", visitorDocument='" + visitorDocument + '\'' +
                ", reason='" + reason + '\'' +
                ", visitEntry=" + visitEntry +
                ", visitExit=" + visitExit +
                '}';
    }

}
