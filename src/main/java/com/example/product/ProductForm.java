package com.example.product;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.textfield.BigDecimalField;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import jakarta.annotation.Nullable;

import java.util.Optional;

public class ProductForm extends Composite<FormLayout> {

    private final Binder<ProductDetails> binder;
    ProductForm(){
        //Create Component
        var nameField = new TextField("Name");
        var descriptionField = new TextArea("Description");
        var categoryField = new TextField("Category");
        var brandField = new TextField("Brand");
        var skuField = new TextField("SKU");
        var releaseDateField = new DatePicker("Release Date");
        var priceField = new BigDecimalField("Price");
        var discountField = new BigDecimalField("Discount");

        //Layout Form
        var layout = getContent();
        layout.add(nameField);
        layout.add(descriptionField);
        layout.add(categoryField);
        layout.add(brandField);
        layout.add(skuField);
        layout.add(releaseDateField);
        layout.add(priceField);
        layout.add(discountField);

        // Bind Fields
        binder = new Binder<>();
        binder.forField(nameField)
                .asRequired("Enter Name")
                .bind(ProductDetails::getName,
                        ProductDetails::setName);
        binder.forField(descriptionField)
                .asRequired("Enter Description")
                .bind(ProductDetails::getDescription,
                        ProductDetails::setDescription);
        binder.forField(categoryField)
                .asRequired("Enter Category")
                .bind(ProductDetails::getCategory,
                        ProductDetails::setCategory);
        binder.forField(brandField)
                .asRequired("Enter Brand")
                .bind(ProductDetails::getBrand,
                        ProductDetails::setBrand);
        binder.forField(skuField)
                .asRequired("Enter SKU")
                .bind(ProductDetails::getSku,
                        ProductDetails::setSku);
        binder.forField(releaseDateField)
                .asRequired("Enter Release Date")
                .bind(ProductDetails::getReleaseDate,
                        ProductDetails::setReleaseDate);
        binder.forField(priceField)
                .asRequired("Enter Price")
                .bind(ProductDetails::getPrice,
                        ProductDetails::setPrice);
        binder.forField(discountField)
                .asRequired("Enter Discount")
                .bind(ProductDetails::getDiscount,
                        ProductDetails::setDiscount);




    }
    public void setFormDataObject(@Nullable ProductDetails productDetails) {
        binder.setBean(productDetails);
    }
    public Optional<ProductDetails> getFormDataObject() {
        if (binder.getBean() == null) {
            throw new IllegalStateException("No form data object");
        }
        if (binder.validate().isOk()) {
            return Optional.of(binder.getBean());
        } else {
            return Optional.empty();
        }
    }
}
