.class public interface abstract Landroidx/compose/foundation/text/input/internal/d4$a;
.super Ljava/lang/Object;
.source "LegacyPlatformTextInputServiceAdapter.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/foundation/text/input/internal/d4;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008f\u0018\u00002\u00020\u0001J:\u0010\t\u001a\u0004\u0018\u00010\u00082\'\u0010\u0007\u001a#\u0008\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002\u00a2\u0006\u0002\u0008\u0006H&\u00a2\u0006\u0004\u0008\t\u0010\nR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000b8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000c\u0010\rR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u000f8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0010\u0010\u0011R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00138&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00178&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u001c\u0010\u001d\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006\u001f\u00c0\u0006\u0001"
    }
    d2 = {
        "Landroidx/compose/foundation/text/input/internal/d4$a;",
        "",
        "Lkotlin/Function2;",
        "Landroidx/compose/ui/platform/h3;",
        "Lkotlin/coroutines/Continuation;",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "block",
        "Lkotlinx/coroutines/m2;",
        "q9",
        "(Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/m2;",
        "Landroidx/compose/ui/platform/v4;",
        "W",
        "()Landroidx/compose/ui/platform/v4;",
        "softwareKeyboardController",
        "Landroidx/compose/ui/layout/j0;",
        "O",
        "()Landroidx/compose/ui/layout/j0;",
        "layoutCoordinates",
        "Landroidx/compose/foundation/text/s5;",
        "Q5",
        "()Landroidx/compose/foundation/text/s5;",
        "legacyTextFieldState",
        "Landroidx/compose/foundation/text/selection/s4;",
        "r4",
        "()Landroidx/compose/foundation/text/selection/s4;",
        "textFieldSelectionManager",
        "Landroidx/compose/ui/platform/l5;",
        "c",
        "()Landroidx/compose/ui/platform/l5;",
        "viewConfiguration",
        "foundation"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# virtual methods
.method public abstract O()Landroidx/compose/ui/layout/j0;
    .annotation build Lqd/m;
    .end annotation
.end method

.method public abstract Q5()Landroidx/compose/foundation/text/s5;
    .annotation build Lqd/m;
    .end annotation
.end method

.method public abstract W()Landroidx/compose/ui/platform/v4;
    .annotation build Lqd/m;
    .end annotation
.end method

.method public abstract c()Landroidx/compose/ui/platform/l5;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract q9(Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/m2;
    .param p1    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/platform/h3;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "*>;+",
            "Ljava/lang/Object;",
            ">;)",
            "Lkotlinx/coroutines/m2;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end method

.method public abstract r4()Landroidx/compose/foundation/text/selection/s4;
    .annotation build Lqd/m;
    .end annotation
.end method
