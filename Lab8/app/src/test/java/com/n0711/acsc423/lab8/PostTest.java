package com.n0711.acsc423.lab8;

import com.google.gson.Gson;
import org.junit.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.Assert.assertEquals;

public class PostTest {
    private final Gson gson = new Gson();

    @Test
    public void parsesSinglePost() {
        Post post = gson.fromJson(
                "{\"userId\":2,\"id\":1,\"title\":\"Example\",\"body\":\"Hello\"}", Post.class);
        assertEquals(2, post.userId);
        assertEquals(1, post.id);
        assertEquals("Example", post.title);
        assertEquals("Hello", post.body);
    }

    @Test
    public void parsesPostArrayInOrder() {
        List<Post> posts = Arrays.asList(gson.fromJson(
                "[{\"id\":1,\"title\":\"First\"},{\"id\":2,\"title\":\"Second\"}]", Post[].class));
        assertEquals(2, posts.size());
        assertEquals("First", posts.get(0).title);
        assertEquals("Second", posts.get(1).title);
    }

    @Test
    public void parsesEmptyArray() {
        assertEquals(0, gson.fromJson("[]", Post[].class).length);
    }
}
