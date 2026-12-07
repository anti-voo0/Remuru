.class public final Landroidx/compose/foundation/gestures/j5;
.super Ljava/lang/Object;
.source "TapGestureDetector.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTapGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TapGestureDetector.kt\nandroidx/compose/foundation/gestures/TapGestureDetectorKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,521:1\n35#2,5:522\n103#2:527\n35#2,5:528\n104#2:533\n88#2:534\n35#2,5:535\n89#2:540\n88#2:541\n35#2,5:542\n89#2:547\n88#2:548\n35#2,5:549\n89#2:554\n103#2:555\n35#2,5:556\n104#2:561\n103#2:562\n35#2,5:563\n104#2:568\n*S KotlinDebug\n*F\n+ 1 TapGestureDetector.kt\nandroidx/compose/foundation/gestures/TapGestureDetectorKt\n*L\n237#1:522,5\n238#1:527\n238#1:528,5\n238#1:533\n347#1:534\n347#1:535,5\n347#1:540\n350#1:541\n350#1:542,5\n350#1:547\n379#1:548\n379#1:549,5\n379#1:554\n385#1:555\n385#1:556,5\n385#1:561\n393#1:562\n393#1:563,5\n393#1:568\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u001a\u008d\u0001\u0010\r\u001a\u00020\u0003*\u00020\u00002\u0016\u0008\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00012\u0016\u0008\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00012/\u0008\u0002\u0010\u000b\u001a)\u0008\u0001\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00030\u0008\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006\u00a2\u0006\u0002\u0008\n2\u0016\u0008\u0002\u0010\u000c\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\u0086@\u00a2\u0006\u0004\u0008\r\u0010\u000e\u001a\u0095\u0001\u0010\u0014\u001a\u00020\u0003*\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00012-\u0010\u000b\u001a)\u0008\u0001\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00030\u0008\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006\u00a2\u0006\u0002\u0008\n2\u0014\u0010\u000c\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\u0080@\u00a2\u0006\u0004\u0008\u0014\u0010\u0015\u001a\u0014\u0010\u0016\u001a\u00020\u0003*\u00020\u000fH\u0082@\u00a2\u0006\u0004\u0008\u0016\u0010\u0017\u001a\u001e\u0010\u001a\u001a\u0004\u0018\u00010\u0018*\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0082@\u00a2\u0006\u0004\u0008\u001a\u0010\u001b\u001a]\u0010\u001c\u001a\u00020\u0003*\u00020\u00002/\u0008\u0002\u0010\u000b\u001a)\u0008\u0001\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00030\u0008\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006\u00a2\u0006\u0002\u0008\n2\u0016\u0008\u0002\u0010\u000c\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\u0080@\u00a2\u0006\u0004\u0008\u001c\u0010\u001d\u001a\u001e\u0010 \u001a\u00020\u0018*\u00020\u000f2\u0008\u0008\u0002\u0010\u001f\u001a\u00020\u001eH\u0087@\u00a2\u0006\u0004\u0008 \u0010!\u001a(\u0010$\u001a\u00020\u0018*\u00020\u000f2\u0008\u0008\u0002\u0010\u001f\u001a\u00020\u001e2\u0008\u0008\u0002\u0010#\u001a\u00020\"H\u0086@\u00a2\u0006\u0004\u0008$\u0010%\u001a(\u0010&\u001a\u00020\u0018*\u00020\u000f2\u0008\u0008\u0002\u0010\u001f\u001a\u00020\u001e2\u0008\u0008\u0002\u0010#\u001a\u00020\"H\u0080@\u00a2\u0006\u0004\u0008&\u0010%\u001a%\u0010)\u001a\u00020\u001e*\u00020\'2\u0006\u0010\u001f\u001a\u00020\u001e2\u0008\u0008\u0002\u0010(\u001a\u00020\u001eH\u0000\u00a2\u0006\u0004\u0008)\u0010*\u001a\u0016\u0010+\u001a\u0004\u0018\u00010\u0018*\u00020\u000fH\u0087@\u00a2\u0006\u0004\u0008+\u0010\u0017\u001a \u0010,\u001a\u0004\u0018\u00010\u0018*\u00020\u000f2\u0008\u0008\u0002\u0010#\u001a\u00020\"H\u0086@\u00a2\u0006\u0004\u0008,\u0010-\u001a\u001e\u0010/\u001a\u00020.*\u00020\u000f2\u0008\u0008\u0002\u0010#\u001a\u00020\"H\u0080@\u00a2\u0006\u0004\u0008/\u0010-\u001aN\u00106\u001a\u000200*\u00020\u00102\u0006\u00101\u001a\u0002002\u0008\u0008\u0002\u00103\u001a\u0002022\'\u00105\u001a#\u0008\u0001\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00030\u0008\u0012\u0006\u0012\u0004\u0018\u00010\t04\u00a2\u0006\u0002\u0008\nH\u0002\u00a2\u0006\u0004\u00086\u00107\";\u0010:\u001a)\u0008\u0001\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00030\u0008\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006\u00a2\u0006\u0002\u0008\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00088\u00109\u00a8\u0006;"
    }
    d2 = {
        "Landroidx/compose/ui/input/pointer/n0;",
        "Lkotlin/Function1;",
        "Lo0/g;",
        "",
        "onDoubleTap",
        "onLongPress",
        "Lkotlin/Function3;",
        "Landroidx/compose/foundation/gestures/v3;",
        "Lkotlin/coroutines/Continuation;",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "onPress",
        "onTap",
        "n",
        "(Landroidx/compose/ui/input/pointer/n0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroidx/compose/ui/input/pointer/c;",
        "Lkotlinx/coroutines/r0;",
        "scope",
        "Landroidx/compose/foundation/gestures/w3;",
        "pressScope",
        "t",
        "(Landroidx/compose/ui/input/pointer/c;Lkotlinx/coroutines/r0;Landroidx/compose/foundation/gestures/w3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "k",
        "(Landroidx/compose/ui/input/pointer/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroidx/compose/ui/input/pointer/f0;",
        "firstUp",
        "j",
        "(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/f0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "l",
        "(Landroidx/compose/ui/input/pointer/n0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "requireUnconsumed",
        "e",
        "(Landroidx/compose/ui/input/pointer/c;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroidx/compose/ui/input/pointer/u;",
        "pass",
        "d",
        "(Landroidx/compose/ui/input/pointer/c;ZLandroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "h",
        "Landroidx/compose/ui/input/pointer/s;",
        "onlyPrimaryMouseButton",
        "p",
        "(Landroidx/compose/ui/input/pointer/s;ZZ)Z",
        "x",
        "w",
        "(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroidx/compose/foundation/gestures/f3;",
        "u",
        "Lkotlinx/coroutines/m2;",
        "resetJob",
        "Lkotlinx/coroutines/t0;",
        "start",
        "Lkotlin/Function2;",
        "block",
        "r",
        "(Lkotlinx/coroutines/r0;Lkotlinx/coroutines/m2;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/m2;",
        "a",
        "Lkotlin/jvm/functions/Function3;",
        "NoPressGesture",
        "foundation"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nTapGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TapGestureDetector.kt\nandroidx/compose/foundation/gestures/TapGestureDetectorKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,521:1\n35#2,5:522\n103#2:527\n35#2,5:528\n104#2:533\n88#2:534\n35#2,5:535\n89#2:540\n88#2:541\n35#2,5:542\n89#2:547\n88#2:548\n35#2,5:549\n89#2:554\n103#2:555\n35#2,5:556\n104#2:561\n103#2:562\n35#2,5:563\n104#2:568\n*S KotlinDebug\n*F\n+ 1 TapGestureDetector.kt\nandroidx/compose/foundation/gestures/TapGestureDetectorKt\n*L\n237#1:522,5\n238#1:527\n238#1:528,5\n238#1:533\n347#1:534\n347#1:535,5\n347#1:540\n350#1:541\n350#1:542,5\n350#1:547\n379#1:548\n379#1:549,5\n379#1:554\n385#1:555\n385#1:556,5\n385#1:561\n393#1:562\n393#1:563,5\n393#1:568\n*E\n"
    }
.end annotation


# static fields
.field private static final a:Lkotlin/jvm/functions/Function3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function3<",
            "Landroidx/compose/foundation/gestures/v3;",
            "Lo0/g;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/gestures/j5$a;

    .line 3
    const/4 v1, 0x3

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-direct {v0, v1, v2}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 8
    sput-object v0, Landroidx/compose/foundation/gestures/j5;->a:Lkotlin/jvm/functions/Function3;

    .line 10
    return-void
.end method

.method public static final synthetic a(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/f0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/gestures/j5;->j(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/f0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic b(Landroidx/compose/ui/input/pointer/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/gestures/j5;->k(Landroidx/compose/ui/input/pointer/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic c()Lkotlin/jvm/functions/Function3;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/gestures/j5;->a:Lkotlin/jvm/functions/Function3;

    .line 3
    return-object v0
.end method

.method public static final d(Landroidx/compose/ui/input/pointer/c;ZLandroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .param p0    # Landroidx/compose/ui/input/pointer/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/input/pointer/u;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/input/pointer/c;",
            "Z",
            "Landroidx/compose/ui/input/pointer/u;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/ui/input/pointer/f0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p3, Landroidx/compose/foundation/gestures/j5$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Landroidx/compose/foundation/gestures/j5$b;

    .line 8
    iget v1, v0, Landroidx/compose/foundation/gestures/j5$b;->e:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/foundation/gestures/j5$b;->e:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/foundation/gestures/j5$b;

    .line 22
    invoke-direct {v0, p3}, Lkotlin/coroutines/jvm/internal/ContinuationImpl;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p3, v0, Landroidx/compose/foundation/gestures/j5$b;->d:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/foundation/gestures/j5$b;->e:I

    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 34
    if-ne v2, v3, :cond_1

    .line 36
    iget-boolean p0, v0, Landroidx/compose/foundation/gestures/j5$b;->c:Z

    .line 38
    iget-object p1, v0, Landroidx/compose/foundation/gestures/j5$b;->b:Ljava/lang/Object;

    .line 40
    check-cast p1, Landroidx/compose/ui/input/pointer/u;

    .line 42
    iget-object p2, v0, Landroidx/compose/foundation/gestures/j5$b;->a:Ljava/lang/Object;

    .line 44
    check-cast p2, Landroidx/compose/ui/input/pointer/c;

    .line 46
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 49
    move-object v6, p1

    .line 50
    move p1, p0

    .line 51
    move-object p0, p2

    .line 52
    move-object p2, v6

    .line 53
    goto :goto_1

    .line 54
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 56
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 58
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 61
    throw p0

    .line 62
    :cond_2
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 65
    :cond_3
    iput-object p0, v0, Landroidx/compose/foundation/gestures/j5$b;->a:Ljava/lang/Object;

    .line 67
    iput-object p2, v0, Landroidx/compose/foundation/gestures/j5$b;->b:Ljava/lang/Object;

    .line 69
    iput-boolean p1, v0, Landroidx/compose/foundation/gestures/j5$b;->c:Z

    .line 71
    iput v3, v0, Landroidx/compose/foundation/gestures/j5$b;->e:I

    .line 73
    invoke-interface {p0, p2, v0}, Landroidx/compose/ui/input/pointer/c;->W8(Landroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 76
    move-result-object p3

    .line 77
    if-ne p3, v1, :cond_4

    .line 79
    return-object v1

    .line 80
    :cond_4
    :goto_1
    check-cast p3, Landroidx/compose/ui/input/pointer/s;

    .line 82
    const/4 v2, 0x0

    .line 83
    const/4 v4, 0x2

    .line 84
    const/4 v5, 0x0

    .line 85
    invoke-static {p3, p1, v2, v4, v5}, Landroidx/compose/foundation/gestures/j5;->q(Landroidx/compose/ui/input/pointer/s;ZZILjava/lang/Object;)Z

    .line 88
    move-result v4

    .line 89
    if-eqz v4, :cond_3

    .line 91
    invoke-virtual {p3}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 94
    move-result-object p0

    .line 95
    invoke-interface {p0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 98
    move-result-object p0

    .line 99
    return-object p0
.end method

.method public static final synthetic e(Landroidx/compose/ui/input/pointer/c;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Maintained for binary compatibility. Use version with PointerEventPass instead."
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/input/pointer/u;->Main:Landroidx/compose/ui/input/pointer/u;

    .line 3
    invoke-static {p0, p1, v0, p2}, Landroidx/compose/foundation/gestures/j5;->d(Landroidx/compose/ui/input/pointer/c;ZLandroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static synthetic f(Landroidx/compose/ui/input/pointer/c;ZLandroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 3
    if-eqz p5, :cond_0

    .line 5
    const/4 p1, 0x1

    .line 6
    :cond_0
    and-int/lit8 p4, p4, 0x2

    .line 8
    if-eqz p4, :cond_1

    .line 10
    sget-object p2, Landroidx/compose/ui/input/pointer/u;->Main:Landroidx/compose/ui/input/pointer/u;

    .line 12
    :cond_1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/gestures/j5;->d(Landroidx/compose/ui/input/pointer/c;ZLandroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static synthetic g(Landroidx/compose/ui/input/pointer/c;ZLkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    const/4 p4, 0x1

    .line 2
    and-int/2addr p3, p4

    .line 3
    if-eqz p3, :cond_0

    .line 5
    move p1, p4

    .line 6
    :cond_0
    sget-object p3, Landroidx/compose/ui/input/pointer/u;->Main:Landroidx/compose/ui/input/pointer/u;

    .line 8
    invoke-static {p0, p1, p3, p2}, Landroidx/compose/foundation/gestures/j5;->d(Landroidx/compose/ui/input/pointer/c;ZLandroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static final h(Landroidx/compose/ui/input/pointer/c;ZLandroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .param p0    # Landroidx/compose/ui/input/pointer/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/input/pointer/u;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/input/pointer/c;",
            "Z",
            "Landroidx/compose/ui/input/pointer/u;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/ui/input/pointer/f0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p3, Landroidx/compose/foundation/gestures/j5$c;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Landroidx/compose/foundation/gestures/j5$c;

    .line 8
    iget v1, v0, Landroidx/compose/foundation/gestures/j5$c;->e:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/foundation/gestures/j5$c;->e:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/foundation/gestures/j5$c;

    .line 22
    invoke-direct {v0, p3}, Lkotlin/coroutines/jvm/internal/ContinuationImpl;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p3, v0, Landroidx/compose/foundation/gestures/j5$c;->d:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/foundation/gestures/j5$c;->e:I

    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 34
    if-ne v2, v3, :cond_1

    .line 36
    iget-boolean p0, v0, Landroidx/compose/foundation/gestures/j5$c;->c:Z

    .line 38
    iget-object p1, v0, Landroidx/compose/foundation/gestures/j5$c;->b:Ljava/lang/Object;

    .line 40
    check-cast p1, Landroidx/compose/ui/input/pointer/u;

    .line 42
    iget-object p2, v0, Landroidx/compose/foundation/gestures/j5$c;->a:Ljava/lang/Object;

    .line 44
    check-cast p2, Landroidx/compose/ui/input/pointer/c;

    .line 46
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 49
    move-object v4, p1

    .line 50
    move p1, p0

    .line 51
    move-object p0, p2

    .line 52
    move-object p2, v4

    .line 53
    goto :goto_1

    .line 54
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 56
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 58
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 61
    throw p0

    .line 62
    :cond_2
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 65
    :cond_3
    iput-object p0, v0, Landroidx/compose/foundation/gestures/j5$c;->a:Ljava/lang/Object;

    .line 67
    iput-object p2, v0, Landroidx/compose/foundation/gestures/j5$c;->b:Ljava/lang/Object;

    .line 69
    iput-boolean p1, v0, Landroidx/compose/foundation/gestures/j5$c;->c:Z

    .line 71
    iput v3, v0, Landroidx/compose/foundation/gestures/j5$c;->e:I

    .line 73
    invoke-interface {p0, p2, v0}, Landroidx/compose/ui/input/pointer/c;->W8(Landroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 76
    move-result-object p3

    .line 77
    if-ne p3, v1, :cond_4

    .line 79
    return-object v1

    .line 80
    :cond_4
    :goto_1
    check-cast p3, Landroidx/compose/ui/input/pointer/s;

    .line 82
    invoke-static {p3, p1, v3}, Landroidx/compose/foundation/gestures/j5;->p(Landroidx/compose/ui/input/pointer/s;ZZ)Z

    .line 85
    move-result v2

    .line 86
    if-eqz v2, :cond_3

    .line 88
    invoke-virtual {p3}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 91
    move-result-object p0

    .line 92
    const/4 p1, 0x0

    .line 93
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 96
    move-result-object p0

    .line 97
    return-object p0
.end method

.method public static synthetic i(Landroidx/compose/ui/input/pointer/c;ZLandroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 3
    if-eqz p5, :cond_0

    .line 5
    const/4 p1, 0x1

    .line 6
    :cond_0
    and-int/lit8 p4, p4, 0x2

    .line 8
    if-eqz p4, :cond_1

    .line 10
    sget-object p2, Landroidx/compose/ui/input/pointer/u;->Main:Landroidx/compose/ui/input/pointer/u;

    .line 12
    :cond_1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/gestures/j5;->h(Landroidx/compose/ui/input/pointer/c;ZLandroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method private static final j(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/f0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/input/pointer/c;",
            "Landroidx/compose/ui/input/pointer/f0;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/ui/input/pointer/f0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/ui/input/pointer/c;->c()Landroidx/compose/ui/platform/l5;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Landroidx/compose/ui/platform/l5;->i()J

    .line 8
    move-result-wide v0

    .line 9
    new-instance v2, Landroidx/compose/foundation/gestures/j5$d;

    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-direct {v2, p1, v3}, Landroidx/compose/foundation/gestures/j5$d;-><init>(Landroidx/compose/ui/input/pointer/f0;Lkotlin/coroutines/Continuation;)V

    .line 15
    invoke-interface {p0, v0, v1, v2, p2}, Landroidx/compose/ui/input/pointer/c;->g7(JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method private static final k(Landroidx/compose/ui/input/pointer/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/input/pointer/c;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/foundation/gestures/j5$e;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Landroidx/compose/foundation/gestures/j5$e;

    .line 8
    iget v1, v0, Landroidx/compose/foundation/gestures/j5$e;->c:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/foundation/gestures/j5$e;->c:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/foundation/gestures/j5$e;

    .line 22
    invoke-direct {v0, p1}, Lkotlin/coroutines/jvm/internal/ContinuationImpl;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p1, v0, Landroidx/compose/foundation/gestures/j5$e;->b:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/foundation/gestures/j5$e;->c:I

    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 34
    if-ne v2, v3, :cond_1

    .line 36
    iget-object p0, v0, Landroidx/compose/foundation/gestures/j5$e;->a:Ljava/lang/Object;

    .line 38
    check-cast p0, Landroidx/compose/ui/input/pointer/c;

    .line 40
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 43
    goto :goto_2

    .line 44
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 46
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    throw p0

    .line 52
    :cond_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 55
    :goto_1
    iput-object p0, v0, Landroidx/compose/foundation/gestures/j5$e;->a:Ljava/lang/Object;

    .line 57
    iput v3, v0, Landroidx/compose/foundation/gestures/j5$e;->c:I

    .line 59
    const/4 p1, 0x0

    .line 60
    invoke-static {p0, p1, v0, v3, p1}, Landroidx/compose/ui/input/pointer/c;->x1(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 63
    move-result-object p1

    .line 64
    if-ne p1, v1, :cond_3

    .line 66
    return-object v1

    .line 67
    :cond_3
    :goto_2
    check-cast p1, Landroidx/compose/ui/input/pointer/s;

    .line 69
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 72
    move-result-object v2

    .line 73
    move-object v4, v2

    .line 74
    check-cast v4, Ljava/util/Collection;

    .line 76
    invoke-interface {v4}, Ljava/util/Collection;->size()I

    .line 79
    move-result v4

    .line 80
    const/4 v5, 0x0

    .line 81
    move v6, v5

    .line 82
    :goto_3
    if-ge v6, v4, :cond_4

    .line 84
    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 87
    move-result-object v7

    .line 88
    check-cast v7, Landroidx/compose/ui/input/pointer/f0;

    .line 90
    invoke-virtual {v7}, Landroidx/compose/ui/input/pointer/f0;->a()V

    .line 93
    add-int/lit8 v6, v6, 0x1

    .line 95
    goto :goto_3

    .line 96
    :cond_4
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 99
    move-result-object p1

    .line 100
    move-object v2, p1

    .line 101
    check-cast v2, Ljava/util/Collection;

    .line 103
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 106
    move-result v2

    .line 107
    :goto_4
    if-ge v5, v2, :cond_6

    .line 109
    invoke-interface {p1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 112
    move-result-object v4

    .line 113
    check-cast v4, Landroidx/compose/ui/input/pointer/f0;

    .line 115
    invoke-virtual {v4}, Landroidx/compose/ui/input/pointer/f0;->z()Z

    .line 118
    move-result v4

    .line 119
    if-eqz v4, :cond_5

    .line 121
    goto :goto_1

    .line 122
    :cond_5
    add-int/lit8 v5, v5, 0x1

    .line 124
    goto :goto_4

    .line 125
    :cond_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 127
    return-object p0
.end method

.method public static final l(Landroidx/compose/ui/input/pointer/n0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .param p0    # Landroidx/compose/ui/input/pointer/n0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/input/pointer/n0;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/gestures/v3;",
            "-",
            "Lo0/g;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lo0/g;",
            "Lkotlin/Unit;",
            ">;",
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
    new-instance v4, Landroidx/compose/foundation/gestures/w3;

    .line 3
    invoke-direct {v4, p0}, Landroidx/compose/foundation/gestures/w3;-><init>(Landroidx/compose/ui/unit/e;)V

    .line 6
    new-instance v0, Landroidx/compose/foundation/gestures/j5$f;

    .line 8
    const/4 v5, 0x0

    .line 9
    move-object v1, p0

    .line 10
    move-object v2, p1

    .line 11
    move-object v3, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/gestures/j5$f;-><init>(Landroidx/compose/ui/input/pointer/n0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/gestures/w3;Lkotlin/coroutines/Continuation;)V

    .line 15
    invoke-static {v0, p3}, Lkotlinx/coroutines/s0;->g(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 18
    move-result-object p0

    .line 19
    sget-object p1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 21
    if-ne p0, p1, :cond_0

    .line 23
    return-object p0

    .line 24
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    return-object p0
.end method

.method public static synthetic m(Landroidx/compose/ui/input/pointer/n0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 3
    if-eqz p5, :cond_0

    .line 5
    sget-object p1, Landroidx/compose/foundation/gestures/j5;->a:Lkotlin/jvm/functions/Function3;

    .line 7
    :cond_0
    and-int/lit8 p4, p4, 0x2

    .line 9
    if-eqz p4, :cond_1

    .line 11
    const/4 p2, 0x0

    .line 12
    :cond_1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/gestures/j5;->l(Landroidx/compose/ui/input/pointer/n0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static final n(Landroidx/compose/ui/input/pointer/n0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .param p0    # Landroidx/compose/ui/input/pointer/n0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/input/pointer/n0;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lo0/g;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lo0/g;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/gestures/v3;",
            "-",
            "Lo0/g;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lo0/g;",
            "Lkotlin/Unit;",
            ">;",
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
    new-instance v0, Landroidx/compose/foundation/gestures/j5$g;

    .line 3
    const/4 v6, 0x0

    .line 4
    move-object v1, p0

    .line 5
    move-object v2, p1

    .line 6
    move-object v3, p2

    .line 7
    move-object v4, p3

    .line 8
    move-object v5, p4

    .line 9
    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/gestures/j5$g;-><init>(Landroidx/compose/ui/input/pointer/n0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)V

    .line 12
    invoke-static {v0, p5}, Lkotlinx/coroutines/s0;->g(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 15
    move-result-object p0

    .line 16
    sget-object p1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 18
    if-ne p0, p1, :cond_0

    .line 20
    return-object p0

    .line 21
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 23
    return-object p0
.end method

.method public static synthetic o(Landroidx/compose/ui/input/pointer/n0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    and-int/lit8 p7, p6, 0x1

    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p7, :cond_0

    .line 6
    move-object p1, v0

    .line 7
    :cond_0
    and-int/lit8 p7, p6, 0x2

    .line 9
    if-eqz p7, :cond_1

    .line 11
    move-object p2, v0

    .line 12
    :cond_1
    and-int/lit8 p7, p6, 0x4

    .line 14
    if-eqz p7, :cond_2

    .line 16
    sget-object p3, Landroidx/compose/foundation/gestures/j5;->a:Lkotlin/jvm/functions/Function3;

    .line 18
    :cond_2
    and-int/lit8 p6, p6, 0x8

    .line 20
    if-eqz p6, :cond_3

    .line 22
    move-object p4, v0

    .line 23
    :cond_3
    invoke-static/range {p0 .. p5}, Landroidx/compose/foundation/gestures/j5;->n(Landroidx/compose/ui/input/pointer/n0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 26
    move-result-object p0

    .line 27
    return-object p0
.end method

.method public static final p(Landroidx/compose/ui/input/pointer/s;ZZ)Z
    .locals 5
    .param p0    # Landroidx/compose/ui/input/pointer/s;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p2, :cond_1

    .line 4
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 7
    move-result-object p2

    .line 8
    move-object v1, p2

    .line 9
    check-cast v1, Ljava/util/Collection;

    .line 11
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 14
    move-result v1

    .line 15
    move v2, v0

    .line 16
    :goto_0
    if-ge v2, v1, :cond_0

    .line 18
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    move-result-object v3

    .line 22
    check-cast v3, Landroidx/compose/ui/input/pointer/f0;

    .line 24
    invoke-virtual {v3}, Landroidx/compose/ui/input/pointer/f0;->G()I

    .line 27
    move-result v3

    .line 28
    sget-object v4, Landroidx/compose/ui/input/pointer/t0;->b:Landroidx/compose/ui/input/pointer/t0$a;

    .line 30
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    invoke-static {}, Landroidx/compose/ui/input/pointer/t0;->b()I

    .line 36
    move-result v4

    .line 37
    if-ne v3, v4, :cond_1

    .line 39
    add-int/lit8 v2, v2, 0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/s;->d()I

    .line 45
    move-result p2

    .line 46
    invoke-static {p2}, Landroidx/compose/ui/input/pointer/x;->o(I)Z

    .line 49
    move-result p2

    .line 50
    if-nez p2, :cond_1

    .line 52
    return v0

    .line 53
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 56
    move-result-object p0

    .line 57
    move-object p2, p0

    .line 58
    check-cast p2, Ljava/util/Collection;

    .line 60
    invoke-interface {p2}, Ljava/util/Collection;->size()I

    .line 63
    move-result p2

    .line 64
    move v1, v0

    .line 65
    :goto_1
    if-ge v1, p2, :cond_4

    .line 67
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 70
    move-result-object v2

    .line 71
    check-cast v2, Landroidx/compose/ui/input/pointer/f0;

    .line 73
    if-eqz p1, :cond_2

    .line 75
    invoke-static {v2}, Landroidx/compose/ui/input/pointer/t;->b(Landroidx/compose/ui/input/pointer/f0;)Z

    .line 78
    move-result v2

    .line 79
    goto :goto_2

    .line 80
    :cond_2
    invoke-static {v2}, Landroidx/compose/ui/input/pointer/t;->c(Landroidx/compose/ui/input/pointer/f0;)Z

    .line 83
    move-result v2

    .line 84
    :goto_2
    if-nez v2, :cond_3

    .line 86
    return v0

    .line 87
    :cond_3
    add-int/lit8 v1, v1, 0x1

    .line 89
    goto :goto_1

    .line 90
    :cond_4
    const/4 p0, 0x1

    .line 91
    return p0
.end method

.method public static synthetic q(Landroidx/compose/ui/input/pointer/s;ZZILjava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 3
    if-eqz p3, :cond_0

    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/gestures/j5;->p(Landroidx/compose/ui/input/pointer/s;ZZ)Z

    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method private static final r(Lkotlinx/coroutines/r0;Lkotlinx/coroutines/m2;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/m2;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/r0;",
            "Lkotlinx/coroutines/m2;",
            "Lkotlinx/coroutines/t0;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Lkotlinx/coroutines/r0;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)",
            "Lkotlinx/coroutines/m2;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v3, Landroidx/compose/foundation/gestures/j5$h;

    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {v3, p1, p3, v0}, Landroidx/compose/foundation/gestures/j5$h;-><init>(Lkotlinx/coroutines/m2;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)V

    .line 7
    const/4 v4, 0x1

    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v1, 0x0

    .line 10
    move-object v0, p0

    .line 11
    move-object v2, p2

    .line 12
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method static synthetic s(Lkotlinx/coroutines/r0;Lkotlinx/coroutines/m2;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p4, p4, 0x2

    .line 3
    if-eqz p4, :cond_0

    .line 5
    sget-object p2, Lkotlinx/coroutines/t0;->UNDISPATCHED:Lkotlinx/coroutines/t0;

    .line 7
    :cond_0
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/gestures/j5;->r(Lkotlinx/coroutines/r0;Lkotlinx/coroutines/m2;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/m2;

    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static final t(Landroidx/compose/ui/input/pointer/c;Lkotlinx/coroutines/r0;Landroidx/compose/foundation/gestures/w3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 19
    .param p0    # Landroidx/compose/ui/input/pointer/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlinx/coroutines/r0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/gestures/w3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/input/pointer/c;",
            "Lkotlinx/coroutines/r0;",
            "Landroidx/compose/foundation/gestures/w3;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lo0/g;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lo0/g;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/gestures/v3;",
            "-",
            "Lo0/g;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lo0/g;",
            "Lkotlin/Unit;",
            ">;",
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
    move-object/from16 v0, p7

    .line 3
    instance-of v1, v0, Landroidx/compose/foundation/gestures/j5$i;

    .line 5
    if-eqz v1, :cond_0

    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, Landroidx/compose/foundation/gestures/j5$i;

    .line 10
    iget v2, v1, Landroidx/compose/foundation/gestures/j5$i;->k:I

    .line 12
    const/high16 v3, -0x80000000

    .line 14
    and-int v4, v2, v3

    .line 16
    if-eqz v4, :cond_0

    .line 18
    sub-int/2addr v2, v3

    .line 19
    iput v2, v1, Landroidx/compose/foundation/gestures/j5$i;->k:I

    .line 21
    :goto_0
    move-object v5, v1

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    new-instance v1, Landroidx/compose/foundation/gestures/j5$i;

    .line 25
    invoke-direct {v1, v0}, Lkotlin/coroutines/jvm/internal/ContinuationImpl;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 28
    goto :goto_0

    .line 29
    :goto_1
    iget-object v0, v5, Landroidx/compose/foundation/gestures/j5$i;->j:Ljava/lang/Object;

    .line 31
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 33
    iget v2, v5, Landroidx/compose/foundation/gestures/j5$i;->k:I

    .line 35
    const/4 v8, 0x1

    .line 36
    const/4 v9, 0x0

    .line 37
    packed-switch v2, :pswitch_data_0

    .line 40
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 42
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 44
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    throw v0

    .line 48
    :pswitch_0
    iget-object v1, v5, Landroidx/compose/foundation/gestures/j5$i;->c:Ljava/lang/Object;

    .line 50
    check-cast v1, Lkotlinx/coroutines/m2;

    .line 52
    iget-object v2, v5, Landroidx/compose/foundation/gestures/j5$i;->b:Ljava/lang/Object;

    .line 54
    check-cast v2, Landroidx/compose/foundation/gestures/w3;

    .line 56
    iget-object v3, v5, Landroidx/compose/foundation/gestures/j5$i;->a:Ljava/lang/Object;

    .line 58
    check-cast v3, Lkotlinx/coroutines/r0;

    .line 60
    invoke-static {v0}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 63
    goto/16 :goto_e

    .line 65
    :pswitch_1
    iget-object v2, v5, Landroidx/compose/foundation/gestures/j5$i;->i:Ljava/lang/Object;

    .line 67
    check-cast v2, Landroidx/compose/ui/input/pointer/f0;

    .line 69
    iget-object v3, v5, Landroidx/compose/foundation/gestures/j5$i;->h:Ljava/lang/Object;

    .line 71
    check-cast v3, Landroidx/compose/ui/input/pointer/f0;

    .line 73
    iget-object v4, v5, Landroidx/compose/foundation/gestures/j5$i;->g:Ljava/lang/Object;

    .line 75
    check-cast v4, Lkotlinx/coroutines/m2;

    .line 77
    iget-object v6, v5, Landroidx/compose/foundation/gestures/j5$i;->f:Ljava/lang/Object;

    .line 79
    check-cast v6, Lkotlin/jvm/functions/Function1;

    .line 81
    iget-object v7, v5, Landroidx/compose/foundation/gestures/j5$i;->e:Ljava/lang/Object;

    .line 83
    check-cast v7, Lkotlin/jvm/functions/Function1;

    .line 85
    iget-object v8, v5, Landroidx/compose/foundation/gestures/j5$i;->d:Ljava/lang/Object;

    .line 87
    check-cast v8, Lkotlin/jvm/functions/Function1;

    .line 89
    iget-object v10, v5, Landroidx/compose/foundation/gestures/j5$i;->c:Ljava/lang/Object;

    .line 91
    check-cast v10, Landroidx/compose/foundation/gestures/w3;

    .line 93
    iget-object v11, v5, Landroidx/compose/foundation/gestures/j5$i;->b:Ljava/lang/Object;

    .line 95
    check-cast v11, Lkotlinx/coroutines/r0;

    .line 97
    iget-object v12, v5, Landroidx/compose/foundation/gestures/j5$i;->a:Ljava/lang/Object;

    .line 99
    check-cast v12, Landroidx/compose/ui/input/pointer/c;

    .line 101
    invoke-static {v0}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 104
    move-object/from16 v18, v3

    .line 106
    move-object v3, v2

    .line 107
    move-object v2, v4

    .line 108
    move-object/from16 v4, v18

    .line 110
    goto/16 :goto_c

    .line 112
    :pswitch_2
    iget-object v1, v5, Landroidx/compose/foundation/gestures/j5$i;->f:Ljava/lang/Object;

    .line 114
    check-cast v1, Landroidx/compose/ui/input/pointer/f0;

    .line 116
    iget-object v2, v5, Landroidx/compose/foundation/gestures/j5$i;->e:Ljava/lang/Object;

    .line 118
    check-cast v2, Lkotlinx/coroutines/m2;

    .line 120
    iget-object v3, v5, Landroidx/compose/foundation/gestures/j5$i;->d:Ljava/lang/Object;

    .line 122
    check-cast v3, Lkotlin/jvm/functions/Function1;

    .line 124
    iget-object v4, v5, Landroidx/compose/foundation/gestures/j5$i;->c:Ljava/lang/Object;

    .line 126
    check-cast v4, Lkotlin/jvm/functions/Function1;

    .line 128
    iget-object v6, v5, Landroidx/compose/foundation/gestures/j5$i;->b:Ljava/lang/Object;

    .line 130
    check-cast v6, Landroidx/compose/foundation/gestures/w3;

    .line 132
    iget-object v5, v5, Landroidx/compose/foundation/gestures/j5$i;->a:Ljava/lang/Object;

    .line 134
    check-cast v5, Lkotlinx/coroutines/r0;

    .line 136
    invoke-static {v0}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 139
    goto/16 :goto_b

    .line 141
    :pswitch_3
    iget-object v2, v5, Landroidx/compose/foundation/gestures/j5$i;->i:Ljava/lang/Object;

    .line 143
    check-cast v2, Lkotlinx/coroutines/m2;

    .line 145
    iget-object v3, v5, Landroidx/compose/foundation/gestures/j5$i;->h:Ljava/lang/Object;

    .line 147
    check-cast v3, Landroidx/compose/ui/input/pointer/f0;

    .line 149
    iget-object v4, v5, Landroidx/compose/foundation/gestures/j5$i;->g:Ljava/lang/Object;

    .line 151
    check-cast v4, Lkotlin/jvm/functions/Function1;

    .line 153
    iget-object v6, v5, Landroidx/compose/foundation/gestures/j5$i;->f:Ljava/lang/Object;

    .line 155
    check-cast v6, Lkotlin/jvm/functions/Function3;

    .line 157
    iget-object v7, v5, Landroidx/compose/foundation/gestures/j5$i;->e:Ljava/lang/Object;

    .line 159
    check-cast v7, Lkotlin/jvm/functions/Function1;

    .line 161
    iget-object v10, v5, Landroidx/compose/foundation/gestures/j5$i;->d:Ljava/lang/Object;

    .line 163
    check-cast v10, Lkotlin/jvm/functions/Function1;

    .line 165
    iget-object v11, v5, Landroidx/compose/foundation/gestures/j5$i;->c:Ljava/lang/Object;

    .line 167
    check-cast v11, Landroidx/compose/foundation/gestures/w3;

    .line 169
    iget-object v12, v5, Landroidx/compose/foundation/gestures/j5$i;->b:Ljava/lang/Object;

    .line 171
    check-cast v12, Lkotlinx/coroutines/r0;

    .line 173
    iget-object v13, v5, Landroidx/compose/foundation/gestures/j5$i;->a:Ljava/lang/Object;

    .line 175
    check-cast v13, Landroidx/compose/ui/input/pointer/c;

    .line 177
    invoke-static {v0}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 180
    move-object/from16 v18, v7

    .line 182
    move-object v7, v4

    .line 183
    move-object v4, v6

    .line 184
    move-object v6, v11

    .line 185
    move-object v11, v10

    .line 186
    move-object/from16 v10, v18

    .line 188
    goto/16 :goto_a

    .line 190
    :pswitch_4
    iget-object v1, v5, Landroidx/compose/foundation/gestures/j5$i;->c:Ljava/lang/Object;

    .line 192
    check-cast v1, Lkotlinx/coroutines/m2;

    .line 194
    iget-object v2, v5, Landroidx/compose/foundation/gestures/j5$i;->b:Ljava/lang/Object;

    .line 196
    check-cast v2, Landroidx/compose/foundation/gestures/w3;

    .line 198
    iget-object v3, v5, Landroidx/compose/foundation/gestures/j5$i;->a:Ljava/lang/Object;

    .line 200
    check-cast v3, Lkotlinx/coroutines/r0;

    .line 202
    invoke-static {v0}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 205
    goto/16 :goto_6

    .line 207
    :pswitch_5
    iget-object v2, v5, Landroidx/compose/foundation/gestures/j5$i;->i:Ljava/lang/Object;

    .line 209
    check-cast v2, Lkotlinx/coroutines/m2;

    .line 211
    iget-object v3, v5, Landroidx/compose/foundation/gestures/j5$i;->h:Ljava/lang/Object;

    .line 213
    check-cast v3, Landroidx/compose/ui/input/pointer/f0;

    .line 215
    iget-object v4, v5, Landroidx/compose/foundation/gestures/j5$i;->g:Ljava/lang/Object;

    .line 217
    check-cast v4, Lkotlin/jvm/functions/Function1;

    .line 219
    iget-object v6, v5, Landroidx/compose/foundation/gestures/j5$i;->f:Ljava/lang/Object;

    .line 221
    check-cast v6, Lkotlin/jvm/functions/Function3;

    .line 223
    iget-object v7, v5, Landroidx/compose/foundation/gestures/j5$i;->e:Ljava/lang/Object;

    .line 225
    check-cast v7, Lkotlin/jvm/functions/Function1;

    .line 227
    iget-object v10, v5, Landroidx/compose/foundation/gestures/j5$i;->d:Ljava/lang/Object;

    .line 229
    check-cast v10, Lkotlin/jvm/functions/Function1;

    .line 231
    iget-object v11, v5, Landroidx/compose/foundation/gestures/j5$i;->c:Ljava/lang/Object;

    .line 233
    check-cast v11, Landroidx/compose/foundation/gestures/w3;

    .line 235
    iget-object v12, v5, Landroidx/compose/foundation/gestures/j5$i;->b:Ljava/lang/Object;

    .line 237
    check-cast v12, Lkotlinx/coroutines/r0;

    .line 239
    iget-object v13, v5, Landroidx/compose/foundation/gestures/j5$i;->a:Ljava/lang/Object;

    .line 241
    check-cast v13, Landroidx/compose/ui/input/pointer/c;

    .line 243
    invoke-static {v0}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 246
    move-object/from16 v18, v12

    .line 248
    move-object v12, v10

    .line 249
    move-object/from16 v10, v18

    .line 251
    goto/16 :goto_5

    .line 253
    :pswitch_6
    iget-object v2, v5, Landroidx/compose/foundation/gestures/j5$i;->h:Ljava/lang/Object;

    .line 255
    check-cast v2, Lkotlinx/coroutines/m2;

    .line 257
    iget-object v3, v5, Landroidx/compose/foundation/gestures/j5$i;->g:Ljava/lang/Object;

    .line 259
    check-cast v3, Lkotlin/jvm/functions/Function1;

    .line 261
    iget-object v4, v5, Landroidx/compose/foundation/gestures/j5$i;->f:Ljava/lang/Object;

    .line 263
    check-cast v4, Lkotlin/jvm/functions/Function3;

    .line 265
    iget-object v6, v5, Landroidx/compose/foundation/gestures/j5$i;->e:Ljava/lang/Object;

    .line 267
    check-cast v6, Lkotlin/jvm/functions/Function1;

    .line 269
    iget-object v7, v5, Landroidx/compose/foundation/gestures/j5$i;->d:Ljava/lang/Object;

    .line 271
    check-cast v7, Lkotlin/jvm/functions/Function1;

    .line 273
    iget-object v10, v5, Landroidx/compose/foundation/gestures/j5$i;->c:Ljava/lang/Object;

    .line 275
    check-cast v10, Landroidx/compose/foundation/gestures/w3;

    .line 277
    iget-object v11, v5, Landroidx/compose/foundation/gestures/j5$i;->b:Ljava/lang/Object;

    .line 279
    check-cast v11, Lkotlinx/coroutines/r0;

    .line 281
    iget-object v12, v5, Landroidx/compose/foundation/gestures/j5$i;->a:Ljava/lang/Object;

    .line 283
    check-cast v12, Landroidx/compose/ui/input/pointer/c;

    .line 285
    invoke-static {v0}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 288
    goto/16 :goto_4

    .line 290
    :pswitch_7
    iget-object v2, v5, Landroidx/compose/foundation/gestures/j5$i;->g:Ljava/lang/Object;

    .line 292
    check-cast v2, Lkotlin/jvm/functions/Function1;

    .line 294
    iget-object v3, v5, Landroidx/compose/foundation/gestures/j5$i;->f:Ljava/lang/Object;

    .line 296
    check-cast v3, Lkotlin/jvm/functions/Function3;

    .line 298
    iget-object v4, v5, Landroidx/compose/foundation/gestures/j5$i;->e:Ljava/lang/Object;

    .line 300
    check-cast v4, Lkotlin/jvm/functions/Function1;

    .line 302
    iget-object v6, v5, Landroidx/compose/foundation/gestures/j5$i;->d:Ljava/lang/Object;

    .line 304
    check-cast v6, Lkotlin/jvm/functions/Function1;

    .line 306
    iget-object v7, v5, Landroidx/compose/foundation/gestures/j5$i;->c:Ljava/lang/Object;

    .line 308
    check-cast v7, Landroidx/compose/foundation/gestures/w3;

    .line 310
    iget-object v10, v5, Landroidx/compose/foundation/gestures/j5$i;->b:Ljava/lang/Object;

    .line 312
    check-cast v10, Lkotlinx/coroutines/r0;

    .line 314
    iget-object v11, v5, Landroidx/compose/foundation/gestures/j5$i;->a:Ljava/lang/Object;

    .line 316
    check-cast v11, Landroidx/compose/ui/input/pointer/c;

    .line 318
    invoke-static {v0}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 321
    move-object v14, v2

    .line 322
    move-object v13, v3

    .line 323
    move-object v12, v4

    .line 324
    goto :goto_2

    .line 325
    :pswitch_8
    invoke-static {v0}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 328
    move-object/from16 v2, p0

    .line 330
    iput-object v2, v5, Landroidx/compose/foundation/gestures/j5$i;->a:Ljava/lang/Object;

    .line 332
    move-object/from16 v0, p1

    .line 334
    iput-object v0, v5, Landroidx/compose/foundation/gestures/j5$i;->b:Ljava/lang/Object;

    .line 336
    move-object/from16 v10, p2

    .line 338
    iput-object v10, v5, Landroidx/compose/foundation/gestures/j5$i;->c:Ljava/lang/Object;

    .line 340
    move-object/from16 v11, p3

    .line 342
    iput-object v11, v5, Landroidx/compose/foundation/gestures/j5$i;->d:Ljava/lang/Object;

    .line 344
    move-object/from16 v12, p4

    .line 346
    iput-object v12, v5, Landroidx/compose/foundation/gestures/j5$i;->e:Ljava/lang/Object;

    .line 348
    move-object/from16 v13, p5

    .line 350
    iput-object v13, v5, Landroidx/compose/foundation/gestures/j5$i;->f:Ljava/lang/Object;

    .line 352
    move-object/from16 v14, p6

    .line 354
    iput-object v14, v5, Landroidx/compose/foundation/gestures/j5$i;->g:Ljava/lang/Object;

    .line 356
    iput v8, v5, Landroidx/compose/foundation/gestures/j5$i;->k:I

    .line 358
    const/4 v3, 0x0

    .line 359
    const/4 v4, 0x0

    .line 360
    const/4 v6, 0x3

    .line 361
    const/4 v7, 0x0

    .line 362
    invoke-static/range {v2 .. v7}, Landroidx/compose/foundation/gestures/j5;->f(Landroidx/compose/ui/input/pointer/c;ZLandroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 365
    move-result-object v3

    .line 366
    if-ne v3, v1, :cond_1

    .line 368
    goto/16 :goto_d

    .line 370
    :cond_1
    move-object v7, v10

    .line 371
    move-object v6, v11

    .line 372
    move-object/from16 v11, p0

    .line 374
    move-object v10, v0

    .line 375
    move-object v0, v3

    .line 376
    :goto_2
    move-object v3, v0

    .line 377
    check-cast v3, Landroidx/compose/ui/input/pointer/f0;

    .line 379
    invoke-virtual {v3}, Landroidx/compose/ui/input/pointer/f0;->a()V

    .line 382
    sget-object v0, Lkotlinx/coroutines/t0;->UNDISPATCHED:Lkotlinx/coroutines/t0;

    .line 384
    new-instance v2, Landroidx/compose/foundation/gestures/j5$r;

    .line 386
    invoke-direct {v2, v7, v9}, Landroidx/compose/foundation/gestures/j5$r;-><init>(Landroidx/compose/foundation/gestures/w3;Lkotlin/coroutines/Continuation;)V

    .line 389
    const/4 v4, 0x1

    .line 390
    const/4 v15, 0x0

    .line 391
    const/16 v16, 0x0

    .line 393
    move-object/from16 p2, v0

    .line 395
    move-object/from16 p3, v2

    .line 397
    move/from16 p4, v4

    .line 399
    move-object/from16 p0, v10

    .line 401
    move-object/from16 p5, v15

    .line 403
    move-object/from16 p1, v16

    .line 405
    invoke-static/range {p0 .. p5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 408
    move-result-object v0

    .line 409
    sget-object v2, Landroidx/compose/foundation/gestures/j5;->a:Lkotlin/jvm/functions/Function3;

    .line 411
    if-eq v13, v2, :cond_2

    .line 413
    new-instance v2, Landroidx/compose/foundation/gestures/j5$j;

    .line 415
    invoke-direct {v2, v13, v7, v3, v9}, Landroidx/compose/foundation/gestures/j5$j;-><init>(Lkotlin/jvm/functions/Function3;Landroidx/compose/foundation/gestures/w3;Landroidx/compose/ui/input/pointer/f0;Lkotlin/coroutines/Continuation;)V

    .line 418
    const/4 v4, 0x2

    .line 419
    const/4 v15, 0x0

    .line 420
    const/16 v16, 0x0

    .line 422
    move-object/from16 p1, v0

    .line 424
    move-object/from16 p3, v2

    .line 426
    move/from16 p4, v4

    .line 428
    move-object/from16 p0, v10

    .line 430
    move-object/from16 p5, v15

    .line 432
    move-object/from16 p2, v16

    .line 434
    invoke-static/range {p0 .. p5}, Landroidx/compose/foundation/gestures/j5;->s(Lkotlinx/coroutines/r0;Lkotlinx/coroutines/m2;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 437
    move-object/from16 v2, p1

    .line 439
    goto :goto_3

    .line 440
    :cond_2
    move-object v2, v0

    .line 441
    :goto_3
    if-nez v12, :cond_4

    .line 443
    iput-object v11, v5, Landroidx/compose/foundation/gestures/j5$i;->a:Ljava/lang/Object;

    .line 445
    iput-object v10, v5, Landroidx/compose/foundation/gestures/j5$i;->b:Ljava/lang/Object;

    .line 447
    iput-object v7, v5, Landroidx/compose/foundation/gestures/j5$i;->c:Ljava/lang/Object;

    .line 449
    iput-object v6, v5, Landroidx/compose/foundation/gestures/j5$i;->d:Ljava/lang/Object;

    .line 451
    iput-object v12, v5, Landroidx/compose/foundation/gestures/j5$i;->e:Ljava/lang/Object;

    .line 453
    iput-object v13, v5, Landroidx/compose/foundation/gestures/j5$i;->f:Ljava/lang/Object;

    .line 455
    iput-object v14, v5, Landroidx/compose/foundation/gestures/j5$i;->g:Ljava/lang/Object;

    .line 457
    iput-object v2, v5, Landroidx/compose/foundation/gestures/j5$i;->h:Ljava/lang/Object;

    .line 459
    const/4 v0, 0x2

    .line 460
    iput v0, v5, Landroidx/compose/foundation/gestures/j5$i;->k:I

    .line 462
    invoke-static {v11, v9, v5, v8, v9}, Landroidx/compose/foundation/gestures/j5;->y(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 465
    move-result-object v0

    .line 466
    if-ne v0, v1, :cond_3

    .line 468
    goto/16 :goto_d

    .line 470
    :cond_3
    move-object v3, v7

    .line 471
    move-object v7, v6

    .line 472
    move-object v6, v12

    .line 473
    move-object v12, v11

    .line 474
    move-object v11, v10

    .line 475
    move-object v10, v3

    .line 476
    move-object v4, v13

    .line 477
    move-object v3, v14

    .line 478
    :goto_4
    check-cast v0, Landroidx/compose/ui/input/pointer/f0;

    .line 480
    goto/16 :goto_8

    .line 482
    :cond_4
    iput-object v11, v5, Landroidx/compose/foundation/gestures/j5$i;->a:Ljava/lang/Object;

    .line 484
    iput-object v10, v5, Landroidx/compose/foundation/gestures/j5$i;->b:Ljava/lang/Object;

    .line 486
    iput-object v7, v5, Landroidx/compose/foundation/gestures/j5$i;->c:Ljava/lang/Object;

    .line 488
    iput-object v6, v5, Landroidx/compose/foundation/gestures/j5$i;->d:Ljava/lang/Object;

    .line 490
    iput-object v12, v5, Landroidx/compose/foundation/gestures/j5$i;->e:Ljava/lang/Object;

    .line 492
    iput-object v13, v5, Landroidx/compose/foundation/gestures/j5$i;->f:Ljava/lang/Object;

    .line 494
    iput-object v14, v5, Landroidx/compose/foundation/gestures/j5$i;->g:Ljava/lang/Object;

    .line 496
    iput-object v3, v5, Landroidx/compose/foundation/gestures/j5$i;->h:Ljava/lang/Object;

    .line 498
    iput-object v2, v5, Landroidx/compose/foundation/gestures/j5$i;->i:Ljava/lang/Object;

    .line 500
    const/4 v0, 0x3

    .line 501
    iput v0, v5, Landroidx/compose/foundation/gestures/j5$i;->k:I

    .line 503
    invoke-static {v11, v9, v5, v8, v9}, Landroidx/compose/foundation/gestures/j5;->v(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 506
    move-result-object v0

    .line 507
    if-ne v0, v1, :cond_5

    .line 509
    goto/16 :goto_d

    .line 511
    :cond_5
    move-object v4, v12

    .line 512
    move-object v12, v6

    .line 513
    move-object v6, v13

    .line 514
    move-object v13, v11

    .line 515
    move-object v11, v7

    .line 516
    move-object v7, v4

    .line 517
    move-object v4, v14

    .line 518
    :goto_5
    check-cast v0, Landroidx/compose/foundation/gestures/f3;

    .line 520
    sget-object v14, Landroidx/compose/foundation/gestures/f3$c;->b:Landroidx/compose/foundation/gestures/f3$c;

    .line 522
    invoke-static {v0, v14}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 525
    move-result v14

    .line 526
    if-eqz v14, :cond_7

    .line 528
    invoke-virtual {v3}, Landroidx/compose/ui/input/pointer/f0;->x()J

    .line 531
    move-result-wide v3

    .line 532
    invoke-static {v3, v4}, Lo0/g;->d(J)Lo0/g;

    .line 535
    move-result-object v0

    .line 536
    invoke-interface {v7, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 539
    iput-object v10, v5, Landroidx/compose/foundation/gestures/j5$i;->a:Ljava/lang/Object;

    .line 541
    iput-object v11, v5, Landroidx/compose/foundation/gestures/j5$i;->b:Ljava/lang/Object;

    .line 543
    iput-object v2, v5, Landroidx/compose/foundation/gestures/j5$i;->c:Ljava/lang/Object;

    .line 545
    iput-object v9, v5, Landroidx/compose/foundation/gestures/j5$i;->d:Ljava/lang/Object;

    .line 547
    iput-object v9, v5, Landroidx/compose/foundation/gestures/j5$i;->e:Ljava/lang/Object;

    .line 549
    iput-object v9, v5, Landroidx/compose/foundation/gestures/j5$i;->f:Ljava/lang/Object;

    .line 551
    iput-object v9, v5, Landroidx/compose/foundation/gestures/j5$i;->g:Ljava/lang/Object;

    .line 553
    iput-object v9, v5, Landroidx/compose/foundation/gestures/j5$i;->h:Ljava/lang/Object;

    .line 555
    iput-object v9, v5, Landroidx/compose/foundation/gestures/j5$i;->i:Ljava/lang/Object;

    .line 557
    const/4 v0, 0x4

    .line 558
    iput v0, v5, Landroidx/compose/foundation/gestures/j5$i;->k:I

    .line 560
    invoke-static {v13, v5}, Landroidx/compose/foundation/gestures/j5;->k(Landroidx/compose/ui/input/pointer/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 563
    move-result-object v0

    .line 564
    if-ne v0, v1, :cond_6

    .line 566
    goto/16 :goto_d

    .line 568
    :cond_6
    move-object v1, v2

    .line 569
    move-object v3, v10

    .line 570
    move-object v2, v11

    .line 571
    :goto_6
    new-instance v0, Landroidx/compose/foundation/gestures/j5$k;

    .line 573
    invoke-direct {v0, v2, v9}, Landroidx/compose/foundation/gestures/j5$k;-><init>(Landroidx/compose/foundation/gestures/w3;Lkotlin/coroutines/Continuation;)V

    .line 576
    const/4 v2, 0x2

    .line 577
    const/4 v4, 0x0

    .line 578
    const/4 v5, 0x0

    .line 579
    move-object/from16 p3, v0

    .line 581
    move-object/from16 p1, v1

    .line 583
    move/from16 p4, v2

    .line 585
    move-object/from16 p0, v3

    .line 587
    move-object/from16 p5, v4

    .line 589
    move-object/from16 p2, v5

    .line 591
    invoke-static/range {p0 .. p5}, Landroidx/compose/foundation/gestures/j5;->s(Lkotlinx/coroutines/r0;Lkotlinx/coroutines/m2;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 594
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 596
    return-object v0

    .line 597
    :cond_7
    instance-of v3, v0, Landroidx/compose/foundation/gestures/f3$b;

    .line 599
    if-eqz v3, :cond_8

    .line 601
    check-cast v0, Landroidx/compose/foundation/gestures/f3$b;

    .line 603
    invoke-virtual {v0}, Landroidx/compose/foundation/gestures/f3$b;->a()Landroidx/compose/ui/input/pointer/f0;

    .line 606
    move-result-object v0

    .line 607
    goto :goto_7

    .line 608
    :cond_8
    instance-of v0, v0, Landroidx/compose/foundation/gestures/f3$a;

    .line 610
    if-eqz v0, :cond_17

    .line 612
    move-object v0, v9

    .line 613
    :goto_7
    move-object v3, v11

    .line 614
    move-object v11, v10

    .line 615
    move-object v10, v3

    .line 616
    move-object v3, v4

    .line 617
    move-object v4, v6

    .line 618
    move-object v6, v7

    .line 619
    move-object v7, v12

    .line 620
    move-object v12, v13

    .line 621
    :goto_8
    if-nez v0, :cond_9

    .line 623
    new-instance v13, Landroidx/compose/foundation/gestures/j5$l;

    .line 625
    invoke-direct {v13, v10, v9}, Landroidx/compose/foundation/gestures/j5$l;-><init>(Landroidx/compose/foundation/gestures/w3;Lkotlin/coroutines/Continuation;)V

    .line 628
    const/4 v14, 0x2

    .line 629
    const/4 v15, 0x0

    .line 630
    const/16 v16, 0x0

    .line 632
    move-object/from16 p1, v2

    .line 634
    move-object/from16 p0, v11

    .line 636
    move-object/from16 p3, v13

    .line 638
    move/from16 p4, v14

    .line 640
    move-object/from16 p5, v15

    .line 642
    move-object/from16 p2, v16

    .line 644
    invoke-static/range {p0 .. p5}, Landroidx/compose/foundation/gestures/j5;->s(Lkotlinx/coroutines/r0;Lkotlinx/coroutines/m2;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 647
    move-result-object v2

    .line 648
    goto :goto_9

    .line 649
    :cond_9
    invoke-virtual {v0}, Landroidx/compose/ui/input/pointer/f0;->a()V

    .line 652
    new-instance v13, Landroidx/compose/foundation/gestures/j5$m;

    .line 654
    invoke-direct {v13, v10, v9}, Landroidx/compose/foundation/gestures/j5$m;-><init>(Landroidx/compose/foundation/gestures/w3;Lkotlin/coroutines/Continuation;)V

    .line 657
    const/4 v14, 0x2

    .line 658
    const/4 v15, 0x0

    .line 659
    const/16 v16, 0x0

    .line 661
    move-object/from16 p1, v2

    .line 663
    move-object/from16 p0, v11

    .line 665
    move-object/from16 p3, v13

    .line 667
    move/from16 p4, v14

    .line 669
    move-object/from16 p5, v15

    .line 671
    move-object/from16 p2, v16

    .line 673
    invoke-static/range {p0 .. p5}, Landroidx/compose/foundation/gestures/j5;->s(Lkotlinx/coroutines/r0;Lkotlinx/coroutines/m2;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 676
    move-result-object v2

    .line 677
    :goto_9
    if-eqz v0, :cond_16

    .line 679
    if-nez v7, :cond_a

    .line 681
    if-eqz v3, :cond_16

    .line 683
    invoke-virtual {v0}, Landroidx/compose/ui/input/pointer/f0;->x()J

    .line 686
    move-result-wide v0

    .line 687
    invoke-static {v0, v1}, Lo0/g;->d(J)Lo0/g;

    .line 690
    move-result-object v0

    .line 691
    invoke-interface {v3, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 694
    goto/16 :goto_11

    .line 696
    :cond_a
    iput-object v12, v5, Landroidx/compose/foundation/gestures/j5$i;->a:Ljava/lang/Object;

    .line 698
    iput-object v11, v5, Landroidx/compose/foundation/gestures/j5$i;->b:Ljava/lang/Object;

    .line 700
    iput-object v10, v5, Landroidx/compose/foundation/gestures/j5$i;->c:Ljava/lang/Object;

    .line 702
    iput-object v7, v5, Landroidx/compose/foundation/gestures/j5$i;->d:Ljava/lang/Object;

    .line 704
    iput-object v6, v5, Landroidx/compose/foundation/gestures/j5$i;->e:Ljava/lang/Object;

    .line 706
    iput-object v4, v5, Landroidx/compose/foundation/gestures/j5$i;->f:Ljava/lang/Object;

    .line 708
    iput-object v3, v5, Landroidx/compose/foundation/gestures/j5$i;->g:Ljava/lang/Object;

    .line 710
    iput-object v0, v5, Landroidx/compose/foundation/gestures/j5$i;->h:Ljava/lang/Object;

    .line 712
    iput-object v2, v5, Landroidx/compose/foundation/gestures/j5$i;->i:Ljava/lang/Object;

    .line 714
    const/4 v13, 0x5

    .line 715
    iput v13, v5, Landroidx/compose/foundation/gestures/j5$i;->k:I

    .line 717
    invoke-static {v12, v0, v5}, Landroidx/compose/foundation/gestures/j5;->j(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/f0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 720
    move-result-object v13

    .line 721
    if-ne v13, v1, :cond_b

    .line 723
    goto/16 :goto_d

    .line 725
    :cond_b
    move-object/from16 v18, v3

    .line 727
    move-object v3, v0

    .line 728
    move-object v0, v13

    .line 729
    move-object v13, v12

    .line 730
    move-object v12, v11

    .line 731
    move-object v11, v7

    .line 732
    move-object/from16 v7, v18

    .line 734
    move-object/from16 v18, v10

    .line 736
    move-object v10, v6

    .line 737
    move-object/from16 v6, v18

    .line 739
    :goto_a
    check-cast v0, Landroidx/compose/ui/input/pointer/f0;

    .line 741
    if-nez v0, :cond_c

    .line 743
    if-eqz v7, :cond_16

    .line 745
    invoke-virtual {v3}, Landroidx/compose/ui/input/pointer/f0;->x()J

    .line 748
    move-result-wide v0

    .line 749
    invoke-static {v0, v1}, Lo0/g;->d(J)Lo0/g;

    .line 752
    move-result-object v0

    .line 753
    invoke-interface {v7, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 756
    goto/16 :goto_11

    .line 758
    :cond_c
    sget-object v14, Lkotlinx/coroutines/t0;->UNDISPATCHED:Lkotlinx/coroutines/t0;

    .line 760
    new-instance v15, Landroidx/compose/foundation/gestures/j5$n;

    .line 762
    invoke-direct {v15, v2, v6, v9}, Landroidx/compose/foundation/gestures/j5$n;-><init>(Lkotlinx/coroutines/m2;Landroidx/compose/foundation/gestures/w3;Lkotlin/coroutines/Continuation;)V

    .line 765
    const/4 v2, 0x1

    .line 766
    const/16 v16, 0x0

    .line 768
    const/16 v17, 0x0

    .line 770
    move/from16 p4, v2

    .line 772
    move-object/from16 p0, v12

    .line 774
    move-object/from16 p2, v14

    .line 776
    move-object/from16 p3, v15

    .line 778
    move-object/from16 p5, v16

    .line 780
    move-object/from16 p1, v17

    .line 782
    invoke-static/range {p0 .. p5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 785
    move-result-object v2

    .line 786
    sget-object v14, Landroidx/compose/foundation/gestures/j5;->a:Lkotlin/jvm/functions/Function3;

    .line 788
    if-eq v4, v14, :cond_d

    .line 790
    new-instance v14, Landroidx/compose/foundation/gestures/j5$o;

    .line 792
    invoke-direct {v14, v4, v6, v0, v9}, Landroidx/compose/foundation/gestures/j5$o;-><init>(Lkotlin/jvm/functions/Function3;Landroidx/compose/foundation/gestures/w3;Landroidx/compose/ui/input/pointer/f0;Lkotlin/coroutines/Continuation;)V

    .line 795
    const/4 v4, 0x2

    .line 796
    const/4 v15, 0x0

    .line 797
    const/16 v16, 0x0

    .line 799
    move-object/from16 p1, v2

    .line 801
    move/from16 p4, v4

    .line 803
    move-object/from16 p0, v12

    .line 805
    move-object/from16 p3, v14

    .line 807
    move-object/from16 p5, v15

    .line 809
    move-object/from16 p2, v16

    .line 811
    invoke-static/range {p0 .. p5}, Landroidx/compose/foundation/gestures/j5;->s(Lkotlinx/coroutines/r0;Lkotlinx/coroutines/m2;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 814
    :cond_d
    if-nez v10, :cond_f

    .line 816
    iput-object v12, v5, Landroidx/compose/foundation/gestures/j5$i;->a:Ljava/lang/Object;

    .line 818
    iput-object v6, v5, Landroidx/compose/foundation/gestures/j5$i;->b:Ljava/lang/Object;

    .line 820
    iput-object v11, v5, Landroidx/compose/foundation/gestures/j5$i;->c:Ljava/lang/Object;

    .line 822
    iput-object v7, v5, Landroidx/compose/foundation/gestures/j5$i;->d:Ljava/lang/Object;

    .line 824
    iput-object v2, v5, Landroidx/compose/foundation/gestures/j5$i;->e:Ljava/lang/Object;

    .line 826
    iput-object v3, v5, Landroidx/compose/foundation/gestures/j5$i;->f:Ljava/lang/Object;

    .line 828
    iput-object v9, v5, Landroidx/compose/foundation/gestures/j5$i;->g:Ljava/lang/Object;

    .line 830
    iput-object v9, v5, Landroidx/compose/foundation/gestures/j5$i;->h:Ljava/lang/Object;

    .line 832
    iput-object v9, v5, Landroidx/compose/foundation/gestures/j5$i;->i:Ljava/lang/Object;

    .line 834
    const/4 v0, 0x6

    .line 835
    iput v0, v5, Landroidx/compose/foundation/gestures/j5$i;->k:I

    .line 837
    invoke-static {v13, v9, v5, v8, v9}, Landroidx/compose/foundation/gestures/j5;->y(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 840
    move-result-object v0

    .line 841
    if-ne v0, v1, :cond_e

    .line 843
    goto/16 :goto_d

    .line 845
    :cond_e
    move-object v1, v3

    .line 846
    move-object v3, v7

    .line 847
    move-object v4, v11

    .line 848
    move-object v5, v12

    .line 849
    :goto_b
    check-cast v0, Landroidx/compose/ui/input/pointer/f0;

    .line 851
    goto/16 :goto_10

    .line 853
    :cond_f
    iput-object v13, v5, Landroidx/compose/foundation/gestures/j5$i;->a:Ljava/lang/Object;

    .line 855
    iput-object v12, v5, Landroidx/compose/foundation/gestures/j5$i;->b:Ljava/lang/Object;

    .line 857
    iput-object v6, v5, Landroidx/compose/foundation/gestures/j5$i;->c:Ljava/lang/Object;

    .line 859
    iput-object v11, v5, Landroidx/compose/foundation/gestures/j5$i;->d:Ljava/lang/Object;

    .line 861
    iput-object v10, v5, Landroidx/compose/foundation/gestures/j5$i;->e:Ljava/lang/Object;

    .line 863
    iput-object v7, v5, Landroidx/compose/foundation/gestures/j5$i;->f:Ljava/lang/Object;

    .line 865
    iput-object v2, v5, Landroidx/compose/foundation/gestures/j5$i;->g:Ljava/lang/Object;

    .line 867
    iput-object v3, v5, Landroidx/compose/foundation/gestures/j5$i;->h:Ljava/lang/Object;

    .line 869
    iput-object v0, v5, Landroidx/compose/foundation/gestures/j5$i;->i:Ljava/lang/Object;

    .line 871
    const/4 v4, 0x7

    .line 872
    iput v4, v5, Landroidx/compose/foundation/gestures/j5$i;->k:I

    .line 874
    invoke-static {v13, v9, v5, v8, v9}, Landroidx/compose/foundation/gestures/j5;->v(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 877
    move-result-object v4

    .line 878
    if-ne v4, v1, :cond_10

    .line 880
    goto :goto_d

    .line 881
    :cond_10
    move-object v8, v3

    .line 882
    move-object v3, v0

    .line 883
    move-object v0, v4

    .line 884
    move-object v4, v8

    .line 885
    move-object v8, v10

    .line 886
    move-object v10, v6

    .line 887
    move-object v6, v7

    .line 888
    move-object v7, v8

    .line 889
    move-object v8, v11

    .line 890
    move-object v11, v12

    .line 891
    move-object v12, v13

    .line 892
    :goto_c
    check-cast v0, Landroidx/compose/foundation/gestures/f3;

    .line 894
    sget-object v13, Landroidx/compose/foundation/gestures/f3$c;->b:Landroidx/compose/foundation/gestures/f3$c;

    .line 896
    invoke-static {v0, v13}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 899
    move-result v13

    .line 900
    if-eqz v13, :cond_12

    .line 902
    invoke-virtual {v3}, Landroidx/compose/ui/input/pointer/f0;->x()J

    .line 905
    move-result-wide v3

    .line 906
    invoke-static {v3, v4}, Lo0/g;->d(J)Lo0/g;

    .line 909
    move-result-object v0

    .line 910
    invoke-interface {v7, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 913
    iput-object v11, v5, Landroidx/compose/foundation/gestures/j5$i;->a:Ljava/lang/Object;

    .line 915
    iput-object v10, v5, Landroidx/compose/foundation/gestures/j5$i;->b:Ljava/lang/Object;

    .line 917
    iput-object v2, v5, Landroidx/compose/foundation/gestures/j5$i;->c:Ljava/lang/Object;

    .line 919
    iput-object v9, v5, Landroidx/compose/foundation/gestures/j5$i;->d:Ljava/lang/Object;

    .line 921
    iput-object v9, v5, Landroidx/compose/foundation/gestures/j5$i;->e:Ljava/lang/Object;

    .line 923
    iput-object v9, v5, Landroidx/compose/foundation/gestures/j5$i;->f:Ljava/lang/Object;

    .line 925
    iput-object v9, v5, Landroidx/compose/foundation/gestures/j5$i;->g:Ljava/lang/Object;

    .line 927
    iput-object v9, v5, Landroidx/compose/foundation/gestures/j5$i;->h:Ljava/lang/Object;

    .line 929
    iput-object v9, v5, Landroidx/compose/foundation/gestures/j5$i;->i:Ljava/lang/Object;

    .line 931
    const/16 v0, 0x8

    .line 933
    iput v0, v5, Landroidx/compose/foundation/gestures/j5$i;->k:I

    .line 935
    invoke-static {v12, v5}, Landroidx/compose/foundation/gestures/j5;->k(Landroidx/compose/ui/input/pointer/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 938
    move-result-object v0

    .line 939
    if-ne v0, v1, :cond_11

    .line 941
    :goto_d
    return-object v1

    .line 942
    :cond_11
    move-object v1, v2

    .line 943
    move-object v2, v10

    .line 944
    move-object v3, v11

    .line 945
    :goto_e
    new-instance v0, Landroidx/compose/foundation/gestures/j5$s;

    .line 947
    invoke-direct {v0, v2, v9}, Landroidx/compose/foundation/gestures/j5$s;-><init>(Landroidx/compose/foundation/gestures/w3;Lkotlin/coroutines/Continuation;)V

    .line 950
    const/4 v2, 0x2

    .line 951
    const/4 v4, 0x0

    .line 952
    const/4 v5, 0x0

    .line 953
    move-object/from16 p3, v0

    .line 955
    move-object/from16 p1, v1

    .line 957
    move/from16 p4, v2

    .line 959
    move-object/from16 p0, v3

    .line 961
    move-object/from16 p5, v4

    .line 963
    move-object/from16 p2, v5

    .line 965
    invoke-static/range {p0 .. p5}, Landroidx/compose/foundation/gestures/j5;->s(Lkotlinx/coroutines/r0;Lkotlinx/coroutines/m2;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 968
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 970
    return-object v0

    .line 971
    :cond_12
    instance-of v1, v0, Landroidx/compose/foundation/gestures/f3$b;

    .line 973
    if-eqz v1, :cond_13

    .line 975
    check-cast v0, Landroidx/compose/foundation/gestures/f3$b;

    .line 977
    invoke-virtual {v0}, Landroidx/compose/foundation/gestures/f3$b;->a()Landroidx/compose/ui/input/pointer/f0;

    .line 980
    move-result-object v0

    .line 981
    move-object v1, v4

    .line 982
    move-object v3, v6

    .line 983
    move-object v4, v8

    .line 984
    :goto_f
    move-object v6, v10

    .line 985
    move-object v5, v11

    .line 986
    goto :goto_10

    .line 987
    :cond_13
    instance-of v0, v0, Landroidx/compose/foundation/gestures/f3$a;

    .line 989
    if-eqz v0, :cond_15

    .line 991
    move-object v1, v4

    .line 992
    move-object v3, v6

    .line 993
    move-object v4, v8

    .line 994
    move-object v0, v9

    .line 995
    goto :goto_f

    .line 996
    :goto_10
    if-eqz v0, :cond_14

    .line 998
    invoke-virtual {v0}, Landroidx/compose/ui/input/pointer/f0;->a()V

    .line 1001
    new-instance v1, Landroidx/compose/foundation/gestures/j5$p;

    .line 1003
    invoke-direct {v1, v6, v9}, Landroidx/compose/foundation/gestures/j5$p;-><init>(Landroidx/compose/foundation/gestures/w3;Lkotlin/coroutines/Continuation;)V

    .line 1006
    const/4 v3, 0x2

    .line 1007
    const/4 v6, 0x0

    .line 1008
    const/4 v7, 0x0

    .line 1009
    move-object/from16 p3, v1

    .line 1011
    move-object/from16 p1, v2

    .line 1013
    move/from16 p4, v3

    .line 1015
    move-object/from16 p0, v5

    .line 1017
    move-object/from16 p5, v6

    .line 1019
    move-object/from16 p2, v7

    .line 1021
    invoke-static/range {p0 .. p5}, Landroidx/compose/foundation/gestures/j5;->s(Lkotlinx/coroutines/r0;Lkotlinx/coroutines/m2;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 1024
    invoke-virtual {v0}, Landroidx/compose/ui/input/pointer/f0;->x()J

    .line 1027
    move-result-wide v0

    .line 1028
    invoke-static {v0, v1}, Lo0/g;->d(J)Lo0/g;

    .line 1031
    move-result-object v0

    .line 1032
    invoke-interface {v4, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1035
    goto :goto_11

    .line 1036
    :cond_14
    move-object v11, v5

    .line 1037
    new-instance v0, Landroidx/compose/foundation/gestures/j5$q;

    .line 1039
    invoke-direct {v0, v6, v9}, Landroidx/compose/foundation/gestures/j5$q;-><init>(Landroidx/compose/foundation/gestures/w3;Lkotlin/coroutines/Continuation;)V

    .line 1042
    const/4 v4, 0x2

    .line 1043
    const/4 v5, 0x0

    .line 1044
    const/4 v6, 0x0

    .line 1045
    move-object/from16 p3, v0

    .line 1047
    move-object/from16 p1, v2

    .line 1049
    move/from16 p4, v4

    .line 1051
    move-object/from16 p5, v5

    .line 1053
    move-object/from16 p2, v6

    .line 1055
    move-object/from16 p0, v11

    .line 1057
    invoke-static/range {p0 .. p5}, Landroidx/compose/foundation/gestures/j5;->s(Lkotlinx/coroutines/r0;Lkotlinx/coroutines/m2;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 1060
    if-eqz v3, :cond_16

    .line 1062
    invoke-virtual {v1}, Landroidx/compose/ui/input/pointer/f0;->x()J

    .line 1065
    move-result-wide v0

    .line 1066
    invoke-static {v0, v1}, Lo0/g;->d(J)Lo0/g;

    .line 1069
    move-result-object v0

    .line 1070
    invoke-interface {v3, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1073
    goto :goto_11

    .line 1074
    :cond_15
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    .line 1076
    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 1079
    throw v0

    .line 1080
    :cond_16
    :goto_11
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1082
    return-object v0

    .line 1083
    :cond_17
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    .line 1085
    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 1088
    throw v0

    .line 37
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static final u(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .param p0    # Landroidx/compose/ui/input/pointer/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/input/pointer/u;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/input/pointer/c;",
            "Landroidx/compose/ui/input/pointer/u;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/gestures/f3;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p2, Landroidx/compose/foundation/gestures/j5$t;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Landroidx/compose/foundation/gestures/j5$t;

    .line 8
    iget v1, v0, Landroidx/compose/foundation/gestures/j5$t;->c:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/foundation/gestures/j5$t;->c:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/foundation/gestures/j5$t;

    .line 22
    invoke-direct {v0, p2}, Lkotlin/coroutines/jvm/internal/ContinuationImpl;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p2, v0, Landroidx/compose/foundation/gestures/j5$t;->b:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/foundation/gestures/j5$t;->c:I

    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 34
    if-ne v2, v3, :cond_1

    .line 36
    iget-object p0, v0, Landroidx/compose/foundation/gestures/j5$t;->a:Ljava/lang/Object;

    .line 38
    check-cast p0, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 40
    :try_start_0
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catch Landroidx/compose/ui/input/pointer/PointerEventTimeoutCancellationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 43
    goto :goto_1

    .line 44
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 46
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    throw p0

    .line 52
    :cond_2
    invoke-static {p2}, Landroidx/compose/foundation/gestures/i3;->a(Ljava/lang/Object;)Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 55
    move-result-object p2

    .line 56
    sget-object v2, Landroidx/compose/foundation/gestures/f3$a;->b:Landroidx/compose/foundation/gestures/f3$a;

    .line 58
    iput-object v2, p2, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 60
    :try_start_1
    invoke-interface {p0}, Landroidx/compose/ui/input/pointer/c;->c()Landroidx/compose/ui/platform/l5;

    .line 63
    move-result-object v2

    .line 64
    invoke-interface {v2}, Landroidx/compose/ui/platform/l5;->j()J

    .line 67
    move-result-wide v4

    .line 68
    new-instance v2, Landroidx/compose/foundation/gestures/j5$u;

    .line 70
    const/4 v6, 0x0

    .line 71
    invoke-direct {v2, p1, p2, v6}, Landroidx/compose/foundation/gestures/j5$u;-><init>(Landroidx/compose/ui/input/pointer/u;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/coroutines/Continuation;)V

    .line 74
    iput-object p2, v0, Landroidx/compose/foundation/gestures/j5$t;->a:Ljava/lang/Object;

    .line 76
    iput v3, v0, Landroidx/compose/foundation/gestures/j5$t;->c:I

    .line 78
    invoke-interface {p0, v4, v5, v2, v0}, Landroidx/compose/ui/input/pointer/c;->G2(JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 81
    move-result-object p0
    :try_end_1
    .catch Landroidx/compose/ui/input/pointer/PointerEventTimeoutCancellationException; {:try_start_1 .. :try_end_1} :catch_0

    .line 82
    if-ne p0, v1, :cond_3

    .line 84
    return-object v1

    .line 85
    :cond_3
    move-object p0, p2

    .line 86
    :goto_1
    iget-object p0, p0, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 88
    return-object p0

    .line 89
    :catch_0
    sget-object p0, Landroidx/compose/foundation/gestures/f3$c;->b:Landroidx/compose/foundation/gestures/f3$c;

    .line 91
    return-object p0
.end method

.method public static synthetic v(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 3
    if-eqz p3, :cond_0

    .line 5
    sget-object p1, Landroidx/compose/ui/input/pointer/u;->Main:Landroidx/compose/ui/input/pointer/u;

    .line 7
    :cond_0
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/gestures/j5;->u(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static final w(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 13
    .param p0    # Landroidx/compose/ui/input/pointer/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/input/pointer/u;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/input/pointer/c;",
            "Landroidx/compose/ui/input/pointer/u;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/ui/input/pointer/f0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p2, Landroidx/compose/foundation/gestures/j5$v;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Landroidx/compose/foundation/gestures/j5$v;

    .line 8
    iget v1, v0, Landroidx/compose/foundation/gestures/j5$v;->d:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/foundation/gestures/j5$v;->d:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/foundation/gestures/j5$v;

    .line 22
    invoke-direct {v0, p2}, Lkotlin/coroutines/jvm/internal/ContinuationImpl;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p2, v0, Landroidx/compose/foundation/gestures/j5$v;->c:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/foundation/gestures/j5$v;->d:I

    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x0

    .line 34
    if-eqz v2, :cond_4

    .line 36
    if-eq v2, v3, :cond_3

    .line 38
    if-ne v2, v4, :cond_2

    .line 40
    iget-object p0, v0, Landroidx/compose/foundation/gestures/j5$v;->b:Ljava/lang/Object;

    .line 42
    check-cast p0, Landroidx/compose/ui/input/pointer/u;

    .line 44
    iget-object p1, v0, Landroidx/compose/foundation/gestures/j5$v;->a:Ljava/lang/Object;

    .line 46
    check-cast p1, Landroidx/compose/ui/input/pointer/c;

    .line 48
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 51
    :cond_1
    move-object v12, p1

    .line 52
    move-object p1, p0

    .line 53
    move-object p0, v12

    .line 54
    goto/16 :goto_5

    .line 56
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 58
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 60
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 63
    throw p0

    .line 64
    :cond_3
    iget-object p0, v0, Landroidx/compose/foundation/gestures/j5$v;->b:Ljava/lang/Object;

    .line 66
    check-cast p0, Landroidx/compose/ui/input/pointer/u;

    .line 68
    iget-object p1, v0, Landroidx/compose/foundation/gestures/j5$v;->a:Ljava/lang/Object;

    .line 70
    check-cast p1, Landroidx/compose/ui/input/pointer/c;

    .line 72
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 75
    goto :goto_1

    .line 76
    :cond_4
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 79
    :cond_5
    iput-object p0, v0, Landroidx/compose/foundation/gestures/j5$v;->a:Ljava/lang/Object;

    .line 81
    iput-object p1, v0, Landroidx/compose/foundation/gestures/j5$v;->b:Ljava/lang/Object;

    .line 83
    iput v3, v0, Landroidx/compose/foundation/gestures/j5$v;->d:I

    .line 85
    invoke-interface {p0, p1, v0}, Landroidx/compose/ui/input/pointer/c;->W8(Landroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 88
    move-result-object p2

    .line 89
    if-ne p2, v1, :cond_6

    .line 91
    goto :goto_4

    .line 92
    :cond_6
    move-object v12, p1

    .line 93
    move-object p1, p0

    .line 94
    move-object p0, v12

    .line 95
    :goto_1
    check-cast p2, Landroidx/compose/ui/input/pointer/s;

    .line 97
    invoke-virtual {p2}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 100
    move-result-object v2

    .line 101
    move-object v6, v2

    .line 102
    check-cast v6, Ljava/util/Collection;

    .line 104
    invoke-interface {v6}, Ljava/util/Collection;->size()I

    .line 107
    move-result v6

    .line 108
    move v7, v5

    .line 109
    :goto_2
    if-ge v7, v6, :cond_c

    .line 111
    invoke-interface {v2, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 114
    move-result-object v8

    .line 115
    check-cast v8, Landroidx/compose/ui/input/pointer/f0;

    .line 117
    invoke-static {v8}, Landroidx/compose/ui/input/pointer/t;->d(Landroidx/compose/ui/input/pointer/f0;)Z

    .line 120
    move-result v8

    .line 121
    if-nez v8, :cond_b

    .line 123
    invoke-virtual {p2}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 126
    move-result-object p2

    .line 127
    move-object v2, p2

    .line 128
    check-cast v2, Ljava/util/Collection;

    .line 130
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 133
    move-result v2

    .line 134
    move v6, v5

    .line 135
    :goto_3
    if-ge v6, v2, :cond_8

    .line 137
    invoke-interface {p2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 140
    move-result-object v7

    .line 141
    check-cast v7, Landroidx/compose/ui/input/pointer/f0;

    .line 143
    invoke-virtual {v7}, Landroidx/compose/ui/input/pointer/f0;->J()Z

    .line 146
    move-result v8

    .line 147
    if-nez v8, :cond_9

    .line 149
    invoke-interface {p1}, Landroidx/compose/ui/input/pointer/c;->b()J

    .line 152
    move-result-wide v8

    .line 153
    invoke-interface {p1}, Landroidx/compose/ui/input/pointer/c;->n0()J

    .line 156
    move-result-wide v10

    .line 157
    invoke-static {v7, v8, v9, v10, v11}, Landroidx/compose/ui/input/pointer/t;->j(Landroidx/compose/ui/input/pointer/f0;JJ)Z

    .line 160
    move-result v7

    .line 161
    if-eqz v7, :cond_7

    .line 163
    goto :goto_7

    .line 164
    :cond_7
    add-int/lit8 v6, v6, 0x1

    .line 166
    goto :goto_3

    .line 167
    :cond_8
    sget-object p2, Landroidx/compose/ui/input/pointer/u;->Final:Landroidx/compose/ui/input/pointer/u;

    .line 169
    iput-object p1, v0, Landroidx/compose/foundation/gestures/j5$v;->a:Ljava/lang/Object;

    .line 171
    iput-object p0, v0, Landroidx/compose/foundation/gestures/j5$v;->b:Ljava/lang/Object;

    .line 173
    iput v4, v0, Landroidx/compose/foundation/gestures/j5$v;->d:I

    .line 175
    invoke-interface {p1, p2, v0}, Landroidx/compose/ui/input/pointer/c;->W8(Landroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 178
    move-result-object p2

    .line 179
    if-ne p2, v1, :cond_1

    .line 181
    :goto_4
    return-object v1

    .line 182
    :goto_5
    check-cast p2, Landroidx/compose/ui/input/pointer/s;

    .line 184
    invoke-virtual {p2}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 187
    move-result-object p2

    .line 188
    move-object v2, p2

    .line 189
    check-cast v2, Ljava/util/Collection;

    .line 191
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 194
    move-result v2

    .line 195
    move v6, v5

    .line 196
    :goto_6
    if-ge v6, v2, :cond_5

    .line 198
    invoke-interface {p2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 201
    move-result-object v7

    .line 202
    check-cast v7, Landroidx/compose/ui/input/pointer/f0;

    .line 204
    invoke-virtual {v7}, Landroidx/compose/ui/input/pointer/f0;->J()Z

    .line 207
    move-result v7

    .line 208
    if-eqz v7, :cond_a

    .line 210
    :cond_9
    :goto_7
    const/4 p0, 0x0

    .line 211
    return-object p0

    .line 212
    :cond_a
    add-int/lit8 v6, v6, 0x1

    .line 214
    goto :goto_6

    .line 215
    :cond_b
    add-int/lit8 v7, v7, 0x1

    .line 217
    goto :goto_2

    .line 218
    :cond_c
    invoke-virtual {p2}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 221
    move-result-object p0

    .line 222
    invoke-interface {p0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 225
    move-result-object p0

    .line 226
    return-object p0
.end method

.method public static final synthetic x(Landroidx/compose/ui/input/pointer/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Maintained for binary compatibility. Use version with PointerEventPass instead."
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/input/pointer/u;->Main:Landroidx/compose/ui/input/pointer/u;

    .line 3
    invoke-static {p0, v0, p1}, Landroidx/compose/foundation/gestures/j5;->w(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static synthetic y(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 3
    if-eqz p3, :cond_0

    .line 5
    sget-object p1, Landroidx/compose/ui/input/pointer/u;->Main:Landroidx/compose/ui/input/pointer/u;

    .line 7
    :cond_0
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/gestures/j5;->w(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
