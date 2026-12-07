.class public abstract Landroidx/paging/d0;
.super Ljava/lang/Object;
.source "DataSource.jvmAndAndroid.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/paging/d0$a;,
        Landroidx/paging/d0$b;,
        Landroidx/paging/d0$c;,
        Landroidx/paging/d0$d;,
        Landroidx/paging/d0$e;,
        Landroidx/paging/d0$f;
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
    value = "SMAP\nDataSource.jvmAndAndroid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataSource.jvmAndAndroid.kt\nandroidx/paging/DataSource\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,509:1\n1563#2:510\n1634#2,3:511\n*S KotlinDebug\n*F\n+ 1 DataSource.jvmAndAndroid.kt\nandroidx/paging/DataSource\n*L\n294#1:510\n294#1:511,3\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0008\n\u0002\u0010\u0008\n\u0002\u0008\u0007\u0008&\u0018\u0000 :*\u0008\u0008\u0000\u0010\u0002*\u00020\u0001*\u0008\u0008\u0001\u0010\u0003*\u00020\u00012\u00020\u0001:\u0006,1\u0016#:(B\u0011\u0008\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007JE\u0010\u000c\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\u0000\"\u0008\u0008\u0002\u0010\u0008*\u00020\u00012\u001e\u0010\u000b\u001a\u001a\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00010\n\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00020\n0\tH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJE\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\u0000\"\u0008\u0008\u0002\u0010\u0008*\u00020\u00012\u001e\u0010\u000b\u001a\u001a\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00010\n\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00020\n0\u000eH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J9\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\u0000\"\u0008\u0008\u0002\u0010\u0008*\u00020\u00012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\rJ9\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\u0000\"\u0008\u0008\u0002\u0010\u0008*\u00020\u00012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0010J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0017\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0017\u00a2\u0006\u0004\u0008\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0015H\u0017\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ$\u0010\u001e\u001a\u0008\u0012\u0004\u0012\u00028\u00010\u001d2\u000c\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u001bH\u00a0@\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00028\u00002\u0006\u0010 \u001a\u00028\u0001H \u00a2\u0006\u0004\u0008!\u0010\"R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008#\u0010$\u001a\u0004\u0008%\u0010&R\u001a\u0010*\u001a\u0008\u0012\u0004\u0012\u00020\u00130\'8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008(\u0010)R\u001a\u00100\u001a\u00020+8\u0010X\u0090D\u00a2\u0006\u000c\n\u0004\u0008,\u0010-\u001a\u0004\u0008.\u0010/R\u001a\u00103\u001a\u00020+8\u0010X\u0090D\u00a2\u0006\u000c\n\u0004\u00081\u0010-\u001a\u0004\u00082\u0010/R\u0014\u00107\u001a\u0002048AX\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u00085\u00106R\u0014\u00109\u001a\u00020+8WX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u00088\u0010/\u00a8\u0006;"
    }
    d2 = {
        "Landroidx/paging/d0;",
        "",
        "Key",
        "Value",
        "Landroidx/paging/d0$e;",
        "type",
        "<init>",
        "(Landroidx/paging/d0$e;)V",
        "ToValue",
        "Li/a;",
        "",
        "function",
        "u",
        "(Li/a;)Landroidx/paging/d0;",
        "Lkotlin/Function1;",
        "v",
        "(Lkotlin/jvm/functions/Function1;)Landroidx/paging/d0;",
        "q",
        "r",
        "Landroidx/paging/d0$d;",
        "onInvalidatedCallback",
        "",
        "f",
        "(Landroidx/paging/d0$d;)V",
        "x",
        "k",
        "()V",
        "Landroidx/paging/d0$f;",
        "params",
        "Landroidx/paging/d0$a;",
        "p",
        "(Landroidx/paging/d0$f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "item",
        "h",
        "(Ljava/lang/Object;)Ljava/lang/Object;",
        "a",
        "Landroidx/paging/d0$e;",
        "j",
        "()Landroidx/paging/d0$e;",
        "Landroidx/paging/w0;",
        "b",
        "Landroidx/paging/w0;",
        "invalidateCallbackTracker",
        "",
        "c",
        "Z",
        "n",
        "()Z",
        "isContiguous",
        "d",
        "i",
        "supportsPageDropping",
        "",
        "g",
        "()I",
        "invalidateCallbackCount",
        "o",
        "isInvalid",
        "e",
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
        "SMAP\nDataSource.jvmAndAndroid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataSource.jvmAndAndroid.kt\nandroidx/paging/DataSource\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,509:1\n1563#2:510\n1634#2,3:511\n*S KotlinDebug\n*F\n+ 1 DataSource.jvmAndAndroid.kt\nandroidx/paging/DataSource\n*L\n294#1:510\n294#1:511,3\n*E\n"
    }
.end annotation


# static fields
.field public static final e:Landroidx/paging/d0$b;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:Landroidx/paging/d0$e;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/paging/w0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/w0<",
            "Landroidx/paging/d0$d;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Z

.field private final d:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/paging/d0$b;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/paging/d0;->e:Landroidx/paging/d0$b;

    .line 8
    return-void
.end method

.method public constructor <init>(Landroidx/paging/d0$e;)V
    .locals 2
    .param p1    # Landroidx/paging/d0$e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "type"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, Landroidx/paging/d0;->a:Landroidx/paging/d0$e;

    .line 11
    new-instance p1, Landroidx/paging/w0;

    .line 13
    new-instance v0, Landroidx/paging/b0;

    .line 15
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 18
    new-instance v1, Landroidx/paging/c0;

    .line 20
    invoke-direct {v1, p0}, Landroidx/paging/c0;-><init>(Landroidx/paging/d0;)V

    .line 23
    invoke-direct {p1, v0, v1}, Landroidx/paging/w0;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V

    .line 26
    iput-object p1, p0, Landroidx/paging/d0;->b:Landroidx/paging/w0;

    .line 28
    const/4 p1, 0x1

    .line 29
    iput-boolean p1, p0, Landroidx/paging/d0;->c:Z

    .line 31
    iput-boolean p1, p0, Landroidx/paging/d0;->d:Z

    .line 33
    return-void
.end method

.method public static synthetic a(Li/a;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/paging/d0;->s(Li/a;Ljava/util/List;)Ljava/util/List;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/paging/d0;->t(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Lkotlin/jvm/functions/Function1;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/paging/d0;->w(Lkotlin/jvm/functions/Function1;Ljava/util/List;)Ljava/util/List;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static d(Landroidx/paging/d0;)Z
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/paging/d0;->o()Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic e(Landroidx/paging/d0$d;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/paging/d0;->l(Landroidx/paging/d0$d;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final l(Landroidx/paging/d0$d;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    const-string v0, "it"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-interface {p0}, Landroidx/paging/d0$d;->a()V

    .line 9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    return-object p0
.end method

.method private static final m(Landroidx/paging/d0;)Z
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/paging/d0;->o()Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final s(Li/a;Ljava/util/List;)Ljava/util/List;
    .locals 2

    .prologue
    .line 1
    const-string v0, "list"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    check-cast p1, Ljava/lang/Iterable;

    .line 8
    new-instance v0, Ljava/util/ArrayList;

    .line 10
    const/16 v1, 0xa

    .line 12
    invoke-static {p1, v1}, Lkotlin/collections/CollectionsKt;->d0(Ljava/lang/Iterable;I)I

    .line 15
    move-result v1

    .line 16
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 19
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 22
    move-result-object p1

    .line 23
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_0

    .line 29
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    move-result-object v1

    .line 33
    invoke-interface {p0, v1}, Li/a;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    return-object v0
.end method

.method private static final t(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 4
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    move-result-object p0

    .line 8
    return-object p0
.end method

.method private static final w(Lkotlin/jvm/functions/Function1;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 4
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    move-result-object p0

    .line 8
    check-cast p0, Ljava/util/List;

    .line 10
    return-object p0
.end method


# virtual methods
.method public f(Landroidx/paging/d0$d;)V
    .locals 1
    .param p1    # Landroidx/paging/d0$d;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/d;
    .end annotation

    .prologue
    .line 1
    const-string v0, "onInvalidatedCallback"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/paging/d0;->b:Landroidx/paging/w0;

    .line 8
    invoke-virtual {v0, p1}, Landroidx/paging/w0;->d(Ljava/lang/Object;)V

    .line 11
    return-void
.end method

.method public final g()I
    .locals 1
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/d0;->b:Landroidx/paging/w0;

    .line 3
    invoke-virtual {v0}, Landroidx/paging/w0;->a()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public abstract h(Ljava/lang/Object;)Ljava/lang/Object;
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TValue;)TKey;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end method

.method public i()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/paging/d0;->d:Z

    .line 3
    return v0
.end method

.method public final j()Landroidx/paging/d0$e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/d0;->a:Landroidx/paging/d0$e;

    .line 3
    return-object v0
.end method

.method public k()V
    .locals 1
    .annotation build Landroidx/annotation/d;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/d0;->b:Landroidx/paging/w0;

    .line 3
    invoke-virtual {v0}, Landroidx/paging/w0;->c()Z

    .line 6
    return-void
.end method

.method public n()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/paging/d0;->c:Z

    .line 3
    return v0
.end method

.method public o()Z
    .locals 1
    .annotation build Landroidx/annotation/n1;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/d0;->b:Landroidx/paging/w0;

    .line 3
    invoke-virtual {v0}, Landroidx/paging/w0;->b()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public abstract p(Landroidx/paging/d0$f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .param p1    # Landroidx/paging/d0$f;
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
            "Landroidx/paging/d0$f<",
            "TKey;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/paging/d0$a<",
            "TValue;>;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end method

.method public q(Li/a;)Landroidx/paging/d0;
    .locals 1
    .param p1    # Li/a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<ToValue:",
            "Ljava/lang/Object;",
            ">(",
            "Li/a<",
            "TValue;TToValue;>;)",
            "Landroidx/paging/d0<",
            "TKey;TToValue;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "function"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Landroidx/paging/y;

    .line 8
    invoke-direct {v0, p1}, Landroidx/paging/y;-><init>(Li/a;)V

    .line 11
    invoke-virtual {p0, v0}, Landroidx/paging/d0;->v(Lkotlin/jvm/functions/Function1;)Landroidx/paging/d0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public synthetic r(Lkotlin/jvm/functions/Function1;)Landroidx/paging/d0;
    .locals 1

    .prologue
    .line 1
    const-string v0, "function"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Landroidx/paging/z;

    .line 8
    invoke-direct {v0, p1}, Landroidx/paging/z;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 11
    invoke-virtual {p0, v0}, Landroidx/paging/d0;->q(Li/a;)Landroidx/paging/d0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public u(Li/a;)Landroidx/paging/d0;
    .locals 1
    .param p1    # Li/a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<ToValue:",
            "Ljava/lang/Object;",
            ">(",
            "Li/a<",
            "Ljava/util/List<",
            "TValue;>;",
            "Ljava/util/List<",
            "TToValue;>;>;)",
            "Landroidx/paging/d0<",
            "TKey;TToValue;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "function"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Landroidx/paging/l5;

    .line 8
    invoke-direct {v0, p0, p1}, Landroidx/paging/l5;-><init>(Landroidx/paging/d0;Li/a;)V

    .line 11
    return-object v0
.end method

.method public synthetic v(Lkotlin/jvm/functions/Function1;)Landroidx/paging/d0;
    .locals 1

    .prologue
    .line 1
    const-string v0, "function"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Landroidx/paging/a0;

    .line 8
    invoke-direct {v0, p1}, Landroidx/paging/a0;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 11
    invoke-virtual {p0, v0}, Landroidx/paging/d0;->u(Li/a;)Landroidx/paging/d0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public x(Landroidx/paging/d0$d;)V
    .locals 1
    .param p1    # Landroidx/paging/d0$d;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/d;
    .end annotation

    .prologue
    .line 1
    const-string v0, "onInvalidatedCallback"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/paging/d0;->b:Landroidx/paging/w0;

    .line 8
    invoke-virtual {v0, p1}, Landroidx/paging/w0;->e(Ljava/lang/Object;)V

    .line 11
    return-void
.end method
