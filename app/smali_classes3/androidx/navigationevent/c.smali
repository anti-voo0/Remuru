.class public final Landroidx/navigationevent/c;
.super Ljava/lang/Object;
.source "NavigationEventDispatcher.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/navigationevent/c$a;,
        Landroidx/navigationevent/c$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0010\u000b\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010#\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u0000  2\u00020\u0001:\u0002\u0010$B\u001d\u0008\u0002\u0012\u0008\u0010\u0002\u001a\u0004\u0018\u00010\u0000\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006B\t\u0008\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0007B\u0011\u0008\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0008B\u0011\u0008\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0000\u00a2\u0006\u0004\u0008\u0005\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u0007J%\u0010\u0010\u001a\u00020\n2\n\u0010\r\u001a\u0006\u0012\u0002\u0008\u00030\u000c2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000eH\u0007\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u001b\u0010\u0012\u001a\u00020\n2\n\u0010\r\u001a\u0006\u0012\u0002\u0008\u00030\u000cH\u0000\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H\u0007\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000eH\u0007\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H\u0007\u00a2\u0006\u0004\u0008\u001a\u0010\u0017J)\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u000e2\u0008\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0000\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\'\u0010 \u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0000\u00a2\u0006\u0004\u0008 \u0010\u001fJ\u001f\u0010!\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u000eH\u0000\u00a2\u0006\u0004\u0008!\u0010\u0019J\u001f\u0010\"\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u000eH\u0000\u00a2\u0006\u0004\u0008\"\u0010\u0019J\u000f\u0010#\u001a\u00020\nH\u0007\u00a2\u0006\u0004\u0008#\u0010\u0007R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00008\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008$\u0010%R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010&R\u001c\u0010,\u001a\u00020\'8B@\u0002X\u0082\u000e\u00a2\u0006\u000c\n\u0004\u0008(\u0010)\u001a\u0004\u0008*\u0010+R*\u00101\u001a\u00020\'2\u0006\u0010-\u001a\u00020\'8F@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0016\u0010)\u001a\u0004\u0008.\u0010+\"\u0004\u0008/\u00100R\u001a\u00106\u001a\u0002028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0018\u00103\u001a\u0004\u00084\u00105R \u0010;\u001a\u0008\u0012\u0004\u0012\u00020\u0000078\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000b\u00108\u001a\u0004\u00089\u0010:R\u001e\u0010<\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u000c078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\"\u00108R\u001a\u0010=\u001a\u0008\u0012\u0004\u0012\u00020\u0014078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008!\u00108R\u0017\u0010B\u001a\u0008\u0012\u0004\u0012\u00020?0>8F\u00a2\u0006\u0006\u001a\u0004\u0008@\u0010AR\u0017\u0010E\u001a\u0008\u0012\u0004\u0012\u00020C0>8F\u00a2\u0006\u0006\u001a\u0004\u0008D\u0010A\u00a8\u0006F"
    }
    d2 = {
        "Landroidx/navigationevent/c;",
        "",
        "parent",
        "Landroidx/navigationevent/l;",
        "onBackCompletedFallback",
        "<init>",
        "(Landroidx/navigationevent/c;Landroidx/navigationevent/l;)V",
        "()V",
        "(Landroidx/navigationevent/l;)V",
        "(Landroidx/navigationevent/c;)V",
        "",
        "f",
        "Landroidx/navigationevent/e;",
        "handler",
        "",
        "priority",
        "b",
        "(Landroidx/navigationevent/e;I)V",
        "r",
        "(Landroidx/navigationevent/e;)V",
        "Landroidx/navigationevent/h;",
        "input",
        "d",
        "(Landroidx/navigationevent/h;)V",
        "e",
        "(Landroidx/navigationevent/h;I)V",
        "s",
        "direction",
        "Landroidx/navigationevent/b;",
        "event",
        "j",
        "(Landroidx/navigationevent/h;ILandroidx/navigationevent/b;)V",
        "i",
        "h",
        "g",
        "k",
        "a",
        "Landroidx/navigationevent/c;",
        "Landroidx/navigationevent/l;",
        "",
        "c",
        "Z",
        "p",
        "()Z",
        "isDisposed",
        "value",
        "q",
        "t",
        "(Z)V",
        "isEnabled",
        "Landroidx/navigationevent/i;",
        "Landroidx/navigationevent/i;",
        "n",
        "()Landroidx/navigationevent/i;",
        "sharedProcessor",
        "",
        "Ljava/util/Set;",
        "l",
        "()Ljava/util/Set;",
        "childDispatchers",
        "handlers",
        "inputs",
        "Lkotlinx/coroutines/flow/x0;",
        "Landroidx/navigationevent/j;",
        "o",
        "()Lkotlinx/coroutines/flow/x0;",
        "transitionState",
        "Landroidx/navigationevent/f;",
        "m",
        "history",
        "navigationevent"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final i:Landroidx/navigationevent/c$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final j:I = 0x0

.field public static final k:I = 0x1


# instance fields
.field private a:Landroidx/navigationevent/c;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final b:Landroidx/navigationevent/l;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private c:Z

.field private d:Z

.field private final e:Landroidx/navigationevent/i;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Landroidx/navigationevent/c;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final g:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Landroidx/navigationevent/e<",
            "*>;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final h:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Landroidx/navigationevent/h;",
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
    new-instance v0, Landroidx/navigationevent/c$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/navigationevent/c;->i:Landroidx/navigationevent/c$a;

    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 10
    invoke-direct {p0, v0, v0}, Landroidx/navigationevent/c;-><init>(Landroidx/navigationevent/c;Landroidx/navigationevent/l;)V

    return-void
.end method

.method public constructor <init>(Landroidx/navigationevent/c;)V
    .locals 1
    .param p1    # Landroidx/navigationevent/c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    const-string v0, "parent"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 12
    invoke-direct {p0, p1, v0}, Landroidx/navigationevent/c;-><init>(Landroidx/navigationevent/c;Landroidx/navigationevent/l;)V

    return-void
.end method

.method private constructor <init>(Landroidx/navigationevent/c;Landroidx/navigationevent/l;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/navigationevent/c;->a:Landroidx/navigationevent/c;

    .line 3
    iput-object p2, p0, Landroidx/navigationevent/c;->b:Landroidx/navigationevent/l;

    const/4 p2, 0x1

    .line 4
    iput-boolean p2, p0, Landroidx/navigationevent/c;->d:Z

    if-eqz p1, :cond_0

    .line 5
    iget-object p1, p1, Landroidx/navigationevent/c;->e:Landroidx/navigationevent/i;

    if-nez p1, :cond_1

    :cond_0
    new-instance p1, Landroidx/navigationevent/i;

    invoke-direct {p1}, Landroidx/navigationevent/i;-><init>()V

    :cond_1
    iput-object p1, p0, Landroidx/navigationevent/c;->e:Landroidx/navigationevent/i;

    .line 6
    new-instance p1, Ljava/util/LinkedHashSet;

    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object p1, p0, Landroidx/navigationevent/c;->f:Ljava/util/Set;

    .line 7
    new-instance p1, Ljava/util/LinkedHashSet;

    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object p1, p0, Landroidx/navigationevent/c;->g:Ljava/util/Set;

    .line 8
    new-instance p1, Ljava/util/LinkedHashSet;

    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object p1, p0, Landroidx/navigationevent/c;->h:Ljava/util/Set;

    .line 9
    iget-object p1, p0, Landroidx/navigationevent/c;->a:Landroidx/navigationevent/c;

    if-eqz p1, :cond_2

    iget-object p1, p1, Landroidx/navigationevent/c;->f:Ljava/util/Set;

    check-cast p1, Ljava/util/Collection;

    invoke-interface {p1, p0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    :cond_2
    return-void
.end method

.method public constructor <init>(Landroidx/navigationevent/l;)V
    .locals 1
    .param p1    # Landroidx/navigationevent/l;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    const-string v0, "onBackCompletedFallback"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 11
    invoke-direct {p0, v0, p1}, Landroidx/navigationevent/c;-><init>(Landroidx/navigationevent/c;Landroidx/navigationevent/l;)V

    return-void
.end method

.method public static synthetic c(Landroidx/navigationevent/c;Landroidx/navigationevent/e;IILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 3
    if-eqz p3, :cond_0

    .line 5
    const/4 p2, 0x1

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2}, Landroidx/navigationevent/c;->b(Landroidx/navigationevent/e;I)V

    .line 9
    return-void
.end method

.method private final f()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/navigationevent/c;->p()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 10
    const-string v1, "This NavigationEventDispatcher has already been disposed and cannot be used."

    .line 12
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 15
    throw v0
.end method

.method private final p()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigationevent/c;->a:Landroidx/navigationevent/c;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-direct {v0}, Landroidx/navigationevent/c;->p()Z

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-ne v0, v1, :cond_0

    .line 12
    return v1

    .line 13
    :cond_0
    iget-boolean v0, p0, Landroidx/navigationevent/c;->c:Z

    .line 15
    return v0
.end method


# virtual methods
.method public final a(Landroidx/navigationevent/e;)V
    .locals 1
    .param p1    # Landroidx/navigationevent/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/navigationevent/e<",
            "*>;)V"
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .prologue
    .line 1
    const-string v0, "handler"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const/4 v0, 0x1

    .line 7
    invoke-virtual {p0, p1, v0}, Landroidx/navigationevent/c;->b(Landroidx/navigationevent/e;I)V

    .line 10
    return-void
.end method

.method public final b(Landroidx/navigationevent/e;I)V
    .locals 1
    .param p1    # Landroidx/navigationevent/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/navigationevent/e<",
            "*>;I)V"
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .prologue
    .line 1
    const-string v0, "handler"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Landroidx/navigationevent/c;->f()V

    .line 9
    iget-object v0, p0, Landroidx/navigationevent/c;->g:Ljava/util/Set;

    .line 11
    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    iget-object v0, p0, Landroidx/navigationevent/c;->e:Landroidx/navigationevent/i;

    .line 19
    invoke-virtual {v0, p0, p1, p2}, Landroidx/navigationevent/i;->a(Landroidx/navigationevent/c;Landroidx/navigationevent/e;I)V

    .line 22
    :cond_0
    return-void
.end method

.method public final d(Landroidx/navigationevent/h;)V
    .locals 2
    .param p1    # Landroidx/navigationevent/h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .prologue
    .line 1
    const-string v0, "input"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Landroidx/navigationevent/c;->f()V

    .line 9
    iget-object v0, p0, Landroidx/navigationevent/c;->h:Ljava/util/Set;

    .line 11
    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    iget-object v0, p0, Landroidx/navigationevent/c;->e:Landroidx/navigationevent/i;

    .line 19
    const/4 v1, -0x1

    .line 20
    invoke-virtual {v0, p0, p1, v1}, Landroidx/navigationevent/i;->c(Landroidx/navigationevent/c;Landroidx/navigationevent/h;I)V

    .line 23
    :cond_0
    return-void
.end method

.method public final e(Landroidx/navigationevent/h;I)V
    .locals 1
    .param p1    # Landroidx/navigationevent/h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .prologue
    .line 1
    const-string v0, "input"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Landroidx/navigationevent/c;->f()V

    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p2, v0, :cond_1

    .line 12
    if-nez p2, :cond_0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const-string p1, "Unsupported priority value: "

    .line 17
    invoke-static {p1, p2}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 20
    move-result-object p1

    .line 21
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 23
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 26
    move-result-object p1

    .line 27
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 30
    throw p2

    .line 31
    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/navigationevent/c;->h:Ljava/util/Set;

    .line 33
    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_2

    .line 39
    iget-object v0, p0, Landroidx/navigationevent/c;->e:Landroidx/navigationevent/i;

    .line 41
    invoke-virtual {v0, p0, p1, p2}, Landroidx/navigationevent/i;->c(Landroidx/navigationevent/c;Landroidx/navigationevent/h;I)V

    .line 44
    :cond_2
    return-void
.end method

.method public final g(Landroidx/navigationevent/h;I)V
    .locals 1
    .param p1    # Landroidx/navigationevent/h;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "input"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Landroidx/navigationevent/c;->f()V

    .line 9
    invoke-virtual {p0}, Landroidx/navigationevent/c;->q()Z

    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 15
    return-void

    .line 16
    :cond_0
    iget-object v0, p0, Landroidx/navigationevent/c;->e:Landroidx/navigationevent/i;

    .line 18
    invoke-virtual {v0, p1, p2}, Landroidx/navigationevent/i;->d(Landroidx/navigationevent/h;I)V

    .line 21
    return-void
.end method

.method public final h(Landroidx/navigationevent/h;I)V
    .locals 2
    .param p1    # Landroidx/navigationevent/h;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "input"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Landroidx/navigationevent/c;->f()V

    .line 9
    invoke-virtual {p0}, Landroidx/navigationevent/c;->q()Z

    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 15
    return-void

    .line 16
    :cond_0
    iget-object v0, p0, Landroidx/navigationevent/c;->e:Landroidx/navigationevent/i;

    .line 18
    iget-object v1, p0, Landroidx/navigationevent/c;->b:Landroidx/navigationevent/l;

    .line 20
    invoke-virtual {v0, p1, p2, v1}, Landroidx/navigationevent/i;->e(Landroidx/navigationevent/h;ILandroidx/navigationevent/l;)V

    .line 23
    return-void
.end method

.method public final i(Landroidx/navigationevent/h;ILandroidx/navigationevent/b;)V
    .locals 1
    .param p1    # Landroidx/navigationevent/h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/navigationevent/b;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "input"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "event"

    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-direct {p0}, Landroidx/navigationevent/c;->f()V

    .line 14
    invoke-virtual {p0}, Landroidx/navigationevent/c;->q()Z

    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_0

    .line 20
    return-void

    .line 21
    :cond_0
    iget-object v0, p0, Landroidx/navigationevent/c;->e:Landroidx/navigationevent/i;

    .line 23
    invoke-virtual {v0, p1, p2, p3}, Landroidx/navigationevent/i;->f(Landroidx/navigationevent/h;ILandroidx/navigationevent/b;)V

    .line 26
    return-void
.end method

.method public final j(Landroidx/navigationevent/h;ILandroidx/navigationevent/b;)V
    .locals 1
    .param p1    # Landroidx/navigationevent/h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/navigationevent/b;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "input"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Landroidx/navigationevent/c;->f()V

    .line 9
    invoke-virtual {p0}, Landroidx/navigationevent/c;->q()Z

    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 15
    return-void

    .line 16
    :cond_0
    iget-object v0, p0, Landroidx/navigationevent/c;->e:Landroidx/navigationevent/i;

    .line 18
    invoke-virtual {v0, p1, p2, p3}, Landroidx/navigationevent/i;->g(Landroidx/navigationevent/h;ILandroidx/navigationevent/b;)V

    .line 21
    return-void
.end method

.method public final k()V
    .locals 6
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/navigationevent/c;->f()V

    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Landroidx/navigationevent/c;->c:Z

    .line 7
    new-instance v1, Lkotlin/collections/ArrayDeque;

    .line 9
    invoke-direct {v1}, Lkotlin/collections/ArrayDeque;-><init>()V

    .line 12
    invoke-interface {v1, p0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 15
    :goto_0
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 18
    move-result v2

    .line 19
    if-nez v2, :cond_3

    .line 21
    invoke-virtual {v1}, Lkotlin/collections/ArrayDeque;->removeFirst()Ljava/lang/Object;

    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Landroidx/navigationevent/c;

    .line 27
    iput-boolean v0, v2, Landroidx/navigationevent/c;->c:Z

    .line 29
    iget-object v3, v2, Landroidx/navigationevent/c;->f:Ljava/util/Set;

    .line 31
    check-cast v3, Ljava/lang/Iterable;

    .line 33
    invoke-static {v1, v3}, Lkotlin/collections/CollectionsKt;->s0(Ljava/util/Collection;Ljava/lang/Iterable;)Z

    .line 36
    iget-object v3, v2, Landroidx/navigationevent/c;->h:Ljava/util/Set;

    .line 38
    check-cast v3, Ljava/lang/Iterable;

    .line 40
    invoke-static {v3}, Lkotlin/collections/CollectionsKt;->a6(Ljava/lang/Iterable;)Ljava/util/List;

    .line 43
    move-result-object v3

    .line 44
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 47
    move-result-object v3

    .line 48
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 51
    move-result v4

    .line 52
    if-eqz v4, :cond_0

    .line 54
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 57
    move-result-object v4

    .line 58
    check-cast v4, Landroidx/navigationevent/h;

    .line 60
    iget-object v5, p0, Landroidx/navigationevent/c;->e:Landroidx/navigationevent/i;

    .line 62
    invoke-virtual {v5, v4}, Landroidx/navigationevent/i;->o(Landroidx/navigationevent/h;)V

    .line 65
    goto :goto_1

    .line 66
    :cond_0
    iget-object v3, v2, Landroidx/navigationevent/c;->h:Ljava/util/Set;

    .line 68
    invoke-interface {v3}, Ljava/util/Set;->clear()V

    .line 71
    iget-object v3, v2, Landroidx/navigationevent/c;->g:Ljava/util/Set;

    .line 73
    check-cast v3, Ljava/lang/Iterable;

    .line 75
    invoke-static {v3}, Lkotlin/collections/CollectionsKt;->a6(Ljava/lang/Iterable;)Ljava/util/List;

    .line 78
    move-result-object v3

    .line 79
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 82
    move-result-object v3

    .line 83
    :goto_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 86
    move-result v4

    .line 87
    if-eqz v4, :cond_1

    .line 89
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 92
    move-result-object v4

    .line 93
    check-cast v4, Landroidx/navigationevent/e;

    .line 95
    invoke-virtual {v4}, Landroidx/navigationevent/e;->x()V

    .line 98
    goto :goto_2

    .line 99
    :cond_1
    iget-object v3, v2, Landroidx/navigationevent/c;->g:Ljava/util/Set;

    .line 101
    invoke-interface {v3}, Ljava/util/Set;->clear()V

    .line 104
    iget-object v3, v2, Landroidx/navigationevent/c;->f:Ljava/util/Set;

    .line 106
    invoke-interface {v3}, Ljava/util/Set;->clear()V

    .line 109
    iget-object v3, v2, Landroidx/navigationevent/c;->a:Landroidx/navigationevent/c;

    .line 111
    if-eqz v3, :cond_2

    .line 113
    iget-object v3, v3, Landroidx/navigationevent/c;->f:Ljava/util/Set;

    .line 115
    if-eqz v3, :cond_2

    .line 117
    invoke-interface {v3, v2}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 120
    :cond_2
    const/4 v3, 0x0

    .line 121
    iput-object v3, v2, Landroidx/navigationevent/c;->a:Landroidx/navigationevent/c;

    .line 123
    goto :goto_0

    .line 124
    :cond_3
    return-void
.end method

.method public final l()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Landroidx/navigationevent/c;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigationevent/c;->f:Ljava/util/Set;

    .line 3
    return-object v0
.end method

.method public final m()Lkotlinx/coroutines/flow/x0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlinx/coroutines/flow/x0<",
            "Landroidx/navigationevent/f;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigationevent/c;->e:Landroidx/navigationevent/i;

    .line 3
    invoke-virtual {v0}, Landroidx/navigationevent/i;->j()Lkotlinx/coroutines/flow/x0;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final n()Landroidx/navigationevent/i;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigationevent/c;->e:Landroidx/navigationevent/i;

    .line 3
    return-object v0
.end method

.method public final o()Lkotlinx/coroutines/flow/x0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlinx/coroutines/flow/x0<",
            "Landroidx/navigationevent/j;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigationevent/c;->e:Landroidx/navigationevent/i;

    .line 3
    invoke-virtual {v0}, Landroidx/navigationevent/i;->l()Lkotlinx/coroutines/flow/x0;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final q()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigationevent/c;->a:Landroidx/navigationevent/c;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroidx/navigationevent/c;->q()Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    const/4 v0, 0x0

    .line 12
    return v0

    .line 13
    :cond_0
    iget-boolean v0, p0, Landroidx/navigationevent/c;->d:Z

    .line 15
    return v0
.end method

.method public final r(Landroidx/navigationevent/e;)V
    .locals 1
    .param p1    # Landroidx/navigationevent/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/navigationevent/e<",
            "*>;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "handler"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/navigationevent/c;->g:Ljava/util/Set;

    .line 8
    invoke-interface {v0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    iget-object v0, p0, Landroidx/navigationevent/c;->e:Landroidx/navigationevent/i;

    .line 16
    invoke-virtual {v0, p1}, Landroidx/navigationevent/i;->n(Landroidx/navigationevent/e;)V

    .line 19
    :cond_0
    return-void
.end method

.method public final s(Landroidx/navigationevent/h;)V
    .locals 1
    .param p1    # Landroidx/navigationevent/h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .prologue
    .line 1
    const-string v0, "input"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Landroidx/navigationevent/c;->f()V

    .line 9
    iget-object v0, p0, Landroidx/navigationevent/c;->h:Ljava/util/Set;

    .line 11
    invoke-interface {v0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    iget-object v0, p0, Landroidx/navigationevent/c;->e:Landroidx/navigationevent/i;

    .line 19
    invoke-virtual {v0, p1}, Landroidx/navigationevent/i;->o(Landroidx/navigationevent/h;)V

    .line 22
    :cond_0
    return-void
.end method

.method public final t(Z)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/navigationevent/c;->f()V

    .line 4
    iget-boolean v0, p0, Landroidx/navigationevent/c;->d:Z

    .line 6
    if-ne v0, p1, :cond_0

    .line 8
    return-void

    .line 9
    :cond_0
    iput-boolean p1, p0, Landroidx/navigationevent/c;->d:Z

    .line 11
    iget-object p1, p0, Landroidx/navigationevent/c;->e:Landroidx/navigationevent/i;

    .line 13
    invoke-virtual {p1}, Landroidx/navigationevent/i;->m()V

    .line 16
    return-void
.end method
