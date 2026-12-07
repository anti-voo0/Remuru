.class final Landroidx/navigation/compose/e1$a$b;
.super Ljava/lang/Object;
.source "NavHost.kt"

# interfaces
.implements Lkotlinx/coroutines/flow/j;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/navigation/compose/e1$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
.field final synthetic a:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic b:Landroidx/compose/runtime/b5;


# direct methods
.method constructor <init>(Landroidx/compose/runtime/e5;Landroidx/compose/runtime/b5;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/e5<",
            "Ljava/lang/Boolean;",
            ">;",
            "Landroidx/compose/runtime/b5;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/navigation/compose/e1$a$b;->a:Landroidx/compose/runtime/e5;

    .line 3
    iput-object p2, p0, Landroidx/navigation/compose/e1$a$b;->b:Landroidx/compose/runtime/b5;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public final a(Landroidx/activity/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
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
    iget-object p2, p0, Landroidx/navigation/compose/e1$a$b;->a:Landroidx/compose/runtime/e5;

    .line 3
    const/4 v0, 0x1

    .line 4
    invoke-static {p2, v0}, Landroidx/navigation/compose/e1;->B0(Landroidx/compose/runtime/e5;Z)V

    .line 7
    iget-object p2, p0, Landroidx/navigation/compose/e1$a$b;->b:Landroidx/compose/runtime/b5;

    .line 9
    invoke-virtual {p1}, Landroidx/activity/m;->b()F

    .line 12
    move-result p1

    .line 13
    invoke-interface {p2, p1}, Landroidx/compose/runtime/b5;->A(F)V

    .line 16
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    return-object p1
.end method

.method public bridge synthetic emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/activity/m;

    .line 3
    invoke-virtual {p0, p1, p2}, Landroidx/navigation/compose/e1$a$b;->a(Landroidx/activity/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
