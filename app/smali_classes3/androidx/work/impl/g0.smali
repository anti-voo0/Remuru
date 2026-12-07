.class public Landroidx/work/impl/g0;
.super Landroidx/work/y0;
.source "WorkContinuationImpl.java"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation


# static fields
.field private static final j:Ljava/lang/String;


# instance fields
.field private final a:Landroidx/work/impl/c1;

.field private final b:Ljava/lang/String;

.field private final c:Landroidx/work/o;

.field private final d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "+",
            "Landroidx/work/c1;",
            ">;"
        }
    .end annotation
.end field

.field private final e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/work/impl/g0;",
            ">;"
        }
    .end annotation
.end field

.field private h:Z

.field private i:Landroidx/work/j0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const-string v0, "WorkContinuationImpl"

    .line 3
    invoke-static {v0}, Landroidx/work/d0;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Landroidx/work/impl/g0;->j:Ljava/lang/String;

    .line 9
    return-void
.end method

.method public constructor <init>(Landroidx/work/impl/c1;Ljava/lang/String;Landroidx/work/o;Ljava/util/List;)V
    .locals 6
    .param p1    # Landroidx/work/impl/c1;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p3    # Landroidx/work/o;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p4    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "workManagerImpl",
            "name",
            "existingWorkPolicy",
            "work"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/work/impl/c1;",
            "Ljava/lang/String;",
            "Landroidx/work/o;",
            "Ljava/util/List<",
            "+",
            "Landroidx/work/c1;",
            ">;)V"
        }
    .end annotation

    .prologue
    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    .line 2
    invoke-direct/range {v0 .. v5}, Landroidx/work/impl/g0;-><init>(Landroidx/work/impl/c1;Ljava/lang/String;Landroidx/work/o;Ljava/util/List;Ljava/util/List;)V

    return-void
.end method

.method public constructor <init>(Landroidx/work/impl/c1;Ljava/lang/String;Landroidx/work/o;Ljava/util/List;Ljava/util/List;)V
    .locals 4
    .param p1    # Landroidx/work/impl/c1;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p3    # Landroidx/work/o;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p4    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p5    # Ljava/util/List;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "workManagerImpl",
            "name",
            "existingWorkPolicy",
            "work",
            "parents"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/work/impl/c1;",
            "Ljava/lang/String;",
            "Landroidx/work/o;",
            "Ljava/util/List<",
            "+",
            "Landroidx/work/c1;",
            ">;",
            "Ljava/util/List<",
            "Landroidx/work/impl/g0;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 3
    invoke-direct {p0}, Landroidx/work/y0;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/work/impl/g0;->a:Landroidx/work/impl/c1;

    .line 5
    iput-object p2, p0, Landroidx/work/impl/g0;->b:Ljava/lang/String;

    .line 6
    iput-object p3, p0, Landroidx/work/impl/g0;->c:Landroidx/work/o;

    .line 7
    iput-object p4, p0, Landroidx/work/impl/g0;->d:Ljava/util/List;

    .line 8
    iput-object p5, p0, Landroidx/work/impl/g0;->g:Ljava/util/List;

    .line 9
    new-instance p1, Ljava/util/ArrayList;

    invoke-interface {p4}, Ljava/util/List;->size()I

    move-result p2

    invoke-direct {p1, p2}, Ljava/util/ArrayList;-><init>(I)V

    iput-object p1, p0, Landroidx/work/impl/g0;->e:Ljava/util/List;

    .line 10
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Landroidx/work/impl/g0;->f:Ljava/util/List;

    if-eqz p5, :cond_0

    .line 11
    invoke-interface {p5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroidx/work/impl/g0;

    .line 12
    iget-object p5, p0, Landroidx/work/impl/g0;->f:Ljava/util/List;

    iget-object p2, p2, Landroidx/work/impl/g0;->f:Ljava/util/List;

    invoke-interface {p5, p2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    .line 13
    :goto_1
    invoke-interface {p4}, Ljava/util/List;->size()I

    move-result p2

    if-ge p1, p2, :cond_3

    .line 14
    sget-object p2, Landroidx/work/o;->REPLACE:Landroidx/work/o;

    if-ne p3, p2, :cond_2

    .line 15
    invoke-interface {p4, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroidx/work/c1;

    invoke-virtual {p2}, Landroidx/work/c1;->d()Landroidx/work/impl/model/x;

    move-result-object p2

    invoke-virtual {p2}, Landroidx/work/impl/model/x;->E()J

    move-result-wide v0

    const-wide v2, 0x7fffffffffffffffL

    cmp-long p2, v0, v2

    if-nez p2, :cond_1

    goto :goto_2

    .line 16
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Next Schedule Time Override must be used with ExistingPeriodicWorkPolicyUPDATE (preferably) or KEEP"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 17
    :cond_2
    :goto_2
    invoke-interface {p4, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroidx/work/c1;

    invoke-virtual {p2}, Landroidx/work/c1;->b()Ljava/lang/String;

    move-result-object p2

    .line 18
    iget-object p5, p0, Landroidx/work/impl/g0;->e:Ljava/util/List;

    invoke-interface {p5, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 19
    iget-object p5, p0, Landroidx/work/impl/g0;->f:Ljava/util/List;

    invoke-interface {p5, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 p1, p1, 0x1

    goto :goto_1

    :cond_3
    return-void
.end method

.method public constructor <init>(Landroidx/work/impl/c1;Ljava/util/List;)V
    .locals 6
    .param p1    # Landroidx/work/impl/c1;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "workManagerImpl",
            "work"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/work/impl/c1;",
            "Ljava/util/List<",
            "+",
            "Landroidx/work/c1;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v3, Landroidx/work/o;->KEEP:Landroidx/work/o;

    const/4 v5, 0x0

    const/4 v2, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v4, p2

    invoke-direct/range {v0 .. v5}, Landroidx/work/impl/g0;-><init>(Landroidx/work/impl/c1;Ljava/lang/String;Landroidx/work/o;Ljava/util/List;Ljava/util/List;)V

    return-void
.end method

.method public static synthetic h(Landroidx/work/impl/g0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-static {p0}, Landroidx/work/impl/utils/h;->b(Landroidx/work/impl/g0;)V

    .line 7
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    return-object p0
.end method

.method private static q(Landroidx/work/impl/g0;Ljava/util/Set;)Z
    .locals 4
    .param p0    # Landroidx/work/impl/g0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Ljava/util/Set;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "continuation",
            "visited"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/work/impl/g0;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/work/impl/g0;->k()Ljava/util/List;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p1, v0}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 8
    invoke-static {p0}, Landroidx/work/impl/g0;->t(Landroidx/work/impl/g0;)Ljava/util/Set;

    .line 11
    move-result-object v0

    .line 12
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 15
    move-result-object v1

    .line 16
    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_1

    .line 22
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Ljava/lang/String;

    .line 28
    move-object v3, v0

    .line 29
    check-cast v3, Ljava/util/HashSet;

    .line 31
    invoke-virtual {v3, v2}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 34
    move-result v2

    .line 35
    if-eqz v2, :cond_0

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    invoke-virtual {p0}, Landroidx/work/impl/g0;->m()Ljava/util/List;

    .line 41
    move-result-object v0

    .line 42
    if-eqz v0, :cond_3

    .line 44
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 47
    move-result v1

    .line 48
    if-nez v1, :cond_3

    .line 50
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 53
    move-result-object v0

    .line 54
    :cond_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 57
    move-result v1

    .line 58
    if-eqz v1, :cond_3

    .line 60
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 63
    move-result-object v1

    .line 64
    check-cast v1, Landroidx/work/impl/g0;

    .line 66
    invoke-static {v1, p1}, Landroidx/work/impl/g0;->q(Landroidx/work/impl/g0;Ljava/util/Set;)Z

    .line 69
    move-result v1

    .line 70
    if-eqz v1, :cond_2

    .line 72
    :goto_0
    const/4 p0, 0x1

    .line 73
    return p0

    .line 74
    :cond_3
    invoke-virtual {p0}, Landroidx/work/impl/g0;->k()Ljava/util/List;

    .line 77
    move-result-object p0

    .line 78
    invoke-interface {p1, p0}, Ljava/util/Set;->removeAll(Ljava/util/Collection;)Z

    .line 81
    const/4 p0, 0x0

    .line 82
    return p0
.end method

.method public static t(Landroidx/work/impl/g0;)Ljava/util/Set;
    .locals 2
    .param p0    # Landroidx/work/impl/g0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "continuation"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/work/impl/g0;",
            ")",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/HashSet;

    .line 3
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 6
    invoke-virtual {p0}, Landroidx/work/impl/g0;->m()Ljava/util/List;

    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_0

    .line 12
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 15
    move-result v1

    .line 16
    if-nez v1, :cond_0

    .line 18
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 21
    move-result-object p0

    .line 22
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_0

    .line 28
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    move-result-object v1

    .line 32
    check-cast v1, Landroidx/work/impl/g0;

    .line 34
    invoke-virtual {v1}, Landroidx/work/impl/g0;->k()Ljava/util/List;

    .line 37
    move-result-object v1

    .line 38
    invoke-interface {v0, v1}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    return-object v0
.end method


# virtual methods
.method protected b(Ljava/util/List;)Landroidx/work/y0;
    .locals 7
    .param p1    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "continuations"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/work/y0;",
            ">;)",
            "Landroidx/work/y0;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/work/h0$a;

    .line 3
    const-class v1, Landroidx/work/impl/workers/CombineContinuationsWorker;

    .line 5
    invoke-direct {v0, v1}, Landroidx/work/c1$a;-><init>(Ljava/lang/Class;)V

    .line 8
    const-class v1, Landroidx/work/ArrayCreatingInputMerger;

    .line 10
    invoke-virtual {v0, v1}, Landroidx/work/h0$a;->D(Ljava/lang/Class;)Landroidx/work/h0$a;

    .line 13
    invoke-virtual {v0}, Landroidx/work/c1$a;->b()Landroidx/work/c1;

    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Landroidx/work/h0;

    .line 19
    new-instance v6, Ljava/util/ArrayList;

    .line 21
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 24
    move-result v1

    .line 25
    invoke-direct {v6, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 28
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 31
    move-result-object p1

    .line 32
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_0

    .line 38
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 41
    move-result-object v1

    .line 42
    check-cast v1, Landroidx/work/y0;

    .line 44
    check-cast v1, Landroidx/work/impl/g0;

    .line 46
    invoke-virtual {v6, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 49
    goto :goto_0

    .line 50
    :cond_0
    new-instance v1, Landroidx/work/impl/g0;

    .line 52
    iget-object v2, p0, Landroidx/work/impl/g0;->a:Landroidx/work/impl/c1;

    .line 54
    sget-object v4, Landroidx/work/o;->KEEP:Landroidx/work/o;

    .line 56
    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 59
    move-result-object v5

    .line 60
    const/4 v3, 0x0

    .line 61
    invoke-direct/range {v1 .. v6}, Landroidx/work/impl/g0;-><init>(Landroidx/work/impl/c1;Ljava/lang/String;Landroidx/work/o;Ljava/util/List;Ljava/util/List;)V

    .line 64
    return-object v1
.end method

.method public c()Landroidx/work/j0;
    .locals 4
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/work/impl/g0;->h:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/work/impl/g0;->a:Landroidx/work/impl/c1;

    .line 7
    invoke-virtual {v0}, Landroidx/work/impl/c1;->o()Landroidx/work/c;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroidx/work/c;->n()Landroidx/work/w0;

    .line 14
    move-result-object v0

    .line 15
    new-instance v1, Ljava/lang/StringBuilder;

    .line 17
    const-string v2, "EnqueueRunnable_"

    .line 19
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 22
    invoke-virtual {p0}, Landroidx/work/impl/g0;->j()Landroidx/work/o;

    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    move-result-object v1

    .line 37
    iget-object v2, p0, Landroidx/work/impl/g0;->a:Landroidx/work/impl/c1;

    .line 39
    invoke-virtual {v2}, Landroidx/work/impl/c1;->X()Landroidx/work/impl/utils/taskexecutor/b;

    .line 42
    move-result-object v2

    .line 43
    invoke-interface {v2}, Landroidx/work/impl/utils/taskexecutor/b;->d()Landroidx/work/impl/utils/taskexecutor/a;

    .line 46
    move-result-object v2

    .line 47
    new-instance v3, Landroidx/work/impl/f0;

    .line 49
    invoke-direct {v3, p0}, Landroidx/work/impl/f0;-><init>(Landroidx/work/impl/g0;)V

    .line 52
    invoke-static {v0, v1, v2, v3}, Landroidx/work/n0;->e(Landroidx/work/w0;Ljava/lang/String;Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function0;)Landroidx/work/j0;

    .line 55
    move-result-object v0

    .line 56
    iput-object v0, p0, Landroidx/work/impl/g0;->i:Landroidx/work/j0;

    .line 58
    goto :goto_0

    .line 59
    :cond_0
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 62
    move-result-object v0

    .line 63
    const-string v1, ", "

    .line 65
    iget-object v2, p0, Landroidx/work/impl/g0;->e:Ljava/util/List;

    .line 67
    invoke-static {v1, v2}, Landroid/text/TextUtils;->join(Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;

    .line 70
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 73
    :goto_0
    iget-object v0, p0, Landroidx/work/impl/g0;->i:Landroidx/work/j0;

    .line 75
    return-object v0
.end method

.method public d()Lcom/google/common/util/concurrent/t1;
    .locals 3
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/common/util/concurrent/t1<",
            "Ljava/util/List<",
            "Landroidx/work/z0;",
            ">;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/g0;->a:Landroidx/work/impl/c1;

    .line 3
    invoke-virtual {v0}, Landroidx/work/impl/c1;->U()Landroidx/work/impl/WorkDatabase;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Landroidx/work/impl/g0;->a:Landroidx/work/impl/c1;

    .line 9
    invoke-virtual {v1}, Landroidx/work/impl/c1;->X()Landroidx/work/impl/utils/taskexecutor/b;

    .line 12
    move-result-object v1

    .line 13
    iget-object v2, p0, Landroidx/work/impl/g0;->f:Ljava/util/List;

    .line 15
    invoke-static {v0, v1, v2}, Landroidx/work/impl/utils/m0;->a(Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/utils/taskexecutor/b;Ljava/util/List;)Lcom/google/common/util/concurrent/t1;

    .line 18
    move-result-object v0

    .line 19
    return-object v0
.end method

.method public e()Landroidx/lifecycle/v0;
    .locals 2
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/v0<",
            "Ljava/util/List<",
            "Landroidx/work/z0;",
            ">;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/g0;->a:Landroidx/work/impl/c1;

    .line 3
    iget-object v1, p0, Landroidx/work/impl/g0;->f:Ljava/util/List;

    .line 5
    invoke-virtual {v0, v1}, Landroidx/work/impl/c1;->V(Ljava/util/List;)Landroidx/lifecycle/v0;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public g(Ljava/util/List;)Landroidx/work/y0;
    .locals 7
    .param p1    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "work"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/work/h0;",
            ">;)",
            "Landroidx/work/y0;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return-object p0

    .line 8
    :cond_0
    new-instance v1, Landroidx/work/impl/g0;

    .line 10
    iget-object v2, p0, Landroidx/work/impl/g0;->a:Landroidx/work/impl/c1;

    .line 12
    iget-object v3, p0, Landroidx/work/impl/g0;->b:Ljava/lang/String;

    .line 14
    sget-object v4, Landroidx/work/o;->KEEP:Landroidx/work/o;

    .line 16
    invoke-static {p0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 19
    move-result-object v6

    .line 20
    move-object v5, p1

    .line 21
    invoke-direct/range {v1 .. v6}, Landroidx/work/impl/g0;-><init>(Landroidx/work/impl/c1;Ljava/lang/String;Landroidx/work/o;Ljava/util/List;Ljava/util/List;)V

    .line 24
    return-object v1
.end method

.method public i()Ljava/util/List;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/g0;->f:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public j()Landroidx/work/o;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/g0;->c:Landroidx/work/o;

    .line 3
    return-object v0
.end method

.method public k()Ljava/util/List;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/g0;->e:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public l()Ljava/lang/String;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/g0;->b:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public m()Ljava/util/List;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/work/impl/g0;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/g0;->g:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public n()Ljava/util/List;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "+",
            "Landroidx/work/c1;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/g0;->d:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public o()Landroidx/work/impl/c1;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/g0;->a:Landroidx/work/impl/c1;

    .line 3
    return-object v0
.end method

.method public p()Z
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/HashSet;

    .line 3
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 6
    invoke-static {p0, v0}, Landroidx/work/impl/g0;->q(Landroidx/work/impl/g0;Ljava/util/Set;)Z

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public r()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/work/impl/g0;->h:Z

    .line 3
    return v0
.end method

.method public s()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/work/impl/g0;->h:Z

    .line 4
    return-void
.end method
