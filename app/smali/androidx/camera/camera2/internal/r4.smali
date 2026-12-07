.class Landroidx/camera/camera2/internal/r4;
.super Ljava/lang/Object;
.source "FocusMeteringControl.java"


# annotations
.annotation build Landroidx/annotation/s0;
    markerClass = {
        Landroidx/camera/camera2/interop/n;
    }
.end annotation


# static fields
.field private static final x:Ljava/lang/String;

.field static final y:J = 0x1388L

.field private static final z:[Landroid/hardware/camera2/params/MeteringRectangle;


# instance fields
.field private final a:Landroidx/camera/camera2/internal/y;

.field final b:Ljava/util/concurrent/Executor;

.field private final c:Ljava/util/concurrent/ScheduledExecutorService;

.field private volatile d:Z

.field private volatile e:Landroid/util/Rational;

.field private final f:Landroidx/camera/camera2/internal/compat/workaround/l;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private g:Z

.field h:Ljava/lang/Integer;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private i:Ljava/util/concurrent/ScheduledFuture;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ScheduledFuture<",
            "*>;"
        }
    .end annotation
.end field

.field private j:Ljava/util/concurrent/ScheduledFuture;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ScheduledFuture<",
            "*>;"
        }
    .end annotation
.end field

.field k:J

.field l:Z

.field m:Z

.field private n:I

.field private o:Landroidx/camera/camera2/internal/y$c;

.field private p:Landroidx/camera/camera2/internal/y$c;

.field private q:[Landroid/hardware/camera2/params/MeteringRectangle;

.field private r:[Landroid/hardware/camera2/params/MeteringRectangle;

.field private s:[Landroid/hardware/camera2/params/MeteringRectangle;

.field t:Landroidx/concurrent/futures/d$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/concurrent/futures/d$a<",
            "Landroidx/camera/core/y0;",
            ">;"
        }
    .end annotation
.end field

.field u:Landroidx/concurrent/futures/d$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/concurrent/futures/d$a<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation
.end field

.field private v:Z

.field private w:Landroidx/camera/camera2/internal/y$c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "FocusMeteringControl"

    sput-object v0, Landroidx/camera/camera2/internal/r4;->x:Ljava/lang/String;

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Landroid/hardware/camera2/params/MeteringRectangle;

    .line 4
    sput-object v0, Landroidx/camera/camera2/internal/r4;->z:[Landroid/hardware/camera2/params/MeteringRectangle;

    .line 6
    return-void
.end method

.method constructor <init>(Landroidx/camera/camera2/internal/y;Ljava/util/concurrent/ScheduledExecutorService;Ljava/util/concurrent/Executor;Landroidx/camera/core/impl/t2;)V
    .locals 4
    .param p1    # Landroidx/camera/camera2/internal/y;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/util/concurrent/ScheduledExecutorService;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Ljava/util/concurrent/Executor;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p4    # Landroidx/camera/core/impl/t2;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Landroidx/camera/camera2/internal/r4;->d:Z

    .line 7
    const/4 v1, 0x0

    .line 8
    iput-object v1, p0, Landroidx/camera/camera2/internal/r4;->e:Landroid/util/Rational;

    .line 10
    iput-boolean v0, p0, Landroidx/camera/camera2/internal/r4;->g:Z

    .line 12
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    move-result-object v2

    .line 16
    iput-object v2, p0, Landroidx/camera/camera2/internal/r4;->h:Ljava/lang/Integer;

    .line 18
    const-wide/16 v2, 0x0

    .line 20
    iput-wide v2, p0, Landroidx/camera/camera2/internal/r4;->k:J

    .line 22
    iput-boolean v0, p0, Landroidx/camera/camera2/internal/r4;->l:Z

    .line 24
    iput-boolean v0, p0, Landroidx/camera/camera2/internal/r4;->m:Z

    .line 26
    const/4 v2, 0x1

    .line 27
    iput v2, p0, Landroidx/camera/camera2/internal/r4;->n:I

    .line 29
    iput-object v1, p0, Landroidx/camera/camera2/internal/r4;->o:Landroidx/camera/camera2/internal/y$c;

    .line 31
    iput-object v1, p0, Landroidx/camera/camera2/internal/r4;->p:Landroidx/camera/camera2/internal/y$c;

    .line 33
    sget-object v2, Landroidx/camera/camera2/internal/r4;->z:[Landroid/hardware/camera2/params/MeteringRectangle;

    .line 35
    iput-object v2, p0, Landroidx/camera/camera2/internal/r4;->q:[Landroid/hardware/camera2/params/MeteringRectangle;

    .line 37
    iput-object v2, p0, Landroidx/camera/camera2/internal/r4;->r:[Landroid/hardware/camera2/params/MeteringRectangle;

    .line 39
    iput-object v2, p0, Landroidx/camera/camera2/internal/r4;->s:[Landroid/hardware/camera2/params/MeteringRectangle;

    .line 41
    iput-object v1, p0, Landroidx/camera/camera2/internal/r4;->t:Landroidx/concurrent/futures/d$a;

    .line 43
    iput-object v1, p0, Landroidx/camera/camera2/internal/r4;->u:Landroidx/concurrent/futures/d$a;

    .line 45
    iput-boolean v0, p0, Landroidx/camera/camera2/internal/r4;->v:Z

    .line 47
    iput-object v1, p0, Landroidx/camera/camera2/internal/r4;->w:Landroidx/camera/camera2/internal/y$c;

    .line 49
    iput-object p1, p0, Landroidx/camera/camera2/internal/r4;->a:Landroidx/camera/camera2/internal/y;

    .line 51
    iput-object p3, p0, Landroidx/camera/camera2/internal/r4;->b:Ljava/util/concurrent/Executor;

    .line 53
    iput-object p2, p0, Landroidx/camera/camera2/internal/r4;->c:Ljava/util/concurrent/ScheduledExecutorService;

    .line 55
    new-instance p1, Landroidx/camera/camera2/internal/compat/workaround/l;

    .line 57
    invoke-direct {p1, p4}, Landroidx/camera/camera2/internal/compat/workaround/l;-><init>(Landroidx/camera/core/impl/t2;)V

    .line 60
    iput-object p1, p0, Landroidx/camera/camera2/internal/r4;->f:Landroidx/camera/camera2/internal/compat/workaround/l;

    .line 62
    return-void
.end method

.method private A([Landroid/hardware/camera2/params/MeteringRectangle;[Landroid/hardware/camera2/params/MeteringRectangle;[Landroid/hardware/camera2/params/MeteringRectangle;Landroidx/camera/core/x0;J)V
    .locals 2
    .param p1    # [Landroid/hardware/camera2/params/MeteringRectangle;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # [Landroid/hardware/camera2/params/MeteringRectangle;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # [Landroid/hardware/camera2/params/MeteringRectangle;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/camera2/internal/r4;->a:Landroidx/camera/camera2/internal/y;

    .line 3
    iget-object v1, p0, Landroidx/camera/camera2/internal/r4;->o:Landroidx/camera/camera2/internal/y$c;

    .line 5
    invoke-virtual {v0, v1}, Landroidx/camera/camera2/internal/y;->j0(Landroidx/camera/camera2/internal/y$c;)V

    .line 8
    invoke-direct {p0}, Landroidx/camera/camera2/internal/r4;->x()V

    .line 11
    invoke-direct {p0}, Landroidx/camera/camera2/internal/r4;->u()V

    .line 14
    iput-object p1, p0, Landroidx/camera/camera2/internal/r4;->q:[Landroid/hardware/camera2/params/MeteringRectangle;

    .line 16
    iput-object p2, p0, Landroidx/camera/camera2/internal/r4;->r:[Landroid/hardware/camera2/params/MeteringRectangle;

    .line 18
    iput-object p3, p0, Landroidx/camera/camera2/internal/r4;->s:[Landroid/hardware/camera2/params/MeteringRectangle;

    .line 20
    invoke-direct {p0}, Landroidx/camera/camera2/internal/r4;->Q()Z

    .line 23
    move-result p1

    .line 24
    const/4 p2, 0x1

    .line 25
    const/4 p3, 0x0

    .line 26
    if-eqz p1, :cond_0

    .line 28
    iput-boolean p2, p0, Landroidx/camera/camera2/internal/r4;->g:Z

    .line 30
    iput-boolean p3, p0, Landroidx/camera/camera2/internal/r4;->l:Z

    .line 32
    iput-boolean p3, p0, Landroidx/camera/camera2/internal/r4;->m:Z

    .line 34
    iget-object p1, p0, Landroidx/camera/camera2/internal/r4;->a:Landroidx/camera/camera2/internal/y;

    .line 36
    invoke-virtual {p1}, Landroidx/camera/camera2/internal/y;->s0()J

    .line 39
    move-result-wide v0

    .line 40
    const/4 p1, 0x0

    .line 41
    invoke-virtual {p0, p1, p2}, Landroidx/camera/camera2/internal/r4;->W(Landroidx/concurrent/futures/d$a;Z)V

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    iput-boolean p3, p0, Landroidx/camera/camera2/internal/r4;->g:Z

    .line 47
    iput-boolean p2, p0, Landroidx/camera/camera2/internal/r4;->l:Z

    .line 49
    iput-boolean p3, p0, Landroidx/camera/camera2/internal/r4;->m:Z

    .line 51
    iget-object p1, p0, Landroidx/camera/camera2/internal/r4;->a:Landroidx/camera/camera2/internal/y;

    .line 53
    invoke-virtual {p1}, Landroidx/camera/camera2/internal/y;->s0()J

    .line 56
    move-result-wide v0

    .line 57
    :goto_0
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 60
    move-result-object p1

    .line 61
    iput-object p1, p0, Landroidx/camera/camera2/internal/r4;->h:Ljava/lang/Integer;

    .line 63
    invoke-direct {p0}, Landroidx/camera/camera2/internal/r4;->I()Z

    .line 66
    move-result p1

    .line 67
    new-instance p2, Landroidx/camera/camera2/internal/o4;

    .line 69
    invoke-direct {p2, p0, p1, v0, v1}, Landroidx/camera/camera2/internal/o4;-><init>(Landroidx/camera/camera2/internal/r4;ZJ)V

    .line 72
    iput-object p2, p0, Landroidx/camera/camera2/internal/r4;->o:Landroidx/camera/camera2/internal/y$c;

    .line 74
    iget-object p1, p0, Landroidx/camera/camera2/internal/r4;->a:Landroidx/camera/camera2/internal/y;

    .line 76
    invoke-virtual {p1, p2}, Landroidx/camera/camera2/internal/y;->G(Landroidx/camera/camera2/internal/y$c;)V

    .line 79
    iget-wide p1, p0, Landroidx/camera/camera2/internal/r4;->k:J

    .line 81
    const-wide/16 v0, 0x1

    .line 83
    add-long/2addr p1, v0

    .line 84
    iput-wide p1, p0, Landroidx/camera/camera2/internal/r4;->k:J

    .line 86
    new-instance p3, Landroidx/camera/camera2/internal/p4;

    .line 88
    invoke-direct {p3, p0, p1, p2}, Landroidx/camera/camera2/internal/p4;-><init>(Landroidx/camera/camera2/internal/r4;J)V

    .line 91
    iget-object v0, p0, Landroidx/camera/camera2/internal/r4;->c:Ljava/util/concurrent/ScheduledExecutorService;

    .line 93
    sget-object v1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 95
    invoke-interface {v0, p3, p5, p6, v1}, Ljava/util/concurrent/ScheduledExecutorService;->schedule(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Ljava/util/concurrent/ScheduledFuture;

    .line 98
    move-result-object p3

    .line 99
    iput-object p3, p0, Landroidx/camera/camera2/internal/r4;->j:Ljava/util/concurrent/ScheduledFuture;

    .line 101
    invoke-virtual {p4}, Landroidx/camera/core/x0;->e()Z

    .line 104
    move-result p3

    .line 105
    if-eqz p3, :cond_1

    .line 107
    new-instance p3, Landroidx/camera/camera2/internal/q4;

    .line 109
    invoke-direct {p3, p0, p1, p2}, Landroidx/camera/camera2/internal/q4;-><init>(Landroidx/camera/camera2/internal/r4;J)V

    .line 112
    iget-object p1, p0, Landroidx/camera/camera2/internal/r4;->c:Ljava/util/concurrent/ScheduledExecutorService;

    .line 114
    invoke-virtual {p4}, Landroidx/camera/core/x0;->a()J

    .line 117
    move-result-wide p4

    .line 118
    invoke-interface {p1, p3, p4, p5, v1}, Ljava/util/concurrent/ScheduledExecutorService;->schedule(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Ljava/util/concurrent/ScheduledFuture;

    .line 121
    move-result-object p1

    .line 122
    iput-object p1, p0, Landroidx/camera/camera2/internal/r4;->i:Ljava/util/concurrent/ScheduledFuture;

    .line 124
    :cond_1
    return-void
.end method

.method private B(Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/camera2/internal/r4;->a:Landroidx/camera/camera2/internal/y;

    .line 3
    iget-object v1, p0, Landroidx/camera/camera2/internal/r4;->o:Landroidx/camera/camera2/internal/y$c;

    .line 5
    invoke-virtual {v0, v1}, Landroidx/camera/camera2/internal/y;->j0(Landroidx/camera/camera2/internal/y$c;)V

    .line 8
    iget-object v0, p0, Landroidx/camera/camera2/internal/r4;->t:Landroidx/concurrent/futures/d$a;

    .line 10
    if-eqz v0, :cond_0

    .line 12
    new-instance v1, Landroidx/camera/core/CameraControl$OperationCanceledException;

    .line 14
    invoke-direct {v1, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 17
    invoke-virtual {v0, v1}, Landroidx/concurrent/futures/d$a;->f(Ljava/lang/Throwable;)Z

    .line 20
    const/4 p1, 0x0

    .line 21
    iput-object p1, p0, Landroidx/camera/camera2/internal/r4;->t:Landroidx/concurrent/futures/d$a;

    .line 23
    :cond_0
    return-void
.end method

.method private C(Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/camera2/internal/r4;->a:Landroidx/camera/camera2/internal/y;

    .line 3
    iget-object v1, p0, Landroidx/camera/camera2/internal/r4;->p:Landroidx/camera/camera2/internal/y$c;

    .line 5
    invoke-virtual {v0, v1}, Landroidx/camera/camera2/internal/y;->j0(Landroidx/camera/camera2/internal/y$c;)V

    .line 8
    iget-object v0, p0, Landroidx/camera/camera2/internal/r4;->u:Landroidx/concurrent/futures/d$a;

    .line 10
    if-eqz v0, :cond_0

    .line 12
    new-instance v1, Landroidx/camera/core/CameraControl$OperationCanceledException;

    .line 14
    invoke-direct {v1, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 17
    invoke-virtual {v0, v1}, Landroidx/concurrent/futures/d$a;->f(Ljava/lang/Throwable;)Z

    .line 20
    const/4 p1, 0x0

    .line 21
    iput-object p1, p0, Landroidx/camera/camera2/internal/r4;->u:Landroidx/concurrent/futures/d$a;

    .line 23
    :cond_0
    return-void
.end method

.method private E()Landroid/util/Rational;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/camera2/internal/r4;->e:Landroid/util/Rational;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/camera/camera2/internal/r4;->e:Landroid/util/Rational;

    .line 7
    return-object v0

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/camera/camera2/internal/r4;->a:Landroidx/camera/camera2/internal/y;

    .line 10
    invoke-virtual {v0}, Landroidx/camera/camera2/internal/y;->L()Landroid/graphics/Rect;

    .line 13
    move-result-object v0

    .line 14
    new-instance v1, Landroid/util/Rational;

    .line 16
    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    .line 19
    move-result v2

    .line 20
    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    .line 23
    move-result v0

    .line 24
    invoke-direct {v1, v2, v0}, Landroid/util/Rational;-><init>(II)V

    .line 27
    return-object v1
.end method

.method private static F(Landroidx/camera/core/n2;Landroid/util/Rational;Landroid/util/Rational;ILandroidx/camera/camera2/internal/compat/workaround/l;)Landroid/graphics/PointF;
    .locals 6
    .param p0    # Landroidx/camera/core/n2;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Landroid/util/Rational;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/util/Rational;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/camera/core/n2;->b()Landroid/util/Rational;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p0}, Landroidx/camera/core/n2;->b()Landroid/util/Rational;

    .line 10
    move-result-object p2

    .line 11
    :cond_0
    invoke-virtual {p4, p0, p3}, Landroidx/camera/camera2/internal/compat/workaround/l;->a(Landroidx/camera/core/n2;I)Landroid/graphics/PointF;

    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p2, p1}, Landroid/util/Rational;->equals(Ljava/lang/Object;)Z

    .line 18
    move-result p3

    .line 19
    if-nez p3, :cond_2

    .line 21
    invoke-virtual {p2, p1}, Landroid/util/Rational;->compareTo(Landroid/util/Rational;)I

    .line 24
    move-result p3

    .line 25
    const/high16 p4, 0x3f800000    # 1.0f

    .line 27
    const-wide/high16 v0, 0x4000000000000000L    # 2.0

    .line 29
    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    .line 31
    if-lez p3, :cond_1

    .line 33
    invoke-virtual {p2}, Landroid/util/Rational;->doubleValue()D

    .line 36
    move-result-wide p2

    .line 37
    invoke-virtual {p1}, Landroid/util/Rational;->doubleValue()D

    .line 40
    move-result-wide v4

    .line 41
    div-double/2addr p2, v4

    .line 42
    double-to-float p1, p2

    .line 43
    float-to-double p2, p1

    .line 44
    sub-double/2addr p2, v2

    .line 45
    div-double/2addr p2, v0

    .line 46
    double-to-float p2, p2

    .line 47
    iget p3, p0, Landroid/graphics/PointF;->y:F

    .line 49
    add-float/2addr p2, p3

    .line 50
    div-float/2addr p4, p1

    .line 51
    mul-float/2addr p4, p2

    .line 52
    iput p4, p0, Landroid/graphics/PointF;->y:F

    .line 54
    return-object p0

    .line 55
    :cond_1
    invoke-virtual {p1}, Landroid/util/Rational;->doubleValue()D

    .line 58
    move-result-wide v4

    .line 59
    invoke-virtual {p2}, Landroid/util/Rational;->doubleValue()D

    .line 62
    move-result-wide p1

    .line 63
    div-double/2addr v4, p1

    .line 64
    double-to-float p1, v4

    .line 65
    float-to-double p2, p1

    .line 66
    sub-double/2addr p2, v2

    .line 67
    div-double/2addr p2, v0

    .line 68
    double-to-float p2, p2

    .line 69
    iget p3, p0, Landroid/graphics/PointF;->x:F

    .line 71
    add-float/2addr p2, p3

    .line 72
    div-float/2addr p4, p1

    .line 73
    mul-float/2addr p4, p2

    .line 74
    iput p4, p0, Landroid/graphics/PointF;->x:F

    .line 76
    :cond_2
    return-object p0
.end method

.method private static G(Landroidx/camera/core/n2;Landroid/graphics/PointF;Landroid/graphics/Rect;)Landroid/hardware/camera2/params/MeteringRectangle;
    .locals 5

    .prologue
    .line 1
    iget v0, p2, Landroid/graphics/Rect;->left:I

    .line 3
    int-to-float v0, v0

    .line 4
    iget v1, p1, Landroid/graphics/PointF;->x:F

    .line 6
    invoke-virtual {p2}, Landroid/graphics/Rect;->width()I

    .line 9
    move-result v2

    .line 10
    int-to-float v2, v2

    .line 11
    mul-float/2addr v1, v2

    .line 12
    add-float/2addr v1, v0

    .line 13
    float-to-int v0, v1

    .line 14
    iget v1, p2, Landroid/graphics/Rect;->top:I

    .line 16
    int-to-float v1, v1

    .line 17
    iget p1, p1, Landroid/graphics/PointF;->y:F

    .line 19
    invoke-virtual {p2}, Landroid/graphics/Rect;->height()I

    .line 22
    move-result v2

    .line 23
    int-to-float v2, v2

    .line 24
    mul-float/2addr p1, v2

    .line 25
    add-float/2addr p1, v1

    .line 26
    float-to-int p1, p1

    .line 27
    invoke-virtual {p0}, Landroidx/camera/core/n2;->a()F

    .line 30
    move-result v1

    .line 31
    invoke-virtual {p2}, Landroid/graphics/Rect;->width()I

    .line 34
    move-result v2

    .line 35
    int-to-float v2, v2

    .line 36
    mul-float/2addr v1, v2

    .line 37
    float-to-int v1, v1

    .line 38
    invoke-virtual {p0}, Landroidx/camera/core/n2;->a()F

    .line 41
    move-result p0

    .line 42
    invoke-virtual {p2}, Landroid/graphics/Rect;->height()I

    .line 45
    move-result v2

    .line 46
    int-to-float v2, v2

    .line 47
    mul-float/2addr p0, v2

    .line 48
    float-to-int p0, p0

    .line 49
    new-instance v2, Landroid/graphics/Rect;

    .line 51
    div-int/lit8 v1, v1, 0x2

    .line 53
    sub-int v3, v0, v1

    .line 55
    div-int/lit8 p0, p0, 0x2

    .line 57
    sub-int v4, p1, p0

    .line 59
    add-int/2addr v0, v1

    .line 60
    add-int/2addr p1, p0

    .line 61
    invoke-direct {v2, v3, v4, v0, p1}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 64
    iget p0, v2, Landroid/graphics/Rect;->left:I

    .line 66
    iget p1, p2, Landroid/graphics/Rect;->right:I

    .line 68
    iget v0, p2, Landroid/graphics/Rect;->left:I

    .line 70
    invoke-static {p0, p1, v0}, Landroidx/camera/camera2/internal/r4;->M(III)I

    .line 73
    move-result p0

    .line 74
    iput p0, v2, Landroid/graphics/Rect;->left:I

    .line 76
    iget p0, v2, Landroid/graphics/Rect;->right:I

    .line 78
    iget p1, p2, Landroid/graphics/Rect;->right:I

    .line 80
    iget v0, p2, Landroid/graphics/Rect;->left:I

    .line 82
    invoke-static {p0, p1, v0}, Landroidx/camera/camera2/internal/r4;->M(III)I

    .line 85
    move-result p0

    .line 86
    iput p0, v2, Landroid/graphics/Rect;->right:I

    .line 88
    iget p0, v2, Landroid/graphics/Rect;->top:I

    .line 90
    iget p1, p2, Landroid/graphics/Rect;->bottom:I

    .line 92
    iget v0, p2, Landroid/graphics/Rect;->top:I

    .line 94
    invoke-static {p0, p1, v0}, Landroidx/camera/camera2/internal/r4;->M(III)I

    .line 97
    move-result p0

    .line 98
    iput p0, v2, Landroid/graphics/Rect;->top:I

    .line 100
    iget p0, v2, Landroid/graphics/Rect;->bottom:I

    .line 102
    iget p1, p2, Landroid/graphics/Rect;->bottom:I

    .line 104
    iget p2, p2, Landroid/graphics/Rect;->top:I

    .line 106
    invoke-static {p0, p1, p2}, Landroidx/camera/camera2/internal/r4;->M(III)I

    .line 109
    move-result p0

    .line 110
    iput p0, v2, Landroid/graphics/Rect;->bottom:I

    .line 112
    new-instance p0, Landroid/hardware/camera2/params/MeteringRectangle;

    .line 114
    const/16 p1, 0x3e8

    .line 116
    invoke-direct {p0, v2, p1}, Landroid/hardware/camera2/params/MeteringRectangle;-><init>(Landroid/graphics/Rect;I)V

    .line 119
    return-object p0
.end method

.method private H(Ljava/util/List;ILandroid/util/Rational;Landroid/graphics/Rect;I)Ljava/util/List;
    .locals 4
    .param p1    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Landroid/util/Rational;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p4    # Landroid/graphics/Rect;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/camera/core/n2;",
            ">;I",
            "Landroid/util/Rational;",
            "Landroid/graphics/Rect;",
            "I)",
            "Ljava/util/List<",
            "Landroid/hardware/camera2/params/MeteringRectangle;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_6

    .line 7
    if-nez p2, :cond_0

    .line 9
    goto :goto_2

    .line 10
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 15
    new-instance v1, Landroid/util/Rational;

    .line 17
    invoke-virtual {p4}, Landroid/graphics/Rect;->width()I

    .line 20
    move-result v2

    .line 21
    invoke-virtual {p4}, Landroid/graphics/Rect;->height()I

    .line 24
    move-result v3

    .line 25
    invoke-direct {v1, v2, v3}, Landroid/util/Rational;-><init>(II)V

    .line 28
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 31
    move-result-object p1

    .line 32
    :cond_1
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_5

    .line 38
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 41
    move-result-object v2

    .line 42
    check-cast v2, Landroidx/camera/core/n2;

    .line 44
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 47
    move-result v3

    .line 48
    if-ne v3, p2, :cond_2

    .line 50
    goto :goto_1

    .line 51
    :cond_2
    invoke-static {v2}, Landroidx/camera/camera2/internal/r4;->L(Landroidx/camera/core/n2;)Z

    .line 54
    move-result v3

    .line 55
    if-nez v3, :cond_3

    .line 57
    goto :goto_0

    .line 58
    :cond_3
    iget-object v3, p0, Landroidx/camera/camera2/internal/r4;->f:Landroidx/camera/camera2/internal/compat/workaround/l;

    .line 60
    invoke-static {v2, v1, p3, p5, v3}, Landroidx/camera/camera2/internal/r4;->F(Landroidx/camera/core/n2;Landroid/util/Rational;Landroid/util/Rational;ILandroidx/camera/camera2/internal/compat/workaround/l;)Landroid/graphics/PointF;

    .line 63
    move-result-object v3

    .line 64
    invoke-static {v2, v3, p4}, Landroidx/camera/camera2/internal/r4;->G(Landroidx/camera/core/n2;Landroid/graphics/PointF;Landroid/graphics/Rect;)Landroid/hardware/camera2/params/MeteringRectangle;

    .line 67
    move-result-object v2

    .line 68
    invoke-virtual {v2}, Landroid/hardware/camera2/params/MeteringRectangle;->getWidth()I

    .line 71
    move-result v3

    .line 72
    if-eqz v3, :cond_1

    .line 74
    invoke-virtual {v2}, Landroid/hardware/camera2/params/MeteringRectangle;->getHeight()I

    .line 77
    move-result v3

    .line 78
    if-nez v3, :cond_4

    .line 80
    goto :goto_0

    .line 81
    :cond_4
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 84
    goto :goto_0

    .line 85
    :cond_5
    :goto_1
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 88
    move-result-object p1

    .line 89
    return-object p1

    .line 90
    :cond_6
    :goto_2
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 92
    return-object p1
.end method

.method private I()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/camera2/internal/r4;->a:Landroidx/camera/camera2/internal/y;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Landroidx/camera/camera2/internal/y;->W(I)I

    .line 7
    move-result v0

    .line 8
    if-ne v0, v1, :cond_0

    .line 10
    return v1

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0
.end method

.method private static L(Landroidx/camera/core/n2;)Z
    .locals 3
    .param p0    # Landroidx/camera/core/n2;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/camera/core/n2;->c()F

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    cmpl-float v0, v0, v1

    .line 8
    if-ltz v0, :cond_0

    .line 10
    invoke-virtual {p0}, Landroidx/camera/core/n2;->c()F

    .line 13
    move-result v0

    .line 14
    const/high16 v2, 0x3f800000    # 1.0f

    .line 16
    cmpg-float v0, v0, v2

    .line 18
    if-gtz v0, :cond_0

    .line 20
    invoke-virtual {p0}, Landroidx/camera/core/n2;->d()F

    .line 23
    move-result v0

    .line 24
    cmpl-float v0, v0, v1

    .line 26
    if-ltz v0, :cond_0

    .line 28
    invoke-virtual {p0}, Landroidx/camera/core/n2;->d()F

    .line 31
    move-result p0

    .line 32
    cmpg-float p0, p0, v2

    .line 34
    if-gtz p0, :cond_0

    .line 36
    const/4 p0, 0x1

    .line 37
    return p0

    .line 38
    :cond_0
    const/4 p0, 0x0

    .line 39
    return p0
.end method

.method private static M(III)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p2}, Ljava/lang/Math;->max(II)I

    .line 4
    move-result p0

    .line 5
    invoke-static {p0, p1}, Ljava/lang/Math;->min(II)I

    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method private Q()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/camera2/internal/r4;->q:[Landroid/hardware/camera2/params/MeteringRectangle;

    .line 3
    array-length v0, v0

    .line 4
    if-lez v0, :cond_0

    .line 6
    const/4 v0, 0x1

    .line 7
    return v0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return v0
.end method

.method public static synthetic a(Landroidx/camera/camera2/internal/r4;IJLandroid/hardware/camera2/TotalCaptureResult;)Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    sget-object v0, Landroid/hardware/camera2/CaptureResult;->CONTROL_AF_MODE:Landroid/hardware/camera2/CaptureResult$Key;

    .line 6
    invoke-virtual {p4, v0}, Landroid/hardware/camera2/CaptureResult;->get(Landroid/hardware/camera2/CaptureResult$Key;)Ljava/lang/Object;

    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Ljava/lang/Integer;

    .line 12
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 15
    move-result v0

    .line 16
    if-ne v0, p1, :cond_0

    .line 18
    invoke-static {p4, p2, p3}, Landroidx/camera/camera2/internal/y;->f0(Landroid/hardware/camera2/TotalCaptureResult;J)Z

    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_0

    .line 24
    invoke-direct {p0}, Landroidx/camera/camera2/internal/r4;->w()V

    .line 27
    const/4 p0, 0x1

    .line 28
    return p0

    .line 29
    :cond_0
    const/4 p0, 0x0

    .line 30
    return p0
.end method

.method public static synthetic b(Landroidx/camera/camera2/internal/r4;ZLandroidx/concurrent/futures/d$a;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/camera2/internal/r4;->a:Landroidx/camera/camera2/internal/y;

    .line 3
    iget-object v1, p0, Landroidx/camera/camera2/internal/r4;->w:Landroidx/camera/camera2/internal/y$c;

    .line 5
    invoke-virtual {v0, v1}, Landroidx/camera/camera2/internal/y;->j0(Landroidx/camera/camera2/internal/y$c;)V

    .line 8
    iput-boolean p1, p0, Landroidx/camera/camera2/internal/r4;->v:Z

    .line 10
    invoke-direct {p0, p2}, Landroidx/camera/camera2/internal/r4;->z(Landroidx/concurrent/futures/d$a;)V

    .line 13
    return-void
.end method

.method public static synthetic c(Landroidx/camera/camera2/internal/r4;Landroidx/camera/core/x0;JLandroidx/concurrent/futures/d$a;)Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/camera2/internal/r4;->b:Ljava/util/concurrent/Executor;

    .line 3
    new-instance v1, Landroidx/camera/camera2/internal/j4;

    .line 5
    move-object v2, p0

    .line 6
    move-object v4, p1

    .line 7
    move-wide v5, p2

    .line 8
    move-object v3, p4

    .line 9
    invoke-direct/range {v1 .. v6}, Landroidx/camera/camera2/internal/j4;-><init>(Landroidx/camera/camera2/internal/r4;Landroidx/concurrent/futures/d$a;Landroidx/camera/core/x0;J)V

    .line 12
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 15
    const-string p0, "startFocusAndMetering"

    .line 17
    return-object p0
.end method

.method public static synthetic d(Landroidx/camera/camera2/internal/r4;J)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/camera2/internal/r4;->b:Ljava/util/concurrent/Executor;

    .line 3
    new-instance v1, Landroidx/camera/camera2/internal/c4;

    .line 5
    invoke-direct {v1, p0, p1, p2}, Landroidx/camera/camera2/internal/c4;-><init>(Landroidx/camera/camera2/internal/r4;J)V

    .line 8
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 11
    return-void
.end method

.method public static synthetic e(Landroidx/camera/camera2/internal/r4;J)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/camera2/internal/r4;->b:Ljava/util/concurrent/Executor;

    .line 3
    new-instance v1, Landroidx/camera/camera2/internal/h4;

    .line 5
    invoke-direct {v1, p0, p1, p2}, Landroidx/camera/camera2/internal/h4;-><init>(Landroidx/camera/camera2/internal/r4;J)V

    .line 8
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 11
    return-void
.end method

.method public static synthetic f(Landroidx/camera/camera2/internal/r4;ZLandroidx/concurrent/futures/d$a;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/camera2/internal/r4;->b:Ljava/util/concurrent/Executor;

    .line 3
    new-instance v1, Landroidx/camera/camera2/internal/f4;

    .line 5
    invoke-direct {v1, p0, p1, p2}, Landroidx/camera/camera2/internal/f4;-><init>(Landroidx/camera/camera2/internal/r4;ZLandroidx/concurrent/futures/d$a;)V

    .line 8
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 11
    const-string p0, "enableExternalFlashAeMode"

    .line 13
    return-object p0
.end method

.method public static synthetic g(Landroidx/camera/camera2/internal/r4;Landroidx/concurrent/futures/d$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/camera/camera2/internal/r4;->s(Landroidx/concurrent/futures/d$a;)V

    .line 4
    return-void
.end method

.method public static synthetic h(Landroidx/camera/camera2/internal/r4;Landroidx/concurrent/futures/d$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/camera/camera2/internal/r4;->V(Landroidx/concurrent/futures/d$a;)V

    .line 4
    return-void
.end method

.method public static synthetic i(Landroidx/camera/camera2/internal/r4;JLandroidx/concurrent/futures/d$a;Landroid/hardware/camera2/TotalCaptureResult;)Z
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    sget-object v0, Landroid/hardware/camera2/CaptureResult;->CONTROL_AE_MODE:Landroid/hardware/camera2/CaptureResult$Key;

    .line 6
    invoke-virtual {p4, v0}, Landroid/hardware/camera2/CaptureResult;->get(Landroid/hardware/camera2/CaptureResult$Key;)Ljava/lang/Object;

    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Ljava/lang/Integer;

    .line 12
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 15
    move-result v0

    .line 16
    const/4 v1, 0x5

    .line 17
    const/4 v2, 0x0

    .line 18
    const/4 v3, 0x1

    .line 19
    if-ne v0, v1, :cond_0

    .line 21
    move v0, v3

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move v0, v2

    .line 24
    :goto_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 26
    const-string v4, "enableExternalFlashAeMode: isAeModeExternalFlash = "

    .line 28
    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 31
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 34
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    move-result-object v1

    .line 38
    const-string v4, "FocusMeteringControl"

    .line 40
    invoke-static {v4, v1}, Landroidx/camera/core/j2;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 43
    iget-boolean p0, p0, Landroidx/camera/camera2/internal/r4;->v:Z

    .line 45
    if-ne v0, p0, :cond_2

    .line 47
    invoke-static {p4, p1, p2}, Landroidx/camera/camera2/internal/y;->f0(Landroid/hardware/camera2/TotalCaptureResult;J)Z

    .line 50
    move-result p0

    .line 51
    if-eqz p0, :cond_2

    .line 53
    new-instance p0, Ljava/lang/StringBuilder;

    .line 55
    const-string p1, "enableExternalFlashAeMode: session updated with isAeModeExternalFlash = "

    .line 57
    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 60
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 63
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    move-result-object p0

    .line 67
    invoke-static {v4, p0}, Landroidx/camera/core/j2;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 70
    if-eqz p3, :cond_1

    .line 72
    const/4 p0, 0x0

    .line 73
    invoke-virtual {p3, p0}, Landroidx/concurrent/futures/d$a;->c(Ljava/lang/Object;)Z

    .line 76
    :cond_1
    return v3

    .line 77
    :cond_2
    return v2
.end method

.method public static synthetic j(Landroidx/camera/camera2/internal/r4;Landroidx/concurrent/futures/d$a;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/camera2/internal/r4;->b:Ljava/util/concurrent/Executor;

    .line 3
    new-instance v1, Landroidx/camera/camera2/internal/l4;

    .line 5
    invoke-direct {v1, p0, p1}, Landroidx/camera/camera2/internal/l4;-><init>(Landroidx/camera/camera2/internal/r4;Landroidx/concurrent/futures/d$a;)V

    .line 8
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 11
    const-string p0, "triggerAePrecapture"

    .line 13
    return-object p0
.end method

.method public static synthetic k(Landroidx/camera/camera2/internal/r4;J)V
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/camera/camera2/internal/r4;->k:J

    .line 3
    cmp-long p1, p1, v0

    .line 5
    if-nez p1, :cond_0

    .line 7
    const/4 p1, 0x0

    .line 8
    iput-boolean p1, p0, Landroidx/camera/camera2/internal/r4;->m:Z

    .line 10
    invoke-virtual {p0, p1}, Landroidx/camera/camera2/internal/r4;->v(Z)V

    .line 13
    :cond_0
    return-void
.end method

.method public static synthetic l(Landroidx/camera/camera2/internal/r4;ZJLandroid/hardware/camera2/TotalCaptureResult;)Z
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    sget-object v0, Landroid/hardware/camera2/CaptureResult;->CONTROL_AF_STATE:Landroid/hardware/camera2/CaptureResult$Key;

    .line 6
    invoke-virtual {p4, v0}, Landroid/hardware/camera2/CaptureResult;->get(Landroid/hardware/camera2/CaptureResult$Key;)Ljava/lang/Object;

    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Ljava/lang/Integer;

    .line 12
    invoke-direct {p0}, Landroidx/camera/camera2/internal/r4;->Q()Z

    .line 15
    move-result v1

    .line 16
    const/4 v2, 0x0

    .line 17
    const/4 v3, 0x1

    .line 18
    if-eqz v1, :cond_3

    .line 20
    if-eqz p1, :cond_2

    .line 22
    if-nez v0, :cond_0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object p1, p0, Landroidx/camera/camera2/internal/r4;->h:Ljava/lang/Integer;

    .line 27
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 30
    move-result p1

    .line 31
    const/4 v1, 0x3

    .line 32
    if-ne p1, v1, :cond_3

    .line 34
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 37
    move-result p1

    .line 38
    const/4 v1, 0x4

    .line 39
    if-ne p1, v1, :cond_1

    .line 41
    iput-boolean v3, p0, Landroidx/camera/camera2/internal/r4;->m:Z

    .line 43
    iput-boolean v3, p0, Landroidx/camera/camera2/internal/r4;->l:Z

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 49
    move-result p1

    .line 50
    const/4 v1, 0x5

    .line 51
    if-ne p1, v1, :cond_3

    .line 53
    iput-boolean v2, p0, Landroidx/camera/camera2/internal/r4;->m:Z

    .line 55
    iput-boolean v3, p0, Landroidx/camera/camera2/internal/r4;->l:Z

    .line 57
    goto :goto_1

    .line 58
    :cond_2
    :goto_0
    iput-boolean v3, p0, Landroidx/camera/camera2/internal/r4;->m:Z

    .line 60
    iput-boolean v3, p0, Landroidx/camera/camera2/internal/r4;->l:Z

    .line 62
    :cond_3
    :goto_1
    iget-boolean p1, p0, Landroidx/camera/camera2/internal/r4;->l:Z

    .line 64
    if-eqz p1, :cond_4

    .line 66
    invoke-static {p4, p2, p3}, Landroidx/camera/camera2/internal/y;->f0(Landroid/hardware/camera2/TotalCaptureResult;J)Z

    .line 69
    move-result p1

    .line 70
    if-eqz p1, :cond_4

    .line 72
    iget-boolean p1, p0, Landroidx/camera/camera2/internal/r4;->m:Z

    .line 74
    invoke-virtual {p0, p1}, Landroidx/camera/camera2/internal/r4;->v(Z)V

    .line 77
    return v3

    .line 78
    :cond_4
    iget-object p1, p0, Landroidx/camera/camera2/internal/r4;->h:Ljava/lang/Integer;

    .line 80
    invoke-virtual {p1, v0}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 83
    move-result p1

    .line 84
    if-nez p1, :cond_5

    .line 86
    if-eqz v0, :cond_5

    .line 88
    iput-object v0, p0, Landroidx/camera/camera2/internal/r4;->h:Ljava/lang/Integer;

    .line 90
    :cond_5
    return v2
.end method

.method public static synthetic m(Landroidx/camera/camera2/internal/r4;J)V
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/camera/camera2/internal/r4;->k:J

    .line 3
    cmp-long p1, p1, v0

    .line 5
    if-nez p1, :cond_0

    .line 7
    invoke-virtual {p0}, Landroidx/camera/camera2/internal/r4;->t()V

    .line 10
    :cond_0
    return-void
.end method

.method public static synthetic n(Landroidx/camera/camera2/internal/r4;Landroidx/concurrent/futures/d$a;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/camera2/internal/r4;->b:Ljava/util/concurrent/Executor;

    .line 3
    new-instance v1, Landroidx/camera/camera2/internal/i4;

    .line 5
    invoke-direct {v1, p0, p1}, Landroidx/camera/camera2/internal/i4;-><init>(Landroidx/camera/camera2/internal/r4;Landroidx/concurrent/futures/d$a;)V

    .line 8
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 11
    const-string p0, "cancelFocusAndMetering"

    .line 13
    return-object p0
.end method

.method public static synthetic o(Landroidx/camera/camera2/internal/r4;Landroidx/concurrent/futures/d$a;Landroidx/camera/core/x0;J)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Landroidx/camera/camera2/internal/r4;->T(Landroidx/concurrent/futures/d$a;Landroidx/camera/core/x0;J)V

    .line 4
    return-void
.end method

.method private u()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/camera2/internal/r4;->j:Ljava/util/concurrent/ScheduledFuture;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-interface {v0, v1}, Ljava/util/concurrent/Future;->cancel(Z)Z

    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Landroidx/camera/camera2/internal/r4;->j:Ljava/util/concurrent/ScheduledFuture;

    .line 12
    :cond_0
    return-void
.end method

.method private w()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/camera2/internal/r4;->u:Landroidx/concurrent/futures/d$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Landroidx/concurrent/futures/d$a;->c(Ljava/lang/Object;)Z

    .line 9
    iput-object v1, p0, Landroidx/camera/camera2/internal/r4;->u:Landroidx/concurrent/futures/d$a;

    .line 11
    :cond_0
    return-void
.end method

.method private x()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/camera2/internal/r4;->i:Ljava/util/concurrent/ScheduledFuture;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-interface {v0, v1}, Ljava/util/concurrent/Future;->cancel(Z)Z

    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Landroidx/camera/camera2/internal/r4;->i:Ljava/util/concurrent/ScheduledFuture;

    .line 12
    :cond_0
    return-void
.end method

.method private z(Landroidx/concurrent/futures/d$a;)V
    .locals 3
    .param p1    # Landroidx/concurrent/futures/d$a;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1c
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/concurrent/futures/d$a<",
            "Ljava/lang/Void;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/camera/camera2/internal/r4;->d:Z

    .line 3
    if-nez v0, :cond_1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    new-instance v0, Landroidx/camera/core/CameraControl$OperationCanceledException;

    .line 9
    const-string v1, "Camera is not active."

    .line 11
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 14
    invoke-virtual {p1, v0}, Landroidx/concurrent/futures/d$a;->f(Ljava/lang/Throwable;)Z

    .line 17
    :cond_0
    return-void

    .line 18
    :cond_1
    iget-object v0, p0, Landroidx/camera/camera2/internal/r4;->a:Landroidx/camera/camera2/internal/y;

    .line 20
    invoke-virtual {v0}, Landroidx/camera/camera2/internal/y;->s0()J

    .line 23
    move-result-wide v0

    .line 24
    new-instance v2, Landroidx/camera/camera2/internal/g4;

    .line 26
    invoke-direct {v2, p0, v0, v1, p1}, Landroidx/camera/camera2/internal/g4;-><init>(Landroidx/camera/camera2/internal/r4;JLandroidx/concurrent/futures/d$a;)V

    .line 29
    iput-object v2, p0, Landroidx/camera/camera2/internal/r4;->w:Landroidx/camera/camera2/internal/y$c;

    .line 31
    iget-object p1, p0, Landroidx/camera/camera2/internal/r4;->a:Landroidx/camera/camera2/internal/y;

    .line 33
    invoke-virtual {p1, v2}, Landroidx/camera/camera2/internal/y;->G(Landroidx/camera/camera2/internal/y$c;)V

    .line 36
    return-void
.end method


# virtual methods
.method D()I
    .locals 2
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/camera/camera2/internal/r4;->n:I

    .line 3
    const/4 v1, 0x3

    .line 4
    if-eq v0, v1, :cond_0

    .line 6
    const/4 v0, 0x4

    .line 7
    return v0

    .line 8
    :cond_0
    return v1
.end method

.method J()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/camera/camera2/internal/r4;->v:Z

    .line 3
    return v0
.end method

.method K(Landroidx/camera/core/x0;)Z
    .locals 8
    .param p1    # Landroidx/camera/core/x0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/camera2/internal/r4;->a:Landroidx/camera/camera2/internal/y;

    .line 3
    invoke-virtual {v0}, Landroidx/camera/camera2/internal/y;->L()Landroid/graphics/Rect;

    .line 6
    move-result-object v5

    .line 7
    invoke-direct {p0}, Landroidx/camera/camera2/internal/r4;->E()Landroid/util/Rational;

    .line 10
    move-result-object v4

    .line 11
    invoke-virtual {p1}, Landroidx/camera/core/x0;->c()Ljava/util/List;

    .line 14
    move-result-object v2

    .line 15
    iget-object v0, p0, Landroidx/camera/camera2/internal/r4;->a:Landroidx/camera/camera2/internal/y;

    .line 17
    invoke-virtual {v0}, Landroidx/camera/camera2/internal/y;->Q()I

    .line 20
    move-result v3

    .line 21
    const/4 v6, 0x1

    .line 22
    move-object v1, p0

    .line 23
    invoke-direct/range {v1 .. v6}, Landroidx/camera/camera2/internal/r4;->H(Ljava/util/List;ILandroid/util/Rational;Landroid/graphics/Rect;I)Ljava/util/List;

    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {p1}, Landroidx/camera/core/x0;->b()Ljava/util/List;

    .line 30
    move-result-object v2

    .line 31
    iget-object v3, v1, Landroidx/camera/camera2/internal/r4;->a:Landroidx/camera/camera2/internal/y;

    .line 33
    invoke-virtual {v3}, Landroidx/camera/camera2/internal/y;->P()I

    .line 36
    move-result v3

    .line 37
    const/4 v6, 0x2

    .line 38
    invoke-direct/range {v1 .. v6}, Landroidx/camera/camera2/internal/r4;->H(Ljava/util/List;ILandroid/util/Rational;Landroid/graphics/Rect;I)Ljava/util/List;

    .line 41
    move-result-object v7

    .line 42
    invoke-virtual {p1}, Landroidx/camera/core/x0;->d()Ljava/util/List;

    .line 45
    move-result-object v2

    .line 46
    iget-object p1, v1, Landroidx/camera/camera2/internal/r4;->a:Landroidx/camera/camera2/internal/y;

    .line 48
    invoke-virtual {p1}, Landroidx/camera/camera2/internal/y;->R()I

    .line 51
    move-result v3

    .line 52
    const/4 v6, 0x4

    .line 53
    invoke-direct/range {v1 .. v6}, Landroidx/camera/camera2/internal/r4;->H(Ljava/util/List;ILandroid/util/Rational;Landroid/graphics/Rect;I)Ljava/util/List;

    .line 56
    move-result-object p1

    .line 57
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 60
    move-result v0

    .line 61
    if-eqz v0, :cond_1

    .line 63
    invoke-interface {v7}, Ljava/util/List;->isEmpty()Z

    .line 66
    move-result v0

    .line 67
    if-eqz v0, :cond_1

    .line 69
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 72
    move-result p1

    .line 73
    if-nez p1, :cond_0

    .line 75
    goto :goto_0

    .line 76
    :cond_0
    const/4 p1, 0x0

    .line 77
    return p1

    .line 78
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 79
    return p1
.end method

.method N(Z)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/camera/camera2/internal/r4;->d:Z

    .line 3
    if-ne p1, v0, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iput-boolean p1, p0, Landroidx/camera/camera2/internal/r4;->d:Z

    .line 8
    iget-boolean p1, p0, Landroidx/camera/camera2/internal/r4;->d:Z

    .line 10
    if-nez p1, :cond_1

    .line 12
    invoke-virtual {p0}, Landroidx/camera/camera2/internal/r4;->t()V

    .line 15
    :cond_1
    :goto_0
    return-void
.end method

.method public O(Landroid/util/Rational;)V
    .locals 0
    .param p1    # Landroid/util/Rational;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/camera/camera2/internal/r4;->e:Landroid/util/Rational;

    .line 3
    return-void
.end method

.method P(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/camera/camera2/internal/r4;->n:I

    .line 3
    return-void
.end method

.method R(Landroidx/camera/core/x0;)Lcom/google/common/util/concurrent/t1;
    .locals 2
    .param p1    # Landroidx/camera/core/x0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/camera/core/x0;",
            ")",
            "Lcom/google/common/util/concurrent/t1<",
            "Landroidx/camera/core/y0;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const-wide/16 v0, 0x1388

    .line 3
    invoke-virtual {p0, p1, v0, v1}, Landroidx/camera/camera2/internal/r4;->S(Landroidx/camera/core/x0;J)Lcom/google/common/util/concurrent/t1;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method S(Landroidx/camera/core/x0;J)Lcom/google/common/util/concurrent/t1;
    .locals 1
    .param p1    # Landroidx/camera/core/x0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/camera/core/x0;",
            "J)",
            "Lcom/google/common/util/concurrent/t1<",
            "Landroidx/camera/core/y0;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/camera/camera2/internal/k4;

    .line 3
    invoke-direct {v0, p0, p1, p2, p3}, Landroidx/camera/camera2/internal/k4;-><init>(Landroidx/camera/camera2/internal/r4;Landroidx/camera/core/x0;J)V

    .line 6
    invoke-static {v0}, Landroidx/concurrent/futures/d;->a(Landroidx/concurrent/futures/d$c;)Lcom/google/common/util/concurrent/t1;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method T(Landroidx/concurrent/futures/d$a;Landroidx/camera/core/x0;J)V
    .locals 9
    .param p1    # Landroidx/concurrent/futures/d$a;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/camera/core/x0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/concurrent/futures/d$a<",
            "Landroidx/camera/core/y0;",
            ">;",
            "Landroidx/camera/core/x0;",
            "J)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v1, p0, Landroidx/camera/camera2/internal/r4;->d:Z

    .line 3
    if-nez v1, :cond_0

    .line 5
    new-instance v1, Landroidx/camera/core/CameraControl$OperationCanceledException;

    .line 7
    const-string v2, "Camera is not active."

    .line 9
    invoke-direct {v1, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 12
    invoke-virtual {p1, v1}, Landroidx/concurrent/futures/d$a;->f(Ljava/lang/Throwable;)Z

    .line 15
    return-void

    .line 16
    :cond_0
    iget-object v1, p0, Landroidx/camera/camera2/internal/r4;->a:Landroidx/camera/camera2/internal/y;

    .line 18
    invoke-virtual {v1}, Landroidx/camera/camera2/internal/y;->L()Landroid/graphics/Rect;

    .line 21
    move-result-object v4

    .line 22
    invoke-direct {p0}, Landroidx/camera/camera2/internal/r4;->E()Landroid/util/Rational;

    .line 25
    move-result-object v3

    .line 26
    invoke-virtual {p2}, Landroidx/camera/core/x0;->c()Ljava/util/List;

    .line 29
    move-result-object v1

    .line 30
    iget-object v2, p0, Landroidx/camera/camera2/internal/r4;->a:Landroidx/camera/camera2/internal/y;

    .line 32
    invoke-virtual {v2}, Landroidx/camera/camera2/internal/y;->Q()I

    .line 35
    move-result v2

    .line 36
    const/4 v5, 0x1

    .line 37
    move-object v0, p0

    .line 38
    invoke-direct/range {v0 .. v5}, Landroidx/camera/camera2/internal/r4;->H(Ljava/util/List;ILandroid/util/Rational;Landroid/graphics/Rect;I)Ljava/util/List;

    .line 41
    move-result-object v7

    .line 42
    invoke-virtual {p2}, Landroidx/camera/core/x0;->b()Ljava/util/List;

    .line 45
    move-result-object v1

    .line 46
    iget-object v2, p0, Landroidx/camera/camera2/internal/r4;->a:Landroidx/camera/camera2/internal/y;

    .line 48
    invoke-virtual {v2}, Landroidx/camera/camera2/internal/y;->P()I

    .line 51
    move-result v2

    .line 52
    const/4 v5, 0x2

    .line 53
    invoke-direct/range {v0 .. v5}, Landroidx/camera/camera2/internal/r4;->H(Ljava/util/List;ILandroid/util/Rational;Landroid/graphics/Rect;I)Ljava/util/List;

    .line 56
    move-result-object v8

    .line 57
    invoke-virtual {p2}, Landroidx/camera/core/x0;->d()Ljava/util/List;

    .line 60
    move-result-object v1

    .line 61
    iget-object v2, p0, Landroidx/camera/camera2/internal/r4;->a:Landroidx/camera/camera2/internal/y;

    .line 63
    invoke-virtual {v2}, Landroidx/camera/camera2/internal/y;->R()I

    .line 66
    move-result v2

    .line 67
    const/4 v5, 0x4

    .line 68
    invoke-direct/range {v0 .. v5}, Landroidx/camera/camera2/internal/r4;->H(Ljava/util/List;ILandroid/util/Rational;Landroid/graphics/Rect;I)Ljava/util/List;

    .line 71
    move-result-object v1

    .line 72
    invoke-interface {v7}, Ljava/util/List;->isEmpty()Z

    .line 75
    move-result v2

    .line 76
    if-eqz v2, :cond_1

    .line 78
    invoke-interface {v8}, Ljava/util/List;->isEmpty()Z

    .line 81
    move-result v2

    .line 82
    if-eqz v2, :cond_1

    .line 84
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 87
    move-result v2

    .line 88
    if-eqz v2, :cond_1

    .line 90
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 92
    const-string v2, "None of the specified AF/AE/AWB MeteringPoints is supported on this camera."

    .line 94
    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 97
    invoke-virtual {p1, v1}, Landroidx/concurrent/futures/d$a;->f(Ljava/lang/Throwable;)Z

    .line 100
    return-void

    .line 101
    :cond_1
    const-string v2, "Cancelled by another startFocusAndMetering()"

    .line 103
    invoke-direct {p0, v2}, Landroidx/camera/camera2/internal/r4;->B(Ljava/lang/String;)V

    .line 106
    invoke-direct {p0, v2}, Landroidx/camera/camera2/internal/r4;->C(Ljava/lang/String;)V

    .line 109
    invoke-direct {p0}, Landroidx/camera/camera2/internal/r4;->x()V

    .line 112
    iput-object p1, p0, Landroidx/camera/camera2/internal/r4;->t:Landroidx/concurrent/futures/d$a;

    .line 114
    sget-object v2, Landroidx/camera/camera2/internal/r4;->z:[Landroid/hardware/camera2/params/MeteringRectangle;

    .line 116
    invoke-interface {v7, v2}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 119
    move-result-object v3

    .line 120
    check-cast v3, [Landroid/hardware/camera2/params/MeteringRectangle;

    .line 122
    invoke-interface {v8, v2}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 125
    move-result-object v4

    .line 126
    check-cast v4, [Landroid/hardware/camera2/params/MeteringRectangle;

    .line 128
    invoke-interface {v1, v2}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 131
    move-result-object v1

    .line 132
    check-cast v1, [Landroid/hardware/camera2/params/MeteringRectangle;

    .line 134
    move-object v0, v3

    .line 135
    move-object v3, v1

    .line 136
    move-object v1, v0

    .line 137
    move-object v0, p0

    .line 138
    move-wide v5, p3

    .line 139
    move-object v2, v4

    .line 140
    move-object v4, p2

    .line 141
    invoke-direct/range {v0 .. v6}, Landroidx/camera/camera2/internal/r4;->A([Landroid/hardware/camera2/params/MeteringRectangle;[Landroid/hardware/camera2/params/MeteringRectangle;[Landroid/hardware/camera2/params/MeteringRectangle;Landroidx/camera/core/x0;J)V

    .line 144
    return-void
.end method

.method U()Lcom/google/common/util/concurrent/t1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/common/util/concurrent/t1<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/camera/camera2/internal/m4;

    .line 3
    invoke-direct {v0, p0}, Landroidx/camera/camera2/internal/m4;-><init>(Landroidx/camera/camera2/internal/r4;)V

    .line 6
    invoke-static {v0}, Landroidx/concurrent/futures/d;->a(Landroidx/concurrent/futures/d$c;)Lcom/google/common/util/concurrent/t1;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method V(Landroidx/concurrent/futures/d$a;)V
    .locals 4
    .param p1    # Landroidx/concurrent/futures/d$a;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/concurrent/futures/d$a<",
            "Ljava/lang/Void;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "FocusMeteringControl"

    .line 3
    const-string v1, "triggerAePrecapture"

    .line 5
    invoke-static {v0, v1}, Landroidx/camera/core/j2;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    iget-boolean v0, p0, Landroidx/camera/camera2/internal/r4;->d:Z

    .line 10
    if-nez v0, :cond_1

    .line 12
    if-eqz p1, :cond_0

    .line 14
    new-instance v0, Landroidx/camera/core/CameraControl$OperationCanceledException;

    .line 16
    const-string v1, "Camera is not active."

    .line 18
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 21
    invoke-virtual {p1, v0}, Landroidx/concurrent/futures/d$a;->f(Ljava/lang/Throwable;)Z

    .line 24
    :cond_0
    return-void

    .line 25
    :cond_1
    new-instance v0, Landroidx/camera/core/impl/u0$a;

    .line 27
    invoke-direct {v0}, Landroidx/camera/core/impl/u0$a;-><init>()V

    .line 30
    iget v1, p0, Landroidx/camera/camera2/internal/r4;->n:I

    .line 32
    invoke-virtual {v0, v1}, Landroidx/camera/core/impl/u0$a;->z(I)V

    .line 35
    const/4 v1, 0x1

    .line 36
    invoke-virtual {v0, v1}, Landroidx/camera/core/impl/u0$a;->A(Z)V

    .line 39
    new-instance v2, Landroidx/camera/camera2/impl/a$a;

    .line 41
    invoke-direct {v2}, Landroidx/camera/camera2/impl/a$a;-><init>()V

    .line 44
    sget-object v3, Landroid/hardware/camera2/CaptureRequest;->CONTROL_AE_PRECAPTURE_TRIGGER:Landroid/hardware/camera2/CaptureRequest$Key;

    .line 46
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v2, v3, v1}, Landroidx/camera/camera2/impl/a$a;->l(Landroid/hardware/camera2/CaptureRequest$Key;Ljava/lang/Object;)Landroidx/camera/camera2/impl/a$a;

    .line 53
    invoke-virtual {v2}, Landroidx/camera/camera2/impl/a$a;->b()Landroidx/camera/camera2/impl/a;

    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v0, v1}, Landroidx/camera/core/impl/u0$a;->e(Landroidx/camera/core/impl/w0;)V

    .line 60
    new-instance v1, Landroidx/camera/camera2/internal/r4$b;

    .line 62
    invoke-direct {v1, p0, p1}, Landroidx/camera/camera2/internal/r4$b;-><init>(Landroidx/camera/camera2/internal/r4;Landroidx/concurrent/futures/d$a;)V

    .line 65
    invoke-virtual {v0, v1}, Landroidx/camera/core/impl/u0$a;->c(Landroidx/camera/core/impl/r;)V

    .line 68
    iget-object p1, p0, Landroidx/camera/camera2/internal/r4;->a:Landroidx/camera/camera2/internal/y;

    .line 70
    invoke-virtual {v0}, Landroidx/camera/core/impl/u0$a;->h()Landroidx/camera/core/impl/u0;

    .line 73
    move-result-object v0

    .line 74
    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 77
    move-result-object v0

    .line 78
    invoke-virtual {p1, v0}, Landroidx/camera/camera2/internal/y;->p0(Ljava/util/List;)V

    .line 81
    return-void
.end method

.method W(Landroidx/concurrent/futures/d$a;Z)V
    .locals 5
    .param p1    # Landroidx/concurrent/futures/d$a;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/concurrent/futures/d$a<",
            "Landroidx/camera/core/impl/v;",
            ">;Z)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/camera/camera2/internal/r4;->d:Z

    .line 3
    if-nez v0, :cond_1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    new-instance p2, Landroidx/camera/core/CameraControl$OperationCanceledException;

    .line 9
    const-string v0, "Camera is not active."

    .line 11
    invoke-direct {p2, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 14
    invoke-virtual {p1, p2}, Landroidx/concurrent/futures/d$a;->f(Ljava/lang/Throwable;)Z

    .line 17
    :cond_0
    return-void

    .line 18
    :cond_1
    new-instance v0, Landroidx/camera/core/impl/u0$a;

    .line 20
    invoke-direct {v0}, Landroidx/camera/core/impl/u0$a;-><init>()V

    .line 23
    iget v1, p0, Landroidx/camera/camera2/internal/r4;->n:I

    .line 25
    invoke-virtual {v0, v1}, Landroidx/camera/core/impl/u0$a;->z(I)V

    .line 28
    const/4 v1, 0x1

    .line 29
    invoke-virtual {v0, v1}, Landroidx/camera/core/impl/u0$a;->A(Z)V

    .line 32
    new-instance v2, Landroidx/camera/camera2/impl/a$a;

    .line 34
    invoke-direct {v2}, Landroidx/camera/camera2/impl/a$a;-><init>()V

    .line 37
    sget-object v3, Landroid/hardware/camera2/CaptureRequest;->CONTROL_AF_TRIGGER:Landroid/hardware/camera2/CaptureRequest$Key;

    .line 39
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 42
    move-result-object v4

    .line 43
    invoke-virtual {v2, v3, v4}, Landroidx/camera/camera2/impl/a$a;->l(Landroid/hardware/camera2/CaptureRequest$Key;Ljava/lang/Object;)Landroidx/camera/camera2/impl/a$a;

    .line 46
    if-eqz p2, :cond_2

    .line 48
    sget-object p2, Landroid/hardware/camera2/CaptureRequest;->CONTROL_AE_MODE:Landroid/hardware/camera2/CaptureRequest$Key;

    .line 50
    iget-object v3, p0, Landroidx/camera/camera2/internal/r4;->a:Landroidx/camera/camera2/internal/y;

    .line 52
    invoke-virtual {v3, v1}, Landroidx/camera/camera2/internal/y;->U(I)I

    .line 55
    move-result v1

    .line 56
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 59
    move-result-object v1

    .line 60
    sget-object v3, Landroidx/camera/core/impl/w0$c;->HIGH_PRIORITY_REQUIRED:Landroidx/camera/core/impl/w0$c;

    .line 62
    invoke-virtual {v2, p2, v1, v3}, Landroidx/camera/camera2/impl/a$a;->m(Landroid/hardware/camera2/CaptureRequest$Key;Ljava/lang/Object;Landroidx/camera/core/impl/w0$c;)Landroidx/camera/camera2/impl/a$a;

    .line 65
    :cond_2
    invoke-virtual {v2}, Landroidx/camera/camera2/impl/a$a;->b()Landroidx/camera/camera2/impl/a;

    .line 68
    move-result-object p2

    .line 69
    invoke-virtual {v0, p2}, Landroidx/camera/core/impl/u0$a;->e(Landroidx/camera/core/impl/w0;)V

    .line 72
    new-instance p2, Landroidx/camera/camera2/internal/r4$a;

    .line 74
    invoke-direct {p2, p0, p1}, Landroidx/camera/camera2/internal/r4$a;-><init>(Landroidx/camera/camera2/internal/r4;Landroidx/concurrent/futures/d$a;)V

    .line 77
    invoke-virtual {v0, p2}, Landroidx/camera/core/impl/u0$a;->c(Landroidx/camera/core/impl/r;)V

    .line 80
    iget-object p1, p0, Landroidx/camera/camera2/internal/r4;->a:Landroidx/camera/camera2/internal/y;

    .line 82
    invoke-virtual {v0}, Landroidx/camera/core/impl/u0$a;->h()Landroidx/camera/core/impl/u0;

    .line 85
    move-result-object p2

    .line 86
    invoke-static {p2}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 89
    move-result-object p2

    .line 90
    invoke-virtual {p1, p2}, Landroidx/camera/camera2/internal/y;->p0(Ljava/util/List;)V

    .line 93
    return-void
.end method

.method p(Landroidx/camera/camera2/impl/a$a;)V
    .locals 3
    .param p1    # Landroidx/camera/camera2/impl/a$a;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/camera/camera2/internal/r4;->g:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {p0}, Landroidx/camera/camera2/internal/r4;->D()I

    .line 10
    move-result v0

    .line 11
    :goto_0
    sget-object v1, Landroid/hardware/camera2/CaptureRequest;->CONTROL_AF_MODE:Landroid/hardware/camera2/CaptureRequest$Key;

    .line 13
    iget-object v2, p0, Landroidx/camera/camera2/internal/r4;->a:Landroidx/camera/camera2/internal/y;

    .line 15
    invoke-virtual {v2, v0}, Landroidx/camera/camera2/internal/y;->W(I)I

    .line 18
    move-result v0

    .line 19
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    move-result-object v0

    .line 23
    sget-object v2, Landroidx/camera/core/impl/w0$c;->REQUIRED:Landroidx/camera/core/impl/w0$c;

    .line 25
    invoke-virtual {p1, v1, v0, v2}, Landroidx/camera/camera2/impl/a$a;->m(Landroid/hardware/camera2/CaptureRequest$Key;Ljava/lang/Object;Landroidx/camera/core/impl/w0$c;)Landroidx/camera/camera2/impl/a$a;

    .line 28
    iget-object v0, p0, Landroidx/camera/camera2/internal/r4;->q:[Landroid/hardware/camera2/params/MeteringRectangle;

    .line 30
    array-length v1, v0

    .line 31
    if-eqz v1, :cond_1

    .line 33
    sget-object v1, Landroid/hardware/camera2/CaptureRequest;->CONTROL_AF_REGIONS:Landroid/hardware/camera2/CaptureRequest$Key;

    .line 35
    invoke-virtual {p1, v1, v0, v2}, Landroidx/camera/camera2/impl/a$a;->m(Landroid/hardware/camera2/CaptureRequest$Key;Ljava/lang/Object;Landroidx/camera/core/impl/w0$c;)Landroidx/camera/camera2/impl/a$a;

    .line 38
    :cond_1
    iget-object v0, p0, Landroidx/camera/camera2/internal/r4;->r:[Landroid/hardware/camera2/params/MeteringRectangle;

    .line 40
    array-length v1, v0

    .line 41
    if-eqz v1, :cond_2

    .line 43
    sget-object v1, Landroid/hardware/camera2/CaptureRequest;->CONTROL_AE_REGIONS:Landroid/hardware/camera2/CaptureRequest$Key;

    .line 45
    invoke-virtual {p1, v1, v0, v2}, Landroidx/camera/camera2/impl/a$a;->m(Landroid/hardware/camera2/CaptureRequest$Key;Ljava/lang/Object;Landroidx/camera/core/impl/w0$c;)Landroidx/camera/camera2/impl/a$a;

    .line 48
    :cond_2
    iget-object v0, p0, Landroidx/camera/camera2/internal/r4;->s:[Landroid/hardware/camera2/params/MeteringRectangle;

    .line 50
    array-length v1, v0

    .line 51
    if-eqz v1, :cond_3

    .line 53
    sget-object v1, Landroid/hardware/camera2/CaptureRequest;->CONTROL_AWB_REGIONS:Landroid/hardware/camera2/CaptureRequest$Key;

    .line 55
    invoke-virtual {p1, v1, v0, v2}, Landroidx/camera/camera2/impl/a$a;->m(Landroid/hardware/camera2/CaptureRequest$Key;Ljava/lang/Object;Landroidx/camera/core/impl/w0$c;)Landroidx/camera/camera2/impl/a$a;

    .line 58
    :cond_3
    return-void
.end method

.method q(ZZ)V
    .locals 4

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/camera/camera2/internal/r4;->d:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Landroidx/camera/core/impl/u0$a;

    .line 8
    invoke-direct {v0}, Landroidx/camera/core/impl/u0$a;-><init>()V

    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-virtual {v0, v1}, Landroidx/camera/core/impl/u0$a;->A(Z)V

    .line 15
    iget v1, p0, Landroidx/camera/camera2/internal/r4;->n:I

    .line 17
    invoke-virtual {v0, v1}, Landroidx/camera/core/impl/u0$a;->z(I)V

    .line 20
    new-instance v1, Landroidx/camera/camera2/impl/a$a;

    .line 22
    invoke-direct {v1}, Landroidx/camera/camera2/impl/a$a;-><init>()V

    .line 25
    const/4 v2, 0x2

    .line 26
    if-eqz p1, :cond_1

    .line 28
    sget-object p1, Landroid/hardware/camera2/CaptureRequest;->CONTROL_AF_TRIGGER:Landroid/hardware/camera2/CaptureRequest$Key;

    .line 30
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 33
    move-result-object v3

    .line 34
    invoke-virtual {v1, p1, v3}, Landroidx/camera/camera2/impl/a$a;->l(Landroid/hardware/camera2/CaptureRequest$Key;Ljava/lang/Object;)Landroidx/camera/camera2/impl/a$a;

    .line 37
    :cond_1
    if-eqz p2, :cond_2

    .line 39
    sget-object p1, Landroid/hardware/camera2/CaptureRequest;->CONTROL_AE_PRECAPTURE_TRIGGER:Landroid/hardware/camera2/CaptureRequest$Key;

    .line 41
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 44
    move-result-object p2

    .line 45
    invoke-virtual {v1, p1, p2}, Landroidx/camera/camera2/impl/a$a;->l(Landroid/hardware/camera2/CaptureRequest$Key;Ljava/lang/Object;)Landroidx/camera/camera2/impl/a$a;

    .line 48
    :cond_2
    invoke-virtual {v1}, Landroidx/camera/camera2/impl/a$a;->b()Landroidx/camera/camera2/impl/a;

    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {v0, p1}, Landroidx/camera/core/impl/u0$a;->e(Landroidx/camera/core/impl/w0;)V

    .line 55
    iget-object p1, p0, Landroidx/camera/camera2/internal/r4;->a:Landroidx/camera/camera2/internal/y;

    .line 57
    invoke-virtual {v0}, Landroidx/camera/core/impl/u0$a;->h()Landroidx/camera/core/impl/u0;

    .line 60
    move-result-object p2

    .line 61
    invoke-static {p2}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 64
    move-result-object p2

    .line 65
    invoke-virtual {p1, p2}, Landroidx/camera/camera2/internal/y;->p0(Ljava/util/List;)V

    .line 68
    return-void
.end method

.method r()Lcom/google/common/util/concurrent/t1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/common/util/concurrent/t1<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/camera/camera2/internal/e4;

    .line 3
    invoke-direct {v0, p0}, Landroidx/camera/camera2/internal/e4;-><init>(Landroidx/camera/camera2/internal/r4;)V

    .line 6
    invoke-static {v0}, Landroidx/concurrent/futures/d;->a(Landroidx/concurrent/futures/d$c;)Lcom/google/common/util/concurrent/t1;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method s(Landroidx/concurrent/futures/d$a;)V
    .locals 3
    .param p1    # Landroidx/concurrent/futures/d$a;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/concurrent/futures/d$a<",
            "Ljava/lang/Void;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "Cancelled by another cancelFocusAndMetering()"

    .line 3
    invoke-direct {p0, v0}, Landroidx/camera/camera2/internal/r4;->C(Ljava/lang/String;)V

    .line 6
    const-string v0, "Cancelled by cancelFocusAndMetering()"

    .line 8
    invoke-direct {p0, v0}, Landroidx/camera/camera2/internal/r4;->B(Ljava/lang/String;)V

    .line 11
    iput-object p1, p0, Landroidx/camera/camera2/internal/r4;->u:Landroidx/concurrent/futures/d$a;

    .line 13
    invoke-direct {p0}, Landroidx/camera/camera2/internal/r4;->x()V

    .line 16
    invoke-direct {p0}, Landroidx/camera/camera2/internal/r4;->u()V

    .line 19
    invoke-direct {p0}, Landroidx/camera/camera2/internal/r4;->Q()Z

    .line 22
    move-result p1

    .line 23
    const/4 v0, 0x0

    .line 24
    if-eqz p1, :cond_0

    .line 26
    const/4 p1, 0x1

    .line 27
    invoke-virtual {p0, p1, v0}, Landroidx/camera/camera2/internal/r4;->q(ZZ)V

    .line 30
    :cond_0
    sget-object p1, Landroidx/camera/camera2/internal/r4;->z:[Landroid/hardware/camera2/params/MeteringRectangle;

    .line 32
    iput-object p1, p0, Landroidx/camera/camera2/internal/r4;->q:[Landroid/hardware/camera2/params/MeteringRectangle;

    .line 34
    iput-object p1, p0, Landroidx/camera/camera2/internal/r4;->r:[Landroid/hardware/camera2/params/MeteringRectangle;

    .line 36
    iput-object p1, p0, Landroidx/camera/camera2/internal/r4;->s:[Landroid/hardware/camera2/params/MeteringRectangle;

    .line 38
    iput-boolean v0, p0, Landroidx/camera/camera2/internal/r4;->g:Z

    .line 40
    iget-object p1, p0, Landroidx/camera/camera2/internal/r4;->a:Landroidx/camera/camera2/internal/y;

    .line 42
    invoke-virtual {p1}, Landroidx/camera/camera2/internal/y;->s0()J

    .line 45
    move-result-wide v0

    .line 46
    iget-object p1, p0, Landroidx/camera/camera2/internal/r4;->u:Landroidx/concurrent/futures/d$a;

    .line 48
    if-eqz p1, :cond_1

    .line 50
    iget-object p1, p0, Landroidx/camera/camera2/internal/r4;->a:Landroidx/camera/camera2/internal/y;

    .line 52
    invoke-virtual {p0}, Landroidx/camera/camera2/internal/r4;->D()I

    .line 55
    move-result v2

    .line 56
    invoke-virtual {p1, v2}, Landroidx/camera/camera2/internal/y;->W(I)I

    .line 59
    move-result p1

    .line 60
    new-instance v2, Landroidx/camera/camera2/internal/n4;

    .line 62
    invoke-direct {v2, p0, p1, v0, v1}, Landroidx/camera/camera2/internal/n4;-><init>(Landroidx/camera/camera2/internal/r4;IJ)V

    .line 65
    iput-object v2, p0, Landroidx/camera/camera2/internal/r4;->p:Landroidx/camera/camera2/internal/y$c;

    .line 67
    iget-object p1, p0, Landroidx/camera/camera2/internal/r4;->a:Landroidx/camera/camera2/internal/y;

    .line 69
    invoke-virtual {p1, v2}, Landroidx/camera/camera2/internal/y;->G(Landroidx/camera/camera2/internal/y$c;)V

    .line 72
    :cond_1
    return-void
.end method

.method t()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Landroidx/camera/camera2/internal/r4;->s(Landroidx/concurrent/futures/d$a;)V

    .line 5
    return-void
.end method

.method v(Z)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/camera/camera2/internal/r4;->u()V

    .line 4
    iget-object v0, p0, Landroidx/camera/camera2/internal/r4;->t:Landroidx/concurrent/futures/d$a;

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-static {p1}, Landroidx/camera/core/y0;->a(Z)Landroidx/camera/core/y0;

    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {v0, p1}, Landroidx/concurrent/futures/d$a;->c(Ljava/lang/Object;)Z

    .line 15
    const/4 p1, 0x0

    .line 16
    iput-object p1, p0, Landroidx/camera/camera2/internal/r4;->t:Landroidx/concurrent/futures/d$a;

    .line 18
    :cond_0
    return-void
.end method

.method y(Z)Lcom/google/common/util/concurrent/t1;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "Lcom/google/common/util/concurrent/t1<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1c

    .line 5
    const/4 v2, 0x0

    .line 6
    if-ge v0, v1, :cond_0

    .line 8
    invoke-static {v2}, Landroidx/camera/core/impl/utils/futures/n;->p(Ljava/lang/Object;)Lcom/google/common/util/concurrent/t1;

    .line 11
    move-result-object p1

    .line 12
    return-object p1

    .line 13
    :cond_0
    iget-object v0, p0, Landroidx/camera/camera2/internal/r4;->a:Landroidx/camera/camera2/internal/y;

    .line 15
    const/4 v1, 0x5

    .line 16
    invoke-virtual {v0, v1}, Landroidx/camera/camera2/internal/y;->U(I)I

    .line 19
    move-result v0

    .line 20
    if-eq v0, v1, :cond_1

    .line 22
    invoke-static {v2}, Landroidx/camera/core/impl/utils/futures/n;->p(Ljava/lang/Object;)Lcom/google/common/util/concurrent/t1;

    .line 25
    move-result-object p1

    .line 26
    return-object p1

    .line 27
    :cond_1
    new-instance v0, Landroidx/camera/camera2/internal/d4;

    .line 29
    invoke-direct {v0, p0, p1}, Landroidx/camera/camera2/internal/d4;-><init>(Landroidx/camera/camera2/internal/r4;Z)V

    .line 32
    invoke-static {v0}, Landroidx/concurrent/futures/d;->a(Landroidx/concurrent/futures/d$c;)Lcom/google/common/util/concurrent/t1;

    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method
