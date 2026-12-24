package original.saizeria;

import java.io.IOException;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

import original.common.CsvMethod;

public class SaizeriaMain {

	public static void main(String[] args) throws IOException {

		Scanner sc = new Scanner(System.in);

		CsvMethod csvMethod = new CsvMethod();
	
		List<String> stringList = csvMethod.loadCsv();
	
//		これのmenuListが戻ってくるようにしている
		List<SaizeriaMenu> menuList = SaizeriaMenu.convertToMenuList(stringList);

		int maxBudget = 1000;
		
		
		while (true) {

			System.out.println("\n-----------------------------");
			System.out.println("操作したい内容を選んで下さい");
			System.out.print("1.商品一覧を表示 2.ガチャを回す 3.設定 4.終了 :");

			int s = sc.nextInt();

			switch (s) {
			case 1:
				//			CsvMethod csvMethod = new CsvMethod(); 
				//			
				//			List<String> stringList = csvMethod.loadCsv();
				//			
				//			List<SaizeriaMenu> menuList = SaizeriaMenu.convertToMenuList(stringList);
				//			
				displayMenu(menuList);
				break;

			case 2:
//				System.out.println("\n************ガチャ結果************");
//
//				int totalPrice = 0;
//				int count = 1;
//
//				while (true) {
//
//					int remainingBudget = maxBudget - totalPrice;
//
//					boolean canBuyAny = false;
//
//					for (SaizeriaMenu m : menuList) {
//						if (m.getPrice() <= remainingBudget) {
//
//							canBuyAny = true;
//							break;
//						}
//					}
//
//					if (!canBuyAny) {
//						break;
//					}
//
//					SaizeriaMenu item = getRandomMenu(menuList);
//
//					if (item == null) {
//						break;
//					}
//
//					int price = item.getPrice();
//
//					if (totalPrice + price > maxBudget) {
//
//						continue;
//					}
//
//					totalPrice += price;
//
//					System.out.println(
//							"(" + count + ")" + item.getOrderCode() + ":" + item.getItemName() + "(" + price + "円");
//
//					count++;
//
//				}
//
//				System.out.println("合計金額：" + totalPrice + "円");
//				System.out.println("********************************");
				
//				初期値が1000円のままで、計算されている（予算とメニュー）
				runGacha(maxBudget,menuList);
				break;

			case 3:
				System.out.println();
				System.out.println("【設定内容】");
				System.out.println("設定したい金額を入力してください");
				
				
			try {	
				
				int newBudget = sc.nextInt();
				
				if(newBudget > 0) {
					
					maxBudget = newBudget;
					
					System.out.println("上限金額を " + maxBudget + "円に変更しました！");
					
					runGacha(maxBudget,menuList);
					
				}else {
			
					System.out.println("0より大きい金額を入力してください。キャンセルします");
				}
				
			}catch(java.util.InputMismatchException e) {
				System.out.println("エラー：数字で入力してください。キャンセルします");
				sc.next();
			}	
				
				break;

			case 4:
				System.out.println("★★4.終了です★★");
				sc.close();
				return;

			default:
				System.out.println("1〜4の番号から選んでください。");
				break;
			}

		}

	}

	
	
	public static void runGacha(int budget, List<SaizeriaMenu>menuList) {
		
	
	System.out.println("\n************ガチャ結果************");
	
					int totalPrice = 0;
					int count = 1;
	
					while (true) {
	
						int remainingBudget = budget - totalPrice;
	
						boolean canBuyAny = false;
	
						for (SaizeriaMenu m : menuList) {
							if (m.getPrice() <= remainingBudget) {
	
								canBuyAny = true;
								break;
							}
						}
	
						if (!canBuyAny) {
							break;
						}
	
						SaizeriaMenu item = getRandomMenu(menuList);
	
						if (item == null) {
							break;
						}
	
						int price = item.getPrice();
	
						if (totalPrice + price > budget) {
	
							continue;
						}
	
						totalPrice += price;
	
						System.out.println(
								"(" + count + ")" + item.getOrderCode() + ":" + item.getItemName() + "(" + price + "円");
	
						count++;
	
					}
	
					System.out.println("合計金額：" + totalPrice + "円");
					System.out.println("********************************");
	
	}
	
	
	
	
	public static void displayMenu(List<SaizeriaMenu> menuList) {

		for (SaizeriaMenu item : menuList) {

			int code = item.getOrderCode();
			String name = item.getItemName();
			int price = item.getPrice();

			System.out.println("番号：" + code + "/ メニュー名：" + name + "/ 価格：" + price + "円");

		}

	}

	public static SaizeriaMenu getRandomMenu(List<SaizeriaMenu> menuList) {

		if (menuList == null || menuList.isEmpty()) {
			return null;
		}

		Random random = new Random();

		int index = random.nextInt(menuList.size());

		return menuList.get(index);

	}
}
