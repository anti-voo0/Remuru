.class public final Landroidx/compose/runtime/saveable/t$b;
.super Ljava/lang/Object;
.source "Effects.kt"

# interfaces
.implements Landroidx/compose/runtime/r1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/runtime/saveable/t;->e(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 SaveableStateHolder.kt\nandroidx/compose/runtime/saveable/SaveableStateHolderImpl\n*L\n1#1,629:1\n92#2,4:630\n*E\n"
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
        "SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 SaveableStateHolder.kt\nandroidx/compose/runtime/saveable/SaveableStateHolderImpl\n*L\n1#1,629:1\n92#2,4:630\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/runtime/saveable/t;

.field final synthetic b:Ljava/lang/Object;

.field final synthetic c:Landroidx/compose/runtime/saveable/b0;


# direct methods
.method public constructor <init>(Landroidx/compose/runtime/saveable/t;Ljava/lang/Object;Landroidx/compose/runtime/saveable/b0;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/runtime/saveable/t$b;->a:Landroidx/compose/runtime/saveable/t;

    .line 3
    iput-object p2, p0, Landroidx/compose/runtime/saveable/t$b;->b:Ljava/lang/Object;

    .line 5
    iput-object p3, p0, Landroidx/compose/runtime/saveable/t$b;->c:Landroidx/compose/runtime/saveable/b0;

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    return-void
.end method


# virtual methods
.method public dispose()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/saveable/t$b;->a:Landroidx/compose/runtime/saveable/t;

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/saveable/t;->l(Landroidx/compose/runtime/saveable/t;)Landroidx/collection/r2;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Landroidx/compose/runtime/saveable/t$b;->b:Ljava/lang/Object;

    .line 9
    invoke-virtual {v0, v1}, Landroidx/collection/r2;->l0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, Landroidx/compose/runtime/saveable/t$b;->c:Landroidx/compose/runtime/saveable/b0;

    .line 15
    if-ne v0, v1, :cond_0

    .line 17
    iget-object v0, p0, Landroidx/compose/runtime/saveable/t$b;->a:Landroidx/compose/runtime/saveable/t;

    .line 19
    invoke-static {v0}, Landroidx/compose/runtime/saveable/t;->m(Landroidx/compose/runtime/saveable/t;)Ljava/util/Map;

    .line 22
    move-result-object v2

    .line 23
    iget-object v3, p0, Landroidx/compose/runtime/saveable/t$b;->b:Ljava/lang/Object;

    .line 25
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/runtime/saveable/t;->o(Landroidx/compose/runtime/saveable/t;Landroidx/compose/runtime/saveable/w;Ljava/util/Map;Ljava/lang/Object;)V

    .line 28
    :cond_0
    return-void
.end method
