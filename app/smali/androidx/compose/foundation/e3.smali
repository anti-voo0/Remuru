.class public final Landroidx/compose/foundation/e3;
.super Landroidx/compose/ui/node/m;
.source "Focusable.kt"

# interfaces
.implements Landroidx/compose/ui/node/k2;
.implements Landroidx/compose/ui/node/v;
.implements Landroidx/compose/ui/node/h;
.implements Landroidx/compose/ui/node/s1;
.implements Landroidx/compose/ui/node/r2;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/e3$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0000\n\u0002\u0008\t\u0008\u0001\u0018\u0000 R2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0001SB3\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0007\u0012\u0008\u0008\u0002\u0010\n\u001a\u00020\t\u0012\u0016\u0008\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001aJ\u001b\u0010!\u001a\u00020\r*\u00020\u00072\u0006\u0010 \u001a\u00020\u001fH\u0002\u00a2\u0006\u0004\u0008!\u0010\"J\r\u0010#\u001a\u00020\u000c\u00a2\u0006\u0004\u0008#\u0010$J\u0017\u0010%\u001a\u00020\r2\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\u0008%\u0010&J\u0013\u0010(\u001a\u00020\r*\u00020\'H\u0016\u00a2\u0006\u0004\u0008(\u0010)J\u000f\u0010*\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008*\u0010\u001aJ\u000f\u0010+\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008+\u0010\u001aJ\u0017\u0010.\u001a\u00020\r2\u0006\u0010-\u001a\u00020,H\u0016\u00a2\u0006\u0004\u0008.\u0010/R\u0018\u0010\u0008\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00080\u00101R\"\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00082\u00103R\u001a\u00107\u001a\u00020\u000c8\u0016X\u0096D\u00a2\u0006\u000c\n\u0004\u00084\u00105\u001a\u0004\u00086\u0010$R\u0018\u0010;\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00089\u0010:R\u0018\u0010?\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008=\u0010>R\u0018\u0010B\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008@\u0010AR\u0014\u0010F\u001a\u00020C8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008D\u0010ER\u0016\u0010J\u001a\u0004\u0018\u00010G8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008H\u0010IR\u0014\u0010N\u001a\u00020K8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008L\u0010MR\u0011\u0010Q\u001a\u00020\u00118F\u00a2\u0006\u0006\u001a\u0004\u0008O\u0010P\u00a8\u0006T"
    }
    d2 = {
        "Landroidx/compose/foundation/e3;",
        "Landroidx/compose/ui/node/m;",
        "Landroidx/compose/ui/node/k2;",
        "Landroidx/compose/ui/node/v;",
        "Landroidx/compose/ui/node/h;",
        "Landroidx/compose/ui/node/s1;",
        "Landroidx/compose/ui/node/r2;",
        "Landroidx/compose/foundation/interaction/j;",
        "interactionSource",
        "Landroidx/compose/ui/focus/d1;",
        "focusability",
        "Lkotlin/Function1;",
        "",
        "",
        "onFocusChange",
        "<init>",
        "(Landroidx/compose/foundation/interaction/j;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "Landroidx/compose/ui/focus/v0;",
        "previousState",
        "currentState",
        "Ac",
        "(Landroidx/compose/ui/focus/v0;Landroidx/compose/ui/focus/v0;)V",
        "Landroidx/compose/ui/layout/r2;",
        "Bc",
        "()Landroidx/compose/ui/layout/r2;",
        "zc",
        "()V",
        "isFocused",
        "vc",
        "(Z)V",
        "uc",
        "Landroidx/compose/foundation/interaction/g;",
        "interaction",
        "wc",
        "(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/interaction/g;)V",
        "n4",
        "()Z",
        "Dc",
        "(Landroidx/compose/foundation/interaction/j;)V",
        "Landroidx/compose/ui/semantics/k0;",
        "w0",
        "(Landroidx/compose/ui/semantics/k0;)V",
        "Rb",
        "X7",
        "Landroidx/compose/ui/layout/j0;",
        "coordinates",
        "t0",
        "(Landroidx/compose/ui/layout/j0;)V",
        "s",
        "Landroidx/compose/foundation/interaction/j;",
        "t",
        "Lkotlin/jvm/functions/Function1;",
        "u",
        "Z",
        "Ib",
        "shouldAutoInvalidate",
        "Landroidx/compose/foundation/interaction/c$a;",
        "v",
        "Landroidx/compose/foundation/interaction/c$a;",
        "focusedInteraction",
        "Landroidx/compose/ui/layout/r2$a;",
        "w",
        "Landroidx/compose/ui/layout/r2$a;",
        "pinnedHandle",
        "x",
        "Landroidx/compose/ui/layout/j0;",
        "globalLayoutCoordinates",
        "Landroidx/compose/ui/focus/x0;",
        "y",
        "Landroidx/compose/ui/focus/x0;",
        "focusTargetNode",
        "Landroidx/compose/foundation/h3;",
        "yc",
        "()Landroidx/compose/foundation/h3;",
        "focusedBoundsObserver",
        "",
        "v6",
        "()Ljava/lang/Object;",
        "traverseKey",
        "K6",
        "()Landroidx/compose/ui/focus/v0;",
        "focusState",
        "z",
        "a",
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
.field public static final A:I = 0x8

.field private static final z:Landroidx/compose/foundation/e3$a;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private s:Landroidx/compose/foundation/interaction/j;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final t:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private final u:Z

.field private v:Landroidx/compose/foundation/interaction/c$a;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private w:Landroidx/compose/ui/layout/r2$a;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private x:Landroidx/compose/ui/layout/j0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final y:Landroidx/compose/ui/focus/x0;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/e3$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/foundation/e3;->z:Landroidx/compose/foundation/e3$a;

    .line 8
    return-void
.end method

.method private constructor <init>(Landroidx/compose/foundation/interaction/j;ILkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/interaction/j;",
            "I",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Landroidx/compose/ui/node/m;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/compose/foundation/e3;->s:Landroidx/compose/foundation/interaction/j;

    .line 4
    iput-object p3, p0, Landroidx/compose/foundation/e3;->t:Lkotlin/jvm/functions/Function1;

    .line 5
    new-instance p1, Landroidx/compose/foundation/e3$d;

    invoke-direct {p1, p0}, Landroidx/compose/foundation/e3$d;-><init>(Ljava/lang/Object;)V

    .line 6
    invoke-static {p2, p1}, Landroidx/compose/ui/focus/y0;->b(ILkotlin/jvm/functions/Function2;)Landroidx/compose/ui/focus/x0;

    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, Landroidx/compose/ui/node/m;->gc(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/j;

    check-cast p1, Landroidx/compose/ui/focus/x0;

    iput-object p1, p0, Landroidx/compose/foundation/e3;->y:Landroidx/compose/ui/focus/x0;

    return-void
.end method

.method public constructor <init>(Landroidx/compose/foundation/interaction/j;ILkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_0

    .line 8
    sget-object p2, Landroidx/compose/ui/focus/d1;->b:Landroidx/compose/ui/focus/d1$a;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    invoke-static {}, Landroidx/compose/ui/focus/d1;->a()I

    move-result p2

    :cond_0
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_1

    const/4 p3, 0x0

    .line 10
    :cond_1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/e3;-><init>(Landroidx/compose/foundation/interaction/j;ILkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/foundation/interaction/j;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/e3;-><init>(Landroidx/compose/foundation/interaction/j;ILkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method private final Ac(Landroidx/compose/ui/focus/v0;Landroidx/compose/ui/focus/v0;)V
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-interface {p2}, Landroidx/compose/ui/focus/v0;->a()Z

    .line 11
    move-result p2

    .line 12
    invoke-interface {p1}, Landroidx/compose/ui/focus/v0;->a()Z

    .line 15
    move-result p1

    .line 16
    if-ne p2, p1, :cond_1

    .line 18
    :goto_0
    return-void

    .line 19
    :cond_1
    iget-object p1, p0, Landroidx/compose/foundation/e3;->t:Lkotlin/jvm/functions/Function1;

    .line 21
    if-eqz p1, :cond_2

    .line 23
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 26
    move-result-object v0

    .line 27
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    :cond_2
    const/4 p1, 0x0

    .line 31
    if-eqz p2, :cond_4

    .line 33
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 36
    move-result-object v0

    .line 37
    new-instance v3, Landroidx/compose/foundation/e3$e;

    .line 39
    invoke-direct {v3, p0, p1}, Landroidx/compose/foundation/e3$e;-><init>(Landroidx/compose/foundation/e3;Lkotlin/coroutines/Continuation;)V

    .line 42
    const/4 v1, 0x0

    .line 43
    const/4 v2, 0x0

    .line 44
    const/4 v4, 0x3

    .line 45
    const/4 v5, 0x0

    .line 46
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 49
    invoke-direct {p0}, Landroidx/compose/foundation/e3;->Bc()Landroidx/compose/ui/layout/r2;

    .line 52
    move-result-object v0

    .line 53
    if-eqz v0, :cond_3

    .line 55
    invoke-interface {v0}, Landroidx/compose/ui/layout/r2;->a()Landroidx/compose/ui/layout/r2$a;

    .line 58
    move-result-object p1

    .line 59
    :cond_3
    iput-object p1, p0, Landroidx/compose/foundation/e3;->w:Landroidx/compose/ui/layout/r2$a;

    .line 61
    invoke-direct {p0}, Landroidx/compose/foundation/e3;->zc()V

    .line 64
    goto :goto_1

    .line 65
    :cond_4
    iget-object v0, p0, Landroidx/compose/foundation/e3;->w:Landroidx/compose/ui/layout/r2$a;

    .line 67
    if-eqz v0, :cond_5

    .line 69
    invoke-interface {v0}, Landroidx/compose/ui/layout/r2$a;->release()V

    .line 72
    :cond_5
    iput-object p1, p0, Landroidx/compose/foundation/e3;->w:Landroidx/compose/ui/layout/r2$a;

    .line 74
    invoke-direct {p0}, Landroidx/compose/foundation/e3;->yc()Landroidx/compose/foundation/h3;

    .line 77
    move-result-object v0

    .line 78
    if-eqz v0, :cond_6

    .line 80
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/h3;->hc(Landroidx/compose/ui/layout/j0;)V

    .line 83
    :cond_6
    :goto_1
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 86
    move-result-object p1

    .line 87
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->i1()V

    .line 90
    invoke-direct {p0, p2}, Landroidx/compose/foundation/e3;->vc(Z)V

    .line 93
    return-void
.end method

.method private final Bc()Landroidx/compose/ui/layout/r2;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 3
    invoke-direct {v0}, Lkotlin/jvm/internal/Ref$ObjectRef;-><init>()V

    .line 6
    new-instance v1, Landroidx/compose/foundation/d3;

    .line 8
    invoke-direct {v1, v0, p0}, Landroidx/compose/foundation/d3;-><init>(Lkotlin/jvm/internal/Ref$ObjectRef;Landroidx/compose/foundation/e3;)V

    .line 11
    invoke-static {p0, v1}, Landroidx/compose/ui/node/t1;->a(Landroidx/compose/ui/g0$d;Lkotlin/jvm/functions/Function0;)V

    .line 14
    iget-object v0, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 16
    check-cast v0, Landroidx/compose/ui/layout/r2;

    .line 18
    return-object v0
.end method

.method private static final Cc(Lkotlin/jvm/internal/Ref$ObjectRef;Landroidx/compose/foundation/e3;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/ui/layout/s2;->a()Landroidx/compose/runtime/g6;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {p1, v0}, Landroidx/compose/ui/node/i;->a(Landroidx/compose/ui/node/h;Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 11
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    return-object p0
.end method

.method public static rc(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/interaction/g;Ljava/lang/Throwable;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Landroidx/compose/foundation/interaction/j;->a(Landroidx/compose/foundation/interaction/g;)Z

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static synthetic sc(Lkotlin/jvm/internal/Ref$ObjectRef;Landroidx/compose/foundation/e3;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/e3;->Cc(Lkotlin/jvm/internal/Ref$ObjectRef;Landroidx/compose/foundation/e3;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic tc(Landroidx/compose/foundation/e3;Landroidx/compose/ui/focus/v0;Landroidx/compose/ui/focus/v0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/e3;->Ac(Landroidx/compose/ui/focus/v0;Landroidx/compose/ui/focus/v0;)V

    .line 4
    return-void
.end method

.method private final uc()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/e3;->s:Landroidx/compose/foundation/interaction/j;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v1, p0, Landroidx/compose/foundation/e3;->v:Landroidx/compose/foundation/interaction/c$a;

    .line 7
    if-eqz v1, :cond_0

    .line 9
    new-instance v2, Landroidx/compose/foundation/interaction/c$b;

    .line 11
    invoke-direct {v2, v1}, Landroidx/compose/foundation/interaction/c$b;-><init>(Landroidx/compose/foundation/interaction/c$a;)V

    .line 14
    invoke-interface {v0, v2}, Landroidx/compose/foundation/interaction/j;->a(Landroidx/compose/foundation/interaction/g;)Z

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    iput-object v0, p0, Landroidx/compose/foundation/e3;->v:Landroidx/compose/foundation/interaction/c$a;

    .line 20
    return-void
.end method

.method private final vc(Z)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/e3;->s:Landroidx/compose/foundation/interaction/j;

    .line 3
    if-eqz v0, :cond_2

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz p1, :cond_1

    .line 8
    iget-object p1, p0, Landroidx/compose/foundation/e3;->v:Landroidx/compose/foundation/interaction/c$a;

    .line 10
    if-eqz p1, :cond_0

    .line 12
    new-instance v2, Landroidx/compose/foundation/interaction/c$b;

    .line 14
    invoke-direct {v2, p1}, Landroidx/compose/foundation/interaction/c$b;-><init>(Landroidx/compose/foundation/interaction/c$a;)V

    .line 17
    invoke-direct {p0, v0, v2}, Landroidx/compose/foundation/e3;->wc(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/interaction/g;)V

    .line 20
    iput-object v1, p0, Landroidx/compose/foundation/e3;->v:Landroidx/compose/foundation/interaction/c$a;

    .line 22
    :cond_0
    new-instance p1, Landroidx/compose/foundation/interaction/c$a;

    .line 24
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 27
    invoke-direct {p0, v0, p1}, Landroidx/compose/foundation/e3;->wc(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/interaction/g;)V

    .line 30
    iput-object p1, p0, Landroidx/compose/foundation/e3;->v:Landroidx/compose/foundation/interaction/c$a;

    .line 32
    return-void

    .line 33
    :cond_1
    iget-object p1, p0, Landroidx/compose/foundation/e3;->v:Landroidx/compose/foundation/interaction/c$a;

    .line 35
    if-eqz p1, :cond_2

    .line 37
    new-instance v2, Landroidx/compose/foundation/interaction/c$b;

    .line 39
    invoke-direct {v2, p1}, Landroidx/compose/foundation/interaction/c$b;-><init>(Landroidx/compose/foundation/interaction/c$a;)V

    .line 42
    invoke-direct {p0, v0, v2}, Landroidx/compose/foundation/e3;->wc(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/interaction/g;)V

    .line 45
    iput-object v1, p0, Landroidx/compose/foundation/e3;->v:Landroidx/compose/foundation/interaction/c$a;

    .line 47
    :cond_2
    return-void
.end method

.method private final wc(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/interaction/g;)V
    .locals 8

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Lkotlinx/coroutines/r0;->getCoroutineContext()Lkotlin/coroutines/CoroutineContext;

    .line 14
    move-result-object v0

    .line 15
    sget-object v1, Lkotlinx/coroutines/m2;->Z1:Lkotlinx/coroutines/m2$b;

    .line 17
    invoke-interface {v0, v1}, Lkotlin/coroutines/CoroutineContext;->e(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;

    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Lkotlinx/coroutines/m2;

    .line 23
    const/4 v1, 0x0

    .line 24
    if-eqz v0, :cond_0

    .line 26
    new-instance v2, Landroidx/compose/foundation/c3;

    .line 28
    invoke-direct {v2, p1, p2}, Landroidx/compose/foundation/c3;-><init>(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/interaction/g;)V

    .line 31
    invoke-interface {v0, v2}, Lkotlinx/coroutines/m2;->A(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/m1;

    .line 34
    move-result-object v0

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    move-object v0, v1

    .line 37
    :goto_0
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 40
    move-result-object v2

    .line 41
    new-instance v5, Landroidx/compose/foundation/e3$c;

    .line 43
    invoke-direct {v5, p1, p2, v0, v1}, Landroidx/compose/foundation/e3$c;-><init>(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/interaction/g;Lkotlinx/coroutines/m1;Lkotlin/coroutines/Continuation;)V

    .line 46
    const/4 v6, 0x3

    .line 47
    const/4 v7, 0x0

    .line 48
    const/4 v3, 0x0

    .line 49
    const/4 v4, 0x0

    .line 50
    invoke-static/range {v2 .. v7}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 53
    return-void

    .line 54
    :cond_1
    invoke-interface {p1, p2}, Landroidx/compose/foundation/interaction/j;->a(Landroidx/compose/foundation/interaction/g;)Z

    .line 57
    return-void
.end method

.method private static final xc(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/interaction/g;Ljava/lang/Throwable;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Landroidx/compose/foundation/interaction/j;->a(Landroidx/compose/foundation/interaction/g;)Z

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private final yc()Landroidx/compose/foundation/h3;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 8
    sget-object v0, Landroidx/compose/foundation/h3;->r:Landroidx/compose/foundation/h3$a;

    .line 10
    invoke-static {p0, v0}, Landroidx/compose/ui/node/s2;->a(Landroidx/compose/ui/node/j;Ljava/lang/Object;)Landroidx/compose/ui/node/r2;

    .line 13
    move-result-object v0

    .line 14
    instance-of v2, v0, Landroidx/compose/foundation/h3;

    .line 16
    if-eqz v2, :cond_0

    .line 18
    check-cast v0, Landroidx/compose/foundation/h3;

    .line 20
    return-object v0

    .line 21
    :cond_0
    return-object v1
.end method

.method private final zc()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/e3;->x:Landroidx/compose/ui/layout/j0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 8
    invoke-interface {v0}, Landroidx/compose/ui/layout/j0;->z()Z

    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    invoke-direct {p0}, Landroidx/compose/foundation/e3;->yc()Landroidx/compose/foundation/h3;

    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_0

    .line 20
    iget-object v1, p0, Landroidx/compose/foundation/e3;->x:Landroidx/compose/ui/layout/j0;

    .line 22
    invoke-virtual {v0, v1}, Landroidx/compose/foundation/h3;->hc(Landroidx/compose/ui/layout/j0;)V

    .line 25
    :cond_0
    return-void
.end method


# virtual methods
.method public final Dc(Landroidx/compose/foundation/interaction/j;)V
    .locals 1
    .param p1    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/e3;->s:Landroidx/compose/foundation/interaction/j;

    .line 3
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    invoke-direct {p0}, Landroidx/compose/foundation/e3;->uc()V

    .line 12
    iput-object p1, p0, Landroidx/compose/foundation/e3;->s:Landroidx/compose/foundation/interaction/j;

    .line 14
    :cond_0
    return-void
.end method

.method public Ib()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/e3;->u:Z

    .line 3
    return v0
.end method

.method public final K6()Landroidx/compose/ui/focus/v0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/e3;->y:Landroidx/compose/ui/focus/x0;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/focus/x0;->K6()Landroidx/compose/ui/focus/v0;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public Rb()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/e3;->w:Landroidx/compose/ui/layout/r2$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Landroidx/compose/ui/layout/r2$a;->release()V

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Landroidx/compose/foundation/e3;->w:Landroidx/compose/ui/layout/r2$a;

    .line 11
    return-void
.end method

.method public X7()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/e3;->Bc()Landroidx/compose/ui/layout/r2;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/compose/foundation/e3;->y:Landroidx/compose/ui/focus/x0;

    .line 7
    invoke-interface {v1}, Landroidx/compose/ui/focus/x0;->K6()Landroidx/compose/ui/focus/v0;

    .line 10
    move-result-object v1

    .line 11
    check-cast v1, Landroidx/compose/ui/focus/w0;

    .line 13
    invoke-virtual {v1}, Landroidx/compose/ui/focus/w0;->a()Z

    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_2

    .line 19
    iget-object v1, p0, Landroidx/compose/foundation/e3;->w:Landroidx/compose/ui/layout/r2$a;

    .line 21
    if-eqz v1, :cond_0

    .line 23
    invoke-interface {v1}, Landroidx/compose/ui/layout/r2$a;->release()V

    .line 26
    :cond_0
    if-eqz v0, :cond_1

    .line 28
    invoke-interface {v0}, Landroidx/compose/ui/layout/r2;->a()Landroidx/compose/ui/layout/r2$a;

    .line 31
    move-result-object v0

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 v0, 0x0

    .line 34
    :goto_0
    iput-object v0, p0, Landroidx/compose/foundation/e3;->w:Landroidx/compose/ui/layout/r2$a;

    .line 36
    :cond_2
    return-void
.end method

.method public final n4()Z
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/e3;->y:Landroidx/compose/ui/focus/x0;

    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    invoke-static {v0, v3, v1, v2}, Landroidx/compose/ui/focus/x0;->c2(Landroidx/compose/ui/focus/x0;IILjava/lang/Object;)Z

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public t0(Landroidx/compose/ui/layout/j0;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/e3;->x:Landroidx/compose/ui/layout/j0;

    .line 3
    iget-object v0, p0, Landroidx/compose/foundation/e3;->y:Landroidx/compose/ui/focus/x0;

    .line 5
    invoke-interface {v0}, Landroidx/compose/ui/focus/x0;->K6()Landroidx/compose/ui/focus/v0;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroidx/compose/ui/focus/w0;

    .line 11
    invoke-virtual {v0}, Landroidx/compose/ui/focus/w0;->a()Z

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-interface {p1}, Landroidx/compose/ui/layout/j0;->z()Z

    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_1

    .line 24
    invoke-direct {p0}, Landroidx/compose/foundation/e3;->zc()V

    .line 27
    return-void

    .line 28
    :cond_1
    invoke-direct {p0}, Landroidx/compose/foundation/e3;->yc()Landroidx/compose/foundation/h3;

    .line 31
    move-result-object p1

    .line 32
    if-eqz p1, :cond_2

    .line 34
    const/4 v0, 0x0

    .line 35
    invoke-virtual {p1, v0}, Landroidx/compose/foundation/h3;->hc(Landroidx/compose/ui/layout/j0;)V

    .line 38
    :cond_2
    :goto_0
    return-void
.end method

.method public v6()Ljava/lang/Object;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/e3;->z:Landroidx/compose/foundation/e3$a;

    .line 3
    return-object v0
.end method

.method public w0(Landroidx/compose/ui/semantics/k0;)V
    .locals 3
    .param p1    # Landroidx/compose/ui/semantics/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/e3;->y:Landroidx/compose/ui/focus/x0;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/focus/x0;->K6()Landroidx/compose/ui/focus/v0;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/ui/focus/w0;

    .line 9
    invoke-virtual {v0}, Landroidx/compose/ui/focus/w0;->a()Z

    .line 12
    move-result v0

    .line 13
    invoke-static {p1, v0}, Landroidx/compose/ui/semantics/h0;->J1(Landroidx/compose/ui/semantics/k0;Z)V

    .line 16
    new-instance v0, Landroidx/compose/foundation/e3$b;

    .line 18
    invoke-direct {v0, p0}, Landroidx/compose/foundation/e3$b;-><init>(Ljava/lang/Object;)V

    .line 21
    const/4 v1, 0x1

    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-static {p1, v2, v0, v1, v2}, Landroidx/compose/ui/semantics/h0;->s1(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)V

    .line 26
    return-void
.end method
