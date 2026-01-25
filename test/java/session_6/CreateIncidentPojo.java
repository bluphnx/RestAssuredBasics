package session_6;

public class CreateIncidentPojo {

	
	// as per pojo definition , we need to create the variable with private modifier; 
	
	// can we create with public modifier?
	// yes but best practice is to use private modifier and assign value to variable using setter methods
	
	// in what scenarios we should use pojo classes?
	// for all post, put, patch methods we use pojo serialization to assign values since the json will be very large and
	// we have to assign vales using serialization
	
	// 
	
	private String description;
	private String short_description;
	private String category;
	
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getShort_description() {
		return short_description;
	}
	public void setShort_description(String short_description) {
		this.short_description = short_description;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	
	@Override
	public String toString() {
		return "CreateIncidentPojo [description=" + description + ", short_description=" + short_description
				+ ", category=" + category + ", getDescription()=" + getDescription() + ", getShort_description()="
				+ getShort_description() + ", getCategory()=" + getCategory() + ", getClass()=" + getClass()
				+ ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
	}
	
	
	
}
