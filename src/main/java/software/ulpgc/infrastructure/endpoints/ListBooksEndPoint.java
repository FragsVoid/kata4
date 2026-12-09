package software.ulpgc.infrastructure.endpoints;

import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.application.usecases.ListBooksUseCase;

public class ListBooksEndPoint implements Handler {
    private final ListBooksUseCase useCase;

    public ListBooksEndPoint(ListBooksUseCase useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Context context) {
        JsonResponse.send(context, 200, useCase.execute());
    }
}