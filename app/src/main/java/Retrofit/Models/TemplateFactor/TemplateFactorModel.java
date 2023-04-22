package Retrofit.Models.TemplateFactor;

import java.util.List;

public class TemplateFactorModel {

    private String description;
    private long form_id;
    private String size;

    private String store_name = "";
    private String store_phone = "";
    private String store_address = "";

    private String customer_name = "";
    private String customer_phone = "";
    private String customer_address = "";

    private List<TemplateProductsFactorModel> products;

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public long getForm_id() {
        return form_id;
    }

    public void setForm_id(long form_id) {
        this.form_id = form_id;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getStore_name() {
        return store_name;
    }

    public void setStore_name(String store_name) {
        this.store_name = store_name;
    }

    public String getStore_phone() {
        return store_phone;
    }

    public void setStore_phone(String store_phone) {
        this.store_phone = store_phone;
    }

    public String getStore_address() {
        return store_address;
    }

    public void setStore_address(String store_address) {
        this.store_address = store_address;
    }

    public String getCustomer_name() {
        return customer_name;
    }

    public void setCustomer_name(String customer_name) {
        this.customer_name = customer_name;
    }

    public String getCustomer_phone() {
        return customer_phone;
    }

    public void setCustomer_phone(String customer_phone) {
        this.customer_phone = customer_phone;
    }

    public String getCustomer_address() {
        return customer_address;
    }

    public void setCustomer_address(String customer_address) {
        this.customer_address = customer_address;
    }

    public List<TemplateProductsFactorModel> getProducts() {
        return products;
    }

    public void setProducts(List<TemplateProductsFactorModel> products) {
        this.products = products;
    }
}
