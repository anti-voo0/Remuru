.class public final Landroidx/media3/exoplayer/analytics/f4;
.super Ljava/lang/Object;
.source "MediaMetricsListener.java"

# interfaces
.implements Landroidx/media3/exoplayer/analytics/b;
.implements Landroidx/media3/exoplayer/analytics/g4$a;


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x1f
.end annotation

.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/analytics/f4$b;,
        Landroidx/media3/exoplayer/analytics/f4$a;
    }
.end annotation


# instance fields
.field private A0:I

.field private B0:I

.field private C0:Landroidx/media3/common/PlaybackException;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private D0:Landroidx/media3/exoplayer/analytics/f4$b;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private E0:Landroidx/media3/exoplayer/analytics/f4$b;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private F0:Landroidx/media3/exoplayer/analytics/f4$b;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private G0:Landroidx/media3/common/m0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private H0:Landroidx/media3/common/m0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private I0:Landroidx/media3/common/m0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private J0:Z

.field private K0:I

.field private L0:Z

.field private M0:I

.field private N0:I

.field private O0:I

.field private P0:Z

.field private final o0:Landroid/content/Context;

.field private final p0:Ljava/util/concurrent/Executor;

.field private final q0:Landroidx/media3/exoplayer/analytics/g4;

.field private final r0:Landroid/media/metrics/PlaybackSession;

.field private final s0:J

.field private final t0:Landroidx/media3/common/o4$d;

.field private final u0:Landroidx/media3/common/o4$b;

.field private final v0:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field private final w0:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field private x0:Ljava/lang/String;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private y0:Landroid/media/metrics/PlaybackMetrics$Builder;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private z0:I


# direct methods
.method private constructor <init>(Landroid/content/Context;Landroid/media/metrics/PlaybackSession;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Landroidx/media3/exoplayer/analytics/f4;->o0:Landroid/content/Context;

    .line 10
    iput-object p2, p0, Landroidx/media3/exoplayer/analytics/f4;->r0:Landroid/media/metrics/PlaybackSession;

    .line 12
    invoke-static {}, Landroidx/media3/common/util/c;->a()Ljava/util/concurrent/Executor;

    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, Landroidx/media3/exoplayer/analytics/f4;->p0:Ljava/util/concurrent/Executor;

    .line 18
    new-instance p1, Landroidx/media3/common/o4$d;

    .line 20
    invoke-direct {p1}, Landroidx/media3/common/o4$d;-><init>()V

    .line 23
    iput-object p1, p0, Landroidx/media3/exoplayer/analytics/f4;->t0:Landroidx/media3/common/o4$d;

    .line 25
    new-instance p1, Landroidx/media3/common/o4$b;

    .line 27
    invoke-direct {p1}, Landroidx/media3/common/o4$b;-><init>()V

    .line 30
    iput-object p1, p0, Landroidx/media3/exoplayer/analytics/f4;->u0:Landroidx/media3/common/o4$b;

    .line 32
    new-instance p1, Ljava/util/HashMap;

    .line 34
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 37
    iput-object p1, p0, Landroidx/media3/exoplayer/analytics/f4;->w0:Ljava/util/HashMap;

    .line 39
    new-instance p1, Ljava/util/HashMap;

    .line 41
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 44
    iput-object p1, p0, Landroidx/media3/exoplayer/analytics/f4;->v0:Ljava/util/HashMap;

    .line 46
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 49
    move-result-wide p1

    .line 50
    iput-wide p1, p0, Landroidx/media3/exoplayer/analytics/f4;->s0:J

    .line 52
    const/4 p1, 0x0

    .line 53
    iput p1, p0, Landroidx/media3/exoplayer/analytics/f4;->A0:I

    .line 55
    iput p1, p0, Landroidx/media3/exoplayer/analytics/f4;->B0:I

    .line 57
    new-instance p1, Landroidx/media3/exoplayer/analytics/y1;

    .line 59
    invoke-direct {p1}, Landroidx/media3/exoplayer/analytics/y1;-><init>()V

    .line 62
    iput-object p1, p0, Landroidx/media3/exoplayer/analytics/f4;->q0:Landroidx/media3/exoplayer/analytics/g4;

    .line 64
    invoke-virtual {p1, p0}, Landroidx/media3/exoplayer/analytics/y1;->b(Landroidx/media3/exoplayer/analytics/g4$a;)V

    .line 67
    return-void
.end method

.method public static synthetic F0(Landroidx/media3/exoplayer/analytics/f4;Landroid/media/metrics/PlaybackErrorEvent;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/analytics/f4;->r0:Landroid/media/metrics/PlaybackSession;

    .line 3
    invoke-static {p0, p1}, Landroidx/media3/exoplayer/analytics/g2;->a(Landroid/media/metrics/PlaybackSession;Landroid/media/metrics/PlaybackErrorEvent;)V

    .line 6
    return-void
.end method

.method public static synthetic G0(Landroidx/media3/exoplayer/analytics/f4;Landroid/media/metrics/PlaybackMetrics;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/analytics/f4;->r0:Landroid/media/metrics/PlaybackSession;

    .line 3
    invoke-static {p0, p1}, Landroidx/media3/exoplayer/analytics/m2;->a(Landroid/media/metrics/PlaybackSession;Landroid/media/metrics/PlaybackMetrics;)V

    .line 6
    return-void
.end method

.method public static synthetic H0(Landroidx/media3/exoplayer/analytics/f4;Landroid/media/metrics/NetworkEvent;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/analytics/f4;->r0:Landroid/media/metrics/PlaybackSession;

    .line 3
    invoke-static {p0, p1}, Landroidx/media3/exoplayer/analytics/z1;->a(Landroid/media/metrics/PlaybackSession;Landroid/media/metrics/NetworkEvent;)V

    .line 6
    return-void
.end method

.method public static synthetic I0(Landroidx/media3/exoplayer/analytics/f4;Landroid/media/metrics/TrackChangeEvent;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/analytics/f4;->r0:Landroid/media/metrics/PlaybackSession;

    .line 3
    invoke-static {p0, p1}, Landroidx/media3/exoplayer/analytics/n3;->a(Landroid/media/metrics/PlaybackSession;Landroid/media/metrics/TrackChangeEvent;)V

    .line 6
    return-void
.end method

.method public static synthetic J0(Landroidx/media3/exoplayer/analytics/f4;Landroid/media/metrics/PlaybackStateEvent;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/analytics/f4;->r0:Landroid/media/metrics/PlaybackSession;

    .line 3
    invoke-static {p0, p1}, Landroidx/media3/exoplayer/analytics/h2;->a(Landroid/media/metrics/PlaybackSession;Landroid/media/metrics/PlaybackStateEvent;)V

    .line 6
    return-void
.end method

.method private K0(Landroidx/media3/exoplayer/analytics/f4$b;)Z
    .locals 1
    .param p1    # Landroidx/media3/exoplayer/analytics/f4$b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation runtime Lxc/e;
        expression = {
            "#1"
        }
        result = true
    .end annotation

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    iget-object p1, p1, Landroidx/media3/exoplayer/analytics/f4$b;->c:Ljava/lang/String;

    .line 5
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/f4;->q0:Landroidx/media3/exoplayer/analytics/g4;

    .line 7
    invoke-interface {v0}, Landroidx/media3/exoplayer/analytics/g4;->d()Ljava/lang/String;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 17
    const/4 p1, 0x1

    .line 18
    return p1

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    return p1
.end method

.method public static L0(Landroid/content/Context;)Landroidx/media3/exoplayer/analytics/f4;
    .locals 2
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const-string v0, "media_metrics"

    .line 3
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Landroidx/media3/exoplayer/analytics/a3;->a(Ljava/lang/Object;)Landroid/media/metrics/MediaMetricsManager;

    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 13
    const/4 p0, 0x0

    .line 14
    return-object p0

    .line 15
    :cond_0
    new-instance v1, Landroidx/media3/exoplayer/analytics/f4;

    .line 17
    invoke-static {v0}, Landroidx/media3/exoplayer/analytics/b3;->a(Landroid/media/metrics/MediaMetricsManager;)Landroid/media/metrics/PlaybackSession;

    .line 20
    move-result-object v0

    .line 21
    invoke-direct {v1, p0, v0}, Landroidx/media3/exoplayer/analytics/f4;-><init>(Landroid/content/Context;Landroid/media/metrics/PlaybackSession;)V

    .line 24
    return-object v1
.end method

.method private M0()V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/f4;->y0:Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_3

    .line 6
    iget-boolean v2, p0, Landroidx/media3/exoplayer/analytics/f4;->P0:Z

    .line 8
    if-eqz v2, :cond_3

    .line 10
    iget v2, p0, Landroidx/media3/exoplayer/analytics/f4;->O0:I

    .line 12
    invoke-static {v0, v2}, Landroidx/media3/exoplayer/analytics/c3;->a(Landroid/media/metrics/PlaybackMetrics$Builder;I)Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 15
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/f4;->y0:Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 17
    iget v2, p0, Landroidx/media3/exoplayer/analytics/f4;->M0:I

    .line 19
    invoke-static {v0, v2}, Landroidx/media3/exoplayer/analytics/d3;->a(Landroid/media/metrics/PlaybackMetrics$Builder;I)Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 22
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/f4;->y0:Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 24
    iget v2, p0, Landroidx/media3/exoplayer/analytics/f4;->N0:I

    .line 26
    invoke-static {v0, v2}, Landroidx/media3/exoplayer/analytics/e3;->a(Landroid/media/metrics/PlaybackMetrics$Builder;I)Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 29
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/f4;->v0:Ljava/util/HashMap;

    .line 31
    iget-object v2, p0, Landroidx/media3/exoplayer/analytics/f4;->x0:Ljava/lang/String;

    .line 33
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Ljava/lang/Long;

    .line 39
    iget-object v2, p0, Landroidx/media3/exoplayer/analytics/f4;->y0:Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 41
    const-wide/16 v3, 0x0

    .line 43
    if-nez v0, :cond_0

    .line 45
    move-wide v5, v3

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 50
    move-result-wide v5

    .line 51
    :goto_0
    invoke-static {v2, v5, v6}, Landroidx/media3/exoplayer/analytics/f3;->a(Landroid/media/metrics/PlaybackMetrics$Builder;J)Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 54
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/f4;->w0:Ljava/util/HashMap;

    .line 56
    iget-object v2, p0, Landroidx/media3/exoplayer/analytics/f4;->x0:Ljava/lang/String;

    .line 58
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    move-result-object v0

    .line 62
    check-cast v0, Ljava/lang/Long;

    .line 64
    iget-object v2, p0, Landroidx/media3/exoplayer/analytics/f4;->y0:Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 66
    if-nez v0, :cond_1

    .line 68
    move-wide v5, v3

    .line 69
    goto :goto_1

    .line 70
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 73
    move-result-wide v5

    .line 74
    :goto_1
    invoke-static {v2, v5, v6}, Landroidx/media3/exoplayer/analytics/h3;->a(Landroid/media/metrics/PlaybackMetrics$Builder;J)Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 77
    iget-object v2, p0, Landroidx/media3/exoplayer/analytics/f4;->y0:Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 79
    if-eqz v0, :cond_2

    .line 81
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 84
    move-result-wide v5

    .line 85
    cmp-long v0, v5, v3

    .line 87
    if-lez v0, :cond_2

    .line 89
    const/4 v0, 0x1

    .line 90
    goto :goto_2

    .line 91
    :cond_2
    move v0, v1

    .line 92
    :goto_2
    invoke-static {v2, v0}, Landroidx/media3/exoplayer/analytics/i3;->a(Landroid/media/metrics/PlaybackMetrics$Builder;I)Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 95
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/f4;->y0:Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 97
    invoke-static {v0}, Landroidx/media3/exoplayer/analytics/j3;->a(Landroid/media/metrics/PlaybackMetrics$Builder;)Landroid/media/metrics/PlaybackMetrics;

    .line 100
    move-result-object v0

    .line 101
    iget-object v2, p0, Landroidx/media3/exoplayer/analytics/f4;->p0:Ljava/util/concurrent/Executor;

    .line 103
    new-instance v3, Landroidx/media3/exoplayer/analytics/d4;

    .line 105
    invoke-direct {v3, p0, v0}, Landroidx/media3/exoplayer/analytics/d4;-><init>(Landroidx/media3/exoplayer/analytics/f4;Landroid/media/metrics/PlaybackMetrics;)V

    .line 108
    invoke-interface {v2, v3}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 111
    :cond_3
    const/4 v0, 0x0

    .line 112
    iput-object v0, p0, Landroidx/media3/exoplayer/analytics/f4;->y0:Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 114
    iput-object v0, p0, Landroidx/media3/exoplayer/analytics/f4;->x0:Ljava/lang/String;

    .line 116
    iput v1, p0, Landroidx/media3/exoplayer/analytics/f4;->O0:I

    .line 118
    iput v1, p0, Landroidx/media3/exoplayer/analytics/f4;->M0:I

    .line 120
    iput v1, p0, Landroidx/media3/exoplayer/analytics/f4;->N0:I

    .line 122
    iput-object v0, p0, Landroidx/media3/exoplayer/analytics/f4;->G0:Landroidx/media3/common/m0;

    .line 124
    iput-object v0, p0, Landroidx/media3/exoplayer/analytics/f4;->H0:Landroidx/media3/common/m0;

    .line 126
    iput-object v0, p0, Landroidx/media3/exoplayer/analytics/f4;->I0:Landroidx/media3/common/m0;

    .line 128
    iput-boolean v1, p0, Landroidx/media3/exoplayer/analytics/f4;->P0:Z

    .line 130
    return-void
.end method

.method private static N0(I)I
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "SwitchIntDef"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/common/util/r1;->y0(I)I

    .line 4
    move-result p0

    .line 5
    packed-switch p0, :pswitch_data_0

    .line 8
    const/16 p0, 0x1b

    .line 10
    return p0

    .line 11
    :pswitch_0
    const/16 p0, 0x1a

    .line 13
    return p0

    .line 14
    :pswitch_1
    const/16 p0, 0x19

    .line 16
    return p0

    .line 17
    :pswitch_2
    const/16 p0, 0x1c

    .line 19
    return p0

    .line 20
    :pswitch_3
    const/16 p0, 0x18

    .line 22
    return p0

    .line 5
    :pswitch_data_0
    .packed-switch 0x1772
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private static O0(Lcom/google/common/collect/k6;)Landroidx/media3/common/DrmInitData;
    .locals 3
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/common/collect/k6<",
            "Landroidx/media3/common/x4$a;",
            ">;)",
            "Landroidx/media3/common/DrmInitData;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/common/collect/k6;->l()Lcom/google/common/collect/mb;

    .line 4
    move-result-object p0

    .line 5
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_2

    .line 11
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroidx/media3/common/x4$a;

    .line 17
    const/4 v1, 0x0

    .line 18
    :goto_0
    iget v2, v0, Landroidx/media3/common/x4$a;->a:I

    .line 20
    if-ge v1, v2, :cond_0

    .line 22
    invoke-virtual {v0, v1}, Landroidx/media3/common/x4$a;->l(I)Z

    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_1

    .line 28
    invoke-virtual {v0, v1}, Landroidx/media3/common/x4$a;->e(I)Landroidx/media3/common/m0;

    .line 31
    move-result-object v2

    .line 32
    iget-object v2, v2, Landroidx/media3/common/m0;->t:Landroidx/media3/common/DrmInitData;

    .line 34
    if-eqz v2, :cond_1

    .line 36
    return-object v2

    .line 37
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 39
    goto :goto_0

    .line 40
    :cond_2
    const/4 p0, 0x0

    .line 41
    return-object p0
.end method

.method private static P0(Landroidx/media3/common/DrmInitData;)I
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget v1, p0, Landroidx/media3/common/DrmInitData;->d:I

    .line 4
    if-ge v0, v1, :cond_3

    .line 6
    invoke-virtual {p0, v0}, Landroidx/media3/common/DrmInitData;->k(I)Landroidx/media3/common/DrmInitData$SchemeData;

    .line 9
    move-result-object v1

    .line 10
    iget-object v1, v1, Landroidx/media3/common/DrmInitData$SchemeData;->b:Ljava/util/UUID;

    .line 12
    sget-object v2, Landroidx/media3/common/z;->v2:Ljava/util/UUID;

    .line 14
    invoke-virtual {v1, v2}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_0

    .line 20
    const/4 p0, 0x3

    .line 21
    return p0

    .line 22
    :cond_0
    sget-object v2, Landroidx/media3/common/z;->w2:Ljava/util/UUID;

    .line 24
    invoke-virtual {v1, v2}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_1

    .line 30
    const/4 p0, 0x2

    .line 31
    return p0

    .line 32
    :cond_1
    sget-object v2, Landroidx/media3/common/z;->u2:Ljava/util/UUID;

    .line 34
    invoke-virtual {v1, v2}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_2

    .line 40
    const/4 p0, 0x6

    .line 41
    return p0

    .line 42
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 44
    goto :goto_0

    .line 45
    :cond_3
    const/4 p0, 0x1

    .line 46
    return p0
.end method

.method private static Q0(Landroidx/media3/common/PlaybackException;Landroid/content/Context;Z)Landroidx/media3/exoplayer/analytics/f4$a;
    .locals 8

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/common/PlaybackException;->a:I

    .line 3
    const/16 v1, 0x3e9

    .line 5
    const/4 v2, 0x0

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    new-instance p0, Landroidx/media3/exoplayer/analytics/f4$a;

    .line 10
    const/16 p1, 0x14

    .line 12
    invoke-direct {p0, p1, v2}, Landroidx/media3/exoplayer/analytics/f4$a;-><init>(II)V

    .line 15
    return-object p0

    .line 16
    :cond_0
    instance-of v0, p0, Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 18
    const/4 v1, 0x1

    .line 19
    if-eqz v0, :cond_2

    .line 21
    move-object v0, p0

    .line 22
    check-cast v0, Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 24
    iget v3, v0, Landroidx/media3/exoplayer/ExoPlaybackException;->P2:I

    .line 26
    if-ne v3, v1, :cond_1

    .line 28
    move v3, v1

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    move v3, v2

    .line 31
    :goto_0
    iget v0, v0, Landroidx/media3/exoplayer/ExoPlaybackException;->T2:I

    .line 33
    goto :goto_1

    .line 34
    :cond_2
    move v0, v2

    .line 35
    move v3, v0

    .line 36
    :goto_1
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 39
    move-result-object v4

    .line 40
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    instance-of v5, v4, Ljava/io/IOException;

    .line 45
    const/4 v6, 0x3

    .line 46
    const/16 v7, 0x17

    .line 48
    if-eqz v5, :cond_17

    .line 50
    instance-of v0, v4, Landroidx/media3/datasource/HttpDataSource$InvalidResponseCodeException;

    .line 52
    if-eqz v0, :cond_3

    .line 54
    check-cast v4, Landroidx/media3/datasource/HttpDataSource$InvalidResponseCodeException;

    .line 56
    iget p0, v4, Landroidx/media3/datasource/HttpDataSource$InvalidResponseCodeException;->h:I

    .line 58
    new-instance p1, Landroidx/media3/exoplayer/analytics/f4$a;

    .line 60
    const/4 p2, 0x5

    .line 61
    invoke-direct {p1, p2, p0}, Landroidx/media3/exoplayer/analytics/f4$a;-><init>(II)V

    .line 64
    return-object p1

    .line 65
    :cond_3
    instance-of v0, v4, Landroidx/media3/datasource/HttpDataSource$InvalidContentTypeException;

    .line 67
    if-nez v0, :cond_15

    .line 69
    instance-of v0, v4, Landroidx/media3/common/ParserException;

    .line 71
    if-eqz v0, :cond_4

    .line 73
    goto/16 :goto_3

    .line 75
    :cond_4
    instance-of p2, v4, Landroidx/media3/datasource/HttpDataSource$HttpDataSourceException;

    .line 77
    if-nez p2, :cond_10

    .line 79
    instance-of v0, v4, Landroidx/media3/datasource/UdpDataSource$UdpDataSourceException;

    .line 81
    if-eqz v0, :cond_5

    .line 83
    goto/16 :goto_2

    .line 85
    :cond_5
    iget p0, p0, Landroidx/media3/common/PlaybackException;->a:I

    .line 87
    const/16 p1, 0x3ea

    .line 89
    if-ne p0, p1, :cond_6

    .line 91
    new-instance p0, Landroidx/media3/exoplayer/analytics/f4$a;

    .line 93
    const/16 p1, 0x15

    .line 95
    invoke-direct {p0, p1, v2}, Landroidx/media3/exoplayer/analytics/f4$a;-><init>(II)V

    .line 98
    return-object p0

    .line 99
    :cond_6
    instance-of p0, v4, Landroidx/media3/exoplayer/drm/DrmSession$DrmSessionException;

    .line 101
    if-eqz p0, :cond_d

    .line 103
    invoke-virtual {v4}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 106
    move-result-object p0

    .line 107
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 110
    instance-of p1, p0, Landroid/media/MediaDrm$MediaDrmStateException;

    .line 112
    if-eqz p1, :cond_7

    .line 114
    check-cast p0, Landroid/media/MediaDrm$MediaDrmStateException;

    .line 116
    invoke-virtual {p0}, Landroid/media/MediaDrm$MediaDrmStateException;->getDiagnosticInfo()Ljava/lang/String;

    .line 119
    move-result-object p0

    .line 120
    invoke-static {p0}, Landroidx/media3/common/util/r1;->z0(Ljava/lang/String;)I

    .line 123
    move-result p0

    .line 124
    invoke-static {p0}, Landroidx/media3/exoplayer/analytics/f4;->N0(I)I

    .line 127
    move-result p1

    .line 128
    new-instance p2, Landroidx/media3/exoplayer/analytics/f4$a;

    .line 130
    invoke-direct {p2, p1, p0}, Landroidx/media3/exoplayer/analytics/f4$a;-><init>(II)V

    .line 133
    return-object p2

    .line 134
    :cond_7
    instance-of p1, p0, Landroid/media/MediaDrmResetException;

    .line 136
    if-eqz p1, :cond_8

    .line 138
    new-instance p0, Landroidx/media3/exoplayer/analytics/f4$a;

    .line 140
    const/16 p1, 0x1b

    .line 142
    invoke-direct {p0, p1, v2}, Landroidx/media3/exoplayer/analytics/f4$a;-><init>(II)V

    .line 145
    return-object p0

    .line 146
    :cond_8
    instance-of p1, p0, Landroid/media/NotProvisionedException;

    .line 148
    if-eqz p1, :cond_9

    .line 150
    new-instance p0, Landroidx/media3/exoplayer/analytics/f4$a;

    .line 152
    const/16 p1, 0x18

    .line 154
    invoke-direct {p0, p1, v2}, Landroidx/media3/exoplayer/analytics/f4$a;-><init>(II)V

    .line 157
    return-object p0

    .line 158
    :cond_9
    instance-of p1, p0, Landroid/media/DeniedByServerException;

    .line 160
    if-eqz p1, :cond_a

    .line 162
    new-instance p0, Landroidx/media3/exoplayer/analytics/f4$a;

    .line 164
    const/16 p1, 0x1d

    .line 166
    invoke-direct {p0, p1, v2}, Landroidx/media3/exoplayer/analytics/f4$a;-><init>(II)V

    .line 169
    return-object p0

    .line 170
    :cond_a
    instance-of p1, p0, Landroidx/media3/exoplayer/drm/UnsupportedDrmException;

    .line 172
    if-eqz p1, :cond_b

    .line 174
    new-instance p0, Landroidx/media3/exoplayer/analytics/f4$a;

    .line 176
    invoke-direct {p0, v7, v2}, Landroidx/media3/exoplayer/analytics/f4$a;-><init>(II)V

    .line 179
    return-object p0

    .line 180
    :cond_b
    instance-of p0, p0, Landroidx/media3/exoplayer/drm/DefaultDrmSessionManager$MissingSchemeDataException;

    .line 182
    if-eqz p0, :cond_c

    .line 184
    new-instance p0, Landroidx/media3/exoplayer/analytics/f4$a;

    .line 186
    const/16 p1, 0x1c

    .line 188
    invoke-direct {p0, p1, v2}, Landroidx/media3/exoplayer/analytics/f4$a;-><init>(II)V

    .line 191
    return-object p0

    .line 192
    :cond_c
    new-instance p0, Landroidx/media3/exoplayer/analytics/f4$a;

    .line 194
    const/16 p1, 0x1e

    .line 196
    invoke-direct {p0, p1, v2}, Landroidx/media3/exoplayer/analytics/f4$a;-><init>(II)V

    .line 199
    return-object p0

    .line 200
    :cond_d
    instance-of p0, v4, Landroidx/media3/datasource/FileDataSource$FileDataSourceException;

    .line 202
    if-eqz p0, :cond_f

    .line 204
    invoke-virtual {v4}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 207
    move-result-object p0

    .line 208
    instance-of p0, p0, Ljava/io/FileNotFoundException;

    .line 210
    if-eqz p0, :cond_f

    .line 212
    invoke-virtual {v4}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 215
    move-result-object p0

    .line 216
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 219
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 222
    move-result-object p0

    .line 223
    instance-of p1, p0, Landroid/system/ErrnoException;

    .line 225
    if-eqz p1, :cond_e

    .line 227
    check-cast p0, Landroid/system/ErrnoException;

    .line 229
    iget p0, p0, Landroid/system/ErrnoException;->errno:I

    .line 231
    sget p1, Landroid/system/OsConstants;->EACCES:I

    .line 233
    if-ne p0, p1, :cond_e

    .line 235
    new-instance p0, Landroidx/media3/exoplayer/analytics/f4$a;

    .line 237
    const/16 p1, 0x20

    .line 239
    invoke-direct {p0, p1, v2}, Landroidx/media3/exoplayer/analytics/f4$a;-><init>(II)V

    .line 242
    return-object p0

    .line 243
    :cond_e
    new-instance p0, Landroidx/media3/exoplayer/analytics/f4$a;

    .line 245
    const/16 p1, 0x1f

    .line 247
    invoke-direct {p0, p1, v2}, Landroidx/media3/exoplayer/analytics/f4$a;-><init>(II)V

    .line 250
    return-object p0

    .line 251
    :cond_f
    new-instance p0, Landroidx/media3/exoplayer/analytics/f4$a;

    .line 253
    const/16 p1, 0x9

    .line 255
    invoke-direct {p0, p1, v2}, Landroidx/media3/exoplayer/analytics/f4$a;-><init>(II)V

    .line 258
    return-object p0

    .line 259
    :cond_10
    :goto_2
    invoke-static {p1}, Landroidx/media3/common/util/i0;->e(Landroid/content/Context;)Landroidx/media3/common/util/i0;

    .line 262
    move-result-object p0

    .line 263
    invoke-virtual {p0}, Landroidx/media3/common/util/i0;->g()I

    .line 266
    move-result p0

    .line 267
    if-ne p0, v1, :cond_11

    .line 269
    new-instance p0, Landroidx/media3/exoplayer/analytics/f4$a;

    .line 271
    invoke-direct {p0, v6, v2}, Landroidx/media3/exoplayer/analytics/f4$a;-><init>(II)V

    .line 274
    return-object p0

    .line 275
    :cond_11
    invoke-virtual {v4}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 278
    move-result-object p0

    .line 279
    instance-of p1, p0, Ljava/net/UnknownHostException;

    .line 281
    if-eqz p1, :cond_12

    .line 283
    new-instance p0, Landroidx/media3/exoplayer/analytics/f4$a;

    .line 285
    const/4 p1, 0x6

    .line 286
    invoke-direct {p0, p1, v2}, Landroidx/media3/exoplayer/analytics/f4$a;-><init>(II)V

    .line 289
    return-object p0

    .line 290
    :cond_12
    instance-of p0, p0, Ljava/net/SocketTimeoutException;

    .line 292
    if-eqz p0, :cond_13

    .line 294
    new-instance p0, Landroidx/media3/exoplayer/analytics/f4$a;

    .line 296
    const/4 p1, 0x7

    .line 297
    invoke-direct {p0, p1, v2}, Landroidx/media3/exoplayer/analytics/f4$a;-><init>(II)V

    .line 300
    return-object p0

    .line 301
    :cond_13
    if-eqz p2, :cond_14

    .line 303
    check-cast v4, Landroidx/media3/datasource/HttpDataSource$HttpDataSourceException;

    .line 305
    iget p0, v4, Landroidx/media3/datasource/HttpDataSource$HttpDataSourceException;->d:I

    .line 307
    if-ne p0, v1, :cond_14

    .line 309
    new-instance p0, Landroidx/media3/exoplayer/analytics/f4$a;

    .line 311
    const/4 p1, 0x4

    .line 312
    invoke-direct {p0, p1, v2}, Landroidx/media3/exoplayer/analytics/f4$a;-><init>(II)V

    .line 315
    return-object p0

    .line 316
    :cond_14
    new-instance p0, Landroidx/media3/exoplayer/analytics/f4$a;

    .line 318
    const/16 p1, 0x8

    .line 320
    invoke-direct {p0, p1, v2}, Landroidx/media3/exoplayer/analytics/f4$a;-><init>(II)V

    .line 323
    return-object p0

    .line 324
    :cond_15
    :goto_3
    new-instance p0, Landroidx/media3/exoplayer/analytics/f4$a;

    .line 326
    if-eqz p2, :cond_16

    .line 328
    const/16 p1, 0xa

    .line 330
    goto :goto_4

    .line 331
    :cond_16
    const/16 p1, 0xb

    .line 333
    :goto_4
    invoke-direct {p0, p1, v2}, Landroidx/media3/exoplayer/analytics/f4$a;-><init>(II)V

    .line 336
    return-object p0

    .line 337
    :cond_17
    if-eqz v3, :cond_19

    .line 339
    if-eqz v0, :cond_18

    .line 341
    if-ne v0, v1, :cond_19

    .line 343
    :cond_18
    new-instance p0, Landroidx/media3/exoplayer/analytics/f4$a;

    .line 345
    const/16 p1, 0x23

    .line 347
    invoke-direct {p0, p1, v2}, Landroidx/media3/exoplayer/analytics/f4$a;-><init>(II)V

    .line 350
    return-object p0

    .line 351
    :cond_19
    if-eqz v3, :cond_1a

    .line 353
    if-ne v0, v6, :cond_1a

    .line 355
    new-instance p0, Landroidx/media3/exoplayer/analytics/f4$a;

    .line 357
    const/16 p1, 0xf

    .line 359
    invoke-direct {p0, p1, v2}, Landroidx/media3/exoplayer/analytics/f4$a;-><init>(II)V

    .line 362
    return-object p0

    .line 363
    :cond_1a
    if-eqz v3, :cond_1b

    .line 365
    const/4 p0, 0x2

    .line 366
    if-ne v0, p0, :cond_1b

    .line 368
    new-instance p0, Landroidx/media3/exoplayer/analytics/f4$a;

    .line 370
    invoke-direct {p0, v7, v2}, Landroidx/media3/exoplayer/analytics/f4$a;-><init>(II)V

    .line 373
    return-object p0

    .line 374
    :cond_1b
    instance-of p0, v4, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException;

    .line 376
    if-eqz p0, :cond_1c

    .line 378
    check-cast v4, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException;

    .line 380
    iget-object p0, v4, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException;->d:Ljava/lang/String;

    .line 382
    invoke-static {p0}, Landroidx/media3/common/util/r1;->z0(Ljava/lang/String;)I

    .line 385
    move-result p0

    .line 386
    new-instance p1, Landroidx/media3/exoplayer/analytics/f4$a;

    .line 388
    const/16 p2, 0xd

    .line 390
    invoke-direct {p1, p2, p0}, Landroidx/media3/exoplayer/analytics/f4$a;-><init>(II)V

    .line 393
    return-object p1

    .line 394
    :cond_1c
    instance-of p0, v4, Landroidx/media3/exoplayer/mediacodec/MediaCodecDecoderException;

    .line 396
    const/16 p1, 0xe

    .line 398
    if-eqz p0, :cond_1d

    .line 400
    check-cast v4, Landroidx/media3/exoplayer/mediacodec/MediaCodecDecoderException;

    .line 402
    iget p0, v4, Landroidx/media3/exoplayer/mediacodec/MediaCodecDecoderException;->c:I

    .line 404
    new-instance p2, Landroidx/media3/exoplayer/analytics/f4$a;

    .line 406
    invoke-direct {p2, p1, p0}, Landroidx/media3/exoplayer/analytics/f4$a;-><init>(II)V

    .line 409
    return-object p2

    .line 410
    :cond_1d
    instance-of p0, v4, Ljava/lang/OutOfMemoryError;

    .line 412
    if-eqz p0, :cond_1e

    .line 414
    new-instance p0, Landroidx/media3/exoplayer/analytics/f4$a;

    .line 416
    invoke-direct {p0, p1, v2}, Landroidx/media3/exoplayer/analytics/f4$a;-><init>(II)V

    .line 419
    return-object p0

    .line 420
    :cond_1e
    instance-of p0, v4, Landroidx/media3/exoplayer/audio/AudioSink$InitializationException;

    .line 422
    if-eqz p0, :cond_1f

    .line 424
    check-cast v4, Landroidx/media3/exoplayer/audio/AudioSink$InitializationException;

    .line 426
    iget p0, v4, Landroidx/media3/exoplayer/audio/AudioSink$InitializationException;->a:I

    .line 428
    new-instance p1, Landroidx/media3/exoplayer/analytics/f4$a;

    .line 430
    const/16 p2, 0x11

    .line 432
    invoke-direct {p1, p2, p0}, Landroidx/media3/exoplayer/analytics/f4$a;-><init>(II)V

    .line 435
    return-object p1

    .line 436
    :cond_1f
    instance-of p0, v4, Landroidx/media3/exoplayer/audio/AudioSink$WriteException;

    .line 438
    if-eqz p0, :cond_20

    .line 440
    check-cast v4, Landroidx/media3/exoplayer/audio/AudioSink$WriteException;

    .line 442
    iget p0, v4, Landroidx/media3/exoplayer/audio/AudioSink$WriteException;->a:I

    .line 444
    new-instance p1, Landroidx/media3/exoplayer/analytics/f4$a;

    .line 446
    const/16 p2, 0x12

    .line 448
    invoke-direct {p1, p2, p0}, Landroidx/media3/exoplayer/analytics/f4$a;-><init>(II)V

    .line 451
    return-object p1

    .line 452
    :cond_20
    instance-of p0, v4, Landroid/media/MediaCodec$CryptoException;

    .line 454
    if-eqz p0, :cond_21

    .line 456
    check-cast v4, Landroid/media/MediaCodec$CryptoException;

    .line 458
    invoke-virtual {v4}, Landroid/media/MediaCodec$CryptoException;->getErrorCode()I

    .line 461
    move-result p0

    .line 462
    invoke-static {p0}, Landroidx/media3/exoplayer/analytics/f4;->N0(I)I

    .line 465
    move-result p1

    .line 466
    new-instance p2, Landroidx/media3/exoplayer/analytics/f4$a;

    .line 468
    invoke-direct {p2, p1, p0}, Landroidx/media3/exoplayer/analytics/f4$a;-><init>(II)V

    .line 471
    return-object p2

    .line 472
    :cond_21
    new-instance p0, Landroidx/media3/exoplayer/analytics/f4$a;

    .line 474
    const/16 p1, 0x16

    .line 476
    invoke-direct {p0, p1, v2}, Landroidx/media3/exoplayer/analytics/f4$a;-><init>(II)V

    .line 479
    return-object p0
.end method

.method private static R0(Ljava/lang/String;)Landroid/util/Pair;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Landroid/util/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "-"

    .line 3
    invoke-static {p0, v0}, Landroidx/media3/common/util/r1;->z2(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;

    .line 6
    move-result-object p0

    .line 7
    const/4 v0, 0x0

    .line 8
    aget-object v0, p0, v0

    .line 10
    array-length v1, p0

    .line 11
    const/4 v2, 0x2

    .line 12
    if-lt v1, v2, :cond_0

    .line 14
    const/4 v1, 0x1

    .line 15
    aget-object p0, p0, v1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    :goto_0
    invoke-static {v0, p0}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

.method private static T0(Landroid/content/Context;)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/common/util/i0;->e(Landroid/content/Context;)Landroidx/media3/common/util/i0;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroidx/media3/common/util/i0;->g()I

    .line 8
    move-result p0

    .line 9
    packed-switch p0, :pswitch_data_0

    .line 12
    :pswitch_0
    const/4 p0, 0x1

    .line 13
    return p0

    .line 14
    :pswitch_1
    const/4 p0, 0x7

    .line 15
    return p0

    .line 16
    :pswitch_2
    const/16 p0, 0x8

    .line 18
    return p0

    .line 19
    :pswitch_3
    const/4 p0, 0x3

    .line 20
    return p0

    .line 21
    :pswitch_4
    const/4 p0, 0x6

    .line 22
    return p0

    .line 23
    :pswitch_5
    const/4 p0, 0x5

    .line 24
    return p0

    .line 25
    :pswitch_6
    const/4 p0, 0x4

    .line 26
    return p0

    .line 27
    :pswitch_7
    const/4 p0, 0x2

    .line 28
    return p0

    .line 29
    :pswitch_8
    const/16 p0, 0x9

    .line 31
    return p0

    .line 32
    :pswitch_9
    const/4 p0, 0x0

    .line 33
    return p0

    .line 9
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_0
        :pswitch_3
        :pswitch_0
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method private static U0(Landroidx/media3/common/z0;)I
    .locals 2

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/z0;->b:Landroidx/media3/common/z0$h;

    .line 3
    if-nez p0, :cond_0

    .line 5
    const/4 p0, 0x0

    .line 6
    return p0

    .line 7
    :cond_0
    iget-object v0, p0, Landroidx/media3/common/z0$h;->a:Landroid/net/Uri;

    .line 9
    iget-object p0, p0, Landroidx/media3/common/z0$h;->b:Ljava/lang/String;

    .line 11
    invoke-static {v0, p0}, Landroidx/media3/common/util/r1;->i1(Landroid/net/Uri;Ljava/lang/String;)I

    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_3

    .line 17
    const/4 v0, 0x1

    .line 18
    if-eq p0, v0, :cond_2

    .line 20
    const/4 v1, 0x2

    .line 21
    if-eq p0, v1, :cond_1

    .line 23
    return v0

    .line 24
    :cond_1
    const/4 p0, 0x4

    .line 25
    return p0

    .line 26
    :cond_2
    const/4 p0, 0x5

    .line 27
    return p0

    .line 28
    :cond_3
    const/4 p0, 0x3

    .line 29
    return p0
.end method

.method private static V0(I)I
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eq p0, v1, :cond_2

    .line 5
    const/4 v2, 0x3

    .line 6
    if-eq p0, v0, :cond_1

    .line 8
    if-eq p0, v2, :cond_0

    .line 10
    return v1

    .line 11
    :cond_0
    const/4 p0, 0x4

    .line 12
    return p0

    .line 13
    :cond_1
    return v2

    .line 14
    :cond_2
    return v0
.end method

.method private W0(Landroidx/media3/exoplayer/analytics/b$c;)V
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-virtual {p1}, Landroidx/media3/exoplayer/analytics/b$c;->e()I

    .line 5
    move-result v1

    .line 6
    if-ge v0, v1, :cond_2

    .line 8
    invoke-virtual {p1, v0}, Landroidx/media3/exoplayer/analytics/b$c;->c(I)I

    .line 11
    move-result v1

    .line 12
    invoke-virtual {p1, v1}, Landroidx/media3/exoplayer/analytics/b$c;->d(I)Landroidx/media3/exoplayer/analytics/b$b;

    .line 15
    move-result-object v2

    .line 16
    if-nez v1, :cond_0

    .line 18
    iget-object v1, p0, Landroidx/media3/exoplayer/analytics/f4;->q0:Landroidx/media3/exoplayer/analytics/g4;

    .line 20
    invoke-interface {v1, v2}, Landroidx/media3/exoplayer/analytics/g4;->g(Landroidx/media3/exoplayer/analytics/b$b;)V

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    const/16 v3, 0xb

    .line 26
    if-ne v1, v3, :cond_1

    .line 28
    iget-object v1, p0, Landroidx/media3/exoplayer/analytics/f4;->q0:Landroidx/media3/exoplayer/analytics/g4;

    .line 30
    iget v3, p0, Landroidx/media3/exoplayer/analytics/f4;->z0:I

    .line 32
    invoke-interface {v1, v2, v3}, Landroidx/media3/exoplayer/analytics/g4;->c(Landroidx/media3/exoplayer/analytics/b$b;I)V

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    iget-object v1, p0, Landroidx/media3/exoplayer/analytics/f4;->q0:Landroidx/media3/exoplayer/analytics/g4;

    .line 38
    invoke-interface {v1, v2}, Landroidx/media3/exoplayer/analytics/g4;->a(Landroidx/media3/exoplayer/analytics/b$b;)V

    .line 41
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 43
    goto :goto_0

    .line 44
    :cond_2
    return-void
.end method

.method private X0(J)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/f4;->o0:Landroid/content/Context;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/analytics/f4;->T0(Landroid/content/Context;)I

    .line 6
    move-result v0

    .line 7
    iget v1, p0, Landroidx/media3/exoplayer/analytics/f4;->B0:I

    .line 9
    if-eq v0, v1, :cond_0

    .line 11
    iput v0, p0, Landroidx/media3/exoplayer/analytics/f4;->B0:I

    .line 13
    invoke-static {}, Landroidx/media3/exoplayer/analytics/q3;->a()Landroid/media/metrics/NetworkEvent$Builder;

    .line 16
    move-result-object v1

    .line 17
    invoke-static {v1, v0}, Landroidx/media3/exoplayer/analytics/i2;->a(Landroid/media/metrics/NetworkEvent$Builder;I)Landroid/media/metrics/NetworkEvent$Builder;

    .line 20
    move-result-object v0

    .line 21
    iget-wide v1, p0, Landroidx/media3/exoplayer/analytics/f4;->s0:J

    .line 23
    sub-long/2addr p1, v1

    .line 24
    invoke-static {v0, p1, p2}, Landroidx/media3/exoplayer/analytics/j2;->a(Landroid/media/metrics/NetworkEvent$Builder;J)Landroid/media/metrics/NetworkEvent$Builder;

    .line 27
    move-result-object p1

    .line 28
    invoke-static {p1}, Landroidx/media3/exoplayer/analytics/l2;->a(Landroid/media/metrics/NetworkEvent$Builder;)Landroid/media/metrics/NetworkEvent;

    .line 31
    move-result-object p1

    .line 32
    iget-object p2, p0, Landroidx/media3/exoplayer/analytics/f4;->p0:Ljava/util/concurrent/Executor;

    .line 34
    new-instance v0, Landroidx/media3/exoplayer/analytics/b4;

    .line 36
    invoke-direct {v0, p0, p1}, Landroidx/media3/exoplayer/analytics/b4;-><init>(Landroidx/media3/exoplayer/analytics/f4;Landroid/media/metrics/NetworkEvent;)V

    .line 39
    invoke-interface {p2, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 42
    :cond_0
    return-void
.end method

.method private Y0(J)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/f4;->C0:Landroidx/media3/common/PlaybackException;

    .line 3
    if-nez v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v1, p0, Landroidx/media3/exoplayer/analytics/f4;->o0:Landroid/content/Context;

    .line 8
    iget v2, p0, Landroidx/media3/exoplayer/analytics/f4;->K0:I

    .line 10
    const/4 v3, 0x4

    .line 11
    const/4 v4, 0x1

    .line 12
    if-ne v2, v3, :cond_1

    .line 14
    move v2, v4

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    const/4 v2, 0x0

    .line 17
    :goto_0
    invoke-static {v0, v1, v2}, Landroidx/media3/exoplayer/analytics/f4;->Q0(Landroidx/media3/common/PlaybackException;Landroid/content/Context;Z)Landroidx/media3/exoplayer/analytics/f4$a;

    .line 20
    move-result-object v1

    .line 21
    invoke-static {}, Landroidx/media3/exoplayer/analytics/s3;->a()Landroid/media/metrics/PlaybackErrorEvent$Builder;

    .line 24
    move-result-object v2

    .line 25
    iget-wide v5, p0, Landroidx/media3/exoplayer/analytics/f4;->s0:J

    .line 27
    sub-long/2addr p1, v5

    .line 28
    invoke-static {v2, p1, p2}, Landroidx/media3/exoplayer/analytics/u2;->a(Landroid/media/metrics/PlaybackErrorEvent$Builder;J)Landroid/media/metrics/PlaybackErrorEvent$Builder;

    .line 31
    move-result-object p1

    .line 32
    iget p2, v1, Landroidx/media3/exoplayer/analytics/f4$a;->a:I

    .line 34
    invoke-static {p1, p2}, Landroidx/media3/exoplayer/analytics/w2;->a(Landroid/media/metrics/PlaybackErrorEvent$Builder;I)Landroid/media/metrics/PlaybackErrorEvent$Builder;

    .line 37
    move-result-object p1

    .line 38
    iget p2, v1, Landroidx/media3/exoplayer/analytics/f4$a;->b:I

    .line 40
    invoke-static {p1, p2}, Landroidx/media3/exoplayer/analytics/x2;->a(Landroid/media/metrics/PlaybackErrorEvent$Builder;I)Landroid/media/metrics/PlaybackErrorEvent$Builder;

    .line 43
    move-result-object p1

    .line 44
    invoke-static {p1, v0}, Landroidx/media3/exoplayer/analytics/y2;->a(Landroid/media/metrics/PlaybackErrorEvent$Builder;Ljava/lang/Exception;)Landroid/media/metrics/PlaybackErrorEvent$Builder;

    .line 47
    move-result-object p1

    .line 48
    invoke-static {p1}, Landroidx/media3/exoplayer/analytics/z2;->a(Landroid/media/metrics/PlaybackErrorEvent$Builder;)Landroid/media/metrics/PlaybackErrorEvent;

    .line 51
    move-result-object p1

    .line 52
    iget-object p2, p0, Landroidx/media3/exoplayer/analytics/f4;->p0:Ljava/util/concurrent/Executor;

    .line 54
    new-instance v0, Landroidx/media3/exoplayer/analytics/c4;

    .line 56
    invoke-direct {v0, p0, p1}, Landroidx/media3/exoplayer/analytics/c4;-><init>(Landroidx/media3/exoplayer/analytics/f4;Landroid/media/metrics/PlaybackErrorEvent;)V

    .line 59
    invoke-interface {p2, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 62
    iput-boolean v4, p0, Landroidx/media3/exoplayer/analytics/f4;->P0:Z

    .line 64
    const/4 p1, 0x0

    .line 65
    iput-object p1, p0, Landroidx/media3/exoplayer/analytics/f4;->C0:Landroidx/media3/common/PlaybackException;

    .line 67
    return-void
.end method

.method private Z0(Landroidx/media3/common/m1;Landroidx/media3/exoplayer/analytics/b$c;J)V
    .locals 3

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/media3/common/m1;->getPlaybackState()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x2

    .line 6
    const/4 v2, 0x0

    .line 7
    if-eq v0, v1, :cond_0

    .line 9
    iput-boolean v2, p0, Landroidx/media3/exoplayer/analytics/f4;->J0:Z

    .line 11
    :cond_0
    invoke-interface {p1}, Landroidx/media3/common/m1;->e()Landroidx/media3/common/PlaybackException;

    .line 14
    move-result-object v0

    .line 15
    const/4 v1, 0x1

    .line 16
    if-nez v0, :cond_1

    .line 18
    iput-boolean v2, p0, Landroidx/media3/exoplayer/analytics/f4;->L0:Z

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    const/16 v0, 0xa

    .line 23
    invoke-virtual {p2, v0}, Landroidx/media3/exoplayer/analytics/b$c;->a(I)Z

    .line 26
    move-result p2

    .line 27
    if-eqz p2, :cond_2

    .line 29
    iput-boolean v1, p0, Landroidx/media3/exoplayer/analytics/f4;->L0:Z

    .line 31
    :cond_2
    :goto_0
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/analytics/f4;->h1(Landroidx/media3/common/m1;)I

    .line 34
    move-result p1

    .line 35
    iget p2, p0, Landroidx/media3/exoplayer/analytics/f4;->A0:I

    .line 37
    if-eq p2, p1, :cond_3

    .line 39
    iput p1, p0, Landroidx/media3/exoplayer/analytics/f4;->A0:I

    .line 41
    iput-boolean v1, p0, Landroidx/media3/exoplayer/analytics/f4;->P0:Z

    .line 43
    invoke-static {}, Landroidx/media3/exoplayer/analytics/t3;->a()Landroid/media/metrics/PlaybackStateEvent$Builder;

    .line 46
    move-result-object p1

    .line 47
    iget p2, p0, Landroidx/media3/exoplayer/analytics/f4;->A0:I

    .line 49
    invoke-static {p1, p2}, Landroidx/media3/exoplayer/analytics/k3;->a(Landroid/media/metrics/PlaybackStateEvent$Builder;I)Landroid/media/metrics/PlaybackStateEvent$Builder;

    .line 52
    move-result-object p1

    .line 53
    iget-wide v0, p0, Landroidx/media3/exoplayer/analytics/f4;->s0:J

    .line 55
    sub-long/2addr p3, v0

    .line 56
    invoke-static {p1, p3, p4}, Landroidx/media3/exoplayer/analytics/l3;->a(Landroid/media/metrics/PlaybackStateEvent$Builder;J)Landroid/media/metrics/PlaybackStateEvent$Builder;

    .line 59
    move-result-object p1

    .line 60
    invoke-static {p1}, Landroidx/media3/exoplayer/analytics/m3;->a(Landroid/media/metrics/PlaybackStateEvent$Builder;)Landroid/media/metrics/PlaybackStateEvent;

    .line 63
    move-result-object p1

    .line 64
    iget-object p2, p0, Landroidx/media3/exoplayer/analytics/f4;->p0:Ljava/util/concurrent/Executor;

    .line 66
    new-instance p3, Landroidx/media3/exoplayer/analytics/e4;

    .line 68
    invoke-direct {p3, p0, p1}, Landroidx/media3/exoplayer/analytics/e4;-><init>(Landroidx/media3/exoplayer/analytics/f4;Landroid/media/metrics/PlaybackStateEvent;)V

    .line 71
    invoke-interface {p2, p3}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 74
    :cond_3
    return-void
.end method

.method private a1(Landroidx/media3/common/m1;Landroidx/media3/exoplayer/analytics/b$c;J)V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p2, v0}, Landroidx/media3/exoplayer/analytics/b$c;->a(I)Z

    .line 5
    move-result p2

    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz p2, :cond_3

    .line 9
    invoke-interface {p1}, Landroidx/media3/common/m1;->W()Landroidx/media3/common/x4;

    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1, v0}, Landroidx/media3/common/x4;->e(I)Z

    .line 16
    move-result p2

    .line 17
    const/4 v0, 0x1

    .line 18
    invoke-virtual {p1, v0}, Landroidx/media3/common/x4;->e(I)Z

    .line 21
    move-result v0

    .line 22
    const/4 v2, 0x3

    .line 23
    invoke-virtual {p1, v2}, Landroidx/media3/common/x4;->e(I)Z

    .line 26
    move-result p1

    .line 27
    if-nez p2, :cond_0

    .line 29
    if-nez v0, :cond_0

    .line 31
    if-eqz p1, :cond_3

    .line 33
    :cond_0
    const/4 v2, 0x0

    .line 34
    if-nez p2, :cond_1

    .line 36
    invoke-direct {p0, p3, p4, v1, v2}, Landroidx/media3/exoplayer/analytics/f4;->f1(JLandroidx/media3/common/m0;I)V

    .line 39
    :cond_1
    if-nez v0, :cond_2

    .line 41
    invoke-direct {p0, p3, p4, v1, v2}, Landroidx/media3/exoplayer/analytics/f4;->b1(JLandroidx/media3/common/m0;I)V

    .line 44
    :cond_2
    if-nez p1, :cond_3

    .line 46
    invoke-direct {p0, p3, p4, v1, v2}, Landroidx/media3/exoplayer/analytics/f4;->d1(JLandroidx/media3/common/m0;I)V

    .line 49
    :cond_3
    iget-object p1, p0, Landroidx/media3/exoplayer/analytics/f4;->D0:Landroidx/media3/exoplayer/analytics/f4$b;

    .line 51
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/analytics/f4;->K0(Landroidx/media3/exoplayer/analytics/f4$b;)Z

    .line 54
    move-result p1

    .line 55
    if-eqz p1, :cond_4

    .line 57
    iget-object p1, p0, Landroidx/media3/exoplayer/analytics/f4;->D0:Landroidx/media3/exoplayer/analytics/f4$b;

    .line 59
    iget-object p2, p1, Landroidx/media3/exoplayer/analytics/f4$b;->a:Landroidx/media3/common/m0;

    .line 61
    iget v0, p2, Landroidx/media3/common/m0;->x:I

    .line 63
    const/4 v2, -0x1

    .line 64
    if-eq v0, v2, :cond_4

    .line 66
    iget p1, p1, Landroidx/media3/exoplayer/analytics/f4$b;->b:I

    .line 68
    invoke-direct {p0, p3, p4, p2, p1}, Landroidx/media3/exoplayer/analytics/f4;->f1(JLandroidx/media3/common/m0;I)V

    .line 71
    iput-object v1, p0, Landroidx/media3/exoplayer/analytics/f4;->D0:Landroidx/media3/exoplayer/analytics/f4$b;

    .line 73
    :cond_4
    iget-object p1, p0, Landroidx/media3/exoplayer/analytics/f4;->E0:Landroidx/media3/exoplayer/analytics/f4$b;

    .line 75
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/analytics/f4;->K0(Landroidx/media3/exoplayer/analytics/f4$b;)Z

    .line 78
    move-result p1

    .line 79
    if-eqz p1, :cond_5

    .line 81
    iget-object p1, p0, Landroidx/media3/exoplayer/analytics/f4;->E0:Landroidx/media3/exoplayer/analytics/f4$b;

    .line 83
    iget-object p2, p1, Landroidx/media3/exoplayer/analytics/f4$b;->a:Landroidx/media3/common/m0;

    .line 85
    iget p1, p1, Landroidx/media3/exoplayer/analytics/f4$b;->b:I

    .line 87
    invoke-direct {p0, p3, p4, p2, p1}, Landroidx/media3/exoplayer/analytics/f4;->b1(JLandroidx/media3/common/m0;I)V

    .line 90
    iput-object v1, p0, Landroidx/media3/exoplayer/analytics/f4;->E0:Landroidx/media3/exoplayer/analytics/f4$b;

    .line 92
    :cond_5
    iget-object p1, p0, Landroidx/media3/exoplayer/analytics/f4;->F0:Landroidx/media3/exoplayer/analytics/f4$b;

    .line 94
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/analytics/f4;->K0(Landroidx/media3/exoplayer/analytics/f4$b;)Z

    .line 97
    move-result p1

    .line 98
    if-eqz p1, :cond_6

    .line 100
    iget-object p1, p0, Landroidx/media3/exoplayer/analytics/f4;->F0:Landroidx/media3/exoplayer/analytics/f4$b;

    .line 102
    iget-object p2, p1, Landroidx/media3/exoplayer/analytics/f4$b;->a:Landroidx/media3/common/m0;

    .line 104
    iget p1, p1, Landroidx/media3/exoplayer/analytics/f4$b;->b:I

    .line 106
    invoke-direct {p0, p3, p4, p2, p1}, Landroidx/media3/exoplayer/analytics/f4;->d1(JLandroidx/media3/common/m0;I)V

    .line 109
    iput-object v1, p0, Landroidx/media3/exoplayer/analytics/f4;->F0:Landroidx/media3/exoplayer/analytics/f4$b;

    .line 111
    :cond_6
    return-void
.end method

.method private b1(JLandroidx/media3/common/m0;I)V
    .locals 6
    .param p3    # Landroidx/media3/common/m0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/f4;->H0:Landroidx/media3/common/m0;

    .line 3
    invoke-static {v0, p3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/f4;->H0:Landroidx/media3/common/m0;

    .line 12
    if-nez v0, :cond_1

    .line 14
    if-nez p4, :cond_1

    .line 16
    const/4 p4, 0x1

    .line 17
    :cond_1
    move v5, p4

    .line 18
    iput-object p3, p0, Landroidx/media3/exoplayer/analytics/f4;->H0:Landroidx/media3/common/m0;

    .line 20
    const/4 v1, 0x0

    .line 21
    move-object v0, p0

    .line 22
    move-wide v2, p1

    .line 23
    move-object v4, p3

    .line 24
    invoke-direct/range {v0 .. v5}, Landroidx/media3/exoplayer/analytics/f4;->g1(IJLandroidx/media3/common/m0;I)V

    .line 27
    return-void
.end method

.method private c1(Landroidx/media3/common/m1;Landroidx/media3/exoplayer/analytics/b$c;)V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p2, v0}, Landroidx/media3/exoplayer/analytics/b$c;->a(I)Z

    .line 5
    move-result v1

    .line 6
    if-eqz v1, :cond_0

    .line 8
    invoke-virtual {p2, v0}, Landroidx/media3/exoplayer/analytics/b$c;->d(I)Landroidx/media3/exoplayer/analytics/b$b;

    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Landroidx/media3/exoplayer/analytics/f4;->y0:Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 14
    if-eqz v1, :cond_0

    .line 16
    iget-object v1, v0, Landroidx/media3/exoplayer/analytics/b$b;->b:Landroidx/media3/common/o4;

    .line 18
    iget-object v0, v0, Landroidx/media3/exoplayer/analytics/b$b;->d:Landroidx/media3/exoplayer/source/s0$b;

    .line 20
    invoke-direct {p0, v1, v0}, Landroidx/media3/exoplayer/analytics/f4;->e1(Landroidx/media3/common/o4;Landroidx/media3/exoplayer/source/s0$b;)V

    .line 23
    :cond_0
    const/4 v0, 0x2

    .line 24
    invoke-virtual {p2, v0}, Landroidx/media3/exoplayer/analytics/b$c;->a(I)Z

    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_1

    .line 30
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/f4;->y0:Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 32
    if-eqz v0, :cond_1

    .line 34
    invoke-interface {p1}, Landroidx/media3/common/m1;->W()Landroidx/media3/common/x4;

    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p1}, Landroidx/media3/common/x4;->c()Lcom/google/common/collect/k6;

    .line 41
    move-result-object p1

    .line 42
    invoke-static {p1}, Landroidx/media3/exoplayer/analytics/f4;->O0(Lcom/google/common/collect/k6;)Landroidx/media3/common/DrmInitData;

    .line 45
    move-result-object p1

    .line 46
    if-eqz p1, :cond_1

    .line 48
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/f4;->y0:Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 50
    invoke-static {v0}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    invoke-static {v0}, Landroidx/media3/exoplayer/analytics/q2;->a(Ljava/lang/Object;)Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 56
    move-result-object v0

    .line 57
    invoke-static {p1}, Landroidx/media3/exoplayer/analytics/f4;->P0(Landroidx/media3/common/DrmInitData;)I

    .line 60
    move-result p1

    .line 61
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/analytics/r2;->a(Landroid/media/metrics/PlaybackMetrics$Builder;I)Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 64
    :cond_1
    const/16 p1, 0x3f3

    .line 66
    invoke-virtual {p2, p1}, Landroidx/media3/exoplayer/analytics/b$c;->a(I)Z

    .line 69
    move-result p1

    .line 70
    if-eqz p1, :cond_2

    .line 72
    iget p1, p0, Landroidx/media3/exoplayer/analytics/f4;->O0:I

    .line 74
    add-int/lit8 p1, p1, 0x1

    .line 76
    iput p1, p0, Landroidx/media3/exoplayer/analytics/f4;->O0:I

    .line 78
    :cond_2
    return-void
.end method

.method private d1(JLandroidx/media3/common/m0;I)V
    .locals 6
    .param p3    # Landroidx/media3/common/m0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/f4;->I0:Landroidx/media3/common/m0;

    .line 3
    invoke-static {v0, p3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/f4;->I0:Landroidx/media3/common/m0;

    .line 12
    if-nez v0, :cond_1

    .line 14
    if-nez p4, :cond_1

    .line 16
    const/4 p4, 0x1

    .line 17
    :cond_1
    move v5, p4

    .line 18
    iput-object p3, p0, Landroidx/media3/exoplayer/analytics/f4;->I0:Landroidx/media3/common/m0;

    .line 20
    const/4 v1, 0x2

    .line 21
    move-object v0, p0

    .line 22
    move-wide v2, p1

    .line 23
    move-object v4, p3

    .line 24
    invoke-direct/range {v0 .. v5}, Landroidx/media3/exoplayer/analytics/f4;->g1(IJLandroidx/media3/common/m0;I)V

    .line 27
    return-void
.end method

.method private e1(Landroidx/media3/common/o4;Landroidx/media3/exoplayer/source/s0$b;)V
    .locals 5
    .param p2    # Landroidx/media3/exoplayer/source/s0$b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation runtime Lxc/m;
        value = {
            "metricsBuilder"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/f4;->y0:Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 3
    if-nez p2, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object p2, p2, Landroidx/media3/exoplayer/source/s0$b;->a:Ljava/lang/Object;

    .line 8
    invoke-virtual {p1, p2}, Landroidx/media3/common/o4;->i(Ljava/lang/Object;)I

    .line 11
    move-result p2

    .line 12
    const/4 v1, -0x1

    .line 13
    if-ne p2, v1, :cond_1

    .line 15
    :goto_0
    return-void

    .line 16
    :cond_1
    iget-object v1, p0, Landroidx/media3/exoplayer/analytics/f4;->u0:Landroidx/media3/common/o4$b;

    .line 18
    const/4 v2, 0x0

    .line 19
    invoke-virtual {p1, p2, v1, v2}, Landroidx/media3/common/o4;->n(ILandroidx/media3/common/o4$b;Z)Landroidx/media3/common/o4$b;

    .line 22
    iget-object p2, p0, Landroidx/media3/exoplayer/analytics/f4;->u0:Landroidx/media3/common/o4$b;

    .line 24
    iget p2, p2, Landroidx/media3/common/o4$b;->c:I

    .line 26
    iget-object v1, p0, Landroidx/media3/exoplayer/analytics/f4;->t0:Landroidx/media3/common/o4$d;

    .line 28
    invoke-virtual {p1, p2, v1}, Landroidx/media3/common/o4;->w(ILandroidx/media3/common/o4$d;)Landroidx/media3/common/o4$d;

    .line 31
    iget-object p1, p0, Landroidx/media3/exoplayer/analytics/f4;->t0:Landroidx/media3/common/o4$d;

    .line 33
    iget-object p1, p1, Landroidx/media3/common/o4$d;->c:Landroidx/media3/common/z0;

    .line 35
    invoke-static {p1}, Landroidx/media3/exoplayer/analytics/f4;->U0(Landroidx/media3/common/z0;)I

    .line 38
    move-result p1

    .line 39
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/analytics/n2;->a(Landroid/media/metrics/PlaybackMetrics$Builder;I)Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 42
    iget-object p1, p0, Landroidx/media3/exoplayer/analytics/f4;->t0:Landroidx/media3/common/o4$d;

    .line 44
    iget-wide v1, p1, Landroidx/media3/common/o4$d;->m:J

    .line 46
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 51
    cmp-long p2, v1, v3

    .line 53
    if-eqz p2, :cond_2

    .line 55
    iget-boolean p2, p1, Landroidx/media3/common/o4$d;->k:Z

    .line 57
    if-nez p2, :cond_2

    .line 59
    iget-boolean p2, p1, Landroidx/media3/common/o4$d;->i:Z

    .line 61
    if-nez p2, :cond_2

    .line 63
    invoke-virtual {p1}, Landroidx/media3/common/o4$d;->j()Z

    .line 66
    move-result p1

    .line 67
    if-nez p1, :cond_2

    .line 69
    iget-object p1, p0, Landroidx/media3/exoplayer/analytics/f4;->t0:Landroidx/media3/common/o4$d;

    .line 71
    iget-wide p1, p1, Landroidx/media3/common/o4$d;->m:J

    .line 73
    invoke-static {p1, p2}, Landroidx/media3/common/util/r1;->Q2(J)J

    .line 76
    move-result-wide p1

    .line 77
    invoke-static {v0, p1, p2}, Landroidx/media3/exoplayer/analytics/o2;->a(Landroid/media/metrics/PlaybackMetrics$Builder;J)Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 80
    :cond_2
    iget-object p1, p0, Landroidx/media3/exoplayer/analytics/f4;->t0:Landroidx/media3/common/o4$d;

    .line 82
    invoke-virtual {p1}, Landroidx/media3/common/o4$d;->j()Z

    .line 85
    move-result p1

    .line 86
    const/4 p2, 0x1

    .line 87
    if-eqz p1, :cond_3

    .line 89
    const/4 p1, 0x2

    .line 90
    goto :goto_1

    .line 91
    :cond_3
    move p1, p2

    .line 92
    :goto_1
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/analytics/p2;->a(Landroid/media/metrics/PlaybackMetrics$Builder;I)Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 95
    iput-boolean p2, p0, Landroidx/media3/exoplayer/analytics/f4;->P0:Z

    .line 97
    return-void
.end method

.method private f1(JLandroidx/media3/common/m0;I)V
    .locals 6
    .param p3    # Landroidx/media3/common/m0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/f4;->G0:Landroidx/media3/common/m0;

    .line 3
    invoke-static {v0, p3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/f4;->G0:Landroidx/media3/common/m0;

    .line 12
    if-nez v0, :cond_1

    .line 14
    if-nez p4, :cond_1

    .line 16
    const/4 p4, 0x1

    .line 17
    :cond_1
    move v5, p4

    .line 18
    iput-object p3, p0, Landroidx/media3/exoplayer/analytics/f4;->G0:Landroidx/media3/common/m0;

    .line 20
    const/4 v1, 0x1

    .line 21
    move-object v0, p0

    .line 22
    move-wide v2, p1

    .line 23
    move-object v4, p3

    .line 24
    invoke-direct/range {v0 .. v5}, Landroidx/media3/exoplayer/analytics/f4;->g1(IJLandroidx/media3/common/m0;I)V

    .line 27
    return-void
.end method

.method private g1(IJLandroidx/media3/common/m0;I)V
    .locals 2
    .param p4    # Landroidx/media3/common/m0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/media3/exoplayer/analytics/p3;->a(I)Landroid/media/metrics/TrackChangeEvent$Builder;

    .line 4
    move-result-object p1

    .line 5
    iget-wide v0, p0, Landroidx/media3/exoplayer/analytics/f4;->s0:J

    .line 7
    sub-long/2addr p2, v0

    .line 8
    invoke-static {p1, p2, p3}, Landroidx/media3/exoplayer/analytics/k2;->a(Landroid/media/metrics/TrackChangeEvent$Builder;J)Landroid/media/metrics/TrackChangeEvent$Builder;

    .line 11
    move-result-object p1

    .line 12
    const/4 p2, 0x1

    .line 13
    if-eqz p4, :cond_9

    .line 15
    invoke-static {p1, p2}, Landroidx/media3/exoplayer/analytics/w3;->a(Landroid/media/metrics/TrackChangeEvent$Builder;I)Landroid/media/metrics/TrackChangeEvent$Builder;

    .line 18
    invoke-static {p5}, Landroidx/media3/exoplayer/analytics/f4;->V0(I)I

    .line 21
    move-result p3

    .line 22
    invoke-static {p1, p3}, Landroidx/media3/exoplayer/analytics/y3;->a(Landroid/media/metrics/TrackChangeEvent$Builder;I)Landroid/media/metrics/TrackChangeEvent$Builder;

    .line 25
    iget-object p3, p4, Landroidx/media3/common/m0;->o:Ljava/lang/String;

    .line 27
    if-eqz p3, :cond_0

    .line 29
    invoke-static {p1, p3}, Landroidx/media3/exoplayer/analytics/z3;->a(Landroid/media/metrics/TrackChangeEvent$Builder;Ljava/lang/String;)Landroid/media/metrics/TrackChangeEvent$Builder;

    .line 32
    :cond_0
    iget-object p3, p4, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 34
    if-eqz p3, :cond_1

    .line 36
    invoke-static {p1, p3}, Landroidx/media3/exoplayer/analytics/a2;->a(Landroid/media/metrics/TrackChangeEvent$Builder;Ljava/lang/String;)Landroid/media/metrics/TrackChangeEvent$Builder;

    .line 39
    :cond_1
    iget-object p3, p4, Landroidx/media3/common/m0;->k:Ljava/lang/String;

    .line 41
    if-eqz p3, :cond_2

    .line 43
    invoke-static {p1, p3}, Landroidx/media3/exoplayer/analytics/b2;->a(Landroid/media/metrics/TrackChangeEvent$Builder;Ljava/lang/String;)Landroid/media/metrics/TrackChangeEvent$Builder;

    .line 46
    :cond_2
    iget p3, p4, Landroidx/media3/common/m0;->j:I

    .line 48
    const/4 p5, -0x1

    .line 49
    if-eq p3, p5, :cond_3

    .line 51
    invoke-static {p1, p3}, Landroidx/media3/exoplayer/analytics/c2;->a(Landroid/media/metrics/TrackChangeEvent$Builder;I)Landroid/media/metrics/TrackChangeEvent$Builder;

    .line 54
    :cond_3
    iget p3, p4, Landroidx/media3/common/m0;->w:I

    .line 56
    if-eq p3, p5, :cond_4

    .line 58
    invoke-static {p1, p3}, Landroidx/media3/exoplayer/analytics/d2;->a(Landroid/media/metrics/TrackChangeEvent$Builder;I)Landroid/media/metrics/TrackChangeEvent$Builder;

    .line 61
    :cond_4
    iget p3, p4, Landroidx/media3/common/m0;->x:I

    .line 63
    if-eq p3, p5, :cond_5

    .line 65
    invoke-static {p1, p3}, Landroidx/media3/exoplayer/analytics/e2;->a(Landroid/media/metrics/TrackChangeEvent$Builder;I)Landroid/media/metrics/TrackChangeEvent$Builder;

    .line 68
    :cond_5
    iget p3, p4, Landroidx/media3/common/m0;->H:I

    .line 70
    if-eq p3, p5, :cond_6

    .line 72
    invoke-static {p1, p3}, Landroidx/media3/exoplayer/analytics/f2;->a(Landroid/media/metrics/TrackChangeEvent$Builder;I)Landroid/media/metrics/TrackChangeEvent$Builder;

    .line 75
    :cond_6
    iget p3, p4, Landroidx/media3/common/m0;->I:I

    .line 77
    if-eq p3, p5, :cond_7

    .line 79
    invoke-static {p1, p3}, Landroidx/media3/exoplayer/analytics/v2;->a(Landroid/media/metrics/TrackChangeEvent$Builder;I)Landroid/media/metrics/TrackChangeEvent$Builder;

    .line 82
    :cond_7
    iget-object p3, p4, Landroidx/media3/common/m0;->d:Ljava/lang/String;

    .line 84
    if-eqz p3, :cond_8

    .line 86
    invoke-static {p3}, Landroidx/media3/exoplayer/analytics/f4;->R0(Ljava/lang/String;)Landroid/util/Pair;

    .line 89
    move-result-object p3

    .line 90
    iget-object p5, p3, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 92
    check-cast p5, Ljava/lang/String;

    .line 94
    invoke-static {p1, p5}, Landroidx/media3/exoplayer/analytics/g3;->a(Landroid/media/metrics/TrackChangeEvent$Builder;Ljava/lang/String;)Landroid/media/metrics/TrackChangeEvent$Builder;

    .line 97
    iget-object p3, p3, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 99
    if-eqz p3, :cond_8

    .line 101
    check-cast p3, Ljava/lang/String;

    .line 103
    invoke-static {p1, p3}, Landroidx/media3/exoplayer/analytics/r3;->a(Landroid/media/metrics/TrackChangeEvent$Builder;Ljava/lang/String;)Landroid/media/metrics/TrackChangeEvent$Builder;

    .line 106
    :cond_8
    iget p3, p4, Landroidx/media3/common/m0;->A:F

    .line 108
    const/high16 p4, -0x40800000    # -1.0f

    .line 110
    cmpl-float p4, p3, p4

    .line 112
    if-eqz p4, :cond_a

    .line 114
    invoke-static {p1, p3}, Landroidx/media3/exoplayer/analytics/v3;->a(Landroid/media/metrics/TrackChangeEvent$Builder;F)Landroid/media/metrics/TrackChangeEvent$Builder;

    .line 117
    goto :goto_0

    .line 118
    :cond_9
    const/4 p3, 0x0

    .line 119
    invoke-static {p1, p3}, Landroidx/media3/exoplayer/analytics/w3;->a(Landroid/media/metrics/TrackChangeEvent$Builder;I)Landroid/media/metrics/TrackChangeEvent$Builder;

    .line 122
    :cond_a
    :goto_0
    iput-boolean p2, p0, Landroidx/media3/exoplayer/analytics/f4;->P0:Z

    .line 124
    invoke-static {p1}, Landroidx/media3/exoplayer/analytics/x3;->a(Landroid/media/metrics/TrackChangeEvent$Builder;)Landroid/media/metrics/TrackChangeEvent;

    .line 127
    move-result-object p1

    .line 128
    iget-object p2, p0, Landroidx/media3/exoplayer/analytics/f4;->p0:Ljava/util/concurrent/Executor;

    .line 130
    new-instance p3, Landroidx/media3/exoplayer/analytics/a4;

    .line 132
    invoke-direct {p3, p0, p1}, Landroidx/media3/exoplayer/analytics/a4;-><init>(Landroidx/media3/exoplayer/analytics/f4;Landroid/media/metrics/TrackChangeEvent;)V

    .line 135
    invoke-interface {p2, p3}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 138
    return-void
.end method

.method private h1(Landroidx/media3/common/m1;)I
    .locals 4

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/media3/common/m1;->getPlaybackState()I

    .line 4
    move-result v0

    .line 5
    iget-boolean v1, p0, Landroidx/media3/exoplayer/analytics/f4;->J0:Z

    .line 7
    if-eqz v1, :cond_0

    .line 9
    const/4 p1, 0x5

    .line 10
    return p1

    .line 11
    :cond_0
    iget-boolean v1, p0, Landroidx/media3/exoplayer/analytics/f4;->L0:Z

    .line 13
    if-eqz v1, :cond_1

    .line 15
    const/16 p1, 0xd

    .line 17
    return p1

    .line 18
    :cond_1
    const/4 v1, 0x4

    .line 19
    if-ne v0, v1, :cond_2

    .line 21
    const/16 p1, 0xb

    .line 23
    return p1

    .line 24
    :cond_2
    const/16 v2, 0xc

    .line 26
    const/4 v3, 0x2

    .line 27
    if-ne v0, v3, :cond_7

    .line 29
    iget v0, p0, Landroidx/media3/exoplayer/analytics/f4;->A0:I

    .line 31
    if-eqz v0, :cond_6

    .line 33
    if-eq v0, v3, :cond_6

    .line 35
    if-ne v0, v2, :cond_3

    .line 37
    goto :goto_0

    .line 38
    :cond_3
    invoke-interface {p1}, Landroidx/media3/common/m1;->p0()Z

    .line 41
    move-result v0

    .line 42
    if-nez v0, :cond_4

    .line 44
    const/4 p1, 0x7

    .line 45
    return p1

    .line 46
    :cond_4
    invoke-interface {p1}, Landroidx/media3/common/m1;->M1()I

    .line 49
    move-result p1

    .line 50
    if-eqz p1, :cond_5

    .line 52
    const/16 p1, 0xa

    .line 54
    return p1

    .line 55
    :cond_5
    const/4 p1, 0x6

    .line 56
    return p1

    .line 57
    :cond_6
    :goto_0
    return v3

    .line 58
    :cond_7
    const/4 v3, 0x3

    .line 59
    if-ne v0, v3, :cond_a

    .line 61
    invoke-interface {p1}, Landroidx/media3/common/m1;->p0()Z

    .line 64
    move-result v0

    .line 65
    if-nez v0, :cond_8

    .line 67
    return v1

    .line 68
    :cond_8
    invoke-interface {p1}, Landroidx/media3/common/m1;->M1()I

    .line 71
    move-result p1

    .line 72
    if-eqz p1, :cond_9

    .line 74
    const/16 p1, 0x9

    .line 76
    return p1

    .line 77
    :cond_9
    return v3

    .line 78
    :cond_a
    const/4 p1, 0x1

    .line 79
    if-ne v0, p1, :cond_b

    .line 81
    iget p1, p0, Landroidx/media3/exoplayer/analytics/f4;->A0:I

    .line 83
    if-eqz p1, :cond_b

    .line 85
    return v2

    .line 86
    :cond_b
    iget p1, p0, Landroidx/media3/exoplayer/analytics/f4;->A0:I

    .line 88
    return p1
.end method


# virtual methods
.method public B0(Landroidx/media3/exoplayer/analytics/b$b;Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public D0(Landroidx/media3/exoplayer/analytics/b$b;Ljava/lang/String;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/media3/exoplayer/analytics/b$b;->d:Landroidx/media3/exoplayer/source/s0$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/s0$b;->c()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    return-void

    .line 12
    :cond_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/analytics/f4;->M0()V

    .line 15
    iput-object p2, p0, Landroidx/media3/exoplayer/analytics/f4;->x0:Ljava/lang/String;

    .line 17
    invoke-static {}, Landroidx/media3/exoplayer/analytics/u3;->a()Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 20
    move-result-object p2

    .line 21
    const-string v0, "AndroidXMedia3"

    .line 23
    invoke-static {p2, v0}, Landroidx/media3/exoplayer/analytics/s2;->a(Landroid/media/metrics/PlaybackMetrics$Builder;Ljava/lang/String;)Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 26
    move-result-object p2

    .line 27
    const-string v0, "1.10.1"

    .line 29
    invoke-static {p2, v0}, Landroidx/media3/exoplayer/analytics/t2;->a(Landroid/media/metrics/PlaybackMetrics$Builder;Ljava/lang/String;)Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 32
    move-result-object p2

    .line 33
    iput-object p2, p0, Landroidx/media3/exoplayer/analytics/f4;->y0:Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 35
    iget-object p2, p1, Landroidx/media3/exoplayer/analytics/b$b;->b:Landroidx/media3/common/o4;

    .line 37
    iget-object p1, p1, Landroidx/media3/exoplayer/analytics/b$b;->d:Landroidx/media3/exoplayer/source/s0$b;

    .line 39
    invoke-direct {p0, p2, p1}, Landroidx/media3/exoplayer/analytics/f4;->e1(Landroidx/media3/common/o4;Landroidx/media3/exoplayer/source/s0$b;)V

    .line 42
    return-void
.end method

.method public G(Landroidx/media3/exoplayer/analytics/b$b;Ljava/lang/String;Z)V
    .locals 0

    .prologue
    .line 1
    iget-object p1, p1, Landroidx/media3/exoplayer/analytics/b$b;->d:Landroidx/media3/exoplayer/source/s0$b;

    .line 3
    if-eqz p1, :cond_0

    .line 5
    invoke-virtual {p1}, Landroidx/media3/exoplayer/source/s0$b;->c()Z

    .line 8
    move-result p1

    .line 9
    if-nez p1, :cond_2

    .line 11
    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/analytics/f4;->x0:Ljava/lang/String;

    .line 13
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    move-result p1

    .line 17
    if-nez p1, :cond_1

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    invoke-direct {p0}, Landroidx/media3/exoplayer/analytics/f4;->M0()V

    .line 23
    :cond_2
    :goto_0
    iget-object p1, p0, Landroidx/media3/exoplayer/analytics/f4;->v0:Ljava/util/HashMap;

    .line 25
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    iget-object p1, p0, Landroidx/media3/exoplayer/analytics/f4;->w0:Ljava/util/HashMap;

    .line 30
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    return-void
.end method

.method public H(Landroidx/media3/exoplayer/analytics/b$b;Landroidx/media3/common/b5;)V
    .locals 3

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/analytics/f4;->D0:Landroidx/media3/exoplayer/analytics/f4$b;

    .line 3
    if-eqz p1, :cond_0

    .line 5
    iget-object v0, p1, Landroidx/media3/exoplayer/analytics/f4$b;->a:Landroidx/media3/common/m0;

    .line 7
    iget v1, v0, Landroidx/media3/common/m0;->x:I

    .line 9
    const/4 v2, -0x1

    .line 10
    if-ne v1, v2, :cond_0

    .line 12
    invoke-virtual {v0}, Landroidx/media3/common/m0;->b()Landroidx/media3/common/m0$b;

    .line 15
    move-result-object v0

    .line 16
    iget v1, p2, Landroidx/media3/common/b5;->a:I

    .line 18
    invoke-virtual {v0, v1}, Landroidx/media3/common/m0$b;->H0(I)Landroidx/media3/common/m0$b;

    .line 21
    iget p2, p2, Landroidx/media3/common/b5;->b:I

    .line 23
    invoke-virtual {v0, p2}, Landroidx/media3/common/m0$b;->i0(I)Landroidx/media3/common/m0$b;

    .line 26
    invoke-virtual {v0}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 29
    move-result-object p2

    .line 30
    new-instance v0, Landroidx/media3/exoplayer/analytics/f4$b;

    .line 32
    iget v1, p1, Landroidx/media3/exoplayer/analytics/f4$b;->b:I

    .line 34
    iget-object p1, p1, Landroidx/media3/exoplayer/analytics/f4$b;->c:Ljava/lang/String;

    .line 36
    invoke-direct {v0, p2, v1, p1}, Landroidx/media3/exoplayer/analytics/f4$b;-><init>(Landroidx/media3/common/m0;ILjava/lang/String;)V

    .line 39
    iput-object v0, p0, Landroidx/media3/exoplayer/analytics/f4;->D0:Landroidx/media3/exoplayer/analytics/f4$b;

    .line 41
    :cond_0
    return-void
.end method

.method public K(Landroidx/media3/exoplayer/analytics/b$b;Landroidx/media3/exoplayer/source/g0;)V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/media3/exoplayer/analytics/b$b;->d:Landroidx/media3/exoplayer/source/s0$b;

    .line 3
    if-nez v0, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    new-instance v0, Landroidx/media3/exoplayer/analytics/f4$b;

    .line 8
    iget-object v1, p2, Landroidx/media3/exoplayer/source/g0;->c:Landroidx/media3/common/m0;

    .line 10
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    iget v2, p2, Landroidx/media3/exoplayer/source/g0;->d:I

    .line 15
    iget-object v3, p0, Landroidx/media3/exoplayer/analytics/f4;->q0:Landroidx/media3/exoplayer/analytics/g4;

    .line 17
    iget-object v4, p1, Landroidx/media3/exoplayer/analytics/b$b;->b:Landroidx/media3/common/o4;

    .line 19
    iget-object p1, p1, Landroidx/media3/exoplayer/analytics/b$b;->d:Landroidx/media3/exoplayer/source/s0$b;

    .line 21
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    invoke-interface {v3, v4, p1}, Landroidx/media3/exoplayer/analytics/g4;->e(Landroidx/media3/common/o4;Landroidx/media3/exoplayer/source/s0$b;)Ljava/lang/String;

    .line 27
    move-result-object p1

    .line 28
    invoke-direct {v0, v1, v2, p1}, Landroidx/media3/exoplayer/analytics/f4$b;-><init>(Landroidx/media3/common/m0;ILjava/lang/String;)V

    .line 31
    iget p1, p2, Landroidx/media3/exoplayer/source/g0;->b:I

    .line 33
    if-eqz p1, :cond_3

    .line 35
    const/4 p2, 0x1

    .line 36
    if-eq p1, p2, :cond_2

    .line 38
    const/4 p2, 0x2

    .line 39
    if-eq p1, p2, :cond_3

    .line 41
    const/4 p2, 0x3

    .line 42
    if-eq p1, p2, :cond_1

    .line 44
    :goto_0
    return-void

    .line 45
    :cond_1
    iput-object v0, p0, Landroidx/media3/exoplayer/analytics/f4;->F0:Landroidx/media3/exoplayer/analytics/f4$b;

    .line 47
    return-void

    .line 48
    :cond_2
    iput-object v0, p0, Landroidx/media3/exoplayer/analytics/f4;->E0:Landroidx/media3/exoplayer/analytics/f4$b;

    .line 50
    return-void

    .line 51
    :cond_3
    iput-object v0, p0, Landroidx/media3/exoplayer/analytics/f4;->D0:Landroidx/media3/exoplayer/analytics/f4$b;

    .line 53
    return-void
.end method

.method public L(Landroidx/media3/common/m1;Landroidx/media3/exoplayer/analytics/b$c;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p2}, Landroidx/media3/exoplayer/analytics/b$c;->e()I

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-direct {p0, p2}, Landroidx/media3/exoplayer/analytics/f4;->W0(Landroidx/media3/exoplayer/analytics/b$c;)V

    .line 11
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 14
    move-result-wide v0

    .line 15
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/analytics/f4;->c1(Landroidx/media3/common/m1;Landroidx/media3/exoplayer/analytics/b$c;)V

    .line 18
    invoke-direct {p0, v0, v1}, Landroidx/media3/exoplayer/analytics/f4;->Y0(J)V

    .line 21
    invoke-direct {p0, p1, p2, v0, v1}, Landroidx/media3/exoplayer/analytics/f4;->a1(Landroidx/media3/common/m1;Landroidx/media3/exoplayer/analytics/b$c;J)V

    .line 24
    invoke-direct {p0, v0, v1}, Landroidx/media3/exoplayer/analytics/f4;->X0(J)V

    .line 27
    invoke-direct {p0, p1, p2, v0, v1}, Landroidx/media3/exoplayer/analytics/f4;->Z0(Landroidx/media3/common/m1;Landroidx/media3/exoplayer/analytics/b$c;J)V

    .line 30
    const/16 p1, 0x404

    .line 32
    invoke-virtual {p2, p1}, Landroidx/media3/exoplayer/analytics/b$c;->a(I)Z

    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_1

    .line 38
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/f4;->q0:Landroidx/media3/exoplayer/analytics/g4;

    .line 40
    invoke-virtual {p2, p1}, Landroidx/media3/exoplayer/analytics/b$c;->d(I)Landroidx/media3/exoplayer/analytics/b$b;

    .line 43
    move-result-object p1

    .line 44
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/analytics/g4;->h(Landroidx/media3/exoplayer/analytics/b$b;)V

    .line 47
    :cond_1
    :goto_0
    return-void
.end method

.method public S0()Landroid/media/metrics/LogSessionId;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/f4;->r0:Landroid/media/metrics/PlaybackSession;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/analytics/o3;->a(Landroid/media/metrics/PlaybackSession;)Landroid/media/metrics/LogSessionId;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public U(Landroidx/media3/exoplayer/analytics/b$b;Landroidx/media3/common/PlaybackException;)V
    .locals 0

    .prologue
    .line 1
    iput-object p2, p0, Landroidx/media3/exoplayer/analytics/f4;->C0:Landroidx/media3/common/PlaybackException;

    .line 3
    return-void
.end method

.method public W(Landroidx/media3/exoplayer/analytics/b$b;Landroidx/media3/exoplayer/e;)V
    .locals 1

    .prologue
    .line 1
    iget p1, p0, Landroidx/media3/exoplayer/analytics/f4;->M0:I

    .line 3
    iget v0, p2, Landroidx/media3/exoplayer/e;->g:I

    .line 5
    add-int/2addr p1, v0

    .line 6
    iput p1, p0, Landroidx/media3/exoplayer/analytics/f4;->M0:I

    .line 8
    iget p1, p0, Landroidx/media3/exoplayer/analytics/f4;->N0:I

    .line 10
    iget p2, p2, Landroidx/media3/exoplayer/e;->e:I

    .line 12
    add-int/2addr p1, p2

    .line 13
    iput p1, p0, Landroidx/media3/exoplayer/analytics/f4;->N0:I

    .line 15
    return-void
.end method

.method public a(Landroidx/media3/exoplayer/analytics/b$b;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public d0(Landroidx/media3/exoplayer/analytics/b$b;Landroidx/media3/common/m1$k;Landroidx/media3/common/m1$k;I)V
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x1

    .line 2
    if-ne p4, p1, :cond_0

    .line 4
    iput-boolean p1, p0, Landroidx/media3/exoplayer/analytics/f4;->J0:Z

    .line 6
    :cond_0
    iput p4, p0, Landroidx/media3/exoplayer/analytics/f4;->z0:I

    .line 8
    return-void
.end method

.method public f(Landroidx/media3/exoplayer/analytics/b$b;IJJ)V
    .locals 5

    .prologue
    .line 1
    iget-object p5, p1, Landroidx/media3/exoplayer/analytics/b$b;->d:Landroidx/media3/exoplayer/source/s0$b;

    .line 3
    if-eqz p5, :cond_2

    .line 5
    iget-object p6, p0, Landroidx/media3/exoplayer/analytics/f4;->q0:Landroidx/media3/exoplayer/analytics/g4;

    .line 7
    iget-object p1, p1, Landroidx/media3/exoplayer/analytics/b$b;->b:Landroidx/media3/common/o4;

    .line 9
    invoke-interface {p6, p1, p5}, Landroidx/media3/exoplayer/analytics/g4;->e(Landroidx/media3/common/o4;Landroidx/media3/exoplayer/source/s0$b;)Ljava/lang/String;

    .line 12
    move-result-object p1

    .line 13
    iget-object p5, p0, Landroidx/media3/exoplayer/analytics/f4;->w0:Ljava/util/HashMap;

    .line 15
    invoke-virtual {p5, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    move-result-object p5

    .line 19
    check-cast p5, Ljava/lang/Long;

    .line 21
    iget-object p6, p0, Landroidx/media3/exoplayer/analytics/f4;->v0:Ljava/util/HashMap;

    .line 23
    invoke-virtual {p6, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    move-result-object p6

    .line 27
    check-cast p6, Ljava/lang/Long;

    .line 29
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/f4;->w0:Ljava/util/HashMap;

    .line 31
    const-wide/16 v1, 0x0

    .line 33
    if-nez p5, :cond_0

    .line 35
    move-wide v3, v1

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-virtual {p5}, Ljava/lang/Long;->longValue()J

    .line 40
    move-result-wide v3

    .line 41
    :goto_0
    add-long/2addr v3, p3

    .line 42
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 45
    move-result-object p3

    .line 46
    invoke-virtual {v0, p1, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    iget-object p3, p0, Landroidx/media3/exoplayer/analytics/f4;->v0:Ljava/util/HashMap;

    .line 51
    if-nez p6, :cond_1

    .line 53
    goto :goto_1

    .line 54
    :cond_1
    invoke-virtual {p6}, Ljava/lang/Long;->longValue()J

    .line 57
    move-result-wide v1

    .line 58
    :goto_1
    int-to-long p4, p2

    .line 59
    add-long/2addr v1, p4

    .line 60
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 63
    move-result-object p2

    .line 64
    invoke-virtual {p3, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    :cond_2
    return-void
.end method

.method public h0(Landroidx/media3/exoplayer/analytics/b$b;Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;Ljava/io/IOException;Z)V
    .locals 0

    .prologue
    .line 1
    iget p1, p3, Landroidx/media3/exoplayer/source/g0;->a:I

    .line 3
    iput p1, p0, Landroidx/media3/exoplayer/analytics/f4;->K0:I

    .line 5
    return-void
.end method
