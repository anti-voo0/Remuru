.class public final Landroidx/work/impl/WorkDatabase_Impl;
.super Landroidx/work/impl/WorkDatabase;
.source "WorkDatabase_Impl.java"


# instance fields
.field private volatile s:Landroidx/work/impl/model/y;

.field private volatile t:Landroidx/work/impl/model/b;

.field private volatile u:Landroidx/work/impl/model/f0;

.field private volatile v:Landroidx/work/impl/model/m;

.field private volatile w:Landroidx/work/impl/model/r;

.field private volatile x:Landroidx/work/impl/model/u;

.field private volatile y:Landroidx/work/impl/model/e;

.field private volatile z:Landroidx/work/impl/model/g;


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/work/impl/WorkDatabase;-><init>()V

    .line 4
    return-void
.end method

.method static synthetic A0(Landroidx/work/impl/WorkDatabase_Impl;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/room/u1;->k:Ljava/util/List;

    .line 3
    return-object p0
.end method

.method static synthetic B0(Landroidx/work/impl/WorkDatabase_Impl;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/room/u1;->k:Ljava/util/List;

    .line 3
    return-object p0
.end method

.method static synthetic C0(Landroidx/work/impl/WorkDatabase_Impl;Lv3/d;)Lv3/d;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/room/u1;->a:Lv3/d;

    .line 3
    return-object p1
.end method

.method static synthetic D0(Landroidx/work/impl/WorkDatabase_Impl;Lv3/d;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/room/u1;->W(Lv3/d;)V

    .line 4
    return-void
.end method

.method static synthetic E0(Landroidx/work/impl/WorkDatabase_Impl;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/room/u1;->k:Ljava/util/List;

    .line 3
    return-object p0
.end method


# virtual methods
.method public G()Ljava/util/Set;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/Class<",
            "+",
            "Landroidx/room/migration/a;",
            ">;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/HashSet;

    .line 3
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 6
    return-object v0
.end method

.method protected J()Ljava/util/Map;
    .locals 3
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/util/List<",
            "Ljava/lang/Class<",
            "*>;>;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 6
    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 8
    const-class v2, Landroidx/work/impl/model/y;

    .line 10
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    const-class v2, Landroidx/work/impl/model/b;

    .line 15
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    const-class v2, Landroidx/work/impl/model/f0;

    .line 20
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    const-class v2, Landroidx/work/impl/model/m;

    .line 25
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    const-class v2, Landroidx/work/impl/model/r;

    .line 30
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    const-class v2, Landroidx/work/impl/model/u;

    .line 35
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    const-class v2, Landroidx/work/impl/model/e;

    .line 40
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    const-class v2, Landroidx/work/impl/model/g;

    .line 45
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    return-object v0
.end method

.method public k()V
    .locals 4

    .prologue
    .line 1
    const-string v0, "VACUUM"

    .line 3
    const-string v1, "PRAGMA wal_checkpoint(FULL)"

    .line 5
    invoke-virtual {p0}, Landroidx/room/u1;->h()V

    .line 8
    invoke-virtual {p0}, Landroidx/room/u1;->B()Lv3/e;

    .line 11
    move-result-object v2

    .line 12
    invoke-interface {v2}, Lv3/e;->getWritableDatabase()Lv3/d;

    .line 15
    move-result-object v2

    .line 16
    :try_start_0
    invoke-virtual {p0}, Landroidx/room/u1;->j()V

    .line 19
    const-string v3, "PRAGMA defer_foreign_keys = TRUE"

    .line 21
    invoke-interface {v2, v3}, Lv3/d;->J2(Ljava/lang/String;)V

    .line 24
    const-string v3, "DELETE FROM `Dependency`"

    .line 26
    invoke-interface {v2, v3}, Lv3/d;->J2(Ljava/lang/String;)V

    .line 29
    const-string v3, "DELETE FROM `WorkSpec`"

    .line 31
    invoke-interface {v2, v3}, Lv3/d;->J2(Ljava/lang/String;)V

    .line 34
    const-string v3, "DELETE FROM `WorkTag`"

    .line 36
    invoke-interface {v2, v3}, Lv3/d;->J2(Ljava/lang/String;)V

    .line 39
    const-string v3, "DELETE FROM `SystemIdInfo`"

    .line 41
    invoke-interface {v2, v3}, Lv3/d;->J2(Ljava/lang/String;)V

    .line 44
    const-string v3, "DELETE FROM `WorkName`"

    .line 46
    invoke-interface {v2, v3}, Lv3/d;->J2(Ljava/lang/String;)V

    .line 49
    const-string v3, "DELETE FROM `WorkProgress`"

    .line 51
    invoke-interface {v2, v3}, Lv3/d;->J2(Ljava/lang/String;)V

    .line 54
    const-string v3, "DELETE FROM `Preference`"

    .line 56
    invoke-interface {v2, v3}, Lv3/d;->J2(Ljava/lang/String;)V

    .line 59
    invoke-virtual {p0}, Landroidx/room/u1;->n0()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 62
    invoke-virtual {p0}, Landroidx/room/u1;->t()V

    .line 65
    invoke-interface {v2, v1}, Lv3/d;->n4(Ljava/lang/String;)Landroid/database/Cursor;

    .line 68
    move-result-object v1

    .line 69
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 72
    invoke-interface {v2}, Lv3/d;->h0()Z

    .line 75
    move-result v1

    .line 76
    if-nez v1, :cond_0

    .line 78
    invoke-interface {v2, v0}, Lv3/d;->J2(Ljava/lang/String;)V

    .line 81
    :cond_0
    return-void

    .line 82
    :catchall_0
    move-exception v3

    .line 83
    invoke-virtual {p0}, Landroidx/room/u1;->t()V

    .line 86
    invoke-interface {v2, v1}, Lv3/d;->n4(Ljava/lang/String;)Landroid/database/Cursor;

    .line 89
    move-result-object v1

    .line 90
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 93
    invoke-interface {v2}, Lv3/d;->h0()Z

    .line 96
    move-result v1

    .line 97
    if-nez v1, :cond_1

    .line 99
    invoke-interface {v2, v0}, Lv3/d;->J2(Ljava/lang/String;)V

    .line 102
    :cond_1
    throw v3
.end method

.method protected q()Landroidx/room/s0;
    .locals 10
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(I)V

    .line 7
    new-instance v2, Ljava/util/HashMap;

    .line 9
    invoke-direct {v2, v1}, Ljava/util/HashMap;-><init>(I)V

    .line 12
    new-instance v1, Landroidx/room/s0;

    .line 14
    const-string v8, "WorkProgress"

    .line 16
    const-string v9, "Preference"

    .line 18
    const-string v3, "Dependency"

    .line 20
    const-string v4, "WorkSpec"

    .line 22
    const-string v5, "WorkTag"

    .line 24
    const-string v6, "SystemIdInfo"

    .line 26
    const-string v7, "WorkName"

    .line 28
    filled-new-array/range {v3 .. v9}, [Ljava/lang/String;

    .line 31
    move-result-object v3

    .line 32
    invoke-direct {v1, p0, v0, v2, v3}, Landroidx/room/s0;-><init>(Landroidx/room/u1;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;)V

    .line 35
    return-object v1
.end method

.method protected s(Landroidx/room/p;)Lv3/e;
    .locals 4
    .param p1    # Landroidx/room/p;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "config"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/room/e2;

    .line 3
    new-instance v1, Landroidx/work/impl/WorkDatabase_Impl$a;

    .line 5
    const/16 v2, 0x17

    .line 7
    invoke-direct {v1, p0, v2}, Landroidx/work/impl/WorkDatabase_Impl$a;-><init>(Landroidx/work/impl/WorkDatabase_Impl;I)V

    .line 10
    const-string v2, "86254750241babac4b8d52996a675549"

    .line 12
    const-string v3, "1cbd3130fa23b59692c061c594c16cc0"

    .line 14
    invoke-direct {v0, p1, v1, v2, v3}, Landroidx/room/e2;-><init>(Landroidx/room/p;Landroidx/room/e2$b;Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    iget-object v1, p1, Landroidx/room/p;->a:Landroid/content/Context;

    .line 19
    sget-object v2, Lv3/e$b;->f:Lv3/e$b$b;

    .line 21
    invoke-virtual {v2, v1}, Lv3/e$b$b;->a(Landroid/content/Context;)Lv3/e$b$a;

    .line 24
    move-result-object v1

    .line 25
    iget-object v2, p1, Landroidx/room/p;->b:Ljava/lang/String;

    .line 27
    invoke-virtual {v1, v2}, Lv3/e$b$a;->d(Ljava/lang/String;)Lv3/e$b$a;

    .line 30
    invoke-virtual {v1, v0}, Lv3/e$b$a;->c(Lv3/e$a;)Lv3/e$b$a;

    .line 33
    invoke-virtual {v1}, Lv3/e$b$a;->b()Lv3/e$b;

    .line 36
    move-result-object v0

    .line 37
    iget-object p1, p1, Landroidx/room/p;->c:Lv3/e$c;

    .line 39
    invoke-interface {p1, v0}, Lv3/e$c;->a(Lv3/e$b;)Lv3/e;

    .line 42
    move-result-object p1

    .line 43
    return-object p1
.end method

.method public s0()Landroidx/work/impl/model/b;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->t:Landroidx/work/impl/model/b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->t:Landroidx/work/impl/model/b;

    .line 7
    return-object v0

    .line 8
    :cond_0
    monitor-enter p0

    .line 9
    :try_start_0
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->t:Landroidx/work/impl/model/b;

    .line 11
    if-nez v0, :cond_1

    .line 13
    new-instance v0, Landroidx/work/impl/model/c;

    .line 15
    invoke-direct {v0, p0}, Landroidx/work/impl/model/c;-><init>(Landroidx/room/u1;)V

    .line 18
    iput-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->t:Landroidx/work/impl/model/b;

    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->t:Landroidx/work/impl/model/b;

    .line 25
    monitor-exit p0

    .line 26
    return-object v0

    .line 27
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    throw v0
.end method

.method public t0()Landroidx/work/impl/model/e;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->y:Landroidx/work/impl/model/e;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->y:Landroidx/work/impl/model/e;

    .line 7
    return-object v0

    .line 8
    :cond_0
    monitor-enter p0

    .line 9
    :try_start_0
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->y:Landroidx/work/impl/model/e;

    .line 11
    if-nez v0, :cond_1

    .line 13
    new-instance v0, Landroidx/work/impl/model/f;

    .line 15
    invoke-direct {v0, p0}, Landroidx/work/impl/model/f;-><init>(Landroidx/room/u1;)V

    .line 18
    iput-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->y:Landroidx/work/impl/model/e;

    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->y:Landroidx/work/impl/model/e;

    .line 25
    monitor-exit p0

    .line 26
    return-object v0

    .line 27
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    throw v0
.end method

.method public u(Ljava/util/Map;)Ljava/util/List;
    .locals 1
    .param p1    # Ljava/util/Map;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "autoMigrationSpecs"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "+",
            "Landroidx/room/migration/a;",
            ">;",
            "Landroidx/room/migration/a;",
            ">;)",
            "Ljava/util/List<",
            "Landroidx/room/migration/b;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance p1, Ljava/util/ArrayList;

    .line 3
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 6
    new-instance v0, Landroidx/work/impl/n0;

    .line 8
    invoke-direct {v0}, Landroidx/work/impl/n0;-><init>()V

    .line 11
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 14
    new-instance v0, Landroidx/work/impl/o0;

    .line 16
    invoke-direct {v0}, Landroidx/work/impl/o0;-><init>()V

    .line 19
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 22
    new-instance v0, Landroidx/work/impl/p0;

    .line 24
    invoke-direct {v0}, Landroidx/work/impl/p0;-><init>()V

    .line 27
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 30
    new-instance v0, Landroidx/work/impl/q0;

    .line 32
    invoke-direct {v0}, Landroidx/work/impl/q0;-><init>()V

    .line 35
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 38
    new-instance v0, Landroidx/work/impl/r0;

    .line 40
    invoke-direct {v0}, Landroidx/work/impl/r0;-><init>()V

    .line 43
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 46
    new-instance v0, Landroidx/work/impl/s0;

    .line 48
    invoke-direct {v0}, Landroidx/work/impl/s0;-><init>()V

    .line 51
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 54
    new-instance v0, Landroidx/work/impl/t0;

    .line 56
    invoke-direct {v0}, Landroidx/work/impl/t0;-><init>()V

    .line 59
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 62
    new-instance v0, Landroidx/work/impl/u0;

    .line 64
    invoke-direct {v0}, Landroidx/work/impl/u0;-><init>()V

    .line 67
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 70
    return-object p1
.end method

.method public u0()Landroidx/work/impl/model/g;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->z:Landroidx/work/impl/model/g;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->z:Landroidx/work/impl/model/g;

    .line 7
    return-object v0

    .line 8
    :cond_0
    monitor-enter p0

    .line 9
    :try_start_0
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->z:Landroidx/work/impl/model/g;

    .line 11
    if-nez v0, :cond_1

    .line 13
    new-instance v0, Landroidx/work/impl/model/k;

    .line 15
    invoke-direct {v0, p0}, Landroidx/work/impl/model/k;-><init>(Landroidx/room/u1;)V

    .line 18
    iput-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->z:Landroidx/work/impl/model/g;

    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->z:Landroidx/work/impl/model/g;

    .line 25
    monitor-exit p0

    .line 26
    return-object v0

    .line 27
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    throw v0
.end method

.method public v0()Landroidx/work/impl/model/m;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->v:Landroidx/work/impl/model/m;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->v:Landroidx/work/impl/model/m;

    .line 7
    return-object v0

    .line 8
    :cond_0
    monitor-enter p0

    .line 9
    :try_start_0
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->v:Landroidx/work/impl/model/m;

    .line 11
    if-nez v0, :cond_1

    .line 13
    new-instance v0, Landroidx/work/impl/model/n;

    .line 15
    invoke-direct {v0, p0}, Landroidx/work/impl/model/n;-><init>(Landroidx/room/u1;)V

    .line 18
    iput-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->v:Landroidx/work/impl/model/m;

    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->v:Landroidx/work/impl/model/m;

    .line 25
    monitor-exit p0

    .line 26
    return-object v0

    .line 27
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    throw v0
.end method

.method public w0()Landroidx/work/impl/model/r;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->w:Landroidx/work/impl/model/r;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->w:Landroidx/work/impl/model/r;

    .line 7
    return-object v0

    .line 8
    :cond_0
    monitor-enter p0

    .line 9
    :try_start_0
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->w:Landroidx/work/impl/model/r;

    .line 11
    if-nez v0, :cond_1

    .line 13
    new-instance v0, Landroidx/work/impl/model/s;

    .line 15
    invoke-direct {v0, p0}, Landroidx/work/impl/model/s;-><init>(Landroidx/room/u1;)V

    .line 18
    iput-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->w:Landroidx/work/impl/model/r;

    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->w:Landroidx/work/impl/model/r;

    .line 25
    monitor-exit p0

    .line 26
    return-object v0

    .line 27
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    throw v0
.end method

.method public x0()Landroidx/work/impl/model/u;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->x:Landroidx/work/impl/model/u;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->x:Landroidx/work/impl/model/u;

    .line 7
    return-object v0

    .line 8
    :cond_0
    monitor-enter p0

    .line 9
    :try_start_0
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->x:Landroidx/work/impl/model/u;

    .line 11
    if-nez v0, :cond_1

    .line 13
    new-instance v0, Landroidx/work/impl/model/v;

    .line 15
    invoke-direct {v0, p0}, Landroidx/work/impl/model/v;-><init>(Landroidx/room/u1;)V

    .line 18
    iput-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->x:Landroidx/work/impl/model/u;

    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->x:Landroidx/work/impl/model/u;

    .line 25
    monitor-exit p0

    .line 26
    return-object v0

    .line 27
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    throw v0
.end method

.method public y0()Landroidx/work/impl/model/y;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->s:Landroidx/work/impl/model/y;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->s:Landroidx/work/impl/model/y;

    .line 7
    return-object v0

    .line 8
    :cond_0
    monitor-enter p0

    .line 9
    :try_start_0
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->s:Landroidx/work/impl/model/y;

    .line 11
    if-nez v0, :cond_1

    .line 13
    new-instance v0, Landroidx/work/impl/model/c0;

    .line 15
    invoke-direct {v0, p0}, Landroidx/work/impl/model/c0;-><init>(Landroidx/room/u1;)V

    .line 18
    iput-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->s:Landroidx/work/impl/model/y;

    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->s:Landroidx/work/impl/model/y;

    .line 25
    monitor-exit p0

    .line 26
    return-object v0

    .line 27
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    throw v0
.end method

.method public z0()Landroidx/work/impl/model/f0;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->u:Landroidx/work/impl/model/f0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->u:Landroidx/work/impl/model/f0;

    .line 7
    return-object v0

    .line 8
    :cond_0
    monitor-enter p0

    .line 9
    :try_start_0
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->u:Landroidx/work/impl/model/f0;

    .line 11
    if-nez v0, :cond_1

    .line 13
    new-instance v0, Landroidx/work/impl/model/g0;

    .line 15
    invoke-direct {v0, p0}, Landroidx/work/impl/model/g0;-><init>(Landroidx/room/u1;)V

    .line 18
    iput-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->u:Landroidx/work/impl/model/f0;

    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->u:Landroidx/work/impl/model/f0;

    .line 25
    monitor-exit p0

    .line 26
    return-object v0

    .line 27
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    throw v0
.end method
