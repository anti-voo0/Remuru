.class public final Lcoil3/network/m;
.super Ljava/lang/Object;
.source "NetworkFetcher.kt"

# interfaces
.implements Lcoil3/fetch/j;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcoil3/network/m$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nNetworkFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkFetcher.kt\ncoil3/network/NetworkFetcher\n+ 2 FileSystem.kt\nokio/FileSystem\n+ 3 Okio.kt\nokio/Okio__OkioKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,291:1\n80#2:292\n165#2:293\n81#2:294\n82#2:299\n67#2:330\n68#2:335\n52#3,4:295\n60#3,10:300\n56#3,18:310\n66#3:329\n52#3,4:331\n60#3,10:336\n56#3,3:346\n71#3,3:349\n1#4:328\n*S KotlinDebug\n*F\n+ 1 NetworkFetcher.kt\ncoil3/network/NetworkFetcher\n*L\n150#1:292\n150#1:293\n150#1:294\n150#1:299\n224#1:330\n224#1:335\n150#1:295,4\n150#1:300,10\n150#1:310,18\n224#1:329\n224#1:331,4\n224#1:336,10\n224#1:346,3\n224#1:349,3\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001:\u00012BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006\u0012\u000c\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0006\u0012\u0006\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J6\u0010\u001a\u001a\u0004\u0018\u00010\u00112\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u00112\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0015H\u0082@\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0017H\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJB\u0010$\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010\u001e2\u0006\u0010\u001f\u001a\u00020\u00172\"\u0010#\u001a\u001e\u0008\u0001\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000!\u0012\u0006\u0012\u0004\u0018\u00010\"0 H\u0082@\u00a2\u0006\u0004\u0008$\u0010%J\u0015\u0010&\u001a\u0004\u0018\u00010\u0015*\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008&\u0010\'J\u0013\u0010)\u001a\u00020(*\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008)\u0010*J\u0014\u0010,\u001a\u00020(*\u00020+H\u0082@\u00a2\u0006\u0004\u0008,\u0010-J\u0013\u0010/\u001a\u00020(*\u00020.H\u0002\u00a2\u0006\u0004\u0008/\u00100J\u0010\u00102\u001a\u000201H\u0096@\u00a2\u0006\u0004\u00082\u00103J#\u00105\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0008\u00104\u001a\u0004\u0018\u00010\u0002H\u0007\u00a2\u0006\u0004\u00085\u00106R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00082\u00107R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00088\u00109R\u001a\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008:\u0010;R\u001c\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008<\u0010;R\u001a\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008=\u0010;R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008>\u0010?R\u0014\u0010B\u001a\u00020\u00028BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008@\u0010AR\u0014\u0010F\u001a\u00020C8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008D\u0010E\u00a8\u0006G"
    }
    d2 = {
        "Lcoil3/network/m;",
        "Lcoil3/fetch/j;",
        "",
        "url",
        "Lcoil3/request/p;",
        "options",
        "Lkotlin/Lazy;",
        "Lcoil3/network/i;",
        "networkClient",
        "Lcoil3/disk/a;",
        "diskCache",
        "Lcoil3/network/c;",
        "cacheStrategy",
        "Lcoil3/network/ConnectivityChecker;",
        "connectivityChecker",
        "<init>",
        "(Ljava/lang/String;Lcoil3/request/p;Lkotlin/Lazy;Lkotlin/Lazy;Lkotlin/Lazy;Lcoil3/network/ConnectivityChecker;)V",
        "Lcoil3/disk/a$c;",
        "n",
        "()Lcoil3/disk/a$c;",
        "snapshot",
        "Lcoil3/network/q;",
        "cacheResponse",
        "Lcoil3/network/o;",
        "networkRequest",
        "networkResponse",
        "s",
        "(Lcoil3/disk/a$c;Lcoil3/network/q;Lcoil3/network/o;Lcoil3/network/q;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "m",
        "()Lcoil3/network/o;",
        "T",
        "request",
        "Lkotlin/Function2;",
        "Lkotlin/coroutines/Continuation;",
        "",
        "block",
        "i",
        "(Lcoil3/network/o;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "r",
        "(Lcoil3/disk/a$c;)Lcoil3/network/q;",
        "Lcoil3/decode/u;",
        "o",
        "(Lcoil3/disk/a$c;)Lcoil3/decode/u;",
        "Lcoil3/network/r;",
        "q",
        "(Lcoil3/network/r;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lokio/l;",
        "p",
        "(Lokio/l;)Lcoil3/decode/u;",
        "Lcoil3/fetch/i;",
        "a",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "contentType",
        "l",
        "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;",
        "Ljava/lang/String;",
        "b",
        "Lcoil3/request/p;",
        "c",
        "Lkotlin/Lazy;",
        "d",
        "e",
        "f",
        "Lcoil3/network/ConnectivityChecker;",
        "j",
        "()Ljava/lang/String;",
        "diskCacheKey",
        "Lokio/v;",
        "k",
        "()Lokio/v;",
        "fileSystem",
        "coil-network-core_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nNetworkFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkFetcher.kt\ncoil3/network/NetworkFetcher\n+ 2 FileSystem.kt\nokio/FileSystem\n+ 3 Okio.kt\nokio/Okio__OkioKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,291:1\n80#2:292\n165#2:293\n81#2:294\n82#2:299\n67#2:330\n68#2:335\n52#3,4:295\n60#3,10:300\n56#3,18:310\n66#3:329\n52#3,4:331\n60#3,10:336\n56#3,3:346\n71#3,3:349\n1#4:328\n*S KotlinDebug\n*F\n+ 1 NetworkFetcher.kt\ncoil3/network/NetworkFetcher\n*L\n150#1:292\n150#1:293\n150#1:294\n150#1:299\n224#1:330\n224#1:335\n150#1:295,4\n150#1:300,10\n150#1:310,18\n224#1:329\n224#1:331,4\n224#1:336,10\n224#1:346,3\n224#1:349,3\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Lcoil3/request/p;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Lkotlin/Lazy;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/Lazy<",
            "Lcoil3/network/i;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Lkotlin/Lazy;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/Lazy<",
            "Lcoil3/disk/a;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Lkotlin/Lazy;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/Lazy<",
            "Lcoil3/network/c;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Lcoil3/network/ConnectivityChecker;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcoil3/request/p;Lkotlin/Lazy;Lkotlin/Lazy;Lkotlin/Lazy;Lcoil3/network/ConnectivityChecker;)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lcoil3/request/p;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/Lazy;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/Lazy;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lkotlin/Lazy;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Lcoil3/network/ConnectivityChecker;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcoil3/request/p;",
            "Lkotlin/Lazy<",
            "+",
            "Lcoil3/network/i;",
            ">;",
            "Lkotlin/Lazy<",
            "+",
            "Lcoil3/disk/a;",
            ">;",
            "Lkotlin/Lazy<",
            "+",
            "Lcoil3/network/c;",
            ">;",
            "Lcoil3/network/ConnectivityChecker;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcoil3/network/m;->a:Ljava/lang/String;

    .line 6
    iput-object p2, p0, Lcoil3/network/m;->b:Lcoil3/request/p;

    .line 8
    iput-object p3, p0, Lcoil3/network/m;->c:Lkotlin/Lazy;

    .line 10
    iput-object p4, p0, Lcoil3/network/m;->d:Lkotlin/Lazy;

    .line 12
    iput-object p5, p0, Lcoil3/network/m;->e:Lkotlin/Lazy;

    .line 14
    iput-object p6, p0, Lcoil3/network/m;->f:Lcoil3/network/ConnectivityChecker;

    .line 16
    return-void
.end method

.method public static final synthetic b(Lcoil3/network/m;Lcoil3/network/o;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcoil3/network/m;->i(Lcoil3/network/o;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic c(Lcoil3/network/m;)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcoil3/network/m;->a:Ljava/lang/String;

    .line 3
    return-object p0
.end method

.method public static final synthetic d(Lcoil3/network/m;Lcoil3/disk/a$c;)Lcoil3/decode/u;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcoil3/network/m;->o(Lcoil3/disk/a$c;)Lcoil3/decode/u;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic e(Lcoil3/network/m;Lokio/l;)Lcoil3/decode/u;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcoil3/network/m;->p(Lokio/l;)Lcoil3/decode/u;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic f(Lcoil3/network/m;Lcoil3/network/r;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lcoil3/network/m;->q(Lcoil3/network/r;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic g(Lcoil3/network/m;Lcoil3/disk/a$c;)Lcoil3/network/q;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcoil3/network/m;->r(Lcoil3/disk/a$c;)Lcoil3/network/q;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic h(Lcoil3/network/m;Lcoil3/disk/a$c;Lcoil3/network/q;Lcoil3/network/o;Lcoil3/network/q;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p5}, Lcoil3/network/m;->s(Lcoil3/disk/a$c;Lcoil3/network/q;Lcoil3/network/o;Lcoil3/network/q;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final i(Lcoil3/network/o;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcoil3/network/o;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Lcoil3/network/q;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-TT;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-TT;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcoil3/network/m;->b:Lcoil3/request/p;

    .line 3
    invoke-virtual {v0}, Lcoil3/request/p;->i()Lcoil3/request/c;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcoil3/request/c;->c()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-static {}, Lcoil3/network/internal/f;->a()V

    .line 16
    :cond_0
    iget-object v0, p0, Lcoil3/network/m;->c:Lkotlin/Lazy;

    .line 18
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Lcoil3/network/i;

    .line 24
    new-instance v1, Lcoil3/network/m$b;

    .line 26
    const/4 v2, 0x0

    .line 27
    invoke-direct {v1, p2, v2}, Lcoil3/network/m$b;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)V

    .line 30
    invoke-interface {v0, p1, v1, p3}, Lcoil3/network/i;->a(Lcoil3/network/o;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 33
    move-result-object p1

    .line 34
    return-object p1
.end method

.method private final j()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcoil3/network/m;->b:Lcoil3/request/p;

    .line 3
    invoke-virtual {v0}, Lcoil3/request/p;->d()Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iget-object v0, p0, Lcoil3/network/m;->a:Ljava/lang/String;

    .line 11
    :cond_0
    return-object v0
.end method

.method private final k()Lokio/v;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcoil3/network/m;->d:Lkotlin/Lazy;

    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcoil3/disk/a;

    .line 9
    if-eqz v0, :cond_1

    .line 11
    invoke-interface {v0}, Lcoil3/disk/a;->X()Lokio/v;

    .line 14
    move-result-object v0

    .line 15
    if-nez v0, :cond_0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    return-object v0

    .line 19
    :cond_1
    :goto_0
    iget-object v0, p0, Lcoil3/network/m;->b:Lcoil3/request/p;

    .line 21
    invoke-virtual {v0}, Lcoil3/request/p;->g()Lokio/v;

    .line 24
    move-result-object v0

    .line 25
    return-object v0
.end method

.method private final m()Lcoil3/network/o;
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Lcoil3/network/m;->b:Lcoil3/request/p;

    .line 3
    invoke-static {v0}, Lcoil3/network/h;->f(Lcoil3/request/p;)Lcoil3/network/n;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    new-instance v1, Lcoil3/network/n$a;

    .line 12
    invoke-direct {v1, v0}, Lcoil3/network/n$a;-><init>(Lcoil3/network/n;)V

    .line 15
    iget-object v0, p0, Lcoil3/network/m;->b:Lcoil3/request/p;

    .line 17
    invoke-virtual {v0}, Lcoil3/request/p;->e()Lcoil3/request/c;

    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Lcoil3/request/c;->c()Z

    .line 24
    move-result v0

    .line 25
    iget-object v2, p0, Lcoil3/network/m;->b:Lcoil3/request/p;

    .line 27
    invoke-virtual {v2}, Lcoil3/request/p;->i()Lcoil3/request/c;

    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v2}, Lcoil3/request/c;->c()Z

    .line 34
    move-result v2

    .line 35
    if-eqz v2, :cond_0

    .line 37
    iget-object v2, p0, Lcoil3/network/m;->f:Lcoil3/network/ConnectivityChecker;

    .line 39
    invoke-interface {v2}, Lcoil3/network/ConnectivityChecker;->a()Z

    .line 42
    move-result v2

    .line 43
    if-eqz v2, :cond_0

    .line 45
    const/4 v2, 0x1

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    const/4 v2, 0x0

    .line 48
    :goto_0
    const-string v3, "Cache-Control"

    .line 50
    if-nez v2, :cond_1

    .line 52
    if-eqz v0, :cond_1

    .line 54
    const-string v0, "only-if-cached, max-stale=2147483647"

    .line 56
    invoke-virtual {v1, v3, v0}, Lcoil3/network/n$a;->c(Ljava/lang/String;Ljava/lang/String;)Lcoil3/network/n$a;

    .line 59
    goto :goto_1

    .line 60
    :cond_1
    if-eqz v2, :cond_3

    .line 62
    if-nez v0, :cond_3

    .line 64
    iget-object v0, p0, Lcoil3/network/m;->b:Lcoil3/request/p;

    .line 66
    invoke-virtual {v0}, Lcoil3/request/p;->e()Lcoil3/request/c;

    .line 69
    move-result-object v0

    .line 70
    invoke-virtual {v0}, Lcoil3/request/c;->d()Z

    .line 73
    move-result v0

    .line 74
    if-eqz v0, :cond_2

    .line 76
    const-string v0, "no-cache"

    .line 78
    invoke-virtual {v1, v3, v0}, Lcoil3/network/n$a;->c(Ljava/lang/String;Ljava/lang/String;)Lcoil3/network/n$a;

    .line 81
    goto :goto_1

    .line 82
    :cond_2
    const-string v0, "no-cache, no-store"

    .line 84
    invoke-virtual {v1, v3, v0}, Lcoil3/network/n$a;->c(Ljava/lang/String;Ljava/lang/String;)Lcoil3/network/n$a;

    .line 87
    goto :goto_1

    .line 88
    :cond_3
    if-nez v2, :cond_4

    .line 90
    if-nez v0, :cond_4

    .line 92
    const-string v0, "no-cache, only-if-cached"

    .line 94
    invoke-virtual {v1, v3, v0}, Lcoil3/network/n$a;->c(Ljava/lang/String;Ljava/lang/String;)Lcoil3/network/n$a;

    .line 97
    :cond_4
    :goto_1
    new-instance v0, Lcoil3/network/o;

    .line 99
    iget-object v2, p0, Lcoil3/network/m;->a:Ljava/lang/String;

    .line 101
    iget-object v3, p0, Lcoil3/network/m;->b:Lcoil3/request/p;

    .line 103
    invoke-static {v3}, Lcoil3/network/h;->i(Lcoil3/request/p;)Ljava/lang/String;

    .line 106
    move-result-object v3

    .line 107
    invoke-virtual {v1}, Lcoil3/network/n$a;->b()Lcoil3/network/n;

    .line 110
    move-result-object v1

    .line 111
    iget-object v4, p0, Lcoil3/network/m;->b:Lcoil3/request/p;

    .line 113
    invoke-static {v4}, Lcoil3/network/h;->c(Lcoil3/request/p;)Lcoil3/network/p;

    .line 116
    move-result-object v4

    .line 117
    invoke-direct {v0, v2, v3, v1, v4}, Lcoil3/network/o;-><init>(Ljava/lang/String;Ljava/lang/String;Lcoil3/network/n;Lcoil3/network/p;)V

    .line 120
    return-object v0
.end method

.method private final n()Lcoil3/disk/a$c;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcoil3/network/m;->b:Lcoil3/request/p;

    .line 3
    invoke-virtual {v0}, Lcoil3/request/p;->e()Lcoil3/request/c;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcoil3/request/c;->c()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    iget-object v0, p0, Lcoil3/network/m;->d:Lkotlin/Lazy;

    .line 15
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lcoil3/disk/a;

    .line 21
    if-eqz v0, :cond_0

    .line 23
    invoke-direct {p0}, Lcoil3/network/m;->j()Ljava/lang/String;

    .line 26
    move-result-object v1

    .line 27
    invoke-interface {v0, v1}, Lcoil3/disk/a;->d(Ljava/lang/String;)Lcoil3/disk/a$c;

    .line 30
    move-result-object v0

    .line 31
    return-object v0

    .line 32
    :cond_0
    const/4 v0, 0x0

    .line 33
    return-object v0
.end method

.method private final o(Lcoil3/disk/a$c;)Lcoil3/decode/u;
    .locals 7

    .prologue
    .line 1
    invoke-interface {p1}, Lcoil3/disk/a$c;->getData()Lokio/s0;

    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0}, Lcoil3/network/m;->k()Lokio/v;

    .line 8
    move-result-object v1

    .line 9
    invoke-direct {p0}, Lcoil3/network/m;->j()Ljava/lang/String;

    .line 12
    move-result-object v2

    .line 13
    const/16 v5, 0x10

    .line 15
    const/4 v6, 0x0

    .line 16
    const/4 v4, 0x0

    .line 17
    move-object v3, p1

    .line 18
    invoke-static/range {v0 .. v6}, Lcoil3/decode/v;->d(Lokio/s0;Lokio/v;Ljava/lang/String;Ljava/lang/AutoCloseable;Lcoil3/decode/u$a;ILjava/lang/Object;)Lcoil3/decode/u;

    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method private final p(Lokio/l;)Lcoil3/decode/u;
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Lcoil3/network/m;->k()Lokio/v;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x4

    .line 7
    invoke-static {p1, v0, v1, v2, v1}, Lcoil3/decode/v;->c(Lokio/n;Lokio/v;Lcoil3/decode/u$a;ILjava/lang/Object;)Lcoil3/decode/u;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method private final q(Lcoil3/network/r;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcoil3/network/r;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcoil3/decode/u;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p2, Lcoil3/network/m$f;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcoil3/network/m$f;

    .line 8
    iget v1, v0, Lcoil3/network/m$f;->e:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcoil3/network/m$f;->e:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcoil3/network/m$f;

    .line 22
    invoke-direct {v0, p0, p2}, Lcoil3/network/m$f;-><init>(Lcoil3/network/m;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p2, v0, Lcoil3/network/m$f;->c:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Lcoil3/network/m$f;->e:I

    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 34
    if-ne v2, v3, :cond_1

    .line 36
    iget-object p1, v0, Lcoil3/network/m$f;->b:Ljava/lang/Object;

    .line 38
    check-cast p1, Lokio/l;

    .line 40
    iget-object v0, v0, Lcoil3/network/m$f;->a:Ljava/lang/Object;

    .line 42
    check-cast v0, Lcoil3/network/m;

    .line 44
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 47
    goto :goto_1

    .line 48
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 50
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 55
    throw p1

    .line 56
    :cond_2
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 59
    new-instance p2, Lokio/l;

    .line 61
    invoke-direct {p2}, Lokio/l;-><init>()V

    .line 64
    iput-object p0, v0, Lcoil3/network/m$f;->a:Ljava/lang/Object;

    .line 66
    iput-object p2, v0, Lcoil3/network/m$f;->b:Ljava/lang/Object;

    .line 68
    iput v3, v0, Lcoil3/network/m$f;->e:I

    .line 70
    invoke-interface {p1, p2, v0}, Lcoil3/network/r;->E(Lokio/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 73
    move-result-object p1

    .line 74
    if-ne p1, v1, :cond_3

    .line 76
    return-object v1

    .line 77
    :cond_3
    move-object v0, p0

    .line 78
    move-object p1, p2

    .line 79
    :goto_1
    invoke-direct {v0, p1}, Lcoil3/network/m;->p(Lokio/l;)Lcoil3/decode/u;

    .line 82
    move-result-object p1

    .line 83
    return-object p1
.end method

.method private final r(Lcoil3/disk/a$c;)Lcoil3/network/q;
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-direct {p0}, Lcoil3/network/m;->k()Lokio/v;

    .line 5
    move-result-object v1

    .line 6
    invoke-interface {p1}, Lcoil3/disk/a$c;->getMetadata()Lokio/s0;

    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {v1, p1}, Lokio/v;->M(Lokio/s0;)Lokio/c1;

    .line 13
    move-result-object p1

    .line 14
    invoke-static {p1}, Lokio/m0;->e(Lokio/c1;)Lokio/n;

    .line 17
    move-result-object p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    :try_start_1
    sget-object v1, Lcoil3/network/b;->a:Lcoil3/network/b;

    .line 20
    invoke-virtual {v1, p1}, Lcoil3/network/b;->a(Lokio/n;)Lcoil3/network/q;

    .line 23
    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 24
    :try_start_2
    check-cast p1, Lokio/w0;

    .line 26
    invoke-virtual {p1}, Lokio/w0;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 29
    move-object p1, v0

    .line 30
    goto :goto_1

    .line 31
    :catchall_0
    move-exception p1

    .line 32
    goto :goto_1

    .line 33
    :catchall_1
    move-exception v1

    .line 34
    :try_start_3
    check-cast p1, Lokio/w0;

    .line 36
    invoke-virtual {p1}, Lokio/w0;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 39
    goto :goto_0

    .line 40
    :catchall_2
    move-exception p1

    .line 41
    :try_start_4
    invoke-static {v1, p1}, Lkotlin/ExceptionsKt;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 44
    :goto_0
    move-object p1, v1

    .line 45
    move-object v1, v0

    .line 46
    :goto_1
    if-nez p1, :cond_0

    .line 48
    return-object v1

    .line 49
    :cond_0
    throw p1
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0

    .line 50
    :catch_0
    return-object v0
.end method

.method private final s(Lcoil3/disk/a$c;Lcoil3/network/q;Lcoil3/network/o;Lcoil3/network/q;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcoil3/disk/a$c;",
            "Lcoil3/network/q;",
            "Lcoil3/network/o;",
            "Lcoil3/network/q;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcoil3/disk/a$c;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p5

    .line 3
    instance-of v1, v0, Lcoil3/network/m$g;

    .line 5
    if-eqz v1, :cond_0

    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, Lcoil3/network/m$g;

    .line 10
    iget v2, v1, Lcoil3/network/m$g;->f:I

    .line 12
    const/high16 v3, -0x80000000

    .line 14
    and-int v4, v2, v3

    .line 16
    if-eqz v4, :cond_0

    .line 18
    sub-int/2addr v2, v3

    .line 19
    iput v2, v1, Lcoil3/network/m$g;->f:I

    .line 21
    :goto_0
    move-object v7, v1

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    new-instance v1, Lcoil3/network/m$g;

    .line 25
    invoke-direct {v1, p0, v0}, Lcoil3/network/m$g;-><init>(Lcoil3/network/m;Lkotlin/coroutines/Continuation;)V

    .line 28
    goto :goto_0

    .line 29
    :goto_1
    iget-object v0, v7, Lcoil3/network/m$g;->d:Ljava/lang/Object;

    .line 31
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 33
    iget v2, v7, Lcoil3/network/m$g;->f:I

    .line 35
    const/4 v8, 0x2

    .line 36
    const/4 v3, 0x1

    .line 37
    const/4 v9, 0x0

    .line 38
    if-eqz v2, :cond_3

    .line 40
    if-eq v2, v3, :cond_2

    .line 42
    if-ne v2, v8, :cond_1

    .line 44
    iget-object p1, v7, Lcoil3/network/m$g;->c:Ljava/lang/Object;

    .line 46
    check-cast p1, Lcoil3/disk/a$b;

    .line 48
    iget-object p2, v7, Lcoil3/network/m$g;->b:Ljava/lang/Object;

    .line 50
    check-cast p2, Lcoil3/network/q;

    .line 52
    iget-object p3, v7, Lcoil3/network/m$g;->a:Ljava/lang/Object;

    .line 54
    check-cast p3, Lcoil3/network/q;

    .line 56
    :try_start_0
    invoke-static {v0}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 59
    goto/16 :goto_7

    .line 61
    :catch_0
    move-exception v0

    .line 62
    goto/16 :goto_8

    .line 64
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 66
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 68
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 71
    throw p1

    .line 72
    :cond_2
    iget-object p1, v7, Lcoil3/network/m$g;->c:Ljava/lang/Object;

    .line 74
    check-cast p1, Lcoil3/network/q;

    .line 76
    iget-object p2, v7, Lcoil3/network/m$g;->b:Ljava/lang/Object;

    .line 78
    check-cast p2, Lcoil3/disk/a$c;

    .line 80
    iget-object p3, v7, Lcoil3/network/m$g;->a:Ljava/lang/Object;

    .line 82
    check-cast p3, Lcoil3/network/m;

    .line 84
    invoke-static {v0}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 87
    move-object v10, p2

    .line 88
    move-object p2, p1

    .line 89
    move-object p1, v10

    .line 90
    goto :goto_2

    .line 91
    :cond_3
    invoke-static {v0}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 94
    iget-object v0, p0, Lcoil3/network/m;->b:Lcoil3/request/p;

    .line 96
    invoke-virtual {v0}, Lcoil3/request/p;->e()Lcoil3/request/c;

    .line 99
    move-result-object v0

    .line 100
    invoke-virtual {v0}, Lcoil3/request/c;->d()Z

    .line 103
    move-result v0

    .line 104
    if-nez v0, :cond_4

    .line 106
    if-eqz p1, :cond_9

    .line 108
    invoke-static {p1}, Lcoil3/network/internal/e;->c(Ljava/lang/AutoCloseable;)V

    .line 111
    return-object v9

    .line 112
    :cond_4
    iget-object v0, p0, Lcoil3/network/m;->e:Lkotlin/Lazy;

    .line 114
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 117
    move-result-object v0

    .line 118
    move-object v2, v0

    .line 119
    check-cast v2, Lcoil3/network/c;

    .line 121
    iget-object v6, p0, Lcoil3/network/m;->b:Lcoil3/request/p;

    .line 123
    iput-object p0, v7, Lcoil3/network/m$g;->a:Ljava/lang/Object;

    .line 125
    iput-object p1, v7, Lcoil3/network/m$g;->b:Ljava/lang/Object;

    .line 127
    iput-object p4, v7, Lcoil3/network/m$g;->c:Ljava/lang/Object;

    .line 129
    iput v3, v7, Lcoil3/network/m$g;->f:I

    .line 131
    move-object v3, p2

    .line 132
    move-object v4, p3

    .line 133
    move-object v5, p4

    .line 134
    invoke-interface/range {v2 .. v7}, Lcoil3/network/c;->a(Lcoil3/network/q;Lcoil3/network/o;Lcoil3/network/q;Lcoil3/request/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 137
    move-result-object v0

    .line 138
    if-ne v0, v1, :cond_5

    .line 140
    goto/16 :goto_6

    .line 142
    :cond_5
    move-object p3, p0

    .line 143
    move-object p2, p4

    .line 144
    :goto_2
    check-cast v0, Lcoil3/network/c$c;

    .line 146
    invoke-virtual {v0}, Lcoil3/network/c$c;->a()Lcoil3/network/q;

    .line 149
    move-result-object v2

    .line 150
    if-nez v2, :cond_6

    .line 152
    goto :goto_4

    .line 153
    :cond_6
    if-eqz p1, :cond_7

    .line 155
    invoke-interface {p1}, Lcoil3/disk/a$c;->l4()Lcoil3/disk/a$b;

    .line 158
    move-result-object p1

    .line 159
    goto :goto_3

    .line 160
    :cond_7
    iget-object p1, p3, Lcoil3/network/m;->d:Lkotlin/Lazy;

    .line 162
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 165
    move-result-object p1

    .line 166
    check-cast p1, Lcoil3/disk/a;

    .line 168
    if-eqz p1, :cond_8

    .line 170
    invoke-direct {p3}, Lcoil3/network/m;->j()Ljava/lang/String;

    .line 173
    move-result-object v0

    .line 174
    invoke-interface {p1, v0}, Lcoil3/disk/a;->c(Ljava/lang/String;)Lcoil3/disk/a$b;

    .line 177
    move-result-object p1

    .line 178
    goto :goto_3

    .line 179
    :cond_8
    move-object p1, v9

    .line 180
    :goto_3
    if-nez p1, :cond_a

    .line 182
    :cond_9
    :goto_4
    return-object v9

    .line 183
    :cond_a
    :try_start_1
    invoke-direct {p3}, Lcoil3/network/m;->k()Lokio/v;

    .line 186
    move-result-object v0

    .line 187
    invoke-interface {p1}, Lcoil3/disk/a$b;->getMetadata()Lokio/s0;

    .line 190
    move-result-object v3

    .line 191
    const/4 v4, 0x0

    .line 192
    invoke-virtual {v0, v3, v4}, Lokio/v;->K(Lokio/s0;Z)Lokio/a1;

    .line 195
    move-result-object v0

    .line 196
    invoke-static {v0}, Lokio/m0;->d(Lokio/a1;)Lokio/m;

    .line 199
    move-result-object v3
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 200
    :try_start_2
    sget-object v0, Lcoil3/network/b;->a:Lcoil3/network/b;

    .line 202
    invoke-virtual {v0, v2, v3}, Lcoil3/network/b;->b(Lcoil3/network/q;Lokio/m;)V

    .line 205
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 207
    :try_start_3
    check-cast v3, Lokio/v0;

    .line 209
    invoke-virtual {v3}, Lokio/v0;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 212
    goto :goto_5

    .line 213
    :catchall_0
    move-exception v0

    .line 214
    move-object v9, v0

    .line 215
    goto :goto_5

    .line 216
    :catchall_1
    move-exception v0

    .line 217
    move-object v9, v0

    .line 218
    :try_start_4
    check-cast v3, Lokio/v0;

    .line 220
    invoke-virtual {v3}, Lokio/v0;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 223
    goto :goto_5

    .line 224
    :catchall_2
    move-exception v0

    .line 225
    :try_start_5
    invoke-static {v9, v0}, Lkotlin/ExceptionsKt;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 228
    :goto_5
    if-nez v9, :cond_c

    .line 230
    invoke-virtual {v2}, Lcoil3/network/q;->c()Lcoil3/network/r;

    .line 233
    move-result-object v0

    .line 234
    if-eqz v0, :cond_b

    .line 236
    invoke-direct {p3}, Lcoil3/network/m;->k()Lokio/v;

    .line 239
    move-result-object p3

    .line 240
    invoke-interface {p1}, Lcoil3/disk/a$b;->getData()Lokio/s0;

    .line 243
    move-result-object v3

    .line 244
    iput-object p2, v7, Lcoil3/network/m$g;->a:Ljava/lang/Object;

    .line 246
    iput-object v2, v7, Lcoil3/network/m$g;->b:Ljava/lang/Object;

    .line 248
    iput-object p1, v7, Lcoil3/network/m$g;->c:Ljava/lang/Object;

    .line 250
    iput v8, v7, Lcoil3/network/m$g;->f:I

    .line 252
    invoke-interface {v0, p3, v3, v7}, Lcoil3/network/r;->e4(Lokio/v;Lokio/s0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 255
    move-result-object p3
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_1

    .line 256
    if-ne p3, v1, :cond_b

    .line 258
    :goto_6
    return-object v1

    .line 259
    :catch_1
    move-exception v0

    .line 260
    move-object p3, p2

    .line 261
    move-object p2, v2

    .line 262
    goto :goto_8

    .line 263
    :cond_b
    move-object p3, p2

    .line 264
    move-object p2, v2

    .line 265
    :goto_7
    :try_start_6
    invoke-interface {p1}, Lcoil3/disk/a$b;->a()Lcoil3/disk/a$c;

    .line 268
    move-result-object p1
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0

    .line 269
    return-object p1

    .line 270
    :cond_c
    :try_start_7
    throw v9
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_1

    .line 271
    :goto_8
    invoke-static {p1}, Lcoil3/network/internal/e;->a(Lcoil3/disk/a$b;)V

    .line 274
    invoke-virtual {p3}, Lcoil3/network/q;->c()Lcoil3/network/r;

    .line 277
    move-result-object p1

    .line 278
    if-eqz p1, :cond_d

    .line 280
    invoke-static {p1}, Lcoil3/network/internal/e;->c(Ljava/lang/AutoCloseable;)V

    .line 283
    :cond_d
    invoke-virtual {p2}, Lcoil3/network/q;->c()Lcoil3/network/r;

    .line 286
    move-result-object p1

    .line 287
    if-eqz p1, :cond_e

    .line 289
    invoke-static {p1}, Lcoil3/network/internal/e;->c(Ljava/lang/AutoCloseable;)V

    .line 292
    :cond_e
    throw v0
.end method


# virtual methods
.method public a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 13
    .param p1    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcoil3/fetch/i;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Lcoil3/network/m$c;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcoil3/network/m$c;

    .line 8
    iget v1, v0, Lcoil3/network/m$c;->f:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcoil3/network/m$c;->f:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcoil3/network/m$c;

    .line 22
    invoke-direct {v0, p0, p1}, Lcoil3/network/m$c;-><init>(Lcoil3/network/m;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p1, v0, Lcoil3/network/m$c;->d:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Lcoil3/network/m$c;->f:I

    .line 31
    const/4 v3, 0x3

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x1

    .line 34
    const/4 v6, 0x0

    .line 35
    if-eqz v2, :cond_4

    .line 37
    if-eq v2, v5, :cond_3

    .line 39
    if-eq v2, v4, :cond_2

    .line 41
    if-ne v2, v3, :cond_1

    .line 43
    iget-object v0, v0, Lcoil3/network/m$c;->a:Ljava/lang/Object;

    .line 45
    move-object v1, v0

    .line 46
    check-cast v1, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 48
    :try_start_0
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 51
    goto/16 :goto_b

    .line 53
    :catch_0
    move-exception v0

    .line 54
    :goto_1
    move-object p1, v0

    .line 55
    goto/16 :goto_c

    .line 57
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 59
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 61
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 64
    throw p1

    .line 65
    :cond_2
    iget-object v2, v0, Lcoil3/network/m$c;->b:Ljava/lang/Object;

    .line 67
    check-cast v2, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 69
    iget-object v4, v0, Lcoil3/network/m$c;->a:Ljava/lang/Object;

    .line 71
    check-cast v4, Lcoil3/network/m;

    .line 73
    :try_start_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 76
    goto/16 :goto_9

    .line 78
    :catch_1
    move-exception v0

    .line 79
    move-object p1, v0

    .line 80
    move-object v1, v2

    .line 81
    goto/16 :goto_c

    .line 83
    :cond_3
    iget-object v2, v0, Lcoil3/network/m$c;->c:Ljava/lang/Object;

    .line 85
    check-cast v2, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 87
    iget-object v5, v0, Lcoil3/network/m$c;->b:Ljava/lang/Object;

    .line 89
    check-cast v5, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 91
    iget-object v7, v0, Lcoil3/network/m$c;->a:Ljava/lang/Object;

    .line 93
    check-cast v7, Lcoil3/network/m;

    .line 95
    :try_start_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 98
    goto/16 :goto_3

    .line 100
    :catch_2
    move-exception v0

    .line 101
    move-object p1, v0

    .line 102
    move-object v1, v5

    .line 103
    goto/16 :goto_c

    .line 105
    :cond_4
    invoke-static {p1}, Landroidx/compose/foundation/gestures/i3;->a(Ljava/lang/Object;)Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 108
    move-result-object p1

    .line 109
    invoke-direct {p0}, Lcoil3/network/m;->n()Lcoil3/disk/a$c;

    .line 112
    move-result-object v2

    .line 113
    iput-object v2, p1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 115
    :try_start_3
    new-instance v2, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 117
    invoke-direct {v2}, Lkotlin/jvm/internal/Ref$ObjectRef;-><init>()V

    .line 120
    iget-object v7, p1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 122
    if-eqz v7, :cond_9

    .line 124
    invoke-direct {p0}, Lcoil3/network/m;->k()Lokio/v;

    .line 127
    move-result-object v7

    .line 128
    iget-object v8, p1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 130
    check-cast v8, Lcoil3/disk/a$c;

    .line 132
    invoke-interface {v8}, Lcoil3/disk/a$c;->getMetadata()Lokio/s0;

    .line 135
    move-result-object v8

    .line 136
    invoke-virtual {v7, v8}, Lokio/v;->D(Lokio/s0;)Lokio/u;

    .line 139
    move-result-object v7

    .line 140
    invoke-virtual {v7}, Lokio/u;->h()Ljava/lang/Long;

    .line 143
    move-result-object v7

    .line 144
    if-nez v7, :cond_5

    .line 146
    goto :goto_2

    .line 147
    :cond_5
    invoke-virtual {v7}, Ljava/lang/Long;->longValue()J

    .line 150
    move-result-wide v7

    .line 151
    const-wide/16 v9, 0x0

    .line 153
    cmp-long v7, v7, v9

    .line 155
    if-nez v7, :cond_6

    .line 157
    new-instance v0, Lcoil3/fetch/o;

    .line 159
    iget-object v1, p1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 161
    check-cast v1, Lcoil3/disk/a$c;

    .line 163
    invoke-direct {p0, v1}, Lcoil3/network/m;->o(Lcoil3/disk/a$c;)Lcoil3/decode/u;

    .line 166
    move-result-object v1

    .line 167
    iget-object v2, p0, Lcoil3/network/m;->a:Ljava/lang/String;

    .line 169
    invoke-virtual {p0, v2, v6}, Lcoil3/network/m;->l(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 172
    move-result-object v2

    .line 173
    sget-object v3, Lcoil3/decode/h;->DISK:Lcoil3/decode/h;

    .line 175
    invoke-direct {v0, v1, v2, v3}, Lcoil3/fetch/o;-><init>(Lcoil3/decode/u;Ljava/lang/String;Lcoil3/decode/h;)V

    .line 178
    return-object v0

    .line 179
    :catch_3
    move-exception v0

    .line 180
    move-object v1, p1

    .line 181
    goto :goto_1

    .line 182
    :cond_6
    :goto_2
    iget-object v7, p1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 184
    check-cast v7, Lcoil3/disk/a$c;

    .line 186
    invoke-direct {p0, v7}, Lcoil3/network/m;->r(Lcoil3/disk/a$c;)Lcoil3/network/q;

    .line 189
    move-result-object v7

    .line 190
    iput-object v7, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 192
    if-eqz v7, :cond_9

    .line 194
    iget-object v7, p0, Lcoil3/network/m;->e:Lkotlin/Lazy;

    .line 196
    invoke-interface {v7}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 199
    move-result-object v7

    .line 200
    check-cast v7, Lcoil3/network/c;

    .line 202
    iget-object v8, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 204
    check-cast v8, Lcoil3/network/q;

    .line 206
    invoke-direct {p0}, Lcoil3/network/m;->m()Lcoil3/network/o;

    .line 209
    move-result-object v9

    .line 210
    iget-object v10, p0, Lcoil3/network/m;->b:Lcoil3/request/p;

    .line 212
    iput-object p0, v0, Lcoil3/network/m$c;->a:Ljava/lang/Object;

    .line 214
    iput-object p1, v0, Lcoil3/network/m$c;->b:Ljava/lang/Object;

    .line 216
    iput-object v2, v0, Lcoil3/network/m$c;->c:Ljava/lang/Object;

    .line 218
    iput v5, v0, Lcoil3/network/m$c;->f:I

    .line 220
    invoke-interface {v7, v8, v9, v10, v0}, Lcoil3/network/c;->b(Lcoil3/network/q;Lcoil3/network/o;Lcoil3/request/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 223
    move-result-object v5
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    .line 224
    if-ne v5, v1, :cond_7

    .line 226
    goto/16 :goto_a

    .line 228
    :cond_7
    move-object v7, v5

    .line 229
    move-object v5, p1

    .line 230
    move-object p1, v7

    .line 231
    move-object v7, p0

    .line 232
    :goto_3
    :try_start_4
    check-cast p1, Lcoil3/network/c$b;

    .line 234
    invoke-virtual {p1}, Lcoil3/network/c$b;->b()Lcoil3/network/q;

    .line 237
    move-result-object v8

    .line 238
    if-eqz v8, :cond_8

    .line 240
    new-instance v0, Lcoil3/fetch/o;

    .line 242
    iget-object v1, v5, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 244
    check-cast v1, Lcoil3/disk/a$c;

    .line 246
    invoke-direct {v7, v1}, Lcoil3/network/m;->o(Lcoil3/disk/a$c;)Lcoil3/decode/u;

    .line 249
    move-result-object v1

    .line 250
    iget-object v2, v7, Lcoil3/network/m;->a:Ljava/lang/String;

    .line 252
    invoke-virtual {p1}, Lcoil3/network/c$b;->b()Lcoil3/network/q;

    .line 255
    move-result-object p1

    .line 256
    invoke-virtual {p1}, Lcoil3/network/q;->f()Lcoil3/network/n;

    .line 259
    move-result-object p1

    .line 260
    const-string v3, "Content-Type"

    .line 262
    invoke-virtual {p1, v3}, Lcoil3/network/n;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 265
    move-result-object p1

    .line 266
    invoke-virtual {v7, v2, p1}, Lcoil3/network/m;->l(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 269
    move-result-object p1

    .line 270
    sget-object v2, Lcoil3/decode/h;->DISK:Lcoil3/decode/h;

    .line 272
    invoke-direct {v0, v1, p1, v2}, Lcoil3/fetch/o;-><init>(Lcoil3/decode/u;Ljava/lang/String;Lcoil3/decode/h;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2

    .line 275
    return-object v0

    .line 276
    :cond_8
    move-object v8, v5

    .line 277
    move-object v9, v7

    .line 278
    :goto_4
    move-object v10, v2

    .line 279
    goto :goto_5

    .line 280
    :cond_9
    move-object v9, p0

    .line 281
    move-object v8, p1

    .line 282
    move-object p1, v6

    .line 283
    goto :goto_4

    .line 284
    :goto_5
    if-eqz p1, :cond_b

    .line 286
    :try_start_5
    invoke-virtual {p1}, Lcoil3/network/c$b;->a()Lcoil3/network/o;

    .line 289
    move-result-object p1

    .line 290
    if-nez p1, :cond_a

    .line 292
    goto :goto_7

    .line 293
    :cond_a
    :goto_6
    move-object v11, p1

    .line 294
    goto :goto_8

    .line 295
    :catch_4
    move-exception v0

    .line 296
    move-object p1, v0

    .line 297
    move-object v1, v8

    .line 298
    goto :goto_c

    .line 299
    :cond_b
    :goto_7
    invoke-direct {v9}, Lcoil3/network/m;->m()Lcoil3/network/o;

    .line 302
    move-result-object p1

    .line 303
    goto :goto_6

    .line 304
    :goto_8
    new-instance v7, Lcoil3/network/m$e;

    .line 306
    const/4 v12, 0x0

    .line 307
    invoke-direct/range {v7 .. v12}, Lcoil3/network/m$e;-><init>(Lkotlin/jvm/internal/Ref$ObjectRef;Lcoil3/network/m;Lkotlin/jvm/internal/Ref$ObjectRef;Lcoil3/network/o;Lkotlin/coroutines/Continuation;)V

    .line 310
    iput-object v9, v0, Lcoil3/network/m$c;->a:Ljava/lang/Object;

    .line 312
    iput-object v8, v0, Lcoil3/network/m$c;->b:Ljava/lang/Object;

    .line 314
    iput-object v6, v0, Lcoil3/network/m$c;->c:Ljava/lang/Object;

    .line 316
    iput v4, v0, Lcoil3/network/m$c;->f:I

    .line 318
    invoke-direct {v9, v11, v7, v0}, Lcoil3/network/m;->i(Lcoil3/network/o;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 321
    move-result-object p1
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_4

    .line 322
    if-ne p1, v1, :cond_c

    .line 324
    goto :goto_a

    .line 325
    :cond_c
    move-object v2, v8

    .line 326
    move-object v4, v9

    .line 327
    :goto_9
    :try_start_6
    check-cast p1, Lcoil3/fetch/o;

    .line 329
    if-nez p1, :cond_e

    .line 331
    invoke-direct {v4}, Lcoil3/network/m;->m()Lcoil3/network/o;

    .line 334
    move-result-object p1

    .line 335
    new-instance v5, Lcoil3/network/m$d;

    .line 337
    invoke-direct {v5, v4, v6}, Lcoil3/network/m$d;-><init>(Lcoil3/network/m;Lkotlin/coroutines/Continuation;)V

    .line 340
    iput-object v2, v0, Lcoil3/network/m$c;->a:Ljava/lang/Object;

    .line 342
    iput-object v6, v0, Lcoil3/network/m$c;->b:Ljava/lang/Object;

    .line 344
    iput v3, v0, Lcoil3/network/m$c;->f:I

    .line 346
    invoke-direct {v4, p1, v5, v0}, Lcoil3/network/m;->i(Lcoil3/network/o;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 349
    move-result-object p1
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_1

    .line 350
    if-ne p1, v1, :cond_d

    .line 352
    :goto_a
    return-object v1

    .line 353
    :cond_d
    move-object v1, v2

    .line 354
    :goto_b
    :try_start_7
    check-cast p1, Lcoil3/fetch/o;
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_0

    .line 356
    :cond_e
    return-object p1

    .line 357
    :goto_c
    iget-object v0, v1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 359
    check-cast v0, Lcoil3/disk/a$c;

    .line 361
    if-eqz v0, :cond_f

    .line 363
    invoke-static {v0}, Lcoil3/network/internal/e;->c(Ljava/lang/AutoCloseable;)V

    .line 366
    :cond_f
    throw p1
.end method

.method public final l(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 4
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lj4/c;
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x0

    .line 3
    if-eqz p2, :cond_0

    .line 5
    const-string v2, "text/plain"

    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-static {p2, v2, v3, v0, v1}, Lkotlin/text/StringsKt;->J2(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    .line 11
    move-result v2

    .line 12
    if-eqz v2, :cond_1

    .line 14
    :cond_0
    sget-object v2, Lcoil3/util/z;->a:Lcoil3/util/z;

    .line 16
    invoke-virtual {v2, p1}, Lcoil3/util/z;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 19
    move-result-object p1

    .line 20
    if-eqz p1, :cond_1

    .line 22
    return-object p1

    .line 23
    :cond_1
    if-eqz p2, :cond_2

    .line 25
    const/16 p1, 0x3b

    .line 27
    invoke-static {p2, p1, v1, v0, v1}, Lkotlin/text/StringsKt;->T5(Ljava/lang/String;CLjava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 30
    move-result-object p1

    .line 31
    return-object p1

    .line 32
    :cond_2
    return-object v1
.end method
