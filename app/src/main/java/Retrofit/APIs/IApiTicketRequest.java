package Retrofit.APIs;

import java.util.List;

import Retrofit.Models.Tickets.DataTicketModel;
import Retrofit.Models.Tickets.InfoTicketModel;
import Retrofit.Models.Tickets.TicketCategoryModel;
import Retrofit.Models.Tickets.TicketModel;
import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

public interface IApiTicketRequest {

    @FormUrlEncoded
    @POST("user/tickets/send")
    Call<Integer> sendTicket(@Field("ticketCategoryId") long ticketCategoryId , @Field("ticketFolderId") long ticketFolderId , @Field("title") String title , @Field("text") String text  );

    @FormUrlEncoded
    @POST("user/tickets/form-send")
    Call<DataTicketModel> formSend(@Field("ticketFolderId") long ticketFolderId);

    @POST("user/tickets/list")
    Call<List<TicketModel>> listTickets();

    @FormUrlEncoded
    @POST("user/tickets/info-ticket-selected")
    Call<InfoTicketModel> infoTicketSelected(@Field("ticketFolderId") long ticketFolderId);

}
