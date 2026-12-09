package software.ulpgc.infrastructure.endpoints;

import com.google.gson.Gson;
import io.javalin.http.Context;

import java.util.Map;

public class JsonResponse {
    private static final Gson gson = new Gson();

    public static void send(Context context, int status, Object body) {
        context.status(status);
        context.contentType("application/json");
        context.result(gson.toJson(body));
    }

    public static void error(Context context, int status, String message) {
        send(context, status, Map.of("error", message));
    }
}
