.class public final Landroidx/compose/runtime/h7$b;
.super Lkotlin/coroutines/AbstractCoroutineContextElement;
.source "CoroutineExceptionHandler.kt"

# interfaces
.implements Lkotlinx/coroutines/n0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/runtime/h7;->getCoroutineContext()Lkotlin/coroutines/CoroutineContext;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 Effects.kt\nandroidx/compose/runtime/RememberedCoroutineScope\n*L\n1#1,48:1\n485#2,7:49\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\t\u00a8\u0006\n\u00b8\u0006\u0000"
    }
    d2 = {
        "kotlinx/coroutines/o0$a",
        "Lkotlin/coroutines/AbstractCoroutineContextElement;",
        "Lkotlinx/coroutines/n0;",
        "Lkotlin/coroutines/CoroutineContext;",
        "context",
        "",
        "exception",
        "",
        "L",
        "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V",
        "kotlinx-coroutines-core"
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
        "SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 Effects.kt\nandroidx/compose/runtime/RememberedCoroutineScope\n*L\n1#1,48:1\n485#2,7:49\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/runtime/tooling/n;

.field final synthetic c:Landroidx/compose/runtime/h7;


# direct methods
.method public constructor <init>(Lkotlinx/coroutines/n0$b;Landroidx/compose/runtime/tooling/n;Landroidx/compose/runtime/h7;)V
    .locals 0

    .prologue
    .line 1
    iput-object p2, p0, Landroidx/compose/runtime/h7$b;->b:Landroidx/compose/runtime/tooling/n;

    .line 3
    iput-object p3, p0, Landroidx/compose/runtime/h7$b;->c:Landroidx/compose/runtime/h7;

    .line 5
    invoke-direct {p0, p1}, Lkotlin/coroutines/AbstractCoroutineContextElement;-><init>(Lkotlin/coroutines/CoroutineContext$Key;)V

    .line 8
    return-void
.end method


# virtual methods
.method public L(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/h7$b;->b:Landroidx/compose/runtime/tooling/n;

    .line 3
    iget-object v1, p0, Landroidx/compose/runtime/h7$b;->c:Landroidx/compose/runtime/h7;

    .line 5
    invoke-virtual {v0, p2, v1}, Landroidx/compose/runtime/tooling/n;->j(Ljava/lang/Throwable;Ljava/lang/Object;)Z

    .line 8
    iget-object v0, p0, Landroidx/compose/runtime/h7$b;->c:Landroidx/compose/runtime/h7;

    .line 10
    invoke-static {v0}, Landroidx/compose/runtime/h7;->a(Landroidx/compose/runtime/h7;)Lkotlin/coroutines/CoroutineContext;

    .line 13
    move-result-object v0

    .line 14
    sget-object v1, Lkotlinx/coroutines/n0;->Y1:Lkotlinx/coroutines/n0$b;

    .line 16
    invoke-interface {v0, v1}, Lkotlin/coroutines/CoroutineContext;->e(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;

    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lkotlinx/coroutines/n0;

    .line 22
    if-eqz v0, :cond_0

    .line 24
    invoke-interface {v0, p1, p2}, Lkotlinx/coroutines/n0;->L(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V

    .line 27
    return-void

    .line 28
    :cond_0
    iget-object v0, p0, Landroidx/compose/runtime/h7$b;->c:Landroidx/compose/runtime/h7;

    .line 30
    invoke-static {v0}, Landroidx/compose/runtime/h7;->b(Landroidx/compose/runtime/h7;)Lkotlin/coroutines/CoroutineContext;

    .line 33
    move-result-object v0

    .line 34
    invoke-interface {v0, v1}, Lkotlin/coroutines/CoroutineContext;->e(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;

    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Lkotlinx/coroutines/n0;

    .line 40
    if-eqz v0, :cond_1

    .line 42
    invoke-interface {v0, p1, p2}, Lkotlinx/coroutines/n0;->L(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V

    .line 45
    return-void

    .line 46
    :cond_1
    throw p2
.end method
