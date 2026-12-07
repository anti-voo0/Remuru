.class public final Landroidx/compose/material/sm;
.super Ljava/lang/Object;
.source "SystemBarsDefaultInsets.android.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\"\u0018\u0010\u0004\u001a\u00020\u0001*\u00020\u00008AX\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0005"
    }
    d2 = {
        "Landroidx/compose/foundation/layout/qa$a;",
        "Landroidx/compose/foundation/layout/qa;",
        "a",
        "(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;",
        "systemBarsForVisualComponents",
        "material"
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
.method public static final a(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;
    .locals 3
    .param p0    # Landroidx/compose/foundation/layout/qa$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x41a
        key = -0x5a9a6436
        startOffset = 0x3e7
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getSystemBarsForVisualComponents"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, -0x1

    .line 8
    const-string v1, "androidx.compose.material.<get-systemBarsForVisualComponents> (SystemBarsDefaultInsets.android.kt:25)"

    .line 10
    const v2, -0x5a9a6436

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    and-int/lit8 p2, p2, 0xe

    .line 18
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/layout/jc;->F(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;

    .line 21
    move-result-object v0

    .line 22
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/layout/jc;->p(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;

    .line 25
    move-result-object p0

    .line 26
    invoke-static {v0, p0}, Landroidx/compose/foundation/layout/ya;->l(Landroidx/compose/foundation/layout/qa;Landroidx/compose/foundation/layout/qa;)Landroidx/compose/foundation/layout/qa;

    .line 29
    move-result-object p0

    .line 30
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_1

    .line 36
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 39
    :cond_1
    return-object p0
.end method
