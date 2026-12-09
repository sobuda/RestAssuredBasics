package fakestoreapi;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Users {
	
	private Address address;
	private int id;
	private String email;
	private String username;
	private String password;
	private Name name;
	private String phone;
	private int __v;
	
	
	@Builder
	@Data
	@AllArgsConstructor
	@NoArgsConstructor
	public static class Name{
		private String firstname;
		private String lastname;
	}
	
	@Builder
	@Data
	@AllArgsConstructor
	@NoArgsConstructor
	public static class Address{
		private Geolocation geolocation;
		private String city;
		private String street;
		private int number;
		private String zipcode;
		@Builder
		@Data
		@AllArgsConstructor
		@NoArgsConstructor
		public static class Geolocation{
			private String lat;
			@JsonProperty("long")
			private String longitude;
		}
	}
	
	

}
