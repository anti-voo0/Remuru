.class public final Landroidx/compose/foundation/text/g6;
.super Ljava/lang/Object;
.source "BasicSecureTextField.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000c\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0001\u0018\u00002\u00020\u0001B\u0015\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u000f\u0010\u0008\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0010\u0010\n\u001a\u00020\u0007H\u0086@\u00a2\u0006\u0004\u0008\n\u0010\u000bR\u001a\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\rR\u0017\u0010\u0013\u001a\u00020\u000e8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u0010\u001a\u0004\u0008\u0011\u0010\u0012R\u0017\u0010\u0019\u001a\u00020\u00148\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010\u0016\u001a\u0004\u0008\u0017\u0010\u0018R\u0017\u0010\u001f\u001a\u00020\u001a8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001b\u0010\u001c\u001a\u0004\u0008\u001d\u0010\u001eR\u001a\u0010#\u001a\u0008\u0012\u0004\u0012\u00020\u00070 8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008!\u0010\"\u00a8\u0006$"
    }
    d2 = {
        "Landroidx/compose/foundation/text/g6;",
        "",
        "Landroidx/compose/runtime/d9;",
        "",
        "obfuscationMaskState",
        "<init>",
        "(Landroidx/compose/runtime/d9;)V",
        "",
        "j",
        "()V",
        "i",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "a",
        "Landroidx/compose/runtime/d9;",
        "Landroidx/compose/foundation/text/c6;",
        "b",
        "Landroidx/compose/foundation/text/c6;",
        "h",
        "()Landroidx/compose/foundation/text/c6;",
        "passwordInputTransformation",
        "Landroidx/compose/foundation/text/input/internal/s;",
        "c",
        "Landroidx/compose/foundation/text/input/internal/s;",
        "f",
        "()Landroidx/compose/foundation/text/input/internal/s;",
        "codepointTransformation",
        "Landroidx/compose/ui/g0;",
        "d",
        "Landroidx/compose/ui/g0;",
        "g",
        "()Landroidx/compose/ui/g0;",
        "focusChangeModifier",
        "Lkotlinx/coroutines/channels/p;",
        "e",
        "Lkotlinx/coroutines/channels/p;",
        "resetTimerSignal",
        "foundation"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final f:I = 0x8


# instance fields
.field private final a:Landroidx/compose/runtime/d9;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Character;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/foundation/text/c6;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/compose/foundation/text/input/internal/s;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/compose/ui/g0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Lkotlinx/coroutines/channels/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/channels/p<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/runtime/d9;)V
    .locals 2
    .param p1    # Landroidx/compose/runtime/d9;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Character;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/g6;->a:Landroidx/compose/runtime/d9;

    .line 6
    new-instance p1, Landroidx/compose/foundation/text/c6;

    .line 8
    new-instance v0, Landroidx/compose/foundation/text/g6$b;

    .line 10
    invoke-direct {v0, p0}, Landroidx/compose/foundation/text/g6$b;-><init>(Ljava/lang/Object;)V

    .line 13
    invoke-direct {p1, v0}, Landroidx/compose/foundation/text/c6;-><init>(Lkotlin/jvm/functions/Function0;)V

    .line 16
    iput-object p1, p0, Landroidx/compose/foundation/text/g6;->b:Landroidx/compose/foundation/text/c6;

    .line 18
    new-instance p1, Landroidx/compose/foundation/text/e6;

    .line 20
    invoke-direct {p1, p0}, Landroidx/compose/foundation/text/e6;-><init>(Landroidx/compose/foundation/text/g6;)V

    .line 23
    iput-object p1, p0, Landroidx/compose/foundation/text/g6;->c:Landroidx/compose/foundation/text/input/internal/s;

    .line 25
    sget-object p1, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 27
    new-instance v0, Landroidx/compose/foundation/text/f6;

    .line 29
    invoke-direct {v0, p0}, Landroidx/compose/foundation/text/f6;-><init>(Landroidx/compose/foundation/text/g6;)V

    .line 32
    invoke-static {p1, v0}, Landroidx/compose/ui/focus/f;->a(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 35
    move-result-object p1

    .line 36
    iput-object p1, p0, Landroidx/compose/foundation/text/g6;->d:Landroidx/compose/ui/g0;

    .line 38
    const/4 p1, 0x0

    .line 39
    const/4 v0, 0x6

    .line 40
    const v1, 0x7fffffff

    .line 43
    invoke-static {v1, p1, p1, v0, p1}, Lkotlinx/coroutines/channels/s;->d(ILkotlinx/coroutines/channels/j;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lkotlinx/coroutines/channels/p;

    .line 46
    move-result-object p1

    .line 47
    iput-object p1, p0, Landroidx/compose/foundation/text/g6;->e:Lkotlinx/coroutines/channels/p;

    .line 49
    return-void
.end method

.method public static synthetic a(Landroidx/compose/foundation/text/g6;Landroidx/compose/ui/focus/v0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/g6;->e(Landroidx/compose/foundation/text/g6;Landroidx/compose/ui/focus/v0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/foundation/text/g6;II)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/text/g6;->d(Landroidx/compose/foundation/text/g6;II)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic c(Landroidx/compose/foundation/text/g6;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/g6;->j()V

    .line 4
    return-void
.end method

.method private static final d(Landroidx/compose/foundation/text/g6;II)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/g6;->b:Landroidx/compose/foundation/text/c6;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/c6;->a()I

    .line 6
    move-result v0

    .line 7
    if-ne p1, v0, :cond_0

    .line 9
    return p2

    .line 10
    :cond_0
    iget-object p0, p0, Landroidx/compose/foundation/text/g6;->a:Landroidx/compose/runtime/d9;

    .line 12
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 15
    move-result-object p0

    .line 16
    check-cast p0, Ljava/lang/Character;

    .line 18
    invoke-virtual {p0}, Ljava/lang/Character;->charValue()C

    .line 21
    move-result p0

    .line 22
    return p0
.end method

.method private static final e(Landroidx/compose/foundation/text/g6;Landroidx/compose/ui/focus/v0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/compose/ui/focus/v0;->a()Z

    .line 4
    move-result p1

    .line 5
    if-nez p1, :cond_0

    .line 7
    iget-object p0, p0, Landroidx/compose/foundation/text/g6;->b:Landroidx/compose/foundation/text/c6;

    .line 9
    invoke-virtual {p0}, Landroidx/compose/foundation/text/c6;->c()V

    .line 12
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p0
.end method

.method private final j()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/g6;->e:Lkotlinx/coroutines/channels/p;

    .line 3
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 5
    invoke-interface {v0, v1}, Lkotlinx/coroutines/channels/m0;->n(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    instance-of v0, v0, Lkotlinx/coroutines/channels/t$c;

    .line 11
    if-eqz v0, :cond_0

    .line 13
    iget-object v0, p0, Landroidx/compose/foundation/text/g6;->b:Landroidx/compose/foundation/text/c6;

    .line 15
    invoke-virtual {v0}, Landroidx/compose/foundation/text/c6;->c()V

    .line 18
    :cond_0
    return-void
.end method


# virtual methods
.method public final f()Landroidx/compose/foundation/text/input/internal/s;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/g6;->c:Landroidx/compose/foundation/text/input/internal/s;

    .line 3
    return-object v0
.end method

.method public final g()Landroidx/compose/ui/g0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/g6;->d:Landroidx/compose/ui/g0;

    .line 3
    return-object v0
.end method

.method public final h()Landroidx/compose/foundation/text/c6;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/g6;->b:Landroidx/compose/foundation/text/c6;

    .line 3
    return-object v0
.end method

.method public final i(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .param p1    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/g6;->e:Lkotlinx/coroutines/channels/p;

    .line 3
    invoke-static {v0}, Lkotlinx/coroutines/flow/k;->X(Lkotlinx/coroutines/channels/l0;)Lkotlinx/coroutines/flow/i;

    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Landroidx/compose/foundation/text/g6$a;

    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-direct {v1, p0, v2}, Landroidx/compose/foundation/text/g6$a;-><init>(Landroidx/compose/foundation/text/g6;Lkotlin/coroutines/Continuation;)V

    .line 13
    invoke-static {v0, v1, p1}, Lkotlinx/coroutines/flow/k;->A(Lkotlinx/coroutines/flow/i;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 16
    move-result-object p1

    .line 17
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 19
    if-ne p1, v0, :cond_0

    .line 21
    return-object p1

    .line 22
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 24
    return-object p1
.end method
