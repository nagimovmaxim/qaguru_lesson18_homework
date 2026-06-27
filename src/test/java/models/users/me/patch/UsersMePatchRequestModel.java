package models.users.me.patch;

public record UsersMePatchRequestModel(String username,
                                       String firstName,
                                       String lastName,
                                       String email) {
}
