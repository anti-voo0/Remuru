.class public final Landroidx/media3/common/util/x1;
.super Ljava/lang/Object;
.source "WakeLockManager.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/common/util/x1$a;
    }
.end annotation


# static fields
.field private static final f:Ljava/lang/String;

.field private static final g:Ljava/lang/String;

.field private static final h:I = 0x3e8


# instance fields
.field private final a:Landroidx/media3/common/util/x1$a;

.field private final b:Landroidx/media3/common/util/x;

.field private final c:Landroidx/media3/common/util/x;

.field private d:Z

.field private e:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "WakeLockManager"

    sput-object v0, Landroidx/media3/common/util/x1;->f:Ljava/lang/String;

    const-string v0, "ExoPlayer:WakeLockManager"

    sput-object v0, Landroidx/media3/common/util/x1;->g:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/os/Looper;Landroidx/media3/common/util/k;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroidx/media3/common/util/x1$a;

    .line 6
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 9
    move-result-object p1

    .line 10
    invoke-direct {v0, p1}, Landroidx/media3/common/util/x1$a;-><init>(Landroid/content/Context;)V

    .line 13
    iput-object v0, p0, Landroidx/media3/common/util/x1;->a:Landroidx/media3/common/util/x1$a;

    .line 15
    const/4 p1, 0x0

    .line 16
    invoke-interface {p3, p2, p1}, Landroidx/media3/common/util/k;->c(Landroid/os/Looper;Landroid/os/Handler$Callback;)Landroidx/media3/common/util/x;

    .line 19
    move-result-object p2

    .line 20
    iput-object p2, p0, Landroidx/media3/common/util/x1;->b:Landroidx/media3/common/util/x;

    .line 22
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 25
    move-result-object p2

    .line 26
    invoke-interface {p3, p2, p1}, Landroidx/media3/common/util/k;->c(Landroid/os/Looper;Landroid/os/Handler$Callback;)Landroidx/media3/common/util/x;

    .line 29
    move-result-object p1

    .line 30
    iput-object p1, p0, Landroidx/media3/common/util/x1;->c:Landroidx/media3/common/util/x;

    .line 32
    return-void
.end method

.method public static synthetic a(Landroidx/media3/common/util/x1;Ljava/util/concurrent/atomic/AtomicBoolean;ZZ)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 8
    iget-object p0, p0, Landroidx/media3/common/util/x1;->a:Landroidx/media3/common/util/x1$a;

    .line 10
    invoke-static {p0, p2, p3}, Landroidx/media3/common/util/x1$a;->b(Landroidx/media3/common/util/x1$a;ZZ)V

    .line 13
    return-void
.end method

.method public static synthetic b(Landroidx/media3/common/util/x1;Ljava/util/concurrent/atomic/AtomicBoolean;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/util/x1;->a:Landroidx/media3/common/util/x1$a;

    .line 3
    invoke-static {p0, p1}, Landroidx/media3/common/util/x1$a;->c(Landroidx/media3/common/util/x1$a;Ljava/util/concurrent/atomic/AtomicBoolean;)V

    .line 6
    return-void
.end method

.method public static synthetic c(Landroidx/media3/common/util/x1;ZZ)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/util/x1;->a:Landroidx/media3/common/util/x1$a;

    .line 3
    invoke-static {p0, p1, p2}, Landroidx/media3/common/util/x1$a;->b(Landroidx/media3/common/util/x1$a;ZZ)V

    .line 6
    return-void
.end method

.method static synthetic d(ZZ)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/media3/common/util/x1;->h(ZZ)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private e(ZZ)V
    .locals 5

    .prologue
    .line 1
    invoke-static {p1, p2}, Landroidx/media3/common/util/x1;->h(ZZ)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/media3/common/util/x1;->b:Landroidx/media3/common/util/x;

    .line 9
    new-instance v1, Landroidx/media3/common/util/t1;

    .line 11
    invoke-direct {v1, p0, p1, p2}, Landroidx/media3/common/util/t1;-><init>(Landroidx/media3/common/util/x1;ZZ)V

    .line 14
    invoke-interface {v0, v1}, Landroidx/media3/common/util/x;->l(Ljava/lang/Runnable;)Z

    .line 17
    return-void

    .line 18
    :cond_0
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 20
    const/4 v1, 0x1

    .line 21
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 24
    iget-object v1, p0, Landroidx/media3/common/util/x1;->c:Landroidx/media3/common/util/x;

    .line 26
    new-instance v2, Landroidx/media3/common/util/u1;

    .line 28
    invoke-direct {v2, p0, v0}, Landroidx/media3/common/util/u1;-><init>(Landroidx/media3/common/util/x1;Ljava/util/concurrent/atomic/AtomicBoolean;)V

    .line 31
    const-wide/16 v3, 0x3e8

    .line 33
    invoke-interface {v1, v2, v3, v4}, Landroidx/media3/common/util/x;->m(Ljava/lang/Runnable;J)Z

    .line 36
    iget-object v1, p0, Landroidx/media3/common/util/x1;->b:Landroidx/media3/common/util/x;

    .line 38
    new-instance v2, Landroidx/media3/common/util/v1;

    .line 40
    invoke-direct {v2, p0, v0, p1, p2}, Landroidx/media3/common/util/v1;-><init>(Landroidx/media3/common/util/x1;Ljava/util/concurrent/atomic/AtomicBoolean;ZZ)V

    .line 43
    invoke-interface {v1, v2}, Landroidx/media3/common/util/x;->l(Ljava/lang/Runnable;)Z

    .line 46
    return-void
.end method

.method private static h(ZZ)Z
    .locals 0

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    if-eqz p1, :cond_0

    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method


# virtual methods
.method public f(Z)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/common/util/x1;->d:Z

    .line 3
    if-ne v0, p1, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    iput-boolean p1, p0, Landroidx/media3/common/util/x1;->d:Z

    .line 8
    iget-boolean v0, p0, Landroidx/media3/common/util/x1;->e:Z

    .line 10
    invoke-direct {p0, p1, v0}, Landroidx/media3/common/util/x1;->e(ZZ)V

    .line 13
    return-void
.end method

.method public g(Z)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/common/util/x1;->e:Z

    .line 3
    if-ne v0, p1, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iput-boolean p1, p0, Landroidx/media3/common/util/x1;->e:Z

    .line 8
    iget-boolean v0, p0, Landroidx/media3/common/util/x1;->d:Z

    .line 10
    if-eqz v0, :cond_1

    .line 12
    const/4 v0, 0x1

    .line 13
    invoke-direct {p0, v0, p1}, Landroidx/media3/common/util/x1;->e(ZZ)V

    .line 16
    :cond_1
    :goto_0
    return-void
.end method
