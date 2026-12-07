.class public final Landroidx/compose/animation/d0;
.super Ljava/lang/Object;
.source "CompositionLocals.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\"\'\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00008@X\u0080\u0084\u0002\u00a2\u0006\u0012\n\u0004\u0008\u0002\u0010\u0003\u0012\u0004\u0008\u0006\u0010\u0007\u001a\u0004\u0008\u0004\u0010\u0005\"\'\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\t0\u00008@X\u0080\u0084\u0002\u00a2\u0006\u0012\n\u0004\u0008\n\u0010\u0003\u0012\u0004\u0008\n\u0010\u0007\u001a\u0004\u0008\u0002\u0010\u0005\u00a8\u0006\u000c"
    }
    d2 = {
        "Landroidx/compose/runtime/g6;",
        "Landroidx/compose/animation/e1;",
        "a",
        "Lkotlin/Lazy;",
        "c",
        "()Landroidx/compose/runtime/g6;",
        "d",
        "()V",
        "LocalLookaheadAnimationVisualDebugConfig",
        "Landroidx/compose/ui/graphics/h2;",
        "b",
        "LocalLookaheadAnimationVisualDebugColor",
        "animation"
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
.field private static final a:Lkotlin/Lazy;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:Lkotlin/Lazy;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/animation/d0$b;->b:Landroidx/compose/animation/d0$b;

    .line 3
    invoke-static {v0}, Lkotlin/LazyKt;->c(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Landroidx/compose/animation/d0;->a:Lkotlin/Lazy;

    .line 9
    sget-object v0, Landroidx/compose/animation/d0$a;->b:Landroidx/compose/animation/d0$a;

    .line 11
    invoke-static {v0}, Lkotlin/LazyKt;->c(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Landroidx/compose/animation/d0;->b:Lkotlin/Lazy;

    .line 17
    return-void
.end method

.method public static final a()Landroidx/compose/runtime/g6;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/g6<",
            "Landroidx/compose/ui/graphics/h2;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/animation/d0;->b:Lkotlin/Lazy;

    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/runtime/g6;

    .line 9
    return-object v0
.end method

.method public static synthetic b()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public static final c()Landroidx/compose/runtime/g6;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/g6<",
            "Landroidx/compose/animation/e1;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/animation/d0;->a:Lkotlin/Lazy;

    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/runtime/g6;

    .line 9
    return-object v0
.end method

.method public static synthetic d()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method
