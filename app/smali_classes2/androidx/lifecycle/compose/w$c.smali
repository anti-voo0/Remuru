.class public final Landroidx/lifecycle/compose/w$c;
.super Ljava/lang/Object;
.source "Effects.kt"

# interfaces
.implements Landroidx/compose/runtime/r1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/lifecycle/compose/w;->W(Landroidx/lifecycle/o0;Landroidx/lifecycle/compose/a0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleEffectKt\n*L\n1#1,69:1\n358#2,3:70\n*E\n"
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
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleEffectKt\n*L\n1#1,69:1\n358#2,3:70\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/lifecycle/o0;

.field final synthetic b:Landroidx/lifecycle/j0;

.field final synthetic c:Lkotlin/jvm/internal/Ref$ObjectRef;


# direct methods
.method public constructor <init>(Landroidx/lifecycle/o0;Landroidx/lifecycle/j0;Lkotlin/jvm/internal/Ref$ObjectRef;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/lifecycle/compose/w$c;->a:Landroidx/lifecycle/o0;

    .line 3
    iput-object p2, p0, Landroidx/lifecycle/compose/w$c;->b:Landroidx/lifecycle/j0;

    .line 5
    iput-object p3, p0, Landroidx/lifecycle/compose/w$c;->c:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    return-void
.end method


# virtual methods
.method public dispose()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/lifecycle/compose/w$c;->a:Landroidx/lifecycle/o0;

    .line 3
    invoke-interface {v0}, Landroidx/lifecycle/o0;->getLifecycle()Landroidx/lifecycle/d0;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Landroidx/lifecycle/compose/w$c;->b:Landroidx/lifecycle/j0;

    .line 9
    invoke-virtual {v0, v1}, Landroidx/lifecycle/d0;->g(Landroidx/lifecycle/n0;)V

    .line 12
    iget-object v0, p0, Landroidx/lifecycle/compose/w$c;->c:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 14
    iget-object v0, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 16
    check-cast v0, Landroidx/lifecycle/compose/b0;

    .line 18
    if-eqz v0, :cond_0

    .line 20
    invoke-interface {v0}, Landroidx/lifecycle/compose/b0;->a()V

    .line 23
    :cond_0
    return-void
.end method
