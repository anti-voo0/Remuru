.class Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolverGroup$1;
.super Ljava/lang/Object;
.source "AddressResolverGroup.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FutureListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolverGroup;->getResolver(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;)Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolver;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FutureListener<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolverGroup;

.field final synthetic val$executor:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

.field final synthetic val$newResolver:Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolver;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolverGroup;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolver;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolverGroup$1;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolverGroup;

    .line 3
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolverGroup$1;->val$executor:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 5
    iput-object p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolverGroup$1;->val$newResolver:Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolver;

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    return-void
.end method


# virtual methods
.method public operationComplete(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolverGroup$1;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolverGroup;

    .line 3
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolverGroup;->access$000(Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolverGroup;)Ljava/util/Map;

    .line 6
    move-result-object p1

    .line 7
    monitor-enter p1

    .line 8
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolverGroup$1;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolverGroup;

    .line 10
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolverGroup;->access$000(Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolverGroup;)Ljava/util/Map;

    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolverGroup$1;->val$executor:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 16
    invoke-interface {v0, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolverGroup$1;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolverGroup;

    .line 21
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolverGroup;->access$100(Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolverGroup;)Ljava/util/Map;

    .line 24
    move-result-object v0

    .line 25
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolverGroup$1;->val$executor:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 27
    invoke-interface {v0, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolverGroup$1;->val$newResolver:Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolver;

    .line 33
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolver;->close()V

    .line 36
    return-void

    .line 37
    :catchall_0
    move-exception v0

    .line 38
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 39
    throw v0
.end method
