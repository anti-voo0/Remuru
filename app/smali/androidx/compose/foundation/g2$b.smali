.class final Landroidx/compose/foundation/g2$b;
.super Ljava/lang/Object;
.source "Clickable.kt"

# interfaces
.implements Landroidx/compose/ui/input/pointer/PointerInputEventHandler;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/g2;->Fc()Landroidx/compose/ui/input/pointer/c1;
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
.field final synthetic a:Landroidx/compose/foundation/g2;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/g2;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/g2$b;->a:Landroidx/compose/foundation/g2;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method

.method public static synthetic a(Landroidx/compose/foundation/g2;Lo0/g;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/g2$b;->f(Landroidx/compose/foundation/g2;Lo0/g;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/foundation/g2;Lo0/g;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/g2$b;->d(Landroidx/compose/foundation/g2;Lo0/g;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Landroidx/compose/foundation/g2;Lo0/g;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/g2$b;->e(Landroidx/compose/foundation/g2;Lo0/g;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final d(Landroidx/compose/foundation/g2;Lo0/g;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/g2;->kd(Landroidx/compose/foundation/g2;)Lkotlin/jvm/functions/Function0;

    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    invoke-interface {p0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 10
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p0
.end method

.method private static final e(Landroidx/compose/foundation/g2;Lo0/g;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/g2;->ld(Landroidx/compose/foundation/g2;)Lkotlin/jvm/functions/Function0;

    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 10
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/foundation/g2;->xd()Z

    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_1

    .line 16
    invoke-static {}, Landroidx/compose/ui/platform/o1;->s()Landroidx/compose/runtime/g6;

    .line 19
    move-result-object p1

    .line 20
    invoke-static {p0, p1}, Landroidx/compose/ui/node/i;->a(Landroidx/compose/ui/node/h;Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 23
    move-result-object p0

    .line 24
    check-cast p0, Lq0/a;

    .line 26
    sget-object p1, Lq0/b;->b:Lq0/b$a;

    .line 28
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    sget-object p1, Lq0/d;->a:Lq0/d;

    .line 33
    invoke-virtual {p1}, Lq0/d;->f()I

    .line 36
    move-result p1

    .line 37
    invoke-interface {p0, p1}, Lq0/a;->a(I)V

    .line 40
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 42
    return-object p0
.end method

.method private static final f(Landroidx/compose/foundation/g2;Lo0/g;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/d;->Mc()Z

    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    invoke-virtual {p0}, Landroidx/compose/foundation/d;->Oc()Lkotlin/jvm/functions/Function0;

    .line 10
    move-result-object p0

    .line 11
    invoke-interface {p0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 14
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    return-object p0
.end method


# virtual methods
.method public final invoke(Landroidx/compose/ui/input/pointer/n0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 9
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
    iget-object v0, p0, Landroidx/compose/foundation/g2$b;->a:Landroidx/compose/foundation/g2;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/d;->Mc()Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 10
    iget-object v0, p0, Landroidx/compose/foundation/g2$b;->a:Landroidx/compose/foundation/g2;

    .line 12
    invoke-static {v0}, Landroidx/compose/foundation/g2;->kd(Landroidx/compose/foundation/g2;)Lkotlin/jvm/functions/Function0;

    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_0

    .line 18
    iget-object v0, p0, Landroidx/compose/foundation/g2$b;->a:Landroidx/compose/foundation/g2;

    .line 20
    new-instance v2, Landroidx/compose/foundation/h2;

    .line 22
    invoke-direct {v2, v0}, Landroidx/compose/foundation/h2;-><init>(Landroidx/compose/foundation/g2;)V

    .line 25
    move-object v4, v2

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move-object v4, v1

    .line 28
    :goto_0
    iget-object v0, p0, Landroidx/compose/foundation/g2$b;->a:Landroidx/compose/foundation/g2;

    .line 30
    invoke-virtual {v0}, Landroidx/compose/foundation/d;->Mc()Z

    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_1

    .line 36
    iget-object v0, p0, Landroidx/compose/foundation/g2$b;->a:Landroidx/compose/foundation/g2;

    .line 38
    invoke-static {v0}, Landroidx/compose/foundation/g2;->ld(Landroidx/compose/foundation/g2;)Lkotlin/jvm/functions/Function0;

    .line 41
    move-result-object v0

    .line 42
    if-eqz v0, :cond_1

    .line 44
    iget-object v0, p0, Landroidx/compose/foundation/g2$b;->a:Landroidx/compose/foundation/g2;

    .line 46
    new-instance v2, Landroidx/compose/foundation/i2;

    .line 48
    invoke-direct {v2, v0}, Landroidx/compose/foundation/i2;-><init>(Landroidx/compose/foundation/g2;)V

    .line 51
    move-object v5, v2

    .line 52
    goto :goto_1

    .line 53
    :cond_1
    move-object v5, v1

    .line 54
    :goto_1
    new-instance v6, Landroidx/compose/foundation/g2$b$a;

    .line 56
    iget-object v0, p0, Landroidx/compose/foundation/g2$b;->a:Landroidx/compose/foundation/g2;

    .line 58
    invoke-direct {v6, v0, v1}, Landroidx/compose/foundation/g2$b$a;-><init>(Landroidx/compose/foundation/g2;Lkotlin/coroutines/Continuation;)V

    .line 61
    iget-object v0, p0, Landroidx/compose/foundation/g2$b;->a:Landroidx/compose/foundation/g2;

    .line 63
    new-instance v7, Landroidx/compose/foundation/j2;

    .line 65
    invoke-direct {v7, v0}, Landroidx/compose/foundation/j2;-><init>(Landroidx/compose/foundation/g2;)V

    .line 68
    move-object v3, p1

    .line 69
    move-object v8, p2

    .line 70
    invoke-static/range {v3 .. v8}, Landroidx/compose/foundation/gestures/j5;->n(Landroidx/compose/ui/input/pointer/n0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 73
    move-result-object p1

    .line 74
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 76
    if-ne p1, p2, :cond_2

    .line 78
    return-object p1

    .line 79
    :cond_2
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 81
    return-object p1
.end method
