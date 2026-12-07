.class public final Lx9/a;
.super Ljava/lang/Object;
.source "Ripple.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "",
        "bounded",
        "Landroidx/compose/foundation/e4;",
        "a",
        "(ZLandroidx/compose/runtime/h0;II)Landroidx/compose/foundation/e4;",
        "common_release"
    }
    k = 0x2
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final a(ZLandroidx/compose/runtime/h0;II)Landroidx/compose/foundation/e4;
    .locals 7
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1c6
        key = -0x5cae899a
        startOffset = 0x11a
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    and-int/2addr p3, v0

    .line 3
    if-eqz p3, :cond_0

    .line 5
    move v1, v0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move v1, p0

    .line 8
    :goto_0
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 11
    move-result p0

    .line 12
    if-eqz p0, :cond_1

    .line 14
    const/4 p0, -0x1

    .line 15
    const-string p3, "com.sand.airdroidkid.common.ui.theme.getDefaultRipple (Ripple.kt:9)"

    .line 17
    const v0, -0x5cae899a

    .line 20
    invoke-static {v0, p2, p0, p3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 23
    :cond_1
    sget p0, Lcom/sand/airdroidkid/common/f$f;->ny:I

    .line 25
    const/4 p2, 0x0

    .line 26
    invoke-static {p0, p1, p2}, Lw0/a;->a(ILandroidx/compose/runtime/h0;I)J

    .line 29
    move-result-wide v3

    .line 30
    const/4 v5, 0x2

    .line 31
    const/4 v6, 0x0

    .line 32
    const/4 v2, 0x0

    .line 33
    invoke-static/range {v1 .. v6}, Landroidx/compose/material3/ht;->e(ZFJILjava/lang/Object;)Landroidx/compose/foundation/e4;

    .line 36
    move-result-object p0

    .line 37
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 40
    move-result p1

    .line 41
    if-eqz p1, :cond_2

    .line 43
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 46
    :cond_2
    return-object p0
.end method
