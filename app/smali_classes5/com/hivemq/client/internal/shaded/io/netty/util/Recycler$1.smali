.class final Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$1;
.super Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$EnhancedHandle;
.source "Recycler.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$EnhancedHandle<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# direct methods
.method constructor <init>()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$EnhancedHandle;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$1;)V

    .line 5
    return-void
.end method


# virtual methods
.method public recycle(Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "NOOP_HANDLE"

    .line 3
    return-object v0
.end method

.method public unguardedRecycle(Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method
