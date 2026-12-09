package fakestoreapi;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor

//{
//	  "id": 0,
//	  "category": {
//	    "id": 0,
//	    "name": "string"
//	  },
//	  "name": "doggie",
//	  "photoUrls": [
//	    "string"
//	  ],
//	  "tags": [
//	    {
//	      "id": 0,
//	      "name": "string"
//	    }
//	  ],
//	  "status": "available"
//	}

public class Pet {
	
	private int id;
	private Category category;
	private String name;
	private List<String> photoUrls;
	private List<Tag> tags;
	private String status;
	
	
	
	@Builder
	@Data
	@AllArgsConstructor
	@NoArgsConstructor
	
	public static class Category{
		private int id;
		private String name;
	}
	
	@Builder
	@Data
	@AllArgsConstructor
	@NoArgsConstructor
	
	public static class Tag{
		private int id;
		private String name;
	}
	
	

	
}
