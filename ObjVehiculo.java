public class ObjVehiculo {


private String vehiculo;
    private String propietario;
    private String tipoVehiculo;
    private String plan;
    private Double valorPlan;
    private Double descuento;
    private Double total;

    
    public ObjVehiculo(String vehiculo, String propietario, String tipoVehiculo, String plan, Double valorPlan,
            Double descuento, Double total) {
        this.vehiculo = vehiculo;
        this.propietario = propietario;
        this.tipoVehiculo = tipoVehiculo;
        this.plan = plan;
        this.valorPlan = valorPlan;
        this.descuento = descuento;
        this.total = total;
    }


    public ObjVehiculo() {
    }


    public String getVehiculo() {
        return vehiculo;
    }


    public void setVehiculo(String vehiculo) {
        this.vehiculo = vehiculo;
    }


    public String getPropietario() {
        return propietario;
    }


    public void setPropietario(String propietario) {
        this.propietario = propietario;
    }


    public String getTipoVehiculo() {
        return tipoVehiculo;
    }


    public void setTipoVehiculo(String tipoVehiculo) {
        this.tipoVehiculo = tipoVehiculo;
    }


    public String getPlan() {
        return plan;
    }


    public void setPlan(String plan) {
        this.plan = plan;
    }


    public Double getValorPlan() {
        return valorPlan;
    }


    public void setValorPlan(Double valorPlan) {
        this.valorPlan = valorPlan;
    }


    public Double getDescuento() {
        return descuento;
    }


    public void setDescuento(Double descuento) {
        this.descuento = descuento;
    }


    public Double getTotal() {
        return total;
    }


    public void setTotal(Double total) {
        this.total = total;
    }

}
    

