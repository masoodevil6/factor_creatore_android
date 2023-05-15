package Retrofit.Context;

import android.content.Context;

import Retrofit.APIs.IApiCafeBazaarPaymentRequest;
import Retrofit.APIs.IApiClientCafeBazaarPurchaseRequest;
import Retrofit.APIs.IApiClientMessageRequest;
import Retrofit.APIs.IApiClientOrderRequest;
import Retrofit.APIs.IApiClientRequest;
import Retrofit.APIs.IApiCommentRequest;
import Retrofit.APIs.IApiFactorRequest;
import Retrofit.APIs.IApiFormRequest;
import Retrofit.APIs.IApiLoginRequest;
import Retrofit.APIs.IApiOrderRequest;
import Retrofit.APIs.IApiPublicRequest;
import Retrofit.APIs.IApiSubscribeRequest;
import Retrofit.APIs.IApiTicketRequest;
import Room.Repositories.FactorRepository;
import retrofit2.Retrofit;

public class NetworkContext {

    private static Retrofit _retrofit;
    private static IApiClientMessageRequest _apiClientMessageRequest;
    private static IApiClientOrderRequest _apiClientOrderRequest;
    private static IApiOrderRequest _apiOrderRequest;
    private static IApiFactorRequest _apiFactorRequest;
    private static IApiFormRequest _apiFormRequest;
    private static IApiLoginRequest _apiLoginRequest;
    private static IApiPublicRequest _apiPublicRequest;
    private static IApiClientRequest _apiClientRequest;
    private static IApiSubscribeRequest _apiSubscribeRequest;
    private static IApiCommentRequest _apiCommentRequest;
    private static IApiTicketRequest _apiTicketRequest;
    private static IApiCafeBazaarPaymentRequest _apiCafeBazaarPaymentRequest;
    private static IApiClientCafeBazaarPurchaseRequest _apiClientCafeBazaarPurchaseRequest;


    public static IApiClientMessageRequest ApiClientMessageRequest(Context context){
        if (_apiClientMessageRequest == null)
        {
            _apiClientMessageRequest = getRetrofit(context).create(IApiClientMessageRequest.class);
        }
        return _apiClientMessageRequest;
    }

    public static IApiClientOrderRequest ApiClientOrderRequest(Context context){
        if (_apiClientOrderRequest == null)
        {
            _apiClientOrderRequest = getRetrofit(context).create(IApiClientOrderRequest.class);
        }
        return _apiClientOrderRequest;
    }

    public static IApiOrderRequest ApiOrderRequest(Context context){
        if (_apiOrderRequest == null)
        {
            _apiOrderRequest = getRetrofit(context).create(IApiOrderRequest.class);
        }
        return _apiOrderRequest;
    }

    public static IApiFactorRequest ApiFactorRequest(Context context){
        if (_apiFactorRequest == null)
        {
            _apiFactorRequest = getRetrofit(context).create(IApiFactorRequest.class);
        }
        return _apiFactorRequest;
    }

    public static IApiFormRequest ApiFormRequest(Context context){
        if (_apiFormRequest == null)
        {
            _apiFormRequest = getRetrofit(context).create(IApiFormRequest.class);
        }
        return _apiFormRequest;
    }

    public static IApiLoginRequest ApiLoginRequest(Context context){
        if (_apiLoginRequest == null)
        {
            _apiLoginRequest = getRetrofit(context).create(IApiLoginRequest.class);
        }
        return _apiLoginRequest;
    }

    public static IApiPublicRequest ApiPublicRequest(Context context){
        if (_apiPublicRequest == null)
        {
            _apiPublicRequest = getRetrofit(context).create(IApiPublicRequest.class);
        }
        return _apiPublicRequest;
    }

    public static IApiClientRequest ApiClientRequest(Context context){
        if (_apiClientRequest == null)
        {
            _apiClientRequest = getRetrofit(context).create(IApiClientRequest.class);
        }
        return _apiClientRequest;
    }

    public static IApiSubscribeRequest ApiSubscribeRequest(Context context){
        if (_apiSubscribeRequest == null)
        {
            _apiSubscribeRequest = getRetrofit(context).create(IApiSubscribeRequest.class);
        }
        return _apiSubscribeRequest;
    }

    public static IApiCommentRequest ApiCommentRequest(Context context){
        if (_apiCommentRequest == null)
        {
            _apiCommentRequest = getRetrofit(context).create(IApiCommentRequest.class);
        }
        return _apiCommentRequest;
    }

    public static IApiTicketRequest ApiTicketRequest(Context context){
        if (_apiTicketRequest == null)
        {
            _apiTicketRequest = getRetrofit(context).create(IApiTicketRequest.class);
        }
        return _apiTicketRequest;
    }

    public static IApiCafeBazaarPaymentRequest ApiCafeBazaarPaymentRequest(Context context){
        if (_apiCafeBazaarPaymentRequest == null)
        {
            _apiCafeBazaarPaymentRequest = getRetrofit(context).create(IApiCafeBazaarPaymentRequest.class);
        }
        return _apiCafeBazaarPaymentRequest;
    }

    public static IApiClientCafeBazaarPurchaseRequest ApiClientCafeBazaarPurchaseRequest(Context context){
        if (_apiClientCafeBazaarPurchaseRequest == null)
        {
            _apiClientCafeBazaarPurchaseRequest = getRetrofit(context).create(IApiClientCafeBazaarPurchaseRequest.class);
        }
        return _apiClientCafeBazaarPurchaseRequest;
    }

    //// ---------------------------------------------------
    private static Retrofit getRetrofit(Context context){
        if (_retrofit == null)
        {
            _retrofit = ApiClient.getApiClient(context);
        }
        return _retrofit;
    }
}
