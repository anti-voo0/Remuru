.class Landroidx/camera/camera2/internal/l1$g;
.super Ljava/lang/Object;
.source "Camera2CapturePipeline.java"

# interfaces
.implements Landroidx/camera/camera2/internal/l1$e;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/camera/camera2/internal/l1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "g"
.end annotation


# static fields
.field private static final f:J


# instance fields
.field private final a:Landroidx/camera/camera2/internal/y;

.field private final b:Ljava/util/concurrent/Executor;

.field private final c:Ljava/util/concurrent/ScheduledExecutorService;

.field private final d:Landroidx/camera/core/u1$o;

.field private final e:Landroidx/camera/camera2/internal/compat/workaround/a0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    sget-object v0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 3
    const-wide/16 v1, 0x2

    .line 5
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/TimeUnit;->toNanos(J)J

    .line 8
    move-result-wide v0

    .line 9
    sput-wide v0, Landroidx/camera/camera2/internal/l1$g;->f:J

    .line 11
    return-void
.end method

.method constructor <init>(Landroidx/camera/camera2/internal/y;Ljava/util/concurrent/Executor;Ljava/util/concurrent/ScheduledExecutorService;Landroidx/camera/camera2/internal/compat/workaround/a0;)V
    .locals 0
    .param p1    # Landroidx/camera/camera2/internal/y;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/util/concurrent/Executor;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Ljava/util/concurrent/ScheduledExecutorService;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p4    # Landroidx/camera/camera2/internal/compat/workaround/a0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/camera/camera2/internal/l1$g;->a:Landroidx/camera/camera2/internal/y;

    .line 6
    iput-object p2, p0, Landroidx/camera/camera2/internal/l1$g;->b:Ljava/util/concurrent/Executor;

    .line 8
    iput-object p3, p0, Landroidx/camera/camera2/internal/l1$g;->c:Ljava/util/concurrent/ScheduledExecutorService;

    .line 10
    iput-object p4, p0, Landroidx/camera/camera2/internal/l1$g;->e:Landroidx/camera/camera2/internal/compat/workaround/a0;

    .line 12
    invoke-virtual {p1}, Landroidx/camera/camera2/internal/y;->S()Landroidx/camera/core/u1$o;

    .line 15
    move-result-object p1

    .line 16
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    iput-object p1, p0, Landroidx/camera/camera2/internal/l1$g;->d:Landroidx/camera/core/u1$o;

    .line 21
    return-void
.end method

.method public static synthetic d(Landroidx/camera/camera2/internal/l1$g;Ljava/util/concurrent/atomic/AtomicReference;Landroidx/concurrent/futures/d$a;)V
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    const-string v0, "Camera2CapturePipeline"

    .line 6
    const-string v1, "ScreenFlashTask#preCapture: invoking applyScreenFlashUi"

    .line 8
    invoke-static {v0, v1}, Landroidx/camera/core/j2;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    iget-object p0, p0, Landroidx/camera/camera2/internal/l1$g;->d:Landroidx/camera/core/u1$o;

    .line 13
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 16
    move-result-wide v0

    .line 17
    sget-object v2, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 19
    const-wide/16 v3, 0x3

    .line 21
    invoke-virtual {v2, v3, v4}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 24
    move-result-wide v2

    .line 25
    add-long/2addr v2, v0

    .line 26
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 29
    move-result-object p1

    .line 30
    check-cast p1, Landroidx/camera/core/u1$p;

    .line 32
    invoke-interface {p0, v2, v3, p1}, Landroidx/camera/core/u1$o;->a(JLandroidx/camera/core/u1$p;)V

    .line 35
    const/4 p0, 0x0

    .line 36
    invoke-virtual {p2, p0}, Landroidx/concurrent/futures/d$a;->c(Ljava/lang/Object;)Z

    .line 39
    return-void
.end method

.method public static synthetic e(Landroid/hardware/camera2/TotalCaptureResult;)Ljava/lang/Boolean;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 3
    return-object p0
.end method

.method public static synthetic f(Landroidx/camera/camera2/internal/l1$g;Ljava/lang/Void;)Lcom/google/common/util/concurrent/t1;
    .locals 3

    .prologue
    .line 1
    sget-wide v0, Landroidx/camera/camera2/internal/l1$g;->f:J

    .line 3
    iget-object p1, p0, Landroidx/camera/camera2/internal/l1$g;->c:Ljava/util/concurrent/ScheduledExecutorService;

    .line 5
    iget-object p0, p0, Landroidx/camera/camera2/internal/l1$g;->a:Landroidx/camera/camera2/internal/y;

    .line 7
    new-instance v2, Landroidx/camera/camera2/internal/c2;

    .line 9
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 12
    invoke-static {v0, v1, p1, p0, v2}, Landroidx/camera/camera2/internal/l1;->i(JLjava/util/concurrent/ScheduledExecutorService;Landroidx/camera/camera2/internal/y;Landroidx/camera/camera2/internal/l1$f$a;)Lcom/google/common/util/concurrent/t1;

    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static synthetic g(Landroidx/camera/camera2/internal/l1$g;Ljava/lang/Void;)Lcom/google/common/util/concurrent/t1;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/camera/camera2/internal/l1$g;->a:Landroidx/camera/camera2/internal/y;

    .line 3
    invoke-virtual {p0}, Landroidx/camera/camera2/internal/y;->O()Landroidx/camera/camera2/internal/r4;

    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Landroidx/camera/camera2/internal/r4;->U()Lcom/google/common/util/concurrent/t1;

    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static synthetic h(Landroidx/camera/camera2/internal/l1$g;Ljava/lang/Void;)Lcom/google/common/util/concurrent/t1;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    new-instance p1, Landroidx/camera/camera2/internal/w1;

    .line 6
    invoke-direct {p1, p0}, Landroidx/camera/camera2/internal/w1;-><init>(Landroidx/camera/camera2/internal/l1$g;)V

    .line 9
    invoke-static {p1}, Landroidx/concurrent/futures/d;->a(Landroidx/concurrent/futures/d$c;)Lcom/google/common/util/concurrent/t1;

    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static synthetic i()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic j(Landroidx/camera/camera2/internal/l1$g;Ljava/util/concurrent/atomic/AtomicReference;Landroidx/concurrent/futures/d$a;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-static {}, Landroidx/camera/core/impl/utils/executor/c;->f()Ljava/util/concurrent/ScheduledExecutorService;

    .line 7
    move-result-object v0

    .line 8
    new-instance v1, Landroidx/camera/camera2/internal/b2;

    .line 10
    invoke-direct {v1, p0, p1, p2}, Landroidx/camera/camera2/internal/b2;-><init>(Landroidx/camera/camera2/internal/l1$g;Ljava/util/concurrent/atomic/AtomicReference;Landroidx/concurrent/futures/d$a;)V

    .line 13
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 16
    const-string p0, "OnScreenFlashStart"

    .line 18
    return-object p0
.end method

.method public static synthetic k(Landroidx/concurrent/futures/d$a;)V
    .locals 2

    .prologue
    .line 1
    const-string v0, "Camera2CapturePipeline"

    .line 3
    const-string v1, "ScreenFlashTask#preCapture: UI change applied"

    .line 5
    invoke-static {v0, v1}, Landroidx/camera/core/j2;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p0, v0}, Landroidx/concurrent/futures/d$a;->c(Ljava/lang/Object;)Z

    .line 12
    return-void
.end method

.method public static synthetic l(Landroidx/camera/camera2/internal/l1$g;Landroidx/concurrent/futures/d$a;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/camera2/internal/l1$g;->e:Landroidx/camera/camera2/internal/compat/workaround/a0;

    .line 3
    invoke-virtual {v0}, Landroidx/camera/camera2/internal/compat/workaround/a0;->a()Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_0

    .line 10
    invoke-virtual {p1, v1}, Landroidx/concurrent/futures/d$a;->c(Ljava/lang/Object;)Z

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const-string v0, "Camera2CapturePipeline"

    .line 16
    const-string v2, "ScreenFlashTask#preCapture: enable torch"

    .line 18
    invoke-static {v0, v2}, Landroidx/camera/core/j2;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    iget-object p0, p0, Landroidx/camera/camera2/internal/l1$g;->a:Landroidx/camera/camera2/internal/y;

    .line 23
    const/4 v0, 0x1

    .line 24
    invoke-virtual {p0, v0}, Landroidx/camera/camera2/internal/y;->J(Z)V

    .line 27
    invoke-virtual {p1, v1}, Landroidx/concurrent/futures/d$a;->c(Ljava/lang/Object;)Z

    .line 30
    :goto_0
    const-string p0, "EnableTorchInternal"

    .line 32
    return-object p0
.end method

.method public static synthetic m(Landroid/hardware/camera2/TotalCaptureResult;)Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, v0}, Landroidx/camera/camera2/internal/l1;->d(Landroid/hardware/camera2/TotalCaptureResult;Z)Z

    .line 5
    move-result p0

    .line 6
    return p0
.end method

.method public static synthetic n(Ljava/util/concurrent/atomic/AtomicReference;Landroidx/concurrent/futures/d$a;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/camera/camera2/internal/d2;

    .line 3
    invoke-direct {v0, p1}, Landroidx/camera/camera2/internal/d2;-><init>(Landroidx/concurrent/futures/d$a;)V

    .line 6
    invoke-virtual {p0, v0}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 9
    const-string p0, "OnScreenFlashUiApplied"

    .line 11
    return-object p0
.end method

.method public static synthetic o(Landroidx/camera/camera2/internal/l1$g;Ljava/lang/Void;)Lcom/google/common/util/concurrent/t1;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/camera/camera2/internal/l1$g;->a:Landroidx/camera/camera2/internal/y;

    .line 3
    invoke-virtual {p0}, Landroidx/camera/camera2/internal/y;->O()Landroidx/camera/camera2/internal/r4;

    .line 6
    move-result-object p0

    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-virtual {p0, p1}, Landroidx/camera/camera2/internal/r4;->y(Z)Lcom/google/common/util/concurrent/t1;

    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static synthetic p(Landroidx/camera/camera2/internal/l1$g;Lcom/google/common/util/concurrent/t1;Ljava/lang/Object;)Lcom/google/common/util/concurrent/t1;
    .locals 8

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    sget-object p2, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 6
    const-wide/16 v0, 0x3

    .line 8
    invoke-virtual {p2, v0, v1}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 11
    move-result-wide v2

    .line 12
    iget-object v4, p0, Landroidx/camera/camera2/internal/l1$g;->c:Ljava/util/concurrent/ScheduledExecutorService;

    .line 14
    const/4 v5, 0x0

    .line 15
    const/4 v6, 0x1

    .line 16
    move-object v7, p1

    .line 17
    invoke-static/range {v2 .. v7}, Landroidx/camera/core/impl/utils/futures/n;->r(JLjava/util/concurrent/ScheduledExecutorService;Ljava/lang/Object;ZLcom/google/common/util/concurrent/t1;)Lcom/google/common/util/concurrent/t1;

    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method private static synthetic q()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private static synthetic r(Landroid/hardware/camera2/TotalCaptureResult;)Ljava/lang/Boolean;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 3
    return-object p0
.end method


# virtual methods
.method public a(Landroid/hardware/camera2/TotalCaptureResult;)Lcom/google/common/util/concurrent/t1;
    .locals 3
    .param p1    # Landroid/hardware/camera2/TotalCaptureResult;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/hardware/camera2/TotalCaptureResult;",
            ")",
            "Lcom/google/common/util/concurrent/t1<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const-string p1, "Camera2CapturePipeline"

    .line 3
    const-string v0, "ScreenFlashTask#preCapture"

    .line 5
    invoke-static {p1, v0}, Landroidx/camera/core/j2;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 10
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 13
    new-instance v0, Landroidx/camera/camera2/internal/e2;

    .line 15
    invoke-direct {v0, p1}, Landroidx/camera/camera2/internal/e2;-><init>(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 18
    invoke-static {v0}, Landroidx/concurrent/futures/d;->a(Landroidx/concurrent/futures/d$c;)Lcom/google/common/util/concurrent/t1;

    .line 21
    move-result-object v0

    .line 22
    new-instance v1, Landroidx/camera/camera2/internal/f2;

    .line 24
    invoke-direct {v1, p0, p1}, Landroidx/camera/camera2/internal/f2;-><init>(Landroidx/camera/camera2/internal/l1$g;Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 27
    invoke-static {v1}, Landroidx/concurrent/futures/d;->a(Landroidx/concurrent/futures/d$c;)Lcom/google/common/util/concurrent/t1;

    .line 30
    move-result-object p1

    .line 31
    invoke-static {p1}, Landroidx/camera/core/impl/utils/futures/d;->b(Lcom/google/common/util/concurrent/t1;)Landroidx/camera/core/impl/utils/futures/d;

    .line 34
    move-result-object p1

    .line 35
    new-instance v1, Landroidx/camera/camera2/internal/g2;

    .line 37
    invoke-direct {v1, p0}, Landroidx/camera/camera2/internal/g2;-><init>(Landroidx/camera/camera2/internal/l1$g;)V

    .line 40
    iget-object v2, p0, Landroidx/camera/camera2/internal/l1$g;->b:Ljava/util/concurrent/Executor;

    .line 42
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    invoke-static {p1, v1, v2}, Landroidx/camera/core/impl/utils/futures/n;->y(Lcom/google/common/util/concurrent/t1;Landroidx/camera/core/impl/utils/futures/a;Ljava/util/concurrent/Executor;)Lcom/google/common/util/concurrent/t1;

    .line 48
    move-result-object p1

    .line 49
    check-cast p1, Landroidx/camera/core/impl/utils/futures/d;

    .line 51
    new-instance v1, Landroidx/camera/camera2/internal/h2;

    .line 53
    invoke-direct {v1, p0}, Landroidx/camera/camera2/internal/h2;-><init>(Landroidx/camera/camera2/internal/l1$g;)V

    .line 56
    iget-object v2, p0, Landroidx/camera/camera2/internal/l1$g;->b:Ljava/util/concurrent/Executor;

    .line 58
    invoke-static {p1, v1, v2}, Landroidx/camera/core/impl/utils/futures/n;->y(Lcom/google/common/util/concurrent/t1;Landroidx/camera/core/impl/utils/futures/a;Ljava/util/concurrent/Executor;)Lcom/google/common/util/concurrent/t1;

    .line 61
    move-result-object p1

    .line 62
    check-cast p1, Landroidx/camera/core/impl/utils/futures/d;

    .line 64
    new-instance v1, Landroidx/camera/camera2/internal/i2;

    .line 66
    invoke-direct {v1, p0, v0}, Landroidx/camera/camera2/internal/i2;-><init>(Landroidx/camera/camera2/internal/l1$g;Lcom/google/common/util/concurrent/t1;)V

    .line 69
    iget-object v0, p0, Landroidx/camera/camera2/internal/l1$g;->b:Ljava/util/concurrent/Executor;

    .line 71
    invoke-static {p1, v1, v0}, Landroidx/camera/core/impl/utils/futures/n;->y(Lcom/google/common/util/concurrent/t1;Landroidx/camera/core/impl/utils/futures/a;Ljava/util/concurrent/Executor;)Lcom/google/common/util/concurrent/t1;

    .line 74
    move-result-object p1

    .line 75
    check-cast p1, Landroidx/camera/core/impl/utils/futures/d;

    .line 77
    new-instance v0, Landroidx/camera/camera2/internal/j2;

    .line 79
    invoke-direct {v0, p0}, Landroidx/camera/camera2/internal/j2;-><init>(Landroidx/camera/camera2/internal/l1$g;)V

    .line 82
    iget-object v1, p0, Landroidx/camera/camera2/internal/l1$g;->b:Ljava/util/concurrent/Executor;

    .line 84
    invoke-static {p1, v0, v1}, Landroidx/camera/core/impl/utils/futures/n;->y(Lcom/google/common/util/concurrent/t1;Landroidx/camera/core/impl/utils/futures/a;Ljava/util/concurrent/Executor;)Lcom/google/common/util/concurrent/t1;

    .line 87
    move-result-object p1

    .line 88
    check-cast p1, Landroidx/camera/core/impl/utils/futures/d;

    .line 90
    new-instance v0, Landroidx/camera/camera2/internal/x1;

    .line 92
    invoke-direct {v0, p0}, Landroidx/camera/camera2/internal/x1;-><init>(Landroidx/camera/camera2/internal/l1$g;)V

    .line 95
    iget-object v1, p0, Landroidx/camera/camera2/internal/l1$g;->b:Ljava/util/concurrent/Executor;

    .line 97
    invoke-static {p1, v0, v1}, Landroidx/camera/core/impl/utils/futures/n;->y(Lcom/google/common/util/concurrent/t1;Landroidx/camera/core/impl/utils/futures/a;Ljava/util/concurrent/Executor;)Lcom/google/common/util/concurrent/t1;

    .line 100
    move-result-object p1

    .line 101
    check-cast p1, Landroidx/camera/core/impl/utils/futures/d;

    .line 103
    new-instance v0, Landroidx/camera/camera2/internal/y1;

    .line 105
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 108
    invoke-static {}, Landroidx/camera/core/impl/utils/executor/c;->b()Ljava/util/concurrent/Executor;

    .line 111
    move-result-object v1

    .line 112
    invoke-static {p1, v0, v1}, Landroidx/camera/core/impl/utils/futures/n;->x(Lcom/google/common/util/concurrent/t1;Li/a;Ljava/util/concurrent/Executor;)Lcom/google/common/util/concurrent/t1;

    .line 115
    move-result-object p1

    .line 116
    check-cast p1, Landroidx/camera/core/impl/utils/futures/d;

    .line 118
    return-object p1
.end method

.method public b()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public c()V
    .locals 4

    .prologue
    .line 1
    const-string v0, "Camera2CapturePipeline"

    .line 3
    const-string v1, "ScreenFlashTask#postCapture"

    .line 5
    invoke-static {v0, v1}, Landroidx/camera/core/j2;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    iget-object v0, p0, Landroidx/camera/camera2/internal/l1$g;->e:Landroidx/camera/camera2/internal/compat/workaround/a0;

    .line 10
    invoke-virtual {v0}, Landroidx/camera/camera2/internal/compat/workaround/a0;->a()Z

    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    iget-object v0, p0, Landroidx/camera/camera2/internal/l1$g;->a:Landroidx/camera/camera2/internal/y;

    .line 19
    invoke-virtual {v0, v1}, Landroidx/camera/camera2/internal/y;->J(Z)V

    .line 22
    :cond_0
    iget-object v0, p0, Landroidx/camera/camera2/internal/l1$g;->a:Landroidx/camera/camera2/internal/y;

    .line 24
    invoke-virtual {v0}, Landroidx/camera/camera2/internal/y;->O()Landroidx/camera/camera2/internal/r4;

    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0, v1}, Landroidx/camera/camera2/internal/r4;->y(Z)Lcom/google/common/util/concurrent/t1;

    .line 31
    move-result-object v0

    .line 32
    new-instance v2, Landroidx/camera/camera2/internal/z1;

    .line 34
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 37
    iget-object v3, p0, Landroidx/camera/camera2/internal/l1$g;->b:Ljava/util/concurrent/Executor;

    .line 39
    invoke-interface {v0, v2, v3}, Lcom/google/common/util/concurrent/t1;->addListener(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 42
    iget-object v0, p0, Landroidx/camera/camera2/internal/l1$g;->a:Landroidx/camera/camera2/internal/y;

    .line 44
    invoke-virtual {v0}, Landroidx/camera/camera2/internal/y;->O()Landroidx/camera/camera2/internal/r4;

    .line 47
    move-result-object v0

    .line 48
    const/4 v2, 0x1

    .line 49
    invoke-virtual {v0, v1, v2}, Landroidx/camera/camera2/internal/r4;->q(ZZ)V

    .line 52
    invoke-static {}, Landroidx/camera/core/impl/utils/executor/c;->f()Ljava/util/concurrent/ScheduledExecutorService;

    .line 55
    move-result-object v0

    .line 56
    iget-object v1, p0, Landroidx/camera/camera2/internal/l1$g;->d:Landroidx/camera/core/u1$o;

    .line 58
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    new-instance v2, Landroidx/camera/camera2/internal/a2;

    .line 63
    invoke-direct {v2, v1}, Landroidx/camera/camera2/internal/a2;-><init>(Landroidx/camera/core/u1$o;)V

    .line 66
    invoke-interface {v0, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 69
    return-void
.end method
