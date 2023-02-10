package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;

public interface IProfileFragment {

    interface ProfileView extends BaseView {

    }

    interface ProfilePresenter extends BasePresenter<IProfileFragment.ProfileView> {

    }

}
