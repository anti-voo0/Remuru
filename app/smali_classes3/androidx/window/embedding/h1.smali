.class public Landroidx/window/embedding/h1;
.super Ljava/lang/Object;
.source "OverlayControllerImpl.kt"


# annotations
.annotation build Landroidx/window/c;
    version = 0x8
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nOverlayControllerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OverlayControllerImpl.kt\nandroidx/window/embedding/OverlayControllerImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,322:1\n1#2:323\n774#3:324\n865#3,2:325\n1557#3:327\n1628#3,3:328\n774#3:331\n865#3,2:332\n*S KotlinDebug\n*F\n+ 1 OverlayControllerImpl.kt\nandroidx/window/embedding/OverlayControllerImpl\n*L\n275#1:324\n275#1:325,2\n135#1:327\n135#1:328,3\n286#1:331\n286#1:332,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010%\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0011\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u001d\u0010\u000c\u001a\u00020\u000b2\u000c\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\t0\u0008H\u0003\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u001b\u0010\u0012\u001a\u00020\u0011*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00020\u00150\u0014*\u0008\u0012\u0004\u0012\u00020\u00150\u0014H\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0013\u0010\u0019\u001a\u00020\u0018*\u00020\u0015H\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ9\u0010#\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\t2\u0008\u0010\u001c\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0001\u00a2\u0006\u0004\u0008#\u0010$J\u0019\u0010&\u001a\u0004\u0018\u00010\u000e2\u0006\u0010%\u001a\u00020\tH\u0011\u00a2\u0006\u0004\u0008&\u0010\'J\u001f\u0010)\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\t2\u0006\u0010(\u001a\u00020\u000eH\u0010\u00a2\u0006\u0004\u0008)\u0010*J-\u0010/\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\t2\u0006\u0010,\u001a\u00020+2\u000c\u0010.\u001a\u0008\u0012\u0004\u0012\u00020\u00180-H\u0016\u00a2\u0006\u0004\u0008/\u00100J\u001d\u00101\u001a\u00020\u000b2\u000c\u0010.\u001a\u0008\u0012\u0004\u0012\u00020\u00180-H\u0016\u00a2\u0006\u0004\u00081\u00102R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00083\u00104R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00085\u00106R\u0014\u0010:\u001a\u0002078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00088\u00109RF\u0010D\u001a\u0010\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020\u000e\u0018\u00010;2\u0014\u0010=\u001a\u0010\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020\u000e\u0018\u00010;8@@@X\u0081\u000e\u00a2\u0006\u0012\n\u0004\u0008>\u0010?\u001a\u0004\u0008@\u0010A\"\u0004\u0008B\u0010CR \u0010H\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e0E8\u0002X\u0083\u0004\u00a2\u0006\u0006\n\u0004\u0008F\u0010GR \u0010K\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e0I8\u0002X\u0083\u0004\u00a2\u0006\u0006\n\u0004\u0008/\u0010JR \u0010M\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00150I8\u0002X\u0083\u0004\u00a2\u0006\u0006\n\u0004\u0008L\u0010JR2\u0010O\u001a \u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00180-\u0012\u0010\u0012\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00150\u00140N0I8\u0002X\u0083\u0004\u00a2\u0006\u0006\n\u0004\u0008#\u0010J\u00a8\u0006P"
    }
    d2 = {
        "Landroidx/window/embedding/h1;",
        "",
        "Landroidx/window/extensions/embedding/ActivityEmbeddingComponent;",
        "embeddingExtension",
        "Landroidx/window/embedding/x;",
        "adapter",
        "<init>",
        "(Landroidx/window/extensions/embedding/ActivityEmbeddingComponent;Landroidx/window/embedding/x;)V",
        "",
        "",
        "lastOverlayTags",
        "",
        "i",
        "(Ljava/util/Set;)V",
        "Landroidx/window/embedding/y0;",
        "Landroidx/window/extensions/embedding/ParentContainerInfo;",
        "parentContainerInfo",
        "Landroidx/window/extensions/embedding/ActivityStackAttributes;",
        "o",
        "(Landroidx/window/embedding/y0;Landroidx/window/extensions/embedding/ParentContainerInfo;)Landroidx/window/extensions/embedding/ActivityStackAttributes;",
        "",
        "Landroidx/window/extensions/embedding/ActivityStack;",
        "k",
        "(Ljava/util/List;)Ljava/util/List;",
        "Landroidx/window/embedding/j1;",
        "p",
        "(Landroidx/window/extensions/embedding/ActivityStack;)Landroidx/window/embedding/j1;",
        "tag",
        "initialOverlayAttrs",
        "Landroidx/window/layout/w;",
        "windowMetrics",
        "Landroid/content/res/Configuration;",
        "configuration",
        "Landroidx/window/layout/v;",
        "windowLayoutInfo",
        "h",
        "(Ljava/lang/String;Landroidx/window/embedding/y0;Landroidx/window/layout/w;Landroid/content/res/Configuration;Landroidx/window/layout/v;)Landroidx/window/embedding/y0;",
        "overlayTag",
        "l",
        "(Ljava/lang/String;)Landroidx/window/embedding/y0;",
        "overlayAttributes",
        "q",
        "(Ljava/lang/String;Landroidx/window/embedding/y0;)V",
        "Ljava/util/concurrent/Executor;",
        "executor",
        "Landroidx/core/util/e;",
        "overlayInfoCallback",
        "f",
        "(Ljava/lang/String;Ljava/util/concurrent/Executor;Landroidx/core/util/e;)V",
        "m",
        "(Landroidx/core/util/e;)V",
        "a",
        "Landroidx/window/extensions/embedding/ActivityEmbeddingComponent;",
        "b",
        "Landroidx/window/embedding/x;",
        "Ljava/util/concurrent/locks/ReentrantLock;",
        "c",
        "Ljava/util/concurrent/locks/ReentrantLock;",
        "globalLock",
        "Lkotlin/Function1;",
        "Landroidx/window/embedding/z0;",
        "value",
        "d",
        "Lkotlin/jvm/functions/Function1;",
        "j",
        "()Lkotlin/jvm/functions/Function1;",
        "n",
        "(Lkotlin/jvm/functions/Function1;)V",
        "overlayAttributesCalculator",
        "",
        "e",
        "Ljava/util/Map;",
        "overlayTagToDefaultAttributesMap",
        "Landroid/util/ArrayMap;",
        "Landroid/util/ArrayMap;",
        "overlayTagToCurrentAttributesMap",
        "g",
        "overlayTagToContainerMap",
        "Landroidx/window/extensions/core/util/function/Consumer;",
        "overlayInfoToActivityStackCallbackMap",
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
        "SMAP\nOverlayControllerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OverlayControllerImpl.kt\nandroidx/window/embedding/OverlayControllerImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,322:1\n1#2:323\n774#3:324\n865#3,2:325\n1557#3:327\n1628#3,3:328\n774#3:331\n865#3,2:332\n*S KotlinDebug\n*F\n+ 1 OverlayControllerImpl.kt\nandroidx/window/embedding/OverlayControllerImpl\n*L\n275#1:324\n275#1:325,2\n135#1:327\n135#1:328,3\n286#1:331\n286#1:332,2\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Landroidx/window/extensions/embedding/ActivityEmbeddingComponent;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/window/embedding/x;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Ljava/util/concurrent/locks/ReentrantLock;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private d:Lkotlin/jvm/functions/Function1;
    .annotation build Landroidx/annotation/b0;
        value = "globalLock"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/window/embedding/z0;",
            "Landroidx/window/embedding/y0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private final e:Ljava/util/Map;
    .annotation build Landroidx/annotation/b0;
        value = "globalLock"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Landroidx/window/embedding/y0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Landroid/util/ArrayMap;
    .annotation build Landroidx/annotation/b0;
        value = "globalLock"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/ArrayMap<",
            "Ljava/lang/String;",
            "Landroidx/window/embedding/y0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final g:Landroid/util/ArrayMap;
    .annotation build Landroidx/annotation/b0;
        value = "globalLock"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/ArrayMap<",
            "Ljava/lang/String;",
            "Landroidx/window/extensions/embedding/ActivityStack;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final h:Landroid/util/ArrayMap;
    .annotation build Landroidx/annotation/b0;
        value = "globalLock"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/ArrayMap<",
            "Landroidx/core/util/e<",
            "Landroidx/window/embedding/j1;",
            ">;",
            "Landroidx/window/extensions/core/util/function/Consumer<",
            "Ljava/util/List<",
            "Landroidx/window/extensions/embedding/ActivityStack;",
            ">;>;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/window/extensions/embedding/ActivityEmbeddingComponent;Landroidx/window/embedding/x;)V
    .locals 1
    .param p1    # Landroidx/window/extensions/embedding/ActivityEmbeddingComponent;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/window/embedding/x;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "embeddingExtension"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "adapter"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    iput-object p1, p0, Landroidx/window/embedding/h1;->a:Landroidx/window/extensions/embedding/ActivityEmbeddingComponent;

    .line 16
    iput-object p2, p0, Landroidx/window/embedding/h1;->b:Landroidx/window/embedding/x;

    .line 18
    new-instance p2, Ljava/util/concurrent/locks/ReentrantLock;

    .line 20
    invoke-direct {p2}, Ljava/util/concurrent/locks/ReentrantLock;-><init>()V

    .line 23
    iput-object p2, p0, Landroidx/window/embedding/h1;->c:Ljava/util/concurrent/locks/ReentrantLock;

    .line 25
    new-instance p2, Landroid/util/ArrayMap;

    .line 27
    invoke-direct {p2}, Landroid/util/ArrayMap;-><init>()V

    .line 30
    iput-object p2, p0, Landroidx/window/embedding/h1;->e:Ljava/util/Map;

    .line 32
    new-instance p2, Landroid/util/ArrayMap;

    .line 34
    invoke-direct {p2}, Landroid/util/ArrayMap;-><init>()V

    .line 37
    iput-object p2, p0, Landroidx/window/embedding/h1;->f:Landroid/util/ArrayMap;

    .line 39
    new-instance p2, Landroid/util/ArrayMap;

    .line 41
    invoke-direct {p2}, Landroid/util/ArrayMap;-><init>()V

    .line 44
    iput-object p2, p0, Landroidx/window/embedding/h1;->g:Landroid/util/ArrayMap;

    .line 46
    new-instance p2, Landroid/util/ArrayMap;

    .line 48
    invoke-direct {p2}, Landroid/util/ArrayMap;-><init>()V

    .line 51
    iput-object p2, p0, Landroidx/window/embedding/h1;->h:Landroid/util/ArrayMap;

    .line 53
    sget-object p2, Landroidx/window/h;->b:Landroidx/window/h$a;

    .line 55
    invoke-virtual {p2}, Landroidx/window/h$a;->a()Landroidx/window/h;

    .line 58
    move-result-object p2

    .line 59
    const/16 v0, 0x8

    .line 61
    invoke-virtual {p2, v0}, Landroidx/window/h;->e(I)V

    .line 64
    new-instance p2, Landroidx/window/embedding/e1;

    .line 66
    invoke-direct {p2, p0}, Landroidx/window/embedding/e1;-><init>(Landroidx/window/embedding/h1;)V

    .line 69
    invoke-interface {p1, p2}, Landroidx/window/extensions/embedding/ActivityEmbeddingComponent;->setActivityStackAttributesCalculator(Landroidx/window/extensions/core/util/function/Function;)V

    .line 72
    new-instance p2, Landroidx/window/embedding/d1;

    .line 74
    new-instance v0, Landroidx/window/embedding/f1;

    .line 76
    invoke-direct {v0, p0}, Landroidx/window/embedding/f1;-><init>(Landroidx/window/embedding/h1;)V

    .line 79
    invoke-direct {p2, v0}, Landroidx/window/embedding/d1;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 82
    new-instance v0, Landroidx/media3/exoplayer/dash/offline/b;

    .line 84
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 87
    check-cast p2, Landroidx/window/extensions/core/util/function/Consumer;

    .line 89
    invoke-interface {p1, v0, p2}, Landroidx/window/extensions/embedding/ActivityEmbeddingComponent;->registerActivityStackCallback(Ljava/util/concurrent/Executor;Landroidx/window/extensions/core/util/function/Consumer;)V

    .line 92
    return-void
.end method

.method public static synthetic a(Ljava/lang/String;Landroidx/window/embedding/h1;Landroidx/core/util/e;Ljava/util/List;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/window/embedding/h1;->g(Ljava/lang/String;Landroidx/window/embedding/h1;Landroidx/core/util/e;Ljava/util/List;)V

    .line 4
    return-void
.end method

.method public static synthetic b(Landroidx/window/embedding/h1;Ljava/util/List;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/window/embedding/h1;->e(Landroidx/window/embedding/h1;Ljava/util/List;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Landroidx/window/embedding/h1;Landroidx/window/extensions/embedding/ActivityStackAttributesCalculatorParams;)Landroidx/window/extensions/embedding/ActivityStackAttributes;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/window/embedding/h1;->d(Landroidx/window/embedding/h1;Landroidx/window/extensions/embedding/ActivityStackAttributesCalculatorParams;)Landroidx/window/extensions/embedding/ActivityStackAttributes;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final d(Landroidx/window/embedding/h1;Landroidx/window/extensions/embedding/ActivityStackAttributesCalculatorParams;)Landroidx/window/extensions/embedding/ActivityStackAttributes;
    .locals 13

    .prologue
    .line 1
    const-string v6, "getLaunchOptions(...)"

    .line 3
    const-string v1, "getConfiguration(...)"

    .line 5
    const-string v2, "getWindowMetrics(...)"

    .line 7
    iget-object v7, p0, Landroidx/window/embedding/h1;->c:Ljava/util/concurrent/locks/ReentrantLock;

    .line 9
    invoke-interface {v7}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 12
    :try_start_0
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/ActivityStackAttributesCalculatorParams;->getParentContainerInfo()Landroidx/window/extensions/embedding/ParentContainerInfo;

    .line 15
    move-result-object v8

    .line 16
    const-string v3, "getParentContainerInfo(...)"

    .line 18
    invoke-static {v8, v3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    sget-object v3, Landroidx/window/layout/util/l;->a:Landroidx/window/layout/util/l$a;

    .line 23
    invoke-virtual {v3}, Landroidx/window/layout/util/l$a;->a()Landroidx/window/layout/util/l;

    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {v8}, Landroidx/window/extensions/embedding/ParentContainerInfo;->getConfiguration()Landroid/content/res/Configuration;

    .line 30
    move-result-object v4

    .line 31
    invoke-static {v4, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    invoke-virtual {v8}, Landroidx/window/extensions/embedding/ParentContainerInfo;->getWindowMetrics()Landroid/view/WindowMetrics;

    .line 37
    move-result-object v5

    .line 38
    invoke-static {v5, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    invoke-interface {v3, v4, v5}, Landroidx/window/layout/util/l;->b(Landroid/content/res/Configuration;Landroid/view/WindowMetrics;)F

    .line 44
    move-result v3

    .line 45
    sget-object v4, Landroidx/window/layout/z;->a:Landroidx/window/layout/z$a;

    .line 47
    invoke-virtual {v8}, Landroidx/window/extensions/embedding/ParentContainerInfo;->getWindowMetrics()Landroid/view/WindowMetrics;

    .line 50
    move-result-object v5

    .line 51
    invoke-static {v5, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    invoke-virtual {v4, v5, v3}, Landroidx/window/layout/z$a;->i(Landroid/view/WindowMetrics;F)Landroidx/window/layout/w;

    .line 57
    move-result-object v5

    .line 58
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/ActivityStackAttributesCalculatorParams;->getActivityStackTag()Ljava/lang/String;

    .line 61
    move-result-object v9

    .line 62
    const-string v10, "getActivityStackTag(...)"

    .line 64
    invoke-static {v9, v10}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 67
    sget-object v10, Landroidx/window/embedding/e;->a:Landroidx/window/embedding/e;

    .line 69
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/ActivityStackAttributesCalculatorParams;->getLaunchOptions()Landroid/os/Bundle;

    .line 72
    move-result-object v11

    .line 73
    invoke-static {v11, v6}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    invoke-virtual {v10, v11}, Landroidx/window/embedding/e;->c(Landroid/os/Bundle;)Landroidx/window/embedding/y0;

    .line 79
    move-result-object v11

    .line 80
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/ActivityStackAttributesCalculatorParams;->getParentContainerInfo()Landroidx/window/extensions/embedding/ParentContainerInfo;

    .line 83
    move-result-object v12

    .line 84
    invoke-virtual {v12}, Landroidx/window/extensions/embedding/ParentContainerInfo;->getWindowMetrics()Landroid/view/WindowMetrics;

    .line 87
    move-result-object v12

    .line 88
    invoke-static {v12, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 91
    invoke-virtual {v4, v12, v3}, Landroidx/window/layout/z$a;->i(Landroid/view/WindowMetrics;F)Landroidx/window/layout/w;

    .line 94
    move-result-object v3

    .line 95
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/ActivityStackAttributesCalculatorParams;->getParentContainerInfo()Landroidx/window/extensions/embedding/ParentContainerInfo;

    .line 98
    move-result-object v2

    .line 99
    invoke-virtual {v2}, Landroidx/window/extensions/embedding/ParentContainerInfo;->getConfiguration()Landroid/content/res/Configuration;

    .line 102
    move-result-object v4

    .line 103
    invoke-static {v4, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 106
    sget-object v1, Landroidx/window/layout/adapter/extensions/h;->a:Landroidx/window/layout/adapter/extensions/h;

    .line 108
    invoke-virtual {v8}, Landroidx/window/extensions/embedding/ParentContainerInfo;->getWindowLayoutInfo()Landroidx/window/extensions/layout/WindowLayoutInfo;

    .line 111
    move-result-object v2

    .line 112
    const-string v12, "getWindowLayoutInfo(...)"

    .line 114
    invoke-static {v2, v12}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 117
    invoke-virtual {v1, v5, v2}, Landroidx/window/layout/adapter/extensions/h;->c(Landroidx/window/layout/w;Landroidx/window/extensions/layout/WindowLayoutInfo;)Landroidx/window/layout/v;

    .line 120
    move-result-object v5

    .line 121
    move-object v0, p0

    .line 122
    move-object v1, v9

    .line 123
    move-object v2, v11

    .line 124
    invoke-virtual/range {v0 .. v5}, Landroidx/window/embedding/h1;->h(Ljava/lang/String;Landroidx/window/embedding/y0;Landroidx/window/layout/w;Landroid/content/res/Configuration;Landroidx/window/layout/v;)Landroidx/window/embedding/y0;

    .line 127
    move-result-object v1

    .line 128
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/ActivityStackAttributesCalculatorParams;->getLaunchOptions()Landroid/os/Bundle;

    .line 131
    move-result-object v2

    .line 132
    invoke-static {v2, v6}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 135
    invoke-virtual {v1}, Landroidx/window/embedding/y0;->a()Landroidx/window/embedding/l0;

    .line 138
    move-result-object v3

    .line 139
    invoke-virtual {v10, v2, v3}, Landroidx/window/embedding/e;->d(Landroid/os/Bundle;Landroidx/window/embedding/l0;)V

    .line 142
    invoke-direct {p0, v1, v8}, Landroidx/window/embedding/h1;->o(Landroidx/window/embedding/y0;Landroidx/window/extensions/embedding/ParentContainerInfo;)Landroidx/window/extensions/embedding/ActivityStackAttributes;

    .line 145
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 146
    invoke-interface {v7}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 149
    return-object v0

    .line 150
    :catchall_0
    move-exception v0

    .line 151
    invoke-interface {v7}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 154
    throw v0
.end method

.method private static final e(Landroidx/window/embedding/h1;Ljava/util/List;)Lkotlin/Unit;
    .locals 7

    .prologue
    .line 1
    const-string v0, "activityStacks"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/window/embedding/h1;->c:Ljava/util/concurrent/locks/ReentrantLock;

    .line 8
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 11
    :try_start_0
    iget-object v1, p0, Landroidx/window/embedding/h1;->g:Landroid/util/ArrayMap;

    .line 13
    invoke-virtual {v1}, Landroid/util/ArrayMap;->keySet()Ljava/util/Set;

    .line 16
    move-result-object v1

    .line 17
    const-string v2, "<get-keys>(...)"

    .line 19
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    iget-object v2, p0, Landroidx/window/embedding/h1;->g:Landroid/util/ArrayMap;

    .line 24
    invoke-virtual {v2}, Landroid/util/ArrayMap;->clear()V

    .line 27
    iget-object v2, p0, Landroidx/window/embedding/h1;->g:Landroid/util/ArrayMap;

    .line 29
    invoke-direct {p0, p1}, Landroidx/window/embedding/h1;->k(Ljava/util/List;)Ljava/util/List;

    .line 32
    move-result-object p1

    .line 33
    check-cast p1, Ljava/lang/Iterable;

    .line 35
    new-instance v3, Ljava/util/ArrayList;

    .line 37
    const/16 v4, 0xa

    .line 39
    invoke-static {p1, v4}, Lkotlin/collections/CollectionsKt;->d0(Ljava/lang/Iterable;I)I

    .line 42
    move-result v4

    .line 43
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 46
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 49
    move-result-object p1

    .line 50
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 53
    move-result v4

    .line 54
    if-eqz v4, :cond_0

    .line 56
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 59
    move-result-object v4

    .line 60
    check-cast v4, Landroidx/window/extensions/embedding/ActivityStack;

    .line 62
    new-instance v5, Lkotlin/Pair;

    .line 64
    invoke-virtual {v4}, Landroidx/window/extensions/embedding/ActivityStack;->getTag()Ljava/lang/String;

    .line 67
    move-result-object v6

    .line 68
    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 71
    invoke-direct {v5, v6, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 74
    invoke-interface {v3, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 77
    goto :goto_0

    .line 78
    :catchall_0
    move-exception p0

    .line 79
    goto :goto_1

    .line 80
    :cond_0
    invoke-static {v2, v3}, Lkotlin/collections/MapsKt;->w0(Ljava/util/Map;Ljava/lang/Iterable;)V

    .line 83
    invoke-direct {p0, v1}, Landroidx/window/embedding/h1;->i(Ljava/util/Set;)V

    .line 86
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 88
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 91
    return-object p0

    .line 92
    :goto_1
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 95
    throw p0
.end method

.method private static final g(Ljava/lang/String;Landroidx/window/embedding/h1;Landroidx/core/util/e;Ljava/util/List;)V
    .locals 3

    .prologue
    .line 1
    const-string v0, "activityStacks"

    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    check-cast p3, Ljava/lang/Iterable;

    .line 8
    new-instance v0, Ljava/util/ArrayList;

    .line 10
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 13
    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 16
    move-result-object p3

    .line 17
    :cond_0
    :goto_0
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_1

    .line 23
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    move-result-object v1

    .line 27
    move-object v2, v1

    .line 28
    check-cast v2, Landroidx/window/extensions/embedding/ActivityStack;

    .line 30
    invoke-virtual {v2}, Landroidx/window/extensions/embedding/ActivityStack;->getTag()Ljava/lang/String;

    .line 33
    move-result-object v2

    .line 34
    invoke-static {v2, p0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 37
    move-result v2

    .line 38
    if-eqz v2, :cond_0

    .line 40
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 43
    goto :goto_0

    .line 44
    :cond_1
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 47
    move-result p3

    .line 48
    const/4 v1, 0x1

    .line 49
    if-gt p3, v1, :cond_3

    .line 51
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 54
    move-result p3

    .line 55
    if-eqz p3, :cond_2

    .line 57
    new-instance p1, Landroidx/window/embedding/j1;

    .line 59
    const/4 p3, 0x0

    .line 60
    invoke-direct {p1, p0, p3, p3}, Landroidx/window/embedding/j1;-><init>(Ljava/lang/String;Landroidx/window/embedding/y0;Landroidx/window/embedding/h;)V

    .line 63
    goto :goto_1

    .line 64
    :cond_2
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    .line 67
    move-result-object p0

    .line 68
    check-cast p0, Landroidx/window/extensions/embedding/ActivityStack;

    .line 70
    invoke-direct {p1, p0}, Landroidx/window/embedding/h1;->p(Landroidx/window/extensions/embedding/ActivityStack;)Landroidx/window/embedding/j1;

    .line 73
    move-result-object p1

    .line 74
    :goto_1
    invoke-interface {p2, p1}, Landroidx/core/util/e;->accept(Ljava/lang/Object;)V

    .line 77
    return-void

    .line 78
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 80
    const-string p2, "There must be at most one overlay ActivityStack with "

    .line 82
    invoke-static {p2, p0}, Landroidx/camera/camera2/internal/q2;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 85
    move-result-object p0

    .line 86
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 89
    throw p1
.end method

.method private final i(Ljava/util/Set;)V
    .locals 4
    .annotation build Landroidx/annotation/b0;
        value = "globalLock"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/Set;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    goto :goto_2

    .line 8
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 10
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 13
    iget-object v1, p0, Landroidx/window/embedding/h1;->g:Landroid/util/ArrayMap;

    .line 15
    invoke-virtual {v1}, Landroid/util/ArrayMap;->keySet()Ljava/util/Set;

    .line 18
    move-result-object v1

    .line 19
    const-string v2, "<get-keys>(...)"

    .line 21
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 27
    move-result-object p1

    .line 28
    :cond_1
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_2

    .line 34
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    move-result-object v2

    .line 38
    check-cast v2, Ljava/lang/String;

    .line 40
    invoke-interface {v1, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 43
    move-result v3

    .line 44
    if-nez v3, :cond_1

    .line 46
    iget-object v3, p0, Landroidx/window/embedding/h1;->a:Landroidx/window/extensions/embedding/ActivityEmbeddingComponent;

    .line 48
    invoke-interface {v3, v2}, Landroidx/window/extensions/embedding/ActivityEmbeddingComponent;->getActivityStackToken(Ljava/lang/String;)Landroidx/window/extensions/embedding/ActivityStack$Token;

    .line 51
    move-result-object v3

    .line 52
    if-nez v3, :cond_1

    .line 54
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 57
    goto :goto_0

    .line 58
    :cond_2
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 61
    move-result-object p1

    .line 62
    const-string v0, "iterator(...)"

    .line 64
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 67
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 70
    move-result v0

    .line 71
    if-eqz v0, :cond_3

    .line 73
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 76
    move-result-object v0

    .line 77
    const-string v1, "next(...)"

    .line 79
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 82
    check-cast v0, Ljava/lang/String;

    .line 84
    iget-object v1, p0, Landroidx/window/embedding/h1;->e:Ljava/util/Map;

    .line 86
    invoke-interface {v1, v0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    iget-object v1, p0, Landroidx/window/embedding/h1;->f:Landroid/util/ArrayMap;

    .line 91
    invoke-virtual {v1, v0}, Landroid/util/ArrayMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    goto :goto_1

    .line 95
    :cond_3
    :goto_2
    return-void
.end method

.method private final k(Ljava/util/List;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Landroidx/window/extensions/embedding/ActivityStack;",
            ">;)",
            "Ljava/util/List<",
            "Landroidx/window/extensions/embedding/ActivityStack;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Ljava/lang/Iterable;

    .line 3
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 11
    move-result-object p1

    .line 12
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 18
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    move-result-object v1

    .line 22
    move-object v2, v1

    .line 23
    check-cast v2, Landroidx/window/extensions/embedding/ActivityStack;

    .line 25
    invoke-virtual {v2}, Landroidx/window/extensions/embedding/ActivityStack;->getTag()Ljava/lang/String;

    .line 28
    move-result-object v2

    .line 29
    if-eqz v2, :cond_0

    .line 31
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->a6(Ljava/lang/Iterable;)Ljava/util/List;

    .line 38
    move-result-object p1

    .line 39
    return-object p1
.end method

.method private final o(Landroidx/window/embedding/y0;Landroidx/window/extensions/embedding/ParentContainerInfo;)Landroidx/window/extensions/embedding/ActivityStackAttributes;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/window/extensions/embedding/ActivityStackAttributes$Builder;

    .line 3
    invoke-direct {v0}, Landroidx/window/extensions/embedding/ActivityStackAttributes$Builder;-><init>()V

    .line 6
    sget-object v1, Landroidx/window/embedding/l0;->d:Landroidx/window/embedding/l0$b;

    .line 8
    invoke-virtual {p1}, Landroidx/window/embedding/y0;->a()Landroidx/window/embedding/l0;

    .line 11
    move-result-object p1

    .line 12
    iget-object v2, p0, Landroidx/window/embedding/h1;->b:Landroidx/window/embedding/x;

    .line 14
    invoke-virtual {v2, p2}, Landroidx/window/embedding/x;->w(Landroidx/window/extensions/embedding/ParentContainerInfo;)Landroidx/window/embedding/k1;

    .line 17
    move-result-object p2

    .line 18
    invoke-virtual {v1, p1, p2}, Landroidx/window/embedding/l0$b;->c(Landroidx/window/embedding/l0;Landroidx/window/embedding/k1;)Landroidx/window/core/c;

    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1}, Landroidx/window/core/c;->j()Landroid/graphics/Rect;

    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {v0, p1}, Landroidx/window/extensions/embedding/ActivityStackAttributes$Builder;->setRelativeBounds(Landroid/graphics/Rect;)Landroidx/window/extensions/embedding/ActivityStackAttributes$Builder;

    .line 29
    move-result-object p1

    .line 30
    iget-object p2, p0, Landroidx/window/embedding/h1;->b:Landroidx/window/embedding/x;

    .line 32
    invoke-virtual {p2}, Landroidx/window/embedding/x;->X()Landroidx/window/extensions/embedding/WindowAttributes;

    .line 35
    move-result-object p2

    .line 36
    invoke-virtual {p1, p2}, Landroidx/window/extensions/embedding/ActivityStackAttributes$Builder;->setWindowAttributes(Landroidx/window/extensions/embedding/WindowAttributes;)Landroidx/window/extensions/embedding/ActivityStackAttributes$Builder;

    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/ActivityStackAttributes$Builder;->build()Landroidx/window/extensions/embedding/ActivityStackAttributes;

    .line 43
    move-result-object p1

    .line 44
    const-string p2, "build(...)"

    .line 46
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    return-object p1
.end method

.method private final p(Landroidx/window/extensions/embedding/ActivityStack;)Landroidx/window/embedding/j1;
    .locals 4

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/j1;

    .line 3
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/ActivityStack;->getTag()Ljava/lang/String;

    .line 6
    move-result-object v1

    .line 7
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 10
    iget-object v2, p0, Landroidx/window/embedding/h1;->f:Landroid/util/ArrayMap;

    .line 12
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/ActivityStack;->getTag()Ljava/lang/String;

    .line 15
    move-result-object v3

    .line 16
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 19
    invoke-virtual {v2, v3}, Landroid/util/ArrayMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    move-result-object v2

    .line 23
    check-cast v2, Landroidx/window/embedding/y0;

    .line 25
    iget-object v3, p0, Landroidx/window/embedding/h1;->b:Landroidx/window/embedding/x;

    .line 27
    invoke-virtual {v3, p1}, Landroidx/window/embedding/x;->v(Landroidx/window/extensions/embedding/ActivityStack;)Landroidx/window/embedding/h;

    .line 30
    move-result-object p1

    .line 31
    invoke-direct {v0, v1, v2, p1}, Landroidx/window/embedding/j1;-><init>(Ljava/lang/String;Landroidx/window/embedding/y0;Landroidx/window/embedding/h;)V

    .line 34
    return-object v0
.end method


# virtual methods
.method public f(Ljava/lang/String;Ljava/util/concurrent/Executor;Landroidx/core/util/e;)V
    .locals 2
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
    iget-object v0, p0, Landroidx/window/embedding/h1;->c:Ljava/util/concurrent/locks/ReentrantLock;

    .line 18
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 21
    :try_start_0
    new-instance v1, Landroidx/window/embedding/g1;

    .line 23
    invoke-direct {v1, p1, p0, p3}, Landroidx/window/embedding/g1;-><init>(Ljava/lang/String;Landroidx/window/embedding/h1;Landroidx/core/util/e;)V

    .line 26
    iget-object p1, p0, Landroidx/window/embedding/h1;->h:Landroid/util/ArrayMap;

    .line 28
    invoke-interface {p1, p3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    iget-object p1, p0, Landroidx/window/embedding/h1;->a:Landroidx/window/extensions/embedding/ActivityEmbeddingComponent;

    .line 33
    check-cast v1, Landroidx/window/extensions/core/util/function/Consumer;

    .line 35
    invoke-interface {p1, p2, v1}, Landroidx/window/extensions/embedding/ActivityEmbeddingComponent;->registerActivityStackCallback(Ljava/util/concurrent/Executor;Landroidx/window/extensions/core/util/function/Consumer;)V

    .line 38
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 43
    return-void

    .line 44
    :catchall_0
    move-exception p1

    .line 45
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 48
    throw p1
.end method

.method public final h(Ljava/lang/String;Landroidx/window/embedding/y0;Landroidx/window/layout/w;Landroid/content/res/Configuration;Landroidx/window/layout/v;)Landroidx/window/embedding/y0;
    .locals 6
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/window/embedding/y0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/window/layout/w;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroid/content/res/Configuration;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/window/layout/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "tag"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "windowMetrics"

    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "configuration"

    .line 13
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    const-string v0, "windowLayoutInfo"

    .line 18
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    invoke-virtual {p0, p1}, Landroidx/window/embedding/h1;->l(Ljava/lang/String;)Landroidx/window/embedding/y0;

    .line 24
    move-result-object v0

    .line 25
    if-nez v0, :cond_1

    .line 27
    if-eqz p2, :cond_0

    .line 29
    move-object v5, p2

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 33
    const-string p2, "Can\'t retrieve overlay attributes from launch options"

    .line 35
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 38
    throw p1

    .line 39
    :cond_1
    move-object v5, v0

    .line 40
    :goto_0
    invoke-virtual {p0}, Landroidx/window/embedding/h1;->j()Lkotlin/jvm/functions/Function1;

    .line 43
    move-result-object p2

    .line 44
    if-eqz p2, :cond_3

    .line 46
    new-instance v0, Landroidx/window/embedding/z0;

    .line 48
    move-object v4, p1

    .line 49
    move-object v1, p3

    .line 50
    move-object v2, p4

    .line 51
    move-object v3, p5

    .line 52
    invoke-direct/range {v0 .. v5}, Landroidx/window/embedding/z0;-><init>(Landroidx/window/layout/w;Landroid/content/res/Configuration;Landroidx/window/layout/v;Ljava/lang/String;Landroidx/window/embedding/y0;)V

    .line 55
    invoke-interface {p2, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    move-result-object p1

    .line 59
    check-cast p1, Landroidx/window/embedding/y0;

    .line 61
    if-nez p1, :cond_2

    .line 63
    goto :goto_1

    .line 64
    :cond_2
    move-object v5, p1

    .line 65
    goto :goto_1

    .line 66
    :cond_3
    move-object v4, p1

    .line 67
    :goto_1
    iget-object p1, p0, Landroidx/window/embedding/h1;->f:Landroid/util/ArrayMap;

    .line 69
    invoke-virtual {p1, v4, v5}, Landroid/util/ArrayMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    return-object v5
.end method

.method public final j()Lkotlin/jvm/functions/Function1;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/window/embedding/z0;",
            "Landroidx/window/embedding/y0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/embedding/h1;->c:Ljava/util/concurrent/locks/ReentrantLock;

    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 6
    :try_start_0
    iget-object v1, p0, Landroidx/window/embedding/h1;->d:Lkotlin/jvm/functions/Function1;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 11
    return-object v1

    .line 12
    :catchall_0
    move-exception v1

    .line 13
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 16
    throw v1
.end method

.method public l(Ljava/lang/String;)Landroidx/window/embedding/y0;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const-string v0, "overlayTag"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/window/embedding/h1;->e:Ljava/util/Map;

    .line 8
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Landroidx/window/embedding/y0;

    .line 14
    return-object p1
.end method

.method public m(Landroidx/core/util/e;)V
    .locals 2
    .param p1    # Landroidx/core/util/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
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
    iget-object v0, p0, Landroidx/window/embedding/h1;->c:Ljava/util/concurrent/locks/ReentrantLock;

    .line 8
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 11
    :try_start_0
    iget-object v1, p0, Landroidx/window/embedding/h1;->h:Landroid/util/ArrayMap;

    .line 13
    invoke-virtual {v1, p1}, Landroid/util/ArrayMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Landroidx/window/extensions/core/util/function/Consumer;

    .line 19
    if-eqz p1, :cond_0

    .line 21
    iget-object v1, p0, Landroidx/window/embedding/h1;->a:Landroidx/window/extensions/embedding/ActivityEmbeddingComponent;

    .line 23
    invoke-interface {v1, p1}, Landroidx/window/extensions/embedding/ActivityEmbeddingComponent;->unregisterActivityStackCallback(Landroidx/window/extensions/core/util/function/Consumer;)V

    .line 26
    goto :goto_0

    .line 27
    :catchall_0
    move-exception p1

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    :goto_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 34
    return-void

    .line 35
    :goto_1
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 38
    throw p1
.end method

.method public final n(Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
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
    iget-object v0, p0, Landroidx/window/embedding/h1;->c:Ljava/util/concurrent/locks/ReentrantLock;

    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 6
    :try_start_0
    iput-object p1, p0, Landroidx/window/embedding/h1;->d:Lkotlin/jvm/functions/Function1;

    .line 8
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 18
    throw p1
.end method

.method public q(Ljava/lang/String;Landroidx/window/embedding/y0;)V
    .locals 4
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/window/embedding/y0;
        .annotation build Lqd/l;
        .end annotation
    .end param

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
    iget-object v0, p0, Landroidx/window/embedding/h1;->c:Ljava/util/concurrent/locks/ReentrantLock;

    .line 13
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 16
    :try_start_0
    iget-object v1, p0, Landroidx/window/embedding/h1;->g:Landroid/util/ArrayMap;

    .line 18
    invoke-virtual {v1, p1}, Landroid/util/ArrayMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Landroidx/window/extensions/embedding/ActivityStack;

    .line 24
    if-eqz v1, :cond_0

    .line 26
    invoke-virtual {v1}, Landroidx/window/extensions/embedding/ActivityStack;->getActivityStackToken()Landroidx/window/extensions/embedding/ActivityStack$Token;

    .line 29
    move-result-object v1

    .line 30
    if-nez v1, :cond_1

    .line 32
    goto :goto_0

    .line 33
    :catchall_0
    move-exception p1

    .line 34
    goto :goto_1

    .line 35
    :cond_0
    :goto_0
    iget-object v1, p0, Landroidx/window/embedding/h1;->a:Landroidx/window/extensions/embedding/ActivityEmbeddingComponent;

    .line 37
    invoke-interface {v1, p1}, Landroidx/window/extensions/embedding/ActivityEmbeddingComponent;->getActivityStackToken(Ljava/lang/String;)Landroidx/window/extensions/embedding/ActivityStack$Token;

    .line 40
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    if-nez v1, :cond_1

    .line 43
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 46
    return-void

    .line 47
    :cond_1
    :try_start_1
    iget-object v2, p0, Landroidx/window/embedding/h1;->a:Landroidx/window/extensions/embedding/ActivityEmbeddingComponent;

    .line 49
    invoke-interface {v2, v1}, Landroidx/window/extensions/embedding/ActivityEmbeddingComponent;->getParentContainerInfo(Landroidx/window/extensions/embedding/ActivityStack$Token;)Landroidx/window/extensions/embedding/ParentContainerInfo;

    .line 52
    move-result-object v3

    .line 53
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 56
    invoke-direct {p0, p2, v3}, Landroidx/window/embedding/h1;->o(Landroidx/window/embedding/y0;Landroidx/window/extensions/embedding/ParentContainerInfo;)Landroidx/window/extensions/embedding/ActivityStackAttributes;

    .line 59
    move-result-object v3

    .line 60
    invoke-interface {v2, v1, v3}, Landroidx/window/extensions/embedding/ActivityEmbeddingComponent;->updateActivityStackAttributes(Landroidx/window/extensions/embedding/ActivityStack$Token;Landroidx/window/extensions/embedding/ActivityStackAttributes;)V

    .line 63
    iget-object v1, p0, Landroidx/window/embedding/h1;->e:Ljava/util/Map;

    .line 65
    invoke-interface {v1, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    iget-object v1, p0, Landroidx/window/embedding/h1;->f:Landroid/util/ArrayMap;

    .line 70
    invoke-interface {v1, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 75
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 78
    return-void

    .line 79
    :goto_1
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 82
    throw p1
.end method
