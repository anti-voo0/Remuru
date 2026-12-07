.class final Landroidx/compose/foundation/gestures/i5;
.super Ljava/lang/Object;
.source "Scrollable2D.kt"

# interfaces
.implements Landroidx/compose/foundation/gestures/c4;


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nScrollable2D.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scrollable2D.kt\nandroidx/compose/foundation/gestures/ScrollingLogic2D\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,528:1\n30#2:529\n30#2:539\n30#2:543\n53#3,3:530\n60#3:535\n70#3:538\n53#3,3:540\n53#3,3:544\n1#4:533\n65#5:534\n69#5:537\n23#6:536\n*S KotlinDebug\n*F\n+ 1 Scrollable2D.kt\nandroidx/compose/foundation/gestures/ScrollingLogic2D\n*L\n365#1:529\n415#1:539\n417#1:543\n365#1:530,3\n407#1:535\n407#1:538\n415#1:540,3\n417#1:544,3\n407#1:534\n407#1:537\n407#1:536\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000{\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u001b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004*\u0001J\u0008\u0002\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u000c\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\n\u00a2\u0006\u0004\u0008\r\u0010\u000eJ#\u0010\u0014\u001a\u00020\u0010*\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001c\u00a2\u0006\u0004\u0008\u001e\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u001f\u0010\u0018J\u0018\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001cH\u0086@\u00a2\u0006\u0004\u0008\"\u0010#J\u0018\u0010%\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020\u001cH\u0096@\u00a2\u0006\u0004\u0008%\u0010#J\r\u0010&\u001a\u00020\u000b\u00a2\u0006\u0004\u0008&\u0010\'JC\u00100\u001a\u00020!2\u0008\u0008\u0002\u0010)\u001a\u00020(2\'\u0010/\u001a#\u0008\u0001\u0012\u0004\u0012\u00020+\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020!0,\u0012\u0006\u0012\u0004\u0018\u00010-0*\u00a2\u0006\u0002\u0008.H\u0086@\u00a2\u0006\u0004\u00080\u00101J/\u00102\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u00082\u00103R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008%\u00104\u001a\u0004\u00085\u00106\"\u0004\u00087\u00108R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00089\u0010:R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010;R\u0016\u0010\t\u001a\u00020\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008<\u0010=R\u001a\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008>\u0010?R$\u0010C\u001a\u00020\u000b2\u0006\u0010@\u001a\u00020\u000b8\u0016@RX\u0096\u000e\u00a2\u0006\u000c\n\u0004\u0008A\u0010B\u001a\u0004\u00089\u0010\'R\u0016\u0010F\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008D\u0010ER\u0016\u0010I\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008G\u0010HR\u0014\u0010M\u001a\u00020J8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008K\u0010LR \u0010Q\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100N8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008O\u0010P\u00a8\u0006R"
    }
    d2 = {
        "Landroidx/compose/foundation/gestures/i5;",
        "Landroidx/compose/foundation/gestures/c4;",
        "Landroidx/compose/foundation/gestures/l4;",
        "scrollableState",
        "Landroidx/compose/foundation/f5;",
        "overscrollEffect",
        "Landroidx/compose/foundation/gestures/y2;",
        "flingBehavior",
        "Landroidx/compose/ui/input/nestedscroll/b;",
        "nestedScrollDispatcher",
        "Lkotlin/Function0;",
        "",
        "isScrollableNodeAttached",
        "<init>",
        "(Landroidx/compose/foundation/gestures/l4;Landroidx/compose/foundation/f5;Landroidx/compose/foundation/gestures/y2;Landroidx/compose/ui/input/nestedscroll/b;Lkotlin/jvm/functions/Function0;)V",
        "Landroidx/compose/foundation/gestures/x3;",
        "Lo0/g;",
        "delta",
        "Landroidx/compose/ui/input/nestedscroll/g;",
        "source",
        "y",
        "(Landroidx/compose/foundation/gestures/x3;JI)J",
        "scroll",
        "s",
        "(J)J",
        "offset",
        "E",
        "(J)Z",
        "Landroidx/compose/ui/unit/d0;",
        "velocity",
        "D",
        "c",
        "initialVelocity",
        "",
        "x",
        "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "available",
        "a",
        "F",
        "()Z",
        "Landroidx/compose/foundation/z4;",
        "scrollPriority",
        "Lkotlin/Function2;",
        "Landroidx/compose/foundation/gestures/m3;",
        "Lkotlin/coroutines/Continuation;",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "block",
        "A",
        "(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "G",
        "(Landroidx/compose/foundation/gestures/l4;Landroidx/compose/foundation/f5;Landroidx/compose/foundation/gestures/y2;Landroidx/compose/ui/input/nestedscroll/b;)Z",
        "Landroidx/compose/foundation/gestures/l4;",
        "w",
        "()Landroidx/compose/foundation/gestures/l4;",
        "C",
        "(Landroidx/compose/foundation/gestures/l4;)V",
        "b",
        "Landroidx/compose/foundation/f5;",
        "Landroidx/compose/foundation/gestures/y2;",
        "d",
        "Landroidx/compose/ui/input/nestedscroll/b;",
        "e",
        "Lkotlin/jvm/functions/Function0;",
        "value",
        "f",
        "Z",
        "isFlinging",
        "g",
        "I",
        "latestScrollSource",
        "h",
        "Landroidx/compose/foundation/gestures/x3;",
        "outerStateScope",
        "androidx/compose/foundation/gestures/i5$c",
        "i",
        "Landroidx/compose/foundation/gestures/i5$c;",
        "nestedScrollScope",
        "Lkotlin/Function1;",
        "j",
        "Lkotlin/jvm/functions/Function1;",
        "performScrollForOverscroll",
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
        "SMAP\nScrollable2D.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scrollable2D.kt\nandroidx/compose/foundation/gestures/ScrollingLogic2D\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,528:1\n30#2:529\n30#2:539\n30#2:543\n53#3,3:530\n60#3:535\n70#3:538\n53#3,3:540\n53#3,3:544\n1#4:533\n65#5:534\n69#5:537\n23#6:536\n*S KotlinDebug\n*F\n+ 1 Scrollable2D.kt\nandroidx/compose/foundation/gestures/ScrollingLogic2D\n*L\n365#1:529\n415#1:539\n417#1:543\n365#1:530,3\n407#1:535\n407#1:538\n415#1:540,3\n417#1:544,3\n407#1:534\n407#1:537\n407#1:536\n*E\n"
    }
.end annotation


# instance fields
.field private a:Landroidx/compose/foundation/gestures/l4;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Landroidx/compose/foundation/f5;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private c:Landroidx/compose/foundation/gestures/y2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private d:Landroidx/compose/ui/input/nestedscroll/b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private f:Z

.field private g:I

.field private h:Landroidx/compose/foundation/gestures/x3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final i:Landroidx/compose/foundation/gestures/i5$c;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final j:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Lo0/g;",
            "Lo0/g;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/compose/foundation/gestures/l4;Landroidx/compose/foundation/f5;Landroidx/compose/foundation/gestures/y2;Landroidx/compose/ui/input/nestedscroll/b;Lkotlin/jvm/functions/Function0;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/gestures/l4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/f5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/gestures/y2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/input/nestedscroll/b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/l4;",
            "Landroidx/compose/foundation/f5;",
            "Landroidx/compose/foundation/gestures/y2;",
            "Landroidx/compose/ui/input/nestedscroll/b;",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/gestures/i5;->a:Landroidx/compose/foundation/gestures/l4;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/gestures/i5;->b:Landroidx/compose/foundation/f5;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/gestures/i5;->c:Landroidx/compose/foundation/gestures/y2;

    .line 10
    iput-object p4, p0, Landroidx/compose/foundation/gestures/i5;->d:Landroidx/compose/ui/input/nestedscroll/b;

    .line 12
    iput-object p5, p0, Landroidx/compose/foundation/gestures/i5;->e:Lkotlin/jvm/functions/Function0;

    .line 14
    sget-object p1, Landroidx/compose/ui/input/nestedscroll/g;->b:Landroidx/compose/ui/input/nestedscroll/g$a;

    .line 16
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    invoke-static {}, Landroidx/compose/ui/input/nestedscroll/g;->e()I

    .line 22
    move-result p1

    .line 23
    iput p1, p0, Landroidx/compose/foundation/gestures/i5;->g:I

    .line 25
    invoke-static {}, Landroidx/compose/foundation/gestures/f4;->c()Landroidx/compose/foundation/gestures/x3;

    .line 28
    move-result-object p1

    .line 29
    iput-object p1, p0, Landroidx/compose/foundation/gestures/i5;->h:Landroidx/compose/foundation/gestures/x3;

    .line 31
    new-instance p1, Landroidx/compose/foundation/gestures/i5$c;

    .line 33
    invoke-direct {p1, p0}, Landroidx/compose/foundation/gestures/i5$c;-><init>(Landroidx/compose/foundation/gestures/i5;)V

    .line 36
    iput-object p1, p0, Landroidx/compose/foundation/gestures/i5;->i:Landroidx/compose/foundation/gestures/i5$c;

    .line 38
    new-instance p1, Landroidx/compose/foundation/gestures/h5;

    .line 40
    invoke-direct {p1, p0}, Landroidx/compose/foundation/gestures/h5;-><init>(Landroidx/compose/foundation/gestures/i5;)V

    .line 43
    iput-object p1, p0, Landroidx/compose/foundation/gestures/i5;->j:Lkotlin/jvm/functions/Function1;

    .line 45
    return-void
.end method

.method public static synthetic B(Landroidx/compose/foundation/gestures/i5;Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p4, p4, 0x1

    .line 3
    if-eqz p4, :cond_0

    .line 5
    sget-object p1, Landroidx/compose/foundation/z4;->Default:Landroidx/compose/foundation/z4;

    .line 7
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/foundation/gestures/i5;->A(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static synthetic d(Landroidx/compose/foundation/gestures/i5;Lo0/g;)Lo0/g;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/gestures/i5;->z(Landroidx/compose/foundation/gestures/i5;Lo0/g;)Lo0/g;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic e(FJ)J
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/gestures/i5;->t(FJ)J

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method public static final synthetic f(FJ)J
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/gestures/i5;->u(FJ)J

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method public static final synthetic g(J)F
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/gestures/i5;->v(J)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic h(Landroidx/compose/foundation/gestures/i5;)Landroidx/compose/foundation/gestures/y2;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/gestures/i5;->c:Landroidx/compose/foundation/gestures/y2;

    .line 3
    return-object p0
.end method

.method public static final synthetic i(Landroidx/compose/foundation/gestures/i5;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/compose/foundation/gestures/i5;->g:I

    .line 3
    return p0
.end method

.method public static final synthetic j(Landroidx/compose/foundation/gestures/i5;)Landroidx/compose/ui/input/nestedscroll/b;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/gestures/i5;->d:Landroidx/compose/ui/input/nestedscroll/b;

    .line 3
    return-object p0
.end method

.method public static final synthetic k(Landroidx/compose/foundation/gestures/i5;)Landroidx/compose/foundation/gestures/i5$c;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/gestures/i5;->i:Landroidx/compose/foundation/gestures/i5$c;

    .line 3
    return-object p0
.end method

.method public static final synthetic l(Landroidx/compose/foundation/gestures/i5;)Landroidx/compose/foundation/gestures/x3;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/gestures/i5;->h:Landroidx/compose/foundation/gestures/x3;

    .line 3
    return-object p0
.end method

.method public static final synthetic m(Landroidx/compose/foundation/gestures/i5;)Landroidx/compose/foundation/f5;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/gestures/i5;->b:Landroidx/compose/foundation/f5;

    .line 3
    return-object p0
.end method

.method public static final synthetic n(Landroidx/compose/foundation/gestures/i5;)Lkotlin/jvm/functions/Function1;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/gestures/i5;->j:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object p0
.end method

.method public static final synthetic o(Landroidx/compose/foundation/gestures/i5;)Lkotlin/jvm/functions/Function0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/gestures/i5;->e:Lkotlin/jvm/functions/Function0;

    .line 3
    return-object p0
.end method

.method public static final synthetic p(Landroidx/compose/foundation/gestures/i5;Landroidx/compose/foundation/gestures/x3;JI)J
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/gestures/i5;->y(Landroidx/compose/foundation/gestures/x3;JI)J

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method public static final synthetic q(Landroidx/compose/foundation/gestures/i5;I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/gestures/i5;->g:I

    .line 3
    return-void
.end method

.method public static final synthetic r(Landroidx/compose/foundation/gestures/i5;Landroidx/compose/foundation/gestures/x3;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/i5;->h:Landroidx/compose/foundation/gestures/x3;

    .line 3
    return-void
.end method

.method private final s(J)J
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/i5;->a:Landroidx/compose/foundation/gestures/l4;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/compose/foundation/gestures/l4;->f(J)J

    .line 6
    move-result-wide p1

    .line 7
    return-wide p1
.end method

.method private static final t(FJ)J
    .locals 7

    .prologue
    .line 1
    invoke-static {p1, p2}, Landroidx/compose/foundation/gestures/f4;->a(J)F

    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 8
    move-result v0

    .line 9
    const-wide v1, 0xffffffffL

    .line 14
    const/16 v3, 0x20

    .line 16
    if-eqz v0, :cond_0

    .line 18
    const/4 p1, 0x0

    .line 19
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 22
    move-result p1

    .line 23
    int-to-long p1, p1

    .line 24
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 27
    move-result p0

    .line 28
    int-to-long v4, p0

    .line 29
    shl-long p0, p1, v3

    .line 31
    and-long v0, v4, v1

    .line 33
    or-long/2addr p0, v0

    .line 34
    return-wide p0

    .line 35
    :cond_0
    invoke-static {p1, p2}, Landroidx/compose/foundation/gestures/f4;->a(J)F

    .line 38
    move-result v0

    .line 39
    float-to-double v4, v0

    .line 40
    invoke-static {v4, v5}, Ljava/lang/Math;->cos(D)D

    .line 43
    move-result-wide v4

    .line 44
    double-to-float v0, v4

    .line 45
    mul-float/2addr v0, p0

    .line 46
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 49
    move-result v0

    .line 50
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/d0;->l(J)F

    .line 53
    move-result v4

    .line 54
    invoke-static {v4}, Ljava/lang/Math;->signum(F)F

    .line 57
    move-result v4

    .line 58
    mul-float/2addr v4, v0

    .line 59
    invoke-static {p1, p2}, Landroidx/compose/foundation/gestures/f4;->a(J)F

    .line 62
    move-result v0

    .line 63
    float-to-double v5, v0

    .line 64
    invoke-static {v5, v6}, Ljava/lang/Math;->sin(D)D

    .line 67
    move-result-wide v5

    .line 68
    double-to-float v0, v5

    .line 69
    mul-float/2addr v0, p0

    .line 70
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 73
    move-result p0

    .line 74
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/d0;->n(J)F

    .line 77
    move-result p1

    .line 78
    invoke-static {p1}, Ljava/lang/Math;->signum(F)F

    .line 81
    move-result p1

    .line 82
    mul-float/2addr p1, p0

    .line 83
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 86
    move-result p0

    .line 87
    int-to-long v4, p0

    .line 88
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 91
    move-result p0

    .line 92
    int-to-long p0, p0

    .line 93
    shl-long v3, v4, v3

    .line 95
    and-long/2addr p0, v1

    .line 96
    or-long/2addr p0, v3

    .line 97
    return-wide p0
.end method

.method private static final u(FJ)J
    .locals 4

    .prologue
    .line 1
    invoke-static {p1, p2}, Landroidx/compose/foundation/gestures/f4;->a(J)F

    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    const/4 p1, 0x0

    .line 12
    invoke-static {p1, p0}, Landroidx/compose/ui/unit/e0;->a(FF)J

    .line 15
    move-result-wide p0

    .line 16
    return-wide p0

    .line 17
    :cond_0
    invoke-static {p1, p2}, Landroidx/compose/foundation/gestures/f4;->a(J)F

    .line 20
    move-result v0

    .line 21
    float-to-double v0, v0

    .line 22
    invoke-static {v0, v1}, Ljava/lang/Math;->cos(D)D

    .line 25
    move-result-wide v0

    .line 26
    double-to-float v0, v0

    .line 27
    mul-float/2addr v0, p0

    .line 28
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 31
    move-result v0

    .line 32
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/d0;->l(J)F

    .line 35
    move-result v1

    .line 36
    invoke-static {v1}, Ljava/lang/Math;->signum(F)F

    .line 39
    move-result v1

    .line 40
    mul-float/2addr v1, v0

    .line 41
    invoke-static {p1, p2}, Landroidx/compose/foundation/gestures/f4;->a(J)F

    .line 44
    move-result v0

    .line 45
    float-to-double v2, v0

    .line 46
    invoke-static {v2, v3}, Ljava/lang/Math;->sin(D)D

    .line 49
    move-result-wide v2

    .line 50
    double-to-float v0, v2

    .line 51
    mul-float/2addr v0, p0

    .line 52
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 55
    move-result p0

    .line 56
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/d0;->n(J)F

    .line 59
    move-result p1

    .line 60
    invoke-static {p1}, Ljava/lang/Math;->signum(F)F

    .line 63
    move-result p1

    .line 64
    mul-float/2addr p1, p0

    .line 65
    invoke-static {v1, p1}, Landroidx/compose/ui/unit/e0;->a(FF)J

    .line 68
    move-result-wide p0

    .line 69
    return-wide p0
.end method

.method private static final v(J)F
    .locals 6

    .prologue
    .line 1
    const/16 v0, 0x20

    .line 3
    shr-long v0, p0, v0

    .line 5
    long-to-int v0, v0

    .line 6
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 9
    move-result v0

    .line 10
    float-to-double v0, v0

    .line 11
    const/4 v2, 0x2

    .line 12
    int-to-double v2, v2

    .line 13
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->pow(DD)D

    .line 16
    move-result-wide v0

    .line 17
    double-to-float v0, v0

    .line 18
    const-wide v4, 0xffffffffL

    .line 23
    and-long/2addr p0, v4

    .line 24
    long-to-int p0, p0

    .line 25
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 28
    move-result p0

    .line 29
    float-to-double p0, p0

    .line 30
    invoke-static {p0, p1, v2, v3}, Ljava/lang/Math;->pow(DD)D

    .line 33
    move-result-wide p0

    .line 34
    double-to-float p0, p0

    .line 35
    add-float/2addr v0, p0

    .line 36
    float-to-double p0, v0

    .line 37
    invoke-static {p0, p1}, Ljava/lang/Math;->sqrt(D)D

    .line 40
    move-result-wide p0

    .line 41
    double-to-float p0, p0

    .line 42
    return p0
.end method

.method private final y(Landroidx/compose/foundation/gestures/x3;JI)J
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/i5;->d:Landroidx/compose/ui/input/nestedscroll/b;

    .line 3
    invoke-virtual {v0, p2, p3, p4}, Landroidx/compose/ui/input/nestedscroll/b;->d(JI)J

    .line 6
    move-result-wide v0

    .line 7
    invoke-static {p2, p3, v0, v1}, Lo0/g;->v(JJ)J

    .line 10
    move-result-wide p2

    .line 11
    invoke-interface {p1, p2, p3}, Landroidx/compose/foundation/gestures/x3;->a(J)J

    .line 14
    move-result-wide v3

    .line 15
    invoke-static {p2, p3, v3, v4}, Lo0/g;->v(JJ)J

    .line 18
    move-result-wide v5

    .line 19
    iget-object v2, p0, Landroidx/compose/foundation/gestures/i5;->d:Landroidx/compose/ui/input/nestedscroll/b;

    .line 21
    move v7, p4

    .line 22
    invoke-virtual/range {v2 .. v7}, Landroidx/compose/ui/input/nestedscroll/b;->b(JJI)J

    .line 25
    move-result-wide p1

    .line 26
    invoke-static {v0, v1, v3, v4}, Lo0/g;->w(JJ)J

    .line 29
    move-result-wide p3

    .line 30
    invoke-static {p3, p4, p1, p2}, Lo0/g;->w(JJ)J

    .line 33
    move-result-wide p1

    .line 34
    return-wide p1
.end method

.method private static final z(Landroidx/compose/foundation/gestures/i5;Lo0/g;)Lo0/g;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/i5;->h:Landroidx/compose/foundation/gestures/x3;

    .line 3
    invoke-virtual {p1}, Lo0/g;->B()J

    .line 6
    move-result-wide v1

    .line 7
    iget p1, p0, Landroidx/compose/foundation/gestures/i5;->g:I

    .line 9
    invoke-direct {p0, v0, v1, v2, p1}, Landroidx/compose/foundation/gestures/i5;->y(Landroidx/compose/foundation/gestures/x3;JI)J

    .line 12
    move-result-wide p0

    .line 13
    invoke-static {p0, p1}, Lo0/g;->d(J)Lo0/g;

    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method


# virtual methods
.method public final A(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .param p1    # Landroidx/compose/foundation/z4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function2;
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
            "Landroidx/compose/foundation/z4;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/foundation/gestures/m3;",
            "-",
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
    iget-object v0, p0, Landroidx/compose/foundation/gestures/i5;->a:Landroidx/compose/foundation/gestures/l4;

    .line 3
    new-instance v1, Landroidx/compose/foundation/gestures/i5$e;

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, p0, p2, v2}, Landroidx/compose/foundation/gestures/i5$e;-><init>(Landroidx/compose/foundation/gestures/i5;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)V

    .line 9
    invoke-interface {v0, p1, v1, p3}, Landroidx/compose/foundation/gestures/l4;->c(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 15
    if-ne p1, p2, :cond_0

    .line 17
    return-object p1

    .line 18
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    return-object p1
.end method

.method public final C(Landroidx/compose/foundation/gestures/l4;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/gestures/l4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/i5;->a:Landroidx/compose/foundation/gestures/l4;

    .line 3
    return-void
.end method

.method public final D(J)Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/i5;->a:Landroidx/compose/foundation/gestures/l4;

    .line 3
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/d0;->l(J)F

    .line 6
    move-result v1

    .line 7
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/d0;->n(J)F

    .line 10
    move-result p1

    .line 11
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 14
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 17
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    const/4 p1, 0x1

    .line 21
    return p1
.end method

.method public final E(J)Z
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/compose/foundation/gestures/i5;->a:Landroidx/compose/foundation/gestures/l4;

    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    const/4 p1, 0x1

    .line 7
    return p1
.end method

.method public final F()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/i5;->a:Landroidx/compose/foundation/gestures/l4;

    .line 3
    invoke-interface {v0}, Landroidx/compose/foundation/gestures/l4;->a()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_2

    .line 9
    iget-object v0, p0, Landroidx/compose/foundation/gestures/i5;->b:Landroidx/compose/foundation/f5;

    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    invoke-interface {v0}, Landroidx/compose/foundation/f5;->A()Z

    .line 17
    move-result v0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move v0, v1

    .line 20
    :goto_0
    if-eqz v0, :cond_1

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    return v1

    .line 24
    :cond_2
    :goto_1
    const/4 v0, 0x1

    .line 25
    return v0
.end method

.method public final G(Landroidx/compose/foundation/gestures/l4;Landroidx/compose/foundation/f5;Landroidx/compose/foundation/gestures/y2;Landroidx/compose/ui/input/nestedscroll/b;)Z
    .locals 1
    .param p1    # Landroidx/compose/foundation/gestures/l4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/f5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/gestures/y2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/input/nestedscroll/b;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/i5;->a:Landroidx/compose/foundation/gestures/l4;

    .line 3
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iput-object p1, p0, Landroidx/compose/foundation/gestures/i5;->a:Landroidx/compose/foundation/gestures/l4;

    .line 11
    const/4 p1, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    :goto_0
    iput-object p2, p0, Landroidx/compose/foundation/gestures/i5;->b:Landroidx/compose/foundation/f5;

    .line 16
    iput-object p3, p0, Landroidx/compose/foundation/gestures/i5;->c:Landroidx/compose/foundation/gestures/y2;

    .line 18
    iput-object p4, p0, Landroidx/compose/foundation/gestures/i5;->d:Landroidx/compose/ui/input/nestedscroll/b;

    .line 20
    return p1
.end method

.method public a(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 11
    .param p3    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/ui/unit/d0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p3, Landroidx/compose/foundation/gestures/i5$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Landroidx/compose/foundation/gestures/i5$a;

    .line 8
    iget v1, v0, Landroidx/compose/foundation/gestures/i5$a;->d:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/foundation/gestures/i5$a;->d:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/foundation/gestures/i5$a;

    .line 22
    invoke-direct {v0, p0, p3}, Landroidx/compose/foundation/gestures/i5$a;-><init>(Landroidx/compose/foundation/gestures/i5;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p3, v0, Landroidx/compose/foundation/gestures/i5$a;->b:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/foundation/gestures/i5$a;->d:I

    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_2

    .line 35
    if-ne v2, v4, :cond_1

    .line 37
    iget-object p1, v0, Landroidx/compose/foundation/gestures/i5$a;->a:Ljava/lang/Object;

    .line 39
    check-cast p1, Lkotlin/jvm/internal/Ref$LongRef;

    .line 41
    :try_start_0
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    move-object v6, p0

    .line 45
    goto :goto_1

    .line 46
    :catchall_0
    move-exception v0

    .line 47
    move-object p1, v0

    .line 48
    move-object v6, p0

    .line 49
    goto :goto_3

    .line 50
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 52
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 54
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    throw p1

    .line 58
    :cond_2
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 61
    new-instance v9, Lkotlin/jvm/internal/Ref$LongRef;

    .line 63
    invoke-direct {v9}, Lkotlin/jvm/internal/Ref$LongRef;-><init>()V

    .line 66
    iput-wide p1, v9, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 68
    iput-boolean v4, p0, Landroidx/compose/foundation/gestures/i5;->f:Z

    .line 70
    :try_start_1
    sget-object p3, Landroidx/compose/foundation/z4;->Default:Landroidx/compose/foundation/z4;

    .line 72
    new-instance v5, Landroidx/compose/foundation/gestures/i5$b;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 74
    const/4 v10, 0x0

    .line 75
    move-object v6, p0

    .line 76
    move-wide v7, p1

    .line 77
    :try_start_2
    invoke-direct/range {v5 .. v10}, Landroidx/compose/foundation/gestures/i5$b;-><init>(Landroidx/compose/foundation/gestures/i5;JLkotlin/jvm/internal/Ref$LongRef;Lkotlin/coroutines/Continuation;)V

    .line 80
    iput-object v9, v0, Landroidx/compose/foundation/gestures/i5$a;->a:Ljava/lang/Object;

    .line 82
    iput v4, v0, Landroidx/compose/foundation/gestures/i5$a;->d:I

    .line 84
    invoke-virtual {p0, p3, v5, v0}, Landroidx/compose/foundation/gestures/i5;->A(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 87
    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 88
    if-ne p1, v1, :cond_3

    .line 90
    return-object v1

    .line 91
    :cond_3
    move-object p1, v9

    .line 92
    :goto_1
    iput-boolean v3, v6, Landroidx/compose/foundation/gestures/i5;->f:Z

    .line 94
    iget-wide p1, p1, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 96
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/d0;->b(J)Landroidx/compose/ui/unit/d0;

    .line 99
    move-result-object p1

    .line 100
    return-object p1

    .line 101
    :catchall_1
    move-exception v0

    .line 102
    :goto_2
    move-object p1, v0

    .line 103
    goto :goto_3

    .line 104
    :catchall_2
    move-exception v0

    .line 105
    move-object v6, p0

    .line 106
    goto :goto_2

    .line 107
    :goto_3
    iput-boolean v3, v6, Landroidx/compose/foundation/gestures/i5;->f:Z

    .line 109
    throw p1
.end method

.method public b()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/gestures/i5;->f:Z

    .line 3
    return v0
.end method

.method public c(J)J
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/i5;->a:Landroidx/compose/foundation/gestures/l4;

    .line 3
    invoke-interface {v0}, Landroidx/compose/foundation/gestures/l4;->a()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 11
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-static {}, Lo0/g;->c()J

    .line 17
    move-result-wide p1

    .line 18
    return-wide p1

    .line 19
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/gestures/i5;->a:Landroidx/compose/foundation/gestures/l4;

    .line 21
    invoke-interface {v0, p1, p2}, Landroidx/compose/foundation/gestures/l4;->f(J)J

    .line 24
    move-result-wide p1

    .line 25
    return-wide p1
.end method

.method public final w()Landroidx/compose/foundation/gestures/l4;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/i5;->a:Landroidx/compose/foundation/gestures/l4;

    .line 3
    return-object v0
.end method

.method public final x(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .param p3    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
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
    new-instance v0, Landroidx/compose/foundation/gestures/i5$d;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Landroidx/compose/foundation/gestures/i5$d;-><init>(Landroidx/compose/foundation/gestures/i5;Lkotlin/coroutines/Continuation;)V

    .line 7
    iget-object v1, p0, Landroidx/compose/foundation/gestures/i5;->b:Landroidx/compose/foundation/f5;

    .line 9
    if-eqz v1, :cond_1

    .line 11
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/i5;->D(J)Z

    .line 14
    invoke-interface {v1, p1, p2, v0, p3}, Landroidx/compose/foundation/f5;->D(JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 17
    move-result-object p1

    .line 18
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 20
    if-ne p1, p2, :cond_0

    .line 22
    return-object p1

    .line 23
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    return-object p1

    .line 26
    :cond_1
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/d0;->b(J)Landroidx/compose/ui/unit/d0;

    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {v0, p1, p3}, Landroidx/compose/foundation/gestures/i5$d;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    move-result-object p1

    .line 34
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 36
    if-ne p1, p2, :cond_2

    .line 38
    return-object p1

    .line 39
    :cond_2
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 41
    return-object p1
.end method
