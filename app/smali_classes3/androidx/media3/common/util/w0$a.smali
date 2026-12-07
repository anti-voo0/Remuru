.class public final Landroidx/media3/common/util/w0$a;
.super Ljava/lang/Object;
.source "SpeedProviderUtil.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/common/util/w0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private final a:[J

.field private final b:[J

.field private final c:[F


# direct methods
.method public constructor <init>(Landroidx/media3/common/audio/e0;)V
    .locals 5

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroidx/media3/common/util/d0;

    .line 6
    invoke-direct {v0}, Landroidx/media3/common/util/d0;-><init>()V

    .line 9
    new-instance v1, Landroidx/media3/common/util/d0;

    .line 11
    invoke-direct {v1}, Landroidx/media3/common/util/d0;-><init>()V

    .line 14
    new-instance v2, Ljava/util/ArrayList;

    .line 16
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 19
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    const-wide/16 v3, 0x0

    .line 24
    invoke-virtual {v0, v3, v4}, Landroidx/media3/common/util/d0;->a(J)V

    .line 27
    invoke-virtual {v1, v3, v4}, Landroidx/media3/common/util/d0;->a(J)V

    .line 30
    const/high16 p1, 0x3f800000    # 1.0f

    .line 32
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {v2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 39
    invoke-virtual {v0}, Landroidx/media3/common/util/d0;->e()[J

    .line 42
    move-result-object p1

    .line 43
    iput-object p1, p0, Landroidx/media3/common/util/w0$a;->a:[J

    .line 45
    invoke-virtual {v1}, Landroidx/media3/common/util/d0;->e()[J

    .line 48
    move-result-object p1

    .line 49
    iput-object p1, p0, Landroidx/media3/common/util/w0$a;->b:[J

    .line 51
    invoke-static {v2}, Lcom/google/common/primitives/g;->B(Ljava/util/Collection;)[F

    .line 54
    move-result-object p1

    .line 55
    iput-object p1, p0, Landroidx/media3/common/util/w0$a;->c:[F

    .line 57
    return-void
.end method


# virtual methods
.method public a(J)J
    .locals 6

    .prologue
    .line 1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    cmp-long v0, p1, v0

    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x1

    .line 10
    if-eqz v0, :cond_0

    .line 12
    const-wide/high16 v3, -0x8000000000000000L

    .line 14
    cmp-long v0, p1, v3

    .line 16
    if-eqz v0, :cond_0

    .line 18
    move v0, v2

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move v0, v1

    .line 21
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 24
    const-wide/16 v3, 0x0

    .line 26
    cmp-long v0, p1, v3

    .line 28
    if-ltz v0, :cond_1

    .line 30
    move v1, v2

    .line 31
    :cond_1
    invoke-static {v1}, Lcom/google/common/base/j0;->d(Z)V

    .line 34
    iget-object v0, p0, Landroidx/media3/common/util/w0$a;->b:[J

    .line 36
    invoke-static {v0, p1, p2, v2, v2}, Landroidx/media3/common/util/r1;->n([JJZZ)I

    .line 39
    move-result v0

    .line 40
    iget-object v1, p0, Landroidx/media3/common/util/w0$a;->a:[J

    .line 42
    aget-wide v2, v1, v0

    .line 44
    iget-object v1, p0, Landroidx/media3/common/util/w0$a;->b:[J

    .line 46
    aget-wide v4, v1, v0

    .line 48
    sub-long/2addr p1, v4

    .line 49
    iget-object v1, p0, Landroidx/media3/common/util/w0$a;->c:[F

    .line 51
    aget v0, v1, v0

    .line 53
    invoke-static {p1, p2, v0}, Landroidx/media3/common/util/r1;->M0(JF)J

    .line 56
    move-result-wide p1

    .line 57
    add-long/2addr p1, v2

    .line 58
    return-wide p1
.end method

.method public b(J)J
    .locals 6

    .prologue
    .line 1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    cmp-long v0, p1, v0

    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x1

    .line 10
    if-eqz v0, :cond_0

    .line 12
    const-wide/high16 v3, -0x8000000000000000L

    .line 14
    cmp-long v0, p1, v3

    .line 16
    if-eqz v0, :cond_0

    .line 18
    move v0, v2

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move v0, v1

    .line 21
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 24
    const-wide/16 v3, 0x0

    .line 26
    cmp-long v0, p1, v3

    .line 28
    if-ltz v0, :cond_1

    .line 30
    move v1, v2

    .line 31
    :cond_1
    invoke-static {v1}, Lcom/google/common/base/j0;->d(Z)V

    .line 34
    iget-object v0, p0, Landroidx/media3/common/util/w0$a;->a:[J

    .line 36
    invoke-static {v0, p1, p2, v2, v2}, Landroidx/media3/common/util/r1;->n([JJZZ)I

    .line 39
    move-result v0

    .line 40
    iget-object v1, p0, Landroidx/media3/common/util/w0$a;->b:[J

    .line 42
    aget-wide v2, v1, v0

    .line 44
    iget-object v1, p0, Landroidx/media3/common/util/w0$a;->a:[J

    .line 46
    aget-wide v4, v1, v0

    .line 48
    sub-long/2addr p1, v4

    .line 49
    iget-object v1, p0, Landroidx/media3/common/util/w0$a;->c:[F

    .line 51
    aget v0, v1, v0

    .line 53
    invoke-static {p1, p2, v0}, Landroidx/media3/common/util/r1;->F0(JF)J

    .line 56
    move-result-wide p1

    .line 57
    add-long/2addr p1, v2

    .line 58
    return-wide p1
.end method
