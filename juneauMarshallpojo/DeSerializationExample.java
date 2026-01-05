package juneauMarshallpojo;

import org.apache.juneau.json.JsonParser;

public class DeSerializationExample {

	public static void main(String[] args) {

		JsonParser parser = JsonParser.DEFAULT;
		String jsonString = "{\r\n" + "	\"color\": \"Blue\",\r\n" + "	\"name\": \"MacBook\",\r\n"
				+ "	\"price\": 102220,\r\n" + "	\"sellerName\": [\r\n" + "		\"abc\",\r\n" + "		\"def\",\r\n"
				+ "		\"ghi\"\r\n" + "	]\r\n" + "}";
		ProductPojoClass obj = parser.parse(jsonString, ProductPojoClass.class);
		System.out.println("Name: " + obj.getName());
		System.out.println("Color: " + obj.getColor());
		System.out.println("Price: " + obj.getPrice());
		System.out.print("Seller Names: ");
		for (String seller : obj.getSellerName()) {
			System.out.print(seller + " ");
		}
		System.out.println("");
		System.out.println("Object: " + obj.toString());

	}

}
