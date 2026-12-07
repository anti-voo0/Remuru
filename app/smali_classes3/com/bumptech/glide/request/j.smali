.class public final Lcom/bumptech/glide/request/j;
.super Ljava/lang/Object;
.source "SingleRequest.java"

# interfaces
.implements Lcom/bumptech/glide/request/d;
.implements Lcom/bumptech/glide/request/target/o;
.implements Lcom/bumptech/glide/request/i;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/bumptech/glide/request/j$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/bumptech/glide/request/d;",
        "Lcom/bumptech/glide/request/target/o;",
        "Lcom/bumptech/glide/request/i;"
    }
.end annotation


# static fields
.field private static final D:Ljava/lang/String;

.field private static final E:Ljava/lang/String;

.field private static final F:Z


# instance fields
.field private A:I
    .annotation build Landroidx/annotation/b0;
        value = "requestLock"
    .end annotation
.end field

.field private B:Z
    .annotation build Landroidx/annotation/b0;
        value = "requestLock"
    .end annotation
.end field

.field private C:Ljava/lang/RuntimeException;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final a:Ljava/lang/String;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final b:Lcom/bumptech/glide/util/pool/c;

.field private final c:Ljava/lang/Object;

.field private final d:Lcom/bumptech/glide/request/g;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/bumptech/glide/request/g<",
            "TR;>;"
        }
    .end annotation
.end field

.field private final e:Lcom/bumptech/glide/request/e;

.field private final f:Landroid/content/Context;

.field private final g:Lcom/bumptech/glide/d;

.field private final h:Ljava/lang/Object;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final i:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "TR;>;"
        }
    .end annotation
.end field

.field private final j:Lcom/bumptech/glide/request/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/bumptech/glide/request/a<",
            "*>;"
        }
    .end annotation
.end field

.field private final k:I

.field private final l:I

.field private final m:Lcom/bumptech/glide/h;

.field private final n:Lcom/bumptech/glide/request/target/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/bumptech/glide/request/target/p<",
            "TR;>;"
        }
    .end annotation
.end field

.field private final o:Ljava/util/List;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/bumptech/glide/request/g<",
            "TR;>;>;"
        }
    .end annotation
.end field

.field private final p:Lcom/bumptech/glide/request/transition/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/bumptech/glide/request/transition/g<",
            "-TR;>;"
        }
    .end annotation
.end field

.field private final q:Ljava/util/concurrent/Executor;

.field private r:Lcom/bumptech/glide/load/engine/u;
    .annotation build Landroidx/annotation/b0;
        value = "requestLock"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/bumptech/glide/load/engine/u<",
            "TR;>;"
        }
    .end annotation
.end field

.field private s:Lcom/bumptech/glide/load/engine/k$d;
    .annotation build Landroidx/annotation/b0;
        value = "requestLock"
    .end annotation
.end field

.field private t:J
    .annotation build Landroidx/annotation/b0;
        value = "requestLock"
    .end annotation
.end field

.field private volatile u:Lcom/bumptech/glide/load/engine/k;

.field private v:Lcom/bumptech/glide/request/j$a;
    .annotation build Landroidx/annotation/b0;
        value = "requestLock"
    .end annotation
.end field

.field private w:Landroid/graphics/drawable/Drawable;
    .annotation build Landroidx/annotation/b0;
        value = "requestLock"
    .end annotation

    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private x:Landroid/graphics/drawable/Drawable;
    .annotation build Landroidx/annotation/b0;
        value = "requestLock"
    .end annotation

    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private y:Landroid/graphics/drawable/Drawable;
    .annotation build Landroidx/annotation/b0;
        value = "requestLock"
    .end annotation

    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private z:I
    .annotation build Landroidx/annotation/b0;
        value = "requestLock"
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    const-string v0, "Request"

    sput-object v0, Lcom/bumptech/glide/request/j;->D:Ljava/lang/String;

    const-string v0, "Glide"

    sput-object v0, Lcom/bumptech/glide/request/j;->E:Ljava/lang/String;

    .line 1
    const-string v0, "Request"

    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 7
    move-result v0

    .line 8
    sput-boolean v0, Lcom/bumptech/glide/request/j;->F:Z

    .line 10
    return-void
.end method

.method private constructor <init>(Landroid/content/Context;Lcom/bumptech/glide/d;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Class;Lcom/bumptech/glide/request/a;IILcom/bumptech/glide/h;Lcom/bumptech/glide/request/target/p;Lcom/bumptech/glide/request/g;Ljava/util/List;Lcom/bumptech/glide/request/e;Lcom/bumptech/glide/load/engine/k;Lcom/bumptech/glide/request/transition/g;Ljava/util/concurrent/Executor;)V
    .locals 1
    .param p3    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p4    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p11    # Lcom/bumptech/glide/request/g;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p12    # Ljava/util/List;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/bumptech/glide/d;",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "Ljava/lang/Class<",
            "TR;>;",
            "Lcom/bumptech/glide/request/a<",
            "*>;II",
            "Lcom/bumptech/glide/h;",
            "Lcom/bumptech/glide/request/target/p<",
            "TR;>;",
            "Lcom/bumptech/glide/request/g<",
            "TR;>;",
            "Ljava/util/List<",
            "Lcom/bumptech/glide/request/g<",
            "TR;>;>;",
            "Lcom/bumptech/glide/request/e;",
            "Lcom/bumptech/glide/load/engine/k;",
            "Lcom/bumptech/glide/request/transition/g<",
            "-TR;>;",
            "Ljava/util/concurrent/Executor;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    sget-boolean v0, Lcom/bumptech/glide/request/j;->F:Z

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 11
    move-result v0

    .line 12
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 15
    move-result-object v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    iput-object v0, p0, Lcom/bumptech/glide/request/j;->a:Ljava/lang/String;

    .line 20
    invoke-static {}, Lcom/bumptech/glide/util/pool/c;->a()Lcom/bumptech/glide/util/pool/c;

    .line 23
    move-result-object v0

    .line 24
    iput-object v0, p0, Lcom/bumptech/glide/request/j;->b:Lcom/bumptech/glide/util/pool/c;

    .line 26
    iput-object p3, p0, Lcom/bumptech/glide/request/j;->c:Ljava/lang/Object;

    .line 28
    iput-object p1, p0, Lcom/bumptech/glide/request/j;->f:Landroid/content/Context;

    .line 30
    iput-object p2, p0, Lcom/bumptech/glide/request/j;->g:Lcom/bumptech/glide/d;

    .line 32
    iput-object p4, p0, Lcom/bumptech/glide/request/j;->h:Ljava/lang/Object;

    .line 34
    iput-object p5, p0, Lcom/bumptech/glide/request/j;->i:Ljava/lang/Class;

    .line 36
    iput-object p6, p0, Lcom/bumptech/glide/request/j;->j:Lcom/bumptech/glide/request/a;

    .line 38
    iput p7, p0, Lcom/bumptech/glide/request/j;->k:I

    .line 40
    iput p8, p0, Lcom/bumptech/glide/request/j;->l:I

    .line 42
    iput-object p9, p0, Lcom/bumptech/glide/request/j;->m:Lcom/bumptech/glide/h;

    .line 44
    iput-object p10, p0, Lcom/bumptech/glide/request/j;->n:Lcom/bumptech/glide/request/target/p;

    .line 46
    iput-object p11, p0, Lcom/bumptech/glide/request/j;->d:Lcom/bumptech/glide/request/g;

    .line 48
    iput-object p12, p0, Lcom/bumptech/glide/request/j;->o:Ljava/util/List;

    .line 50
    iput-object p13, p0, Lcom/bumptech/glide/request/j;->e:Lcom/bumptech/glide/request/e;

    .line 52
    iput-object p14, p0, Lcom/bumptech/glide/request/j;->u:Lcom/bumptech/glide/load/engine/k;

    .line 54
    move-object/from16 p1, p15

    .line 56
    iput-object p1, p0, Lcom/bumptech/glide/request/j;->p:Lcom/bumptech/glide/request/transition/g;

    .line 58
    move-object/from16 p1, p16

    .line 60
    iput-object p1, p0, Lcom/bumptech/glide/request/j;->q:Ljava/util/concurrent/Executor;

    .line 62
    sget-object p1, Lcom/bumptech/glide/request/j$a;->PENDING:Lcom/bumptech/glide/request/j$a;

    .line 64
    iput-object p1, p0, Lcom/bumptech/glide/request/j;->v:Lcom/bumptech/glide/request/j$a;

    .line 66
    iget-object p1, p0, Lcom/bumptech/glide/request/j;->C:Ljava/lang/RuntimeException;

    .line 68
    if-nez p1, :cond_1

    .line 70
    invoke-virtual {p2}, Lcom/bumptech/glide/d;->i()Z

    .line 73
    move-result p1

    .line 74
    if-eqz p1, :cond_1

    .line 76
    new-instance p1, Ljava/lang/RuntimeException;

    .line 78
    const-string p2, "Glide request origin trace"

    .line 80
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 83
    iput-object p1, p0, Lcom/bumptech/glide/request/j;->C:Ljava/lang/RuntimeException;

    .line 85
    :cond_1
    return-void
.end method

.method private A()V
    .locals 2
    .annotation build Landroidx/annotation/b0;
        value = "requestLock"
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/bumptech/glide/request/j;->l()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/bumptech/glide/request/j;->h:Ljava/lang/Object;

    .line 10
    if-nez v0, :cond_1

    .line 12
    invoke-direct {p0}, Lcom/bumptech/glide/request/j;->p()Landroid/graphics/drawable/Drawable;

    .line 15
    move-result-object v0

    .line 16
    goto :goto_0

    .line 17
    :cond_1
    const/4 v0, 0x0

    .line 18
    :goto_0
    if-nez v0, :cond_2

    .line 20
    invoke-direct {p0}, Lcom/bumptech/glide/request/j;->o()Landroid/graphics/drawable/Drawable;

    .line 23
    move-result-object v0

    .line 24
    :cond_2
    if-nez v0, :cond_3

    .line 26
    invoke-direct {p0}, Lcom/bumptech/glide/request/j;->q()Landroid/graphics/drawable/Drawable;

    .line 29
    move-result-object v0

    .line 30
    :cond_3
    iget-object v1, p0, Lcom/bumptech/glide/request/j;->n:Lcom/bumptech/glide/request/target/p;

    .line 32
    invoke-interface {v1, v0}, Lcom/bumptech/glide/request/target/p;->onLoadFailed(Landroid/graphics/drawable/Drawable;)V

    .line 35
    return-void
.end method

.method private j()V
    .locals 2
    .annotation build Landroidx/annotation/b0;
        value = "requestLock"
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/bumptech/glide/request/j;->B:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 8
    const-string v1, "You can\'t start or clear loads in RequestListener or Target callbacks. If you\'re trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead."

    .line 10
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 13
    throw v0
.end method

.method private k()Z
    .locals 1
    .annotation build Landroidx/annotation/b0;
        value = "requestLock"
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/request/j;->e:Lcom/bumptech/glide/request/e;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-interface {v0, p0}, Lcom/bumptech/glide/request/e;->j(Lcom/bumptech/glide/request/d;)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return v0

    .line 14
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 15
    return v0
.end method

.method private l()Z
    .locals 1
    .annotation build Landroidx/annotation/b0;
        value = "requestLock"
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/request/j;->e:Lcom/bumptech/glide/request/e;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-interface {v0, p0}, Lcom/bumptech/glide/request/e;->d(Lcom/bumptech/glide/request/d;)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return v0

    .line 14
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 15
    return v0
.end method

.method private m()Z
    .locals 1
    .annotation build Landroidx/annotation/b0;
        value = "requestLock"
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/request/j;->e:Lcom/bumptech/glide/request/e;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-interface {v0, p0}, Lcom/bumptech/glide/request/e;->e(Lcom/bumptech/glide/request/d;)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return v0

    .line 14
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 15
    return v0
.end method

.method private n()V
    .locals 1
    .annotation build Landroidx/annotation/b0;
        value = "requestLock"
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/bumptech/glide/request/j;->j()V

    .line 4
    iget-object v0, p0, Lcom/bumptech/glide/request/j;->b:Lcom/bumptech/glide/util/pool/c;

    .line 6
    invoke-virtual {v0}, Lcom/bumptech/glide/util/pool/c;->c()V

    .line 9
    iget-object v0, p0, Lcom/bumptech/glide/request/j;->n:Lcom/bumptech/glide/request/target/p;

    .line 11
    invoke-interface {v0, p0}, Lcom/bumptech/glide/request/target/p;->removeCallback(Lcom/bumptech/glide/request/target/o;)V

    .line 14
    iget-object v0, p0, Lcom/bumptech/glide/request/j;->s:Lcom/bumptech/glide/load/engine/k$d;

    .line 16
    if-eqz v0, :cond_0

    .line 18
    invoke-virtual {v0}, Lcom/bumptech/glide/load/engine/k$d;->a()V

    .line 21
    const/4 v0, 0x0

    .line 22
    iput-object v0, p0, Lcom/bumptech/glide/request/j;->s:Lcom/bumptech/glide/load/engine/k$d;

    .line 24
    :cond_0
    return-void
.end method

.method private o()Landroid/graphics/drawable/Drawable;
    .locals 1
    .annotation build Landroidx/annotation/b0;
        value = "requestLock"
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/request/j;->w:Landroid/graphics/drawable/Drawable;

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Lcom/bumptech/glide/request/j;->j:Lcom/bumptech/glide/request/a;

    .line 7
    invoke-virtual {v0}, Lcom/bumptech/glide/request/a;->H()Landroid/graphics/drawable/Drawable;

    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/bumptech/glide/request/j;->w:Landroid/graphics/drawable/Drawable;

    .line 13
    if-nez v0, :cond_0

    .line 15
    iget-object v0, p0, Lcom/bumptech/glide/request/j;->j:Lcom/bumptech/glide/request/a;

    .line 17
    invoke-virtual {v0}, Lcom/bumptech/glide/request/a;->G()I

    .line 20
    move-result v0

    .line 21
    if-lez v0, :cond_0

    .line 23
    iget-object v0, p0, Lcom/bumptech/glide/request/j;->j:Lcom/bumptech/glide/request/a;

    .line 25
    invoke-virtual {v0}, Lcom/bumptech/glide/request/a;->G()I

    .line 28
    move-result v0

    .line 29
    invoke-direct {p0, v0}, Lcom/bumptech/glide/request/j;->s(I)Landroid/graphics/drawable/Drawable;

    .line 32
    move-result-object v0

    .line 33
    iput-object v0, p0, Lcom/bumptech/glide/request/j;->w:Landroid/graphics/drawable/Drawable;

    .line 35
    :cond_0
    iget-object v0, p0, Lcom/bumptech/glide/request/j;->w:Landroid/graphics/drawable/Drawable;

    .line 37
    return-object v0
.end method

.method private p()Landroid/graphics/drawable/Drawable;
    .locals 1
    .annotation build Landroidx/annotation/b0;
        value = "requestLock"
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/request/j;->y:Landroid/graphics/drawable/Drawable;

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Lcom/bumptech/glide/request/j;->j:Lcom/bumptech/glide/request/a;

    .line 7
    invoke-virtual {v0}, Lcom/bumptech/glide/request/a;->J()Landroid/graphics/drawable/Drawable;

    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/bumptech/glide/request/j;->y:Landroid/graphics/drawable/Drawable;

    .line 13
    if-nez v0, :cond_0

    .line 15
    iget-object v0, p0, Lcom/bumptech/glide/request/j;->j:Lcom/bumptech/glide/request/a;

    .line 17
    invoke-virtual {v0}, Lcom/bumptech/glide/request/a;->K()I

    .line 20
    move-result v0

    .line 21
    if-lez v0, :cond_0

    .line 23
    iget-object v0, p0, Lcom/bumptech/glide/request/j;->j:Lcom/bumptech/glide/request/a;

    .line 25
    invoke-virtual {v0}, Lcom/bumptech/glide/request/a;->K()I

    .line 28
    move-result v0

    .line 29
    invoke-direct {p0, v0}, Lcom/bumptech/glide/request/j;->s(I)Landroid/graphics/drawable/Drawable;

    .line 32
    move-result-object v0

    .line 33
    iput-object v0, p0, Lcom/bumptech/glide/request/j;->y:Landroid/graphics/drawable/Drawable;

    .line 35
    :cond_0
    iget-object v0, p0, Lcom/bumptech/glide/request/j;->y:Landroid/graphics/drawable/Drawable;

    .line 37
    return-object v0
.end method

.method private q()Landroid/graphics/drawable/Drawable;
    .locals 1
    .annotation build Landroidx/annotation/b0;
        value = "requestLock"
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/request/j;->x:Landroid/graphics/drawable/Drawable;

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Lcom/bumptech/glide/request/j;->j:Lcom/bumptech/glide/request/a;

    .line 7
    invoke-virtual {v0}, Lcom/bumptech/glide/request/a;->P()Landroid/graphics/drawable/Drawable;

    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/bumptech/glide/request/j;->x:Landroid/graphics/drawable/Drawable;

    .line 13
    if-nez v0, :cond_0

    .line 15
    iget-object v0, p0, Lcom/bumptech/glide/request/j;->j:Lcom/bumptech/glide/request/a;

    .line 17
    invoke-virtual {v0}, Lcom/bumptech/glide/request/a;->Q()I

    .line 20
    move-result v0

    .line 21
    if-lez v0, :cond_0

    .line 23
    iget-object v0, p0, Lcom/bumptech/glide/request/j;->j:Lcom/bumptech/glide/request/a;

    .line 25
    invoke-virtual {v0}, Lcom/bumptech/glide/request/a;->Q()I

    .line 28
    move-result v0

    .line 29
    invoke-direct {p0, v0}, Lcom/bumptech/glide/request/j;->s(I)Landroid/graphics/drawable/Drawable;

    .line 32
    move-result-object v0

    .line 33
    iput-object v0, p0, Lcom/bumptech/glide/request/j;->x:Landroid/graphics/drawable/Drawable;

    .line 35
    :cond_0
    iget-object v0, p0, Lcom/bumptech/glide/request/j;->x:Landroid/graphics/drawable/Drawable;

    .line 37
    return-object v0
.end method

.method private r()Z
    .locals 1
    .annotation build Landroidx/annotation/b0;
        value = "requestLock"
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/request/j;->e:Lcom/bumptech/glide/request/e;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-interface {v0}, Lcom/bumptech/glide/request/e;->getRoot()Lcom/bumptech/glide/request/e;

    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/bumptech/glide/request/e;->a()Z

    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    return v0

    .line 18
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 19
    return v0
.end method

.method private s(I)Landroid/graphics/drawable/Drawable;
    .locals 2
    .param p1    # I
        .annotation build Landroidx/annotation/v;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/b0;
        value = "requestLock"
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/request/j;->j:Lcom/bumptech/glide/request/a;

    .line 3
    invoke-virtual {v0}, Lcom/bumptech/glide/request/a;->V()Landroid/content/res/Resources$Theme;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Lcom/bumptech/glide/request/j;->j:Lcom/bumptech/glide/request/a;

    .line 11
    invoke-virtual {v0}, Lcom/bumptech/glide/request/a;->V()Landroid/content/res/Resources$Theme;

    .line 14
    move-result-object v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/bumptech/glide/request/j;->f:Landroid/content/Context;

    .line 18
    invoke-virtual {v0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 21
    move-result-object v0

    .line 22
    :goto_0
    iget-object v1, p0, Lcom/bumptech/glide/request/j;->g:Lcom/bumptech/glide/d;

    .line 24
    invoke-static {v1, p1, v0}, Lcom/bumptech/glide/load/resource/drawable/a;->a(Landroid/content/Context;ILandroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable;

    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method private t(Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private static u(IF)I
    .locals 1

    .prologue
    .line 1
    const/high16 v0, -0x80000000

    .line 3
    if-ne p0, v0, :cond_0

    .line 5
    return p0

    .line 6
    :cond_0
    int-to-float p0, p0

    .line 7
    mul-float/2addr p1, p0

    .line 8
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 11
    move-result p0

    .line 12
    return p0
.end method

.method private v()V
    .locals 1
    .annotation build Landroidx/annotation/b0;
        value = "requestLock"
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/request/j;->e:Lcom/bumptech/glide/request/e;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0, p0}, Lcom/bumptech/glide/request/e;->h(Lcom/bumptech/glide/request/d;)V

    .line 8
    :cond_0
    return-void
.end method

.method private w()V
    .locals 1
    .annotation build Landroidx/annotation/b0;
        value = "requestLock"
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/request/j;->e:Lcom/bumptech/glide/request/e;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0, p0}, Lcom/bumptech/glide/request/e;->c(Lcom/bumptech/glide/request/d;)V

    .line 8
    :cond_0
    return-void
.end method

.method public static x(Landroid/content/Context;Lcom/bumptech/glide/d;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Class;Lcom/bumptech/glide/request/a;IILcom/bumptech/glide/h;Lcom/bumptech/glide/request/target/p;Lcom/bumptech/glide/request/g;Ljava/util/List;Lcom/bumptech/glide/request/e;Lcom/bumptech/glide/load/engine/k;Lcom/bumptech/glide/request/transition/g;Ljava/util/concurrent/Executor;)Lcom/bumptech/glide/request/j;
    .locals 17
    .param p11    # Ljava/util/List;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Landroid/content/Context;",
            "Lcom/bumptech/glide/d;",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "Ljava/lang/Class<",
            "TR;>;",
            "Lcom/bumptech/glide/request/a<",
            "*>;II",
            "Lcom/bumptech/glide/h;",
            "Lcom/bumptech/glide/request/target/p<",
            "TR;>;",
            "Lcom/bumptech/glide/request/g<",
            "TR;>;",
            "Ljava/util/List<",
            "Lcom/bumptech/glide/request/g<",
            "TR;>;>;",
            "Lcom/bumptech/glide/request/e;",
            "Lcom/bumptech/glide/load/engine/k;",
            "Lcom/bumptech/glide/request/transition/g<",
            "-TR;>;",
            "Ljava/util/concurrent/Executor;",
            ")",
            "Lcom/bumptech/glide/request/j<",
            "TR;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/bumptech/glide/request/j;

    .line 3
    move-object/from16 v1, p0

    .line 5
    move-object/from16 v2, p1

    .line 7
    move-object/from16 v3, p2

    .line 9
    move-object/from16 v4, p3

    .line 11
    move-object/from16 v5, p4

    .line 13
    move-object/from16 v6, p5

    .line 15
    move/from16 v7, p6

    .line 17
    move/from16 v8, p7

    .line 19
    move-object/from16 v9, p8

    .line 21
    move-object/from16 v10, p9

    .line 23
    move-object/from16 v11, p10

    .line 25
    move-object/from16 v12, p11

    .line 27
    move-object/from16 v13, p12

    .line 29
    move-object/from16 v14, p13

    .line 31
    move-object/from16 v15, p14

    .line 33
    move-object/from16 v16, p15

    .line 35
    invoke-direct/range {v0 .. v16}, Lcom/bumptech/glide/request/j;-><init>(Landroid/content/Context;Lcom/bumptech/glide/d;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Class;Lcom/bumptech/glide/request/a;IILcom/bumptech/glide/h;Lcom/bumptech/glide/request/target/p;Lcom/bumptech/glide/request/g;Ljava/util/List;Lcom/bumptech/glide/request/e;Lcom/bumptech/glide/load/engine/k;Lcom/bumptech/glide/request/transition/g;Ljava/util/concurrent/Executor;)V

    .line 38
    return-object v0
.end method

.method private y(Lcom/bumptech/glide/load/engine/GlideException;I)V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/request/j;->b:Lcom/bumptech/glide/util/pool/c;

    .line 3
    invoke-virtual {v0}, Lcom/bumptech/glide/util/pool/c;->c()V

    .line 6
    iget-object v0, p0, Lcom/bumptech/glide/request/j;->c:Ljava/lang/Object;

    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    iget-object v1, p0, Lcom/bumptech/glide/request/j;->C:Ljava/lang/RuntimeException;

    .line 11
    invoke-virtual {p1, v1}, Lcom/bumptech/glide/load/engine/GlideException;->l(Ljava/lang/Exception;)V

    .line 14
    iget-object v1, p0, Lcom/bumptech/glide/request/j;->g:Lcom/bumptech/glide/d;

    .line 16
    invoke-virtual {v1}, Lcom/bumptech/glide/d;->g()I

    .line 19
    move-result v1

    .line 20
    if-gt v1, p2, :cond_0

    .line 22
    iget-object p2, p0, Lcom/bumptech/glide/request/j;->h:Ljava/lang/Object;

    .line 24
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 27
    const/4 p2, 0x4

    .line 28
    if-gt v1, p2, :cond_0

    .line 30
    const-string p2, "Glide"

    .line 32
    invoke-virtual {p1, p2}, Lcom/bumptech/glide/load/engine/GlideException;->h(Ljava/lang/String;)V

    .line 35
    goto :goto_0

    .line 36
    :catchall_0
    move-exception p1

    .line 37
    goto :goto_3

    .line 38
    :cond_0
    :goto_0
    const/4 p2, 0x0

    .line 39
    iput-object p2, p0, Lcom/bumptech/glide/request/j;->s:Lcom/bumptech/glide/load/engine/k$d;

    .line 41
    sget-object p2, Lcom/bumptech/glide/request/j$a;->FAILED:Lcom/bumptech/glide/request/j$a;

    .line 43
    iput-object p2, p0, Lcom/bumptech/glide/request/j;->v:Lcom/bumptech/glide/request/j$a;

    .line 45
    const/4 p2, 0x1

    .line 46
    iput-boolean p2, p0, Lcom/bumptech/glide/request/j;->B:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    const/4 p2, 0x0

    .line 49
    :try_start_1
    iget-object v1, p0, Lcom/bumptech/glide/request/j;->o:Ljava/util/List;

    .line 51
    if-eqz v1, :cond_1

    .line 53
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 56
    move-result-object v1

    .line 57
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 60
    move-result v2

    .line 61
    if-eqz v2, :cond_1

    .line 63
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 66
    move-result-object v2

    .line 67
    check-cast v2, Lcom/bumptech/glide/request/g;

    .line 69
    iget-object v3, p0, Lcom/bumptech/glide/request/j;->h:Ljava/lang/Object;

    .line 71
    iget-object v4, p0, Lcom/bumptech/glide/request/j;->n:Lcom/bumptech/glide/request/target/p;

    .line 73
    invoke-direct {p0}, Lcom/bumptech/glide/request/j;->r()Z

    .line 76
    move-result v5

    .line 77
    invoke-interface {v2, p1, v3, v4, v5}, Lcom/bumptech/glide/request/g;->a(Lcom/bumptech/glide/load/engine/GlideException;Ljava/lang/Object;Lcom/bumptech/glide/request/target/p;Z)Z

    .line 80
    goto :goto_1

    .line 81
    :catchall_1
    move-exception p1

    .line 82
    goto :goto_2

    .line 83
    :cond_1
    iget-object v1, p0, Lcom/bumptech/glide/request/j;->d:Lcom/bumptech/glide/request/g;

    .line 85
    if-eqz v1, :cond_2

    .line 87
    iget-object v2, p0, Lcom/bumptech/glide/request/j;->h:Ljava/lang/Object;

    .line 89
    iget-object v3, p0, Lcom/bumptech/glide/request/j;->n:Lcom/bumptech/glide/request/target/p;

    .line 91
    invoke-direct {p0}, Lcom/bumptech/glide/request/j;->r()Z

    .line 94
    move-result v4

    .line 95
    invoke-interface {v1, p1, v2, v3, v4}, Lcom/bumptech/glide/request/g;->a(Lcom/bumptech/glide/load/engine/GlideException;Ljava/lang/Object;Lcom/bumptech/glide/request/target/p;Z)Z

    .line 98
    :cond_2
    invoke-direct {p0}, Lcom/bumptech/glide/request/j;->A()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 101
    :try_start_2
    iput-boolean p2, p0, Lcom/bumptech/glide/request/j;->B:Z

    .line 103
    invoke-direct {p0}, Lcom/bumptech/glide/request/j;->v()V

    .line 106
    monitor-exit v0

    .line 107
    return-void

    .line 108
    :goto_2
    iput-boolean p2, p0, Lcom/bumptech/glide/request/j;->B:Z

    .line 110
    throw p1

    .line 111
    :goto_3
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 112
    throw p1
.end method

.method private z(Lcom/bumptech/glide/load/engine/u;Ljava/lang/Object;Lcom/bumptech/glide/load/a;)V
    .locals 7
    .annotation build Landroidx/annotation/b0;
        value = "requestLock"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/bumptech/glide/load/engine/u<",
            "TR;>;TR;",
            "Lcom/bumptech/glide/load/a;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/bumptech/glide/request/j;->r()Z

    .line 4
    move-result v5

    .line 5
    sget-object v0, Lcom/bumptech/glide/request/j$a;->COMPLETE:Lcom/bumptech/glide/request/j$a;

    .line 7
    iput-object v0, p0, Lcom/bumptech/glide/request/j;->v:Lcom/bumptech/glide/request/j$a;

    .line 9
    iput-object p1, p0, Lcom/bumptech/glide/request/j;->r:Lcom/bumptech/glide/load/engine/u;

    .line 11
    iget-object p1, p0, Lcom/bumptech/glide/request/j;->g:Lcom/bumptech/glide/d;

    .line 13
    invoke-virtual {p1}, Lcom/bumptech/glide/d;->g()I

    .line 16
    move-result p1

    .line 17
    const/4 v0, 0x3

    .line 18
    if-gt p1, v0, :cond_0

    .line 20
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    invoke-static {p3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 26
    iget-object p1, p0, Lcom/bumptech/glide/request/j;->h:Ljava/lang/Object;

    .line 28
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 31
    iget-wide v0, p0, Lcom/bumptech/glide/request/j;->t:J

    .line 33
    invoke-static {v0, v1}, Lcom/bumptech/glide/util/g;->a(J)D

    .line 36
    :cond_0
    const/4 p1, 0x1

    .line 37
    iput-boolean p1, p0, Lcom/bumptech/glide/request/j;->B:Z

    .line 39
    const/4 p1, 0x0

    .line 40
    :try_start_0
    iget-object v0, p0, Lcom/bumptech/glide/request/j;->o:Ljava/util/List;

    .line 42
    if-eqz v0, :cond_1

    .line 44
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 47
    move-result-object v6

    .line 48
    :goto_0
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 51
    move-result v0

    .line 52
    if-eqz v0, :cond_1

    .line 54
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 57
    move-result-object v0

    .line 58
    check-cast v0, Lcom/bumptech/glide/request/g;

    .line 60
    iget-object v2, p0, Lcom/bumptech/glide/request/j;->h:Ljava/lang/Object;

    .line 62
    iget-object v3, p0, Lcom/bumptech/glide/request/j;->n:Lcom/bumptech/glide/request/target/p;

    .line 64
    move-object v1, p2

    .line 65
    move-object v4, p3

    .line 66
    invoke-interface/range {v0 .. v5}, Lcom/bumptech/glide/request/g;->b(Ljava/lang/Object;Ljava/lang/Object;Lcom/bumptech/glide/request/target/p;Lcom/bumptech/glide/load/a;Z)Z

    .line 69
    move-object p2, v1

    .line 70
    move-object p3, v4

    .line 71
    goto :goto_0

    .line 72
    :catchall_0
    move-exception v0

    .line 73
    move-object p2, v0

    .line 74
    goto :goto_1

    .line 75
    :cond_1
    move-object v1, p2

    .line 76
    move-object v4, p3

    .line 77
    iget-object v0, p0, Lcom/bumptech/glide/request/j;->d:Lcom/bumptech/glide/request/g;

    .line 79
    if-eqz v0, :cond_2

    .line 81
    iget-object v2, p0, Lcom/bumptech/glide/request/j;->h:Ljava/lang/Object;

    .line 83
    iget-object v3, p0, Lcom/bumptech/glide/request/j;->n:Lcom/bumptech/glide/request/target/p;

    .line 85
    invoke-interface/range {v0 .. v5}, Lcom/bumptech/glide/request/g;->b(Ljava/lang/Object;Ljava/lang/Object;Lcom/bumptech/glide/request/target/p;Lcom/bumptech/glide/load/a;Z)Z

    .line 88
    :cond_2
    iget-object p2, p0, Lcom/bumptech/glide/request/j;->p:Lcom/bumptech/glide/request/transition/g;

    .line 90
    invoke-interface {p2, v4, v5}, Lcom/bumptech/glide/request/transition/g;->a(Lcom/bumptech/glide/load/a;Z)Lcom/bumptech/glide/request/transition/f;

    .line 93
    move-result-object p2

    .line 94
    iget-object p3, p0, Lcom/bumptech/glide/request/j;->n:Lcom/bumptech/glide/request/target/p;

    .line 96
    invoke-interface {p3, v1, p2}, Lcom/bumptech/glide/request/target/p;->onResourceReady(Ljava/lang/Object;Lcom/bumptech/glide/request/transition/f;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 99
    iput-boolean p1, p0, Lcom/bumptech/glide/request/j;->B:Z

    .line 101
    invoke-direct {p0}, Lcom/bumptech/glide/request/j;->w()V

    .line 104
    return-void

    .line 105
    :goto_1
    iput-boolean p1, p0, Lcom/bumptech/glide/request/j;->B:Z

    .line 107
    throw p2
.end method


# virtual methods
.method public a()Z
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/request/j;->c:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/bumptech/glide/request/j;->v:Lcom/bumptech/glide/request/j$a;

    .line 6
    sget-object v2, Lcom/bumptech/glide/request/j$a;->COMPLETE:Lcom/bumptech/glide/request/j$a;

    .line 8
    if-ne v1, v2, :cond_0

    .line 10
    const/4 v1, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v1, 0x0

    .line 13
    :goto_0
    monitor-exit v0

    .line 14
    return v1

    .line 15
    :catchall_0
    move-exception v1

    .line 16
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    throw v1
.end method

.method public b()Z
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/request/j;->c:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/bumptech/glide/request/j;->v:Lcom/bumptech/glide/request/j$a;

    .line 6
    sget-object v2, Lcom/bumptech/glide/request/j$a;->COMPLETE:Lcom/bumptech/glide/request/j$a;

    .line 8
    if-ne v1, v2, :cond_0

    .line 10
    const/4 v1, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v1, 0x0

    .line 13
    :goto_0
    monitor-exit v0

    .line 14
    return v1

    .line 15
    :catchall_0
    move-exception v1

    .line 16
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    throw v1
.end method

.method public c(Lcom/bumptech/glide/load/engine/GlideException;)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x5

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/bumptech/glide/request/j;->y(Lcom/bumptech/glide/load/engine/GlideException;I)V

    .line 5
    return-void
.end method

.method public clear()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/request/j;->c:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-direct {p0}, Lcom/bumptech/glide/request/j;->j()V

    .line 7
    iget-object v1, p0, Lcom/bumptech/glide/request/j;->b:Lcom/bumptech/glide/util/pool/c;

    .line 9
    invoke-virtual {v1}, Lcom/bumptech/glide/util/pool/c;->c()V

    .line 12
    iget-object v1, p0, Lcom/bumptech/glide/request/j;->v:Lcom/bumptech/glide/request/j$a;

    .line 14
    sget-object v2, Lcom/bumptech/glide/request/j$a;->CLEARED:Lcom/bumptech/glide/request/j$a;

    .line 16
    if-ne v1, v2, :cond_0

    .line 18
    monitor-exit v0

    .line 19
    return-void

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    invoke-direct {p0}, Lcom/bumptech/glide/request/j;->n()V

    .line 25
    iget-object v1, p0, Lcom/bumptech/glide/request/j;->r:Lcom/bumptech/glide/load/engine/u;

    .line 27
    const/4 v3, 0x0

    .line 28
    if-eqz v1, :cond_1

    .line 30
    iput-object v3, p0, Lcom/bumptech/glide/request/j;->r:Lcom/bumptech/glide/load/engine/u;

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    move-object v1, v3

    .line 34
    :goto_0
    invoke-direct {p0}, Lcom/bumptech/glide/request/j;->k()Z

    .line 37
    move-result v3

    .line 38
    if-eqz v3, :cond_2

    .line 40
    iget-object v3, p0, Lcom/bumptech/glide/request/j;->n:Lcom/bumptech/glide/request/target/p;

    .line 42
    invoke-direct {p0}, Lcom/bumptech/glide/request/j;->q()Landroid/graphics/drawable/Drawable;

    .line 45
    move-result-object v4

    .line 46
    invoke-interface {v3, v4}, Lcom/bumptech/glide/request/target/p;->onLoadCleared(Landroid/graphics/drawable/Drawable;)V

    .line 49
    :cond_2
    iput-object v2, p0, Lcom/bumptech/glide/request/j;->v:Lcom/bumptech/glide/request/j$a;

    .line 51
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    if-eqz v1, :cond_3

    .line 54
    iget-object v0, p0, Lcom/bumptech/glide/request/j;->u:Lcom/bumptech/glide/load/engine/k;

    .line 56
    invoke-virtual {v0, v1}, Lcom/bumptech/glide/load/engine/k;->l(Lcom/bumptech/glide/load/engine/u;)V

    .line 59
    :cond_3
    return-void

    .line 60
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 61
    throw v1
.end method

.method public d(Lcom/bumptech/glide/load/engine/u;Lcom/bumptech/glide/load/a;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/bumptech/glide/load/engine/u<",
            "*>;",
            "Lcom/bumptech/glide/load/a;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "Expected to receive an object of "

    .line 3
    const-string v1, "Expected to receive a Resource<R> with an object of "

    .line 5
    iget-object v2, p0, Lcom/bumptech/glide/request/j;->b:Lcom/bumptech/glide/util/pool/c;

    .line 7
    invoke-virtual {v2}, Lcom/bumptech/glide/util/pool/c;->c()V

    .line 10
    const/4 v2, 0x0

    .line 11
    :try_start_0
    iget-object v3, p0, Lcom/bumptech/glide/request/j;->c:Ljava/lang/Object;

    .line 13
    monitor-enter v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 14
    :try_start_1
    iput-object v2, p0, Lcom/bumptech/glide/request/j;->s:Lcom/bumptech/glide/load/engine/k$d;

    .line 16
    const/4 v4, 0x5

    .line 17
    if-nez p1, :cond_0

    .line 19
    new-instance p1, Lcom/bumptech/glide/load/engine/GlideException;

    .line 21
    new-instance p2, Ljava/lang/StringBuilder;

    .line 23
    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 26
    iget-object v0, p0, Lcom/bumptech/glide/request/j;->i:Ljava/lang/Class;

    .line 28
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    const-string v0, " inside, but instead got null."

    .line 33
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    move-result-object p2

    .line 40
    invoke-direct {p1, p2}, Lcom/bumptech/glide/load/engine/GlideException;-><init>(Ljava/lang/String;)V

    .line 43
    invoke-direct {p0, p1, v4}, Lcom/bumptech/glide/request/j;->y(Lcom/bumptech/glide/load/engine/GlideException;I)V

    .line 46
    monitor-exit v3

    .line 47
    return-void

    .line 48
    :catchall_0
    move-exception p1

    .line 49
    goto/16 :goto_4

    .line 51
    :cond_0
    invoke-interface {p1}, Lcom/bumptech/glide/load/engine/u;->get()Ljava/lang/Object;

    .line 54
    move-result-object v1

    .line 55
    if-eqz v1, :cond_3

    .line 57
    iget-object v5, p0, Lcom/bumptech/glide/request/j;->i:Ljava/lang/Class;

    .line 59
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    move-result-object v6

    .line 63
    invoke-virtual {v5, v6}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 66
    move-result v5

    .line 67
    if-nez v5, :cond_1

    .line 69
    goto :goto_1

    .line 70
    :cond_1
    invoke-direct {p0}, Lcom/bumptech/glide/request/j;->m()Z

    .line 73
    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 74
    if-nez v0, :cond_2

    .line 76
    :try_start_2
    iput-object v2, p0, Lcom/bumptech/glide/request/j;->r:Lcom/bumptech/glide/load/engine/u;

    .line 78
    sget-object p2, Lcom/bumptech/glide/request/j$a;->COMPLETE:Lcom/bumptech/glide/request/j$a;

    .line 80
    iput-object p2, p0, Lcom/bumptech/glide/request/j;->v:Lcom/bumptech/glide/request/j$a;

    .line 82
    monitor-exit v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 83
    :goto_0
    iget-object p2, p0, Lcom/bumptech/glide/request/j;->u:Lcom/bumptech/glide/load/engine/k;

    .line 85
    invoke-virtual {p2, p1}, Lcom/bumptech/glide/load/engine/k;->l(Lcom/bumptech/glide/load/engine/u;)V

    .line 88
    return-void

    .line 89
    :catchall_1
    move-exception p2

    .line 90
    move-object v2, p1

    .line 91
    move-object p1, p2

    .line 92
    goto :goto_4

    .line 93
    :cond_2
    :try_start_3
    invoke-direct {p0, p1, v1, p2}, Lcom/bumptech/glide/request/j;->z(Lcom/bumptech/glide/load/engine/u;Ljava/lang/Object;Lcom/bumptech/glide/load/a;)V

    .line 96
    monitor-exit v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 97
    return-void

    .line 98
    :cond_3
    :goto_1
    :try_start_4
    iput-object v2, p0, Lcom/bumptech/glide/request/j;->r:Lcom/bumptech/glide/load/engine/u;

    .line 100
    new-instance p2, Lcom/bumptech/glide/load/engine/GlideException;

    .line 102
    new-instance v2, Ljava/lang/StringBuilder;

    .line 104
    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 107
    iget-object v0, p0, Lcom/bumptech/glide/request/j;->i:Ljava/lang/Class;

    .line 109
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 112
    const-string v0, " but instead got "

    .line 114
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    if-eqz v1, :cond_4

    .line 119
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 122
    move-result-object v0

    .line 123
    goto :goto_2

    .line 124
    :cond_4
    const-string v0, ""

    .line 126
    :goto_2
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 129
    const-string v0, "{"

    .line 131
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 137
    const-string v0, "} inside Resource{"

    .line 139
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 145
    const-string v0, "}."

    .line 147
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    if-eqz v1, :cond_5

    .line 152
    const-string v0, ""

    .line 154
    goto :goto_3

    .line 155
    :cond_5
    const-string v0, " To indicate failure return a null Resource object, rather than a Resource object containing null data."

    .line 157
    :goto_3
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 160
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 163
    move-result-object v0

    .line 164
    invoke-direct {p2, v0}, Lcom/bumptech/glide/load/engine/GlideException;-><init>(Ljava/lang/String;)V

    .line 167
    invoke-direct {p0, p2, v4}, Lcom/bumptech/glide/request/j;->y(Lcom/bumptech/glide/load/engine/GlideException;I)V

    .line 170
    monitor-exit v3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 171
    goto :goto_0

    .line 172
    :goto_4
    :try_start_5
    monitor-exit v3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 173
    :try_start_6
    throw p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 174
    :catchall_2
    move-exception p1

    .line 175
    if-eqz v2, :cond_6

    .line 177
    iget-object p2, p0, Lcom/bumptech/glide/request/j;->u:Lcom/bumptech/glide/load/engine/k;

    .line 179
    invoke-virtual {p2, v2}, Lcom/bumptech/glide/load/engine/k;->l(Lcom/bumptech/glide/load/engine/u;)V

    .line 182
    :cond_6
    throw p1
.end method

.method public e(II)V
    .locals 23

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    iget-object v0, v1, Lcom/bumptech/glide/request/j;->b:Lcom/bumptech/glide/util/pool/c;

    .line 5
    invoke-virtual {v0}, Lcom/bumptech/glide/util/pool/c;->c()V

    .line 8
    iget-object v2, v1, Lcom/bumptech/glide/request/j;->c:Ljava/lang/Object;

    .line 10
    monitor-enter v2

    .line 11
    :try_start_0
    sget-boolean v0, Lcom/bumptech/glide/request/j;->F:Z

    .line 13
    if-eqz v0, :cond_0

    .line 15
    iget-wide v3, v1, Lcom/bumptech/glide/request/j;->t:J

    .line 17
    invoke-static {v3, v4}, Lcom/bumptech/glide/util/g;->a(J)D

    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    move-object v3, v1

    .line 23
    move-object v1, v2

    .line 24
    goto/16 :goto_2

    .line 26
    :cond_0
    :goto_0
    iget-object v3, v1, Lcom/bumptech/glide/request/j;->v:Lcom/bumptech/glide/request/j$a;

    .line 28
    sget-object v4, Lcom/bumptech/glide/request/j$a;->WAITING_FOR_SIZE:Lcom/bumptech/glide/request/j$a;

    .line 30
    if-eq v3, v4, :cond_1

    .line 32
    monitor-exit v2

    .line 33
    return-void

    .line 34
    :cond_1
    sget-object v3, Lcom/bumptech/glide/request/j$a;->RUNNING:Lcom/bumptech/glide/request/j$a;

    .line 36
    iput-object v3, v1, Lcom/bumptech/glide/request/j;->v:Lcom/bumptech/glide/request/j$a;

    .line 38
    iget-object v4, v1, Lcom/bumptech/glide/request/j;->j:Lcom/bumptech/glide/request/a;

    .line 40
    invoke-virtual {v4}, Lcom/bumptech/glide/request/a;->U()F

    .line 43
    move-result v4

    .line 44
    move/from16 v5, p1

    .line 46
    invoke-static {v5, v4}, Lcom/bumptech/glide/request/j;->u(IF)I

    .line 49
    move-result v5

    .line 50
    iput v5, v1, Lcom/bumptech/glide/request/j;->z:I

    .line 52
    move/from16 v5, p2

    .line 54
    invoke-static {v5, v4}, Lcom/bumptech/glide/request/j;->u(IF)I

    .line 57
    move-result v4

    .line 58
    iput v4, v1, Lcom/bumptech/glide/request/j;->A:I

    .line 60
    if-eqz v0, :cond_2

    .line 62
    iget-wide v4, v1, Lcom/bumptech/glide/request/j;->t:J

    .line 64
    invoke-static {v4, v5}, Lcom/bumptech/glide/util/g;->a(J)D
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 67
    :cond_2
    move-object v4, v2

    .line 68
    :try_start_1
    iget-object v2, v1, Lcom/bumptech/glide/request/j;->u:Lcom/bumptech/glide/load/engine/k;

    .line 70
    move-object v5, v3

    .line 71
    iget-object v3, v1, Lcom/bumptech/glide/request/j;->g:Lcom/bumptech/glide/d;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_6

    .line 73
    move-object v6, v4

    .line 74
    :try_start_2
    iget-object v4, v1, Lcom/bumptech/glide/request/j;->h:Ljava/lang/Object;

    .line 76
    iget-object v7, v1, Lcom/bumptech/glide/request/j;->j:Lcom/bumptech/glide/request/a;

    .line 78
    invoke-virtual {v7}, Lcom/bumptech/glide/request/a;->T()Lcom/bumptech/glide/load/f;

    .line 81
    move-result-object v7
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_5

    .line 82
    move-object v8, v6

    .line 83
    :try_start_3
    iget v6, v1, Lcom/bumptech/glide/request/j;->z:I

    .line 85
    move-object v9, v5

    .line 86
    move-object v5, v7

    .line 87
    iget v7, v1, Lcom/bumptech/glide/request/j;->A:I

    .line 89
    iget-object v10, v1, Lcom/bumptech/glide/request/j;->j:Lcom/bumptech/glide/request/a;

    .line 91
    invoke-virtual {v10}, Lcom/bumptech/glide/request/a;->S()Ljava/lang/Class;

    .line 94
    move-result-object v10

    .line 95
    move-object v11, v9

    .line 96
    iget-object v9, v1, Lcom/bumptech/glide/request/j;->i:Ljava/lang/Class;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_4

    .line 98
    move-object v12, v8

    .line 99
    move-object v8, v10

    .line 100
    :try_start_4
    iget-object v10, v1, Lcom/bumptech/glide/request/j;->m:Lcom/bumptech/glide/h;

    .line 102
    iget-object v13, v1, Lcom/bumptech/glide/request/j;->j:Lcom/bumptech/glide/request/a;

    .line 104
    invoke-virtual {v13}, Lcom/bumptech/glide/request/a;->E()Lcom/bumptech/glide/load/engine/j;

    .line 107
    move-result-object v13

    .line 108
    iget-object v14, v1, Lcom/bumptech/glide/request/j;->j:Lcom/bumptech/glide/request/a;

    .line 110
    invoke-virtual {v14}, Lcom/bumptech/glide/request/a;->W()Ljava/util/Map;

    .line 113
    move-result-object v14

    .line 114
    iget-object v15, v1, Lcom/bumptech/glide/request/j;->j:Lcom/bumptech/glide/request/a;

    .line 116
    invoke-virtual {v15}, Lcom/bumptech/glide/request/a;->j0()Z

    .line 119
    move-result v15

    .line 120
    move/from16 v22, v0

    .line 122
    iget-object v0, v1, Lcom/bumptech/glide/request/j;->j:Lcom/bumptech/glide/request/a;

    .line 124
    invoke-virtual {v0}, Lcom/bumptech/glide/request/a;->e0()Z

    .line 127
    move-result v0

    .line 128
    move/from16 p1, v0

    .line 130
    iget-object v0, v1, Lcom/bumptech/glide/request/j;->j:Lcom/bumptech/glide/request/a;

    .line 132
    invoke-virtual {v0}, Lcom/bumptech/glide/request/a;->M()Lcom/bumptech/glide/load/i;

    .line 135
    move-result-object v0

    .line 136
    move-object/from16 p2, v0

    .line 138
    iget-object v0, v1, Lcom/bumptech/glide/request/j;->j:Lcom/bumptech/glide/request/a;

    .line 140
    invoke-virtual {v0}, Lcom/bumptech/glide/request/a;->c0()Z

    .line 143
    move-result v16

    .line 144
    iget-object v0, v1, Lcom/bumptech/glide/request/j;->j:Lcom/bumptech/glide/request/a;

    .line 146
    invoke-virtual {v0}, Lcom/bumptech/glide/request/a;->Y()Z

    .line 149
    move-result v17

    .line 150
    iget-object v0, v1, Lcom/bumptech/glide/request/j;->j:Lcom/bumptech/glide/request/a;

    .line 152
    invoke-virtual {v0}, Lcom/bumptech/glide/request/a;->X()Z

    .line 155
    move-result v18

    .line 156
    iget-object v0, v1, Lcom/bumptech/glide/request/j;->j:Lcom/bumptech/glide/request/a;

    .line 158
    invoke-virtual {v0}, Lcom/bumptech/glide/request/a;->L()Z

    .line 161
    move-result v19

    .line 162
    iget-object v0, v1, Lcom/bumptech/glide/request/j;->q:Ljava/util/concurrent/Executor;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 164
    move-object/from16 v21, v0

    .line 166
    move-object/from16 v20, v1

    .line 168
    move-object v0, v11

    .line 169
    move-object v1, v12

    .line 170
    move-object v11, v13

    .line 171
    move-object v12, v14

    .line 172
    move v13, v15

    .line 173
    move/from16 v14, p1

    .line 175
    move-object/from16 v15, p2

    .line 177
    :try_start_5
    invoke-virtual/range {v2 .. v21}, Lcom/bumptech/glide/load/engine/k;->g(Lcom/bumptech/glide/d;Ljava/lang/Object;Lcom/bumptech/glide/load/f;IILjava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/h;Lcom/bumptech/glide/load/engine/j;Ljava/util/Map;ZZLcom/bumptech/glide/load/i;ZZZZLcom/bumptech/glide/request/i;Ljava/util/concurrent/Executor;)Lcom/bumptech/glide/load/engine/k$d;

    .line 180
    move-result-object v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 181
    move-object/from16 v3, v20

    .line 183
    :try_start_6
    iput-object v2, v3, Lcom/bumptech/glide/request/j;->s:Lcom/bumptech/glide/load/engine/k$d;

    .line 185
    iget-object v2, v3, Lcom/bumptech/glide/request/j;->v:Lcom/bumptech/glide/request/j$a;

    .line 187
    if-eq v2, v0, :cond_3

    .line 189
    const/4 v0, 0x0

    .line 190
    iput-object v0, v3, Lcom/bumptech/glide/request/j;->s:Lcom/bumptech/glide/load/engine/k$d;

    .line 192
    goto :goto_1

    .line 193
    :catchall_1
    move-exception v0

    .line 194
    goto :goto_2

    .line 195
    :cond_3
    :goto_1
    if-eqz v22, :cond_4

    .line 197
    iget-wide v4, v3, Lcom/bumptech/glide/request/j;->t:J

    .line 199
    invoke-static {v4, v5}, Lcom/bumptech/glide/util/g;->a(J)D

    .line 202
    :cond_4
    monitor-exit v1

    .line 203
    return-void

    .line 204
    :catchall_2
    move-exception v0

    .line 205
    move-object/from16 v3, v20

    .line 207
    goto :goto_2

    .line 208
    :catchall_3
    move-exception v0

    .line 209
    move-object v3, v1

    .line 210
    move-object v1, v12

    .line 211
    goto :goto_2

    .line 212
    :catchall_4
    move-exception v0

    .line 213
    move-object v3, v1

    .line 214
    move-object v1, v8

    .line 215
    goto :goto_2

    .line 216
    :catchall_5
    move-exception v0

    .line 217
    move-object v3, v1

    .line 218
    move-object v1, v6

    .line 219
    goto :goto_2

    .line 220
    :catchall_6
    move-exception v0

    .line 221
    move-object v3, v1

    .line 222
    move-object v1, v4

    .line 223
    :goto_2
    monitor-exit v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 224
    throw v0
.end method

.method public f()Z
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/request/j;->c:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/bumptech/glide/request/j;->v:Lcom/bumptech/glide/request/j$a;

    .line 6
    sget-object v2, Lcom/bumptech/glide/request/j$a;->CLEARED:Lcom/bumptech/glide/request/j$a;

    .line 8
    if-ne v1, v2, :cond_0

    .line 10
    const/4 v1, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v1, 0x0

    .line 13
    :goto_0
    monitor-exit v0

    .line 14
    return v1

    .line 15
    :catchall_0
    move-exception v1

    .line 16
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    throw v1
.end method

.method public g(Lcom/bumptech/glide/request/d;)Z
    .locals 17

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move-object/from16 v0, p1

    .line 5
    instance-of v2, v0, Lcom/bumptech/glide/request/j;

    .line 7
    const/4 v3, 0x0

    .line 8
    if-nez v2, :cond_0

    .line 10
    return v3

    .line 11
    :cond_0
    iget-object v2, v1, Lcom/bumptech/glide/request/j;->c:Ljava/lang/Object;

    .line 13
    monitor-enter v2

    .line 14
    :try_start_0
    iget v4, v1, Lcom/bumptech/glide/request/j;->k:I

    .line 16
    iget v5, v1, Lcom/bumptech/glide/request/j;->l:I

    .line 18
    iget-object v6, v1, Lcom/bumptech/glide/request/j;->h:Ljava/lang/Object;

    .line 20
    iget-object v7, v1, Lcom/bumptech/glide/request/j;->i:Ljava/lang/Class;

    .line 22
    iget-object v8, v1, Lcom/bumptech/glide/request/j;->j:Lcom/bumptech/glide/request/a;

    .line 24
    iget-object v9, v1, Lcom/bumptech/glide/request/j;->m:Lcom/bumptech/glide/h;

    .line 26
    iget-object v10, v1, Lcom/bumptech/glide/request/j;->o:Ljava/util/List;

    .line 28
    if-eqz v10, :cond_1

    .line 30
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 33
    move-result v10

    .line 34
    goto :goto_0

    .line 35
    :catchall_0
    move-exception v0

    .line 36
    goto :goto_3

    .line 37
    :cond_1
    move v10, v3

    .line 38
    :goto_0
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    check-cast v0, Lcom/bumptech/glide/request/j;

    .line 41
    iget-object v11, v0, Lcom/bumptech/glide/request/j;->c:Ljava/lang/Object;

    .line 43
    monitor-enter v11

    .line 44
    :try_start_1
    iget v2, v0, Lcom/bumptech/glide/request/j;->k:I

    .line 46
    iget v12, v0, Lcom/bumptech/glide/request/j;->l:I

    .line 48
    iget-object v13, v0, Lcom/bumptech/glide/request/j;->h:Ljava/lang/Object;

    .line 50
    iget-object v14, v0, Lcom/bumptech/glide/request/j;->i:Ljava/lang/Class;

    .line 52
    iget-object v15, v0, Lcom/bumptech/glide/request/j;->j:Lcom/bumptech/glide/request/a;

    .line 54
    move/from16 v16, v3

    .line 56
    iget-object v3, v0, Lcom/bumptech/glide/request/j;->m:Lcom/bumptech/glide/h;

    .line 58
    iget-object v0, v0, Lcom/bumptech/glide/request/j;->o:Ljava/util/List;

    .line 60
    if-eqz v0, :cond_2

    .line 62
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 65
    move-result v0

    .line 66
    goto :goto_1

    .line 67
    :catchall_1
    move-exception v0

    .line 68
    goto :goto_2

    .line 69
    :cond_2
    move/from16 v0, v16

    .line 71
    :goto_1
    monitor-exit v11
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 72
    if-ne v4, v2, :cond_3

    .line 74
    if-ne v5, v12, :cond_3

    .line 76
    invoke-static {v6, v13}, Lcom/bumptech/glide/util/m;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 79
    move-result v2

    .line 80
    if-eqz v2, :cond_3

    .line 82
    invoke-virtual {v7, v14}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 85
    move-result v2

    .line 86
    if-eqz v2, :cond_3

    .line 88
    invoke-virtual {v8, v15}, Lcom/bumptech/glide/request/a;->equals(Ljava/lang/Object;)Z

    .line 91
    move-result v2

    .line 92
    if-eqz v2, :cond_3

    .line 94
    if-ne v9, v3, :cond_3

    .line 96
    if-ne v10, v0, :cond_3

    .line 98
    const/4 v0, 0x1

    .line 99
    return v0

    .line 100
    :cond_3
    return v16

    .line 101
    :goto_2
    :try_start_2
    monitor-exit v11
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 102
    throw v0

    .line 103
    :goto_3
    :try_start_3
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 104
    throw v0
.end method

.method public h()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/request/j;->b:Lcom/bumptech/glide/util/pool/c;

    .line 3
    invoke-virtual {v0}, Lcom/bumptech/glide/util/pool/c;->c()V

    .line 6
    iget-object v0, p0, Lcom/bumptech/glide/request/j;->c:Ljava/lang/Object;

    .line 8
    return-object v0
.end method

.method public i()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/request/j;->c:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-direct {p0}, Lcom/bumptech/glide/request/j;->j()V

    .line 7
    iget-object v1, p0, Lcom/bumptech/glide/request/j;->b:Lcom/bumptech/glide/util/pool/c;

    .line 9
    invoke-virtual {v1}, Lcom/bumptech/glide/util/pool/c;->c()V

    .line 12
    invoke-static {}, Lcom/bumptech/glide/util/g;->b()J

    .line 15
    move-result-wide v1

    .line 16
    iput-wide v1, p0, Lcom/bumptech/glide/request/j;->t:J

    .line 18
    iget-object v1, p0, Lcom/bumptech/glide/request/j;->h:Ljava/lang/Object;

    .line 20
    if-nez v1, :cond_2

    .line 22
    iget v1, p0, Lcom/bumptech/glide/request/j;->k:I

    .line 24
    iget v2, p0, Lcom/bumptech/glide/request/j;->l:I

    .line 26
    invoke-static {v1, v2}, Lcom/bumptech/glide/util/m;->v(II)Z

    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_0

    .line 32
    iget v1, p0, Lcom/bumptech/glide/request/j;->k:I

    .line 34
    iput v1, p0, Lcom/bumptech/glide/request/j;->z:I

    .line 36
    iget v1, p0, Lcom/bumptech/glide/request/j;->l:I

    .line 38
    iput v1, p0, Lcom/bumptech/glide/request/j;->A:I

    .line 40
    goto :goto_0

    .line 41
    :catchall_0
    move-exception v1

    .line 42
    goto :goto_3

    .line 43
    :cond_0
    :goto_0
    invoke-direct {p0}, Lcom/bumptech/glide/request/j;->p()Landroid/graphics/drawable/Drawable;

    .line 46
    move-result-object v1

    .line 47
    if-nez v1, :cond_1

    .line 49
    const/4 v1, 0x5

    .line 50
    goto :goto_1

    .line 51
    :cond_1
    const/4 v1, 0x3

    .line 52
    :goto_1
    new-instance v2, Lcom/bumptech/glide/load/engine/GlideException;

    .line 54
    const-string v3, "Received null model"

    .line 56
    invoke-direct {v2, v3}, Lcom/bumptech/glide/load/engine/GlideException;-><init>(Ljava/lang/String;)V

    .line 59
    invoke-direct {p0, v2, v1}, Lcom/bumptech/glide/request/j;->y(Lcom/bumptech/glide/load/engine/GlideException;I)V

    .line 62
    monitor-exit v0

    .line 63
    return-void

    .line 64
    :cond_2
    iget-object v1, p0, Lcom/bumptech/glide/request/j;->v:Lcom/bumptech/glide/request/j$a;

    .line 66
    sget-object v2, Lcom/bumptech/glide/request/j$a;->RUNNING:Lcom/bumptech/glide/request/j$a;

    .line 68
    if-eq v1, v2, :cond_8

    .line 70
    sget-object v3, Lcom/bumptech/glide/request/j$a;->COMPLETE:Lcom/bumptech/glide/request/j$a;

    .line 72
    if-ne v1, v3, :cond_3

    .line 74
    iget-object v1, p0, Lcom/bumptech/glide/request/j;->r:Lcom/bumptech/glide/load/engine/u;

    .line 76
    sget-object v2, Lcom/bumptech/glide/load/a;->MEMORY_CACHE:Lcom/bumptech/glide/load/a;

    .line 78
    invoke-virtual {p0, v1, v2}, Lcom/bumptech/glide/request/j;->d(Lcom/bumptech/glide/load/engine/u;Lcom/bumptech/glide/load/a;)V

    .line 81
    monitor-exit v0

    .line 82
    return-void

    .line 83
    :cond_3
    sget-object v1, Lcom/bumptech/glide/request/j$a;->WAITING_FOR_SIZE:Lcom/bumptech/glide/request/j$a;

    .line 85
    iput-object v1, p0, Lcom/bumptech/glide/request/j;->v:Lcom/bumptech/glide/request/j$a;

    .line 87
    iget v3, p0, Lcom/bumptech/glide/request/j;->k:I

    .line 89
    iget v4, p0, Lcom/bumptech/glide/request/j;->l:I

    .line 91
    invoke-static {v3, v4}, Lcom/bumptech/glide/util/m;->v(II)Z

    .line 94
    move-result v3

    .line 95
    if-eqz v3, :cond_4

    .line 97
    iget v3, p0, Lcom/bumptech/glide/request/j;->k:I

    .line 99
    iget v4, p0, Lcom/bumptech/glide/request/j;->l:I

    .line 101
    invoke-virtual {p0, v3, v4}, Lcom/bumptech/glide/request/j;->e(II)V

    .line 104
    goto :goto_2

    .line 105
    :cond_4
    iget-object v3, p0, Lcom/bumptech/glide/request/j;->n:Lcom/bumptech/glide/request/target/p;

    .line 107
    invoke-interface {v3, p0}, Lcom/bumptech/glide/request/target/p;->getSize(Lcom/bumptech/glide/request/target/o;)V

    .line 110
    :goto_2
    iget-object v3, p0, Lcom/bumptech/glide/request/j;->v:Lcom/bumptech/glide/request/j$a;

    .line 112
    if-eq v3, v2, :cond_5

    .line 114
    if-ne v3, v1, :cond_6

    .line 116
    :cond_5
    invoke-direct {p0}, Lcom/bumptech/glide/request/j;->l()Z

    .line 119
    move-result v1

    .line 120
    if-eqz v1, :cond_6

    .line 122
    iget-object v1, p0, Lcom/bumptech/glide/request/j;->n:Lcom/bumptech/glide/request/target/p;

    .line 124
    invoke-direct {p0}, Lcom/bumptech/glide/request/j;->q()Landroid/graphics/drawable/Drawable;

    .line 127
    move-result-object v2

    .line 128
    invoke-interface {v1, v2}, Lcom/bumptech/glide/request/target/p;->onLoadStarted(Landroid/graphics/drawable/Drawable;)V

    .line 131
    :cond_6
    sget-boolean v1, Lcom/bumptech/glide/request/j;->F:Z

    .line 133
    if-eqz v1, :cond_7

    .line 135
    iget-wide v1, p0, Lcom/bumptech/glide/request/j;->t:J

    .line 137
    invoke-static {v1, v2}, Lcom/bumptech/glide/util/g;->a(J)D

    .line 140
    :cond_7
    monitor-exit v0

    .line 141
    return-void

    .line 142
    :cond_8
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 144
    const-string v2, "Cannot restart a running request"

    .line 146
    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 149
    throw v1

    .line 150
    :goto_3
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 151
    throw v1
.end method

.method public isRunning()Z
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/request/j;->c:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/bumptech/glide/request/j;->v:Lcom/bumptech/glide/request/j$a;

    .line 6
    sget-object v2, Lcom/bumptech/glide/request/j$a;->RUNNING:Lcom/bumptech/glide/request/j$a;

    .line 8
    if-eq v1, v2, :cond_1

    .line 10
    sget-object v2, Lcom/bumptech/glide/request/j$a;->WAITING_FOR_SIZE:Lcom/bumptech/glide/request/j$a;

    .line 12
    if-ne v1, v2, :cond_0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v1, 0x0

    .line 16
    goto :goto_1

    .line 17
    :catchall_0
    move-exception v1

    .line 18
    goto :goto_2

    .line 19
    :cond_1
    :goto_0
    const/4 v1, 0x1

    .line 20
    :goto_1
    monitor-exit v0

    .line 21
    return v1

    .line 22
    :goto_2
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    throw v1
.end method

.method public pause()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/request/j;->c:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {p0}, Lcom/bumptech/glide/request/j;->isRunning()Z

    .line 7
    move-result v1

    .line 8
    if-eqz v1, :cond_0

    .line 10
    invoke-virtual {p0}, Lcom/bumptech/glide/request/j;->clear()V

    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception v1

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    :goto_0
    monitor-exit v0

    .line 17
    return-void

    .line 18
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    throw v1
.end method
