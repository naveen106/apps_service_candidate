package com.koinworx.candidate.helper;

import lombok.Data;

@Data
public class SuccessResponse <T>{
  T responseValue;
  String responseMessage;
}
