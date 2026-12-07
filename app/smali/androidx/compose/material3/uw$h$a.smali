.class final Landroidx/compose/material3/uw$h$a;
.super Ljava/lang/Object;
.source "SegmentedButton.kt"

# interfaces
.implements Lkotlinx/coroutines/flow/j;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/uw$h;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
.field final synthetic a:Landroidx/compose/runtime/c5;


# direct methods
.method constructor <init>(Landroidx/compose/runtime/c5;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/uw$h$a;->a:Landroidx/compose/runtime/c5;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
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
    instance-of p2, p1, Landroidx/compose/foundation/interaction/l$b;

    .line 3
    if-nez p2, :cond_2

    .line 5
    instance-of p2, p1, Landroidx/compose/foundation/interaction/c$a;

    .line 7
    if-eqz p2, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    instance-of p2, p1, Landroidx/compose/foundation/interaction/l$c;

    .line 12
    if-nez p2, :cond_1

    .line 14
    instance-of p2, p1, Landroidx/compose/foundation/interaction/c$b;

    .line 16
    if-nez p2, :cond_1

    .line 18
    instance-of p1, p1, Landroidx/compose/foundation/interaction/l$a;

    .line 20
    if-eqz p1, :cond_3

    .line 22
    :cond_1
    iget-object p1, p0, Landroidx/compose/material3/uw$h$a;->a:Landroidx/compose/runtime/c5;

    .line 24
    invoke-interface {p1}, Landroidx/compose/runtime/c5;->h()I

    .line 27
    move-result p2

    .line 28
    add-int/lit8 p2, p2, -0x1

    .line 30
    invoke-interface {p1, p2}, Landroidx/compose/runtime/c5;->o(I)V

    .line 33
    goto :goto_1

    .line 34
    :cond_2
    :goto_0
    iget-object p1, p0, Landroidx/compose/material3/uw$h$a;->a:Landroidx/compose/runtime/c5;

    .line 36
    invoke-interface {p1}, Landroidx/compose/runtime/c5;->h()I

    .line 39
    move-result p2

    .line 40
    add-int/lit8 p2, p2, 0x1

    .line 42
    invoke-interface {p1, p2}, Landroidx/compose/runtime/c5;->o(I)V

    .line 45
    :cond_3
    :goto_1
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 47
    return-object p1
.end method

.method public bridge synthetic emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/foundation/interaction/g;

    .line 3
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/uw$h$a;->a(Landroidx/compose/foundation/interaction/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
