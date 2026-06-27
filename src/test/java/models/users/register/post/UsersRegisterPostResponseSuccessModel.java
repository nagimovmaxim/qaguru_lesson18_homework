package models.users.register.post;

public record UsersRegisterPostResponseSuccessModel(Integer id,
                                                    String username,
                                                    String firstName,
                                                    String lastName,
                                                    String email,
                                                    String remoteAddr) {
}
