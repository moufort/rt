package config;

public class consts {
    
    private static final int HTTP_OK = 200;
    private static final int HTTP_CREATED = 201;
    private static final int HTTP_ACCEPTED = 202;
    private static final int HTTP_NO_CONTENT = 204;
    private static final int HTTP_BAD_REQUEST = 400;
    private static final int HTTP_UNAUTHORIZED = 401;
    private static final int HTTP_FORBIDDEN = 403;
    private static final int HTTP_NOT_FOUND = 404;
    private static final int HTTP_CONFLICT = 409;
    private static final int HTTP_INTERNAL_SERVER_ERROR = 500;
    private static final int HTTP_NOT_IMPLEMENTED = 501;
    private static final int HTTP_SERVICE_UNAVAILABLE = 503;
    
    public static int getHttpOk() {
        return HTTP_OK;
    }
    public static int getHttpCreated() {
        return HTTP_CREATED;
    }
    public static int getHttpAccepted() {
        return HTTP_ACCEPTED;
    }
    public static int getHttpNoContent() {
        return HTTP_NO_CONTENT;
    }
    public static int getHttpBadRequest() {
        return HTTP_BAD_REQUEST;
    }
    public static int getHttpUnauthorized() {
        return HTTP_UNAUTHORIZED;
    }
    public static int getHttpForbidden() {
        return HTTP_FORBIDDEN;
    }
    public static int getHttpNotFound() {
        return HTTP_NOT_FOUND;
    }
    public static int getHttpConflict() {
        return HTTP_CONFLICT;
    }
    public static int getHttpInternalServerError() {
        return HTTP_INTERNAL_SERVER_ERROR;
    }
    public static int getHttpNotImplemented() {
        return HTTP_NOT_IMPLEMENTED;
    }
    public static int getHttpServiceUnavailable() {
        return HTTP_SERVICE_UNAVAILABLE;
    }


}
