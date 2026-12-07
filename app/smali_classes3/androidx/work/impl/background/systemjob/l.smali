.class public Landroidx/work/impl/background/systemjob/l;
.super Ljava/lang/Object;
.source "SystemJobScheduler.java"

# interfaces
.implements Landroidx/work/impl/v;


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation

.annotation build Landroidx/annotation/x0;
    value = 0x17
.end annotation


# static fields
.field private static final f:Ljava/lang/String;


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Landroid/app/job/JobScheduler;

.field private final c:Landroidx/work/impl/background/systemjob/j;

.field private final d:Landroidx/work/impl/WorkDatabase;

.field private final e:Landroidx/work/c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const-string v0, "SystemJobScheduler"

    .line 3
    invoke-static {v0}, Landroidx/work/d0;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Landroidx/work/impl/background/systemjob/l;->f:Ljava/lang/String;

    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/work/impl/WorkDatabase;Landroidx/work/c;)V
    .locals 6
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/work/impl/WorkDatabase;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Landroidx/work/c;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "context",
            "workDatabase",
            "configuration"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/work/impl/background/systemjob/e;->c(Landroid/content/Context;)Landroid/app/job/JobScheduler;

    move-result-object v4

    new-instance v5, Landroidx/work/impl/background/systemjob/j;

    .line 2
    invoke-virtual {p3}, Landroidx/work/c;->a()Landroidx/work/b;

    move-result-object v0

    .line 3
    invoke-virtual {p3}, Landroidx/work/c;->s()Z

    move-result v1

    invoke-direct {v5, p1, v0, v1}, Landroidx/work/impl/background/systemjob/j;-><init>(Landroid/content/Context;Landroidx/work/b;Z)V

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    .line 4
    invoke-direct/range {v0 .. v5}, Landroidx/work/impl/background/systemjob/l;-><init>(Landroid/content/Context;Landroidx/work/impl/WorkDatabase;Landroidx/work/c;Landroid/app/job/JobScheduler;Landroidx/work/impl/background/systemjob/j;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/work/impl/WorkDatabase;Landroidx/work/c;Landroid/app/job/JobScheduler;Landroidx/work/impl/background/systemjob/j;)V
    .locals 0
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/work/impl/WorkDatabase;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Landroidx/work/c;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p4    # Landroid/app/job/JobScheduler;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p5    # Landroidx/work/impl/background/systemjob/j;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "context",
            "workDatabase",
            "configuration",
            "jobScheduler",
            "systemJobInfoConverter"
        }
    .end annotation

    .prologue
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p1, p0, Landroidx/work/impl/background/systemjob/l;->a:Landroid/content/Context;

    .line 7
    iput-object p4, p0, Landroidx/work/impl/background/systemjob/l;->b:Landroid/app/job/JobScheduler;

    .line 8
    iput-object p5, p0, Landroidx/work/impl/background/systemjob/l;->c:Landroidx/work/impl/background/systemjob/j;

    .line 9
    iput-object p2, p0, Landroidx/work/impl/background/systemjob/l;->d:Landroidx/work/impl/WorkDatabase;

    .line 10
    iput-object p3, p0, Landroidx/work/impl/background/systemjob/l;->e:Landroidx/work/c;

    return-void
.end method

.method public static d(Landroid/content/Context;)V
    .locals 4
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "context"
        }
    .end annotation

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x22

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    invoke-static {p0}, Landroidx/work/impl/background/systemjob/e;->c(Landroid/content/Context;)Landroid/app/job/JobScheduler;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroid/app/job/JobScheduler;->cancelAll()V

    .line 14
    :cond_0
    const-string v0, "jobscheduler"

    .line 16
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Landroid/app/job/JobScheduler;

    .line 22
    invoke-static {p0, v0}, Landroidx/work/impl/background/systemjob/l;->g(Landroid/content/Context;Landroid/app/job/JobScheduler;)Ljava/util/List;

    .line 25
    move-result-object p0

    .line 26
    if-eqz p0, :cond_1

    .line 28
    check-cast p0, Ljava/util/ArrayList;

    .line 30
    invoke-virtual {p0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_1

    .line 36
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 39
    move-result v1

    .line 40
    const/4 v2, 0x0

    .line 41
    :goto_0
    if-ge v2, v1, :cond_1

    .line 43
    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 46
    move-result-object v3

    .line 47
    add-int/lit8 v2, v2, 0x1

    .line 49
    check-cast v3, Landroid/app/job/JobInfo;

    .line 51
    invoke-virtual {v3}, Landroid/app/job/JobInfo;->getId()I

    .line 54
    move-result v3

    .line 55
    invoke-static {v0, v3}, Landroidx/work/impl/background/systemjob/l;->e(Landroid/app/job/JobScheduler;I)V

    .line 58
    goto :goto_0

    .line 59
    :cond_1
    return-void
.end method

.method private static e(Landroid/app/job/JobScheduler;I)V
    .locals 2
    .param p0    # Landroid/app/job/JobScheduler;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "jobScheduler",
            "id"
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    invoke-virtual {p0, p1}, Landroid/app/job/JobScheduler;->cancel(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    return-void

    .line 5
    :catchall_0
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 8
    move-result-object p0

    .line 9
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 12
    move-result-object v0

    .line 13
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 16
    move-result-object p1

    .line 17
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 20
    move-result-object p1

    .line 21
    const-string v1, "Exception while trying to cancel job (%d)"

    .line 23
    invoke-static {v0, v1, p1}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 26
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    return-void
.end method

.method private static f(Landroid/content/Context;Landroid/app/job/JobScheduler;Ljava/lang/String;)Ljava/util/List;
    .locals 4
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Landroid/app/job/JobScheduler;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "context",
            "jobScheduler",
            "workSpecId"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroid/app/job/JobScheduler;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/work/impl/background/systemjob/l;->g(Landroid/content/Context;Landroid/app/job/JobScheduler;)Ljava/util/List;

    .line 4
    move-result-object p0

    .line 5
    if-nez p0, :cond_0

    .line 7
    const/4 p0, 0x0

    .line 8
    return-object p0

    .line 9
    :cond_0
    new-instance p1, Ljava/util/ArrayList;

    .line 11
    const/4 v0, 0x2

    .line 12
    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 15
    check-cast p0, Ljava/util/ArrayList;

    .line 17
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 20
    move-result v0

    .line 21
    const/4 v1, 0x0

    .line 22
    :cond_1
    :goto_0
    if-ge v1, v0, :cond_2

    .line 24
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 27
    move-result-object v2

    .line 28
    add-int/lit8 v1, v1, 0x1

    .line 30
    check-cast v2, Landroid/app/job/JobInfo;

    .line 32
    invoke-static {v2}, Landroidx/work/impl/background/systemjob/l;->h(Landroid/app/job/JobInfo;)Landroidx/work/impl/model/p;

    .line 35
    move-result-object v3

    .line 36
    if-eqz v3, :cond_1

    .line 38
    invoke-virtual {v3}, Landroidx/work/impl/model/p;->f()Ljava/lang/String;

    .line 41
    move-result-object v3

    .line 42
    invoke-virtual {p2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 45
    move-result v3

    .line 46
    if-eqz v3, :cond_1

    .line 48
    invoke-virtual {v2}, Landroid/app/job/JobInfo;->getId()I

    .line 51
    move-result v2

    .line 52
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 55
    move-result-object v2

    .line 56
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 59
    goto :goto_0

    .line 60
    :cond_2
    return-object p1
.end method

.method static g(Landroid/content/Context;Landroid/app/job/JobScheduler;)Ljava/util/List;
    .locals 3
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Landroid/app/job/JobScheduler;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "context",
            "jobScheduler"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroid/app/job/JobScheduler;",
            ")",
            "Ljava/util/List<",
            "Landroid/app/job/JobInfo;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/work/impl/background/systemjob/e;->b(Landroid/app/job/JobScheduler;)Ljava/util/List;

    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_0

    .line 7
    const/4 p0, 0x0

    .line 8
    return-object p0

    .line 9
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 11
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 14
    move-result v1

    .line 15
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 18
    new-instance v1, Landroid/content/ComponentName;

    .line 20
    const-class v2, Landroidx/work/impl/background/systemjob/SystemJobService;

    .line 22
    invoke-direct {v1, p0, v2}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 25
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 28
    move-result-object p0

    .line 29
    :cond_1
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    move-result p1

    .line 33
    if-eqz p1, :cond_2

    .line 35
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    move-result-object p1

    .line 39
    check-cast p1, Landroid/app/job/JobInfo;

    .line 41
    invoke-virtual {p1}, Landroid/app/job/JobInfo;->getService()Landroid/content/ComponentName;

    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {v1, v2}, Landroid/content/ComponentName;->equals(Ljava/lang/Object;)Z

    .line 48
    move-result v2

    .line 49
    if-eqz v2, :cond_1

    .line 51
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 54
    goto :goto_0

    .line 55
    :cond_2
    return-object v0
.end method

.method private static h(Landroid/app/job/JobInfo;)Landroidx/work/impl/model/p;
    .locals 3
    .param p0    # Landroid/app/job/JobInfo;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "jobInfo"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "EXTRA_WORK_SPEC_ID"

    .line 3
    invoke-virtual {p0}, Landroid/app/job/JobInfo;->getExtras()Landroid/os/PersistableBundle;

    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 9
    :try_start_0
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 15
    const-string v1, "EXTRA_WORK_SPEC_GENERATION"

    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-virtual {p0, v1, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 21
    move-result v1

    .line 22
    new-instance v2, Landroidx/work/impl/model/p;

    .line 24
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    move-result-object p0

    .line 28
    invoke-direct {v2, p0, v1}, Landroidx/work/impl/model/p;-><init>(Ljava/lang/String;I)V
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    .line 31
    return-object v2

    .line 32
    :catch_0
    :cond_0
    const/4 p0, 0x0

    .line 33
    return-object p0
.end method

.method public static i(Landroid/content/Context;Landroidx/work/impl/WorkDatabase;)Z
    .locals 8
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Landroidx/work/impl/WorkDatabase;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "context",
            "workDatabase"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/work/impl/background/systemjob/e;->c(Landroid/content/Context;)Landroid/app/job/JobScheduler;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {p0, v0}, Landroidx/work/impl/background/systemjob/l;->g(Landroid/content/Context;Landroid/app/job/JobScheduler;)Ljava/util/List;

    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p1}, Landroidx/work/impl/WorkDatabase;->v0()Landroidx/work/impl/model/m;

    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v1}, Landroidx/work/impl/model/m;->f()Ljava/util/List;

    .line 16
    move-result-object v1

    .line 17
    const/4 v2, 0x0

    .line 18
    if-eqz p0, :cond_0

    .line 20
    move-object v3, p0

    .line 21
    check-cast v3, Ljava/util/ArrayList;

    .line 23
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 26
    move-result v3

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move v3, v2

    .line 29
    :goto_0
    new-instance v4, Ljava/util/HashSet;

    .line 31
    invoke-direct {v4, v3}, Ljava/util/HashSet;-><init>(I)V

    .line 34
    if-eqz p0, :cond_2

    .line 36
    check-cast p0, Ljava/util/ArrayList;

    .line 38
    invoke-virtual {p0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 41
    move-result v3

    .line 42
    if-nez v3, :cond_2

    .line 44
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 47
    move-result v3

    .line 48
    move v5, v2

    .line 49
    :goto_1
    if-ge v5, v3, :cond_2

    .line 51
    invoke-virtual {p0, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 54
    move-result-object v6

    .line 55
    add-int/lit8 v5, v5, 0x1

    .line 57
    check-cast v6, Landroid/app/job/JobInfo;

    .line 59
    invoke-static {v6}, Landroidx/work/impl/background/systemjob/l;->h(Landroid/app/job/JobInfo;)Landroidx/work/impl/model/p;

    .line 62
    move-result-object v7

    .line 63
    if-eqz v7, :cond_1

    .line 65
    invoke-virtual {v7}, Landroidx/work/impl/model/p;->f()Ljava/lang/String;

    .line 68
    move-result-object v6

    .line 69
    invoke-virtual {v4, v6}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 72
    goto :goto_1

    .line 73
    :cond_1
    invoke-virtual {v6}, Landroid/app/job/JobInfo;->getId()I

    .line 76
    move-result v6

    .line 77
    invoke-static {v0, v6}, Landroidx/work/impl/background/systemjob/l;->e(Landroid/app/job/JobScheduler;I)V

    .line 80
    goto :goto_1

    .line 81
    :cond_2
    check-cast v1, Ljava/util/ArrayList;

    .line 83
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 86
    move-result p0

    .line 87
    move v0, v2

    .line 88
    :cond_3
    if-ge v0, p0, :cond_4

    .line 90
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 93
    move-result-object v3

    .line 94
    add-int/lit8 v0, v0, 0x1

    .line 96
    check-cast v3, Ljava/lang/String;

    .line 98
    invoke-virtual {v4, v3}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 101
    move-result v3

    .line 102
    if-nez v3, :cond_3

    .line 104
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 107
    move-result-object p0

    .line 108
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 111
    const/4 p0, 0x1

    .line 112
    goto :goto_2

    .line 113
    :cond_4
    move p0, v2

    .line 114
    :goto_2
    if-eqz p0, :cond_6

    .line 116
    invoke-virtual {p1}, Landroidx/room/u1;->j()V

    .line 119
    :try_start_0
    invoke-virtual {p1}, Landroidx/work/impl/WorkDatabase;->y0()Landroidx/work/impl/model/y;

    .line 122
    move-result-object v0

    .line 123
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 126
    move-result v3

    .line 127
    :goto_3
    if-ge v2, v3, :cond_5

    .line 129
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 132
    move-result-object v4

    .line 133
    add-int/lit8 v2, v2, 0x1

    .line 135
    check-cast v4, Ljava/lang/String;

    .line 137
    const-wide/16 v5, -0x1

    .line 139
    invoke-interface {v0, v4, v5, v6}, Landroidx/work/impl/model/y;->J(Ljava/lang/String;J)I

    .line 142
    goto :goto_3

    .line 143
    :catchall_0
    move-exception p0

    .line 144
    goto :goto_4

    .line 145
    :cond_5
    invoke-virtual {p1}, Landroidx/room/u1;->n0()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 148
    invoke-virtual {p1}, Landroidx/room/u1;->t()V

    .line 151
    return p0

    .line 152
    :goto_4
    invoke-virtual {p1}, Landroidx/room/u1;->t()V

    .line 155
    throw p0

    .line 156
    :cond_6
    return p0
.end method


# virtual methods
.method public a()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public b(Ljava/lang/String;)V
    .locals 5
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "workSpecId"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/background/systemjob/l;->a:Landroid/content/Context;

    .line 3
    iget-object v1, p0, Landroidx/work/impl/background/systemjob/l;->b:Landroid/app/job/JobScheduler;

    .line 5
    invoke-static {v0, v1, p1}, Landroidx/work/impl/background/systemjob/l;->f(Landroid/content/Context;Landroid/app/job/JobScheduler;Ljava/lang/String;)Ljava/util/List;

    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_1

    .line 11
    check-cast v0, Ljava/util/ArrayList;

    .line 13
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_1

    .line 19
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 22
    move-result v1

    .line 23
    const/4 v2, 0x0

    .line 24
    :goto_0
    if-ge v2, v1, :cond_0

    .line 26
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 29
    move-result-object v3

    .line 30
    add-int/lit8 v2, v2, 0x1

    .line 32
    check-cast v3, Ljava/lang/Integer;

    .line 34
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 37
    move-result v3

    .line 38
    iget-object v4, p0, Landroidx/work/impl/background/systemjob/l;->b:Landroid/app/job/JobScheduler;

    .line 40
    invoke-static {v4, v3}, Landroidx/work/impl/background/systemjob/l;->e(Landroid/app/job/JobScheduler;I)V

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    iget-object v0, p0, Landroidx/work/impl/background/systemjob/l;->d:Landroidx/work/impl/WorkDatabase;

    .line 46
    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->v0()Landroidx/work/impl/model/m;

    .line 49
    move-result-object v0

    .line 50
    invoke-interface {v0, p1}, Landroidx/work/impl/model/m;->i(Ljava/lang/String;)V

    .line 53
    :cond_1
    return-void
.end method

.method public varargs c([Landroidx/work/impl/model/x;)V
    .locals 8
    .param p1    # [Landroidx/work/impl/model/x;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "workSpecs"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/work/impl/utils/p;

    .line 3
    iget-object v1, p0, Landroidx/work/impl/background/systemjob/l;->d:Landroidx/work/impl/WorkDatabase;

    .line 5
    invoke-direct {v0, v1}, Landroidx/work/impl/utils/p;-><init>(Landroidx/work/impl/WorkDatabase;)V

    .line 8
    array-length v1, p1

    .line 9
    const/4 v2, 0x0

    .line 10
    :goto_0
    if-ge v2, v1, :cond_4

    .line 12
    aget-object v3, p1, v2

    .line 14
    iget-object v4, p0, Landroidx/work/impl/background/systemjob/l;->d:Landroidx/work/impl/WorkDatabase;

    .line 16
    invoke-virtual {v4}, Landroidx/room/u1;->j()V

    .line 19
    :try_start_0
    iget-object v4, p0, Landroidx/work/impl/background/systemjob/l;->d:Landroidx/work/impl/WorkDatabase;

    .line 21
    invoke-virtual {v4}, Landroidx/work/impl/WorkDatabase;->y0()Landroidx/work/impl/model/y;

    .line 24
    move-result-object v4

    .line 25
    iget-object v5, v3, Landroidx/work/impl/model/x;->a:Ljava/lang/String;

    .line 27
    invoke-interface {v4, v5}, Landroidx/work/impl/model/y;->G(Ljava/lang/String;)Landroidx/work/impl/model/x;

    .line 30
    move-result-object v4

    .line 31
    if-nez v4, :cond_0

    .line 33
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 36
    move-result-object v3

    .line 37
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    iget-object v3, p0, Landroidx/work/impl/background/systemjob/l;->d:Landroidx/work/impl/WorkDatabase;

    .line 42
    invoke-virtual {v3}, Landroidx/room/u1;->n0()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    :goto_1
    iget-object v3, p0, Landroidx/work/impl/background/systemjob/l;->d:Landroidx/work/impl/WorkDatabase;

    .line 47
    invoke-virtual {v3}, Landroidx/room/u1;->t()V

    .line 50
    goto :goto_3

    .line 51
    :catchall_0
    move-exception p1

    .line 52
    goto :goto_4

    .line 53
    :cond_0
    :try_start_1
    iget-object v4, v4, Landroidx/work/impl/model/x;->b:Landroidx/work/z0$c;

    .line 55
    sget-object v5, Landroidx/work/z0$c;->ENQUEUED:Landroidx/work/z0$c;

    .line 57
    if-eq v4, v5, :cond_1

    .line 59
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 62
    move-result-object v3

    .line 63
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    iget-object v3, p0, Landroidx/work/impl/background/systemjob/l;->d:Landroidx/work/impl/WorkDatabase;

    .line 68
    invoke-virtual {v3}, Landroidx/room/u1;->n0()V

    .line 71
    goto :goto_1

    .line 72
    :cond_1
    invoke-static {v3}, Landroidx/work/impl/model/d0;->a(Landroidx/work/impl/model/x;)Landroidx/work/impl/model/p;

    .line 75
    move-result-object v4

    .line 76
    iget-object v5, p0, Landroidx/work/impl/background/systemjob/l;->d:Landroidx/work/impl/WorkDatabase;

    .line 78
    invoke-virtual {v5}, Landroidx/work/impl/WorkDatabase;->v0()Landroidx/work/impl/model/m;

    .line 81
    move-result-object v5

    .line 82
    invoke-interface {v5, v4}, Landroidx/work/impl/model/m;->e(Landroidx/work/impl/model/p;)Landroidx/work/impl/model/l;

    .line 85
    move-result-object v5

    .line 86
    if-eqz v5, :cond_2

    .line 88
    iget v6, v5, Landroidx/work/impl/model/l;->c:I

    .line 90
    goto :goto_2

    .line 91
    :cond_2
    iget-object v6, p0, Landroidx/work/impl/background/systemjob/l;->e:Landroidx/work/c;

    .line 93
    invoke-virtual {v6}, Landroidx/work/c;->i()I

    .line 96
    move-result v6

    .line 97
    iget-object v7, p0, Landroidx/work/impl/background/systemjob/l;->e:Landroidx/work/c;

    .line 99
    invoke-virtual {v7}, Landroidx/work/c;->g()I

    .line 102
    move-result v7

    .line 103
    invoke-virtual {v0, v6, v7}, Landroidx/work/impl/utils/p;->e(II)I

    .line 106
    move-result v6

    .line 107
    :goto_2
    if-nez v5, :cond_3

    .line 109
    invoke-static {v4, v6}, Landroidx/work/impl/model/o;->a(Landroidx/work/impl/model/p;I)Landroidx/work/impl/model/l;

    .line 112
    move-result-object v4

    .line 113
    iget-object v5, p0, Landroidx/work/impl/background/systemjob/l;->d:Landroidx/work/impl/WorkDatabase;

    .line 115
    invoke-virtual {v5}, Landroidx/work/impl/WorkDatabase;->v0()Landroidx/work/impl/model/m;

    .line 118
    move-result-object v5

    .line 119
    invoke-interface {v5, v4}, Landroidx/work/impl/model/m;->d(Landroidx/work/impl/model/l;)V

    .line 122
    :cond_3
    invoke-virtual {p0, v3, v6}, Landroidx/work/impl/background/systemjob/l;->j(Landroidx/work/impl/model/x;I)V

    .line 125
    iget-object v3, p0, Landroidx/work/impl/background/systemjob/l;->d:Landroidx/work/impl/WorkDatabase;

    .line 127
    invoke-virtual {v3}, Landroidx/room/u1;->n0()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 130
    goto :goto_1

    .line 131
    :goto_3
    add-int/lit8 v2, v2, 0x1

    .line 133
    goto :goto_0

    .line 134
    :goto_4
    iget-object v0, p0, Landroidx/work/impl/background/systemjob/l;->d:Landroidx/work/impl/WorkDatabase;

    .line 136
    invoke-virtual {v0}, Landroidx/room/u1;->t()V

    .line 139
    throw p1

    .line 140
    :cond_4
    return-void
.end method

.method public j(Landroidx/work/impl/model/x;I)V
    .locals 2
    .param p1    # Landroidx/work/impl/model/x;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "workSpec",
            "jobId"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/background/systemjob/l;->c:Landroidx/work/impl/background/systemjob/j;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/work/impl/background/systemjob/j;->a(Landroidx/work/impl/model/x;I)Landroid/app/job/JobInfo;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    :try_start_0
    iget-object v1, p0, Landroidx/work/impl/background/systemjob/l;->b:Landroid/app/job/JobScheduler;

    .line 16
    invoke-virtual {v1, v0}, Landroid/app/job/JobScheduler;->schedule(Landroid/app/job/JobInfo;)I

    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_0

    .line 22
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    iget-boolean v0, p1, Landroidx/work/impl/model/x;->q:Z

    .line 31
    if-eqz v0, :cond_0

    .line 33
    iget-object v0, p1, Landroidx/work/impl/model/x;->r:Landroidx/work/o0;

    .line 35
    sget-object v1, Landroidx/work/o0;->RUN_AS_NON_EXPEDITED_WORK_REQUEST:Landroidx/work/o0;

    .line 37
    if-ne v0, v1, :cond_0

    .line 39
    const/4 v0, 0x0

    .line 40
    iput-boolean v0, p1, Landroidx/work/impl/model/x;->q:Z

    .line 42
    const-string v0, "Scheduling a non-expedited job (work ID %s)"

    .line 44
    iget-object v1, p1, Landroidx/work/impl/model/x;->a:Ljava/lang/String;

    .line 46
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 49
    move-result-object v1

    .line 50
    invoke-static {v0, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 53
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    invoke-virtual {p0, p1, p2}, Landroidx/work/impl/background/systemjob/l;->j(Landroidx/work/impl/model/x;I)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 63
    return-void

    .line 64
    :catch_0
    move-exception p1

    .line 65
    goto :goto_0

    .line 66
    :catchall_0
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 69
    move-result-object p2

    .line 70
    invoke-virtual {p1}, Landroidx/work/impl/model/x;->toString()Ljava/lang/String;

    .line 73
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 76
    goto :goto_1

    .line 77
    :goto_0
    iget-object p2, p0, Landroidx/work/impl/background/systemjob/l;->a:Landroid/content/Context;

    .line 79
    iget-object v0, p0, Landroidx/work/impl/background/systemjob/l;->d:Landroidx/work/impl/WorkDatabase;

    .line 81
    iget-object v1, p0, Landroidx/work/impl/background/systemjob/l;->e:Landroidx/work/c;

    .line 83
    invoke-static {p2, v0, v1}, Landroidx/work/impl/background/systemjob/e;->a(Landroid/content/Context;Landroidx/work/impl/WorkDatabase;Landroidx/work/c;)Ljava/lang/String;

    .line 86
    move-result-object p2

    .line 87
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 90
    move-result-object v0

    .line 91
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 94
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 96
    invoke-direct {v0, p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 99
    iget-object p1, p0, Landroidx/work/impl/background/systemjob/l;->e:Landroidx/work/c;

    .line 101
    invoke-virtual {p1}, Landroidx/work/c;->l()Landroidx/core/util/e;

    .line 104
    move-result-object p1

    .line 105
    if-eqz p1, :cond_1

    .line 107
    invoke-interface {p1, v0}, Landroidx/core/util/e;->accept(Ljava/lang/Object;)V

    .line 110
    :cond_0
    :goto_1
    return-void

    .line 111
    :cond_1
    throw v0
.end method
