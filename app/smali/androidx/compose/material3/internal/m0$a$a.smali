.class final Landroidx/compose/material3/internal/m0$a$a;
.super Ljava/lang/Object;
.source "BasicEdgeToEdgeDialog.kt"

# interfaces
.implements Lkotlinx/coroutines/flow/j;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/internal/m0$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
.field final synthetic a:Landroidx/compose/material3/internal/h3;


# direct methods
.method constructor <init>(Landroidx/compose/material3/internal/h3;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/internal/m0$a$a;->a:Landroidx/compose/material3/internal/h3;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public final a(Landroidx/activity/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/activity/m;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object p2, p0, Landroidx/compose/material3/internal/m0$a$a;->a:Landroidx/compose/material3/internal/h3;

    .line 3
    check-cast p2, Landroidx/compose/material3/internal/i3;

    .line 5
    new-instance v0, Landroidx/compose/material3/internal/g0$b;

    .line 7
    invoke-virtual {p1}, Landroidx/activity/m;->d()F

    .line 10
    move-result v1

    .line 11
    invoke-virtual {p1}, Landroidx/activity/m;->e()F

    .line 14
    move-result v2

    .line 15
    invoke-virtual {p1}, Landroidx/activity/m;->b()F

    .line 18
    move-result v3

    .line 19
    invoke-virtual {p1}, Landroidx/activity/m;->c()I

    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_1

    .line 25
    const/4 v4, 0x1

    .line 26
    if-eq p1, v4, :cond_0

    .line 28
    sget-object p1, Landroidx/compose/material3/internal/n3;->None:Landroidx/compose/material3/internal/n3;

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    sget-object p1, Landroidx/compose/material3/internal/n3;->Right:Landroidx/compose/material3/internal/n3;

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    sget-object p1, Landroidx/compose/material3/internal/n3;->Left:Landroidx/compose/material3/internal/n3;

    .line 36
    :goto_0
    invoke-direct {v0, v1, v2, v3, p1}, Landroidx/compose/material3/internal/g0$b;-><init>(FFFLandroidx/compose/material3/internal/n3;)V

    .line 39
    invoke-virtual {p2, v0}, Landroidx/compose/material3/internal/i3;->a(Landroidx/compose/material3/internal/g0;)V

    .line 42
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 44
    return-object p1
.end method

.method public bridge synthetic emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/activity/m;

    .line 3
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/internal/m0$a$a;->a(Landroidx/activity/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
