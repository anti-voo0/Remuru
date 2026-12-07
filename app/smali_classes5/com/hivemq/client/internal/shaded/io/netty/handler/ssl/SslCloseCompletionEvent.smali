.class public final Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslCloseCompletionEvent;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslCompletionEvent;
.source "SslCloseCompletionEvent.java"


# static fields
.field public static final SUCCESS:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslCloseCompletionEvent;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslCloseCompletionEvent;

    .line 3
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslCloseCompletionEvent;-><init>()V

    .line 6
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslCloseCompletionEvent;->SUCCESS:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslCloseCompletionEvent;

    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslCompletionEvent;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Throwable;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslCompletionEvent;-><init>(Ljava/lang/Throwable;)V

    return-void
.end method
