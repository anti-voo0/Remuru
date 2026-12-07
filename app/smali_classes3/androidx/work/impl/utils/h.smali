.class public Landroidx/work/impl/utils/h;
.super Ljava/lang/Object;
.source "EnqueueRunnable.java"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation


# static fields
.field private static final a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const-string v0, "EnqueueRunnable"

    .line 3
    invoke-static {v0}, Landroidx/work/d0;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Landroidx/work/impl/utils/h;->a:Ljava/lang/String;

    .line 9
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static a(Landroidx/work/impl/g0;)Z
    .locals 2
    .param p0    # Landroidx/work/impl/g0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "workContinuation"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/work/impl/g0;->o()Landroidx/work/impl/c1;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/work/impl/c1;->U()Landroidx/work/impl/WorkDatabase;

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Landroidx/room/u1;->j()V

    .line 12
    :try_start_0
    invoke-virtual {v0}, Landroidx/work/impl/c1;->o()Landroidx/work/c;

    .line 15
    move-result-object v0

    .line 16
    invoke-static {v1, v0, p0}, Landroidx/work/impl/utils/i;->a(Landroidx/work/impl/WorkDatabase;Landroidx/work/c;Landroidx/work/impl/g0;)V

    .line 19
    invoke-static {p0}, Landroidx/work/impl/utils/h;->e(Landroidx/work/impl/g0;)Z

    .line 22
    move-result p0

    .line 23
    invoke-virtual {v1}, Landroidx/room/u1;->n0()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    invoke-virtual {v1}, Landroidx/room/u1;->t()V

    .line 29
    return p0

    .line 30
    :catchall_0
    move-exception p0

    .line 31
    invoke-virtual {v1}, Landroidx/room/u1;->t()V

    .line 34
    throw p0
.end method

.method public static b(Landroidx/work/impl/g0;)V
    .locals 3
    .param p0    # Landroidx/work/impl/g0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "workContinuation"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/work/impl/g0;->p()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 7
    invoke-static {p0}, Landroidx/work/impl/utils/h;->a(Landroidx/work/impl/g0;)Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-static {p0}, Landroidx/work/impl/utils/h;->f(Landroidx/work/impl/g0;)V

    .line 16
    :cond_0
    return-void

    .line 17
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 19
    new-instance v1, Ljava/lang/StringBuilder;

    .line 21
    const-string v2, "WorkContinuation has cycles ("

    .line 23
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 26
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 29
    const-string p0, ")"

    .line 31
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    move-result-object p0

    .line 38
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 41
    throw v0
.end method

.method private static c(Landroidx/work/impl/g0;)Z
    .locals 5
    .param p0    # Landroidx/work/impl/g0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "workContinuation"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/work/impl/g0;->t(Landroidx/work/impl/g0;)Ljava/util/Set;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroidx/work/impl/g0;->o()Landroidx/work/impl/c1;

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0}, Landroidx/work/impl/g0;->n()Ljava/util/List;

    .line 12
    move-result-object v2

    .line 13
    const/4 v3, 0x0

    .line 14
    new-array v3, v3, [Ljava/lang/String;

    .line 16
    check-cast v0, Ljava/util/HashSet;

    .line 18
    invoke-virtual {v0, v3}, Ljava/util/HashSet;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 21
    move-result-object v0

    .line 22
    check-cast v0, [Ljava/lang/String;

    .line 24
    invoke-virtual {p0}, Landroidx/work/impl/g0;->l()Ljava/lang/String;

    .line 27
    move-result-object v3

    .line 28
    invoke-virtual {p0}, Landroidx/work/impl/g0;->j()Landroidx/work/o;

    .line 31
    move-result-object v4

    .line 32
    invoke-static {v1, v2, v0, v3, v4}, Landroidx/work/impl/utils/h;->d(Landroidx/work/impl/c1;Ljava/util/List;[Ljava/lang/String;Ljava/lang/String;Landroidx/work/o;)Z

    .line 35
    move-result v0

    .line 36
    invoke-virtual {p0}, Landroidx/work/impl/g0;->s()V

    .line 39
    return v0
.end method

.method private static d(Landroidx/work/impl/c1;Ljava/util/List;[Ljava/lang/String;Ljava/lang/String;Landroidx/work/o;)Z
    .locals 18
    .param p1    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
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
            "workList",
            "prerequisiteIds",
            "name",
            "existingWorkPolicy"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/work/impl/c1;",
            "Ljava/util/List<",
            "+",
            "Landroidx/work/c1;",
            ">;[",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Landroidx/work/o;",
            ")Z"
        }
    .end annotation

    .prologue
    move-object/from16 v0, p2

    move-object/from16 v1, p3

    move-object/from16 v2, p4

    .line 1
    invoke-virtual/range {p0 .. p0}, Landroidx/work/impl/c1;->o()Landroidx/work/c;

    move-result-object v3

    invoke-virtual {v3}, Landroidx/work/c;->a()Landroidx/work/b;

    move-result-object v3

    invoke-interface {v3}, Landroidx/work/b;->currentTimeMillis()J

    move-result-wide v3

    .line 2
    invoke-virtual/range {p0 .. p0}, Landroidx/work/impl/c1;->U()Landroidx/work/impl/WorkDatabase;

    move-result-object v5

    const/4 v7, 0x0

    if-eqz v0, :cond_0

    .line 3
    array-length v8, v0

    if-lez v8, :cond_0

    const/4 v8, 0x1

    goto :goto_0

    :cond_0
    move v8, v7

    :goto_0
    if-eqz v8, :cond_5

    .line 4
    array-length v9, v0

    move v10, v7

    move v12, v10

    move v13, v12

    const/4 v11, 0x1

    :goto_1
    if-ge v10, v9, :cond_6

    aget-object v14, v0, v10

    .line 5
    invoke-virtual {v5}, Landroidx/work/impl/WorkDatabase;->y0()Landroidx/work/impl/model/y;

    move-result-object v15

    invoke-interface {v15, v14}, Landroidx/work/impl/model/y;->G(Ljava/lang/String;)Landroidx/work/impl/model/x;

    move-result-object v14

    if-nez v14, :cond_1

    .line 6
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return v7

    .line 7
    :cond_1
    iget-object v14, v14, Landroidx/work/impl/model/x;->b:Landroidx/work/z0$c;

    .line 8
    sget-object v15, Landroidx/work/z0$c;->SUCCEEDED:Landroidx/work/z0$c;

    if-ne v14, v15, :cond_2

    const/4 v15, 0x1

    goto :goto_2

    :cond_2
    move v15, v7

    :goto_2
    and-int/2addr v11, v15

    .line 9
    sget-object v15, Landroidx/work/z0$c;->FAILED:Landroidx/work/z0$c;

    if-ne v14, v15, :cond_3

    const/4 v13, 0x1

    goto :goto_3

    .line 10
    :cond_3
    sget-object v15, Landroidx/work/z0$c;->CANCELLED:Landroidx/work/z0$c;

    if-ne v14, v15, :cond_4

    const/4 v12, 0x1

    :cond_4
    :goto_3
    add-int/lit8 v10, v10, 0x1

    goto :goto_1

    :cond_5
    move v12, v7

    move v13, v12

    const/4 v11, 0x1

    .line 11
    :cond_6
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v9

    if-nez v9, :cond_16

    if-nez v8, :cond_16

    .line 12
    invoke-virtual {v5}, Landroidx/work/impl/WorkDatabase;->y0()Landroidx/work/impl/model/y;

    move-result-object v10

    invoke-interface {v10, v1}, Landroidx/work/impl/model/y;->K(Ljava/lang/String;)Ljava/util/List;

    move-result-object v10

    .line 13
    check-cast v10, Ljava/util/ArrayList;

    invoke-virtual {v10}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v14

    if-nez v14, :cond_16

    .line 14
    sget-object v14, Landroidx/work/o;->APPEND:Landroidx/work/o;

    if-eq v2, v14, :cond_7

    sget-object v14, Landroidx/work/o;->APPEND_OR_REPLACE:Landroidx/work/o;

    if-ne v2, v14, :cond_8

    :cond_7
    move-object/from16 v6, p0

    goto :goto_5

    .line 15
    :cond_8
    sget-object v14, Landroidx/work/o;->KEEP:Landroidx/work/o;

    if-ne v2, v14, :cond_b

    .line 16
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    move-result v2

    move v14, v7

    :cond_9
    if-ge v14, v2, :cond_b

    invoke-virtual {v10, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v15

    add-int/lit8 v14, v14, 0x1

    check-cast v15, Landroidx/work/impl/model/x$b;

    .line 17
    iget-object v15, v15, Landroidx/work/impl/model/x$b;->b:Landroidx/work/z0$c;

    sget-object v6, Landroidx/work/z0$c;->ENQUEUED:Landroidx/work/z0$c;

    if-eq v15, v6, :cond_a

    sget-object v6, Landroidx/work/z0$c;->RUNNING:Landroidx/work/z0$c;

    if-ne v15, v6, :cond_9

    :cond_a
    return v7

    :cond_b
    move-object/from16 v6, p0

    .line 18
    invoke-static {v1, v6}, Landroidx/work/impl/utils/d;->h(Ljava/lang/String;Landroidx/work/impl/c1;)V

    .line 19
    invoke-virtual {v5}, Landroidx/work/impl/WorkDatabase;->y0()Landroidx/work/impl/model/y;

    move-result-object v2

    .line 20
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    move-result v14

    move v15, v7

    :goto_4
    if-ge v15, v14, :cond_c

    invoke-virtual {v10, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v16

    add-int/lit8 v15, v15, 0x1

    move-object/from16 v7, v16

    check-cast v7, Landroidx/work/impl/model/x$b;

    .line 21
    iget-object v7, v7, Landroidx/work/impl/model/x$b;->a:Ljava/lang/String;

    invoke-interface {v2, v7}, Landroidx/work/impl/model/y;->b(Ljava/lang/String;)V

    const/4 v7, 0x0

    goto :goto_4

    :cond_c
    move-object/from16 v17, v5

    const/4 v2, 0x1

    goto/16 :goto_c

    .line 22
    :goto_5
    invoke-virtual {v5}, Landroidx/work/impl/WorkDatabase;->s0()Landroidx/work/impl/model/b;

    move-result-object v7

    .line 23
    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 24
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    move-result v14

    const/4 v15, 0x0

    :goto_6
    if-ge v15, v14, :cond_11

    invoke-virtual {v10, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v16

    add-int/lit8 v15, v15, 0x1

    move-object/from16 v17, v5

    move-object/from16 v5, v16

    check-cast v5, Landroidx/work/impl/model/x$b;

    .line 25
    iget-object v6, v5, Landroidx/work/impl/model/x$b;->a:Ljava/lang/String;

    invoke-interface {v7, v6}, Landroidx/work/impl/model/b;->e(Ljava/lang/String;)Z

    move-result v6

    if-nez v6, :cond_10

    .line 26
    iget-object v6, v5, Landroidx/work/impl/model/x$b;->b:Landroidx/work/z0$c;

    move-object/from16 v16, v7

    sget-object v7, Landroidx/work/z0$c;->SUCCEEDED:Landroidx/work/z0$c;

    if-ne v6, v7, :cond_d

    const/4 v7, 0x1

    goto :goto_7

    :cond_d
    const/4 v7, 0x0

    :goto_7
    and-int/2addr v7, v11

    .line 27
    sget-object v11, Landroidx/work/z0$c;->FAILED:Landroidx/work/z0$c;

    if-ne v6, v11, :cond_e

    const/4 v13, 0x1

    goto :goto_8

    .line 28
    :cond_e
    sget-object v11, Landroidx/work/z0$c;->CANCELLED:Landroidx/work/z0$c;

    if-ne v6, v11, :cond_f

    const/4 v12, 0x1

    .line 29
    :cond_f
    :goto_8
    iget-object v5, v5, Landroidx/work/impl/model/x$b;->a:Ljava/lang/String;

    invoke-virtual {v8, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move v11, v7

    goto :goto_9

    :cond_10
    move-object/from16 v16, v7

    :goto_9
    move-object/from16 v6, p0

    move-object/from16 v7, v16

    move-object/from16 v5, v17

    goto :goto_6

    :cond_11
    move-object/from16 v17, v5

    .line 30
    sget-object v5, Landroidx/work/o;->APPEND_OR_REPLACE:Landroidx/work/o;

    if-ne v2, v5, :cond_14

    if-nez v12, :cond_12

    if-eqz v13, :cond_14

    .line 31
    :cond_12
    invoke-virtual/range {v17 .. v17}, Landroidx/work/impl/WorkDatabase;->y0()Landroidx/work/impl/model/y;

    move-result-object v2

    .line 32
    invoke-interface {v2, v1}, Landroidx/work/impl/model/y;->K(Ljava/lang/String;)Ljava/util/List;

    move-result-object v5

    .line 33
    check-cast v5, Ljava/util/ArrayList;

    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v6

    const/4 v7, 0x0

    :goto_a
    if-ge v7, v6, :cond_13

    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v8

    add-int/lit8 v7, v7, 0x1

    check-cast v8, Landroidx/work/impl/model/x$b;

    .line 34
    iget-object v8, v8, Landroidx/work/impl/model/x$b;->a:Ljava/lang/String;

    invoke-interface {v2, v8}, Landroidx/work/impl/model/y;->b(Ljava/lang/String;)V

    goto :goto_a

    .line 35
    :cond_13
    sget-object v8, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    const/4 v12, 0x0

    const/4 v13, 0x0

    .line 36
    :cond_14
    invoke-interface {v8, v0}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ljava/lang/String;

    .line 37
    array-length v2, v0

    if-lez v2, :cond_15

    const/4 v8, 0x1

    goto :goto_b

    :cond_15
    const/4 v8, 0x0

    :goto_b
    const/4 v2, 0x0

    goto :goto_c

    :cond_16
    move-object/from16 v17, v5

    goto :goto_b

    .line 38
    :goto_c
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_d
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_1d

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroidx/work/c1;

    .line 39
    invoke-virtual {v6}, Landroidx/work/c1;->d()Landroidx/work/impl/model/x;

    move-result-object v7

    if-eqz v8, :cond_19

    if-nez v11, :cond_19

    if-eqz v13, :cond_17

    .line 40
    sget-object v10, Landroidx/work/z0$c;->FAILED:Landroidx/work/z0$c;

    iput-object v10, v7, Landroidx/work/impl/model/x;->b:Landroidx/work/z0$c;

    goto :goto_e

    :cond_17
    if-eqz v12, :cond_18

    .line 41
    sget-object v10, Landroidx/work/z0$c;->CANCELLED:Landroidx/work/z0$c;

    iput-object v10, v7, Landroidx/work/impl/model/x;->b:Landroidx/work/z0$c;

    goto :goto_e

    .line 42
    :cond_18
    sget-object v10, Landroidx/work/z0$c;->BLOCKED:Landroidx/work/z0$c;

    iput-object v10, v7, Landroidx/work/impl/model/x;->b:Landroidx/work/z0$c;

    goto :goto_e

    .line 43
    :cond_19
    iput-wide v3, v7, Landroidx/work/impl/model/x;->n:J

    .line 44
    :goto_e
    iget-object v10, v7, Landroidx/work/impl/model/x;->b:Landroidx/work/z0$c;

    sget-object v14, Landroidx/work/z0$c;->ENQUEUED:Landroidx/work/z0$c;

    if-ne v10, v14, :cond_1a

    const/4 v2, 0x1

    .line 45
    :cond_1a
    invoke-virtual/range {v17 .. v17}, Landroidx/work/impl/WorkDatabase;->y0()Landroidx/work/impl/model/y;

    move-result-object v10

    .line 46
    invoke-virtual/range {p0 .. p0}, Landroidx/work/impl/c1;->S()Ljava/util/List;

    move-result-object v14

    .line 47
    invoke-static {v14, v7}, Landroidx/work/impl/utils/i;->e(Ljava/util/List;Landroidx/work/impl/model/x;)Landroidx/work/impl/model/x;

    move-result-object v7

    .line 48
    invoke-interface {v10, v7}, Landroidx/work/impl/model/y;->f(Landroidx/work/impl/model/x;)V

    if-eqz v8, :cond_1b

    .line 49
    array-length v7, v0

    const/4 v10, 0x0

    :goto_f
    if-ge v10, v7, :cond_1b

    aget-object v14, v0, v10

    .line 50
    new-instance v15, Landroidx/work/impl/model/a;

    move-object/from16 v16, v0

    invoke-virtual {v6}, Landroidx/work/c1;->b()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v15, v0, v14}, Landroidx/work/impl/model/a;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 51
    invoke-virtual/range {v17 .. v17}, Landroidx/work/impl/WorkDatabase;->s0()Landroidx/work/impl/model/b;

    move-result-object v0

    invoke-interface {v0, v15}, Landroidx/work/impl/model/b;->a(Landroidx/work/impl/model/a;)V

    add-int/lit8 v10, v10, 0x1

    move-object/from16 v0, v16

    goto :goto_f

    :cond_1b
    move-object/from16 v16, v0

    .line 52
    invoke-virtual/range {v17 .. v17}, Landroidx/work/impl/WorkDatabase;->z0()Landroidx/work/impl/model/f0;

    move-result-object v0

    invoke-virtual {v6}, Landroidx/work/c1;->b()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6}, Landroidx/work/c1;->c()Ljava/util/Set;

    move-result-object v10

    invoke-interface {v0, v7, v10}, Landroidx/work/impl/model/f0;->c(Ljava/lang/String;Ljava/util/Set;)V

    if-nez v9, :cond_1c

    .line 53
    invoke-virtual/range {v17 .. v17}, Landroidx/work/impl/WorkDatabase;->w0()Landroidx/work/impl/model/r;

    move-result-object v0

    new-instance v7, Landroidx/work/impl/model/q;

    invoke-virtual {v6}, Landroidx/work/c1;->b()Ljava/lang/String;

    move-result-object v6

    invoke-direct {v7, v1, v6}, Landroidx/work/impl/model/q;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v0, v7}, Landroidx/work/impl/model/r;->a(Landroidx/work/impl/model/q;)V

    :cond_1c
    move-object/from16 v0, v16

    goto/16 :goto_d

    :cond_1d
    return v2
.end method

.method private static e(Landroidx/work/impl/g0;)Z
    .locals 5
    .param p0    # Landroidx/work/impl/g0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "workContinuation"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/work/impl/g0;->m()Ljava/util/List;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_1

    .line 8
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 11
    move-result-object v0

    .line 12
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_1

    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Landroidx/work/impl/g0;

    .line 24
    invoke-virtual {v2}, Landroidx/work/impl/g0;->r()Z

    .line 27
    move-result v3

    .line 28
    if-nez v3, :cond_0

    .line 30
    invoke-static {v2}, Landroidx/work/impl/utils/h;->e(Landroidx/work/impl/g0;)Z

    .line 33
    move-result v2

    .line 34
    or-int/2addr v1, v2

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 39
    move-result-object v3

    .line 40
    const-string v4, ", "

    .line 42
    invoke-virtual {v2}, Landroidx/work/impl/g0;->k()Ljava/util/List;

    .line 45
    move-result-object v2

    .line 46
    invoke-static {v4, v2}, Landroid/text/TextUtils;->join(Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;

    .line 49
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    goto :goto_0

    .line 53
    :cond_1
    invoke-static {p0}, Landroidx/work/impl/utils/h;->c(Landroidx/work/impl/g0;)Z

    .line 56
    move-result p0

    .line 57
    or-int/2addr p0, v1

    .line 58
    return p0
.end method

.method public static f(Landroidx/work/impl/g0;)V
    .locals 2
    .param p0    # Landroidx/work/impl/g0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "workContinuation"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/work/impl/g0;->o()Landroidx/work/impl/c1;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroidx/work/impl/c1;->o()Landroidx/work/c;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0}, Landroidx/work/impl/c1;->U()Landroidx/work/impl/WorkDatabase;

    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {p0}, Landroidx/work/impl/c1;->S()Ljava/util/List;

    .line 16
    move-result-object p0

    .line 17
    invoke-static {v0, v1, p0}, Landroidx/work/impl/y;->f(Landroidx/work/c;Landroidx/work/impl/WorkDatabase;Ljava/util/List;)V

    .line 20
    return-void
.end method
