.class public abstract Landroidx/paging/o3;
.super Ljava/lang/Object;
.source "PagingDataPresenter.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/paging/o3$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPagingDataPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagingDataPresenter.kt\nandroidx/paging/PagingDataPresenter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 4 PagingLogger.kt\nandroidx/paging/PagingLoggerKt\n+ 5 LogUtil.kt\nandroidx/paging/internal/LogUtilKt\n*L\n1#1,554:1\n1#2:555\n230#3,5:556\n230#3,5:571\n33#4,10:561\n33#4,10:576\n33#4,10:586\n33#4,8:596\n42#4:609\n27#5,5:604\n*S KotlinDebug\n*F\n+ 1 PagingDataPresenter.kt\nandroidx/paging/PagingDataPresenter\n*L\n270#1:556,5\n276#1:571,5\n274#1:561,10\n309#1:576,10\n329#1:586,10\n475#1:596,8\n475#1:609\n476#1:604,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00b8\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008&\u0018\u0000*\u0008\u0008\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u00019B#\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0010\u0008\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008JX\u0010\u0017\u001a\u00020\u00162\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\n0\t2\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000e\u001a\u00020\u000c2\u0006\u0010\u0010\u001a\u00020\u000f2\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0082@\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0019H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ#\u0010 \u001a\u00070\u0016\u00a2\u0006\u0002\u0008\u001f2\u000c\u0010\u001e\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u001dH\u00a6@\u00a2\u0006\u0004\u0008 \u0010!J#\u0010#\u001a\u00070\u0016\u00a2\u0006\u0002\u0008\u001f2\u000c\u0010\"\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0005H\u0086@\u00a2\u0006\u0004\u0008#\u0010$J\u001c\u0010&\u001a\u0004\u0018\u00018\u00002\u0008\u0008\u0001\u0010%\u001a\u00020\u000cH\u0087\u0002\u00a2\u0006\u0004\u0008&\u0010\'J\u001b\u0010(\u001a\u0004\u0018\u00018\u00002\u0008\u0008\u0001\u0010%\u001a\u00020\u000cH\u0007\u00a2\u0006\u0004\u0008(\u0010\'J\u0013\u0010*\u001a\u0008\u0012\u0004\u0012\u00028\u00000)\u00a2\u0006\u0004\u0008*\u0010+J\r\u0010,\u001a\u00020\u0016\u00a2\u0006\u0004\u0008,\u0010-J\r\u0010.\u001a\u00020\u0016\u00a2\u0006\u0004\u0008.\u0010-J\u001b\u00101\u001a\u00020\u00162\u000c\u00100\u001a\u0008\u0012\u0004\u0012\u00020\u00160/\u00a2\u0006\u0004\u00081\u00102J\u001b\u00103\u001a\u00020\u00162\u000c\u00100\u001a\u0008\u0012\u0004\u0012\u00020\u00160/\u00a2\u0006\u0004\u00083\u00102J&\u00106\u001a\u00020\u00162\u0017\u00100\u001a\u0013\u0012\t\u0012\u000705\u00a2\u0006\u0002\u0008\u001f\u0012\u0004\u0012\u00020\u001604\u00a2\u0006\u0004\u00086\u00107J&\u00108\u001a\u00020\u00162\u0017\u00100\u001a\u0013\u0012\t\u0012\u000705\u00a2\u0006\u0002\u0008\u001f\u0012\u0004\u0012\u00020\u001604\u00a2\u0006\u0004\u00088\u00107R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00089\u0010:R\u0018\u0010=\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008;\u0010<R\u0016\u0010@\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008>\u0010?R\u001c\u0010D\u001a\u0008\u0012\u0004\u0012\u00028\u00000A8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008B\u0010CR\u0014\u0010H\u001a\u00020E8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008F\u0010GR \u0010L\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00160/0I8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008J\u0010KR\u0014\u0010P\u001a\u00020M8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008N\u0010OR\u0016\u0010S\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008Q\u0010RR\u0016\u0010V\u001a\u00020\u000c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008T\u0010UR\u001a\u0010Z\u001a\u0008\u0012\u0004\u0012\u00020\u000f0W8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008X\u0010YR\u001f\u0010`\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001050[8\u0006\u00a2\u0006\u000c\n\u0004\u0008\\\u0010]\u001a\u0004\u0008^\u0010_R\u001a\u0010d\u001a\u0008\u0012\u0004\u0012\u00020\u00160a8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008b\u0010cR\u0011\u0010g\u001a\u00020\u000c8F\u00a2\u0006\u0006\u001a\u0004\u0008e\u0010fR\u0017\u0010k\u001a\u0008\u0012\u0004\u0012\u00020\u00160h8F\u00a2\u0006\u0006\u001a\u0004\u0008i\u0010j\u00a8\u0006l"
    }
    d2 = {
        "Landroidx/paging/o3;",
        "",
        "T",
        "Lkotlin/coroutines/CoroutineContext;",
        "mainContext",
        "Landroidx/paging/d3;",
        "cachedPagingData",
        "<init>",
        "(Lkotlin/coroutines/CoroutineContext;Landroidx/paging/d3;)V",
        "",
        "Landroidx/paging/h5;",
        "pages",
        "",
        "placeholdersBefore",
        "placeholdersAfter",
        "",
        "dispatchLoadStates",
        "Landroidx/paging/q1;",
        "sourceLoadStates",
        "mediatorLoadStates",
        "Landroidx/paging/t0;",
        "newHintReceiver",
        "",
        "v",
        "(Ljava/util/List;IIZLandroidx/paging/q1;Landroidx/paging/q1;Landroidx/paging/t0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroidx/paging/i5;",
        "receiver",
        "B",
        "(Landroidx/paging/i5;)V",
        "Landroidx/paging/m3;",
        "event",
        "Lkotlin/jvm/JvmSuppressWildcards;",
        "w",
        "(Landroidx/paging/m3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "pagingData",
        "p",
        "(Landroidx/paging/d3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "index",
        "q",
        "(I)Ljava/lang/Object;",
        "u",
        "Landroidx/paging/c1;",
        "C",
        "()Landroidx/paging/c1;",
        "A",
        "()V",
        "x",
        "Lkotlin/Function0;",
        "listener",
        "o",
        "(Lkotlin/jvm/functions/Function0;)V",
        "z",
        "Lkotlin/Function1;",
        "Landroidx/paging/t;",
        "n",
        "(Lkotlin/jvm/functions/Function1;)V",
        "y",
        "a",
        "Lkotlin/coroutines/CoroutineContext;",
        "b",
        "Landroidx/paging/t0;",
        "hintReceiver",
        "c",
        "Landroidx/paging/i5;",
        "uiReceiver",
        "Landroidx/paging/m2;",
        "d",
        "Landroidx/paging/m2;",
        "pageStore",
        "Landroidx/paging/x1;",
        "e",
        "Landroidx/paging/x1;",
        "combinedLoadStatesCollection",
        "Lh3/c;",
        "f",
        "Lh3/c;",
        "onPagesUpdatedListeners",
        "Landroidx/paging/d5;",
        "g",
        "Landroidx/paging/d5;",
        "collectFromRunner",
        "h",
        "Z",
        "lastAccessedIndexUnfulfilled",
        "i",
        "I",
        "lastAccessedIndex",
        "Lkotlinx/coroutines/flow/i0;",
        "j",
        "Lkotlinx/coroutines/flow/i0;",
        "inGetItem",
        "Lkotlinx/coroutines/flow/x0;",
        "k",
        "Lkotlinx/coroutines/flow/x0;",
        "r",
        "()Lkotlinx/coroutines/flow/x0;",
        "loadStateFlow",
        "Lkotlinx/coroutines/flow/h0;",
        "l",
        "Lkotlinx/coroutines/flow/h0;",
        "_onPagesUpdatedFlow",
        "t",
        "()I",
        "size",
        "Lkotlinx/coroutines/flow/i;",
        "s",
        "()Lkotlinx/coroutines/flow/i;",
        "onPagesUpdatedFlow",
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
        "SMAP\nPagingDataPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagingDataPresenter.kt\nandroidx/paging/PagingDataPresenter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 4 PagingLogger.kt\nandroidx/paging/PagingLoggerKt\n+ 5 LogUtil.kt\nandroidx/paging/internal/LogUtilKt\n*L\n1#1,554:1\n1#2:555\n230#3,5:556\n230#3,5:571\n33#4,10:561\n33#4,10:576\n33#4,10:586\n33#4,8:596\n42#4:609\n27#5,5:604\n*S KotlinDebug\n*F\n+ 1 PagingDataPresenter.kt\nandroidx/paging/PagingDataPresenter\n*L\n270#1:556,5\n276#1:571,5\n274#1:561,10\n309#1:576,10\n329#1:586,10\n475#1:596,8\n475#1:609\n476#1:604,5\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Lkotlin/coroutines/CoroutineContext;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Landroidx/paging/t0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private c:Landroidx/paging/i5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private d:Landroidx/paging/m2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/m2<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Landroidx/paging/x1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Lh3/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lh3/c<",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final g:Landroidx/paging/d5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private volatile h:Z

.field private volatile i:I

.field private final j:Lkotlinx/coroutines/flow/i0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/i0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final k:Lkotlinx/coroutines/flow/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/x0<",
            "Landroidx/paging/t;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final l:Lkotlinx/coroutines/flow/h0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/h0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    const/4 v1, 0x3

    invoke-direct {p0, v0, v0, v1, v0}, Landroidx/paging/o3;-><init>(Lkotlin/coroutines/CoroutineContext;Landroidx/paging/d3;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Lkotlin/coroutines/CoroutineContext;Landroidx/paging/d3;)V
    .locals 3
    .param p1    # Lkotlin/coroutines/CoroutineContext;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/paging/d3;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/CoroutineContext;",
            "Landroidx/paging/d3<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    const-string v0, "mainContext"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/paging/o3;->a:Lkotlin/coroutines/CoroutineContext;

    .line 4
    new-instance p1, Landroidx/paging/o3$a;

    invoke-direct {p1}, Landroidx/paging/o3$a;-><init>()V

    iput-object p1, p0, Landroidx/paging/o3;->c:Landroidx/paging/i5;

    .line 5
    sget-object p1, Landroidx/paging/m2;->e:Landroidx/paging/m2$a;

    const/4 v0, 0x0

    if-eqz p2, :cond_0

    invoke-virtual {p2}, Landroidx/paging/d3;->c()Landroidx/paging/b2$b;

    move-result-object v1

    goto :goto_0

    :cond_0
    move-object v1, v0

    :goto_0
    invoke-virtual {p1, v1}, Landroidx/paging/m2$a;->a(Landroidx/paging/b2$b;)Landroidx/paging/m2;

    move-result-object p1

    iput-object p1, p0, Landroidx/paging/o3;->d:Landroidx/paging/m2;

    .line 6
    new-instance p1, Landroidx/paging/x1;

    invoke-direct {p1}, Landroidx/paging/x1;-><init>()V

    if-eqz p2, :cond_1

    .line 7
    invoke-virtual {p2}, Landroidx/paging/d3;->c()Landroidx/paging/b2$b;

    move-result-object p2

    if-eqz p2, :cond_1

    invoke-virtual {p2}, Landroidx/paging/b2$b;->t()Landroidx/paging/q1;

    move-result-object v1

    invoke-virtual {p2}, Landroidx/paging/b2$b;->p()Landroidx/paging/q1;

    move-result-object p2

    invoke-virtual {p1, v1, p2}, Landroidx/paging/x1;->h(Landroidx/paging/q1;Landroidx/paging/q1;)V

    .line 8
    :cond_1
    iput-object p1, p0, Landroidx/paging/o3;->e:Landroidx/paging/x1;

    .line 9
    new-instance p2, Lh3/c;

    invoke-direct {p2}, Lh3/c;-><init>()V

    iput-object p2, p0, Landroidx/paging/o3;->f:Lh3/c;

    .line 10
    new-instance p2, Landroidx/paging/d5;

    const/4 v1, 0x1

    const/4 v2, 0x0

    invoke-direct {p2, v2, v1, v0}, Landroidx/paging/d5;-><init>(ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-object p2, p0, Landroidx/paging/o3;->g:Landroidx/paging/d5;

    .line 11
    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {p2}, Lkotlinx/coroutines/flow/z0;->a(Ljava/lang/Object;)Lkotlinx/coroutines/flow/i0;

    move-result-object p2

    iput-object p2, p0, Landroidx/paging/o3;->j:Lkotlinx/coroutines/flow/i0;

    .line 12
    invoke-virtual {p1}, Landroidx/paging/x1;->f()Lkotlinx/coroutines/flow/x0;

    move-result-object p1

    iput-object p1, p0, Landroidx/paging/o3;->k:Lkotlinx/coroutines/flow/x0;

    const/16 p1, 0x40

    .line 13
    sget-object p2, Lkotlinx/coroutines/channels/j;->DROP_OLDEST:Lkotlinx/coroutines/channels/j;

    invoke-static {v2, p1, p2}, Lkotlinx/coroutines/flow/o0;->a(IILkotlinx/coroutines/channels/j;)Lkotlinx/coroutines/flow/h0;

    move-result-object p1

    iput-object p1, p0, Landroidx/paging/o3;->l:Lkotlinx/coroutines/flow/h0;

    .line 14
    new-instance p1, Landroidx/paging/n3;

    invoke-direct {p1, p0}, Landroidx/paging/n3;-><init>(Landroidx/paging/o3;)V

    invoke-virtual {p0, p1}, Landroidx/paging/o3;->o(Lkotlin/jvm/functions/Function0;)V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/coroutines/CoroutineContext;Landroidx/paging/d3;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p4, p3, 0x1

    if-eqz p4, :cond_0

    .line 15
    invoke-static {}, Lkotlinx/coroutines/j1;->e()Lkotlinx/coroutines/w2;

    move-result-object p1

    :cond_0
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_1

    const/4 p2, 0x0

    .line 16
    :cond_1
    invoke-direct {p0, p1, p2}, Landroidx/paging/o3;-><init>(Lkotlin/coroutines/CoroutineContext;Landroidx/paging/d3;)V

    return-void
.end method

.method private final B(Landroidx/paging/i5;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/o3;->c:Landroidx/paging/i5;

    .line 3
    iput-object p1, p0, Landroidx/paging/o3;->c:Landroidx/paging/i5;

    .line 5
    instance-of v1, v0, Landroidx/paging/o3$a;

    .line 7
    if-eqz v1, :cond_1

    .line 9
    check-cast v0, Landroidx/paging/o3$a;

    .line 11
    invoke-virtual {v0}, Landroidx/paging/o3$a;->d()Z

    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 17
    invoke-interface {p1}, Landroidx/paging/i5;->a()V

    .line 20
    :cond_0
    invoke-virtual {v0}, Landroidx/paging/o3$a;->c()Z

    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 26
    invoke-interface {p1}, Landroidx/paging/i5;->b()V

    .line 29
    :cond_1
    return-void
.end method

.method public static synthetic a(Landroidx/paging/o3;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/paging/o3;->b(Landroidx/paging/o3;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final b(Landroidx/paging/o3;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/paging/o3;->l:Lkotlinx/coroutines/flow/h0;

    .line 3
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 5
    invoke-interface {p0, v0}, Lkotlinx/coroutines/flow/h0;->e(Ljava/lang/Object;)Z

    .line 8
    return-object v0
.end method

.method public static final synthetic c(Landroidx/paging/o3;)Landroidx/paging/x1;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/paging/o3;->e:Landroidx/paging/x1;

    .line 3
    return-object p0
.end method

.method public static final synthetic d(Landroidx/paging/o3;)Landroidx/paging/t0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/paging/o3;->b:Landroidx/paging/t0;

    .line 3
    return-object p0
.end method

.method public static final synthetic e(Landroidx/paging/o3;)Lkotlinx/coroutines/flow/i0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/paging/o3;->j:Lkotlinx/coroutines/flow/i0;

    .line 3
    return-object p0
.end method

.method public static final synthetic f(Landroidx/paging/o3;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/paging/o3;->i:I

    .line 3
    return p0
.end method

.method public static final synthetic g(Landroidx/paging/o3;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/paging/o3;->h:Z

    .line 3
    return p0
.end method

.method public static final synthetic h(Landroidx/paging/o3;)Lkotlin/coroutines/CoroutineContext;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/paging/o3;->a:Lkotlin/coroutines/CoroutineContext;

    .line 3
    return-object p0
.end method

.method public static final synthetic i(Landroidx/paging/o3;)Lh3/c;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/paging/o3;->f:Lh3/c;

    .line 3
    return-object p0
.end method

.method public static final synthetic j(Landroidx/paging/o3;)Landroidx/paging/m2;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/paging/o3;->d:Landroidx/paging/m2;

    .line 3
    return-object p0
.end method

.method public static final synthetic k(Landroidx/paging/o3;Ljava/util/List;IIZLandroidx/paging/q1;Landroidx/paging/q1;Landroidx/paging/t0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p8}, Landroidx/paging/o3;->v(Ljava/util/List;IIZLandroidx/paging/q1;Landroidx/paging/q1;Landroidx/paging/t0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic l(Landroidx/paging/o3;Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/paging/o3;->h:Z

    .line 3
    return-void
.end method

.method public static final synthetic m(Landroidx/paging/o3;Landroidx/paging/i5;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/paging/o3;->B(Landroidx/paging/i5;)V

    .line 4
    return-void
.end method

.method private final v(Ljava/util/List;IIZLandroidx/paging/q1;Landroidx/paging/q1;Landroidx/paging/t0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/paging/h5<",
            "TT;>;>;IIZ",
            "Landroidx/paging/q1;",
            "Landroidx/paging/q1;",
            "Landroidx/paging/t0;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move-object/from16 v0, p1

    .line 5
    move/from16 v2, p2

    .line 7
    move/from16 v3, p3

    .line 9
    move/from16 v4, p4

    .line 11
    move-object/from16 v5, p5

    .line 13
    move-object/from16 v6, p7

    .line 15
    move-object/from16 v7, p8

    .line 17
    const-string v8, "Presenting data (\n                            |   first item: "

    .line 19
    instance-of v9, v7, Landroidx/paging/o3$c;

    .line 21
    if-eqz v9, :cond_0

    .line 23
    move-object v9, v7

    .line 24
    check-cast v9, Landroidx/paging/o3$c;

    .line 26
    iget v10, v9, Landroidx/paging/o3$c;->m:I

    .line 28
    const/high16 v11, -0x80000000

    .line 30
    and-int v12, v10, v11

    .line 32
    if-eqz v12, :cond_0

    .line 34
    sub-int/2addr v10, v11

    .line 35
    iput v10, v9, Landroidx/paging/o3$c;->m:I

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    new-instance v9, Landroidx/paging/o3$c;

    .line 40
    invoke-direct {v9, v1, v7}, Landroidx/paging/o3$c;-><init>(Landroidx/paging/o3;Lkotlin/coroutines/Continuation;)V

    .line 43
    :goto_0
    iget-object v7, v9, Landroidx/paging/o3$c;->k:Ljava/lang/Object;

    .line 45
    sget-object v10, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 47
    iget v11, v9, Landroidx/paging/o3$c;->m:I

    .line 49
    const/4 v12, 0x1

    .line 50
    if-eqz v11, :cond_2

    .line 52
    if-ne v11, v12, :cond_1

    .line 54
    iget-boolean v0, v9, Landroidx/paging/o3$c;->j:Z

    .line 56
    iget v2, v9, Landroidx/paging/o3$c;->i:I

    .line 58
    iget v3, v9, Landroidx/paging/o3$c;->h:I

    .line 60
    iget-object v4, v9, Landroidx/paging/o3$c;->g:Ljava/lang/Object;

    .line 62
    check-cast v4, Landroidx/paging/m2;

    .line 64
    iget-object v5, v9, Landroidx/paging/o3$c;->f:Ljava/lang/Object;

    .line 66
    check-cast v5, Landroidx/paging/t0;

    .line 68
    iget-object v6, v9, Landroidx/paging/o3$c;->e:Ljava/lang/Object;

    .line 70
    check-cast v6, Landroidx/paging/m2;

    .line 72
    iget-object v10, v9, Landroidx/paging/o3$c;->d:Ljava/lang/Object;

    .line 74
    check-cast v10, Landroidx/paging/t0;

    .line 76
    iget-object v11, v9, Landroidx/paging/o3$c;->c:Ljava/lang/Object;

    .line 78
    check-cast v11, Landroidx/paging/q1;

    .line 80
    iget-object v13, v9, Landroidx/paging/o3$c;->b:Ljava/lang/Object;

    .line 82
    check-cast v13, Landroidx/paging/q1;

    .line 84
    iget-object v9, v9, Landroidx/paging/o3$c;->a:Ljava/lang/Object;

    .line 86
    check-cast v9, Ljava/util/List;

    .line 88
    :try_start_0
    invoke-static {v7}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 91
    move/from16 v16, v3

    .line 93
    move v3, v2

    .line 94
    move/from16 v2, v16

    .line 96
    goto :goto_2

    .line 97
    :catch_0
    move-exception v0

    .line 98
    goto/16 :goto_5

    .line 100
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 102
    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 104
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 107
    throw v0

    .line 108
    :cond_2
    invoke-static {v7}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 111
    if-eqz v4, :cond_4

    .line 113
    if-eqz v5, :cond_3

    .line 115
    goto :goto_1

    .line 116
    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 118
    const-string v2, "Cannot dispatch LoadStates in PagingDataPresenter without source LoadStates set."

    .line 120
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 123
    throw v0

    .line 124
    :cond_4
    :goto_1
    const/4 v7, 0x0

    .line 125
    iput-boolean v7, v1, Landroidx/paging/o3;->h:Z

    .line 127
    iget-object v7, v1, Landroidx/paging/o3;->d:Landroidx/paging/m2;

    .line 129
    iget-object v11, v1, Landroidx/paging/o3;->b:Landroidx/paging/t0;

    .line 131
    new-instance v13, Landroidx/paging/m2;

    .line 133
    invoke-direct {v13, v0, v2, v3}, Landroidx/paging/m2;-><init>(Ljava/util/List;II)V

    .line 136
    iget-object v14, v1, Landroidx/paging/o3;->d:Landroidx/paging/m2;

    .line 138
    const-string v15, "null cannot be cast to non-null type androidx.paging.PlaceholderPaddedList<T of androidx.paging.PagingDataPresenter>"

    .line 140
    invoke-static {v14, v15}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 143
    iput-object v13, v1, Landroidx/paging/o3;->d:Landroidx/paging/m2;

    .line 145
    iput-object v6, v1, Landroidx/paging/o3;->b:Landroidx/paging/t0;

    .line 147
    :try_start_1
    new-instance v15, Landroidx/paging/m3$e;

    .line 149
    invoke-direct {v15, v13, v14}, Landroidx/paging/m3$e;-><init>(Landroidx/paging/a4;Landroidx/paging/a4;)V

    .line 152
    iput-object v0, v9, Landroidx/paging/o3$c;->a:Ljava/lang/Object;

    .line 154
    iput-object v5, v9, Landroidx/paging/o3$c;->b:Ljava/lang/Object;

    .line 156
    move-object/from16 v14, p6

    .line 158
    iput-object v14, v9, Landroidx/paging/o3$c;->c:Ljava/lang/Object;

    .line 160
    iput-object v6, v9, Landroidx/paging/o3$c;->d:Ljava/lang/Object;

    .line 162
    iput-object v7, v9, Landroidx/paging/o3$c;->e:Ljava/lang/Object;

    .line 164
    iput-object v11, v9, Landroidx/paging/o3$c;->f:Ljava/lang/Object;

    .line 166
    iput-object v13, v9, Landroidx/paging/o3$c;->g:Ljava/lang/Object;

    .line 168
    iput v2, v9, Landroidx/paging/o3$c;->h:I

    .line 170
    iput v3, v9, Landroidx/paging/o3$c;->i:I

    .line 172
    iput-boolean v4, v9, Landroidx/paging/o3$c;->j:Z

    .line 174
    iput v12, v9, Landroidx/paging/o3$c;->m:I

    .line 176
    invoke-virtual {v1, v15, v9}, Landroidx/paging/o3;->w(Landroidx/paging/m3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 179
    move-result-object v9
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1

    .line 180
    if-ne v9, v10, :cond_5

    .line 182
    return-object v10

    .line 183
    :cond_5
    move-object v9, v0

    .line 184
    move v0, v4

    .line 185
    move-object v10, v6

    .line 186
    move-object v6, v7

    .line 187
    move-object v4, v13

    .line 188
    move-object v13, v5

    .line 189
    move-object v5, v11

    .line 190
    move-object v11, v14

    .line 191
    :goto_2
    :try_start_2
    sget-object v7, Landroidx/paging/t3;->a:Landroidx/paging/t3;

    .line 193
    const/4 v14, 0x3

    .line 194
    invoke-virtual {v7, v14}, Landroidx/paging/t3;->a(I)Z

    .line 197
    move-result v7

    .line 198
    if-eqz v7, :cond_9

    .line 200
    new-instance v7, Ljava/lang/StringBuilder;

    .line 202
    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 205
    invoke-static {v9}, Lkotlin/collections/CollectionsKt;->L2(Ljava/util/List;)Ljava/lang/Object;

    .line 208
    move-result-object v8

    .line 209
    check-cast v8, Landroidx/paging/h5;

    .line 211
    const/4 v14, 0x0

    .line 212
    if-eqz v8, :cond_6

    .line 214
    invoke-virtual {v8}, Landroidx/paging/h5;->g()Ljava/util/List;

    .line 217
    move-result-object v8

    .line 218
    if-eqz v8, :cond_6

    .line 220
    invoke-static {v8}, Lkotlin/collections/CollectionsKt;->L2(Ljava/util/List;)Ljava/lang/Object;

    .line 223
    move-result-object v8

    .line 224
    goto :goto_3

    .line 225
    :cond_6
    move-object v8, v14

    .line 226
    :goto_3
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 229
    const-string v8, "\n                            |   last item: "

    .line 231
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 234
    invoke-static {v9}, Lkotlin/collections/CollectionsKt;->A3(Ljava/util/List;)Ljava/lang/Object;

    .line 237
    move-result-object v8

    .line 238
    check-cast v8, Landroidx/paging/h5;

    .line 240
    if-eqz v8, :cond_7

    .line 242
    invoke-virtual {v8}, Landroidx/paging/h5;->g()Ljava/util/List;

    .line 245
    move-result-object v8

    .line 246
    if-eqz v8, :cond_7

    .line 248
    invoke-static {v8}, Lkotlin/collections/CollectionsKt;->A3(Ljava/util/List;)Ljava/lang/Object;

    .line 251
    move-result-object v8

    .line 252
    goto :goto_4

    .line 253
    :cond_7
    move-object v8, v14

    .line 254
    :goto_4
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 257
    const-string v8, "\n                            |   placeholdersBefore: "

    .line 259
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 262
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 265
    const-string v2, "\n                            |   placeholdersAfter: "

    .line 267
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 270
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 273
    const-string v2, "\n                            |   hintReceiver: "

    .line 275
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 278
    invoke-virtual {v7, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 281
    const-string v2, "\n                            |   sourceLoadStates: "

    .line 283
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 286
    invoke-virtual {v7, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 289
    const-string v2, "\n                        "

    .line 291
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 294
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 297
    move-result-object v2

    .line 298
    if-eqz v11, :cond_8

    .line 300
    new-instance v3, Ljava/lang/StringBuilder;

    .line 302
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 305
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 308
    const-string v2, "|   mediatorLoadStates: "

    .line 310
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 313
    invoke-virtual {v3, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 316
    const/16 v2, 0xa

    .line 318
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 321
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 324
    move-result-object v2

    .line 325
    :cond_8
    new-instance v3, Ljava/lang/StringBuilder;

    .line 327
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 330
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 333
    const-string v2, "|)"

    .line 335
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 338
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 341
    move-result-object v2

    .line 342
    invoke-static {v2, v14, v12, v14}, Lkotlin/text/StringsKt;->x(Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 345
    move-result-object v2

    .line 346
    const-string v3, "message"

    .line 348
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 351
    :cond_9
    if-eqz v0, :cond_a

    .line 353
    iget-object v0, v1, Landroidx/paging/o3;->e:Landroidx/paging/x1;

    .line 355
    invoke-static {v13}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 358
    invoke-virtual {v0, v13, v11}, Landroidx/paging/x1;->h(Landroidx/paging/q1;Landroidx/paging/q1;)V

    .line 361
    :cond_a
    invoke-virtual {v4}, Landroidx/paging/m2;->m()I

    .line 364
    move-result v0

    .line 365
    if-nez v0, :cond_b

    .line 367
    iget-object v0, v1, Landroidx/paging/o3;->b:Landroidx/paging/t0;

    .line 369
    if-eqz v0, :cond_b

    .line 371
    invoke-virtual {v4}, Landroidx/paging/m2;->n()Landroidx/paging/k5$b;

    .line 374
    move-result-object v2

    .line 375
    invoke-interface {v0, v2}, Landroidx/paging/t0;->a(Landroidx/paging/k5;)V
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_0

    .line 378
    :cond_b
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 380
    return-object v0

    .line 381
    :catch_1
    move-exception v0

    .line 382
    move-object v6, v7

    .line 383
    move-object v5, v11

    .line 384
    :goto_5
    iput-object v6, v1, Landroidx/paging/o3;->d:Landroidx/paging/m2;

    .line 386
    iput-object v5, v1, Landroidx/paging/o3;->b:Landroidx/paging/t0;

    .line 388
    throw v0
.end method


# virtual methods
.method public final A()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x3

    .line 2
    sget-object v1, Landroidx/paging/t3;->a:Landroidx/paging/t3;

    .line 4
    invoke-virtual {v1, v0}, Landroidx/paging/t3;->a(I)Z

    .line 7
    iget-object v0, p0, Landroidx/paging/o3;->c:Landroidx/paging/i5;

    .line 9
    invoke-interface {v0}, Landroidx/paging/i5;->a()V

    .line 12
    return-void
.end method

.method public final C()Landroidx/paging/c1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/paging/c1<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/o3;->d:Landroidx/paging/m2;

    .line 3
    invoke-virtual {v0}, Landroidx/paging/m2;->q()Landroidx/paging/c1;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final n(Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/paging/t;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "listener"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/paging/o3;->e:Landroidx/paging/x1;

    .line 8
    invoke-virtual {v0, p1}, Landroidx/paging/x1;->c(Lkotlin/jvm/functions/Function1;)V

    .line 11
    return-void
.end method

.method public final o(Lkotlin/jvm/functions/Function0;)V
    .locals 1
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "listener"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/paging/o3;->f:Lh3/c;

    .line 8
    invoke-virtual {v0, p1}, Lh3/c;->add(Ljava/lang/Object;)Z

    .line 11
    return-void
.end method

.method public final p(Landroidx/paging/d3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .param p1    # Landroidx/paging/d3;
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
            "Landroidx/paging/d3<",
            "TT;>;",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/o3;->g:Landroidx/paging/d5;

    .line 3
    new-instance v2, Landroidx/paging/o3$b;

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-direct {v2, p0, p1, v1}, Landroidx/paging/o3$b;-><init>(Landroidx/paging/o3;Landroidx/paging/d3;Lkotlin/coroutines/Continuation;)V

    .line 9
    const/4 v4, 0x1

    .line 10
    const/4 v5, 0x0

    .line 11
    const/4 v1, 0x0

    .line 12
    move-object v3, p2

    .line 13
    invoke-static/range {v0 .. v5}, Landroidx/paging/d5;->c(Landroidx/paging/d5;ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 16
    move-result-object p1

    .line 17
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 19
    if-ne p1, p2, :cond_0

    .line 21
    return-object p1

    .line 22
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 24
    return-object p1
.end method

.method public final q(I)Ljava/lang/Object;
    .locals 3
    .param p1    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
        .end annotation
    .end param
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TT;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/o3;->j:Lkotlinx/coroutines/flow/i0;

    .line 3
    :cond_0
    invoke-interface {v0}, Lkotlinx/coroutines/flow/i0;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v1

    .line 7
    move-object v2, v1

    .line 8
    check-cast v2, Ljava/lang/Boolean;

    .line 10
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 15
    invoke-interface {v0, v1, v2}, Lkotlinx/coroutines/flow/i0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 21
    const/4 v0, 0x1

    .line 22
    iput-boolean v0, p0, Landroidx/paging/o3;->h:Z

    .line 24
    iput p1, p0, Landroidx/paging/o3;->i:I

    .line 26
    const/4 v0, 0x2

    .line 27
    sget-object v1, Landroidx/paging/t3;->a:Landroidx/paging/t3;

    .line 29
    invoke-virtual {v1, v0}, Landroidx/paging/t3;->a(I)Z

    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_1

    .line 35
    new-instance v0, Ljava/lang/StringBuilder;

    .line 37
    const-string v1, "Accessing item index["

    .line 39
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 42
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 45
    const/16 v1, 0x5d

    .line 47
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 50
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    move-result-object v0

    .line 54
    const-string v1, "message"

    .line 56
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    :cond_1
    iget-object v0, p0, Landroidx/paging/o3;->b:Landroidx/paging/t0;

    .line 61
    if-eqz v0, :cond_2

    .line 63
    iget-object v1, p0, Landroidx/paging/o3;->d:Landroidx/paging/m2;

    .line 65
    invoke-virtual {v1, p1}, Landroidx/paging/m2;->f(I)Landroidx/paging/k5$a;

    .line 68
    move-result-object v1

    .line 69
    invoke-interface {v0, v1}, Landroidx/paging/t0;->a(Landroidx/paging/k5;)V

    .line 72
    :cond_2
    iget-object v0, p0, Landroidx/paging/o3;->d:Landroidx/paging/m2;

    .line 74
    invoke-virtual {v0, p1}, Landroidx/paging/m2;->j(I)Ljava/lang/Object;

    .line 77
    move-result-object v1

    .line 78
    iget-object v2, p0, Landroidx/paging/o3;->j:Lkotlinx/coroutines/flow/i0;

    .line 80
    :cond_3
    invoke-interface {v2}, Lkotlinx/coroutines/flow/i0;->getValue()Ljava/lang/Object;

    .line 83
    move-result-object p1

    .line 84
    move-object v0, p1

    .line 85
    check-cast v0, Ljava/lang/Boolean;

    .line 87
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 90
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 92
    invoke-interface {v2, p1, v0}, Lkotlinx/coroutines/flow/i0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 95
    move-result p1

    .line 96
    if-eqz p1, :cond_3

    .line 98
    return-object v1
.end method

.method public final r()Lkotlinx/coroutines/flow/x0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlinx/coroutines/flow/x0<",
            "Landroidx/paging/t;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/o3;->k:Lkotlinx/coroutines/flow/x0;

    .line 3
    return-object v0
.end method

.method public final s()Lkotlinx/coroutines/flow/i;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlinx/coroutines/flow/i<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/o3;->l:Lkotlinx/coroutines/flow/h0;

    .line 3
    invoke-static {v0}, Lkotlinx/coroutines/flow/k;->k(Lkotlinx/coroutines/flow/h0;)Lkotlinx/coroutines/flow/m0;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final t()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/o3;->d:Landroidx/paging/m2;

    .line 3
    invoke-virtual {v0}, Landroidx/paging/m2;->m()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final u(I)Ljava/lang/Object;
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
        .end annotation
    .end param
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TT;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/o3;->d:Landroidx/paging/m2;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/paging/m2;->j(I)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public abstract w(Landroidx/paging/m3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .param p1    # Landroidx/paging/m3;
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
            "Landroidx/paging/m3<",
            "TT;>;",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end method

.method public final x()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x3

    .line 2
    sget-object v1, Landroidx/paging/t3;->a:Landroidx/paging/t3;

    .line 4
    invoke-virtual {v1, v0}, Landroidx/paging/t3;->a(I)Z

    .line 7
    iget-object v0, p0, Landroidx/paging/o3;->c:Landroidx/paging/i5;

    .line 9
    invoke-interface {v0}, Landroidx/paging/i5;->b()V

    .line 12
    return-void
.end method

.method public final y(Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/paging/t;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "listener"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/paging/o3;->e:Landroidx/paging/x1;

    .line 8
    invoke-virtual {v0, p1}, Landroidx/paging/x1;->g(Lkotlin/jvm/functions/Function1;)V

    .line 11
    return-void
.end method

.method public final z(Lkotlin/jvm/functions/Function0;)V
    .locals 1
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "listener"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/paging/o3;->f:Lh3/c;

    .line 8
    invoke-virtual {v0, p1}, Lh3/c;->remove(Ljava/lang/Object;)Z

    .line 11
    return-void
.end method
