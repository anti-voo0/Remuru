.class public Landroidx/media3/exoplayer/h;
.super Ljava/lang/Object;
.source "DefaultLoadControl.java"

# interfaces
.implements Landroidx/media3/exoplayer/v3;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/h$c;,
        Landroidx/media3/exoplayer/h$b;,
        Landroidx/media3/exoplayer/h$a;
    }
.end annotation


# static fields
.field public static final A:I = 0x7d0

.field public static final B:I = 0x3e8

.field public static final C:I = -0x1

.field public static final D:Z = false

.field public static final E:Z = true

.field public static final F:I = 0x0

.field public static final G:Z = false

.field public static final H:I = 0x7d00000

.field public static final I:I = 0x12c0000

.field public static final J:I = 0xc80000

.field public static final K:I = 0x20000

.field public static final L:I = 0x20000

.field public static final M:I = 0x20000

.field public static final N:I = 0x1900000

.field public static final O:I = 0x89a0000

.field public static final P:I = 0xc80000

.field public static final Q:I = 0xc880000

.field public static final R:I = 0x8980000

.field public static final S:Lcom/google/common/collect/k6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/k6<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final u:I = 0xc350

.field public static final v:I = 0x3e8

.field public static final w:I = 0xc350

.field public static final x:I = 0xc350

.field public static final y:I = 0x3e8

.field public static final z:I = 0x3e8


# instance fields
.field private final b:Landroidx/media3/common/o4$d;

.field private final c:Landroidx/media3/common/o4$b;

.field private final d:Landroidx/media3/exoplayer/upstream/i;

.field private final e:J

.field private final f:J

.field private final g:J

.field private final h:J

.field private final i:J

.field private final j:J

.field private final k:J

.field private final l:J

.field private final m:I

.field private final n:Z

.field private final o:Z

.field private final p:J

.field private final q:Z

.field private final r:Lcom/google/common/collect/m6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/m6<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final s:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "Landroidx/media3/exoplayer/analytics/j4;",
            "Landroidx/media3/exoplayer/h$c;",
            ">;"
        }
    .end annotation
.end field

.field private t:J


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .prologue
    .line 1
    const-string v4, "rawresource"

    .line 3
    const-string v5, "asset"

    .line 5
    const-string v0, "file"

    .line 7
    const-string v1, "content"

    .line 9
    const-string v2, "data"

    .line 11
    const-string v3, "android.resource"

    .line 13
    invoke-static/range {v0 .. v5}, Lcom/google/common/collect/k6;->T(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Landroidx/media3/exoplayer/h;->S:Lcom/google/common/collect/k6;

    .line 19
    return-void
.end method

.method public constructor <init>()V
    .locals 15

    .prologue
    .line 1
    new-instance v1, Landroidx/media3/exoplayer/upstream/i;

    const/4 v0, 0x0

    const/4 v2, 0x1

    const/high16 v3, 0x10000

    .line 2
    invoke-direct {v1, v2, v3, v0}, Landroidx/media3/exoplayer/upstream/i;-><init>(ZII)V

    const/4 v13, 0x0

    const/4 v14, 0x0

    const v2, 0xc350

    const/16 v3, 0x3e8

    const v4, 0xc350

    const v5, 0xc350

    const/16 v6, 0x3e8

    const/16 v7, 0x3e8

    const/16 v8, 0x7d0

    const/16 v9, 0x3e8

    const/4 v10, -0x1

    const/4 v11, 0x0

    const/4 v12, 0x1

    move-object v0, p0

    .line 3
    invoke-direct/range {v0 .. v14}, Landroidx/media3/exoplayer/h;-><init>(Landroidx/media3/exoplayer/upstream/i;IIIIIIIIIZZIZ)V

    return-void
.end method

.method protected constructor <init>(Landroidx/media3/exoplayer/upstream/i;IIIIIIIIIZZIZ)V
    .locals 16

    .prologue
    .line 35
    invoke-static {}, Lcom/google/common/collect/m6;->r()Lcom/google/common/collect/m6;

    move-result-object v15

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move/from16 v2, p2

    move/from16 v3, p3

    move/from16 v4, p4

    move/from16 v5, p5

    move/from16 v6, p6

    move/from16 v7, p7

    move/from16 v8, p8

    move/from16 v9, p9

    move/from16 v10, p10

    move/from16 v11, p11

    move/from16 v12, p12

    move/from16 v13, p13

    move/from16 v14, p14

    .line 36
    invoke-direct/range {v0 .. v15}, Landroidx/media3/exoplayer/h;-><init>(Landroidx/media3/exoplayer/upstream/i;IIIIIIIIIZZIZLjava/util/Map;)V

    return-void
.end method

.method protected constructor <init>(Landroidx/media3/exoplayer/upstream/i;IIIIIIIIIZZIZLjava/util/Map;)V
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/upstream/i;",
            "IIIIIIIIIZZIZ",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .prologue
    move-object/from16 v0, p0

    move/from16 v1, p2

    move/from16 v2, p3

    move/from16 v3, p4

    move/from16 v4, p5

    move/from16 v5, p6

    move/from16 v6, p7

    move/from16 v7, p8

    move/from16 v8, p9

    move/from16 v9, p13

    .line 4
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    const/4 v10, 0x0

    .line 5
    const-string v11, "bufferForPlaybackMs"

    const-string v12, "0"

    invoke-static {v5, v10, v11, v12}, Landroidx/media3/exoplayer/h;->z(IILjava/lang/String;Ljava/lang/String;)V

    .line 6
    const-string v13, "bufferForPlaybackForLocalPlaybackMs"

    invoke-static {v6, v10, v13, v12}, Landroidx/media3/exoplayer/h;->z(IILjava/lang/String;Ljava/lang/String;)V

    .line 7
    const-string v14, "bufferForPlaybackAfterRebufferMs"

    invoke-static {v7, v10, v14, v12}, Landroidx/media3/exoplayer/h;->z(IILjava/lang/String;Ljava/lang/String;)V

    .line 8
    const-string v15, "bufferForPlaybackAfterRebufferForLocalPlaybackMs"

    invoke-static {v8, v10, v15, v12}, Landroidx/media3/exoplayer/h;->z(IILjava/lang/String;Ljava/lang/String;)V

    .line 9
    const-string v10, "minBufferMs"

    invoke-static {v1, v5, v10, v11}, Landroidx/media3/exoplayer/h;->z(IILjava/lang/String;Ljava/lang/String;)V

    .line 10
    const-string v11, "minBufferForLocalPlaybackMs"

    invoke-static {v2, v6, v11, v13}, Landroidx/media3/exoplayer/h;->z(IILjava/lang/String;Ljava/lang/String;)V

    .line 11
    invoke-static {v1, v7, v10, v14}, Landroidx/media3/exoplayer/h;->z(IILjava/lang/String;Ljava/lang/String;)V

    .line 12
    invoke-static {v2, v8, v11, v15}, Landroidx/media3/exoplayer/h;->z(IILjava/lang/String;Ljava/lang/String;)V

    .line 13
    const-string v13, "maxBufferMs"

    invoke-static {v3, v1, v13, v10}, Landroidx/media3/exoplayer/h;->z(IILjava/lang/String;Ljava/lang/String;)V

    .line 14
    const-string v10, "maxBufferForLocalPlaybackMs"

    invoke-static {v4, v2, v10, v11}, Landroidx/media3/exoplayer/h;->z(IILjava/lang/String;Ljava/lang/String;)V

    .line 15
    const-string v10, "backBufferDurationMs"

    const/4 v11, 0x0

    invoke-static {v9, v11, v10, v12}, Landroidx/media3/exoplayer/h;->z(IILjava/lang/String;Ljava/lang/String;)V

    .line 16
    new-instance v10, Landroidx/media3/common/o4$d;

    invoke-direct {v10}, Landroidx/media3/common/o4$d;-><init>()V

    iput-object v10, v0, Landroidx/media3/exoplayer/h;->b:Landroidx/media3/common/o4$d;

    .line 17
    new-instance v10, Landroidx/media3/common/o4$b;

    invoke-direct {v10}, Landroidx/media3/common/o4$b;-><init>()V

    iput-object v10, v0, Landroidx/media3/exoplayer/h;->c:Landroidx/media3/common/o4$b;

    move-object/from16 v10, p1

    .line 18
    iput-object v10, v0, Landroidx/media3/exoplayer/h;->d:Landroidx/media3/exoplayer/upstream/i;

    int-to-long v10, v1

    .line 19
    invoke-static {v10, v11}, Landroidx/media3/common/util/r1;->N1(J)J

    move-result-wide v10

    iput-wide v10, v0, Landroidx/media3/exoplayer/h;->e:J

    int-to-long v1, v2

    .line 20
    invoke-static {v1, v2}, Landroidx/media3/common/util/r1;->N1(J)J

    move-result-wide v1

    iput-wide v1, v0, Landroidx/media3/exoplayer/h;->f:J

    int-to-long v1, v3

    .line 21
    invoke-static {v1, v2}, Landroidx/media3/common/util/r1;->N1(J)J

    move-result-wide v1

    iput-wide v1, v0, Landroidx/media3/exoplayer/h;->g:J

    int-to-long v1, v4

    .line 22
    invoke-static {v1, v2}, Landroidx/media3/common/util/r1;->N1(J)J

    move-result-wide v1

    iput-wide v1, v0, Landroidx/media3/exoplayer/h;->h:J

    int-to-long v1, v5

    .line 23
    invoke-static {v1, v2}, Landroidx/media3/common/util/r1;->N1(J)J

    move-result-wide v1

    iput-wide v1, v0, Landroidx/media3/exoplayer/h;->i:J

    int-to-long v1, v6

    .line 24
    invoke-static {v1, v2}, Landroidx/media3/common/util/r1;->N1(J)J

    move-result-wide v1

    iput-wide v1, v0, Landroidx/media3/exoplayer/h;->j:J

    int-to-long v1, v7

    .line 25
    invoke-static {v1, v2}, Landroidx/media3/common/util/r1;->N1(J)J

    move-result-wide v1

    iput-wide v1, v0, Landroidx/media3/exoplayer/h;->k:J

    int-to-long v1, v8

    .line 26
    invoke-static {v1, v2}, Landroidx/media3/common/util/r1;->N1(J)J

    move-result-wide v1

    iput-wide v1, v0, Landroidx/media3/exoplayer/h;->l:J

    move/from16 v1, p10

    .line 27
    iput v1, v0, Landroidx/media3/exoplayer/h;->m:I

    move/from16 v1, p11

    .line 28
    iput-boolean v1, v0, Landroidx/media3/exoplayer/h;->n:Z

    move/from16 v1, p12

    .line 29
    iput-boolean v1, v0, Landroidx/media3/exoplayer/h;->o:Z

    int-to-long v1, v9

    .line 30
    invoke-static {v1, v2}, Landroidx/media3/common/util/r1;->N1(J)J

    move-result-wide v1

    iput-wide v1, v0, Landroidx/media3/exoplayer/h;->p:J

    move/from16 v1, p14

    .line 31
    iput-boolean v1, v0, Landroidx/media3/exoplayer/h;->q:Z

    .line 32
    new-instance v1, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v1, v0, Landroidx/media3/exoplayer/h;->s:Ljava/util/concurrent/ConcurrentHashMap;

    .line 33
    invoke-static/range {p15 .. p15}, Lcom/google/common/collect/m6;->h(Ljava/util/Map;)Lcom/google/common/collect/m6;

    move-result-object v1

    iput-object v1, v0, Landroidx/media3/exoplayer/h;->r:Lcom/google/common/collect/m6;

    const-wide/16 v1, -0x1

    .line 34
    iput-wide v1, v0, Landroidx/media3/exoplayer/h;->t:J

    return-void
.end method

.method private D(Z)J
    .locals 2

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    iget-wide v0, p0, Landroidx/media3/exoplayer/h;->l:J

    .line 5
    return-wide v0

    .line 6
    :cond_0
    iget-wide v0, p0, Landroidx/media3/exoplayer/h;->k:J

    .line 8
    return-wide v0
.end method

.method private E(Z)J
    .locals 2

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    iget-wide v0, p0, Landroidx/media3/exoplayer/h;->j:J

    .line 5
    return-wide v0

    .line 6
    :cond_0
    iget-wide v0, p0, Landroidx/media3/exoplayer/h;->i:J

    .line 8
    return-wide v0
.end method

.method private static F(IZ)I
    .locals 2

    .prologue
    .line 1
    const/high16 v0, 0xc80000

    .line 3
    const/high16 v1, 0x20000

    .line 5
    packed-switch p0, :pswitch_data_0

    .line 8
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 10
    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 13
    throw p0

    .line 14
    :pswitch_0
    return v1

    .line 15
    :pswitch_1
    const/high16 p0, 0x1900000

    .line 17
    return p0

    .line 18
    :pswitch_2
    return v1

    .line 19
    :pswitch_3
    if-eqz p1, :cond_0

    .line 21
    const/high16 p0, 0x12c0000

    .line 23
    return p0

    .line 24
    :cond_0
    const/high16 p0, 0x7d00000

    .line 26
    return p0

    .line 27
    :pswitch_4
    return v0

    .line 28
    :pswitch_5
    const/high16 p0, 0x89a0000

    .line 30
    return p0

    .line 31
    :pswitch_6
    return v0

    .line 32
    :pswitch_7
    const/4 p0, 0x0

    .line 33
    return p0

    .line 5
    nop

    :pswitch_data_0
    .packed-switch -0x2
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method private G(Z)J
    .locals 2

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    iget-wide v0, p0, Landroidx/media3/exoplayer/h;->h:J

    .line 5
    return-wide v0

    .line 6
    :cond_0
    iget-wide v0, p0, Landroidx/media3/exoplayer/h;->g:J

    .line 8
    return-wide v0
.end method

.method private H(Z)J
    .locals 2

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    iget-wide v0, p0, Landroidx/media3/exoplayer/h;->f:J

    .line 5
    return-wide v0

    .line 6
    :cond_0
    iget-wide v0, p0, Landroidx/media3/exoplayer/h;->e:J

    .line 8
    return-wide v0
.end method

.method private I(Landroidx/media3/exoplayer/analytics/j4;)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/h;->s:Ljava/util/concurrent/ConcurrentHashMap;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroidx/media3/exoplayer/h$c;

    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    iget p1, p1, Landroidx/media3/exoplayer/h$c;->c:I

    .line 14
    return p1
.end method

.method private J(Landroidx/media3/exoplayer/analytics/j4;)I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/h;->r:Lcom/google/common/collect/m6;

    .line 3
    iget-object p1, p1, Landroidx/media3/exoplayer/analytics/j4;->a:Ljava/lang/String;

    .line 5
    invoke-virtual {v0, p1}, Lcom/google/common/collect/m6;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Ljava/lang/Integer;

    .line 11
    if-eqz p1, :cond_0

    .line 13
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 16
    move-result v0

    .line 17
    const/4 v1, -0x1

    .line 18
    if-eq v0, v1, :cond_0

    .line 20
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 23
    move-result p1

    .line 24
    return p1

    .line 25
    :cond_0
    iget p1, p0, Landroidx/media3/exoplayer/h;->m:I

    .line 27
    return p1
.end method

.method private K(Landroidx/media3/exoplayer/analytics/j4;)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/h;->s:Ljava/util/concurrent/ConcurrentHashMap;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroidx/media3/exoplayer/h$c;

    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-virtual {p1}, Landroidx/media3/exoplayer/h$c;->b()I

    .line 15
    move-result p1

    .line 16
    iget-object v0, p0, Landroidx/media3/exoplayer/h;->d:Landroidx/media3/exoplayer/upstream/i;

    .line 18
    invoke-virtual {v0}, Landroidx/media3/exoplayer/upstream/i;->f()I

    .line 21
    move-result v0

    .line 22
    mul-int/2addr v0, p1

    .line 23
    return v0
.end method

.method private L(Landroidx/media3/exoplayer/v3$a;)Z
    .locals 4

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/media3/exoplayer/v3$a;->b:Landroidx/media3/common/o4;

    .line 3
    iget-object v1, p1, Landroidx/media3/exoplayer/v3$a;->c:Landroidx/media3/exoplayer/source/s0$b;

    .line 5
    iget-object v1, v1, Landroidx/media3/exoplayer/source/s0$b;->a:Ljava/lang/Object;

    .line 7
    iget-object v2, p0, Landroidx/media3/exoplayer/h;->c:Landroidx/media3/common/o4$b;

    .line 9
    invoke-virtual {v0, v1, v2}, Landroidx/media3/common/o4;->o(Ljava/lang/Object;Landroidx/media3/common/o4$b;)Landroidx/media3/common/o4$b;

    .line 12
    move-result-object v0

    .line 13
    iget v0, v0, Landroidx/media3/common/o4$b;->c:I

    .line 15
    iget-object p1, p1, Landroidx/media3/exoplayer/v3$a;->b:Landroidx/media3/common/o4;

    .line 17
    iget-object v1, p0, Landroidx/media3/exoplayer/h;->b:Landroidx/media3/common/o4$d;

    .line 19
    const-wide/16 v2, 0x0

    .line 21
    invoke-virtual {p1, v0, v1, v2, v3}, Landroidx/media3/common/o4;->x(ILandroidx/media3/common/o4$d;J)Landroidx/media3/common/o4$d;

    .line 24
    move-result-object p1

    .line 25
    iget-object p1, p1, Landroidx/media3/common/o4$d;->c:Landroidx/media3/common/z0;

    .line 27
    iget-object p1, p1, Landroidx/media3/common/z0;->b:Landroidx/media3/common/z0$h;

    .line 29
    const/4 v0, 0x0

    .line 30
    if-nez p1, :cond_0

    .line 32
    return v0

    .line 33
    :cond_0
    iget-object p1, p1, Landroidx/media3/common/z0$h;->a:Landroid/net/Uri;

    .line 35
    invoke-virtual {p1}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 38
    move-result-object p1

    .line 39
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_2

    .line 45
    sget-object v1, Landroidx/media3/exoplayer/h;->S:Lcom/google/common/collect/k6;

    .line 47
    invoke-virtual {v1, p1}, Lcom/google/common/collect/k6;->contains(Ljava/lang/Object;)Z

    .line 50
    move-result p1

    .line 51
    if-eqz p1, :cond_1

    .line 53
    goto :goto_0

    .line 54
    :cond_1
    return v0

    .line 55
    :cond_2
    :goto_0
    const/4 p1, 0x1

    .line 56
    return p1
.end method

.method private M(Z)Z
    .locals 0

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    iget-boolean p1, p0, Landroidx/media3/exoplayer/h;->o:Z

    .line 5
    return p1

    .line 6
    :cond_0
    iget-boolean p1, p0, Landroidx/media3/exoplayer/h;->n:Z

    .line 8
    return p1
.end method

.method private N(Landroidx/media3/exoplayer/analytics/j4;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/h;->s:Ljava/util/concurrent/ConcurrentHashMap;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/media3/exoplayer/h$c;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget v1, v0, Landroidx/media3/exoplayer/h$c;->a:I

    .line 13
    add-int/lit8 v1, v1, -0x1

    .line 15
    iput v1, v0, Landroidx/media3/exoplayer/h$c;->a:I

    .line 17
    if-nez v1, :cond_0

    .line 19
    iget-object v0, p0, Landroidx/media3/exoplayer/h;->s:Ljava/util/concurrent/ConcurrentHashMap;

    .line 21
    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    invoke-direct {p0}, Landroidx/media3/exoplayer/h;->P()V

    .line 27
    :cond_0
    return-void
.end method

.method private O(Landroidx/media3/exoplayer/analytics/j4;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/h;->s:Ljava/util/concurrent/ConcurrentHashMap;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/media3/exoplayer/h$c;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/h;->J(Landroidx/media3/exoplayer/analytics/j4;)I

    .line 15
    move-result p1

    .line 16
    const/4 v1, -0x1

    .line 17
    if-eq p1, v1, :cond_0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/high16 p1, 0xc80000

    .line 22
    :goto_0
    iput p1, v0, Landroidx/media3/exoplayer/h$c;->c:I

    .line 24
    const/4 p1, 0x0

    .line 25
    iput-boolean p1, v0, Landroidx/media3/exoplayer/h$c;->b:Z

    .line 27
    return-void
.end method

.method private P()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/h;->s:Ljava/util/concurrent/ConcurrentHashMap;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentHashMap;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/h;->d:Landroidx/media3/exoplayer/upstream/i;

    .line 11
    invoke-virtual {v0}, Landroidx/media3/exoplayer/upstream/i;->g()V

    .line 14
    return-void

    .line 15
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/h;->d:Landroidx/media3/exoplayer/upstream/i;

    .line 17
    invoke-virtual {p0}, Landroidx/media3/exoplayer/h;->C()I

    .line 20
    move-result v1

    .line 21
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/upstream/i;->h(I)V

    .line 24
    return-void
.end method

.method static synthetic a(IILjava/lang/String;Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/media3/exoplayer/h;->z(IILjava/lang/String;Ljava/lang/String;)V

    .line 4
    return-void
.end method

.method static synthetic w(Landroidx/media3/exoplayer/h;)Landroidx/media3/exoplayer/upstream/i;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/h;->d:Landroidx/media3/exoplayer/upstream/i;

    .line 3
    return-object p0
.end method

.method static synthetic x(Landroidx/media3/exoplayer/h;)Ljava/util/concurrent/ConcurrentHashMap;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/h;->s:Ljava/util/concurrent/ConcurrentHashMap;

    .line 3
    return-object p0
.end method

.method static synthetic y(Landroidx/media3/exoplayer/h;Landroidx/media3/exoplayer/analytics/j4;)I
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/h;->K(Landroidx/media3/exoplayer/analytics/j4;)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static z(IILjava/lang/String;Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    if-lt p0, p1, :cond_0

    .line 3
    const/4 p0, 0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/4 p0, 0x0

    .line 6
    :goto_0
    const-string p1, "%s cannot be less than %s"

    .line 8
    invoke-static {p0, p1, p2, p3}, Lcom/google/common/base/j0;->y(ZLjava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 11
    return-void
.end method


# virtual methods
.method protected A(Landroidx/media3/exoplayer/v3$a;[Landroidx/media3/exoplayer/trackselection/v;)I
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/h;->L(Landroidx/media3/exoplayer/v3$a;)Z

    .line 4
    move-result p1

    .line 5
    array-length v0, p2

    .line 6
    const/4 v1, 0x0

    .line 7
    move v2, v1

    .line 8
    :goto_0
    if-ge v1, v0, :cond_1

    .line 10
    aget-object v3, p2, v1

    .line 12
    if-eqz v3, :cond_0

    .line 14
    invoke-interface {v3}, Landroidx/media3/exoplayer/trackselection/b0;->i()Landroidx/media3/common/q4;

    .line 17
    move-result-object v3

    .line 18
    iget v3, v3, Landroidx/media3/common/q4;->c:I

    .line 20
    invoke-static {v3, p1}, Landroidx/media3/exoplayer/h;->F(IZ)I

    .line 23
    move-result v3

    .line 24
    add-int/2addr v2, v3

    .line 25
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/high16 p1, 0xc80000

    .line 30
    const/high16 p2, 0xc880000

    .line 32
    invoke-static {v2, p1, p2}, Landroidx/media3/common/util/r1;->x(III)I

    .line 35
    move-result p1

    .line 36
    return p1
.end method

.method protected B([Landroidx/media3/exoplayer/trackselection/v;)I
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    const/4 p1, -0x1

    .line 2
    return p1
.end method

.method C()I
    .locals 3
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/h;->s:Ljava/util/concurrent/ConcurrentHashMap;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentHashMap;->values()Ljava/util/Collection;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 10
    move-result-object v0

    .line 11
    const/4 v1, 0x0

    .line 12
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_0

    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Landroidx/media3/exoplayer/h$c;

    .line 24
    iget v2, v2, Landroidx/media3/exoplayer/h$c;->c:I

    .line 26
    add-int/2addr v1, v2

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    return v1
.end method

.method public f(Landroidx/media3/exoplayer/analytics/j4;)V
    .locals 6

    .prologue
    .line 1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Thread;->getId()J

    .line 8
    move-result-wide v0

    .line 9
    iget-wide v2, p0, Landroidx/media3/exoplayer/h;->t:J

    .line 11
    const-wide/16 v4, -0x1

    .line 13
    cmp-long v4, v2, v4

    .line 15
    const/4 v5, 0x1

    .line 16
    if-eqz v4, :cond_1

    .line 18
    cmp-long v2, v2, v0

    .line 20
    if-nez v2, :cond_0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v2, 0x0

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    :goto_0
    move v2, v5

    .line 26
    :goto_1
    const-string v3, "Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper)."

    .line 28
    invoke-static {v2, v3}, Lcom/google/common/base/j0;->h0(ZLjava/lang/Object;)V

    .line 31
    iput-wide v0, p0, Landroidx/media3/exoplayer/h;->t:J

    .line 33
    iget-object v0, p0, Landroidx/media3/exoplayer/h;->s:Ljava/util/concurrent/ConcurrentHashMap;

    .line 35
    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    move-result-object v0

    .line 39
    check-cast v0, Landroidx/media3/exoplayer/h$c;

    .line 41
    if-nez v0, :cond_2

    .line 43
    iget-object v0, p0, Landroidx/media3/exoplayer/h;->s:Ljava/util/concurrent/ConcurrentHashMap;

    .line 45
    new-instance v1, Landroidx/media3/exoplayer/h$c;

    .line 47
    invoke-direct {v1}, Landroidx/media3/exoplayer/h$c;-><init>()V

    .line 50
    invoke-virtual {v0, p1, v1}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    goto :goto_2

    .line 54
    :cond_2
    iget v1, v0, Landroidx/media3/exoplayer/h$c;->a:I

    .line 56
    add-int/2addr v1, v5

    .line 57
    iput v1, v0, Landroidx/media3/exoplayer/h$c;->a:I

    .line 59
    :goto_2
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/h;->O(Landroidx/media3/exoplayer/analytics/j4;)V

    .line 62
    return-void
.end method

.method public h(Landroidx/media3/exoplayer/v3$a;)Z
    .locals 14

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/media3/exoplayer/v3$a;->a:Landroidx/media3/exoplayer/analytics/j4;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/h;->s:Ljava/util/concurrent/ConcurrentHashMap;

    .line 5
    invoke-virtual {v1, v0}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Landroidx/media3/exoplayer/h$c;

    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/h;->K(Landroidx/media3/exoplayer/analytics/j4;)I

    .line 17
    move-result v2

    .line 18
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/h;->I(Landroidx/media3/exoplayer/analytics/j4;)I

    .line 21
    move-result v3

    .line 22
    const/4 v4, 0x0

    .line 23
    const/4 v5, 0x1

    .line 24
    if-lt v2, v3, :cond_0

    .line 26
    move v2, v5

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move v2, v4

    .line 29
    :goto_0
    sget-object v3, Landroidx/media3/exoplayer/analytics/j4;->d:Landroidx/media3/exoplayer/analytics/j4;

    .line 31
    invoke-virtual {v0, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_1

    .line 37
    xor-int/lit8 p1, v2, 0x1

    .line 39
    return p1

    .line 40
    :cond_1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/h;->L(Landroidx/media3/exoplayer/v3$a;)Z

    .line 43
    move-result v0

    .line 44
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/h;->H(Z)J

    .line 47
    move-result-wide v6

    .line 48
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/h;->G(Z)J

    .line 51
    move-result-wide v8

    .line 52
    iget v3, p1, Landroidx/media3/exoplayer/v3$a;->f:F

    .line 54
    const/high16 v10, 0x3f800000    # 1.0f

    .line 56
    cmpl-float v10, v3, v10

    .line 58
    if-lez v10, :cond_2

    .line 60
    invoke-static {v6, v7, v3}, Landroidx/media3/common/util/r1;->F0(JF)J

    .line 63
    move-result-wide v6

    .line 64
    invoke-static {v6, v7, v8, v9}, Ljava/lang/Math;->min(JJ)J

    .line 67
    move-result-wide v6

    .line 68
    :cond_2
    const-wide/32 v10, 0x7a120

    .line 71
    invoke-static {v6, v7, v10, v11}, Ljava/lang/Math;->max(JJ)J

    .line 74
    move-result-wide v6

    .line 75
    iget-wide v12, p1, Landroidx/media3/exoplayer/v3$a;->e:J

    .line 77
    cmp-long v3, v12, v6

    .line 79
    if-gez v3, :cond_5

    .line 81
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/h;->M(Z)Z

    .line 84
    move-result v0

    .line 85
    if-nez v0, :cond_3

    .line 87
    if-nez v2, :cond_4

    .line 89
    :cond_3
    move v4, v5

    .line 90
    :cond_4
    iput-boolean v4, v1, Landroidx/media3/exoplayer/h$c;->b:Z

    .line 92
    if-nez v4, :cond_7

    .line 94
    iget-wide v2, p1, Landroidx/media3/exoplayer/v3$a;->e:J

    .line 96
    cmp-long p1, v2, v10

    .line 98
    if-gez p1, :cond_7

    .line 100
    const-string p1, "DefaultLoadControl"

    .line 102
    const-string v0, "Target buffer size reached with less than 500ms of buffered media data."

    .line 104
    invoke-static {p1, v0}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 107
    goto :goto_1

    .line 108
    :cond_5
    cmp-long p1, v12, v8

    .line 110
    if-gez p1, :cond_6

    .line 112
    if-eqz v2, :cond_7

    .line 114
    :cond_6
    iput-boolean v4, v1, Landroidx/media3/exoplayer/h$c;->b:Z

    .line 116
    :cond_7
    :goto_1
    iget-boolean p1, v1, Landroidx/media3/exoplayer/h$c;->b:Z

    .line 118
    return p1
.end method

.method public j(Landroidx/media3/exoplayer/analytics/j4;Landroidx/media3/common/o4;Landroidx/media3/exoplayer/source/s0$b;J)Z
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/h;->s:Ljava/util/concurrent/ConcurrentHashMap;

    .line 3
    invoke-virtual {p1}, Ljava/util/concurrent/ConcurrentHashMap;->values()Ljava/util/Collection;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 10
    move-result-object p1

    .line 11
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    move-result p2

    .line 15
    if-eqz p2, :cond_1

    .line 17
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    move-result-object p2

    .line 21
    check-cast p2, Landroidx/media3/exoplayer/h$c;

    .line 23
    iget-boolean p2, p2, Landroidx/media3/exoplayer/h$c;->b:Z

    .line 25
    if-eqz p2, :cond_0

    .line 27
    const/4 p1, 0x0

    .line 28
    return p1

    .line 29
    :cond_1
    const/4 p1, 0x1

    .line 30
    return p1
.end method

.method public l(Landroidx/media3/exoplayer/analytics/j4;)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/h;->p:J

    .line 3
    return-wide v0
.end method

.method public m(Landroidx/media3/exoplayer/v3$a;)Z
    .locals 9

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/h;->L(Landroidx/media3/exoplayer/v3$a;)Z

    .line 4
    move-result v0

    .line 5
    iget-wide v1, p1, Landroidx/media3/exoplayer/v3$a;->e:J

    .line 7
    iget v3, p1, Landroidx/media3/exoplayer/v3$a;->f:F

    .line 9
    invoke-static {v1, v2, v3}, Landroidx/media3/common/util/r1;->M0(JF)J

    .line 12
    move-result-wide v1

    .line 13
    iget-boolean v3, p1, Landroidx/media3/exoplayer/v3$a;->h:Z

    .line 15
    if-eqz v3, :cond_0

    .line 17
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/h;->D(Z)J

    .line 20
    move-result-wide v3

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/h;->E(Z)J

    .line 25
    move-result-wide v3

    .line 26
    :goto_0
    iget-wide v5, p1, Landroidx/media3/exoplayer/v3$a;->i:J

    .line 28
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 33
    cmp-long v7, v5, v7

    .line 35
    if-eqz v7, :cond_1

    .line 37
    const-wide/16 v7, 0x2

    .line 39
    div-long/2addr v5, v7

    .line 40
    invoke-static {v5, v6, v3, v4}, Ljava/lang/Math;->min(JJ)J

    .line 43
    move-result-wide v3

    .line 44
    :cond_1
    const-wide/16 v5, 0x0

    .line 46
    cmp-long v5, v3, v5

    .line 48
    if-lez v5, :cond_3

    .line 50
    cmp-long v1, v1, v3

    .line 52
    if-gez v1, :cond_3

    .line 54
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/h;->M(Z)Z

    .line 57
    move-result v0

    .line 58
    if-nez v0, :cond_2

    .line 60
    iget-object v0, p1, Landroidx/media3/exoplayer/v3$a;->a:Landroidx/media3/exoplayer/analytics/j4;

    .line 62
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/h;->K(Landroidx/media3/exoplayer/analytics/j4;)I

    .line 65
    move-result v0

    .line 66
    iget-object p1, p1, Landroidx/media3/exoplayer/v3$a;->a:Landroidx/media3/exoplayer/analytics/j4;

    .line 68
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/h;->I(Landroidx/media3/exoplayer/analytics/j4;)I

    .line 71
    move-result p1

    .line 72
    if-lt v0, p1, :cond_2

    .line 74
    goto :goto_1

    .line 75
    :cond_2
    const/4 p1, 0x0

    .line 76
    return p1

    .line 77
    :cond_3
    :goto_1
    const/4 p1, 0x1

    .line 78
    return p1
.end method

.method public p(Landroidx/media3/exoplayer/v3$a;Landroidx/media3/exoplayer/source/f2;[Landroidx/media3/exoplayer/trackselection/v;)V
    .locals 2

    .prologue
    .line 1
    iget-object p2, p1, Landroidx/media3/exoplayer/v3$a;->a:Landroidx/media3/exoplayer/analytics/j4;

    .line 3
    invoke-direct {p0, p2}, Landroidx/media3/exoplayer/h;->J(Landroidx/media3/exoplayer/analytics/j4;)I

    .line 6
    move-result p2

    .line 7
    iget-object v0, p0, Landroidx/media3/exoplayer/h;->s:Ljava/util/concurrent/ConcurrentHashMap;

    .line 9
    iget-object v1, p1, Landroidx/media3/exoplayer/v3$a;->a:Landroidx/media3/exoplayer/analytics/j4;

    .line 11
    invoke-virtual {v0, v1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroidx/media3/exoplayer/h$c;

    .line 17
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    const/4 v1, -0x1

    .line 21
    if-ne p2, v1, :cond_0

    .line 23
    invoke-virtual {p0, p1, p3}, Landroidx/media3/exoplayer/h;->A(Landroidx/media3/exoplayer/v3$a;[Landroidx/media3/exoplayer/trackselection/v;)I

    .line 26
    move-result p2

    .line 27
    :cond_0
    iput p2, v0, Landroidx/media3/exoplayer/h$c;->c:I

    .line 29
    invoke-direct {p0}, Landroidx/media3/exoplayer/h;->P()V

    .line 32
    return-void
.end method

.method public r(Landroidx/media3/exoplayer/analytics/j4;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/h;->N(Landroidx/media3/exoplayer/analytics/j4;)V

    .line 4
    iget-object p1, p0, Landroidx/media3/exoplayer/h;->s:Ljava/util/concurrent/ConcurrentHashMap;

    .line 6
    invoke-virtual {p1}, Ljava/util/concurrent/ConcurrentHashMap;->isEmpty()Z

    .line 9
    move-result p1

    .line 10
    if-eqz p1, :cond_0

    .line 12
    const-wide/16 v0, -0x1

    .line 14
    iput-wide v0, p0, Landroidx/media3/exoplayer/h;->t:J

    .line 16
    :cond_0
    return-void
.end method

.method public s(Landroidx/media3/exoplayer/analytics/j4;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/h;->N(Landroidx/media3/exoplayer/analytics/j4;)V

    .line 4
    return-void
.end method

.method public u(Landroidx/media3/exoplayer/analytics/j4;)Landroidx/media3/exoplayer/upstream/b;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/h$b;

    .line 3
    invoke-direct {v0, p0, p1}, Landroidx/media3/exoplayer/h$b;-><init>(Landroidx/media3/exoplayer/h;Landroidx/media3/exoplayer/analytics/j4;)V

    .line 6
    return-object v0
.end method

.method public v(Landroidx/media3/exoplayer/analytics/j4;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p1, p0, Landroidx/media3/exoplayer/h;->q:Z

    .line 3
    return p1
.end method
