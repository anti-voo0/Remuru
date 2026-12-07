.class public final Landroidx/media3/extractor/mp4/w;
.super Ljava/lang/Object;
.source "SmtaAtomUtil.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# static fields
.field private static final a:I = -0x1

.field private static final b:I = 0x0

.field private static final c:I = 0x7

.field private static final d:I = 0x9

.field private static final e:I = 0xc

.field private static final f:I = 0xd

.field private static final g:I = 0x15

.field private static final h:I = 0x16

.field private static final i:I = 0x17


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method private static a(ILandroidx/media3/common/util/s0;I)I
    .locals 3

    .prologue
    .line 1
    const/16 v0, 0xc

    .line 3
    if-ne p0, v0, :cond_0

    .line 5
    const/16 p0, 0xf0

    .line 7
    return p0

    .line 8
    :cond_0
    const/16 v1, 0xd

    .line 10
    if-ne p0, v1, :cond_1

    .line 12
    const/16 p0, 0x78

    .line 14
    return p0

    .line 15
    :cond_1
    const/16 v1, 0x15

    .line 17
    const v2, -0x7fffffff

    .line 20
    if-eq p0, v1, :cond_2

    .line 22
    return v2

    .line 23
    :cond_2
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->a()I

    .line 26
    move-result p0

    .line 27
    const/16 v1, 0x8

    .line 29
    if-lt p0, v1, :cond_5

    .line 31
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->g()I

    .line 34
    move-result p0

    .line 35
    add-int/2addr p0, v1

    .line 36
    if-le p0, p2, :cond_3

    .line 38
    goto :goto_0

    .line 39
    :cond_3
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->B()I

    .line 42
    move-result p0

    .line 43
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->B()I

    .line 46
    move-result p2

    .line 47
    if-lt p0, v0, :cond_5

    .line 49
    const p0, 0x73726672

    .line 52
    if-eq p2, p0, :cond_4

    .line 54
    goto :goto_0

    .line 55
    :cond_4
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->V()I

    .line 58
    move-result p0

    .line 59
    return p0

    .line 60
    :cond_5
    :goto_0
    return v2
.end method

.method public static b(Landroidx/media3/common/util/s0;I)Landroidx/media3/common/g1;
    .locals 8
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const/16 v2, 0xc

    .line 5
    invoke-virtual {p0, v2}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 8
    :goto_0
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->g()I

    .line 11
    move-result v2

    .line 12
    const/4 v3, 0x0

    .line 13
    if-ge v2, p1, :cond_6

    .line 15
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->g()I

    .line 18
    move-result v2

    .line 19
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 22
    move-result v4

    .line 23
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 26
    move-result v5

    .line 27
    const v6, 0x73617574

    .line 30
    if-ne v5, v6, :cond_5

    .line 32
    const/16 v2, 0x10

    .line 34
    if-ge v4, v2, :cond_0

    .line 36
    return-object v3

    .line 37
    :cond_0
    const/4 v2, 0x4

    .line 38
    invoke-virtual {p0, v2}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 41
    const/4 v2, -0x1

    .line 42
    move v4, v0

    .line 43
    move v5, v4

    .line 44
    :goto_1
    const/4 v6, 0x2

    .line 45
    if-ge v4, v6, :cond_3

    .line 47
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->U()I

    .line 50
    move-result v6

    .line 51
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->U()I

    .line 54
    move-result v7

    .line 55
    if-nez v6, :cond_1

    .line 57
    move v2, v7

    .line 58
    goto :goto_2

    .line 59
    :cond_1
    if-ne v6, v1, :cond_2

    .line 61
    move v5, v7

    .line 62
    :cond_2
    :goto_2
    add-int/2addr v4, v1

    .line 63
    goto :goto_1

    .line 64
    :cond_3
    invoke-static {v2, p0, p1}, Landroidx/media3/extractor/mp4/w;->a(ILandroidx/media3/common/util/s0;I)I

    .line 67
    move-result p0

    .line 68
    const p1, -0x7fffffff

    .line 71
    if-ne p0, p1, :cond_4

    .line 73
    return-object v3

    .line 74
    :cond_4
    new-instance p1, Landroidx/media3/common/g1;

    .line 76
    new-instance v2, Landroidx/media3/extractor/metadata/mp4/d;

    .line 78
    int-to-float p0, p0

    .line 79
    invoke-direct {v2, p0, v5}, Landroidx/media3/extractor/metadata/mp4/d;-><init>(FI)V

    .line 82
    new-array p0, v1, [Landroidx/media3/common/g1$a;

    .line 84
    aput-object v2, p0, v0

    .line 86
    invoke-direct {p1, p0}, Landroidx/media3/common/g1;-><init>([Landroidx/media3/common/g1$a;)V

    .line 89
    return-object p1

    .line 90
    :cond_5
    add-int/2addr v2, v4

    .line 91
    invoke-virtual {p0, v2}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 94
    goto :goto_0

    .line 95
    :cond_6
    return-object v3
.end method
