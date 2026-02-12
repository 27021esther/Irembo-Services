public abstract class GovernmentService {
    private String serviceName;
    private double serviceFee;

    public GovernmentService(String serviceName, double serviceFee) {
        this.serviceName = serviceName;
        this.serviceFee = serviceFee;
    }

    public String getServiceName() {
        return serviceName;
    }

    public double getServiceFee() {
        return serviceFee;
    }

    public abstract String getServiceType();
}
