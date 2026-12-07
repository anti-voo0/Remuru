.class public final Landroidx/activity/compose/i0$c;
.super Ljava/lang/Object;
.source "LifecycleEffect.kt"

# interfaces
.implements Landroidx/lifecycle/compose/b0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/activity/compose/i0;->g(ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLifecycleEffect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleStartStopEffectScope$onStopOrDispose$1\n+ 2 PredictiveBackHandler.kt\nandroidx/activity/compose/PredictiveBackHandlerKt\n*L\n1#1,393:1\n176#2:394\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005\u00b8\u0006\u0000"
    }
    d2 = {
        "androidx/lifecycle/compose/a0$a",
        "Landroidx/lifecycle/compose/b0;",
        "",
        "a",
        "()V",
        "lifecycle-runtime-compose_release"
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
        "SMAP\nLifecycleEffect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleStartStopEffectScope$onStopOrDispose$1\n+ 2 PredictiveBackHandler.kt\nandroidx/activity/compose/PredictiveBackHandlerKt\n*L\n1#1,393:1\n176#2:394\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/lifecycle/compose/a0;

.field final synthetic b:Landroidx/activity/compose/internal/b;

.field final synthetic c:Landroidx/activity/compose/r;


# direct methods
.method public constructor <init>(Landroidx/lifecycle/compose/a0;Landroidx/activity/compose/internal/b;Landroidx/activity/compose/r;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/activity/compose/i0$c;->a:Landroidx/lifecycle/compose/a0;

    .line 3
    iput-object p2, p0, Landroidx/activity/compose/i0$c;->b:Landroidx/activity/compose/internal/b;

    .line 5
    iput-object p3, p0, Landroidx/activity/compose/i0$c;->c:Landroidx/activity/compose/r;

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/compose/i0$c;->b:Landroidx/activity/compose/internal/b;

    .line 3
    iget-object v1, p0, Landroidx/activity/compose/i0$c;->c:Landroidx/activity/compose/r;

    .line 5
    invoke-virtual {v0, v1}, Landroidx/activity/compose/internal/b;->b(Landroidx/activity/compose/internal/a;)V

    .line 8
    return-void
.end method
