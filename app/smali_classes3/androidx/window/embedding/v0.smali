.class public final Landroidx/window/embedding/v0;
.super Ljava/lang/Object;
.source "ExtensionEmbeddingBackend.kt"

# interfaces
.implements Landroidx/window/embedding/j0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/window/embedding/v0$a;,
        Landroidx/window/embedding/v0$b;,
        Landroidx/window/embedding/v0$c;,
        Landroidx/window/embedding/v0$d;,
        Landroidx/window/embedding/v0$e;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nExtensionEmbeddingBackend.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtensionEmbeddingBackend.kt\nandroidx/window/embedding/ExtensionEmbeddingBackend\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,521:1\n1#2:522\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00d4\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0000\u0018\u0000 \u00162\u00020\u0001:\u0005PD[/UB\u001b\u0008\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000c\u001a\u00020\u000bH\u0003\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u0010H\u0017\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u001d\u0010\u0016\u001a\u00020\u00152\u000c\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u0010H\u0017\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0011H\u0017\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0011H\u0017\u00a2\u0006\u0004\u0008\u001b\u0010\u001aJ3\u0010\"\u001a\u00020\u00152\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001c2\u0012\u0010!\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020 0\u001f0\u001eH\u0016\u00a2\u0006\u0004\u0008\"\u0010#J#\u0010%\u001a\u00020\u00152\u0012\u0010$\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020 0\u001f0\u001eH\u0016\u00a2\u0006\u0004\u0008%\u0010&J\u0017\u0010\'\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\'\u0010(J\u001f\u0010-\u001a\u00020\u00082\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+H\u0017\u00a2\u0006\u0004\u0008-\u0010.J\u0017\u0010/\u001a\u00020\u00152\u0006\u0010*\u001a\u00020)H\u0017\u00a2\u0006\u0004\u0008/\u00100J#\u00105\u001a\u00020\u00152\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020301H\u0017\u00a2\u0006\u0004\u00085\u00106J\u000f\u00107\u001a\u00020\u0015H\u0017\u00a2\u0006\u0004\u00087\u00108J\u0019\u00109\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u00089\u0010\u000fJ\u001f\u0010=\u001a\u00020:2\u0006\u0010;\u001a\u00020:2\u0006\u0010<\u001a\u00020\rH\u0017\u00a2\u0006\u0004\u0008=\u0010>J\u001f\u0010A\u001a\u00020:2\u0006\u0010;\u001a\u00020:2\u0006\u0010@\u001a\u00020?H\u0017\u00a2\u0006\u0004\u0008A\u0010BJ\u001d\u0010D\u001a\u00020\u00152\u000c\u0010C\u001a\u0008\u0012\u0004\u0012\u00020\r0\u0010H\u0017\u00a2\u0006\u0004\u0008D\u0010\u0017J\u0017\u0010G\u001a\u00020\u00152\u0006\u0010F\u001a\u00020EH\u0017\u00a2\u0006\u0004\u0008G\u0010HJ\u000f\u0010I\u001a\u00020\u0015H\u0017\u00a2\u0006\u0004\u0008I\u00108J\u001f\u0010L\u001a\u00020\u00152\u0006\u0010J\u001a\u00020 2\u0006\u0010K\u001a\u000203H\u0017\u00a2\u0006\u0004\u0008L\u0010MJ#\u0010P\u001a\u00020\u00152\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00020N\u0012\u0004\u0012\u00020O01H\u0017\u00a2\u0006\u0004\u0008P\u00106J\u000f\u0010Q\u001a\u00020\u0015H\u0017\u00a2\u0006\u0004\u0008Q\u00108J\u001f\u0010U\u001a\u00020\u00152\u0006\u0010S\u001a\u00020R2\u0006\u0010T\u001a\u00020OH\u0017\u00a2\u0006\u0004\u0008U\u0010VJ-\u0010Y\u001a\u00020\u00152\u0006\u0010S\u001a\u00020R2\u0006\u0010\u001d\u001a\u00020\u001c2\u000c\u0010X\u001a\u0008\u0012\u0004\u0012\u00020W0\u001eH\u0017\u00a2\u0006\u0004\u0008Y\u0010ZJ\u001d\u0010[\u001a\u00020\u00152\u000c\u0010X\u001a\u0008\u0012\u0004\u0012\u00020W0\u001eH\u0017\u00a2\u0006\u0004\u0008[\u0010&J%\u0010]\u001a\u00020\u00152\u0006\u0010\u000c\u001a\u00020\u000b2\u000c\u0010!\u001a\u0008\u0012\u0004\u0012\u00020\\0\u001eH\u0017\u00a2\u0006\u0004\u0008]\u0010^J\u001d\u0010_\u001a\u00020\u00152\u000c\u0010!\u001a\u0008\u0012\u0004\u0012\u00020\\0\u001eH\u0017\u00a2\u0006\u0004\u0008_\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008P\u0010`R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0012\n\u0004\u0008/\u0010a\u001a\u0004\u0008b\u0010c\"\u0004\u0008d\u0010eR&\u0010l\u001a\u0008\u0012\u0004\u0012\u00020g0f8\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008D\u0010h\u0012\u0004\u0008k\u00108\u001a\u0004\u0008i\u0010jR\u0018\u0010o\u001a\u00060mR\u00020\u00008\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008[\u0010nR\u0014\u0010r\u001a\u00020p8\u0002X\u0083\u0004\u00a2\u0006\u0006\n\u0004\u00085\u0010qR\u001b\u0010w\u001a\u00020s8VX\u0096\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008I\u0010t\u001a\u0004\u0008u\u0010v\u00a8\u0006x"
    }
    d2 = {
        "Landroidx/window/embedding/v0;",
        "Landroidx/window/embedding/j0;",
        "Landroid/content/Context;",
        "applicationContext",
        "Landroidx/window/embedding/s0;",
        "embeddingExtension",
        "<init>",
        "(Landroid/content/Context;Landroidx/window/embedding/s0;)V",
        "",
        "G",
        "()Z",
        "Landroid/app/Activity;",
        "activity",
        "Landroidx/window/embedding/h;",
        "H",
        "(Landroid/app/Activity;)Landroidx/window/embedding/h;",
        "",
        "Landroidx/window/embedding/t0;",
        "B",
        "()Ljava/util/Set;",
        "rules",
        "",
        "h",
        "(Ljava/util/Set;)V",
        "rule",
        "u",
        "(Landroidx/window/embedding/t0;)V",
        "w",
        "Ljava/util/concurrent/Executor;",
        "executor",
        "Landroidx/core/util/e;",
        "",
        "Landroidx/window/embedding/f4;",
        "callback",
        "A",
        "(Landroid/app/Activity;Ljava/util/concurrent/Executor;Landroidx/core/util/e;)V",
        "consumer",
        "v",
        "(Landroidx/core/util/e;)V",
        "m",
        "(Landroid/app/Activity;)Z",
        "",
        "taskId",
        "Landroidx/window/embedding/i4;",
        "splitPinRule",
        "q",
        "(ILandroidx/window/embedding/i4;)Z",
        "c",
        "(I)V",
        "Lkotlin/Function1;",
        "Landroidx/window/embedding/b4;",
        "Landroidx/window/embedding/z3;",
        "calculator",
        "f",
        "(Lkotlin/jvm/functions/Function1;)V",
        "p",
        "()V",
        "z",
        "Landroid/os/Bundle;",
        "options",
        "activityStack",
        "j",
        "(Landroid/os/Bundle;Landroidx/window/embedding/h;)Landroid/os/Bundle;",
        "Landroidx/window/embedding/i1;",
        "overlayCreateParams",
        "n",
        "(Landroid/os/Bundle;Landroidx/window/embedding/i1;)Landroid/os/Bundle;",
        "activityStacks",
        "d",
        "Landroidx/window/embedding/r0;",
        "embeddingConfig",
        "l",
        "(Landroidx/window/embedding/r0;)V",
        "g",
        "splitInfo",
        "splitAttributes",
        "i",
        "(Landroidx/window/embedding/f4;Landroidx/window/embedding/z3;)V",
        "Landroidx/window/embedding/z0;",
        "Landroidx/window/embedding/y0;",
        "b",
        "o",
        "",
        "overlayTag",
        "overlayAttributes",
        "a",
        "(Ljava/lang/String;Landroidx/window/embedding/y0;)V",
        "Landroidx/window/embedding/j1;",
        "overlayInfoCallback",
        "k",
        "(Ljava/lang/String;Ljava/util/concurrent/Executor;Landroidx/core/util/e;)V",
        "e",
        "Landroidx/window/embedding/m;",
        "s",
        "(Landroid/app/Activity;Landroidx/core/util/e;)V",
        "r",
        "Landroid/content/Context;",
        "Landroidx/window/embedding/s0;",
        "I",
        "()Landroidx/window/embedding/s0;",
        "L",
        "(Landroidx/window/embedding/s0;)V",
        "Ljava/util/concurrent/CopyOnWriteArrayList;",
        "Landroidx/window/embedding/v0$e;",
        "Ljava/util/concurrent/CopyOnWriteArrayList;",
        "J",
        "()Ljava/util/concurrent/CopyOnWriteArrayList;",
        "K",
        "splitChangeCallbacks",
        "Landroidx/window/embedding/v0$c;",
        "Landroidx/window/embedding/v0$c;",
        "embeddingCallback",
        "Landroidx/window/embedding/v0$d;",
        "Landroidx/window/embedding/v0$d;",
        "ruleTracker",
        "Landroidx/window/embedding/c4$b;",
        "Lkotlin/Lazy;",
        "y",
        "()Landroidx/window/embedding/c4$b;",
        "splitSupportStatus",
        "window_release"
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
        "SMAP\nExtensionEmbeddingBackend.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtensionEmbeddingBackend.kt\nandroidx/window/embedding/ExtensionEmbeddingBackend\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,521:1\n1#2:522\n*E\n"
    }
.end annotation


# static fields
.field public static final h:Landroidx/window/embedding/v0$b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static volatile i:Landroidx/window/embedding/v0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private static final j:Ljava/util/concurrent/locks/ReentrantLock;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final k:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final b:Landroid/content/Context;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private c:Landroidx/window/embedding/s0;
    .annotation build Landroidx/annotation/b0;
        value = "globalLock"
    .end annotation

    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private final d:Ljava/util/concurrent/CopyOnWriteArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/CopyOnWriteArrayList<",
            "Landroidx/window/embedding/v0$e;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Landroidx/window/embedding/v0$c;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Landroidx/window/embedding/v0$d;
    .annotation build Landroidx/annotation/b0;
        value = "globalLock"
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final g:Lkotlin/Lazy;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "EmbeddingBackend"

    sput-object v0, Landroidx/window/embedding/v0;->k:Ljava/lang/String;

    .line 1
    new-instance v0, Landroidx/window/embedding/v0$b;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/window/embedding/v0;->h:Landroidx/window/embedding/v0$b;

    .line 8
    new-instance v0, Ljava/util/concurrent/locks/ReentrantLock;

    .line 10
    invoke-direct {v0}, Ljava/util/concurrent/locks/ReentrantLock;-><init>()V

    .line 13
    sput-object v0, Landroidx/window/embedding/v0;->j:Ljava/util/concurrent/locks/ReentrantLock;

    .line 15
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/window/embedding/s0;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/window/embedding/s0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    const-string v0, "applicationContext"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, Landroidx/window/embedding/v0;->b:Landroid/content/Context;

    .line 11
    iput-object p2, p0, Landroidx/window/embedding/v0;->c:Landroidx/window/embedding/s0;

    .line 13
    new-instance p1, Landroidx/window/embedding/v0$c;

    .line 15
    invoke-direct {p1, p0}, Landroidx/window/embedding/v0$c;-><init>(Landroidx/window/embedding/v0;)V

    .line 18
    iput-object p1, p0, Landroidx/window/embedding/v0;->e:Landroidx/window/embedding/v0$c;

    .line 20
    new-instance p2, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 22
    invoke-direct {p2}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    .line 25
    iput-object p2, p0, Landroidx/window/embedding/v0;->d:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 27
    iget-object p2, p0, Landroidx/window/embedding/v0;->c:Landroidx/window/embedding/s0;

    .line 29
    if-eqz p2, :cond_0

    .line 31
    invoke-interface {p2, p1}, Landroidx/window/embedding/s0;->t(Landroidx/window/embedding/s0$a;)V

    .line 34
    :cond_0
    new-instance p1, Landroidx/window/embedding/v0$d;

    .line 36
    invoke-direct {p1}, Landroidx/window/embedding/v0$d;-><init>()V

    .line 39
    iput-object p1, p0, Landroidx/window/embedding/v0;->f:Landroidx/window/embedding/v0$d;

    .line 41
    new-instance p1, Landroidx/window/embedding/u0;

    .line 43
    invoke-direct {p1, p0}, Landroidx/window/embedding/u0;-><init>(Landroidx/window/embedding/v0;)V

    .line 46
    invoke-static {p1}, Lkotlin/LazyKt;->c(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 49
    move-result-object p1

    .line 50
    iput-object p1, p0, Landroidx/window/embedding/v0;->g:Lkotlin/Lazy;

    .line 52
    return-void
.end method

.method public static synthetic C(Landroidx/window/embedding/v0;)Landroidx/window/embedding/c4$b;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/window/embedding/v0;->M(Landroidx/window/embedding/v0;)Landroidx/window/embedding/c4$b;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic D()Landroidx/window/embedding/v0;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/window/embedding/v0;->i:Landroidx/window/embedding/v0;

    .line 3
    return-object v0
.end method

.method public static final synthetic E()Ljava/util/concurrent/locks/ReentrantLock;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/window/embedding/v0;->j:Ljava/util/concurrent/locks/ReentrantLock;

    .line 3
    return-object v0
.end method

.method public static final synthetic F(Landroidx/window/embedding/v0;)V
    .locals 0

    .prologue
    .line 1
    sput-object p0, Landroidx/window/embedding/v0;->i:Landroidx/window/embedding/v0;

    .line 3
    return-void
.end method

.method private final G()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/embedding/v0;->c:Landroidx/window/embedding/s0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method private final H(Landroid/app/Activity;)Landroidx/window/embedding/h;
    .locals 3
    .annotation build Landroidx/annotation/b0;
        value = "globalLock"
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/embedding/v0;->e:Landroidx/window/embedding/v0$c;

    .line 3
    invoke-virtual {v0}, Landroidx/window/embedding/v0$c;->d()Ljava/util/List;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 10
    move-result-object v0

    .line 11
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_3

    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Landroidx/window/embedding/f4;

    .line 23
    invoke-virtual {v1, p1}, Landroidx/window/embedding/f4;->a(Landroid/app/Activity;)Z

    .line 26
    move-result v2

    .line 27
    if-nez v2, :cond_1

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    invoke-virtual {v1}, Landroidx/window/embedding/f4;->d()Landroidx/window/embedding/h;

    .line 33
    move-result-object v2

    .line 34
    invoke-virtual {v2, p1}, Landroidx/window/embedding/h;->a(Landroid/app/Activity;)Z

    .line 37
    move-result v2

    .line 38
    if-eqz v2, :cond_2

    .line 40
    invoke-virtual {v1}, Landroidx/window/embedding/f4;->d()Landroidx/window/embedding/h;

    .line 43
    move-result-object p1

    .line 44
    return-object p1

    .line 45
    :cond_2
    invoke-virtual {v1}, Landroidx/window/embedding/f4;->e()Landroidx/window/embedding/h;

    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {v2, p1}, Landroidx/window/embedding/h;->a(Landroid/app/Activity;)Z

    .line 52
    move-result v2

    .line 53
    if-eqz v2, :cond_0

    .line 55
    invoke-virtual {v1}, Landroidx/window/embedding/f4;->e()Landroidx/window/embedding/h;

    .line 58
    move-result-object p1

    .line 59
    return-object p1

    .line 60
    :cond_3
    const/4 p1, 0x0

    .line 61
    return-object p1
.end method

.method public static synthetic K()V
    .locals 0
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method private static final M(Landroidx/window/embedding/v0;)Landroidx/window/embedding/c4$b;
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/window/embedding/v0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    sget-object p0, Landroidx/window/embedding/c4$b;->d:Landroidx/window/embedding/c4$b;

    .line 9
    return-object p0

    .line 10
    :cond_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 12
    const/16 v1, 0x1f

    .line 14
    if-lt v0, v1, :cond_1

    .line 16
    sget-object v0, Landroidx/window/embedding/v0$a;->a:Landroidx/window/embedding/v0$a;

    .line 18
    iget-object p0, p0, Landroidx/window/embedding/v0;->b:Landroid/content/Context;

    .line 20
    invoke-virtual {v0, p0}, Landroidx/window/embedding/v0$a;->a(Landroid/content/Context;)Landroidx/window/embedding/c4$b;

    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :cond_1
    sget-object p0, Landroidx/window/embedding/c4$b;->c:Landroidx/window/embedding/c4$b;

    .line 27
    return-object p0
.end method


# virtual methods
.method public A(Landroid/app/Activity;Ljava/util/concurrent/Executor;Landroidx/core/util/e;)V
    .locals 2
    .param p1    # Landroid/app/Activity;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/concurrent/Executor;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/core/util/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Ljava/util/concurrent/Executor;",
            "Landroidx/core/util/e<",
            "Ljava/util/List<",
            "Landroidx/window/embedding/f4;",
            ">;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "activity"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "executor"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "callback"

    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    sget-object v0, Landroidx/window/embedding/v0;->j:Ljava/util/concurrent/locks/ReentrantLock;

    .line 18
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 21
    :try_start_0
    iget-object v1, p0, Landroidx/window/embedding/v0;->c:Landroidx/window/embedding/s0;

    .line 23
    if-nez v1, :cond_0

    .line 25
    sget-object p1, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 27
    invoke-interface {p3, p1}, Landroidx/core/util/e;->accept(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 33
    return-void

    .line 34
    :catchall_0
    move-exception p1

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    :try_start_1
    new-instance v1, Landroidx/window/embedding/v0$e;

    .line 38
    invoke-direct {v1, p1, p2, p3}, Landroidx/window/embedding/v0$e;-><init>(Landroid/app/Activity;Ljava/util/concurrent/Executor;Landroidx/core/util/e;)V

    .line 41
    iget-object p1, p0, Landroidx/window/embedding/v0;->d:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 43
    invoke-virtual {p1, v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 46
    iget-object p1, p0, Landroidx/window/embedding/v0;->e:Landroidx/window/embedding/v0$c;

    .line 48
    invoke-virtual {p1}, Landroidx/window/embedding/v0$c;->d()Ljava/util/List;

    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {v1, p1}, Landroidx/window/embedding/v0$e;->b(Ljava/util/List;)V

    .line 55
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 57
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 60
    return-void

    .line 61
    :goto_0
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 64
    throw p1
.end method

.method public B()Ljava/util/Set;
    .locals 2
    .annotation build Landroidx/annotation/b0;
        value = "globalLock"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Landroidx/window/embedding/t0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/window/embedding/v0;->j:Ljava/util/concurrent/locks/ReentrantLock;

    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 6
    :try_start_0
    iget-object v1, p0, Landroidx/window/embedding/v0;->f:Landroidx/window/embedding/v0$d;

    .line 8
    invoke-virtual {v1}, Landroidx/window/embedding/v0$d;->e()Landroidx/collection/d;

    .line 11
    move-result-object v1

    .line 12
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->f6(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 15
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 19
    return-object v1

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 24
    throw v1
.end method

.method public final I()Landroidx/window/embedding/s0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/embedding/v0;->c:Landroidx/window/embedding/s0;

    .line 3
    return-object v0
.end method

.method public final J()Ljava/util/concurrent/CopyOnWriteArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/concurrent/CopyOnWriteArrayList<",
            "Landroidx/window/embedding/v0$e;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/embedding/v0;->d:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 3
    return-object v0
.end method

.method public final L(Landroidx/window/embedding/s0;)V
    .locals 0
    .param p1    # Landroidx/window/embedding/s0;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/window/embedding/v0;->c:Landroidx/window/embedding/s0;

    .line 3
    return-void
.end method

.method public a(Ljava/lang/String;Landroidx/window/embedding/y0;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/window/embedding/y0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x8
    .end annotation

    .prologue
    .line 1
    const-string v0, "overlayTag"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "overlayAttributes"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    iget-object v0, p0, Landroidx/window/embedding/v0;->c:Landroidx/window/embedding/s0;

    .line 13
    if-eqz v0, :cond_0

    .line 15
    invoke-interface {v0, p1, p2}, Landroidx/window/embedding/s0;->a(Ljava/lang/String;Landroidx/window/embedding/y0;)V

    .line 18
    :cond_0
    return-void
.end method

.method public b(Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x8
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/window/embedding/z0;",
            "Landroidx/window/embedding/y0;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "calculator"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/window/embedding/v0;->c:Landroidx/window/embedding/s0;

    .line 8
    if-eqz v0, :cond_0

    .line 10
    invoke-interface {v0, p1}, Landroidx/window/embedding/s0;->b(Lkotlin/jvm/functions/Function1;)V

    .line 13
    :cond_0
    return-void
.end method

.method public c(I)V
    .locals 1
    .annotation build Landroidx/window/c;
        version = 0x5
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/embedding/v0;->c:Landroidx/window/embedding/s0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0, p1}, Landroidx/window/embedding/s0;->c(I)V

    .line 8
    :cond_0
    return-void
.end method

.method public d(Ljava/util/Set;)V
    .locals 1
    .param p1    # Ljava/util/Set;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x5
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Landroidx/window/embedding/h;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "activityStacks"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/window/embedding/v0;->c:Landroidx/window/embedding/s0;

    .line 8
    if-eqz v0, :cond_0

    .line 10
    invoke-interface {v0, p1}, Landroidx/window/embedding/s0;->d(Ljava/util/Set;)V

    .line 13
    :cond_0
    return-void
.end method

.method public e(Landroidx/core/util/e;)V
    .locals 1
    .param p1    # Landroidx/core/util/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x8
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/core/util/e<",
            "Landroidx/window/embedding/j1;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "overlayInfoCallback"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/window/embedding/v0;->c:Landroidx/window/embedding/s0;

    .line 8
    if-eqz v0, :cond_0

    .line 10
    invoke-interface {v0, p1}, Landroidx/window/embedding/s0;->e(Landroidx/core/util/e;)V

    .line 13
    :cond_0
    return-void
.end method

.method public f(Lkotlin/jvm/functions/Function1;)V
    .locals 2
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x2
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/window/embedding/b4;",
            "Landroidx/window/embedding/z3;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "calculator"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    sget-object v0, Landroidx/window/embedding/v0;->j:Ljava/util/concurrent/locks/ReentrantLock;

    .line 8
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 11
    :try_start_0
    iget-object v1, p0, Landroidx/window/embedding/v0;->c:Landroidx/window/embedding/s0;

    .line 13
    if-eqz v1, :cond_0

    .line 15
    invoke-interface {v1, p1}, Landroidx/window/embedding/s0;->f(Lkotlin/jvm/functions/Function1;)V

    .line 18
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 26
    return-void

    .line 27
    :goto_1
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 30
    throw p1
.end method

.method public g()V
    .locals 1
    .annotation build Landroidx/window/c;
        version = 0x3
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/embedding/v0;->c:Landroidx/window/embedding/s0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Landroidx/window/embedding/s0;->g()V

    .line 8
    :cond_0
    return-void
.end method

.method public h(Ljava/util/Set;)V
    .locals 2
    .param p1    # Ljava/util/Set;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/b0;
        value = "globalLock"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "+",
            "Landroidx/window/embedding/t0;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "rules"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    sget-object v0, Landroidx/window/embedding/v0;->j:Ljava/util/concurrent/locks/ReentrantLock;

    .line 8
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 11
    :try_start_0
    iget-object v1, p0, Landroidx/window/embedding/v0;->f:Landroidx/window/embedding/v0$d;

    .line 13
    invoke-virtual {v1, p1}, Landroidx/window/embedding/v0$d;->g(Ljava/util/Set;)V

    .line 16
    iget-object p1, p0, Landroidx/window/embedding/v0;->c:Landroidx/window/embedding/s0;

    .line 18
    if-eqz p1, :cond_0

    .line 20
    invoke-virtual {p0}, Landroidx/window/embedding/v0;->B()Ljava/util/Set;

    .line 23
    move-result-object v1

    .line 24
    invoke-interface {p1, v1}, Landroidx/window/embedding/s0;->h(Ljava/util/Set;)V

    .line 27
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    goto :goto_0

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    goto :goto_1

    .line 32
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 35
    return-void

    .line 36
    :goto_1
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 39
    throw p1
.end method

.method public i(Landroidx/window/embedding/f4;Landroidx/window/embedding/z3;)V
    .locals 1
    .param p1    # Landroidx/window/embedding/f4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/window/embedding/z3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x3
    .end annotation

    .prologue
    .line 1
    const-string v0, "splitInfo"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "splitAttributes"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    iget-object v0, p0, Landroidx/window/embedding/v0;->c:Landroidx/window/embedding/s0;

    .line 13
    if-eqz v0, :cond_0

    .line 15
    invoke-interface {v0, p1, p2}, Landroidx/window/embedding/s0;->i(Landroidx/window/embedding/f4;Landroidx/window/embedding/z3;)V

    .line 18
    :cond_0
    return-void
.end method

.method public j(Landroid/os/Bundle;Landroidx/window/embedding/h;)Landroid/os/Bundle;
    .locals 1
    .param p1    # Landroid/os/Bundle;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/window/embedding/h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x5
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "options"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "activityStack"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    iget-object v0, p0, Landroidx/window/embedding/v0;->c:Landroidx/window/embedding/s0;

    .line 13
    if-eqz v0, :cond_0

    .line 15
    invoke-interface {v0, p1, p2}, Landroidx/window/embedding/s0;->j(Landroid/os/Bundle;Landroidx/window/embedding/h;)Landroid/os/Bundle;

    .line 18
    move-result-object p1

    .line 19
    :cond_0
    return-object p1
.end method

.method public k(Ljava/lang/String;Ljava/util/concurrent/Executor;Landroidx/core/util/e;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/concurrent/Executor;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/core/util/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x8
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/concurrent/Executor;",
            "Landroidx/core/util/e<",
            "Landroidx/window/embedding/j1;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "overlayTag"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "executor"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "overlayInfoCallback"

    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    iget-object v0, p0, Landroidx/window/embedding/v0;->c:Landroidx/window/embedding/s0;

    .line 18
    if-eqz v0, :cond_0

    .line 20
    invoke-interface {v0, p1, p2, p3}, Landroidx/window/embedding/s0;->k(Ljava/lang/String;Ljava/util/concurrent/Executor;Landroidx/core/util/e;)V

    .line 23
    return-void

    .line 24
    :cond_0
    new-instance p2, Landroidx/window/embedding/j1;

    .line 26
    const/4 v0, 0x0

    .line 27
    invoke-direct {p2, p1, v0, v0}, Landroidx/window/embedding/j1;-><init>(Ljava/lang/String;Landroidx/window/embedding/y0;Landroidx/window/embedding/h;)V

    .line 30
    invoke-interface {p3, p2}, Landroidx/core/util/e;->accept(Ljava/lang/Object;)V

    .line 33
    return-void
.end method

.method public l(Landroidx/window/embedding/r0;)V
    .locals 1
    .param p1    # Landroidx/window/embedding/r0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x5
    .end annotation

    .prologue
    .line 1
    const-string v0, "embeddingConfig"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/window/embedding/v0;->c:Landroidx/window/embedding/s0;

    .line 8
    if-eqz v0, :cond_0

    .line 10
    invoke-interface {v0, p1}, Landroidx/window/embedding/s0;->l(Landroidx/window/embedding/r0;)V

    .line 13
    :cond_0
    return-void
.end method

.method public m(Landroid/app/Activity;)Z
    .locals 1
    .param p1    # Landroid/app/Activity;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "activity"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/window/embedding/v0;->c:Landroidx/window/embedding/s0;

    .line 8
    if-eqz v0, :cond_0

    .line 10
    invoke-interface {v0, p1}, Landroidx/window/embedding/s0;->m(Landroid/app/Activity;)Z

    .line 13
    move-result p1

    .line 14
    return p1

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    return p1
.end method

.method public n(Landroid/os/Bundle;Landroidx/window/embedding/i1;)Landroid/os/Bundle;
    .locals 1
    .param p1    # Landroid/os/Bundle;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/window/embedding/i1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x8
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "options"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "overlayCreateParams"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    iget-object v0, p0, Landroidx/window/embedding/v0;->c:Landroidx/window/embedding/s0;

    .line 13
    if-eqz v0, :cond_0

    .line 15
    invoke-interface {v0, p1, p2}, Landroidx/window/embedding/s0;->n(Landroid/os/Bundle;Landroidx/window/embedding/i1;)Landroid/os/Bundle;

    .line 18
    move-result-object p1

    .line 19
    :cond_0
    return-object p1
.end method

.method public o()V
    .locals 1
    .annotation build Landroidx/window/c;
        version = 0x8
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/embedding/v0;->c:Landroidx/window/embedding/s0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Landroidx/window/embedding/s0;->o()V

    .line 8
    :cond_0
    return-void
.end method

.method public p()V
    .locals 2
    .annotation build Landroidx/window/c;
        version = 0x2
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/window/embedding/v0;->j:Ljava/util/concurrent/locks/ReentrantLock;

    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 6
    :try_start_0
    iget-object v1, p0, Landroidx/window/embedding/v0;->c:Landroidx/window/embedding/s0;

    .line 8
    if-eqz v1, :cond_0

    .line 10
    invoke-interface {v1}, Landroidx/window/embedding/s0;->p()V

    .line 13
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception v1

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 21
    return-void

    .line 22
    :goto_1
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 25
    throw v1
.end method

.method public q(ILandroidx/window/embedding/i4;)Z
    .locals 1
    .param p2    # Landroidx/window/embedding/i4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x5
    .end annotation

    .prologue
    .line 1
    const-string v0, "splitPinRule"

    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/window/embedding/v0;->c:Landroidx/window/embedding/s0;

    .line 8
    if-eqz v0, :cond_0

    .line 10
    invoke-interface {v0, p1, p2}, Landroidx/window/embedding/s0;->q(ILandroidx/window/embedding/i4;)Z

    .line 13
    move-result p1

    .line 14
    return p1

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    return p1
.end method

.method public r(Landroidx/core/util/e;)V
    .locals 1
    .param p1    # Landroidx/core/util/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x6
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/core/util/e<",
            "Landroidx/window/embedding/m;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "callback"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/window/embedding/v0;->c:Landroidx/window/embedding/s0;

    .line 8
    if-eqz v0, :cond_0

    .line 10
    invoke-interface {v0, p1}, Landroidx/window/embedding/s0;->r(Landroidx/core/util/e;)V

    .line 13
    :cond_0
    return-void
.end method

.method public s(Landroid/app/Activity;Landroidx/core/util/e;)V
    .locals 1
    .param p1    # Landroid/app/Activity;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/core/util/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x6
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Landroidx/core/util/e<",
            "Landroidx/window/embedding/m;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "activity"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "callback"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    iget-object v0, p0, Landroidx/window/embedding/v0;->c:Landroidx/window/embedding/s0;

    .line 13
    if-eqz v0, :cond_0

    .line 15
    invoke-interface {v0, p1, p2}, Landroidx/window/embedding/s0;->s(Landroid/app/Activity;Landroidx/core/util/e;)V

    .line 18
    :cond_0
    return-void
.end method

.method public u(Landroidx/window/embedding/t0;)V
    .locals 5
    .param p1    # Landroidx/window/embedding/t0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/b0;
        value = "globalLock"
    .end annotation

    .prologue
    .line 1
    const-string v0, "rule"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    sget-object v0, Landroidx/window/embedding/v0;->j:Ljava/util/concurrent/locks/ReentrantLock;

    .line 8
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 11
    :try_start_0
    iget-object v1, p0, Landroidx/window/embedding/v0;->f:Landroidx/window/embedding/v0$d;

    .line 13
    invoke-virtual {v1, p1}, Landroidx/window/embedding/v0$d;->d(Landroidx/window/embedding/t0;)Z

    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_0

    .line 19
    iget-object v1, p0, Landroidx/window/embedding/v0;->f:Landroidx/window/embedding/v0$d;

    .line 21
    const/4 v2, 0x0

    .line 22
    const/4 v3, 0x0

    .line 23
    const/4 v4, 0x2

    .line 24
    invoke-static {v1, p1, v3, v4, v2}, Landroidx/window/embedding/v0$d;->b(Landroidx/window/embedding/v0$d;Landroidx/window/embedding/t0;ZILjava/lang/Object;)V

    .line 27
    iget-object p1, p0, Landroidx/window/embedding/v0;->c:Landroidx/window/embedding/s0;

    .line 29
    if-eqz p1, :cond_0

    .line 31
    invoke-virtual {p0}, Landroidx/window/embedding/v0;->B()Ljava/util/Set;

    .line 34
    move-result-object v1

    .line 35
    invoke-interface {p1, v1}, Landroidx/window/embedding/s0;->h(Ljava/util/Set;)V

    .line 38
    goto :goto_0

    .line 39
    :catchall_0
    move-exception p1

    .line 40
    goto :goto_1

    .line 41
    :cond_0
    :goto_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 46
    return-void

    .line 47
    :goto_1
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 50
    throw p1
.end method

.method public v(Landroidx/core/util/e;)V
    .locals 4
    .param p1    # Landroidx/core/util/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/core/util/e<",
            "Ljava/util/List<",
            "Landroidx/window/embedding/f4;",
            ">;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "consumer"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    sget-object v0, Landroidx/window/embedding/v0;->j:Ljava/util/concurrent/locks/ReentrantLock;

    .line 8
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 11
    :try_start_0
    iget-object v1, p0, Landroidx/window/embedding/v0;->d:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 13
    invoke-virtual {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 16
    move-result-object v1

    .line 17
    const-string v2, "iterator(...)"

    .line 19
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_1

    .line 28
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    move-result-object v2

    .line 32
    check-cast v2, Landroidx/window/embedding/v0$e;

    .line 34
    invoke-virtual {v2}, Landroidx/window/embedding/v0$e;->d()Landroidx/core/util/e;

    .line 37
    move-result-object v3

    .line 38
    invoke-static {v3, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 41
    move-result v3

    .line 42
    if-eqz v3, :cond_0

    .line 44
    iget-object p1, p0, Landroidx/window/embedding/v0;->d:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 46
    invoke-virtual {p1, v2}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 49
    goto :goto_0

    .line 50
    :catchall_0
    move-exception p1

    .line 51
    goto :goto_1

    .line 52
    :cond_1
    :goto_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 54
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 57
    return-void

    .line 58
    :goto_1
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 61
    throw p1
.end method

.method public w(Landroidx/window/embedding/t0;)V
    .locals 2
    .param p1    # Landroidx/window/embedding/t0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/b0;
        value = "globalLock"
    .end annotation

    .prologue
    .line 1
    const-string v0, "rule"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    sget-object v0, Landroidx/window/embedding/v0;->j:Ljava/util/concurrent/locks/ReentrantLock;

    .line 8
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 11
    :try_start_0
    iget-object v1, p0, Landroidx/window/embedding/v0;->f:Landroidx/window/embedding/v0$d;

    .line 13
    invoke-virtual {v1, p1}, Landroidx/window/embedding/v0$d;->d(Landroidx/window/embedding/t0;)Z

    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 19
    iget-object v1, p0, Landroidx/window/embedding/v0;->f:Landroidx/window/embedding/v0$d;

    .line 21
    invoke-virtual {v1, p1}, Landroidx/window/embedding/v0$d;->f(Landroidx/window/embedding/t0;)V

    .line 24
    iget-object p1, p0, Landroidx/window/embedding/v0;->c:Landroidx/window/embedding/s0;

    .line 26
    if-eqz p1, :cond_0

    .line 28
    invoke-virtual {p0}, Landroidx/window/embedding/v0;->B()Ljava/util/Set;

    .line 31
    move-result-object v1

    .line 32
    invoke-interface {p1, v1}, Landroidx/window/embedding/s0;->h(Ljava/util/Set;)V

    .line 35
    goto :goto_0

    .line 36
    :catchall_0
    move-exception p1

    .line 37
    goto :goto_1

    .line 38
    :cond_0
    :goto_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 43
    return-void

    .line 44
    :goto_1
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 47
    throw p1
.end method

.method public y()Landroidx/window/embedding/c4$b;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/embedding/v0;->g:Lkotlin/Lazy;

    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/window/embedding/c4$b;

    .line 9
    return-object v0
.end method

.method public z(Landroid/app/Activity;)Landroidx/window/embedding/h;
    .locals 4
    .param p1    # Landroid/app/Activity;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const-string v0, "activity"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    sget-object v0, Landroidx/window/embedding/v0;->j:Ljava/util/concurrent/locks/ReentrantLock;

    .line 8
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 11
    :try_start_0
    iget-object v1, p0, Landroidx/window/embedding/v0;->e:Landroidx/window/embedding/v0$c;

    .line 13
    invoke-virtual {v1}, Landroidx/window/embedding/v0$c;->c()Ljava/util/List;

    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Ljava/lang/Iterable;

    .line 19
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 22
    move-result-object v1

    .line 23
    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_1

    .line 29
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    move-result-object v2

    .line 33
    move-object v3, v2

    .line 34
    check-cast v3, Landroidx/window/embedding/h;

    .line 36
    invoke-virtual {v3, p1}, Landroidx/window/embedding/h;->a(Landroid/app/Activity;)Z

    .line 39
    move-result v3

    .line 40
    if-eqz v3, :cond_0

    .line 42
    goto :goto_0

    .line 43
    :catchall_0
    move-exception p1

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    const/4 v2, 0x0

    .line 46
    :goto_0
    check-cast v2, Landroidx/window/embedding/h;

    .line 48
    if-nez v2, :cond_2

    .line 50
    invoke-direct {p0, p1}, Landroidx/window/embedding/v0;->H(Landroid/app/Activity;)Landroidx/window/embedding/h;

    .line 53
    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 54
    :cond_2
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 57
    return-object v2

    .line 58
    :goto_1
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 61
    throw p1
.end method
