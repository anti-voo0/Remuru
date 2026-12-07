.class public final Landroidx/compose/foundation/gestures/e5;
.super Ljava/lang/Object;
.source "Scrollable.android.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nScrollable.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scrollable.android.kt\nandroidx/compose/foundation/gestures/Scrollable_androidKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,33:1\n1047#2,6:34\n*S KotlinDebug\n*F\n+ 1 Scrollable.android.kt\nandroidx/compose/foundation/gestures/Scrollable_androidKt\n*L\n31#1:34,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0001\u0010\u0002\u001a\u000f\u0010\u0004\u001a\u00020\u0003H\u0001\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u00a8\u0006\u0006"
    }
    d2 = {
        "Landroidx/compose/foundation/gestures/p4;",
        "a",
        "()Landroidx/compose/foundation/gestures/p4;",
        "Landroidx/compose/foundation/gestures/y2;",
        "b",
        "(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/gestures/y2;",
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
        "SMAP\nScrollable.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scrollable.android.kt\nandroidx/compose/foundation/gestures/Scrollable_androidKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,33:1\n1047#2,6:34\n*S KotlinDebug\n*F\n+ 1 Scrollable.android.kt\nandroidx/compose/foundation/gestures/Scrollable_androidKt\n*L\n31#1:34,6\n*E\n"
    }
.end annotation


# direct methods
.method public static final a()Landroidx/compose/foundation/gestures/p4;
    .locals 4
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/gestures/v0;

    .line 3
    invoke-static {}, Landroidx/compose/foundation/gestures/t4;->i()Landroidx/compose/ui/unit/e;

    .line 6
    move-result-object v1

    .line 7
    invoke-static {v1}, Landroidx/compose/animation/t2;->c(Landroidx/compose/ui/unit/e;)Landroidx/compose/animation/core/g0;

    .line 10
    move-result-object v1

    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, 0x2

    .line 13
    invoke-direct {v0, v1, v2, v3, v2}, Landroidx/compose/foundation/gestures/v0;-><init>(Landroidx/compose/animation/core/g0;Landroidx/compose/ui/h0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 16
    return-object v0
.end method

.method public static final b(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/gestures/y2;
    .locals 3
    .param p0    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x4ce
        key = 0x9b0896b
        startOffset = 0x418
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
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
    const-string v0, "androidx.compose.foundation.gestures.rememberPlatformDefaultFlingBehavior (Scrollable.android.kt:28)"

    .line 9
    const v1, 0x9b0896b

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p1, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    invoke-static {p0, p1}, Landroidx/compose/animation/v2;->b(Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/g0;

    .line 20
    move-result-object p1

    .line 21
    invoke-interface {p0, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 24
    move-result v0

    .line 25
    invoke-interface {p0}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 28
    move-result-object v1

    .line 29
    if-nez v0, :cond_1

    .line 31
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 33
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 36
    move-result-object v0

    .line 37
    if-ne v1, v0, :cond_2

    .line 39
    :cond_1
    new-instance v1, Landroidx/compose/foundation/gestures/v0;

    .line 41
    const/4 v0, 0x2

    .line 42
    const/4 v2, 0x0

    .line 43
    invoke-direct {v1, p1, v2, v0, v2}, Landroidx/compose/foundation/gestures/v0;-><init>(Landroidx/compose/animation/core/g0;Landroidx/compose/ui/h0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 46
    invoke-interface {p0, v1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 49
    :cond_2
    check-cast v1, Landroidx/compose/foundation/gestures/v0;

    .line 51
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 54
    move-result p0

    .line 55
    if-eqz p0, :cond_3

    .line 57
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 60
    :cond_3
    return-object v1
.end method
