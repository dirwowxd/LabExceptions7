public class ControlSismos {
    String region;
    String epicentro;
    float magnitud;

    public ControlSismos(String region, String epicentro, float magnitud) {
        this.region = region;
        this.epicentro = epicentro;
        this.magnitud = magnitud;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) throws SismoInvalidoException {
        if (region == null || region.trim().isEmpty()) {
            throw new SismoInvalidoException("Region con datos invalidos");
        }
        if (!region.matches("[a-zA-Z ]+")){
            throw  new SismoInvalidoException("Region invalida, debe ingresar texto");
        }
        this.region = region;
    }

    public String getEpicentro() {
        return epicentro;
    }

    public void setEpicentro(String epicentro) throws SismoInvalidoException {
        if (epicentro == null || epicentro.trim().isEmpty()) {
            throw new SismoInvalidoException("Epicentro vacio");
        }
        if (!epicentro.matches("[a-zA-Z ]+")){
            throw new SismoInvalidoException("Epicentro invalida, debe ingresar texto");
        }
        this.epicentro = epicentro;
    }

    public float getMagnitud() {
        return magnitud;
    }

    public void setMagnitud(String magnitudStr) throws SismoInvalidoException {
        float magnitudFinal;
        try {
             magnitudFinal=Float.parseFloat(String.valueOf(magnitudStr));
        }catch (NumberFormatException e){
            throw new SismoInvalidoException("magnitud invalida");
        }
        if (magnitud < 0 || magnitud > 10) {
            throw new SismoInvalidoException("Magnitud invalida");
        }
        this.magnitud = magnitudFinal;
    }


    @Override
    public String toString() {
        return region + " " + epicentro + " " + magnitud;
    }

}
