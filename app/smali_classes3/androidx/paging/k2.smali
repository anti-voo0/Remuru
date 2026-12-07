.class public abstract Landroidx/paging/k2;
.super Landroidx/paging/d0;
.source "PageKeyedDataSource.jvmAndAndroid.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/paging/k2$a;,
        Landroidx/paging/k2$b;,
        Landroidx/paging/k2$c;,
        Landroidx/paging/k2$d;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Key:",
        "Ljava/lang/Object;",
        "Value:",
        "Ljava/lang/Object;",
        ">",
        "Landroidx/paging/d0<",
        "TKey;TValue;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPageKeyedDataSource.jvmAndAndroid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageKeyedDataSource.jvmAndAndroid.kt\nandroidx/paging/PageKeyedDataSource\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,348:1\n351#2,11:349\n351#2,11:360\n351#2,11:371\n1563#3:382\n1634#3,3:383\n1563#3:386\n1634#3,3:387\n*S KotlinDebug\n*F\n+ 1 PageKeyedDataSource.jvmAndAndroid.kt\nandroidx/paging/PageKeyedDataSource\n*L\n199#1:349,11\n233#1:360,11\n238#1:371,11\n341#1:382\n341#1:383,3\n346#1:386\n346#1:387,3\n*E\n"
.end annotation

.annotation runtime Lkotlin/Deprecated;
    message = "PageKeyedDataSource is deprecated and has been replaced by PagingSource"
    replaceWith = .subannotation Lkotlin/ReplaceWith;
        expression = "PagingSource<Key, Value>"
        imports = {
            "androidx.paging.PagingSource"
        }
    .end subannotation
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000f\u0008\'\u0018\u0000*\u0008\u0008\u0000\u0010\u0002*\u00020\u0001*\u0008\u0008\u0001\u0010\u0003*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004:\u00046789B\u0007\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J$\u0010\n\u001a\u0008\u0012\u0004\u0012\u00028\u00010\t2\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0007H\u0082@\u00a2\u0006\u0004\u0008\n\u0010\u000bJ$\u0010\r\u001a\u0008\u0012\u0004\u0012\u00028\u00010\t2\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u000cH\u0082@\u00a2\u0006\u0004\u0008\r\u0010\u000eJ$\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00028\u00010\t2\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u000cH\u0082@\u00a2\u0006\u0004\u0008\u000f\u0010\u000eJ7\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00142\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00010\t0\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J$\u0010\u0018\u001a\u0008\u0012\u0004\u0012\u00028\u00010\t2\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0017H\u0080@\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J1\u0010\u001d\u001a\u00020\u001c2\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00072\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001aH&\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ1\u0010\u001f\u001a\u00020\u001c2\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u000c2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0014H&\u00a2\u0006\u0004\u0008\u001f\u0010 J1\u0010!\u001a\u00020\u001c2\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u000c2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0014H&\u00a2\u0006\u0004\u0008!\u0010 J\u0017\u0010#\u001a\u00028\u00002\u0006\u0010\"\u001a\u00028\u0001H\u0010\u00a2\u0006\u0004\u0008#\u0010$JC\u0010)\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\u0000\"\u0008\u0008\u0002\u0010%*\u00020\u00012\u001e\u0010(\u001a\u001a\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00010\'\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00020\'0&\u00a2\u0006\u0004\u0008)\u0010*JC\u0010,\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\u0000\"\u0008\u0008\u0002\u0010%*\u00020\u00012\u001e\u0010(\u001a\u001a\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00010\'\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00020\'0+\u00a2\u0006\u0004\u0008,\u0010-J7\u0010.\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\u0000\"\u0008\u0008\u0002\u0010%*\u00020\u00012\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020&\u00a2\u0006\u0004\u0008.\u0010*J7\u0010/\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\u0000\"\u0008\u0008\u0002\u0010%*\u00020\u00012\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020+\u00a2\u0006\u0004\u0008/\u0010-R \u00105\u001a\u00020\u00128\u0010X\u0090D\u00a2\u0006\u0012\n\u0004\u00080\u00101\u0012\u0004\u00084\u0010\u0006\u001a\u0004\u00082\u00103\u00a8\u0006:"
    }
    d2 = {
        "Landroidx/paging/k2;",
        "",
        "Key",
        "Value",
        "Landroidx/paging/d0;",
        "<init>",
        "()V",
        "Landroidx/paging/k2$c;",
        "params",
        "Landroidx/paging/d0$a;",
        "L",
        "(Landroidx/paging/k2$c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroidx/paging/k2$d;",
        "J",
        "(Landroidx/paging/k2$d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "H",
        "Lkotlinx/coroutines/n;",
        "continuation",
        "",
        "isAppend",
        "Landroidx/paging/k2$a;",
        "F",
        "(Lkotlinx/coroutines/n;Z)Landroidx/paging/k2$a;",
        "Landroidx/paging/d0$f;",
        "p",
        "(Landroidx/paging/d0$f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroidx/paging/k2$b;",
        "callback",
        "",
        "M",
        "(Landroidx/paging/k2$c;Landroidx/paging/k2$b;)V",
        "K",
        "(Landroidx/paging/k2$d;Landroidx/paging/k2$a;)V",
        "I",
        "item",
        "h",
        "(Ljava/lang/Object;)Ljava/lang/Object;",
        "ToValue",
        "Li/a;",
        "",
        "function",
        "Q",
        "(Li/a;)Landroidx/paging/k2;",
        "Lkotlin/Function1;",
        "R",
        "(Lkotlin/jvm/functions/Function1;)Landroidx/paging/k2;",
        "N",
        "O",
        "f",
        "Z",
        "i",
        "()Z",
        "G",
        "supportsPageDropping",
        "c",
        "d",
        "b",
        "a",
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
        "SMAP\nPageKeyedDataSource.jvmAndAndroid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageKeyedDataSource.jvmAndAndroid.kt\nandroidx/paging/PageKeyedDataSource\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,348:1\n351#2,11:349\n351#2,11:360\n351#2,11:371\n1563#3:382\n1634#3,3:383\n1563#3:386\n1634#3,3:387\n*S KotlinDebug\n*F\n+ 1 PageKeyedDataSource.jvmAndAndroid.kt\nandroidx/paging/PageKeyedDataSource\n*L\n199#1:349,11\n233#1:360,11\n238#1:371,11\n341#1:382\n341#1:383,3\n346#1:386\n346#1:387,3\n*E\n"
    }
.end annotation


# instance fields
.field private final f:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/paging/d0$e;->PAGE_KEYED:Landroidx/paging/d0$e;

    .line 3
    invoke-direct {p0, v0}, Landroidx/paging/d0;-><init>(Landroidx/paging/d0$e;)V

    .line 6
    return-void
.end method

.method public static synthetic A(Lkotlin/jvm/functions/Function1;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/paging/k2;->w(Lkotlin/jvm/functions/Function1;Ljava/util/List;)Ljava/util/List;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final B(Landroidx/paging/k2;Lkotlinx/coroutines/n;Z)Landroidx/paging/k2$a;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    new-instance p0, Landroidx/paging/k2$e;

    .line 6
    invoke-direct {p0, p1, p2}, Landroidx/paging/k2$e;-><init>(Lkotlinx/coroutines/n;Z)V

    .line 9
    return-object p0
.end method

.method public static final synthetic C(Landroidx/paging/k2;Landroidx/paging/k2$d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/paging/k2;->H(Landroidx/paging/k2$d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic D(Landroidx/paging/k2;Landroidx/paging/k2$d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/paging/k2;->J(Landroidx/paging/k2$d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic E(Landroidx/paging/k2;Landroidx/paging/k2$c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/paging/k2;->L(Landroidx/paging/k2$c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final F(Lkotlinx/coroutines/n;Z)Landroidx/paging/k2$a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/n<",
            "-",
            "Landroidx/paging/d0$a<",
            "TValue;>;>;Z)",
            "Landroidx/paging/k2$a<",
            "TKey;TValue;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/paging/k2$e;

    .line 3
    invoke-direct {v0, p1, p2}, Landroidx/paging/k2$e;-><init>(Lkotlinx/coroutines/n;Z)V

    .line 6
    return-object v0
.end method

.method public static synthetic G()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private final H(Landroidx/paging/k2$d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/k2$d<",
            "TKey;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/paging/d0$a<",
            "TValue;>;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lkotlinx/coroutines/p;

    .line 3
    invoke-static {p2}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->e(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    move-result-object p2

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-direct {v0, p2, v1}, Lkotlinx/coroutines/p;-><init>(Lkotlin/coroutines/Continuation;I)V

    .line 11
    invoke-virtual {v0}, Lkotlinx/coroutines/p;->j0()V

    .line 14
    new-instance p2, Landroidx/paging/k2$e;

    .line 16
    invoke-direct {p2, v0, v1}, Landroidx/paging/k2$e;-><init>(Lkotlinx/coroutines/n;Z)V

    .line 19
    invoke-virtual {p0, p1, p2}, Landroidx/paging/k2;->I(Landroidx/paging/k2$d;Landroidx/paging/k2$a;)V

    .line 22
    invoke-virtual {v0}, Lkotlinx/coroutines/p;->x()Ljava/lang/Object;

    .line 25
    move-result-object p1

    .line 26
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 28
    return-object p1
.end method

.method private final J(Landroidx/paging/k2$d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/k2$d<",
            "TKey;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/paging/d0$a<",
            "TValue;>;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lkotlinx/coroutines/p;

    .line 3
    invoke-static {p2}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->e(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    move-result-object p2

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-direct {v0, p2, v1}, Lkotlinx/coroutines/p;-><init>(Lkotlin/coroutines/Continuation;I)V

    .line 11
    invoke-virtual {v0}, Lkotlinx/coroutines/p;->j0()V

    .line 14
    new-instance p2, Landroidx/paging/k2$e;

    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-direct {p2, v0, v1}, Landroidx/paging/k2$e;-><init>(Lkotlinx/coroutines/n;Z)V

    .line 20
    invoke-virtual {p0, p1, p2}, Landroidx/paging/k2;->K(Landroidx/paging/k2$d;Landroidx/paging/k2$a;)V

    .line 23
    invoke-virtual {v0}, Lkotlinx/coroutines/p;->x()Ljava/lang/Object;

    .line 26
    move-result-object p1

    .line 27
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    return-object p1
.end method

.method private final L(Landroidx/paging/k2$c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/k2$c<",
            "TKey;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/paging/d0$a<",
            "TValue;>;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lkotlinx/coroutines/p;

    .line 3
    invoke-static {p2}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->e(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    move-result-object p2

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-direct {v0, p2, v1}, Lkotlinx/coroutines/p;-><init>(Lkotlin/coroutines/Continuation;I)V

    .line 11
    invoke-virtual {v0}, Lkotlinx/coroutines/p;->j0()V

    .line 14
    new-instance p2, Landroidx/paging/k2$f;

    .line 16
    invoke-direct {p2, v0}, Landroidx/paging/k2$f;-><init>(Lkotlinx/coroutines/n;)V

    .line 19
    invoke-virtual {p0, p1, p2}, Landroidx/paging/k2;->M(Landroidx/paging/k2$c;Landroidx/paging/k2$b;)V

    .line 22
    invoke-virtual {v0}, Lkotlinx/coroutines/p;->x()Ljava/lang/Object;

    .line 25
    move-result-object p1

    .line 26
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 28
    return-object p1
.end method

.method private static final P(Lkotlin/jvm/functions/Function1;Ljava/util/List;)Ljava/util/List;
    .locals 2

    .prologue
    .line 1
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 4
    check-cast p1, Ljava/lang/Iterable;

    .line 6
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    const/16 v1, 0xa

    .line 10
    invoke-static {p1, v1}, Lkotlin/collections/CollectionsKt;->d0(Ljava/lang/Iterable;I)I

    .line 13
    move-result v1

    .line 14
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 17
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 20
    move-result-object p1

    .line 21
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_0

    .line 27
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    move-result-object v1

    .line 31
    invoke-interface {p0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    move-result-object v1

    .line 35
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    return-object v0
.end method

.method private static final s(Li/a;Ljava/util/List;)Ljava/util/List;
    .locals 2

    .prologue
    .line 1
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 4
    check-cast p1, Ljava/lang/Iterable;

    .line 6
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    const/16 v1, 0xa

    .line 10
    invoke-static {p1, v1}, Lkotlin/collections/CollectionsKt;->d0(Ljava/lang/Iterable;I)I

    .line 13
    move-result v1

    .line 14
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 17
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 20
    move-result-object p1

    .line 21
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_0

    .line 27
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    move-result-object v1

    .line 31
    invoke-interface {p0, v1}, Li/a;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    return-object v0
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

.method public static synthetic y(Li/a;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/paging/k2;->s(Li/a;Ljava/util/List;)Ljava/util/List;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic z(Lkotlin/jvm/functions/Function1;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/paging/k2;->P(Lkotlin/jvm/functions/Function1;Ljava/util/List;)Ljava/util/List;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public abstract I(Landroidx/paging/k2$d;Landroidx/paging/k2$a;)V
    .param p1    # Landroidx/paging/k2$d;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/paging/k2$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/k2$d<",
            "TKey;>;",
            "Landroidx/paging/k2$a<",
            "TKey;TValue;>;)V"
        }
    .end annotation
.end method

.method public abstract K(Landroidx/paging/k2$d;Landroidx/paging/k2$a;)V
    .param p1    # Landroidx/paging/k2$d;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/paging/k2$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/k2$d<",
            "TKey;>;",
            "Landroidx/paging/k2$a<",
            "TKey;TValue;>;)V"
        }
    .end annotation
.end method

.method public abstract M(Landroidx/paging/k2$c;Landroidx/paging/k2$b;)V
    .param p1    # Landroidx/paging/k2$c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/paging/k2$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/k2$c<",
            "TKey;>;",
            "Landroidx/paging/k2$b<",
            "TKey;TValue;>;)V"
        }
    .end annotation
.end method

.method public final N(Li/a;)Landroidx/paging/k2;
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
            "Landroidx/paging/k2<",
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
    new-instance v0, Landroidx/paging/h2;

    .line 8
    invoke-direct {v0, p1}, Landroidx/paging/h2;-><init>(Li/a;)V

    .line 11
    invoke-virtual {p0, v0}, Landroidx/paging/k2;->Q(Li/a;)Landroidx/paging/k2;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final O(Lkotlin/jvm/functions/Function1;)Landroidx/paging/k2;
    .locals 1
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<ToValue:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlin/jvm/functions/Function1<",
            "-TValue;+TToValue;>;)",
            "Landroidx/paging/k2<",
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
    new-instance v0, Landroidx/paging/j2;

    .line 8
    invoke-direct {v0, p1}, Landroidx/paging/j2;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 11
    invoke-virtual {p0, v0}, Landroidx/paging/k2;->Q(Li/a;)Landroidx/paging/k2;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final Q(Li/a;)Landroidx/paging/k2;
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
            "Landroidx/paging/k2<",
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
    new-instance v0, Landroidx/paging/n5;

    .line 8
    invoke-direct {v0, p0, p1}, Landroidx/paging/n5;-><init>(Landroidx/paging/k2;Li/a;)V

    .line 11
    return-object v0
.end method

.method public final R(Lkotlin/jvm/functions/Function1;)Landroidx/paging/k2;
    .locals 1
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<ToValue:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/util/List<",
            "+TValue;>;+",
            "Ljava/util/List<",
            "+TToValue;>;>;)",
            "Landroidx/paging/k2<",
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
    new-instance v0, Landroidx/paging/i2;

    .line 8
    invoke-direct {v0, p1}, Landroidx/paging/i2;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 11
    invoke-virtual {p0, v0}, Landroidx/paging/k2;->Q(Li/a;)Landroidx/paging/k2;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public h(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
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

    .prologue
    .line 1
    const-string v0, "item"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 8
    const-string v0, "Cannot get key by item in pageKeyedDataSource"

    .line 10
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 13
    throw p1
.end method

.method public i()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/paging/k2;->f:Z

    .line 3
    return v0
.end method

.method public final p(Landroidx/paging/d0$f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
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

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/paging/d0$f;->e()Landroidx/paging/r1;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/paging/r1;->REFRESH:Landroidx/paging/r1;

    .line 7
    if-ne v0, v1, :cond_0

    .line 9
    new-instance v0, Landroidx/paging/k2$c;

    .line 11
    invoke-virtual {p1}, Landroidx/paging/d0$f;->a()I

    .line 14
    move-result v1

    .line 15
    invoke-virtual {p1}, Landroidx/paging/d0$f;->d()Z

    .line 18
    move-result p1

    .line 19
    invoke-direct {v0, v1, p1}, Landroidx/paging/k2$c;-><init>(IZ)V

    .line 22
    invoke-direct {p0, v0, p2}, Landroidx/paging/k2;->L(Landroidx/paging/k2$c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 25
    move-result-object p1

    .line 26
    return-object p1

    .line 27
    :cond_0
    invoke-virtual {p1}, Landroidx/paging/d0$f;->b()Ljava/lang/Object;

    .line 30
    move-result-object v0

    .line 31
    if-nez v0, :cond_1

    .line 33
    sget-object p1, Landroidx/paging/d0$a;->f:Landroidx/paging/d0$a$a;

    .line 35
    invoke-virtual {p1}, Landroidx/paging/d0$a$a;->b()Landroidx/paging/d0$a;

    .line 38
    move-result-object p1

    .line 39
    return-object p1

    .line 40
    :cond_1
    invoke-virtual {p1}, Landroidx/paging/d0$f;->e()Landroidx/paging/r1;

    .line 43
    move-result-object v0

    .line 44
    sget-object v1, Landroidx/paging/r1;->PREPEND:Landroidx/paging/r1;

    .line 46
    if-ne v0, v1, :cond_2

    .line 48
    new-instance v0, Landroidx/paging/k2$d;

    .line 50
    invoke-virtual {p1}, Landroidx/paging/d0$f;->b()Ljava/lang/Object;

    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {p1}, Landroidx/paging/d0$f;->c()I

    .line 57
    move-result p1

    .line 58
    invoke-direct {v0, v1, p1}, Landroidx/paging/k2$d;-><init>(Ljava/lang/Object;I)V

    .line 61
    invoke-direct {p0, v0, p2}, Landroidx/paging/k2;->J(Landroidx/paging/k2$d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 64
    move-result-object p1

    .line 65
    return-object p1

    .line 66
    :cond_2
    invoke-virtual {p1}, Landroidx/paging/d0$f;->e()Landroidx/paging/r1;

    .line 69
    move-result-object v0

    .line 70
    sget-object v1, Landroidx/paging/r1;->APPEND:Landroidx/paging/r1;

    .line 72
    if-ne v0, v1, :cond_3

    .line 74
    new-instance v0, Landroidx/paging/k2$d;

    .line 76
    invoke-virtual {p1}, Landroidx/paging/d0$f;->b()Ljava/lang/Object;

    .line 79
    move-result-object v1

    .line 80
    invoke-virtual {p1}, Landroidx/paging/d0$f;->c()I

    .line 83
    move-result p1

    .line 84
    invoke-direct {v0, v1, p1}, Landroidx/paging/k2$d;-><init>(Ljava/lang/Object;I)V

    .line 87
    invoke-direct {p0, v0, p2}, Landroidx/paging/k2;->H(Landroidx/paging/k2$d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 90
    move-result-object p1

    .line 91
    return-object p1

    .line 92
    :cond_3
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 94
    new-instance v0, Ljava/lang/StringBuilder;

    .line 96
    const-string v1, "Unsupported type "

    .line 98
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 101
    invoke-virtual {p1}, Landroidx/paging/d0$f;->e()Landroidx/paging/r1;

    .line 104
    move-result-object p1

    .line 105
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 108
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 111
    move-result-object p1

    .line 112
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 115
    throw p2
.end method

.method public bridge synthetic q(Li/a;)Landroidx/paging/d0;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/paging/k2;->N(Li/a;)Landroidx/paging/k2;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic r(Lkotlin/jvm/functions/Function1;)Landroidx/paging/d0;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/paging/k2;->O(Lkotlin/jvm/functions/Function1;)Landroidx/paging/k2;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic u(Li/a;)Landroidx/paging/d0;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/paging/k2;->Q(Li/a;)Landroidx/paging/k2;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic v(Lkotlin/jvm/functions/Function1;)Landroidx/paging/d0;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/paging/k2;->R(Lkotlin/jvm/functions/Function1;)Landroidx/paging/k2;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
