// GitHubService.java
package com.example.co3_13;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface GitHubService {
    // This says: when someone calls 'getUserDetails', make a GET request to the URL
    // BASE_URL + "users/{username}"
    // The {username} part will be filled in by the @Path variable
    @GET("users/{username}")
    Call<GitHubUser> getUserDetails(@Path("username") String username);
    // 'Call<GitHubUser>' means the response will be converted into our GitHubUser object
}