.class public final Landroidx/compose/ui/spatial/k;
.super Ljava/lang/Object;
.source "RectManager.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRectManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RectManager.kt\nandroidx/compose/ui/spatial/RectManagerKt\n*L\n1#1,730:1\n703#1:731\n*S KotlinDebug\n*F\n+ 1 RectManager.kt\nandroidx/compose/ui/spatial/RectManagerKt\n*L\n692#1:731\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u001a\u0014\u0010\u0005\u001a\u00020\u0001*\u00020\u0004H\u0080\u0008\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\"\u0018\u0010\n\u001a\u00020\u0004*\u00020\u00078BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0008\u0010\t\"\u001f\u0010\u000f\u001a\u00020\u0004*\u00020\u00018\u00c2\u0002X\u0082\u0004\u00a2\u0006\u000c\u0012\u0004\u0008\r\u0010\u000e\u001a\u0004\u0008\u000b\u0010\u000c\"\u001f\u0010\u0012\u001a\u00020\u0004*\u00020\u00018\u00c2\u0002X\u0082\u0004\u00a2\u0006\u000c\u0012\u0004\u0008\u0011\u0010\u000e\u001a\u0004\u0008\u0010\u0010\u000c\u00a8\u0006\u0013"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/v3;",
        "",
        "c",
        "([F)I",
        "",
        "i",
        "(Z)I",
        "Landroidx/compose/ui/unit/r;",
        "h",
        "(J)Z",
        "isSet",
        "f",
        "(I)Z",
        "g",
        "(I)V",
        "isIdentity",
        "d",
        "e",
        "hasNonTranslationComponents",
        "ui"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nRectManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RectManager.kt\nandroidx/compose/ui/spatial/RectManagerKt\n*L\n1#1,730:1\n703#1:731\n*S KotlinDebug\n*F\n+ 1 RectManager.kt\nandroidx/compose/ui/spatial/RectManagerKt\n*L\n692#1:731\n*E\n"
    }
.end annotation


# direct methods
.method public static final synthetic a([F)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/spatial/k;->c([F)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic b(J)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/ui/spatial/k;->h(J)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final c([F)I
    .locals 6

    .prologue
    .line 1
    array-length v0, p0

    .line 2
    const/16 v1, 0x10

    .line 4
    const/4 v2, 0x0

    .line 5
    if-ge v0, v1, :cond_0

    .line 7
    return v2

    .line 8
    :cond_0
    aget v0, p0, v2

    .line 10
    const/high16 v1, 0x3f800000    # 1.0f

    .line 12
    cmpg-float v0, v0, v1

    .line 14
    const/4 v3, 0x1

    .line 15
    const/4 v4, 0x0

    .line 16
    if-nez v0, :cond_1

    .line 18
    aget v0, p0, v3

    .line 20
    cmpg-float v0, v0, v4

    .line 22
    if-nez v0, :cond_1

    .line 24
    const/4 v0, 0x2

    .line 25
    aget v0, p0, v0

    .line 27
    cmpg-float v0, v0, v4

    .line 29
    if-nez v0, :cond_1

    .line 31
    const/4 v0, 0x4

    .line 32
    aget v0, p0, v0

    .line 34
    cmpg-float v0, v0, v4

    .line 36
    if-nez v0, :cond_1

    .line 38
    const/4 v0, 0x5

    .line 39
    aget v0, p0, v0

    .line 41
    cmpg-float v0, v0, v1

    .line 43
    if-nez v0, :cond_1

    .line 45
    const/4 v0, 0x6

    .line 46
    aget v0, p0, v0

    .line 48
    cmpg-float v0, v0, v4

    .line 50
    if-nez v0, :cond_1

    .line 52
    const/16 v0, 0x8

    .line 54
    aget v0, p0, v0

    .line 56
    cmpg-float v0, v0, v4

    .line 58
    if-nez v0, :cond_1

    .line 60
    const/16 v0, 0x9

    .line 62
    aget v0, p0, v0

    .line 64
    cmpg-float v0, v0, v4

    .line 66
    if-nez v0, :cond_1

    .line 68
    const/16 v0, 0xa

    .line 70
    aget v0, p0, v0

    .line 72
    cmpg-float v0, v0, v1

    .line 74
    if-nez v0, :cond_1

    .line 76
    move v0, v3

    .line 77
    goto :goto_0

    .line 78
    :cond_1
    move v0, v2

    .line 79
    :goto_0
    const/16 v5, 0xc

    .line 81
    aget v5, p0, v5

    .line 83
    cmpg-float v5, v5, v4

    .line 85
    if-nez v5, :cond_2

    .line 87
    const/16 v5, 0xd

    .line 89
    aget v5, p0, v5

    .line 91
    cmpg-float v5, v5, v4

    .line 93
    if-nez v5, :cond_2

    .line 95
    const/16 v5, 0xe

    .line 97
    aget v5, p0, v5

    .line 99
    cmpg-float v4, v5, v4

    .line 101
    if-nez v4, :cond_2

    .line 103
    const/16 v4, 0xf

    .line 105
    aget p0, p0, v4

    .line 107
    cmpg-float p0, p0, v1

    .line 109
    if-nez p0, :cond_2

    .line 111
    move v2, v3

    .line 112
    :cond_2
    shl-int/lit8 p0, v0, 0x1

    .line 114
    or-int/2addr p0, v2

    .line 115
    return p0
.end method

.method private static final d(I)Z
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p0, p0, 0x2

    .line 3
    if-nez p0, :cond_0

    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method

.method private static synthetic e(I)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private static final f(I)Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x3

    .line 2
    if-ne p0, v0, :cond_0

    .line 4
    const/4 p0, 0x1

    .line 5
    return p0

    .line 6
    :cond_0
    const/4 p0, 0x0

    .line 7
    return p0
.end method

.method private static synthetic g(I)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private static final h(J)Z
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/unit/r;->a()J

    .line 9
    move-result-wide v0

    .line 10
    invoke-static {p0, p1, v0, v1}, Landroidx/compose/ui/unit/r;->k(JJ)Z

    .line 13
    move-result p0

    .line 14
    xor-int/lit8 p0, p0, 0x1

    .line 16
    return p0
.end method

.method public static final i(Z)I
    .locals 0

    .prologue
    .line 1
    return p0
.end method
