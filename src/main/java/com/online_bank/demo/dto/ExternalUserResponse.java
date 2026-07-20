package com.online_bank.demo.dto;

import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Builder
@Getter
public class ExternalUserResponse {

    List<ExternalUser> externalUserList;
}
