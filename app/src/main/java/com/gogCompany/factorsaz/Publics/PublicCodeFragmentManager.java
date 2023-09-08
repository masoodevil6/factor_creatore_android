package com.gogCompany.factorsaz.Publics;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import java.util.ArrayList;
import java.util.List;

public class PublicCodeFragmentManager {

    FragmentManager fragmentManager;
    int ViewFragmentId;
    public PublicCodeFragmentManager(FragmentManager fragmentManager , int ViewFragmentId){
        this.ViewFragmentId = ViewFragmentId;
        this.fragmentManager = fragmentManager;
    }

    public void commitFragment(Fragment fragment){
        goCommitFragment(fragment , "" , true);
    }
    public void commitFragment(Fragment fragment , String titleBackStack){
        goCommitFragment(fragment , titleBackStack , true);
    }
    public void commitFragment(Fragment fragment , String titleBackStack , boolean replace){
        goCommitFragment(fragment , titleBackStack , replace);
    }


    protected void goCommitFragment(Fragment fragment , String titleBackStack , boolean replace){
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
        if (titleBackStack != null && !titleBackStack.equals("")){
            fragmentTransaction.addToBackStack(titleBackStack);
        }

        if (replace){
            fragmentTransaction.replace(ViewFragmentId , fragment);
        }
        else {
            fragmentTransaction.add(ViewFragmentId , fragment);
        }

        fragmentTransaction.commitAllowingStateLoss();
    }


    public void deleteBackStackFragment(String titleBackStack){
        for(int i = 0; i < fragmentManager.getBackStackEntryCount(); ++i) {
            FragmentManager.BackStackEntry backEntry = fragmentManager.getBackStackEntryAt(i);
            String tag = backEntry.getName();
            if (tag!=null && tag.equals(titleBackStack)){
                fragmentManager.popBackStack();
                //fragmentManager.beginTransaction().remove(fragmentManager.getFragments().get(i));
            }
        }
    }


    public void deleteAllBackStackFragments(){
        for(int i = 0; i < fragmentManager.getBackStackEntryCount(); ++i) {
            fragmentManager.popBackStack();
        }
    }




    public void deleteAllFragments(){
        List<Fragment> list = fragmentManager.getFragments();
        for(int i = 0; i < list.size(); ++i) {
            fragmentManager.beginTransaction().remove(list.get(i)).commit();
        }
    }
}
