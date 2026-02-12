public class ServiceApplication {
    private String applicationId;
    private Citizen citizen;
    private GovernmentService service;
    private ApplicationStatus status;

    public ServiceApplication(String applicationId, Citizen citizen, GovernmentService service) {
        this.applicationId = applicationId;
        this.citizen = citizen;
        this.service = service;
        this.status = ApplicationStatus.PENDING;
    }

    public String getApplicationId() {
        return applicationId;
    }

    public Citizen getCitizen() {
        return citizen;
    }

    public GovernmentService getService() {
        return service;
    }

    public ApplicationStatus getStatus() {
        return status;
    }

    public void approve() throws InvalidStatusException {
        if (status == ApplicationStatus.APPROVED) {
            throw new InvalidStatusException("Application already approved");
        }
        if (status == ApplicationStatus.REJECTED) {
            throw new InvalidStatusException("Cannot approve rejected application");
        }
        status = ApplicationStatus.APPROVED;
    }

    public void reject() throws InvalidStatusException {
        if (status == ApplicationStatus.REJECTED) {
            throw new InvalidStatusException("Application already rejected");
        }
        if (status == ApplicationStatus.APPROVED) {
            throw new InvalidStatusException("Cannot reject approved application");
        }
        status = ApplicationStatus.REJECTED;
    }

    public String toFileString() {
        return applicationId + "|" +
                citizen.toFileString() + "|" +
                service.getServiceType() + "|" +
                status.name();
    }

    public static ServiceApplication fromFileString(String line) {
        String[] parts = line.split("\\|");
        String id = parts[0];
        Citizen citizen = Citizen.fromFileString(parts[1]);
        GovernmentService service;
        if (parts[2].equals("BirthCertificate")) {
            service = new BirthCertificateService();
        } else {
            service = new DrivingTestService();
        }
        ServiceApplication app = new ServiceApplication(id, citizen, service);
        app.status = ApplicationStatus.valueOf(parts[3]);
        return app;
    }

    public String toString() {
        return "ID: " + applicationId +
                " | Citizen: " + citizen.getName() +
                " | Service: " + service.getServiceName() +
                " | Status: " + status;
    }


    }

