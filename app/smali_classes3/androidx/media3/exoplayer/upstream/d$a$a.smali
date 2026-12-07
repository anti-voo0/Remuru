.class public final Landroidx/media3/exoplayer/upstream/d$a$a;
.super Ljava/lang/Object;
.source "BandwidthMeter.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/upstream/d$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/upstream/d$a$a$a;
    }
.end annotation


# instance fields
.field private final a:Ljava/util/concurrent/CopyOnWriteArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/CopyOnWriteArrayList<",
            "Landroidx/media3/exoplayer/upstream/d$a$a$a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/media3/exoplayer/upstream/d$a$a;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 11
    return-void
.end method

.method public static synthetic a(Landroidx/media3/exoplayer/upstream/d$a$a$a;IJJ)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/exoplayer/upstream/d$a$a$a;->a(Landroidx/media3/exoplayer/upstream/d$a$a$a;)Landroidx/media3/exoplayer/upstream/d$a;

    .line 4
    move-result-object p0

    .line 5
    invoke-interface/range {p0 .. p5}, Landroidx/media3/exoplayer/upstream/d$a;->v(IJJ)V

    .line 8
    return-void
.end method


# virtual methods
.method public b(Landroid/os/Handler;Landroidx/media3/exoplayer/upstream/d$a;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    invoke-virtual {p0, p2}, Landroidx/media3/exoplayer/upstream/d$a$a;->d(Landroidx/media3/exoplayer/upstream/d$a;)V

    .line 10
    iget-object v0, p0, Landroidx/media3/exoplayer/upstream/d$a$a;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 12
    new-instance v1, Landroidx/media3/exoplayer/upstream/d$a$a$a;

    .line 14
    invoke-direct {v1, p1, p2}, Landroidx/media3/exoplayer/upstream/d$a$a$a;-><init>(Landroid/os/Handler;Landroidx/media3/exoplayer/upstream/d$a;)V

    .line 17
    invoke-virtual {v0, v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 20
    return-void
.end method

.method public c(IJJ)V
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/upstream/d$a$a;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    move-result-object v1

    .line 17
    move-object v3, v1

    .line 18
    check-cast v3, Landroidx/media3/exoplayer/upstream/d$a$a$a;

    .line 20
    invoke-static {v3}, Landroidx/media3/exoplayer/upstream/d$a$a$a;->b(Landroidx/media3/exoplayer/upstream/d$a$a$a;)Z

    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_0

    .line 26
    invoke-static {v3}, Landroidx/media3/exoplayer/upstream/d$a$a$a;->c(Landroidx/media3/exoplayer/upstream/d$a$a$a;)Landroid/os/Handler;

    .line 29
    move-result-object v1

    .line 30
    new-instance v2, Landroidx/media3/exoplayer/upstream/c;

    .line 32
    move v4, p1

    .line 33
    move-wide v5, p2

    .line 34
    move-wide v7, p4

    .line 35
    invoke-direct/range {v2 .. v8}, Landroidx/media3/exoplayer/upstream/c;-><init>(Landroidx/media3/exoplayer/upstream/d$a$a$a;IJJ)V

    .line 38
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 41
    goto :goto_1

    .line 42
    :cond_0
    move v4, p1

    .line 43
    move-wide v5, p2

    .line 44
    move-wide v7, p4

    .line 45
    :goto_1
    move p1, v4

    .line 46
    move-wide p2, v5

    .line 47
    move-wide p4, v7

    .line 48
    goto :goto_0

    .line 49
    :cond_1
    return-void
.end method

.method public d(Landroidx/media3/exoplayer/upstream/d$a;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/upstream/d$a$a;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 6
    move-result-object v0

    .line 7
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Landroidx/media3/exoplayer/upstream/d$a$a$a;

    .line 19
    invoke-static {v1}, Landroidx/media3/exoplayer/upstream/d$a$a$a;->a(Landroidx/media3/exoplayer/upstream/d$a$a$a;)Landroidx/media3/exoplayer/upstream/d$a;

    .line 22
    move-result-object v2

    .line 23
    if-ne v2, p1, :cond_0

    .line 25
    invoke-virtual {v1}, Landroidx/media3/exoplayer/upstream/d$a$a$a;->d()V

    .line 28
    iget-object v2, p0, Landroidx/media3/exoplayer/upstream/d$a$a;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 30
    invoke-virtual {v2, v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    return-void
.end method
