.class public final Landroidx/compose/ui/node/q2;
.super Ljava/lang/Object;
.source "TouchBoundsExpansion.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTouchBoundsExpansion.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TouchBoundsExpansion.kt\nandroidx/compose/ui/node/TouchBoundsExpansionKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,249:1\n103#2,4:250\n103#2,4:254\n103#2,4:258\n103#2,4:262\n118#3:266\n118#3:267\n118#3:268\n118#3:269\n*S KotlinDebug\n*F\n+ 1 TouchBoundsExpansion.kt\nandroidx/compose/ui/node/TouchBoundsExpansionKt\n*L\n216#1:250,4\n219#1:254,4\n222#1:258,4\n225#1:262,4\n242#1:266\n243#1:267\n244#1:268\n245#1:269\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a5\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0000\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u001a5\u0010\n\u001a\u00020\t2\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "",
        "start",
        "top",
        "end",
        "bottom",
        "Landroidx/compose/ui/node/p2;",
        "c",
        "(IIII)J",
        "Landroidx/compose/ui/unit/i;",
        "Landroidx/compose/ui/node/s;",
        "a",
        "(FFFF)Landroidx/compose/ui/node/s;",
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
        "SMAP\nTouchBoundsExpansion.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TouchBoundsExpansion.kt\nandroidx/compose/ui/node/TouchBoundsExpansionKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,249:1\n103#2,4:250\n103#2,4:254\n103#2,4:258\n103#2,4:262\n118#3:266\n118#3:267\n118#3:268\n118#3:269\n*S KotlinDebug\n*F\n+ 1 TouchBoundsExpansion.kt\nandroidx/compose/ui/node/TouchBoundsExpansionKt\n*L\n216#1:250,4\n219#1:254,4\n222#1:258,4\n225#1:262,4\n242#1:266\n243#1:267\n244#1:268\n245#1:269\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(FFFF)Landroidx/compose/ui/node/s;
    .locals 7
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/node/s;

    .line 3
    const/4 v5, 0x1

    .line 4
    const/4 v6, 0x0

    .line 5
    move v1, p0

    .line 6
    move v2, p1

    .line 7
    move v3, p2

    .line 8
    move v4, p3

    .line 9
    invoke-direct/range {v0 .. v6}, Landroidx/compose/ui/node/s;-><init>(FFFFZLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 12
    return-object v0
.end method

.method public static b(FFFFILjava/lang/Object;)Landroidx/compose/ui/node/s;
    .locals 1

    .prologue
    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p5, :cond_0

    .line 6
    int-to-float p0, v0

    .line 7
    :cond_0
    and-int/lit8 p5, p4, 0x2

    .line 9
    if-eqz p5, :cond_1

    .line 11
    int-to-float p1, v0

    .line 12
    :cond_1
    and-int/lit8 p5, p4, 0x4

    .line 14
    if-eqz p5, :cond_2

    .line 16
    int-to-float p2, v0

    .line 17
    :cond_2
    and-int/lit8 p4, p4, 0x8

    .line 19
    if-eqz p4, :cond_3

    .line 21
    int-to-float p3, v0

    .line 22
    :cond_3
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/ui/node/q2;->a(FFFF)Landroidx/compose/ui/node/s;

    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public static final c(IIII)J
    .locals 7

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    const v1, 0x8000

    .line 5
    const/4 v2, 0x0

    .line 6
    if-ltz p0, :cond_0

    .line 8
    if-ge p0, v1, :cond_0

    .line 10
    move v3, v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move v3, v2

    .line 13
    :goto_0
    if-nez v3, :cond_1

    .line 15
    const-string v3, "Start must be in the range of 0 .. 32767"

    .line 17
    invoke-static {v3}, Lu0/a;->g(Ljava/lang/String;)V

    .line 20
    :cond_1
    if-ltz p1, :cond_2

    .line 22
    if-ge p1, v1, :cond_2

    .line 24
    move v3, v0

    .line 25
    goto :goto_1

    .line 26
    :cond_2
    move v3, v2

    .line 27
    :goto_1
    if-nez v3, :cond_3

    .line 29
    const-string v3, "Top must be in the range of 0 .. 32767"

    .line 31
    invoke-static {v3}, Lu0/a;->g(Ljava/lang/String;)V

    .line 34
    :cond_3
    if-ltz p2, :cond_4

    .line 36
    if-ge p2, v1, :cond_4

    .line 38
    move v3, v0

    .line 39
    goto :goto_2

    .line 40
    :cond_4
    move v3, v2

    .line 41
    :goto_2
    if-nez v3, :cond_5

    .line 43
    const-string v3, "End must be in the range of 0 .. 32767"

    .line 45
    invoke-static {v3}, Lu0/a;->g(Ljava/lang/String;)V

    .line 48
    :cond_5
    if-ltz p3, :cond_6

    .line 50
    if-ge p3, v1, :cond_6

    .line 52
    goto :goto_3

    .line 53
    :cond_6
    move v0, v2

    .line 54
    :goto_3
    if-nez v0, :cond_7

    .line 56
    const-string v0, "Bottom must be in the range of 0 .. 32767"

    .line 58
    invoke-static {v0}, Lu0/a;->g(Ljava/lang/String;)V

    .line 61
    :cond_7
    sget-object v1, Landroidx/compose/ui/node/p2;->b:Landroidx/compose/ui/node/p2$a;

    .line 63
    const/4 v6, 0x1

    .line 64
    move v2, p0

    .line 65
    move v3, p1

    .line 66
    move v4, p2

    .line 67
    move v5, p3

    .line 68
    invoke-virtual/range {v1 .. v6}, Landroidx/compose/ui/node/p2$a;->e(IIIIZ)J

    .line 71
    move-result-wide p0

    .line 72
    return-wide p0
.end method

.method public static synthetic d(IIIIILjava/lang/Object;)J
    .locals 1

    .prologue
    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p5, :cond_0

    .line 6
    move p0, v0

    .line 7
    :cond_0
    and-int/lit8 p5, p4, 0x2

    .line 9
    if-eqz p5, :cond_1

    .line 11
    move p1, v0

    .line 12
    :cond_1
    and-int/lit8 p5, p4, 0x4

    .line 14
    if-eqz p5, :cond_2

    .line 16
    move p2, v0

    .line 17
    :cond_2
    and-int/lit8 p4, p4, 0x8

    .line 19
    if-eqz p4, :cond_3

    .line 21
    move p3, v0

    .line 22
    :cond_3
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/ui/node/q2;->c(IIII)J

    .line 25
    move-result-wide p0

    .line 26
    return-wide p0
.end method
