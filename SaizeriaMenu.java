package original.saizeria;

import java.util.ArrayList;
import java.util.List;

public class SaizeriaMenu {

	private int orderCode;
	private String itemName;
	private int price;

	public int getOrderCode() {
		return orderCode;
	}

	public void setOrderCode(int orderCode) {
		this.orderCode = orderCode;
	}

	public String getItemName() {
		return itemName;
	}

	public void setItemName(String itemName) {
		this.itemName = itemName;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	//	以下はコンストラクタ。ここのclassなのでthisをつける。　
	public SaizeriaMenu(int orderCode, String itemName, int price) {
		this.orderCode = orderCode;
		this.itemName = itemName;
		this.price = price;

	}

//	csvで読み込んだデータがStringだけなので、<String> stringListとなっている
	public static List<SaizeriaMenu> convertToMenuList(List<String> stringList) {

//		ここで、SaizeriaMenu型の箱を準備しておく
		List<SaizeriaMenu> menuList2 = new ArrayList<>();
		
//		下のfor文の中で、falseになったときにcontinueされるように、最初はtrueにしている。
		boolean isFirstLine = true;

//		中身がよくわからない箱に、一旦nullを入れて設定しておく。※nullには｛｝はつけたらいけない。
		String[] stringList2 = null;

		
		for (String line : stringList) {
			
//			ここでscvファイルの1行目を飛ばしている		
			if(isFirstLine) {
				isFirstLine = false;
				continue;
			}
					
// 1行づつカンマで区切っている（3列になるように）
			String[] parts = line.split(",");

// 1列目から3列目を、partsに代入している。			
// 1列目と3列目は、intに変換している。
			int orderCode = Integer.parseInt(parts[0]);
			String name = parts[1];
			int price = Integer.parseInt(parts[2]);

//	上の3列の情報を、itemに代入する
			SaizeriaMenu item = new SaizeriaMenu(orderCode, name, price);

//	itemがmenuList2に入る		
			menuList2.add(item);

		}
//	nuList2がreturnされる
		return menuList2;

	}

}
