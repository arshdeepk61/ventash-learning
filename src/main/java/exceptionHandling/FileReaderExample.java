package exceptionHandling;

import java.io.*;

class FileReaderExample {

    void readFile() throws IOException {
        FileReader fr = new FileReader("test.txt");
        BufferedReader br = new BufferedReader(fr);

        System.out.println(br.readLine());

        br.close();
    }
}