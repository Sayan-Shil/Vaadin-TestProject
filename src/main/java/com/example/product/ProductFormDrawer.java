package com.example.product;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.orderedlayout.Scroller;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.theme.lumo.LumoUtility;
import jakarta.annotation.Nullable;

public class ProductFormDrawer extends Composite<VerticalLayout> {

    @FunctionalInterface
    public interface SaveCallBack{
        ProductDetails save(ProductDetails productDetails);
    }


    @FunctionalInterface
    interface ErrorCallback {
        void handleException(RuntimeException e);
    }

    private final ProductForm form;
    private final SaveCallBack saveCallBack;
    private final ErrorCallback errorCallback;

    ProductFormDrawer(SaveCallBack saveCallBack,ErrorCallback errorCallback) {
        var header = new H2("Product Details");
        form = new ProductForm();
        this.saveCallBack=saveCallBack;
        this.errorCallback=errorCallback;

        var saveButton = new Button("Save",event -> save());
        saveButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

        var layout= getContent();
        layout.add(header);
        layout.add(new Scroller(form));
        layout.add(saveButton);
        layout.setWidth("300px");
        setVisible(false);
        addClassName(LumoUtility.BoxShadow.MEDIUM);

    }
    public void setProductDetails(@Nullable ProductDetails productDetails) {
        form.setFormDataObject(productDetails);
        setVisible(productDetails != null);
    }
    private void save() {
        form.getFormDataObject().ifPresent(productDetails -> {
            try {
                var saved = saveCallBack.save(productDetails);
                form.setFormDataObject(saved);
            } catch (RuntimeException e) {
                errorCallback.handleException(e);
            }
        });
    }
}
