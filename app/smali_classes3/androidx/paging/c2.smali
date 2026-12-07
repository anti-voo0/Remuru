.class public final Landroidx/paging/c2;
.super Ljava/lang/Object;
.source "PageFetcher.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/paging/c2$a;,
        Landroidx/paging/c2$b;,
        Landroidx/paging/c2$c;,
        Landroidx/paging/c2$d;,
        Landroidx/paging/c2$e;,
        Landroidx/paging/c2$f;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Key:",
        "Ljava/lang/Object;",
        "Value:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPageFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageFetcher.kt\nandroidx/paging/PageFetcher\n+ 2 PagingLogger.kt\nandroidx/paging/PagingLoggerKt\n*L\n1#1,397:1\n33#2,10:398\n*S KotlinDebug\n*F\n+ 1 PageFetcher.kt\nandroidx/paging/PageFetcher\n*L\n340#1:398,10\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0000\u0018\u0000*\u0008\u0008\u0000\u0010\u0002*\u00020\u0001*\u0008\u0008\u0001\u0010\u0003*\u00020\u00012\u00020\u0001:\u0005/+\')2B[\u0012(\u0010\u0007\u001a$\u0008\u0001\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00018\u0000\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0016\u0008\u0002\u0010\u000c\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011JI\u0010\u0019\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00010\u00180\u0017*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00122\u0006\u0010\u0014\u001a\u00020\u00132\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0015H\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ2\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00062\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0006H\u0082@\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001e\u00a2\u0006\u0004\u0008 \u0010!J\r\u0010\"\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\"\u0010\u0011J\u0019\u0010$\u001a\u00020\u000f2\n\u0008\u0002\u0010#\u001a\u0004\u0018\u00018\u0001\u00a2\u0006\u0004\u0008$\u0010%J\r\u0010&\u001a\u00020\u000f\u00a2\u0006\u0004\u0008&\u0010\u0011R6\u0010\u0007\u001a$\u0008\u0001\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\'\u0010(R\u0016\u0010\u0008\u001a\u0004\u0018\u00018\u00008\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008)\u0010*R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008+\u0010,R\u001a\u00101\u001a\u0008\u0012\u0004\u0012\u00020.0-8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008/\u00100R\u001a\u00103\u001a\u0008\u0012\u0004\u0012\u00020\u000f0-8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00082\u00100R#\u00109\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u0001040\u00178\u0006\u00a2\u0006\u000c\n\u0004\u00085\u00106\u001a\u0004\u00087\u00108\u00a8\u0006:"
    }
    d2 = {
        "Landroidx/paging/c2;",
        "",
        "Key",
        "Value",
        "Lkotlin/Function1;",
        "Lkotlin/coroutines/Continuation;",
        "Landroidx/paging/w3;",
        "pagingSourceFactory",
        "initialKey",
        "Landroidx/paging/c3;",
        "config",
        "Landroidx/paging/h4;",
        "remoteMediator",
        "<init>",
        "(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Landroidx/paging/c3;Landroidx/paging/h4;)V",
        "",
        "k",
        "()V",
        "Landroidx/paging/e2;",
        "Lkotlinx/coroutines/m2;",
        "job",
        "Landroidx/paging/u4;",
        "accessor",
        "Lkotlinx/coroutines/flow/i;",
        "Landroidx/paging/b2;",
        "j",
        "(Landroidx/paging/e2;Lkotlinx/coroutines/m2;Landroidx/paging/u4;)Lkotlinx/coroutines/flow/i;",
        "currentPagingSource",
        "h",
        "(Landroidx/paging/w3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroidx/paging/r1;",
        "loadType",
        "l",
        "(Landroidx/paging/r1;)V",
        "o",
        "item",
        "m",
        "(Ljava/lang/Object;)V",
        "p",
        "a",
        "Lkotlin/jvm/functions/Function1;",
        "b",
        "Ljava/lang/Object;",
        "c",
        "Landroidx/paging/c3;",
        "Landroidx/paging/w;",
        "Landroidx/paging/c2$b;",
        "d",
        "Landroidx/paging/w;",
        "loadRequests",
        "e",
        "retryEvents",
        "Landroidx/paging/d3;",
        "f",
        "Lkotlinx/coroutines/flow/i;",
        "i",
        "()Lkotlinx/coroutines/flow/i;",
        "flow",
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
        "SMAP\nPageFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageFetcher.kt\nandroidx/paging/PageFetcher\n+ 2 PagingLogger.kt\nandroidx/paging/PagingLoggerKt\n*L\n1#1,397:1\n33#2,10:398\n*S KotlinDebug\n*F\n+ 1 PageFetcher.kt\nandroidx/paging/PageFetcher\n*L\n340#1:398,10\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/paging/w3<",
            "TKey;TValue;>;>;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TKey;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private final c:Landroidx/paging/c3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/paging/w;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/w<",
            "Landroidx/paging/c2$b;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Landroidx/paging/w;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/w<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Lkotlinx/coroutines/flow/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/i<",
            "Landroidx/paging/d3<",
            "TValue;>;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Landroidx/paging/c3;Landroidx/paging/h4;)V
    .locals 1
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/paging/c3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/paging/h4;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/paging/w3<",
            "TKey;TValue;>;>;+",
            "Ljava/lang/Object;",
            ">;TKey;",
            "Landroidx/paging/c3;",
            "Landroidx/paging/h4<",
            "TKey;TValue;>;)V"
        }
    .end annotation

    .prologue
    const-string v0, "pagingSourceFactory"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "config"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/paging/c2;->a:Lkotlin/jvm/functions/Function1;

    .line 3
    iput-object p2, p0, Landroidx/paging/c2;->b:Ljava/lang/Object;

    .line 4
    iput-object p3, p0, Landroidx/paging/c2;->c:Landroidx/paging/c3;

    .line 5
    new-instance p1, Landroidx/paging/w;

    const/4 p2, 0x0

    const/4 p3, 0x1

    invoke-direct {p1, p2, p3, p2}, Landroidx/paging/w;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-object p1, p0, Landroidx/paging/c2;->d:Landroidx/paging/w;

    .line 6
    new-instance p1, Landroidx/paging/w;

    invoke-direct {p1, p2, p3, p2}, Landroidx/paging/w;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-object p1, p0, Landroidx/paging/c2;->e:Landroidx/paging/w;

    .line 7
    new-instance p1, Landroidx/paging/c2$g;

    invoke-direct {p1, p4, p0, p2}, Landroidx/paging/c2$g;-><init>(Landroidx/paging/h4;Landroidx/paging/c2;Lkotlin/coroutines/Continuation;)V

    invoke-static {p1}, Landroidx/paging/a5;->a(Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/i;

    move-result-object p1

    iput-object p1, p0, Landroidx/paging/c2;->f:Lkotlinx/coroutines/flow/i;

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Landroidx/paging/c3;Landroidx/paging/h4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_0

    const/4 p4, 0x0

    .line 8
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/paging/c2;-><init>(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Landroidx/paging/c3;Landroidx/paging/h4;)V

    return-void
.end method

.method public static final synthetic a(Landroidx/paging/c2;Landroidx/paging/w3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/paging/c2;->h(Landroidx/paging/w3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic b(Landroidx/paging/c2;)Landroidx/paging/c3;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/paging/c2;->c:Landroidx/paging/c3;

    .line 3
    return-object p0
.end method

.method public static final synthetic c(Landroidx/paging/c2;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/paging/c2;->b:Ljava/lang/Object;

    .line 3
    return-object p0
.end method

.method public static final synthetic d(Landroidx/paging/c2;)Landroidx/paging/w;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/paging/c2;->d:Landroidx/paging/w;

    .line 3
    return-object p0
.end method

.method public static final synthetic e(Landroidx/paging/c2;)Landroidx/paging/w;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/paging/c2;->e:Landroidx/paging/w;

    .line 3
    return-object p0
.end method

.method public static final synthetic f(Landroidx/paging/c2;Landroidx/paging/e2;Lkotlinx/coroutines/m2;Landroidx/paging/u4;)Lkotlinx/coroutines/flow/i;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/paging/c2;->j(Landroidx/paging/e2;Lkotlinx/coroutines/m2;Landroidx/paging/u4;)Lkotlinx/coroutines/flow/i;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic g(Landroidx/paging/c2;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/paging/c2;->k()V

    .line 4
    return-void
.end method

.method private final h(Landroidx/paging/w3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/w3<",
            "TKey;TValue;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/paging/w3<",
            "TKey;TValue;>;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p2, Landroidx/paging/c2$h;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Landroidx/paging/c2$h;

    .line 8
    iget v1, v0, Landroidx/paging/c2$h;->d:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/paging/c2$h;->d:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/paging/c2$h;

    .line 22
    invoke-direct {v0, p0, p2}, Landroidx/paging/c2$h;-><init>(Landroidx/paging/c2;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p2, v0, Landroidx/paging/c2$h;->b:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/paging/c2$h;->d:I

    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 34
    if-ne v2, v3, :cond_1

    .line 36
    iget-object p1, v0, Landroidx/paging/c2$h;->a:Ljava/lang/Object;

    .line 38
    check-cast p1, Landroidx/paging/w3;

    .line 40
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 43
    goto :goto_1

    .line 44
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 46
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    throw p1

    .line 52
    :cond_2
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 55
    iget-object p2, p0, Landroidx/paging/c2;->a:Lkotlin/jvm/functions/Function1;

    .line 57
    iput-object p1, v0, Landroidx/paging/c2$h;->a:Ljava/lang/Object;

    .line 59
    iput v3, v0, Landroidx/paging/c2$h;->d:I

    .line 61
    invoke-interface {p2, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    move-result-object p2

    .line 65
    if-ne p2, v1, :cond_3

    .line 67
    return-object v1

    .line 68
    :cond_3
    :goto_1
    check-cast p2, Landroidx/paging/w3;

    .line 70
    instance-of v0, p2, Landroidx/paging/v;

    .line 72
    if-eqz v0, :cond_4

    .line 74
    move-object v0, p2

    .line 75
    check-cast v0, Landroidx/paging/v;

    .line 77
    iget-object v1, p0, Landroidx/paging/c2;->c:Landroidx/paging/c3;

    .line 79
    iget v1, v1, Landroidx/paging/c3;->a:I

    .line 81
    invoke-interface {v0, v1}, Landroidx/paging/v;->a(I)V

    .line 84
    :cond_4
    if-eq p2, p1, :cond_8

    .line 86
    new-instance v0, Landroidx/paging/c2$i;

    .line 88
    invoke-direct {v0, p0}, Landroidx/paging/c2$i;-><init>(Ljava/lang/Object;)V

    .line 91
    invoke-virtual {p2, v0}, Landroidx/paging/w3;->k(Lkotlin/jvm/functions/Function0;)V

    .line 94
    if-eqz p1, :cond_5

    .line 96
    new-instance v0, Landroidx/paging/c2$j;

    .line 98
    invoke-direct {v0, p0}, Landroidx/paging/c2$j;-><init>(Ljava/lang/Object;)V

    .line 101
    invoke-virtual {p1, v0}, Landroidx/paging/w3;->l(Lkotlin/jvm/functions/Function0;)V

    .line 104
    :cond_5
    if-eqz p1, :cond_6

    .line 106
    invoke-virtual {p1}, Landroidx/paging/w3;->h()V

    .line 109
    :cond_6
    const/4 p1, 0x3

    .line 110
    sget-object v0, Landroidx/paging/t3;->a:Landroidx/paging/t3;

    .line 112
    invoke-virtual {v0, p1}, Landroidx/paging/t3;->a(I)Z

    .line 115
    move-result p1

    .line 116
    if-eqz p1, :cond_7

    .line 118
    new-instance p1, Ljava/lang/StringBuilder;

    .line 120
    const-string v0, "Generated new PagingSource "

    .line 122
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 125
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 128
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 131
    move-result-object p1

    .line 132
    const-string v0, "message"

    .line 134
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 137
    :cond_7
    return-object p2

    .line 138
    :cond_8
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 140
    const-string p2, "An instance of PagingSource was re-used when Pager expected to create a new\ninstance. Ensure that the pagingSourceFactory passed to Pager always returns a\nnew instance of PagingSource."

    .line 142
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 145
    throw p1
.end method

.method private final j(Landroidx/paging/e2;Lkotlinx/coroutines/m2;Landroidx/paging/u4;)Lkotlinx/coroutines/flow/i;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/e2<",
            "TKey;TValue;>;",
            "Lkotlinx/coroutines/m2;",
            "Landroidx/paging/u4<",
            "TKey;TValue;>;)",
            "Lkotlinx/coroutines/flow/i<",
            "Landroidx/paging/b2<",
            "TValue;>;>;"
        }
    .end annotation

    .prologue
    .line 1
    if-nez p3, :cond_0

    .line 3
    invoke-virtual {p1}, Landroidx/paging/e2;->z()Lkotlinx/coroutines/flow/i;

    .line 6
    move-result-object p1

    .line 7
    return-object p1

    .line 8
    :cond_0
    new-instance v0, Landroidx/paging/z1;

    .line 10
    invoke-direct {v0}, Landroidx/paging/z1;-><init>()V

    .line 13
    new-instance v1, Landroidx/paging/c2$k;

    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-direct {v1, p3, p1, v0, v2}, Landroidx/paging/c2$k;-><init>(Landroidx/paging/u4;Landroidx/paging/e2;Landroidx/paging/z1;Lkotlin/coroutines/Continuation;)V

    .line 19
    invoke-static {p2, v1}, Landroidx/paging/q;->a(Lkotlinx/coroutines/m2;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/i;

    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method

.method private final k()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/c2;->d:Landroidx/paging/w;

    .line 3
    new-instance v1, Landroidx/paging/c2$b$c;

    .line 5
    const/4 v2, 0x0

    .line 6
    sget-object v3, Landroidx/paging/c2$e$b;->a:Landroidx/paging/c2$e$b;

    .line 8
    invoke-direct {v1, v2, v3}, Landroidx/paging/c2$b$c;-><init>(ZLandroidx/paging/c2$e;)V

    .line 11
    invoke-virtual {v0, v1}, Landroidx/paging/w;->b(Ljava/lang/Object;)V

    .line 14
    return-void
.end method

.method public static synthetic n(Landroidx/paging/c2;Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 3
    if-eqz p2, :cond_0

    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/paging/c2;->m(Ljava/lang/Object;)V

    .line 9
    return-void
.end method


# virtual methods
.method public final i()Lkotlinx/coroutines/flow/i;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlinx/coroutines/flow/i<",
            "Landroidx/paging/d3<",
            "TValue;>;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/c2;->f:Lkotlinx/coroutines/flow/i;

    .line 3
    return-object v0
.end method

.method public final l(Landroidx/paging/r1;)V
    .locals 1
    .param p1    # Landroidx/paging/r1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "loadType"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    sget-object v0, Landroidx/paging/c2$f;->a:[I

    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 11
    move-result p1

    .line 12
    aget p1, v0, p1

    .line 14
    const/4 v0, 0x1

    .line 15
    if-eq p1, v0, :cond_2

    .line 17
    const/4 v0, 0x2

    .line 18
    if-eq p1, v0, :cond_1

    .line 20
    const/4 v0, 0x3

    .line 21
    if-eq p1, v0, :cond_0

    .line 23
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 25
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 28
    throw p1

    .line 29
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 31
    const-string v0, "Load only applies to APPEND or PREPEND"

    .line 33
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 36
    throw p1

    .line 37
    :cond_1
    sget-object p1, Landroidx/paging/c2$b$b;->b:Landroidx/paging/c2$b$b;

    .line 39
    goto :goto_0

    .line 40
    :cond_2
    sget-object p1, Landroidx/paging/c2$b$a;->b:Landroidx/paging/c2$b$a;

    .line 42
    :goto_0
    iget-object v0, p0, Landroidx/paging/c2;->d:Landroidx/paging/w;

    .line 44
    invoke-virtual {v0, p1}, Landroidx/paging/w;->b(Ljava/lang/Object;)V

    .line 47
    return-void
.end method

.method public final m(Ljava/lang/Object;)V
    .locals 3
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TValue;)V"
        }
    .end annotation

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    sget-object p1, Landroidx/paging/c2$e$b;->a:Landroidx/paging/c2$e$b;

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    new-instance v0, Landroidx/paging/c2$e$d;

    .line 8
    invoke-direct {v0, p1}, Landroidx/paging/c2$e$d;-><init>(Ljava/lang/Object;)V

    .line 11
    move-object p1, v0

    .line 12
    :goto_0
    iget-object v0, p0, Landroidx/paging/c2;->d:Landroidx/paging/w;

    .line 14
    new-instance v1, Landroidx/paging/c2$b$c;

    .line 16
    const/4 v2, 0x1

    .line 17
    invoke-direct {v1, v2, p1}, Landroidx/paging/c2$b$c;-><init>(ZLandroidx/paging/c2$e;)V

    .line 20
    invoke-virtual {v0, v1}, Landroidx/paging/w;->b(Ljava/lang/Object;)V

    .line 23
    return-void
.end method

.method public final o()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/c2;->d:Landroidx/paging/w;

    .line 3
    new-instance v1, Landroidx/paging/c2$b$c;

    .line 5
    const/4 v2, 0x1

    .line 6
    sget-object v3, Landroidx/paging/c2$e$a;->a:Landroidx/paging/c2$e$a;

    .line 8
    invoke-direct {v1, v2, v3}, Landroidx/paging/c2$b$c;-><init>(ZLandroidx/paging/c2$e;)V

    .line 11
    invoke-virtual {v0, v1}, Landroidx/paging/w;->b(Ljava/lang/Object;)V

    .line 14
    return-void
.end method

.method public final p()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/c2;->e:Landroidx/paging/w;

    .line 3
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 5
    invoke-virtual {v0, v1}, Landroidx/paging/w;->b(Ljava/lang/Object;)V

    .line 8
    return-void
.end method
