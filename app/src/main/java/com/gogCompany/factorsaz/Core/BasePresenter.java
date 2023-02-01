package com.gogCompany.factorsaz.Core;

public interface BasePresenter<V extends BaseView> {
    void onAttach(V view);
    void onDetach();
}
