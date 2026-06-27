package models.users.me.patch;

import models.users.UsersBaseTokenMessageModel;

import java.util.List;

public record UsersMePatchResponseTokenErrorModel(String detail, String code,
                                                  List<UsersBaseTokenMessageModel> messages) {
}
