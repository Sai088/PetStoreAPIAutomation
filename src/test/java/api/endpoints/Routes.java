package api.endpoints;


/*
 * Swagger URL: https://petstore.swagger.io
 * 
 * Create user(POST): https://petstore.swagger.io/v2/user
 * Get user{GET): https://petstore.swagger.io/v2/user/{username}
 * Update user(PUT): https://petstore.swagger.io/v2/user/{username}
 * delete user(DELETE): https://petstore.swagger.io/v2/user/{username}
 */
public class Routes {
	
	public static final String base_URL = "https://petstore.swagger.io/v2";
	
	//User module
	
	public static String post_url = base_URL+"/user";
	public static String get_url = base_URL+"/user/{username}";
	public static String put_url = base_URL+"/user/{username}";
	public static String delete_url = base_URL+"/user/{username}";
	
	//Store module
	
	//Pet Module
	
	
	

}
