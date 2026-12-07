.class final Landroidx/compose/material/ripple/k$a$a;
.super Ljava/lang/Object;
.source "Ripple.kt"

# interfaces
.implements Lkotlinx/coroutines/flow/j;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material/ripple/k$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lkotlinx/coroutines/flow/j;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/material/ripple/s;

.field final synthetic b:Lkotlinx/coroutines/r0;


# direct methods
.method constructor <init>(Landroidx/compose/material/ripple/s;Lkotlinx/coroutines/r0;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material/ripple/k$a$a;->a:Landroidx/compose/material/ripple/s;

    .line 3
    iput-object p2, p0, Landroidx/compose/material/ripple/k$a$a;->b:Lkotlinx/coroutines/r0;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public final a(Landroidx/compose/foundation/interaction/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/interaction/g;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    instance-of p2, p1, Landroidx/compose/foundation/interaction/l$b;

    .line 3
    if-eqz p2, :cond_0

    .line 5
    iget-object p2, p0, Landroidx/compose/material/ripple/k$a$a;->a:Landroidx/compose/material/ripple/s;

    .line 7
    check-cast p1, Landroidx/compose/foundation/interaction/l$b;

    .line 9
    iget-object v0, p0, Landroidx/compose/material/ripple/k$a$a;->b:Lkotlinx/coroutines/r0;

    .line 11
    invoke-virtual {p2, p1, v0}, Landroidx/compose/material/ripple/s;->c(Landroidx/compose/foundation/interaction/l$b;Lkotlinx/coroutines/r0;)V

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    instance-of p2, p1, Landroidx/compose/foundation/interaction/l$c;

    .line 17
    if-eqz p2, :cond_1

    .line 19
    iget-object p2, p0, Landroidx/compose/material/ripple/k$a$a;->a:Landroidx/compose/material/ripple/s;

    .line 21
    check-cast p1, Landroidx/compose/foundation/interaction/l$c;

    .line 23
    invoke-virtual {p1}, Landroidx/compose/foundation/interaction/l$c;->a()Landroidx/compose/foundation/interaction/l$b;

    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p2, p1}, Landroidx/compose/material/ripple/s;->e(Landroidx/compose/foundation/interaction/l$b;)V

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    instance-of p2, p1, Landroidx/compose/foundation/interaction/l$a;

    .line 33
    if-eqz p2, :cond_2

    .line 35
    iget-object p2, p0, Landroidx/compose/material/ripple/k$a$a;->a:Landroidx/compose/material/ripple/s;

    .line 37
    check-cast p1, Landroidx/compose/foundation/interaction/l$a;

    .line 39
    invoke-virtual {p1}, Landroidx/compose/foundation/interaction/l$a;->a()Landroidx/compose/foundation/interaction/l$b;

    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p2, p1}, Landroidx/compose/material/ripple/s;->e(Landroidx/compose/foundation/interaction/l$b;)V

    .line 46
    goto :goto_0

    .line 47
    :cond_2
    iget-object p2, p0, Landroidx/compose/material/ripple/k$a$a;->a:Landroidx/compose/material/ripple/s;

    .line 49
    iget-object v0, p0, Landroidx/compose/material/ripple/k$a$a;->b:Lkotlinx/coroutines/r0;

    .line 51
    invoke-virtual {p2, p1, v0}, Landroidx/compose/material/ripple/s;->g(Landroidx/compose/foundation/interaction/g;Lkotlinx/coroutines/r0;)V

    .line 54
    :goto_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 56
    return-object p1
.end method

.method public bridge synthetic emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/foundation/interaction/g;

    .line 3
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material/ripple/k$a$a;->a(Landroidx/compose/foundation/interaction/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
