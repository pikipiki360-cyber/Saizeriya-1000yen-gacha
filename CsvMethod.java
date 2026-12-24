package original.common;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CsvMethod {

	public List<String> loadCsv() throws IOException {
		
//		ここはインスタンスを生成している
		List<String> stringList = new ArrayList<String>();
		
//		ここから下は、Javaまとめに書いてあることをそのまま写している
		String rec;

		FileReader fr = new FileReader("saizeria.csv");

		BufferedReader br = new BufferedReader(fr);

		while ((rec = br.readLine()) != null) {
			stringList.add(rec);							
		}
		br.close();
		return stringList;
		
		
	}

}
