.class public final Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;
.super Ljava/lang/Object;
.source "HttpHeaders.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Names"
.end annotation

.annotation runtime Ljava/lang/Deprecated;
.end annotation


# static fields
.field public static final ACCEPT:Ljava/lang/String;

.field public static final ACCEPT_CHARSET:Ljava/lang/String;

.field public static final ACCEPT_ENCODING:Ljava/lang/String;

.field public static final ACCEPT_LANGUAGE:Ljava/lang/String;

.field public static final ACCEPT_PATCH:Ljava/lang/String;

.field public static final ACCEPT_RANGES:Ljava/lang/String;

.field public static final ACCESS_CONTROL_ALLOW_CREDENTIALS:Ljava/lang/String;

.field public static final ACCESS_CONTROL_ALLOW_HEADERS:Ljava/lang/String;

.field public static final ACCESS_CONTROL_ALLOW_METHODS:Ljava/lang/String;

.field public static final ACCESS_CONTROL_ALLOW_ORIGIN:Ljava/lang/String;

.field public static final ACCESS_CONTROL_EXPOSE_HEADERS:Ljava/lang/String;

.field public static final ACCESS_CONTROL_MAX_AGE:Ljava/lang/String;

.field public static final ACCESS_CONTROL_REQUEST_HEADERS:Ljava/lang/String;

.field public static final ACCESS_CONTROL_REQUEST_METHOD:Ljava/lang/String;

.field public static final AGE:Ljava/lang/String;

.field public static final ALLOW:Ljava/lang/String;

.field public static final AUTHORIZATION:Ljava/lang/String;

.field public static final CACHE_CONTROL:Ljava/lang/String;

.field public static final CONNECTION:Ljava/lang/String;

.field public static final CONTENT_BASE:Ljava/lang/String;

.field public static final CONTENT_ENCODING:Ljava/lang/String;

.field public static final CONTENT_LANGUAGE:Ljava/lang/String;

.field public static final CONTENT_LENGTH:Ljava/lang/String;

.field public static final CONTENT_LOCATION:Ljava/lang/String;

.field public static final CONTENT_MD5:Ljava/lang/String;

.field public static final CONTENT_RANGE:Ljava/lang/String;

.field public static final CONTENT_TRANSFER_ENCODING:Ljava/lang/String;

.field public static final CONTENT_TYPE:Ljava/lang/String;

.field public static final COOKIE:Ljava/lang/String;

.field public static final DATE:Ljava/lang/String;

.field public static final ETAG:Ljava/lang/String;

.field public static final EXPECT:Ljava/lang/String;

.field public static final EXPIRES:Ljava/lang/String;

.field public static final FROM:Ljava/lang/String;

.field public static final HOST:Ljava/lang/String;

.field public static final IF_MATCH:Ljava/lang/String;

.field public static final IF_MODIFIED_SINCE:Ljava/lang/String;

.field public static final IF_NONE_MATCH:Ljava/lang/String;

.field public static final IF_RANGE:Ljava/lang/String;

.field public static final IF_UNMODIFIED_SINCE:Ljava/lang/String;

.field public static final LAST_MODIFIED:Ljava/lang/String;

.field public static final LOCATION:Ljava/lang/String;

.field public static final MAX_FORWARDS:Ljava/lang/String;

.field public static final ORIGIN:Ljava/lang/String;

.field public static final PRAGMA:Ljava/lang/String;

.field public static final PROXY_AUTHENTICATE:Ljava/lang/String;

.field public static final PROXY_AUTHORIZATION:Ljava/lang/String;

.field public static final RANGE:Ljava/lang/String;

.field public static final REFERER:Ljava/lang/String;

.field public static final RETRY_AFTER:Ljava/lang/String;

.field public static final SEC_WEBSOCKET_ACCEPT:Ljava/lang/String;

.field public static final SEC_WEBSOCKET_KEY:Ljava/lang/String;

.field public static final SEC_WEBSOCKET_KEY1:Ljava/lang/String;

.field public static final SEC_WEBSOCKET_KEY2:Ljava/lang/String;

.field public static final SEC_WEBSOCKET_LOCATION:Ljava/lang/String;

.field public static final SEC_WEBSOCKET_ORIGIN:Ljava/lang/String;

.field public static final SEC_WEBSOCKET_PROTOCOL:Ljava/lang/String;

.field public static final SEC_WEBSOCKET_VERSION:Ljava/lang/String;

.field public static final SERVER:Ljava/lang/String;

.field public static final SET_COOKIE:Ljava/lang/String;

.field public static final SET_COOKIE2:Ljava/lang/String;

.field public static final TE:Ljava/lang/String;

.field public static final TRAILER:Ljava/lang/String;

.field public static final TRANSFER_ENCODING:Ljava/lang/String;

.field public static final UPGRADE:Ljava/lang/String;

.field public static final USER_AGENT:Ljava/lang/String;

.field public static final VARY:Ljava/lang/String;

.field public static final VIA:Ljava/lang/String;

.field public static final WARNING:Ljava/lang/String;

.field public static final WEBSOCKET_LOCATION:Ljava/lang/String;

.field public static final WEBSOCKET_ORIGIN:Ljava/lang/String;

.field public static final WEBSOCKET_PROTOCOL:Ljava/lang/String;

.field public static final WWW_AUTHENTICATE:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "Content-Language"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->CONTENT_LANGUAGE:Ljava/lang/String;

    const-string v0, "WebSocket-Protocol"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->WEBSOCKET_PROTOCOL:Ljava/lang/String;

    const-string v0, "Host"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->HOST:Ljava/lang/String;

    const-string v0, "If-Modified-Since"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->IF_MODIFIED_SINCE:Ljava/lang/String;

    const-string v0, "From"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->FROM:Ljava/lang/String;

    const-string v0, "Cache-Control"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->CACHE_CONTROL:Ljava/lang/String;

    const-string v0, "Content-Range"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->CONTENT_RANGE:Ljava/lang/String;

    const-string v0, "If-Range"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->IF_RANGE:Ljava/lang/String;

    const-string v0, "Content-Type"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->CONTENT_TYPE:Ljava/lang/String;

    const-string v0, "Content-Base"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->CONTENT_BASE:Ljava/lang/String;

    const-string v0, "Pragma"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->PRAGMA:Ljava/lang/String;

    const-string v0, "Vary"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->VARY:Ljava/lang/String;

    const-string v0, "Accept-Patch"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->ACCEPT_PATCH:Ljava/lang/String;

    const-string v0, "Allow"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->ALLOW:Ljava/lang/String;

    const-string v0, "Sec-WebSocket-Protocol"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->SEC_WEBSOCKET_PROTOCOL:Ljava/lang/String;

    const-string v0, "If-Match"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->IF_MATCH:Ljava/lang/String;

    const-string v0, "Accept-Encoding"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->ACCEPT_ENCODING:Ljava/lang/String;

    const-string v0, "Content-Location"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->CONTENT_LOCATION:Ljava/lang/String;

    const-string v0, "Transfer-Encoding"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->TRANSFER_ENCODING:Ljava/lang/String;

    const-string v0, "User-Agent"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->USER_AGENT:Ljava/lang/String;

    const-string v0, "Sec-WebSocket-Key2"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->SEC_WEBSOCKET_KEY2:Ljava/lang/String;

    const-string v0, "Sec-WebSocket-Key1"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->SEC_WEBSOCKET_KEY1:Ljava/lang/String;

    const-string v0, "Accept-Ranges"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->ACCEPT_RANGES:Ljava/lang/String;

    const-string v0, "Access-Control-Allow-Headers"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->ACCESS_CONTROL_ALLOW_HEADERS:Ljava/lang/String;

    const-string v0, "Access-Control-Allow-Origin"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->ACCESS_CONTROL_ALLOW_ORIGIN:Ljava/lang/String;

    const-string v0, "Content-MD5"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->CONTENT_MD5:Ljava/lang/String;

    const-string v0, "Warning"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->WARNING:Ljava/lang/String;

    const-string v0, "If-None-Match"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->IF_NONE_MATCH:Ljava/lang/String;

    const-string v0, "Date"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->DATE:Ljava/lang/String;

    const-string v0, "Accept"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->ACCEPT:Ljava/lang/String;

    const-string v0, "Content-Length"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->CONTENT_LENGTH:Ljava/lang/String;

    const-string v0, "ETag"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->ETAG:Ljava/lang/String;

    const-string v0, "Cookie"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->COOKIE:Ljava/lang/String;

    const-string v0, "WebSocket-Location"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->WEBSOCKET_LOCATION:Ljava/lang/String;

    const-string v0, "Retry-After"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->RETRY_AFTER:Ljava/lang/String;

    const-string v0, "Trailer"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->TRAILER:Ljava/lang/String;

    const-string v0, "Sec-WebSocket-Location"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->SEC_WEBSOCKET_LOCATION:Ljava/lang/String;

    const-string v0, "Range"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->RANGE:Ljava/lang/String;

    const-string v0, "Location"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->LOCATION:Ljava/lang/String;

    const-string v0, "Sec-WebSocket-Accept"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->SEC_WEBSOCKET_ACCEPT:Ljava/lang/String;

    const-string v0, "If-Unmodified-Since"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->IF_UNMODIFIED_SINCE:Ljava/lang/String;

    const-string v0, "Last-Modified"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->LAST_MODIFIED:Ljava/lang/String;

    const-string v0, "WWW-Authenticate"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->WWW_AUTHENTICATE:Ljava/lang/String;

    const-string v0, "Access-Control-Allow-Credentials"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->ACCESS_CONTROL_ALLOW_CREDENTIALS:Ljava/lang/String;

    const-string v0, "Sec-WebSocket-Key"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->SEC_WEBSOCKET_KEY:Ljava/lang/String;

    const-string v0, "Origin"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->ORIGIN:Ljava/lang/String;

    const-string v0, "Set-Cookie2"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->SET_COOKIE2:Ljava/lang/String;

    const-string v0, "Access-Control-Max-Age"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->ACCESS_CONTROL_MAX_AGE:Ljava/lang/String;

    const-string v0, "Expires"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->EXPIRES:Ljava/lang/String;

    const-string v0, "Server"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->SERVER:Ljava/lang/String;

    const-string v0, "Content-Encoding"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->CONTENT_ENCODING:Ljava/lang/String;

    const-string v0, "Age"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->AGE:Ljava/lang/String;

    const-string v0, "Sec-WebSocket-Version"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->SEC_WEBSOCKET_VERSION:Ljava/lang/String;

    const-string v0, "Expect"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->EXPECT:Ljava/lang/String;

    const-string v0, "Access-Control-Request-Method"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->ACCESS_CONTROL_REQUEST_METHOD:Ljava/lang/String;

    const-string v0, "Set-Cookie"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->SET_COOKIE:Ljava/lang/String;

    const-string v0, "Sec-WebSocket-Origin"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->SEC_WEBSOCKET_ORIGIN:Ljava/lang/String;

    const-string v0, "Proxy-Authorization"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->PROXY_AUTHORIZATION:Ljava/lang/String;

    const-string v0, "Via"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->VIA:Ljava/lang/String;

    const-string v0, "Access-Control-Request-Headers"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->ACCESS_CONTROL_REQUEST_HEADERS:Ljava/lang/String;

    const-string v0, "Connection"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->CONNECTION:Ljava/lang/String;

    const-string v0, "Max-Forwards"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->MAX_FORWARDS:Ljava/lang/String;

    const-string v0, "TE"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->TE:Ljava/lang/String;

    const-string v0, "Accept-Language"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->ACCEPT_LANGUAGE:Ljava/lang/String;

    const-string v0, "Content-Transfer-Encoding"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->CONTENT_TRANSFER_ENCODING:Ljava/lang/String;

    const-string v0, "Referer"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->REFERER:Ljava/lang/String;

    const-string v0, "WebSocket-Origin"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->WEBSOCKET_ORIGIN:Ljava/lang/String;

    const-string v0, "Accept-Charset"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->ACCEPT_CHARSET:Ljava/lang/String;

    const-string v0, "Access-Control-Allow-Methods"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->ACCESS_CONTROL_ALLOW_METHODS:Ljava/lang/String;

    const-string v0, "Upgrade"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->UPGRADE:Ljava/lang/String;

    const-string v0, "Proxy-Authenticate"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->PROXY_AUTHENTICATE:Ljava/lang/String;

    const-string v0, "Access-Control-Expose-Headers"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->ACCESS_CONTROL_EXPOSE_HEADERS:Ljava/lang/String;

    const-string v0, "Authorization"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Names;->AUTHORIZATION:Ljava/lang/String;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method
