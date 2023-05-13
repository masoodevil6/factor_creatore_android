package Retrofit.Context;

import android.content.Context;
import android.content.SharedPreferences;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.IOException;


import Public.Variables;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.converter.scalars.ScalarsConverterFactory;

public class ApiClient {

    private static Retrofit apiClient;
    private ApiClient(){

    }

    private static OkHttpClient getDataLoginForRequest(Context context){

        return new OkHttpClient.Builder()
                .addInterceptor(new Interceptor() {
                    @Override
                    public Response intercept(Chain chain) throws IOException {

                        if (chain.request().method().equals("POST")){
                            Request oldRequest = chain.request();
                            Request.Builder newRequest = oldRequest.newBuilder();

                            SharedPreferences sharedPreferences = context.getSharedPreferences("userDataLogin" , Context.MODE_PRIVATE);
                            String email = sharedPreferences.getString("inputLogin" , "");
                            String token = sharedPreferences.getString("clientToken" , "");

                            newRequest.addHeader("inputLogin" , email);
                            newRequest.addHeader("Authorization" ,"Bearer " +  token);
                            newRequest.addHeader("Accept" ,"application/json");

                            newRequest.method(oldRequest.method(),oldRequest.body());

                            return chain.proceed(newRequest.build());
                        }

                        return chain.proceed(chain.request().newBuilder().build());
                    }
                })
                .build();
    }

    public static Retrofit getApiClient(Context context){
        if (apiClient == null){
            Gson gson = new GsonBuilder()
                    .setLenient()
                    .create();

            apiClient = new Retrofit.Builder()
                    .baseUrl(Variables.WebApi)
                    .addConverterFactory(ScalarsConverterFactory.create())
                    .addConverterFactory(GsonConverterFactory.create(gson))
                    .client(getDataLoginForRequest(context))
                    .build();
        }
        return apiClient;
    }

}
