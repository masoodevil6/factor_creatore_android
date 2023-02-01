package Retrofit.Models.TemplateFactor;

public class TemplateDataFactor {

    private TemplateFactorModel factor_template;
    private String logo;
    private String mohr;

    public TemplateFactorModel getFactor_template() {
        return factor_template;
    }

    public void setFactor_template(TemplateFactorModel factor_template) {
        this.factor_template = factor_template;
    }

    public String getLogo() {
        return logo;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public String getMohr() {
        return mohr;
    }

    public void setMohr(String mohr) {
        this.mohr = mohr;
    }
}
