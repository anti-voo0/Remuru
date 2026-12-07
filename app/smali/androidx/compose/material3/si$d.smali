.class final Landroidx/compose/material3/si$d;
.super Ljava/lang/Object;
.source "TextField.kt"

# interfaces
.implements Lkotlinx/coroutines/flow/j;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/si;->Jc(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/compose/foundation/interaction/c$a;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic b:Landroidx/compose/material3/si;


# direct methods
.method constructor <init>(Ljava/util/List;Landroidx/compose/material3/si;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/compose/foundation/interaction/c$a;",
            ">;",
            "Landroidx/compose/material3/si;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/si$d;->a:Ljava/util/List;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/si$d;->b:Landroidx/compose/material3/si;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public final a(Landroidx/compose/foundation/interaction/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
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
    instance-of p2, p1, Landroidx/compose/foundation/interaction/c$a;

    .line 3
    if-eqz p2, :cond_0

    .line 5
    iget-object p2, p0, Landroidx/compose/material3/si$d;->a:Ljava/util/List;

    .line 7
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    instance-of p2, p1, Landroidx/compose/foundation/interaction/c$b;

    .line 13
    if-eqz p2, :cond_1

    .line 15
    iget-object p2, p0, Landroidx/compose/material3/si$d;->a:Ljava/util/List;

    .line 17
    check-cast p1, Landroidx/compose/foundation/interaction/c$b;

    .line 19
    invoke-virtual {p1}, Landroidx/compose/foundation/interaction/c$b;->a()Landroidx/compose/foundation/interaction/c$a;

    .line 22
    move-result-object p1

    .line 23
    invoke-interface {p2, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 26
    :cond_1
    :goto_0
    iget-object p1, p0, Landroidx/compose/material3/si$d;->a:Ljava/util/List;

    .line 28
    check-cast p1, Ljava/util/Collection;

    .line 30
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 33
    move-result p1

    .line 34
    xor-int/lit8 p1, p1, 0x1

    .line 36
    iget-object p2, p0, Landroidx/compose/material3/si$d;->b:Landroidx/compose/material3/si;

    .line 38
    invoke-static {p2}, Landroidx/compose/material3/si;->wc(Landroidx/compose/material3/si;)Z

    .line 41
    move-result p2

    .line 42
    if-eq p1, p2, :cond_2

    .line 44
    iget-object p2, p0, Landroidx/compose/material3/si$d;->b:Landroidx/compose/material3/si;

    .line 46
    invoke-static {p2, p1}, Landroidx/compose/material3/si;->Cc(Landroidx/compose/material3/si;Z)V

    .line 49
    iget-object p1, p0, Landroidx/compose/material3/si$d;->b:Landroidx/compose/material3/si;

    .line 51
    invoke-static {p1}, Landroidx/compose/material3/si;->Ac(Landroidx/compose/material3/si;)V

    .line 54
    :cond_2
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/si$d;->a(Landroidx/compose/foundation/interaction/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
