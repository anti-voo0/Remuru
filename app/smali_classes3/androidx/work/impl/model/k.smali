.class public final Landroidx/work/impl/model/k;
.super Ljava/lang/Object;
.source "RawWorkInfoDao_Impl.java"

# interfaces
.implements Landroidx/work/impl/model/g;


# instance fields
.field private final a:Landroidx/room/u1;


# direct methods
.method public constructor <init>(Landroidx/room/u1;)V
    .locals 0
    .param p1    # Landroidx/room/u1;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "__db"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/work/impl/model/k;->a:Landroidx/room/u1;

    .line 6
    return-void
.end method

.method public static synthetic d(Landroidx/work/impl/model/k;Ljava/util/HashMap;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/work/impl/model/k;->f(Ljava/util/HashMap;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static synthetic e(Landroidx/work/impl/model/k;Ljava/util/HashMap;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/work/impl/model/k;->g(Ljava/util/HashMap;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private f(Ljava/util/HashMap;)V
    .locals 5
    .param p1    # Ljava/util/HashMap;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "_map"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/util/ArrayList<",
            "Landroidx/work/g;",
            ">;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/Set;->isEmpty()Z

    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {p1}, Ljava/util/HashMap;->size()I

    .line 15
    move-result v1

    .line 16
    const/16 v2, 0x3e7

    .line 18
    const/4 v3, 0x1

    .line 19
    if-le v1, v2, :cond_1

    .line 21
    new-instance v0, Landroidx/work/impl/model/j;

    .line 23
    invoke-direct {v0, p0}, Landroidx/work/impl/model/j;-><init>(Landroidx/work/impl/model/k;)V

    .line 26
    invoke-static {p1, v3, v0}, Landroidx/room/util/m;->b(Ljava/util/HashMap;ZLkotlin/jvm/functions/Function1;)V

    .line 29
    return-void

    .line 30
    :cond_1
    const-string v1, "SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN ("

    .line 32
    invoke-static {v1}, Landroidx/compose/material3/ob;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    move-result-object v1

    .line 36
    invoke-interface {v0}, Ljava/util/Set;->size()I

    .line 39
    move-result v2

    .line 40
    invoke-static {v1, v2}, Landroidx/room/util/v;->a(Ljava/lang/StringBuilder;I)V

    .line 43
    const-string v4, ")"

    .line 45
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    move-result-object v1

    .line 52
    invoke-static {v1, v2}, Landroidx/room/j2;->e(Ljava/lang/String;I)Landroidx/room/j2;

    .line 55
    move-result-object v1

    .line 56
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 59
    move-result-object v0

    .line 60
    move v2, v3

    .line 61
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 64
    move-result v4

    .line 65
    if-eqz v4, :cond_2

    .line 67
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 70
    move-result-object v4

    .line 71
    check-cast v4, Ljava/lang/String;

    .line 73
    invoke-virtual {v1, v2, v4}, Landroidx/room/j2;->E1(ILjava/lang/String;)V

    .line 76
    add-int/2addr v2, v3

    .line 77
    goto :goto_0

    .line 78
    :cond_2
    iget-object v0, p0, Landroidx/work/impl/model/k;->a:Landroidx/room/u1;

    .line 80
    const/4 v2, 0x0

    .line 81
    const/4 v3, 0x0

    .line 82
    invoke-static {v0, v1, v3, v2}, Landroidx/room/util/c;->l(Landroidx/room/u1;Lv3/g;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 85
    move-result-object v0

    .line 86
    :try_start_0
    const-string v1, "work_spec_id"

    .line 88
    invoke-static {v0, v1}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 91
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 92
    const/4 v2, -0x1

    .line 93
    if-ne v1, v2, :cond_3

    .line 95
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 98
    return-void

    .line 99
    :cond_3
    :goto_1
    :try_start_1
    invoke-interface {v0}, Landroid/database/Cursor;->moveToNext()Z

    .line 102
    move-result v2

    .line 103
    if-eqz v2, :cond_4

    .line 105
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 108
    move-result-object v2

    .line 109
    invoke-virtual {p1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    move-result-object v2

    .line 113
    check-cast v2, Ljava/util/ArrayList;

    .line 115
    if-eqz v2, :cond_3

    .line 117
    invoke-interface {v0, v3}, Landroid/database/Cursor;->getBlob(I)[B

    .line 120
    move-result-object v4

    .line 121
    invoke-static {v4}, Landroidx/work/g;->b([B)Landroidx/work/g;

    .line 124
    move-result-object v4

    .line 125
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 128
    goto :goto_1

    .line 129
    :catchall_0
    move-exception p1

    .line 130
    goto :goto_2

    .line 131
    :cond_4
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 134
    return-void

    .line 135
    :goto_2
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 138
    throw p1
.end method

.method private g(Ljava/util/HashMap;)V
    .locals 5
    .param p1    # Ljava/util/HashMap;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "_map"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/Set;->isEmpty()Z

    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {p1}, Ljava/util/HashMap;->size()I

    .line 15
    move-result v1

    .line 16
    const/16 v2, 0x3e7

    .line 18
    const/4 v3, 0x1

    .line 19
    if-le v1, v2, :cond_1

    .line 21
    new-instance v0, Landroidx/work/impl/model/i;

    .line 23
    invoke-direct {v0, p0}, Landroidx/work/impl/model/i;-><init>(Landroidx/work/impl/model/k;)V

    .line 26
    invoke-static {p1, v3, v0}, Landroidx/room/util/m;->b(Ljava/util/HashMap;ZLkotlin/jvm/functions/Function1;)V

    .line 29
    return-void

    .line 30
    :cond_1
    const-string v1, "SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN ("

    .line 32
    invoke-static {v1}, Landroidx/compose/material3/ob;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    move-result-object v1

    .line 36
    invoke-interface {v0}, Ljava/util/Set;->size()I

    .line 39
    move-result v2

    .line 40
    invoke-static {v1, v2}, Landroidx/room/util/v;->a(Ljava/lang/StringBuilder;I)V

    .line 43
    const-string v4, ")"

    .line 45
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    move-result-object v1

    .line 52
    invoke-static {v1, v2}, Landroidx/room/j2;->e(Ljava/lang/String;I)Landroidx/room/j2;

    .line 55
    move-result-object v1

    .line 56
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 59
    move-result-object v0

    .line 60
    move v2, v3

    .line 61
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 64
    move-result v4

    .line 65
    if-eqz v4, :cond_2

    .line 67
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 70
    move-result-object v4

    .line 71
    check-cast v4, Ljava/lang/String;

    .line 73
    invoke-virtual {v1, v2, v4}, Landroidx/room/j2;->E1(ILjava/lang/String;)V

    .line 76
    add-int/2addr v2, v3

    .line 77
    goto :goto_0

    .line 78
    :cond_2
    iget-object v0, p0, Landroidx/work/impl/model/k;->a:Landroidx/room/u1;

    .line 80
    const/4 v2, 0x0

    .line 81
    const/4 v3, 0x0

    .line 82
    invoke-static {v0, v1, v3, v2}, Landroidx/room/util/c;->l(Landroidx/room/u1;Lv3/g;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 85
    move-result-object v0

    .line 86
    :try_start_0
    const-string v1, "work_spec_id"

    .line 88
    invoke-static {v0, v1}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 91
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 92
    const/4 v2, -0x1

    .line 93
    if-ne v1, v2, :cond_3

    .line 95
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 98
    return-void

    .line 99
    :cond_3
    :goto_1
    :try_start_1
    invoke-interface {v0}, Landroid/database/Cursor;->moveToNext()Z

    .line 102
    move-result v2

    .line 103
    if-eqz v2, :cond_4

    .line 105
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 108
    move-result-object v2

    .line 109
    invoke-virtual {p1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    move-result-object v2

    .line 113
    check-cast v2, Ljava/util/ArrayList;

    .line 115
    if-eqz v2, :cond_3

    .line 117
    invoke-interface {v0, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 120
    move-result-object v4

    .line 121
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 124
    goto :goto_1

    .line 125
    :catchall_0
    move-exception p1

    .line 126
    goto :goto_2

    .line 127
    :cond_4
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 130
    return-void

    .line 131
    :goto_2
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 134
    throw p1
.end method

.method static synthetic h(Landroidx/work/impl/model/k;)Landroidx/room/u1;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/work/impl/model/k;->a:Landroidx/room/u1;

    .line 3
    return-object p0
.end method

.method static synthetic i(Landroidx/work/impl/model/k;Ljava/util/HashMap;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/work/impl/model/k;->g(Ljava/util/HashMap;)V

    .line 4
    return-void
.end method

.method static synthetic j(Landroidx/work/impl/model/k;Ljava/util/HashMap;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/work/impl/model/k;->f(Ljava/util/HashMap;)V

    .line 4
    return-void
.end method

.method public static k()Ljava/util/List;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Class<",
            "*>;>;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 3
    return-object v0
.end method


# virtual methods
.method public a(Lv3/g;)Lkotlinx/coroutines/flow/i;
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "query"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lv3/g;",
            ")",
            "Lkotlinx/coroutines/flow/i<",
            "Ljava/util/List<",
            "Landroidx/work/impl/model/x$c;",
            ">;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/model/k;->a:Landroidx/room/u1;

    .line 3
    const-string v1, "WorkProgress"

    .line 5
    const-string v2, "WorkSpec"

    .line 7
    const-string v3, "WorkTag"

    .line 9
    filled-new-array {v3, v1, v2}, [Ljava/lang/String;

    .line 12
    move-result-object v1

    .line 13
    new-instance v2, Landroidx/work/impl/model/k$b;

    .line 15
    invoke-direct {v2, p0, p1}, Landroidx/work/impl/model/k$b;-><init>(Landroidx/work/impl/model/k;Lv3/g;)V

    .line 18
    sget-object p1, Landroidx/room/m;->a:Landroidx/room/m$a;

    .line 20
    const/4 v3, 0x0

    .line 21
    invoke-virtual {p1, v0, v3, v1, v2}, Landroidx/room/m$a;->b(Landroidx/room/u1;Z[Ljava/lang/String;Ljava/util/concurrent/Callable;)Lkotlinx/coroutines/flow/i;

    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method

.method public b(Lv3/g;)Landroidx/lifecycle/v0;
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "query"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lv3/g;",
            ")",
            "Landroidx/lifecycle/v0<",
            "Ljava/util/List<",
            "Landroidx/work/impl/model/x$c;",
            ">;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/model/k;->a:Landroidx/room/u1;

    .line 3
    invoke-virtual {v0}, Landroidx/room/u1;->y()Landroidx/room/s0;

    .line 6
    move-result-object v0

    .line 7
    const-string v1, "WorkSpec"

    .line 9
    const-string v2, "WorkTag"

    .line 11
    const-string v3, "WorkProgress"

    .line 13
    filled-new-array {v2, v3, v1}, [Ljava/lang/String;

    .line 16
    move-result-object v1

    .line 17
    new-instance v2, Landroidx/work/impl/model/k$a;

    .line 19
    invoke-direct {v2, p0, p1}, Landroidx/work/impl/model/k$a;-><init>(Landroidx/work/impl/model/k;Lv3/g;)V

    .line 22
    const/4 p1, 0x0

    .line 23
    invoke-virtual {v0, v1, p1, v2}, Landroidx/room/s0;->r([Ljava/lang/String;ZLjava/util/concurrent/Callable;)Landroidx/lifecycle/v0;

    .line 26
    move-result-object p1

    .line 27
    return-object p1
.end method

.method public c(Lv3/g;)Ljava/util/List;
    .locals 63
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "query"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lv3/g;",
            ")",
            "Ljava/util/List<",
            "Landroidx/work/impl/model/x$c;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    iget-object v0, v1, Landroidx/work/impl/model/k;->a:Landroidx/room/u1;

    .line 5
    invoke-virtual {v0}, Landroidx/room/u1;->i()V

    .line 8
    iget-object v0, v1, Landroidx/work/impl/model/k;->a:Landroidx/room/u1;

    .line 10
    const/4 v2, 0x1

    .line 11
    const/4 v3, 0x0

    .line 12
    move-object/from16 v4, p1

    .line 14
    invoke-static {v0, v4, v2, v3}, Landroidx/room/util/c;->l(Landroidx/room/u1;Lv3/g;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 17
    move-result-object v4

    .line 18
    :try_start_0
    const-string v0, "id"

    .line 20
    invoke-static {v4, v0}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 23
    move-result v0

    .line 24
    const-string v5, "state"

    .line 26
    invoke-static {v4, v5}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 29
    move-result v5

    .line 30
    const-string v6, "output"

    .line 32
    invoke-static {v4, v6}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 35
    move-result v6

    .line 36
    const-string v7, "initial_delay"

    .line 38
    invoke-static {v4, v7}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 41
    move-result v7

    .line 42
    const-string v8, "interval_duration"

    .line 44
    invoke-static {v4, v8}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 47
    move-result v8

    .line 48
    const-string v9, "flex_duration"

    .line 50
    invoke-static {v4, v9}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 53
    move-result v9

    .line 54
    const-string v10, "run_attempt_count"

    .line 56
    invoke-static {v4, v10}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 59
    move-result v10

    .line 60
    const-string v11, "backoff_policy"

    .line 62
    invoke-static {v4, v11}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 65
    move-result v11

    .line 66
    const-string v12, "backoff_delay_duration"

    .line 68
    invoke-static {v4, v12}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 71
    move-result v12

    .line 72
    const-string v13, "last_enqueue_time"

    .line 74
    invoke-static {v4, v13}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 77
    move-result v13

    .line 78
    const-string v14, "period_count"

    .line 80
    invoke-static {v4, v14}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 83
    move-result v14

    .line 84
    const-string v15, "generation"

    .line 86
    invoke-static {v4, v15}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 89
    move-result v15

    .line 90
    const-string v2, "next_schedule_time_override"

    .line 92
    invoke-static {v4, v2}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 95
    move-result v2

    .line 96
    const-string v3, "stop_reason"

    .line 98
    invoke-static {v4, v3}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 101
    move-result v3

    .line 102
    move/from16 p1, v3

    .line 104
    const-string v3, "required_network_type"

    .line 106
    invoke-static {v4, v3}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 109
    move-result v3

    .line 110
    move/from16 v16, v3

    .line 112
    const-string v3, "required_network_request"

    .line 114
    invoke-static {v4, v3}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 117
    move-result v3

    .line 118
    move/from16 v17, v3

    .line 120
    const-string v3, "requires_charging"

    .line 122
    invoke-static {v4, v3}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 125
    move-result v3

    .line 126
    move/from16 v18, v3

    .line 128
    const-string v3, "requires_device_idle"

    .line 130
    invoke-static {v4, v3}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 133
    move-result v3

    .line 134
    move/from16 v19, v3

    .line 136
    const-string v3, "requires_battery_not_low"

    .line 138
    invoke-static {v4, v3}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 141
    move-result v3

    .line 142
    move/from16 v20, v3

    .line 144
    const-string v3, "requires_storage_not_low"

    .line 146
    invoke-static {v4, v3}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 149
    move-result v3

    .line 150
    move/from16 v21, v3

    .line 152
    const-string v3, "trigger_content_update_delay"

    .line 154
    invoke-static {v4, v3}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 157
    move-result v3

    .line 158
    move/from16 v22, v3

    .line 160
    const-string v3, "trigger_max_content_delay"

    .line 162
    invoke-static {v4, v3}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 165
    move-result v3

    .line 166
    move/from16 v23, v3

    .line 168
    const-string v3, "content_uri_triggers"

    .line 170
    invoke-static {v4, v3}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 173
    move-result v3

    .line 174
    move/from16 v24, v3

    .line 176
    new-instance v3, Ljava/util/HashMap;

    .line 178
    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    .line 181
    move/from16 v25, v2

    .line 183
    new-instance v2, Ljava/util/HashMap;

    .line 185
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 188
    :goto_0
    invoke-interface {v4}, Landroid/database/Cursor;->moveToNext()Z

    .line 191
    move-result v26

    .line 192
    if-eqz v26, :cond_2

    .line 194
    move/from16 v26, v15

    .line 196
    invoke-interface {v4, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 199
    move-result-object v15

    .line 200
    invoke-virtual {v3, v15}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 203
    move-result v27

    .line 204
    if-nez v27, :cond_0

    .line 206
    move/from16 v27, v14

    .line 208
    new-instance v14, Ljava/util/ArrayList;

    .line 210
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 213
    invoke-virtual {v3, v15, v14}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 216
    goto :goto_1

    .line 217
    :catchall_0
    move-exception v0

    .line 218
    goto/16 :goto_2a

    .line 220
    :cond_0
    move/from16 v27, v14

    .line 222
    :goto_1
    invoke-interface {v4, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 225
    move-result-object v14

    .line 226
    invoke-virtual {v2, v14}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 229
    move-result v15

    .line 230
    if-nez v15, :cond_1

    .line 232
    new-instance v15, Ljava/util/ArrayList;

    .line 234
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 237
    invoke-virtual {v2, v14, v15}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 240
    :cond_1
    move/from16 v15, v26

    .line 242
    move/from16 v14, v27

    .line 244
    goto :goto_0

    .line 245
    :cond_2
    move/from16 v27, v14

    .line 247
    move/from16 v26, v15

    .line 249
    const/4 v14, -0x1

    .line 250
    invoke-interface {v4, v14}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 253
    invoke-direct {v1, v3}, Landroidx/work/impl/model/k;->g(Ljava/util/HashMap;)V

    .line 256
    invoke-direct {v1, v2}, Landroidx/work/impl/model/k;->f(Ljava/util/HashMap;)V

    .line 259
    new-instance v15, Ljava/util/ArrayList;

    .line 261
    invoke-interface {v4}, Landroid/database/Cursor;->getCount()I

    .line 264
    move-result v14

    .line 265
    invoke-direct {v15, v14}, Ljava/util/ArrayList;-><init>(I)V

    .line 268
    :goto_2
    invoke-interface {v4}, Landroid/database/Cursor;->moveToNext()Z

    .line 271
    move-result v14

    .line 272
    if-eqz v14, :cond_1e

    .line 274
    const/4 v14, -0x1

    .line 275
    if-ne v0, v14, :cond_3

    .line 277
    const/16 v30, 0x0

    .line 279
    goto :goto_3

    .line 280
    :cond_3
    invoke-interface {v4, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 283
    move-result-object v28

    .line 284
    move-object/from16 v30, v28

    .line 286
    :goto_3
    if-ne v5, v14, :cond_4

    .line 288
    const/16 v31, 0x0

    .line 290
    goto :goto_4

    .line 291
    :cond_4
    invoke-interface {v4, v5}, Landroid/database/Cursor;->getInt(I)I

    .line 294
    move-result v28

    .line 295
    invoke-static/range {v28 .. v28}, Landroidx/work/impl/model/h0;->g(I)Landroidx/work/z0$c;

    .line 298
    move-result-object v28

    .line 299
    move-object/from16 v31, v28

    .line 301
    :goto_4
    if-ne v6, v14, :cond_5

    .line 303
    const/16 v32, 0x0

    .line 305
    goto :goto_5

    .line 306
    :cond_5
    invoke-interface {v4, v6}, Landroid/database/Cursor;->getBlob(I)[B

    .line 309
    move-result-object v28

    .line 310
    invoke-static/range {v28 .. v28}, Landroidx/work/g;->b([B)Landroidx/work/g;

    .line 313
    move-result-object v28

    .line 314
    move-object/from16 v32, v28

    .line 316
    :goto_5
    const-wide/16 v28, 0x0

    .line 318
    if-ne v7, v14, :cond_6

    .line 320
    move-wide/from16 v33, v28

    .line 322
    goto :goto_6

    .line 323
    :cond_6
    invoke-interface {v4, v7}, Landroid/database/Cursor;->getLong(I)J

    .line 326
    move-result-wide v33

    .line 327
    :goto_6
    if-ne v8, v14, :cond_7

    .line 329
    move-wide/from16 v35, v28

    .line 331
    goto :goto_7

    .line 332
    :cond_7
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 335
    move-result-wide v35

    .line 336
    :goto_7
    if-ne v9, v14, :cond_8

    .line 338
    move-wide/from16 v37, v28

    .line 340
    goto :goto_8

    .line 341
    :cond_8
    invoke-interface {v4, v9}, Landroid/database/Cursor;->getLong(I)J

    .line 344
    move-result-wide v37

    .line 345
    :goto_8
    const/16 v39, 0x0

    .line 347
    if-ne v10, v14, :cond_9

    .line 349
    move/from16 v40, v39

    .line 351
    goto :goto_9

    .line 352
    :cond_9
    invoke-interface {v4, v10}, Landroid/database/Cursor;->getInt(I)I

    .line 355
    move-result v40

    .line 356
    :goto_9
    if-ne v11, v14, :cond_a

    .line 358
    const/16 v41, 0x0

    .line 360
    goto :goto_a

    .line 361
    :cond_a
    invoke-interface {v4, v11}, Landroid/database/Cursor;->getInt(I)I

    .line 364
    move-result v41

    .line 365
    invoke-static/range {v41 .. v41}, Landroidx/work/impl/model/h0;->d(I)Landroidx/work/a;

    .line 368
    move-result-object v41

    .line 369
    :goto_a
    if-ne v12, v14, :cond_b

    .line 371
    move-wide/from16 v42, v28

    .line 373
    goto :goto_b

    .line 374
    :cond_b
    invoke-interface {v4, v12}, Landroid/database/Cursor;->getLong(I)J

    .line 377
    move-result-wide v42

    .line 378
    :goto_b
    if-ne v13, v14, :cond_c

    .line 380
    move-wide/from16 v44, v28

    .line 382
    :goto_c
    move/from16 v1, v27

    .line 384
    goto :goto_d

    .line 385
    :cond_c
    invoke-interface {v4, v13}, Landroid/database/Cursor;->getLong(I)J

    .line 388
    move-result-wide v44

    .line 389
    goto :goto_c

    .line 390
    :goto_d
    if-ne v1, v14, :cond_d

    .line 392
    move/from16 v46, v39

    .line 394
    :goto_e
    move/from16 v27, v1

    .line 396
    move/from16 v1, v26

    .line 398
    goto :goto_f

    .line 399
    :cond_d
    invoke-interface {v4, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 402
    move-result v27

    .line 403
    move/from16 v46, v27

    .line 405
    goto :goto_e

    .line 406
    :goto_f
    if-ne v1, v14, :cond_e

    .line 408
    move/from16 v47, v39

    .line 410
    :goto_10
    move/from16 v26, v1

    .line 412
    move/from16 v1, v25

    .line 414
    goto :goto_11

    .line 415
    :cond_e
    invoke-interface {v4, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 418
    move-result v26

    .line 419
    move/from16 v47, v26

    .line 421
    goto :goto_10

    .line 422
    :goto_11
    if-ne v1, v14, :cond_f

    .line 424
    move-wide/from16 v48, v28

    .line 426
    :goto_12
    move/from16 v25, v1

    .line 428
    move/from16 v1, p1

    .line 430
    goto :goto_13

    .line 431
    :cond_f
    invoke-interface {v4, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 434
    move-result-wide v48

    .line 435
    goto :goto_12

    .line 436
    :goto_13
    if-ne v1, v14, :cond_10

    .line 438
    move/from16 v50, v39

    .line 440
    :goto_14
    move/from16 p1, v1

    .line 442
    move/from16 v1, v16

    .line 444
    goto :goto_15

    .line 445
    :cond_10
    invoke-interface {v4, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 448
    move-result v50

    .line 449
    goto :goto_14

    .line 450
    :goto_15
    if-ne v1, v14, :cond_11

    .line 452
    const/16 v53, 0x0

    .line 454
    :goto_16
    move/from16 v16, v1

    .line 456
    move/from16 v1, v17

    .line 458
    goto :goto_17

    .line 459
    :cond_11
    invoke-interface {v4, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 462
    move-result v16

    .line 463
    invoke-static/range {v16 .. v16}, Landroidx/work/impl/model/h0;->e(I)Landroidx/work/f0;

    .line 466
    move-result-object v16

    .line 467
    move-object/from16 v53, v16

    .line 469
    goto :goto_16

    .line 470
    :goto_17
    if-ne v1, v14, :cond_12

    .line 472
    const/16 v52, 0x0

    .line 474
    :goto_18
    move/from16 v17, v1

    .line 476
    move/from16 v1, v18

    .line 478
    goto :goto_19

    .line 479
    :cond_12
    invoke-interface {v4, v1}, Landroid/database/Cursor;->getBlob(I)[B

    .line 482
    move-result-object v17

    .line 483
    invoke-static/range {v17 .. v17}, Landroidx/work/impl/model/h0;->l([B)Landroidx/work/impl/utils/d0;

    .line 486
    move-result-object v17

    .line 487
    move-object/from16 v52, v17

    .line 489
    goto :goto_18

    .line 490
    :goto_19
    if-ne v1, v14, :cond_13

    .line 492
    move/from16 v54, v39

    .line 494
    :goto_1a
    move/from16 v18, v1

    .line 496
    move/from16 v1, v19

    .line 498
    goto :goto_1c

    .line 499
    :cond_13
    invoke-interface {v4, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 502
    move-result v18

    .line 503
    if-eqz v18, :cond_14

    .line 505
    const/16 v18, 0x1

    .line 507
    goto :goto_1b

    .line 508
    :cond_14
    move/from16 v18, v39

    .line 510
    :goto_1b
    move/from16 v54, v18

    .line 512
    goto :goto_1a

    .line 513
    :goto_1c
    if-ne v1, v14, :cond_15

    .line 515
    move/from16 v55, v39

    .line 517
    :goto_1d
    move/from16 v19, v1

    .line 519
    move/from16 v1, v20

    .line 521
    goto :goto_1f

    .line 522
    :cond_15
    invoke-interface {v4, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 525
    move-result v19

    .line 526
    if-eqz v19, :cond_16

    .line 528
    const/16 v19, 0x1

    .line 530
    goto :goto_1e

    .line 531
    :cond_16
    move/from16 v19, v39

    .line 533
    :goto_1e
    move/from16 v55, v19

    .line 535
    goto :goto_1d

    .line 536
    :goto_1f
    if-ne v1, v14, :cond_17

    .line 538
    move/from16 v56, v39

    .line 540
    :goto_20
    move/from16 v20, v1

    .line 542
    move/from16 v1, v21

    .line 544
    goto :goto_22

    .line 545
    :cond_17
    invoke-interface {v4, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 548
    move-result v20

    .line 549
    if-eqz v20, :cond_18

    .line 551
    const/16 v20, 0x1

    .line 553
    goto :goto_21

    .line 554
    :cond_18
    move/from16 v20, v39

    .line 556
    :goto_21
    move/from16 v56, v20

    .line 558
    goto :goto_20

    .line 559
    :goto_22
    if-ne v1, v14, :cond_1a

    .line 561
    :cond_19
    :goto_23
    move/from16 v21, v1

    .line 563
    move/from16 v1, v22

    .line 565
    move/from16 v57, v39

    .line 567
    goto :goto_24

    .line 568
    :cond_1a
    invoke-interface {v4, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 571
    move-result v21

    .line 572
    if-eqz v21, :cond_19

    .line 574
    const/16 v39, 0x1

    .line 576
    goto :goto_23

    .line 577
    :goto_24
    if-ne v1, v14, :cond_1b

    .line 579
    move-wide/from16 v58, v28

    .line 581
    :goto_25
    move/from16 v22, v1

    .line 583
    move/from16 v1, v23

    .line 585
    goto :goto_26

    .line 586
    :cond_1b
    invoke-interface {v4, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 589
    move-result-wide v58

    .line 590
    goto :goto_25

    .line 591
    :goto_26
    if-ne v1, v14, :cond_1c

    .line 593
    :goto_27
    move/from16 v23, v1

    .line 595
    move/from16 v1, v24

    .line 597
    move-wide/from16 v60, v28

    .line 599
    goto :goto_28

    .line 600
    :cond_1c
    invoke-interface {v4, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 603
    move-result-wide v28

    .line 604
    goto :goto_27

    .line 605
    :goto_28
    if-ne v1, v14, :cond_1d

    .line 607
    const/16 v62, 0x0

    .line 609
    goto :goto_29

    .line 610
    :cond_1d
    invoke-interface {v4, v1}, Landroid/database/Cursor;->getBlob(I)[B

    .line 613
    move-result-object v24

    .line 614
    invoke-static/range {v24 .. v24}, Landroidx/work/impl/model/h0;->b([B)Ljava/util/Set;

    .line 617
    move-result-object v24

    .line 618
    move-object/from16 v62, v24

    .line 620
    :goto_29
    new-instance v51, Landroidx/work/e;

    .line 622
    invoke-direct/range {v51 .. v62}, Landroidx/work/e;-><init>(Landroidx/work/impl/utils/d0;Landroidx/work/f0;ZZZZJJLjava/util/Set;)V

    .line 625
    invoke-interface {v4, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 628
    move-result-object v14

    .line 629
    invoke-virtual {v3, v14}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 632
    move-result-object v14

    .line 633
    check-cast v14, Ljava/util/ArrayList;

    .line 635
    move/from16 v24, v1

    .line 637
    invoke-interface {v4, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 640
    move-result-object v1

    .line 641
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 644
    move-result-object v1

    .line 645
    move-object/from16 v52, v1

    .line 647
    check-cast v52, Ljava/util/ArrayList;

    .line 649
    new-instance v29, Landroidx/work/impl/model/x$c;

    .line 651
    move-object/from16 v39, v51

    .line 653
    move-object/from16 v51, v14

    .line 655
    invoke-direct/range {v29 .. v52}, Landroidx/work/impl/model/x$c;-><init>(Ljava/lang/String;Landroidx/work/z0$c;Landroidx/work/g;JJJLandroidx/work/e;ILandroidx/work/a;JJIIJILjava/util/List;Ljava/util/List;)V

    .line 658
    move-object/from16 v1, v29

    .line 660
    invoke-virtual {v15, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 663
    move-object/from16 v1, p0

    .line 665
    goto/16 :goto_2

    .line 667
    :cond_1e
    invoke-interface {v4}, Landroid/database/Cursor;->close()V

    .line 670
    return-object v15

    .line 671
    :goto_2a
    invoke-interface {v4}, Landroid/database/Cursor;->close()V

    .line 674
    throw v0
.end method
