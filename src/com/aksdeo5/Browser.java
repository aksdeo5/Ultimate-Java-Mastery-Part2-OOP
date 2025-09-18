package com.aksdeo5;

public class Browser {

  public void navigate(String url) {
    String ip = getIpAddress(url);
    String html = sendHttpRequest(ip);

    System.out.println(html);
  }

  private String getIpAddress(String url) {
    return "127.0.0.1";
  }

  private String sendHttpRequest(String ip) {
    return "<html></html>";
  }

}
