.class public final Landroidx/compose/foundation/gestures/k4;
.super Landroidx/compose/foundation/gestures/e2;
.source "Scrollable2D.kt"

# interfaces
.implements Landroidx/compose/ui/node/k2;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nScrollable2D.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scrollable2D.kt\nandroidx/compose/foundation/gestures/Scrollable2DNode\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,528:1\n103#2:529\n35#2,5:530\n104#2:535\n1#3:536\n*S KotlinDebug\n*F\n+ 1 Scrollable2D.kt\nandroidx/compose/foundation/gestures/Scrollable2DNode\n*L\n273#1:529\n273#1:530,5\n273#1:535\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00b0\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0007\n\u0002\u0008\u0008\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u0002B5\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0011JO\u0010\u001d\u001a\u00020\u000f2=\u0010\u001c\u001a9\u0008\u0001\u0012\u001f\u0012\u001d\u0012\u0013\u0012\u00110\u0016\u00a2\u0006\u000c\u0008\u0017\u0012\u0008\u0008\u0018\u0012\u0004\u0008\u0008(\u0019\u0012\u0004\u0012\u00020\u000f0\u0015\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000f0\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0014H\u0096@\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001fH\u0016\u00a2\u0006\u0004\u0008!\u0010\"J\u0017\u0010%\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020#H\u0016\u00a2\u0006\u0004\u0008%\u0010&J\u000f\u0010\'\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\'\u0010(J;\u0010)\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u00032\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\t2\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u00072\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\u0008)\u0010*J\u000f\u0010+\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008+\u0010\u0011J\u000f\u0010,\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008,\u0010\u0011J\'\u00103\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u000201H\u0016\u00a2\u0006\u0004\u00083\u00104J\u0013\u00106\u001a\u00020\u000f*\u000205H\u0016\u00a2\u0006\u0004\u00086\u00107R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00088\u00109R\u0018\u0010\u0008\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008:\u0010;R\u001a\u0010>\u001a\u00020\t8\u0016X\u0096D\u00a2\u0006\u000c\n\u0004\u0008<\u0010:\u001a\u0004\u0008=\u0010(R\u0014\u0010B\u001a\u00020?8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008@\u0010AR\u0018\u0010F\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008D\u0010ER\u0014\u0010J\u001a\u00020G8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008H\u0010IR\u0014\u0010N\u001a\u00020K8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008L\u0010MR\u0014\u0010R\u001a\u00020O8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008P\u0010QRH\u0010X\u001a4\u0012\u0013\u0012\u00110S\u00a2\u0006\u000c\u0008\u0017\u0012\u0008\u0008\u0018\u0012\u0004\u0008\u0008(T\u0012\u0013\u0012\u00110S\u00a2\u0006\u000c\u0008\u0017\u0012\u0008\u0008\u0018\u0012\u0004\u0008\u0008(U\u0012\u0004\u0012\u00020\t\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008V\u0010WR4\u0010Z\u001a \u0008\u0001\u0012\u0004\u0012\u00020\u001f\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u001f0\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008Y\u0010W\u00a8\u0006["
    }
    d2 = {
        "Landroidx/compose/foundation/gestures/k4;",
        "Landroidx/compose/foundation/gestures/e2;",
        "Landroidx/compose/ui/node/k2;",
        "Landroidx/compose/foundation/gestures/l4;",
        "state",
        "Landroidx/compose/foundation/f5;",
        "overscrollEffect",
        "Landroidx/compose/foundation/gestures/y2;",
        "flingBehavior",
        "",
        "enabled",
        "Landroidx/compose/foundation/interaction/j;",
        "interactionSource",
        "<init>",
        "(Landroidx/compose/foundation/gestures/l4;Landroidx/compose/foundation/f5;Landroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/interaction/j;)V",
        "",
        "xd",
        "()V",
        "ud",
        "sd",
        "Lkotlin/Function2;",
        "Lkotlin/Function1;",
        "Landroidx/compose/foundation/gestures/d1$b;",
        "Lkotlin/ParameterName;",
        "name",
        "dragDelta",
        "Lkotlin/coroutines/Continuation;",
        "",
        "forEachDelta",
        "yc",
        "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lo0/g;",
        "startedPosition",
        "Qc",
        "(J)V",
        "Landroidx/compose/foundation/gestures/d1$d;",
        "event",
        "Rc",
        "(Landroidx/compose/foundation/gestures/d1$d;)V",
        "ld",
        "()Z",
        "wd",
        "(Landroidx/compose/foundation/gestures/l4;Landroidx/compose/foundation/f5;ZLandroidx/compose/foundation/gestures/y2;Landroidx/compose/foundation/interaction/j;)V",
        "Pb",
        "r0",
        "Landroidx/compose/ui/input/pointer/s;",
        "pointerEvent",
        "Landroidx/compose/ui/input/pointer/u;",
        "pass",
        "Landroidx/compose/ui/unit/v;",
        "bounds",
        "f7",
        "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V",
        "Landroidx/compose/ui/semantics/k0;",
        "w0",
        "(Landroidx/compose/ui/semantics/k0;)V",
        "Y",
        "Landroidx/compose/foundation/f5;",
        "Z",
        "Landroidx/compose/foundation/gestures/y2;",
        "p0",
        "Ib",
        "shouldAutoInvalidate",
        "Landroidx/compose/ui/input/nestedscroll/b;",
        "p1",
        "Landroidx/compose/ui/input/nestedscroll/b;",
        "nestedScrollDispatcher",
        "Landroidx/compose/foundation/gestures/o4;",
        "Q1",
        "Landroidx/compose/foundation/gestures/o4;",
        "scrollableContainerNode",
        "Landroidx/compose/foundation/gestures/v0;",
        "p2",
        "Landroidx/compose/foundation/gestures/v0;",
        "defaultFlingBehavior",
        "Landroidx/compose/foundation/gestures/i5;",
        "w2",
        "Landroidx/compose/foundation/gestures/i5;",
        "scrollingLogic",
        "Landroidx/compose/foundation/gestures/v4;",
        "x2",
        "Landroidx/compose/foundation/gestures/v4;",
        "nestedScrollConnection",
        "",
        "x",
        "y",
        "y2",
        "Lkotlin/jvm/functions/Function2;",
        "scrollByAction",
        "z2",
        "scrollByOffsetAction",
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nScrollable2D.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scrollable2D.kt\nandroidx/compose/foundation/gestures/Scrollable2DNode\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,528:1\n103#2:529\n35#2,5:530\n104#2:535\n1#3:536\n*S KotlinDebug\n*F\n+ 1 Scrollable2D.kt\nandroidx/compose/foundation/gestures/Scrollable2DNode\n*L\n273#1:529\n273#1:530,5\n273#1:535\n*E\n"
    }
.end annotation


# static fields
.field public static final A2:I = 0x8


# instance fields
.field private Q1:Landroidx/compose/foundation/gestures/o4;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private Y:Landroidx/compose/foundation/f5;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private Z:Landroidx/compose/foundation/gestures/y2;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final p0:Z

.field private final p1:Landroidx/compose/ui/input/nestedscroll/b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final p2:Landroidx/compose/foundation/gestures/v0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final w2:Landroidx/compose/foundation/gestures/i5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final x2:Landroidx/compose/foundation/gestures/v4;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private y2:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Ljava/lang/Float;",
            "-",
            "Ljava/lang/Float;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private z2:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Lo0/g;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lo0/g;",
            ">;+",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/foundation/gestures/l4;Landroidx/compose/foundation/f5;Landroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/interaction/j;)V
    .locals 8
    .param p1    # Landroidx/compose/foundation/gestures/l4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/f5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/gestures/y2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/foundation/gestures/t4;->f()Lkotlin/jvm/functions/Function1;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-direct {p0, v0, p4, p5, v1}, Landroidx/compose/foundation/gestures/e2;-><init>(Lkotlin/jvm/functions/Function1;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/gestures/u3;)V

    .line 9
    iput-object p2, p0, Landroidx/compose/foundation/gestures/k4;->Y:Landroidx/compose/foundation/f5;

    .line 11
    iput-object p3, p0, Landroidx/compose/foundation/gestures/k4;->Z:Landroidx/compose/foundation/gestures/y2;

    .line 13
    new-instance v6, Landroidx/compose/ui/input/nestedscroll/b;

    .line 15
    invoke-direct {v6}, Landroidx/compose/ui/input/nestedscroll/b;-><init>()V

    .line 18
    iput-object v6, p0, Landroidx/compose/foundation/gestures/k4;->p1:Landroidx/compose/ui/input/nestedscroll/b;

    .line 20
    new-instance p2, Landroidx/compose/foundation/gestures/v0;

    .line 22
    invoke-static {}, Landroidx/compose/foundation/gestures/t4;->i()Landroidx/compose/ui/unit/e;

    .line 25
    move-result-object p3

    .line 26
    invoke-static {p3}, Landroidx/compose/animation/t2;->c(Landroidx/compose/ui/unit/e;)Landroidx/compose/animation/core/g0;

    .line 29
    move-result-object p3

    .line 30
    const/4 p5, 0x2

    .line 31
    invoke-direct {p2, p3, v1, p5, v1}, Landroidx/compose/foundation/gestures/v0;-><init>(Landroidx/compose/animation/core/g0;Landroidx/compose/ui/h0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 34
    iput-object p2, p0, Landroidx/compose/foundation/gestures/k4;->p2:Landroidx/compose/foundation/gestures/v0;

    .line 36
    new-instance v2, Landroidx/compose/foundation/gestures/i5;

    .line 38
    iget-object v4, p0, Landroidx/compose/foundation/gestures/k4;->Y:Landroidx/compose/foundation/f5;

    .line 40
    iget-object p3, p0, Landroidx/compose/foundation/gestures/k4;->Z:Landroidx/compose/foundation/gestures/y2;

    .line 42
    if-nez p3, :cond_0

    .line 44
    move-object v5, p2

    .line 45
    goto :goto_0

    .line 46
    :cond_0
    move-object v5, p3

    .line 47
    :goto_0
    new-instance v7, Landroidx/compose/foundation/gestures/i4;

    .line 49
    invoke-direct {v7, p0}, Landroidx/compose/foundation/gestures/i4;-><init>(Landroidx/compose/foundation/gestures/k4;)V

    .line 52
    move-object v3, p1

    .line 53
    invoke-direct/range {v2 .. v7}, Landroidx/compose/foundation/gestures/i5;-><init>(Landroidx/compose/foundation/gestures/l4;Landroidx/compose/foundation/f5;Landroidx/compose/foundation/gestures/y2;Landroidx/compose/ui/input/nestedscroll/b;Lkotlin/jvm/functions/Function0;)V

    .line 56
    iput-object v2, p0, Landroidx/compose/foundation/gestures/k4;->w2:Landroidx/compose/foundation/gestures/i5;

    .line 58
    new-instance p1, Landroidx/compose/foundation/gestures/v4;

    .line 60
    invoke-direct {p1, v2, p4}, Landroidx/compose/foundation/gestures/v4;-><init>(Landroidx/compose/foundation/gestures/c4;Z)V

    .line 63
    iput-object p1, p0, Landroidx/compose/foundation/gestures/k4;->x2:Landroidx/compose/foundation/gestures/v4;

    .line 65
    new-instance p2, Landroidx/compose/ui/input/nestedscroll/e;

    .line 67
    invoke-direct {p2, p1, v6}, Landroidx/compose/ui/input/nestedscroll/e;-><init>(Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/ui/input/nestedscroll/b;)V

    .line 70
    invoke-virtual {p0, p2}, Landroidx/compose/ui/node/m;->gc(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/j;

    .line 73
    sget-boolean p1, Landroidx/compose/foundation/k2;->j:Z

    .line 75
    if-nez p1, :cond_1

    .line 77
    new-instance p1, Landroidx/compose/foundation/gestures/o4;

    .line 79
    invoke-direct {p1, p4}, Landroidx/compose/foundation/gestures/o4;-><init>(Z)V

    .line 82
    invoke-virtual {p0, p1}, Landroidx/compose/ui/node/m;->gc(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/j;

    .line 85
    iput-object p1, p0, Landroidx/compose/foundation/gestures/k4;->Q1:Landroidx/compose/foundation/gestures/o4;

    .line 87
    :cond_1
    return-void
.end method

.method public static pd(Landroidx/compose/foundation/gestures/k4;)Z
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic qd(Landroidx/compose/foundation/gestures/k4;FF)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/gestures/k4;->vd(Landroidx/compose/foundation/gestures/k4;FF)Z

    .line 4
    const/4 p0, 0x1

    .line 5
    return p0
.end method

.method public static final synthetic rd(Landroidx/compose/foundation/gestures/k4;)Landroidx/compose/foundation/gestures/i5;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/gestures/k4;->w2:Landroidx/compose/foundation/gestures/i5;

    .line 3
    return-object p0
.end method

.method private final sd()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/compose/foundation/gestures/k4;->y2:Lkotlin/jvm/functions/Function2;

    .line 4
    iput-object v0, p0, Landroidx/compose/foundation/gestures/k4;->z2:Lkotlin/jvm/functions/Function2;

    .line 6
    return-void
.end method

.method private static final td(Landroidx/compose/foundation/gestures/k4;)Z
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final ud()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/gestures/h4;

    .line 3
    invoke-direct {v0, p0}, Landroidx/compose/foundation/gestures/h4;-><init>(Landroidx/compose/foundation/gestures/k4;)V

    .line 6
    iput-object v0, p0, Landroidx/compose/foundation/gestures/k4;->y2:Lkotlin/jvm/functions/Function2;

    .line 8
    new-instance v0, Landroidx/compose/foundation/gestures/k4$d;

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-direct {v0, p0, v1}, Landroidx/compose/foundation/gestures/k4$d;-><init>(Landroidx/compose/foundation/gestures/k4;Lkotlin/coroutines/Continuation;)V

    .line 14
    iput-object v0, p0, Landroidx/compose/foundation/gestures/k4;->z2:Lkotlin/jvm/functions/Function2;

    .line 16
    return-void
.end method

.method private static final vd(Landroidx/compose/foundation/gestures/k4;FF)Z
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 4
    move-result-object v0

    .line 5
    new-instance v3, Landroidx/compose/foundation/gestures/k4$c;

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v3, p0, p1, p2, v1}, Landroidx/compose/foundation/gestures/k4$c;-><init>(Landroidx/compose/foundation/gestures/k4;FFLkotlin/coroutines/Continuation;)V

    .line 11
    const/4 v4, 0x3

    .line 12
    const/4 v5, 0x0

    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 17
    const/4 p0, 0x1

    .line 18
    return p0
.end method

.method private final xd()V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->a()Landroidx/compose/ui/unit/e;

    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Landroidx/compose/foundation/gestures/k4;->p2:Landroidx/compose/foundation/gestures/v0;

    .line 18
    invoke-virtual {v1, v0}, Landroidx/compose/foundation/gestures/v0;->d(Landroidx/compose/ui/unit/e;)V

    .line 21
    return-void
.end method


# virtual methods
.method public Ib()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/gestures/k4;->p0:Z

    .line 3
    return v0
.end method

.method public Pb()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/k4;->xd()V

    .line 4
    return-void
.end method

.method public Qc(J)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public Rc(Landroidx/compose/foundation/gestures/d1$d;)V
    .locals 7
    .param p1    # Landroidx/compose/foundation/gestures/d1$d;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/k4;->p1:Landroidx/compose/ui/input/nestedscroll/b;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/input/nestedscroll/b;->f()Lkotlinx/coroutines/r0;

    .line 6
    move-result-object v1

    .line 7
    new-instance v4, Landroidx/compose/foundation/gestures/k4$b;

    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-direct {v4, p0, p1, v0}, Landroidx/compose/foundation/gestures/k4$b;-><init>(Landroidx/compose/foundation/gestures/k4;Landroidx/compose/foundation/gestures/d1$d;Lkotlin/coroutines/Continuation;)V

    .line 13
    const/4 v5, 0x3

    .line 14
    const/4 v6, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 20
    return-void
.end method

.method public f7(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V
    .locals 5
    .param p1    # Landroidx/compose/ui/input/pointer/s;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/input/pointer/u;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 4
    move-result-object v0

    .line 5
    move-object v1, v0

    .line 6
    check-cast v1, Ljava/util/Collection;

    .line 8
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 11
    move-result v1

    .line 12
    const/4 v2, 0x0

    .line 13
    :goto_0
    if-ge v2, v1, :cond_1

    .line 15
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    move-result-object v3

    .line 19
    check-cast v3, Landroidx/compose/ui/input/pointer/f0;

    .line 21
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/e2;->Cc()Lkotlin/jvm/functions/Function1;

    .line 24
    move-result-object v4

    .line 25
    invoke-virtual {v3}, Landroidx/compose/ui/input/pointer/f0;->G()I

    .line 28
    move-result v3

    .line 29
    invoke-static {v3}, Landroidx/compose/ui/input/pointer/t0;->f(I)Landroidx/compose/ui/input/pointer/t0;

    .line 32
    move-result-object v3

    .line 33
    invoke-interface {v4, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    move-result-object v3

    .line 37
    check-cast v3, Ljava/lang/Boolean;

    .line 39
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 42
    move-result v3

    .line 43
    if-eqz v3, :cond_0

    .line 45
    invoke-super {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/gestures/e2;->f7(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V

    .line 48
    return-void

    .line 49
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 51
    goto :goto_0

    .line 52
    :cond_1
    return-void
.end method

.method public ld()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/k4;->w2:Landroidx/compose/foundation/gestures/i5;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/gestures/i5;->F()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public r0()V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/e2;->s4()V

    .line 4
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/k4;->xd()V

    .line 7
    return-void
.end method

.method public w0(Landroidx/compose/ui/semantics/k0;)V
    .locals 3
    .param p1    # Landroidx/compose/ui/semantics/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/e2;->Ec()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    iget-object v0, p0, Landroidx/compose/foundation/gestures/k4;->y2:Lkotlin/jvm/functions/Function2;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget-object v0, p0, Landroidx/compose/foundation/gestures/k4;->z2:Lkotlin/jvm/functions/Function2;

    .line 13
    if-nez v0, :cond_1

    .line 15
    :cond_0
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/k4;->ud()V

    .line 18
    :cond_1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/k4;->y2:Lkotlin/jvm/functions/Function2;

    .line 20
    if-eqz v0, :cond_2

    .line 22
    const/4 v1, 0x1

    .line 23
    const/4 v2, 0x0

    .line 24
    invoke-static {p1, v2, v0, v1, v2}, Landroidx/compose/ui/semantics/h0;->u1(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)V

    .line 27
    :cond_2
    iget-object v0, p0, Landroidx/compose/foundation/gestures/k4;->z2:Lkotlin/jvm/functions/Function2;

    .line 29
    if-eqz v0, :cond_3

    .line 31
    invoke-static {p1, v0}, Landroidx/compose/ui/semantics/h0;->v1(Landroidx/compose/ui/semantics/k0;Lkotlin/jvm/functions/Function2;)V

    .line 34
    :cond_3
    return-void
.end method

.method public final wd(Landroidx/compose/foundation/gestures/l4;Landroidx/compose/foundation/f5;ZLandroidx/compose/foundation/gestures/y2;Landroidx/compose/foundation/interaction/j;)V
    .locals 9
    .param p1    # Landroidx/compose/foundation/gestures/l4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/f5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/foundation/gestures/y2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/e2;->Ec()Z

    .line 4
    move-result v4

    .line 5
    if-eq v4, p3, :cond_1

    .line 7
    iget-object v4, p0, Landroidx/compose/foundation/gestures/k4;->x2:Landroidx/compose/foundation/gestures/v4;

    .line 9
    invoke-virtual {v4, p3}, Landroidx/compose/foundation/gestures/v4;->c(Z)V

    .line 12
    iget-object v4, p0, Landroidx/compose/foundation/gestures/k4;->Q1:Landroidx/compose/foundation/gestures/o4;

    .line 14
    if-eqz v4, :cond_0

    .line 16
    invoke-virtual {v4, p3}, Landroidx/compose/foundation/gestures/o4;->hc(Z)V

    .line 19
    :cond_0
    const/4 v4, 0x1

    .line 20
    :goto_0
    move v8, v4

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    const/4 v4, 0x0

    .line 23
    goto :goto_0

    .line 24
    :goto_1
    if-nez p4, :cond_2

    .line 26
    iget-object v4, p0, Landroidx/compose/foundation/gestures/k4;->p2:Landroidx/compose/foundation/gestures/v0;

    .line 28
    goto :goto_2

    .line 29
    :cond_2
    move-object v4, p4

    .line 30
    :goto_2
    iget-object v5, p0, Landroidx/compose/foundation/gestures/k4;->w2:Landroidx/compose/foundation/gestures/i5;

    .line 32
    iget-object v6, p0, Landroidx/compose/foundation/gestures/k4;->p1:Landroidx/compose/ui/input/nestedscroll/b;

    .line 34
    invoke-virtual {v5, p1, p2, v4, v6}, Landroidx/compose/foundation/gestures/i5;->G(Landroidx/compose/foundation/gestures/l4;Landroidx/compose/foundation/f5;Landroidx/compose/foundation/gestures/y2;Landroidx/compose/ui/input/nestedscroll/b;)Z

    .line 37
    move-result v5

    .line 38
    iput-object p2, p0, Landroidx/compose/foundation/gestures/k4;->Y:Landroidx/compose/foundation/f5;

    .line 40
    iput-object p4, p0, Landroidx/compose/foundation/gestures/k4;->Z:Landroidx/compose/foundation/gestures/y2;

    .line 42
    invoke-static {}, Landroidx/compose/foundation/gestures/t4;->f()Lkotlin/jvm/functions/Function1;

    .line 45
    move-result-object v1

    .line 46
    const/16 v6, 0x8

    .line 48
    const/4 v7, 0x0

    .line 49
    const/4 v4, 0x0

    .line 50
    move-object v0, p0

    .line 51
    move v2, p3

    .line 52
    move-object v3, p5

    .line 53
    invoke-static/range {v0 .. v7}, Landroidx/compose/foundation/gestures/e2;->od(Landroidx/compose/foundation/gestures/e2;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/gestures/u3;ZILjava/lang/Object;)V

    .line 56
    if-eqz v8, :cond_3

    .line 58
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/k4;->sd()V

    .line 61
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 64
    move-result-object v0

    .line 65
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->i1()V

    .line 68
    :cond_3
    return-void
.end method

.method public yc(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .param p1    # Lkotlin/jvm/functions/Function2;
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
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/gestures/d1$b;",
            "Lkotlin/Unit;",
            ">;-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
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
    iget-object v0, p0, Landroidx/compose/foundation/gestures/k4;->w2:Landroidx/compose/foundation/gestures/i5;

    .line 3
    sget-object v1, Landroidx/compose/foundation/z4;->UserInput:Landroidx/compose/foundation/z4;

    .line 5
    new-instance v2, Landroidx/compose/foundation/gestures/k4$a;

    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v2, p1, v3}, Landroidx/compose/foundation/gestures/k4$a;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)V

    .line 11
    invoke-virtual {v0, v1, v2, p2}, Landroidx/compose/foundation/gestures/i5;->A(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 14
    move-result-object p1

    .line 15
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 17
    if-ne p1, p2, :cond_0

    .line 19
    return-object p1

    .line 20
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    return-object p1
.end method
