.class final Landroidx/lifecycle/t2$b;
.super Ljava/lang/Object;
.source "WithLifecycleState.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/lifecycle/t2;->a(Landroidx/lifecycle/d0;Landroidx/lifecycle/d0$b;ZLkotlinx/coroutines/m0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function1<",
        "Ljava/lang/Throwable;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic a:Lkotlinx/coroutines/m0;

.field final synthetic b:Landroidx/lifecycle/d0;

.field final synthetic c:Landroidx/lifecycle/t2$c;


# direct methods
.method constructor <init>(Lkotlinx/coroutines/m0;Landroidx/lifecycle/d0;Landroidx/lifecycle/t2$c;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/lifecycle/t2$b;->a:Lkotlinx/coroutines/m0;

    .line 3
    iput-object p2, p0, Landroidx/lifecycle/t2$b;->b:Landroidx/lifecycle/d0;

    .line 5
    iput-object p3, p0, Landroidx/lifecycle/t2$b;->c:Landroidx/lifecycle/t2$c;

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    return-void
.end method


# virtual methods
.method public final d(Ljava/lang/Throwable;)V
    .locals 4

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/lifecycle/t2$b;->a:Lkotlinx/coroutines/m0;

    .line 3
    sget-object v0, Lkotlin/coroutines/EmptyCoroutineContext;->a:Lkotlin/coroutines/EmptyCoroutineContext;

    .line 5
    invoke-virtual {p1, v0}, Lkotlinx/coroutines/m0;->H0(Lkotlin/coroutines/CoroutineContext;)Z

    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 11
    iget-object p1, p0, Landroidx/lifecycle/t2$b;->a:Lkotlinx/coroutines/m0;

    .line 13
    new-instance v1, Landroidx/lifecycle/t2$b$a;

    .line 15
    iget-object v2, p0, Landroidx/lifecycle/t2$b;->b:Landroidx/lifecycle/d0;

    .line 17
    iget-object v3, p0, Landroidx/lifecycle/t2$b;->c:Landroidx/lifecycle/t2$c;

    .line 19
    invoke-direct {v1, v2, v3}, Landroidx/lifecycle/t2$b$a;-><init>(Landroidx/lifecycle/d0;Landroidx/lifecycle/t2$c;)V

    .line 22
    invoke-virtual {p1, v0, v1}, Lkotlinx/coroutines/m0;->q0(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V

    .line 25
    return-void

    .line 26
    :cond_0
    iget-object p1, p0, Landroidx/lifecycle/t2$b;->b:Landroidx/lifecycle/d0;

    .line 28
    iget-object v0, p0, Landroidx/lifecycle/t2$b;->c:Landroidx/lifecycle/t2$c;

    .line 30
    invoke-virtual {p1, v0}, Landroidx/lifecycle/d0;->g(Landroidx/lifecycle/n0;)V

    .line 33
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/lifecycle/t2$b;->d(Ljava/lang/Throwable;)V

    .line 6
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    return-object p1
.end method
