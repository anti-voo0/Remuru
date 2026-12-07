.class public final Landroidx/compose/animation/core/o1$a;
.super Ljava/lang/Object;
.source "Effects.kt"

# interfaces
.implements Landroidx/compose/runtime/r1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/animation/core/o1;->f(Landroidx/compose/animation/core/j1;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/b4;Landroidx/compose/animation/core/h1;Ljava/lang/String;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 InfiniteTransition.kt\nandroidx/compose/animation/core/InfiniteTransitionKt\n*L\n1#1,629:1\n266#2:630\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005\u00b8\u0006\u0000"
    }
    d2 = {
        "androidx/compose/runtime/s1$a",
        "Landroidx/compose/runtime/r1;",
        "",
        "dispose",
        "()V",
        "runtime"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 InfiniteTransition.kt\nandroidx/compose/animation/core/InfiniteTransitionKt\n*L\n1#1,629:1\n266#2:630\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/animation/core/j1;

.field final synthetic b:Landroidx/compose/animation/core/j1$a;


# direct methods
.method public constructor <init>(Landroidx/compose/animation/core/j1;Landroidx/compose/animation/core/j1$a;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/core/o1$a;->a:Landroidx/compose/animation/core/j1;

    .line 3
    iput-object p2, p0, Landroidx/compose/animation/core/o1$a;->b:Landroidx/compose/animation/core/j1$a;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public dispose()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/o1$a;->a:Landroidx/compose/animation/core/j1;

    .line 3
    iget-object v1, p0, Landroidx/compose/animation/core/o1$a;->b:Landroidx/compose/animation/core/j1$a;

    .line 5
    invoke-virtual {v0, v1}, Landroidx/compose/animation/core/j1;->m(Landroidx/compose/animation/core/j1$a;)V

    .line 8
    return-void
.end method
