.class public final Landroidx/compose/ui/graphics/m0;
.super Ljava/lang/Object;
.source "AndroidColor.android.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u001a\u0019\u0010\u0006\u001a\u00020\u0000*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0001\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u0008"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/h2;",
        "",
        "b",
        "(J)J",
        "Landroidx/compose/ui/graphics/h2$a;",
        "colorLong",
        "a",
        "(Landroidx/compose/ui/graphics/h2$a;J)J",
        "ui-graphics"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final a(Landroidx/compose/ui/graphics/h2$a;J)J
    .locals 4
    .param p0    # Landroidx/compose/ui/graphics/h2$a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-wide/16 v0, 0x3f

    .line 3
    and-long/2addr v0, p1

    .line 4
    const-wide/16 v2, 0x10

    .line 6
    cmp-long p0, v0, v2

    .line 8
    if-gez p0, :cond_0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const-wide/16 v2, -0x40

    .line 13
    and-long p0, p1, v2

    .line 15
    const-wide/16 v2, 0x1

    .line 17
    add-long/2addr v0, v2

    .line 18
    or-long p1, p0, v0

    .line 20
    :goto_0
    invoke-static {p1, p2}, Lkotlin/ULong;->h(J)J

    .line 23
    invoke-static {p1, p2}, Landroidx/compose/ui/graphics/h2;->t(J)J

    .line 26
    return-wide p1
.end method

.method public static final b(J)J
    .locals 4

    .prologue
    .line 1
    const-wide/16 v0, 0x3f

    .line 3
    and-long/2addr v0, p0

    .line 4
    invoke-static {v0, v1}, Lkotlin/ULong;->h(J)J

    .line 7
    const-wide/16 v2, 0x10

    .line 9
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Long;->compareUnsigned(JJ)I

    .line 12
    move-result v2

    .line 13
    if-gez v2, :cond_0

    .line 15
    return-wide p0

    .line 16
    :cond_0
    const-wide/16 v2, -0x40

    .line 18
    and-long/2addr p0, v2

    .line 19
    const-wide/16 v2, 0x1

    .line 21
    sub-long/2addr v0, v2

    .line 22
    or-long/2addr p0, v0

    .line 23
    return-wide p0
.end method
