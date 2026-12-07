.class Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext$1;
.super Ljava/lang/Object;
.source "OpenSslSessionContext.java"

# interfaces
.implements Ljava/util/Enumeration;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;->getIds()Ljava/util/Enumeration;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Enumeration<",
        "[B>;"
    }
.end annotation


# instance fields
.field private final ids:Ljava/util/Iterator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Iterator<",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionId;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext$1;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;->access$000(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;

    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->getIds()Ljava/util/List;

    .line 13
    move-result-object p1

    .line 14
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext$1;->ids:Ljava/util/Iterator;

    .line 20
    return-void
.end method


# virtual methods
.method public hasMoreElements()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext$1;->ids:Ljava/util/Iterator;

    .line 3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public bridge synthetic nextElement()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext$1;->nextElement()[B

    move-result-object v0

    return-object v0
.end method

.method public nextElement()[B
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext$1;->ids:Ljava/util/Iterator;

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionId;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionId;->cloneBytes()[B

    move-result-object v0

    return-object v0
.end method
