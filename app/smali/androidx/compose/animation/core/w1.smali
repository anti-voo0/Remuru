.class public final Landroidx/compose/animation/core/w1;
.super Ljava/lang/Object;
.source "MonoSpline.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0010\u0007\n\u0002\u0008\t\n\u0002\u0010\u000b\n\u0002\u0008\u0003\u001a?\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u001a?\u0010\t\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\t\u0010\u0008\"\u0014\u0010\u000c\u001a\u00020\n8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\t\u0010\u000b\u00a8\u0006\r"
    }
    d2 = {
        "",
        "h",
        "x",
        "y1",
        "y2",
        "t1",
        "t2",
        "b",
        "(FFFFFF)F",
        "a",
        "",
        "Z",
        "MonoSplineIsExtrapolate",
        "animation-core"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final a:Z = true


# direct methods
.method public static final a(FFFFFF)F
    .locals 3

    .prologue
    .line 1
    mul-float v0, p1, p1

    .line 3
    const/4 v1, 0x2

    .line 4
    int-to-float v1, v1

    .line 5
    mul-float v2, v1, p1

    .line 7
    mul-float/2addr v1, p4

    .line 8
    add-float/2addr v1, p5

    .line 9
    mul-float/2addr v1, v2

    .line 10
    sub-float v1, p4, v1

    .line 12
    const/4 v2, 0x3

    .line 13
    int-to-float v2, v2

    .line 14
    add-float/2addr p4, p5

    .line 15
    mul-float/2addr p4, v2

    .line 16
    mul-float/2addr p4, v0

    .line 17
    add-float/2addr p4, v1

    .line 18
    mul-float/2addr p4, p0

    .line 19
    const/4 p0, 0x6

    .line 20
    int-to-float p0, p0

    .line 21
    sub-float/2addr p1, v0

    .line 22
    mul-float/2addr p1, p0

    .line 23
    sub-float/2addr p2, p3

    .line 24
    mul-float/2addr p2, p1

    .line 25
    sub-float/2addr p4, p2

    .line 26
    return p4
.end method

.method public static final b(FFFFFF)F
    .locals 4

    .prologue
    .line 1
    mul-float v0, p1, p1

    .line 3
    mul-float v1, v0, p1

    .line 5
    mul-float/2addr p4, p0

    .line 6
    const/4 v2, 0x2

    .line 7
    int-to-float v2, v2

    .line 8
    mul-float v3, v2, v0

    .line 10
    sub-float/2addr p1, v3

    .line 11
    add-float/2addr p1, v1

    .line 12
    mul-float/2addr p1, p4

    .line 13
    mul-float/2addr p0, p5

    .line 14
    sub-float p4, v1, v0

    .line 16
    mul-float/2addr p4, p0

    .line 17
    add-float/2addr p4, p1

    .line 18
    add-float/2addr p4, p2

    .line 19
    const/4 p0, 0x3

    .line 20
    int-to-float p0, p0

    .line 21
    mul-float/2addr p0, v0

    .line 22
    mul-float/2addr v2, v1

    .line 23
    sub-float/2addr p0, v2

    .line 24
    sub-float/2addr p2, p3

    .line 25
    mul-float/2addr p2, p0

    .line 26
    sub-float/2addr p4, p2

    .line 27
    return p4
.end method
