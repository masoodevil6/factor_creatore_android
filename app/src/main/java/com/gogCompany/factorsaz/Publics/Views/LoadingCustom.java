package com.gogCompany.factorsaz.Publics.Views;

import android.content.Context;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;

import com.gogCompany.factorsaz.R;

public class LoadingCustom {

    Animation animationShowCenter , animationShowSurrounding;
    ImageView doteOne , doteTwo , doteThree , doteFour , doteFive;

    public LoadingCustom(Context context , View view){

        animationShowSurrounding = AnimationUtils.loadAnimation(context , R.anim.anim_dote_loading_surrounding);
        animationShowCenter = AnimationUtils.loadAnimation(context , R.anim.anim_dote_loading_center);

        doteOne = (ImageView) view.findViewById(R.id.imageView_layoutLoadingData_doteOne);
        doteTwo = (ImageView) view.findViewById(R.id.imageView_layoutLoadingData_doteTwo);
        doteThree = (ImageView) view.findViewById(R.id.imageView_layoutLoadingData_doteThree);
        doteFour = (ImageView) view.findViewById(R.id.imageView_layoutLoadingData_doteFour);
        doteFive = (ImageView) view.findViewById(R.id.imageView_layoutLoadingData_doteFive);

    }

    public void showLoadingLayout(){

        //animationShowSurrounding.setRepeatCount(Animation.INFINITE);

        doteOne.setAnimation(animationShowSurrounding);
        doteThree.setAnimation(animationShowSurrounding);
        doteFive.setAnimation(animationShowSurrounding);
        animationShowSurrounding.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {

            }

            @Override
            public void onAnimationEnd(Animation animation) {
                doteOne.startAnimation(animationShowSurrounding);
                doteThree.setAnimation(animationShowSurrounding);
                doteFive.setAnimation(animationShowSurrounding);
            }

            @Override
            public void onAnimationRepeat(Animation animation) {

            }
        });

        doteTwo.setAnimation(animationShowCenter);
        doteFour.setAnimation(animationShowCenter);
        animationShowCenter.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {

            }

            @Override
            public void onAnimationEnd(Animation animation) {
                doteTwo.startAnimation(animationShowCenter);
                doteFour.startAnimation(animationShowCenter);
            }

            @Override
            public void onAnimationRepeat(Animation animation) {

            }
        });

    }

    public void cancelAnimationLoading(){
        animationShowSurrounding.cancel();
        animationShowCenter.cancel();
    }
}
