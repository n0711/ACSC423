package com.n0711.acsc423.lab8;

import com.google.gson.annotations.SerializedName;

public class Post {
    @SerializedName("userId") public int userId;
    @SerializedName("id") public int id;
    @SerializedName("title") public String title;
    @SerializedName("body") public String body;
}
