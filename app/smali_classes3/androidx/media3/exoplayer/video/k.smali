.class public Landroidx/media3/exoplayer/video/k;
.super Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;
.source "MediaCodecVideoRenderer.java"

# interfaces
.implements Landroidx/media3/exoplayer/video/v$c;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/video/k$d;,
        Landroidx/media3/exoplayer/video/k$c;,
        Landroidx/media3/exoplayer/video/k$f;,
        Landroidx/media3/exoplayer/video/k$e;
    }
.end annotation


# static fields
.field public static final D4:J = 0x3a98L

.field private static final E4:Ljava/lang/String;

.field private static final F4:Ljava/lang/String;

.field private static final G4:Ljava/lang/String;

.field private static final H4:Ljava/lang/String;

.field private static final I4:Ljava/lang/String;

.field private static final J4:[I

.field private static final K4:F = 1.5f

.field private static final L4:J = 0x7fffffffffffffffL

.field private static final M4:I = 0x200000

.field private static final N4:J = -0x7530L

.field private static final O4:J = -0x7a120L

.field private static final P4:J = 0x186a0L

.field private static final Q4:I = 0x0

.field private static final R4:F = 0.01f

.field private static S4:Z

.field private static T4:Z


# instance fields
.field private A4:Z

.field private B4:I

.field private C4:J

.field private final H3:Landroid/content/Context;

.field private final I3:Z

.field private final J3:Landroidx/media3/exoplayer/video/r0$a;

.field private final K3:I

.field private final L3:Z

.field private final M3:Landroidx/media3/exoplayer/video/v;

.field private final N3:Landroidx/media3/exoplayer/video/v$b;

.field private final O3:Landroidx/media3/exoplayer/video/a;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final P3:J

.field private final Q3:Landroidx/media3/exoplayer/video/w;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final R3:Ljava/util/PriorityQueue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/PriorityQueue<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field private final S3:Z

.field private final T3:Z

.field private U3:Landroidx/media3/exoplayer/video/k$e;

.field private V3:Z

.field private W3:Z

.field private X3:Landroidx/media3/exoplayer/video/VideoSink;

.field private Y3:Z

.field private Z3:I

.field private a4:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/media3/common/f0;",
            ">;"
        }
    .end annotation
.end field

.field private b4:Landroid/view/Surface;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private c4:Landroidx/media3/exoplayer/video/PlaceholderSurface;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private d4:Landroidx/media3/common/util/v0;

.field private e4:Z

.field private f4:I

.field private g4:I

.field private h4:J

.field private i4:I

.field private j4:I

.field private k4:I

.field private l4:Landroidx/media3/exoplayer/n5;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private m4:J

.field private n4:Z

.field private o4:J

.field private p4:I

.field private q4:J

.field private r4:Landroidx/media3/common/b5;

.field private s4:Landroidx/media3/common/b5;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private t4:I

.field private u4:Z

.field private v4:I

.field w4:Landroidx/media3/exoplayer/video/k$f;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private x4:Landroidx/media3/exoplayer/video/u;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private y4:J

.field private z4:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "crop-top"

    sput-object v0, Landroidx/media3/exoplayer/video/k;->I4:Ljava/lang/String;

    const-string v0, "crop-bottom"

    sput-object v0, Landroidx/media3/exoplayer/video/k;->H4:Ljava/lang/String;

    const-string v0, "crop-right"

    sput-object v0, Landroidx/media3/exoplayer/video/k;->G4:Ljava/lang/String;

    const-string v0, "crop-left"

    sput-object v0, Landroidx/media3/exoplayer/video/k;->F4:Ljava/lang/String;

    const-string v0, "MediaCodecVideoRenderer"

    sput-object v0, Landroidx/media3/exoplayer/video/k;->E4:Ljava/lang/String;

    .line 1
    const/16 v0, 0x9

    .line 3
    new-array v0, v0, [I

    .line 5
    fill-array-data v0, :array_0

    .line 8
    sput-object v0, Landroidx/media3/exoplayer/video/k;->J4:[I

    .line 10
    return-void

    .line 5
    :array_0
    .array-data 4
        0x780
        0x640
        0x5a0
        0x500
        0x3c0
        0x356
        0x280
        0x21c
        0x1e0
    .end array-data
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/media3/exoplayer/mediacodec/h0;)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/video/k$d;

    invoke-direct {v0, p1}, Landroidx/media3/exoplayer/video/k$d;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0, p2}, Landroidx/media3/exoplayer/video/k$d;->A(Landroidx/media3/exoplayer/mediacodec/h0;)Landroidx/media3/exoplayer/video/k$d;

    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/video/k;-><init>(Landroidx/media3/exoplayer/video/k$d;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/media3/exoplayer/mediacodec/h0;J)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 2
    new-instance v0, Landroidx/media3/exoplayer/video/k$d;

    invoke-direct {v0, p1}, Landroidx/media3/exoplayer/video/k$d;-><init>(Landroid/content/Context;)V

    .line 3
    invoke-virtual {v0, p2}, Landroidx/media3/exoplayer/video/k$d;->A(Landroidx/media3/exoplayer/mediacodec/h0;)Landroidx/media3/exoplayer/video/k$d;

    .line 4
    invoke-virtual {v0, p3, p4}, Landroidx/media3/exoplayer/video/k$d;->s(J)Landroidx/media3/exoplayer/video/k$d;

    .line 5
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/video/k;-><init>(Landroidx/media3/exoplayer/video/k$d;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/media3/exoplayer/mediacodec/h0;JLandroid/os/Handler;Landroidx/media3/exoplayer/video/r0;I)V
    .locals 1
    .param p5    # Landroid/os/Handler;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p6    # Landroidx/media3/exoplayer/video/r0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 6
    new-instance v0, Landroidx/media3/exoplayer/video/k$d;

    invoke-direct {v0, p1}, Landroidx/media3/exoplayer/video/k$d;-><init>(Landroid/content/Context;)V

    .line 7
    invoke-virtual {v0, p2}, Landroidx/media3/exoplayer/video/k$d;->A(Landroidx/media3/exoplayer/mediacodec/h0;)Landroidx/media3/exoplayer/video/k$d;

    .line 8
    invoke-virtual {v0, p3, p4}, Landroidx/media3/exoplayer/video/k$d;->s(J)Landroidx/media3/exoplayer/video/k$d;

    .line 9
    invoke-virtual {v0, p5}, Landroidx/media3/exoplayer/video/k$d;->x(Landroid/os/Handler;)Landroidx/media3/exoplayer/video/k$d;

    .line 10
    invoke-virtual {v0, p6}, Landroidx/media3/exoplayer/video/k$d;->y(Landroidx/media3/exoplayer/video/r0;)Landroidx/media3/exoplayer/video/k$d;

    .line 11
    invoke-virtual {v0, p7}, Landroidx/media3/exoplayer/video/k$d;->z(I)Landroidx/media3/exoplayer/video/k$d;

    .line 12
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/video/k;-><init>(Landroidx/media3/exoplayer/video/k$d;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/media3/exoplayer/mediacodec/h0;JZLandroid/os/Handler;Landroidx/media3/exoplayer/video/r0;I)V
    .locals 1
    .param p6    # Landroid/os/Handler;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p7    # Landroidx/media3/exoplayer/video/r0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 13
    new-instance v0, Landroidx/media3/exoplayer/video/k$d;

    invoke-direct {v0, p1}, Landroidx/media3/exoplayer/video/k$d;-><init>(Landroid/content/Context;)V

    .line 14
    invoke-virtual {v0, p2}, Landroidx/media3/exoplayer/video/k$d;->A(Landroidx/media3/exoplayer/mediacodec/h0;)Landroidx/media3/exoplayer/video/k$d;

    .line 15
    invoke-virtual {v0, p3, p4}, Landroidx/media3/exoplayer/video/k$d;->s(J)Landroidx/media3/exoplayer/video/k$d;

    .line 16
    invoke-virtual {v0, p5}, Landroidx/media3/exoplayer/video/k$d;->v(Z)Landroidx/media3/exoplayer/video/k$d;

    .line 17
    invoke-virtual {v0, p6}, Landroidx/media3/exoplayer/video/k$d;->x(Landroid/os/Handler;)Landroidx/media3/exoplayer/video/k$d;

    .line 18
    invoke-virtual {v0, p7}, Landroidx/media3/exoplayer/video/k$d;->y(Landroidx/media3/exoplayer/video/r0;)Landroidx/media3/exoplayer/video/k$d;

    .line 19
    invoke-virtual {v0, p8}, Landroidx/media3/exoplayer/video/k$d;->z(I)Landroidx/media3/exoplayer/video/k$d;

    .line 20
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/video/k;-><init>(Landroidx/media3/exoplayer/video/k$d;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/media3/exoplayer/mediacodec/u$b;Landroidx/media3/exoplayer/mediacodec/h0;JZLandroid/os/Handler;Landroidx/media3/exoplayer/video/r0;I)V
    .locals 1
    .param p7    # Landroid/os/Handler;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p8    # Landroidx/media3/exoplayer/video/r0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 21
    new-instance v0, Landroidx/media3/exoplayer/video/k$d;

    invoke-direct {v0, p1}, Landroidx/media3/exoplayer/video/k$d;-><init>(Landroid/content/Context;)V

    .line 22
    invoke-virtual {v0, p3}, Landroidx/media3/exoplayer/video/k$d;->A(Landroidx/media3/exoplayer/mediacodec/h0;)Landroidx/media3/exoplayer/video/k$d;

    .line 23
    invoke-virtual {v0, p2}, Landroidx/media3/exoplayer/video/k$d;->u(Landroidx/media3/exoplayer/mediacodec/u$b;)Landroidx/media3/exoplayer/video/k$d;

    .line 24
    invoke-virtual {v0, p4, p5}, Landroidx/media3/exoplayer/video/k$d;->s(J)Landroidx/media3/exoplayer/video/k$d;

    .line 25
    invoke-virtual {v0, p6}, Landroidx/media3/exoplayer/video/k$d;->v(Z)Landroidx/media3/exoplayer/video/k$d;

    .line 26
    invoke-virtual {v0, p7}, Landroidx/media3/exoplayer/video/k$d;->x(Landroid/os/Handler;)Landroidx/media3/exoplayer/video/k$d;

    .line 27
    invoke-virtual {v0, p8}, Landroidx/media3/exoplayer/video/k$d;->y(Landroidx/media3/exoplayer/video/r0;)Landroidx/media3/exoplayer/video/k$d;

    .line 28
    invoke-virtual {v0, p9}, Landroidx/media3/exoplayer/video/k$d;->z(I)Landroidx/media3/exoplayer/video/k$d;

    .line 29
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/video/k;-><init>(Landroidx/media3/exoplayer/video/k$d;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/media3/exoplayer/mediacodec/u$b;Landroidx/media3/exoplayer/mediacodec/h0;JZLandroid/os/Handler;Landroidx/media3/exoplayer/video/r0;IF)V
    .locals 1
    .param p7    # Landroid/os/Handler;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p8    # Landroidx/media3/exoplayer/video/r0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 30
    new-instance v0, Landroidx/media3/exoplayer/video/k$d;

    invoke-direct {v0, p1}, Landroidx/media3/exoplayer/video/k$d;-><init>(Landroid/content/Context;)V

    .line 31
    invoke-virtual {v0, p3}, Landroidx/media3/exoplayer/video/k$d;->A(Landroidx/media3/exoplayer/mediacodec/h0;)Landroidx/media3/exoplayer/video/k$d;

    .line 32
    invoke-virtual {v0, p2}, Landroidx/media3/exoplayer/video/k$d;->u(Landroidx/media3/exoplayer/mediacodec/u$b;)Landroidx/media3/exoplayer/video/k$d;

    .line 33
    invoke-virtual {v0, p4, p5}, Landroidx/media3/exoplayer/video/k$d;->s(J)Landroidx/media3/exoplayer/video/k$d;

    .line 34
    invoke-virtual {v0, p6}, Landroidx/media3/exoplayer/video/k$d;->v(Z)Landroidx/media3/exoplayer/video/k$d;

    .line 35
    invoke-virtual {v0, p7}, Landroidx/media3/exoplayer/video/k$d;->x(Landroid/os/Handler;)Landroidx/media3/exoplayer/video/k$d;

    .line 36
    invoke-virtual {v0, p8}, Landroidx/media3/exoplayer/video/k$d;->y(Landroidx/media3/exoplayer/video/r0;)Landroidx/media3/exoplayer/video/k$d;

    .line 37
    invoke-virtual {v0, p9}, Landroidx/media3/exoplayer/video/k$d;->z(I)Landroidx/media3/exoplayer/video/k$d;

    .line 38
    invoke-virtual {v0, p10}, Landroidx/media3/exoplayer/video/k$d;->t(F)Landroidx/media3/exoplayer/video/k$d;

    .line 39
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/video/k;-><init>(Landroidx/media3/exoplayer/video/k$d;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/media3/exoplayer/mediacodec/u$b;Landroidx/media3/exoplayer/mediacodec/h0;JZLandroid/os/Handler;Landroidx/media3/exoplayer/video/r0;IFLandroidx/media3/exoplayer/video/VideoSink;)V
    .locals 1
    .param p7    # Landroid/os/Handler;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p8    # Landroidx/media3/exoplayer/video/r0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p11    # Landroidx/media3/exoplayer/video/VideoSink;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 40
    new-instance v0, Landroidx/media3/exoplayer/video/k$d;

    invoke-direct {v0, p1}, Landroidx/media3/exoplayer/video/k$d;-><init>(Landroid/content/Context;)V

    .line 41
    invoke-virtual {v0, p3}, Landroidx/media3/exoplayer/video/k$d;->A(Landroidx/media3/exoplayer/mediacodec/h0;)Landroidx/media3/exoplayer/video/k$d;

    .line 42
    invoke-virtual {v0, p2}, Landroidx/media3/exoplayer/video/k$d;->u(Landroidx/media3/exoplayer/mediacodec/u$b;)Landroidx/media3/exoplayer/video/k$d;

    .line 43
    invoke-virtual {v0, p4, p5}, Landroidx/media3/exoplayer/video/k$d;->s(J)Landroidx/media3/exoplayer/video/k$d;

    .line 44
    invoke-virtual {v0, p6}, Landroidx/media3/exoplayer/video/k$d;->v(Z)Landroidx/media3/exoplayer/video/k$d;

    .line 45
    invoke-virtual {v0, p7}, Landroidx/media3/exoplayer/video/k$d;->x(Landroid/os/Handler;)Landroidx/media3/exoplayer/video/k$d;

    .line 46
    invoke-virtual {v0, p8}, Landroidx/media3/exoplayer/video/k$d;->y(Landroidx/media3/exoplayer/video/r0;)Landroidx/media3/exoplayer/video/k$d;

    .line 47
    invoke-virtual {v0, p9}, Landroidx/media3/exoplayer/video/k$d;->z(I)Landroidx/media3/exoplayer/video/k$d;

    .line 48
    invoke-virtual {v0, p10}, Landroidx/media3/exoplayer/video/k$d;->t(F)Landroidx/media3/exoplayer/video/k$d;

    .line 49
    invoke-virtual {v0, p11}, Landroidx/media3/exoplayer/video/k$d;->B(Landroidx/media3/exoplayer/video/VideoSink;)Landroidx/media3/exoplayer/video/k$d;

    .line 50
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/video/k;-><init>(Landroidx/media3/exoplayer/video/k$d;)V

    return-void
.end method

.method protected constructor <init>(Landroidx/media3/exoplayer/video/k$d;)V
    .locals 8

    .prologue
    .line 51
    invoke-static {p1}, Landroidx/media3/exoplayer/video/k$d;->a(Landroidx/media3/exoplayer/video/k$d;)Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    .line 52
    invoke-static {p1}, Landroidx/media3/exoplayer/video/k$d;->b(Landroidx/media3/exoplayer/video/k$d;)Landroidx/media3/exoplayer/mediacodec/u$b;

    move-result-object v4

    .line 53
    invoke-static {p1}, Landroidx/media3/exoplayer/video/k$d;->g(Landroidx/media3/exoplayer/video/k$d;)Landroidx/media3/exoplayer/mediacodec/h0;

    move-result-object v5

    .line 54
    invoke-static {p1}, Landroidx/media3/exoplayer/video/k$d;->h(Landroidx/media3/exoplayer/video/k$d;)Z

    move-result v6

    .line 55
    invoke-static {p1}, Landroidx/media3/exoplayer/video/k$d;->i(Landroidx/media3/exoplayer/video/k$d;)F

    move-result v7

    const/4 v3, 0x2

    move-object v1, p0

    .line 56
    invoke-direct/range {v1 .. v7}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;-><init>(Landroid/content/Context;ILandroidx/media3/exoplayer/mediacodec/u$b;Landroidx/media3/exoplayer/mediacodec/h0;ZF)V

    .line 57
    invoke-static {p1}, Landroidx/media3/exoplayer/video/k$d;->a(Landroidx/media3/exoplayer/video/k$d;)Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    iput-object v0, v1, Landroidx/media3/exoplayer/video/k;->H3:Landroid/content/Context;

    .line 58
    invoke-static {p1}, Landroidx/media3/exoplayer/video/k$d;->j(Landroidx/media3/exoplayer/video/k$d;)I

    move-result v2

    iput v2, v1, Landroidx/media3/exoplayer/video/k;->K3:I

    .line 59
    invoke-static {p1}, Landroidx/media3/exoplayer/video/k$d;->k(Landroidx/media3/exoplayer/video/k$d;)Landroidx/media3/exoplayer/video/VideoSink;

    move-result-object v2

    iput-object v2, v1, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    .line 60
    new-instance v2, Landroidx/media3/exoplayer/video/r0$a;

    invoke-static {p1}, Landroidx/media3/exoplayer/video/k$d;->l(Landroidx/media3/exoplayer/video/k$d;)Landroid/os/Handler;

    move-result-object v3

    invoke-static {p1}, Landroidx/media3/exoplayer/video/k$d;->m(Landroidx/media3/exoplayer/video/k$d;)Landroidx/media3/exoplayer/video/r0;

    move-result-object v4

    invoke-direct {v2, v3, v4}, Landroidx/media3/exoplayer/video/r0$a;-><init>(Landroid/os/Handler;Landroidx/media3/exoplayer/video/r0;)V

    iput-object v2, v1, Landroidx/media3/exoplayer/video/k;->J3:Landroidx/media3/exoplayer/video/r0$a;

    .line 61
    iget-object v2, v1, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-nez v2, :cond_0

    move v2, v3

    goto :goto_0

    :cond_0
    move v2, v4

    :goto_0
    iput-boolean v2, v1, Landroidx/media3/exoplayer/video/k;->I3:Z

    .line 62
    new-instance v2, Landroidx/media3/exoplayer/video/v;

    .line 63
    invoke-static {p1}, Landroidx/media3/exoplayer/video/k$d;->n(Landroidx/media3/exoplayer/video/k$d;)J

    move-result-wide v5

    invoke-direct {v2, v0, p0, v5, v6}, Landroidx/media3/exoplayer/video/v;-><init>(Landroid/content/Context;Landroidx/media3/exoplayer/video/v$c;J)V

    iput-object v2, v1, Landroidx/media3/exoplayer/video/k;->M3:Landroidx/media3/exoplayer/video/v;

    .line 64
    new-instance v0, Landroidx/media3/exoplayer/video/v$b;

    invoke-direct {v0}, Landroidx/media3/exoplayer/video/v$b;-><init>()V

    iput-object v0, v1, Landroidx/media3/exoplayer/video/k;->N3:Landroidx/media3/exoplayer/video/v$b;

    .line 65
    invoke-static {}, Landroidx/media3/exoplayer/video/k;->G2()Z

    move-result v0

    iput-boolean v0, v1, Landroidx/media3/exoplayer/video/k;->L3:Z

    .line 66
    sget-object v0, Landroidx/media3/common/util/v0;->c:Landroidx/media3/common/util/v0;

    iput-object v0, v1, Landroidx/media3/exoplayer/video/k;->d4:Landroidx/media3/common/util/v0;

    .line 67
    iput v3, v1, Landroidx/media3/exoplayer/video/k;->f4:I

    .line 68
    iput v4, v1, Landroidx/media3/exoplayer/video/k;->g4:I

    .line 69
    sget-object v0, Landroidx/media3/common/b5;->h:Landroidx/media3/common/b5;

    iput-object v0, v1, Landroidx/media3/exoplayer/video/k;->r4:Landroidx/media3/common/b5;

    .line 70
    iput v4, v1, Landroidx/media3/exoplayer/video/k;->v4:I

    const/4 v0, 0x0

    .line 71
    iput-object v0, v1, Landroidx/media3/exoplayer/video/k;->s4:Landroidx/media3/common/b5;

    const/16 v2, -0x3e8

    .line 72
    iput v2, v1, Landroidx/media3/exoplayer/video/k;->t4:I

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 73
    iput-wide v2, v1, Landroidx/media3/exoplayer/video/k;->y4:J

    .line 74
    iput-wide v2, v1, Landroidx/media3/exoplayer/video/k;->z4:J

    .line 75
    invoke-static {p1}, Landroidx/media3/exoplayer/video/k$d;->c(Landroidx/media3/exoplayer/video/k$d;)Z

    move-result v4

    if-eqz v4, :cond_1

    new-instance v4, Landroidx/media3/exoplayer/video/a;

    invoke-direct {v4}, Landroidx/media3/exoplayer/video/a;-><init>()V

    goto :goto_1

    :cond_1
    move-object v4, v0

    :goto_1
    iput-object v4, v1, Landroidx/media3/exoplayer/video/k;->O3:Landroidx/media3/exoplayer/video/a;

    .line 76
    new-instance v4, Ljava/util/PriorityQueue;

    invoke-direct {v4}, Ljava/util/PriorityQueue;-><init>()V

    iput-object v4, v1, Landroidx/media3/exoplayer/video/k;->R3:Ljava/util/PriorityQueue;

    .line 77
    invoke-static {p1}, Landroidx/media3/exoplayer/video/k$d;->d(Landroidx/media3/exoplayer/video/k$d;)J

    move-result-wide v4

    cmp-long v4, v4, v2

    if-eqz v4, :cond_2

    .line 78
    invoke-static {p1}, Landroidx/media3/exoplayer/video/k$d;->d(Landroidx/media3/exoplayer/video/k$d;)J

    move-result-wide v4

    neg-long v4, v4

    iput-wide v4, v1, Landroidx/media3/exoplayer/video/k;->P3:J

    .line 79
    new-instance v4, Landroidx/media3/exoplayer/video/w;

    const/high16 v5, 0x3f800000    # 1.0f

    invoke-direct {v4, v5}, Landroidx/media3/exoplayer/video/w;-><init>(F)V

    iput-object v4, v1, Landroidx/media3/exoplayer/video/k;->Q3:Landroidx/media3/exoplayer/video/w;

    goto :goto_2

    .line 80
    :cond_2
    iput-wide v2, v1, Landroidx/media3/exoplayer/video/k;->P3:J

    .line 81
    iput-object v0, v1, Landroidx/media3/exoplayer/video/k;->Q3:Landroidx/media3/exoplayer/video/w;

    .line 82
    :goto_2
    invoke-static {p1}, Landroidx/media3/exoplayer/video/k$d;->e(Landroidx/media3/exoplayer/video/k$d;)Z

    move-result v4

    iput-boolean v4, v1, Landroidx/media3/exoplayer/video/k;->S3:Z

    .line 83
    invoke-static {p1}, Landroidx/media3/exoplayer/video/k$d;->f(Landroidx/media3/exoplayer/video/k$d;)Z

    move-result p1

    iput-boolean p1, v1, Landroidx/media3/exoplayer/video/k;->T3:Z

    .line 84
    iput-wide v2, v1, Landroidx/media3/exoplayer/video/k;->C4:J

    .line 85
    iput-object v0, v1, Landroidx/media3/exoplayer/video/k;->l4:Landroidx/media3/exoplayer/n5;

    return-void
.end method

.method private C2()V
    .locals 3
    .annotation runtime Lxc/m;
        value = {
            "videoSink"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    .line 3
    new-instance v1, Landroidx/media3/exoplayer/video/k$a;

    .line 5
    invoke-direct {v1, p0}, Landroidx/media3/exoplayer/video/k$a;-><init>(Landroidx/media3/exoplayer/video/k;)V

    .line 8
    invoke-static {}, Lcom/google/common/util/concurrent/a2;->c()Ljava/util/concurrent/Executor;

    .line 11
    move-result-object v2

    .line 12
    invoke-interface {v0, v1, v2}, Landroidx/media3/exoplayer/video/VideoSink;->v(Landroidx/media3/exoplayer/video/VideoSink$c;Ljava/util/concurrent/Executor;)V

    .line 15
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->x4:Landroidx/media3/exoplayer/video/u;

    .line 17
    if-eqz v0, :cond_0

    .line 19
    iget-object v1, p0, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    .line 21
    invoke-interface {v1, v0}, Landroidx/media3/exoplayer/video/VideoSink;->h(Landroidx/media3/exoplayer/video/u;)V

    .line 24
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->b4:Landroid/view/Surface;

    .line 26
    if-eqz v0, :cond_1

    .line 28
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->d4:Landroidx/media3/common/util/v0;

    .line 30
    sget-object v1, Landroidx/media3/common/util/v0;->c:Landroidx/media3/common/util/v0;

    .line 32
    invoke-virtual {v0, v1}, Landroidx/media3/common/util/v0;->equals(Ljava/lang/Object;)Z

    .line 35
    move-result v0

    .line 36
    if-nez v0, :cond_1

    .line 38
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    .line 40
    iget-object v1, p0, Landroidx/media3/exoplayer/video/k;->b4:Landroid/view/Surface;

    .line 42
    iget-object v2, p0, Landroidx/media3/exoplayer/video/k;->d4:Landroidx/media3/common/util/v0;

    .line 44
    invoke-interface {v0, v1, v2}, Landroidx/media3/exoplayer/video/VideoSink;->o(Landroid/view/Surface;Landroidx/media3/common/util/v0;)V

    .line 47
    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    .line 49
    iget v1, p0, Landroidx/media3/exoplayer/video/k;->g4:I

    .line 51
    invoke-interface {v0, v1}, Landroidx/media3/exoplayer/video/VideoSink;->t(I)V

    .line 54
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    .line 56
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->i1()F

    .line 59
    move-result v1

    .line 60
    invoke-interface {v0, v1}, Landroidx/media3/exoplayer/video/VideoSink;->r(F)V

    .line 63
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->a4:Ljava/util/List;

    .line 65
    if-eqz v0, :cond_2

    .line 67
    iget-object v1, p0, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    .line 69
    invoke-interface {v1, v0}, Landroidx/media3/exoplayer/video/VideoSink;->q(Ljava/util/List;)V

    .line 72
    :cond_2
    return-void
.end method

.method public static C3(Landroid/content/Context;Landroidx/media3/exoplayer/mediacodec/h0;Landroidx/media3/common/m0;)I
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/mediacodec/MediaCodecUtil$DecoderQueryException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/media3/exoplayer/video/k;->D3(Landroid/content/Context;Landroidx/media3/exoplayer/mediacodec/h0;Landroidx/media3/common/m0;)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static D3(Landroid/content/Context;Landroidx/media3/exoplayer/mediacodec/h0;Landroidx/media3/common/m0;)I
    .locals 13
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/mediacodec/MediaCodecUtil$DecoderQueryException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p2, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 3
    invoke-static {v0}, Landroidx/media3/common/h1;->w(Ljava/lang/String;)Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_0

    .line 10
    invoke-static {v1, v1, v1, v1}, Landroidx/media3/exoplayer/i5;->l(IIII)I

    .line 13
    move-result p0

    .line 14
    return p0

    .line 15
    :cond_0
    iget-object v0, p2, Landroidx/media3/common/m0;->t:Landroidx/media3/common/DrmInitData;

    .line 17
    const/4 v2, 0x1

    .line 18
    if-eqz v0, :cond_1

    .line 20
    move v0, v2

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    move v0, v1

    .line 23
    :goto_0
    invoke-static {p0, p1, p2, v0, v1}, Landroidx/media3/exoplayer/video/k;->O2(Landroid/content/Context;Landroidx/media3/exoplayer/mediacodec/h0;Landroidx/media3/common/m0;ZZ)Ljava/util/List;

    .line 26
    move-result-object v3

    .line 27
    if-eqz v0, :cond_2

    .line 29
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 32
    move-result v4

    .line 33
    if-eqz v4, :cond_2

    .line 35
    invoke-static {p0, p1, p2, v1, v1}, Landroidx/media3/exoplayer/video/k;->O2(Landroid/content/Context;Landroidx/media3/exoplayer/mediacodec/h0;Landroidx/media3/common/m0;ZZ)Ljava/util/List;

    .line 38
    move-result-object v3

    .line 39
    :cond_2
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 42
    move-result v4

    .line 43
    if-eqz v4, :cond_3

    .line 45
    invoke-static {v2, v1, v1, v1}, Landroidx/media3/exoplayer/i5;->l(IIII)I

    .line 48
    move-result p0

    .line 49
    return p0

    .line 50
    :cond_3
    invoke-static {p2}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->l2(Landroidx/media3/common/m0;)Z

    .line 53
    move-result v4

    .line 54
    if-nez v4, :cond_4

    .line 56
    const/4 p0, 0x2

    .line 57
    invoke-static {p0, v1, v1, v1}, Landroidx/media3/exoplayer/i5;->l(IIII)I

    .line 60
    move-result p0

    .line 61
    return p0

    .line 62
    :cond_4
    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 65
    move-result-object v4

    .line 66
    check-cast v4, Landroidx/media3/exoplayer/mediacodec/w;

    .line 68
    invoke-virtual {v4, p0, p2}, Landroidx/media3/exoplayer/mediacodec/w;->s(Landroid/content/Context;Landroidx/media3/common/m0;)Z

    .line 71
    move-result v5

    .line 72
    if-nez v5, :cond_6

    .line 74
    move v6, v2

    .line 75
    :goto_1
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 78
    move-result v7

    .line 79
    if-ge v6, v7, :cond_6

    .line 81
    invoke-interface {v3, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 84
    move-result-object v7

    .line 85
    check-cast v7, Landroidx/media3/exoplayer/mediacodec/w;

    .line 87
    invoke-virtual {v7, p0, p2}, Landroidx/media3/exoplayer/mediacodec/w;->s(Landroid/content/Context;Landroidx/media3/common/m0;)Z

    .line 90
    move-result v8

    .line 91
    if-eqz v8, :cond_5

    .line 93
    move v3, v1

    .line 94
    move v5, v2

    .line 95
    move-object v4, v7

    .line 96
    goto :goto_2

    .line 97
    :cond_5
    add-int/lit8 v6, v6, 0x1

    .line 99
    goto :goto_1

    .line 100
    :cond_6
    move v3, v2

    .line 101
    :goto_2
    if-eqz v5, :cond_7

    .line 103
    const/4 v6, 0x4

    .line 104
    :goto_3
    move v7, v6

    .line 105
    goto :goto_4

    .line 106
    :cond_7
    const/4 v6, 0x3

    .line 107
    goto :goto_3

    .line 108
    :goto_4
    invoke-virtual {v4, p2}, Landroidx/media3/exoplayer/mediacodec/w;->v(Landroidx/media3/common/m0;)Z

    .line 111
    move-result v6

    .line 112
    if-eqz v6, :cond_8

    .line 114
    const/16 v6, 0x10

    .line 116
    :goto_5
    move v8, v6

    .line 117
    goto :goto_6

    .line 118
    :cond_8
    const/16 v6, 0x8

    .line 120
    goto :goto_5

    .line 121
    :goto_6
    iget-boolean v4, v4, Landroidx/media3/exoplayer/mediacodec/w;->h:Z

    .line 123
    if-eqz v4, :cond_9

    .line 125
    const/16 v4, 0x40

    .line 127
    move v10, v4

    .line 128
    goto :goto_7

    .line 129
    :cond_9
    move v10, v1

    .line 130
    :goto_7
    if-eqz v3, :cond_a

    .line 132
    const/16 v3, 0x80

    .line 134
    goto :goto_8

    .line 135
    :cond_a
    move v3, v1

    .line 136
    :goto_8
    const-string v4, "video/dolby-vision"

    .line 138
    iget-object v6, p2, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 140
    invoke-virtual {v4, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 143
    move-result v4

    .line 144
    if-eqz v4, :cond_b

    .line 146
    invoke-static {p0}, Landroidx/media3/exoplayer/video/k$c;->a(Landroid/content/Context;)Z

    .line 149
    move-result v4

    .line 150
    if-nez v4, :cond_b

    .line 152
    const/16 v3, 0x100

    .line 154
    :cond_b
    move v11, v3

    .line 155
    if-eqz v5, :cond_c

    .line 157
    invoke-static {p0, p1, p2, v0, v2}, Landroidx/media3/exoplayer/video/k;->O2(Landroid/content/Context;Landroidx/media3/exoplayer/mediacodec/h0;Landroidx/media3/common/m0;ZZ)Ljava/util/List;

    .line 160
    move-result-object p1

    .line 161
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 164
    move-result v0

    .line 165
    if-nez v0, :cond_c

    .line 167
    invoke-static {p0, p1, p2}, Landroidx/media3/exoplayer/mediacodec/MediaCodecUtil;->r(Landroid/content/Context;Ljava/util/List;Landroidx/media3/common/m0;)Ljava/util/List;

    .line 170
    move-result-object p1

    .line 171
    check-cast p1, Ljava/util/ArrayList;

    .line 173
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 176
    move-result-object p1

    .line 177
    check-cast p1, Landroidx/media3/exoplayer/mediacodec/w;

    .line 179
    invoke-virtual {p1, p0, p2}, Landroidx/media3/exoplayer/mediacodec/w;->s(Landroid/content/Context;Landroidx/media3/common/m0;)Z

    .line 182
    move-result p0

    .line 183
    if-eqz p0, :cond_c

    .line 185
    invoke-virtual {p1, p2}, Landroidx/media3/exoplayer/mediacodec/w;->v(Landroidx/media3/common/m0;)Z

    .line 188
    move-result p0

    .line 189
    if-eqz p0, :cond_c

    .line 191
    const/16 v1, 0x20

    .line 193
    :cond_c
    move v9, v1

    .line 194
    const/4 v12, 0x0

    .line 195
    invoke-static/range {v7 .. v12}, Landroidx/media3/exoplayer/i5;->t(IIIIII)I

    .line 198
    move-result p0

    .line 199
    return p0
.end method

.method private static E2(IJJZZLandroidx/media3/exoplayer/video/v$b;J)V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x5

    .line 2
    if-ne p0, v0, :cond_0

    .line 4
    return-void

    .line 5
    :cond_0
    const-string v0, "video, release output, pts="

    .line 7
    const-string v1, ", pos="

    .line 9
    invoke-static {v0, p1, p2, v1}, Landroidx/compose/runtime/snapshots/p0;->a(Ljava/lang/String;JLjava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1, p3, p4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 16
    const-string p2, ", early="

    .line 18
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    invoke-virtual {p7}, Landroidx/media3/exoplayer/video/v$b;->f()J

    .line 24
    move-result-wide p2

    .line 25
    invoke-virtual {p1, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 28
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    move-result-object p1

    .line 32
    if-eqz p5, :cond_1

    .line 34
    const-string p2, ", decode-only"

    .line 36
    invoke-static {p1, p2}, Landroidx/camera/core/k;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 39
    move-result-object p1

    .line 40
    :cond_1
    if-eqz p6, :cond_2

    .line 42
    const-string p2, ", last-buffer"

    .line 44
    invoke-static {p1, p2}, Landroidx/camera/core/k;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 47
    move-result-object p1

    .line 48
    :cond_2
    if-eqz p0, :cond_7

    .line 50
    const/4 p2, 0x1

    .line 51
    if-eq p0, p2, :cond_6

    .line 53
    const/4 p2, 0x2

    .line 54
    if-eq p0, p2, :cond_5

    .line 56
    const/4 p2, 0x3

    .line 57
    if-eq p0, p2, :cond_4

    .line 59
    const/4 p2, 0x4

    .line 60
    if-eq p0, p2, :cond_3

    .line 62
    goto :goto_0

    .line 63
    :cond_3
    const-string p0, ", ignore"

    .line 65
    invoke-static {p1, p0}, Landroidx/camera/core/k;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 68
    move-result-object p1

    .line 69
    goto :goto_0

    .line 70
    :cond_4
    const-string p0, ", skip"

    .line 72
    invoke-static {p1, p0}, Landroidx/camera/core/k;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 75
    move-result-object p1

    .line 76
    goto :goto_0

    .line 77
    :cond_5
    const-string p0, ", drop"

    .line 79
    invoke-static {p1, p0}, Landroidx/camera/core/k;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 82
    move-result-object p1

    .line 83
    goto :goto_0

    .line 84
    :cond_6
    invoke-virtual {p7}, Landroidx/media3/exoplayer/video/v$b;->g()J

    .line 87
    move-result-wide p2

    .line 88
    const-string p0, ", release="

    .line 90
    invoke-static {p1, p0}, Landroidx/camera/core/processing/util/e;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    move-result-object p0

    .line 94
    const-wide/16 p4, 0x3e8

    .line 96
    div-long p6, p2, p4

    .line 98
    invoke-virtual {p0, p6, p7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 101
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 104
    move-result-object p1

    .line 105
    const-wide/16 p6, 0x0

    .line 107
    cmp-long p0, p8, p6

    .line 109
    if-eqz p0, :cond_8

    .line 111
    const-string p0, " (+"

    .line 113
    invoke-static {p1, p0}, Landroidx/camera/core/processing/util/e;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    move-result-object p0

    .line 117
    sub-long/2addr p2, p8

    .line 118
    div-long/2addr p2, p4

    .line 119
    const-string p1, ")"

    .line 121
    invoke-static {p0, p2, p3, p1}, Landroid/support/v4/media/session/b;->a(Ljava/lang/StringBuilder;JLjava/lang/String;)Ljava/lang/String;

    .line 124
    move-result-object p1

    .line 125
    goto :goto_0

    .line 126
    :cond_7
    const-string p0, ", release immediately"

    .line 128
    invoke-static {p1, p0}, Landroidx/camera/core/k;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 131
    move-result-object p1

    .line 132
    :cond_8
    :goto_0
    const-string p0, "MCRdebug"

    .line 134
    invoke-static {p0, p1}, Landroidx/media3/common/util/c0;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 137
    return-void
.end method

.method private E3()V
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->S0()Landroidx/media3/exoplayer/mediacodec/u;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 10
    const/16 v2, 0x23

    .line 12
    if-lt v1, v2, :cond_1

    .line 14
    new-instance v1, Landroid/os/Bundle;

    .line 16
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 19
    iget v2, p0, Landroidx/media3/exoplayer/video/k;->t4:I

    .line 21
    neg-int v2, v2

    .line 22
    const/4 v3, 0x0

    .line 23
    invoke-static {v3, v2}, Ljava/lang/Math;->max(II)I

    .line 26
    move-result v2

    .line 27
    const-string v3, "importance"

    .line 29
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 32
    invoke-interface {v0, v1}, Landroidx/media3/exoplayer/mediacodec/u;->setParameters(Landroid/os/Bundle;)V

    .line 35
    :cond_1
    :goto_0
    return-void
.end method

.method private static G2()Z
    .locals 2

    .prologue
    .line 1
    const-string v0, "NVIDIA"

    .line 3
    sget-object v1, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method private G3(J)V
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    iget-object v2, p0, Landroidx/media3/exoplayer/video/k;->R3:Ljava/util/PriorityQueue;

    .line 5
    invoke-virtual {v2}, Ljava/util/PriorityQueue;->peek()Ljava/lang/Object;

    .line 8
    move-result-object v2

    .line 9
    check-cast v2, Ljava/lang/Long;

    .line 11
    if-eqz v2, :cond_0

    .line 13
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 16
    move-result-wide v2

    .line 17
    cmp-long v2, v2, p1

    .line 19
    if-gez v2, :cond_0

    .line 21
    add-int/lit8 v1, v1, 0x1

    .line 23
    iget-object v2, p0, Landroidx/media3/exoplayer/video/k;->R3:Ljava/util/PriorityQueue;

    .line 25
    invoke-virtual {v2}, Ljava/util/PriorityQueue;->poll()Ljava/lang/Object;

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-virtual {p0, v1, v0}, Landroidx/media3/exoplayer/video/k;->F3(II)V

    .line 32
    return-void
.end method

.method private H3(Landroidx/media3/exoplayer/source/s0$b;)V
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->e0()Landroidx/media3/common/o4;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/media3/common/o4;->z()Z

    .line 8
    move-result v1

    .line 9
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 14
    if-eqz v1, :cond_0

    .line 16
    iput-wide v2, p0, Landroidx/media3/exoplayer/video/k;->z4:J

    .line 18
    return-void

    .line 19
    :cond_0
    iget-object p1, p1, Landroidx/media3/exoplayer/source/s0$b;->a:Ljava/lang/Object;

    .line 21
    invoke-virtual {v0, p1}, Landroidx/media3/common/o4;->i(Ljava/lang/Object;)I

    .line 24
    move-result p1

    .line 25
    const/4 v1, -0x1

    .line 26
    if-ne p1, v1, :cond_1

    .line 28
    iput-wide v2, p0, Landroidx/media3/exoplayer/video/k;->z4:J

    .line 30
    return-void

    .line 31
    :cond_1
    new-instance v1, Landroidx/media3/common/o4$b;

    .line 33
    invoke-direct {v1}, Landroidx/media3/common/o4$b;-><init>()V

    .line 36
    const/4 v2, 0x0

    .line 37
    invoke-virtual {v0, p1, v1, v2}, Landroidx/media3/common/o4;->n(ILandroidx/media3/common/o4$b;Z)Landroidx/media3/common/o4$b;

    .line 40
    move-result-object p1

    .line 41
    iget-wide v0, p1, Landroidx/media3/common/o4$b;->d:J

    .line 43
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/k;->z4:J

    .line 45
    return-void
.end method

.method private static I2()Z
    .locals 16

    .prologue
    .line 1
    const/16 v0, 0x1a

    .line 3
    const/16 v1, 0x8

    .line 5
    const/16 v2, 0x1b

    .line 7
    const/4 v3, 0x7

    .line 8
    const/4 v4, 0x6

    .line 9
    const/4 v5, 0x5

    .line 10
    const/4 v6, 0x4

    .line 11
    const/4 v7, 0x3

    .line 12
    const/4 v8, 0x2

    .line 13
    const/4 v9, -0x1

    .line 14
    const/4 v10, 0x0

    .line 15
    sget v11, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 17
    const/16 v12, 0x1c

    .line 19
    const/4 v13, 0x1

    .line 20
    if-gt v11, v12, :cond_8

    .line 22
    sget-object v14, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    .line 24
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    invoke-virtual {v14}, Ljava/lang/String;->hashCode()I

    .line 30
    move-result v15

    .line 31
    sparse-switch v15, :sswitch_data_0

    .line 34
    :goto_0
    move v14, v9

    .line 35
    goto/16 :goto_1

    .line 37
    :sswitch_0
    const-string v15, "machuca"

    .line 39
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    move-result v14

    .line 43
    if-nez v14, :cond_0

    .line 45
    goto :goto_0

    .line 46
    :cond_0
    move v14, v3

    .line 47
    goto :goto_1

    .line 48
    :sswitch_1
    const-string v15, "once"

    .line 50
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 53
    move-result v14

    .line 54
    if-nez v14, :cond_1

    .line 56
    goto :goto_0

    .line 57
    :cond_1
    move v14, v4

    .line 58
    goto :goto_1

    .line 59
    :sswitch_2
    const-string v15, "magnolia"

    .line 61
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 64
    move-result v14

    .line 65
    if-nez v14, :cond_2

    .line 67
    goto :goto_0

    .line 68
    :cond_2
    move v14, v5

    .line 69
    goto :goto_1

    .line 70
    :sswitch_3
    const-string v15, "aquaman"

    .line 72
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 75
    move-result v14

    .line 76
    if-nez v14, :cond_3

    .line 78
    goto :goto_0

    .line 79
    :cond_3
    move v14, v6

    .line 80
    goto :goto_1

    .line 81
    :sswitch_4
    const-string v15, "oneday"

    .line 83
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 86
    move-result v14

    .line 87
    if-nez v14, :cond_4

    .line 89
    goto :goto_0

    .line 90
    :cond_4
    move v14, v7

    .line 91
    goto :goto_1

    .line 92
    :sswitch_5
    const-string v15, "dangalUHD"

    .line 94
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 97
    move-result v14

    .line 98
    if-nez v14, :cond_5

    .line 100
    goto :goto_0

    .line 101
    :cond_5
    move v14, v8

    .line 102
    goto :goto_1

    .line 103
    :sswitch_6
    const-string v15, "dangalFHD"

    .line 105
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 108
    move-result v14

    .line 109
    if-nez v14, :cond_6

    .line 111
    goto :goto_0

    .line 112
    :cond_6
    move v14, v13

    .line 113
    goto :goto_1

    .line 114
    :sswitch_7
    const-string v15, "dangal"

    .line 116
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 119
    move-result v14

    .line 120
    if-nez v14, :cond_7

    .line 122
    goto :goto_0

    .line 123
    :cond_7
    move v14, v10

    .line 124
    :goto_1
    packed-switch v14, :pswitch_data_0

    .line 127
    goto :goto_2

    .line 128
    :pswitch_0
    return v13

    .line 129
    :cond_8
    :goto_2
    if-gt v11, v2, :cond_9

    .line 131
    const-string v14, "HWEML"

    .line 133
    sget-object v15, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    .line 135
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 138
    move-result v14

    .line 139
    if-eqz v14, :cond_9

    .line 141
    return v13

    .line 142
    :cond_9
    sget-object v14, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 144
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 147
    invoke-virtual {v14}, Ljava/lang/String;->hashCode()I

    .line 150
    move-result v15

    .line 151
    sparse-switch v15, :sswitch_data_1

    .line 154
    :goto_3
    move v15, v9

    .line 155
    goto/16 :goto_4

    .line 157
    :sswitch_8
    const-string v15, "AFTEUFF014"

    .line 159
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 162
    move-result v15

    .line 163
    if-nez v15, :cond_a

    .line 165
    goto :goto_3

    .line 166
    :cond_a
    move v15, v1

    .line 167
    goto/16 :goto_4

    .line 169
    :sswitch_9
    const-string v15, "AFTSO001"

    .line 171
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 174
    move-result v15

    .line 175
    if-nez v15, :cond_b

    .line 177
    goto :goto_3

    .line 178
    :cond_b
    move v15, v3

    .line 179
    goto :goto_4

    .line 180
    :sswitch_a
    const-string v15, "AFTEU014"

    .line 182
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 185
    move-result v15

    .line 186
    if-nez v15, :cond_c

    .line 188
    goto :goto_3

    .line 189
    :cond_c
    move v15, v4

    .line 190
    goto :goto_4

    .line 191
    :sswitch_b
    const-string v15, "AFTEU011"

    .line 193
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 196
    move-result v15

    .line 197
    if-nez v15, :cond_d

    .line 199
    goto :goto_3

    .line 200
    :cond_d
    move v15, v5

    .line 201
    goto :goto_4

    .line 202
    :sswitch_c
    const-string v15, "AFTR"

    .line 204
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 207
    move-result v15

    .line 208
    if-nez v15, :cond_e

    .line 210
    goto :goto_3

    .line 211
    :cond_e
    move v15, v6

    .line 212
    goto :goto_4

    .line 213
    :sswitch_d
    const-string v15, "AFTN"

    .line 215
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 218
    move-result v15

    .line 219
    if-nez v15, :cond_f

    .line 221
    goto :goto_3

    .line 222
    :cond_f
    move v15, v7

    .line 223
    goto :goto_4

    .line 224
    :sswitch_e
    const-string v15, "AFTA"

    .line 226
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 229
    move-result v15

    .line 230
    if-nez v15, :cond_10

    .line 232
    goto :goto_3

    .line 233
    :cond_10
    move v15, v8

    .line 234
    goto :goto_4

    .line 235
    :sswitch_f
    const-string v15, "AFTKMST12"

    .line 237
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 240
    move-result v15

    .line 241
    if-nez v15, :cond_11

    .line 243
    goto :goto_3

    .line 244
    :cond_11
    move v15, v13

    .line 245
    goto :goto_4

    .line 246
    :sswitch_10
    const-string v15, "AFTJMST12"

    .line 248
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 251
    move-result v15

    .line 252
    if-nez v15, :cond_12

    .line 254
    goto :goto_3

    .line 255
    :cond_12
    move v15, v10

    .line 256
    :goto_4
    packed-switch v15, :pswitch_data_1

    .line 259
    if-gt v11, v0, :cond_a0

    .line 261
    sget-object v11, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    .line 263
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 266
    invoke-virtual {v11}, Ljava/lang/String;->hashCode()I

    .line 269
    move-result v15

    .line 270
    sparse-switch v15, :sswitch_data_2

    .line 273
    :goto_5
    move v0, v9

    .line 274
    goto/16 :goto_6

    .line 276
    :sswitch_11
    const-string v0, "HWWAS-H"

    .line 278
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 281
    move-result v0

    .line 282
    if-nez v0, :cond_13

    .line 284
    goto :goto_5

    .line 285
    :cond_13
    const/16 v0, 0x8b

    .line 287
    goto/16 :goto_6

    .line 289
    :sswitch_12
    const-string v0, "HWVNS-H"

    .line 291
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 294
    move-result v0

    .line 295
    if-nez v0, :cond_14

    .line 297
    goto :goto_5

    .line 298
    :cond_14
    const/16 v0, 0x8a

    .line 300
    goto/16 :goto_6

    .line 302
    :sswitch_13
    const-string v0, "ELUGA_Prim"

    .line 304
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 307
    move-result v0

    .line 308
    if-nez v0, :cond_15

    .line 310
    goto :goto_5

    .line 311
    :cond_15
    const/16 v0, 0x89

    .line 313
    goto/16 :goto_6

    .line 315
    :sswitch_14
    const-string v0, "ELUGA_Note"

    .line 317
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 320
    move-result v0

    .line 321
    if-nez v0, :cond_16

    .line 323
    goto :goto_5

    .line 324
    :cond_16
    const/16 v0, 0x88

    .line 326
    goto/16 :goto_6

    .line 328
    :sswitch_15
    const-string v0, "ASUS_X00AD_2"

    .line 330
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 333
    move-result v0

    .line 334
    if-nez v0, :cond_17

    .line 336
    goto :goto_5

    .line 337
    :cond_17
    const/16 v0, 0x87

    .line 339
    goto/16 :goto_6

    .line 341
    :sswitch_16
    const-string v0, "HWCAM-H"

    .line 343
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 346
    move-result v0

    .line 347
    if-nez v0, :cond_18

    .line 349
    goto :goto_5

    .line 350
    :cond_18
    const/16 v0, 0x86

    .line 352
    goto/16 :goto_6

    .line 354
    :sswitch_17
    const-string v0, "HWBLN-H"

    .line 356
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 359
    move-result v0

    .line 360
    if-nez v0, :cond_19

    .line 362
    goto :goto_5

    .line 363
    :cond_19
    const/16 v0, 0x85

    .line 365
    goto/16 :goto_6

    .line 367
    :sswitch_18
    const-string v0, "DM-01K"

    .line 369
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 372
    move-result v0

    .line 373
    if-nez v0, :cond_1a

    .line 375
    goto :goto_5

    .line 376
    :cond_1a
    const/16 v0, 0x84

    .line 378
    goto/16 :goto_6

    .line 380
    :sswitch_19
    const-string v0, "BRAVIA_ATV3_4K"

    .line 382
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 385
    move-result v0

    .line 386
    if-nez v0, :cond_1b

    .line 388
    goto :goto_5

    .line 389
    :cond_1b
    const/16 v0, 0x83

    .line 391
    goto/16 :goto_6

    .line 393
    :sswitch_1a
    const-string v0, "Infinix-X572"

    .line 395
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 398
    move-result v0

    .line 399
    if-nez v0, :cond_1c

    .line 401
    goto/16 :goto_5

    .line 403
    :cond_1c
    const/16 v0, 0x82

    .line 405
    goto/16 :goto_6

    .line 407
    :sswitch_1b
    const-string v0, "PB2-670M"

    .line 409
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 412
    move-result v0

    .line 413
    if-nez v0, :cond_1d

    .line 415
    goto/16 :goto_5

    .line 417
    :cond_1d
    const/16 v0, 0x81

    .line 419
    goto/16 :goto_6

    .line 421
    :sswitch_1c
    const-string v0, "santoni"

    .line 423
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 426
    move-result v0

    .line 427
    if-nez v0, :cond_1e

    .line 429
    goto/16 :goto_5

    .line 431
    :cond_1e
    const/16 v0, 0x80

    .line 433
    goto/16 :goto_6

    .line 435
    :sswitch_1d
    const-string v0, "iball8735_9806"

    .line 437
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 440
    move-result v0

    .line 441
    if-nez v0, :cond_1f

    .line 443
    goto/16 :goto_5

    .line 445
    :cond_1f
    const/16 v0, 0x7f

    .line 447
    goto/16 :goto_6

    .line 449
    :sswitch_1e
    const-string v0, "CPH1715"

    .line 451
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 454
    move-result v0

    .line 455
    if-nez v0, :cond_20

    .line 457
    goto/16 :goto_5

    .line 459
    :cond_20
    const/16 v0, 0x7e

    .line 461
    goto/16 :goto_6

    .line 463
    :sswitch_1f
    const-string v0, "CPH1609"

    .line 465
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 468
    move-result v0

    .line 469
    if-nez v0, :cond_21

    .line 471
    goto/16 :goto_5

    .line 473
    :cond_21
    const/16 v0, 0x7d

    .line 475
    goto/16 :goto_6

    .line 477
    :sswitch_20
    const-string v0, "woods_f"

    .line 479
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 482
    move-result v0

    .line 483
    if-nez v0, :cond_22

    .line 485
    goto/16 :goto_5

    .line 487
    :cond_22
    const/16 v0, 0x7c

    .line 489
    goto/16 :goto_6

    .line 491
    :sswitch_21
    const-string v0, "htc_e56ml_dtul"

    .line 493
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 496
    move-result v0

    .line 497
    if-nez v0, :cond_23

    .line 499
    goto/16 :goto_5

    .line 501
    :cond_23
    const/16 v0, 0x7b

    .line 503
    goto/16 :goto_6

    .line 505
    :sswitch_22
    const-string v0, "EverStar_S"

    .line 507
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 510
    move-result v0

    .line 511
    if-nez v0, :cond_24

    .line 513
    goto/16 :goto_5

    .line 515
    :cond_24
    const/16 v0, 0x7a

    .line 517
    goto/16 :goto_6

    .line 519
    :sswitch_23
    const-string v0, "hwALE-H"

    .line 521
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 524
    move-result v0

    .line 525
    if-nez v0, :cond_25

    .line 527
    goto/16 :goto_5

    .line 529
    :cond_25
    const/16 v0, 0x79

    .line 531
    goto/16 :goto_6

    .line 533
    :sswitch_24
    const-string v0, "itel_S41"

    .line 535
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 538
    move-result v0

    .line 539
    if-nez v0, :cond_26

    .line 541
    goto/16 :goto_5

    .line 543
    :cond_26
    const/16 v0, 0x78

    .line 545
    goto/16 :goto_6

    .line 547
    :sswitch_25
    const-string v0, "LS-5017"

    .line 549
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 552
    move-result v0

    .line 553
    if-nez v0, :cond_27

    .line 555
    goto/16 :goto_5

    .line 557
    :cond_27
    const/16 v0, 0x77

    .line 559
    goto/16 :goto_6

    .line 561
    :sswitch_26
    const-string v0, "panell_d"

    .line 563
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 566
    move-result v0

    .line 567
    if-nez v0, :cond_28

    .line 569
    goto/16 :goto_5

    .line 571
    :cond_28
    const/16 v0, 0x76

    .line 573
    goto/16 :goto_6

    .line 575
    :sswitch_27
    const-string v0, "j2xlteins"

    .line 577
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 580
    move-result v0

    .line 581
    if-nez v0, :cond_29

    .line 583
    goto/16 :goto_5

    .line 585
    :cond_29
    const/16 v0, 0x75

    .line 587
    goto/16 :goto_6

    .line 589
    :sswitch_28
    const-string v0, "A7000plus"

    .line 591
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 594
    move-result v0

    .line 595
    if-nez v0, :cond_2a

    .line 597
    goto/16 :goto_5

    .line 599
    :cond_2a
    const/16 v0, 0x74

    .line 601
    goto/16 :goto_6

    .line 603
    :sswitch_29
    const-string v0, "manning"

    .line 605
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 608
    move-result v0

    .line 609
    if-nez v0, :cond_2b

    .line 611
    goto/16 :goto_5

    .line 613
    :cond_2b
    const/16 v0, 0x73

    .line 615
    goto/16 :goto_6

    .line 617
    :sswitch_2a
    const-string v0, "GIONEE_WBL7519"

    .line 619
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 622
    move-result v0

    .line 623
    if-nez v0, :cond_2c

    .line 625
    goto/16 :goto_5

    .line 627
    :cond_2c
    const/16 v0, 0x72

    .line 629
    goto/16 :goto_6

    .line 631
    :sswitch_2b
    const-string v0, "GIONEE_WBL7365"

    .line 633
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 636
    move-result v0

    .line 637
    if-nez v0, :cond_2d

    .line 639
    goto/16 :goto_5

    .line 641
    :cond_2d
    const/16 v0, 0x71

    .line 643
    goto/16 :goto_6

    .line 645
    :sswitch_2c
    const-string v0, "GIONEE_WBL5708"

    .line 647
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 650
    move-result v0

    .line 651
    if-nez v0, :cond_2e

    .line 653
    goto/16 :goto_5

    .line 655
    :cond_2e
    const/16 v0, 0x70

    .line 657
    goto/16 :goto_6

    .line 659
    :sswitch_2d
    const-string v0, "QM16XE_U"

    .line 661
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 664
    move-result v0

    .line 665
    if-nez v0, :cond_2f

    .line 667
    goto/16 :goto_5

    .line 669
    :cond_2f
    const/16 v0, 0x6f

    .line 671
    goto/16 :goto_6

    .line 673
    :sswitch_2e
    const-string v0, "Pixi5-10_4G"

    .line 675
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 678
    move-result v0

    .line 679
    if-nez v0, :cond_30

    .line 681
    goto/16 :goto_5

    .line 683
    :cond_30
    const/16 v0, 0x6e

    .line 685
    goto/16 :goto_6

    .line 687
    :sswitch_2f
    const-string v0, "TB3-850M"

    .line 689
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 692
    move-result v0

    .line 693
    if-nez v0, :cond_31

    .line 695
    goto/16 :goto_5

    .line 697
    :cond_31
    const/16 v0, 0x6d

    .line 699
    goto/16 :goto_6

    .line 701
    :sswitch_30
    const-string v0, "TB3-850F"

    .line 703
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 706
    move-result v0

    .line 707
    if-nez v0, :cond_32

    .line 709
    goto/16 :goto_5

    .line 711
    :cond_32
    const/16 v0, 0x6c

    .line 713
    goto/16 :goto_6

    .line 715
    :sswitch_31
    const-string v0, "TB3-730X"

    .line 717
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 720
    move-result v0

    .line 721
    if-nez v0, :cond_33

    .line 723
    goto/16 :goto_5

    .line 725
    :cond_33
    const/16 v0, 0x6b

    .line 727
    goto/16 :goto_6

    .line 729
    :sswitch_32
    const-string v0, "TB3-730F"

    .line 731
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 734
    move-result v0

    .line 735
    if-nez v0, :cond_34

    .line 737
    goto/16 :goto_5

    .line 739
    :cond_34
    const/16 v0, 0x6a

    .line 741
    goto/16 :goto_6

    .line 743
    :sswitch_33
    const-string v0, "A7020a48"

    .line 745
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 748
    move-result v0

    .line 749
    if-nez v0, :cond_35

    .line 751
    goto/16 :goto_5

    .line 753
    :cond_35
    const/16 v0, 0x69

    .line 755
    goto/16 :goto_6

    .line 757
    :sswitch_34
    const-string v0, "A7010a48"

    .line 759
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 762
    move-result v0

    .line 763
    if-nez v0, :cond_36

    .line 765
    goto/16 :goto_5

    .line 767
    :cond_36
    const/16 v0, 0x68

    .line 769
    goto/16 :goto_6

    .line 771
    :sswitch_35
    const-string v0, "griffin"

    .line 773
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 776
    move-result v0

    .line 777
    if-nez v0, :cond_37

    .line 779
    goto/16 :goto_5

    .line 781
    :cond_37
    const/16 v0, 0x67

    .line 783
    goto/16 :goto_6

    .line 785
    :sswitch_36
    const-string v0, "marino_f"

    .line 787
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 790
    move-result v0

    .line 791
    if-nez v0, :cond_38

    .line 793
    goto/16 :goto_5

    .line 795
    :cond_38
    const/16 v0, 0x66

    .line 797
    goto/16 :goto_6

    .line 799
    :sswitch_37
    const-string v0, "CPY83_I00"

    .line 801
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 804
    move-result v0

    .line 805
    if-nez v0, :cond_39

    .line 807
    goto/16 :goto_5

    .line 809
    :cond_39
    const/16 v0, 0x65

    .line 811
    goto/16 :goto_6

    .line 813
    :sswitch_38
    const-string v0, "A2016a40"

    .line 815
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 818
    move-result v0

    .line 819
    if-nez v0, :cond_3a

    .line 821
    goto/16 :goto_5

    .line 823
    :cond_3a
    const/16 v0, 0x64

    .line 825
    goto/16 :goto_6

    .line 827
    :sswitch_39
    const-string v0, "le_x6"

    .line 829
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 832
    move-result v0

    .line 833
    if-nez v0, :cond_3b

    .line 835
    goto/16 :goto_5

    .line 837
    :cond_3b
    const/16 v0, 0x63

    .line 839
    goto/16 :goto_6

    .line 841
    :sswitch_3a
    const-string v0, "l5460"

    .line 843
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 846
    move-result v0

    .line 847
    if-nez v0, :cond_3c

    .line 849
    goto/16 :goto_5

    .line 851
    :cond_3c
    const/16 v0, 0x62

    .line 853
    goto/16 :goto_6

    .line 855
    :sswitch_3b
    const-string v0, "i9031"

    .line 857
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 860
    move-result v0

    .line 861
    if-nez v0, :cond_3d

    .line 863
    goto/16 :goto_5

    .line 865
    :cond_3d
    const/16 v0, 0x61

    .line 867
    goto/16 :goto_6

    .line 869
    :sswitch_3c
    const-string v0, "X3_HK"

    .line 871
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 874
    move-result v0

    .line 875
    if-nez v0, :cond_3e

    .line 877
    goto/16 :goto_5

    .line 879
    :cond_3e
    const/16 v0, 0x60

    .line 881
    goto/16 :goto_6

    .line 883
    :sswitch_3d
    const-string v0, "V23GB"

    .line 885
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 888
    move-result v0

    .line 889
    if-nez v0, :cond_3f

    .line 891
    goto/16 :goto_5

    .line 893
    :cond_3f
    const/16 v0, 0x5f

    .line 895
    goto/16 :goto_6

    .line 897
    :sswitch_3e
    const-string v0, "Q4310"

    .line 899
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 902
    move-result v0

    .line 903
    if-nez v0, :cond_40

    .line 905
    goto/16 :goto_5

    .line 907
    :cond_40
    const/16 v0, 0x5e

    .line 909
    goto/16 :goto_6

    .line 911
    :sswitch_3f
    const-string v0, "Q4260"

    .line 913
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 916
    move-result v0

    .line 917
    if-nez v0, :cond_41

    .line 919
    goto/16 :goto_5

    .line 921
    :cond_41
    const/16 v0, 0x5d

    .line 923
    goto/16 :goto_6

    .line 925
    :sswitch_40
    const-string v0, "PRO7S"

    .line 927
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 930
    move-result v0

    .line 931
    if-nez v0, :cond_42

    .line 933
    goto/16 :goto_5

    .line 935
    :cond_42
    const/16 v0, 0x5c

    .line 937
    goto/16 :goto_6

    .line 939
    :sswitch_41
    const-string v0, "F3311"

    .line 941
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 944
    move-result v0

    .line 945
    if-nez v0, :cond_43

    .line 947
    goto/16 :goto_5

    .line 949
    :cond_43
    const/16 v0, 0x5b

    .line 951
    goto/16 :goto_6

    .line 953
    :sswitch_42
    const-string v0, "F3215"

    .line 955
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 958
    move-result v0

    .line 959
    if-nez v0, :cond_44

    .line 961
    goto/16 :goto_5

    .line 963
    :cond_44
    const/16 v0, 0x5a

    .line 965
    goto/16 :goto_6

    .line 967
    :sswitch_43
    const-string v0, "F3213"

    .line 969
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 972
    move-result v0

    .line 973
    if-nez v0, :cond_45

    .line 975
    goto/16 :goto_5

    .line 977
    :cond_45
    const/16 v0, 0x59

    .line 979
    goto/16 :goto_6

    .line 981
    :sswitch_44
    const-string v0, "F3211"

    .line 983
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 986
    move-result v0

    .line 987
    if-nez v0, :cond_46

    .line 989
    goto/16 :goto_5

    .line 991
    :cond_46
    const/16 v0, 0x58

    .line 993
    goto/16 :goto_6

    .line 995
    :sswitch_45
    const-string v0, "F3116"

    .line 997
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1000
    move-result v0

    .line 1001
    if-nez v0, :cond_47

    .line 1003
    goto/16 :goto_5

    .line 1005
    :cond_47
    const/16 v0, 0x57

    .line 1007
    goto/16 :goto_6

    .line 1009
    :sswitch_46
    const-string v0, "F3113"

    .line 1011
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1014
    move-result v0

    .line 1015
    if-nez v0, :cond_48

    .line 1017
    goto/16 :goto_5

    .line 1019
    :cond_48
    const/16 v0, 0x56

    .line 1021
    goto/16 :goto_6

    .line 1023
    :sswitch_47
    const-string v0, "F3111"

    .line 1025
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1028
    move-result v0

    .line 1029
    if-nez v0, :cond_49

    .line 1031
    goto/16 :goto_5

    .line 1033
    :cond_49
    const/16 v0, 0x55

    .line 1035
    goto/16 :goto_6

    .line 1037
    :sswitch_48
    const-string v0, "E5643"

    .line 1039
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1042
    move-result v0

    .line 1043
    if-nez v0, :cond_4a

    .line 1045
    goto/16 :goto_5

    .line 1047
    :cond_4a
    const/16 v0, 0x54

    .line 1049
    goto/16 :goto_6

    .line 1051
    :sswitch_49
    const-string v0, "A1601"

    .line 1053
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1056
    move-result v0

    .line 1057
    if-nez v0, :cond_4b

    .line 1059
    goto/16 :goto_5

    .line 1061
    :cond_4b
    const/16 v0, 0x53

    .line 1063
    goto/16 :goto_6

    .line 1065
    :sswitch_4a
    const-string v0, "Aura_Note_2"

    .line 1067
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1070
    move-result v0

    .line 1071
    if-nez v0, :cond_4c

    .line 1073
    goto/16 :goto_5

    .line 1075
    :cond_4c
    const/16 v0, 0x52

    .line 1077
    goto/16 :goto_6

    .line 1079
    :sswitch_4b
    const-string v0, "602LV"

    .line 1081
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1084
    move-result v0

    .line 1085
    if-nez v0, :cond_4d

    .line 1087
    goto/16 :goto_5

    .line 1089
    :cond_4d
    const/16 v0, 0x51

    .line 1091
    goto/16 :goto_6

    .line 1093
    :sswitch_4c
    const-string v0, "601LV"

    .line 1095
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1098
    move-result v0

    .line 1099
    if-nez v0, :cond_4e

    .line 1101
    goto/16 :goto_5

    .line 1103
    :cond_4e
    const/16 v0, 0x50

    .line 1105
    goto/16 :goto_6

    .line 1107
    :sswitch_4d
    const-string v0, "MEIZU_M5"

    .line 1109
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1112
    move-result v0

    .line 1113
    if-nez v0, :cond_4f

    .line 1115
    goto/16 :goto_5

    .line 1117
    :cond_4f
    const/16 v0, 0x4f

    .line 1119
    goto/16 :goto_6

    .line 1121
    :sswitch_4e
    const-string v0, "p212"

    .line 1123
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1126
    move-result v0

    .line 1127
    if-nez v0, :cond_50

    .line 1129
    goto/16 :goto_5

    .line 1131
    :cond_50
    const/16 v0, 0x4e

    .line 1133
    goto/16 :goto_6

    .line 1135
    :sswitch_4f
    const-string v0, "mido"

    .line 1137
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1140
    move-result v0

    .line 1141
    if-nez v0, :cond_51

    .line 1143
    goto/16 :goto_5

    .line 1145
    :cond_51
    const/16 v0, 0x4d

    .line 1147
    goto/16 :goto_6

    .line 1149
    :sswitch_50
    const-string v0, "kate"

    .line 1151
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1154
    move-result v0

    .line 1155
    if-nez v0, :cond_52

    .line 1157
    goto/16 :goto_5

    .line 1159
    :cond_52
    const/16 v0, 0x4c

    .line 1161
    goto/16 :goto_6

    .line 1163
    :sswitch_51
    const-string v0, "fugu"

    .line 1165
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1168
    move-result v0

    .line 1169
    if-nez v0, :cond_53

    .line 1171
    goto/16 :goto_5

    .line 1173
    :cond_53
    const/16 v0, 0x4b

    .line 1175
    goto/16 :goto_6

    .line 1177
    :sswitch_52
    const-string v0, "XE2X"

    .line 1179
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1182
    move-result v0

    .line 1183
    if-nez v0, :cond_54

    .line 1185
    goto/16 :goto_5

    .line 1187
    :cond_54
    const/16 v0, 0x4a

    .line 1189
    goto/16 :goto_6

    .line 1191
    :sswitch_53
    const-string v0, "Q427"

    .line 1193
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1196
    move-result v0

    .line 1197
    if-nez v0, :cond_55

    .line 1199
    goto/16 :goto_5

    .line 1201
    :cond_55
    const/16 v0, 0x49

    .line 1203
    goto/16 :goto_6

    .line 1205
    :sswitch_54
    const-string v0, "Q350"

    .line 1207
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1210
    move-result v0

    .line 1211
    if-nez v0, :cond_56

    .line 1213
    goto/16 :goto_5

    .line 1215
    :cond_56
    const/16 v0, 0x48

    .line 1217
    goto/16 :goto_6

    .line 1219
    :sswitch_55
    const-string v0, "P681"

    .line 1221
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1224
    move-result v0

    .line 1225
    if-nez v0, :cond_57

    .line 1227
    goto/16 :goto_5

    .line 1229
    :cond_57
    const/16 v0, 0x47

    .line 1231
    goto/16 :goto_6

    .line 1233
    :sswitch_56
    const-string v0, "F04J"

    .line 1235
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1238
    move-result v0

    .line 1239
    if-nez v0, :cond_58

    .line 1241
    goto/16 :goto_5

    .line 1243
    :cond_58
    const/16 v0, 0x46

    .line 1245
    goto/16 :goto_6

    .line 1247
    :sswitch_57
    const-string v0, "F04H"

    .line 1249
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1252
    move-result v0

    .line 1253
    if-nez v0, :cond_59

    .line 1255
    goto/16 :goto_5

    .line 1257
    :cond_59
    const/16 v0, 0x45

    .line 1259
    goto/16 :goto_6

    .line 1261
    :sswitch_58
    const-string v0, "F03H"

    .line 1263
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1266
    move-result v0

    .line 1267
    if-nez v0, :cond_5a

    .line 1269
    goto/16 :goto_5

    .line 1271
    :cond_5a
    const/16 v0, 0x44

    .line 1273
    goto/16 :goto_6

    .line 1275
    :sswitch_59
    const-string v0, "F02H"

    .line 1277
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1280
    move-result v0

    .line 1281
    if-nez v0, :cond_5b

    .line 1283
    goto/16 :goto_5

    .line 1285
    :cond_5b
    const/16 v0, 0x43

    .line 1287
    goto/16 :goto_6

    .line 1289
    :sswitch_5a
    const-string v0, "F01J"

    .line 1291
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1294
    move-result v0

    .line 1295
    if-nez v0, :cond_5c

    .line 1297
    goto/16 :goto_5

    .line 1299
    :cond_5c
    const/16 v0, 0x42

    .line 1301
    goto/16 :goto_6

    .line 1303
    :sswitch_5b
    const-string v0, "F01H"

    .line 1305
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1308
    move-result v0

    .line 1309
    if-nez v0, :cond_5d

    .line 1311
    goto/16 :goto_5

    .line 1313
    :cond_5d
    const/16 v0, 0x41

    .line 1315
    goto/16 :goto_6

    .line 1317
    :sswitch_5c
    const-string v0, "1714"

    .line 1319
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1322
    move-result v0

    .line 1323
    if-nez v0, :cond_5e

    .line 1325
    goto/16 :goto_5

    .line 1327
    :cond_5e
    const/16 v0, 0x40

    .line 1329
    goto/16 :goto_6

    .line 1331
    :sswitch_5d
    const-string v0, "1713"

    .line 1333
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1336
    move-result v0

    .line 1337
    if-nez v0, :cond_5f

    .line 1339
    goto/16 :goto_5

    .line 1341
    :cond_5f
    const/16 v0, 0x3f

    .line 1343
    goto/16 :goto_6

    .line 1345
    :sswitch_5e
    const-string v0, "1601"

    .line 1347
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1350
    move-result v0

    .line 1351
    if-nez v0, :cond_60

    .line 1353
    goto/16 :goto_5

    .line 1355
    :cond_60
    const/16 v0, 0x3e

    .line 1357
    goto/16 :goto_6

    .line 1359
    :sswitch_5f
    const-string v0, "flo"

    .line 1361
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1364
    move-result v0

    .line 1365
    if-nez v0, :cond_61

    .line 1367
    goto/16 :goto_5

    .line 1369
    :cond_61
    const/16 v0, 0x3d

    .line 1371
    goto/16 :goto_6

    .line 1373
    :sswitch_60
    const-string v0, "deb"

    .line 1375
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1378
    move-result v0

    .line 1379
    if-nez v0, :cond_62

    .line 1381
    goto/16 :goto_5

    .line 1383
    :cond_62
    const/16 v0, 0x3c

    .line 1385
    goto/16 :goto_6

    .line 1387
    :sswitch_61
    const-string v0, "cv3"

    .line 1389
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1392
    move-result v0

    .line 1393
    if-nez v0, :cond_63

    .line 1395
    goto/16 :goto_5

    .line 1397
    :cond_63
    const/16 v0, 0x3b

    .line 1399
    goto/16 :goto_6

    .line 1401
    :sswitch_62
    const-string v0, "cv1"

    .line 1403
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1406
    move-result v0

    .line 1407
    if-nez v0, :cond_64

    .line 1409
    goto/16 :goto_5

    .line 1411
    :cond_64
    const/16 v0, 0x3a

    .line 1413
    goto/16 :goto_6

    .line 1415
    :sswitch_63
    const-string v0, "Z80"

    .line 1417
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1420
    move-result v0

    .line 1421
    if-nez v0, :cond_65

    .line 1423
    goto/16 :goto_5

    .line 1425
    :cond_65
    const/16 v0, 0x39

    .line 1427
    goto/16 :goto_6

    .line 1429
    :sswitch_64
    const-string v0, "QX1"

    .line 1431
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1434
    move-result v0

    .line 1435
    if-nez v0, :cond_66

    .line 1437
    goto/16 :goto_5

    .line 1439
    :cond_66
    const/16 v0, 0x38

    .line 1441
    goto/16 :goto_6

    .line 1443
    :sswitch_65
    const-string v0, "PLE"

    .line 1445
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1448
    move-result v0

    .line 1449
    if-nez v0, :cond_67

    .line 1451
    goto/16 :goto_5

    .line 1453
    :cond_67
    const/16 v0, 0x37

    .line 1455
    goto/16 :goto_6

    .line 1457
    :sswitch_66
    const-string v0, "P85"

    .line 1459
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1462
    move-result v0

    .line 1463
    if-nez v0, :cond_68

    .line 1465
    goto/16 :goto_5

    .line 1467
    :cond_68
    const/16 v0, 0x36

    .line 1469
    goto/16 :goto_6

    .line 1471
    :sswitch_67
    const-string v0, "MX6"

    .line 1473
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1476
    move-result v0

    .line 1477
    if-nez v0, :cond_69

    .line 1479
    goto/16 :goto_5

    .line 1481
    :cond_69
    const/16 v0, 0x35

    .line 1483
    goto/16 :goto_6

    .line 1485
    :sswitch_68
    const-string v0, "M5c"

    .line 1487
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1490
    move-result v0

    .line 1491
    if-nez v0, :cond_6a

    .line 1493
    goto/16 :goto_5

    .line 1495
    :cond_6a
    const/16 v0, 0x34

    .line 1497
    goto/16 :goto_6

    .line 1499
    :sswitch_69
    const-string v0, "M04"

    .line 1501
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1504
    move-result v0

    .line 1505
    if-nez v0, :cond_6b

    .line 1507
    goto/16 :goto_5

    .line 1509
    :cond_6b
    const/16 v0, 0x33

    .line 1511
    goto/16 :goto_6

    .line 1513
    :sswitch_6a
    const-string v0, "JGZ"

    .line 1515
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1518
    move-result v0

    .line 1519
    if-nez v0, :cond_6c

    .line 1521
    goto/16 :goto_5

    .line 1523
    :cond_6c
    const/16 v0, 0x32

    .line 1525
    goto/16 :goto_6

    .line 1527
    :sswitch_6b
    const-string v0, "mh"

    .line 1529
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1532
    move-result v0

    .line 1533
    if-nez v0, :cond_6d

    .line 1535
    goto/16 :goto_5

    .line 1537
    :cond_6d
    const/16 v0, 0x31

    .line 1539
    goto/16 :goto_6

    .line 1541
    :sswitch_6c
    const-string v0, "b5"

    .line 1543
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1546
    move-result v0

    .line 1547
    if-nez v0, :cond_6e

    .line 1549
    goto/16 :goto_5

    .line 1551
    :cond_6e
    const/16 v0, 0x30

    .line 1553
    goto/16 :goto_6

    .line 1555
    :sswitch_6d
    const-string v0, "V5"

    .line 1557
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1560
    move-result v0

    .line 1561
    if-nez v0, :cond_6f

    .line 1563
    goto/16 :goto_5

    .line 1565
    :cond_6f
    const/16 v0, 0x2f

    .line 1567
    goto/16 :goto_6

    .line 1569
    :sswitch_6e
    const-string v0, "V1"

    .line 1571
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1574
    move-result v0

    .line 1575
    if-nez v0, :cond_70

    .line 1577
    goto/16 :goto_5

    .line 1579
    :cond_70
    const/16 v0, 0x2e

    .line 1581
    goto/16 :goto_6

    .line 1583
    :sswitch_6f
    const-string v0, "Q5"

    .line 1585
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1588
    move-result v0

    .line 1589
    if-nez v0, :cond_71

    .line 1591
    goto/16 :goto_5

    .line 1593
    :cond_71
    const/16 v0, 0x2d

    .line 1595
    goto/16 :goto_6

    .line 1597
    :sswitch_70
    const-string v0, "C1"

    .line 1599
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1602
    move-result v0

    .line 1603
    if-nez v0, :cond_72

    .line 1605
    goto/16 :goto_5

    .line 1607
    :cond_72
    const/16 v0, 0x2c

    .line 1609
    goto/16 :goto_6

    .line 1611
    :sswitch_71
    const-string v0, "woods_fn"

    .line 1613
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1616
    move-result v0

    .line 1617
    if-nez v0, :cond_73

    .line 1619
    goto/16 :goto_5

    .line 1621
    :cond_73
    const/16 v0, 0x2b

    .line 1623
    goto/16 :goto_6

    .line 1625
    :sswitch_72
    const-string v0, "ELUGA_A3_Pro"

    .line 1627
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1630
    move-result v0

    .line 1631
    if-nez v0, :cond_74

    .line 1633
    goto/16 :goto_5

    .line 1635
    :cond_74
    const/16 v0, 0x2a

    .line 1637
    goto/16 :goto_6

    .line 1639
    :sswitch_73
    const-string v0, "Z12_PRO"

    .line 1641
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1644
    move-result v0

    .line 1645
    if-nez v0, :cond_75

    .line 1647
    goto/16 :goto_5

    .line 1649
    :cond_75
    const/16 v0, 0x29

    .line 1651
    goto/16 :goto_6

    .line 1653
    :sswitch_74
    const-string v0, "BLACK-1X"

    .line 1655
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1658
    move-result v0

    .line 1659
    if-nez v0, :cond_76

    .line 1661
    goto/16 :goto_5

    .line 1663
    :cond_76
    const/16 v0, 0x28

    .line 1665
    goto/16 :goto_6

    .line 1667
    :sswitch_75
    const-string v0, "taido_row"

    .line 1669
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1672
    move-result v0

    .line 1673
    if-nez v0, :cond_77

    .line 1675
    goto/16 :goto_5

    .line 1677
    :cond_77
    const/16 v0, 0x27

    .line 1679
    goto/16 :goto_6

    .line 1681
    :sswitch_76
    const-string v0, "Pixi4-7_3G"

    .line 1683
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1686
    move-result v0

    .line 1687
    if-nez v0, :cond_78

    .line 1689
    goto/16 :goto_5

    .line 1691
    :cond_78
    const/16 v0, 0x26

    .line 1693
    goto/16 :goto_6

    .line 1695
    :sswitch_77
    const-string v0, "GIONEE_GBL7360"

    .line 1697
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1700
    move-result v0

    .line 1701
    if-nez v0, :cond_79

    .line 1703
    goto/16 :goto_5

    .line 1705
    :cond_79
    const/16 v0, 0x25

    .line 1707
    goto/16 :goto_6

    .line 1709
    :sswitch_78
    const-string v0, "GiONEE_CBL7513"

    .line 1711
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1714
    move-result v0

    .line 1715
    if-nez v0, :cond_7a

    .line 1717
    goto/16 :goto_5

    .line 1719
    :cond_7a
    const/16 v0, 0x24

    .line 1721
    goto/16 :goto_6

    .line 1723
    :sswitch_79
    const-string v0, "OnePlus5T"

    .line 1725
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1728
    move-result v0

    .line 1729
    if-nez v0, :cond_7b

    .line 1731
    goto/16 :goto_5

    .line 1733
    :cond_7b
    const/16 v0, 0x23

    .line 1735
    goto/16 :goto_6

    .line 1737
    :sswitch_7a
    const-string v0, "whyred"

    .line 1739
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1742
    move-result v0

    .line 1743
    if-nez v0, :cond_7c

    .line 1745
    goto/16 :goto_5

    .line 1747
    :cond_7c
    const/16 v0, 0x22

    .line 1749
    goto/16 :goto_6

    .line 1751
    :sswitch_7b
    const-string v0, "watson"

    .line 1753
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1756
    move-result v0

    .line 1757
    if-nez v0, :cond_7d

    .line 1759
    goto/16 :goto_5

    .line 1761
    :cond_7d
    const/16 v0, 0x21

    .line 1763
    goto/16 :goto_6

    .line 1765
    :sswitch_7c
    const-string v0, "SVP-DTV15"

    .line 1767
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1770
    move-result v0

    .line 1771
    if-nez v0, :cond_7e

    .line 1773
    goto/16 :goto_5

    .line 1775
    :cond_7e
    const/16 v0, 0x20

    .line 1777
    goto/16 :goto_6

    .line 1779
    :sswitch_7d
    const-string v0, "A7000-a"

    .line 1781
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1784
    move-result v0

    .line 1785
    if-nez v0, :cond_7f

    .line 1787
    goto/16 :goto_5

    .line 1789
    :cond_7f
    const/16 v0, 0x1f

    .line 1791
    goto/16 :goto_6

    .line 1793
    :sswitch_7e
    const-string v0, "nicklaus_f"

    .line 1795
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1798
    move-result v0

    .line 1799
    if-nez v0, :cond_80

    .line 1801
    goto/16 :goto_5

    .line 1803
    :cond_80
    const/16 v0, 0x1e

    .line 1805
    goto/16 :goto_6

    .line 1807
    :sswitch_7f
    const-string v0, "tcl_eu"

    .line 1809
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1812
    move-result v0

    .line 1813
    if-nez v0, :cond_81

    .line 1815
    goto/16 :goto_5

    .line 1817
    :cond_81
    const/16 v0, 0x1d

    .line 1819
    goto/16 :goto_6

    .line 1821
    :sswitch_80
    const-string v0, "ELUGA_Ray_X"

    .line 1823
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1826
    move-result v0

    .line 1827
    if-nez v0, :cond_82

    .line 1829
    goto/16 :goto_5

    .line 1831
    :cond_82
    move v0, v12

    .line 1832
    goto/16 :goto_6

    .line 1834
    :sswitch_81
    const-string v0, "s905x018"

    .line 1836
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1839
    move-result v0

    .line 1840
    if-nez v0, :cond_83

    .line 1842
    goto/16 :goto_5

    .line 1844
    :cond_83
    move v0, v2

    .line 1845
    goto/16 :goto_6

    .line 1847
    :sswitch_82
    const-string v1, "A10-70L"

    .line 1849
    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1852
    move-result v1

    .line 1853
    if-nez v1, :cond_9e

    .line 1855
    goto/16 :goto_5

    .line 1857
    :sswitch_83
    const-string v0, "A10-70F"

    .line 1859
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1862
    move-result v0

    .line 1863
    if-nez v0, :cond_84

    .line 1865
    goto/16 :goto_5

    .line 1867
    :cond_84
    const/16 v0, 0x19

    .line 1869
    goto/16 :goto_6

    .line 1871
    :sswitch_84
    const-string v0, "namath"

    .line 1873
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1876
    move-result v0

    .line 1877
    if-nez v0, :cond_85

    .line 1879
    goto/16 :goto_5

    .line 1881
    :cond_85
    const/16 v0, 0x18

    .line 1883
    goto/16 :goto_6

    .line 1885
    :sswitch_85
    const-string v0, "Slate_Pro"

    .line 1887
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1890
    move-result v0

    .line 1891
    if-nez v0, :cond_86

    .line 1893
    goto/16 :goto_5

    .line 1895
    :cond_86
    const/16 v0, 0x17

    .line 1897
    goto/16 :goto_6

    .line 1899
    :sswitch_86
    const-string v0, "iris60"

    .line 1901
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1904
    move-result v0

    .line 1905
    if-nez v0, :cond_87

    .line 1907
    goto/16 :goto_5

    .line 1909
    :cond_87
    const/16 v0, 0x16

    .line 1911
    goto/16 :goto_6

    .line 1913
    :sswitch_87
    const-string v0, "BRAVIA_ATV2"

    .line 1915
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1918
    move-result v0

    .line 1919
    if-nez v0, :cond_88

    .line 1921
    goto/16 :goto_5

    .line 1923
    :cond_88
    const/16 v0, 0x15

    .line 1925
    goto/16 :goto_6

    .line 1927
    :sswitch_88
    const-string v0, "GiONEE_GBL7319"

    .line 1929
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1932
    move-result v0

    .line 1933
    if-nez v0, :cond_89

    .line 1935
    goto/16 :goto_5

    .line 1937
    :cond_89
    const/16 v0, 0x14

    .line 1939
    goto/16 :goto_6

    .line 1941
    :sswitch_89
    const-string v0, "panell_dt"

    .line 1943
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1946
    move-result v0

    .line 1947
    if-nez v0, :cond_8a

    .line 1949
    goto/16 :goto_5

    .line 1951
    :cond_8a
    const/16 v0, 0x13

    .line 1953
    goto/16 :goto_6

    .line 1955
    :sswitch_8a
    const-string v0, "panell_ds"

    .line 1957
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1960
    move-result v0

    .line 1961
    if-nez v0, :cond_8b

    .line 1963
    goto/16 :goto_5

    .line 1965
    :cond_8b
    const/16 v0, 0x12

    .line 1967
    goto/16 :goto_6

    .line 1969
    :sswitch_8b
    const-string v0, "panell_dl"

    .line 1971
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1974
    move-result v0

    .line 1975
    if-nez v0, :cond_8c

    .line 1977
    goto/16 :goto_5

    .line 1979
    :cond_8c
    const/16 v0, 0x11

    .line 1981
    goto/16 :goto_6

    .line 1983
    :sswitch_8c
    const-string v0, "vernee_M5"

    .line 1985
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1988
    move-result v0

    .line 1989
    if-nez v0, :cond_8d

    .line 1991
    goto/16 :goto_5

    .line 1993
    :cond_8d
    const/16 v0, 0x10

    .line 1995
    goto/16 :goto_6

    .line 1997
    :sswitch_8d
    const-string v0, "pacificrim"

    .line 1999
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2002
    move-result v0

    .line 2003
    if-nez v0, :cond_8e

    .line 2005
    goto/16 :goto_5

    .line 2007
    :cond_8e
    const/16 v0, 0xf

    .line 2009
    goto/16 :goto_6

    .line 2011
    :sswitch_8e
    const-string v0, "Phantom6"

    .line 2013
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2016
    move-result v0

    .line 2017
    if-nez v0, :cond_8f

    .line 2019
    goto/16 :goto_5

    .line 2021
    :cond_8f
    const/16 v0, 0xe

    .line 2023
    goto/16 :goto_6

    .line 2025
    :sswitch_8f
    const-string v0, "ComioS1"

    .line 2027
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2030
    move-result v0

    .line 2031
    if-nez v0, :cond_90

    .line 2033
    goto/16 :goto_5

    .line 2035
    :cond_90
    const/16 v0, 0xd

    .line 2037
    goto/16 :goto_6

    .line 2039
    :sswitch_90
    const-string v0, "XT1663"

    .line 2041
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2044
    move-result v0

    .line 2045
    if-nez v0, :cond_91

    .line 2047
    goto/16 :goto_5

    .line 2049
    :cond_91
    const/16 v0, 0xc

    .line 2051
    goto/16 :goto_6

    .line 2053
    :sswitch_91
    const-string v0, "RAIJIN"

    .line 2055
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2058
    move-result v0

    .line 2059
    if-nez v0, :cond_92

    .line 2061
    goto/16 :goto_5

    .line 2063
    :cond_92
    const/16 v0, 0xb

    .line 2065
    goto/16 :goto_6

    .line 2067
    :sswitch_92
    const-string v0, "AquaPowerM"

    .line 2069
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2072
    move-result v0

    .line 2073
    if-nez v0, :cond_93

    .line 2075
    goto/16 :goto_5

    .line 2077
    :cond_93
    const/16 v0, 0xa

    .line 2079
    goto/16 :goto_6

    .line 2081
    :sswitch_93
    const-string v0, "PGN611"

    .line 2083
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2086
    move-result v0

    .line 2087
    if-nez v0, :cond_94

    .line 2089
    goto/16 :goto_5

    .line 2091
    :cond_94
    const/16 v0, 0x9

    .line 2093
    goto/16 :goto_6

    .line 2095
    :sswitch_94
    const-string v0, "PGN610"

    .line 2097
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2100
    move-result v0

    .line 2101
    if-nez v0, :cond_95

    .line 2103
    goto/16 :goto_5

    .line 2105
    :cond_95
    move v0, v1

    .line 2106
    goto/16 :goto_6

    .line 2108
    :sswitch_95
    const-string v0, "PGN528"

    .line 2110
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2113
    move-result v0

    .line 2114
    if-nez v0, :cond_96

    .line 2116
    goto/16 :goto_5

    .line 2118
    :cond_96
    move v0, v3

    .line 2119
    goto :goto_6

    .line 2120
    :sswitch_96
    const-string v0, "NX573J"

    .line 2122
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2125
    move-result v0

    .line 2126
    if-nez v0, :cond_97

    .line 2128
    goto/16 :goto_5

    .line 2130
    :cond_97
    move v0, v4

    .line 2131
    goto :goto_6

    .line 2132
    :sswitch_97
    const-string v0, "NX541J"

    .line 2134
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2137
    move-result v0

    .line 2138
    if-nez v0, :cond_98

    .line 2140
    goto/16 :goto_5

    .line 2142
    :cond_98
    move v0, v5

    .line 2143
    goto :goto_6

    .line 2144
    :sswitch_98
    const-string v0, "CP8676_I02"

    .line 2146
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2149
    move-result v0

    .line 2150
    if-nez v0, :cond_99

    .line 2152
    goto/16 :goto_5

    .line 2154
    :cond_99
    move v0, v6

    .line 2155
    goto :goto_6

    .line 2156
    :sswitch_99
    const-string v0, "K50a40"

    .line 2158
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2161
    move-result v0

    .line 2162
    if-nez v0, :cond_9a

    .line 2164
    goto/16 :goto_5

    .line 2166
    :cond_9a
    move v0, v7

    .line 2167
    goto :goto_6

    .line 2168
    :sswitch_9a
    const-string v0, "GIONEE_SWW1631"

    .line 2170
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2173
    move-result v0

    .line 2174
    if-nez v0, :cond_9b

    .line 2176
    goto/16 :goto_5

    .line 2178
    :cond_9b
    move v0, v8

    .line 2179
    goto :goto_6

    .line 2180
    :sswitch_9b
    const-string v0, "GIONEE_SWW1627"

    .line 2182
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2185
    move-result v0

    .line 2186
    if-nez v0, :cond_9c

    .line 2188
    goto/16 :goto_5

    .line 2190
    :cond_9c
    move v0, v13

    .line 2191
    goto :goto_6

    .line 2192
    :sswitch_9c
    const-string v0, "GIONEE_SWW1609"

    .line 2194
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2197
    move-result v0

    .line 2198
    if-nez v0, :cond_9d

    .line 2200
    goto/16 :goto_5

    .line 2202
    :cond_9d
    move v0, v10

    .line 2203
    :cond_9e
    :goto_6
    packed-switch v0, :pswitch_data_2

    .line 2206
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2209
    const-string v0, "JSN-L21"

    .line 2211
    invoke-virtual {v14, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2214
    move-result v0

    .line 2215
    if-nez v0, :cond_9f

    .line 2217
    goto :goto_7

    .line 2218
    :cond_9f
    :pswitch_1
    return v13

    .line 2219
    :cond_a0
    :goto_7
    return v10

    .line 2220
    :pswitch_2
    return v13

    .line 31
    :sswitch_data_0
    .sparse-switch
        -0x4fd0ea5f -> :sswitch_7
        -0x48b8f57f -> :sswitch_6
        -0x48b8bd30 -> :sswitch_5
        -0x3c588c8a -> :sswitch_4
        -0x2d5172e2 -> :sswitch_3
        -0x3de1850 -> :sswitch_2
        0x341e81 -> :sswitch_1
        0x31316ffa -> :sswitch_0
    .end sparse-switch

    .line 124
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch

    .line 151
    :sswitch_data_1
    .sparse-switch
        -0x14d76e6c -> :sswitch_10
        -0x132295cd -> :sswitch_f
        0x1e9d52 -> :sswitch_e
        0x1e9d5f -> :sswitch_d
        0x1e9d63 -> :sswitch_c
        0x6a6b6031 -> :sswitch_b
        0x6a6b6034 -> :sswitch_a
        0x6b2deee6 -> :sswitch_9
        0x7e53ab34 -> :sswitch_8
    .end sparse-switch

    .line 256
    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
    .end packed-switch

    .line 270
    :sswitch_data_2
    .sparse-switch
        -0x7fd6c3bd -> :sswitch_9c
        -0x7fd6c381 -> :sswitch_9b
        -0x7fd6c368 -> :sswitch_9a
        -0x7d026749 -> :sswitch_99
        -0x78929d6a -> :sswitch_98
        -0x75f50a1e -> :sswitch_97
        -0x75f4fe9d -> :sswitch_96
        -0x736f875c -> :sswitch_95
        -0x736f83c2 -> :sswitch_94
        -0x736f83c1 -> :sswitch_93
        -0x7327ce1c -> :sswitch_92
        -0x705c574b -> :sswitch_91
        -0x651ebb62 -> :sswitch_90
        -0x6423293b -> :sswitch_8f
        -0x604f5117 -> :sswitch_8e
        -0x5f691e13 -> :sswitch_8d
        -0x5ca40cc4 -> :sswitch_8c
        -0x58520ec1 -> :sswitch_8b
        -0x58520eba -> :sswitch_8a
        -0x58520eb9 -> :sswitch_89
        -0x4eaed329 -> :sswitch_88
        -0x4892fb4f -> :sswitch_87
        -0x465b3df3 -> :sswitch_86
        -0x43e6c939 -> :sswitch_85
        -0x3ec0fcc5 -> :sswitch_84
        -0x3b33cca0 -> :sswitch_83
        -0x3b33cc9a -> :sswitch_82
        -0x398ae3f6 -> :sswitch_81
        -0x391f0fb4 -> :sswitch_80
        -0x346837ae -> :sswitch_7f
        -0x323788e3 -> :sswitch_7e
        -0x30f57652 -> :sswitch_7d
        -0x2f88a116 -> :sswitch_7c
        -0x2f61ed98 -> :sswitch_7b
        -0x2efd0837 -> :sswitch_7a
        -0x2e9e9441 -> :sswitch_79
        -0x2247b8b1 -> :sswitch_78
        -0x1f0fa2b7 -> :sswitch_77
        -0x19af3b41 -> :sswitch_76
        -0x114fad3e -> :sswitch_75
        -0x10dae90b -> :sswitch_74
        -0x1084b7b7 -> :sswitch_73
        -0xa5988e9 -> :sswitch_72
        -0x35f9fbf -> :sswitch_71
        0x84e -> :sswitch_70
        0xa04 -> :sswitch_6f
        0xa9b -> :sswitch_6e
        0xa9f -> :sswitch_6d
        0xc13 -> :sswitch_6c
        0xd9b -> :sswitch_6b
        0x11ebd -> :sswitch_6a
        0x12711 -> :sswitch_69
        0x127db -> :sswitch_68
        0x12beb -> :sswitch_67
        0x1334d -> :sswitch_66
        0x135c9 -> :sswitch_65
        0x13aea -> :sswitch_64
        0x158d2 -> :sswitch_63
        0x1821e -> :sswitch_62
        0x18220 -> :sswitch_61
        0x18401 -> :sswitch_60
        0x18c69 -> :sswitch_5f
        0x1716e6 -> :sswitch_5e
        0x171ac8 -> :sswitch_5d
        0x171ac9 -> :sswitch_5c
        0x208c61 -> :sswitch_5b
        0x208c63 -> :sswitch_5a
        0x208c80 -> :sswitch_59
        0x208c9f -> :sswitch_58
        0x208cbe -> :sswitch_57
        0x208cc0 -> :sswitch_56
        0x252f5f -> :sswitch_55
        0x25981d -> :sswitch_54
        0x259b88 -> :sswitch_53
        0x290a13 -> :sswitch_52
        0x3021fd -> :sswitch_51
        0x321e47 -> :sswitch_50
        0x332327 -> :sswitch_4f
        0x33ab63 -> :sswitch_4e
        0x27691fb -> :sswitch_4d
        0x30f8881 -> :sswitch_4c
        0x30f8c42 -> :sswitch_4b
        0x349f581 -> :sswitch_4a
        0x3ab0ea7 -> :sswitch_49
        0x3e53ea5 -> :sswitch_48
        0x3f25a44 -> :sswitch_47
        0x3f25a46 -> :sswitch_46
        0x3f25a49 -> :sswitch_45
        0x3f25e05 -> :sswitch_44
        0x3f25e07 -> :sswitch_43
        0x3f25e09 -> :sswitch_42
        0x3f261c6 -> :sswitch_41
        0x48dce49 -> :sswitch_40
        0x48dd589 -> :sswitch_3f
        0x48dd8af -> :sswitch_3e
        0x4d36832 -> :sswitch_3d
        0x4f0b0e7 -> :sswitch_3c
        0x5e2479e -> :sswitch_3b
        0x60acc05 -> :sswitch_3a
        0x6214744 -> :sswitch_39
        0x9d91379 -> :sswitch_38
        0xadc0551 -> :sswitch_37
        0xea056b3 -> :sswitch_36
        0x1121dbc3 -> :sswitch_35
        0x1255818c -> :sswitch_34
        0x1263990d -> :sswitch_33
        0x12d90f3a -> :sswitch_32
        0x12d90f4c -> :sswitch_31
        0x12d98b1b -> :sswitch_30
        0x12d98b22 -> :sswitch_2f
        0x1844c711 -> :sswitch_2e
        0x1e3e8044 -> :sswitch_2d
        0x2f5336ed -> :sswitch_2c
        0x2f54115e -> :sswitch_2b
        0x2f541849 -> :sswitch_2a
        0x31cf010e -> :sswitch_29
        0x36ad82f4 -> :sswitch_28
        0x391a0b61 -> :sswitch_27
        0x3f3728cd -> :sswitch_26
        0x448ec687 -> :sswitch_25
        0x46260f63 -> :sswitch_24
        0x4c505106 -> :sswitch_23
        0x4de67084 -> :sswitch_22
        0x506ac5a9 -> :sswitch_21
        0x5abad9cd -> :sswitch_20
        0x64d2e6e9 -> :sswitch_1f
        0x64d2eac5 -> :sswitch_1e
        0x65e4085b -> :sswitch_1d
        0x6f373556 -> :sswitch_1c
        0x719f1dcb -> :sswitch_1b
        0x75d9a0f0 -> :sswitch_1a
        0x7796d144 -> :sswitch_19
        0x785bcb26 -> :sswitch_18
        0x78fc0e50 -> :sswitch_17
        0x790521fb -> :sswitch_16
        0x7933207f -> :sswitch_15
        0x7a05a409 -> :sswitch_14
        0x7a0696bd -> :sswitch_13
        0x7a16dfe7 -> :sswitch_12
        0x7a1f0e95 -> :sswitch_11
    .end sparse-switch

    .line 2203
    :pswitch_data_2
    .packed-switch 0x0
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch
.end method

.method public static L2(Landroidx/media3/exoplayer/mediacodec/w;Landroidx/media3/common/m0;)I
    .locals 11

    .prologue
    .line 1
    const/4 v0, 0x4

    .line 2
    const-string v1, "video/hevc"

    .line 4
    const-string v2, "video/avc"

    .line 6
    const-string v3, "video/av01"

    .line 8
    const/4 v4, 0x1

    .line 9
    const/4 v5, 0x2

    .line 10
    iget v6, p1, Landroidx/media3/common/m0;->w:I

    .line 12
    iget v7, p1, Landroidx/media3/common/m0;->x:I

    .line 14
    const/4 v8, -0x1

    .line 15
    if-eq v6, v8, :cond_e

    .line 17
    if-ne v7, v8, :cond_0

    .line 19
    goto/16 :goto_5

    .line 21
    :cond_0
    iget-object v9, p1, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 23
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    const-string v10, "video/dolby-vision"

    .line 28
    invoke-virtual {v10, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    move-result v10

    .line 32
    if-eqz v10, :cond_4

    .line 34
    invoke-static {p1}, Landroidx/media3/common/util/m;->z(Landroidx/media3/common/m0;)Landroid/util/Pair;

    .line 37
    move-result-object p1

    .line 38
    if-eqz p1, :cond_3

    .line 40
    iget-object p1, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 42
    check-cast p1, Ljava/lang/Integer;

    .line 44
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 47
    move-result p1

    .line 48
    const/16 v9, 0x200

    .line 50
    if-eq p1, v9, :cond_2

    .line 52
    if-eq p1, v4, :cond_2

    .line 54
    if-ne p1, v5, :cond_1

    .line 56
    goto :goto_0

    .line 57
    :cond_1
    const/16 v9, 0x400

    .line 59
    if-ne p1, v9, :cond_3

    .line 61
    move-object v9, v3

    .line 62
    goto :goto_1

    .line 63
    :cond_2
    :goto_0
    move-object v9, v2

    .line 64
    goto :goto_1

    .line 65
    :cond_3
    move-object v9, v1

    .line 66
    :cond_4
    :goto_1
    invoke-virtual {v9}, Ljava/lang/String;->hashCode()I

    .line 69
    move-result p1

    .line 70
    sparse-switch p1, :sswitch_data_0

    .line 73
    :goto_2
    move v4, v8

    .line 74
    goto :goto_3

    .line 75
    :sswitch_0
    const-string p1, "video/x-vnd.on2.vp9"

    .line 77
    invoke-virtual {v9, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 80
    move-result p1

    .line 81
    if-nez p1, :cond_5

    .line 83
    goto :goto_2

    .line 84
    :cond_5
    const/4 v4, 0x6

    .line 85
    goto :goto_3

    .line 86
    :sswitch_1
    const-string p1, "video/x-vnd.on2.vp8"

    .line 88
    invoke-virtual {v9, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 91
    move-result p1

    .line 92
    if-nez p1, :cond_6

    .line 94
    goto :goto_2

    .line 95
    :cond_6
    const/4 v4, 0x5

    .line 96
    goto :goto_3

    .line 97
    :sswitch_2
    invoke-virtual {v9, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 100
    move-result p1

    .line 101
    if-nez p1, :cond_7

    .line 103
    goto :goto_2

    .line 104
    :cond_7
    move v4, v0

    .line 105
    goto :goto_3

    .line 106
    :sswitch_3
    const-string p1, "video/mp4v-es"

    .line 108
    invoke-virtual {v9, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 111
    move-result p1

    .line 112
    if-nez p1, :cond_8

    .line 114
    goto :goto_2

    .line 115
    :cond_8
    const/4 v4, 0x3

    .line 116
    goto :goto_3

    .line 117
    :sswitch_4
    invoke-virtual {v9, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 120
    move-result p1

    .line 121
    if-nez p1, :cond_9

    .line 123
    goto :goto_2

    .line 124
    :cond_9
    move v4, v5

    .line 125
    goto :goto_3

    .line 126
    :sswitch_5
    invoke-virtual {v9, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 129
    move-result p1

    .line 130
    if-nez p1, :cond_b

    .line 132
    goto :goto_2

    .line 133
    :sswitch_6
    const-string p1, "video/3gpp"

    .line 135
    invoke-virtual {v9, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 138
    move-result p1

    .line 139
    if-nez p1, :cond_a

    .line 141
    goto :goto_2

    .line 142
    :cond_a
    const/4 v4, 0x0

    .line 143
    :cond_b
    :goto_3
    packed-switch v4, :pswitch_data_0

    .line 146
    return v8

    .line 147
    :pswitch_0
    mul-int/2addr v6, v7

    .line 148
    invoke-static {v6, v0}, Landroidx/media3/exoplayer/video/k;->Q2(II)I

    .line 151
    move-result p0

    .line 152
    return p0

    .line 153
    :pswitch_1
    sget-object p1, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 155
    const-string v0, "BRAVIA 4K 2015"

    .line 157
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 160
    move-result v0

    .line 161
    if-nez v0, :cond_d

    .line 163
    const-string v0, "Amazon"

    .line 165
    sget-object v1, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 167
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 170
    move-result v0

    .line 171
    if-eqz v0, :cond_c

    .line 173
    const-string v0, "KFSOWI"

    .line 175
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 178
    move-result v0

    .line 179
    if-nez v0, :cond_d

    .line 181
    const-string v0, "AFTS"

    .line 183
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 186
    move-result p1

    .line 187
    if-eqz p1, :cond_c

    .line 189
    iget-boolean p0, p0, Landroidx/media3/exoplayer/mediacodec/w;->g:Z

    .line 191
    if-eqz p0, :cond_c

    .line 193
    goto :goto_4

    .line 194
    :cond_c
    const/16 p0, 0x10

    .line 196
    invoke-static {v6, p0}, Landroidx/media3/common/util/r1;->q(II)I

    .line 199
    move-result p1

    .line 200
    invoke-static {v7, p0}, Landroidx/media3/common/util/r1;->q(II)I

    .line 203
    move-result p0

    .line 204
    mul-int/2addr p0, p1

    .line 205
    mul-int/lit16 p0, p0, 0x100

    .line 207
    invoke-static {p0, v5}, Landroidx/media3/exoplayer/video/k;->Q2(II)I

    .line 210
    move-result p0

    .line 211
    return p0

    .line 212
    :cond_d
    :goto_4
    return v8

    .line 213
    :pswitch_2
    mul-int/2addr v6, v7

    .line 214
    invoke-static {v6, v5}, Landroidx/media3/exoplayer/video/k;->Q2(II)I

    .line 217
    move-result p0

    .line 218
    const/high16 p1, 0x200000

    .line 220
    invoke-static {p1, p0}, Ljava/lang/Math;->max(II)I

    .line 223
    move-result p0

    .line 224
    return p0

    .line 225
    :pswitch_3
    mul-int/2addr v6, v7

    .line 226
    invoke-static {v6, v5}, Landroidx/media3/exoplayer/video/k;->Q2(II)I

    .line 229
    move-result p0

    .line 230
    return p0

    .line 231
    :cond_e
    :goto_5
    return v8

    .line 70
    nop

    :sswitch_data_0
    .sparse-switch
        -0x63306f58 -> :sswitch_6
        -0x631b55f6 -> :sswitch_5
        -0x63185e82 -> :sswitch_4
        0x46cdc642 -> :sswitch_3
        0x4f62373a -> :sswitch_2
        0x5f50bed8 -> :sswitch_1
        0x5f50bed9 -> :sswitch_0
    .end sparse-switch

    .line 143
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_3
        :pswitch_1
        :pswitch_3
        :pswitch_0
    .end packed-switch
.end method

.method private static M2(Landroidx/media3/exoplayer/mediacodec/w;Landroidx/media3/common/m0;)Landroid/graphics/Point;
    .locals 13
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget v0, p1, Landroidx/media3/common/m0;->x:I

    .line 3
    iget v1, p1, Landroidx/media3/common/m0;->w:I

    .line 5
    const/4 v2, 0x0

    .line 6
    if-le v0, v1, :cond_0

    .line 8
    const/4 v3, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move v3, v2

    .line 11
    :goto_0
    if-eqz v3, :cond_1

    .line 13
    move v4, v0

    .line 14
    goto :goto_1

    .line 15
    :cond_1
    move v4, v1

    .line 16
    :goto_1
    if-eqz v3, :cond_2

    .line 18
    move v0, v1

    .line 19
    :cond_2
    int-to-float v1, v0

    .line 20
    int-to-float v5, v4

    .line 21
    div-float/2addr v1, v5

    .line 22
    sget-object v5, Landroidx/media3/exoplayer/video/k;->J4:[I

    .line 24
    array-length v6, v5

    .line 25
    :goto_2
    const/4 v7, 0x0

    .line 26
    if-ge v2, v6, :cond_7

    .line 28
    aget v8, v5, v2

    .line 30
    int-to-float v9, v8

    .line 31
    mul-float/2addr v9, v1

    .line 32
    float-to-int v9, v9

    .line 33
    if-le v8, v4, :cond_7

    .line 35
    if-gt v9, v0, :cond_3

    .line 37
    goto :goto_5

    .line 38
    :cond_3
    if-eqz v3, :cond_4

    .line 40
    move v7, v9

    .line 41
    goto :goto_3

    .line 42
    :cond_4
    move v7, v8

    .line 43
    :goto_3
    if-eqz v3, :cond_5

    .line 45
    goto :goto_4

    .line 46
    :cond_5
    move v8, v9

    .line 47
    :goto_4
    invoke-virtual {p0, v7, v8}, Landroidx/media3/exoplayer/mediacodec/w;->c(II)Landroid/graphics/Point;

    .line 50
    move-result-object v7

    .line 51
    iget v8, p1, Landroidx/media3/common/m0;->A:F

    .line 53
    if-eqz v7, :cond_6

    .line 55
    iget v9, v7, Landroid/graphics/Point;->x:I

    .line 57
    iget v10, v7, Landroid/graphics/Point;->y:I

    .line 59
    float-to-double v11, v8

    .line 60
    invoke-virtual {p0, v9, v10, v11, v12}, Landroidx/media3/exoplayer/mediacodec/w;->y(IID)Z

    .line 63
    move-result v8

    .line 64
    if-eqz v8, :cond_6

    .line 66
    return-object v7

    .line 67
    :cond_6
    add-int/lit8 v2, v2, 0x1

    .line 69
    goto :goto_2

    .line 70
    :cond_7
    :goto_5
    return-object v7
.end method

.method private static O2(Landroid/content/Context;Landroidx/media3/exoplayer/mediacodec/h0;Landroidx/media3/common/m0;ZZ)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroidx/media3/exoplayer/mediacodec/h0;",
            "Landroidx/media3/common/m0;",
            "ZZ)",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/mediacodec/w;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/mediacodec/MediaCodecUtil$DecoderQueryException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p2, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const-string v1, "video/dolby-vision"

    .line 12
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 18
    invoke-static {p0}, Landroidx/media3/exoplayer/video/k$c;->a(Landroid/content/Context;)Z

    .line 21
    move-result p0

    .line 22
    if-nez p0, :cond_1

    .line 24
    invoke-static {p1, p2, p3, p4}, Landroidx/media3/exoplayer/mediacodec/MediaCodecUtil;->k(Landroidx/media3/exoplayer/mediacodec/h0;Landroidx/media3/common/m0;ZZ)Ljava/util/List;

    .line 27
    move-result-object p0

    .line 28
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_1

    .line 34
    return-object p0

    .line 35
    :cond_1
    invoke-static {p1, p2, p3, p4}, Landroidx/media3/exoplayer/mediacodec/MediaCodecUtil;->q(Landroidx/media3/exoplayer/mediacodec/h0;Landroidx/media3/common/m0;ZZ)Ljava/util/List;

    .line 38
    move-result-object p0

    .line 39
    return-object p0
.end method

.method protected static P2(Landroidx/media3/exoplayer/mediacodec/w;Landroidx/media3/common/m0;)I
    .locals 3

    .prologue
    .line 1
    iget v0, p1, Landroidx/media3/common/m0;->q:I

    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_1

    .line 6
    iget-object p0, p1, Landroidx/media3/common/m0;->s:Ljava/util/List;

    .line 8
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 11
    move-result p0

    .line 12
    const/4 v0, 0x0

    .line 13
    move v1, v0

    .line 14
    :goto_0
    if-ge v0, p0, :cond_0

    .line 16
    iget-object v2, p1, Landroidx/media3/common/m0;->s:Ljava/util/List;

    .line 18
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    move-result-object v2

    .line 22
    check-cast v2, [B

    .line 24
    array-length v2, v2

    .line 25
    add-int/2addr v1, v2

    .line 26
    add-int/lit8 v0, v0, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget p0, p1, Landroidx/media3/common/m0;->q:I

    .line 31
    add-int/2addr p0, v1

    .line 32
    return p0

    .line 33
    :cond_1
    invoke-static {p0, p1}, Landroidx/media3/exoplayer/video/k;->L2(Landroidx/media3/exoplayer/mediacodec/w;Landroidx/media3/common/m0;)I

    .line 36
    move-result p0

    .line 37
    return p0
.end method

.method private static Q2(II)I
    .locals 0

    .prologue
    .line 1
    mul-int/lit8 p0, p0, 0x3

    .line 3
    mul-int/lit8 p1, p1, 0x2

    .line 5
    div-int/2addr p0, p1

    .line 6
    return p0
.end method

.method private T2(Landroidx/media3/exoplayer/mediacodec/w;)Landroid/view/Surface;
    .locals 2
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Landroidx/media3/exoplayer/video/VideoSink;->c()Landroid/view/Surface;

    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->b4:Landroid/view/Surface;

    .line 12
    if-eqz v0, :cond_1

    .line 14
    return-object v0

    .line 15
    :cond_1
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/video/k;->z3(Landroidx/media3/exoplayer/mediacodec/w;)Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_2

    .line 21
    const/4 p1, 0x0

    .line 22
    return-object p1

    .line 23
    :cond_2
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/video/k;->A3(Landroidx/media3/exoplayer/mediacodec/w;)Z

    .line 26
    move-result v0

    .line 27
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 30
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->c4:Landroidx/media3/exoplayer/video/PlaceholderSurface;

    .line 32
    if-eqz v0, :cond_3

    .line 34
    iget-boolean v0, v0, Landroidx/media3/exoplayer/video/PlaceholderSurface;->a:Z

    .line 36
    iget-boolean v1, p1, Landroidx/media3/exoplayer/mediacodec/w;->g:Z

    .line 38
    if-eq v0, v1, :cond_3

    .line 40
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/k;->l3()V

    .line 43
    :cond_3
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->c4:Landroidx/media3/exoplayer/video/PlaceholderSurface;

    .line 45
    if-nez v0, :cond_4

    .line 47
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->H3:Landroid/content/Context;

    .line 49
    iget-boolean p1, p1, Landroidx/media3/exoplayer/mediacodec/w;->g:Z

    .line 51
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/video/PlaceholderSurface;->c(Landroid/content/Context;Z)Landroidx/media3/exoplayer/video/PlaceholderSurface;

    .line 54
    move-result-object p1

    .line 55
    iput-object p1, p0, Landroidx/media3/exoplayer/video/k;->c4:Landroidx/media3/exoplayer/video/PlaceholderSurface;

    .line 57
    :cond_4
    iget-object p1, p0, Landroidx/media3/exoplayer/video/k;->c4:Landroidx/media3/exoplayer/video/PlaceholderSurface;

    .line 59
    return-object p1
.end method

.method private U2(Landroidx/media3/exoplayer/mediacodec/w;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    .line 3
    if-nez v0, :cond_2

    .line 5
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->b4:Landroid/view/Surface;

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-virtual {v0}, Landroid/view/Surface;->isValid()Z

    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_2

    .line 15
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/video/k;->z3(Landroidx/media3/exoplayer/mediacodec/w;)Z

    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_2

    .line 21
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/video/k;->A3(Landroidx/media3/exoplayer/mediacodec/w;)Z

    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_1

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/4 p1, 0x0

    .line 29
    return p1

    .line 30
    :cond_2
    :goto_0
    const/4 p1, 0x1

    .line 31
    return p1
.end method

.method private V2(Landroidx/media3/decoder/DecoderInputBuffer;)Z
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p1, Landroidx/media3/decoder/DecoderInputBuffer;->f:J

    .line 3
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->Z()J

    .line 6
    move-result-wide v2

    .line 7
    cmp-long p1, v0, v2

    .line 9
    if-gez p1, :cond_0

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

.method private W2(Landroidx/media3/decoder/DecoderInputBuffer;)Z
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->i()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-nez v0, :cond_3

    .line 8
    invoke-virtual {p1}, Landroidx/media3/decoder/a;->m()Z

    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-wide v2, p0, Landroidx/media3/exoplayer/video/k;->z4:J

    .line 17
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 22
    cmp-long v0, v2, v4

    .line 24
    if-nez v0, :cond_1

    .line 26
    return v1

    .line 27
    :cond_1
    iget-wide v2, p1, Landroidx/media3/decoder/DecoderInputBuffer;->f:J

    .line 29
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->g1()J

    .line 32
    move-result-wide v4

    .line 33
    sub-long/2addr v2, v4

    .line 34
    iget-wide v4, p0, Landroidx/media3/exoplayer/video/k;->z4:J

    .line 36
    sub-long/2addr v4, v2

    .line 37
    const-wide/32 v2, 0x186a0

    .line 40
    cmp-long p1, v4, v2

    .line 42
    if-gtz p1, :cond_2

    .line 44
    return v1

    .line 45
    :cond_2
    const/4 p1, 0x0

    .line 46
    return p1

    .line 47
    :cond_3
    :goto_0
    return v1
.end method

.method private Y2()V
    .locals 6

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/video/k;->i4:I

    .line 3
    if-lez v0, :cond_0

    .line 5
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->V()Landroidx/media3/common/util/k;

    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Landroidx/media3/common/util/k;->elapsedRealtime()J

    .line 12
    move-result-wide v0

    .line 13
    iget-wide v2, p0, Landroidx/media3/exoplayer/video/k;->h4:J

    .line 15
    sub-long v2, v0, v2

    .line 17
    iget-object v4, p0, Landroidx/media3/exoplayer/video/k;->J3:Landroidx/media3/exoplayer/video/r0$a;

    .line 19
    iget v5, p0, Landroidx/media3/exoplayer/video/k;->i4:I

    .line 21
    invoke-virtual {v4, v5, v2, v3}, Landroidx/media3/exoplayer/video/r0$a;->o(IJ)V

    .line 24
    const/4 v2, 0x0

    .line 25
    iput v2, p0, Landroidx/media3/exoplayer/video/k;->i4:I

    .line 27
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/k;->h4:J

    .line 29
    :cond_0
    return-void
.end method

.method private Z2()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->M3:Landroidx/media3/exoplayer/video/v;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/video/v;->h()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->b4:Landroid/view/Surface;

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/k;->h3()V

    .line 16
    :cond_0
    return-void
.end method

.method private a3()V
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/video/k;->p4:I

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v1, p0, Landroidx/media3/exoplayer/video/k;->J3:Landroidx/media3/exoplayer/video/r0$a;

    .line 7
    iget-wide v2, p0, Landroidx/media3/exoplayer/video/k;->o4:J

    .line 9
    invoke-virtual {v1, v2, v3, v0}, Landroidx/media3/exoplayer/video/r0$a;->s(JI)V

    .line 12
    const-wide/16 v0, 0x0

    .line 14
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/k;->o4:J

    .line 16
    const/4 v0, 0x0

    .line 17
    iput v0, p0, Landroidx/media3/exoplayer/video/k;->p4:I

    .line 19
    :cond_0
    return-void
.end method

.method private b3(Landroidx/media3/common/b5;)V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/common/b5;->h:Landroidx/media3/common/b5;

    .line 3
    invoke-virtual {p1, v0}, Landroidx/media3/common/b5;->equals(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->s4:Landroidx/media3/common/b5;

    .line 11
    invoke-virtual {p1, v0}, Landroidx/media3/common/b5;->equals(Ljava/lang/Object;)Z

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 17
    iput-object p1, p0, Landroidx/media3/exoplayer/video/k;->s4:Landroidx/media3/common/b5;

    .line 19
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->J3:Landroidx/media3/exoplayer/video/r0$a;

    .line 21
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/video/r0$a;->v(Landroidx/media3/common/b5;)V

    .line 24
    :cond_0
    return-void
.end method

.method private c3()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->b4:Landroid/view/Surface;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-boolean v1, p0, Landroidx/media3/exoplayer/video/k;->e4:Z

    .line 7
    if-eqz v1, :cond_0

    .line 9
    iget-object v1, p0, Landroidx/media3/exoplayer/video/k;->J3:Landroidx/media3/exoplayer/video/r0$a;

    .line 11
    invoke-virtual {v1, v0}, Landroidx/media3/exoplayer/video/r0$a;->r(Ljava/lang/Object;)V

    .line 14
    :cond_0
    return-void
.end method

.method private d3()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->s4:Landroidx/media3/common/b5;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v1, p0, Landroidx/media3/exoplayer/video/k;->J3:Landroidx/media3/exoplayer/video/r0$a;

    .line 7
    invoke-virtual {v1, v0}, Landroidx/media3/exoplayer/video/r0$a;->v(Landroidx/media3/common/b5;)V

    .line 10
    :cond_0
    return-void
.end method

.method private e3(Landroid/media/MediaFormat;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->H3:Landroid/content/Context;

    .line 7
    invoke-static {v0}, Landroidx/media3/common/util/r1;->q1(Landroid/content/Context;)Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 13
    const-string v0, "allow-frame-drop"

    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-virtual {p1, v0, v1}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 19
    :cond_0
    return-void
.end method

.method private f3()V
    .locals 4

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/video/k;->u4:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->S0()Landroidx/media3/exoplayer/mediacodec/u;

    .line 9
    move-result-object v0

    .line 10
    if-nez v0, :cond_1

    .line 12
    goto :goto_0

    .line 13
    :cond_1
    new-instance v1, Landroidx/media3/exoplayer/video/k$f;

    .line 15
    invoke-direct {v1, p0, v0}, Landroidx/media3/exoplayer/video/k$f;-><init>(Landroidx/media3/exoplayer/video/k;Landroidx/media3/exoplayer/mediacodec/u;)V

    .line 18
    iput-object v1, p0, Landroidx/media3/exoplayer/video/k;->w4:Landroidx/media3/exoplayer/video/k$f;

    .line 20
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 22
    const/16 v2, 0x21

    .line 24
    if-lt v1, v2, :cond_2

    .line 26
    new-instance v1, Landroid/os/Bundle;

    .line 28
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 31
    const-string v2, "tunnel-peek"

    .line 33
    const/4 v3, 0x1

    .line 34
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 37
    invoke-interface {v0, v1}, Landroidx/media3/exoplayer/mediacodec/u;->setParameters(Landroid/os/Bundle;)V

    .line 40
    :cond_2
    :goto_0
    return-void
.end method

.method private g3(JJLandroidx/media3/common/m0;)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->x4:Landroidx/media3/exoplayer/video/u;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Y0()Landroid/media/MediaFormat;

    .line 8
    move-result-object v6

    .line 9
    move-wide v1, p1

    .line 10
    move-wide v3, p3

    .line 11
    move-object v5, p5

    .line 12
    invoke-interface/range {v0 .. v6}, Landroidx/media3/exoplayer/video/u;->j(JJLandroidx/media3/common/m0;Landroid/media/MediaFormat;)V

    .line 15
    :cond_0
    return-void
.end method

.method private h3()V
    .locals 2
    .annotation runtime Lxc/m;
        value = {
            "displaySurface"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->J3:Landroidx/media3/exoplayer/video/r0$a;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/video/k;->b4:Landroid/view/Surface;

    .line 5
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/video/r0$a;->r(Ljava/lang/Object;)V

    .line 8
    const/4 v0, 0x1

    .line 9
    iput-boolean v0, p0, Landroidx/media3/exoplayer/video/k;->e4:Z

    .line 11
    return-void
.end method

.method private j3()V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Y1()V

    .line 4
    return-void
.end method

.method private k3(Landroidx/media3/exoplayer/mediacodec/u;IJLandroidx/media3/common/m0;)V
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->N3:Landroidx/media3/exoplayer/video/v$b;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/video/v$b;->g()J

    .line 6
    move-result-wide v4

    .line 7
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->N3:Landroidx/media3/exoplayer/video/v$b;

    .line 9
    invoke-virtual {v0}, Landroidx/media3/exoplayer/video/v$b;->f()J

    .line 12
    move-result-wide v8

    .line 13
    iget-wide v0, p0, Landroidx/media3/exoplayer/video/k;->q4:J

    .line 15
    cmp-long v0, v4, v0

    .line 17
    if-nez v0, :cond_0

    .line 19
    invoke-virtual {p0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/video/k;->B3(Landroidx/media3/exoplayer/mediacodec/u;IJ)V

    .line 22
    move-object v1, p0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move-object v1, p0

    .line 25
    move-wide v2, p3

    .line 26
    move-object v6, p5

    .line 27
    invoke-direct/range {v1 .. v6}, Landroidx/media3/exoplayer/video/k;->g3(JJLandroidx/media3/common/m0;)V

    .line 30
    move-wide v6, v4

    .line 31
    move-wide v4, v2

    .line 32
    move-object v2, p1

    .line 33
    move v3, p2

    .line 34
    invoke-virtual/range {v1 .. v7}, Landroidx/media3/exoplayer/video/k;->o3(Landroidx/media3/exoplayer/mediacodec/u;IJJ)V

    .line 37
    move-wide v4, v6

    .line 38
    :goto_0
    invoke-virtual {p0, v8, v9}, Landroidx/media3/exoplayer/video/k;->I3(J)V

    .line 41
    iput-wide v4, v1, Landroidx/media3/exoplayer/video/k;->q4:J

    .line 43
    return-void
.end method

.method private l3()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->c4:Landroidx/media3/exoplayer/video/PlaceholderSurface;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroidx/media3/exoplayer/video/PlaceholderSurface;->release()V

    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Landroidx/media3/exoplayer/video/k;->c4:Landroidx/media3/exoplayer/video/PlaceholderSurface;

    .line 11
    :cond_0
    return-void
.end method

.method private n3(Landroidx/media3/exoplayer/mediacodec/u;IJJ)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual/range {p0 .. p6}, Landroidx/media3/exoplayer/video/k;->o3(Landroidx/media3/exoplayer/mediacodec/u;IJJ)V

    .line 4
    return-void
.end method

.method private static p3(Landroidx/media3/exoplayer/mediacodec/u;[B)V
    .locals 2
    .annotation build Landroidx/annotation/x0;
        value = 0x1d
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 6
    const-string v1, "hdr10-plus-info"

    .line 8
    invoke-virtual {v0, v1, p1}, Landroid/os/Bundle;->putByteArray(Ljava/lang/String;[B)V

    .line 11
    invoke-interface {p0, v0}, Landroidx/media3/exoplayer/mediacodec/u;->setParameters(Landroid/os/Bundle;)V

    .line 14
    return-void
.end method

.method private q3(Ljava/lang/Object;)V
    .locals 5
    .param p1    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Landroid/view/Surface;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    check-cast p1, Landroid/view/Surface;

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-object p1, v1

    .line 10
    :goto_0
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->b4:Landroid/view/Surface;

    .line 12
    if-eq v0, p1, :cond_8

    .line 14
    iput-object p1, p0, Landroidx/media3/exoplayer/video/k;->b4:Landroid/view/Surface;

    .line 16
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    .line 18
    if-nez v0, :cond_1

    .line 20
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->M3:Landroidx/media3/exoplayer/video/v;

    .line 22
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/video/v;->p(Landroid/view/Surface;)V

    .line 25
    :cond_1
    const/4 v0, 0x0

    .line 26
    iput-boolean v0, p0, Landroidx/media3/exoplayer/video/k;->e4:Z

    .line 28
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->getState()I

    .line 31
    move-result v0

    .line 32
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->S0()Landroidx/media3/exoplayer/mediacodec/u;

    .line 35
    move-result-object v2

    .line 36
    if-eqz v2, :cond_3

    .line 38
    iget-object v3, p0, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    .line 40
    if-nez v3, :cond_3

    .line 42
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->U0()Landroidx/media3/exoplayer/mediacodec/w;

    .line 45
    move-result-object v3

    .line 46
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    invoke-direct {p0, v3}, Landroidx/media3/exoplayer/video/k;->U2(Landroidx/media3/exoplayer/mediacodec/w;)Z

    .line 52
    move-result v4

    .line 53
    if-eqz v4, :cond_2

    .line 55
    iget-boolean v4, p0, Landroidx/media3/exoplayer/video/k;->V3:Z

    .line 57
    if-nez v4, :cond_2

    .line 59
    invoke-direct {p0, v3}, Landroidx/media3/exoplayer/video/k;->T2(Landroidx/media3/exoplayer/mediacodec/w;)Landroid/view/Surface;

    .line 62
    move-result-object v3

    .line 63
    invoke-direct {p0, v2, v3}, Landroidx/media3/exoplayer/video/k;->r3(Landroidx/media3/exoplayer/mediacodec/u;Landroid/view/Surface;)V

    .line 66
    goto :goto_1

    .line 67
    :cond_2
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->O1()V

    .line 70
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->w1()V

    .line 73
    :cond_3
    :goto_1
    if-eqz p1, :cond_4

    .line 75
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/k;->d3()V

    .line 78
    goto :goto_2

    .line 79
    :cond_4
    iput-object v1, p0, Landroidx/media3/exoplayer/video/k;->s4:Landroidx/media3/common/b5;

    .line 81
    iget-object p1, p0, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    .line 83
    if-eqz p1, :cond_5

    .line 85
    invoke-interface {p1}, Landroidx/media3/exoplayer/video/VideoSink;->A()V

    .line 88
    :cond_5
    :goto_2
    const/4 p1, 0x2

    .line 89
    if-ne v0, p1, :cond_7

    .line 91
    iget-object p1, p0, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    .line 93
    const/4 v0, 0x1

    .line 94
    if-eqz p1, :cond_6

    .line 96
    invoke-interface {p1, v0}, Landroidx/media3/exoplayer/video/VideoSink;->C(Z)V

    .line 99
    goto :goto_3

    .line 100
    :cond_6
    iget-object p1, p0, Landroidx/media3/exoplayer/video/k;->M3:Landroidx/media3/exoplayer/video/v;

    .line 102
    invoke-virtual {p1, v0}, Landroidx/media3/exoplayer/video/v;->f(Z)V

    .line 105
    :cond_7
    :goto_3
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/k;->f3()V

    .line 108
    return-void

    .line 109
    :cond_8
    if-eqz p1, :cond_9

    .line 111
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/k;->d3()V

    .line 114
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/k;->c3()V

    .line 117
    :cond_9
    return-void
.end method

.method static synthetic r2(Landroidx/media3/exoplayer/video/k;)Landroidx/media3/exoplayer/h5$c;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->k1()Landroidx/media3/exoplayer/h5$c;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private r3(Landroidx/media3/exoplayer/mediacodec/u;Landroid/view/Surface;)V
    .locals 1
    .param p2    # Landroid/view/Surface;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-eqz p2, :cond_0

    .line 3
    invoke-virtual {p0, p1, p2}, Landroidx/media3/exoplayer/video/k;->s3(Landroidx/media3/exoplayer/mediacodec/u;Landroid/view/Surface;)V

    .line 6
    return-void

    .line 7
    :cond_0
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 9
    const/16 v0, 0x23

    .line 11
    if-lt p2, v0, :cond_1

    .line 13
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/video/k;->F2(Landroidx/media3/exoplayer/mediacodec/u;)V

    .line 16
    return-void

    .line 17
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 19
    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 22
    throw p1
.end method

.method static synthetic s2(Landroidx/media3/exoplayer/video/k;)Landroid/view/Surface;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/video/k;->b4:Landroid/view/Surface;

    .line 3
    return-object p0
.end method

.method static synthetic t2(Landroidx/media3/exoplayer/video/k;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/k;->h3()V

    .line 4
    return-void
.end method

.method static synthetic u2(Landroidx/media3/exoplayer/video/k;Ljava/lang/Throwable;Landroidx/media3/common/m0;I)Landroidx/media3/exoplayer/ExoPlaybackException;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3}, Landroidx/media3/exoplayer/b;->T(Ljava/lang/Throwable;Landroidx/media3/common/m0;I)Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private u3(Landroidx/media3/exoplayer/mediacodec/w;Landroidx/media3/common/m0;Landroidx/media3/common/m0;Z)Z
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/video/k;->g4:I

    .line 3
    const/high16 v1, -0x80000000

    .line 5
    const/4 v2, 0x0

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    return v2

    .line 9
    :cond_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 11
    const/16 v1, 0x1f

    .line 13
    if-ge v0, v1, :cond_4

    .line 15
    const/16 v1, 0x1e

    .line 17
    if-ne v0, v1, :cond_1

    .line 19
    sget-object v0, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 21
    const-string v1, "MiTV"

    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_1

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    iget v0, p2, Landroidx/media3/common/m0;->A:F

    .line 32
    const/high16 v1, -0x40800000    # -1.0f

    .line 34
    cmpl-float v3, v0, v1

    .line 36
    if-eqz v3, :cond_4

    .line 38
    iget v3, p3, Landroidx/media3/common/m0;->A:F

    .line 40
    cmpl-float v1, v3, v1

    .line 42
    if-nez v1, :cond_2

    .line 44
    goto :goto_0

    .line 45
    :cond_2
    iget-boolean p1, p1, Landroidx/media3/exoplayer/mediacodec/w;->g:Z

    .line 47
    if-eqz p1, :cond_3

    .line 49
    if-eqz p4, :cond_3

    .line 51
    return v2

    .line 52
    :cond_3
    invoke-static {v3, v0}, Ljava/lang/Math;->max(FF)F

    .line 55
    move-result p1

    .line 56
    iget p3, p3, Landroidx/media3/common/m0;->A:F

    .line 58
    iget p2, p2, Landroidx/media3/common/m0;->A:F

    .line 60
    invoke-static {p3, p2}, Ljava/lang/Math;->min(FF)F

    .line 63
    move-result p2

    .line 64
    div-float/2addr p1, p2

    .line 65
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 68
    move-result p2

    .line 69
    int-to-float p2, p2

    .line 70
    sub-float/2addr p1, p2

    .line 71
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 74
    move-result p1

    .line 75
    const p2, 0x3c23d70a    # 0.01f

    .line 78
    cmpl-float p1, p1, p2

    .line 80
    if-lez p1, :cond_4

    .line 82
    const/4 p1, 0x1

    .line 83
    return p1

    .line 84
    :cond_4
    :goto_0
    return v2
.end method

.method static synthetic v2(Landroidx/media3/exoplayer/video/k;Landroidx/media3/exoplayer/ExoPlaybackException;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Z1(Landroidx/media3/exoplayer/ExoPlaybackException;)V

    .line 4
    return-void
.end method

.method static w2(Landroidx/media3/exoplayer/video/k;Landroidx/media3/exoplayer/mediacodec/u;IJJ)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual/range {p0 .. p6}, Landroidx/media3/exoplayer/video/k;->o3(Landroidx/media3/exoplayer/mediacodec/u;IJJ)V

    .line 4
    return-void
.end method

.method static synthetic x2(Landroidx/media3/exoplayer/video/k;)Landroidx/media3/exoplayer/mediacodec/u;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->S0()Landroidx/media3/exoplayer/mediacodec/u;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static y2(Landroidx/media3/exoplayer/video/k;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Y1()V

    .line 4
    return-void
.end method

.method static synthetic z2(Landroidx/media3/exoplayer/video/k;Landroidx/media3/exoplayer/ExoPlaybackException;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Z1(Landroidx/media3/exoplayer/ExoPlaybackException;)V

    .line 4
    return-void
.end method


# virtual methods
.method protected A1(Ljava/lang/String;Landroidx/media3/exoplayer/mediacodec/u$a;JJ)V
    .locals 0

    .prologue
    .line 1
    move-object p2, p1

    .line 2
    iget-object p1, p0, Landroidx/media3/exoplayer/video/k;->J3:Landroidx/media3/exoplayer/video/r0$a;

    .line 4
    invoke-virtual/range {p1 .. p6}, Landroidx/media3/exoplayer/video/r0$a;->l(Ljava/lang/String;JJ)V

    .line 7
    invoke-virtual {p0, p2}, Landroidx/media3/exoplayer/video/k;->B2(Ljava/lang/String;)Z

    .line 10
    move-result p1

    .line 11
    iput-boolean p1, p0, Landroidx/media3/exoplayer/video/k;->V3:Z

    .line 13
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->U0()Landroidx/media3/exoplayer/mediacodec/w;

    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    invoke-virtual {p1}, Landroidx/media3/exoplayer/mediacodec/w;->t()Z

    .line 23
    move-result p1

    .line 24
    iput-boolean p1, p0, Landroidx/media3/exoplayer/video/k;->W3:Z

    .line 26
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/k;->f3()V

    .line 29
    return-void
.end method

.method protected A2(Landroidx/media3/exoplayer/video/VideoSink;ILandroidx/media3/common/m0;I)V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->a4:Ljava/util/List;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    :goto_0
    move-object v7, v0

    .line 6
    goto :goto_1

    .line 7
    :cond_0
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    .line 10
    move-result-object v0

    .line 11
    goto :goto_0

    .line 12
    :goto_1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->h1()J

    .line 15
    move-result-wide v4

    .line 16
    move-object v1, p1

    .line 17
    move v2, p2

    .line 18
    move-object v3, p3

    .line 19
    move v6, p4

    .line 20
    invoke-interface/range {v1 .. v7}, Landroidx/media3/exoplayer/video/VideoSink;->w(ILandroidx/media3/common/m0;JILjava/util/List;)V

    .line 23
    return-void
.end method

.method protected A3(Landroidx/media3/exoplayer/mediacodec/w;)Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/video/k;->u4:Z

    .line 3
    if-nez v0, :cond_1

    .line 5
    iget-object v0, p1, Landroidx/media3/exoplayer/mediacodec/w;->a:Ljava/lang/String;

    .line 7
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/video/k;->B2(Ljava/lang/String;)Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_1

    .line 13
    iget-boolean p1, p1, Landroidx/media3/exoplayer/mediacodec/w;->g:Z

    .line 15
    if-eqz p1, :cond_0

    .line 17
    iget-object p1, p0, Landroidx/media3/exoplayer/video/k;->H3:Landroid/content/Context;

    .line 19
    invoke-static {p1}, Landroidx/media3/exoplayer/video/PlaceholderSurface;->b(Landroid/content/Context;)Z

    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_1

    .line 25
    :cond_0
    const/4 p1, 0x1

    .line 26
    return p1

    .line 27
    :cond_1
    const/4 p1, 0x0

    .line 28
    return p1
.end method

.method protected B1(Landroidx/media3/exoplayer/c;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->J3:Landroidx/media3/exoplayer/video/r0$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/video/r0$a;->u(Landroidx/media3/exoplayer/c;)V

    .line 6
    return-void
.end method

.method protected B2(Ljava/lang/String;)Z
    .locals 1

    .prologue
    .line 1
    const-string v0, "OMX.google"

    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 9
    const/4 p1, 0x0

    .line 10
    return p1

    .line 11
    :cond_0
    const-class p1, Landroidx/media3/exoplayer/video/k;

    .line 13
    monitor-enter p1

    .line 14
    :try_start_0
    sget-boolean v0, Landroidx/media3/exoplayer/video/k;->S4:Z

    .line 16
    if-nez v0, :cond_1

    .line 18
    invoke-static {}, Landroidx/media3/exoplayer/video/k;->I2()Z

    .line 21
    move-result v0

    .line 22
    sput-boolean v0, Landroidx/media3/exoplayer/video/k;->T4:Z

    .line 24
    const/4 v0, 0x1

    .line 25
    sput-boolean v0, Landroidx/media3/exoplayer/video/k;->S4:Z

    .line 27
    goto :goto_0

    .line 28
    :catchall_0
    move-exception v0

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    :goto_0
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    sget-boolean p1, Landroidx/media3/exoplayer/video/k;->T4:Z

    .line 33
    return p1

    .line 34
    :goto_1
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 35
    throw v0
.end method

.method protected B3(Landroidx/media3/exoplayer/mediacodec/u;IJ)V
    .locals 0

    .prologue
    .line 1
    const-string p3, "skipVideoBuffer"

    .line 3
    invoke-static {p3}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 6
    const/4 p3, 0x0

    .line 7
    invoke-interface {p1, p2, p3}, Landroidx/media3/exoplayer/mediacodec/u;->releaseOutputBuffer(IZ)V

    .line 10
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 13
    iget-object p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->d3:Landroidx/media3/exoplayer/e;

    .line 15
    iget p2, p1, Landroidx/media3/exoplayer/e;->f:I

    .line 17
    add-int/lit8 p2, p2, 0x1

    .line 19
    iput p2, p1, Landroidx/media3/exoplayer/e;->f:I

    .line 21
    return-void
.end method

.method protected C1(Ljava/lang/String;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->J3:Landroidx/media3/exoplayer/video/r0$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/video/r0$a;->m(Ljava/lang/String;)V

    .line 6
    return-void
.end method

.method protected D1(Landroidx/media3/exoplayer/s3;)Landroidx/media3/exoplayer/f;
    .locals 2
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->D1(Landroidx/media3/exoplayer/s3;)Landroidx/media3/exoplayer/f;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/media3/exoplayer/video/k;->J3:Landroidx/media3/exoplayer/video/r0$a;

    .line 7
    iget-object p1, p1, Landroidx/media3/exoplayer/s3;->b:Landroidx/media3/common/m0;

    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-virtual {v1, p1, v0}, Landroidx/media3/exoplayer/video/r0$a;->q(Landroidx/media3/common/m0;Landroidx/media3/exoplayer/f;)V

    .line 15
    iget-object p1, p0, Landroidx/media3/exoplayer/video/k;->Q3:Landroidx/media3/exoplayer/video/w;

    .line 17
    if-eqz p1, :cond_0

    .line 19
    invoke-virtual {p1}, Landroidx/media3/exoplayer/video/w;->d()V

    .line 22
    :cond_0
    return-object v0
.end method

.method protected D2(Landroid/content/Context;Landroidx/media3/exoplayer/video/v;)Landroidx/media3/exoplayer/video/m;
    .locals 4

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/video/m$b;

    .line 3
    invoke-direct {v0, p1, p2}, Landroidx/media3/exoplayer/video/m$b;-><init>(Landroid/content/Context;Landroidx/media3/exoplayer/video/v;)V

    .line 6
    const/4 p1, 0x1

    .line 7
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/video/m$b;->k(Z)Landroidx/media3/exoplayer/video/m$b;

    .line 10
    iget-wide p1, p0, Landroidx/media3/exoplayer/video/k;->P3:J

    .line 12
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 17
    cmp-long v3, p1, v1

    .line 19
    if-eqz v3, :cond_0

    .line 21
    neg-long v1, p1

    .line 22
    :cond_0
    invoke-virtual {v0, v1, v2}, Landroidx/media3/exoplayer/video/m$b;->i(J)Landroidx/media3/exoplayer/video/m$b;

    .line 25
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->V()Landroidx/media3/common/util/k;

    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/video/m$b;->j(Landroidx/media3/common/util/k;)Landroidx/media3/exoplayer/video/m$b;

    .line 32
    invoke-virtual {v0}, Landroidx/media3/exoplayer/video/m$b;->h()Landroidx/media3/exoplayer/video/m;

    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method

.method protected E1(Landroidx/media3/common/m0;Landroid/media/MediaFormat;)V
    .locals 8
    .param p2    # Landroid/media/MediaFormat;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->S0()Landroidx/media3/exoplayer/mediacodec/u;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget v1, p0, Landroidx/media3/exoplayer/video/k;->f4:I

    .line 9
    invoke-interface {v0, v1}, Landroidx/media3/exoplayer/mediacodec/u;->i(I)V

    .line 12
    :cond_0
    iget-boolean v0, p0, Landroidx/media3/exoplayer/video/k;->u4:Z

    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v2, 0x1

    .line 16
    if-eqz v0, :cond_1

    .line 18
    iget p2, p1, Landroidx/media3/common/m0;->w:I

    .line 20
    iget v0, p1, Landroidx/media3/common/m0;->x:I

    .line 22
    goto :goto_3

    .line 23
    :cond_1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    const-string v0, "crop-right"

    .line 28
    invoke-virtual {p2, v0}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    .line 31
    move-result v3

    .line 32
    const-string v4, "crop-top"

    .line 34
    const-string v5, "crop-bottom"

    .line 36
    const-string v6, "crop-left"

    .line 38
    if-eqz v3, :cond_2

    .line 40
    invoke-virtual {p2, v6}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    .line 43
    move-result v3

    .line 44
    if-eqz v3, :cond_2

    .line 46
    invoke-virtual {p2, v5}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    .line 49
    move-result v3

    .line 50
    if-eqz v3, :cond_2

    .line 52
    invoke-virtual {p2, v4}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    .line 55
    move-result v3

    .line 56
    if-eqz v3, :cond_2

    .line 58
    move v3, v2

    .line 59
    goto :goto_0

    .line 60
    :cond_2
    move v3, v1

    .line 61
    :goto_0
    if-eqz v3, :cond_3

    .line 63
    invoke-virtual {p2, v0}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 66
    move-result v0

    .line 67
    invoke-virtual {p2, v6}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 70
    move-result v6

    .line 71
    sub-int/2addr v0, v6

    .line 72
    add-int/2addr v0, v2

    .line 73
    goto :goto_1

    .line 74
    :cond_3
    const-string v0, "width"

    .line 76
    invoke-virtual {p2, v0}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 79
    move-result v0

    .line 80
    :goto_1
    if-eqz v3, :cond_4

    .line 82
    invoke-virtual {p2, v5}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 85
    move-result v3

    .line 86
    invoke-virtual {p2, v4}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 89
    move-result p2

    .line 90
    sub-int/2addr v3, p2

    .line 91
    add-int/2addr v3, v2

    .line 92
    move p2, v3

    .line 93
    goto :goto_2

    .line 94
    :cond_4
    const-string v3, "height"

    .line 96
    invoke-virtual {p2, v3}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 99
    move-result p2

    .line 100
    :goto_2
    move v7, v0

    .line 101
    move v0, p2

    .line 102
    move p2, v7

    .line 103
    :goto_3
    iget v3, p1, Landroidx/media3/common/m0;->C:F

    .line 105
    iget v4, p1, Landroidx/media3/common/m0;->B:I

    .line 107
    const/16 v5, 0x5a

    .line 109
    if-eq v4, v5, :cond_5

    .line 111
    const/16 v5, 0x10e

    .line 113
    if-ne v4, v5, :cond_6

    .line 115
    :cond_5
    const/high16 v4, 0x3f800000    # 1.0f

    .line 117
    div-float v3, v4, v3

    .line 119
    move v7, v0

    .line 120
    move v0, p2

    .line 121
    move p2, v7

    .line 122
    :cond_6
    new-instance v4, Landroidx/media3/common/b5;

    .line 124
    invoke-direct {v4, p2, v0, v3}, Landroidx/media3/common/b5;-><init>(IIF)V

    .line 127
    iput-object v4, p0, Landroidx/media3/exoplayer/video/k;->r4:Landroidx/media3/common/b5;

    .line 129
    iget-object v4, p0, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    .line 131
    if-eqz v4, :cond_7

    .line 133
    iget-boolean v5, p0, Landroidx/media3/exoplayer/video/k;->A4:Z

    .line 135
    if-eqz v5, :cond_7

    .line 137
    invoke-virtual {p1}, Landroidx/media3/common/m0;->b()Landroidx/media3/common/m0$b;

    .line 140
    move-result-object p1

    .line 141
    invoke-virtual {p1, p2}, Landroidx/media3/common/m0$b;->H0(I)Landroidx/media3/common/m0$b;

    .line 144
    invoke-virtual {p1, v0}, Landroidx/media3/common/m0$b;->i0(I)Landroidx/media3/common/m0$b;

    .line 147
    invoke-virtual {p1, v3}, Landroidx/media3/common/m0$b;->v0(F)Landroidx/media3/common/m0$b;

    .line 150
    invoke-virtual {p1}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 153
    move-result-object p1

    .line 154
    iget p2, p0, Landroidx/media3/exoplayer/video/k;->Z3:I

    .line 156
    invoke-virtual {p0, v4, v2, p1, p2}, Landroidx/media3/exoplayer/video/k;->A2(Landroidx/media3/exoplayer/video/VideoSink;ILandroidx/media3/common/m0;I)V

    .line 159
    const/4 p1, 0x2

    .line 160
    iput p1, p0, Landroidx/media3/exoplayer/video/k;->Z3:I

    .line 162
    goto :goto_4

    .line 163
    :cond_7
    iget-object p2, p0, Landroidx/media3/exoplayer/video/k;->M3:Landroidx/media3/exoplayer/video/v;

    .line 165
    iget p1, p1, Landroidx/media3/common/m0;->A:F

    .line 167
    invoke-virtual {p2, p1}, Landroidx/media3/exoplayer/video/v;->o(F)V

    .line 170
    :goto_4
    iput-boolean v1, p0, Landroidx/media3/exoplayer/video/k;->A4:Z

    .line 172
    return-void
.end method

.method public F()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    .line 3
    if-eqz v0, :cond_2

    .line 5
    iget v1, p0, Landroidx/media3/exoplayer/video/k;->Z3:I

    .line 7
    if-eqz v1, :cond_1

    .line 9
    const/4 v2, 0x1

    .line 10
    if-ne v1, v2, :cond_0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-interface {v0}, Landroidx/media3/exoplayer/video/VideoSink;->n()V

    .line 16
    return-void

    .line 17
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 18
    iput v0, p0, Landroidx/media3/exoplayer/video/k;->Z3:I

    .line 20
    return-void

    .line 21
    :cond_2
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->M3:Landroidx/media3/exoplayer/video/v;

    .line 23
    invoke-virtual {v0}, Landroidx/media3/exoplayer/video/v;->a()V

    .line 26
    return-void
.end method

.method protected F0(Ljava/lang/Throwable;Landroidx/media3/exoplayer/mediacodec/w;)Landroidx/media3/exoplayer/mediacodec/MediaCodecDecoderException;
    .locals 2
    .param p2    # Landroidx/media3/exoplayer/mediacodec/w;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/video/MediaCodecVideoDecoderException;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/video/k;->b4:Landroid/view/Surface;

    .line 5
    invoke-direct {v0, p1, p2, v1}, Landroidx/media3/exoplayer/video/MediaCodecVideoDecoderException;-><init>(Ljava/lang/Throwable;Landroidx/media3/exoplayer/mediacodec/w;Landroid/view/Surface;)V

    .line 8
    return-object v0
.end method

.method protected F2(Landroidx/media3/exoplayer/mediacodec/u;)V
    .locals 0
    .annotation build Landroidx/annotation/x0;
        value = 0x23
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/media3/exoplayer/mediacodec/u;->j()V

    .line 4
    return-void
.end method

.method protected F3(II)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->d3:Landroidx/media3/exoplayer/e;

    .line 3
    iget v1, v0, Landroidx/media3/exoplayer/e;->h:I

    .line 5
    add-int/2addr v1, p1

    .line 6
    iput v1, v0, Landroidx/media3/exoplayer/e;->h:I

    .line 8
    add-int/2addr p1, p2

    .line 9
    iget p2, v0, Landroidx/media3/exoplayer/e;->g:I

    .line 11
    add-int/2addr p2, p1

    .line 12
    iput p2, v0, Landroidx/media3/exoplayer/e;->g:I

    .line 14
    iget p2, p0, Landroidx/media3/exoplayer/video/k;->i4:I

    .line 16
    add-int/2addr p2, p1

    .line 17
    iput p2, p0, Landroidx/media3/exoplayer/video/k;->i4:I

    .line 19
    iget p2, p0, Landroidx/media3/exoplayer/video/k;->j4:I

    .line 21
    add-int/2addr p2, p1

    .line 22
    iput p2, p0, Landroidx/media3/exoplayer/video/k;->j4:I

    .line 24
    iget p1, v0, Landroidx/media3/exoplayer/e;->i:I

    .line 26
    invoke-static {p2, p1}, Ljava/lang/Math;->max(II)I

    .line 29
    move-result p1

    .line 30
    iput p1, v0, Landroidx/media3/exoplayer/e;->i:I

    .line 32
    iget p1, p0, Landroidx/media3/exoplayer/video/k;->K3:I

    .line 34
    if-lez p1, :cond_0

    .line 36
    iget p2, p0, Landroidx/media3/exoplayer/video/k;->i4:I

    .line 38
    if-lt p2, p1, :cond_0

    .line 40
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/k;->Y2()V

    .line 43
    :cond_0
    return-void
.end method

.method protected G1(J)V
    .locals 0
    .annotation build Landroidx/annotation/i;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->G1(J)V

    .line 4
    iget-boolean p1, p0, Landroidx/media3/exoplayer/video/k;->u4:Z

    .line 6
    if-nez p1, :cond_0

    .line 8
    iget p1, p0, Landroidx/media3/exoplayer/video/k;->k4:I

    .line 10
    add-int/lit8 p1, p1, -0x1

    .line 12
    iput p1, p0, Landroidx/media3/exoplayer/video/k;->k4:I

    .line 14
    :cond_0
    return-void
.end method

.method protected H1()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-interface {v0}, Landroidx/media3/exoplayer/video/VideoSink;->l()V

    .line 8
    iget-wide v0, p0, Landroidx/media3/exoplayer/video/k;->y4:J

    .line 10
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 15
    cmp-long v0, v0, v2

    .line 17
    if-nez v0, :cond_0

    .line 19
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->h1()J

    .line 22
    move-result-wide v0

    .line 23
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/k;->y4:J

    .line 25
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    .line 27
    invoke-virtual {p0}, Landroidx/media3/exoplayer/video/k;->K2()J

    .line 30
    move-result-wide v1

    .line 31
    invoke-interface {v0, v1, v2}, Landroidx/media3/exoplayer/video/VideoSink;->y(J)V

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->M3:Landroidx/media3/exoplayer/video/v;

    .line 37
    const/4 v1, 0x2

    .line 38
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/video/v;->k(I)V

    .line 41
    :goto_0
    const/4 v0, 0x1

    .line 42
    iput-boolean v0, p0, Landroidx/media3/exoplayer/video/k;->A4:Z

    .line 44
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/k;->f3()V

    .line 47
    return-void
.end method

.method protected H2(Landroidx/media3/exoplayer/mediacodec/u;IJ)V
    .locals 0

    .prologue
    .line 1
    const-string p3, "dropVideoBuffer"

    .line 3
    invoke-static {p3}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 6
    const/4 p3, 0x0

    .line 7
    invoke-interface {p1, p2, p3}, Landroidx/media3/exoplayer/mediacodec/u;->releaseOutputBuffer(IZ)V

    .line 10
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 13
    const/4 p1, 0x1

    .line 14
    invoke-virtual {p0, p3, p1}, Landroidx/media3/exoplayer/video/k;->F3(II)V

    .line 17
    return-void
.end method

.method protected I1(Landroidx/media3/decoder/DecoderInputBuffer;)V
    .locals 2
    .annotation build Landroidx/annotation/i;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->O3:Landroidx/media3/exoplayer/video/a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->U0()Landroidx/media3/exoplayer/mediacodec/w;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    iget-object v0, v0, Landroidx/media3/exoplayer/mediacodec/w;->b:Ljava/lang/String;

    .line 14
    const-string v1, "video/av01"

    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 22
    invoke-virtual {p1}, Landroidx/media3/decoder/a;->l()Z

    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_0

    .line 28
    iget-object v0, p1, Landroidx/media3/decoder/DecoderInputBuffer;->d:Ljava/nio/ByteBuffer;

    .line 30
    if-eqz v0, :cond_0

    .line 32
    iget-object v1, p0, Landroidx/media3/exoplayer/video/k;->O3:Landroidx/media3/exoplayer/video/a;

    .line 34
    invoke-virtual {v1, v0}, Landroidx/media3/exoplayer/video/a;->c(Ljava/nio/ByteBuffer;)V

    .line 37
    :cond_0
    const/4 v0, 0x0

    .line 38
    iput v0, p0, Landroidx/media3/exoplayer/video/k;->B4:I

    .line 40
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/video/k;->T0(Landroidx/media3/decoder/DecoderInputBuffer;)I

    .line 43
    move-result p1

    .line 44
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 46
    const/16 v1, 0x22

    .line 48
    if-lt v0, v1, :cond_1

    .line 50
    and-int/lit8 p1, p1, 0x20

    .line 52
    if-nez p1, :cond_2

    .line 54
    :cond_1
    iget-boolean p1, p0, Landroidx/media3/exoplayer/video/k;->u4:Z

    .line 56
    if-nez p1, :cond_2

    .line 58
    iget p1, p0, Landroidx/media3/exoplayer/video/k;->k4:I

    .line 60
    add-int/lit8 p1, p1, 0x1

    .line 62
    iput p1, p0, Landroidx/media3/exoplayer/video/k;->k4:I

    .line 64
    :cond_2
    return-void
.end method

.method protected I3(J)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->d3:Landroidx/media3/exoplayer/e;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/e;->a(J)V

    .line 6
    iget-wide v0, p0, Landroidx/media3/exoplayer/video/k;->o4:J

    .line 8
    add-long/2addr v0, p1

    .line 9
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/k;->o4:J

    .line 11
    iget p1, p0, Landroidx/media3/exoplayer/video/k;->p4:I

    .line 13
    add-int/lit8 p1, p1, 0x1

    .line 15
    iput p1, p0, Landroidx/media3/exoplayer/video/k;->p4:I

    .line 17
    return-void
.end method

.method protected J2()V
    .locals 1
    .annotation build Landroidx/media3/common/util/u;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->M3:Landroidx/media3/exoplayer/video/v;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/video/v;->c()V

    .line 6
    return-void
.end method

.method protected K1(JJLandroidx/media3/exoplayer/mediacodec/u;Ljava/nio/ByteBuffer;IIIJZZLandroidx/media3/common/m0;)Z
    .locals 18
    .param p5    # Landroidx/media3/exoplayer/mediacodec/u;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p6    # Ljava/nio/ByteBuffer;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move-object/from16 v2, p5

    .line 5
    move/from16 v3, p7

    .line 7
    move-wide/from16 v6, p10

    .line 9
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-virtual {v1}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->g1()J

    .line 15
    move-result-wide v4

    .line 16
    sub-long v4, v6, v4

    .line 18
    invoke-direct {v1, v6, v7}, Landroidx/media3/exoplayer/video/k;->G3(J)V

    .line 21
    iget-object v8, v1, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    .line 23
    const/4 v12, 0x1

    .line 24
    if-eqz v8, :cond_1

    .line 26
    if-eqz p12, :cond_0

    .line 28
    if-nez p13, :cond_0

    .line 30
    invoke-virtual {v1, v2, v3, v4, v5}, Landroidx/media3/exoplayer/video/k;->B3(Landroidx/media3/exoplayer/mediacodec/u;IJ)V

    .line 33
    return v12

    .line 34
    :cond_0
    new-instance v0, Landroidx/media3/exoplayer/video/k$b;

    .line 36
    invoke-direct/range {v0 .. v5}, Landroidx/media3/exoplayer/video/k$b;-><init>(Landroidx/media3/exoplayer/video/k;Landroidx/media3/exoplayer/mediacodec/u;IJ)V

    .line 39
    move-object v13, v1

    .line 40
    invoke-interface {v8, v6, v7, v0}, Landroidx/media3/exoplayer/video/VideoSink;->x(JLandroidx/media3/exoplayer/video/VideoSink$d;)Z

    .line 43
    move-result v0

    .line 44
    return v0

    .line 45
    :cond_1
    move-object v13, v1

    .line 46
    move-object v14, v2

    .line 47
    move v15, v3

    .line 48
    iget-object v0, v13, Landroidx/media3/exoplayer/video/k;->M3:Landroidx/media3/exoplayer/video/v;

    .line 50
    invoke-virtual {v13}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->h1()J

    .line 53
    move-result-wide v7

    .line 54
    iget-object v11, v13, Landroidx/media3/exoplayer/video/k;->N3:Landroidx/media3/exoplayer/video/v$b;

    .line 56
    move-wide/from16 v1, p10

    .line 58
    move/from16 v9, p12

    .line 60
    move/from16 v10, p13

    .line 62
    move-wide/from16 v16, v4

    .line 64
    move-wide/from16 v3, p1

    .line 66
    move-wide/from16 v5, p3

    .line 68
    invoke-virtual/range {v0 .. v11}, Landroidx/media3/exoplayer/video/v;->d(JJJJZZLandroidx/media3/exoplayer/video/v$b;)I

    .line 71
    move-result v0

    .line 72
    iget-object v3, v13, Landroidx/media3/exoplayer/video/k;->Q3:Landroidx/media3/exoplayer/video/w;

    .line 74
    const/4 v4, 0x4

    .line 75
    const/4 v5, 0x5

    .line 76
    if-eqz v3, :cond_2

    .line 78
    if-eq v0, v5, :cond_2

    .line 80
    if-eq v0, v4, :cond_2

    .line 82
    iget-object v6, v13, Landroidx/media3/exoplayer/video/k;->N3:Landroidx/media3/exoplayer/video/v$b;

    .line 84
    invoke-virtual {v6}, Landroidx/media3/exoplayer/video/v$b;->f()J

    .line 87
    move-result-wide v6

    .line 88
    invoke-virtual {v3, v1, v2, v6, v7}, Landroidx/media3/exoplayer/video/w;->b(JJ)V

    .line 91
    :cond_2
    if-ne v0, v5, :cond_3

    .line 93
    goto :goto_0

    .line 94
    :cond_3
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 99
    :goto_0
    iput-wide v1, v13, Landroidx/media3/exoplayer/video/k;->C4:J

    .line 101
    if-eqz v0, :cond_9

    .line 103
    if-eq v0, v12, :cond_8

    .line 105
    const/4 v1, 0x2

    .line 106
    if-eq v0, v1, :cond_7

    .line 108
    const/4 v1, 0x3

    .line 109
    if-eq v0, v1, :cond_6

    .line 111
    if-eq v0, v4, :cond_5

    .line 113
    if-ne v0, v5, :cond_4

    .line 115
    goto :goto_1

    .line 116
    :cond_4
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 118
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 121
    move-result-object v0

    .line 122
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 125
    throw v1

    .line 126
    :cond_5
    :goto_1
    const/4 v0, 0x0

    .line 127
    return v0

    .line 128
    :cond_6
    move-wide/from16 v4, v16

    .line 130
    invoke-virtual {v13, v14, v15, v4, v5}, Landroidx/media3/exoplayer/video/k;->B3(Landroidx/media3/exoplayer/mediacodec/u;IJ)V

    .line 133
    iget-object v0, v13, Landroidx/media3/exoplayer/video/k;->N3:Landroidx/media3/exoplayer/video/v$b;

    .line 135
    invoke-virtual {v0}, Landroidx/media3/exoplayer/video/v$b;->f()J

    .line 138
    move-result-wide v0

    .line 139
    invoke-virtual {v13, v0, v1}, Landroidx/media3/exoplayer/video/k;->I3(J)V

    .line 142
    return v12

    .line 143
    :cond_7
    move-wide/from16 v4, v16

    .line 145
    invoke-virtual {v13, v14, v15, v4, v5}, Landroidx/media3/exoplayer/video/k;->H2(Landroidx/media3/exoplayer/mediacodec/u;IJ)V

    .line 148
    iget-object v0, v13, Landroidx/media3/exoplayer/video/k;->N3:Landroidx/media3/exoplayer/video/v$b;

    .line 150
    invoke-virtual {v0}, Landroidx/media3/exoplayer/video/v$b;->f()J

    .line 153
    move-result-wide v0

    .line 154
    invoke-virtual {v13, v0, v1}, Landroidx/media3/exoplayer/video/k;->I3(J)V

    .line 157
    return v12

    .line 158
    :cond_8
    move-object/from16 p13, p14

    .line 160
    move-object/from16 p8, v13

    .line 162
    move-object/from16 p9, v14

    .line 164
    move/from16 p10, v15

    .line 166
    move-wide/from16 p11, v16

    .line 168
    invoke-direct/range {p8 .. p13}, Landroidx/media3/exoplayer/video/k;->k3(Landroidx/media3/exoplayer/mediacodec/u;IJLandroidx/media3/common/m0;)V

    .line 171
    return v12

    .line 172
    :cond_9
    move-wide/from16 v4, v16

    .line 174
    invoke-virtual/range {p0 .. p0}, Landroidx/media3/exoplayer/b;->V()Landroidx/media3/common/util/k;

    .line 177
    move-result-object v0

    .line 178
    invoke-interface {v0}, Landroidx/media3/common/util/k;->nanoTime()J

    .line 181
    move-result-wide v0

    .line 182
    move-object/from16 p8, p0

    .line 184
    move-object/from16 p13, p14

    .line 186
    move-wide/from16 p11, v0

    .line 188
    move-wide/from16 p9, v4

    .line 190
    invoke-direct/range {p8 .. p13}, Landroidx/media3/exoplayer/video/k;->g3(JJLandroidx/media3/common/m0;)V

    .line 193
    move-wide/from16 p13, p11

    .line 195
    move-wide/from16 p11, p9

    .line 197
    move-object/from16 p9, p5

    .line 199
    move/from16 p10, p7

    .line 201
    invoke-virtual/range {p8 .. p14}, Landroidx/media3/exoplayer/video/k;->o3(Landroidx/media3/exoplayer/mediacodec/u;IJJ)V

    .line 204
    move-object/from16 v1, p8

    .line 206
    iget-object v0, v1, Landroidx/media3/exoplayer/video/k;->N3:Landroidx/media3/exoplayer/video/v$b;

    .line 208
    invoke-virtual {v0}, Landroidx/media3/exoplayer/video/v$b;->f()J

    .line 211
    move-result-wide v2

    .line 212
    invoke-virtual {v1, v2, v3}, Landroidx/media3/exoplayer/video/k;->I3(J)V

    .line 215
    return v12
.end method

.method protected K2()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/video/k;->y4:J

    .line 3
    neg-long v0, v0

    .line 4
    return-wide v0
.end method

.method public L(J)Z
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->b1()J

    .line 4
    move-result-wide v0

    .line 5
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 10
    cmp-long v0, v0, v2

    .line 12
    if-nez v0, :cond_0

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    iget-wide v0, p0, Landroidx/media3/exoplayer/video/k;->m4:J

    .line 17
    cmp-long v0, p1, v0

    .line 19
    if-gez v0, :cond_1

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->e1()J

    .line 25
    move-result-wide v0

    .line 26
    cmp-long v2, v0, v2

    .line 28
    if-nez v2, :cond_2

    .line 30
    goto :goto_0

    .line 31
    :cond_2
    cmp-long p1, p1, v0

    .line 33
    if-lez p1, :cond_3

    .line 35
    :goto_0
    const/4 p1, 0x1

    .line 36
    return p1

    .line 37
    :cond_3
    :goto_1
    const/4 p1, 0x0

    .line 38
    return p1
.end method

.method public M(JJJZZ)Z
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-boolean v0, p0, Landroidx/media3/exoplayer/video/k;->I3:Z

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-virtual {p0}, Landroidx/media3/exoplayer/video/k;->K2()J

    .line 12
    move-result-wide v0

    .line 13
    sub-long/2addr p3, v0

    .line 14
    :cond_0
    move-object v0, p0

    .line 15
    move-wide v1, p1

    .line 16
    move-wide v3, p5

    .line 17
    move v5, p7

    .line 18
    invoke-virtual/range {v0 .. v5}, Landroidx/media3/exoplayer/video/k;->v3(JJZ)Z

    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_1

    .line 24
    invoke-virtual {p0, p3, p4, p8}, Landroidx/media3/exoplayer/video/k;->X2(JZ)Z

    .line 27
    move-result p1

    .line 28
    if-eqz p1, :cond_1

    .line 30
    const/4 p1, 0x1

    .line 31
    return p1

    .line 32
    :cond_1
    const/4 p1, 0x0

    .line 33
    return p1
.end method

.method protected N2(Landroidx/media3/exoplayer/mediacodec/w;Landroidx/media3/common/m0;[Landroidx/media3/common/m0;)Landroidx/media3/exoplayer/video/k$e;
    .locals 12

    .prologue
    .line 1
    iget v0, p2, Landroidx/media3/common/m0;->w:I

    .line 3
    iget v1, p2, Landroidx/media3/common/m0;->x:I

    .line 5
    invoke-static {p1, p2}, Landroidx/media3/exoplayer/video/k;->P2(Landroidx/media3/exoplayer/mediacodec/w;Landroidx/media3/common/m0;)I

    .line 8
    move-result v2

    .line 9
    array-length v3, p3

    .line 10
    const/4 v4, -0x1

    .line 11
    const/4 v5, 0x1

    .line 12
    if-ne v3, v5, :cond_1

    .line 14
    if-eq v2, v4, :cond_0

    .line 16
    invoke-static {p1, p2}, Landroidx/media3/exoplayer/video/k;->L2(Landroidx/media3/exoplayer/mediacodec/w;Landroidx/media3/common/m0;)I

    .line 19
    move-result p1

    .line 20
    if-eq p1, v4, :cond_0

    .line 22
    int-to-float p2, v2

    .line 23
    const/high16 p3, 0x3fc00000    # 1.5f

    .line 25
    mul-float/2addr p2, p3

    .line 26
    float-to-int p2, p2

    .line 27
    invoke-static {p2, p1}, Ljava/lang/Math;->min(II)I

    .line 30
    move-result v2

    .line 31
    :cond_0
    new-instance p1, Landroidx/media3/exoplayer/video/k$e;

    .line 33
    invoke-direct {p1, v0, v1, v2}, Landroidx/media3/exoplayer/video/k$e;-><init>(III)V

    .line 36
    return-object p1

    .line 37
    :cond_1
    array-length v3, p3

    .line 38
    const/4 v6, 0x0

    .line 39
    move v7, v6

    .line 40
    move v8, v7

    .line 41
    :goto_0
    if-ge v7, v3, :cond_6

    .line 43
    aget-object v9, p3, v7

    .line 45
    iget-object v10, p2, Landroidx/media3/common/m0;->F:Landroidx/media3/common/a0;

    .line 47
    if-eqz v10, :cond_2

    .line 49
    iget-object v10, v9, Landroidx/media3/common/m0;->F:Landroidx/media3/common/a0;

    .line 51
    if-nez v10, :cond_2

    .line 53
    invoke-virtual {v9}, Landroidx/media3/common/m0;->b()Landroidx/media3/common/m0$b;

    .line 56
    move-result-object v9

    .line 57
    iget-object v10, p2, Landroidx/media3/common/m0;->F:Landroidx/media3/common/a0;

    .line 59
    invoke-virtual {v9, v10}, Landroidx/media3/common/m0$b;->W(Landroidx/media3/common/a0;)Landroidx/media3/common/m0$b;

    .line 62
    invoke-virtual {v9}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 65
    move-result-object v9

    .line 66
    :cond_2
    invoke-virtual {p1, p2, v9}, Landroidx/media3/exoplayer/mediacodec/w;->e(Landroidx/media3/common/m0;Landroidx/media3/common/m0;)Landroidx/media3/exoplayer/f;

    .line 69
    move-result-object v10

    .line 70
    iget v10, v10, Landroidx/media3/exoplayer/f;->d:I

    .line 72
    if-eqz v10, :cond_5

    .line 74
    iget v10, v9, Landroidx/media3/common/m0;->w:I

    .line 76
    if-eq v10, v4, :cond_4

    .line 78
    iget v11, v9, Landroidx/media3/common/m0;->x:I

    .line 80
    if-ne v11, v4, :cond_3

    .line 82
    goto :goto_1

    .line 83
    :cond_3
    move v11, v6

    .line 84
    goto :goto_2

    .line 85
    :cond_4
    :goto_1
    move v11, v5

    .line 86
    :goto_2
    or-int/2addr v8, v11

    .line 87
    invoke-static {v0, v10}, Ljava/lang/Math;->max(II)I

    .line 90
    move-result v0

    .line 91
    iget v10, v9, Landroidx/media3/common/m0;->x:I

    .line 93
    invoke-static {v1, v10}, Ljava/lang/Math;->max(II)I

    .line 96
    move-result v1

    .line 97
    invoke-static {p1, v9}, Landroidx/media3/exoplayer/video/k;->P2(Landroidx/media3/exoplayer/mediacodec/w;Landroidx/media3/common/m0;)I

    .line 100
    move-result v9

    .line 101
    invoke-static {v2, v9}, Ljava/lang/Math;->max(II)I

    .line 104
    move-result v2

    .line 105
    :cond_5
    add-int/lit8 v7, v7, 0x1

    .line 107
    goto :goto_0

    .line 108
    :cond_6
    if-eqz v8, :cond_7

    .line 110
    new-instance p3, Ljava/lang/StringBuilder;

    .line 112
    const-string v3, "Resolutions unknown. Codec max resolution: "

    .line 114
    invoke-direct {p3, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 117
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 120
    const-string v3, "x"

    .line 122
    invoke-virtual {p3, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 125
    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 128
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 131
    move-result-object p3

    .line 132
    const-string v4, "MediaCodecVideoRenderer"

    .line 134
    invoke-static {v4, p3}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 137
    invoke-static {p1, p2}, Landroidx/media3/exoplayer/video/k;->M2(Landroidx/media3/exoplayer/mediacodec/w;Landroidx/media3/common/m0;)Landroid/graphics/Point;

    .line 140
    move-result-object p3

    .line 141
    if-eqz p3, :cond_7

    .line 143
    iget v5, p3, Landroid/graphics/Point;->x:I

    .line 145
    invoke-static {v0, v5}, Ljava/lang/Math;->max(II)I

    .line 148
    move-result v0

    .line 149
    iget p3, p3, Landroid/graphics/Point;->y:I

    .line 151
    invoke-static {v1, p3}, Ljava/lang/Math;->max(II)I

    .line 154
    move-result v1

    .line 155
    invoke-virtual {p2}, Landroidx/media3/common/m0;->b()Landroidx/media3/common/m0$b;

    .line 158
    move-result-object p2

    .line 159
    invoke-virtual {p2, v0}, Landroidx/media3/common/m0$b;->H0(I)Landroidx/media3/common/m0$b;

    .line 162
    invoke-virtual {p2, v1}, Landroidx/media3/common/m0$b;->i0(I)Landroidx/media3/common/m0$b;

    .line 165
    invoke-virtual {p2}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 168
    move-result-object p2

    .line 169
    invoke-static {p1, p2}, Landroidx/media3/exoplayer/video/k;->L2(Landroidx/media3/exoplayer/mediacodec/w;Landroidx/media3/common/m0;)I

    .line 172
    move-result p1

    .line 173
    invoke-static {v2, p1}, Ljava/lang/Math;->max(II)I

    .line 176
    move-result v2

    .line 177
    new-instance p1, Ljava/lang/StringBuilder;

    .line 179
    const-string p2, "Codec max resolution adjusted to: "

    .line 181
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 184
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 187
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 190
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 193
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 196
    move-result-object p1

    .line 197
    invoke-static {v4, p1}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 200
    :cond_7
    new-instance p1, Landroidx/media3/exoplayer/video/k$e;

    .line 202
    invoke-direct {p1, v0, v1, v2}, Landroidx/media3/exoplayer/video/k$e;-><init>(III)V

    .line 205
    return-object p1
.end method

.method protected P1()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Landroidx/media3/exoplayer/video/VideoSink;->l()V

    .line 8
    return-void

    .line 9
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->c1()J

    .line 12
    move-result-wide v0

    .line 13
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 18
    cmp-long v0, v0, v2

    .line 20
    if-eqz v0, :cond_1

    .line 22
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->c1()J

    .line 25
    move-result-wide v0

    .line 26
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/k;->C4:J

    .line 28
    :cond_1
    return-void
.end method

.method public R(FF)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->R(FF)V

    .line 4
    iget-object p2, p0, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    .line 6
    if-eqz p2, :cond_0

    .line 8
    invoke-interface {p2, p1}, Landroidx/media3/exoplayer/video/VideoSink;->r(F)V

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object p2, p0, Landroidx/media3/exoplayer/video/k;->M3:Landroidx/media3/exoplayer/video/v;

    .line 14
    invoke-virtual {p2, p1}, Landroidx/media3/exoplayer/video/v;->q(F)V

    .line 17
    :goto_0
    iget-object p2, p0, Landroidx/media3/exoplayer/video/k;->Q3:Landroidx/media3/exoplayer/video/w;

    .line 19
    if-eqz p2, :cond_1

    .line 21
    invoke-virtual {p2, p1}, Landroidx/media3/exoplayer/video/w;->e(F)V

    .line 24
    :cond_1
    return-void
.end method

.method protected R1()V
    .locals 2
    .annotation build Landroidx/annotation/i;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->R1()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->R3:Ljava/util/PriorityQueue;

    .line 6
    invoke-virtual {v0}, Ljava/util/PriorityQueue;->clear()V

    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Landroidx/media3/exoplayer/video/k;->k4:I

    .line 12
    iput v0, p0, Landroidx/media3/exoplayer/video/k;->B4:I

    .line 14
    iput-boolean v0, p0, Landroidx/media3/exoplayer/video/k;->n4:Z

    .line 16
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 21
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/k;->C4:J

    .line 23
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->O3:Landroidx/media3/exoplayer/video/a;

    .line 25
    if-eqz v0, :cond_0

    .line 27
    invoke-virtual {v0}, Landroidx/media3/exoplayer/video/a;->d()V

    .line 30
    :cond_0
    return-void
.end method

.method protected R2(Landroidx/media3/common/m0;Ljava/lang/String;Landroidx/media3/exoplayer/video/k$e;FZI)Landroid/media/MediaFormat;
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "InlinedApi"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroid/media/MediaFormat;

    .line 3
    invoke-direct {v0}, Landroid/media/MediaFormat;-><init>()V

    .line 6
    const-string v1, "mime"

    .line 8
    invoke-virtual {v0, v1, p2}, Landroid/media/MediaFormat;->setString(Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    iget p2, p1, Landroidx/media3/common/m0;->w:I

    .line 13
    const-string v1, "width"

    .line 15
    invoke-virtual {v0, v1, p2}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 18
    const-string p2, "height"

    .line 20
    iget v1, p1, Landroidx/media3/common/m0;->x:I

    .line 22
    invoke-virtual {v0, p2, v1}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 25
    iget-object p2, p1, Landroidx/media3/common/m0;->s:Ljava/util/List;

    .line 27
    invoke-static {v0, p2}, Landroidx/media3/common/util/g0;->y(Landroid/media/MediaFormat;Ljava/util/List;)V

    .line 30
    const-string p2, "frame-rate"

    .line 32
    iget v1, p1, Landroidx/media3/common/m0;->A:F

    .line 34
    invoke-static {v0, p2, v1}, Landroidx/media3/common/util/g0;->s(Landroid/media/MediaFormat;Ljava/lang/String;F)V

    .line 37
    const-string p2, "rotation-degrees"

    .line 39
    iget v1, p1, Landroidx/media3/common/m0;->B:I

    .line 41
    invoke-static {v0, p2, v1}, Landroidx/media3/common/util/g0;->t(Landroid/media/MediaFormat;Ljava/lang/String;I)V

    .line 44
    iget-object p2, p1, Landroidx/media3/common/m0;->F:Landroidx/media3/common/a0;

    .line 46
    invoke-static {v0, p2}, Landroidx/media3/common/util/g0;->r(Landroid/media/MediaFormat;Landroidx/media3/common/a0;)V

    .line 49
    const-string p2, "video/dolby-vision"

    .line 51
    iget-object v1, p1, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 53
    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 56
    move-result p2

    .line 57
    if-eqz p2, :cond_0

    .line 59
    invoke-static {p1}, Landroidx/media3/common/util/m;->z(Landroidx/media3/common/m0;)Landroid/util/Pair;

    .line 62
    move-result-object p1

    .line 63
    if-eqz p1, :cond_0

    .line 65
    iget-object p1, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 67
    check-cast p1, Ljava/lang/Integer;

    .line 69
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 72
    move-result p1

    .line 73
    const-string p2, "profile"

    .line 75
    invoke-static {v0, p2, p1}, Landroidx/media3/common/util/g0;->t(Landroid/media/MediaFormat;Ljava/lang/String;I)V

    .line 78
    :cond_0
    iget p1, p3, Landroidx/media3/exoplayer/video/k$e;->a:I

    .line 80
    const-string p2, "max-width"

    .line 82
    invoke-virtual {v0, p2, p1}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 85
    const-string p1, "max-height"

    .line 87
    iget p2, p3, Landroidx/media3/exoplayer/video/k$e;->b:I

    .line 89
    invoke-virtual {v0, p1, p2}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 92
    const-string p1, "max-input-size"

    .line 94
    iget p2, p3, Landroidx/media3/exoplayer/video/k$e;->c:I

    .line 96
    invoke-static {v0, p1, p2}, Landroidx/media3/common/util/g0;->t(Landroid/media/MediaFormat;Ljava/lang/String;I)V

    .line 99
    const-string p1, "priority"

    .line 101
    const/4 p2, 0x0

    .line 102
    invoke-virtual {v0, p1, p2}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 105
    const/high16 p1, -0x40800000    # -1.0f

    .line 107
    cmpl-float p1, p4, p1

    .line 109
    if-eqz p1, :cond_1

    .line 111
    const-string p1, "operating-rate"

    .line 113
    invoke-virtual {v0, p1, p4}, Landroid/media/MediaFormat;->setFloat(Ljava/lang/String;F)V

    .line 116
    :cond_1
    const/4 p1, 0x1

    .line 117
    if-eqz p5, :cond_2

    .line 119
    const-string p3, "no-post-process"

    .line 121
    invoke-virtual {v0, p3, p1}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 124
    const-string p3, "auto-frc"

    .line 126
    invoke-virtual {v0, p3, p2}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 129
    :cond_2
    if-eqz p6, :cond_3

    .line 131
    const-string p3, "tunneled-playback"

    .line 133
    invoke-virtual {v0, p3, p1}, Landroid/media/MediaFormat;->setFeatureEnabled(Ljava/lang/String;Z)V

    .line 136
    const-string p1, "audio-session-id"

    .line 138
    invoke-virtual {v0, p1, p6}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 141
    :cond_3
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 143
    const/16 p3, 0x23

    .line 145
    if-lt p1, p3, :cond_4

    .line 147
    iget p1, p0, Landroidx/media3/exoplayer/video/k;->t4:I

    .line 149
    neg-int p1, p1

    .line 150
    invoke-static {p2, p1}, Ljava/lang/Math;->max(II)I

    .line 153
    move-result p1

    .line 154
    const-string p2, "importance"

    .line 156
    invoke-virtual {v0, p2, p1}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 159
    :cond_4
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->w0(Landroid/media/MediaFormat;)V

    .line 162
    return-object v0
.end method

.method protected S2()Landroid/view/Surface;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->b4:Landroid/view/Surface;

    .line 3
    return-object v0
.end method

.method protected T0(Landroidx/media3/decoder/DecoderInputBuffer;)I
    .locals 2

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x22

    .line 5
    if-lt v0, v1, :cond_2

    .line 7
    iget-boolean v0, p0, Landroidx/media3/exoplayer/video/k;->S3:Z

    .line 9
    if-nez v0, :cond_1

    .line 11
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->l4:Landroidx/media3/exoplayer/n5;

    .line 13
    if-eqz v0, :cond_0

    .line 15
    iget-boolean v0, v0, Landroidx/media3/exoplayer/n5;->h:Z

    .line 17
    if-nez v0, :cond_1

    .line 19
    :cond_0
    iget-boolean v0, p0, Landroidx/media3/exoplayer/video/k;->u4:Z

    .line 21
    if-eqz v0, :cond_2

    .line 23
    :cond_1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/video/k;->V2(Landroidx/media3/decoder/DecoderInputBuffer;)Z

    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_2

    .line 29
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/video/k;->W2(Landroidx/media3/decoder/DecoderInputBuffer;)Z

    .line 32
    move-result p1

    .line 33
    if-nez p1, :cond_2

    .line 35
    const/16 p1, 0x20

    .line 37
    return p1

    .line 38
    :cond_2
    const/4 p1, 0x0

    .line 39
    return p1
.end method

.method protected X0(FLandroidx/media3/common/m0;[Landroidx/media3/common/m0;)F
    .locals 6

    .prologue
    .line 1
    array-length v0, p3

    .line 2
    const/high16 v1, -0x40800000    # -1.0f

    .line 4
    const/4 v2, 0x0

    .line 5
    move v3, v1

    .line 6
    :goto_0
    if-ge v2, v0, :cond_1

    .line 8
    aget-object v4, p3, v2

    .line 10
    iget v4, v4, Landroidx/media3/common/m0;->A:F

    .line 12
    cmpl-float v5, v4, v1

    .line 14
    if-eqz v5, :cond_0

    .line 16
    invoke-static {v3, v4}, Ljava/lang/Math;->max(FF)F

    .line 19
    move-result v3

    .line 20
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    cmpl-float p3, v3, v1

    .line 25
    if-nez p3, :cond_2

    .line 27
    move v3, v1

    .line 28
    goto :goto_1

    .line 29
    :cond_2
    mul-float/2addr v3, p1

    .line 30
    :goto_1
    iget-object p1, p0, Landroidx/media3/exoplayer/video/k;->l4:Landroidx/media3/exoplayer/n5;

    .line 32
    if-eqz p1, :cond_4

    .line 34
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->U0()Landroidx/media3/exoplayer/mediacodec/w;

    .line 37
    move-result-object p1

    .line 38
    if-eqz p1, :cond_4

    .line 40
    iget p3, p2, Landroidx/media3/common/m0;->w:I

    .line 42
    iget p2, p2, Landroidx/media3/common/m0;->x:I

    .line 44
    invoke-virtual {p1, p3, p2}, Landroidx/media3/exoplayer/mediacodec/w;->i(II)F

    .line 47
    move-result p1

    .line 48
    cmpl-float p2, v3, v1

    .line 50
    if-eqz p2, :cond_3

    .line 52
    invoke-static {v3, p1}, Ljava/lang/Math;->max(FF)F

    .line 55
    move-result p1

    .line 56
    :cond_3
    return p1

    .line 57
    :cond_4
    return v3
.end method

.method protected X2(JZ)Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/media3/exoplayer/b;->t0(J)I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    iput-wide p1, p0, Landroidx/media3/exoplayer/video/k;->m4:J

    .line 11
    const/4 p1, 0x1

    .line 12
    if-eqz p3, :cond_1

    .line 14
    iget-object p2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->d3:Landroidx/media3/exoplayer/e;

    .line 16
    iget p3, p2, Landroidx/media3/exoplayer/e;->d:I

    .line 18
    add-int/2addr p3, v0

    .line 19
    iput p3, p2, Landroidx/media3/exoplayer/e;->d:I

    .line 21
    iget v0, p2, Landroidx/media3/exoplayer/e;->f:I

    .line 23
    iget v2, p0, Landroidx/media3/exoplayer/video/k;->k4:I

    .line 25
    add-int/2addr v0, v2

    .line 26
    iput v0, p2, Landroidx/media3/exoplayer/e;->f:I

    .line 28
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->R3:Ljava/util/PriorityQueue;

    .line 30
    invoke-virtual {v0}, Ljava/util/PriorityQueue;->size()I

    .line 33
    move-result v0

    .line 34
    add-int/2addr v0, p3

    .line 35
    iput v0, p2, Landroidx/media3/exoplayer/e;->d:I

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    iget-object p2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->d3:Landroidx/media3/exoplayer/e;

    .line 40
    iget p3, p2, Landroidx/media3/exoplayer/e;->j:I

    .line 42
    add-int/2addr p3, p1

    .line 43
    iput p3, p2, Landroidx/media3/exoplayer/e;->j:I

    .line 45
    iget-object p2, p0, Landroidx/media3/exoplayer/video/k;->R3:Ljava/util/PriorityQueue;

    .line 47
    invoke-virtual {p2}, Ljava/util/PriorityQueue;->size()I

    .line 50
    move-result p2

    .line 51
    add-int/2addr p2, v0

    .line 52
    iget p3, p0, Landroidx/media3/exoplayer/video/k;->k4:I

    .line 54
    invoke-virtual {p0, p2, p3}, Landroidx/media3/exoplayer/video/k;->F3(II)V

    .line 57
    :goto_0
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->P0()Z

    .line 60
    iget-object p2, p0, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    .line 62
    if-eqz p2, :cond_2

    .line 64
    invoke-interface {p2, v1}, Landroidx/media3/exoplayer/video/VideoSink;->B(Z)V

    .line 67
    :cond_2
    return p1
.end method

.method protected Z0(Landroidx/media3/exoplayer/mediacodec/h0;Landroidx/media3/common/m0;Z)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/mediacodec/h0;",
            "Landroidx/media3/common/m0;",
            "Z)",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/mediacodec/w;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/mediacodec/MediaCodecUtil$DecoderQueryException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->H3:Landroid/content/Context;

    .line 3
    iget-boolean v1, p0, Landroidx/media3/exoplayer/video/k;->u4:Z

    .line 5
    invoke-static {v0, p1, p2, p3, v1}, Landroidx/media3/exoplayer/video/k;->O2(Landroid/content/Context;Landroidx/media3/exoplayer/mediacodec/h0;Landroidx/media3/common/m0;ZZ)Ljava/util/List;

    .line 8
    move-result-object p1

    .line 9
    invoke-static {v0, p1, p2}, Landroidx/media3/exoplayer/mediacodec/MediaCodecUtil;->r(Landroid/content/Context;Ljava/util/List;Landroidx/media3/common/m0;)Ljava/util/List;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method protected a1(JJZ)J
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-boolean v1, v0, Landroidx/media3/exoplayer/video/k;->T3:Z

    .line 5
    if-eqz v1, :cond_7

    .line 7
    if-nez p5, :cond_0

    .line 9
    goto/16 :goto_1

    .line 11
    :cond_0
    invoke-virtual {v0}, Landroidx/media3/exoplayer/b;->getState()I

    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x2

    .line 16
    const-wide/16 v3, 0x2710

    .line 18
    if-eq v1, v2, :cond_2

    .line 20
    invoke-virtual {v0}, Landroidx/media3/exoplayer/video/k;->isReady()Z

    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_1

    .line 26
    invoke-virtual {v0}, Landroidx/media3/exoplayer/video/k;->b()Z

    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_6

    .line 32
    :cond_1
    const-wide/32 v1, 0xf4240

    .line 35
    return-wide v1

    .line 36
    :cond_2
    iget-wide v1, v0, Landroidx/media3/exoplayer/video/k;->C4:J

    .line 38
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 43
    cmp-long v1, v1, v5

    .line 45
    if-eqz v1, :cond_6

    .line 47
    iget-object v1, v0, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    .line 49
    if-eqz v1, :cond_3

    .line 51
    goto :goto_0

    .line 52
    :cond_3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/video/k;->b()Z

    .line 55
    move-result v1

    .line 56
    if-eqz v1, :cond_4

    .line 58
    iget-wide v1, v0, Landroidx/media3/exoplayer/video/k;->C4:J

    .line 60
    sub-long v1, v1, p1

    .line 62
    long-to-float v1, v1

    .line 63
    invoke-virtual {v0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->i1()F

    .line 66
    move-result v2

    .line 67
    div-float/2addr v1, v2

    .line 68
    const/high16 v2, 0x40000000    # 2.0f

    .line 70
    div-float/2addr v1, v2

    .line 71
    float-to-long v1, v1

    .line 72
    invoke-static {v3, v4, v1, v2}, Ljava/lang/Math;->max(JJ)J

    .line 75
    move-result-wide v1

    .line 76
    return-wide v1

    .line 77
    :cond_4
    :try_start_0
    iget-object v5, v0, Landroidx/media3/exoplayer/video/k;->M3:Landroidx/media3/exoplayer/video/v;

    .line 79
    iget-wide v6, v0, Landroidx/media3/exoplayer/video/k;->C4:J

    .line 81
    invoke-virtual {v0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->h1()J

    .line 84
    move-result-wide v12

    .line 85
    iget-object v1, v0, Landroidx/media3/exoplayer/video/k;->N3:Landroidx/media3/exoplayer/video/v$b;

    .line 87
    const/4 v14, 0x0

    .line 88
    const/4 v15, 0x0

    .line 89
    move-wide/from16 v8, p1

    .line 91
    move-wide/from16 v10, p3

    .line 93
    move-object/from16 v16, v1

    .line 95
    invoke-virtual/range {v5 .. v16}, Landroidx/media3/exoplayer/video/v;->d(JJJJZZLandroidx/media3/exoplayer/video/v$b;)I

    .line 98
    move-result v1

    .line 99
    const/4 v2, 0x5

    .line 100
    const-wide/16 v5, 0x0

    .line 102
    if-eq v1, v2, :cond_5

    .line 104
    return-wide v5

    .line 105
    :cond_5
    iget-object v1, v0, Landroidx/media3/exoplayer/video/k;->N3:Landroidx/media3/exoplayer/video/v$b;

    .line 107
    invoke-virtual {v1}, Landroidx/media3/exoplayer/video/v$b;->f()J

    .line 110
    move-result-wide v1

    .line 111
    invoke-virtual {v0}, Landroidx/media3/exoplayer/b;->V()Landroidx/media3/common/util/k;

    .line 114
    move-result-object v7

    .line 115
    invoke-interface {v7}, Landroidx/media3/common/util/k;->elapsedRealtime()J

    .line 118
    move-result-wide v7

    .line 119
    invoke-static {v7, v8}, Landroidx/media3/common/util/r1;->N1(J)J

    .line 122
    move-result-wide v7

    .line 123
    sub-long v7, v7, p3

    .line 125
    add-long/2addr v7, v1

    .line 126
    const-wide/16 v1, 0x61a8

    .line 128
    sub-long/2addr v7, v1

    .line 129
    invoke-static {v5, v6, v7, v8}, Ljava/lang/Math;->max(JJ)J

    .line 132
    move-result-wide v1
    :try_end_0
    .catch Landroidx/media3/exoplayer/ExoPlaybackException; {:try_start_0 .. :try_end_0} :catch_0

    .line 133
    return-wide v1

    .line 134
    :catch_0
    const-string v1, "MediaCodecVideoRenderer"

    .line 136
    const-string v2, "Error while evaluating frame release action"

    .line 138
    invoke-static {v1, v2}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 141
    :cond_6
    :goto_0
    return-wide v3

    .line 142
    :cond_7
    :goto_1
    invoke-super/range {p0 .. p5}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->a1(JJZ)J

    .line 145
    move-result-wide v1

    .line 146
    return-wide v1
.end method

.method public b()Z
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->b()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-interface {v0}, Landroidx/media3/exoplayer/video/VideoSink;->b()Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 17
    :cond_0
    const/4 v0, 0x1

    .line 18
    return v0

    .line 19
    :cond_1
    const/4 v0, 0x0

    .line 20
    return v0
.end method

.method protected d2(Landroidx/media3/decoder/DecoderInputBuffer;)Z
    .locals 8

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/video/k;->W2(Landroidx/media3/decoder/DecoderInputBuffer;)Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 8
    goto :goto_1

    .line 9
    :cond_0
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/video/k;->V2(Landroidx/media3/decoder/DecoderInputBuffer;)Z

    .line 12
    move-result v0

    .line 13
    iget-object v2, p0, Landroidx/media3/exoplayer/video/k;->Q3:Landroidx/media3/exoplayer/video/w;

    .line 15
    const/4 v3, 0x1

    .line 16
    if-eqz v2, :cond_1

    .line 18
    iget-wide v4, p1, Landroidx/media3/decoder/DecoderInputBuffer;->f:J

    .line 20
    invoke-virtual {v2, v4, v5}, Landroidx/media3/exoplayer/video/w;->c(J)J

    .line 23
    move-result-wide v4

    .line 24
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 29
    cmp-long v2, v4, v6

    .line 31
    if-eqz v2, :cond_1

    .line 33
    iget-wide v6, p0, Landroidx/media3/exoplayer/video/k;->P3:J

    .line 35
    cmp-long v2, v4, v6

    .line 37
    if-gez v2, :cond_1

    .line 39
    move v2, v3

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    move v2, v1

    .line 42
    :goto_0
    if-nez v0, :cond_2

    .line 44
    if-nez v2, :cond_2

    .line 46
    goto :goto_1

    .line 47
    :cond_2
    invoke-virtual {p1}, Landroidx/media3/decoder/a;->i()Z

    .line 50
    move-result v2

    .line 51
    if-eqz v2, :cond_3

    .line 53
    :goto_1
    return v1

    .line 54
    :cond_3
    invoke-virtual {p1}, Landroidx/media3/decoder/a;->n()Z

    .line 57
    move-result v2

    .line 58
    if-eqz v2, :cond_4

    .line 60
    invoke-virtual {p1}, Landroidx/media3/decoder/DecoderInputBuffer;->f()V

    .line 63
    :goto_2
    move v1, v3

    .line 64
    goto :goto_5

    .line 65
    :cond_4
    iget-object v2, p0, Landroidx/media3/exoplayer/video/k;->O3:Landroidx/media3/exoplayer/video/a;

    .line 67
    if-eqz v2, :cond_8

    .line 69
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->U0()Landroidx/media3/exoplayer/mediacodec/w;

    .line 72
    move-result-object v2

    .line 73
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 76
    iget-object v2, v2, Landroidx/media3/exoplayer/mediacodec/w;->b:Ljava/lang/String;

    .line 78
    const-string v4, "video/av01"

    .line 80
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 83
    move-result v2

    .line 84
    if-eqz v2, :cond_8

    .line 86
    iget-object v2, p1, Landroidx/media3/decoder/DecoderInputBuffer;->d:Ljava/nio/ByteBuffer;

    .line 88
    if-eqz v2, :cond_8

    .line 90
    if-nez v0, :cond_6

    .line 92
    iget v4, p0, Landroidx/media3/exoplayer/video/k;->B4:I

    .line 94
    if-gtz v4, :cond_5

    .line 96
    goto :goto_3

    .line 97
    :cond_5
    move v4, v1

    .line 98
    goto :goto_4

    .line 99
    :cond_6
    :goto_3
    move v4, v3

    .line 100
    :goto_4
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->asReadOnlyBuffer()Ljava/nio/ByteBuffer;

    .line 103
    move-result-object v2

    .line 104
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 107
    iget-object v5, p0, Landroidx/media3/exoplayer/video/k;->O3:Landroidx/media3/exoplayer/video/a;

    .line 109
    invoke-virtual {v5, v2, v4}, Landroidx/media3/exoplayer/video/a;->e(Ljava/nio/ByteBuffer;Z)I

    .line 112
    move-result v4

    .line 113
    if-nez v4, :cond_7

    .line 115
    invoke-virtual {p1}, Landroidx/media3/decoder/DecoderInputBuffer;->f()V

    .line 118
    goto :goto_2

    .line 119
    :cond_7
    invoke-virtual {v2}, Ljava/nio/Buffer;->limit()I

    .line 122
    move-result v5

    .line 123
    if-eq v4, v5, :cond_8

    .line 125
    iget-object v5, p0, Landroidx/media3/exoplayer/video/k;->U3:Landroidx/media3/exoplayer/video/k$e;

    .line 127
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 130
    iget v5, v5, Landroidx/media3/exoplayer/video/k$e;->c:I

    .line 132
    add-int/2addr v5, v4

    .line 133
    invoke-virtual {v2}, Ljava/nio/Buffer;->capacity()I

    .line 136
    move-result v2

    .line 137
    if-ge v5, v2, :cond_8

    .line 139
    invoke-virtual {p1}, Landroidx/media3/decoder/DecoderInputBuffer;->s()Z

    .line 142
    move-result v2

    .line 143
    if-nez v2, :cond_8

    .line 145
    iget-object v1, p1, Landroidx/media3/decoder/DecoderInputBuffer;->d:Ljava/nio/ByteBuffer;

    .line 147
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 150
    invoke-virtual {v1, v4}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 153
    goto :goto_2

    .line 154
    :cond_8
    :goto_5
    if-eqz v1, :cond_a

    .line 156
    if-eqz v0, :cond_9

    .line 158
    iget-object p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->d3:Landroidx/media3/exoplayer/e;

    .line 160
    iget v0, p1, Landroidx/media3/exoplayer/e;->d:I

    .line 162
    add-int/2addr v0, v3

    .line 163
    iput v0, p1, Landroidx/media3/exoplayer/e;->d:I

    .line 165
    return v1

    .line 166
    :cond_9
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->R3:Ljava/util/PriorityQueue;

    .line 168
    iget-wide v4, p1, Landroidx/media3/decoder/DecoderInputBuffer;->f:J

    .line 170
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 173
    move-result-object p1

    .line 174
    invoke-virtual {v0, p1}, Ljava/util/PriorityQueue;->add(Ljava/lang/Object;)Z

    .line 177
    iget p1, p0, Landroidx/media3/exoplayer/video/k;->B4:I

    .line 179
    add-int/2addr p1, v3

    .line 180
    iput p1, p0, Landroidx/media3/exoplayer/video/k;->B4:I

    .line 182
    :cond_a
    return v1
.end method

.method protected final e2()Z
    .locals 12

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->V0()Landroidx/media3/common/m0;

    .line 4
    move-result-object v0

    .line 5
    iget-wide v1, p0, Landroidx/media3/exoplayer/video/k;->z4:J

    .line 7
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 12
    cmp-long v5, v1, v3

    .line 14
    const/4 v6, 0x0

    .line 15
    const/4 v7, 0x1

    .line 16
    if-eqz v5, :cond_1

    .line 18
    const-wide/16 v8, 0x1

    .line 20
    add-long/2addr v1, v8

    .line 21
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->g1()J

    .line 24
    move-result-wide v8

    .line 25
    iget-wide v10, p0, Landroidx/media3/exoplayer/video/k;->z4:J

    .line 27
    add-long/2addr v8, v10

    .line 28
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->j1()J

    .line 31
    move-result-wide v10

    .line 32
    add-long/2addr v10, v1

    .line 33
    const-wide v1, 0x7fffffffffffffffL

    .line 38
    sub-long/2addr v1, v8

    .line 39
    cmp-long v1, v10, v1

    .line 41
    if-lez v1, :cond_0

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    move v1, v6

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    :goto_0
    move v1, v7

    .line 47
    :goto_1
    iget-object v2, p0, Landroidx/media3/exoplayer/video/k;->l4:Landroidx/media3/exoplayer/n5;

    .line 49
    if-nez v2, :cond_2

    .line 51
    goto :goto_2

    .line 52
    :cond_2
    iget-boolean v2, v2, Landroidx/media3/exoplayer/n5;->f:Z

    .line 54
    if-eqz v2, :cond_5

    .line 56
    iget-boolean v2, p0, Landroidx/media3/exoplayer/video/k;->n4:Z

    .line 58
    if-nez v2, :cond_5

    .line 60
    iget-boolean v2, p0, Landroidx/media3/exoplayer/video/k;->u4:Z

    .line 62
    if-nez v2, :cond_5

    .line 64
    if-eqz v0, :cond_3

    .line 66
    iget v0, v0, Landroidx/media3/common/m0;->r:I

    .line 68
    if-gtz v0, :cond_5

    .line 70
    :cond_3
    if-nez v1, :cond_5

    .line 72
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->c1()J

    .line 75
    move-result-wide v0

    .line 76
    cmp-long v0, v0, v3

    .line 78
    if-eqz v0, :cond_4

    .line 80
    goto :goto_2

    .line 81
    :cond_4
    return v6

    .line 82
    :cond_5
    :goto_2
    return v7
.end method

.method public f(JJ)V
    .locals 1
    .annotation build Landroidx/annotation/i;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    :try_start_0
    invoke-interface {v0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/video/VideoSink;->f(JJ)V
    :try_end_0
    .catch Landroidx/media3/exoplayer/video/VideoSink$VideoSinkException; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    goto :goto_0

    .line 9
    :catch_0
    move-exception p1

    .line 10
    iget-object p2, p1, Landroidx/media3/exoplayer/video/VideoSink$VideoSinkException;->a:Landroidx/media3/common/m0;

    .line 12
    const/16 p3, 0x1b59

    .line 14
    invoke-virtual {p0, p1, p2, p3}, Landroidx/media3/exoplayer/b;->T(Ljava/lang/Throwable;Landroidx/media3/common/m0;I)Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 17
    move-result-object p1

    .line 18
    throw p1

    .line 19
    :cond_0
    :goto_0
    invoke-super {p0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->f(JJ)V

    .line 22
    return-void
.end method

.method protected f1(Landroidx/media3/exoplayer/mediacodec/w;Landroidx/media3/common/m0;Landroid/media/MediaCrypto;F)Landroidx/media3/exoplayer/mediacodec/u$a;
    .locals 7
    .param p3    # Landroid/media/MediaCrypto;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v2, p1, Landroidx/media3/exoplayer/mediacodec/w;->c:Ljava/lang/String;

    .line 3
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->c0()[Landroidx/media3/common/m0;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0, p1, p2, v0}, Landroidx/media3/exoplayer/video/k;->N2(Landroidx/media3/exoplayer/mediacodec/w;Landroidx/media3/common/m0;[Landroidx/media3/common/m0;)Landroidx/media3/exoplayer/video/k$e;

    .line 10
    move-result-object v3

    .line 11
    iput-object v3, p0, Landroidx/media3/exoplayer/video/k;->U3:Landroidx/media3/exoplayer/video/k$e;

    .line 13
    iget-boolean v5, p0, Landroidx/media3/exoplayer/video/k;->L3:Z

    .line 15
    iget-boolean v0, p0, Landroidx/media3/exoplayer/video/k;->u4:Z

    .line 17
    if-eqz v0, :cond_0

    .line 19
    iget v0, p0, Landroidx/media3/exoplayer/video/k;->v4:I

    .line 21
    :goto_0
    move-object v1, p2

    .line 22
    move v4, p4

    .line 23
    move v6, v0

    .line 24
    move-object v0, p0

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    const/4 v0, 0x0

    .line 27
    goto :goto_0

    .line 28
    :goto_1
    invoke-virtual/range {v0 .. v6}, Landroidx/media3/exoplayer/video/k;->R2(Landroidx/media3/common/m0;Ljava/lang/String;Landroidx/media3/exoplayer/video/k$e;FZI)Landroid/media/MediaFormat;

    .line 31
    move-result-object p2

    .line 32
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/video/k;->T2(Landroidx/media3/exoplayer/mediacodec/w;)Landroid/view/Surface;

    .line 35
    move-result-object p4

    .line 36
    invoke-direct {p0, p2}, Landroidx/media3/exoplayer/video/k;->e3(Landroid/media/MediaFormat;)V

    .line 39
    invoke-static {p1, p2, v1, p4, p3}, Landroidx/media3/exoplayer/mediacodec/u$a;->b(Landroidx/media3/exoplayer/mediacodec/w;Landroid/media/MediaFormat;Landroidx/media3/common/m0;Landroid/view/Surface;Landroid/media/MediaCrypto;)Landroidx/media3/exoplayer/mediacodec/u$a;

    .line 42
    move-result-object p1

    .line 43
    return-object p1
.end method

.method protected f2(Landroidx/media3/exoplayer/mediacodec/w;)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/video/k;->U2(Landroidx/media3/exoplayer/mediacodec/w;)Z

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method protected g0()V
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/media3/exoplayer/video/k;->s4:Landroidx/media3/common/b5;

    .line 4
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 9
    iput-wide v1, p0, Landroidx/media3/exoplayer/video/k;->z4:J

    .line 11
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/k;->f3()V

    .line 14
    const/4 v3, 0x0

    .line 15
    iput-boolean v3, p0, Landroidx/media3/exoplayer/video/k;->e4:Z

    .line 17
    iput-object v0, p0, Landroidx/media3/exoplayer/video/k;->w4:Landroidx/media3/exoplayer/video/k$f;

    .line 19
    const/4 v0, 0x1

    .line 20
    iput-boolean v0, p0, Landroidx/media3/exoplayer/video/k;->n4:Z

    .line 22
    iput-wide v1, p0, Landroidx/media3/exoplayer/video/k;->C4:J

    .line 24
    :try_start_0
    invoke-super {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->g0()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->J3:Landroidx/media3/exoplayer/video/r0$a;

    .line 29
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->d3:Landroidx/media3/exoplayer/e;

    .line 31
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/video/r0$a;->n(Landroidx/media3/exoplayer/e;)V

    .line 34
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->J3:Landroidx/media3/exoplayer/video/r0$a;

    .line 36
    sget-object v1, Landroidx/media3/common/b5;->h:Landroidx/media3/common/b5;

    .line 38
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/video/r0$a;->v(Landroidx/media3/common/b5;)V

    .line 41
    return-void

    .line 42
    :catchall_0
    move-exception v0

    .line 43
    iget-object v1, p0, Landroidx/media3/exoplayer/video/k;->J3:Landroidx/media3/exoplayer/video/r0$a;

    .line 45
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->d3:Landroidx/media3/exoplayer/e;

    .line 47
    invoke-virtual {v1, v2}, Landroidx/media3/exoplayer/video/r0$a;->n(Landroidx/media3/exoplayer/e;)V

    .line 50
    iget-object v1, p0, Landroidx/media3/exoplayer/video/k;->J3:Landroidx/media3/exoplayer/video/r0$a;

    .line 52
    sget-object v2, Landroidx/media3/common/b5;->h:Landroidx/media3/common/b5;

    .line 54
    invoke-virtual {v1, v2}, Landroidx/media3/exoplayer/video/r0$a;->v(Landroidx/media3/common/b5;)V

    .line 57
    throw v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "MediaCodecVideoRenderer"

    .line 3
    return-object v0
.end method

.method protected h0(ZZ)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->h0(ZZ)V

    .line 4
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->W()Landroidx/media3/exoplayer/k5;

    .line 7
    move-result-object p1

    .line 8
    iget-boolean p1, p1, Landroidx/media3/exoplayer/k5;->b:Z

    .line 10
    const/4 v0, 0x0

    .line 11
    const/4 v1, 0x1

    .line 12
    if-eqz p1, :cond_1

    .line 14
    iget v2, p0, Landroidx/media3/exoplayer/video/k;->v4:I

    .line 16
    if-eqz v2, :cond_0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move v2, v0

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    :goto_0
    move v2, v1

    .line 22
    :goto_1
    invoke-static {v2}, Lcom/google/common/base/j0;->g0(Z)V

    .line 25
    iget-boolean v2, p0, Landroidx/media3/exoplayer/video/k;->u4:Z

    .line 27
    if-eq v2, p1, :cond_2

    .line 29
    iput-boolean p1, p0, Landroidx/media3/exoplayer/video/k;->u4:Z

    .line 31
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->O1()V

    .line 34
    :cond_2
    iget-object p1, p0, Landroidx/media3/exoplayer/video/k;->J3:Landroidx/media3/exoplayer/video/r0$a;

    .line 36
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->d3:Landroidx/media3/exoplayer/e;

    .line 38
    invoke-virtual {p1, v2}, Landroidx/media3/exoplayer/video/r0$a;->p(Landroidx/media3/exoplayer/e;)V

    .line 41
    iget-boolean p1, p0, Landroidx/media3/exoplayer/video/k;->Y3:Z

    .line 43
    if-nez p1, :cond_4

    .line 45
    iget-object p1, p0, Landroidx/media3/exoplayer/video/k;->a4:Ljava/util/List;

    .line 47
    if-eqz p1, :cond_3

    .line 49
    iget-object p1, p0, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    .line 51
    if-nez p1, :cond_3

    .line 53
    iget-object p1, p0, Landroidx/media3/exoplayer/video/k;->H3:Landroid/content/Context;

    .line 55
    iget-object v2, p0, Landroidx/media3/exoplayer/video/k;->M3:Landroidx/media3/exoplayer/video/v;

    .line 57
    invoke-virtual {p0, p1, v2}, Landroidx/media3/exoplayer/video/k;->D2(Landroid/content/Context;Landroidx/media3/exoplayer/video/v;)Landroidx/media3/exoplayer/video/m;

    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p1, v1}, Landroidx/media3/exoplayer/video/m;->f0(I)V

    .line 64
    invoke-virtual {p1, v0}, Landroidx/media3/exoplayer/video/m;->M(I)Landroidx/media3/exoplayer/video/VideoSink;

    .line 67
    move-result-object p1

    .line 68
    iput-object p1, p0, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    .line 70
    :cond_3
    iput-boolean v1, p0, Landroidx/media3/exoplayer/video/k;->Y3:Z

    .line 72
    :cond_4
    iget-object p1, p0, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    .line 74
    if-eqz p1, :cond_5

    .line 76
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/k;->C2()V

    .line 79
    xor-int/lit8 p1, p2, 0x1

    .line 81
    iput p1, p0, Landroidx/media3/exoplayer/video/k;->Z3:I

    .line 83
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->M0()V

    .line 86
    return-void

    .line 87
    :cond_5
    iget-object p1, p0, Landroidx/media3/exoplayer/video/k;->M3:Landroidx/media3/exoplayer/video/v;

    .line 89
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->V()Landroidx/media3/common/util/k;

    .line 92
    move-result-object v0

    .line 93
    invoke-virtual {p1, v0}, Landroidx/media3/exoplayer/video/v;->n(Landroidx/media3/common/util/k;)V

    .line 96
    xor-int/lit8 p1, p2, 0x1

    .line 98
    iget-object p2, p0, Landroidx/media3/exoplayer/video/k;->M3:Landroidx/media3/exoplayer/video/v;

    .line 100
    invoke-virtual {p2, p1}, Landroidx/media3/exoplayer/video/v;->k(I)V

    .line 103
    return-void
.end method

.method protected final h2()Z
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->U0()Landroidx/media3/exoplayer/mediacodec/w;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    .line 7
    if-eqz v1, :cond_1

    .line 9
    if-eqz v0, :cond_1

    .line 11
    iget-object v1, v0, Landroidx/media3/exoplayer/mediacodec/w;->a:Ljava/lang/String;

    .line 13
    const-string v2, "c2.mtk.avc.decoder"

    .line 15
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_0

    .line 21
    iget-object v0, v0, Landroidx/media3/exoplayer/mediacodec/w;->a:Ljava/lang/String;

    .line 23
    const-string v1, "c2.mtk.hevc.decoder"

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_1

    .line 31
    :cond_0
    const/4 v0, 0x1

    .line 32
    return v0

    .line 33
    :cond_1
    invoke-super {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->h2()Z

    .line 36
    move-result v0

    .line 37
    return v0
.end method

.method protected i0()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method protected i3(J)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->q2(J)V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->r4:Landroidx/media3/common/b5;

    .line 6
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/video/k;->b3(Landroidx/media3/common/b5;)V

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->d3:Landroidx/media3/exoplayer/e;

    .line 11
    iget v1, v0, Landroidx/media3/exoplayer/e;->e:I

    .line 13
    add-int/lit8 v1, v1, 0x1

    .line 15
    iput v1, v0, Landroidx/media3/exoplayer/e;->e:I

    .line 17
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/k;->Z2()V

    .line 20
    invoke-virtual {p0, p1, p2}, Landroidx/media3/exoplayer/video/k;->G1(J)V

    .line 23
    return-void
.end method

.method public isReady()Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->v1()Z

    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    .line 7
    if-eqz v1, :cond_0

    .line 9
    invoke-interface {v1, v0}, Landroidx/media3/exoplayer/video/VideoSink;->z(Z)Z

    .line 12
    move-result v0

    .line 13
    return v0

    .line 14
    :cond_0
    if-eqz v0, :cond_2

    .line 16
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->S0()Landroidx/media3/exoplayer/mediacodec/u;

    .line 19
    move-result-object v1

    .line 20
    if-eqz v1, :cond_1

    .line 22
    iget-boolean v1, p0, Landroidx/media3/exoplayer/video/k;->u4:Z

    .line 24
    if-eqz v1, :cond_2

    .line 26
    :cond_1
    const/4 v0, 0x1

    .line 27
    return v0

    .line 28
    :cond_2
    iget-object v1, p0, Landroidx/media3/exoplayer/video/k;->M3:Landroidx/media3/exoplayer/video/v;

    .line 30
    invoke-virtual {v1, v0}, Landroidx/media3/exoplayer/video/v;->e(Z)Z

    .line 33
    move-result v0

    .line 34
    return v0
.end method

.method protected j0(JZZ)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    if-nez p3, :cond_0

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-interface {v0, v1}, Landroidx/media3/exoplayer/video/VideoSink;->B(Z)V

    .line 11
    :cond_0
    if-eqz p4, :cond_1

    .line 13
    iput-wide p1, p0, Landroidx/media3/exoplayer/video/k;->m4:J

    .line 15
    :cond_1
    invoke-super {p0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->j0(JZZ)V

    .line 18
    iget-object p1, p0, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    .line 20
    if-nez p1, :cond_2

    .line 22
    iget-object p1, p0, Landroidx/media3/exoplayer/video/k;->M3:Landroidx/media3/exoplayer/video/v;

    .line 24
    invoke-virtual {p1}, Landroidx/media3/exoplayer/video/v;->l()V

    .line 27
    :cond_2
    iget-object p1, p0, Landroidx/media3/exoplayer/video/k;->Q3:Landroidx/media3/exoplayer/video/w;

    .line 29
    if-eqz p1, :cond_3

    .line 31
    invoke-virtual {p1}, Landroidx/media3/exoplayer/video/w;->d()V

    .line 34
    :cond_3
    const/4 p1, 0x0

    .line 35
    if-eqz p3, :cond_5

    .line 37
    iget-object p2, p0, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    .line 39
    if-eqz p2, :cond_4

    .line 41
    invoke-interface {p2, p1}, Landroidx/media3/exoplayer/video/VideoSink;->C(Z)V

    .line 44
    goto :goto_0

    .line 45
    :cond_4
    iget-object p2, p0, Landroidx/media3/exoplayer/video/k;->M3:Landroidx/media3/exoplayer/video/v;

    .line 47
    invoke-virtual {p2, p1}, Landroidx/media3/exoplayer/video/v;->f(Z)V

    .line 50
    :cond_5
    :goto_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/k;->f3()V

    .line 53
    iput p1, p0, Landroidx/media3/exoplayer/video/k;->j4:I

    .line 55
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 60
    iput-wide p1, p0, Landroidx/media3/exoplayer/video/k;->C4:J

    .line 62
    return-void
.end method

.method protected k0()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-boolean v1, p0, Landroidx/media3/exoplayer/video/k;->I3:Z

    .line 7
    if-eqz v1, :cond_0

    .line 9
    invoke-interface {v0}, Landroidx/media3/exoplayer/video/VideoSink;->release()V

    .line 12
    :cond_0
    return-void
.end method

.method protected k2(Landroidx/media3/exoplayer/mediacodec/h0;Landroidx/media3/common/m0;)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/mediacodec/MediaCodecUtil$DecoderQueryException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->H3:Landroid/content/Context;

    .line 3
    invoke-static {v0, p1, p2}, Landroidx/media3/exoplayer/video/k;->D3(Landroid/content/Context;Landroidx/media3/exoplayer/mediacodec/h0;Landroidx/media3/common/m0;)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method protected l1(Landroidx/media3/decoder/DecoderInputBuffer;)V
    .locals 7
    .annotation build Landroid/annotation/TargetApi;
        value = 0x1d
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/video/k;->W3:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object p1, p1, Landroidx/media3/decoder/DecoderInputBuffer;->g:Ljava/nio/ByteBuffer;

    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x7

    .line 16
    if-lt v0, v1, :cond_2

    .line 18
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->get()B

    .line 21
    move-result v0

    .line 22
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->getShort()S

    .line 25
    move-result v1

    .line 26
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->getShort()S

    .line 29
    move-result v2

    .line 30
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->get()B

    .line 33
    move-result v3

    .line 34
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->get()B

    .line 37
    move-result v4

    .line 38
    const/4 v5, 0x0

    .line 39
    invoke-virtual {p1, v5}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 42
    const/16 v6, -0x4b

    .line 44
    if-ne v0, v6, :cond_2

    .line 46
    const/16 v0, 0x3c

    .line 48
    if-ne v1, v0, :cond_2

    .line 50
    const/4 v0, 0x1

    .line 51
    if-ne v2, v0, :cond_2

    .line 53
    const/4 v1, 0x4

    .line 54
    if-ne v3, v1, :cond_2

    .line 56
    if-eqz v4, :cond_1

    .line 58
    if-ne v4, v0, :cond_2

    .line 60
    :cond_1
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    .line 63
    move-result v0

    .line 64
    new-array v0, v0, [B

    .line 66
    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->get([B)Ljava/nio/ByteBuffer;

    .line 69
    invoke-virtual {p1, v5}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 72
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->S0()Landroidx/media3/exoplayer/mediacodec/u;

    .line 75
    move-result-object p1

    .line 76
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    invoke-static {p1, v0}, Landroidx/media3/exoplayer/video/k;->p3(Landroidx/media3/exoplayer/mediacodec/u;[B)V

    .line 82
    :cond_2
    :goto_0
    return-void
.end method

.method protected m0()V
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 7
    :try_start_0
    invoke-super {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->m0()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    iput-boolean v0, p0, Landroidx/media3/exoplayer/video/k;->Y3:Z

    .line 12
    iput-wide v1, p0, Landroidx/media3/exoplayer/video/k;->y4:J

    .line 14
    iput-wide v1, p0, Landroidx/media3/exoplayer/video/k;->C4:J

    .line 16
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/k;->l3()V

    .line 19
    return-void

    .line 20
    :catchall_0
    move-exception v3

    .line 21
    iput-boolean v0, p0, Landroidx/media3/exoplayer/video/k;->Y3:Z

    .line 23
    iput-wide v1, p0, Landroidx/media3/exoplayer/video/k;->y4:J

    .line 25
    iput-wide v1, p0, Landroidx/media3/exoplayer/video/k;->C4:J

    .line 27
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/k;->l3()V

    .line 30
    throw v3
.end method

.method protected m3(Landroidx/media3/exoplayer/mediacodec/u;IJ)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    const-string p3, "releaseOutputBuffer"

    .line 3
    invoke-static {p3}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 6
    const/4 p3, 0x1

    .line 7
    invoke-interface {p1, p2, p3}, Landroidx/media3/exoplayer/mediacodec/u;->releaseOutputBuffer(IZ)V

    .line 10
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 13
    iget-object p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->d3:Landroidx/media3/exoplayer/e;

    .line 15
    iget p2, p1, Landroidx/media3/exoplayer/e;->e:I

    .line 17
    add-int/2addr p2, p3

    .line 18
    iput p2, p1, Landroidx/media3/exoplayer/e;->e:I

    .line 20
    const/4 p1, 0x0

    .line 21
    iput p1, p0, Landroidx/media3/exoplayer/video/k;->j4:I

    .line 23
    iget-object p1, p0, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    .line 25
    if-nez p1, :cond_0

    .line 27
    iget-object p1, p0, Landroidx/media3/exoplayer/video/k;->r4:Landroidx/media3/common/b5;

    .line 29
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/video/k;->b3(Landroidx/media3/common/b5;)V

    .line 32
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/k;->Z2()V

    .line 35
    :cond_0
    return-void
.end method

.method protected n0()V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Landroidx/media3/exoplayer/video/k;->i4:I

    .line 4
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->V()Landroidx/media3/common/util/k;

    .line 7
    move-result-object v1

    .line 8
    invoke-interface {v1}, Landroidx/media3/common/util/k;->elapsedRealtime()J

    .line 11
    move-result-wide v1

    .line 12
    iput-wide v1, p0, Landroidx/media3/exoplayer/video/k;->h4:J

    .line 14
    const-wide/16 v1, 0x0

    .line 16
    iput-wide v1, p0, Landroidx/media3/exoplayer/video/k;->o4:J

    .line 18
    iput v0, p0, Landroidx/media3/exoplayer/video/k;->p4:I

    .line 20
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    .line 22
    if-eqz v0, :cond_0

    .line 24
    invoke-interface {v0}, Landroidx/media3/exoplayer/video/VideoSink;->s()V

    .line 27
    return-void

    .line 28
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->M3:Landroidx/media3/exoplayer/video/v;

    .line 30
    invoke-virtual {v0}, Landroidx/media3/exoplayer/video/v;->i()V

    .line 33
    return-void
.end method

.method public o(ILjava/lang/Object;)V
    .locals 2
    .param p2    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p1, v0, :cond_a

    .line 4
    const/4 v1, 0x7

    .line 5
    if-eq p1, v1, :cond_8

    .line 7
    const/16 v1, 0xa

    .line 9
    if-eq p1, v1, :cond_7

    .line 11
    const/4 v1, 0x4

    .line 12
    if-eq p1, v1, :cond_6

    .line 14
    const/4 v1, 0x5

    .line 15
    if-eq p1, v1, :cond_4

    .line 17
    const/16 v1, 0xd

    .line 19
    if-eq p1, v1, :cond_3

    .line 21
    const/16 v1, 0xe

    .line 23
    if-eq p1, v1, :cond_2

    .line 25
    packed-switch p1, :pswitch_data_0

    .line 28
    invoke-super {p0, p1, p2}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->o(ILjava/lang/Object;)V

    .line 31
    return-void

    .line 32
    :pswitch_0
    iget-object p1, p0, Landroidx/media3/exoplayer/video/k;->l4:Landroidx/media3/exoplayer/n5;

    .line 34
    const/4 v1, 0x0

    .line 35
    if-eqz p1, :cond_0

    .line 37
    iget-boolean p1, p1, Landroidx/media3/exoplayer/n5;->d:Z

    .line 39
    if-eqz p1, :cond_0

    .line 41
    move p1, v0

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    move p1, v1

    .line 44
    :goto_0
    check-cast p2, Landroidx/media3/exoplayer/n5;

    .line 46
    iput-object p2, p0, Landroidx/media3/exoplayer/video/k;->l4:Landroidx/media3/exoplayer/n5;

    .line 48
    if-eqz p2, :cond_1

    .line 50
    iget-boolean p2, p2, Landroidx/media3/exoplayer/n5;->d:Z

    .line 52
    if-eqz p2, :cond_1

    .line 54
    goto :goto_1

    .line 55
    :cond_1
    move v0, v1

    .line 56
    :goto_1
    if-eq p1, v0, :cond_9

    .line 58
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->m2()Z

    .line 61
    return-void

    .line 62
    :pswitch_1
    iget-object p1, p0, Landroidx/media3/exoplayer/video/k;->b4:Landroid/view/Surface;

    .line 64
    const/4 v1, 0x0

    .line 65
    invoke-direct {p0, v1}, Landroidx/media3/exoplayer/video/k;->q3(Ljava/lang/Object;)V

    .line 68
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    check-cast p2, Landroidx/media3/exoplayer/video/k;

    .line 73
    invoke-virtual {p2, v0, p1}, Landroidx/media3/exoplayer/video/k;->o(ILjava/lang/Object;)V

    .line 76
    return-void

    .line 77
    :pswitch_2
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 80
    check-cast p2, Ljava/lang/Integer;

    .line 82
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 85
    move-result p1

    .line 86
    iput p1, p0, Landroidx/media3/exoplayer/video/k;->t4:I

    .line 88
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/k;->E3()V

    .line 91
    return-void

    .line 92
    :cond_2
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 95
    check-cast p2, Landroidx/media3/common/util/v0;

    .line 97
    invoke-virtual {p2}, Landroidx/media3/common/util/v0;->c()I

    .line 100
    move-result p1

    .line 101
    if-eqz p1, :cond_9

    .line 103
    invoke-virtual {p2}, Landroidx/media3/common/util/v0;->b()I

    .line 106
    move-result p1

    .line 107
    if-eqz p1, :cond_9

    .line 109
    iput-object p2, p0, Landroidx/media3/exoplayer/video/k;->d4:Landroidx/media3/common/util/v0;

    .line 111
    iget-object p1, p0, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    .line 113
    if-eqz p1, :cond_9

    .line 115
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->b4:Landroid/view/Surface;

    .line 117
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 120
    invoke-interface {p1, v0, p2}, Landroidx/media3/exoplayer/video/VideoSink;->o(Landroid/view/Surface;Landroidx/media3/common/util/v0;)V

    .line 123
    return-void

    .line 124
    :cond_3
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 127
    check-cast p2, Ljava/util/List;

    .line 129
    invoke-virtual {p0, p2}, Landroidx/media3/exoplayer/video/k;->t3(Ljava/util/List;)V

    .line 132
    return-void

    .line 133
    :cond_4
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 136
    check-cast p2, Ljava/lang/Integer;

    .line 138
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 141
    move-result p1

    .line 142
    iput p1, p0, Landroidx/media3/exoplayer/video/k;->g4:I

    .line 144
    iget-object p2, p0, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    .line 146
    if-eqz p2, :cond_5

    .line 148
    invoke-interface {p2, p1}, Landroidx/media3/exoplayer/video/VideoSink;->t(I)V

    .line 151
    return-void

    .line 152
    :cond_5
    iget-object p2, p0, Landroidx/media3/exoplayer/video/k;->M3:Landroidx/media3/exoplayer/video/v;

    .line 154
    invoke-virtual {p2, p1}, Landroidx/media3/exoplayer/video/v;->m(I)V

    .line 157
    return-void

    .line 158
    :cond_6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 161
    check-cast p2, Ljava/lang/Integer;

    .line 163
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 166
    move-result p1

    .line 167
    iput p1, p0, Landroidx/media3/exoplayer/video/k;->f4:I

    .line 169
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->S0()Landroidx/media3/exoplayer/mediacodec/u;

    .line 172
    move-result-object p1

    .line 173
    if-eqz p1, :cond_9

    .line 175
    iget p2, p0, Landroidx/media3/exoplayer/video/k;->f4:I

    .line 177
    invoke-interface {p1, p2}, Landroidx/media3/exoplayer/mediacodec/u;->i(I)V

    .line 180
    return-void

    .line 181
    :cond_7
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 184
    check-cast p2, Ljava/lang/Integer;

    .line 186
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 189
    move-result p1

    .line 190
    iget p2, p0, Landroidx/media3/exoplayer/video/k;->v4:I

    .line 192
    if-eq p2, p1, :cond_9

    .line 194
    iput p1, p0, Landroidx/media3/exoplayer/video/k;->v4:I

    .line 196
    iget-boolean p1, p0, Landroidx/media3/exoplayer/video/k;->u4:Z

    .line 198
    if-eqz p1, :cond_9

    .line 200
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->O1()V

    .line 203
    return-void

    .line 204
    :cond_8
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 207
    check-cast p2, Landroidx/media3/exoplayer/video/u;

    .line 209
    iput-object p2, p0, Landroidx/media3/exoplayer/video/k;->x4:Landroidx/media3/exoplayer/video/u;

    .line 211
    iget-object p1, p0, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    .line 213
    if-eqz p1, :cond_9

    .line 215
    invoke-interface {p1, p2}, Landroidx/media3/exoplayer/video/VideoSink;->h(Landroidx/media3/exoplayer/video/u;)V

    .line 218
    :cond_9
    return-void

    .line 219
    :cond_a
    invoke-direct {p0, p2}, Landroidx/media3/exoplayer/video/k;->q3(Ljava/lang/Object;)V

    .line 222
    return-void

    .line 25
    :pswitch_data_0
    .packed-switch 0x10
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method protected o0()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/k;->Y2()V

    .line 4
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/k;->a3()V

    .line 7
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-interface {v0}, Landroidx/media3/exoplayer/video/VideoSink;->p()V

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->M3:Landroidx/media3/exoplayer/video/v;

    .line 17
    invoke-virtual {v0}, Landroidx/media3/exoplayer/video/v;->j()V

    .line 20
    :goto_0
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->Q3:Landroidx/media3/exoplayer/video/w;

    .line 22
    if-eqz v0, :cond_1

    .line 24
    invoke-virtual {v0}, Landroidx/media3/exoplayer/video/w;->d()V

    .line 27
    :cond_1
    return-void
.end method

.method protected o3(Landroidx/media3/exoplayer/mediacodec/u;IJJ)V
    .locals 0

    .prologue
    .line 1
    const-string p3, "releaseOutputBuffer"

    .line 3
    invoke-static {p3}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 6
    invoke-interface {p1, p2, p5, p6}, Landroidx/media3/exoplayer/mediacodec/u;->e(IJ)V

    .line 9
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 12
    iget-object p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->d3:Landroidx/media3/exoplayer/e;

    .line 14
    iget p2, p1, Landroidx/media3/exoplayer/e;->e:I

    .line 16
    add-int/lit8 p2, p2, 0x1

    .line 18
    iput p2, p1, Landroidx/media3/exoplayer/e;->e:I

    .line 20
    const/4 p1, 0x0

    .line 21
    iput p1, p0, Landroidx/media3/exoplayer/video/k;->j4:I

    .line 23
    iget-object p1, p0, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    .line 25
    if-nez p1, :cond_0

    .line 27
    iget-object p1, p0, Landroidx/media3/exoplayer/video/k;->r4:Landroidx/media3/common/b5;

    .line 29
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/video/k;->b3(Landroidx/media3/common/b5;)V

    .line 32
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/k;->Z2()V

    .line 35
    :cond_0
    return-void
.end method

.method protected p0([Landroidx/media3/common/m0;JJLandroidx/media3/exoplayer/source/s0$b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-super/range {p0 .. p6}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->p0([Landroidx/media3/common/m0;JJLandroidx/media3/exoplayer/source/s0$b;)V

    .line 4
    move-object p1, p0

    .line 5
    invoke-direct {p0, p6}, Landroidx/media3/exoplayer/video/k;->H3(Landroidx/media3/exoplayer/source/s0$b;)V

    .line 8
    iget-object p2, p1, Landroidx/media3/exoplayer/video/k;->Q3:Landroidx/media3/exoplayer/video/w;

    .line 10
    if-eqz p2, :cond_0

    .line 12
    invoke-virtual {p2}, Landroidx/media3/exoplayer/video/w;->d()V

    .line 15
    :cond_0
    return-void
.end method

.method protected q0(Landroidx/media3/common/o4;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->a0()Landroidx/media3/exoplayer/source/s0$b;

    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/video/k;->H3(Landroidx/media3/exoplayer/source/s0$b;)V

    .line 10
    :cond_0
    return-void
.end method

.method public r(JJ)Z
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/video/k;->x3(JJ)Z

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method protected s3(Landroidx/media3/exoplayer/mediacodec/u;Landroid/view/Surface;)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p1, p2}, Landroidx/media3/exoplayer/mediacodec/u;->l(Landroid/view/Surface;)V

    .line 4
    return-void
.end method

.method public t3(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/common/f0;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/common/z4;->h:Lcom/google/common/collect/k6;

    .line 3
    invoke-interface {p1, v0}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 9
    iget-object p1, p0, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    .line 11
    if-eqz p1, :cond_2

    .line 13
    invoke-interface {p1}, Landroidx/media3/exoplayer/video/VideoSink;->b0()Z

    .line 16
    move-result p1

    .line 17
    if-nez p1, :cond_0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    .line 22
    invoke-interface {p1}, Landroidx/media3/exoplayer/video/VideoSink;->e()V

    .line 25
    return-void

    .line 26
    :cond_1
    iput-object p1, p0, Landroidx/media3/exoplayer/video/k;->a4:Ljava/util/List;

    .line 28
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    .line 30
    if-eqz v0, :cond_2

    .line 32
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/video/VideoSink;->q(Ljava/util/List;)V

    .line 35
    :cond_2
    :goto_0
    return-void
.end method

.method protected v3(JJZ)Z
    .locals 0

    .prologue
    .line 1
    const-wide/32 p3, -0x7a120

    .line 4
    cmp-long p1, p1, p3

    .line 6
    if-gez p1, :cond_0

    .line 8
    if-nez p5, :cond_0

    .line 10
    const/4 p1, 0x1

    .line 11
    return p1

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    return p1
.end method

.method protected w3(JJZ)Z
    .locals 0

    .prologue
    .line 1
    const-wide/16 p3, -0x7530

    .line 3
    cmp-long p1, p1, p3

    .line 5
    if-gez p1, :cond_0

    .line 7
    if-nez p5, :cond_0

    .line 9
    const/4 p1, 0x1

    .line 10
    return p1

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    return p1
.end method

.method public x(JJZ)Z
    .locals 0

    .prologue
    .line 1
    invoke-virtual/range {p0 .. p5}, Landroidx/media3/exoplayer/video/k;->w3(JJZ)Z

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method protected x3(JJ)Z
    .locals 2

    .prologue
    .line 1
    const-wide/16 v0, -0x7530

    .line 3
    cmp-long p1, p1, v0

    .line 5
    if-gez p1, :cond_0

    .line 7
    const-wide/32 p1, 0x186a0

    .line 10
    cmp-long p1, p3, p1

    .line 12
    if-lez p1, :cond_0

    .line 14
    const/4 p1, 0x1

    .line 15
    return p1

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    return p1
.end method

.method protected y1(Landroidx/media3/common/m0;)Z
    .locals 2
    .annotation build Landroidx/annotation/i;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Landroidx/media3/exoplayer/video/VideoSink;->b0()Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    :try_start_0
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->X3:Landroidx/media3/exoplayer/video/VideoSink;

    .line 13
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/video/VideoSink;->m(Landroidx/media3/common/m0;)Z

    .line 16
    move-result p1
    :try_end_0
    .catch Landroidx/media3/exoplayer/video/VideoSink$VideoSinkException; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    return p1

    .line 18
    :catch_0
    move-exception v0

    .line 19
    const/16 v1, 0x1b58

    .line 21
    invoke-virtual {p0, v0, p1, v1}, Landroidx/media3/exoplayer/b;->T(Ljava/lang/Throwable;Landroidx/media3/common/m0;I)Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 24
    move-result-object p1

    .line 25
    throw p1

    .line 26
    :cond_0
    const/4 p1, 0x1

    .line 27
    return p1
.end method

.method protected y3()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method protected z0(Landroidx/media3/exoplayer/mediacodec/w;Landroidx/media3/common/m0;Landroidx/media3/common/m0;Z)Landroidx/media3/exoplayer/f;
    .locals 8

    .prologue
    .line 1
    invoke-virtual {p1, p2, p3}, Landroidx/media3/exoplayer/mediacodec/w;->e(Landroidx/media3/common/m0;Landroidx/media3/common/m0;)Landroidx/media3/exoplayer/f;

    .line 4
    move-result-object v0

    .line 5
    iget v1, v0, Landroidx/media3/exoplayer/f;->e:I

    .line 7
    iget-object v2, p0, Landroidx/media3/exoplayer/video/k;->U3:Landroidx/media3/exoplayer/video/k$e;

    .line 9
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    iget v3, p3, Landroidx/media3/common/m0;->w:I

    .line 14
    iget v4, v2, Landroidx/media3/exoplayer/video/k$e;->a:I

    .line 16
    if-gt v3, v4, :cond_0

    .line 18
    iget v3, p3, Landroidx/media3/common/m0;->x:I

    .line 20
    iget v4, v2, Landroidx/media3/exoplayer/video/k$e;->b:I

    .line 22
    if-le v3, v4, :cond_1

    .line 24
    :cond_0
    or-int/lit16 v1, v1, 0x100

    .line 26
    :cond_1
    invoke-static {p1, p3}, Landroidx/media3/exoplayer/video/k;->P2(Landroidx/media3/exoplayer/mediacodec/w;Landroidx/media3/common/m0;)I

    .line 29
    move-result v3

    .line 30
    iget v2, v2, Landroidx/media3/exoplayer/video/k$e;->c:I

    .line 32
    if-le v3, v2, :cond_2

    .line 34
    or-int/lit8 v1, v1, 0x40

    .line 36
    :cond_2
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/video/k;->u3(Landroidx/media3/exoplayer/mediacodec/w;Landroidx/media3/common/m0;Landroidx/media3/common/m0;Z)Z

    .line 39
    move-result p4

    .line 40
    if-eqz p4, :cond_3

    .line 42
    const/high16 p4, 0x10000

    .line 44
    or-int/2addr v1, p4

    .line 45
    :cond_3
    move v7, v1

    .line 46
    new-instance v2, Landroidx/media3/exoplayer/f;

    .line 48
    iget-object v3, p1, Landroidx/media3/exoplayer/mediacodec/w;->a:Ljava/lang/String;

    .line 50
    if-eqz v7, :cond_4

    .line 52
    const/4 p1, 0x0

    .line 53
    :goto_0
    move v6, p1

    .line 54
    move-object v4, p2

    .line 55
    move-object v5, p3

    .line 56
    goto :goto_1

    .line 57
    :cond_4
    iget p1, v0, Landroidx/media3/exoplayer/f;->d:I

    .line 59
    goto :goto_0

    .line 60
    :goto_1
    invoke-direct/range {v2 .. v7}, Landroidx/media3/exoplayer/f;-><init>(Ljava/lang/String;Landroidx/media3/common/m0;Landroidx/media3/common/m0;II)V

    .line 63
    return-object v2
.end method

.method protected z1(Ljava/lang/Exception;)V
    .locals 2

    .prologue
    .line 1
    const-string v0, "MediaCodecVideoRenderer"

    .line 3
    const-string v1, "Video codec error"

    .line 5
    invoke-static {v0, v1, p1}, Landroidx/media3/common/util/c0;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 8
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k;->J3:Landroidx/media3/exoplayer/video/r0$a;

    .line 10
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/video/r0$a;->t(Ljava/lang/Exception;)V

    .line 13
    return-void
.end method

.method protected z3(Landroidx/media3/exoplayer/mediacodec/w;)Z
    .locals 2

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x23

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    iget-boolean p1, p1, Landroidx/media3/exoplayer/mediacodec/w;->k:Z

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
