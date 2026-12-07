.class final Landroidx/compose/foundation/text/f4$a$a;
.super Ljava/lang/Object;
.source "CoreTextField.kt"

# interfaces
.implements Lkotlinx/coroutines/flow/j;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/f4$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
.field final synthetic a:Landroidx/compose/foundation/text/s5;

.field final synthetic b:Landroidx/compose/ui/text/input/a1;

.field final synthetic c:Landroidx/compose/foundation/text/selection/s4;

.field final synthetic d:Landroidx/compose/ui/text/input/u;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/text/s5;Landroidx/compose/ui/text/input/a1;Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/input/u;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/f4$a$a;->a:Landroidx/compose/foundation/text/s5;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/text/f4$a$a;->b:Landroidx/compose/ui/text/input/a1;

    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/text/f4$a$a;->c:Landroidx/compose/foundation/text/selection/s4;

    .line 7
    iput-object p4, p0, Landroidx/compose/foundation/text/f4$a$a;->d:Landroidx/compose/ui/text/input/u;

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    return-void
.end method


# virtual methods
.method public final a(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    iget-object p1, p0, Landroidx/compose/foundation/text/f4$a$a;->a:Landroidx/compose/foundation/text/s5;

    .line 5
    invoke-virtual {p1}, Landroidx/compose/foundation/text/s5;->h()Z

    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 11
    iget-object p1, p0, Landroidx/compose/foundation/text/f4$a$a;->b:Landroidx/compose/ui/text/input/a1;

    .line 13
    iget-object p2, p0, Landroidx/compose/foundation/text/f4$a$a;->a:Landroidx/compose/foundation/text/s5;

    .line 15
    iget-object v0, p0, Landroidx/compose/foundation/text/f4$a$a;->c:Landroidx/compose/foundation/text/selection/s4;

    .line 17
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 20
    move-result-object v0

    .line 21
    iget-object v1, p0, Landroidx/compose/foundation/text/f4$a$a;->d:Landroidx/compose/ui/text/input/u;

    .line 23
    iget-object v2, p0, Landroidx/compose/foundation/text/f4$a$a;->c:Landroidx/compose/foundation/text/selection/s4;

    .line 25
    invoke-virtual {v2}, Landroidx/compose/foundation/text/selection/s4;->h0()Landroidx/compose/ui/text/input/m0;

    .line 28
    move-result-object v2

    .line 29
    invoke-static {p1, p2, v0, v1, v2}, Landroidx/compose/foundation/text/f4;->Z(Landroidx/compose/ui/text/input/a1;Landroidx/compose/foundation/text/s5;Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/input/u;Landroidx/compose/ui/text/input/m0;)V

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    iget-object p1, p0, Landroidx/compose/foundation/text/f4$a$a;->a:Landroidx/compose/foundation/text/s5;

    .line 35
    invoke-static {p1}, Landroidx/compose/foundation/text/f4;->X(Landroidx/compose/foundation/text/s5;)V

    .line 38
    :goto_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 40
    return-object p1
.end method

.method public bridge synthetic emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 6
    move-result p1

    .line 7
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/f4$a$a;->a(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
