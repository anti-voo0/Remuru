.class public Landroidx/dynamicanimation/animation/c;
.super Ljava/lang/Object;
.source "AnimationHandler.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/dynamicanimation/animation/c$f;,
        Landroidx/dynamicanimation/animation/c$b;,
        Landroidx/dynamicanimation/animation/c$e;,
        Landroidx/dynamicanimation/animation/c$d;,
        Landroidx/dynamicanimation/animation/c$c;
    }
.end annotation


# static fields
.field private static final j:Ljava/lang/ThreadLocal;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ThreadLocal<",
            "Landroidx/dynamicanimation/animation/c;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final a:Landroidx/collection/o3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/o3<",
            "Landroidx/dynamicanimation/animation/c$c;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field final b:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/dynamicanimation/animation/c$c;",
            ">;"
        }
    .end annotation
.end field

.field private final c:Landroidx/dynamicanimation/animation/c$b;

.field private final d:Ljava/lang/Runnable;

.field private e:Landroidx/dynamicanimation/animation/m;

.field f:J

.field private g:Z

.field public h:F
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Landroidx/annotation/m1;
    .end annotation
.end field

.field public i:Landroidx/dynamicanimation/animation/c$e;
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Landroidx/annotation/m1;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Ljava/lang/ThreadLocal;

    .line 3
    invoke-direct {v0}, Ljava/lang/ThreadLocal;-><init>()V

    .line 6
    sput-object v0, Landroidx/dynamicanimation/animation/c;->j:Ljava/lang/ThreadLocal;

    .line 8
    return-void
.end method

.method public constructor <init>(Landroidx/dynamicanimation/animation/m;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroidx/collection/o3;

    .line 6
    invoke-direct {v0}, Landroidx/collection/o3;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/dynamicanimation/animation/c;->a:Landroidx/collection/o3;

    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 16
    iput-object v0, p0, Landroidx/dynamicanimation/animation/c;->b:Ljava/util/ArrayList;

    .line 18
    new-instance v0, Landroidx/dynamicanimation/animation/c$b;

    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-direct {v0, p0, v1}, Landroidx/dynamicanimation/animation/c$b;-><init>(Landroidx/dynamicanimation/animation/c;Landroidx/dynamicanimation/animation/c$a;)V

    .line 24
    iput-object v0, p0, Landroidx/dynamicanimation/animation/c;->c:Landroidx/dynamicanimation/animation/c$b;

    .line 26
    new-instance v0, Landroidx/dynamicanimation/animation/b;

    .line 28
    invoke-direct {v0, p0}, Landroidx/dynamicanimation/animation/b;-><init>(Landroidx/dynamicanimation/animation/c;)V

    .line 31
    iput-object v0, p0, Landroidx/dynamicanimation/animation/c;->d:Ljava/lang/Runnable;

    .line 33
    const-wide/16 v0, 0x0

    .line 35
    iput-wide v0, p0, Landroidx/dynamicanimation/animation/c;->f:J

    .line 37
    const/4 v0, 0x0

    .line 38
    iput-boolean v0, p0, Landroidx/dynamicanimation/animation/c;->g:Z

    .line 40
    const/high16 v0, 0x3f800000    # 1.0f

    .line 42
    iput v0, p0, Landroidx/dynamicanimation/animation/c;->h:F

    .line 44
    iput-object p1, p0, Landroidx/dynamicanimation/animation/c;->e:Landroidx/dynamicanimation/animation/m;

    .line 46
    return-void
.end method

.method public static synthetic a(Landroidx/dynamicanimation/animation/c;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/dynamicanimation/animation/c;->c:Landroidx/dynamicanimation/animation/c$b;

    .line 3
    invoke-virtual {p0}, Landroidx/dynamicanimation/animation/c$b;->a()V

    .line 6
    return-void
.end method

.method static synthetic b(Landroidx/dynamicanimation/animation/c;)Ljava/lang/Runnable;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/dynamicanimation/animation/c;->d:Ljava/lang/Runnable;

    .line 3
    return-object p0
.end method

.method static synthetic c(Landroidx/dynamicanimation/animation/c;)Landroidx/dynamicanimation/animation/m;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/dynamicanimation/animation/c;->e:Landroidx/dynamicanimation/animation/m;

    .line 3
    return-object p0
.end method

.method private e()V
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/dynamicanimation/animation/c;->g:Z

    .line 3
    if-eqz v0, :cond_3

    .line 5
    iget-object v0, p0, Landroidx/dynamicanimation/animation/c;->b:Ljava/util/ArrayList;

    .line 7
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 10
    move-result v0

    .line 11
    add-int/lit8 v0, v0, -0x1

    .line 13
    :goto_0
    if-ltz v0, :cond_1

    .line 15
    iget-object v1, p0, Landroidx/dynamicanimation/animation/c;->b:Ljava/util/ArrayList;

    .line 17
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 20
    move-result-object v1

    .line 21
    if-nez v1, :cond_0

    .line 23
    iget-object v1, p0, Landroidx/dynamicanimation/animation/c;->b:Ljava/util/ArrayList;

    .line 25
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 28
    :cond_0
    add-int/lit8 v0, v0, -0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    iget-object v0, p0, Landroidx/dynamicanimation/animation/c;->b:Ljava/util/ArrayList;

    .line 33
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_2

    .line 39
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 41
    const/16 v1, 0x21

    .line 43
    if-lt v0, v1, :cond_2

    .line 45
    iget-object v0, p0, Landroidx/dynamicanimation/animation/c;->i:Landroidx/dynamicanimation/animation/c$e;

    .line 47
    invoke-interface {v0}, Landroidx/dynamicanimation/animation/c$e;->a()Z

    .line 50
    :cond_2
    const/4 v0, 0x0

    .line 51
    iput-boolean v0, p0, Landroidx/dynamicanimation/animation/c;->g:Z

    .line 53
    :cond_3
    return-void
.end method

.method static h()Landroidx/dynamicanimation/animation/c;
    .locals 3

    .prologue
    .line 1
    sget-object v0, Landroidx/dynamicanimation/animation/c;->j:Ljava/lang/ThreadLocal;

    .line 3
    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 6
    move-result-object v1

    .line 7
    if-nez v1, :cond_0

    .line 9
    new-instance v1, Landroidx/dynamicanimation/animation/c;

    .line 11
    new-instance v2, Landroidx/dynamicanimation/animation/c$f;

    .line 13
    invoke-direct {v2}, Landroidx/dynamicanimation/animation/c$f;-><init>()V

    .line 16
    invoke-direct {v1, v2}, Landroidx/dynamicanimation/animation/c;-><init>(Landroidx/dynamicanimation/animation/m;)V

    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 22
    :cond_0
    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Landroidx/dynamicanimation/animation/c;

    .line 28
    return-object v0
.end method

.method private j(Landroidx/dynamicanimation/animation/c$c;J)Z
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/dynamicanimation/animation/c;->a:Landroidx/collection/o3;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/collection/o3;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Long;

    .line 9
    const/4 v1, 0x1

    .line 10
    if-nez v0, :cond_0

    .line 12
    return v1

    .line 13
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 16
    move-result-wide v2

    .line 17
    cmp-long p2, v2, p2

    .line 19
    if-gez p2, :cond_1

    .line 21
    iget-object p2, p0, Landroidx/dynamicanimation/animation/c;->a:Landroidx/collection/o3;

    .line 23
    invoke-virtual {p2, p1}, Landroidx/collection/o3;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    return v1

    .line 27
    :cond_1
    const/4 p1, 0x0

    .line 28
    return p1
.end method


# virtual methods
.method d(Landroidx/dynamicanimation/animation/c$c;J)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/dynamicanimation/animation/c;->b:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 9
    iget-object v0, p0, Landroidx/dynamicanimation/animation/c;->e:Landroidx/dynamicanimation/animation/m;

    .line 11
    iget-object v1, p0, Landroidx/dynamicanimation/animation/c;->d:Ljava/lang/Runnable;

    .line 13
    invoke-interface {v0, v1}, Landroidx/dynamicanimation/animation/m;->a(Ljava/lang/Runnable;)V

    .line 16
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 18
    const/16 v1, 0x21

    .line 20
    if-lt v0, v1, :cond_1

    .line 22
    invoke-static {}, Landroidx/dynamicanimation/animation/a;->a()F

    .line 25
    move-result v0

    .line 26
    iput v0, p0, Landroidx/dynamicanimation/animation/c;->h:F

    .line 28
    iget-object v0, p0, Landroidx/dynamicanimation/animation/c;->i:Landroidx/dynamicanimation/animation/c$e;

    .line 30
    if-nez v0, :cond_0

    .line 32
    new-instance v0, Landroidx/dynamicanimation/animation/c$d;

    .line 34
    invoke-direct {v0, p0}, Landroidx/dynamicanimation/animation/c$d;-><init>(Landroidx/dynamicanimation/animation/c;)V

    .line 37
    iput-object v0, p0, Landroidx/dynamicanimation/animation/c;->i:Landroidx/dynamicanimation/animation/c$e;

    .line 39
    :cond_0
    iget-object v0, p0, Landroidx/dynamicanimation/animation/c;->i:Landroidx/dynamicanimation/animation/c$e;

    .line 41
    invoke-interface {v0}, Landroidx/dynamicanimation/animation/c$e;->b()Z

    .line 44
    :cond_1
    iget-object v0, p0, Landroidx/dynamicanimation/animation/c;->b:Ljava/util/ArrayList;

    .line 46
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 49
    move-result v0

    .line 50
    if-nez v0, :cond_2

    .line 52
    iget-object v0, p0, Landroidx/dynamicanimation/animation/c;->b:Ljava/util/ArrayList;

    .line 54
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 57
    :cond_2
    const-wide/16 v0, 0x0

    .line 59
    cmp-long v0, p2, v0

    .line 61
    if-lez v0, :cond_3

    .line 63
    iget-object v0, p0, Landroidx/dynamicanimation/animation/c;->a:Landroidx/collection/o3;

    .line 65
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 68
    move-result-wide v1

    .line 69
    add-long/2addr v1, p2

    .line 70
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 73
    move-result-object p2

    .line 74
    invoke-virtual {v0, p1, p2}, Landroidx/collection/o3;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    :cond_3
    return-void
.end method

.method f(J)V
    .locals 5

    .prologue
    .line 1
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 4
    move-result-wide v0

    .line 5
    const/4 v2, 0x0

    .line 6
    :goto_0
    iget-object v3, p0, Landroidx/dynamicanimation/animation/c;->b:Ljava/util/ArrayList;

    .line 8
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 11
    move-result v3

    .line 12
    if-ge v2, v3, :cond_2

    .line 14
    iget-object v3, p0, Landroidx/dynamicanimation/animation/c;->b:Ljava/util/ArrayList;

    .line 16
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 19
    move-result-object v3

    .line 20
    check-cast v3, Landroidx/dynamicanimation/animation/c$c;

    .line 22
    if-nez v3, :cond_0

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    invoke-direct {p0, v3, v0, v1}, Landroidx/dynamicanimation/animation/c;->j(Landroidx/dynamicanimation/animation/c$c;J)Z

    .line 28
    move-result v4

    .line 29
    if-eqz v4, :cond_1

    .line 31
    invoke-interface {v3, p1, p2}, Landroidx/dynamicanimation/animation/c$c;->a(J)Z

    .line 34
    :cond_1
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 36
    goto :goto_0

    .line 37
    :cond_2
    invoke-direct {p0}, Landroidx/dynamicanimation/animation/c;->e()V

    .line 40
    return-void
.end method

.method public g()F
    .locals 1
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/dynamicanimation/animation/c;->h:F

    .line 3
    return v0
.end method

.method i()Landroidx/dynamicanimation/animation/m;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/dynamicanimation/animation/c;->e:Landroidx/dynamicanimation/animation/m;

    .line 3
    return-object v0
.end method

.method k()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/dynamicanimation/animation/c;->e:Landroidx/dynamicanimation/animation/m;

    .line 3
    invoke-interface {v0}, Landroidx/dynamicanimation/animation/m;->b()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method l(Landroidx/dynamicanimation/animation/c$c;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/dynamicanimation/animation/c;->a:Landroidx/collection/o3;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/collection/o3;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    iget-object v0, p0, Landroidx/dynamicanimation/animation/c;->b:Ljava/util/ArrayList;

    .line 8
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    .line 11
    move-result p1

    .line 12
    if-ltz p1, :cond_0

    .line 14
    iget-object v0, p0, Landroidx/dynamicanimation/animation/c;->b:Ljava/util/ArrayList;

    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-virtual {v0, p1, v1}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 20
    const/4 p1, 0x1

    .line 21
    iput-boolean p1, p0, Landroidx/dynamicanimation/animation/c;->g:Z

    .line 23
    :cond_0
    return-void
.end method
