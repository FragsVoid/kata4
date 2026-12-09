package software.ulpgc.infrastructure.endpoints;

public record BookRequest(String title, String author, Integer year) {
}