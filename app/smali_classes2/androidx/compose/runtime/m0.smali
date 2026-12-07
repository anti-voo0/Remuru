.class public abstract Landroidx/compose/runtime/m0;
.super Ljava/lang/Object;
.source "CompositionContext.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\'\u0018\u00002\u00020\u0001B\t\u0008\u0000\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J*\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0011\u0010\t\u001a\r\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\u0002\u0008\u0008H \u00a2\u0006\u0004\u0008\n\u0010\u000bJ8\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000c2\u0011\u0010\t\u001a\r\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\u0002\u0008\u0008H \u00a2\u0006\u0004\u0008\u0010\u0010\u0011J3\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000c2\u000c\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u000eH \u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u000fH \u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H \u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u000fH \u00a2\u0006\u0004\u0008\u001a\u0010\u0017J\u001d\u0010\u001e\u001a\u00020\u00072\u000c\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\u001c0\u001bH\u0010\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00072\u0006\u0010!\u001a\u00020 H\u0010\u00a2\u0006\u0004\u0008\"\u0010#J\u0017\u0010$\u001a\u00020\u00072\u0006\u0010!\u001a\u00020 H\u0010\u00a2\u0006\u0004\u0008$\u0010#J\u0017\u0010%\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H \u00a2\u0006\u0004\u0008%\u0010\u0019J\u0017\u0010&\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H \u00a2\u0006\u0004\u0008&\u0010\u0019J\u000f\u0010(\u001a\u00020\'H\u0010\u00a2\u0006\u0004\u0008(\u0010)J\u000f\u0010*\u001a\u00020\u0007H\u0010\u00a2\u0006\u0004\u0008*\u0010\u0003J\u000f\u0010+\u001a\u00020\u0007H\u0010\u00a2\u0006\u0004\u0008+\u0010\u0003J\u0017\u0010.\u001a\u00020\u00072\u0006\u0010-\u001a\u00020,H \u00a2\u0006\u0004\u0008.\u0010/J\u0017\u00100\u001a\u00020\u00072\u0006\u0010-\u001a\u00020,H \u00a2\u0006\u0004\u00080\u0010/J+\u00105\u001a\u00020\u00072\u0006\u0010-\u001a\u00020,2\u0006\u00102\u001a\u0002012\n\u00104\u001a\u0006\u0012\u0002\u0008\u000303H \u00a2\u0006\u0004\u00085\u00106J\u0019\u00107\u001a\u0004\u0018\u0001012\u0006\u0010-\u001a\u00020,H\u0010\u00a2\u0006\u0004\u00087\u00108J\u0017\u00109\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H \u00a2\u0006\u0004\u00089\u0010\u0019J\u001d\u0010<\u001a\u00020;2\u000c\u0010:\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006H&\u00a2\u0006\u0004\u0008<\u0010=R\u0018\u0010B\u001a\u00060>j\u0002`?8 X\u00a0\u0004\u00a2\u0006\u0006\u001a\u0004\u0008@\u0010AR\u0014\u0010F\u001a\u00020C8 X\u00a0\u0004\u00a2\u0006\u0006\u001a\u0004\u0008D\u0010ER\u0014\u0010H\u001a\u00020C8 X\u00a0\u0004\u00a2\u0006\u0006\u001a\u0004\u0008G\u0010ER\u0014\u0010J\u001a\u00020C8 X\u00a0\u0004\u00a2\u0006\u0006\u001a\u0004\u0008I\u0010ER\u0014\u0010L\u001a\u00020C8 X\u00a0\u0004\u00a2\u0006\u0006\u001a\u0004\u0008K\u0010ER\u0016\u0010P\u001a\u0004\u0018\u00010M8PX\u0090\u0004\u00a2\u0006\u0006\u001a\u0004\u0008N\u0010OR\u0014\u0010T\u001a\u00020Q8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008R\u0010SR\u0016\u0010\u0005\u001a\u0004\u0018\u00010U8 X\u00a0\u0004\u00a2\u0006\u0006\u001a\u0004\u0008V\u0010W\u00a8\u0006X"
    }
    d2 = {
        "Landroidx/compose/runtime/m0;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/runtime/j1;",
        "composition",
        "Lkotlin/Function0;",
        "",
        "Landroidx/compose/runtime/q;",
        "content",
        "a",
        "(Landroidx/compose/runtime/j1;Lkotlin/jvm/functions/Function2;)V",
        "Landroidx/compose/runtime/p7;",
        "shouldPause",
        "Landroidx/collection/j3;",
        "Landroidx/compose/runtime/m6;",
        "b",
        "(Landroidx/compose/runtime/j1;Landroidx/compose/runtime/p7;Lkotlin/jvm/functions/Function2;)Landroidx/collection/j3;",
        "invalidScopes",
        "s",
        "(Landroidx/compose/runtime/j1;Landroidx/compose/runtime/p7;Landroidx/collection/j3;)Landroidx/collection/j3;",
        "scope",
        "w",
        "(Landroidx/compose/runtime/m6;)V",
        "o",
        "(Landroidx/compose/runtime/j1;)V",
        "p",
        "",
        "Landroidx/compose/runtime/tooling/j;",
        "table",
        "t",
        "(Ljava/util/Set;)V",
        "Landroidx/compose/runtime/h0;",
        "composer",
        "u",
        "(Landroidx/compose/runtime/h0;)V",
        "A",
        "v",
        "B",
        "Landroidx/compose/runtime/y5;",
        "j",
        "()Landroidx/compose/runtime/y5;",
        "z",
        "d",
        "Landroidx/compose/runtime/v4;",
        "reference",
        "n",
        "(Landroidx/compose/runtime/v4;)V",
        "c",
        "Landroidx/compose/runtime/u4;",
        "data",
        "Landroidx/compose/runtime/h;",
        "applier",
        "q",
        "(Landroidx/compose/runtime/v4;Landroidx/compose/runtime/u4;Landroidx/compose/runtime/h;)V",
        "r",
        "(Landroidx/compose/runtime/v4;)Landroidx/compose/runtime/u4;",
        "x",
        "action",
        "Landroidx/compose/runtime/m;",
        "y",
        "(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/m;",
        "",
        "Landroidx/compose/runtime/CompositeKeyHashCode;",
        "h",
        "()J",
        "compositeKeyHashCode",
        "",
        "f",
        "()Z",
        "collectingParameterInformation",
        "g",
        "collectingSourceInformation",
        "e",
        "collectingCallByInformation",
        "m",
        "stackTraceEnabled",
        "Landroidx/compose/runtime/b1;",
        "l",
        "()Landroidx/compose/runtime/b1;",
        "observerHolder",
        "Lkotlin/coroutines/CoroutineContext;",
        "k",
        "()Lkotlin/coroutines/CoroutineContext;",
        "effectCoroutineContext",
        "Landroidx/compose/runtime/l0;",
        "i",
        "()Landroidx/compose/runtime/l0;",
        "runtime"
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
.field public static final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public A(Landroidx/compose/runtime/h0;)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    return-void
.end method

.method public abstract B(Landroidx/compose/runtime/j1;)V
    .param p1    # Landroidx/compose/runtime/j1;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract a(Landroidx/compose/runtime/j1;Lkotlin/jvm/functions/Function2;)V
    .param p1    # Landroidx/compose/runtime/j1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/j1;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract b(Landroidx/compose/runtime/j1;Landroidx/compose/runtime/p7;Lkotlin/jvm/functions/Function2;)Landroidx/collection/j3;
    .param p1    # Landroidx/compose/runtime/j1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/p7;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/j1;",
            "Landroidx/compose/runtime/p7;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/collection/j3<",
            "Landroidx/compose/runtime/m6;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract c(Landroidx/compose/runtime/v4;)V
    .param p1    # Landroidx/compose/runtime/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public d()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public abstract e()Z
.end method

.method public abstract f()Z
.end method

.method public abstract g()Z
.end method

.method public abstract h()J
.end method

.method public abstract i()Landroidx/compose/runtime/l0;
    .annotation build Lqd/m;
    .end annotation
.end method

.method public j()Landroidx/compose/runtime/y5;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/n0;->a()Landroidx/compose/runtime/y5;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public abstract k()Lkotlin/coroutines/CoroutineContext;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public l()Landroidx/compose/runtime/b1;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public abstract m()Z
.end method

.method public abstract n(Landroidx/compose/runtime/v4;)V
    .param p1    # Landroidx/compose/runtime/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract o(Landroidx/compose/runtime/j1;)V
    .param p1    # Landroidx/compose/runtime/j1;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract p(Landroidx/compose/runtime/m6;)V
    .param p1    # Landroidx/compose/runtime/m6;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract q(Landroidx/compose/runtime/v4;Landroidx/compose/runtime/u4;Landroidx/compose/runtime/h;)V
    .param p1    # Landroidx/compose/runtime/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/u4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/v4;",
            "Landroidx/compose/runtime/u4;",
            "Landroidx/compose/runtime/h<",
            "*>;)V"
        }
    .end annotation
.end method

.method public r(Landroidx/compose/runtime/v4;)Landroidx/compose/runtime/u4;
    .locals 0
    .param p1    # Landroidx/compose/runtime/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public abstract s(Landroidx/compose/runtime/j1;Landroidx/compose/runtime/p7;Landroidx/collection/j3;)Landroidx/collection/j3;
    .param p1    # Landroidx/compose/runtime/j1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/p7;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/collection/j3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/j1;",
            "Landroidx/compose/runtime/p7;",
            "Landroidx/collection/j3<",
            "Landroidx/compose/runtime/m6;",
            ">;)",
            "Landroidx/collection/j3<",
            "Landroidx/compose/runtime/m6;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end method

.method public t(Ljava/util/Set;)V
    .locals 0
    .param p1    # Ljava/util/Set;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Landroidx/compose/runtime/tooling/j;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public u(Landroidx/compose/runtime/h0;)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    return-void
.end method

.method public abstract v(Landroidx/compose/runtime/j1;)V
    .param p1    # Landroidx/compose/runtime/j1;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract w(Landroidx/compose/runtime/m6;)V
    .param p1    # Landroidx/compose/runtime/m6;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract x(Landroidx/compose/runtime/j1;)V
    .param p1    # Landroidx/compose/runtime/j1;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract y(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/m;
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/compose/runtime/m;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end method

.method public z()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method
