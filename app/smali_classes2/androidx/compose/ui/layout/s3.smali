.class public final Landroidx/compose/ui/layout/s3;
.super Ljava/lang/Object;
.source "ValueInsets.android.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\r\u001a\u0018\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0080\u0008\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u001a0\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0080\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000b\"\u001a\u0010\u000f\u001a\u00020\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\u000c\u001a\u0004\u0008\r\u0010\u000e\"\u001a\u0010\u0011\u001a\u00020\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u000c\u001a\u0004\u0008\u0010\u0010\u000e\u00a8\u0006\u0012"
    }
    d2 = {
        "Landroidx/core/graphics/m;",
        "insets",
        "Landroidx/compose/ui/layout/r3;",
        "b",
        "(Landroidx/core/graphics/m;)J",
        "",
        "left",
        "top",
        "right",
        "bottom",
        "a",
        "(IIII)J",
        "J",
        "d",
        "()J",
        "ZeroValueInsets",
        "c",
        "UnsetValueInsets",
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


# static fields
.field private static final a:J = 0x0L

.field private static final b:J = -0x1L


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public static final a(IIII)J
    .locals 3

    .prologue
    .line 1
    int-to-long v0, p0

    .line 2
    const/16 p0, 0x30

    .line 4
    shl-long/2addr v0, p0

    .line 5
    int-to-long p0, p1

    .line 6
    const/16 v2, 0x20

    .line 8
    shl-long/2addr p0, v2

    .line 9
    or-long/2addr p0, v0

    .line 10
    int-to-long v0, p2

    .line 11
    const/16 p2, 0x10

    .line 13
    shl-long/2addr v0, p2

    .line 14
    or-long/2addr p0, v0

    .line 15
    int-to-long p2, p3

    .line 16
    or-long/2addr p0, p2

    .line 17
    return-wide p0
.end method

.method public static final b(Landroidx/core/graphics/m;)J
    .locals 5
    .param p0    # Landroidx/core/graphics/m;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p0, Landroidx/core/graphics/m;->a:I

    .line 3
    int-to-long v0, v0

    .line 4
    const/16 v2, 0x30

    .line 6
    shl-long/2addr v0, v2

    .line 7
    iget v2, p0, Landroidx/core/graphics/m;->b:I

    .line 9
    int-to-long v2, v2

    .line 10
    const/16 v4, 0x20

    .line 12
    shl-long/2addr v2, v4

    .line 13
    or-long/2addr v0, v2

    .line 14
    iget v2, p0, Landroidx/core/graphics/m;->c:I

    .line 16
    int-to-long v2, v2

    .line 17
    const/16 v4, 0x10

    .line 19
    shl-long/2addr v2, v4

    .line 20
    or-long/2addr v0, v2

    .line 21
    iget p0, p0, Landroidx/core/graphics/m;->d:I

    .line 23
    int-to-long v2, p0

    .line 24
    or-long/2addr v0, v2

    .line 25
    return-wide v0
.end method

.method public static final c()J
    .locals 2

    .prologue
    .line 1
    sget-wide v0, Landroidx/compose/ui/layout/s3;->b:J

    .line 3
    return-wide v0
.end method

.method public static final d()J
    .locals 2

    .prologue
    .line 1
    sget-wide v0, Landroidx/compose/ui/layout/s3;->a:J

    .line 3
    return-wide v0
.end method
