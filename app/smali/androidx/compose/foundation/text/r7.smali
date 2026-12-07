.class public final Landroidx/compose/foundation/text/r7;
.super Ljava/lang/Object;
.source "TextFieldPointerModifier.android.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001aM\u0010\u000e\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000cH\u0001\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "Landroidx/compose/ui/g0;",
        "Landroidx/compose/foundation/text/selection/s4;",
        "manager",
        "",
        "enabled",
        "Landroidx/compose/foundation/interaction/j;",
        "interactionSource",
        "Landroidx/compose/foundation/text/s5;",
        "state",
        "Landroidx/compose/ui/focus/k0;",
        "focusRequester",
        "readOnly",
        "Landroidx/compose/ui/text/input/m0;",
        "offsetMapping",
        "a",
        "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/text/selection/s4;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/text/s5;Landroidx/compose/ui/focus/k0;ZLandroidx/compose/ui/text/input/m0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;",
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
.method public static final a(Landroidx/compose/ui/g0;Landroidx/compose/foundation/text/selection/s4;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/text/s5;Landroidx/compose/ui/focus/k0;ZLandroidx/compose/ui/text/input/m0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;
    .locals 2
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/text/selection/s4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/foundation/text/s5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/focus/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/ui/text/input/m0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x5c1
        key = 0x7ffa9cfc
        startOffset = 0x3f7
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result p8

    .line 5
    if-eqz p8, :cond_0

    .line 7
    const/4 p8, -0x1

    .line 8
    const-string v0, "androidx.compose.foundation.text.textFieldPointer (TextFieldPointerModifier.android.kt:35)"

    .line 10
    const v1, 0x7ffa9cfc

    .line 13
    invoke-static {v1, p9, p8, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    invoke-static/range {p0 .. p7}, Landroidx/compose/foundation/text/u7;->c(Landroidx/compose/ui/g0;Landroidx/compose/foundation/text/selection/s4;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/text/s5;Landroidx/compose/ui/focus/k0;ZLandroidx/compose/ui/text/input/m0;)Landroidx/compose/ui/g0;

    .line 19
    move-result-object p0

    .line 20
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_1

    .line 26
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 29
    :cond_1
    return-object p0
.end method
