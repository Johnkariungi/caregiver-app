package com.twilio.example;

import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;

public class ExamplePristineHealth {
    // Find your Account Sid and Token at console.twilio.com
  public static final String ACCOUNT_SID = "AC78716ee68e453c1644ae7f7f70ed7fff";
  public static final String AUTH_TOKEN = "48d631d0f68ba0656c912c292a05e3e2";

  public static void main(String[] args) {
    Twilio.init(ACCOUNT_SID, AUTH_TOKEN);

    Message message = Message
      .creator(
        new PhoneNumber("+188443342757"),
        new PhoneNumber("+12065716983"),
        "This is the ship that made the Kessel Run in fourteen parsecs?"
      )
      .create();

    System.out.println(message.getSid());
  }
}
