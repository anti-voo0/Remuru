.class public final Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Values;
.super Ljava/lang/Object;
.source "HttpHeaders.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Values"
.end annotation

.annotation runtime Ljava/lang/Deprecated;
.end annotation


# static fields
.field public static final APPLICATION_JSON:Ljava/lang/String;

.field public static final APPLICATION_X_WWW_FORM_URLENCODED:Ljava/lang/String;

.field public static final BASE64:Ljava/lang/String;

.field public static final BINARY:Ljava/lang/String;

.field public static final BOUNDARY:Ljava/lang/String;

.field public static final BYTES:Ljava/lang/String;

.field public static final CHARSET:Ljava/lang/String;

.field public static final CHUNKED:Ljava/lang/String;

.field public static final CLOSE:Ljava/lang/String;

.field public static final COMPRESS:Ljava/lang/String;

.field public static final CONTINUE:Ljava/lang/String;

.field public static final DEFLATE:Ljava/lang/String;

.field public static final GZIP:Ljava/lang/String;

.field public static final GZIP_DEFLATE:Ljava/lang/String;

.field public static final IDENTITY:Ljava/lang/String;

.field public static final KEEP_ALIVE:Ljava/lang/String;

.field public static final MAX_AGE:Ljava/lang/String;

.field public static final MAX_STALE:Ljava/lang/String;

.field public static final MIN_FRESH:Ljava/lang/String;

.field public static final MULTIPART_FORM_DATA:Ljava/lang/String;

.field public static final MUST_REVALIDATE:Ljava/lang/String;

.field public static final NONE:Ljava/lang/String;

.field public static final NO_CACHE:Ljava/lang/String;

.field public static final NO_STORE:Ljava/lang/String;

.field public static final NO_TRANSFORM:Ljava/lang/String;

.field public static final ONLY_IF_CACHED:Ljava/lang/String;

.field public static final PRIVATE:Ljava/lang/String;

.field public static final PROXY_REVALIDATE:Ljava/lang/String;

.field public static final PUBLIC:Ljava/lang/String;

.field public static final QUOTED_PRINTABLE:Ljava/lang/String;

.field public static final S_MAXAGE:Ljava/lang/String;

.field public static final TRAILERS:Ljava/lang/String;

.field public static final UPGRADE:Ljava/lang/String;

.field public static final WEBSOCKET:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "bytes"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Values;->BYTES:Ljava/lang/String;

    const-string v0, "max-stale"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Values;->MAX_STALE:Ljava/lang/String;

    const-string v0, "no-transform"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Values;->NO_TRANSFORM:Ljava/lang/String;

    const-string v0, "quoted-printable"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Values;->QUOTED_PRINTABLE:Ljava/lang/String;

    const-string v0, "binary"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Values;->BINARY:Ljava/lang/String;

    const-string v0, "close"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Values;->CLOSE:Ljava/lang/String;

    const-string v0, "max-age"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Values;->MAX_AGE:Ljava/lang/String;

    const-string v0, "WebSocket"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Values;->WEBSOCKET:Ljava/lang/String;

    const-string v0, "compress"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Values;->COMPRESS:Ljava/lang/String;

    const-string v0, "min-fresh"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Values;->MIN_FRESH:Ljava/lang/String;

    const-string v0, "multipart/form-data"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Values;->MULTIPART_FORM_DATA:Ljava/lang/String;

    const-string v0, "must-revalidate"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Values;->MUST_REVALIDATE:Ljava/lang/String;

    const-string v0, "application/x-www-form-urlencoded"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Values;->APPLICATION_X_WWW_FORM_URLENCODED:Ljava/lang/String;

    const-string v0, "s-maxage"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Values;->S_MAXAGE:Ljava/lang/String;

    const-string v0, "base64"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Values;->BASE64:Ljava/lang/String;

    const-string v0, "gzip,deflate"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Values;->GZIP_DEFLATE:Ljava/lang/String;

    const-string v0, "trailers"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Values;->TRAILERS:Ljava/lang/String;

    const-string v0, "only-if-cached"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Values;->ONLY_IF_CACHED:Ljava/lang/String;

    const-string v0, "chunked"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Values;->CHUNKED:Ljava/lang/String;

    const-string v0, "none"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Values;->NONE:Ljava/lang/String;

    const-string v0, "keep-alive"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Values;->KEEP_ALIVE:Ljava/lang/String;

    const-string v0, "deflate"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Values;->DEFLATE:Ljava/lang/String;

    const-string v0, "private"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Values;->PRIVATE:Ljava/lang/String;

    const-string v0, "100-continue"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Values;->CONTINUE:Ljava/lang/String;

    const-string v0, "identity"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Values;->IDENTITY:Ljava/lang/String;

    const-string v0, "application/json"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Values;->APPLICATION_JSON:Ljava/lang/String;

    const-string v0, "charset"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Values;->CHARSET:Ljava/lang/String;

    const-string v0, "no-cache"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Values;->NO_CACHE:Ljava/lang/String;

    const-string v0, "Upgrade"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Values;->UPGRADE:Ljava/lang/String;

    const-string v0, "public"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Values;->PUBLIC:Ljava/lang/String;

    const-string v0, "boundary"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Values;->BOUNDARY:Ljava/lang/String;

    const-string v0, "proxy-revalidate"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Values;->PROXY_REVALIDATE:Ljava/lang/String;

    const-string v0, "gzip"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Values;->GZIP:Ljava/lang/String;

    const-string v0, "no-store"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders$Values;->NO_STORE:Ljava/lang/String;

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
