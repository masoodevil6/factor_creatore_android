package Retrofit.Models;

import android.os.Parcel;
import android.os.Parcelable;

import java.io.Serializable;

import okhttp3.ResponseBody;

public class DownloadModel implements Serializable {

    public DownloadModel(){
    }
    private String resNum;

    private int progress;
    private int currentFileSize;
    private int totalFileSize;

    public String getResNum() {
        return resNum;
    }

    public void setResNum(String resNum) {
        this.resNum = resNum;
    }

    public int getProgress() {
        return progress;
    }
    public void setProgress(int progress) {
        this.progress = progress;
    }
    public int getCurrentFileSize() {
        return currentFileSize;
    }
    public void setCurrentFileSize(int currentFileSize) {
        this.currentFileSize = currentFileSize;
    }
    public int getTotalFileSize() {
        return totalFileSize;
    }
    public void setTotalFileSize(int totalFileSize) {
        this.totalFileSize = totalFileSize;
    }


}
