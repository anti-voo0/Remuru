.class public Landroidx/work/impl/utils/ForceStopRunnable;
.super Ljava/lang/Object;
.source "ForceStopRunnable.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/work/impl/utils/ForceStopRunnable$BroadcastReceiver;
    }
.end annotation


# static fields
.field private static final e:Ljava/lang/String;

.field static final f:Ljava/lang/String;
    .annotation build Landroidx/annotation/m1;
    .end annotation
.end field

.field static final g:I = 0x3
    .annotation build Landroidx/annotation/m1;
    .end annotation
.end field

.field private static final h:I = -0x1

.field private static final i:J = 0x12cL

.field private static final j:J


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Landroidx/work/impl/c1;

.field private final c:Landroidx/work/impl/utils/h0;

.field private d:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    const-string v0, "ACTION_FORCE_STOP_RESCHEDULE"

    sput-object v0, Landroidx/work/impl/utils/ForceStopRunnable;->f:Ljava/lang/String;

    .line 1
    const-string v0, "ForceStopRunnable"

    .line 3
    invoke-static {v0}, Landroidx/work/d0;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Landroidx/work/impl/utils/ForceStopRunnable;->e:Ljava/lang/String;

    .line 9
    sget-object v0, Ljava/util/concurrent/TimeUnit;->DAYS:Ljava/util/concurrent/TimeUnit;

    .line 11
    const-wide/16 v1, 0xe42

    .line 13
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 16
    move-result-wide v0

    .line 17
    sput-wide v0, Landroidx/work/impl/utils/ForceStopRunnable;->j:J

    .line 19
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/work/impl/c1;)V
    .locals 0
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/work/impl/c1;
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
            "workManager"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Landroidx/work/impl/utils/ForceStopRunnable;->a:Landroid/content/Context;

    .line 10
    iput-object p2, p0, Landroidx/work/impl/utils/ForceStopRunnable;->b:Landroidx/work/impl/c1;

    .line 12
    invoke-virtual {p2}, Landroidx/work/impl/c1;->P()Landroidx/work/impl/utils/h0;

    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, Landroidx/work/impl/utils/ForceStopRunnable;->c:Landroidx/work/impl/utils/h0;

    .line 18
    const/4 p1, 0x0

    .line 19
    iput p1, p0, Landroidx/work/impl/utils/ForceStopRunnable;->d:I

    .line 21
    return-void
.end method

.method static c(Landroid/content/Context;)Landroid/content/Intent;
    .locals 3
    .annotation build Landroidx/annotation/m1;
    .end annotation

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
    new-instance v0, Landroid/content/Intent;

    .line 3
    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 6
    new-instance v1, Landroid/content/ComponentName;

    .line 8
    const-class v2, Landroidx/work/impl/utils/ForceStopRunnable$BroadcastReceiver;

    .line 10
    invoke-direct {v1, p0, v2}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 13
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 16
    const-string p0, "ACTION_FORCE_STOP_RESCHEDULE"

    .line 18
    invoke-virtual {v0, p0}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 21
    return-object v0
.end method

.method private static d(Landroid/content/Context;I)Landroid/app/PendingIntent;
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "context",
            "flags"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/work/impl/utils/ForceStopRunnable;->c(Landroid/content/Context;)Landroid/content/Intent;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, -0x1

    .line 6
    invoke-static {p0, v1, v0, p1}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method static g(Landroid/content/Context;)V
    .locals 5
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ClassVerificationFailure"
        }
    .end annotation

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
    const-string v0, "alarm"

    .line 3
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/app/AlarmManager;

    .line 9
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 11
    const/16 v2, 0x1f

    .line 13
    if-lt v1, v2, :cond_0

    .line 15
    const/high16 v1, 0xa000000

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/high16 v1, 0x8000000

    .line 20
    :goto_0
    invoke-static {p0, v1}, Landroidx/work/impl/utils/ForceStopRunnable;->d(Landroid/content/Context;I)Landroid/app/PendingIntent;

    .line 23
    move-result-object p0

    .line 24
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 27
    move-result-wide v1

    .line 28
    sget-wide v3, Landroidx/work/impl/utils/ForceStopRunnable;->j:J

    .line 30
    add-long/2addr v1, v3

    .line 31
    if-eqz v0, :cond_1

    .line 33
    const/4 v3, 0x0

    .line 34
    invoke-virtual {v0, v3, v1, v2, p0}, Landroid/app/AlarmManager;->setExact(IJLandroid/app/PendingIntent;)V

    .line 37
    :cond_1
    return-void
.end method


# virtual methods
.method public a()Z
    .locals 12
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/utils/ForceStopRunnable;->a:Landroid/content/Context;

    .line 3
    iget-object v1, p0, Landroidx/work/impl/utils/ForceStopRunnable;->b:Landroidx/work/impl/c1;

    .line 5
    invoke-virtual {v1}, Landroidx/work/impl/c1;->U()Landroidx/work/impl/WorkDatabase;

    .line 8
    move-result-object v1

    .line 9
    invoke-static {v0, v1}, Landroidx/work/impl/background/systemjob/l;->i(Landroid/content/Context;Landroidx/work/impl/WorkDatabase;)Z

    .line 12
    move-result v0

    .line 13
    iget-object v1, p0, Landroidx/work/impl/utils/ForceStopRunnable;->b:Landroidx/work/impl/c1;

    .line 15
    invoke-virtual {v1}, Landroidx/work/impl/c1;->U()Landroidx/work/impl/WorkDatabase;

    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v1}, Landroidx/work/impl/WorkDatabase;->y0()Landroidx/work/impl/model/y;

    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v1}, Landroidx/work/impl/WorkDatabase;->x0()Landroidx/work/impl/model/u;

    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {v1}, Landroidx/room/u1;->j()V

    .line 30
    :try_start_0
    invoke-interface {v2}, Landroidx/work/impl/model/y;->O()Ljava/util/List;

    .line 33
    move-result-object v4

    .line 34
    move-object v5, v4

    .line 35
    check-cast v5, Ljava/util/ArrayList;

    .line 37
    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    .line 40
    move-result v5

    .line 41
    const/4 v6, 0x0

    .line 42
    if-nez v5, :cond_0

    .line 44
    check-cast v4, Ljava/util/ArrayList;

    .line 46
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 49
    move-result v7

    .line 50
    move v8, v6

    .line 51
    :goto_0
    if-ge v8, v7, :cond_0

    .line 53
    invoke-virtual {v4, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 56
    move-result-object v9

    .line 57
    add-int/lit8 v8, v8, 0x1

    .line 59
    check-cast v9, Landroidx/work/impl/model/x;

    .line 61
    sget-object v10, Landroidx/work/z0$c;->ENQUEUED:Landroidx/work/z0$c;

    .line 63
    iget-object v11, v9, Landroidx/work/impl/model/x;->a:Ljava/lang/String;

    .line 65
    invoke-interface {v2, v10, v11}, Landroidx/work/impl/model/y;->q(Landroidx/work/z0$c;Ljava/lang/String;)I

    .line 68
    iget-object v10, v9, Landroidx/work/impl/model/x;->a:Ljava/lang/String;

    .line 70
    const/16 v11, -0x200

    .line 72
    invoke-interface {v2, v10, v11}, Landroidx/work/impl/model/y;->a(Ljava/lang/String;I)V

    .line 75
    iget-object v9, v9, Landroidx/work/impl/model/x;->a:Ljava/lang/String;

    .line 77
    const-wide/16 v10, -0x1

    .line 79
    invoke-interface {v2, v9, v10, v11}, Landroidx/work/impl/model/y;->J(Ljava/lang/String;J)I

    .line 82
    goto :goto_0

    .line 83
    :catchall_0
    move-exception v0

    .line 84
    goto :goto_2

    .line 85
    :cond_0
    invoke-interface {v3}, Landroidx/work/impl/model/u;->j()V

    .line 88
    invoke-virtual {v1}, Landroidx/room/u1;->n0()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 91
    invoke-virtual {v1}, Landroidx/room/u1;->t()V

    .line 94
    if-eqz v5, :cond_2

    .line 96
    if-eqz v0, :cond_1

    .line 98
    goto :goto_1

    .line 99
    :cond_1
    return v6

    .line 100
    :cond_2
    :goto_1
    const/4 v0, 0x1

    .line 101
    return v0

    .line 102
    :goto_2
    invoke-virtual {v1}, Landroidx/room/u1;->t()V

    .line 105
    throw v0
.end method

.method public b()V
    .locals 3
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/work/impl/utils/ForceStopRunnable;->a()Z

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroidx/work/impl/utils/ForceStopRunnable;->h()Z

    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 11
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    iget-object v0, p0, Landroidx/work/impl/utils/ForceStopRunnable;->b:Landroidx/work/impl/c1;

    .line 20
    invoke-virtual {v0}, Landroidx/work/impl/c1;->Z()V

    .line 23
    iget-object v0, p0, Landroidx/work/impl/utils/ForceStopRunnable;->b:Landroidx/work/impl/c1;

    .line 25
    invoke-virtual {v0}, Landroidx/work/impl/c1;->P()Landroidx/work/impl/utils/h0;

    .line 28
    move-result-object v0

    .line 29
    const/4 v1, 0x0

    .line 30
    invoke-virtual {v0, v1}, Landroidx/work/impl/utils/h0;->i(Z)V

    .line 33
    return-void

    .line 34
    :cond_0
    invoke-virtual {p0}, Landroidx/work/impl/utils/ForceStopRunnable;->e()Z

    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_1

    .line 40
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    iget-object v0, p0, Landroidx/work/impl/utils/ForceStopRunnable;->b:Landroidx/work/impl/c1;

    .line 49
    invoke-virtual {v0}, Landroidx/work/impl/c1;->Z()V

    .line 52
    iget-object v0, p0, Landroidx/work/impl/utils/ForceStopRunnable;->c:Landroidx/work/impl/utils/h0;

    .line 54
    iget-object v1, p0, Landroidx/work/impl/utils/ForceStopRunnable;->b:Landroidx/work/impl/c1;

    .line 56
    invoke-virtual {v1}, Landroidx/work/impl/c1;->o()Landroidx/work/c;

    .line 59
    move-result-object v1

    .line 60
    invoke-virtual {v1}, Landroidx/work/c;->a()Landroidx/work/b;

    .line 63
    move-result-object v1

    .line 64
    invoke-interface {v1}, Landroidx/work/b;->currentTimeMillis()J

    .line 67
    move-result-wide v1

    .line 68
    invoke-virtual {v0, v1, v2}, Landroidx/work/impl/utils/h0;->h(J)V

    .line 71
    return-void

    .line 72
    :cond_1
    if-eqz v0, :cond_2

    .line 74
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 77
    move-result-object v0

    .line 78
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 81
    iget-object v0, p0, Landroidx/work/impl/utils/ForceStopRunnable;->b:Landroidx/work/impl/c1;

    .line 83
    invoke-virtual {v0}, Landroidx/work/impl/c1;->o()Landroidx/work/c;

    .line 86
    move-result-object v0

    .line 87
    iget-object v1, p0, Landroidx/work/impl/utils/ForceStopRunnable;->b:Landroidx/work/impl/c1;

    .line 89
    invoke-virtual {v1}, Landroidx/work/impl/c1;->U()Landroidx/work/impl/WorkDatabase;

    .line 92
    move-result-object v1

    .line 93
    iget-object v2, p0, Landroidx/work/impl/utils/ForceStopRunnable;->b:Landroidx/work/impl/c1;

    .line 95
    invoke-virtual {v2}, Landroidx/work/impl/c1;->S()Ljava/util/List;

    .line 98
    move-result-object v2

    .line 99
    invoke-static {v0, v1, v2}, Landroidx/work/impl/y;->f(Landroidx/work/c;Landroidx/work/impl/WorkDatabase;Ljava/util/List;)V

    .line 102
    :cond_2
    return-void
.end method

.method public e()Z
    .locals 9
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ClassVerificationFailure"
        }
    .end annotation

    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    :try_start_0
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 4
    const/16 v2, 0x1f

    .line 6
    if-lt v1, v2, :cond_0

    .line 8
    const/high16 v2, 0x22000000

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/high16 v2, 0x20000000

    .line 13
    :goto_0
    iget-object v3, p0, Landroidx/work/impl/utils/ForceStopRunnable;->a:Landroid/content/Context;

    .line 15
    invoke-static {v3, v2}, Landroidx/work/impl/utils/ForceStopRunnable;->d(Landroid/content/Context;I)Landroid/app/PendingIntent;

    .line 18
    move-result-object v2

    .line 19
    const/16 v3, 0x1e

    .line 21
    const/4 v4, 0x0

    .line 22
    if-lt v1, v3, :cond_3

    .line 24
    if-eqz v2, :cond_1

    .line 26
    invoke-virtual {v2}, Landroid/app/PendingIntent;->cancel()V

    .line 29
    :cond_1
    iget-object v1, p0, Landroidx/work/impl/utils/ForceStopRunnable;->a:Landroid/content/Context;

    .line 31
    const-string v2, "activity"

    .line 33
    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 36
    move-result-object v1

    .line 37
    check-cast v1, Landroid/app/ActivityManager;

    .line 39
    const/4 v2, 0x0

    .line 40
    invoke-static {v1, v2, v4, v4}, Landroidx/work/impl/utils/j;->a(Landroid/app/ActivityManager;Ljava/lang/String;II)Ljava/util/List;

    .line 43
    move-result-object v1

    .line 44
    if-eqz v1, :cond_4

    .line 46
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 49
    move-result v2

    .line 50
    if-nez v2, :cond_4

    .line 52
    iget-object v2, p0, Landroidx/work/impl/utils/ForceStopRunnable;->c:Landroidx/work/impl/utils/h0;

    .line 54
    invoke-virtual {v2}, Landroidx/work/impl/utils/h0;->d()J

    .line 57
    move-result-wide v2

    .line 58
    move v5, v4

    .line 59
    :goto_1
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 62
    move-result v6

    .line 63
    if-ge v5, v6, :cond_4

    .line 65
    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 68
    move-result-object v6

    .line 69
    invoke-static {v6}, Landroidx/work/impl/utils/k;->a(Ljava/lang/Object;)Landroid/app/ApplicationExitInfo;

    .line 72
    move-result-object v6

    .line 73
    invoke-static {v6}, Landroidx/work/impl/utils/l;->a(Landroid/app/ApplicationExitInfo;)I

    .line 76
    move-result v7

    .line 77
    const/16 v8, 0xa

    .line 79
    if-ne v7, v8, :cond_2

    .line 81
    invoke-static {v6}, Landroidx/work/impl/utils/m;->a(Landroid/app/ApplicationExitInfo;)J

    .line 84
    move-result-wide v6

    .line 85
    cmp-long v6, v6, v2

    .line 87
    if-ltz v6, :cond_2

    .line 89
    return v0

    .line 90
    :cond_2
    add-int/lit8 v5, v5, 0x1

    .line 92
    goto :goto_1

    .line 93
    :cond_3
    if-nez v2, :cond_4

    .line 95
    iget-object v1, p0, Landroidx/work/impl/utils/ForceStopRunnable;->a:Landroid/content/Context;

    .line 97
    invoke-static {v1}, Landroidx/work/impl/utils/ForceStopRunnable;->g(Landroid/content/Context;)V
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 100
    return v0

    .line 101
    :cond_4
    return v4

    .line 102
    :catch_0
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 105
    move-result-object v1

    .line 106
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 109
    return v0
.end method

.method public f()Z
    .locals 2
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/utils/ForceStopRunnable;->b:Landroidx/work/impl/c1;

    .line 3
    invoke-virtual {v0}, Landroidx/work/impl/c1;->o()Landroidx/work/c;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/work/c;->c()Ljava/lang/String;

    .line 10
    move-result-object v1

    .line 11
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 17
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    const/4 v0, 0x1

    .line 25
    return v0

    .line 26
    :cond_0
    iget-object v1, p0, Landroidx/work/impl/utils/ForceStopRunnable;->a:Landroid/content/Context;

    .line 28
    invoke-static {v1, v0}, Landroidx/work/impl/utils/i0;->b(Landroid/content/Context;Landroidx/work/c;)Z

    .line 31
    move-result v0

    .line 32
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    return v0
.end method

.method public h()Z
    .locals 1
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/utils/ForceStopRunnable;->b:Landroidx/work/impl/c1;

    .line 3
    invoke-virtual {v0}, Landroidx/work/impl/c1;->P()Landroidx/work/impl/utils/h0;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/work/impl/utils/h0;->e()Z

    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public i(J)V
    .locals 0
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "duration"
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    invoke-static {p1, p2}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    :catch_0
    return-void
.end method

.method public run()V
    .locals 4

    .prologue
    .line 1
    :try_start_0
    invoke-virtual {p0}, Landroidx/work/impl/utils/ForceStopRunnable;->f()Z

    .line 4
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    if-nez v0, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/work/impl/utils/ForceStopRunnable;->b:Landroidx/work/impl/c1;

    .line 9
    invoke-virtual {v0}, Landroidx/work/impl/c1;->Y()V

    .line 12
    return-void

    .line 13
    :cond_0
    :goto_0
    :try_start_1
    iget-object v0, p0, Landroidx/work/impl/utils/ForceStopRunnable;->a:Landroid/content/Context;

    .line 15
    invoke-static {v0}, Landroidx/work/impl/k0;->d(Landroid/content/Context;)V
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_8
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 18
    :try_start_2
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 25
    :try_start_3
    invoke-virtual {p0}, Landroidx/work/impl/utils/ForceStopRunnable;->b()V
    :try_end_3
    .catch Landroid/database/sqlite/SQLiteAccessPermException; {:try_start_3 .. :try_end_3} :catch_7
    .catch Landroid/database/sqlite/SQLiteCantOpenDatabaseException; {:try_start_3 .. :try_end_3} :catch_6
    .catch Landroid/database/sqlite/SQLiteConstraintException; {:try_start_3 .. :try_end_3} :catch_5
    .catch Landroid/database/sqlite/SQLiteDatabaseCorruptException; {:try_start_3 .. :try_end_3} :catch_4
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_3 .. :try_end_3} :catch_3
    .catch Landroid/database/sqlite/SQLiteDiskIOException; {:try_start_3 .. :try_end_3} :catch_2
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Landroid/database/sqlite/SQLiteTableLockedException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 28
    goto/16 :goto_3

    .line 30
    :catchall_0
    move-exception v0

    .line 31
    goto/16 :goto_4

    .line 33
    :catch_0
    move-exception v0

    .line 34
    goto :goto_1

    .line 35
    :catch_1
    move-exception v0

    .line 36
    goto :goto_1

    .line 37
    :catch_2
    move-exception v0

    .line 38
    goto :goto_1

    .line 39
    :catch_3
    move-exception v0

    .line 40
    goto :goto_1

    .line 41
    :catch_4
    move-exception v0

    .line 42
    goto :goto_1

    .line 43
    :catch_5
    move-exception v0

    .line 44
    goto :goto_1

    .line 45
    :catch_6
    move-exception v0

    .line 46
    goto :goto_1

    .line 47
    :catch_7
    move-exception v0

    .line 48
    :goto_1
    :try_start_4
    iget v1, p0, Landroidx/work/impl/utils/ForceStopRunnable;->d:I

    .line 50
    add-int/lit8 v1, v1, 0x1

    .line 52
    iput v1, p0, Landroidx/work/impl/utils/ForceStopRunnable;->d:I

    .line 54
    const/4 v2, 0x3

    .line 55
    if-lt v1, v2, :cond_3

    .line 57
    iget-object v1, p0, Landroidx/work/impl/utils/ForceStopRunnable;->a:Landroid/content/Context;

    .line 59
    invoke-static {v1}, Landroidx/core/os/t0;->a(Landroid/content/Context;)Z

    .line 62
    move-result v1

    .line 63
    if-eqz v1, :cond_1

    .line 65
    const-string v1, "The file system on the device is in a bad state. WorkManager cannot access the app\'s internal data store."

    .line 67
    goto :goto_2

    .line 68
    :cond_1
    const-string v1, "WorkManager can\'t be accessed from direct boot, because credential encrypted storage isn\'t accessible.\nDon\'t access or initialise WorkManager from directAware components. See https://developer.android.com/training/articles/direct-boot"

    .line 70
    :goto_2
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 73
    move-result-object v2

    .line 74
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 77
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 79
    invoke-direct {v2, v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 82
    iget-object v0, p0, Landroidx/work/impl/utils/ForceStopRunnable;->b:Landroidx/work/impl/c1;

    .line 84
    invoke-virtual {v0}, Landroidx/work/impl/c1;->o()Landroidx/work/c;

    .line 87
    move-result-object v0

    .line 88
    invoke-virtual {v0}, Landroidx/work/c;->e()Landroidx/core/util/e;

    .line 91
    move-result-object v0

    .line 92
    if-eqz v0, :cond_2

    .line 94
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 97
    move-result-object v1

    .line 98
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 101
    invoke-interface {v0, v2}, Landroidx/core/util/e;->accept(Ljava/lang/Object;)V

    .line 104
    goto :goto_3

    .line 105
    :cond_2
    throw v2

    .line 106
    :cond_3
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 109
    move-result-object v0

    .line 110
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 113
    iget v0, p0, Landroidx/work/impl/utils/ForceStopRunnable;->d:I

    .line 115
    int-to-long v0, v0

    .line 116
    const-wide/16 v2, 0x12c

    .line 118
    mul-long/2addr v0, v2

    .line 119
    invoke-virtual {p0, v0, v1}, Landroidx/work/impl/utils/ForceStopRunnable;->i(J)V

    .line 122
    goto :goto_0

    .line 123
    :catch_8
    move-exception v0

    .line 124
    const-string v1, "Unexpected SQLite exception during migrations"

    .line 126
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 129
    move-result-object v2

    .line 130
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 133
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 135
    invoke-direct {v2, v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 138
    iget-object v0, p0, Landroidx/work/impl/utils/ForceStopRunnable;->b:Landroidx/work/impl/c1;

    .line 140
    invoke-virtual {v0}, Landroidx/work/impl/c1;->o()Landroidx/work/c;

    .line 143
    move-result-object v0

    .line 144
    invoke-virtual {v0}, Landroidx/work/c;->e()Landroidx/core/util/e;

    .line 147
    move-result-object v0

    .line 148
    if-eqz v0, :cond_4

    .line 150
    invoke-interface {v0, v2}, Landroidx/core/util/e;->accept(Ljava/lang/Object;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 153
    :goto_3
    iget-object v0, p0, Landroidx/work/impl/utils/ForceStopRunnable;->b:Landroidx/work/impl/c1;

    .line 155
    invoke-virtual {v0}, Landroidx/work/impl/c1;->Y()V

    .line 158
    return-void

    .line 159
    :cond_4
    :try_start_5
    throw v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 160
    :goto_4
    iget-object v1, p0, Landroidx/work/impl/utils/ForceStopRunnable;->b:Landroidx/work/impl/c1;

    .line 162
    invoke-virtual {v1}, Landroidx/work/impl/c1;->Y()V

    .line 165
    throw v0
.end method
