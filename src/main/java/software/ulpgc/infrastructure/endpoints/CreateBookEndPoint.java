package software.ulpgc.infrastructure.endpoints;

import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.application.usecases.CreateBookUseCase;

public class CreateBookEndPoint implements Handler {
    private final CreateBookUseCase useCase;
    private final Gson gson = new Gson();

    public CreateBookEndPoint(CreateBookUseCase useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Context context) {
        BookRequest request;
        try {
            request = gson.fromJson(context.body(), BookRequest.class);
        } catch (JsonParseException e) {
            JsonResponse.error(context, 400, "Body is not valid JSON");
            return;
        }
        if (request == null) {
            JsonResponse.error(context, 400, "Body is required");
            return;
        }

        try {
            JsonResponse.send(context, 201, useCase.execute(request.title(), request.author(), request.year()));
        } catch (IllegalArgumentException e) {
            JsonResponse.error(context, 400, e.getMessage());
        }
    }
}