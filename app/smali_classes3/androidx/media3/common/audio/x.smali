.class public final Landroidx/media3/common/audio/x;
.super Ljava/lang/Object;
.source "DefaultGainProvider.java"

# interfaces
.implements Landroidx/media3/common/audio/a0$a;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/common/audio/x$c;,
        Landroidx/media3/common/audio/x$b;
    }
.end annotation


# static fields
.field public static final c:Landroidx/media3/common/audio/x$c;

.field public static final d:Landroidx/media3/common/audio/x$c;

.field public static final e:Landroidx/media3/common/audio/x$c;

.field public static final f:Landroidx/media3/common/audio/x$c;

.field private static final g:F = -3.4028235E38f


# instance fields
.field private final a:Lcom/google/common/collect/jb;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/jb<",
            "Ljava/lang/Long;",
            "Lcom/google/common/base/t<",
            "Landroid/util/Pair<",
            "Ljava/lang/Long;",
            "Ljava/lang/Integer;",
            ">;",
            "Ljava/lang/Float;",
            ">;>;"
        }
    .end annotation
.end field

.field private final b:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/audio/t;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/media3/common/audio/x;->c:Landroidx/media3/common/audio/x$c;

    .line 8
    new-instance v0, Landroidx/media3/common/audio/u;

    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 13
    sput-object v0, Landroidx/media3/common/audio/x;->d:Landroidx/media3/common/audio/x$c;

    .line 15
    new-instance v0, Landroidx/media3/common/audio/v;

    .line 17
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 20
    sput-object v0, Landroidx/media3/common/audio/x;->e:Landroidx/media3/common/audio/x$c;

    .line 22
    new-instance v0, Landroidx/media3/common/audio/w;

    .line 24
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 27
    sput-object v0, Landroidx/media3/common/audio/x;->f:Landroidx/media3/common/audio/x$c;

    .line 29
    return-void
.end method

.method private constructor <init>(Lcom/google/common/collect/jb;F)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/common/collect/jb<",
            "Ljava/lang/Long;",
            "Lcom/google/common/base/t<",
            "Landroid/util/Pair<",
            "Ljava/lang/Long;",
            "Ljava/lang/Integer;",
            ">;",
            "Ljava/lang/Float;",
            ">;>;F)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-static {}, Lcom/google/common/collect/jb;->p()Lcom/google/common/collect/jb;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/common/audio/x;->a:Lcom/google/common/collect/jb;

    .line 4
    invoke-virtual {v0, p1}, Lcom/google/common/collect/jb;->h(Lcom/google/common/collect/g9;)V

    .line 5
    iput p2, p0, Landroidx/media3/common/audio/x;->b:F

    return-void
.end method

.method synthetic constructor <init>(Lcom/google/common/collect/jb;FLandroidx/media3/common/audio/x$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/media3/common/audio/x;-><init>(Lcom/google/common/collect/jb;F)V

    return-void
.end method

.method public static synthetic c(JJ)F
    .locals 2

    .prologue
    .line 1
    const-wide v0, 0x3ff921fb54442d18L    # 1.5707963267948966

    .line 6
    long-to-double p0, p0

    .line 7
    mul-double/2addr p0, v0

    .line 8
    long-to-double p2, p2

    .line 9
    div-double/2addr p0, p2

    .line 10
    invoke-static {p0, p1}, Ljava/lang/Math;->cos(D)D

    .line 13
    move-result-wide p0

    .line 14
    double-to-float p0, p0

    .line 15
    return p0
.end method

.method public static synthetic d(JJ)F
    .locals 2

    .prologue
    .line 1
    const-wide v0, 0x3ff921fb54442d18L    # 1.5707963267948966

    .line 6
    long-to-double p0, p0

    .line 7
    mul-double/2addr p0, v0

    .line 8
    long-to-double p2, p2

    .line 9
    div-double/2addr p0, p2

    .line 10
    invoke-static {p0, p1}, Ljava/lang/Math;->sin(D)D

    .line 13
    move-result-wide p0

    .line 14
    double-to-float p0, p0

    .line 15
    return p0
.end method

.method public static synthetic e(JJ)F
    .locals 0

    .prologue
    .line 1
    sub-long p0, p2, p0

    .line 3
    long-to-float p0, p0

    .line 4
    long-to-float p1, p2

    .line 5
    div-float/2addr p0, p1

    .line 6
    return p0
.end method

.method public static synthetic f(JJ)F
    .locals 0

    .prologue
    .line 1
    long-to-float p0, p0

    .line 2
    long-to-float p1, p2

    .line 3
    div-float/2addr p0, p1

    .line 4
    return p0
.end method


# virtual methods
.method public a(JI)F
    .locals 4
    .param p1    # J
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
        .end annotation
    .end param
    .param p3    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x1L
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-lez p3, :cond_0

    .line 5
    move v2, v1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move v2, v0

    .line 8
    :goto_0
    invoke-static {v2}, Lcom/google/common/base/j0;->g0(Z)V

    .line 11
    const-wide/16 v2, 0x0

    .line 13
    cmp-long v2, p1, v2

    .line 15
    if-ltz v2, :cond_1

    .line 17
    move v0, v1

    .line 18
    :cond_1
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 21
    iget-object v0, p0, Landroidx/media3/common/audio/x;->a:Lcom/google/common/collect/jb;

    .line 23
    invoke-static {p1, p2, p3}, Landroidx/media3/common/util/r1;->k2(JI)J

    .line 26
    move-result-wide v1

    .line 27
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v0, v1}, Lcom/google/common/collect/jb;->f(Ljava/lang/Comparable;)Ljava/util/Map$Entry;

    .line 34
    move-result-object v0

    .line 35
    if-nez v0, :cond_2

    .line 37
    const/4 v0, 0x0

    .line 38
    goto :goto_1

    .line 39
    :cond_2
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 42
    move-result-object v0

    .line 43
    :goto_1
    check-cast v0, Lcom/google/common/base/t;

    .line 45
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 51
    move-result-object p1

    .line 52
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 55
    move-result-object p2

    .line 56
    invoke-static {p1, p2}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 59
    move-result-object p1

    .line 60
    invoke-interface {v0, p1}, Lcom/google/common/base/t;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    move-result-object p1

    .line 64
    check-cast p1, Ljava/lang/Float;

    .line 66
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 69
    move-result p1

    .line 70
    const p2, -0x800001

    .line 73
    cmpl-float p2, p1, p2

    .line 75
    if-nez p2, :cond_3

    .line 77
    iget p1, p0, Landroidx/media3/common/audio/x;->b:F

    .line 79
    :cond_3
    return p1
.end method

.method public b(JI)J
    .locals 4
    .param p1    # J
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
        .end annotation
    .end param
    .param p3    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x1L
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-lez p3, :cond_0

    .line 5
    move v2, v1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move v2, v0

    .line 8
    :goto_0
    invoke-static {v2}, Lcom/google/common/base/j0;->g0(Z)V

    .line 11
    const-wide/16 v2, 0x0

    .line 13
    cmp-long v2, p1, v2

    .line 15
    if-ltz v2, :cond_1

    .line 17
    move v0, v1

    .line 18
    :cond_1
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 21
    invoke-static {p1, p2, p3}, Landroidx/media3/common/util/r1;->k2(JI)J

    .line 24
    move-result-wide v0

    .line 25
    iget-object v2, p0, Landroidx/media3/common/audio/x;->a:Lcom/google/common/collect/jb;

    .line 27
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v2, v0}, Lcom/google/common/collect/jb;->f(Ljava/lang/Comparable;)Ljava/util/Map$Entry;

    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 41
    move-result-object v1

    .line 42
    check-cast v1, Lcom/google/common/base/t;

    .line 44
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 47
    move-result-object v2

    .line 48
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 51
    move-result-object v3

    .line 52
    invoke-static {v2, v3}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 55
    move-result-object v2

    .line 56
    invoke-interface {v1, v2}, Lcom/google/common/base/t;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    move-result-object v1

    .line 60
    check-cast v1, Ljava/lang/Float;

    .line 62
    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    .line 65
    move-result v1

    .line 66
    const/high16 v2, 0x3f800000    # 1.0f

    .line 68
    cmpl-float v3, v1, v2

    .line 70
    if-nez v3, :cond_2

    .line 72
    const-wide/16 v0, 0x1

    .line 74
    add-long/2addr p1, v0

    .line 75
    return-wide p1

    .line 76
    :cond_2
    iget p1, p0, Landroidx/media3/common/audio/x;->b:F

    .line 78
    cmpl-float p1, p1, v2

    .line 80
    if-nez p1, :cond_5

    .line 82
    const p1, -0x800001

    .line 85
    cmpl-float p1, v1, p1

    .line 87
    if-eqz p1, :cond_3

    .line 89
    goto :goto_1

    .line 90
    :cond_3
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 93
    move-result-object p1

    .line 94
    check-cast p1, Lcom/google/common/collect/e9;

    .line 96
    invoke-virtual {p1}, Lcom/google/common/collect/e9;->r()Z

    .line 99
    move-result p1

    .line 100
    if-nez p1, :cond_4

    .line 102
    const-wide/high16 p1, -0x8000000000000000L

    .line 104
    return-wide p1

    .line 105
    :cond_4
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 108
    move-result-object p1

    .line 109
    check-cast p1, Lcom/google/common/collect/e9;

    .line 111
    invoke-virtual {p1}, Lcom/google/common/collect/e9;->K()Ljava/lang/Comparable;

    .line 114
    move-result-object p1

    .line 115
    check-cast p1, Ljava/lang/Long;

    .line 117
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 120
    move-result-wide p1

    .line 121
    invoke-static {p1, p2, p3}, Landroidx/media3/common/util/r1;->R(JI)J

    .line 124
    move-result-wide p1

    .line 125
    return-wide p1

    .line 126
    :cond_5
    :goto_1
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 131
    return-wide p1
.end method
