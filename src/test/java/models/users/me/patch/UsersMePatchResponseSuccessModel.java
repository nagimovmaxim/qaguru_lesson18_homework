package models.users.me.patch;

public record UsersMePatchResponseSuccessModel(Integer id,
                                               String username,
                                               String firstName,
                                               String lastName,
                                               String email,
                                               String remoteAddr) {
}
