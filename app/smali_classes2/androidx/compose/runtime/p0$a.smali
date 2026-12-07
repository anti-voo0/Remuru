.class public final Landroidx/compose/runtime/p0$a;
.super Ljava/lang/Object;
.source "Composition.kt"

# interfaces
.implements Landroidx/compose/runtime/tooling/t;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/runtime/p0;->g(Landroidx/compose/runtime/tooling/s;)Landroidx/compose/runtime/tooling/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nComposition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Composition.kt\nandroidx/compose/runtime/CompositionImpl$setObserver$2\n+ 2 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n*L\n1#1,1514:1\n33#2:1515\n*S KotlinDebug\n*F\n+ 1 Composition.kt\nandroidx/compose/runtime/CompositionImpl$setObserver$2\n*L\n796#1:1515\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "androidx/compose/runtime/p0$a",
        "Landroidx/compose/runtime/tooling/t;",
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
        "SMAP\nComposition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Composition.kt\nandroidx/compose/runtime/CompositionImpl$setObserver$2\n+ 2 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n*L\n1#1,1514:1\n33#2:1515\n*S KotlinDebug\n*F\n+ 1 Composition.kt\nandroidx/compose/runtime/CompositionImpl$setObserver$2\n*L\n796#1:1515\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/runtime/p0;

.field final synthetic b:Landroidx/compose/runtime/tooling/s;


# direct methods
.method constructor <init>(Landroidx/compose/runtime/p0;Landroidx/compose/runtime/tooling/s;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/runtime/p0$a;->a:Landroidx/compose/runtime/p0;

    .line 3
    iput-object p2, p0, Landroidx/compose/runtime/p0$a;->b:Landroidx/compose/runtime/tooling/s;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public dispose()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/p0$a;->a:Landroidx/compose/runtime/p0;

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/p0;->l(Landroidx/compose/runtime/p0;)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Landroidx/compose/runtime/p0$a;->a:Landroidx/compose/runtime/p0;

    .line 9
    iget-object v2, p0, Landroidx/compose/runtime/p0$a;->b:Landroidx/compose/runtime/tooling/s;

    .line 11
    monitor-enter v0

    .line 12
    :try_start_0
    invoke-virtual {v1}, Landroidx/compose/runtime/p0;->M()Landroidx/compose/runtime/b1;

    .line 15
    move-result-object v3

    .line 16
    invoke-virtual {v3}, Landroidx/compose/runtime/b1;->b()Landroidx/compose/runtime/tooling/s;

    .line 19
    move-result-object v3

    .line 20
    invoke-static {v3, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_0

    .line 26
    invoke-virtual {v1}, Landroidx/compose/runtime/p0;->M()Landroidx/compose/runtime/b1;

    .line 29
    move-result-object v2

    .line 30
    const/4 v3, 0x0

    .line 31
    invoke-virtual {v2, v3}, Landroidx/compose/runtime/b1;->d(Landroidx/compose/runtime/tooling/s;)V

    .line 34
    invoke-virtual {v1}, Landroidx/compose/runtime/p0;->M()Landroidx/compose/runtime/b1;

    .line 37
    move-result-object v1

    .line 38
    const/4 v2, 0x0

    .line 39
    invoke-virtual {v1, v2}, Landroidx/compose/runtime/b1;->e(Z)V

    .line 42
    goto :goto_0

    .line 43
    :catchall_0
    move-exception v1

    .line 44
    goto :goto_1

    .line 45
    :cond_0
    :goto_0
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    monitor-exit v0

    .line 48
    return-void

    .line 49
    :goto_1
    monitor-exit v0

    .line 50
    throw v1
.end method
