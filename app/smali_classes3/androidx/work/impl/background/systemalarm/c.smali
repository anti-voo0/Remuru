.class Landroidx/work/impl/background/systemalarm/c;
.super Ljava/lang/Object;
.source "ConstraintsCommandHandler.java"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation


# static fields
.field private static final f:Ljava/lang/String;


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Landroidx/work/b;

.field private final c:I

.field private final d:Landroidx/work/impl/background/systemalarm/g;

.field private final e:Landroidx/work/impl/constraints/i;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const-string v0, "ConstraintsCmdHandler"

    .line 3
    invoke-static {v0}, Landroidx/work/d0;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Landroidx/work/impl/background/systemalarm/c;->f:Ljava/lang/String;

    .line 9
    return-void
.end method

.method constructor <init>(Landroid/content/Context;Landroidx/work/b;ILandroidx/work/impl/background/systemalarm/g;)V
    .locals 0
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p4    # Landroidx/work/impl/background/systemalarm/g;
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
            "context",
            "clock",
            "startId",
            "dispatcher"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/work/impl/background/systemalarm/c;->a:Landroid/content/Context;

    .line 6
    iput-object p2, p0, Landroidx/work/impl/background/systemalarm/c;->b:Landroidx/work/b;

    .line 8
    iput p3, p0, Landroidx/work/impl/background/systemalarm/c;->c:I

    .line 10
    iput-object p4, p0, Landroidx/work/impl/background/systemalarm/c;->d:Landroidx/work/impl/background/systemalarm/g;

    .line 12
    invoke-virtual {p4}, Landroidx/work/impl/background/systemalarm/g;->g()Landroidx/work/impl/c1;

    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p1}, Landroidx/work/impl/c1;->T()Landroidx/work/impl/constraints/trackers/n;

    .line 19
    move-result-object p1

    .line 20
    new-instance p2, Landroidx/work/impl/constraints/i;

    .line 22
    invoke-direct {p2, p1}, Landroidx/work/impl/constraints/i;-><init>(Landroidx/work/impl/constraints/trackers/n;)V

    .line 25
    iput-object p2, p0, Landroidx/work/impl/background/systemalarm/c;->e:Landroidx/work/impl/constraints/i;

    .line 27
    return-void
.end method


# virtual methods
.method a()V
    .locals 10
    .annotation build Landroidx/annotation/n1;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/background/systemalarm/c;->d:Landroidx/work/impl/background/systemalarm/g;

    .line 3
    invoke-virtual {v0}, Landroidx/work/impl/background/systemalarm/g;->g()Landroidx/work/impl/c1;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/work/impl/c1;->U()Landroidx/work/impl/WorkDatabase;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->y0()Landroidx/work/impl/model/y;

    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0}, Landroidx/work/impl/model/y;->E()Ljava/util/List;

    .line 18
    move-result-object v0

    .line 19
    iget-object v1, p0, Landroidx/work/impl/background/systemalarm/c;->a:Landroid/content/Context;

    .line 21
    invoke-static {v1, v0}, Landroidx/work/impl/background/systemalarm/ConstraintProxy;->a(Landroid/content/Context;Ljava/util/List;)V

    .line 24
    new-instance v1, Ljava/util/ArrayList;

    .line 26
    check-cast v0, Ljava/util/ArrayList;

    .line 28
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 31
    move-result v2

    .line 32
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 35
    iget-object v2, p0, Landroidx/work/impl/background/systemalarm/c;->b:Landroidx/work/b;

    .line 37
    invoke-interface {v2}, Landroidx/work/b;->currentTimeMillis()J

    .line 40
    move-result-wide v2

    .line 41
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 44
    move-result v4

    .line 45
    const/4 v5, 0x0

    .line 46
    move v6, v5

    .line 47
    :cond_0
    :goto_0
    if-ge v6, v4, :cond_2

    .line 49
    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 52
    move-result-object v7

    .line 53
    add-int/lit8 v6, v6, 0x1

    .line 55
    check-cast v7, Landroidx/work/impl/model/x;

    .line 57
    invoke-virtual {v7}, Landroidx/work/impl/model/x;->c()J

    .line 60
    move-result-wide v8

    .line 61
    cmp-long v8, v2, v8

    .line 63
    if-ltz v8, :cond_0

    .line 65
    invoke-virtual {v7}, Landroidx/work/impl/model/x;->J()Z

    .line 68
    move-result v8

    .line 69
    if-eqz v8, :cond_1

    .line 71
    iget-object v8, p0, Landroidx/work/impl/background/systemalarm/c;->e:Landroidx/work/impl/constraints/i;

    .line 73
    invoke-virtual {v8, v7}, Landroidx/work/impl/constraints/i;->a(Landroidx/work/impl/model/x;)Z

    .line 76
    move-result v8

    .line 77
    if-eqz v8, :cond_0

    .line 79
    :cond_1
    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 82
    goto :goto_0

    .line 83
    :cond_2
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 86
    move-result v0

    .line 87
    :goto_1
    if-ge v5, v0, :cond_3

    .line 89
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 92
    move-result-object v2

    .line 93
    add-int/lit8 v5, v5, 0x1

    .line 95
    check-cast v2, Landroidx/work/impl/model/x;

    .line 97
    iget-object v3, v2, Landroidx/work/impl/model/x;->a:Ljava/lang/String;

    .line 99
    iget-object v3, p0, Landroidx/work/impl/background/systemalarm/c;->a:Landroid/content/Context;

    .line 101
    invoke-static {v2}, Landroidx/work/impl/model/d0;->a(Landroidx/work/impl/model/x;)Landroidx/work/impl/model/p;

    .line 104
    move-result-object v2

    .line 105
    invoke-static {v3, v2}, Landroidx/work/impl/background/systemalarm/b;->b(Landroid/content/Context;Landroidx/work/impl/model/p;)Landroid/content/Intent;

    .line 108
    move-result-object v2

    .line 109
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 112
    move-result-object v3

    .line 113
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 116
    iget-object v3, p0, Landroidx/work/impl/background/systemalarm/c;->d:Landroidx/work/impl/background/systemalarm/g;

    .line 118
    invoke-virtual {v3}, Landroidx/work/impl/background/systemalarm/g;->f()Landroidx/work/impl/utils/taskexecutor/b;

    .line 121
    move-result-object v3

    .line 122
    invoke-interface {v3}, Landroidx/work/impl/utils/taskexecutor/b;->c()Ljava/util/concurrent/Executor;

    .line 125
    move-result-object v3

    .line 126
    new-instance v4, Landroidx/work/impl/background/systemalarm/g$b;

    .line 128
    iget-object v6, p0, Landroidx/work/impl/background/systemalarm/c;->d:Landroidx/work/impl/background/systemalarm/g;

    .line 130
    iget v7, p0, Landroidx/work/impl/background/systemalarm/c;->c:I

    .line 132
    invoke-direct {v4, v6, v2, v7}, Landroidx/work/impl/background/systemalarm/g$b;-><init>(Landroidx/work/impl/background/systemalarm/g;Landroid/content/Intent;I)V

    .line 135
    invoke-interface {v3, v4}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 138
    goto :goto_1

    .line 139
    :cond_3
    return-void
.end method
