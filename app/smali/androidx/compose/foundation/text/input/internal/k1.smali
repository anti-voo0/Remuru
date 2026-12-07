.class public final Landroidx/compose/foundation/text/input/internal/k1;
.super Ljava/lang/Object;
.source "DragAndDropHoverInteraction.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nDragAndDropHoverInteraction.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragAndDropHoverInteraction.kt\nandroidx/compose/foundation/text/input/internal/DragAndDropHoverInteractionKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,67:1\n1047#2,6:68\n1047#2,6:74\n*S KotlinDebug\n*F\n+ 1 DragAndDropHoverInteraction.kt\nandroidx/compose/foundation/text/input/internal/DragAndDropHoverInteractionKt\n*L\n54#1:68,6\n55#1:74,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\u001a\u0019\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u0001\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "Landroidx/compose/foundation/interaction/h;",
        "Landroidx/compose/runtime/d9;",
        "",
        "a",
        "(Landroidx/compose/foundation/interaction/h;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;",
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nDragAndDropHoverInteraction.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragAndDropHoverInteraction.kt\nandroidx/compose/foundation/text/input/internal/DragAndDropHoverInteractionKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,67:1\n1047#2,6:68\n1047#2,6:74\n*S KotlinDebug\n*F\n+ 1 DragAndDropHoverInteraction.kt\nandroidx/compose/foundation/text/input/internal/DragAndDropHoverInteractionKt\n*L\n54#1:68,6\n55#1:74,6\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(Landroidx/compose/foundation/interaction/h;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;
    .locals 6
    .param p0    # Landroidx/compose/foundation/interaction/h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x98c
        key = 0x30842d68
        startOffset = 0x71c
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/interaction/h;",
            "Landroidx/compose/runtime/h0;",
            "I)",
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Boolean;",
            ">;"
        }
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
    const-string v0, "androidx.compose.foundation.text.input.internal.collectIsDragAndDropHoveredAsState (DragAndDropHoverInteraction.kt:52)"

    .line 9
    const v1, 0x30842d68

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p2, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 19
    move-result-object v0

    .line 20
    sget-object v1, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 22
    invoke-virtual {v1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 25
    move-result-object v2

    .line 26
    const/4 v3, 0x0

    .line 27
    if-ne v0, v2, :cond_1

    .line 29
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 31
    const/4 v2, 0x2

    .line 32
    invoke-static {v0, v3, v2, v3}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 35
    move-result-object v0

    .line 36
    invoke-interface {p1, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 39
    :cond_1
    check-cast v0, Landroidx/compose/runtime/e5;

    .line 41
    and-int/lit8 v2, p2, 0xe

    .line 43
    xor-int/lit8 v4, v2, 0x6

    .line 45
    const/4 v5, 0x4

    .line 46
    if-le v4, v5, :cond_2

    .line 48
    invoke-interface {p1, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 51
    move-result v4

    .line 52
    if-nez v4, :cond_3

    .line 54
    :cond_2
    and-int/lit8 p2, p2, 0x6

    .line 56
    if-ne p2, v5, :cond_4

    .line 58
    :cond_3
    const/4 p2, 0x1

    .line 59
    goto :goto_0

    .line 60
    :cond_4
    const/4 p2, 0x0

    .line 61
    :goto_0
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 64
    move-result-object v4

    .line 65
    if-nez p2, :cond_5

    .line 67
    invoke-virtual {v1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 70
    move-result-object p2

    .line 71
    if-ne v4, p2, :cond_6

    .line 73
    :cond_5
    new-instance v4, Landroidx/compose/foundation/text/input/internal/k1$a;

    .line 75
    invoke-direct {v4, p0, v0, v3}, Landroidx/compose/foundation/text/input/internal/k1$a;-><init>(Landroidx/compose/foundation/interaction/h;Landroidx/compose/runtime/e5;Lkotlin/coroutines/Continuation;)V

    .line 78
    invoke-interface {p1, v4}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 81
    :cond_6
    check-cast v4, Lkotlin/jvm/functions/Function2;

    .line 83
    invoke-static {p0, v4, p1, v2}, Landroidx/compose/runtime/y1;->i(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 86
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 89
    move-result p0

    .line 90
    if-eqz p0, :cond_7

    .line 92
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 95
    :cond_7
    return-object v0
.end method
