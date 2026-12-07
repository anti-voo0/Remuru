.class final Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent$2;
.super Ljava/lang/Object;
.source "PlatformDependent.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent$ThreadLocalRandomProvider;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public current()Ljava/util/Random;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SuppressJava6Requirement;
        reason = "Usage guarded by java version check"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Ljava/util/concurrent/ThreadLocalRandom;->current()Ljava/util/concurrent/ThreadLocalRandom;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
