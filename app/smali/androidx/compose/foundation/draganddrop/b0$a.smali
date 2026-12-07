.class final Landroidx/compose/foundation/draganddrop/b0$a;
.super Ljava/lang/Object;
.source "LegacyDragAndDropSource.android.kt"

# interfaces
.implements Landroidx/compose/ui/input/pointer/PointerInputEventHandler;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/draganddrop/b0;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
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
.field final synthetic a:Landroidx/compose/foundation/draganddrop/b0;

.field final synthetic b:Landroidx/compose/ui/draganddrop/e;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/draganddrop/b0;Landroidx/compose/ui/draganddrop/e;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/draganddrop/b0$a;->a:Landroidx/compose/foundation/draganddrop/b0;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/draganddrop/b0$a;->b:Landroidx/compose/ui/draganddrop/e;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Landroidx/compose/ui/input/pointer/n0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/input/pointer/n0;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/draganddrop/b0$a;->a:Landroidx/compose/foundation/draganddrop/b0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/draganddrop/b0;->rc()Lkotlin/jvm/functions/Function2;

    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Landroidx/compose/foundation/draganddrop/b0$a$a;

    .line 9
    iget-object v2, p0, Landroidx/compose/foundation/draganddrop/b0$a;->b:Landroidx/compose/ui/draganddrop/e;

    .line 11
    iget-object v3, p0, Landroidx/compose/foundation/draganddrop/b0$a;->a:Landroidx/compose/foundation/draganddrop/b0;

    .line 13
    invoke-direct {v1, p1, v2, v3}, Landroidx/compose/foundation/draganddrop/b0$a$a;-><init>(Landroidx/compose/ui/input/pointer/n0;Landroidx/compose/ui/draganddrop/e;Landroidx/compose/foundation/draganddrop/b0;)V

    .line 16
    invoke-interface {v0, v1, p2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    move-result-object p1

    .line 20
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 22
    if-ne p1, p2, :cond_0

    .line 24
    return-object p1

    .line 25
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    return-object p1
.end method
