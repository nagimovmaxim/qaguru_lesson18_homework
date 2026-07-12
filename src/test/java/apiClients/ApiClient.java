package apiClients;

import apiClients.auth.AuthLogoutPostApiClient;
import apiClients.auth.AuthTokenPostApiClient;
import apiClients.clubs.*;
import apiClients.users.UsersMePatchApiClient;
import apiClients.users.UsersRegisterPostApiClient;

public class ApiClient {
    public final AuthLogoutPostApiClient logout = new AuthLogoutPostApiClient();
    public final AuthTokenPostApiClient login = new AuthTokenPostApiClient();
    public final ClubsGetApiClient getClubs = new ClubsGetApiClient();
    public final ClubsIdDeleteApiClient delClub = new ClubsIdDeleteApiClient();
    public final ClubsIdGetApiClient getClub = new ClubsIdGetApiClient();
    public final ClubsIdPatchApiClient editClub = new ClubsIdPatchApiClient();
    public final ClubsPostApiClient addClub = new ClubsPostApiClient();
    public final UsersMePatchApiClient editUser = new UsersMePatchApiClient();
    public final UsersRegisterPostApiClient regUser = new UsersRegisterPostApiClient();
}
