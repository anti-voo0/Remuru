.class final Landroidx/compose/foundation/text/input/internal/n7$d;
.super Ljava/lang/Object;
.source "TransformedTextFieldState.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/input/internal/n7;->m(Landroidx/compose/foundation/text/input/q$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/foundation/text/input/internal/n7;

.field final synthetic b:Landroidx/compose/foundation/text/input/q$a;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/q$a;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/n7$d;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/text/input/internal/n7$d;->b:Landroidx/compose/foundation/text/input/q$a;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public final d(Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/n7$d;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 3
    invoke-static {p1}, Landroidx/compose/foundation/text/input/internal/n7;->f(Landroidx/compose/foundation/text/input/internal/n7;)Landroidx/compose/foundation/text/input/q;

    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/n7$d;->b:Landroidx/compose/foundation/text/input/q$a;

    .line 9
    invoke-virtual {p1, v0}, Landroidx/compose/foundation/text/input/q;->y(Landroidx/compose/foundation/text/input/q$a;)V

    .line 12
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/n7$d;->d(Ljava/lang/Throwable;)V

    .line 6
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    return-object p1
.end method
