import java.io.*;
public class P {
  String read(String name) throws Exception {
    return new String(java.nio.file.Files.readAllBytes(new File("/data/" + name).toPath()));
  }
}
