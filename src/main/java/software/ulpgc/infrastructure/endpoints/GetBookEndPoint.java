package software.ulpgc.infrastructure.endpoints;

import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.application.usecases.GetBookUseCase;

import java.util.NoSuchElementException;

public class GetBookEndPoint implements Handler {
    private final GetBookUseCase useCase;

    public GetBookEndPoint(GetBookUseCase useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Context context) {
        int id;
        try {
            id = Integer.parseInt(context.pathParam("id"));
        } catch (NumberFormatException e) {
            JsonResponse.error(context, 400, "Id must be a number");
            return;
        }

        try {
            JsonResponse.send(context, 200, useCase.execute(id));
        } catch (NoSuchElementException e) {
            JsonResponse.error(context, 404, e.getMessage());
        }
    }
}