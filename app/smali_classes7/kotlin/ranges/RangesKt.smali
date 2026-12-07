.class public final Lkotlin/ranges/RangesKt;
.super Lkotlin/ranges/h;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "kotlin/ranges/g",
        "kotlin/ranges/h"
    }
    d2 = {}
    k = 0x4
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x31
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lkotlin/ranges/h;-><init>()V

    .line 4
    return-void
.end method

.method public static A(FF)F
    .locals 1

    .prologue
    .line 1
    cmpl-float v0, p0, p1

    .line 3
    if-lez v0, :cond_0

    .line 5
    return p1

    .line 6
    :cond_0
    return p0
.end method

.method public static B(II)I
    .locals 0

    .prologue
    .line 1
    if-le p0, p1, :cond_0

    .line 3
    return p1

    .line 4
    :cond_0
    return p0
.end method

.method public static C(JJ)J
    .locals 1

    .prologue
    .line 1
    cmp-long v0, p0, p2

    .line 3
    if-lez v0, :cond_0

    .line 5
    return-wide p2

    .line 6
    :cond_0
    return-wide p0
.end method

.method public static e(FF)Lkotlin/ranges/ClosedFloatingPointRange;
    .locals 1
    .annotation build Lkotlin/SinceKotlin;
        version = "1.1"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lkotlin/ranges/b;

    .line 3
    invoke-direct {v0, p0, p1}, Lkotlin/ranges/b;-><init>(FF)V

    .line 6
    return-object v0
.end method

.method public static g(DD)Lkotlin/ranges/OpenEndRange;
    .locals 1
    .annotation build Lkotlin/SinceKotlin;
        version = "1.9"
    .end annotation

    .annotation build Lkotlin/WasExperimental;
        markerClass = {
            Lkotlin/ExperimentalStdlibApi;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lkotlin/ranges/e;

    .line 3
    invoke-direct {v0, p0, p1, p2, p3}, Lkotlin/ranges/e;-><init>(DD)V

    .line 6
    return-object v0
.end method

.method public static s(DD)D
    .locals 1

    .prologue
    .line 1
    cmpg-double v0, p0, p2

    .line 3
    if-gez v0, :cond_0

    .line 5
    return-wide p2

    .line 6
    :cond_0
    return-wide p0
.end method

.method public static t(FF)F
    .locals 1

    .prologue
    .line 1
    cmpg-float v0, p0, p1

    .line 3
    if-gez v0, :cond_0

    .line 5
    return p1

    .line 6
    :cond_0
    return p0
.end method

.method public static u(II)I
    .locals 0

    .prologue
    .line 1
    if-ge p0, p1, :cond_0

    .line 3
    return p1

    .line 4
    :cond_0
    return p0
.end method

.method public static v(JJ)J
    .locals 1

    .prologue
    .line 1
    cmp-long v0, p0, p2

    .line 3
    if-gez v0, :cond_0

    .line 5
    return-wide p2

    .line 6
    :cond_0
    return-wide p0
.end method

.method public static z(DD)D
    .locals 1

    .prologue
    .line 1
    cmpl-double v0, p0, p2

    .line 3
    if-lez v0, :cond_0

    .line 5
    return-wide p2

    .line 6
    :cond_0
    return-wide p0
.end method
