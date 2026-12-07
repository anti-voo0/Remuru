.class final Landroidx/media3/extractor/ogg/b;
.super Landroidx/media3/extractor/ogg/i;
.source "FlacReader.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/extractor/ogg/b$a;
    }
.end annotation


# static fields
.field private static final t:B = -0x1t

.field private static final u:I = 0x4


# instance fields
.field private r:Landroidx/media3/extractor/b0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private s:Landroidx/media3/extractor/ogg/b$a;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/extractor/ogg/i;-><init>()V

    .line 4
    return-void
.end method

.method private n(Landroidx/media3/common/util/s0;)I
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->f()[B

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x2

    .line 6
    aget-byte v0, v0, v1

    .line 8
    and-int/lit16 v0, v0, 0xff

    .line 10
    const/4 v1, 0x4

    .line 11
    shr-int/2addr v0, v1

    .line 12
    const/4 v2, 0x6

    .line 13
    if-eq v0, v2, :cond_0

    .line 15
    const/4 v2, 0x7

    .line 16
    if-ne v0, v2, :cond_1

    .line 18
    :cond_0
    invoke-virtual {p1, v1}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 21
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->d0()J

    .line 24
    :cond_1
    invoke-static {p1, v0}, Landroidx/media3/extractor/y;->k(Landroidx/media3/common/util/s0;I)I

    .line 27
    move-result v0

    .line 28
    const/4 v1, 0x0

    .line 29
    invoke-virtual {p1, v1}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 32
    return v0
.end method

.method private static o([B)Z
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    aget-byte p0, p0, v0

    .line 4
    const/4 v1, -0x1

    .line 5
    if-ne p0, v1, :cond_0

    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    return v0
.end method

.method public static p(Landroidx/media3/common/util/s0;)Z
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->a()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x5

    .line 6
    if-lt v0, v1, :cond_0

    .line 8
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->U()I

    .line 11
    move-result v0

    .line 12
    const/16 v1, 0x7f

    .line 14
    if-ne v0, v1, :cond_0

    .line 16
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->W()J

    .line 19
    move-result-wide v0

    .line 20
    const-wide/32 v2, 0x464c4143

    .line 23
    cmp-long p0, v0, v2

    .line 25
    if-nez p0, :cond_0

    .line 27
    const/4 p0, 0x1

    .line 28
    return p0

    .line 29
    :cond_0
    const/4 p0, 0x0

    .line 30
    return p0
.end method


# virtual methods
.method protected f(Landroidx/media3/common/util/s0;)J
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->f()[B

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroidx/media3/extractor/ogg/b;->o([B)Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    const-wide/16 v0, -0x1

    .line 13
    return-wide v0

    .line 14
    :cond_0
    invoke-direct {p0, p1}, Landroidx/media3/extractor/ogg/b;->n(Landroidx/media3/common/util/s0;)I

    .line 17
    move-result p1

    .line 18
    int-to-long v0, p1

    .line 19
    return-wide v0
.end method

.method protected h(Landroidx/media3/common/util/s0;JLandroidx/media3/extractor/ogg/i$b;)Z
    .locals 6
    .annotation runtime Lxc/e;
        expression = {
            "#3.format"
        }
        result = false
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->f()[B

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/media3/extractor/ogg/b;->r:Landroidx/media3/extractor/b0;

    .line 7
    const/4 v2, 0x1

    .line 8
    if-nez v1, :cond_0

    .line 10
    new-instance p2, Landroidx/media3/extractor/b0;

    .line 12
    const/16 p3, 0x11

    .line 14
    invoke-direct {p2, v0, p3}, Landroidx/media3/extractor/b0;-><init>([BI)V

    .line 17
    iput-object p2, p0, Landroidx/media3/extractor/ogg/b;->r:Landroidx/media3/extractor/b0;

    .line 19
    const/16 p3, 0x9

    .line 21
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->j()I

    .line 24
    move-result p1

    .line 25
    invoke-static {v0, p3, p1}, Ljava/util/Arrays;->copyOfRange([BII)[B

    .line 28
    move-result-object p1

    .line 29
    const/4 p3, 0x0

    .line 30
    invoke-virtual {p2, p1, p3}, Landroidx/media3/extractor/b0;->i([BLandroidx/media3/common/g1;)Landroidx/media3/common/m0;

    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p1}, Landroidx/media3/common/m0;->b()Landroidx/media3/common/m0$b;

    .line 37
    move-result-object p1

    .line 38
    const-string p2, "audio/ogg"

    .line 40
    invoke-virtual {p1, p2}, Landroidx/media3/common/m0$b;->X(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 43
    invoke-virtual {p1}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 46
    move-result-object p1

    .line 47
    iput-object p1, p4, Landroidx/media3/extractor/ogg/i$b;->a:Landroidx/media3/common/m0;

    .line 49
    return v2

    .line 50
    :cond_0
    const/4 v3, 0x0

    .line 51
    aget-byte v0, v0, v3

    .line 53
    and-int/lit8 v4, v0, 0x7f

    .line 55
    const/4 v5, 0x3

    .line 56
    if-ne v4, v5, :cond_1

    .line 58
    invoke-static {p1}, Landroidx/media3/extractor/z;->f(Landroidx/media3/common/util/s0;)Landroidx/media3/extractor/b0$a;

    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {v1, p1}, Landroidx/media3/extractor/b0;->c(Landroidx/media3/extractor/b0$a;)Landroidx/media3/extractor/b0;

    .line 65
    move-result-object p2

    .line 66
    iput-object p2, p0, Landroidx/media3/extractor/ogg/b;->r:Landroidx/media3/extractor/b0;

    .line 68
    new-instance p3, Landroidx/media3/extractor/ogg/b$a;

    .line 70
    invoke-direct {p3, p2, p1}, Landroidx/media3/extractor/ogg/b$a;-><init>(Landroidx/media3/extractor/b0;Landroidx/media3/extractor/b0$a;)V

    .line 73
    iput-object p3, p0, Landroidx/media3/extractor/ogg/b;->s:Landroidx/media3/extractor/ogg/b$a;

    .line 75
    return v2

    .line 76
    :cond_1
    const/4 p1, -0x1

    .line 77
    if-ne v0, p1, :cond_3

    .line 79
    iget-object p1, p0, Landroidx/media3/extractor/ogg/b;->s:Landroidx/media3/extractor/ogg/b$a;

    .line 81
    if-eqz p1, :cond_2

    .line 83
    invoke-virtual {p1, p2, p3}, Landroidx/media3/extractor/ogg/b$a;->d(J)V

    .line 86
    iget-object p1, p0, Landroidx/media3/extractor/ogg/b;->s:Landroidx/media3/extractor/ogg/b$a;

    .line 88
    iput-object p1, p4, Landroidx/media3/extractor/ogg/i$b;->b:Landroidx/media3/extractor/ogg/g;

    .line 90
    :cond_2
    iget-object p1, p4, Landroidx/media3/extractor/ogg/i$b;->a:Landroidx/media3/common/m0;

    .line 92
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 95
    return v3

    .line 96
    :cond_3
    return v2
.end method

.method protected l(Z)V
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/extractor/ogg/i;->l(Z)V

    .line 4
    if-eqz p1, :cond_0

    .line 6
    const/4 p1, 0x0

    .line 7
    iput-object p1, p0, Landroidx/media3/extractor/ogg/b;->r:Landroidx/media3/extractor/b0;

    .line 9
    iput-object p1, p0, Landroidx/media3/extractor/ogg/b;->s:Landroidx/media3/extractor/ogg/b$a;

    .line 11
    :cond_0
    return-void
.end method
