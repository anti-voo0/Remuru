.class Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext$1;
.super Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;
.source "ReferenceCountedOpenSslContext.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# static fields
.field static final synthetic $assertionsDisabled:Z


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext$1;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;

    .line 3
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method protected deallocate()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext$1;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;->access$100(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;)V

    .line 6
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext$1;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;

    .line 8
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;->access$000(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;)Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext$1;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;

    .line 16
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;->access$000(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;)Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 19
    move-result-object v0

    .line 20
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext$1;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;

    .line 22
    invoke-interface {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;->close(Ljava/lang/Object;)Z

    .line 25
    :cond_0
    return-void
.end method

.method public touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext$1;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;->access$000(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;)Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext$1;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;

    .line 11
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;->access$000(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;)Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;->record(Ljava/lang/Object;)V

    .line 18
    :cond_0
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext$1;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;

    .line 20
    return-object p1
.end method
