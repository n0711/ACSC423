package com.n0711.acsc423.lab8;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.WindowInsets;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import org.json.JSONArray;
import org.json.JSONObject;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class MainActivity extends Activity {
    private static final String ENDPOINT = "https://jsonplaceholder.typicode.com/posts";
    private static final String REQUEST_TAG = "lab8";
    private final Gson gson = new Gson();
    private RequestQueue requestQueue;
    private PostsAdapter adapter;
    private TextView title, body, status;
    private View singlePost;
    private RecyclerView recyclerView;
    private boolean showAll;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        View root = findViewById(R.id.root);
        root.setOnApplyWindowInsetsListener((view, insets) -> {
            if (Build.VERSION.SDK_INT >= 30) {
                android.graphics.Insets bars = insets.getInsets(
                        WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
                view.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            } else {
                view.setPadding(insets.getSystemWindowInsetLeft(), insets.getSystemWindowInsetTop(),
                        insets.getSystemWindowInsetRight(), insets.getSystemWindowInsetBottom());
            }
            return insets;
        });
        root.requestApplyInsets();

        title = findViewById(R.id.title);
        body = findViewById(R.id.body);
        status = findViewById(R.id.status);
        singlePost = findViewById(R.id.single_post);
        recyclerView = findViewById(R.id.posts);
        adapter = new PostsAdapter();
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        requestQueue = Volley.newRequestQueue(getApplicationContext());
        findViewById(R.id.first_button).setOnClickListener(v -> load(false));
        findViewById(R.id.all_button).setOnClickListener(v -> load(true));
        load(savedInstanceState != null && savedInstanceState.getBoolean("showAll"));
    }

    private void load(boolean all) {
        requestQueue.cancelAll(REQUEST_TAG);
        showAll = all;
        status.setText(R.string.loading);
        singlePost.setVisibility(all ? View.GONE : View.VISIBLE);
        recyclerView.setVisibility(all ? View.VISIBLE : View.GONE);
        title.setText("");
        body.setText("");
        adapter.setPosts(Collections.emptyList());

        if (all) {
            fetchAllPosts();
        } else {
            fetchFirstPost();
        }
    }

    private void fetchFirstPost() {
        Response.Listener<JSONObject> onPostLoaded = response -> {
            try {
                Post post = gson.fromJson(response.toString(), Post.class);
                if (post == null) {
                    showError();
                    return;
                }
                title.setText(post.title);
                body.setText(post.body);
                status.setText(R.string.first_post_loaded);
            } catch (JsonParseException error) {
                showError();
            }
        };
        JsonObjectRequest request = new JsonObjectRequest(Request.Method.GET,
                ENDPOINT + "/1", null, onPostLoaded, error -> showError());
        request.setTag(REQUEST_TAG);
        requestQueue.add(request);
    }

    private void fetchAllPosts() {
        Response.Listener<JSONArray> onPostsLoaded = response -> {
            try {
                List<Post> posts = Arrays.asList(gson.fromJson(response.toString(), Post[].class));
                adapter.setPosts(posts);
                status.setText(getString(R.string.posts_loaded, posts.size()));
            } catch (JsonParseException error) {
                showError();
            }
        };
        JsonArrayRequest request = new JsonArrayRequest(Request.Method.GET,
                ENDPOINT, null, onPostsLoaded, error -> showError());
        request.setTag(REQUEST_TAG);
        requestQueue.add(request);
    }

    private void showError() {
        status.setText(R.string.load_error);
        Toast.makeText(this, R.string.load_error, Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        outState.putBoolean("showAll", showAll);
        super.onSaveInstanceState(outState);
    }

    @Override
    protected void onDestroy() {
        if (requestQueue != null) {
            requestQueue.cancelAll(REQUEST_TAG);
            requestQueue.stop();
        }
        super.onDestroy();
    }
}
