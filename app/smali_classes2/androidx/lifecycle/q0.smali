.class public Landroidx/lifecycle/q0;
.super Landroidx/lifecycle/d0;
.source "LifecycleRegistry.jvm.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/lifecycle/q0$a;,
        Landroidx/lifecycle/q0$b;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLifecycleRegistry.jvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LifecycleRegistry.jvm.kt\nandroidx/lifecycle/LifecycleRegistry\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,343:1\n1#2:344\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0016\u0018\u0000 K2\u00020\u0001:\u0002&LB\u0019\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007B\u0011\u0008\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0006\u0010\u0008J\u0017\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\rJ\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0008J\u0017\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0008J\u000f\u0010\u0019\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u0013J\u0017\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\tH\u0017\u00a2\u0006\u0004\u0008\u001e\u0010\rJ\u0017\u0010!\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u001fH\u0016\u00a2\u0006\u0004\u0008!\u0010\"J\u0017\u0010#\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0017\u00a2\u0006\u0004\u0008#\u0010$J\u0017\u0010%\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0017\u00a2\u0006\u0004\u0008%\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008&\u0010\'R\"\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020)0(8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008#\u0010*R\u0016\u0010\u0014\u001a\u00020\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008,\u0010-R\u001a\u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00020\u00020.8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008/\u00100R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00082\u00103R\u0016\u00105\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008%\u0010\'R\u0016\u00107\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00086\u0010\'R&\u0010;\u001a\u0012\u0012\u0004\u0012\u00020\t08j\u0008\u0012\u0004\u0012\u00020\t`98\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010:R\u001a\u0010>\u001a\u0008\u0012\u0004\u0012\u00020\t0<8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010=R\u0014\u0010A\u001a\u00020\u00048BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008?\u0010@R$\u0010D\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008,\u0010B\"\u0004\u0008C\u0010\rR\u001a\u0010G\u001a\u0008\u0012\u0004\u0012\u00020\t0E8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008/\u0010FR\u0014\u0010J\u001a\u0002018VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008H\u0010I\u00a8\u0006M"
    }
    d2 = {
        "Landroidx/lifecycle/q0;",
        "Landroidx/lifecycle/d0;",
        "Landroidx/lifecycle/o0;",
        "provider",
        "",
        "enforceMainThread",
        "<init>",
        "(Landroidx/lifecycle/o0;Z)V",
        "(Landroidx/lifecycle/o0;)V",
        "Landroidx/lifecycle/d0$b;",
        "next",
        "",
        "s",
        "(Landroidx/lifecycle/d0$b;)V",
        "Landroidx/lifecycle/n0;",
        "observer",
        "j",
        "(Landroidx/lifecycle/n0;)Landroidx/lifecycle/d0$b;",
        "t",
        "()V",
        "state",
        "u",
        "lifecycleOwner",
        "m",
        "i",
        "w",
        "",
        "methodName",
        "l",
        "(Ljava/lang/String;)V",
        "q",
        "Landroidx/lifecycle/d0$a;",
        "event",
        "o",
        "(Landroidx/lifecycle/d0$a;)V",
        "c",
        "(Landroidx/lifecycle/n0;)V",
        "g",
        "b",
        "Z",
        "Landroidx/arch/core/internal/a;",
        "Landroidx/lifecycle/q0$b;",
        "Landroidx/arch/core/internal/a;",
        "observerMap",
        "d",
        "Landroidx/lifecycle/d0$b;",
        "Ljava/lang/ref/WeakReference;",
        "e",
        "Ljava/lang/ref/WeakReference;",
        "",
        "f",
        "I",
        "addingObserverCounter",
        "handlingEvent",
        "h",
        "newEventOccurred",
        "Ljava/util/ArrayList;",
        "Lkotlin/collections/ArrayList;",
        "Ljava/util/ArrayList;",
        "parentStates",
        "Lkotlinx/coroutines/flow/i0;",
        "Lkotlinx/coroutines/flow/i0;",
        "_currentStateFlow",
        "p",
        "()Z",
        "isSynced",
        "()Landroidx/lifecycle/d0$b;",
        "v",
        "currentState",
        "Lkotlinx/coroutines/flow/x0;",
        "()Lkotlinx/coroutines/flow/x0;",
        "currentStateFlow",
        "n",
        "()I",
        "observerCount",
        "k",
        "a",
        "lifecycle-runtime_release"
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
        "SMAP\nLifecycleRegistry.jvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LifecycleRegistry.jvm.kt\nandroidx/lifecycle/LifecycleRegistry\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,343:1\n1#2:344\n*E\n"
    }
.end annotation


# static fields
.field public static final k:Landroidx/lifecycle/q0$a;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final b:Z

.field private c:Landroidx/arch/core/internal/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/arch/core/internal/a<",
            "Landroidx/lifecycle/n0;",
            "Landroidx/lifecycle/q0$b;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private d:Landroidx/lifecycle/d0$b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroidx/lifecycle/o0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private f:I

.field private g:Z

.field private h:Z

.field private i:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/lifecycle/d0$b;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final j:Lkotlinx/coroutines/flow/i0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/i0<",
            "Landroidx/lifecycle/d0$b;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/lifecycle/q0$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/lifecycle/q0;->k:Landroidx/lifecycle/q0$a;

    .line 8
    return-void
.end method

.method public constructor <init>(Landroidx/lifecycle/o0;)V
    .locals 1
    .param p1    # Landroidx/lifecycle/o0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    const-string v0, "provider"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x1

    .line 9
    invoke-direct {p0, p1, v0}, Landroidx/lifecycle/q0;-><init>(Landroidx/lifecycle/o0;Z)V

    return-void
.end method

.method private constructor <init>(Landroidx/lifecycle/o0;Z)V
    .locals 1

    .prologue
    .line 2
    invoke-direct {p0}, Landroidx/lifecycle/d0;-><init>()V

    .line 3
    iput-boolean p2, p0, Landroidx/lifecycle/q0;->b:Z

    .line 4
    new-instance p2, Landroidx/arch/core/internal/a;

    invoke-direct {p2}, Landroidx/arch/core/internal/a;-><init>()V

    iput-object p2, p0, Landroidx/lifecycle/q0;->c:Landroidx/arch/core/internal/a;

    .line 5
    sget-object p2, Landroidx/lifecycle/d0$b;->INITIALIZED:Landroidx/lifecycle/d0$b;

    iput-object p2, p0, Landroidx/lifecycle/q0;->d:Landroidx/lifecycle/d0$b;

    .line 6
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Landroidx/lifecycle/q0;->i:Ljava/util/ArrayList;

    .line 7
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Landroidx/lifecycle/q0;->e:Ljava/lang/ref/WeakReference;

    .line 8
    invoke-static {p2}, Lkotlinx/coroutines/flow/z0;->a(Ljava/lang/Object;)Lkotlinx/coroutines/flow/i0;

    move-result-object p1

    iput-object p1, p0, Landroidx/lifecycle/q0;->j:Lkotlinx/coroutines/flow/i0;

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/lifecycle/o0;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/lifecycle/q0;-><init>(Landroidx/lifecycle/o0;Z)V

    return-void
.end method

.method private final i(Landroidx/lifecycle/o0;)V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/lifecycle/q0;->c:Landroidx/arch/core/internal/a;

    .line 3
    invoke-virtual {v0}, Landroidx/arch/core/internal/b;->descendingIterator()Ljava/util/Iterator;

    .line 6
    move-result-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_2

    .line 13
    iget-boolean v1, p0, Landroidx/lifecycle/q0;->h:Z

    .line 15
    if-nez v1, :cond_2

    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Ljava/util/Map$Entry;

    .line 23
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 26
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Landroidx/lifecycle/n0;

    .line 32
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 35
    move-result-object v1

    .line 36
    check-cast v1, Landroidx/lifecycle/q0$b;

    .line 38
    :goto_0
    invoke-virtual {v1}, Landroidx/lifecycle/q0$b;->c()Landroidx/lifecycle/d0$b;

    .line 41
    move-result-object v3

    .line 42
    iget-object v4, p0, Landroidx/lifecycle/q0;->d:Landroidx/lifecycle/d0$b;

    .line 44
    invoke-virtual {v3, v4}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 47
    move-result v3

    .line 48
    if-lez v3, :cond_0

    .line 50
    iget-boolean v3, p0, Landroidx/lifecycle/q0;->h:Z

    .line 52
    if-nez v3, :cond_0

    .line 54
    iget-object v3, p0, Landroidx/lifecycle/q0;->c:Landroidx/arch/core/internal/a;

    .line 56
    invoke-virtual {v3, v2}, Landroidx/arch/core/internal/a;->contains(Ljava/lang/Object;)Z

    .line 59
    move-result v3

    .line 60
    if-eqz v3, :cond_0

    .line 62
    sget-object v3, Landroidx/lifecycle/d0$a;->Companion:Landroidx/lifecycle/d0$a$a;

    .line 64
    invoke-virtual {v1}, Landroidx/lifecycle/q0$b;->c()Landroidx/lifecycle/d0$b;

    .line 67
    move-result-object v4

    .line 68
    invoke-virtual {v3, v4}, Landroidx/lifecycle/d0$a$a;->a(Landroidx/lifecycle/d0$b;)Landroidx/lifecycle/d0$a;

    .line 71
    move-result-object v3

    .line 72
    if-eqz v3, :cond_1

    .line 74
    invoke-virtual {v3}, Landroidx/lifecycle/d0$a;->e()Landroidx/lifecycle/d0$b;

    .line 77
    move-result-object v4

    .line 78
    invoke-direct {p0, v4}, Landroidx/lifecycle/q0;->u(Landroidx/lifecycle/d0$b;)V

    .line 81
    invoke-virtual {v1, p1, v3}, Landroidx/lifecycle/q0$b;->a(Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V

    .line 84
    invoke-direct {p0}, Landroidx/lifecycle/q0;->t()V

    .line 87
    goto :goto_0

    .line 88
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 90
    new-instance v0, Ljava/lang/StringBuilder;

    .line 92
    const-string v2, "no event down from "

    .line 94
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 97
    invoke-virtual {v1}, Landroidx/lifecycle/q0$b;->c()Landroidx/lifecycle/d0$b;

    .line 100
    move-result-object v1

    .line 101
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 104
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 107
    move-result-object v0

    .line 108
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 111
    throw p1

    .line 112
    :cond_2
    return-void
.end method

.method private final j(Landroidx/lifecycle/n0;)Landroidx/lifecycle/d0$b;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/lifecycle/q0;->c:Landroidx/arch/core/internal/a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/arch/core/internal/a;->m(Ljava/lang/Object;)Ljava/util/Map$Entry;

    .line 6
    move-result-object p1

    .line 7
    const/4 v0, 0x0

    .line 8
    if-eqz p1, :cond_0

    .line 10
    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Landroidx/lifecycle/q0$b;

    .line 16
    if-eqz p1, :cond_0

    .line 18
    invoke-virtual {p1}, Landroidx/lifecycle/q0$b;->c()Landroidx/lifecycle/d0$b;

    .line 21
    move-result-object p1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move-object p1, v0

    .line 24
    :goto_0
    iget-object v1, p0, Landroidx/lifecycle/q0;->i:Ljava/util/ArrayList;

    .line 26
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 29
    move-result v1

    .line 30
    if-nez v1, :cond_1

    .line 32
    iget-object v0, p0, Landroidx/lifecycle/q0;->i:Ljava/util/ArrayList;

    .line 34
    const/4 v1, 0x1

    .line 35
    invoke-static {v0, v1}, Landroidx/compose/runtime/l2;->a(Ljava/util/ArrayList;I)Ljava/lang/Object;

    .line 38
    move-result-object v0

    .line 39
    check-cast v0, Landroidx/lifecycle/d0$b;

    .line 41
    :cond_1
    sget-object v1, Landroidx/lifecycle/q0;->k:Landroidx/lifecycle/q0$a;

    .line 43
    iget-object v2, p0, Landroidx/lifecycle/q0;->d:Landroidx/lifecycle/d0$b;

    .line 45
    invoke-virtual {v1, v2, p1}, Landroidx/lifecycle/q0$a;->b(Landroidx/lifecycle/d0$b;Landroidx/lifecycle/d0$b;)Landroidx/lifecycle/d0$b;

    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {v1, p1, v0}, Landroidx/lifecycle/q0$a;->b(Landroidx/lifecycle/d0$b;Landroidx/lifecycle/d0$b;)Landroidx/lifecycle/d0$b;

    .line 52
    move-result-object p1

    .line 53
    return-object p1
.end method

.method public static final k(Landroidx/lifecycle/o0;)Landroidx/lifecycle/q0;
    .locals 1
    .param p0    # Landroidx/lifecycle/o0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/lifecycle/q0;->k:Landroidx/lifecycle/q0$a;

    .line 3
    invoke-virtual {v0, p0}, Landroidx/lifecycle/q0$a;->a(Landroidx/lifecycle/o0;)Landroidx/lifecycle/q0;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private final l(Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/lifecycle/q0;->b:Z

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-static {}, Landroidx/lifecycle/t0;->a()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const-string v0, "Method "

    .line 14
    const-string v1, " must be called on the main thread"

    .line 16
    invoke-static {v0, p1, v1}, Landroid/support/v4/media/d;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 19
    move-result-object p1

    .line 20
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 22
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 25
    move-result-object p1

    .line 26
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    throw v0

    .line 30
    :cond_1
    :goto_0
    return-void
.end method

.method private final m(Landroidx/lifecycle/o0;)V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/lifecycle/q0;->c:Landroidx/arch/core/internal/a;

    .line 3
    invoke-virtual {v0}, Landroidx/arch/core/internal/b;->e()Landroidx/arch/core/internal/b$d;

    .line 6
    move-result-object v0

    .line 7
    :cond_0
    invoke-virtual {v0}, Landroidx/arch/core/internal/b$d;->hasNext()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_2

    .line 13
    iget-boolean v1, p0, Landroidx/lifecycle/q0;->h:Z

    .line 15
    if-nez v1, :cond_2

    .line 17
    invoke-virtual {v0}, Landroidx/arch/core/internal/b$d;->b()Ljava/util/Map$Entry;

    .line 20
    move-result-object v1

    .line 21
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Landroidx/lifecycle/n0;

    .line 27
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Landroidx/lifecycle/q0$b;

    .line 33
    :goto_0
    invoke-virtual {v1}, Landroidx/lifecycle/q0$b;->c()Landroidx/lifecycle/d0$b;

    .line 36
    move-result-object v3

    .line 37
    iget-object v4, p0, Landroidx/lifecycle/q0;->d:Landroidx/lifecycle/d0$b;

    .line 39
    invoke-virtual {v3, v4}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 42
    move-result v3

    .line 43
    if-gez v3, :cond_0

    .line 45
    iget-boolean v3, p0, Landroidx/lifecycle/q0;->h:Z

    .line 47
    if-nez v3, :cond_0

    .line 49
    iget-object v3, p0, Landroidx/lifecycle/q0;->c:Landroidx/arch/core/internal/a;

    .line 51
    invoke-virtual {v3, v2}, Landroidx/arch/core/internal/a;->contains(Ljava/lang/Object;)Z

    .line 54
    move-result v3

    .line 55
    if-eqz v3, :cond_0

    .line 57
    invoke-virtual {v1}, Landroidx/lifecycle/q0$b;->c()Landroidx/lifecycle/d0$b;

    .line 60
    move-result-object v3

    .line 61
    invoke-direct {p0, v3}, Landroidx/lifecycle/q0;->u(Landroidx/lifecycle/d0$b;)V

    .line 64
    sget-object v3, Landroidx/lifecycle/d0$a;->Companion:Landroidx/lifecycle/d0$a$a;

    .line 66
    invoke-virtual {v1}, Landroidx/lifecycle/q0$b;->c()Landroidx/lifecycle/d0$b;

    .line 69
    move-result-object v4

    .line 70
    invoke-virtual {v3, v4}, Landroidx/lifecycle/d0$a$a;->c(Landroidx/lifecycle/d0$b;)Landroidx/lifecycle/d0$a;

    .line 73
    move-result-object v3

    .line 74
    if-eqz v3, :cond_1

    .line 76
    invoke-virtual {v1, p1, v3}, Landroidx/lifecycle/q0$b;->a(Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V

    .line 79
    invoke-direct {p0}, Landroidx/lifecycle/q0;->t()V

    .line 82
    goto :goto_0

    .line 83
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 85
    new-instance v0, Ljava/lang/StringBuilder;

    .line 87
    const-string v2, "no event up from "

    .line 89
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 92
    invoke-virtual {v1}, Landroidx/lifecycle/q0$b;->c()Landroidx/lifecycle/d0$b;

    .line 95
    move-result-object v1

    .line 96
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 99
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    move-result-object v0

    .line 103
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 106
    throw p1

    .line 107
    :cond_2
    return-void
.end method

.method private final p()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/lifecycle/q0;->c:Landroidx/arch/core/internal/a;

    .line 3
    invoke-virtual {v0}, Landroidx/arch/core/internal/b;->size()I

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, Landroidx/lifecycle/q0;->c:Landroidx/arch/core/internal/a;

    .line 12
    invoke-virtual {v0}, Landroidx/arch/core/internal/b;->b()Ljava/util/Map$Entry;

    .line 15
    move-result-object v0

    .line 16
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 19
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Landroidx/lifecycle/q0$b;

    .line 25
    invoke-virtual {v0}, Landroidx/lifecycle/q0$b;->c()Landroidx/lifecycle/d0$b;

    .line 28
    move-result-object v0

    .line 29
    iget-object v1, p0, Landroidx/lifecycle/q0;->c:Landroidx/arch/core/internal/a;

    .line 31
    invoke-virtual {v1}, Landroidx/arch/core/internal/b;->f()Ljava/util/Map$Entry;

    .line 34
    move-result-object v1

    .line 35
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 38
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 41
    move-result-object v1

    .line 42
    check-cast v1, Landroidx/lifecycle/q0$b;

    .line 44
    invoke-virtual {v1}, Landroidx/lifecycle/q0$b;->c()Landroidx/lifecycle/d0$b;

    .line 47
    move-result-object v1

    .line 48
    if-ne v0, v1, :cond_1

    .line 50
    iget-object v0, p0, Landroidx/lifecycle/q0;->d:Landroidx/lifecycle/d0$b;

    .line 52
    if-ne v0, v1, :cond_1

    .line 54
    :goto_0
    const/4 v0, 0x1

    .line 55
    return v0

    .line 56
    :cond_1
    const/4 v0, 0x0

    .line 57
    return v0
.end method

.method public static final r(Landroidx/lifecycle/d0$b;Landroidx/lifecycle/d0$b;)Landroidx/lifecycle/d0$b;
    .locals 1
    .param p0    # Landroidx/lifecycle/d0$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/lifecycle/d0$b;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/lifecycle/q0;->k:Landroidx/lifecycle/q0$a;

    .line 3
    invoke-virtual {v0, p0, p1}, Landroidx/lifecycle/q0$a;->b(Landroidx/lifecycle/d0$b;Landroidx/lifecycle/d0$b;)Landroidx/lifecycle/d0$b;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private final s(Landroidx/lifecycle/d0$b;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/lifecycle/q0;->d:Landroidx/lifecycle/d0$b;

    .line 3
    if-ne v0, p1, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v0, p0, Landroidx/lifecycle/q0;->e:Ljava/lang/ref/WeakReference;

    .line 8
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Landroidx/lifecycle/o0;

    .line 14
    iget-object v1, p0, Landroidx/lifecycle/q0;->d:Landroidx/lifecycle/d0$b;

    .line 16
    invoke-static {v0, v1, p1}, Landroidx/lifecycle/r0;->a(Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$b;Landroidx/lifecycle/d0$b;)V

    .line 19
    iput-object p1, p0, Landroidx/lifecycle/q0;->d:Landroidx/lifecycle/d0$b;

    .line 21
    iget-boolean p1, p0, Landroidx/lifecycle/q0;->g:Z

    .line 23
    const/4 v0, 0x1

    .line 24
    if-nez p1, :cond_3

    .line 26
    iget p1, p0, Landroidx/lifecycle/q0;->f:I

    .line 28
    if-eqz p1, :cond_1

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    iput-boolean v0, p0, Landroidx/lifecycle/q0;->g:Z

    .line 33
    invoke-direct {p0}, Landroidx/lifecycle/q0;->w()V

    .line 36
    const/4 p1, 0x0

    .line 37
    iput-boolean p1, p0, Landroidx/lifecycle/q0;->g:Z

    .line 39
    iget-object p1, p0, Landroidx/lifecycle/q0;->d:Landroidx/lifecycle/d0$b;

    .line 41
    sget-object v0, Landroidx/lifecycle/d0$b;->DESTROYED:Landroidx/lifecycle/d0$b;

    .line 43
    if-ne p1, v0, :cond_2

    .line 45
    new-instance p1, Landroidx/arch/core/internal/a;

    .line 47
    invoke-direct {p1}, Landroidx/arch/core/internal/a;-><init>()V

    .line 50
    iput-object p1, p0, Landroidx/lifecycle/q0;->c:Landroidx/arch/core/internal/a;

    .line 52
    :cond_2
    :goto_0
    return-void

    .line 53
    :cond_3
    :goto_1
    iput-boolean v0, p0, Landroidx/lifecycle/q0;->h:Z

    .line 55
    return-void
.end method

.method private final t()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/lifecycle/q0;->i:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    move-result v1

    .line 7
    add-int/lit8 v1, v1, -0x1

    .line 9
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 12
    return-void
.end method

.method private final u(Landroidx/lifecycle/d0$b;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/lifecycle/q0;->i:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 6
    return-void
.end method

.method private final w()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/lifecycle/q0;->e:Ljava/lang/ref/WeakReference;

    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/lifecycle/o0;

    .line 9
    if-eqz v0, :cond_3

    .line 11
    :cond_0
    :goto_0
    invoke-direct {p0}, Landroidx/lifecycle/q0;->p()Z

    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x0

    .line 16
    if-nez v1, :cond_2

    .line 18
    iput-boolean v2, p0, Landroidx/lifecycle/q0;->h:Z

    .line 20
    iget-object v1, p0, Landroidx/lifecycle/q0;->d:Landroidx/lifecycle/d0$b;

    .line 22
    iget-object v2, p0, Landroidx/lifecycle/q0;->c:Landroidx/arch/core/internal/a;

    .line 24
    invoke-virtual {v2}, Landroidx/arch/core/internal/b;->b()Ljava/util/Map$Entry;

    .line 27
    move-result-object v2

    .line 28
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 31
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 34
    move-result-object v2

    .line 35
    check-cast v2, Landroidx/lifecycle/q0$b;

    .line 37
    invoke-virtual {v2}, Landroidx/lifecycle/q0$b;->c()Landroidx/lifecycle/d0$b;

    .line 40
    move-result-object v2

    .line 41
    invoke-virtual {v1, v2}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 44
    move-result v1

    .line 45
    if-gez v1, :cond_1

    .line 47
    invoke-direct {p0, v0}, Landroidx/lifecycle/q0;->i(Landroidx/lifecycle/o0;)V

    .line 50
    :cond_1
    iget-object v1, p0, Landroidx/lifecycle/q0;->c:Landroidx/arch/core/internal/a;

    .line 52
    invoke-virtual {v1}, Landroidx/arch/core/internal/b;->f()Ljava/util/Map$Entry;

    .line 55
    move-result-object v1

    .line 56
    iget-boolean v2, p0, Landroidx/lifecycle/q0;->h:Z

    .line 58
    if-nez v2, :cond_0

    .line 60
    if-eqz v1, :cond_0

    .line 62
    iget-object v2, p0, Landroidx/lifecycle/q0;->d:Landroidx/lifecycle/d0$b;

    .line 64
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 67
    move-result-object v1

    .line 68
    check-cast v1, Landroidx/lifecycle/q0$b;

    .line 70
    invoke-virtual {v1}, Landroidx/lifecycle/q0$b;->c()Landroidx/lifecycle/d0$b;

    .line 73
    move-result-object v1

    .line 74
    invoke-virtual {v2, v1}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 77
    move-result v1

    .line 78
    if-lez v1, :cond_0

    .line 80
    invoke-direct {p0, v0}, Landroidx/lifecycle/q0;->m(Landroidx/lifecycle/o0;)V

    .line 83
    goto :goto_0

    .line 84
    :cond_2
    iput-boolean v2, p0, Landroidx/lifecycle/q0;->h:Z

    .line 86
    iget-object v0, p0, Landroidx/lifecycle/q0;->j:Lkotlinx/coroutines/flow/i0;

    .line 88
    invoke-virtual {p0}, Landroidx/lifecycle/q0;->d()Landroidx/lifecycle/d0$b;

    .line 91
    move-result-object v1

    .line 92
    invoke-interface {v0, v1}, Lkotlinx/coroutines/flow/i0;->setValue(Ljava/lang/Object;)V

    .line 95
    return-void

    .line 96
    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 98
    const-string v1, "LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state."

    .line 100
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 103
    throw v0
.end method


# virtual methods
.method public c(Landroidx/lifecycle/n0;)V
    .locals 6
    .param p1    # Landroidx/lifecycle/n0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .prologue
    .line 1
    const-string v0, "observer"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "addObserver"

    .line 8
    invoke-direct {p0, v0}, Landroidx/lifecycle/q0;->l(Ljava/lang/String;)V

    .line 11
    iget-object v0, p0, Landroidx/lifecycle/q0;->d:Landroidx/lifecycle/d0$b;

    .line 13
    sget-object v1, Landroidx/lifecycle/d0$b;->DESTROYED:Landroidx/lifecycle/d0$b;

    .line 15
    if-ne v0, v1, :cond_0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    sget-object v1, Landroidx/lifecycle/d0$b;->INITIALIZED:Landroidx/lifecycle/d0$b;

    .line 20
    :goto_0
    new-instance v0, Landroidx/lifecycle/q0$b;

    .line 22
    invoke-direct {v0, p1, v1}, Landroidx/lifecycle/q0$b;-><init>(Landroidx/lifecycle/n0;Landroidx/lifecycle/d0$b;)V

    .line 25
    iget-object v1, p0, Landroidx/lifecycle/q0;->c:Landroidx/arch/core/internal/a;

    .line 27
    invoke-virtual {v1, p1, v0}, Landroidx/arch/core/internal/a;->j(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Landroidx/lifecycle/q0$b;

    .line 33
    if-eqz v1, :cond_1

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    iget-object v1, p0, Landroidx/lifecycle/q0;->e:Ljava/lang/ref/WeakReference;

    .line 38
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 41
    move-result-object v1

    .line 42
    check-cast v1, Landroidx/lifecycle/o0;

    .line 44
    if-nez v1, :cond_2

    .line 46
    :goto_1
    return-void

    .line 47
    :cond_2
    iget v2, p0, Landroidx/lifecycle/q0;->f:I

    .line 49
    const/4 v3, 0x1

    .line 50
    if-nez v2, :cond_4

    .line 52
    iget-boolean v2, p0, Landroidx/lifecycle/q0;->g:Z

    .line 54
    if-eqz v2, :cond_3

    .line 56
    goto :goto_2

    .line 57
    :cond_3
    const/4 v2, 0x0

    .line 58
    goto :goto_3

    .line 59
    :cond_4
    :goto_2
    move v2, v3

    .line 60
    :goto_3
    invoke-direct {p0, p1}, Landroidx/lifecycle/q0;->j(Landroidx/lifecycle/n0;)Landroidx/lifecycle/d0$b;

    .line 63
    move-result-object v4

    .line 64
    iget v5, p0, Landroidx/lifecycle/q0;->f:I

    .line 66
    add-int/2addr v5, v3

    .line 67
    iput v5, p0, Landroidx/lifecycle/q0;->f:I

    .line 69
    :goto_4
    invoke-virtual {v0}, Landroidx/lifecycle/q0$b;->c()Landroidx/lifecycle/d0$b;

    .line 72
    move-result-object v3

    .line 73
    invoke-virtual {v3, v4}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 76
    move-result v3

    .line 77
    if-gez v3, :cond_6

    .line 79
    iget-object v3, p0, Landroidx/lifecycle/q0;->c:Landroidx/arch/core/internal/a;

    .line 81
    invoke-virtual {v3, p1}, Landroidx/arch/core/internal/a;->contains(Ljava/lang/Object;)Z

    .line 84
    move-result v3

    .line 85
    if-eqz v3, :cond_6

    .line 87
    invoke-virtual {v0}, Landroidx/lifecycle/q0$b;->c()Landroidx/lifecycle/d0$b;

    .line 90
    move-result-object v3

    .line 91
    invoke-direct {p0, v3}, Landroidx/lifecycle/q0;->u(Landroidx/lifecycle/d0$b;)V

    .line 94
    sget-object v3, Landroidx/lifecycle/d0$a;->Companion:Landroidx/lifecycle/d0$a$a;

    .line 96
    invoke-virtual {v0}, Landroidx/lifecycle/q0$b;->c()Landroidx/lifecycle/d0$b;

    .line 99
    move-result-object v4

    .line 100
    invoke-virtual {v3, v4}, Landroidx/lifecycle/d0$a$a;->c(Landroidx/lifecycle/d0$b;)Landroidx/lifecycle/d0$a;

    .line 103
    move-result-object v3

    .line 104
    if-eqz v3, :cond_5

    .line 106
    invoke-virtual {v0, v1, v3}, Landroidx/lifecycle/q0$b;->a(Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V

    .line 109
    invoke-direct {p0}, Landroidx/lifecycle/q0;->t()V

    .line 112
    invoke-direct {p0, p1}, Landroidx/lifecycle/q0;->j(Landroidx/lifecycle/n0;)Landroidx/lifecycle/d0$b;

    .line 115
    move-result-object v4

    .line 116
    goto :goto_4

    .line 117
    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 119
    new-instance v1, Ljava/lang/StringBuilder;

    .line 121
    const-string v2, "no event up from "

    .line 123
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 126
    invoke-virtual {v0}, Landroidx/lifecycle/q0$b;->c()Landroidx/lifecycle/d0$b;

    .line 129
    move-result-object v0

    .line 130
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 133
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 136
    move-result-object v0

    .line 137
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 140
    throw p1

    .line 141
    :cond_6
    if-nez v2, :cond_7

    .line 143
    invoke-direct {p0}, Landroidx/lifecycle/q0;->w()V

    .line 146
    :cond_7
    iget p1, p0, Landroidx/lifecycle/q0;->f:I

    .line 148
    add-int/lit8 p1, p1, -0x1

    .line 150
    iput p1, p0, Landroidx/lifecycle/q0;->f:I

    .line 152
    return-void
.end method

.method public d()Landroidx/lifecycle/d0$b;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/lifecycle/q0;->d:Landroidx/lifecycle/d0$b;

    .line 3
    return-object v0
.end method

.method public e()Lkotlinx/coroutines/flow/x0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlinx/coroutines/flow/x0<",
            "Landroidx/lifecycle/d0$b;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/lifecycle/q0;->j:Lkotlinx/coroutines/flow/i0;

    .line 3
    invoke-static {v0}, Lkotlinx/coroutines/flow/k;->l(Lkotlinx/coroutines/flow/i0;)Lkotlinx/coroutines/flow/x0;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public g(Landroidx/lifecycle/n0;)V
    .locals 1
    .param p1    # Landroidx/lifecycle/n0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .prologue
    .line 1
    const-string v0, "observer"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "removeObserver"

    .line 8
    invoke-direct {p0, v0}, Landroidx/lifecycle/q0;->l(Ljava/lang/String;)V

    .line 11
    iget-object v0, p0, Landroidx/lifecycle/q0;->c:Landroidx/arch/core/internal/a;

    .line 13
    invoke-virtual {v0, p1}, Landroidx/arch/core/internal/a;->l(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    return-void
.end method

.method public n()I
    .locals 1

    .prologue
    .line 1
    const-string v0, "getObserverCount"

    .line 3
    invoke-direct {p0, v0}, Landroidx/lifecycle/q0;->l(Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/lifecycle/q0;->c:Landroidx/arch/core/internal/a;

    .line 8
    invoke-virtual {v0}, Landroidx/arch/core/internal/b;->size()I

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method public o(Landroidx/lifecycle/d0$a;)V
    .locals 1
    .param p1    # Landroidx/lifecycle/d0$a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "event"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "handleLifecycleEvent"

    .line 8
    invoke-direct {p0, v0}, Landroidx/lifecycle/q0;->l(Ljava/lang/String;)V

    .line 11
    invoke-virtual {p1}, Landroidx/lifecycle/d0$a;->e()Landroidx/lifecycle/d0$b;

    .line 14
    move-result-object p1

    .line 15
    invoke-direct {p0, p1}, Landroidx/lifecycle/q0;->s(Landroidx/lifecycle/d0$b;)V

    .line 18
    return-void
.end method

.method public q(Landroidx/lifecycle/d0$b;)V
    .locals 1
    .param p1    # Landroidx/lifecycle/d0$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "Override [currentState]."
    .end annotation

    .prologue
    .line 1
    const-string v0, "state"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "markState"

    .line 8
    invoke-direct {p0, v0}, Landroidx/lifecycle/q0;->l(Ljava/lang/String;)V

    .line 11
    invoke-virtual {p0, p1}, Landroidx/lifecycle/q0;->v(Landroidx/lifecycle/d0$b;)V

    .line 14
    return-void
.end method

.method public v(Landroidx/lifecycle/d0$b;)V
    .locals 1
    .param p1    # Landroidx/lifecycle/d0$b;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "state"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "setCurrentState"

    .line 8
    invoke-direct {p0, v0}, Landroidx/lifecycle/q0;->l(Ljava/lang/String;)V

    .line 11
    invoke-direct {p0, p1}, Landroidx/lifecycle/q0;->s(Landroidx/lifecycle/d0$b;)V

    .line 14
    return-void
.end method
