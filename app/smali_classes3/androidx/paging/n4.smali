.class final Landroidx/paging/n4;
.super Ljava/lang/Object;
.source "RemoteMediatorAccessor.kt"

# interfaces
.implements Landroidx/paging/u4;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/paging/n4$a;,
        Landroidx/paging/n4$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Key:",
        "Ljava/lang/Object;",
        "Value:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Landroidx/paging/u4<",
        "TKey;TValue;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRemoteMediatorAccessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteMediatorAccessor.kt\nandroidx/paging/RemoteMediatorAccessImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,432:1\n1869#2,2:433\n*S KotlinDebug\n*F\n+ 1 RemoteMediatorAccessor.kt\nandroidx/paging/RemoteMediatorAccessImpl\n*L\n413#1:433,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0002\u0018\u0000 \u0019*\u0008\u0008\u0000\u0010\u0002*\u00020\u0001*\u0008\u0008\u0001\u0010\u0003*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004:\u0001\u001dB#\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\u0008\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ;\u0010\u0011\u001a\u00020\u0010*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000c2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000eH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0014J#\u0010\u0016\u001a\u00020\u00102\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000eH\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0014J+\u0010\u0019\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000c2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000eH\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ#\u0010\u001b\u001a\u00020\u00102\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000eH\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u0017J\u0010\u0010\u001d\u001a\u00020\u001cH\u0096@\u00a2\u0006\u0004\u0008\u001d\u0010\u001eR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010\u001fR \u0010\u0008\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010 R \u0010\"\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010!R\u0014\u0010%\u001a\u00020#8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010$R\u001a\u0010*\u001a\u0008\u0012\u0004\u0012\u00020\'0&8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008(\u0010)\u00a8\u0006+"
    }
    d2 = {
        "Landroidx/paging/n4;",
        "",
        "Key",
        "Value",
        "Landroidx/paging/u4;",
        "Lkotlinx/coroutines/r0;",
        "scope",
        "Landroidx/paging/h4;",
        "remoteMediator",
        "<init>",
        "(Lkotlinx/coroutines/r0;Landroidx/paging/h4;)V",
        "Landroidx/paging/c;",
        "Landroidx/paging/r1;",
        "loadType",
        "Landroidx/paging/y3;",
        "pagingState",
        "",
        "s",
        "(Landroidx/paging/c;Landroidx/paging/r1;Landroidx/paging/y3;)V",
        "r",
        "()V",
        "q",
        "d",
        "(Landroidx/paging/y3;)V",
        "b",
        "e",
        "(Landroidx/paging/r1;Landroidx/paging/y3;)V",
        "c",
        "Landroidx/paging/h4$a;",
        "a",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lkotlinx/coroutines/r0;",
        "Landroidx/paging/h4;",
        "Landroidx/paging/c;",
        "accessorState",
        "Landroidx/paging/d5;",
        "Landroidx/paging/d5;",
        "isolationRunner",
        "Lkotlinx/coroutines/flow/x0;",
        "Landroidx/paging/q1;",
        "getState",
        "()Lkotlinx/coroutines/flow/x0;",
        "state",
        "paging-common"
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
        "SMAP\nRemoteMediatorAccessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteMediatorAccessor.kt\nandroidx/paging/RemoteMediatorAccessImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,432:1\n1869#2,2:433\n*S KotlinDebug\n*F\n+ 1 RemoteMediatorAccessor.kt\nandroidx/paging/RemoteMediatorAccessImpl\n*L\n413#1:433,2\n*E\n"
    }
.end annotation


# static fields
.field public static final e:Landroidx/paging/n4$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final f:I = 0x2

.field private static final g:I = 0x1


# instance fields
.field private final a:Lkotlinx/coroutines/r0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/paging/h4;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/h4<",
            "TKey;TValue;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/paging/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/c<",
            "TKey;TValue;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/paging/d5;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/paging/n4$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/paging/n4;->e:Landroidx/paging/n4$a;

    .line 8
    return-void
.end method

.method public constructor <init>(Lkotlinx/coroutines/r0;Landroidx/paging/h4;)V
    .locals 1
    .param p1    # Lkotlinx/coroutines/r0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/paging/h4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/r0;",
            "Landroidx/paging/h4<",
            "TKey;TValue;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "scope"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "remoteMediator"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    iput-object p1, p0, Landroidx/paging/n4;->a:Lkotlinx/coroutines/r0;

    .line 16
    iput-object p2, p0, Landroidx/paging/n4;->b:Landroidx/paging/h4;

    .line 18
    new-instance p1, Landroidx/paging/c;

    .line 20
    invoke-direct {p1}, Landroidx/paging/c;-><init>()V

    .line 23
    iput-object p1, p0, Landroidx/paging/n4;->c:Landroidx/paging/c;

    .line 25
    new-instance p1, Landroidx/paging/d5;

    .line 27
    const/4 p2, 0x0

    .line 28
    invoke-direct {p1, p2}, Landroidx/paging/d5;-><init>(Z)V

    .line 31
    iput-object p1, p0, Landroidx/paging/n4;->d:Landroidx/paging/d5;

    .line 33
    return-void
.end method

.method public static synthetic f(Ljava/util/List;Landroidx/paging/b;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/paging/n4;->v(Ljava/util/List;Landroidx/paging/b;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic g(Landroidx/paging/b;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/paging/n4;->o(Landroidx/paging/b;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic h(Landroidx/paging/n4;Landroidx/paging/y3;Landroidx/paging/b;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/paging/n4;->u(Landroidx/paging/n4;Landroidx/paging/y3;Landroidx/paging/b;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(Landroidx/paging/b;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/paging/n4;->p(Landroidx/paging/b;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic j(Landroidx/paging/r1;Landroidx/paging/y3;Landroidx/paging/b;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/paging/n4;->t(Landroidx/paging/r1;Landroidx/paging/y3;Landroidx/paging/b;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic k(Landroidx/paging/n4;)Landroidx/paging/c;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/paging/n4;->c:Landroidx/paging/c;

    .line 3
    return-object p0
.end method

.method public static final synthetic l(Landroidx/paging/n4;)Landroidx/paging/d5;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/paging/n4;->d:Landroidx/paging/d5;

    .line 3
    return-object p0
.end method

.method public static final synthetic m(Landroidx/paging/n4;)Landroidx/paging/h4;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/paging/n4;->b:Landroidx/paging/h4;

    .line 3
    return-object p0
.end method

.method public static final synthetic n(Landroidx/paging/n4;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/paging/n4;->q()V

    .line 4
    return-void
.end method

.method private static final o(Landroidx/paging/b;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    const-string v0, "it"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const/4 v0, 0x1

    .line 7
    invoke-virtual {p0, v0}, Landroidx/paging/b;->n(Z)V

    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p0
.end method

.method private static final p(Landroidx/paging/b;)Lkotlin/Unit;
    .locals 2

    .prologue
    .line 1
    const-string v0, "it"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    sget-object v0, Landroidx/paging/r1;->APPEND:Landroidx/paging/r1;

    .line 8
    sget-object v1, Landroidx/paging/b$a;->REQUIRES_REFRESH:Landroidx/paging/b$a;

    .line 10
    invoke-virtual {p0, v0, v1}, Landroidx/paging/b;->l(Landroidx/paging/r1;Landroidx/paging/b$a;)V

    .line 13
    sget-object v0, Landroidx/paging/r1;->PREPEND:Landroidx/paging/r1;

    .line 15
    invoke-virtual {p0, v0, v1}, Landroidx/paging/b;->l(Landroidx/paging/r1;Landroidx/paging/b$a;)V

    .line 18
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    return-object p0
.end method

.method private final q()V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/n4;->a:Lkotlinx/coroutines/r0;

    .line 3
    new-instance v3, Landroidx/paging/n4$d;

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-direct {v3, p0, v1}, Landroidx/paging/n4$d;-><init>(Landroidx/paging/n4;Lkotlin/coroutines/Continuation;)V

    .line 9
    const/4 v4, 0x3

    .line 10
    const/4 v5, 0x0

    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 15
    return-void
.end method

.method private final r()V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/n4;->a:Lkotlinx/coroutines/r0;

    .line 3
    new-instance v3, Landroidx/paging/n4$e;

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-direct {v3, p0, v1}, Landroidx/paging/n4$e;-><init>(Landroidx/paging/n4;Lkotlin/coroutines/Continuation;)V

    .line 9
    const/4 v4, 0x3

    .line 10
    const/4 v5, 0x0

    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 15
    return-void
.end method

.method private final s(Landroidx/paging/c;Landroidx/paging/r1;Landroidx/paging/y3;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/c<",
            "TKey;TValue;>;",
            "Landroidx/paging/r1;",
            "Landroidx/paging/y3<",
            "TKey;TValue;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/paging/i4;

    .line 3
    invoke-direct {v0, p2, p3}, Landroidx/paging/i4;-><init>(Landroidx/paging/r1;Landroidx/paging/y3;)V

    .line 6
    invoke-virtual {p1, v0}, Landroidx/paging/c;->b(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Ljava/lang/Boolean;

    .line 12
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 15
    move-result p1

    .line 16
    if-eqz p1, :cond_1

    .line 18
    sget-object p1, Landroidx/paging/n4$b;->a:[I

    .line 20
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 23
    move-result p2

    .line 24
    aget p1, p1, p2

    .line 26
    const/4 p2, 0x1

    .line 27
    if-ne p1, p2, :cond_0

    .line 29
    invoke-direct {p0}, Landroidx/paging/n4;->r()V

    .line 32
    return-void

    .line 33
    :cond_0
    invoke-direct {p0}, Landroidx/paging/n4;->q()V

    .line 36
    :cond_1
    return-void
.end method

.method private static final t(Landroidx/paging/r1;Landroidx/paging/y3;Landroidx/paging/b;)Z
    .locals 1

    .prologue
    .line 1
    const-string v0, "it"

    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p2, p0, p1}, Landroidx/paging/b;->b(Landroidx/paging/r1;Landroidx/paging/y3;)Z

    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method private static final u(Landroidx/paging/n4;Landroidx/paging/y3;Landroidx/paging/b;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    const-string v0, "it"

    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p2}, Landroidx/paging/b;->k()Z

    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p2, v0}, Landroidx/paging/b;->n(Z)V

    .line 16
    iget-object p2, p0, Landroidx/paging/n4;->c:Landroidx/paging/c;

    .line 18
    sget-object v0, Landroidx/paging/r1;->REFRESH:Landroidx/paging/r1;

    .line 20
    invoke-direct {p0, p2, v0, p1}, Landroidx/paging/n4;->s(Landroidx/paging/c;Landroidx/paging/r1;Landroidx/paging/y3;)V

    .line 23
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    return-object p0
.end method

.method private static final v(Ljava/util/List;Landroidx/paging/b;)Lkotlin/Unit;
    .locals 4

    .prologue
    .line 1
    const-string v0, "accessorState"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Landroidx/paging/b;->g()Landroidx/paging/q1;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Landroidx/paging/q1;->k()Landroidx/paging/o1;

    .line 13
    move-result-object v1

    .line 14
    instance-of v1, v1, Landroidx/paging/o1$a;

    .line 16
    invoke-virtual {p1}, Landroidx/paging/b;->c()V

    .line 19
    if-eqz v1, :cond_0

    .line 21
    sget-object v2, Landroidx/paging/r1;->REFRESH:Landroidx/paging/r1;

    .line 23
    invoke-interface {p0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 26
    sget-object v3, Landroidx/paging/b$a;->UNBLOCKED:Landroidx/paging/b$a;

    .line 28
    invoke-virtual {p1, v2, v3}, Landroidx/paging/b;->l(Landroidx/paging/r1;Landroidx/paging/b$a;)V

    .line 31
    :cond_0
    invoke-virtual {v0}, Landroidx/paging/q1;->i()Landroidx/paging/o1;

    .line 34
    move-result-object v2

    .line 35
    instance-of v2, v2, Landroidx/paging/o1$a;

    .line 37
    if-eqz v2, :cond_2

    .line 39
    if-nez v1, :cond_1

    .line 41
    sget-object v2, Landroidx/paging/r1;->APPEND:Landroidx/paging/r1;

    .line 43
    invoke-interface {p0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 46
    :cond_1
    sget-object v2, Landroidx/paging/r1;->APPEND:Landroidx/paging/r1;

    .line 48
    invoke-virtual {p1, v2}, Landroidx/paging/b;->d(Landroidx/paging/r1;)V

    .line 51
    :cond_2
    invoke-virtual {v0}, Landroidx/paging/q1;->j()Landroidx/paging/o1;

    .line 54
    move-result-object v0

    .line 55
    instance-of v0, v0, Landroidx/paging/o1$a;

    .line 57
    if-eqz v0, :cond_4

    .line 59
    if-nez v1, :cond_3

    .line 61
    sget-object v0, Landroidx/paging/r1;->PREPEND:Landroidx/paging/r1;

    .line 63
    invoke-interface {p0, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 66
    :cond_3
    sget-object p0, Landroidx/paging/r1;->PREPEND:Landroidx/paging/r1;

    .line 68
    invoke-virtual {p1, p0}, Landroidx/paging/b;->d(Landroidx/paging/r1;)V

    .line 71
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 73
    return-object p0
.end method


# virtual methods
.method public a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .param p1    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/paging/h4$a;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/paging/n4$c;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Landroidx/paging/n4$c;

    .line 8
    iget v1, v0, Landroidx/paging/n4$c;->c:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/paging/n4$c;->c:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/paging/n4$c;

    .line 22
    invoke-direct {v0, p0, p1}, Landroidx/paging/n4$c;-><init>(Landroidx/paging/n4;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p1, v0, Landroidx/paging/n4$c;->a:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/paging/n4$c;->c:I

    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 34
    if-ne v2, v3, :cond_1

    .line 36
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 42
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 44
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    throw p1

    .line 48
    :cond_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 51
    iget-object p1, p0, Landroidx/paging/n4;->b:Landroidx/paging/h4;

    .line 53
    iput v3, v0, Landroidx/paging/n4$c;->c:I

    .line 55
    invoke-virtual {p1, v0}, Landroidx/paging/h4;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 58
    move-result-object p1

    .line 59
    if-ne p1, v1, :cond_3

    .line 61
    return-object v1

    .line 62
    :cond_3
    :goto_1
    move-object v0, p1

    .line 63
    check-cast v0, Landroidx/paging/h4$a;

    .line 65
    sget-object v1, Landroidx/paging/h4$a;->LAUNCH_INITIAL_REFRESH:Landroidx/paging/h4$a;

    .line 67
    if-ne v0, v1, :cond_4

    .line 69
    iget-object v0, p0, Landroidx/paging/n4;->c:Landroidx/paging/c;

    .line 71
    new-instance v1, Landroidx/paging/j4;

    .line 73
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 76
    invoke-virtual {v0, v1}, Landroidx/paging/c;->b(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 79
    :cond_4
    return-object p1
.end method

.method public b()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/n4;->c:Landroidx/paging/c;

    .line 3
    new-instance v1, Landroidx/paging/l4;

    .line 5
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 8
    invoke-virtual {v0, v1}, Landroidx/paging/c;->b(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 11
    return-void
.end method

.method public c(Landroidx/paging/y3;)V
    .locals 4
    .param p1    # Landroidx/paging/y3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/y3<",
            "TKey;TValue;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "pagingState"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 11
    iget-object v1, p0, Landroidx/paging/n4;->c:Landroidx/paging/c;

    .line 13
    new-instance v2, Landroidx/paging/m4;

    .line 15
    invoke-direct {v2, v0}, Landroidx/paging/m4;-><init>(Ljava/util/List;)V

    .line 18
    invoke-virtual {v1, v2}, Landroidx/paging/c;->b(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 21
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 24
    move-result v1

    .line 25
    const/4 v2, 0x0

    .line 26
    :goto_0
    if-ge v2, v1, :cond_0

    .line 28
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 31
    move-result-object v3

    .line 32
    add-int/lit8 v2, v2, 0x1

    .line 34
    check-cast v3, Landroidx/paging/r1;

    .line 36
    invoke-virtual {p0, v3, p1}, Landroidx/paging/n4;->e(Landroidx/paging/r1;Landroidx/paging/y3;)V

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    return-void
.end method

.method public d(Landroidx/paging/y3;)V
    .locals 2
    .param p1    # Landroidx/paging/y3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/y3<",
            "TKey;TValue;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "pagingState"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/paging/n4;->c:Landroidx/paging/c;

    .line 8
    new-instance v1, Landroidx/paging/k4;

    .line 10
    invoke-direct {v1, p0, p1}, Landroidx/paging/k4;-><init>(Landroidx/paging/n4;Landroidx/paging/y3;)V

    .line 13
    invoke-virtual {v0, v1}, Landroidx/paging/c;->b(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 16
    return-void
.end method

.method public e(Landroidx/paging/r1;Landroidx/paging/y3;)V
    .locals 1
    .param p1    # Landroidx/paging/r1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/paging/y3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/r1;",
            "Landroidx/paging/y3<",
            "TKey;TValue;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "loadType"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "pagingState"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    iget-object v0, p0, Landroidx/paging/n4;->c:Landroidx/paging/c;

    .line 13
    invoke-direct {p0, v0, p1, p2}, Landroidx/paging/n4;->s(Landroidx/paging/c;Landroidx/paging/r1;Landroidx/paging/y3;)V

    .line 16
    return-void
.end method

.method public getState()Lkotlinx/coroutines/flow/x0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlinx/coroutines/flow/x0<",
            "Landroidx/paging/q1;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/n4;->c:Landroidx/paging/c;

    .line 3
    invoke-virtual {v0}, Landroidx/paging/c;->a()Lkotlinx/coroutines/flow/x0;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
