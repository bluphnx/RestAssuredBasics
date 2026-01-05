package juneauMarshallpojo;

import org.apache.juneau.json.JsonSerializer;
import org.apache.juneau.xml.XmlSerializer;
import org.apache.juneau.html.HtmlSerializer;

public class serializationExample {

	public static void main(String[] args) {

		String[] sellerNames = { "abc", "def", "ghi" };

		ProductPojoClass obj = new ProductPojoClass("MacBook", "Blue", 102220, sellerNames);

		// Serialize pojo to JSON
		JsonSerializer serializer = JsonSerializer.DEFAULT_READABLE;
		String jsonString = serializer.serialize(obj);
		System.out.println(jsonString);

		// Serialize pojo to XML
		XmlSerializer xmlSerializer = XmlSerializer.DEFAULT_NS_SQ_READABLE;
		String xmlString = xmlSerializer.serialize(obj);
		System.out.println(xmlString);

		// Serialize pojo to HTML
		HtmlSerializer htmlSerializer = HtmlSerializer.DEFAULT_SQ_READABLE;
		String htmlString = htmlSerializer.serialize(obj);
		System.out.println(htmlString);

	}

}