.class public final Landroidx/compose/foundation/text/input/internal/j7;
.super Ljava/lang/Object;
.source "ToCharArray.android.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0010\r\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u001a3\u0010\u0008\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003H\u0000\u00a2\u0006\u0004\u0008\u0008\u0010\t\u00a8\u0006\n"
    }
    d2 = {
        "",
        "",
        "destination",
        "",
        "destinationOffset",
        "startIndex",
        "endIndex",
        "",
        "a",
        "(Ljava/lang/CharSequence;[CIII)V",
        "foundation"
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
.method public static final a(Ljava/lang/CharSequence;[CIII)V
    .locals 2
    .param p0    # Ljava/lang/CharSequence;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # [C
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    instance-of v0, p0, Landroidx/compose/foundation/text/input/m;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p0, Landroidx/compose/foundation/text/input/m;

    .line 7
    invoke-virtual {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/text/input/m;->k([CIII)V

    .line 10
    return-void

    .line 11
    :cond_0
    :goto_0
    if-ge p3, p4, :cond_1

    .line 13
    add-int/lit8 v0, p2, 0x1

    .line 15
    invoke-interface {p0, p3}, Ljava/lang/CharSequence;->charAt(I)C

    .line 18
    move-result v1

    .line 19
    aput-char v1, p1, p2

    .line 21
    add-int/lit8 p3, p3, 0x1

    .line 23
    move p2, v0

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    return-void
.end method
