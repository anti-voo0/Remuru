.class public final Landroidx/camera/core/internal/CameraUseCaseAdapter;
.super Ljava/lang/Object;
.source "CameraUseCaseAdapter.java"

# interfaces
.implements Landroidx/camera/core/p;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/camera/core/internal/CameraUseCaseAdapter$a;,
        Landroidx/camera/core/internal/CameraUseCaseAdapter$CameraException;,
        Landroidx/camera/core/internal/CameraUseCaseAdapter$b;
    }
.end annotation


# static fields
.field private static final v:Ljava/lang/String;


# instance fields
.field private final a:Landroidx/camera/core/impl/i0;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private final b:Landroidx/camera/core/impl/i0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final c:Landroidx/camera/core/impl/b0;

.field private final d:Landroidx/camera/core/impl/t3;

.field private final e:Landroidx/camera/core/internal/CameraUseCaseAdapter$a;

.field private final f:Ljava/util/List;
    .annotation build Landroidx/annotation/b0;
        value = "mLock"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/camera/core/t3;",
            ">;"
        }
    .end annotation
.end field

.field private final g:Ljava/util/List;
    .annotation build Landroidx/annotation/b0;
        value = "mLock"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/camera/core/t3;",
            ">;"
        }
    .end annotation
.end field

.field private final h:Lo/a;
    .annotation build Landroidx/annotation/b0;
        value = "mLock"
    .end annotation
.end field

.field private i:Landroidx/camera/core/v3;
    .annotation build Landroidx/annotation/b0;
        value = "mLock"
    .end annotation

    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private j:Ljava/util/List;
    .annotation build Landroidx/annotation/b0;
        value = "mLock"
    .end annotation

    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/camera/core/r;",
            ">;"
        }
    .end annotation
.end field

.field private final k:Landroidx/camera/core/impl/x;
    .annotation build Landroidx/annotation/b0;
        value = "mLock"
    .end annotation

    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private final l:Ljava/lang/Object;

.field private m:Z
    .annotation build Landroidx/annotation/b0;
        value = "mLock"
    .end annotation
.end field

.field private n:Landroidx/camera/core/impl/w0;
    .annotation build Landroidx/annotation/b0;
        value = "mLock"
    .end annotation
.end field

.field private o:Landroidx/camera/core/t3;
    .annotation build Landroidx/annotation/b0;
        value = "mLock"
    .end annotation

    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private p:Landroidx/camera/core/streamsharing/f;
    .annotation build Landroidx/annotation/b0;
        value = "mLock"
    .end annotation

    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final q:Landroidx/camera/core/impl/w2;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private final r:Landroidx/camera/core/impl/x2;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private final s:Landroidx/camera/core/impl/x2;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final t:Landroidx/camera/core/i2;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private final u:Landroidx/camera/core/i2;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "CameraUseCaseAdapter"

    sput-object v0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->v:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroidx/camera/core/impl/i0;Landroidx/camera/core/impl/i0;Landroidx/camera/core/impl/x2;Landroidx/camera/core/impl/x2;Landroidx/camera/core/i2;Landroidx/camera/core/i2;Lo/a;Landroidx/camera/core/impl/b0;Landroidx/camera/core/impl/t3;)V
    .locals 1
    .param p1    # Landroidx/camera/core/impl/i0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/camera/core/impl/i0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p3    # Landroidx/camera/core/impl/x2;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p4    # Landroidx/camera/core/impl/x2;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p5    # Landroidx/camera/core/i2;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p6    # Landroidx/camera/core/i2;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p7    # Lo/a;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p8    # Landroidx/camera/core/impl/b0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p9    # Landroidx/camera/core/impl/t3;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->f:Ljava/util/List;

    .line 7
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->g:Ljava/util/List;

    .line 8
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v0, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->j:Ljava/util/List;

    .line 9
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->l:Ljava/lang/Object;

    const/4 v0, 0x1

    .line 10
    iput-boolean v0, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->m:Z

    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->n:Landroidx/camera/core/impl/w0;

    .line 12
    iput-object p1, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->a:Landroidx/camera/core/impl/i0;

    .line 13
    iput-object p2, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->b:Landroidx/camera/core/impl/i0;

    .line 14
    iput-object p5, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->t:Landroidx/camera/core/i2;

    .line 15
    iput-object p6, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->u:Landroidx/camera/core/i2;

    .line 16
    iput-object p7, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->h:Lo/a;

    .line 17
    iput-object p8, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->c:Landroidx/camera/core/impl/b0;

    .line 18
    iput-object p9, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->d:Landroidx/camera/core/impl/t3;

    .line 19
    invoke-virtual {p3}, Landroidx/camera/core/impl/x2;->L()Landroidx/camera/core/impl/x;

    move-result-object p2

    iput-object p2, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->k:Landroidx/camera/core/impl/x;

    .line 20
    invoke-interface {p2, v0}, Landroidx/camera/core/impl/x;->P(Landroidx/camera/core/impl/b3;)Landroidx/camera/core/impl/b3;

    move-result-object p2

    .line 21
    new-instance p5, Landroidx/camera/core/impl/w2;

    .line 22
    invoke-interface {p1}, Landroidx/camera/core/impl/i0;->m()Landroidx/camera/core/impl/CameraControlInternal;

    move-result-object p1

    invoke-direct {p5, p1, p2}, Landroidx/camera/core/impl/w2;-><init>(Landroidx/camera/core/impl/CameraControlInternal;Landroidx/camera/core/impl/b3;)V

    iput-object p5, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->q:Landroidx/camera/core/impl/w2;

    .line 23
    iput-object p3, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->r:Landroidx/camera/core/impl/x2;

    .line 24
    iput-object p4, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->s:Landroidx/camera/core/impl/x2;

    .line 25
    invoke-static {p3, p4}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->E(Landroidx/camera/core/impl/x2;Landroidx/camera/core/impl/x2;)Landroidx/camera/core/internal/CameraUseCaseAdapter$a;

    move-result-object p1

    iput-object p1, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->e:Landroidx/camera/core/internal/CameraUseCaseAdapter$a;

    return-void
.end method

.method public constructor <init>(Landroidx/camera/core/impl/i0;Lo/a;Landroidx/camera/core/impl/b0;Landroidx/camera/core/impl/t3;)V
    .locals 10
    .param p1    # Landroidx/camera/core/impl/i0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Lo/a;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Landroidx/camera/core/impl/b0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p4    # Landroidx/camera/core/impl/t3;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v3, Landroidx/camera/core/impl/x2;

    .line 2
    invoke-interface {p1}, Landroidx/camera/core/impl/i0;->f()Landroidx/camera/core/impl/h0;

    move-result-object v0

    .line 3
    invoke-static {}, Landroidx/camera/core/impl/a0;->a()Landroidx/camera/core/impl/x;

    move-result-object v1

    invoke-direct {v3, v0, v1}, Landroidx/camera/core/impl/x2;-><init>(Landroidx/camera/core/impl/h0;Landroidx/camera/core/impl/x;)V

    sget-object v5, Landroidx/camera/core/i2;->f:Landroidx/camera/core/i2;

    const/4 v2, 0x0

    const/4 v4, 0x0

    move-object v6, v5

    move-object v0, p0

    move-object v1, p1

    move-object v7, p2

    move-object v8, p3

    move-object v9, p4

    .line 4
    invoke-direct/range {v0 .. v9}, Landroidx/camera/core/internal/CameraUseCaseAdapter;-><init>(Landroidx/camera/core/impl/i0;Landroidx/camera/core/impl/i0;Landroidx/camera/core/impl/x2;Landroidx/camera/core/impl/x2;Landroidx/camera/core/i2;Landroidx/camera/core/i2;Lo/a;Landroidx/camera/core/impl/b0;Landroidx/camera/core/impl/t3;)V

    return-void
.end method

.method private A()Landroidx/camera/core/u1;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/camera/core/u1$b;

    .line 3
    invoke-direct {v0}, Landroidx/camera/core/u1$b;-><init>()V

    .line 6
    const-string v1, "ImageCapture-Extra"

    .line 8
    invoke-virtual {v0, v1}, Landroidx/camera/core/u1$b;->d0(Ljava/lang/String;)Landroidx/camera/core/u1$b;

    .line 11
    invoke-virtual {v0}, Landroidx/camera/core/u1$b;->x()Landroidx/camera/core/u1;

    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method private B()Landroidx/camera/core/u2;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/camera/core/u2$a;

    .line 3
    invoke-direct {v0}, Landroidx/camera/core/u2$a;-><init>()V

    .line 6
    const-string v1, "Preview-Extra"

    .line 8
    invoke-virtual {v0, v1}, Landroidx/camera/core/u2$a;->U(Ljava/lang/String;)Landroidx/camera/core/u2$a;

    .line 11
    invoke-virtual {v0}, Landroidx/camera/core/u2$a;->x()Landroidx/camera/core/u2;

    .line 14
    move-result-object v0

    .line 15
    new-instance v1, Landroidx/camera/core/internal/f;

    .line 17
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 20
    invoke-virtual {v0, v1}, Landroidx/camera/core/u2;->y0(Landroidx/camera/core/u2$c;)V

    .line 23
    return-object v0
.end method

.method private C(Ljava/util/Collection;Z)Landroidx/camera/core/streamsharing/f;
    .locals 9
    .param p1    # Ljava/util/Collection;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "Landroidx/camera/core/t3;",
            ">;Z)",
            "Landroidx/camera/core/streamsharing/f;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v1, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->l:Ljava/lang/Object;

    .line 3
    monitor-enter v1

    .line 4
    :try_start_0
    invoke-direct {p0, p1, p2}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->M(Ljava/util/Collection;Z)Ljava/util/Set;

    .line 7
    move-result-object v7

    .line 8
    move-object p1, v7

    .line 9
    check-cast p1, Ljava/util/HashSet;

    .line 11
    invoke-virtual {p1}, Ljava/util/HashSet;->size()I

    .line 14
    move-result p1

    .line 15
    const/4 p2, 0x2

    .line 16
    const/4 v0, 0x0

    .line 17
    if-ge p1, p2, :cond_1

    .line 19
    invoke-direct {p0}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->O()Z

    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_0

    .line 25
    invoke-static {v7}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->S(Ljava/util/Collection;)Z

    .line 28
    move-result p1

    .line 29
    if-nez p1, :cond_1

    .line 31
    goto :goto_0

    .line 32
    :catchall_0
    move-exception v0

    .line 33
    move-object p1, v0

    .line 34
    goto :goto_1

    .line 35
    :cond_0
    :goto_0
    monitor-exit v1

    .line 36
    return-object v0

    .line 37
    :cond_1
    iget-object p1, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->p:Landroidx/camera/core/streamsharing/f;

    .line 39
    if-eqz p1, :cond_2

    .line 41
    invoke-virtual {p1}, Landroidx/camera/core/streamsharing/f;->q0()Ljava/util/Set;

    .line 44
    move-result-object p1

    .line 45
    invoke-interface {p1, v7}, Ljava/util/Set;->equals(Ljava/lang/Object;)Z

    .line 48
    move-result p1

    .line 49
    if-eqz p1, :cond_2

    .line 51
    iget-object p1, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->p:Landroidx/camera/core/streamsharing/f;

    .line 53
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    monitor-exit v1

    .line 57
    return-object p1

    .line 58
    :cond_2
    invoke-static {v7}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->a0(Ljava/util/Collection;)Z

    .line 61
    move-result p1

    .line 62
    if-nez p1, :cond_3

    .line 64
    monitor-exit v1

    .line 65
    return-object v0

    .line 66
    :cond_3
    new-instance v2, Landroidx/camera/core/streamsharing/f;

    .line 68
    iget-object v3, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->a:Landroidx/camera/core/impl/i0;

    .line 70
    iget-object v4, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->b:Landroidx/camera/core/impl/i0;

    .line 72
    iget-object v5, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->t:Landroidx/camera/core/i2;

    .line 74
    iget-object v6, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->u:Landroidx/camera/core/i2;

    .line 76
    iget-object v8, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->d:Landroidx/camera/core/impl/t3;

    .line 78
    invoke-direct/range {v2 .. v8}, Landroidx/camera/core/streamsharing/f;-><init>(Landroidx/camera/core/impl/i0;Landroidx/camera/core/impl/i0;Landroidx/camera/core/i2;Landroidx/camera/core/i2;Ljava/util/Set;Landroidx/camera/core/impl/t3;)V

    .line 81
    monitor-exit v1

    .line 82
    return-object v2

    .line 83
    :goto_1
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 84
    throw p1
.end method

.method public static E(Landroidx/camera/core/impl/x2;Landroidx/camera/core/impl/x2;)Landroidx/camera/core/internal/CameraUseCaseAdapter$a;
    .locals 2
    .param p0    # Landroidx/camera/core/impl/x2;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Landroidx/camera/core/impl/x2;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    invoke-virtual {p0}, Landroidx/camera/core/impl/n1;->h()Ljava/lang/String;

    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    if-nez p1, :cond_0

    .line 15
    const-string p1, ""

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-virtual {p1}, Landroidx/camera/core/impl/n1;->h()Ljava/lang/String;

    .line 21
    move-result-object p1

    .line 22
    :goto_0
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p0}, Landroidx/camera/core/impl/x2;->L()Landroidx/camera/core/impl/x;

    .line 32
    move-result-object p0

    .line 33
    invoke-interface {p0}, Landroidx/camera/core/impl/x;->L()Landroidx/camera/core/impl/o1;

    .line 36
    move-result-object p0

    .line 37
    new-instance v0, Landroidx/camera/core/internal/a;

    .line 39
    invoke-direct {v0, p1, p0}, Landroidx/camera/core/internal/a;-><init>(Ljava/lang/String;Landroidx/camera/core/impl/o1;)V

    .line 42
    return-object v0
.end method

.method private static F(Landroidx/camera/core/impl/t3;Landroidx/camera/core/streamsharing/f;)Landroidx/camera/core/impl/s3;
    .locals 2
    .param p0    # Landroidx/camera/core/impl/t3;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Landroidx/camera/core/streamsharing/f;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/camera/core/impl/t3;",
            "Landroidx/camera/core/streamsharing/f;",
            ")",
            "Landroidx/camera/core/impl/s3<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/camera/core/u2$a;

    .line 3
    invoke-direct {v0}, Landroidx/camera/core/u2$a;-><init>()V

    .line 6
    invoke-virtual {v0}, Landroidx/camera/core/u2$a;->x()Landroidx/camera/core/u2;

    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {v0, v1, p0}, Landroidx/camera/core/u2;->k(ZLandroidx/camera/core/impl/t3;)Landroidx/camera/core/impl/s3;

    .line 14
    move-result-object p0

    .line 15
    if-nez p0, :cond_0

    .line 17
    const/4 p0, 0x0

    .line 18
    return-object p0

    .line 19
    :cond_0
    invoke-static {p0}, Landroidx/camera/core/impl/h2;->t0(Landroidx/camera/core/impl/w0;)Landroidx/camera/core/impl/h2;

    .line 22
    move-result-object p0

    .line 23
    sget-object v0, Landroidx/camera/core/internal/m;->K:Landroidx/camera/core/impl/w0$a;

    .line 25
    invoke-virtual {p0, v0}, Landroidx/camera/core/impl/h2;->c0(Landroidx/camera/core/impl/w0$a;)Ljava/lang/Object;

    .line 28
    invoke-virtual {p1, p0}, Landroidx/camera/core/streamsharing/f;->B(Landroidx/camera/core/impl/w0;)Landroidx/camera/core/impl/s3$a;

    .line 31
    move-result-object p0

    .line 32
    invoke-interface {p0}, Landroidx/camera/core/impl/s3$a;->u()Landroidx/camera/core/impl/s3;

    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method

.method private H()I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->l:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->h:Lo/a;

    .line 6
    invoke-interface {v1}, Lo/a;->e()I

    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x2

    .line 11
    if-ne v1, v2, :cond_0

    .line 13
    const/4 v1, 0x1

    .line 14
    monitor-exit v0

    .line 15
    return v1

    .line 16
    :catchall_0
    move-exception v1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    monitor-exit v0

    .line 19
    const/4 v0, 0x0

    .line 20
    return v0

    .line 21
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    throw v1
.end method

.method private static J(Ljava/util/Collection;Landroidx/camera/core/impl/t3;Landroidx/camera/core/impl/t3;)Ljava/util/Map;
    .locals 5
    .param p0    # Ljava/util/Collection;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Landroidx/camera/core/impl/t3;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/camera/core/impl/t3;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "Landroidx/camera/core/t3;",
            ">;",
            "Landroidx/camera/core/impl/t3;",
            "Landroidx/camera/core/impl/t3;",
            ")",
            "Ljava/util/Map<",
            "Landroidx/camera/core/t3;",
            "Landroidx/camera/core/internal/CameraUseCaseAdapter$b;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 6
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 9
    move-result-object p0

    .line 10
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_1

    .line 16
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Landroidx/camera/core/t3;

    .line 22
    instance-of v2, v1, Landroidx/camera/core/streamsharing/f;

    .line 24
    if-eqz v2, :cond_0

    .line 26
    move-object v2, v1

    .line 27
    check-cast v2, Landroidx/camera/core/streamsharing/f;

    .line 29
    invoke-static {p1, v2}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->F(Landroidx/camera/core/impl/t3;Landroidx/camera/core/streamsharing/f;)Landroidx/camera/core/impl/s3;

    .line 32
    move-result-object v2

    .line 33
    goto :goto_1

    .line 34
    :cond_0
    const/4 v2, 0x0

    .line 35
    invoke-virtual {v1, v2, p1}, Landroidx/camera/core/t3;->k(ZLandroidx/camera/core/impl/t3;)Landroidx/camera/core/impl/s3;

    .line 38
    move-result-object v2

    .line 39
    :goto_1
    const/4 v3, 0x1

    .line 40
    invoke-virtual {v1, v3, p2}, Landroidx/camera/core/t3;->k(ZLandroidx/camera/core/impl/t3;)Landroidx/camera/core/impl/s3;

    .line 43
    move-result-object v3

    .line 44
    new-instance v4, Landroidx/camera/core/internal/CameraUseCaseAdapter$b;

    .line 46
    invoke-direct {v4, v2, v3}, Landroidx/camera/core/internal/CameraUseCaseAdapter$b;-><init>(Landroidx/camera/core/impl/s3;Landroidx/camera/core/impl/s3;)V

    .line 49
    invoke-virtual {v0, v1, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    goto :goto_0

    .line 53
    :cond_1
    return-object v0
.end method

.method private L(Z)I
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->l:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->j:Ljava/util/List;

    .line 6
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    move-result-object v1

    .line 10
    const/4 v2, 0x0

    .line 11
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    move-result v3

    .line 15
    const/4 v4, 0x0

    .line 16
    if-eqz v3, :cond_2

    .line 18
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    move-result-object v3

    .line 22
    check-cast v3, Landroidx/camera/core/r;

    .line 24
    invoke-virtual {v3}, Landroidx/camera/core/r;->g()I

    .line 27
    move-result v5

    .line 28
    invoke-static {v5}, Landroidx/camera/core/processing/z0;->d(I)I

    .line 31
    move-result v5

    .line 32
    const/4 v6, 0x1

    .line 33
    if-le v5, v6, :cond_0

    .line 35
    if-nez v2, :cond_1

    .line 37
    move v4, v6

    .line 38
    :cond_1
    const-string v2, "Can only have one sharing effect."

    .line 40
    invoke-static {v4, v2}, Landroidx/core/util/t;->o(ZLjava/lang/String;)V

    .line 43
    move-object v2, v3

    .line 44
    goto :goto_0

    .line 45
    :catchall_0
    move-exception p1

    .line 46
    goto :goto_2

    .line 47
    :cond_2
    if-nez v2, :cond_3

    .line 49
    goto :goto_1

    .line 50
    :cond_3
    invoke-virtual {v2}, Landroidx/camera/core/r;->g()I

    .line 53
    move-result v4

    .line 54
    :goto_1
    if-eqz p1, :cond_4

    .line 56
    or-int/lit8 v4, v4, 0x3

    .line 58
    :cond_4
    monitor-exit v0

    .line 59
    return v4

    .line 60
    :goto_2
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 61
    throw p1
.end method

.method private M(Ljava/util/Collection;Z)Ljava/util/Set;
    .locals 4
    .param p1    # Ljava/util/Collection;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "Landroidx/camera/core/t3;",
            ">;Z)",
            "Ljava/util/Set<",
            "Landroidx/camera/core/t3;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/HashSet;

    .line 3
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 6
    invoke-direct {p0, p2}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->L(Z)I

    .line 9
    move-result p2

    .line 10
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 13
    move-result-object p1

    .line 14
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_1

    .line 20
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Landroidx/camera/core/t3;

    .line 26
    instance-of v2, v1, Landroidx/camera/core/streamsharing/f;

    .line 28
    xor-int/lit8 v2, v2, 0x1

    .line 30
    const-string v3, "Only support one level of sharing for now."

    .line 32
    invoke-static {v2, v3}, Landroidx/core/util/t;->b(ZLjava/lang/Object;)V

    .line 35
    invoke-virtual {v1, p2}, Landroidx/camera/core/t3;->E(I)Z

    .line 38
    move-result v2

    .line 39
    if-eqz v2, :cond_0

    .line 41
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    return-object v0
.end method

.method private O()Z
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->l:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->k:Landroidx/camera/core/impl/x;

    .line 6
    const/4 v2, 0x0

    .line 7
    invoke-interface {v1, v2}, Landroidx/camera/core/impl/x;->P(Landroidx/camera/core/impl/b3;)Landroidx/camera/core/impl/b3;

    .line 10
    move-result-object v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    const/4 v1, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v1, 0x0

    .line 16
    :goto_0
    monitor-exit v0

    .line 17
    return v1

    .line 18
    :catchall_0
    move-exception v1

    .line 19
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    throw v1
.end method

.method private static P(Landroidx/camera/core/impl/f3;Landroidx/camera/core/impl/z2;)Z
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/camera/core/impl/f3;->d()Landroidx/camera/core/impl/w0;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p1}, Landroidx/camera/core/impl/z2;->g()Landroidx/camera/core/impl/w0;

    .line 8
    move-result-object v0

    .line 9
    invoke-interface {p0}, Landroidx/camera/core/impl/w0;->i()Ljava/util/Set;

    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v1}, Ljava/util/Set;->size()I

    .line 16
    move-result v1

    .line 17
    invoke-virtual {p1}, Landroidx/camera/core/impl/z2;->g()Landroidx/camera/core/impl/w0;

    .line 20
    move-result-object p1

    .line 21
    invoke-interface {p1}, Landroidx/camera/core/impl/w0;->i()Ljava/util/Set;

    .line 24
    move-result-object p1

    .line 25
    invoke-interface {p1}, Ljava/util/Set;->size()I

    .line 28
    move-result p1

    .line 29
    if-eq v1, p1, :cond_0

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-interface {p0}, Landroidx/camera/core/impl/w0;->i()Ljava/util/Set;

    .line 35
    move-result-object p1

    .line 36
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 39
    move-result-object p1

    .line 40
    :cond_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_3

    .line 46
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 49
    move-result-object v1

    .line 50
    check-cast v1, Landroidx/camera/core/impl/w0$a;

    .line 52
    invoke-interface {v0, v1}, Landroidx/camera/core/impl/w0;->g(Landroidx/camera/core/impl/w0$a;)Z

    .line 55
    move-result v2

    .line 56
    if-eqz v2, :cond_2

    .line 58
    invoke-interface {v0, v1}, Landroidx/camera/core/impl/w0;->c(Landroidx/camera/core/impl/w0$a;)Ljava/lang/Object;

    .line 61
    move-result-object v2

    .line 62
    invoke-interface {p0, v1}, Landroidx/camera/core/impl/w0;->c(Landroidx/camera/core/impl/w0$a;)Ljava/lang/Object;

    .line 65
    move-result-object v1

    .line 66
    invoke-static {v2, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 69
    move-result v1

    .line 70
    if-nez v1, :cond_1

    .line 72
    :cond_2
    :goto_0
    const/4 p0, 0x1

    .line 73
    return p0

    .line 74
    :cond_3
    const/4 p0, 0x0

    .line 75
    return p0
.end method

.method private static Q(Ljava/util/Collection;)Z
    .locals 1
    .param p0    # Ljava/util/Collection;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "Landroidx/camera/core/t3;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 4
    move-result-object p0

    .line 5
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 11
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroidx/camera/core/t3;

    .line 17
    invoke-virtual {v0}, Landroidx/camera/core/t3;->j()Landroidx/camera/core/impl/s3;

    .line 20
    move-result-object v0

    .line 21
    invoke-interface {v0}, Landroidx/camera/core/impl/t1;->B()Landroidx/camera/core/m0;

    .line 24
    move-result-object v0

    .line 25
    invoke-static {v0}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->Y(Landroidx/camera/core/m0;)Z

    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_0

    .line 31
    const/4 p0, 0x1

    .line 32
    return p0

    .line 33
    :cond_1
    const/4 p0, 0x0

    .line 34
    return p0
.end method

.method private static R(Ljava/util/Collection;)Z
    .locals 3
    .param p0    # Ljava/util/Collection;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/s0;
        markerClass = {
            Landroidx/camera/core/p0;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "Landroidx/camera/core/t3;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 4
    move-result-object p0

    .line 5
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_2

    .line 11
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroidx/camera/core/t3;

    .line 17
    instance-of v1, v0, Landroidx/camera/core/u1;

    .line 19
    if-nez v1, :cond_1

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    invoke-virtual {v0}, Landroidx/camera/core/t3;->j()Landroidx/camera/core/impl/s3;

    .line 25
    move-result-object v0

    .line 26
    sget-object v1, Landroidx/camera/core/impl/q1;->R:Landroidx/camera/core/impl/w0$a;

    .line 28
    invoke-interface {v0, v1}, Landroidx/camera/core/impl/u2;->g(Landroidx/camera/core/impl/w0$a;)Z

    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_0

    .line 34
    invoke-interface {v0, v1}, Landroidx/camera/core/impl/u2;->c(Landroidx/camera/core/impl/w0$a;)Ljava/lang/Object;

    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Ljava/lang/Integer;

    .line 40
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 46
    move-result v0

    .line 47
    const/4 v1, 0x1

    .line 48
    if-ne v0, v1, :cond_0

    .line 50
    return v1

    .line 51
    :cond_2
    const/4 p0, 0x0

    .line 52
    return p0
.end method

.method private static S(Ljava/util/Collection;)Z
    .locals 1
    .param p0    # Ljava/util/Collection;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "Landroidx/camera/core/t3;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 4
    move-result-object p0

    .line 5
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 11
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroidx/camera/core/t3;

    .line 17
    invoke-static {v0}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->b0(Landroidx/camera/core/t3;)Z

    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 23
    const/4 p0, 0x1

    .line 24
    return p0

    .line 25
    :cond_1
    const/4 p0, 0x0

    .line 26
    return p0
.end method

.method private T()Z
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->l:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->k:Landroidx/camera/core/impl/x;

    .line 6
    invoke-interface {v1}, Landroidx/camera/core/impl/x;->X()I

    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x1

    .line 11
    if-ne v1, v2, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v2, 0x0

    .line 15
    :goto_0
    monitor-exit v0

    .line 16
    return v2

    .line 17
    :catchall_0
    move-exception v1

    .line 18
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    throw v1
.end method

.method private static V(Ljava/util/Collection;)Z
    .locals 6
    .param p0    # Ljava/util/Collection;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "Landroidx/camera/core/t3;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    move v1, v0

    .line 7
    move v2, v1

    .line 8
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    move-result v3

    .line 12
    const/4 v4, 0x1

    .line 13
    if-eqz v3, :cond_3

    .line 15
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    move-result-object v3

    .line 19
    check-cast v3, Landroidx/camera/core/t3;

    .line 21
    instance-of v5, v3, Landroidx/camera/core/u2;

    .line 23
    if-nez v5, :cond_2

    .line 25
    instance-of v5, v3, Landroidx/camera/core/streamsharing/f;

    .line 27
    if-eqz v5, :cond_1

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    instance-of v3, v3, Landroidx/camera/core/u1;

    .line 32
    if-eqz v3, :cond_0

    .line 34
    move v2, v4

    .line 35
    goto :goto_0

    .line 36
    :cond_2
    :goto_1
    move v1, v4

    .line 37
    goto :goto_0

    .line 38
    :cond_3
    if-eqz v1, :cond_4

    .line 40
    if-nez v2, :cond_4

    .line 42
    return v4

    .line 43
    :cond_4
    return v0
.end method

.method private static W(Ljava/util/Collection;)Z
    .locals 6
    .param p0    # Ljava/util/Collection;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "Landroidx/camera/core/t3;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    move v1, v0

    .line 7
    move v2, v1

    .line 8
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    move-result v3

    .line 12
    const/4 v4, 0x1

    .line 13
    if-eqz v3, :cond_3

    .line 15
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    move-result-object v3

    .line 19
    check-cast v3, Landroidx/camera/core/t3;

    .line 21
    instance-of v5, v3, Landroidx/camera/core/u2;

    .line 23
    if-nez v5, :cond_2

    .line 25
    instance-of v5, v3, Landroidx/camera/core/streamsharing/f;

    .line 27
    if-eqz v5, :cond_1

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    instance-of v3, v3, Landroidx/camera/core/u1;

    .line 32
    if-eqz v3, :cond_0

    .line 34
    move v1, v4

    .line 35
    goto :goto_0

    .line 36
    :cond_2
    :goto_1
    move v2, v4

    .line 37
    goto :goto_0

    .line 38
    :cond_3
    if-eqz v1, :cond_4

    .line 40
    if-nez v2, :cond_4

    .line 42
    return v4

    .line 43
    :cond_4
    return v0
.end method

.method private static X(Landroidx/camera/core/t3;)Z
    .locals 0
    .param p0    # Landroidx/camera/core/t3;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    instance-of p0, p0, Landroidx/camera/core/u1;

    .line 3
    return p0
.end method

.method private static Y(Landroidx/camera/core/m0;)Z
    .locals 4
    .param p0    # Landroidx/camera/core/m0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/camera/core/m0;->a()I

    .line 4
    move-result v0

    .line 5
    const/16 v1, 0xa

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x1

    .line 9
    if-ne v0, v1, :cond_0

    .line 11
    move v0, v3

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v0, v2

    .line 14
    :goto_0
    invoke-virtual {p0}, Landroidx/camera/core/m0;->b()I

    .line 17
    move-result v1

    .line 18
    if-eq v1, v3, :cond_1

    .line 20
    invoke-virtual {p0}, Landroidx/camera/core/m0;->b()I

    .line 23
    move-result p0

    .line 24
    if-eqz p0, :cond_1

    .line 26
    move p0, v3

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    move p0, v2

    .line 29
    :goto_1
    if-nez v0, :cond_3

    .line 31
    if-eqz p0, :cond_2

    .line 33
    goto :goto_2

    .line 34
    :cond_2
    return v2

    .line 35
    :cond_3
    :goto_2
    return v3
.end method

.method private static Z(Landroidx/camera/core/t3;)Z
    .locals 0
    .param p0    # Landroidx/camera/core/t3;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    instance-of p0, p0, Landroidx/camera/core/u2;

    .line 3
    return p0
.end method

.method static a0(Ljava/util/Collection;)Z
    .locals 8
    .param p0    # Ljava/util/Collection;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "Landroidx/camera/core/t3;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x4

    .line 3
    const/4 v2, 0x1

    .line 4
    filled-new-array {v2, v0, v1}, [I

    .line 7
    move-result-object v0

    .line 8
    new-instance v1, Ljava/util/HashSet;

    .line 10
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 13
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 16
    move-result-object p0

    .line 17
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    move-result v3

    .line 21
    if-eqz v3, :cond_3

    .line 23
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    move-result-object v3

    .line 27
    check-cast v3, Landroidx/camera/core/t3;

    .line 29
    const/4 v4, 0x0

    .line 30
    move v5, v4

    .line 31
    :goto_0
    const/4 v6, 0x3

    .line 32
    if-ge v5, v6, :cond_0

    .line 34
    aget v6, v0, v5

    .line 36
    invoke-virtual {v3, v6}, Landroidx/camera/core/t3;->E(I)Z

    .line 39
    move-result v7

    .line 40
    if-eqz v7, :cond_2

    .line 42
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 45
    move-result-object v7

    .line 46
    invoke-virtual {v1, v7}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 49
    move-result v7

    .line 50
    if-eqz v7, :cond_1

    .line 52
    return v4

    .line 53
    :cond_1
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 56
    move-result-object v6

    .line 57
    invoke-virtual {v1, v6}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 60
    :cond_2
    add-int/lit8 v5, v5, 0x1

    .line 62
    goto :goto_0

    .line 63
    :cond_3
    return v2
.end method

.method private static b0(Landroidx/camera/core/t3;)Z
    .locals 3
    .param p0    # Landroidx/camera/core/t3;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_1

    .line 4
    invoke-virtual {p0}, Landroidx/camera/core/t3;->j()Landroidx/camera/core/impl/s3;

    .line 7
    move-result-object v1

    .line 8
    sget-object v2, Landroidx/camera/core/impl/s3;->F:Landroidx/camera/core/impl/w0$a;

    .line 10
    invoke-interface {v1, v2}, Landroidx/camera/core/impl/u2;->g(Landroidx/camera/core/impl/w0$a;)Z

    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 16
    invoke-virtual {p0}, Landroidx/camera/core/t3;->j()Landroidx/camera/core/impl/s3;

    .line 19
    move-result-object p0

    .line 20
    invoke-interface {p0}, Landroidx/camera/core/impl/s3;->l0()Landroidx/camera/core/impl/t3$b;

    .line 23
    move-result-object p0

    .line 24
    sget-object v1, Landroidx/camera/core/impl/t3$b;->VIDEO_CAPTURE:Landroidx/camera/core/impl/t3$b;

    .line 26
    if-ne p0, v1, :cond_1

    .line 28
    const/4 p0, 0x1

    .line 29
    return p0

    .line 30
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 33
    :cond_1
    return v0
.end method

.method private d0()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->l:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->n:Landroidx/camera/core/impl/w0;

    .line 6
    if-eqz v1, :cond_0

    .line 8
    iget-object v1, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->a:Landroidx/camera/core/impl/i0;

    .line 10
    invoke-interface {v1}, Landroidx/camera/core/impl/i0;->m()Landroidx/camera/core/impl/CameraControlInternal;

    .line 13
    move-result-object v1

    .line 14
    iget-object v2, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->n:Landroidx/camera/core/impl/w0;

    .line 16
    invoke-interface {v1, v2}, Landroidx/camera/core/impl/CameraControlInternal;->k(Landroidx/camera/core/impl/w0;)V

    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    monitor-exit v0

    .line 23
    return-void

    .line 24
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw v1
.end method

.method public static synthetic e(Landroidx/camera/core/r3;)V
    .locals 4

    .prologue
    .line 1
    new-instance v0, Landroid/graphics/SurfaceTexture;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Landroid/graphics/SurfaceTexture;-><init>(I)V

    .line 7
    invoke-virtual {p0}, Landroidx/camera/core/r3;->p()Landroid/util/Size;

    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1}, Landroid/util/Size;->getWidth()I

    .line 14
    move-result v1

    .line 15
    invoke-virtual {p0}, Landroidx/camera/core/r3;->p()Landroid/util/Size;

    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v2}, Landroid/util/Size;->getHeight()I

    .line 22
    move-result v2

    .line 23
    invoke-virtual {v0, v1, v2}, Landroid/graphics/SurfaceTexture;->setDefaultBufferSize(II)V

    .line 26
    invoke-virtual {v0}, Landroid/graphics/SurfaceTexture;->detachFromGLContext()V

    .line 29
    new-instance v1, Landroid/view/Surface;

    .line 31
    invoke-direct {v1, v0}, Landroid/view/Surface;-><init>(Landroid/graphics/SurfaceTexture;)V

    .line 34
    invoke-static {}, Landroidx/camera/core/impl/utils/executor/c;->b()Ljava/util/concurrent/Executor;

    .line 37
    move-result-object v2

    .line 38
    new-instance v3, Landroidx/camera/core/internal/e;

    .line 40
    invoke-direct {v3, v1, v0}, Landroidx/camera/core/internal/e;-><init>(Landroid/view/Surface;Landroid/graphics/SurfaceTexture;)V

    .line 43
    invoke-virtual {p0, v1, v2, v3}, Landroidx/camera/core/r3;->u(Landroid/view/Surface;Ljava/util/concurrent/Executor;Landroidx/core/util/e;)V

    .line 46
    return-void
.end method

.method private static f0(Ljava/util/List;Ljava/util/Collection;)Ljava/util/List;
    .locals 7
    .param p0    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Ljava/util/Collection;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/camera/core/r;",
            ">;",
            "Ljava/util/Collection<",
            "Landroidx/camera/core/t3;",
            ">;)",
            "Ljava/util/List<",
            "Landroidx/camera/core/r;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0, p0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 6
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 9
    move-result-object p1

    .line 10
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_3

    .line 16
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Landroidx/camera/core/t3;

    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-virtual {v1, v2}, Landroidx/camera/core/t3;->V(Landroidx/camera/core/r;)V

    .line 26
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 29
    move-result-object v2

    .line 30
    :cond_1
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 33
    move-result v3

    .line 34
    if-eqz v3, :cond_0

    .line 36
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 39
    move-result-object v3

    .line 40
    check-cast v3, Landroidx/camera/core/r;

    .line 42
    invoke-virtual {v3}, Landroidx/camera/core/r;->g()I

    .line 45
    move-result v4

    .line 46
    invoke-virtual {v1, v4}, Landroidx/camera/core/t3;->E(I)Z

    .line 49
    move-result v4

    .line 50
    if-eqz v4, :cond_1

    .line 52
    invoke-virtual {v1}, Landroidx/camera/core/t3;->l()Landroidx/camera/core/r;

    .line 55
    move-result-object v4

    .line 56
    if-nez v4, :cond_2

    .line 58
    const/4 v4, 0x1

    .line 59
    goto :goto_1

    .line 60
    :cond_2
    const/4 v4, 0x0

    .line 61
    :goto_1
    new-instance v5, Ljava/lang/StringBuilder;

    .line 63
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 66
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 69
    const-string v6, " already has effect"

    .line 71
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    invoke-virtual {v1}, Landroidx/camera/core/t3;->l()Landroidx/camera/core/r;

    .line 77
    move-result-object v6

    .line 78
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 81
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 84
    move-result-object v5

    .line 85
    invoke-static {v4, v5}, Landroidx/core/util/t;->o(ZLjava/lang/String;)V

    .line 88
    invoke-virtual {v1, v3}, Landroidx/camera/core/t3;->V(Landroidx/camera/core/r;)V

    .line 91
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 94
    goto :goto_0

    .line 95
    :cond_3
    return-object v0
.end method

.method static h0(Ljava/util/List;Ljava/util/Collection;Ljava/util/Collection;)V
    .locals 1
    .param p0    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Ljava/util/Collection;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/util/Collection;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/camera/core/r;",
            ">;",
            "Ljava/util/Collection<",
            "Landroidx/camera/core/t3;",
            ">;",
            "Ljava/util/Collection<",
            "Landroidx/camera/core/t3;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->f0(Ljava/util/List;Ljava/util/Collection;)Ljava/util/List;

    .line 4
    move-result-object p0

    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    invoke-direct {v0, p2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 10
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->removeAll(Ljava/util/Collection;)Z

    .line 13
    invoke-static {p0, v0}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->f0(Ljava/util/List;Ljava/util/Collection;)Ljava/util/List;

    .line 16
    move-result-object p0

    .line 17
    move-object p1, p0

    .line 18
    check-cast p1, Ljava/util/ArrayList;

    .line 20
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 23
    move-result p1

    .line 24
    if-lez p1, :cond_0

    .line 26
    new-instance p1, Ljava/lang/StringBuilder;

    .line 28
    const-string p2, "Unused effects: "

    .line 30
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 33
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 36
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    move-result-object p0

    .line 40
    const-string p1, "CameraUseCaseAdapter"

    .line 42
    invoke-static {p1, p0}, Landroidx/camera/core/j2;->q(Ljava/lang/String;Ljava/lang/String;)V

    .line 45
    :cond_0
    return-void
.end method

.method public static synthetic k(Landroid/view/Surface;Landroid/graphics/SurfaceTexture;Landroidx/camera/core/r3$g;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/Surface;->release()V

    .line 4
    invoke-virtual {p1}, Landroid/graphics/SurfaceTexture;->release()V

    .line 7
    return-void
.end method

.method private k0(Ljava/util/Map;Ljava/util/Collection;)V
    .locals 9
    .param p1    # Ljava/util/Map;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/util/Collection;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Landroidx/camera/core/t3;",
            "Landroidx/camera/core/impl/f3;",
            ">;",
            "Ljava/util/Collection<",
            "Landroidx/camera/core/t3;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v1, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->l:Ljava/lang/Object;

    .line 3
    monitor-enter v1

    .line 4
    :try_start_0
    iget-object v0, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->i:Landroidx/camera/core/v3;

    .line 6
    if-eqz v0, :cond_1

    .line 8
    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_1

    .line 14
    iget-object v0, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->a:Landroidx/camera/core/impl/i0;

    .line 16
    invoke-interface {v0}, Landroidx/camera/core/impl/i0;->f()Landroidx/camera/core/impl/h0;

    .line 19
    move-result-object v0

    .line 20
    invoke-interface {v0}, Landroidx/camera/core/v;->l()I

    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_0

    .line 26
    const/4 v0, 0x1

    .line 27
    :goto_0
    move v3, v0

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    const/4 v0, 0x0

    .line 30
    goto :goto_0

    .line 31
    :goto_1
    iget-object v0, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->a:Landroidx/camera/core/impl/i0;

    .line 33
    invoke-interface {v0}, Landroidx/camera/core/impl/i0;->m()Landroidx/camera/core/impl/CameraControlInternal;

    .line 36
    move-result-object v0

    .line 37
    invoke-interface {v0}, Landroidx/camera/core/impl/CameraControlInternal;->p()Landroid/graphics/Rect;

    .line 40
    move-result-object v2

    .line 41
    iget-object v0, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->i:Landroidx/camera/core/v3;

    .line 43
    invoke-virtual {v0}, Landroidx/camera/core/v3;->a()Landroid/util/Rational;

    .line 46
    move-result-object v4

    .line 47
    iget-object v0, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->a:Landroidx/camera/core/impl/i0;

    .line 49
    invoke-interface {v0}, Landroidx/camera/core/impl/i0;->f()Landroidx/camera/core/impl/h0;

    .line 52
    move-result-object v0

    .line 53
    iget-object v5, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->i:Landroidx/camera/core/v3;

    .line 55
    invoke-virtual {v5}, Landroidx/camera/core/v3;->c()I

    .line 58
    move-result v5

    .line 59
    invoke-interface {v0, v5}, Landroidx/camera/core/v;->p(I)I

    .line 62
    move-result v5

    .line 63
    iget-object v0, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->i:Landroidx/camera/core/v3;

    .line 65
    invoke-virtual {v0}, Landroidx/camera/core/v3;->d()I

    .line 68
    move-result v6

    .line 69
    iget-object v0, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->i:Landroidx/camera/core/v3;

    .line 71
    invoke-virtual {v0}, Landroidx/camera/core/v3;->b()I

    .line 74
    move-result v7

    .line 75
    move-object v8, p1

    .line 76
    invoke-static/range {v2 .. v8}, Landroidx/camera/core/internal/o;->a(Landroid/graphics/Rect;ZLandroid/util/Rational;IIILjava/util/Map;)Ljava/util/Map;

    .line 79
    move-result-object p1

    .line 80
    invoke-interface {p2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 83
    move-result-object v0

    .line 84
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 87
    move-result v2

    .line 88
    if-eqz v2, :cond_2

    .line 90
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 93
    move-result-object v2

    .line 94
    check-cast v2, Landroidx/camera/core/t3;

    .line 96
    move-object v3, p1

    .line 97
    check-cast v3, Ljava/util/HashMap;

    .line 99
    invoke-virtual {v3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 102
    move-result-object v3

    .line 103
    check-cast v3, Landroid/graphics/Rect;

    .line 105
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 108
    invoke-virtual {v2, v3}, Landroidx/camera/core/t3;->Z(Landroid/graphics/Rect;)V

    .line 111
    goto :goto_2

    .line 112
    :catchall_0
    move-exception v0

    .line 113
    move-object p1, v0

    .line 114
    goto :goto_4

    .line 115
    :cond_1
    move-object v8, p1

    .line 116
    :cond_2
    invoke-interface {p2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 119
    move-result-object p1

    .line 120
    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 123
    move-result p2

    .line 124
    if-eqz p2, :cond_3

    .line 126
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 129
    move-result-object p2

    .line 130
    check-cast p2, Landroidx/camera/core/t3;

    .line 132
    iget-object v0, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->a:Landroidx/camera/core/impl/i0;

    .line 134
    invoke-interface {v0}, Landroidx/camera/core/impl/i0;->m()Landroidx/camera/core/impl/CameraControlInternal;

    .line 137
    move-result-object v0

    .line 138
    invoke-interface {v0}, Landroidx/camera/core/impl/CameraControlInternal;->p()Landroid/graphics/Rect;

    .line 141
    move-result-object v0

    .line 142
    invoke-interface {v8, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 145
    move-result-object v2

    .line 146
    check-cast v2, Landroidx/camera/core/impl/f3;

    .line 148
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 151
    invoke-virtual {v2}, Landroidx/camera/core/impl/f3;->e()Landroid/util/Size;

    .line 154
    move-result-object v2

    .line 155
    invoke-static {v0, v2}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->x(Landroid/graphics/Rect;Landroid/util/Size;)Landroid/graphics/Matrix;

    .line 158
    move-result-object v0

    .line 159
    invoke-virtual {p2, v0}, Landroidx/camera/core/t3;->X(Landroid/graphics/Matrix;)V

    .line 162
    goto :goto_3

    .line 163
    :cond_3
    monitor-exit v1

    .line 164
    return-void

    .line 165
    :goto_4
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 166
    throw p1
.end method

.method private u()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->l:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->a:Landroidx/camera/core/impl/i0;

    .line 6
    invoke-interface {v1}, Landroidx/camera/core/impl/i0;->m()Landroidx/camera/core/impl/CameraControlInternal;

    .line 9
    move-result-object v1

    .line 10
    invoke-interface {v1}, Landroidx/camera/core/impl/CameraControlInternal;->r()Landroidx/camera/core/impl/w0;

    .line 13
    move-result-object v2

    .line 14
    iput-object v2, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->n:Landroidx/camera/core/impl/w0;

    .line 16
    invoke-interface {v1}, Landroidx/camera/core/impl/CameraControlInternal;->v()V

    .line 19
    monitor-exit v0

    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception v1

    .line 22
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    throw v1
.end method

.method static v(Ljava/util/Collection;Landroidx/camera/core/t3;Landroidx/camera/core/streamsharing/f;)Ljava/util/Collection;
    .locals 1
    .param p0    # Ljava/util/Collection;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Landroidx/camera/core/t3;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p2    # Landroidx/camera/core/streamsharing/f;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "Landroidx/camera/core/t3;",
            ">;",
            "Landroidx/camera/core/t3;",
            "Landroidx/camera/core/streamsharing/f;",
            ")",
            "Ljava/util/Collection<",
            "Landroidx/camera/core/t3;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0, p0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 6
    if-eqz p1, :cond_0

    .line 8
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 11
    :cond_0
    if-eqz p2, :cond_1

    .line 13
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 16
    invoke-virtual {p2}, Landroidx/camera/core/streamsharing/f;->q0()Ljava/util/Set;

    .line 19
    move-result-object p0

    .line 20
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->removeAll(Ljava/util/Collection;)Z

    .line 23
    :cond_1
    return-object v0
.end method

.method private w(Ljava/util/Collection;Landroidx/camera/core/streamsharing/f;)Landroidx/camera/core/t3;
    .locals 2
    .param p1    # Ljava/util/Collection;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/camera/core/streamsharing/f;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "Landroidx/camera/core/t3;",
            ">;",
            "Landroidx/camera/core/streamsharing/f;",
            ")",
            "Landroidx/camera/core/t3;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->l:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    new-instance v1, Ljava/util/ArrayList;

    .line 6
    invoke-direct {v1, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 9
    if-eqz p2, :cond_0

    .line 11
    invoke-virtual {v1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 14
    invoke-virtual {p2}, Landroidx/camera/core/streamsharing/f;->q0()Ljava/util/Set;

    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->removeAll(Ljava/util/Collection;)Z

    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    goto :goto_2

    .line 24
    :cond_0
    :goto_0
    invoke-direct {p0}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->T()Z

    .line 27
    move-result p1

    .line 28
    if-eqz p1, :cond_4

    .line 30
    invoke-static {v1}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->W(Ljava/util/Collection;)Z

    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_2

    .line 36
    iget-object p1, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->o:Landroidx/camera/core/t3;

    .line 38
    instance-of p2, p1, Landroidx/camera/core/u2;

    .line 40
    if-eqz p2, :cond_1

    .line 42
    goto :goto_1

    .line 43
    :cond_1
    invoke-direct {p0}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->B()Landroidx/camera/core/u2;

    .line 46
    move-result-object p1

    .line 47
    goto :goto_1

    .line 48
    :cond_2
    invoke-static {v1}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->V(Ljava/util/Collection;)Z

    .line 51
    move-result p1

    .line 52
    if-eqz p1, :cond_4

    .line 54
    iget-object p1, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->o:Landroidx/camera/core/t3;

    .line 56
    instance-of p2, p1, Landroidx/camera/core/u1;

    .line 58
    if-eqz p2, :cond_3

    .line 60
    goto :goto_1

    .line 61
    :cond_3
    invoke-direct {p0}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->A()Landroidx/camera/core/u1;

    .line 64
    move-result-object p1

    .line 65
    goto :goto_1

    .line 66
    :cond_4
    const/4 p1, 0x0

    .line 67
    :goto_1
    monitor-exit v0

    .line 68
    return-object p1

    .line 69
    :goto_2
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 70
    throw p1
.end method

.method private static x(Landroid/graphics/Rect;Landroid/util/Size;)Landroid/graphics/Matrix;
    .locals 4
    .param p0    # Landroid/graphics/Rect;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Landroid/util/Size;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/graphics/Rect;->width()I

    .line 4
    move-result v0

    .line 5
    if-lez v0, :cond_0

    .line 7
    invoke-virtual {p0}, Landroid/graphics/Rect;->height()I

    .line 10
    move-result v0

    .line 11
    if-lez v0, :cond_0

    .line 13
    const/4 v0, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    const-string v1, "Cannot compute viewport crop rects zero sized sensor rect."

    .line 18
    invoke-static {v0, v1}, Landroidx/core/util/t;->b(ZLjava/lang/Object;)V

    .line 21
    new-instance v0, Landroid/graphics/RectF;

    .line 23
    invoke-direct {v0, p0}, Landroid/graphics/RectF;-><init>(Landroid/graphics/Rect;)V

    .line 26
    new-instance p0, Landroid/graphics/Matrix;

    .line 28
    invoke-direct {p0}, Landroid/graphics/Matrix;-><init>()V

    .line 31
    new-instance v1, Landroid/graphics/RectF;

    .line 33
    invoke-virtual {p1}, Landroid/util/Size;->getWidth()I

    .line 36
    move-result v2

    .line 37
    int-to-float v2, v2

    .line 38
    invoke-virtual {p1}, Landroid/util/Size;->getHeight()I

    .line 41
    move-result p1

    .line 42
    int-to-float p1, p1

    .line 43
    const/4 v3, 0x0

    .line 44
    invoke-direct {v1, v3, v3, v2, p1}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 47
    sget-object p1, Landroid/graphics/Matrix$ScaleToFit;->CENTER:Landroid/graphics/Matrix$ScaleToFit;

    .line 49
    invoke-virtual {p0, v1, v0, p1}, Landroid/graphics/Matrix;->setRectToRect(Landroid/graphics/RectF;Landroid/graphics/RectF;Landroid/graphics/Matrix$ScaleToFit;)Z

    .line 52
    invoke-virtual {p0, p0}, Landroid/graphics/Matrix;->invert(Landroid/graphics/Matrix;)Z

    .line 55
    return-object p0
.end method

.method private y(ILandroidx/camera/core/impl/h0;Ljava/util/Collection;Ljava/util/Collection;Ljava/util/Map;)Ljava/util/Map;
    .locals 20
    .param p2    # Landroidx/camera/core/impl/h0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Ljava/util/Collection;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p4    # Ljava/util/Collection;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p5    # Ljava/util/Map;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Landroidx/camera/core/impl/h0;",
            "Ljava/util/Collection<",
            "Landroidx/camera/core/t3;",
            ">;",
            "Ljava/util/Collection<",
            "Landroidx/camera/core/t3;",
            ">;",
            "Ljava/util/Map<",
            "Landroidx/camera/core/t3;",
            "Landroidx/camera/core/internal/CameraUseCaseAdapter$b;",
            ">;)",
            "Ljava/util/Map<",
            "Landroidx/camera/core/t3;",
            "Landroidx/camera/core/impl/f3;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p2

    .line 5
    new-instance v4, Ljava/util/ArrayList;

    .line 7
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 10
    invoke-interface {v1}, Landroidx/camera/core/impl/h0;->h()Ljava/lang/String;

    .line 13
    move-result-object v3

    .line 14
    new-instance v8, Ljava/util/HashMap;

    .line 16
    invoke-direct {v8}, Ljava/util/HashMap;-><init>()V

    .line 19
    new-instance v9, Ljava/util/HashMap;

    .line 21
    invoke-direct {v9}, Ljava/util/HashMap;-><init>()V

    .line 24
    invoke-interface/range {p4 .. p4}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 27
    move-result-object v2

    .line 28
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 31
    move-result v5

    .line 32
    const/4 v6, 0x0

    .line 33
    if-eqz v5, :cond_0

    .line 35
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    move-result-object v5

    .line 39
    check-cast v5, Landroidx/camera/core/t3;

    .line 41
    iget-object v7, v0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->c:Landroidx/camera/core/impl/b0;

    .line 43
    invoke-virtual {v5}, Landroidx/camera/core/t3;->m()I

    .line 46
    move-result v10

    .line 47
    invoke-virtual {v5}, Landroidx/camera/core/t3;->f()Landroid/util/Size;

    .line 50
    move-result-object v11

    .line 51
    move/from16 v12, p1

    .line 53
    invoke-interface {v7, v12, v3, v10, v11}, Landroidx/camera/core/impl/b0;->a(ILjava/lang/String;ILandroid/util/Size;)Landroidx/camera/core/impl/h3;

    .line 56
    move-result-object v13

    .line 57
    invoke-virtual {v5}, Landroidx/camera/core/t3;->m()I

    .line 60
    move-result v14

    .line 61
    invoke-virtual {v5}, Landroidx/camera/core/t3;->f()Landroid/util/Size;

    .line 64
    move-result-object v15

    .line 65
    invoke-virtual {v5}, Landroidx/camera/core/t3;->e()Landroidx/camera/core/impl/f3;

    .line 68
    move-result-object v7

    .line 69
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    invoke-virtual {v7}, Landroidx/camera/core/impl/f3;->b()Landroidx/camera/core/m0;

    .line 75
    move-result-object v16

    .line 76
    invoke-static {v5}, Landroidx/camera/core/streamsharing/f;->o0(Landroidx/camera/core/t3;)Ljava/util/List;

    .line 79
    move-result-object v17

    .line 80
    invoke-virtual {v5}, Landroidx/camera/core/t3;->e()Landroidx/camera/core/impl/f3;

    .line 83
    move-result-object v7

    .line 84
    invoke-virtual {v7}, Landroidx/camera/core/impl/f3;->d()Landroidx/camera/core/impl/w0;

    .line 87
    move-result-object v18

    .line 88
    invoke-virtual {v5}, Landroidx/camera/core/t3;->j()Landroidx/camera/core/impl/s3;

    .line 91
    move-result-object v7

    .line 92
    invoke-interface {v7, v6}, Landroidx/camera/core/impl/s3;->b0(Landroid/util/Range;)Landroid/util/Range;

    .line 95
    move-result-object v19

    .line 96
    invoke-static/range {v13 .. v19}, Landroidx/camera/core/impl/a;->a(Landroidx/camera/core/impl/h3;ILandroid/util/Size;Landroidx/camera/core/m0;Ljava/util/List;Landroidx/camera/core/impl/w0;Landroid/util/Range;)Landroidx/camera/core/impl/a;

    .line 99
    move-result-object v6

    .line 100
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 103
    invoke-virtual {v9, v6, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    invoke-virtual {v5}, Landroidx/camera/core/t3;->e()Landroidx/camera/core/impl/f3;

    .line 109
    move-result-object v6

    .line 110
    invoke-virtual {v8, v5, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 113
    goto :goto_0

    .line 114
    :cond_0
    move/from16 v12, p1

    .line 116
    invoke-interface/range {p3 .. p3}, Ljava/util/Collection;->isEmpty()Z

    .line 119
    move-result v2

    .line 120
    if-nez v2, :cond_7

    .line 122
    new-instance v10, Ljava/util/HashMap;

    .line 124
    invoke-direct {v10}, Ljava/util/HashMap;-><init>()V

    .line 127
    new-instance v5, Ljava/util/HashMap;

    .line 129
    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    .line 132
    :try_start_0
    iget-object v2, v0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->a:Landroidx/camera/core/impl/i0;

    .line 134
    invoke-interface {v2}, Landroidx/camera/core/impl/i0;->m()Landroidx/camera/core/impl/CameraControlInternal;

    .line 137
    move-result-object v2

    .line 138
    invoke-interface {v2}, Landroidx/camera/core/impl/CameraControlInternal;->p()Landroid/graphics/Rect;

    .line 141
    move-result-object v2
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    .line 142
    goto :goto_1

    .line 143
    :catch_0
    move-object v2, v6

    .line 144
    :goto_1
    new-instance v7, Landroidx/camera/core/internal/k;

    .line 146
    if-eqz v2, :cond_1

    .line 148
    invoke-static {v2}, Landroidx/camera/core/impl/utils/y;->p(Landroid/graphics/Rect;)Landroid/util/Size;

    .line 151
    move-result-object v6

    .line 152
    :cond_1
    invoke-direct {v7, v1, v6}, Landroidx/camera/core/internal/k;-><init>(Landroidx/camera/core/impl/h0;Landroid/util/Size;)V

    .line 155
    invoke-interface/range {p3 .. p3}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 158
    move-result-object v2

    .line 159
    const/4 v6, 0x0

    .line 160
    move v11, v6

    .line 161
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 164
    move-result v13

    .line 165
    if-eqz v13, :cond_4

    .line 167
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 170
    move-result-object v13

    .line 171
    check-cast v13, Landroidx/camera/core/t3;

    .line 173
    move-object/from16 v14, p5

    .line 175
    invoke-interface {v14, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 178
    move-result-object v15

    .line 179
    check-cast v15, Landroidx/camera/core/internal/CameraUseCaseAdapter$b;

    .line 181
    iget-object v11, v15, Landroidx/camera/core/internal/CameraUseCaseAdapter$b;->a:Landroidx/camera/core/impl/s3;

    .line 183
    iget-object v15, v15, Landroidx/camera/core/internal/CameraUseCaseAdapter$b;->b:Landroidx/camera/core/impl/s3;

    .line 185
    invoke-virtual {v13, v1, v11, v15}, Landroidx/camera/core/t3;->G(Landroidx/camera/core/impl/h0;Landroidx/camera/core/impl/s3;Landroidx/camera/core/impl/s3;)Landroidx/camera/core/impl/s3;

    .line 188
    move-result-object v11

    .line 189
    invoke-virtual {v10, v11, v13}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 192
    invoke-virtual {v7, v11}, Landroidx/camera/core/internal/k;->m(Landroidx/camera/core/impl/s3;)Ljava/util/List;

    .line 195
    move-result-object v15

    .line 196
    invoke-virtual {v5, v11, v15}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 199
    invoke-virtual {v13}, Landroidx/camera/core/t3;->j()Landroidx/camera/core/impl/s3;

    .line 202
    move-result-object v11

    .line 203
    instance-of v11, v11, Landroidx/camera/core/impl/p2;

    .line 205
    if-eqz v11, :cond_3

    .line 207
    invoke-virtual {v13}, Landroidx/camera/core/t3;->j()Landroidx/camera/core/impl/s3;

    .line 210
    move-result-object v6

    .line 211
    check-cast v6, Landroidx/camera/core/impl/p2;

    .line 213
    invoke-interface {v6}, Landroidx/camera/core/impl/s3;->x()I

    .line 216
    move-result v6

    .line 217
    const/4 v11, 0x2

    .line 218
    if-ne v6, v11, :cond_2

    .line 220
    const/4 v6, 0x1

    .line 221
    goto :goto_3

    .line 222
    :cond_2
    const/4 v6, 0x0

    .line 223
    :cond_3
    :goto_3
    const/4 v11, 0x0

    .line 224
    goto :goto_2

    .line 225
    :cond_4
    iget-object v1, v0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->c:Landroidx/camera/core/impl/b0;

    .line 227
    invoke-static/range {p3 .. p3}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->S(Ljava/util/Collection;)Z

    .line 230
    move-result v7

    .line 231
    move v2, v12

    .line 232
    invoke-interface/range {v1 .. v7}, Landroidx/camera/core/impl/b0;->b(ILjava/lang/String;Ljava/util/List;Ljava/util/Map;ZZ)Landroid/util/Pair;

    .line 235
    move-result-object v1

    .line 236
    invoke-virtual {v10}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 239
    move-result-object v2

    .line 240
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 243
    move-result-object v2

    .line 244
    :goto_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 247
    move-result v3

    .line 248
    if-eqz v3, :cond_5

    .line 250
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 253
    move-result-object v3

    .line 254
    check-cast v3, Ljava/util/Map$Entry;

    .line 256
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 259
    move-result-object v4

    .line 260
    check-cast v4, Landroidx/camera/core/t3;

    .line 262
    iget-object v5, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 264
    check-cast v5, Ljava/util/Map;

    .line 266
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 269
    move-result-object v3

    .line 270
    invoke-interface {v5, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 273
    move-result-object v3

    .line 274
    check-cast v3, Landroidx/camera/core/impl/f3;

    .line 276
    invoke-virtual {v8, v4, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 279
    goto :goto_4

    .line 280
    :cond_5
    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 282
    check-cast v1, Ljava/util/Map;

    .line 284
    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 287
    move-result-object v1

    .line 288
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 291
    move-result-object v1

    .line 292
    :cond_6
    :goto_5
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 295
    move-result v2

    .line 296
    if-eqz v2, :cond_7

    .line 298
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 301
    move-result-object v2

    .line 302
    check-cast v2, Ljava/util/Map$Entry;

    .line 304
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 307
    move-result-object v3

    .line 308
    invoke-virtual {v9, v3}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 311
    move-result v3

    .line 312
    if-eqz v3, :cond_6

    .line 314
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 317
    move-result-object v3

    .line 318
    invoke-virtual {v9, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 321
    move-result-object v3

    .line 322
    check-cast v3, Landroidx/camera/core/t3;

    .line 324
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 327
    move-result-object v2

    .line 328
    check-cast v2, Landroidx/camera/core/impl/f3;

    .line 330
    invoke-virtual {v8, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 333
    goto :goto_5

    .line 334
    :cond_7
    return-object v8
.end method

.method private z(Ljava/util/Collection;)V
    .locals 2
    .param p1    # Ljava/util/Collection;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "Landroidx/camera/core/t3;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->O()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 7
    invoke-static {p1}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->Q(Ljava/util/Collection;)Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_1

    .line 13
    invoke-static {p1}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->R(Ljava/util/Collection;)Z

    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 22
    const-string v0, "Extensions are not supported for use with Ultra HDR image capture."

    .line 24
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 27
    throw p1

    .line 28
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 30
    const-string v0, "Extensions are only supported for use with standard dynamic range."

    .line 32
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 35
    throw p1

    .line 36
    :cond_2
    :goto_0
    iget-object v0, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->l:Ljava/lang/Object;

    .line 38
    monitor-enter v0

    .line 39
    :try_start_0
    iget-object v1, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->j:Ljava/util/List;

    .line 41
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 44
    move-result v1

    .line 45
    if-nez v1, :cond_4

    .line 47
    invoke-static {p1}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->R(Ljava/util/Collection;)Z

    .line 50
    move-result p1

    .line 51
    if-nez p1, :cond_3

    .line 53
    goto :goto_1

    .line 54
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 56
    const-string v1, "Ultra HDR image capture does not support for use with CameraEffect."

    .line 58
    invoke-direct {p1, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 61
    throw p1

    .line 62
    :catchall_0
    move-exception p1

    .line 63
    goto :goto_2

    .line 64
    :cond_4
    :goto_1
    monitor-exit v0

    .line 65
    return-void

    .line 66
    :goto_2
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 67
    throw p1
.end method


# virtual methods
.method public D()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->l:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-boolean v1, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->m:Z

    .line 6
    if-eqz v1, :cond_1

    .line 8
    iget-object v1, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->a:Landroidx/camera/core/impl/i0;

    .line 10
    new-instance v2, Ljava/util/ArrayList;

    .line 12
    iget-object v3, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->g:Ljava/util/List;

    .line 14
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 17
    invoke-interface {v1, v2}, Landroidx/camera/core/impl/i0;->p(Ljava/util/Collection;)V

    .line 20
    iget-object v1, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->b:Landroidx/camera/core/impl/i0;

    .line 22
    if-eqz v1, :cond_0

    .line 24
    new-instance v2, Ljava/util/ArrayList;

    .line 26
    iget-object v3, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->g:Ljava/util/List;

    .line 28
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 31
    invoke-interface {v1, v2}, Landroidx/camera/core/impl/i0;->p(Ljava/util/Collection;)V

    .line 34
    goto :goto_0

    .line 35
    :catchall_0
    move-exception v1

    .line 36
    goto :goto_1

    .line 37
    :cond_0
    :goto_0
    invoke-direct {p0}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->u()V

    .line 40
    const/4 v1, 0x0

    .line 41
    iput-boolean v1, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->m:Z

    .line 43
    :cond_1
    monitor-exit v0

    .line 44
    return-void

    .line 45
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    throw v1
.end method

.method public G()Landroidx/camera/core/internal/CameraUseCaseAdapter$a;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->e:Landroidx/camera/core/internal/CameraUseCaseAdapter$a;

    .line 3
    return-object v0
.end method

.method public I()Ljava/util/Collection;
    .locals 3
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "Landroidx/camera/core/t3;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->l:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    new-instance v1, Ljava/util/ArrayList;

    .line 6
    iget-object v2, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->g:Ljava/util/List;

    .line 8
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 11
    monitor-exit v0

    .line 12
    return-object v1

    .line 13
    :catchall_0
    move-exception v1

    .line 14
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    throw v1
.end method

.method public K()Landroidx/camera/core/v;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->s:Landroidx/camera/core/impl/x2;

    .line 3
    return-object v0
.end method

.method public N()Ljava/util/List;
    .locals 3
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/camera/core/t3;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->l:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    new-instance v1, Ljava/util/ArrayList;

    .line 6
    iget-object v2, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->f:Ljava/util/List;

    .line 8
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 11
    monitor-exit v0

    .line 12
    return-object v1

    .line 13
    :catchall_0
    move-exception v1

    .line 14
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    throw v1
.end method

.method public U(Landroidx/camera/core/internal/CameraUseCaseAdapter;)Z
    .locals 1
    .param p1    # Landroidx/camera/core/internal/CameraUseCaseAdapter;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->e:Landroidx/camera/core/internal/CameraUseCaseAdapter$a;

    .line 3
    iget-object p1, p1, Landroidx/camera/core/internal/CameraUseCaseAdapter;->e:Landroidx/camera/core/internal/CameraUseCaseAdapter$a;

    .line 5
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public a()Landroidx/camera/core/CameraControl;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->q:Landroidx/camera/core/impl/w2;

    .line 3
    return-object v0
.end method

.method public b()Landroidx/camera/core/v;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->r:Landroidx/camera/core/impl/x2;

    .line 3
    return-object v0
.end method

.method public c0(Ljava/util/Collection;)V
    .locals 5
    .param p1    # Ljava/util/Collection;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "Landroidx/camera/core/t3;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->l:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    new-instance v1, Ljava/util/LinkedHashSet;

    .line 6
    iget-object v2, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->f:Ljava/util/List;

    .line 8
    invoke-direct {v1, v2}, Ljava/util/LinkedHashSet;-><init>(Ljava/util/Collection;)V

    .line 11
    invoke-interface {v1, p1}, Ljava/util/Set;->removeAll(Ljava/util/Collection;)Z

    .line 14
    iget-object p1, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->b:Landroidx/camera/core/impl/i0;

    .line 16
    const/4 v2, 0x0

    .line 17
    const/4 v3, 0x1

    .line 18
    if-eqz p1, :cond_0

    .line 20
    move v4, v3

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move v4, v2

    .line 23
    :goto_0
    if-eqz p1, :cond_1

    .line 25
    move v2, v3

    .line 26
    :cond_1
    invoke-virtual {p0, v1, v4, v2}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->j0(Ljava/util/Collection;ZZ)V

    .line 29
    monitor-exit v0

    .line 30
    return-void

    .line 31
    :catchall_0
    move-exception p1

    .line 32
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    throw p1
.end method

.method public d()Landroidx/camera/core/impl/x;
    .locals 2
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->l:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->k:Landroidx/camera/core/impl/x;

    .line 6
    monitor-exit v0

    .line 7
    return-object v1

    .line 8
    :catchall_0
    move-exception v1

    .line 9
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    throw v1
.end method

.method public e0(Ljava/util/List;)V
    .locals 1
    .param p1    # Ljava/util/List;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/camera/core/r;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->l:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iput-object p1, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->j:Ljava/util/List;

    .line 6
    monitor-exit v0

    .line 7
    return-void

    .line 8
    :catchall_0
    move-exception p1

    .line 9
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    throw p1
.end method

.method public varargs g(Z[Landroidx/camera/core/t3;)Z
    .locals 7
    .param p2    # [Landroidx/camera/core/t3;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p2}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 4
    move-result-object p2

    .line 5
    const/4 v0, 0x1

    .line 6
    if-eqz p1, :cond_0

    .line 8
    invoke-direct {p0, p2, v0}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->C(Ljava/util/Collection;Z)Landroidx/camera/core/streamsharing/f;

    .line 11
    move-result-object p1

    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-static {p2, v1, p1}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->v(Ljava/util/Collection;Landroidx/camera/core/t3;Landroidx/camera/core/streamsharing/f;)Ljava/util/Collection;

    .line 16
    move-result-object p2

    .line 17
    :cond_0
    move-object v4, p2

    .line 18
    iget-object p1, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->l:Ljava/lang/Object;

    .line 20
    monitor-enter p1

    .line 21
    :try_start_0
    iget-object p2, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->k:Landroidx/camera/core/impl/x;

    .line 23
    invoke-interface {p2}, Landroidx/camera/core/impl/x;->l()Landroidx/camera/core/impl/t3;

    .line 26
    move-result-object p2

    .line 27
    iget-object v1, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->d:Landroidx/camera/core/impl/t3;

    .line 29
    invoke-static {v4, p2, v1}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->J(Ljava/util/Collection;Landroidx/camera/core/impl/t3;Landroidx/camera/core/impl/t3;)Ljava/util/Map;

    .line 32
    move-result-object v6

    .line 33
    invoke-direct {p0}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->H()I

    .line 36
    move-result v2

    .line 37
    iget-object p2, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->a:Landroidx/camera/core/impl/i0;

    .line 39
    invoke-interface {p2}, Landroidx/camera/core/impl/i0;->f()Landroidx/camera/core/impl/h0;

    .line 42
    move-result-object v3

    .line 43
    sget-object v5, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 45
    move-object v1, p0

    .line 46
    invoke-direct/range {v1 .. v6}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->y(ILandroidx/camera/core/impl/h0;Ljava/util/Collection;Ljava/util/Collection;Ljava/util/Map;)Ljava/util/Map;
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    :try_start_1
    monitor-exit p1

    .line 50
    return v0

    .line 51
    :catchall_0
    move-exception v0

    .line 52
    move-object p2, v0

    .line 53
    goto :goto_0

    .line 54
    :catch_0
    monitor-exit p1

    .line 55
    const/4 p1, 0x0

    .line 56
    return p1

    .line 57
    :goto_0
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 58
    throw p2
.end method

.method public g0(Landroidx/camera/core/v3;)V
    .locals 1
    .param p1    # Landroidx/camera/core/v3;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->l:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iput-object p1, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->i:Landroidx/camera/core/v3;

    .line 6
    monitor-exit v0

    .line 7
    return-void

    .line 8
    :catchall_0
    move-exception p1

    .line 9
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    throw p1
.end method

.method i0(Ljava/util/Collection;)V
    .locals 1
    .param p1    # Ljava/util/Collection;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "Landroidx/camera/core/t3;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0, v0}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->j0(Ljava/util/Collection;ZZ)V

    .line 5
    return-void
.end method

.method j0(Ljava/util/Collection;ZZ)V
    .locals 16
    .param p1    # Ljava/util/Collection;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "Landroidx/camera/core/t3;",
            ">;ZZ)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move-object/from16 v7, p1

    .line 5
    move/from16 v8, p3

    .line 7
    iget-object v9, v1, Landroidx/camera/core/internal/CameraUseCaseAdapter;->l:Ljava/lang/Object;

    .line 9
    monitor-enter v9

    .line 10
    :try_start_0
    invoke-direct/range {p0 .. p1}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->z(Ljava/util/Collection;)V

    .line 13
    const/4 v10, 0x1

    .line 14
    if-nez p2, :cond_0

    .line 16
    invoke-direct {v1}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->O()Z

    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 22
    invoke-static {v7}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->S(Ljava/util/Collection;)Z

    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_0

    .line 28
    invoke-virtual {v1, v7, v10, v8}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->j0(Ljava/util/Collection;ZZ)V

    .line 31
    monitor-exit v9

    .line 32
    return-void

    .line 33
    :catchall_0
    move-exception v0

    .line 34
    goto/16 :goto_9

    .line 36
    :cond_0
    invoke-direct/range {p0 .. p2}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->C(Ljava/util/Collection;Z)Landroidx/camera/core/streamsharing/f;

    .line 39
    move-result-object v0

    .line 40
    invoke-direct {v1, v7, v0}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->w(Ljava/util/Collection;Landroidx/camera/core/streamsharing/f;)Landroidx/camera/core/t3;

    .line 43
    move-result-object v11

    .line 44
    invoke-static {v7, v11, v0}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->v(Ljava/util/Collection;Landroidx/camera/core/t3;Landroidx/camera/core/streamsharing/f;)Ljava/util/Collection;

    .line 47
    move-result-object v12

    .line 48
    new-instance v4, Ljava/util/ArrayList;

    .line 50
    invoke-direct {v4, v12}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 53
    iget-object v2, v1, Landroidx/camera/core/internal/CameraUseCaseAdapter;->g:Ljava/util/List;

    .line 55
    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->removeAll(Ljava/util/Collection;)Z

    .line 58
    new-instance v5, Ljava/util/ArrayList;

    .line 60
    invoke-direct {v5, v12}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 63
    iget-object v2, v1, Landroidx/camera/core/internal/CameraUseCaseAdapter;->g:Ljava/util/List;

    .line 65
    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->retainAll(Ljava/util/Collection;)Z

    .line 68
    new-instance v13, Ljava/util/ArrayList;

    .line 70
    iget-object v2, v1, Landroidx/camera/core/internal/CameraUseCaseAdapter;->g:Ljava/util/List;

    .line 72
    invoke-direct {v13, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 75
    invoke-virtual {v13, v12}, Ljava/util/ArrayList;->removeAll(Ljava/util/Collection;)Z

    .line 78
    iget-object v2, v1, Landroidx/camera/core/internal/CameraUseCaseAdapter;->k:Landroidx/camera/core/impl/x;

    .line 80
    invoke-interface {v2}, Landroidx/camera/core/impl/x;->l()Landroidx/camera/core/impl/t3;

    .line 83
    move-result-object v2

    .line 84
    iget-object v3, v1, Landroidx/camera/core/internal/CameraUseCaseAdapter;->d:Landroidx/camera/core/impl/t3;

    .line 86
    invoke-static {v4, v2, v3}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->J(Ljava/util/Collection;Landroidx/camera/core/impl/t3;Landroidx/camera/core/impl/t3;)Ljava/util/Map;

    .line 89
    move-result-object v6

    .line 90
    sget-object v14, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 92
    :try_start_1
    invoke-direct {v1}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->H()I

    .line 95
    move-result v2

    .line 96
    iget-object v3, v1, Landroidx/camera/core/internal/CameraUseCaseAdapter;->a:Landroidx/camera/core/impl/i0;

    .line 98
    invoke-interface {v3}, Landroidx/camera/core/impl/i0;->f()Landroidx/camera/core/impl/h0;

    .line 101
    move-result-object v3

    .line 102
    invoke-direct/range {v1 .. v6}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->y(ILandroidx/camera/core/impl/h0;Ljava/util/Collection;Ljava/util/Collection;Ljava/util/Map;)Ljava/util/Map;

    .line 105
    move-result-object v15

    .line 106
    iget-object v2, v1, Landroidx/camera/core/internal/CameraUseCaseAdapter;->b:Landroidx/camera/core/impl/i0;

    .line 108
    if-eqz v2, :cond_1

    .line 110
    invoke-direct {v1}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->H()I

    .line 113
    move-result v2

    .line 114
    iget-object v3, v1, Landroidx/camera/core/internal/CameraUseCaseAdapter;->b:Landroidx/camera/core/impl/i0;

    .line 116
    invoke-static {v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 119
    invoke-interface {v3}, Landroidx/camera/core/impl/i0;->f()Landroidx/camera/core/impl/h0;

    .line 122
    move-result-object v3

    .line 123
    invoke-direct/range {v1 .. v6}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->y(ILandroidx/camera/core/impl/h0;Ljava/util/Collection;Ljava/util/Collection;Ljava/util/Map;)Ljava/util/Map;

    .line 126
    move-result-object v14
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 127
    goto :goto_0

    .line 128
    :catch_0
    move-exception v0

    .line 129
    goto/16 :goto_8

    .line 131
    :cond_1
    :goto_0
    :try_start_2
    invoke-direct {v1, v15, v12}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->k0(Ljava/util/Map;Ljava/util/Collection;)V

    .line 134
    iget-object v2, v1, Landroidx/camera/core/internal/CameraUseCaseAdapter;->j:Ljava/util/List;

    .line 136
    invoke-static {v2, v12, v7}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->h0(Ljava/util/List;Ljava/util/Collection;Ljava/util/Collection;)V

    .line 139
    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    .line 142
    move-result v2

    .line 143
    const/4 v8, 0x0

    .line 144
    :goto_1
    if-ge v8, v2, :cond_2

    .line 146
    invoke-virtual {v13, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 149
    move-result-object v10

    .line 150
    add-int/lit8 v8, v8, 0x1

    .line 152
    check-cast v10, Landroidx/camera/core/t3;

    .line 154
    iget-object v3, v1, Landroidx/camera/core/internal/CameraUseCaseAdapter;->a:Landroidx/camera/core/impl/i0;

    .line 156
    invoke-virtual {v10, v3}, Landroidx/camera/core/t3;->b0(Landroidx/camera/core/impl/i0;)V

    .line 159
    goto :goto_1

    .line 160
    :cond_2
    iget-object v2, v1, Landroidx/camera/core/internal/CameraUseCaseAdapter;->a:Landroidx/camera/core/impl/i0;

    .line 162
    invoke-interface {v2, v13}, Landroidx/camera/core/impl/i0;->p(Ljava/util/Collection;)V

    .line 165
    iget-object v2, v1, Landroidx/camera/core/internal/CameraUseCaseAdapter;->b:Landroidx/camera/core/impl/i0;

    .line 167
    if-eqz v2, :cond_4

    .line 169
    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    .line 172
    move-result v2

    .line 173
    const/4 v3, 0x0

    .line 174
    :goto_2
    if-ge v3, v2, :cond_3

    .line 176
    invoke-virtual {v13, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 179
    move-result-object v8

    .line 180
    add-int/lit8 v3, v3, 0x1

    .line 182
    check-cast v8, Landroidx/camera/core/t3;

    .line 184
    iget-object v10, v1, Landroidx/camera/core/internal/CameraUseCaseAdapter;->b:Landroidx/camera/core/impl/i0;

    .line 186
    invoke-static {v10}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 189
    invoke-virtual {v8, v10}, Landroidx/camera/core/t3;->b0(Landroidx/camera/core/impl/i0;)V

    .line 192
    goto :goto_2

    .line 193
    :cond_3
    iget-object v2, v1, Landroidx/camera/core/internal/CameraUseCaseAdapter;->b:Landroidx/camera/core/impl/i0;

    .line 195
    invoke-static {v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 198
    invoke-interface {v2, v13}, Landroidx/camera/core/impl/i0;->p(Ljava/util/Collection;)V

    .line 201
    :cond_4
    invoke-virtual {v13}, Ljava/util/ArrayList;->isEmpty()Z

    .line 204
    move-result v2

    .line 205
    if-eqz v2, :cond_7

    .line 207
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 210
    move-result v2

    .line 211
    const/4 v3, 0x0

    .line 212
    :goto_3
    if-ge v3, v2, :cond_7

    .line 214
    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 217
    move-result-object v8

    .line 218
    add-int/lit8 v3, v3, 0x1

    .line 220
    check-cast v8, Landroidx/camera/core/t3;

    .line 222
    move-object v10, v15

    .line 223
    check-cast v10, Ljava/util/HashMap;

    .line 225
    invoke-virtual {v10, v8}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 228
    move-result v13

    .line 229
    if-eqz v13, :cond_5

    .line 231
    invoke-virtual {v10, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 234
    move-result-object v10

    .line 235
    check-cast v10, Landroidx/camera/core/impl/f3;

    .line 237
    invoke-virtual {v10}, Landroidx/camera/core/impl/f3;->d()Landroidx/camera/core/impl/w0;

    .line 240
    move-result-object v13

    .line 241
    if-eqz v13, :cond_5

    .line 243
    move/from16 p3, v2

    .line 245
    invoke-virtual {v8}, Landroidx/camera/core/t3;->x()Landroidx/camera/core/impl/z2;

    .line 248
    move-result-object v2

    .line 249
    invoke-static {v10, v2}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->P(Landroidx/camera/core/impl/f3;Landroidx/camera/core/impl/z2;)Z

    .line 252
    move-result v2

    .line 253
    if-eqz v2, :cond_6

    .line 255
    invoke-virtual {v8, v13}, Landroidx/camera/core/t3;->e0(Landroidx/camera/core/impl/w0;)V

    .line 258
    iget-boolean v2, v1, Landroidx/camera/core/internal/CameraUseCaseAdapter;->m:Z

    .line 260
    if-eqz v2, :cond_6

    .line 262
    iget-object v2, v1, Landroidx/camera/core/internal/CameraUseCaseAdapter;->a:Landroidx/camera/core/impl/i0;

    .line 264
    invoke-interface {v2, v8}, Landroidx/camera/core/t3$b;->e(Landroidx/camera/core/t3;)V

    .line 267
    iget-object v2, v1, Landroidx/camera/core/internal/CameraUseCaseAdapter;->b:Landroidx/camera/core/impl/i0;

    .line 269
    if-eqz v2, :cond_6

    .line 271
    invoke-interface {v2, v8}, Landroidx/camera/core/t3$b;->e(Landroidx/camera/core/t3;)V

    .line 274
    goto :goto_4

    .line 275
    :cond_5
    move/from16 p3, v2

    .line 277
    :cond_6
    :goto_4
    move/from16 v2, p3

    .line 279
    goto :goto_3

    .line 280
    :cond_7
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 283
    move-result v2

    .line 284
    const/4 v3, 0x0

    .line 285
    :goto_5
    if-ge v3, v2, :cond_9

    .line 287
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 290
    move-result-object v5

    .line 291
    add-int/lit8 v3, v3, 0x1

    .line 293
    check-cast v5, Landroidx/camera/core/t3;

    .line 295
    move-object v8, v6

    .line 296
    check-cast v8, Ljava/util/HashMap;

    .line 298
    invoke-virtual {v8, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 301
    move-result-object v8

    .line 302
    check-cast v8, Landroidx/camera/core/internal/CameraUseCaseAdapter$b;

    .line 304
    invoke-static {v8}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 307
    iget-object v10, v1, Landroidx/camera/core/internal/CameraUseCaseAdapter;->b:Landroidx/camera/core/impl/i0;

    .line 309
    if-eqz v10, :cond_8

    .line 311
    iget-object v13, v1, Landroidx/camera/core/internal/CameraUseCaseAdapter;->a:Landroidx/camera/core/impl/i0;

    .line 313
    move/from16 p3, v2

    .line 315
    iget-object v2, v8, Landroidx/camera/core/internal/CameraUseCaseAdapter$b;->a:Landroidx/camera/core/impl/s3;

    .line 317
    iget-object v8, v8, Landroidx/camera/core/internal/CameraUseCaseAdapter$b;->b:Landroidx/camera/core/impl/s3;

    .line 319
    invoke-virtual {v5, v13, v10, v2, v8}, Landroidx/camera/core/t3;->b(Landroidx/camera/core/impl/i0;Landroidx/camera/core/impl/i0;Landroidx/camera/core/impl/s3;Landroidx/camera/core/impl/s3;)V

    .line 322
    move-object v2, v15

    .line 323
    check-cast v2, Ljava/util/HashMap;

    .line 325
    invoke-virtual {v2, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 328
    move-result-object v2

    .line 329
    check-cast v2, Landroidx/camera/core/impl/f3;

    .line 331
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 334
    invoke-interface {v14, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 337
    move-result-object v8

    .line 338
    check-cast v8, Landroidx/camera/core/impl/f3;

    .line 340
    invoke-virtual {v5, v2, v8}, Landroidx/camera/core/t3;->d0(Landroidx/camera/core/impl/f3;Landroidx/camera/core/impl/f3;)V

    .line 343
    goto :goto_6

    .line 344
    :cond_8
    move/from16 p3, v2

    .line 346
    iget-object v2, v1, Landroidx/camera/core/internal/CameraUseCaseAdapter;->a:Landroidx/camera/core/impl/i0;

    .line 348
    iget-object v10, v8, Landroidx/camera/core/internal/CameraUseCaseAdapter$b;->a:Landroidx/camera/core/impl/s3;

    .line 350
    iget-object v8, v8, Landroidx/camera/core/internal/CameraUseCaseAdapter$b;->b:Landroidx/camera/core/impl/s3;

    .line 352
    const/4 v13, 0x0

    .line 353
    invoke-virtual {v5, v2, v13, v10, v8}, Landroidx/camera/core/t3;->b(Landroidx/camera/core/impl/i0;Landroidx/camera/core/impl/i0;Landroidx/camera/core/impl/s3;Landroidx/camera/core/impl/s3;)V

    .line 356
    move-object v2, v15

    .line 357
    check-cast v2, Ljava/util/HashMap;

    .line 359
    invoke-virtual {v2, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 362
    move-result-object v2

    .line 363
    check-cast v2, Landroidx/camera/core/impl/f3;

    .line 365
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 368
    invoke-virtual {v5, v2, v13}, Landroidx/camera/core/t3;->d0(Landroidx/camera/core/impl/f3;Landroidx/camera/core/impl/f3;)V

    .line 371
    :goto_6
    move/from16 v2, p3

    .line 373
    goto :goto_5

    .line 374
    :cond_9
    iget-boolean v2, v1, Landroidx/camera/core/internal/CameraUseCaseAdapter;->m:Z

    .line 376
    if-eqz v2, :cond_a

    .line 378
    iget-object v2, v1, Landroidx/camera/core/internal/CameraUseCaseAdapter;->a:Landroidx/camera/core/impl/i0;

    .line 380
    invoke-interface {v2, v4}, Landroidx/camera/core/impl/i0;->o(Ljava/util/Collection;)V

    .line 383
    iget-object v2, v1, Landroidx/camera/core/internal/CameraUseCaseAdapter;->b:Landroidx/camera/core/impl/i0;

    .line 385
    if-eqz v2, :cond_a

    .line 387
    invoke-interface {v2, v4}, Landroidx/camera/core/impl/i0;->o(Ljava/util/Collection;)V

    .line 390
    :cond_a
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 393
    move-result v2

    .line 394
    const/4 v3, 0x0

    .line 395
    :goto_7
    if-ge v3, v2, :cond_b

    .line 397
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 400
    move-result-object v5

    .line 401
    add-int/lit8 v3, v3, 0x1

    .line 403
    check-cast v5, Landroidx/camera/core/t3;

    .line 405
    invoke-virtual {v5}, Landroidx/camera/core/t3;->K()V

    .line 408
    goto :goto_7

    .line 409
    :cond_b
    iget-object v2, v1, Landroidx/camera/core/internal/CameraUseCaseAdapter;->f:Ljava/util/List;

    .line 411
    invoke-interface {v2}, Ljava/util/List;->clear()V

    .line 414
    iget-object v2, v1, Landroidx/camera/core/internal/CameraUseCaseAdapter;->f:Ljava/util/List;

    .line 416
    invoke-interface {v2, v7}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 419
    iget-object v2, v1, Landroidx/camera/core/internal/CameraUseCaseAdapter;->g:Ljava/util/List;

    .line 421
    invoke-interface {v2}, Ljava/util/List;->clear()V

    .line 424
    iget-object v2, v1, Landroidx/camera/core/internal/CameraUseCaseAdapter;->g:Ljava/util/List;

    .line 426
    invoke-interface {v2, v12}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 429
    iput-object v11, v1, Landroidx/camera/core/internal/CameraUseCaseAdapter;->o:Landroidx/camera/core/t3;

    .line 431
    iput-object v0, v1, Landroidx/camera/core/internal/CameraUseCaseAdapter;->p:Landroidx/camera/core/streamsharing/f;

    .line 433
    monitor-exit v9

    .line 434
    return-void

    .line 435
    :goto_8
    if-nez p2, :cond_c

    .line 437
    invoke-direct {v1}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->O()Z

    .line 440
    move-result v2

    .line 441
    if-nez v2, :cond_c

    .line 443
    iget-object v2, v1, Landroidx/camera/core/internal/CameraUseCaseAdapter;->h:Lo/a;

    .line 445
    invoke-interface {v2}, Lo/a;->e()I

    .line 448
    move-result v2

    .line 449
    const/4 v3, 0x2

    .line 450
    if-eq v2, v3, :cond_c

    .line 452
    invoke-virtual {v1, v7, v10, v8}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->j0(Ljava/util/Collection;ZZ)V

    .line 455
    monitor-exit v9

    .line 456
    return-void

    .line 457
    :cond_c
    throw v0

    .line 458
    :goto_9
    monitor-exit v9
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 459
    throw v0
.end method

.method public n(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->a:Landroidx/camera/core/impl/i0;

    .line 3
    invoke-interface {v0, p1}, Landroidx/camera/core/impl/i0;->n(Z)V

    .line 6
    return-void
.end method

.method public q(Ljava/util/Collection;)V
    .locals 5
    .param p1    # Ljava/util/Collection;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "Landroidx/camera/core/t3;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/camera/core/internal/CameraUseCaseAdapter$CameraException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->l:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->a:Landroidx/camera/core/impl/i0;

    .line 6
    iget-object v2, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->k:Landroidx/camera/core/impl/x;

    .line 8
    invoke-interface {v1, v2}, Landroidx/camera/core/impl/i0;->i(Landroidx/camera/core/impl/x;)V

    .line 11
    iget-object v1, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->b:Landroidx/camera/core/impl/i0;

    .line 13
    if-eqz v1, :cond_0

    .line 15
    iget-object v2, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->k:Landroidx/camera/core/impl/x;

    .line 17
    invoke-interface {v1, v2}, Landroidx/camera/core/impl/i0;->i(Landroidx/camera/core/impl/x;)V

    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    goto :goto_2

    .line 23
    :cond_0
    :goto_0
    new-instance v1, Ljava/util/LinkedHashSet;

    .line 25
    iget-object v2, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->f:Ljava/util/List;

    .line 27
    invoke-direct {v1, v2}, Ljava/util/LinkedHashSet;-><init>(Ljava/util/Collection;)V

    .line 30
    invoke-interface {v1, p1}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    :try_start_1
    iget-object p1, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->b:Landroidx/camera/core/impl/i0;

    .line 35
    const/4 v2, 0x0

    .line 36
    const/4 v3, 0x1

    .line 37
    if-eqz p1, :cond_1

    .line 39
    move v4, v3

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    move v4, v2

    .line 42
    :goto_1
    if-eqz p1, :cond_2

    .line 44
    move v2, v3

    .line 45
    :cond_2
    invoke-virtual {p0, v1, v4, v2}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->j0(Ljava/util/Collection;ZZ)V
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 48
    :try_start_2
    monitor-exit v0

    .line 49
    return-void

    .line 50
    :catch_0
    move-exception p1

    .line 51
    new-instance v1, Landroidx/camera/core/internal/CameraUseCaseAdapter$CameraException;

    .line 53
    invoke-direct {v1, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/Throwable;)V

    .line 56
    throw v1

    .line 57
    :goto_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 58
    throw p1
.end method

.method public t()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->l:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-boolean v1, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->m:Z

    .line 6
    if-nez v1, :cond_3

    .line 8
    iget-object v1, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->g:Ljava/util/List;

    .line 10
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 13
    move-result v1

    .line 14
    if-nez v1, :cond_0

    .line 16
    iget-object v1, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->a:Landroidx/camera/core/impl/i0;

    .line 18
    iget-object v2, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->k:Landroidx/camera/core/impl/x;

    .line 20
    invoke-interface {v1, v2}, Landroidx/camera/core/impl/i0;->i(Landroidx/camera/core/impl/x;)V

    .line 23
    iget-object v1, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->b:Landroidx/camera/core/impl/i0;

    .line 25
    if-eqz v1, :cond_0

    .line 27
    iget-object v2, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->k:Landroidx/camera/core/impl/x;

    .line 29
    invoke-interface {v1, v2}, Landroidx/camera/core/impl/i0;->i(Landroidx/camera/core/impl/x;)V

    .line 32
    goto :goto_0

    .line 33
    :catchall_0
    move-exception v1

    .line 34
    goto :goto_2

    .line 35
    :cond_0
    :goto_0
    iget-object v1, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->a:Landroidx/camera/core/impl/i0;

    .line 37
    iget-object v2, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->g:Ljava/util/List;

    .line 39
    invoke-interface {v1, v2}, Landroidx/camera/core/impl/i0;->o(Ljava/util/Collection;)V

    .line 42
    iget-object v1, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->b:Landroidx/camera/core/impl/i0;

    .line 44
    if-eqz v1, :cond_1

    .line 46
    iget-object v2, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->g:Ljava/util/List;

    .line 48
    invoke-interface {v1, v2}, Landroidx/camera/core/impl/i0;->o(Ljava/util/Collection;)V

    .line 51
    :cond_1
    invoke-direct {p0}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->d0()V

    .line 54
    iget-object v1, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->g:Ljava/util/List;

    .line 56
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 59
    move-result-object v1

    .line 60
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 63
    move-result v2

    .line 64
    if-eqz v2, :cond_2

    .line 66
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 69
    move-result-object v2

    .line 70
    check-cast v2, Landroidx/camera/core/t3;

    .line 72
    invoke-virtual {v2}, Landroidx/camera/core/t3;->K()V

    .line 75
    goto :goto_1

    .line 76
    :cond_2
    const/4 v1, 0x1

    .line 77
    iput-boolean v1, p0, Landroidx/camera/core/internal/CameraUseCaseAdapter;->m:Z

    .line 79
    :cond_3
    monitor-exit v0

    .line 80
    return-void

    .line 81
    :goto_2
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 82
    throw v1
.end method
