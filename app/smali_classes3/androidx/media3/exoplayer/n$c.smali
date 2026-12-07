.class final Landroidx/media3/exoplayer/n$c;
.super Ljava/lang/Object;
.source "DefaultSuitableOutputChecker.java"

# interfaces
.implements Landroidx/media3/exoplayer/h6;


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x23
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "c"
.end annotation


# static fields
.field private static final e:Landroid/media/RouteDiscoveryPreference;


# instance fields
.field private a:Landroid/media/MediaRouter2;

.field private b:Landroid/media/MediaRouter2$RouteCallback;

.field private c:Landroid/media/MediaRouter2$ControllerCallback;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private d:Landroidx/media3/common/util/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/media3/common/util/g<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Landroidx/media3/exoplayer/z;->a()V

    .line 4
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    .line 7
    move-result-object v0

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-static {v0, v1}, Landroidx/media3/exoplayer/y;->a(Ljava/util/List;Z)Landroid/media/RouteDiscoveryPreference$Builder;

    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0}, Landroidx/media3/exoplayer/t;->a(Landroid/media/RouteDiscoveryPreference$Builder;)Landroid/media/RouteDiscoveryPreference;

    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Landroidx/media3/exoplayer/n$c;->e:Landroid/media/RouteDiscoveryPreference;

    .line 19
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method constructor <init>(Landroidx/media3/exoplayer/n$a;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static c(Landroidx/media3/exoplayer/n$c;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/n$c;->a:Landroid/media/MediaRouter2;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {v0}, Landroidx/media3/exoplayer/c0;->a(Ljava/lang/Object;)Landroid/media/MediaRouter2;

    .line 9
    move-result-object v0

    .line 10
    iget-object v1, p0, Landroidx/media3/exoplayer/n$c;->c:Landroid/media/MediaRouter2$ControllerCallback;

    .line 12
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    invoke-static {v1}, Landroidx/media3/exoplayer/u;->a(Ljava/lang/Object;)Landroid/media/MediaRouter2$ControllerCallback;

    .line 18
    move-result-object v1

    .line 19
    invoke-static {v0, v1}, Landroidx/media3/exoplayer/v;->a(Landroid/media/MediaRouter2;Landroid/media/MediaRouter2$ControllerCallback;)V

    .line 22
    const/4 v0, 0x0

    .line 23
    iput-object v0, p0, Landroidx/media3/exoplayer/n$c;->c:Landroid/media/MediaRouter2$ControllerCallback;

    .line 25
    iget-object v0, p0, Landroidx/media3/exoplayer/n$c;->a:Landroid/media/MediaRouter2;

    .line 27
    iget-object p0, p0, Landroidx/media3/exoplayer/n$c;->b:Landroid/media/MediaRouter2$RouteCallback;

    .line 29
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    invoke-static {p0}, Landroidx/media3/exoplayer/w;->a(Ljava/lang/Object;)Landroid/media/MediaRouter2$RouteCallback;

    .line 35
    move-result-object p0

    .line 36
    invoke-static {v0, p0}, Landroidx/media3/exoplayer/x;->a(Landroid/media/MediaRouter2;Landroid/media/MediaRouter2$RouteCallback;)V

    .line 39
    return-void
.end method

.method public static synthetic d(Landroidx/media3/exoplayer/h6$a;Ljava/lang/Boolean;Ljava/lang/Boolean;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    move-result p1

    .line 5
    invoke-interface {p0, p1}, Landroidx/media3/exoplayer/h6$a;->a(Z)V

    .line 8
    return-void
.end method

.method public static f(Landroidx/media3/exoplayer/n$c;Landroid/content/Context;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/n$c;->d:Landroidx/media3/common/util/g;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {p1}, Landroidx/media3/exoplayer/r;->a(Landroid/content/Context;)Landroid/media/MediaRouter2;

    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Landroidx/media3/exoplayer/n$c;->a:Landroid/media/MediaRouter2;

    .line 12
    new-instance p1, Landroidx/media3/exoplayer/n$c$a;

    .line 14
    invoke-direct {p1, p0}, Landroidx/media3/exoplayer/n$c$a;-><init>(Landroidx/media3/exoplayer/n$c;)V

    .line 17
    iput-object p1, p0, Landroidx/media3/exoplayer/n$c;->b:Landroid/media/MediaRouter2$RouteCallback;

    .line 19
    iget-object p1, p0, Landroidx/media3/exoplayer/n$c;->d:Landroidx/media3/common/util/g;

    .line 21
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    new-instance v0, Landroidx/media3/exoplayer/j0;

    .line 26
    invoke-direct {v0, p1}, Landroidx/media3/exoplayer/j0;-><init>(Landroidx/media3/common/util/g;)V

    .line 29
    iget-object p1, p0, Landroidx/media3/exoplayer/n$c;->a:Landroid/media/MediaRouter2;

    .line 31
    iget-object v1, p0, Landroidx/media3/exoplayer/n$c;->b:Landroid/media/MediaRouter2$RouteCallback;

    .line 33
    sget-object v2, Landroidx/media3/exoplayer/n$c;->e:Landroid/media/RouteDiscoveryPreference;

    .line 35
    invoke-static {p1, v0, v1, v2}, Landroidx/media3/exoplayer/a0;->a(Landroid/media/MediaRouter2;Ljava/util/concurrent/Executor;Landroid/media/MediaRouter2$RouteCallback;Landroid/media/RouteDiscoveryPreference;)V

    .line 38
    new-instance p1, Landroidx/media3/exoplayer/n$c$b;

    .line 40
    invoke-direct {p1, p0}, Landroidx/media3/exoplayer/n$c$b;-><init>(Landroidx/media3/exoplayer/n$c;)V

    .line 43
    iput-object p1, p0, Landroidx/media3/exoplayer/n$c;->c:Landroid/media/MediaRouter2$ControllerCallback;

    .line 45
    iget-object v1, p0, Landroidx/media3/exoplayer/n$c;->a:Landroid/media/MediaRouter2;

    .line 47
    invoke-static {v1, v0, p1}, Landroidx/media3/exoplayer/b0;->a(Landroid/media/MediaRouter2;Ljava/util/concurrent/Executor;Landroid/media/MediaRouter2$ControllerCallback;)V

    .line 50
    iget-object p1, p0, Landroidx/media3/exoplayer/n$c;->d:Landroidx/media3/common/util/g;

    .line 52
    iget-object p0, p0, Landroidx/media3/exoplayer/n$c;->a:Landroid/media/MediaRouter2;

    .line 54
    invoke-static {p0}, Landroidx/media3/exoplayer/n$c;->k(Landroid/media/MediaRouter2;)Z

    .line 57
    move-result p0

    .line 58
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 61
    move-result-object p0

    .line 62
    invoke-virtual {p1, p0}, Landroidx/media3/common/util/g;->g(Ljava/lang/Object;)V

    .line 65
    return-void
.end method

.method static synthetic g(Landroidx/media3/exoplayer/n$c;)Landroid/media/MediaRouter2;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/n$c;->a:Landroid/media/MediaRouter2;

    .line 3
    return-object p0
.end method

.method static synthetic h(Landroid/media/MediaRouter2;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/exoplayer/n$c;->k(Landroid/media/MediaRouter2;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static synthetic i(Landroidx/media3/exoplayer/n$c;)Landroidx/media3/common/util/g;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/n$c;->d:Landroidx/media3/common/util/g;

    .line 3
    return-object p0
.end method

.method private static j(Landroid/media/MediaRoute2Info;IZ)Z
    .locals 2

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/exoplayer/s;->a(Landroid/media/MediaRoute2Info;)I

    .line 4
    move-result p0

    .line 5
    const/4 v0, 0x0

    .line 6
    const/4 v1, 0x1

    .line 7
    if-ne p0, v1, :cond_2

    .line 9
    if-eq p1, v1, :cond_0

    .line 11
    const/4 p0, 0x2

    .line 12
    if-ne p1, p0, :cond_1

    .line 14
    :cond_0
    if-eqz p2, :cond_1

    .line 16
    return v1

    .line 17
    :cond_1
    return v0

    .line 18
    :cond_2
    if-nez p0, :cond_3

    .line 20
    return v1

    .line 21
    :cond_3
    return v0
.end method

.method private static k(Landroid/media/MediaRouter2;)Z
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-static {p0}, Landroidx/media3/exoplayer/c0;->a(Ljava/lang/Object;)Landroid/media/MediaRouter2;

    .line 7
    move-result-object v0

    .line 8
    invoke-static {v0}, Landroidx/media3/exoplayer/d0;->a(Landroid/media/MediaRouter2;)Landroid/media/MediaRouter2$RoutingController;

    .line 11
    move-result-object v0

    .line 12
    invoke-static {v0}, Landroidx/media3/exoplayer/e0;->a(Landroid/media/MediaRouter2$RoutingController;)Landroid/media/RoutingSessionInfo;

    .line 15
    move-result-object v0

    .line 16
    invoke-static {v0}, Landroidx/media3/exoplayer/f0;->a(Landroid/media/RoutingSessionInfo;)I

    .line 19
    move-result v0

    .line 20
    invoke-static {p0}, Landroidx/media3/exoplayer/d0;->a(Landroid/media/MediaRouter2;)Landroid/media/MediaRouter2$RoutingController;

    .line 23
    move-result-object v1

    .line 24
    invoke-static {v1}, Landroidx/media3/exoplayer/g0;->a(Landroid/media/MediaRouter2$RoutingController;)Z

    .line 27
    move-result v1

    .line 28
    invoke-static {p0}, Landroidx/media3/exoplayer/d0;->a(Landroid/media/MediaRouter2;)Landroid/media/MediaRouter2$RoutingController;

    .line 31
    move-result-object p0

    .line 32
    invoke-static {p0}, Landroidx/media3/exoplayer/h0;->a(Landroid/media/MediaRouter2$RoutingController;)Ljava/util/List;

    .line 35
    move-result-object p0

    .line 36
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 39
    move-result-object p0

    .line 40
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 43
    move-result v2

    .line 44
    if-eqz v2, :cond_1

    .line 46
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 49
    move-result-object v2

    .line 50
    invoke-static {v2}, Landroidx/media3/exoplayer/i0;->a(Ljava/lang/Object;)Landroid/media/MediaRoute2Info;

    .line 53
    move-result-object v2

    .line 54
    invoke-static {v2, v0, v1}, Landroidx/media3/exoplayer/n$c;->j(Landroid/media/MediaRoute2Info;IZ)Z

    .line 57
    move-result v2

    .line 58
    if-eqz v2, :cond_0

    .line 60
    const/4 p0, 0x1

    .line 61
    return p0

    .line 62
    :cond_1
    const/4 p0, 0x0

    .line 63
    return p0
.end method


# virtual methods
.method public a()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/n$c;->d:Landroidx/media3/common/util/g;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    invoke-virtual {v0}, Landroidx/media3/common/util/g;->d()Ljava/lang/Object;

    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljava/lang/Boolean;

    .line 13
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 16
    move-result v0

    .line 17
    return v0
.end method

.method public b(Landroidx/media3/exoplayer/h6$a;Landroid/content/Context;Landroid/os/Looper;Landroid/os/Looper;Landroidx/media3/common/util/k;)V
    .locals 6
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ThreadSafe"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/util/g;

    .line 3
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 5
    new-instance v5, Landroidx/media3/exoplayer/l0;

    .line 7
    invoke-direct {v5, p1}, Landroidx/media3/exoplayer/l0;-><init>(Landroidx/media3/exoplayer/h6$a;)V

    .line 10
    move-object v3, p3

    .line 11
    move-object v2, p4

    .line 12
    move-object v4, p5

    .line 13
    invoke-direct/range {v0 .. v5}, Landroidx/media3/common/util/g;-><init>(Ljava/lang/Object;Landroid/os/Looper;Landroid/os/Looper;Landroidx/media3/common/util/k;Landroidx/media3/common/util/g$a;)V

    .line 16
    iput-object v0, p0, Landroidx/media3/exoplayer/n$c;->d:Landroidx/media3/common/util/g;

    .line 18
    new-instance p1, Landroidx/media3/exoplayer/m0;

    .line 20
    invoke-direct {p1, p0, p2}, Landroidx/media3/exoplayer/m0;-><init>(Landroidx/media3/exoplayer/n$c;Landroid/content/Context;)V

    .line 23
    invoke-virtual {v0, p1}, Landroidx/media3/common/util/g;->e(Ljava/lang/Runnable;)V

    .line 26
    return-void
.end method

.method public e()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/n$c;->d:Landroidx/media3/common/util/g;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    new-instance v1, Landroidx/media3/exoplayer/k0;

    .line 8
    invoke-direct {v1, p0}, Landroidx/media3/exoplayer/k0;-><init>(Landroidx/media3/exoplayer/n$c;)V

    .line 11
    invoke-virtual {v0, v1}, Landroidx/media3/common/util/g;->e(Ljava/lang/Runnable;)V

    .line 14
    return-void
.end method
