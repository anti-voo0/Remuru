.class public final Landroidx/media3/exoplayer/source/preload/p$g;
.super Ljava/lang/Object;
.source "DefaultPreloadManager.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/source/preload/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "g"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/source/preload/p$g$a;
    }
.end annotation


# static fields
.field public static final d:I = -0x80000000

.field public static final e:I = -0x1

.field public static final f:I = 0x0

.field public static final g:I = 0x1

.field public static final h:I = 0x2

.field public static final i:Landroidx/media3/exoplayer/source/preload/p$g;

.field public static final j:Landroidx/media3/exoplayer/source/preload/p$g;

.field public static final k:Landroidx/media3/exoplayer/source/preload/p$g;


# instance fields
.field public final a:I

.field public final b:J

.field public final c:J


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/source/preload/p$g;

    .line 3
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    const-wide/16 v4, 0x0

    .line 10
    const/high16 v1, -0x80000000

    .line 12
    invoke-direct/range {v0 .. v5}, Landroidx/media3/exoplayer/source/preload/p$g;-><init>(IJJ)V

    .line 15
    sput-object v0, Landroidx/media3/exoplayer/source/preload/p$g;->i:Landroidx/media3/exoplayer/source/preload/p$g;

    .line 17
    new-instance v1, Landroidx/media3/exoplayer/source/preload/p$g;

    .line 19
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 24
    const-wide/16 v5, 0x0

    .line 26
    const/4 v2, 0x0

    .line 27
    invoke-direct/range {v1 .. v6}, Landroidx/media3/exoplayer/source/preload/p$g;-><init>(IJJ)V

    .line 30
    sput-object v1, Landroidx/media3/exoplayer/source/preload/p$g;->j:Landroidx/media3/exoplayer/source/preload/p$g;

    .line 32
    new-instance v2, Landroidx/media3/exoplayer/source/preload/p$g;

    .line 34
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 39
    const-wide/16 v6, 0x0

    .line 41
    const/4 v3, 0x1

    .line 42
    invoke-direct/range {v2 .. v7}, Landroidx/media3/exoplayer/source/preload/p$g;-><init>(IJJ)V

    .line 45
    sput-object v2, Landroidx/media3/exoplayer/source/preload/p$g;->k:Landroidx/media3/exoplayer/source/preload/p$g;

    .line 47
    return-void
.end method

.method private constructor <init>(IJJ)V
    .locals 7

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 9
    cmp-long v2, p2, v0

    .line 11
    const/4 v3, 0x1

    .line 12
    const/4 v4, 0x0

    .line 13
    const-wide/16 v5, 0x0

    .line 15
    if-eqz v2, :cond_1

    .line 17
    cmp-long v2, p2, v5

    .line 19
    if-ltz v2, :cond_0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move v2, v4

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    :goto_0
    move v2, v3

    .line 25
    :goto_1
    invoke-static {v2}, Lcom/google/common/base/j0;->d(Z)V

    .line 28
    cmp-long v0, p4, v0

    .line 30
    if-eqz v0, :cond_3

    .line 32
    cmp-long v0, p4, v5

    .line 34
    if-ltz v0, :cond_2

    .line 36
    goto :goto_2

    .line 37
    :cond_2
    move v3, v4

    .line 38
    :cond_3
    :goto_2
    invoke-static {v3}, Lcom/google/common/base/j0;->d(Z)V

    .line 41
    iput p1, p0, Landroidx/media3/exoplayer/source/preload/p$g;->a:I

    .line 43
    iput-wide p2, p0, Landroidx/media3/exoplayer/source/preload/p$g;->b:J

    .line 45
    iput-wide p4, p0, Landroidx/media3/exoplayer/source/preload/p$g;->c:J

    .line 47
    return-void
.end method

.method static synthetic a(Landroidx/media3/exoplayer/source/preload/p$g;)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/preload/p$g;->c()Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static synthetic b(Landroidx/media3/exoplayer/source/preload/p$g;)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/preload/p$g;->d()Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private c()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/source/preload/p$g;->a:I

    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    const/4 v0, 0x1

    .line 7
    return v0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return v0
.end method

.method private d()Z
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/source/preload/p$g;->a:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_1

    .line 6
    if-eq v0, v1, :cond_1

    .line 8
    const/4 v2, 0x2

    .line 9
    if-ne v0, v2, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return v0

    .line 14
    :cond_1
    :goto_0
    return v1
.end method

.method public static e(J)Landroidx/media3/exoplayer/source/preload/p$g;
    .locals 6

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/source/preload/p$g;

    .line 3
    const/4 v1, -0x1

    .line 4
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 9
    move-wide v4, p0

    .line 10
    invoke-direct/range {v0 .. v5}, Landroidx/media3/exoplayer/source/preload/p$g;-><init>(IJJ)V

    .line 13
    return-object v0
.end method

.method public static f(JJ)Landroidx/media3/exoplayer/source/preload/p$g;
    .locals 6

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/source/preload/p$g;

    .line 3
    const/4 v1, -0x1

    .line 4
    move-wide v2, p0

    .line 5
    move-wide v4, p2

    .line 6
    invoke-direct/range {v0 .. v5}, Landroidx/media3/exoplayer/source/preload/p$g;-><init>(IJJ)V

    .line 9
    return-object v0
.end method

.method public static g(J)Landroidx/media3/exoplayer/source/preload/p$g;
    .locals 6

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/source/preload/p$g;

    .line 3
    const/4 v1, 0x2

    .line 4
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 9
    move-wide v4, p0

    .line 10
    invoke-direct/range {v0 .. v5}, Landroidx/media3/exoplayer/source/preload/p$g;-><init>(IJJ)V

    .line 13
    return-object v0
.end method

.method public static h(JJ)Landroidx/media3/exoplayer/source/preload/p$g;
    .locals 6

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/source/preload/p$g;

    .line 3
    const/4 v1, 0x2

    .line 4
    move-wide v2, p0

    .line 5
    move-wide v4, p2

    .line 6
    invoke-direct/range {v0 .. v5}, Landroidx/media3/exoplayer/source/preload/p$g;-><init>(IJJ)V

    .line 9
    return-object v0
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 6
    .param p1    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    if-eqz p1, :cond_2

    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    move-result-object v2

    .line 12
    const-class v3, Landroidx/media3/exoplayer/source/preload/p$g;

    .line 14
    if-eq v3, v2, :cond_1

    .line 16
    goto :goto_0

    .line 17
    :cond_1
    check-cast p1, Landroidx/media3/exoplayer/source/preload/p$g;

    .line 19
    iget v2, p0, Landroidx/media3/exoplayer/source/preload/p$g;->a:I

    .line 21
    iget v3, p1, Landroidx/media3/exoplayer/source/preload/p$g;->a:I

    .line 23
    if-ne v2, v3, :cond_2

    .line 25
    iget-wide v2, p0, Landroidx/media3/exoplayer/source/preload/p$g;->b:J

    .line 27
    iget-wide v4, p1, Landroidx/media3/exoplayer/source/preload/p$g;->b:J

    .line 29
    cmp-long v2, v2, v4

    .line 31
    if-nez v2, :cond_2

    .line 33
    iget-wide v2, p0, Landroidx/media3/exoplayer/source/preload/p$g;->c:J

    .line 35
    iget-wide v4, p1, Landroidx/media3/exoplayer/source/preload/p$g;->c:J

    .line 37
    cmp-long p1, v2, v4

    .line 39
    if-nez p1, :cond_2

    .line 41
    return v0

    .line 42
    :cond_2
    :goto_0
    return v1
.end method

.method public hashCode()I
    .locals 3

    .prologue
    .line 1
    const/16 v0, 0x20f

    .line 3
    iget v1, p0, Landroidx/media3/exoplayer/source/preload/p$g;->a:I

    .line 5
    add-int/2addr v0, v1

    .line 6
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    iget-wide v1, p0, Landroidx/media3/exoplayer/source/preload/p$g;->b:J

    .line 10
    long-to-int v1, v1

    .line 11
    add-int/2addr v0, v1

    .line 12
    mul-int/lit8 v0, v0, 0x1f

    .line 14
    iget-wide v1, p0, Landroidx/media3/exoplayer/source/preload/p$g;->c:J

    .line 16
    long-to-int v1, v1

    .line 17
    add-int/2addr v0, v1

    .line 18
    return v0
.end method
