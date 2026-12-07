.class public final Landroidx/media3/exoplayer/audio/o1;
.super Ljava/lang/Object;
.source "DefaultAudioSink.java"

# interfaces
.implements Landroidx/media3/exoplayer/audio/AudioSink;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/audio/o1$h;,
        Landroidx/media3/exoplayer/audio/o1$c;,
        Landroidx/media3/exoplayer/audio/o1$g;,
        Landroidx/media3/exoplayer/audio/o1$j;,
        Landroidx/media3/exoplayer/audio/o1$l;,
        Landroidx/media3/exoplayer/audio/o1$k;,
        Landroidx/media3/exoplayer/audio/o1$b;,
        Landroidx/media3/exoplayer/audio/o1$e;,
        Landroidx/media3/exoplayer/audio/o1$i;,
        Landroidx/media3/exoplayer/audio/o1$d;,
        Landroidx/media3/exoplayer/audio/o1$f;
    }
.end annotation


# static fields
.field private static final A0:Ljava/util/concurrent/atomic/AtomicInteger;

.field private static final m0:I = 0xf4240

.field private static final n0:I = 0x493e0

.field private static final o0:I = 0x64

.field private static final p0:I = 0x14

.field public static final q0:F = 1.0f

.field public static final r0:F = 0.1f

.field public static final s0:F = 8.0f

.field public static final t0:F = 0.1f

.field public static final u0:F = 8.0f

.field private static final v0:Z = false

.field public static final w0:I = 0x0

.field public static final x0:I = 0x1

.field public static final y0:I = 0x2

.field private static final z0:Ljava/lang/String;


# instance fields
.field private A:Landroidx/media3/common/audio/o;

.field private B:Landroidx/media3/exoplayer/audio/AudioOutputProvider;

.field private C:Landroidx/media3/exoplayer/audio/AudioOutputProvider$d;

.field private D:Landroidx/media3/exoplayer/audio/AudioOutput;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private E:Landroidx/media3/common/h;

.field private F:Landroidx/media3/exoplayer/audio/o1$j;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private G:Landroidx/media3/exoplayer/audio/o1$j;

.field private H:Landroidx/media3/common/l1;

.field private I:Z

.field private J:J

.field private K:J

.field private L:J

.field private M:J

.field private N:I

.field private O:Z

.field private P:Z

.field private Q:J

.field private R:F

.field private S:Ljava/nio/ByteBuffer;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private T:I

.field private U:Ljava/nio/ByteBuffer;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private V:Z

.field private W:Z

.field private X:Z

.field private Y:Z

.field private Z:Z

.field private a0:I

.field private b0:Z

.field private c0:Landroidx/media3/common/m;

.field private d0:Landroid/media/AudioDeviceInfo;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private e0:I

.field private f0:Z

.field private g0:J

.field private final h:Landroid/content/Context;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private h0:Z

.field private final i:Landroidx/media3/common/audio/p;

.field private i0:Z

.field private final j:Z

.field private j0:J

.field private final k:Landroidx/media3/exoplayer/audio/g1;

.field private k0:J

.field private final l:Landroidx/media3/exoplayer/audio/g2;

.field private l0:Landroid/os/Handler;

.field private final m:Landroidx/media3/common/audio/g0;

.field private final n:Landroidx/media3/exoplayer/audio/f2;

.field private final o:Lcom/google/common/collect/k6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/k6<",
            "Landroidx/media3/common/audio/AudioProcessor;",
            ">;"
        }
    .end annotation
.end field

.field private final p:Ljava/util/ArrayDeque;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayDeque<",
            "Landroidx/media3/exoplayer/audio/o1$j;",
            ">;"
        }
    .end annotation
.end field

.field private final q:Z

.field private r:I

.field private s:Landroidx/media3/exoplayer/audio/o1$c;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final t:Landroidx/media3/exoplayer/audio/o1$l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/media3/exoplayer/audio/o1$l<",
            "Landroidx/media3/exoplayer/audio/AudioSink$InitializationException;",
            ">;"
        }
    .end annotation
.end field

.field private final u:Landroidx/media3/exoplayer/audio/o1$l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/media3/exoplayer/audio/o1$l<",
            "Landroidx/media3/exoplayer/audio/AudioSink$WriteException;",
            ">;"
        }
    .end annotation
.end field

.field private final v:Landroidx/media3/exoplayer/ExoPlayer$a;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private w:Landroidx/media3/exoplayer/analytics/j4;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private x:Landroidx/media3/exoplayer/audio/AudioSink$b;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private y:Landroidx/media3/exoplayer/audio/o1$h;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private z:Landroidx/media3/exoplayer/audio/o1$h;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "DefaultAudioSink"

    sput-object v0, Landroidx/media3/exoplayer/audio/o1;->z0:Ljava/lang/String;

    .line 1
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 3
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 6
    sput-object v0, Landroidx/media3/exoplayer/audio/o1;->A0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 8
    return-void
.end method

.method private constructor <init>(Landroidx/media3/exoplayer/audio/o1$g;)V
    .locals 10
    .annotation runtime Lxc/m;
        value = {
            "#1.audioProcessorChain"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/o1$g;->a(Landroidx/media3/exoplayer/audio/o1$g;)Landroid/content/Context;

    move-result-object v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/o1$g;->a(Landroidx/media3/exoplayer/audio/o1$g;)Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    :goto_0
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->h:Landroid/content/Context;

    .line 4
    sget-object v0, Landroidx/media3/common/h;->i:Landroidx/media3/common/h;

    iput-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->E:Landroidx/media3/common/h;

    .line 5
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/o1$g;->b(Landroidx/media3/exoplayer/audio/o1$g;)Landroidx/media3/common/audio/p;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->i:Landroidx/media3/common/audio/p;

    .line 6
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/o1$g;->c(Landroidx/media3/exoplayer/audio/o1$g;)Z

    move-result v0

    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/o1;->j:Z

    .line 7
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/o1$g;->d(Landroidx/media3/exoplayer/audio/o1$g;)Z

    move-result v0

    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/o1;->q:Z

    const/4 v0, 0x0

    .line 8
    iput v0, p0, Landroidx/media3/exoplayer/audio/o1;->r:I

    .line 9
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/o1$g;->e(Landroidx/media3/exoplayer/audio/o1$g;)Landroidx/media3/exoplayer/audio/AudioOutputProvider;

    move-result-object v1

    iput-object v1, p0, Landroidx/media3/exoplayer/audio/o1;->B:Landroidx/media3/exoplayer/audio/AudioOutputProvider;

    .line 10
    new-instance v1, Landroidx/media3/exoplayer/audio/g1;

    .line 11
    invoke-direct {v1}, Landroidx/media3/common/audio/q;-><init>()V

    .line 12
    iput-object v1, p0, Landroidx/media3/exoplayer/audio/o1;->k:Landroidx/media3/exoplayer/audio/g1;

    .line 13
    new-instance v2, Landroidx/media3/exoplayer/audio/g2;

    invoke-direct {v2}, Landroidx/media3/exoplayer/audio/g2;-><init>()V

    iput-object v2, p0, Landroidx/media3/exoplayer/audio/o1;->l:Landroidx/media3/exoplayer/audio/g2;

    .line 14
    new-instance v3, Landroidx/media3/common/audio/g0;

    .line 15
    invoke-direct {v3}, Landroidx/media3/common/audio/q;-><init>()V

    .line 16
    iput-object v3, p0, Landroidx/media3/exoplayer/audio/o1;->m:Landroidx/media3/common/audio/g0;

    .line 17
    new-instance v3, Landroidx/media3/exoplayer/audio/f2;

    .line 18
    invoke-direct {v3}, Landroidx/media3/common/audio/q;-><init>()V

    .line 19
    iput-object v3, p0, Landroidx/media3/exoplayer/audio/o1;->n:Landroidx/media3/exoplayer/audio/f2;

    .line 20
    invoke-static {v2, v1}, Lcom/google/common/collect/k6;->M(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/k6;

    move-result-object v1

    iput-object v1, p0, Landroidx/media3/exoplayer/audio/o1;->o:Lcom/google/common/collect/k6;

    const/high16 v1, 0x3f800000    # 1.0f

    .line 21
    iput v1, p0, Landroidx/media3/exoplayer/audio/o1;->R:F

    .line 22
    iput v0, p0, Landroidx/media3/exoplayer/audio/o1;->a0:I

    .line 23
    new-instance v1, Landroidx/media3/common/m;

    const/4 v2, 0x0

    invoke-direct {v1, v0, v2}, Landroidx/media3/common/m;-><init>(IF)V

    iput-object v1, p0, Landroidx/media3/exoplayer/audio/o1;->c0:Landroidx/media3/common/m;

    .line 24
    new-instance v3, Landroidx/media3/exoplayer/audio/o1$j;

    sget-object v4, Landroidx/media3/common/l1;->d:Landroidx/media3/common/l1;

    const-wide/16 v7, 0x0

    const/4 v9, 0x0

    const-wide/16 v5, 0x0

    invoke-direct/range {v3 .. v9}, Landroidx/media3/exoplayer/audio/o1$j;-><init>(Landroidx/media3/common/l1;JJLandroidx/media3/exoplayer/audio/o1$a;)V

    iput-object v3, p0, Landroidx/media3/exoplayer/audio/o1;->G:Landroidx/media3/exoplayer/audio/o1$j;

    .line 25
    iput-object v4, p0, Landroidx/media3/exoplayer/audio/o1;->H:Landroidx/media3/common/l1;

    .line 26
    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/o1;->I:Z

    .line 27
    new-instance v0, Ljava/util/ArrayDeque;

    invoke-direct {v0}, Ljava/util/ArrayDeque;-><init>()V

    iput-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->p:Ljava/util/ArrayDeque;

    .line 28
    new-instance v0, Landroidx/media3/exoplayer/audio/o1$l;

    invoke-direct {v0}, Landroidx/media3/exoplayer/audio/o1$l;-><init>()V

    iput-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->t:Landroidx/media3/exoplayer/audio/o1$l;

    .line 29
    new-instance v0, Landroidx/media3/exoplayer/audio/o1$l;

    invoke-direct {v0}, Landroidx/media3/exoplayer/audio/o1$l;-><init>()V

    iput-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->u:Landroidx/media3/exoplayer/audio/o1$l;

    .line 30
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/o1$g;->f(Landroidx/media3/exoplayer/audio/o1$g;)Landroidx/media3/exoplayer/ExoPlayer$a;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->v:Landroidx/media3/exoplayer/ExoPlayer$a;

    .line 31
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x22

    if-lt v0, v1, :cond_2

    invoke-static {p1}, Landroidx/media3/exoplayer/audio/o1$g;->a(Landroidx/media3/exoplayer/audio/o1$g;)Landroid/content/Context;

    move-result-object v0

    if-nez v0, :cond_1

    goto :goto_1

    .line 32
    :cond_1
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/o1$g;->a(Landroidx/media3/exoplayer/audio/o1$g;)Landroid/content/Context;

    move-result-object p1

    invoke-static {p1}, Landroidx/media3/exoplayer/audio/o1;->Z(Landroid/content/Context;)I

    move-result p1

    goto :goto_2

    :cond_2
    :goto_1
    const/4 p1, -0x1

    :goto_2
    iput p1, p0, Landroidx/media3/exoplayer/audio/o1;->e0:I

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/exoplayer/audio/o1$g;Landroidx/media3/exoplayer/audio/o1$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/audio/o1;-><init>(Landroidx/media3/exoplayer/audio/o1$g;)V

    return-void
.end method

.method private A0(I)Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/audio/o1;->j:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {p1}, Landroidx/media3/common/util/r1;->o1(I)Z

    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 11
    const/4 p1, 0x1

    .line 12
    return p1

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    return p1
.end method

.method private B0()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/o1$h;->b(Landroidx/media3/exoplayer/audio/o1$h;)Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;

    .line 8
    move-result-object v0

    .line 9
    iget-boolean v0, v0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->j:Z

    .line 11
    if-eqz v0, :cond_0

    .line 13
    const/4 v0, 0x1

    .line 14
    return v0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    return v0
.end method

.method public static synthetic G(Landroidx/media3/exoplayer/audio/o1;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/audio/o1;->x:Landroidx/media3/exoplayer/audio/AudioSink$b;

    .line 3
    if-eqz p0, :cond_0

    .line 5
    invoke-interface {p0}, Landroidx/media3/exoplayer/audio/AudioSink$b;->i()V

    .line 8
    :cond_0
    return-void
.end method

.method public static synthetic H(Landroidx/media3/exoplayer/audio/o1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/o1;->o0()V

    .line 4
    return-void
.end method

.method static synthetic I(Landroidx/media3/exoplayer/audio/o1;)Landroidx/media3/exoplayer/audio/o1$c;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/audio/o1;->s:Landroidx/media3/exoplayer/audio/o1$c;

    .line 3
    return-object p0
.end method

.method static synthetic J(Landroidx/media3/exoplayer/audio/o1;)Landroidx/media3/exoplayer/audio/AudioSink$b;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/audio/o1;->x:Landroidx/media3/exoplayer/audio/AudioSink$b;

    .line 3
    return-object p0
.end method

.method static synthetic K(Landroidx/media3/exoplayer/audio/o1;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/exoplayer/audio/o1;->Y:Z

    .line 3
    return p0
.end method

.method static synthetic L(Landroidx/media3/exoplayer/audio/o1;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/exoplayer/audio/o1;->W:Z

    .line 3
    return p0
.end method

.method static synthetic M(Landroidx/media3/exoplayer/audio/o1;Z)Z
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/audio/o1;->X:Z

    .line 3
    return p1
.end method

.method static synthetic N(Landroidx/media3/exoplayer/audio/o1;)Landroidx/media3/exoplayer/audio/o1$h;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 3
    return-object p0
.end method

.method static synthetic O(Landroidx/media3/exoplayer/audio/o1;)Landroidx/media3/exoplayer/audio/AudioOutput;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/audio/o1;->D:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 3
    return-object p0
.end method

.method static synthetic P(Landroidx/media3/exoplayer/audio/o1;)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/audio/o1;->g0:J

    .line 3
    return-wide v0
.end method

.method static synthetic Q()Ljava/util/concurrent/atomic/AtomicInteger;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/exoplayer/audio/o1;->A0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 3
    return-object v0
.end method

.method static synthetic R()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/media3/exoplayer/audio/o1;->i0()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method private S(J)V
    .locals 8

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/o1;->B0()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 7
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/o1;->z0()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->i:Landroidx/media3/common/audio/p;

    .line 15
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/o1;->H:Landroidx/media3/common/l1;

    .line 17
    invoke-interface {v0, v1}, Landroidx/media3/common/audio/p;->b(Landroidx/media3/common/l1;)Landroidx/media3/common/l1;

    .line 20
    move-result-object v0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    sget-object v0, Landroidx/media3/common/l1;->d:Landroidx/media3/common/l1;

    .line 24
    :goto_0
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->H:Landroidx/media3/common/l1;

    .line 26
    :goto_1
    move-object v2, v0

    .line 27
    goto :goto_2

    .line 28
    :cond_1
    sget-object v0, Landroidx/media3/common/l1;->d:Landroidx/media3/common/l1;

    .line 30
    goto :goto_1

    .line 31
    :goto_2
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/o1;->z0()Z

    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_2

    .line 37
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->i:Landroidx/media3/common/audio/p;

    .line 39
    iget-boolean v1, p0, Landroidx/media3/exoplayer/audio/o1;->I:Z

    .line 41
    invoke-interface {v0, v1}, Landroidx/media3/common/audio/p;->e(Z)Z

    .line 44
    move-result v0

    .line 45
    goto :goto_3

    .line 46
    :cond_2
    const/4 v0, 0x0

    .line 47
    :goto_3
    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/o1;->I:Z

    .line 49
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->p:Ljava/util/ArrayDeque;

    .line 51
    new-instance v1, Landroidx/media3/exoplayer/audio/o1$j;

    .line 53
    const-wide/16 v3, 0x0

    .line 55
    invoke-static {v3, v4, p1, p2}, Ljava/lang/Math;->max(JJ)J

    .line 58
    move-result-wide v3

    .line 59
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 61
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/o1;->f0()J

    .line 64
    move-result-wide v5

    .line 65
    invoke-static {p1, v5, v6}, Landroidx/media3/exoplayer/audio/o1$h;->k(Landroidx/media3/exoplayer/audio/o1$h;J)J

    .line 68
    move-result-wide v5

    .line 69
    const/4 v7, 0x0

    .line 70
    invoke-direct/range {v1 .. v7}, Landroidx/media3/exoplayer/audio/o1$j;-><init>(Landroidx/media3/common/l1;JJLandroidx/media3/exoplayer/audio/o1$a;)V

    .line 73
    invoke-virtual {v0, v1}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 76
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/o1;->y0()V

    .line 79
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/o1;->x:Landroidx/media3/exoplayer/audio/AudioSink$b;

    .line 81
    if-eqz p1, :cond_3

    .line 83
    iget-boolean p2, p0, Landroidx/media3/exoplayer/audio/o1;->I:Z

    .line 85
    invoke-interface {p1, p2}, Landroidx/media3/exoplayer/audio/AudioSink$b;->e(Z)V

    .line 88
    :cond_3
    return-void
.end method

.method private T(J)J
    .locals 5

    .prologue
    .line 1
    :goto_0
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->p:Ljava/util/ArrayDeque;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->p:Ljava/util/ArrayDeque;

    .line 11
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->getFirst()Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroidx/media3/exoplayer/audio/o1$j;

    .line 17
    iget-wide v0, v0, Landroidx/media3/exoplayer/audio/o1$j;->c:J

    .line 19
    cmp-long v0, p1, v0

    .line 21
    if-ltz v0, :cond_0

    .line 23
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->p:Ljava/util/ArrayDeque;

    .line 25
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->remove()Ljava/lang/Object;

    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Landroidx/media3/exoplayer/audio/o1$j;

    .line 31
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->G:Landroidx/media3/exoplayer/audio/o1$j;

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->G:Landroidx/media3/exoplayer/audio/o1$j;

    .line 36
    iget-wide v1, v0, Landroidx/media3/exoplayer/audio/o1$j;->c:J

    .line 38
    sub-long/2addr p1, v1

    .line 39
    iget-object v0, v0, Landroidx/media3/exoplayer/audio/o1$j;->a:Landroidx/media3/common/l1;

    .line 41
    iget v0, v0, Landroidx/media3/common/l1;->a:F

    .line 43
    invoke-static {p1, p2, v0}, Landroidx/media3/common/util/r1;->F0(JF)J

    .line 46
    move-result-wide v0

    .line 47
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/o1;->p:Ljava/util/ArrayDeque;

    .line 49
    invoke-virtual {v2}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 52
    move-result v2

    .line 53
    if-eqz v2, :cond_1

    .line 55
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/o1;->i:Landroidx/media3/common/audio/p;

    .line 57
    invoke-interface {v2, p1, p2}, Landroidx/media3/common/audio/p;->d(J)J

    .line 60
    move-result-wide p1

    .line 61
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/o1;->G:Landroidx/media3/exoplayer/audio/o1$j;

    .line 63
    iget-wide v3, v2, Landroidx/media3/exoplayer/audio/o1$j;->b:J

    .line 65
    add-long/2addr v3, p1

    .line 66
    sub-long/2addr p1, v0

    .line 67
    iput-wide p1, v2, Landroidx/media3/exoplayer/audio/o1$j;->d:J

    .line 69
    return-wide v3

    .line 70
    :cond_1
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/o1;->G:Landroidx/media3/exoplayer/audio/o1$j;

    .line 72
    iget-wide v2, p1, Landroidx/media3/exoplayer/audio/o1$j;->b:J

    .line 74
    add-long/2addr v2, v0

    .line 75
    iget-wide p1, p1, Landroidx/media3/exoplayer/audio/o1$j;->d:J

    .line 77
    add-long/2addr v2, p1

    .line 78
    return-wide v2
.end method

.method private U(J)J
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->i:Landroidx/media3/common/audio/p;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/audio/p;->c()J

    .line 6
    move-result-wide v0

    .line 7
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 9
    invoke-static {v2, v0, v1}, Landroidx/media3/exoplayer/audio/o1$h;->k(Landroidx/media3/exoplayer/audio/o1$h;J)J

    .line 12
    move-result-wide v2

    .line 13
    add-long/2addr p1, v2

    .line 14
    iget-wide v2, p0, Landroidx/media3/exoplayer/audio/o1;->j0:J

    .line 16
    cmp-long v4, v0, v2

    .line 18
    if-lez v4, :cond_0

    .line 20
    iget-object v4, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 22
    sub-long v2, v0, v2

    .line 24
    invoke-static {v4, v2, v3}, Landroidx/media3/exoplayer/audio/o1$h;->k(Landroidx/media3/exoplayer/audio/o1$h;J)J

    .line 27
    move-result-wide v2

    .line 28
    iput-wide v0, p0, Landroidx/media3/exoplayer/audio/o1;->j0:J

    .line 30
    invoke-direct {p0, v2, v3}, Landroidx/media3/exoplayer/audio/o1;->g0(J)V

    .line 33
    :cond_0
    return-wide p1
.end method

.method private V(Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;)Landroidx/media3/exoplayer/audio/AudioOutput;
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/audio/AudioSink$InitializationException;
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->B:Landroidx/media3/exoplayer/audio/AudioOutputProvider;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider;->k(Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;)Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 6
    move-result-object p1
    :try_end_0
    .catch Landroidx/media3/exoplayer/audio/AudioOutputProvider$InitializationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    return-object p1

    .line 8
    :catch_0
    move-exception v0

    .line 9
    move-object v9, v0

    .line 10
    new-instance v1, Landroidx/media3/exoplayer/audio/AudioSink$InitializationException;

    .line 12
    iget v3, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->b:I

    .line 14
    iget v4, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->c:I

    .line 16
    iget v5, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->a:I

    .line 18
    iget v6, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->f:I

    .line 20
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 22
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/o1$h;->c(Landroidx/media3/exoplayer/audio/o1$h;)Landroidx/media3/common/m0;

    .line 25
    move-result-object v7

    .line 26
    iget-boolean v8, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->e:Z

    .line 28
    const/4 v2, 0x0

    .line 29
    invoke-direct/range {v1 .. v9}, Landroidx/media3/exoplayer/audio/AudioSink$InitializationException;-><init>(IIIIILandroidx/media3/common/m0;ZLjava/lang/Exception;)V

    .line 32
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/o1;->x:Landroidx/media3/exoplayer/audio/AudioSink$b;

    .line 34
    if-eqz p1, :cond_0

    .line 36
    invoke-interface {p1, v1}, Landroidx/media3/exoplayer/audio/AudioSink$b;->f(Ljava/lang/Exception;)V

    .line 39
    :cond_0
    throw v1
.end method

.method private W()Landroidx/media3/exoplayer/audio/AudioOutput;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/audio/AudioSink$InitializationException;
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/o1$h;->b(Landroidx/media3/exoplayer/audio/o1$h;)Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;

    .line 6
    move-result-object v0

    .line 7
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/audio/o1;->V(Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;)Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 10
    move-result-object v0
    :try_end_0
    .catch Landroidx/media3/exoplayer/audio/AudioSink$InitializationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    return-object v0

    .line 12
    :catch_0
    move-exception v0

    .line 13
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 15
    invoke-static {v1}, Landroidx/media3/exoplayer/audio/o1$h;->b(Landroidx/media3/exoplayer/audio/o1$h;)Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;

    .line 18
    move-result-object v1

    .line 19
    iget v1, v1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->f:I

    .line 21
    :goto_0
    const v2, 0xf4240

    .line 24
    if-le v1, v2, :cond_2

    .line 26
    div-int/lit8 v1, v1, 0x2

    .line 28
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 30
    invoke-static {v2}, Landroidx/media3/exoplayer/audio/o1$h;->i(Landroidx/media3/exoplayer/audio/o1$h;)I

    .line 33
    move-result v2

    .line 34
    const/4 v3, -0x1

    .line 35
    if-eq v2, v3, :cond_0

    .line 37
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 39
    invoke-static {v2}, Landroidx/media3/exoplayer/audio/o1$h;->i(Landroidx/media3/exoplayer/audio/o1$h;)I

    .line 42
    move-result v2

    .line 43
    goto :goto_1

    .line 44
    :cond_0
    const/4 v2, 0x1

    .line 45
    :goto_1
    rem-int v3, v1, v2

    .line 47
    if-eqz v3, :cond_1

    .line 49
    sub-int/2addr v2, v3

    .line 50
    add-int/2addr v2, v1

    .line 51
    move v1, v2

    .line 52
    :cond_1
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 54
    invoke-static {v2}, Landroidx/media3/exoplayer/audio/o1$h;->b(Landroidx/media3/exoplayer/audio/o1$h;)Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;

    .line 57
    move-result-object v2

    .line 58
    invoke-virtual {v2}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->a()Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;

    .line 61
    move-result-object v2

    .line 62
    invoke-virtual {v2, v1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;->o(I)Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;

    .line 65
    invoke-virtual {v2}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;->l()Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;

    .line 68
    move-result-object v2

    .line 69
    :try_start_1
    invoke-direct {p0, v2}, Landroidx/media3/exoplayer/audio/o1;->V(Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;)Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 72
    move-result-object v3

    .line 73
    iget-object v4, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 75
    invoke-static {v4, v2}, Landroidx/media3/exoplayer/audio/o1$h;->e(Landroidx/media3/exoplayer/audio/o1$h;Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;)Landroidx/media3/exoplayer/audio/o1$h;

    .line 78
    move-result-object v2

    .line 79
    iput-object v2, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;
    :try_end_1
    .catch Landroidx/media3/exoplayer/audio/AudioSink$InitializationException; {:try_start_1 .. :try_end_1} :catch_1

    .line 81
    return-object v3

    .line 82
    :catch_1
    move-exception v2

    .line 83
    invoke-virtual {v0, v2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 86
    goto :goto_0

    .line 87
    :cond_2
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/o1;->m0()V

    .line 90
    throw v0
.end method

.method private X(J)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/audio/AudioSink$WriteException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->U:Ljava/nio/ByteBuffer;

    .line 3
    if-nez v0, :cond_0

    .line 5
    goto/16 :goto_1

    .line 7
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->u:Landroidx/media3/exoplayer/audio/o1$l;

    .line 9
    invoke-virtual {v0}, Landroidx/media3/exoplayer/audio/o1$l;->b()Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 15
    goto/16 :goto_1

    .line 17
    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->U:Ljava/nio/ByteBuffer;

    .line 19
    invoke-virtual {v0}, Ljava/nio/Buffer;->remaining()I

    .line 22
    move-result v0

    .line 23
    const-wide/16 v1, 0x0

    .line 25
    const/4 v3, 0x1

    .line 26
    const/4 v4, 0x0

    .line 27
    :try_start_0
    iget-object v5, p0, Landroidx/media3/exoplayer/audio/o1;->D:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 29
    iget-object v6, p0, Landroidx/media3/exoplayer/audio/o1;->U:Ljava/nio/ByteBuffer;

    .line 31
    iget v7, p0, Landroidx/media3/exoplayer/audio/o1;->T:I

    .line 33
    invoke-interface {v5, v6, v7, p1, p2}, Landroidx/media3/exoplayer/audio/AudioOutput;->p(Ljava/nio/ByteBuffer;IJ)Z

    .line 36
    move-result p1
    :try_end_0
    .catch Landroidx/media3/exoplayer/audio/AudioOutput$WriteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 40
    move-result-wide v5

    .line 41
    iput-wide v5, p0, Landroidx/media3/exoplayer/audio/o1;->g0:J

    .line 43
    iget-object p2, p0, Landroidx/media3/exoplayer/audio/o1;->u:Landroidx/media3/exoplayer/audio/o1$l;

    .line 45
    invoke-virtual {p2}, Landroidx/media3/exoplayer/audio/o1$l;->a()V

    .line 48
    iget-object p2, p0, Landroidx/media3/exoplayer/audio/o1;->D:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 50
    invoke-interface {p2}, Landroidx/media3/exoplayer/audio/AudioOutput;->v()Z

    .line 53
    move-result p2

    .line 54
    if-eqz p2, :cond_3

    .line 56
    iget-wide v5, p0, Landroidx/media3/exoplayer/audio/o1;->M:J

    .line 58
    cmp-long p2, v5, v1

    .line 60
    if-lez p2, :cond_2

    .line 62
    iput-boolean v4, p0, Landroidx/media3/exoplayer/audio/o1;->i0:Z

    .line 64
    :cond_2
    iget-boolean p2, p0, Landroidx/media3/exoplayer/audio/o1;->Y:Z

    .line 66
    if-eqz p2, :cond_3

    .line 68
    iget-object p2, p0, Landroidx/media3/exoplayer/audio/o1;->x:Landroidx/media3/exoplayer/audio/AudioSink$b;

    .line 70
    if-eqz p2, :cond_3

    .line 72
    if-nez p1, :cond_3

    .line 74
    iget-boolean v1, p0, Landroidx/media3/exoplayer/audio/o1;->i0:Z

    .line 76
    if-nez v1, :cond_3

    .line 78
    invoke-interface {p2}, Landroidx/media3/exoplayer/audio/AudioSink$b;->j()V

    .line 81
    :cond_3
    iget-object p2, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 83
    invoke-static {p2}, Landroidx/media3/exoplayer/audio/o1$h;->g(Landroidx/media3/exoplayer/audio/o1$h;)Z

    .line 86
    move-result p2

    .line 87
    if-eqz p2, :cond_4

    .line 89
    iget-wide v1, p0, Landroidx/media3/exoplayer/audio/o1;->L:J

    .line 91
    iget-object p2, p0, Landroidx/media3/exoplayer/audio/o1;->U:Ljava/nio/ByteBuffer;

    .line 93
    invoke-virtual {p2}, Ljava/nio/Buffer;->remaining()I

    .line 96
    move-result p2

    .line 97
    sub-int/2addr v0, p2

    .line 98
    int-to-long v5, v0

    .line 99
    add-long/2addr v1, v5

    .line 100
    iput-wide v1, p0, Landroidx/media3/exoplayer/audio/o1;->L:J

    .line 102
    :cond_4
    if-eqz p1, :cond_7

    .line 104
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 106
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/o1$h;->g(Landroidx/media3/exoplayer/audio/o1$h;)Z

    .line 109
    move-result p1

    .line 110
    if-nez p1, :cond_6

    .line 112
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/o1;->U:Ljava/nio/ByteBuffer;

    .line 114
    iget-object p2, p0, Landroidx/media3/exoplayer/audio/o1;->S:Ljava/nio/ByteBuffer;

    .line 116
    if-ne p1, p2, :cond_5

    .line 118
    goto :goto_0

    .line 119
    :cond_5
    move v3, v4

    .line 120
    :goto_0
    invoke-static {v3}, Lcom/google/common/base/j0;->g0(Z)V

    .line 123
    iget-wide p1, p0, Landroidx/media3/exoplayer/audio/o1;->M:J

    .line 125
    iget v0, p0, Landroidx/media3/exoplayer/audio/o1;->N:I

    .line 127
    int-to-long v0, v0

    .line 128
    iget v2, p0, Landroidx/media3/exoplayer/audio/o1;->T:I

    .line 130
    int-to-long v2, v2

    .line 131
    mul-long/2addr v0, v2

    .line 132
    add-long/2addr v0, p1

    .line 133
    iput-wide v0, p0, Landroidx/media3/exoplayer/audio/o1;->M:J

    .line 135
    :cond_6
    const/4 p1, 0x0

    .line 136
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/o1;->U:Ljava/nio/ByteBuffer;

    .line 138
    :cond_7
    :goto_1
    return-void

    .line 139
    :catch_0
    move-exception p1

    .line 140
    iget-boolean p2, p1, Landroidx/media3/exoplayer/audio/AudioOutput$WriteException;->b:Z

    .line 142
    if-eqz p2, :cond_9

    .line 144
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/o1;->f0()J

    .line 147
    move-result-wide v5

    .line 148
    cmp-long p2, v5, v1

    .line 150
    if-lez p2, :cond_8

    .line 152
    goto :goto_2

    .line 153
    :cond_8
    iget-object p2, p0, Landroidx/media3/exoplayer/audio/o1;->D:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 155
    invoke-interface {p2}, Landroidx/media3/exoplayer/audio/AudioOutput;->v()Z

    .line 158
    move-result p2

    .line 159
    if-eqz p2, :cond_9

    .line 161
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/o1;->m0()V

    .line 164
    goto :goto_2

    .line 165
    :cond_9
    move v3, v4

    .line 166
    :goto_2
    new-instance p2, Landroidx/media3/exoplayer/audio/AudioSink$WriteException;

    .line 168
    iget v0, p1, Landroidx/media3/exoplayer/audio/AudioOutput$WriteException;->a:I

    .line 170
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 172
    invoke-static {v1}, Landroidx/media3/exoplayer/audio/o1$h;->c(Landroidx/media3/exoplayer/audio/o1$h;)Landroidx/media3/common/m0;

    .line 175
    move-result-object v1

    .line 176
    invoke-direct {p2, v0, v1, v3}, Landroidx/media3/exoplayer/audio/AudioSink$WriteException;-><init>(ILandroidx/media3/common/m0;Z)V

    .line 179
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->x:Landroidx/media3/exoplayer/audio/AudioSink$b;

    .line 181
    if-eqz v0, :cond_a

    .line 183
    invoke-interface {v0, p2}, Landroidx/media3/exoplayer/audio/AudioSink$b;->f(Ljava/lang/Exception;)V

    .line 186
    :cond_a
    iget-boolean p1, p1, Landroidx/media3/exoplayer/audio/AudioOutput$WriteException;->b:Z

    .line 188
    if-nez p1, :cond_b

    .line 190
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/o1;->u:Landroidx/media3/exoplayer/audio/o1$l;

    .line 192
    invoke-virtual {p1, p2}, Landroidx/media3/exoplayer/audio/o1$l;->c(Ljava/lang/Exception;)V

    .line 195
    return-void

    .line 196
    :cond_b
    throw p2
.end method

.method private Y()Z
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/audio/AudioSink$WriteException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->A:Landroidx/media3/common/audio/o;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/common/audio/o;->h()Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x1

    .line 9
    const-wide/high16 v3, -0x8000000000000000L

    .line 11
    if-nez v0, :cond_1

    .line 13
    invoke-direct {p0, v3, v4}, Landroidx/media3/exoplayer/audio/o1;->X(J)V

    .line 16
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->U:Ljava/nio/ByteBuffer;

    .line 18
    if-nez v0, :cond_0

    .line 20
    return v2

    .line 21
    :cond_0
    return v1

    .line 22
    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->A:Landroidx/media3/common/audio/o;

    .line 24
    invoke-virtual {v0}, Landroidx/media3/common/audio/o;->j()V

    .line 27
    invoke-direct {p0, v3, v4}, Landroidx/media3/exoplayer/audio/o1;->q0(J)V

    .line 30
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->A:Landroidx/media3/common/audio/o;

    .line 32
    invoke-virtual {v0}, Landroidx/media3/common/audio/o;->g()Z

    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_3

    .line 38
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->U:Ljava/nio/ByteBuffer;

    .line 40
    if-eqz v0, :cond_2

    .line 42
    invoke-virtual {v0}, Ljava/nio/Buffer;->hasRemaining()Z

    .line 45
    move-result v0

    .line 46
    if-nez v0, :cond_3

    .line 48
    :cond_2
    return v2

    .line 49
    :cond_3
    return v1
.end method

.method private static Z(Landroid/content/Context;)I
    .locals 0
    .annotation build Landroidx/annotation/x0;
        value = 0x22
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/exoplayer/audio/y0;->a(Landroid/content/Context;)I

    .line 4
    move-result p0

    .line 5
    invoke-static {p0}, Landroidx/media3/exoplayer/audio/o1;->t0(I)I

    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method private a0(Landroidx/media3/common/m0;)Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;
    .locals 1

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    invoke-direct {p0, p1, v0}, Landroidx/media3/exoplayer/audio/o1;->b0(Landroidx/media3/common/m0;I)Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;

    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method private b0(Landroidx/media3/common/m0;I)Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;

    .line 3
    invoke-direct {v0, p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;-><init>(Landroidx/media3/common/m0;)V

    .line 6
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/o1;->E:Landroidx/media3/common/h;

    .line 8
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->l(Landroidx/media3/common/h;)Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;

    .line 11
    iget-boolean p1, p0, Landroidx/media3/exoplayer/audio/o1;->j:Z

    .line 13
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->n(Z)Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;

    .line 16
    iget-boolean p1, p0, Landroidx/media3/exoplayer/audio/o1;->q:Z

    .line 18
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->p(Z)Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;

    .line 21
    iget p1, p0, Landroidx/media3/exoplayer/audio/o1;->r:I

    .line 23
    if-eqz p1, :cond_0

    .line 25
    const/4 p1, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 p1, 0x0

    .line 28
    :goto_0
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->o(Z)Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;

    .line 31
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/o1;->d0:Landroid/media/AudioDeviceInfo;

    .line 33
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->s(Landroid/media/AudioDeviceInfo;)Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;

    .line 36
    iget p1, p0, Landroidx/media3/exoplayer/audio/o1;->a0:I

    .line 38
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->m(I)Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;

    .line 41
    iget-boolean p1, p0, Landroidx/media3/exoplayer/audio/o1;->f0:Z

    .line 43
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->q(Z)Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;

    .line 46
    invoke-virtual {v0, p2}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->r(I)Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;

    .line 49
    iget p1, p0, Landroidx/media3/exoplayer/audio/o1;->e0:I

    .line 51
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->t(I)Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;

    .line 54
    invoke-virtual {v0}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->k()Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;

    .line 57
    move-result-object p1

    .line 58
    return-object p1
.end method

.method static c0(ILjava/nio/ByteBuffer;)I
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0x14

    .line 3
    if-eq p0, v0, :cond_3

    .line 5
    const/16 v0, 0x1e

    .line 7
    if-eq p0, v0, :cond_2

    .line 9
    const/4 v0, -0x1

    .line 10
    const/16 v1, 0x400

    .line 12
    packed-switch p0, :pswitch_data_0

    .line 15
    packed-switch p0, :pswitch_data_1

    .line 18
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 20
    const-string v0, "Unexpected audio encoding: "

    .line 22
    invoke-static {v0, p0}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 25
    move-result-object p0

    .line 26
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    throw p1

    .line 30
    :pswitch_0
    invoke-static {p1}, Landroidx/media3/extractor/c;->f(Ljava/nio/ByteBuffer;)I

    .line 33
    move-result p0

    .line 34
    return p0

    .line 35
    :pswitch_1
    return v1

    .line 36
    :pswitch_2
    const/16 p0, 0x200

    .line 38
    return p0

    .line 39
    :pswitch_3
    invoke-static {p1}, Landroidx/media3/extractor/b;->b(Ljava/nio/ByteBuffer;)I

    .line 42
    move-result p0

    .line 43
    if-ne p0, v0, :cond_0

    .line 45
    const/4 p0, 0x0

    .line 46
    return p0

    .line 47
    :cond_0
    invoke-static {p1, p0}, Landroidx/media3/extractor/b;->i(Ljava/nio/ByteBuffer;I)I

    .line 50
    move-result p0

    .line 51
    mul-int/lit8 p0, p0, 0x10

    .line 53
    return p0

    .line 54
    :pswitch_4
    const/16 p0, 0x800

    .line 56
    return p0

    .line 57
    :pswitch_5
    return v1

    .line 58
    :pswitch_6
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    .line 61
    move-result p0

    .line 62
    invoke-static {p1, p0}, Landroidx/media3/common/util/r1;->h0(Ljava/nio/ByteBuffer;I)I

    .line 65
    move-result p0

    .line 66
    invoke-static {p0}, Landroidx/media3/extractor/o0;->m(I)I

    .line 69
    move-result p0

    .line 70
    if-eq p0, v0, :cond_1

    .line 72
    return p0

    .line 73
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 75
    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 78
    throw p0

    .line 79
    :pswitch_7
    invoke-static {p1}, Landroidx/media3/extractor/b;->e(Ljava/nio/ByteBuffer;)I

    .line 82
    move-result p0

    .line 83
    return p0

    .line 84
    :cond_2
    :pswitch_8
    invoke-static {p1}, Landroidx/media3/extractor/p;->g(Ljava/nio/ByteBuffer;)I

    .line 87
    move-result p0

    .line 88
    return p0

    .line 89
    :cond_3
    invoke-static {p1}, Landroidx/media3/container/j;->h(Ljava/nio/ByteBuffer;)I

    .line 92
    move-result p0

    .line 93
    return p0

    .line 12
    nop

    :pswitch_data_0
    .packed-switch 0x5
        :pswitch_7
        :pswitch_7
        :pswitch_8
        :pswitch_8
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_4
    .end packed-switch

    .line 15
    :pswitch_data_1
    .packed-switch 0xe
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_7
    .end packed-switch
.end method

.method private static d0(I)I
    .locals 1

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/extractor/v;->b(I)I

    .line 4
    move-result p0

    .line 5
    const v0, -0x7fffffff

    .line 8
    if-eq p0, v0, :cond_0

    .line 10
    const/4 v0, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 16
    return p0
.end method

.method private e0()J
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/o1$h;->g(Landroidx/media3/exoplayer/audio/o1$h;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-wide v0, p0, Landroidx/media3/exoplayer/audio/o1;->J:J

    .line 11
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 13
    invoke-static {v2}, Landroidx/media3/exoplayer/audio/o1$h;->j(Landroidx/media3/exoplayer/audio/o1$h;)I

    .line 16
    move-result v2

    .line 17
    int-to-long v2, v2

    .line 18
    div-long/2addr v0, v2

    .line 19
    return-wide v0

    .line 20
    :cond_0
    iget-wide v0, p0, Landroidx/media3/exoplayer/audio/o1;->K:J

    .line 22
    return-wide v0
.end method

.method private f0()J
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/o1$h;->g(Landroidx/media3/exoplayer/audio/o1$h;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-wide v0, p0, Landroidx/media3/exoplayer/audio/o1;->L:J

    .line 11
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 13
    invoke-static {v2}, Landroidx/media3/exoplayer/audio/o1$h;->i(Landroidx/media3/exoplayer/audio/o1$h;)I

    .line 16
    move-result v2

    .line 17
    int-to-long v2, v2

    .line 18
    invoke-static {v0, v1, v2, v3}, Landroidx/media3/common/util/r1;->r(JJ)J

    .line 21
    move-result-wide v0

    .line 22
    return-wide v0

    .line 23
    :cond_0
    iget-wide v0, p0, Landroidx/media3/exoplayer/audio/o1;->M:J

    .line 25
    return-wide v0
.end method

.method private g0(J)V
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/audio/o1;->k0:J

    .line 3
    add-long/2addr v0, p1

    .line 4
    iput-wide v0, p0, Landroidx/media3/exoplayer/audio/o1;->k0:J

    .line 6
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/o1;->l0:Landroid/os/Handler;

    .line 8
    if-nez p1, :cond_0

    .line 10
    new-instance p1, Landroid/os/Handler;

    .line 12
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 15
    move-result-object p2

    .line 16
    invoke-direct {p1, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 19
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/o1;->l0:Landroid/os/Handler;

    .line 21
    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/o1;->l0:Landroid/os/Handler;

    .line 23
    const/4 p2, 0x0

    .line 24
    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 27
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/o1;->l0:Landroid/os/Handler;

    .line 29
    new-instance p2, Landroidx/media3/exoplayer/audio/n1;

    .line 31
    invoke-direct {p2, p0}, Landroidx/media3/exoplayer/audio/n1;-><init>(Landroidx/media3/exoplayer/audio/o1;)V

    .line 34
    const-wide/16 v0, 0x64

    .line 36
    invoke-virtual {p1, p2, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 39
    return-void
.end method

.method private h0(J)Z
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->D:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioOutput;->j()J

    .line 6
    move-result-wide v0

    .line 7
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/o1;->D:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 9
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-interface {v2}, Landroidx/media3/exoplayer/audio/AudioOutput;->t()I

    .line 15
    move-result v2

    .line 16
    invoke-static {v0, v1, v2}, Landroidx/media3/common/util/r1;->R(JI)J

    .line 19
    move-result-wide v0

    .line 20
    cmp-long p1, p1, v0

    .line 22
    if-lez p1, :cond_0

    .line 24
    const/4 p1, 0x1

    .line 25
    return p1

    .line 26
    :cond_0
    const/4 p1, 0x0

    .line 27
    return p1
.end method

.method private static i0()Z
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/exoplayer/audio/o1;->A0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_0

    .line 9
    const/4 v0, 0x1

    .line 10
    return v0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0
.end method

.method private j0()Z
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/audio/AudioSink$InitializationException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->t:Landroidx/media3/exoplayer/audio/o1$l;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/audio/o1$l;->b()Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 10
    return v1

    .line 11
    :cond_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/o1;->W()Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->D:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 17
    new-instance v0, Landroidx/media3/exoplayer/audio/o1$c;

    .line 19
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 21
    invoke-static {v2}, Landroidx/media3/exoplayer/audio/o1$h;->b(Landroidx/media3/exoplayer/audio/o1$h;)Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;

    .line 24
    move-result-object v2

    .line 25
    const/4 v3, 0x0

    .line 26
    invoke-direct {v0, p0, v2, v3}, Landroidx/media3/exoplayer/audio/o1$c;-><init>(Landroidx/media3/exoplayer/audio/o1;Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;Landroidx/media3/exoplayer/audio/o1$a;)V

    .line 29
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->s:Landroidx/media3/exoplayer/audio/o1$c;

    .line 31
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/o1;->D:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 33
    invoke-interface {v2, v0}, Landroidx/media3/exoplayer/audio/AudioOutput;->r(Landroidx/media3/exoplayer/audio/AudioOutput$a;)V

    .line 36
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->v:Landroidx/media3/exoplayer/ExoPlayer$a;

    .line 38
    if-eqz v0, :cond_1

    .line 40
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->D:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 42
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioOutput;->v()Z

    .line 45
    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->D:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 47
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioOutput;->v()Z

    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_2

    .line 53
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 55
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/o1$h;->b(Landroidx/media3/exoplayer/audio/o1$h;)Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;

    .line 58
    move-result-object v0

    .line 59
    iget-boolean v0, v0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->k:Z

    .line 61
    if-eqz v0, :cond_2

    .line 63
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->D:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 65
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 67
    invoke-static {v2}, Landroidx/media3/exoplayer/audio/o1$h;->c(Landroidx/media3/exoplayer/audio/o1$h;)Landroidx/media3/common/m0;

    .line 70
    move-result-object v2

    .line 71
    iget v2, v2, Landroidx/media3/common/m0;->K:I

    .line 73
    iget-object v3, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 75
    invoke-static {v3}, Landroidx/media3/exoplayer/audio/o1$h;->c(Landroidx/media3/exoplayer/audio/o1$h;)Landroidx/media3/common/m0;

    .line 78
    move-result-object v3

    .line 79
    iget v3, v3, Landroidx/media3/common/m0;->L:I

    .line 81
    invoke-interface {v0, v2, v3}, Landroidx/media3/exoplayer/audio/AudioOutput;->k(II)V

    .line 84
    :cond_2
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->w:Landroidx/media3/exoplayer/analytics/j4;

    .line 86
    if-eqz v0, :cond_3

    .line 88
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/o1;->D:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 90
    invoke-interface {v2, v0}, Landroidx/media3/exoplayer/audio/AudioOutput;->e(Landroidx/media3/exoplayer/analytics/j4;)V

    .line 93
    :cond_3
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/o1;->x0()V

    .line 96
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->c0:Landroidx/media3/common/m;

    .line 98
    iget v0, v0, Landroidx/media3/common/m;->a:I

    .line 100
    if-eqz v0, :cond_4

    .line 102
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/o1;->D:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 104
    invoke-interface {v2, v0}, Landroidx/media3/exoplayer/audio/AudioOutput;->n(I)V

    .line 107
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->D:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 109
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/o1;->c0:Landroidx/media3/common/m;

    .line 111
    iget v2, v2, Landroidx/media3/common/m;->b:F

    .line 113
    invoke-interface {v0, v2}, Landroidx/media3/exoplayer/audio/AudioOutput;->u(F)V

    .line 116
    :cond_4
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->d0:Landroid/media/AudioDeviceInfo;

    .line 118
    if-eqz v0, :cond_5

    .line 120
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/o1;->D:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 122
    invoke-interface {v2, v0}, Landroidx/media3/exoplayer/audio/AudioOutput;->i(Landroid/media/AudioDeviceInfo;)V

    .line 125
    :cond_5
    const/4 v0, 0x1

    .line 126
    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/o1;->P:Z

    .line 128
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/o1;->D:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 130
    invoke-interface {v2}, Landroidx/media3/exoplayer/audio/AudioOutput;->s()I

    .line 133
    move-result v2

    .line 134
    iget v3, p0, Landroidx/media3/exoplayer/audio/o1;->a0:I

    .line 136
    if-eq v2, v3, :cond_6

    .line 138
    move v1, v0

    .line 139
    :cond_6
    iput v2, p0, Landroidx/media3/exoplayer/audio/o1;->a0:I

    .line 141
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/o1;->x:Landroidx/media3/exoplayer/audio/AudioSink$b;

    .line 143
    if-eqz v2, :cond_8

    .line 145
    iget-object v3, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 147
    invoke-static {v3}, Landroidx/media3/exoplayer/audio/o1$h;->d(Landroidx/media3/exoplayer/audio/o1$h;)Landroidx/media3/exoplayer/audio/AudioSink$a;

    .line 150
    move-result-object v3

    .line 151
    invoke-interface {v2, v3}, Landroidx/media3/exoplayer/audio/AudioSink$b;->c(Landroidx/media3/exoplayer/audio/AudioSink$a;)V

    .line 154
    if-eqz v1, :cond_8

    .line 156
    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/o1;->b0:Z

    .line 158
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 160
    invoke-static {v1}, Landroidx/media3/exoplayer/audio/o1$h;->b(Landroidx/media3/exoplayer/audio/o1$h;)Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;

    .line 163
    move-result-object v2

    .line 164
    invoke-virtual {v2}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->a()Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;

    .line 167
    move-result-object v2

    .line 168
    iget v3, p0, Landroidx/media3/exoplayer/audio/o1;->a0:I

    .line 170
    invoke-virtual {v2, v3}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;->n(I)Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;

    .line 173
    invoke-virtual {v2}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;->l()Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;

    .line 176
    move-result-object v2

    .line 177
    invoke-static {v1, v2}, Landroidx/media3/exoplayer/audio/o1$h;->e(Landroidx/media3/exoplayer/audio/o1$h;Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;)Landroidx/media3/exoplayer/audio/o1$h;

    .line 180
    move-result-object v1

    .line 181
    iput-object v1, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 183
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/o1;->y:Landroidx/media3/exoplayer/audio/o1$h;

    .line 185
    if-eqz v1, :cond_7

    .line 187
    invoke-static {v1}, Landroidx/media3/exoplayer/audio/o1$h;->b(Landroidx/media3/exoplayer/audio/o1$h;)Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;

    .line 190
    move-result-object v2

    .line 191
    invoke-virtual {v2}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->a()Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;

    .line 194
    move-result-object v2

    .line 195
    iget v3, p0, Landroidx/media3/exoplayer/audio/o1;->a0:I

    .line 197
    invoke-virtual {v2, v3}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;->n(I)Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;

    .line 200
    invoke-virtual {v2}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;->l()Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;

    .line 203
    move-result-object v2

    .line 204
    invoke-static {v1, v2}, Landroidx/media3/exoplayer/audio/o1$h;->e(Landroidx/media3/exoplayer/audio/o1$h;Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;)Landroidx/media3/exoplayer/audio/o1$h;

    .line 207
    move-result-object v1

    .line 208
    iput-object v1, p0, Landroidx/media3/exoplayer/audio/o1;->y:Landroidx/media3/exoplayer/audio/o1$h;

    .line 210
    :cond_7
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/o1;->x:Landroidx/media3/exoplayer/audio/AudioSink$b;

    .line 212
    iget v2, p0, Landroidx/media3/exoplayer/audio/o1;->a0:I

    .line 214
    invoke-interface {v1, v2}, Landroidx/media3/exoplayer/audio/AudioSink$b;->b(I)V

    .line 217
    :cond_8
    return v0
.end method

.method private k0()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->D:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method private l0()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->C:Landroidx/media3/exoplayer/audio/AudioOutputProvider$d;

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->h:Landroid/content/Context;

    .line 7
    if-eqz v0, :cond_0

    .line 9
    new-instance v0, Landroidx/media3/exoplayer/audio/m1;

    .line 11
    invoke-direct {v0, p0}, Landroidx/media3/exoplayer/audio/m1;-><init>(Landroidx/media3/exoplayer/audio/o1;)V

    .line 14
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->C:Landroidx/media3/exoplayer/audio/AudioOutputProvider$d;

    .line 16
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/o1;->B:Landroidx/media3/exoplayer/audio/AudioOutputProvider;

    .line 18
    invoke-interface {v1, v0}, Landroidx/media3/exoplayer/audio/AudioOutputProvider;->m(Landroidx/media3/exoplayer/audio/AudioOutputProvider$d;)V

    .line 21
    :cond_0
    return-void
.end method

.method private m0()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/o1$h;->b(Landroidx/media3/exoplayer/audio/o1$h;)Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;

    .line 6
    move-result-object v0

    .line 7
    iget-boolean v0, v0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->e:Z

    .line 9
    if-nez v0, :cond_0

    .line 11
    return-void

    .line 12
    :cond_0
    const/4 v0, 0x1

    .line 13
    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/o1;->h0:Z

    .line 15
    return-void
.end method

.method private n0(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/o1$h;->g(Landroidx/media3/exoplayer/audio/o1$h;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const-wide/16 v0, 0x14

    .line 12
    invoke-static {v0, v1}, Landroidx/media3/common/util/r1;->N1(J)J

    .line 15
    move-result-wide v0

    .line 16
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 18
    invoke-static {v2}, Landroidx/media3/exoplayer/audio/o1$h;->b(Landroidx/media3/exoplayer/audio/o1$h;)Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;

    .line 21
    move-result-object v2

    .line 22
    iget v2, v2, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->b:I

    .line 24
    invoke-static {v0, v1, v2}, Landroidx/media3/common/util/r1;->R(JI)J

    .line 27
    move-result-wide v0

    .line 28
    long-to-int v0, v0

    .line 29
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/o1;->f0()J

    .line 32
    move-result-wide v1

    .line 33
    int-to-long v3, v0

    .line 34
    cmp-long v3, v1, v3

    .line 36
    if-ltz v3, :cond_1

    .line 38
    :goto_0
    return-object p1

    .line 39
    :cond_1
    iget-object v3, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 41
    invoke-static {v3}, Landroidx/media3/exoplayer/audio/o1$h;->b(Landroidx/media3/exoplayer/audio/o1$h;)Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;

    .line 44
    move-result-object v3

    .line 45
    iget v3, v3, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->a:I

    .line 47
    iget-object v4, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 49
    invoke-static {v4}, Landroidx/media3/exoplayer/audio/o1$h;->i(Landroidx/media3/exoplayer/audio/o1$h;)I

    .line 52
    move-result v4

    .line 53
    long-to-int v1, v1

    .line 54
    invoke-static {p1, v3, v4, v1, v0}, Landroidx/media3/exoplayer/audio/y1;->a(Ljava/nio/ByteBuffer;IIII)Ljava/nio/ByteBuffer;

    .line 57
    move-result-object p1

    .line 58
    return-object p1
.end method

.method private o0()V
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/audio/o1;->k0:J

    .line 3
    const-wide/32 v2, 0x493e0

    .line 6
    cmp-long v0, v0, v2

    .line 8
    if-ltz v0, :cond_0

    .line 10
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->x:Landroidx/media3/exoplayer/audio/AudioSink$b;

    .line 12
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioSink$b;->g()V

    .line 15
    const-wide/16 v0, 0x0

    .line 17
    iput-wide v0, p0, Landroidx/media3/exoplayer/audio/o1;->k0:J

    .line 19
    :cond_0
    return-void
.end method

.method private p0()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/audio/o1;->W:Z

    .line 3
    if-nez v0, :cond_1

    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/o1;->W:Z

    .line 8
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->D:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 10
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioOutput;->v()Z

    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 16
    const/4 v0, 0x0

    .line 17
    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/o1;->X:Z

    .line 19
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->D:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 21
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioOutput;->stop()V

    .line 24
    :cond_1
    return-void
.end method

.method private q0(J)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/audio/AudioSink$WriteException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/audio/o1;->X(J)V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->U:Ljava/nio/ByteBuffer;

    .line 6
    if-eqz v0, :cond_0

    .line 8
    goto :goto_1

    .line 9
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->A:Landroidx/media3/common/audio/o;

    .line 11
    invoke-virtual {v0}, Landroidx/media3/common/audio/o;->h()Z

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1

    .line 17
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->S:Ljava/nio/ByteBuffer;

    .line 19
    if-eqz v0, :cond_5

    .line 21
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/audio/o1;->w0(Ljava/nio/ByteBuffer;)V

    .line 24
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/audio/o1;->X(J)V

    .line 27
    return-void

    .line 28
    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->A:Landroidx/media3/common/audio/o;

    .line 30
    invoke-virtual {v0}, Landroidx/media3/common/audio/o;->g()Z

    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_5

    .line 36
    :cond_2
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->A:Landroidx/media3/common/audio/o;

    .line 38
    invoke-virtual {v0}, Landroidx/media3/common/audio/o;->e()Ljava/nio/ByteBuffer;

    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v0}, Ljava/nio/Buffer;->hasRemaining()Z

    .line 45
    move-result v1

    .line 46
    if-eqz v1, :cond_3

    .line 48
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/audio/o1;->w0(Ljava/nio/ByteBuffer;)V

    .line 51
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/audio/o1;->X(J)V

    .line 54
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->U:Ljava/nio/ByteBuffer;

    .line 56
    if-eqz v0, :cond_2

    .line 58
    goto :goto_1

    .line 59
    :cond_3
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->S:Ljava/nio/ByteBuffer;

    .line 61
    if-eqz v0, :cond_5

    .line 63
    invoke-virtual {v0}, Ljava/nio/Buffer;->hasRemaining()Z

    .line 66
    move-result v0

    .line 67
    if-nez v0, :cond_4

    .line 69
    goto :goto_1

    .line 70
    :cond_4
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->A:Landroidx/media3/common/audio/o;

    .line 72
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/o1;->S:Ljava/nio/ByteBuffer;

    .line 74
    invoke-virtual {v0, v1}, Landroidx/media3/common/audio/o;->k(Ljava/nio/ByteBuffer;)V

    .line 77
    goto :goto_0

    .line 78
    :cond_5
    :goto_1
    return-void
.end method

.method private r0()V
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->y:Landroidx/media3/exoplayer/audio/o1$h;

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 11
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->y:Landroidx/media3/exoplayer/audio/o1$h;

    .line 14
    :cond_0
    :try_start_0
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->B:Landroidx/media3/exoplayer/audio/AudioOutputProvider;

    .line 16
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 18
    invoke-static {v1}, Landroidx/media3/exoplayer/audio/o1$h;->f(Landroidx/media3/exoplayer/audio/o1$h;)Landroidx/media3/common/m0;

    .line 21
    move-result-object v1

    .line 22
    const/4 v2, -0x1

    .line 23
    invoke-direct {p0, v1, v2}, Landroidx/media3/exoplayer/audio/o1;->b0(Landroidx/media3/common/m0;I)Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;

    .line 26
    move-result-object v1

    .line 27
    invoke-interface {v0, v1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider;->l(Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;)Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;

    .line 30
    move-result-object v7
    :try_end_0
    .catch Landroidx/media3/exoplayer/audio/AudioOutputProvider$ConfigurationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 31
    new-instance v2, Landroidx/media3/exoplayer/audio/o1$h;

    .line 33
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 35
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/o1$h;->c(Landroidx/media3/exoplayer/audio/o1$h;)Landroidx/media3/common/m0;

    .line 38
    move-result-object v3

    .line 39
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 41
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/o1$h;->f(Landroidx/media3/exoplayer/audio/o1$h;)Landroidx/media3/common/m0;

    .line 44
    move-result-object v4

    .line 45
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 47
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/o1$h;->j(Landroidx/media3/exoplayer/audio/o1$h;)I

    .line 50
    move-result v5

    .line 51
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 53
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/o1$h;->i(Landroidx/media3/exoplayer/audio/o1$h;)I

    .line 56
    move-result v6

    .line 57
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 59
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/o1$h;->a(Landroidx/media3/exoplayer/audio/o1$h;)Landroidx/media3/common/audio/o;

    .line 62
    move-result-object v8

    .line 63
    const/4 v9, 0x0

    .line 64
    invoke-direct/range {v2 .. v9}, Landroidx/media3/exoplayer/audio/o1$h;-><init>(Landroidx/media3/common/m0;Landroidx/media3/common/m0;IILandroidx/media3/exoplayer/audio/AudioOutputProvider$e;Landroidx/media3/common/audio/o;Landroidx/media3/exoplayer/audio/o1$a;)V

    .line 67
    iput-object v2, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 69
    goto :goto_0

    .line 70
    :catch_0
    move-exception v0

    .line 71
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 73
    new-instance v2, Landroidx/media3/exoplayer/audio/AudioSink$ConfigurationException;

    .line 75
    iget-object v3, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 77
    invoke-static {v3}, Landroidx/media3/exoplayer/audio/o1$h;->c(Landroidx/media3/exoplayer/audio/o1$h;)Landroidx/media3/common/m0;

    .line 80
    move-result-object v3

    .line 81
    invoke-direct {v2, v0, v3}, Landroidx/media3/exoplayer/audio/AudioSink$ConfigurationException;-><init>(Ljava/lang/Throwable;Landroidx/media3/common/m0;)V

    .line 84
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/Throwable;)V

    .line 87
    throw v1

    .line 88
    :cond_1
    :goto_0
    invoke-virtual {p0}, Landroidx/media3/exoplayer/audio/o1;->flush()V

    .line 91
    return-void
.end method

.method private s0()V
    .locals 10

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    iput-wide v0, p0, Landroidx/media3/exoplayer/audio/o1;->J:J

    .line 5
    iput-wide v0, p0, Landroidx/media3/exoplayer/audio/o1;->K:J

    .line 7
    iput-wide v0, p0, Landroidx/media3/exoplayer/audio/o1;->L:J

    .line 9
    iput-wide v0, p0, Landroidx/media3/exoplayer/audio/o1;->M:J

    .line 11
    const/4 v2, 0x0

    .line 12
    iput-boolean v2, p0, Landroidx/media3/exoplayer/audio/o1;->i0:Z

    .line 14
    iput v2, p0, Landroidx/media3/exoplayer/audio/o1;->N:I

    .line 16
    new-instance v3, Landroidx/media3/exoplayer/audio/o1$j;

    .line 18
    iget-object v4, p0, Landroidx/media3/exoplayer/audio/o1;->H:Landroidx/media3/common/l1;

    .line 20
    const-wide/16 v7, 0x0

    .line 22
    const/4 v9, 0x0

    .line 23
    const-wide/16 v5, 0x0

    .line 25
    invoke-direct/range {v3 .. v9}, Landroidx/media3/exoplayer/audio/o1$j;-><init>(Landroidx/media3/common/l1;JJLandroidx/media3/exoplayer/audio/o1$a;)V

    .line 28
    iput-object v3, p0, Landroidx/media3/exoplayer/audio/o1;->G:Landroidx/media3/exoplayer/audio/o1$j;

    .line 30
    iput-wide v0, p0, Landroidx/media3/exoplayer/audio/o1;->Q:J

    .line 32
    const/4 v0, 0x0

    .line 33
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->F:Landroidx/media3/exoplayer/audio/o1$j;

    .line 35
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/o1;->p:Ljava/util/ArrayDeque;

    .line 37
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->clear()V

    .line 40
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->S:Ljava/nio/ByteBuffer;

    .line 42
    iput v2, p0, Landroidx/media3/exoplayer/audio/o1;->T:I

    .line 44
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->U:Ljava/nio/ByteBuffer;

    .line 46
    iput-boolean v2, p0, Landroidx/media3/exoplayer/audio/o1;->W:Z

    .line 48
    iput-boolean v2, p0, Landroidx/media3/exoplayer/audio/o1;->V:Z

    .line 50
    iput-boolean v2, p0, Landroidx/media3/exoplayer/audio/o1;->X:Z

    .line 52
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->l:Landroidx/media3/exoplayer/audio/g2;

    .line 54
    invoke-virtual {v0}, Landroidx/media3/exoplayer/audio/g2;->p()V

    .line 57
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/o1;->y0()V

    .line 60
    return-void
.end method

.method private static t0(I)I
    .locals 1

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    if-eqz p0, :cond_0

    .line 4
    if-eq p0, v0, :cond_0

    .line 6
    return p0

    .line 7
    :cond_0
    return v0
.end method

.method private u0()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/o1;->k0()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->D:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 9
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/o1;->H:Landroidx/media3/common/l1;

    .line 11
    invoke-interface {v0, v1}, Landroidx/media3/exoplayer/audio/AudioOutput;->c(Landroidx/media3/common/l1;)V

    .line 14
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->D:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 16
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioOutput;->d()Landroidx/media3/common/l1;

    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->H:Landroidx/media3/common/l1;

    .line 22
    :cond_0
    return-void
.end method

.method private v0(Landroidx/media3/common/l1;)V
    .locals 7

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/audio/o1$j;

    .line 3
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    const/4 v6, 0x0

    .line 9
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 14
    move-object v1, p1

    .line 15
    invoke-direct/range {v0 .. v6}, Landroidx/media3/exoplayer/audio/o1$j;-><init>(Landroidx/media3/common/l1;JJLandroidx/media3/exoplayer/audio/o1$a;)V

    .line 18
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/o1;->k0()Z

    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_0

    .line 24
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->F:Landroidx/media3/exoplayer/audio/o1$j;

    .line 26
    return-void

    .line 27
    :cond_0
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->G:Landroidx/media3/exoplayer/audio/o1$j;

    .line 29
    return-void
.end method

.method private w0(Ljava/nio/ByteBuffer;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->U:Ljava/nio/ByteBuffer;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 11
    invoke-virtual {p1}, Ljava/nio/Buffer;->hasRemaining()Z

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1

    .line 17
    return-void

    .line 18
    :cond_1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/audio/o1;->n0(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/o1;->U:Ljava/nio/ByteBuffer;

    .line 24
    return-void
.end method

.method private x0()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/o1;->k0()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->D:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 9
    iget v1, p0, Landroidx/media3/exoplayer/audio/o1;->R:F

    .line 11
    invoke-interface {v0, v1}, Landroidx/media3/exoplayer/audio/AudioOutput;->g(F)V

    .line 14
    :cond_0
    return-void
.end method

.method private y0()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/o1$h;->a(Landroidx/media3/exoplayer/audio/o1$h;)Landroidx/media3/common/audio/o;

    .line 6
    move-result-object v0

    .line 7
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->A:Landroidx/media3/common/audio/o;

    .line 9
    invoke-virtual {v0}, Landroidx/media3/common/audio/o;->b()V

    .line 12
    return-void
.end method

.method private z0()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/audio/o1;->f0:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 7
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/o1$h;->g(Landroidx/media3/exoplayer/audio/o1$h;)Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 15
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/o1$h;->c(Landroidx/media3/exoplayer/audio/o1$h;)Landroidx/media3/common/m0;

    .line 18
    move-result-object v0

    .line 19
    iget v0, v0, Landroidx/media3/common/m0;->J:I

    .line 21
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/audio/o1;->A0(I)Z

    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_0

    .line 27
    const/4 v0, 0x1

    .line 28
    return v0

    .line 29
    :cond_0
    const/4 v0, 0x0

    .line 30
    return v0
.end method


# virtual methods
.method public A(Landroidx/media3/exoplayer/audio/AudioOutputProvider;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->B:Landroidx/media3/exoplayer/audio/AudioOutputProvider;

    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->B:Landroidx/media3/exoplayer/audio/AudioOutputProvider;

    .line 12
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioOutputProvider;->release()V

    .line 15
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/o1;->B:Landroidx/media3/exoplayer/audio/AudioOutputProvider;

    .line 17
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->C:Landroidx/media3/exoplayer/audio/AudioOutputProvider$d;

    .line 19
    if-eqz v0, :cond_1

    .line 21
    invoke-interface {p1, v0}, Landroidx/media3/exoplayer/audio/AudioOutputProvider;->m(Landroidx/media3/exoplayer/audio/AudioOutputProvider$d;)V

    .line 24
    :cond_1
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/o1;->r0()V

    .line 27
    return-void
.end method

.method public B(Ljava/nio/ByteBuffer;JI)Z
    .locals 17
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/audio/AudioSink$InitializationException;,
            Landroidx/media3/exoplayer/audio/AudioSink$WriteException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move-object/from16 v0, p1

    .line 5
    move-wide/from16 v2, p2

    .line 7
    move/from16 v4, p4

    .line 9
    iget-object v5, v1, Landroidx/media3/exoplayer/audio/o1;->S:Ljava/nio/ByteBuffer;

    .line 11
    const/4 v6, 0x1

    .line 12
    const/4 v7, 0x0

    .line 13
    if-eqz v5, :cond_1

    .line 15
    if-ne v0, v5, :cond_0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move v5, v7

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    move v5, v6

    .line 21
    :goto_1
    invoke-static {v5}, Lcom/google/common/base/j0;->d(Z)V

    .line 24
    iget-object v5, v1, Landroidx/media3/exoplayer/audio/o1;->y:Landroidx/media3/exoplayer/audio/o1$h;

    .line 26
    const/4 v8, 0x0

    .line 27
    if-eqz v5, :cond_6

    .line 29
    invoke-direct {v1}, Landroidx/media3/exoplayer/audio/o1;->Y()Z

    .line 32
    move-result v5

    .line 33
    if-nez v5, :cond_2

    .line 35
    goto/16 :goto_6

    .line 37
    :cond_2
    iget-object v5, v1, Landroidx/media3/exoplayer/audio/o1;->D:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 39
    if-eqz v5, :cond_4

    .line 41
    iget-object v9, v1, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 43
    invoke-static {v9}, Landroidx/media3/exoplayer/audio/o1$h;->b(Landroidx/media3/exoplayer/audio/o1$h;)Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;

    .line 46
    move-result-object v9

    .line 47
    iget-object v10, v1, Landroidx/media3/exoplayer/audio/o1;->y:Landroidx/media3/exoplayer/audio/o1$h;

    .line 49
    invoke-static {v10}, Landroidx/media3/exoplayer/audio/o1$h;->f(Landroidx/media3/exoplayer/audio/o1$h;)Landroidx/media3/common/m0;

    .line 52
    move-result-object v10

    .line 53
    const/4 v11, -0x1

    .line 54
    invoke-direct {v1, v10, v11}, Landroidx/media3/exoplayer/audio/o1;->b0(Landroidx/media3/common/m0;I)Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;

    .line 57
    move-result-object v10

    .line 58
    iget-object v11, v1, Landroidx/media3/exoplayer/audio/o1;->y:Landroidx/media3/exoplayer/audio/o1$h;

    .line 60
    invoke-static {v11}, Landroidx/media3/exoplayer/audio/o1$h;->b(Landroidx/media3/exoplayer/audio/o1$h;)Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;

    .line 63
    move-result-object v11

    .line 64
    invoke-interface {v5, v9, v10, v11}, Landroidx/media3/exoplayer/audio/AudioOutput;->m(Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;)Z

    .line 67
    move-result v5

    .line 68
    if-nez v5, :cond_4

    .line 70
    invoke-direct {v1}, Landroidx/media3/exoplayer/audio/o1;->p0()V

    .line 73
    invoke-virtual {v1}, Landroidx/media3/exoplayer/audio/o1;->z()Z

    .line 76
    move-result v5

    .line 77
    if-eqz v5, :cond_3

    .line 79
    goto/16 :goto_6

    .line 81
    :cond_3
    invoke-virtual {v1}, Landroidx/media3/exoplayer/audio/o1;->flush()V

    .line 84
    goto :goto_2

    .line 85
    :cond_4
    iget-object v5, v1, Landroidx/media3/exoplayer/audio/o1;->y:Landroidx/media3/exoplayer/audio/o1$h;

    .line 87
    iput-object v5, v1, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 89
    iput-object v8, v1, Landroidx/media3/exoplayer/audio/o1;->y:Landroidx/media3/exoplayer/audio/o1$h;

    .line 91
    iget-object v5, v1, Landroidx/media3/exoplayer/audio/o1;->D:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 93
    if-eqz v5, :cond_5

    .line 95
    invoke-interface {v5}, Landroidx/media3/exoplayer/audio/AudioOutput;->v()Z

    .line 98
    move-result v5

    .line 99
    if-eqz v5, :cond_5

    .line 101
    iget-object v5, v1, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 103
    invoke-static {v5}, Landroidx/media3/exoplayer/audio/o1$h;->b(Landroidx/media3/exoplayer/audio/o1$h;)Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;

    .line 106
    move-result-object v5

    .line 107
    iget-boolean v5, v5, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->k:Z

    .line 109
    if-eqz v5, :cond_5

    .line 111
    iget-object v5, v1, Landroidx/media3/exoplayer/audio/o1;->D:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 113
    invoke-interface {v5}, Landroidx/media3/exoplayer/audio/AudioOutput;->o()V

    .line 116
    iget-object v5, v1, Landroidx/media3/exoplayer/audio/o1;->D:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 118
    iget-object v9, v1, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 120
    invoke-static {v9}, Landroidx/media3/exoplayer/audio/o1$h;->c(Landroidx/media3/exoplayer/audio/o1$h;)Landroidx/media3/common/m0;

    .line 123
    move-result-object v9

    .line 124
    iget v9, v9, Landroidx/media3/common/m0;->K:I

    .line 126
    iget-object v10, v1, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 128
    invoke-static {v10}, Landroidx/media3/exoplayer/audio/o1$h;->c(Landroidx/media3/exoplayer/audio/o1$h;)Landroidx/media3/common/m0;

    .line 131
    move-result-object v10

    .line 132
    iget v10, v10, Landroidx/media3/common/m0;->L:I

    .line 134
    invoke-interface {v5, v9, v10}, Landroidx/media3/exoplayer/audio/AudioOutput;->k(II)V

    .line 137
    iput-boolean v6, v1, Landroidx/media3/exoplayer/audio/o1;->i0:Z

    .line 139
    :cond_5
    :goto_2
    invoke-direct {v1, v2, v3}, Landroidx/media3/exoplayer/audio/o1;->S(J)V

    .line 142
    :cond_6
    invoke-direct {v1}, Landroidx/media3/exoplayer/audio/o1;->k0()Z

    .line 145
    move-result v5

    .line 146
    if-nez v5, :cond_8

    .line 148
    :try_start_0
    invoke-direct {v1}, Landroidx/media3/exoplayer/audio/o1;->j0()Z

    .line 151
    move-result v5
    :try_end_0
    .catch Landroidx/media3/exoplayer/audio/AudioSink$InitializationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 152
    if-nez v5, :cond_8

    .line 154
    goto/16 :goto_6

    .line 156
    :catch_0
    move-exception v0

    .line 157
    iget-boolean v2, v0, Landroidx/media3/exoplayer/audio/AudioSink$InitializationException;->b:Z

    .line 159
    if-nez v2, :cond_7

    .line 161
    iget-object v2, v1, Landroidx/media3/exoplayer/audio/o1;->t:Landroidx/media3/exoplayer/audio/o1$l;

    .line 163
    invoke-virtual {v2, v0}, Landroidx/media3/exoplayer/audio/o1$l;->c(Ljava/lang/Exception;)V

    .line 166
    return v7

    .line 167
    :cond_7
    throw v0

    .line 168
    :cond_8
    iget-object v5, v1, Landroidx/media3/exoplayer/audio/o1;->t:Landroidx/media3/exoplayer/audio/o1$l;

    .line 170
    invoke-virtual {v5}, Landroidx/media3/exoplayer/audio/o1$l;->a()V

    .line 173
    iget-boolean v5, v1, Landroidx/media3/exoplayer/audio/o1;->P:Z

    .line 175
    const-wide/16 v9, 0x0

    .line 177
    if-eqz v5, :cond_a

    .line 179
    invoke-static {v9, v10, v2, v3}, Ljava/lang/Math;->max(JJ)J

    .line 182
    move-result-wide v11

    .line 183
    iput-wide v11, v1, Landroidx/media3/exoplayer/audio/o1;->Q:J

    .line 185
    iput-boolean v7, v1, Landroidx/media3/exoplayer/audio/o1;->O:Z

    .line 187
    iput-boolean v7, v1, Landroidx/media3/exoplayer/audio/o1;->P:Z

    .line 189
    invoke-direct {v1}, Landroidx/media3/exoplayer/audio/o1;->B0()Z

    .line 192
    move-result v5

    .line 193
    if-eqz v5, :cond_9

    .line 195
    invoke-direct {v1}, Landroidx/media3/exoplayer/audio/o1;->u0()V

    .line 198
    :cond_9
    invoke-direct {v1, v2, v3}, Landroidx/media3/exoplayer/audio/o1;->S(J)V

    .line 201
    iget-boolean v5, v1, Landroidx/media3/exoplayer/audio/o1;->Y:Z

    .line 203
    if-eqz v5, :cond_a

    .line 205
    invoke-virtual {v1}, Landroidx/media3/exoplayer/audio/o1;->play()V

    .line 208
    :cond_a
    iget-object v5, v1, Landroidx/media3/exoplayer/audio/o1;->S:Ljava/nio/ByteBuffer;

    .line 210
    if-nez v5, :cond_15

    .line 212
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->order()Ljava/nio/ByteOrder;

    .line 215
    move-result-object v5

    .line 216
    sget-object v11, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 218
    if-ne v5, v11, :cond_b

    .line 220
    move v5, v6

    .line 221
    goto :goto_3

    .line 222
    :cond_b
    move v5, v7

    .line 223
    :goto_3
    invoke-static {v5}, Lcom/google/common/base/j0;->d(Z)V

    .line 226
    invoke-virtual {v0}, Ljava/nio/Buffer;->hasRemaining()Z

    .line 229
    move-result v5

    .line 230
    if-nez v5, :cond_c

    .line 232
    goto :goto_4

    .line 233
    :cond_c
    iget-object v5, v1, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 235
    invoke-static {v5}, Landroidx/media3/exoplayer/audio/o1$h;->g(Landroidx/media3/exoplayer/audio/o1$h;)Z

    .line 238
    move-result v5

    .line 239
    if-nez v5, :cond_d

    .line 241
    iget v5, v1, Landroidx/media3/exoplayer/audio/o1;->N:I

    .line 243
    if-nez v5, :cond_d

    .line 245
    iget-object v5, v1, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 247
    invoke-static {v5}, Landroidx/media3/exoplayer/audio/o1$h;->b(Landroidx/media3/exoplayer/audio/o1$h;)Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;

    .line 250
    move-result-object v5

    .line 251
    iget v5, v5, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->a:I

    .line 253
    invoke-static {v5, v0}, Landroidx/media3/exoplayer/audio/o1;->c0(ILjava/nio/ByteBuffer;)I

    .line 256
    move-result v5

    .line 257
    iput v5, v1, Landroidx/media3/exoplayer/audio/o1;->N:I

    .line 259
    if-nez v5, :cond_d

    .line 261
    :goto_4
    return v6

    .line 262
    :cond_d
    iget-object v5, v1, Landroidx/media3/exoplayer/audio/o1;->F:Landroidx/media3/exoplayer/audio/o1$j;

    .line 264
    if-eqz v5, :cond_f

    .line 266
    invoke-direct {v1}, Landroidx/media3/exoplayer/audio/o1;->Y()Z

    .line 269
    move-result v5

    .line 270
    if-nez v5, :cond_e

    .line 272
    goto/16 :goto_6

    .line 274
    :cond_e
    invoke-direct {v1, v2, v3}, Landroidx/media3/exoplayer/audio/o1;->S(J)V

    .line 277
    iput-object v8, v1, Landroidx/media3/exoplayer/audio/o1;->F:Landroidx/media3/exoplayer/audio/o1$j;

    .line 279
    :cond_f
    iget-wide v11, v1, Landroidx/media3/exoplayer/audio/o1;->Q:J

    .line 281
    iget-object v5, v1, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 283
    invoke-direct {v1}, Landroidx/media3/exoplayer/audio/o1;->e0()J

    .line 286
    move-result-wide v13

    .line 287
    iget-object v15, v1, Landroidx/media3/exoplayer/audio/o1;->l:Landroidx/media3/exoplayer/audio/g2;

    .line 289
    invoke-virtual {v15}, Landroidx/media3/exoplayer/audio/g2;->o()J

    .line 292
    move-result-wide v15

    .line 293
    sub-long/2addr v13, v15

    .line 294
    invoke-static {v5, v13, v14}, Landroidx/media3/exoplayer/audio/o1$h;->h(Landroidx/media3/exoplayer/audio/o1$h;J)J

    .line 297
    move-result-wide v13

    .line 298
    add-long/2addr v11, v13

    .line 299
    iget-boolean v5, v1, Landroidx/media3/exoplayer/audio/o1;->O:Z

    .line 301
    if-nez v5, :cond_11

    .line 303
    sub-long v13, v11, v2

    .line 305
    invoke-static {v13, v14}, Ljava/lang/Math;->abs(J)J

    .line 308
    move-result-wide v13

    .line 309
    const-wide/32 v15, 0x30d40

    .line 312
    cmp-long v5, v13, v15

    .line 314
    if-lez v5, :cond_11

    .line 316
    iget-object v5, v1, Landroidx/media3/exoplayer/audio/o1;->x:Landroidx/media3/exoplayer/audio/AudioSink$b;

    .line 318
    if-eqz v5, :cond_10

    .line 320
    new-instance v13, Landroidx/media3/exoplayer/audio/AudioSink$UnexpectedDiscontinuityException;

    .line 322
    invoke-direct {v13, v2, v3, v11, v12}, Landroidx/media3/exoplayer/audio/AudioSink$UnexpectedDiscontinuityException;-><init>(JJ)V

    .line 325
    invoke-interface {v5, v13}, Landroidx/media3/exoplayer/audio/AudioSink$b;->f(Ljava/lang/Exception;)V

    .line 328
    :cond_10
    iput-boolean v6, v1, Landroidx/media3/exoplayer/audio/o1;->O:Z

    .line 330
    :cond_11
    iget-boolean v5, v1, Landroidx/media3/exoplayer/audio/o1;->O:Z

    .line 332
    if-eqz v5, :cond_13

    .line 334
    invoke-direct {v1}, Landroidx/media3/exoplayer/audio/o1;->Y()Z

    .line 337
    move-result v5

    .line 338
    if-nez v5, :cond_12

    .line 340
    goto :goto_6

    .line 341
    :cond_12
    sub-long v11, v2, v11

    .line 343
    iget-wide v13, v1, Landroidx/media3/exoplayer/audio/o1;->Q:J

    .line 345
    add-long/2addr v13, v11

    .line 346
    iput-wide v13, v1, Landroidx/media3/exoplayer/audio/o1;->Q:J

    .line 348
    iput-boolean v7, v1, Landroidx/media3/exoplayer/audio/o1;->O:Z

    .line 350
    invoke-direct {v1, v2, v3}, Landroidx/media3/exoplayer/audio/o1;->S(J)V

    .line 353
    iget-object v5, v1, Landroidx/media3/exoplayer/audio/o1;->x:Landroidx/media3/exoplayer/audio/AudioSink$b;

    .line 355
    if-eqz v5, :cond_13

    .line 357
    cmp-long v9, v11, v9

    .line 359
    if-eqz v9, :cond_13

    .line 361
    invoke-interface {v5}, Landroidx/media3/exoplayer/audio/AudioSink$b;->k()V

    .line 364
    :cond_13
    iget-object v5, v1, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 366
    invoke-static {v5}, Landroidx/media3/exoplayer/audio/o1$h;->g(Landroidx/media3/exoplayer/audio/o1$h;)Z

    .line 369
    move-result v5

    .line 370
    if-eqz v5, :cond_14

    .line 372
    iget-wide v9, v1, Landroidx/media3/exoplayer/audio/o1;->J:J

    .line 374
    invoke-virtual {v0}, Ljava/nio/Buffer;->remaining()I

    .line 377
    move-result v5

    .line 378
    int-to-long v11, v5

    .line 379
    add-long/2addr v9, v11

    .line 380
    iput-wide v9, v1, Landroidx/media3/exoplayer/audio/o1;->J:J

    .line 382
    goto :goto_5

    .line 383
    :cond_14
    iget-wide v9, v1, Landroidx/media3/exoplayer/audio/o1;->K:J

    .line 385
    iget v5, v1, Landroidx/media3/exoplayer/audio/o1;->N:I

    .line 387
    int-to-long v11, v5

    .line 388
    int-to-long v13, v4

    .line 389
    mul-long/2addr v11, v13

    .line 390
    add-long/2addr v11, v9

    .line 391
    iput-wide v11, v1, Landroidx/media3/exoplayer/audio/o1;->K:J

    .line 393
    :goto_5
    iput-object v0, v1, Landroidx/media3/exoplayer/audio/o1;->S:Ljava/nio/ByteBuffer;

    .line 395
    iput v4, v1, Landroidx/media3/exoplayer/audio/o1;->T:I

    .line 397
    :cond_15
    invoke-direct {v1, v2, v3}, Landroidx/media3/exoplayer/audio/o1;->q0(J)V

    .line 400
    iget-object v0, v1, Landroidx/media3/exoplayer/audio/o1;->S:Ljava/nio/ByteBuffer;

    .line 402
    invoke-virtual {v0}, Ljava/nio/Buffer;->hasRemaining()Z

    .line 405
    move-result v0

    .line 406
    if-nez v0, :cond_16

    .line 408
    iput-object v8, v1, Landroidx/media3/exoplayer/audio/o1;->S:Ljava/nio/ByteBuffer;

    .line 410
    iput v7, v1, Landroidx/media3/exoplayer/audio/o1;->T:I

    .line 412
    return v6

    .line 413
    :cond_16
    iget-object v0, v1, Landroidx/media3/exoplayer/audio/o1;->D:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 415
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioOutput;->l()Z

    .line 418
    move-result v0

    .line 419
    if-eqz v0, :cond_17

    .line 421
    const-string v0, "DefaultAudioSink"

    .line 423
    const-string v2, "Resetting stalled audio output"

    .line 425
    invoke-static {v0, v2}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 428
    invoke-virtual {v1}, Landroidx/media3/exoplayer/audio/o1;->flush()V

    .line 431
    return v6

    .line 432
    :cond_17
    :goto_6
    return v7
.end method

.method public C()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/audio/AudioSink$WriteException;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/audio/o1;->V:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/o1;->k0()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/o1;->Y()Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/o1;->p0()V

    .line 20
    const/4 v0, 0x1

    .line 21
    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/o1;->V:Z

    .line 23
    :cond_0
    return-void
.end method

.method public D(Z)J
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/o1;->k0()Z

    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_1

    .line 7
    iget-boolean p1, p0, Landroidx/media3/exoplayer/audio/o1;->P:Z

    .line 9
    if-eqz p1, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/o1;->D:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 14
    invoke-interface {p1}, Landroidx/media3/exoplayer/audio/AudioOutput;->j()J

    .line 17
    move-result-wide v0

    .line 18
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 20
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/o1;->f0()J

    .line 23
    move-result-wide v2

    .line 24
    invoke-static {p1, v2, v3}, Landroidx/media3/exoplayer/audio/o1$h;->k(Landroidx/media3/exoplayer/audio/o1$h;J)J

    .line 27
    move-result-wide v2

    .line 28
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->min(JJ)J

    .line 31
    move-result-wide v0

    .line 32
    invoke-direct {p0, v0, v1}, Landroidx/media3/exoplayer/audio/o1;->T(J)J

    .line 35
    move-result-wide v0

    .line 36
    invoke-direct {p0, v0, v1}, Landroidx/media3/exoplayer/audio/o1;->U(J)J

    .line 39
    move-result-wide v0

    .line 40
    return-wide v0

    .line 41
    :cond_1
    :goto_0
    const-wide/high16 v0, -0x8000000000000000L

    .line 43
    return-wide v0
.end method

.method public F()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/o1;->O:Z

    .line 4
    return-void
.end method

.method public a(Landroidx/media3/common/m0;)Z
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/audio/o1;->x(Landroidx/media3/common/m0;)I

    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    const/4 p1, 0x1

    .line 8
    return p1

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    return p1
.end method

.method public b()Z
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/o1;->k0()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    iget-boolean v0, p0, Landroidx/media3/exoplayer/audio/o1;->V:Z

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-virtual {p0}, Landroidx/media3/exoplayer/audio/o1;->z()Z

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    return v0

    .line 20
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 21
    return v0
.end method

.method public c(Landroidx/media3/common/l1;)V
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/o1;->B0()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/o1;->H:Landroidx/media3/common/l1;

    .line 9
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/o1;->u0()V

    .line 12
    return-void

    .line 13
    :cond_0
    new-instance v0, Landroidx/media3/common/l1;

    .line 15
    iget v1, p1, Landroidx/media3/common/l1;->a:F

    .line 17
    const v2, 0x3dcccccd    # 0.1f

    .line 20
    const/high16 v3, 0x41000000    # 8.0f

    .line 22
    invoke-static {v1, v2, v3}, Landroidx/media3/common/util/r1;->w(FFF)F

    .line 25
    move-result v1

    .line 26
    iget p1, p1, Landroidx/media3/common/l1;->b:F

    .line 28
    invoke-static {p1, v2, v3}, Landroidx/media3/common/util/r1;->w(FFF)F

    .line 31
    move-result p1

    .line 32
    invoke-direct {v0, v1, p1}, Landroidx/media3/common/l1;-><init>(FF)V

    .line 35
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->H:Landroidx/media3/common/l1;

    .line 37
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/audio/o1;->v0(Landroidx/media3/common/l1;)V

    .line 40
    return-void
.end method

.method public d()Landroidx/media3/common/l1;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->H:Landroidx/media3/common/l1;

    .line 3
    return-object v0
.end method

.method public e(Landroidx/media3/exoplayer/analytics/j4;)V
    .locals 0
    .param p1    # Landroidx/media3/exoplayer/analytics/j4;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/o1;->w:Landroidx/media3/exoplayer/analytics/j4;

    .line 3
    return-void
.end method

.method public f()Landroidx/media3/common/h;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->E:Landroidx/media3/common/h;

    .line 3
    return-object v0
.end method

.method public flush()V
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/o1;->k0()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_1

    .line 8
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/o1;->s0()V

    .line 11
    iput-object v1, p0, Landroidx/media3/exoplayer/audio/o1;->s:Landroidx/media3/exoplayer/audio/o1$c;

    .line 13
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->y:Landroidx/media3/exoplayer/audio/o1$h;

    .line 15
    if-eqz v0, :cond_0

    .line 17
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 19
    iput-object v1, p0, Landroidx/media3/exoplayer/audio/o1;->y:Landroidx/media3/exoplayer/audio/o1$h;

    .line 21
    :cond_0
    sget-object v0, Landroidx/media3/exoplayer/audio/o1;->A0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 23
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 26
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->D:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 28
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioOutput;->release()V

    .line 31
    iput-object v1, p0, Landroidx/media3/exoplayer/audio/o1;->D:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 33
    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->u:Landroidx/media3/exoplayer/audio/o1$l;

    .line 35
    invoke-virtual {v0}, Landroidx/media3/exoplayer/audio/o1$l;->a()V

    .line 38
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->t:Landroidx/media3/exoplayer/audio/o1$l;

    .line 40
    invoke-virtual {v0}, Landroidx/media3/exoplayer/audio/o1$l;->a()V

    .line 43
    const-wide/16 v2, 0x0

    .line 45
    iput-wide v2, p0, Landroidx/media3/exoplayer/audio/o1;->j0:J

    .line 47
    iput-wide v2, p0, Landroidx/media3/exoplayer/audio/o1;->k0:J

    .line 49
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->l0:Landroid/os/Handler;

    .line 51
    if-eqz v0, :cond_2

    .line 53
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 59
    :cond_2
    return-void
.end method

.method public g(F)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/audio/o1;->R:F

    .line 3
    cmpl-float v0, v0, p1

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iput p1, p0, Landroidx/media3/exoplayer/audio/o1;->R:F

    .line 9
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/o1;->x0()V

    .line 12
    :cond_0
    return-void
.end method

.method public h(Landroidx/media3/common/util/k;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->B:Landroidx/media3/exoplayer/audio/AudioOutputProvider;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider;->h(Landroidx/media3/common/util/k;)V

    .line 6
    return-void
.end method

.method public i(Landroid/media/AudioDeviceInfo;)V
    .locals 1
    .param p1    # Landroid/media/AudioDeviceInfo;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/o1;->d0:Landroid/media/AudioDeviceInfo;

    .line 3
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->D:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/audio/AudioOutput;->i(Landroid/media/AudioDeviceInfo;)V

    .line 10
    :cond_0
    return-void
.end method

.method public j(I)V
    .locals 1

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/o1;->t0(I)I

    .line 4
    move-result p1

    .line 5
    iget v0, p0, Landroidx/media3/exoplayer/audio/o1;->e0:I

    .line 7
    if-ne v0, p1, :cond_0

    .line 9
    return-void

    .line 10
    :cond_0
    iput p1, p0, Landroidx/media3/exoplayer/audio/o1;->e0:I

    .line 12
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/o1;->r0()V

    .line 15
    return-void
.end method

.method public k(II)V
    .locals 1
    .annotation build Landroidx/annotation/x0;
        value = 0x1d
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->D:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioOutput;->v()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 13
    if-eqz v0, :cond_0

    .line 15
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/o1$h;->b(Landroidx/media3/exoplayer/audio/o1$h;)Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;

    .line 18
    move-result-object v0

    .line 19
    iget-boolean v0, v0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->k:Z

    .line 21
    if-eqz v0, :cond_0

    .line 23
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->D:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 25
    invoke-interface {v0, p1, p2}, Landroidx/media3/exoplayer/audio/AudioOutput;->k(II)V

    .line 28
    :cond_0
    return-void
.end method

.method public l(Landroidx/media3/common/h;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->E:Landroidx/media3/common/h;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/common/h;->equals(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/o1;->E:Landroidx/media3/common/h;

    .line 12
    iget-boolean p1, p0, Landroidx/media3/exoplayer/audio/o1;->f0:Z

    .line 14
    if-eqz p1, :cond_1

    .line 16
    :goto_0
    return-void

    .line 17
    :cond_1
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/o1;->r0()V

    .line 20
    return-void
.end method

.method public m()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/audio/o1;->I:Z

    .line 3
    return v0
.end method

.method public n(Landroidx/media3/common/m;)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->c0:Landroidx/media3/common/m;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/common/m;->equals(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    return-void

    .line 10
    :cond_0
    iget v0, p1, Landroidx/media3/common/m;->a:I

    .line 12
    iget v1, p1, Landroidx/media3/common/m;->b:F

    .line 14
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/o1;->D:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 16
    if-eqz v2, :cond_2

    .line 18
    iget-object v3, p0, Landroidx/media3/exoplayer/audio/o1;->c0:Landroidx/media3/common/m;

    .line 20
    iget v3, v3, Landroidx/media3/common/m;->a:I

    .line 22
    if-eq v3, v0, :cond_1

    .line 24
    invoke-interface {v2, v0}, Landroidx/media3/exoplayer/audio/AudioOutput;->n(I)V

    .line 27
    :cond_1
    if-eqz v0, :cond_2

    .line 29
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->D:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 31
    invoke-interface {v0, v1}, Landroidx/media3/exoplayer/audio/AudioOutput;->u(F)V

    .line 34
    :cond_2
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/o1;->c0:Landroidx/media3/common/m;

    .line 36
    return-void
.end method

.method public o(I)V
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/audio/o1;->b0:Z

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    iget v0, p0, Landroidx/media3/exoplayer/audio/o1;->a0:I

    .line 8
    if-ne v0, p1, :cond_2

    .line 10
    iput-boolean v1, p0, Landroidx/media3/exoplayer/audio/o1;->b0:Z

    .line 12
    :cond_0
    iget v0, p0, Landroidx/media3/exoplayer/audio/o1;->a0:I

    .line 14
    if-eq v0, p1, :cond_2

    .line 16
    iput p1, p0, Landroidx/media3/exoplayer/audio/o1;->a0:I

    .line 18
    if-eqz p1, :cond_1

    .line 20
    const/4 v1, 0x1

    .line 21
    :cond_1
    iput-boolean v1, p0, Landroidx/media3/exoplayer/audio/o1;->Z:Z

    .line 23
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/o1;->r0()V

    .line 26
    :cond_2
    return-void
.end method

.method public p()J
    .locals 8

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/o1;->k0()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 12
    return-wide v0

    .line 13
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 15
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/o1$h;->g(Landroidx/media3/exoplayer/audio/o1$h;)Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 21
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 23
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/o1;->D:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 25
    invoke-interface {v1}, Landroidx/media3/exoplayer/audio/AudioOutput;->w()J

    .line 28
    move-result-wide v1

    .line 29
    invoke-static {v0, v1, v2}, Landroidx/media3/exoplayer/audio/o1$h;->k(Landroidx/media3/exoplayer/audio/o1$h;J)J

    .line 32
    move-result-wide v0

    .line 33
    return-wide v0

    .line 34
    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->D:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 36
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioOutput;->w()J

    .line 39
    move-result-wide v1

    .line 40
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 42
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/o1$h;->b(Landroidx/media3/exoplayer/audio/o1$h;)Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;

    .line 45
    move-result-object v0

    .line 46
    iget v0, v0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->a:I

    .line 48
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/o1;->d0(I)I

    .line 51
    move-result v0

    .line 52
    int-to-long v5, v0

    .line 53
    sget-object v7, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 55
    const-wide/32 v3, 0xf4240

    .line 58
    invoke-static/range {v1 .. v7}, Landroidx/media3/common/util/r1;->o2(JJJLjava/math/RoundingMode;)J

    .line 61
    move-result-wide v0

    .line 62
    return-wide v0
.end method

.method public pause()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/o1;->Y:Z

    .line 4
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/o1;->k0()Z

    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 10
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->D:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 12
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioOutput;->pause()V

    .line 15
    :cond_0
    return-void
.end method

.method public play()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/o1;->Y:Z

    .line 4
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/o1;->k0()Z

    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 10
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->D:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 12
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioOutput;->play()V

    .line 15
    :cond_0
    return-void
.end method

.method public q(Landroidx/media3/exoplayer/audio/AudioSink$b;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/o1;->x:Landroidx/media3/exoplayer/audio/AudioSink$b;

    .line 3
    return-void
.end method

.method public r(I)V
    .locals 2
    .annotation build Landroidx/annotation/x0;
        value = 0x1d
    .end annotation

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1d

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 13
    iput p1, p0, Landroidx/media3/exoplayer/audio/o1;->r:I

    .line 15
    return-void
.end method

.method public release()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->B:Landroidx/media3/exoplayer/audio/AudioOutputProvider;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioOutputProvider;->release()V

    .line 6
    return-void
.end method

.method public reset()V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/audio/o1;->flush()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->o:Lcom/google/common/collect/k6;

    .line 6
    invoke-virtual {v0}, Lcom/google/common/collect/k6;->l()Lcom/google/common/collect/mb;

    .line 9
    move-result-object v0

    .line 10
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 16
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Landroidx/media3/common/audio/AudioProcessor;

    .line 22
    invoke-interface {v1}, Landroidx/media3/common/audio/AudioProcessor;->reset()V

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->m:Landroidx/media3/common/audio/g0;

    .line 28
    invoke-virtual {v0}, Landroidx/media3/common/audio/q;->reset()V

    .line 31
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->n:Landroidx/media3/exoplayer/audio/f2;

    .line 33
    invoke-virtual {v0}, Landroidx/media3/common/audio/q;->reset()V

    .line 36
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->A:Landroidx/media3/common/audio/o;

    .line 38
    if-eqz v0, :cond_1

    .line 40
    invoke-virtual {v0}, Landroidx/media3/common/audio/o;->l()V

    .line 43
    :cond_1
    const/4 v0, 0x0

    .line 44
    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/o1;->Y:Z

    .line 46
    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/o1;->h0:Z

    .line 48
    return-void
.end method

.method public s()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/audio/o1;->f0:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/o1;->f0:Z

    .line 8
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/o1;->r0()V

    .line 11
    :cond_0
    return-void
.end method

.method public t(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/audio/o1;->I:Z

    .line 3
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/o1;->B0()Z

    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 9
    sget-object p1, Landroidx/media3/common/l1;->d:Landroidx/media3/common/l1;

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/o1;->H:Landroidx/media3/common/l1;

    .line 14
    :goto_0
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/audio/o1;->v0(Landroidx/media3/common/l1;)V

    .line 17
    return-void
.end method

.method public u(Landroidx/media3/common/m0;I[I)V
    .locals 12
    .param p3    # [I
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/audio/AudioSink$ConfigurationException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/o1;->l0()V

    .line 4
    iget-object v0, p1, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 6
    const-string v1, "audio/raw"

    .line 8
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 11
    move-result v0

    .line 12
    const/4 v1, -0x1

    .line 13
    if-eqz v0, :cond_2

    .line 15
    iget v0, p1, Landroidx/media3/common/m0;->J:I

    .line 17
    invoke-static {v0}, Landroidx/media3/common/util/r1;->p1(I)Z

    .line 20
    move-result v0

    .line 21
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 24
    iget v0, p1, Landroidx/media3/common/m0;->J:I

    .line 26
    iget v2, p1, Landroidx/media3/common/m0;->H:I

    .line 28
    invoke-static {v0}, Landroidx/media3/common/util/r1;->j0(I)I

    .line 31
    move-result v0

    .line 32
    mul-int/2addr v0, v2

    .line 33
    new-instance v2, Lcom/google/common/collect/k6$a;

    .line 35
    invoke-direct {v2}, Lcom/google/common/collect/k6$a;-><init>()V

    .line 38
    iget-object v3, p0, Landroidx/media3/exoplayer/audio/o1;->o:Lcom/google/common/collect/k6;

    .line 40
    invoke-virtual {v2, v3}, Lcom/google/common/collect/k6$a;->l(Ljava/lang/Iterable;)Lcom/google/common/collect/k6$a;

    .line 43
    iget v3, p1, Landroidx/media3/common/m0;->J:I

    .line 45
    invoke-direct {p0, v3}, Landroidx/media3/exoplayer/audio/o1;->A0(I)Z

    .line 48
    move-result v3

    .line 49
    if-eqz v3, :cond_0

    .line 51
    iget-object v3, p0, Landroidx/media3/exoplayer/audio/o1;->n:Landroidx/media3/exoplayer/audio/f2;

    .line 53
    invoke-virtual {v2, v3}, Lcom/google/common/collect/k6$a;->j(Ljava/lang/Object;)Lcom/google/common/collect/k6$a;

    .line 56
    goto :goto_0

    .line 57
    :cond_0
    iget-object v3, p0, Landroidx/media3/exoplayer/audio/o1;->m:Landroidx/media3/common/audio/g0;

    .line 59
    invoke-virtual {v2, v3}, Lcom/google/common/collect/k6$a;->j(Ljava/lang/Object;)Lcom/google/common/collect/k6$a;

    .line 62
    iget-object v3, p0, Landroidx/media3/exoplayer/audio/o1;->i:Landroidx/media3/common/audio/p;

    .line 64
    invoke-interface {v3}, Landroidx/media3/common/audio/p;->a()[Landroidx/media3/common/audio/AudioProcessor;

    .line 67
    move-result-object v3

    .line 68
    invoke-virtual {v2, v3}, Lcom/google/common/collect/k6$a;->k([Ljava/lang/Object;)Lcom/google/common/collect/k6$a;

    .line 71
    :goto_0
    new-instance v3, Landroidx/media3/common/audio/o;

    .line 73
    invoke-virtual {v2}, Lcom/google/common/collect/k6$a;->n()Lcom/google/common/collect/k6;

    .line 76
    move-result-object v2

    .line 77
    invoke-direct {v3, v2}, Landroidx/media3/common/audio/o;-><init>(Lcom/google/common/collect/k6;)V

    .line 80
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/o1;->A:Landroidx/media3/common/audio/o;

    .line 82
    invoke-virtual {v3, v2}, Landroidx/media3/common/audio/o;->equals(Ljava/lang/Object;)Z

    .line 85
    move-result v2

    .line 86
    if-eqz v2, :cond_1

    .line 88
    iget-object v3, p0, Landroidx/media3/exoplayer/audio/o1;->A:Landroidx/media3/common/audio/o;

    .line 90
    :cond_1
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/o1;->l:Landroidx/media3/exoplayer/audio/g2;

    .line 92
    iget v4, p1, Landroidx/media3/common/m0;->K:I

    .line 94
    iget v5, p1, Landroidx/media3/common/m0;->L:I

    .line 96
    invoke-virtual {v2, v4, v5}, Landroidx/media3/exoplayer/audio/g2;->q(II)V

    .line 99
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/o1;->k:Landroidx/media3/exoplayer/audio/g1;

    .line 101
    invoke-virtual {v2, p3}, Landroidx/media3/exoplayer/audio/g1;->o([I)V

    .line 104
    new-instance p3, Landroidx/media3/common/audio/AudioProcessor$a;

    .line 106
    invoke-direct {p3, p1}, Landroidx/media3/common/audio/AudioProcessor$a;-><init>(Landroidx/media3/common/m0;)V

    .line 109
    :try_start_0
    invoke-virtual {v3, p3}, Landroidx/media3/common/audio/o;->a(Landroidx/media3/common/audio/AudioProcessor$a;)Landroidx/media3/common/audio/AudioProcessor$a;

    .line 112
    move-result-object p3
    :try_end_0
    .catch Landroidx/media3/common/audio/AudioProcessor$UnhandledAudioFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 113
    invoke-virtual {p1}, Landroidx/media3/common/m0;->b()Landroidx/media3/common/m0$b;

    .line 116
    move-result-object v2

    .line 117
    iget v4, p3, Landroidx/media3/common/audio/AudioProcessor$a;->c:I

    .line 119
    invoke-virtual {v2, v4}, Landroidx/media3/common/m0$b;->t0(I)Landroidx/media3/common/m0$b;

    .line 122
    iget v4, p3, Landroidx/media3/common/audio/AudioProcessor$a;->a:I

    .line 124
    invoke-virtual {v2, v4}, Landroidx/media3/common/m0$b;->B0(I)Landroidx/media3/common/m0$b;

    .line 127
    iget v4, p3, Landroidx/media3/common/audio/AudioProcessor$a;->b:I

    .line 129
    invoke-virtual {v2, v4}, Landroidx/media3/common/m0$b;->U(I)Landroidx/media3/common/m0$b;

    .line 132
    invoke-virtual {v2}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 135
    move-result-object v2

    .line 136
    iget v4, p3, Landroidx/media3/common/audio/AudioProcessor$a;->c:I

    .line 138
    iget p3, p3, Landroidx/media3/common/audio/AudioProcessor$a;->b:I

    .line 140
    invoke-static {v4}, Landroidx/media3/common/util/r1;->j0(I)I

    .line 143
    move-result v4

    .line 144
    mul-int/2addr v4, p3

    .line 145
    move v7, v0

    .line 146
    move-object v6, v2

    .line 147
    move v8, v4

    .line 148
    :goto_1
    move-object v10, v3

    .line 149
    goto :goto_2

    .line 150
    :catch_0
    move-exception v0

    .line 151
    move-object p2, v0

    .line 152
    new-instance p3, Landroidx/media3/exoplayer/audio/AudioSink$ConfigurationException;

    .line 154
    invoke-direct {p3, p2, p1}, Landroidx/media3/exoplayer/audio/AudioSink$ConfigurationException;-><init>(Ljava/lang/Throwable;Landroidx/media3/common/m0;)V

    .line 157
    throw p3

    .line 158
    :cond_2
    new-instance v3, Landroidx/media3/common/audio/o;

    .line 160
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    .line 163
    move-result-object p3

    .line 164
    invoke-direct {v3, p3}, Landroidx/media3/common/audio/o;-><init>(Lcom/google/common/collect/k6;)V

    .line 167
    move-object v6, p1

    .line 168
    move v7, v1

    .line 169
    move v8, v7

    .line 170
    goto :goto_1

    .line 171
    :goto_2
    if-eqz p2, :cond_3

    .line 173
    goto :goto_3

    .line 174
    :cond_3
    move p2, v1

    .line 175
    :goto_3
    invoke-direct {p0, v6, p2}, Landroidx/media3/exoplayer/audio/o1;->b0(Landroidx/media3/common/m0;I)Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;

    .line 178
    move-result-object p2

    .line 179
    :try_start_1
    iget-object p3, p0, Landroidx/media3/exoplayer/audio/o1;->B:Landroidx/media3/exoplayer/audio/AudioOutputProvider;

    .line 181
    invoke-interface {p3, p2}, Landroidx/media3/exoplayer/audio/AudioOutputProvider;->l(Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;)Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;

    .line 184
    move-result-object v9
    :try_end_1
    .catch Landroidx/media3/exoplayer/audio/AudioOutputProvider$ConfigurationException; {:try_start_1 .. :try_end_1} :catch_1

    .line 185
    iget p3, v9, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->a:I

    .line 187
    const-string v0, ")"

    .line 189
    if-eqz p3, :cond_6

    .line 191
    iget p3, v9, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->c:I

    .line 193
    if-eqz p3, :cond_5

    .line 195
    const/4 p2, 0x0

    .line 196
    iput-boolean p2, p0, Landroidx/media3/exoplayer/audio/o1;->h0:Z

    .line 198
    new-instance v4, Landroidx/media3/exoplayer/audio/o1$h;

    .line 200
    const/4 v11, 0x0

    .line 201
    move-object v5, p1

    .line 202
    invoke-direct/range {v4 .. v11}, Landroidx/media3/exoplayer/audio/o1$h;-><init>(Landroidx/media3/common/m0;Landroidx/media3/common/m0;IILandroidx/media3/exoplayer/audio/AudioOutputProvider$e;Landroidx/media3/common/audio/o;Landroidx/media3/exoplayer/audio/o1$a;)V

    .line 205
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/o1;->k0()Z

    .line 208
    move-result p1

    .line 209
    if-eqz p1, :cond_4

    .line 211
    iput-object v4, p0, Landroidx/media3/exoplayer/audio/o1;->y:Landroidx/media3/exoplayer/audio/o1$h;

    .line 213
    return-void

    .line 214
    :cond_4
    iput-object v4, p0, Landroidx/media3/exoplayer/audio/o1;->z:Landroidx/media3/exoplayer/audio/o1$h;

    .line 216
    return-void

    .line 217
    :cond_5
    new-instance p1, Landroidx/media3/exoplayer/audio/AudioSink$ConfigurationException;

    .line 219
    new-instance p3, Ljava/lang/StringBuilder;

    .line 221
    const-string v1, "Invalid output channel config (isOffload="

    .line 223
    invoke-direct {p3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 226
    iget-boolean v1, v9, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->e:Z

    .line 228
    invoke-static {p3, v1, v0}, Landroidx/appcompat/app/h;->a(Ljava/lang/StringBuilder;ZLjava/lang/String;)Ljava/lang/String;

    .line 231
    move-result-object p3

    .line 232
    iget-object p2, p2, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;->a:Landroidx/media3/common/m0;

    .line 234
    invoke-direct {p1, p3, p2}, Landroidx/media3/exoplayer/audio/AudioSink$ConfigurationException;-><init>(Ljava/lang/String;Landroidx/media3/common/m0;)V

    .line 237
    throw p1

    .line 238
    :cond_6
    new-instance p1, Landroidx/media3/exoplayer/audio/AudioSink$ConfigurationException;

    .line 240
    new-instance p3, Ljava/lang/StringBuilder;

    .line 242
    const-string v1, "Invalid output encoding (isOffload="

    .line 244
    invoke-direct {p3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 247
    iget-boolean v1, v9, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->e:Z

    .line 249
    invoke-static {p3, v1, v0}, Landroidx/appcompat/app/h;->a(Ljava/lang/StringBuilder;ZLjava/lang/String;)Ljava/lang/String;

    .line 252
    move-result-object p3

    .line 253
    iget-object p2, p2, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;->a:Landroidx/media3/common/m0;

    .line 255
    invoke-direct {p1, p3, p2}, Landroidx/media3/exoplayer/audio/AudioSink$ConfigurationException;-><init>(Ljava/lang/String;Landroidx/media3/common/m0;)V

    .line 258
    throw p1

    .line 259
    :catch_1
    move-exception v0

    .line 260
    move-object v5, p1

    .line 261
    move-object p1, v0

    .line 262
    new-instance p2, Landroidx/media3/exoplayer/audio/AudioSink$ConfigurationException;

    .line 264
    invoke-direct {p2, p1, v5}, Landroidx/media3/exoplayer/audio/AudioSink$ConfigurationException;-><init>(Ljava/lang/Throwable;Landroidx/media3/common/m0;)V

    .line 267
    throw p2
.end method

.method public v()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/audio/o1;->Z:Z

    .line 3
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 6
    iget-boolean v0, p0, Landroidx/media3/exoplayer/audio/o1;->f0:Z

    .line 8
    if-nez v0, :cond_0

    .line 10
    const/4 v0, 0x1

    .line 11
    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/o1;->f0:Z

    .line 13
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/o1;->r0()V

    .line 16
    :cond_0
    return-void
.end method

.method public w()Landroidx/media3/exoplayer/audio/e;
    .locals 2
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->B:Landroidx/media3/exoplayer/audio/AudioOutputProvider;

    .line 3
    instance-of v1, v0, Landroidx/media3/exoplayer/audio/e1;

    .line 5
    if-eqz v1, :cond_0

    .line 7
    check-cast v0, Landroidx/media3/exoplayer/audio/e1;

    .line 9
    invoke-virtual {v0}, Landroidx/media3/exoplayer/audio/e1;->c()Landroidx/media3/exoplayer/audio/e;

    .line 12
    move-result-object v0

    .line 13
    return-object v0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return-object v0
.end method

.method public x(Landroidx/media3/common/m0;)I
    .locals 6

    .prologue
    .line 1
    iget v0, p1, Landroidx/media3/common/m0;->J:I

    .line 3
    invoke-static {v0}, Landroidx/media3/common/util/r1;->p1(I)Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x2

    .line 8
    const/4 v2, 0x1

    .line 9
    const/4 v3, 0x0

    .line 10
    if-eqz v0, :cond_1

    .line 12
    iget v0, p1, Landroidx/media3/common/m0;->J:I

    .line 14
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/audio/o1;->A0(I)Z

    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 20
    iget v4, p1, Landroidx/media3/common/m0;->J:I

    .line 22
    const/4 v5, 0x4

    .line 23
    if-eq v4, v5, :cond_0

    .line 25
    invoke-virtual {p1}, Landroidx/media3/common/m0;->b()Landroidx/media3/common/m0$b;

    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p1, v5}, Landroidx/media3/common/m0$b;->t0(I)Landroidx/media3/common/m0$b;

    .line 32
    invoke-virtual {p1}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 35
    move-result-object p1

    .line 36
    move v4, v2

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    move v4, v3

    .line 39
    :goto_0
    if-nez v0, :cond_2

    .line 41
    iget v0, p1, Landroidx/media3/common/m0;->J:I

    .line 43
    if-eq v0, v1, :cond_2

    .line 45
    invoke-virtual {p1}, Landroidx/media3/common/m0;->b()Landroidx/media3/common/m0$b;

    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {p1, v1}, Landroidx/media3/common/m0$b;->t0(I)Landroidx/media3/common/m0$b;

    .line 52
    invoke-virtual {p1}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 55
    move-result-object p1

    .line 56
    move v4, v2

    .line 57
    goto :goto_1

    .line 58
    :cond_1
    move v4, v3

    .line 59
    :cond_2
    :goto_1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->B:Landroidx/media3/exoplayer/audio/AudioOutputProvider;

    .line 61
    const/4 v5, -0x1

    .line 62
    invoke-direct {p0, p1, v5}, Landroidx/media3/exoplayer/audio/o1;->b0(Landroidx/media3/common/m0;I)Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;

    .line 65
    move-result-object p1

    .line 66
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider;->i(Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;)Landroidx/media3/exoplayer/audio/AudioOutputProvider$c;

    .line 69
    move-result-object p1

    .line 70
    iget p1, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$c;->d:I

    .line 72
    if-eq p1, v2, :cond_5

    .line 74
    if-eq p1, v1, :cond_3

    .line 76
    return v3

    .line 77
    :cond_3
    if-eqz v4, :cond_4

    .line 79
    return v2

    .line 80
    :cond_4
    return v1

    .line 81
    :cond_5
    return v2
.end method

.method public y(Landroidx/media3/common/m0;)Landroidx/media3/exoplayer/audio/q;
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/audio/o1;->h0:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object p1, Landroidx/media3/exoplayer/audio/q;->d:Landroidx/media3/exoplayer/audio/q;

    .line 7
    return-object p1

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->B:Landroidx/media3/exoplayer/audio/AudioOutputProvider;

    .line 10
    const/4 v1, -0x1

    .line 11
    invoke-direct {p0, p1, v1}, Landroidx/media3/exoplayer/audio/o1;->b0(Landroidx/media3/common/m0;I)Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;

    .line 14
    move-result-object p1

    .line 15
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider;->i(Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;)Landroidx/media3/exoplayer/audio/AudioOutputProvider$c;

    .line 18
    move-result-object p1

    .line 19
    new-instance v0, Landroidx/media3/exoplayer/audio/q$b;

    .line 21
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 24
    iget-boolean v1, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$c;->a:Z

    .line 26
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/audio/q$b;->e(Z)Landroidx/media3/exoplayer/audio/q$b;

    .line 29
    iget-boolean v1, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$c;->b:Z

    .line 31
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/audio/q$b;->f(Z)Landroidx/media3/exoplayer/audio/q$b;

    .line 34
    iget-boolean p1, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$c;->c:Z

    .line 36
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/audio/q$b;->g(Z)Landroidx/media3/exoplayer/audio/q$b;

    .line 39
    invoke-virtual {v0}, Landroidx/media3/exoplayer/audio/q$b;->d()Landroidx/media3/exoplayer/audio/q;

    .line 42
    move-result-object p1

    .line 43
    return-object p1
.end method

.method public z()Z
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/o1;->k0()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 9
    const/16 v1, 0x1d

    .line 11
    if-lt v0, v1, :cond_0

    .line 13
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1;->D:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 15
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioOutput;->v()Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 21
    iget-boolean v0, p0, Landroidx/media3/exoplayer/audio/o1;->X:Z

    .line 23
    if-nez v0, :cond_1

    .line 25
    :cond_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/o1;->f0()J

    .line 28
    move-result-wide v0

    .line 29
    invoke-direct {p0, v0, v1}, Landroidx/media3/exoplayer/audio/o1;->h0(J)Z

    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_1

    .line 35
    const/4 v0, 0x1

    .line 36
    return v0

    .line 37
    :cond_1
    const/4 v0, 0x0

    .line 38
    return v0
.end method
