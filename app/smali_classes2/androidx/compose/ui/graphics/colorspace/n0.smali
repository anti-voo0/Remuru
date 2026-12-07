.class public final Landroidx/compose/ui/graphics/colorspace/n0;
.super Ljava/lang/Object;
.source "TransferParameters.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0007\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\"\u0014\u0010\u0007\u001a\u00020\u00008\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u0006\"\u0014\u0010\u0008\u001a\u00020\u00008\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u0006\u00a8\u0006\t"
    }
    d2 = {
        "",
        "gamma",
        "",
        "b",
        "(D)Z",
        "a",
        "D",
        "TypePQish",
        "TypeHLGish",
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


# static fields
.field public static final a:D = -2.0

.field public static final b:D = -3.0


# direct methods
.method public static final synthetic a(D)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/ui/graphics/colorspace/n0;->b(D)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final b(D)Z
    .locals 2

    .prologue
    .line 1
    const-wide/high16 v0, -0x4000000000000000L    # -2.0

    .line 3
    cmpg-double v0, p0, v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const-wide/high16 v0, -0x3ff8000000000000L    # -3.0

    .line 10
    cmpg-double p0, p0, v0

    .line 12
    if-nez p0, :cond_1

    .line 14
    :goto_0
    const/4 p0, 0x1

    .line 15
    return p0

    .line 16
    :cond_1
    const/4 p0, 0x0

    .line 17
    return p0
.end method
