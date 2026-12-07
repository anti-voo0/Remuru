.class public final Lcom/lzf/easyfloat/utils/g;
.super Ljava/lang/Object;
.source "LifecycleUtils.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLifecycleUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LifecycleUtils.kt\ncom/lzf/easyfloat/utils/LifecycleUtils\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,106:1\n211#2,2:107\n211#2,2:109\n*S KotlinDebug\n*F\n+ 1 LifecycleUtils.kt\ncom/lzf/easyfloat/utils/LifecycleUtils\n*L\n64#1:107,2\n83#1:109,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u00c0\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\t\u0010\u0008J%\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0010\r\u001a\u0004\u0018\u00010\u000cH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\n\u00a2\u0006\u0004\u0008\u0016\u0010\u0017R\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\u0008\u0018\u0010\u0019\u001a\u0004\u0008\u001a\u0010\u001b\"\u0004\u0008\u001c\u0010\u0015R\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u001fR\u001e\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\"\u0010#\u00a8\u0006%"
    }
    d2 = {
        "Lcom/lzf/easyfloat/utils/g;",
        "",
        "<init>",
        "()V",
        "Landroid/app/Activity;",
        "activity",
        "",
        "h",
        "(Landroid/app/Activity;)V",
        "g",
        "",
        "isShow",
        "",
        "tag",
        "n",
        "(ZLjava/lang/String;)Lkotlin/Unit;",
        "j",
        "()Landroid/app/Activity;",
        "Landroid/app/Application;",
        "application",
        "m",
        "(Landroid/app/Application;)V",
        "k",
        "()Z",
        "b",
        "Landroid/app/Application;",
        "i",
        "()Landroid/app/Application;",
        "l",
        "",
        "c",
        "I",
        "activityCount",
        "Ljava/lang/ref/WeakReference;",
        "d",
        "Ljava/lang/ref/WeakReference;",
        "mTopActivity",
        "easyfloat_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x5,
        0x1
    }
    xi = 0x30
.end annotation


# static fields
.field public static final a:Lcom/lzf/easyfloat/utils/g;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static b:Landroid/app/Application;

.field private static c:I

.field private static d:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/app/Activity;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/lzf/easyfloat/utils/g;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Lcom/lzf/easyfloat/utils/g;->a:Lcom/lzf/easyfloat/utils/g;

    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static final synthetic a(Lcom/lzf/easyfloat/utils/g;Landroid/app/Activity;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/lzf/easyfloat/utils/g;->g(Landroid/app/Activity;)V

    .line 4
    return-void
.end method

.method public static final synthetic b(Lcom/lzf/easyfloat/utils/g;Landroid/app/Activity;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/lzf/easyfloat/utils/g;->h(Landroid/app/Activity;)V

    .line 4
    return-void
.end method

.method public static final synthetic c()I
    .locals 1

    .prologue
    .line 1
    sget v0, Lcom/lzf/easyfloat/utils/g;->c:I

    .line 3
    return v0
.end method

.method public static final synthetic d()Ljava/lang/ref/WeakReference;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/lzf/easyfloat/utils/g;->d:Ljava/lang/ref/WeakReference;

    .line 3
    return-object v0
.end method

.method public static final synthetic e(I)V
    .locals 0

    .prologue
    .line 1
    sput p0, Lcom/lzf/easyfloat/utils/g;->c:I

    .line 3
    return-void
.end method

.method public static final synthetic f(Ljava/lang/ref/WeakReference;)V
    .locals 0

    .prologue
    .line 1
    sput-object p0, Lcom/lzf/easyfloat/utils/g;->d:Ljava/lang/ref/WeakReference;

    .line 3
    return-void
.end method

.method private final g(Landroid/app/Activity;)V
    .locals 7

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/app/Activity;->isFinishing()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    invoke-virtual {p0}, Lcom/lzf/easyfloat/utils/g;->k()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    goto/16 :goto_4

    .line 15
    :cond_0
    sget-object v0, Lcom/lzf/easyfloat/core/e;->a:Lcom/lzf/easyfloat/core/e;

    .line 17
    invoke-virtual {v0}, Lcom/lzf/easyfloat/core/e;->g()Ljava/util/concurrent/ConcurrentHashMap;

    .line 20
    move-result-object v0

    .line 21
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 24
    move-result-object v0

    .line 25
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 28
    move-result-object v0

    .line 29
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_7

    .line 35
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    move-result-object v1

    .line 39
    check-cast v1, Ljava/util/Map$Entry;

    .line 41
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 44
    move-result-object v2

    .line 45
    check-cast v2, Ljava/lang/String;

    .line 47
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 50
    move-result-object v1

    .line 51
    check-cast v1, Lcom/lzf/easyfloat/core/d;

    .line 53
    invoke-virtual {p1}, Landroid/app/Activity;->isFinishing()Z

    .line 56
    move-result v3

    .line 57
    const/4 v4, 0x1

    .line 58
    if-eqz v3, :cond_5

    .line 60
    invoke-virtual {v1}, Lcom/lzf/easyfloat/core/d;->u()Landroid/view/WindowManager$LayoutParams;

    .line 63
    move-result-object v3

    .line 64
    iget-object v3, v3, Landroid/view/WindowManager$LayoutParams;->token:Landroid/os/IBinder;

    .line 66
    if-nez v3, :cond_2

    .line 68
    goto :goto_2

    .line 69
    :cond_2
    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 72
    move-result-object v5

    .line 73
    const/4 v6, 0x0

    .line 74
    if-nez v5, :cond_3

    .line 76
    goto :goto_1

    .line 77
    :cond_3
    invoke-virtual {v5}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 80
    move-result-object v5

    .line 81
    if-nez v5, :cond_4

    .line 83
    goto :goto_1

    .line 84
    :cond_4
    invoke-virtual {v5}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    .line 87
    move-result-object v6

    .line 88
    :goto_1
    invoke-virtual {v3, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 91
    move-result v3

    .line 92
    if-eqz v3, :cond_5

    .line 94
    sget-object v3, Lcom/lzf/easyfloat/core/e;->a:Lcom/lzf/easyfloat/core/e;

    .line 96
    invoke-virtual {v3, v2, v4}, Lcom/lzf/easyfloat/core/e;->c(Ljava/lang/String;Z)Lkotlin/Unit;

    .line 99
    :cond_5
    :goto_2
    invoke-virtual {v1}, Lcom/lzf/easyfloat/core/d;->r()Lcom/lzf/easyfloat/data/FloatConfig;

    .line 102
    move-result-object v3

    .line 103
    sget-object v5, Lcom/lzf/easyfloat/utils/g;->a:Lcom/lzf/easyfloat/utils/g;

    .line 105
    invoke-virtual {v5}, Lcom/lzf/easyfloat/utils/g;->k()Z

    .line 108
    move-result v6

    .line 109
    if-nez v6, :cond_1

    .line 111
    invoke-virtual {v1}, Lcom/lzf/easyfloat/core/d;->r()Lcom/lzf/easyfloat/data/FloatConfig;

    .line 114
    move-result-object v1

    .line 115
    invoke-virtual {v1}, Lcom/lzf/easyfloat/data/FloatConfig;->getShowPattern()Ly7/a;

    .line 118
    move-result-object v1

    .line 119
    sget-object v6, Ly7/a;->CURRENT_ACTIVITY:Ly7/a;

    .line 121
    if-eq v1, v6, :cond_1

    .line 123
    invoke-virtual {v3}, Lcom/lzf/easyfloat/data/FloatConfig;->getShowPattern()Ly7/a;

    .line 126
    move-result-object v1

    .line 127
    sget-object v6, Ly7/a;->FOREGROUND:Ly7/a;

    .line 129
    if-eq v1, v6, :cond_6

    .line 131
    invoke-virtual {v3}, Lcom/lzf/easyfloat/data/FloatConfig;->getNeedShow$easyfloat_release()Z

    .line 134
    move-result v1

    .line 135
    if-eqz v1, :cond_6

    .line 137
    goto :goto_3

    .line 138
    :cond_6
    const/4 v4, 0x0

    .line 139
    :goto_3
    invoke-direct {v5, v4, v2}, Lcom/lzf/easyfloat/utils/g;->n(ZLjava/lang/String;)Lkotlin/Unit;

    .line 142
    goto :goto_0

    .line 143
    :cond_7
    :goto_4
    return-void
.end method

.method private final h(Landroid/app/Activity;)V
    .locals 5

    .prologue
    .line 1
    sget-object v0, Lcom/lzf/easyfloat/core/e;->a:Lcom/lzf/easyfloat/core/e;

    .line 3
    invoke-virtual {v0}, Lcom/lzf/easyfloat/core/e;->g()Ljava/util/concurrent/ConcurrentHashMap;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 14
    move-result-object v0

    .line 15
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_3

    .line 21
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Ljava/util/Map$Entry;

    .line 27
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 30
    move-result-object v2

    .line 31
    check-cast v2, Ljava/lang/String;

    .line 33
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 36
    move-result-object v1

    .line 37
    check-cast v1, Lcom/lzf/easyfloat/core/d;

    .line 39
    invoke-virtual {v1}, Lcom/lzf/easyfloat/core/d;->r()Lcom/lzf/easyfloat/data/FloatConfig;

    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v1}, Lcom/lzf/easyfloat/data/FloatConfig;->getShowPattern()Ly7/a;

    .line 46
    move-result-object v3

    .line 47
    sget-object v4, Ly7/a;->CURRENT_ACTIVITY:Ly7/a;

    .line 49
    if-ne v3, v4, :cond_1

    .line 51
    goto :goto_0

    .line 52
    :cond_1
    invoke-virtual {v1}, Lcom/lzf/easyfloat/data/FloatConfig;->getShowPattern()Ly7/a;

    .line 55
    move-result-object v3

    .line 56
    sget-object v4, Ly7/a;->BACKGROUND:Ly7/a;

    .line 58
    if-ne v3, v4, :cond_2

    .line 60
    sget-object v1, Lcom/lzf/easyfloat/utils/g;->a:Lcom/lzf/easyfloat/utils/g;

    .line 62
    const/4 v3, 0x0

    .line 63
    invoke-direct {v1, v3, v2}, Lcom/lzf/easyfloat/utils/g;->n(ZLjava/lang/String;)Lkotlin/Unit;

    .line 66
    goto :goto_0

    .line 67
    :cond_2
    invoke-virtual {v1}, Lcom/lzf/easyfloat/data/FloatConfig;->getNeedShow$easyfloat_release()Z

    .line 70
    move-result v3

    .line 71
    if-eqz v3, :cond_0

    .line 73
    sget-object v3, Lcom/lzf/easyfloat/utils/g;->a:Lcom/lzf/easyfloat/utils/g;

    .line 75
    invoke-virtual {v1}, Lcom/lzf/easyfloat/data/FloatConfig;->getFilterSet()Ljava/util/Set;

    .line 78
    move-result-object v1

    .line 79
    invoke-virtual {p1}, Landroid/app/Activity;->getComponentName()Landroid/content/ComponentName;

    .line 82
    move-result-object v4

    .line 83
    invoke-virtual {v4}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    .line 86
    move-result-object v4

    .line 87
    invoke-interface {v1, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 90
    move-result v1

    .line 91
    xor-int/lit8 v1, v1, 0x1

    .line 93
    invoke-direct {v3, v1, v2}, Lcom/lzf/easyfloat/utils/g;->n(ZLjava/lang/String;)Lkotlin/Unit;

    .line 96
    goto :goto_0

    .line 97
    :cond_3
    return-void
.end method

.method private final n(ZLjava/lang/String;)Lkotlin/Unit;
    .locals 6

    .prologue
    .line 1
    sget-object v0, Lcom/lzf/easyfloat/core/e;->a:Lcom/lzf/easyfloat/core/e;

    .line 3
    const/4 v4, 0x4

    .line 4
    const/4 v5, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    move v1, p1

    .line 7
    move-object v2, p2

    .line 8
    invoke-static/range {v0 .. v5}, Lcom/lzf/easyfloat/core/e;->j(Lcom/lzf/easyfloat/core/e;ZLjava/lang/String;ZILjava/lang/Object;)Lkotlin/Unit;

    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method static synthetic o(Lcom/lzf/easyfloat/utils/g;ZLjava/lang/String;ILjava/lang/Object;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 3
    if-eqz p3, :cond_0

    .line 5
    invoke-virtual {p0}, Lcom/lzf/easyfloat/utils/g;->k()Z

    .line 8
    move-result p1

    .line 9
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/lzf/easyfloat/utils/g;->n(ZLjava/lang/String;)Lkotlin/Unit;

    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method


# virtual methods
.method public final i()Landroid/app/Application;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/lzf/easyfloat/utils/g;->b:Landroid/app/Application;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    const-string v0, "application"

    .line 8
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 11
    const/4 v0, 0x0

    .line 12
    throw v0
.end method

.method public final j()Landroid/app/Activity;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/lzf/easyfloat/utils/g;->d:Ljava/lang/ref/WeakReference;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    return-object v0

    .line 7
    :cond_0
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Landroid/app/Activity;

    .line 13
    return-object v0
.end method

.method public final k()Z
    .locals 1

    .prologue
    .line 1
    sget v0, Lcom/lzf/easyfloat/utils/g;->c:I

    .line 3
    if-lez v0, :cond_0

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

.method public final l(Landroid/app/Application;)V
    .locals 1
    .param p1    # Landroid/app/Application;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "<set-?>"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    sput-object p1, Lcom/lzf/easyfloat/utils/g;->b:Landroid/app/Application;

    .line 8
    return-void
.end method

.method public final m(Landroid/app/Application;)V
    .locals 1
    .param p1    # Landroid/app/Application;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "application"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    sput-object p1, Lcom/lzf/easyfloat/utils/g;->b:Landroid/app/Application;

    .line 8
    new-instance v0, Lcom/lzf/easyfloat/utils/g$a;

    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 13
    invoke-virtual {p1, v0}, Landroid/app/Application;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    .line 16
    return-void
.end method
