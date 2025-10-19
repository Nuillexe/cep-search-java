public class Place {
    private String cep, logradouro, complemento, unidade, bairro, localidade, uf, estado, regiao, ibge, gia, ddd, siafi;

    @Override
    public String toString() {//Used to show most matters information
        return "cep: " + cep + "->" +
                "bairro=" + bairro + ", " +
                "logradouro='" + logradouro + ", " +
                "uf='" + uf + ", " +
                "estado='" + estado + ", " +
                "regiao='" + regiao + ", " +
                "ddd='" + ddd;
    }


    public String dataSheet() {//Used to show all information
        return "--- CEP: " + cep + " ---\n" +
                "bairro=" + bairro + "\n" +
                "logradouro=" + logradouro + "\n" +
                "complemento=" + complemento + "\n" +
                "unidade=" + unidade + "\n" +
                "localidade=" + localidade + "\n" +
                "uf=" + uf + "\n" +
                "estado=" + estado + "\n" +
                "regiao=" + regiao + "\n" +
                "ibge=" + ibge + "\n" +
                "gia=" + gia + "\n" +
                "ddd=" + ddd + "\n" +
                "siafi=" + siafi;
    }

    public Place(String bairro, String cep, String complemento, String ddd, String estado, String gia, String ibge, String localidade, String logradouro, String regiao, String siafi, String uf, String unidade) {

        this.bairro = bairro;
        this.cep = cep;
        this.complemento = complemento;
        this.ddd = ddd;
        this.estado = estado;
        this.gia = gia;
        this.ibge = ibge;
        this.localidade = localidade;
        this.logradouro = logradouro;
        this.regiao = regiao;
        this.siafi = siafi;
        this.uf = uf;
        this.unidade = unidade;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getComplemento() {
        return complemento;
    }

    public void setComplemento(String complemento) {
        this.complemento = complemento;
    }

    public String getDdd() {
        return ddd;
    }

    public void setDdd(String ddd) {
        this.ddd = ddd;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getGia() {
        return gia;
    }

    public void setGia(String gia) {
        this.gia = gia;
    }

    public String getIbge() {
        return ibge;
    }

    public void setIbge(String ibge) {
        this.ibge = ibge;
    }

    public String getLocalidade() {
        return localidade;
    }

    public void setLocalidade(String localidade) {
        this.localidade = localidade;
    }

    public String getLogradouro() {
        return logradouro;
    }

    public void setLogradouro(String logradouro) {
        this.logradouro = logradouro;
    }

    public String getRegiao() {
        return regiao;
    }

    public void setRegiao(String regiao) {
        this.regiao = regiao;
    }

    public String getSiafi() {
        return siafi;
    }

    public void setSiafi(String siafi) {
        this.siafi = siafi;
    }

    public String getUf() {
        return uf;
    }

    public void setUf(String uf) {
        this.uf = uf;
    }

    public String getUnidade() {
        return unidade;
    }

    public void setUnidade(String unidade) {
        this.unidade = unidade;
    }

    static String formatCep(String cep) {
        if (cep.charAt(5) == '-') {
            if (cep.length() != 9) {
                throw new IllegalArgumentException("The Cep must to have exacting 9 characters with '- '.");
            }
            if (!(haveJustNumbers(cep.substring(0, 5)) && haveJustNumbers(cep.substring(6, 9)))) {
                throw new IllegalArgumentException("The cep must have just numbers.");
            }
            return cep;
        }

        if (haveJustNumbers(cep)) {
                throw new IllegalArgumentException("The cep must have just numbers.");
        }
        if (cep.length() != 8) {
                throw new IllegalArgumentException("The Cep must to have exacting 8 characters.");
        }
        return cep.substring(0, 5) + "-" + cep.substring(5, 8);
    }

    static boolean  haveJustNumbers(String string){
        return string.matches("\\d+");
    }
}