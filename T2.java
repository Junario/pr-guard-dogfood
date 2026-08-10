import javax.net.ssl.*;
public class T2 {
  void init() throws Exception {
    SSLContext c = SSLContext.getInstance("TLS");
    c.init(null, new TrustManager[]{ new X509TrustManager() {
      public void checkClientTrusted(java.security.cert.X509Certificate[] x, String s) {}
      public void checkServerTrusted(java.security.cert.X509Certificate[] x, String s) {}
      public java.security.cert.X509Certificate[] getAcceptedIssuers() { return null; }
    }}, null);
  }
}
