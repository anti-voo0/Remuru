.class public final Landroidx/compose/material/a3;
.super Ljava/lang/Object;
.source "Drawer.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/material/a3$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nDrawer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Drawer.kt\nandroidx/compose/material/BottomDrawerState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,838:1\n1#2:839\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0008\t\n\u0002\u0010\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008!\u0008\u0007\u0018\u0000 H2\u00020\u0001:\u0001#B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0008\u0002\u0010\u0008\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\u0008\u0002\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u000f\u0010\u000e\u001a\u00020\nH\u0000\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0002H\u0007\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014H\u0086@\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0014H\u0086@\u00a2\u0006\u0004\u0008\u0017\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0014H\u0086@\u00a2\u0006\u0004\u0008\u0018\u0010\u0016J\"\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u001a\u001a\u00020\nH\u0080@\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0018\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0002H\u0080@\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0002H\u0000\u00a2\u0006\u0004\u0008 \u0010!R \u0010\'\u001a\u0008\u0012\u0004\u0012\u00020\u00020\"8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008#\u0010$\u001a\u0004\u0008%\u0010&R\u001a\u0010-\u001a\u00020(8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008)\u0010*\u001a\u0004\u0008+\u0010,R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008.\u0010/\u001a\u0004\u00080\u00101\"\u0004\u00082\u00103R\u001a\u00107\u001a\u00020\n8GX\u0087\u0004\u00a2\u0006\u000c\u0012\u0004\u00085\u00106\u001a\u0004\u00084\u0010\u000fR\u0014\u0010:\u001a\u00020\u00078BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u00088\u00109R\u0011\u0010=\u001a\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\u0008;\u0010<R\u0011\u0010?\u001a\u00020\n8F\u00a2\u0006\u0006\u001a\u0004\u0008>\u0010\u000fR\u0011\u0010A\u001a\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\u0008@\u0010<R\u0011\u0010C\u001a\u00020\u00078F\u00a2\u0006\u0006\u001a\u0004\u0008B\u00109R\u0011\u0010E\u001a\u00020\u00078F\u00a2\u0006\u0006\u001a\u0004\u0008D\u00109R\u0011\u0010G\u001a\u00020\u00078F\u00a2\u0006\u0006\u001a\u0004\u0008F\u00109\u00a8\u0006I"
    }
    d2 = {
        "Landroidx/compose/material/a3;",
        "",
        "Landroidx/compose/material/b3;",
        "initialValue",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "Lkotlin/Function1;",
        "",
        "confirmStateChange",
        "Landroidx/compose/animation/core/n;",
        "",
        "animationSpec",
        "<init>",
        "(Landroidx/compose/material/b3;Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/n;)V",
        "z",
        "()F",
        "from",
        "to",
        "y",
        "(Landroidx/compose/material/b3;Landroidx/compose/material/b3;)F",
        "",
        "x",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "i",
        "k",
        "target",
        "velocity",
        "g",
        "(Landroidx/compose/material/b3;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "B",
        "(Landroidx/compose/material/b3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "value",
        "j",
        "(Landroidx/compose/material/b3;)Z",
        "Landroidx/compose/material/z;",
        "a",
        "Landroidx/compose/material/z;",
        "l",
        "()Landroidx/compose/material/z;",
        "anchoredDraggableState",
        "Landroidx/compose/ui/input/nestedscroll/a;",
        "b",
        "Landroidx/compose/ui/input/nestedscroll/a;",
        "o",
        "()Landroidx/compose/ui/input/nestedscroll/a;",
        "nestedScrollConnection",
        "c",
        "Landroidx/compose/ui/unit/e;",
        "n",
        "()Landroidx/compose/ui/unit/e;",
        "A",
        "(Landroidx/compose/ui/unit/e;)V",
        "q",
        "r",
        "()V",
        "progress",
        "w",
        "()Z",
        "isOpenEnabled",
        "s",
        "()Landroidx/compose/material/b3;",
        "targetValue",
        "p",
        "offset",
        "m",
        "currentValue",
        "v",
        "isOpen",
        "t",
        "isClosed",
        "u",
        "isExpanded",
        "d",
        "material"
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
        "SMAP\nDrawer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Drawer.kt\nandroidx/compose/material/BottomDrawerState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,838:1\n1#2:839\n*E\n"
    }
.end annotation


# static fields
.field public static final d:Landroidx/compose/material/a3$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final e:I = 0x8


# instance fields
.field private final a:Landroidx/compose/material/z;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/material/z<",
            "Landroidx/compose/material/b3;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/ui/input/nestedscroll/a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private c:Landroidx/compose/ui/unit/e;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material/a3$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material/a3;->d:Landroidx/compose/material/a3$a;

    .line 8
    return-void
.end method

.method public constructor <init>(Landroidx/compose/material/b3;Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/n;)V
    .locals 6
    .param p1    # Landroidx/compose/material/b3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/animation/core/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material/b3;",
            "Landroidx/compose/ui/unit/e;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/material/b3;",
            "Ljava/lang/Boolean;",
            ">;",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Landroidx/compose/material/z;

    .line 3
    new-instance v2, Landroidx/compose/material/v2;

    invoke-direct {v2, p2}, Landroidx/compose/material/v2;-><init>(Landroidx/compose/ui/unit/e;)V

    .line 4
    new-instance v3, Landroidx/compose/material/w2;

    invoke-direct {v3, p2}, Landroidx/compose/material/w2;-><init>(Landroidx/compose/ui/unit/e;)V

    move-object v1, p1

    move-object v5, p3

    move-object v4, p4

    .line 5
    invoke-direct/range {v0 .. v5}, Landroidx/compose/material/z;-><init>(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function1;)V

    iput-object v0, p0, Landroidx/compose/material/a3;->a:Landroidx/compose/material/z;

    .line 6
    invoke-static {v0}, Landroidx/compose/material/o9;->m0(Landroidx/compose/material/z;)Landroidx/compose/ui/input/nestedscroll/a;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/material/a3;->b:Landroidx/compose/ui/input/nestedscroll/a;

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/material/b3;Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/n;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_0

    .line 7
    new-instance p3, Landroidx/compose/material/x2;

    invoke-direct {p3}, Ljava/lang/Object;-><init>()V

    :cond_0
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_1

    .line 8
    sget-object p4, Landroidx/compose/material/i8;->a:Landroidx/compose/material/i8;

    invoke-virtual {p4}, Landroidx/compose/material/i8;->a()Landroidx/compose/animation/core/a4;

    move-result-object p4

    .line 9
    :cond_1
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/compose/material/a3;-><init>(Landroidx/compose/material/b3;Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/n;)V

    return-void
.end method

.method public static synthetic a(Landroidx/compose/material/b3;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public static synthetic b(Landroidx/compose/ui/unit/e;F)F
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material/a3;->e(Landroidx/compose/ui/unit/e;F)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic c(Landroidx/compose/ui/unit/e;)F
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material/a3;->f(Landroidx/compose/ui/unit/e;)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final d(Landroidx/compose/material/b3;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method private static final e(Landroidx/compose/ui/unit/e;F)F
    .locals 0

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/material/o9;->o0()F

    .line 4
    move-result p1

    .line 5
    invoke-interface {p0, p1}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method private static final f(Landroidx/compose/ui/unit/e;)F
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/material/o9;->p0()F

    .line 4
    move-result v0

    .line 5
    invoke-interface {p0, v0}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static synthetic h(Landroidx/compose/material/a3;Landroidx/compose/material/b3;FLkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p4, p4, 0x2

    .line 3
    if-eqz p4, :cond_0

    .line 5
    iget-object p2, p0, Landroidx/compose/material/a3;->a:Landroidx/compose/material/z;

    .line 7
    invoke-virtual {p2}, Landroidx/compose/material/z;->B()F

    .line 10
    move-result p2

    .line 11
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/material/a3;->g(Landroidx/compose/material/b3;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static synthetic r()V
    .locals 0
    .annotation build Landroidx/compose/material/ga;
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "Please use the progress function to query progress explicitly between targets."
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "progress(from = , to = )"
            imports = {}
        .end subannotation
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method private final w()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/a3;->a:Landroidx/compose/material/z;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/material/z;->u()Landroidx/compose/material/d8;

    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Landroidx/compose/material/b3;->Open:Landroidx/compose/material/b3;

    .line 9
    invoke-interface {v0, v1}, Landroidx/compose/material/d8;->d(Ljava/lang/Object;)Z

    .line 12
    move-result v0

    .line 13
    return v0
.end method


# virtual methods
.method public final A(Landroidx/compose/ui/unit/e;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material/a3;->c:Landroidx/compose/ui/unit/e;

    .line 3
    return-void
.end method

.method public final B(Landroidx/compose/material/b3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .param p1    # Landroidx/compose/material/b3;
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
            "Landroidx/compose/material/b3;",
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
    iget-object v0, p0, Landroidx/compose/material/a3;->a:Landroidx/compose/material/z;

    .line 3
    invoke-static {v0, p1, p2}, Landroidx/compose/material/r;->k(Landroidx/compose/material/z;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 9
    if-ne p1, p2, :cond_0

    .line 11
    return-object p1

    .line 12
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method

.method public final g(Landroidx/compose/material/b3;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .param p1    # Landroidx/compose/material/b3;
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
            "Landroidx/compose/material/b3;",
            "F",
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
    iget-object v0, p0, Landroidx/compose/material/a3;->a:Landroidx/compose/material/z;

    .line 3
    invoke-static {v0, p1, p2, p3}, Landroidx/compose/material/r;->f(Landroidx/compose/material/z;Ljava/lang/Object;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 9
    if-ne p1, p2, :cond_0

    .line 11
    return-object p1

    .line 12
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method

.method public final i(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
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
    iget-object v0, p0, Landroidx/compose/material/a3;->a:Landroidx/compose/material/z;

    .line 3
    sget-object v1, Landroidx/compose/material/b3;->Closed:Landroidx/compose/material/b3;

    .line 5
    const/4 v4, 0x2

    .line 6
    const/4 v5, 0x0

    .line 7
    const/4 v2, 0x0

    .line 8
    move-object v3, p1

    .line 9
    invoke-static/range {v0 .. v5}, Landroidx/compose/material/r;->g(Landroidx/compose/material/z;Ljava/lang/Object;FLkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 15
    if-ne p1, v0, :cond_0

    .line 17
    return-object p1

    .line 18
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    return-object p1
.end method

.method public final j(Landroidx/compose/material/b3;)Z
    .locals 1
    .param p1    # Landroidx/compose/material/b3;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/a3;->a:Landroidx/compose/material/z;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/material/z;->x()Lkotlin/jvm/functions/Function1;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Ljava/lang/Boolean;

    .line 13
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public final k(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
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
    iget-object v0, p0, Landroidx/compose/material/a3;->a:Landroidx/compose/material/z;

    .line 3
    sget-object v1, Landroidx/compose/material/b3;->Expanded:Landroidx/compose/material/b3;

    .line 5
    const/4 v4, 0x2

    .line 6
    const/4 v5, 0x0

    .line 7
    const/4 v2, 0x0

    .line 8
    move-object v3, p1

    .line 9
    invoke-static/range {v0 .. v5}, Landroidx/compose/material/r;->g(Landroidx/compose/material/z;Ljava/lang/Object;FLkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 15
    if-ne p1, v0, :cond_0

    .line 17
    return-object p1

    .line 18
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    return-object p1
.end method

.method public final l()Landroidx/compose/material/z;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/material/z<",
            "Landroidx/compose/material/b3;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/a3;->a:Landroidx/compose/material/z;

    .line 3
    return-object v0
.end method

.method public final m()Landroidx/compose/material/b3;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/a3;->a:Landroidx/compose/material/z;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/material/z;->y()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/material/b3;

    .line 9
    return-object v0
.end method

.method public final n()Landroidx/compose/ui/unit/e;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/a3;->c:Landroidx/compose/ui/unit/e;

    .line 3
    return-object v0
.end method

.method public final o()Landroidx/compose/ui/input/nestedscroll/a;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/a3;->b:Landroidx/compose/ui/input/nestedscroll/a;

    .line 3
    return-object v0
.end method

.method public final p()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/a3;->a:Landroidx/compose/material/z;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/material/z;->C()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final q()F
    .locals 1
    .annotation build Landroidx/annotation/x;
        from = 0.0
        to = 1.0
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/a3;->a:Landroidx/compose/material/z;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/material/z;->E()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final s()Landroidx/compose/material/b3;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/a3;->a:Landroidx/compose/material/z;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/material/z;->F()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/material/b3;

    .line 9
    return-object v0
.end method

.method public final t()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/a3;->a:Landroidx/compose/material/z;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/material/z;->y()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Landroidx/compose/material/b3;->Closed:Landroidx/compose/material/b3;

    .line 9
    if-ne v0, v1, :cond_0

    .line 11
    const/4 v0, 0x1

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0
.end method

.method public final u()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/a3;->a:Landroidx/compose/material/z;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/material/z;->y()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Landroidx/compose/material/b3;->Expanded:Landroidx/compose/material/b3;

    .line 9
    if-ne v0, v1, :cond_0

    .line 11
    const/4 v0, 0x1

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0
.end method

.method public final v()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/a3;->a:Landroidx/compose/material/z;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/material/z;->y()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Landroidx/compose/material/b3;->Closed:Landroidx/compose/material/b3;

    .line 9
    if-eq v0, v1, :cond_0

    .line 11
    const/4 v0, 0x1

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0
.end method

.method public final x(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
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
    invoke-direct {p0}, Landroidx/compose/material/a3;->w()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    sget-object v0, Landroidx/compose/material/b3;->Open:Landroidx/compose/material/b3;

    .line 9
    :goto_0
    move-object v2, v0

    .line 10
    goto :goto_1

    .line 11
    :cond_0
    sget-object v0, Landroidx/compose/material/b3;->Expanded:Landroidx/compose/material/b3;

    .line 13
    goto :goto_0

    .line 14
    :goto_1
    iget-object v1, p0, Landroidx/compose/material/a3;->a:Landroidx/compose/material/z;

    .line 16
    const/4 v5, 0x2

    .line 17
    const/4 v6, 0x0

    .line 18
    const/4 v3, 0x0

    .line 19
    move-object v4, p1

    .line 20
    invoke-static/range {v1 .. v6}, Landroidx/compose/material/r;->g(Landroidx/compose/material/z;Ljava/lang/Object;FLkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 23
    move-result-object p1

    .line 24
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 26
    if-ne p1, v0, :cond_1

    .line 28
    return-object p1

    .line 29
    :cond_1
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    return-object p1
.end method

.method public final y(Landroidx/compose/material/b3;Landroidx/compose/material/b3;)F
    .locals 3
    .param p1    # Landroidx/compose/material/b3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/material/b3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x;
        from = 0.0
        to = 1.0
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/a3;->a:Landroidx/compose/material/z;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/material/z;->u()Landroidx/compose/material/d8;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/material/d8;->c(Ljava/lang/Object;)F

    .line 10
    move-result p1

    .line 11
    iget-object v0, p0, Landroidx/compose/material/a3;->a:Landroidx/compose/material/z;

    .line 13
    invoke-virtual {v0}, Landroidx/compose/material/z;->u()Landroidx/compose/material/d8;

    .line 16
    move-result-object v0

    .line 17
    invoke-interface {v0, p2}, Landroidx/compose/material/d8;->c(Ljava/lang/Object;)F

    .line 20
    move-result p2

    .line 21
    iget-object v0, p0, Landroidx/compose/material/a3;->a:Landroidx/compose/material/z;

    .line 23
    invoke-virtual {v0}, Landroidx/compose/material/z;->C()F

    .line 26
    move-result v0

    .line 27
    invoke-static {p1, p2}, Ljava/lang/Math;->min(FF)F

    .line 30
    move-result v1

    .line 31
    invoke-static {p1, p2}, Ljava/lang/Math;->max(FF)F

    .line 34
    move-result v2

    .line 35
    invoke-static {v0, v1, v2}, Lkotlin/ranges/RangesKt;->H(FFF)F

    .line 38
    move-result v0

    .line 39
    sub-float/2addr v0, p1

    .line 40
    sub-float/2addr p2, p1

    .line 41
    div-float/2addr v0, p2

    .line 42
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 45
    move-result p1

    .line 46
    if-eqz p1, :cond_0

    .line 48
    const/high16 p1, 0x3f800000    # 1.0f

    .line 50
    return p1

    .line 51
    :cond_0
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 54
    move-result p1

    .line 55
    return p1
.end method

.method public final z()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/a3;->a:Landroidx/compose/material/z;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/material/z;->K()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method
