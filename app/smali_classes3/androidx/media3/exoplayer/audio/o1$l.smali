.class final Landroidx/media3/exoplayer/audio/o1$l;
.super Ljava/lang/Object;
.source "DefaultAudioSink.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/audio/o1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "l"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Exception;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# static fields
.field private static final d:I = 0xc8

.field private static final e:I = 0x32


# instance fields
.field private a:Ljava/lang/Exception;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field private b:J

.field private c:J


# direct methods
.method public constructor <init>()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 9
    iput-wide v0, p0, Landroidx/media3/exoplayer/audio/o1$l;->b:J

    .line 11
    iput-wide v0, p0, Landroidx/media3/exoplayer/audio/o1$l;->c:J

    .line 13
    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/o1$l;->a:Ljava/lang/Exception;

    .line 4
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 9
    iput-wide v0, p0, Landroidx/media3/exoplayer/audio/o1$l;->b:J

    .line 11
    iput-wide v0, p0, Landroidx/media3/exoplayer/audio/o1$l;->c:J

    .line 13
    return-void
.end method

.method public b()Z
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1$l;->a:Ljava/lang/Exception;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    invoke-static {}, Landroidx/media3/exoplayer/audio/o1;->R()Z

    .line 10
    move-result v0

    .line 11
    const/4 v2, 0x1

    .line 12
    if-eqz v0, :cond_1

    .line 14
    return v2

    .line 15
    :cond_1
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 18
    move-result-wide v3

    .line 19
    iget-wide v5, p0, Landroidx/media3/exoplayer/audio/o1$l;->c:J

    .line 21
    cmp-long v0, v3, v5

    .line 23
    if-gez v0, :cond_2

    .line 25
    return v2

    .line 26
    :cond_2
    return v1
.end method

.method public c(Ljava/lang/Exception;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V^TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 4
    move-result-wide v0

    .line 5
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/o1$l;->a:Ljava/lang/Exception;

    .line 7
    if-nez v2, :cond_0

    .line 9
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/o1$l;->a:Ljava/lang/Exception;

    .line 11
    :cond_0
    iget-wide v2, p0, Landroidx/media3/exoplayer/audio/o1$l;->b:J

    .line 13
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 18
    cmp-long v2, v2, v4

    .line 20
    if-nez v2, :cond_1

    .line 22
    invoke-static {}, Landroidx/media3/exoplayer/audio/o1;->R()Z

    .line 25
    move-result v2

    .line 26
    if-nez v2, :cond_1

    .line 28
    const-wide/16 v2, 0xc8

    .line 30
    add-long/2addr v2, v0

    .line 31
    iput-wide v2, p0, Landroidx/media3/exoplayer/audio/o1$l;->b:J

    .line 33
    :cond_1
    iget-wide v2, p0, Landroidx/media3/exoplayer/audio/o1$l;->b:J

    .line 35
    cmp-long v4, v2, v4

    .line 37
    if-eqz v4, :cond_3

    .line 39
    cmp-long v2, v0, v2

    .line 41
    if-ltz v2, :cond_3

    .line 43
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1$l;->a:Ljava/lang/Exception;

    .line 45
    if-eq v0, p1, :cond_2

    .line 47
    invoke-virtual {v0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 50
    :cond_2
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/o1$l;->a:Ljava/lang/Exception;

    .line 52
    invoke-virtual {p0}, Landroidx/media3/exoplayer/audio/o1$l;->a()V

    .line 55
    throw p1

    .line 56
    :cond_3
    const-wide/16 v2, 0x32

    .line 58
    add-long/2addr v0, v2

    .line 59
    iput-wide v0, p0, Landroidx/media3/exoplayer/audio/o1$l;->c:J

    .line 61
    return-void
.end method
