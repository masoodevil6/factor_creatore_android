package com.gogCompany.factorsaz.Publics.Views;

import java.util.List;

import Retrofit.Models.Subscribes.SubscribesModel;

public interface IPublicCallBackResponse<D> {
    void onGetData(List<D> data , boolean existNextPage);
    void onGetError(String msgError);
    void onErrorUnauthenticated (String errorMsg);
}
