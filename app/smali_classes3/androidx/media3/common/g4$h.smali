.class public final Landroidx/media3/common/g4$h;
.super Ljava/lang/Object;
.source "SimpleBasePlayer.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/common/g4;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "h"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/common/g4$h$a;
    }
.end annotation


# instance fields
.field public final A:Landroidx/media3/common/o4;

.field public final B:Landroidx/media3/common/x4;

.field public final C:Landroidx/media3/common/f1;

.field public final D:Landroidx/media3/common/f1;

.field public final E:I

.field public final F:I

.field public final G:I

.field public final H:Landroidx/media3/common/g4$g;

.field public final I:Landroidx/media3/common/g4$g;

.field public final J:Landroidx/media3/common/g4$g;

.field public final K:Landroidx/media3/common/g4$g;

.field public final L:Landroidx/media3/common/g4$g;

.field public final M:Z

.field public final N:I

.field public final O:J

.field private final P:Z

.field public final a:Landroidx/media3/common/m1$c;

.field public final b:Z

.field public final c:I

.field public final d:I

.field public final e:I

.field public final f:Landroidx/media3/common/PlaybackException;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field public final g:I

.field public final h:Z

.field public final i:Z

.field public final j:J

.field public final k:J

.field public final l:J

.field public final m:Landroidx/media3/common/l1;

.field public final n:Landroidx/media3/common/t4;

.field public final o:Landroidx/media3/common/h;

.field public final p:I

.field public final q:F
    .annotation build Landroidx/annotation/x;
        from = 0.0
        to = 1.0
    .end annotation
.end field

.field public final r:F
    .annotation build Landroidx/annotation/x;
        from = 0.0
        to = 1.0
    .end annotation
.end field

.field public final s:Landroidx/media3/common/b5;

.field public final t:Landroidx/media3/common/text/e;

.field public final u:Landroidx/media3/common/e0;

.field public final v:I
    .annotation build Landroidx/annotation/g0;
        from = 0x0L
    .end annotation
.end field

.field public final w:Z

.field public final x:Landroidx/media3/common/util/v0;

.field public final y:Z

.field public final z:Landroidx/media3/common/g1;


# direct methods
.method private constructor <init>(Landroidx/media3/common/g4$h$a;)V
    .locals 17

    .prologue
    move-object/from16 v0, p0

    .line 2
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->s(Landroidx/media3/common/g4$h$a;)Landroidx/media3/common/x4;

    move-result-object v1

    .line 4
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->D(Landroidx/media3/common/g4$h$a;)Landroidx/media3/common/f1;

    move-result-object v2

    .line 5
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->N(Landroidx/media3/common/g4$h$a;)Landroidx/media3/common/o4;

    move-result-object v3

    invoke-virtual {v3}, Landroidx/media3/common/o4;->z()Z

    move-result v3

    const/4 v4, 0x4

    const/4 v5, -0x1

    const/4 v6, 0x1

    const/4 v7, 0x0

    if-eqz v3, :cond_5

    .line 6
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->O(Landroidx/media3/common/g4$h$a;)I

    move-result v3

    if-eq v3, v6, :cond_1

    .line 7
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->O(Landroidx/media3/common/g4$h$a;)I

    move-result v3

    if-ne v3, v4, :cond_0

    goto :goto_0

    :cond_0
    move v3, v7

    goto :goto_1

    :cond_1
    :goto_0
    move v3, v6

    :goto_1
    const-string v8, "Empty playlist only allowed in STATE_IDLE or STATE_ENDED"

    .line 8
    invoke-static {v3, v8}, Lcom/google/common/base/j0;->e(ZLjava/lang/Object;)V

    .line 9
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->P(Landroidx/media3/common/g4$h$a;)I

    move-result v3

    if-ne v3, v5, :cond_2

    .line 10
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->Q(Landroidx/media3/common/g4$h$a;)I

    move-result v3

    if-ne v3, v5, :cond_2

    move v3, v6

    goto :goto_2

    :cond_2
    move v3, v7

    :goto_2
    const-string v8, "Ads not allowed if playlist is empty"

    .line 11
    invoke-static {v3, v8}, Lcom/google/common/base/j0;->e(ZLjava/lang/Object;)V

    if-nez v1, :cond_3

    .line 12
    sget-object v1, Landroidx/media3/common/x4;->b:Landroidx/media3/common/x4;

    :cond_3
    if-nez v2, :cond_4

    .line 13
    sget-object v2, Landroidx/media3/common/f1;->Z0:Landroidx/media3/common/f1;

    :cond_4
    move v3, v7

    goto/16 :goto_9

    .line 14
    :cond_5
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->R(Landroidx/media3/common/g4$h$a;)I

    move-result v3

    if-ne v3, v5, :cond_6

    move v11, v7

    goto :goto_4

    .line 15
    :cond_6
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->R(Landroidx/media3/common/g4$h$a;)I

    move-result v8

    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->N(Landroidx/media3/common/g4$h$a;)Landroidx/media3/common/o4;

    move-result-object v9

    invoke-virtual {v9}, Landroidx/media3/common/o4;->y()I

    move-result v9

    if-ge v8, v9, :cond_7

    move v8, v6

    goto :goto_3

    :cond_7
    move v8, v7

    :goto_3
    const-string v9, "currentMediaItemIndex must be less than playlist.size()"

    .line 16
    invoke-static {v8, v9}, Lcom/google/common/base/j0;->e(ZLjava/lang/Object;)V

    move v11, v3

    .line 17
    :goto_4
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->P(Landroidx/media3/common/g4$h$a;)I

    move-result v3

    if-eq v3, v5, :cond_b

    .line 18
    new-instance v15, Landroidx/media3/common/o4$b;

    invoke-direct {v15}, Landroidx/media3/common/o4$b;-><init>()V

    .line 19
    new-instance v14, Landroidx/media3/common/o4$d;

    invoke-direct {v14}, Landroidx/media3/common/o4$d;-><init>()V

    .line 20
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->a(Landroidx/media3/common/g4$h$a;)Ljava/lang/Long;

    move-result-object v3

    if-eqz v3, :cond_8

    .line 21
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->a(Landroidx/media3/common/g4$h$a;)Ljava/lang/Long;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v8

    :goto_5
    move-wide v12, v8

    goto :goto_6

    .line 22
    :cond_8
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->b(Landroidx/media3/common/g4$h$a;)Landroidx/media3/common/g4$g;

    move-result-object v3

    invoke-interface {v3}, Landroidx/media3/common/g4$g;->get()J

    move-result-wide v8

    goto :goto_5

    .line 23
    :goto_6
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->N(Landroidx/media3/common/g4$h$a;)Landroidx/media3/common/o4;

    move-result-object v10

    .line 24
    invoke-static/range {v10 .. v15}, Landroidx/media3/common/g4;->e4(Landroidx/media3/common/o4;IJLandroidx/media3/common/o4$d;Landroidx/media3/common/o4$b;)I

    move-result v3

    .line 25
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->N(Landroidx/media3/common/g4$h$a;)Landroidx/media3/common/o4;

    move-result-object v8

    .line 26
    invoke-virtual {v8, v3, v15, v7}, Landroidx/media3/common/o4;->n(ILandroidx/media3/common/o4$b;Z)Landroidx/media3/common/o4$b;

    .line 27
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->P(Landroidx/media3/common/g4$h$a;)I

    move-result v3

    .line 28
    iget-object v8, v15, Landroidx/media3/common/o4$b;->g:Landroidx/media3/common/b;

    iget v8, v8, Landroidx/media3/common/b;->b:I

    if-ge v3, v8, :cond_9

    move v3, v6

    goto :goto_7

    :cond_9
    move v3, v7

    .line 29
    :goto_7
    const-string v8, "PeriodData has less ad groups than adGroupIndex"

    .line 30
    invoke-static {v3, v8}, Lcom/google/common/base/j0;->e(ZLjava/lang/Object;)V

    .line 31
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->P(Landroidx/media3/common/g4$h$a;)I

    move-result v3

    invoke-virtual {v15, v3}, Landroidx/media3/common/o4$b;->c(I)I

    move-result v3

    if-eq v3, v5, :cond_b

    .line 32
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->Q(Landroidx/media3/common/g4$h$a;)I

    move-result v8

    if-ge v8, v3, :cond_a

    move v3, v6

    goto :goto_8

    :cond_a
    move v3, v7

    :goto_8
    const-string v8, "Ad group has less ads than adIndexInGroupIndex"

    .line 33
    invoke-static {v3, v8}, Lcom/google/common/base/j0;->e(ZLjava/lang/Object;)V

    .line 34
    :cond_b
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->c(Landroidx/media3/common/g4$h$a;)Lcom/google/common/collect/k6;

    move-result-object v3

    if-eqz v3, :cond_c

    .line 35
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->c(Landroidx/media3/common/g4$h$a;)Lcom/google/common/collect/k6;

    move-result-object v1

    invoke-interface {v1, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/common/g4$c;

    .line 36
    iget-object v2, v1, Landroidx/media3/common/g4$c;->b:Landroidx/media3/common/x4;

    .line 37
    iget-object v1, v1, Landroidx/media3/common/g4$c;->d:Landroidx/media3/common/f1;

    move-object/from16 v16, v2

    move-object v2, v1

    move-object/from16 v1, v16

    :cond_c
    if-nez v2, :cond_4

    .line 38
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->N(Landroidx/media3/common/g4$h$a;)Landroidx/media3/common/o4;

    move-result-object v2

    new-instance v3, Landroidx/media3/common/o4$d;

    invoke-direct {v3}, Landroidx/media3/common/o4$d;-><init>()V

    const-wide/16 v8, 0x0

    .line 39
    invoke-virtual {v2, v11, v3, v8, v9}, Landroidx/media3/common/o4;->x(ILandroidx/media3/common/o4$d;J)Landroidx/media3/common/o4$d;

    move-result-object v2

    .line 40
    iget-object v2, v2, Landroidx/media3/common/o4$d;->c:Landroidx/media3/common/z0;

    .line 41
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    invoke-static {v2, v1}, Landroidx/media3/common/g4;->f4(Landroidx/media3/common/z0;Landroidx/media3/common/x4;)Landroidx/media3/common/f1;

    move-result-object v2

    move v3, v6

    .line 43
    :goto_9
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->d(Landroidx/media3/common/g4$h$a;)Landroidx/media3/common/PlaybackException;

    move-result-object v8

    if-eqz v8, :cond_e

    .line 44
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->O(Landroidx/media3/common/g4$h$a;)I

    move-result v8

    if-ne v8, v6, :cond_d

    move v7, v6

    :cond_d
    const-string v8, "Player error only allowed in STATE_IDLE"

    .line 45
    invoke-static {v7, v8}, Lcom/google/common/base/j0;->e(ZLjava/lang/Object;)V

    .line 46
    :cond_e
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->O(Landroidx/media3/common/g4$h$a;)I

    move-result v7

    if-eq v7, v6, :cond_f

    .line 47
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->O(Landroidx/media3/common/g4$h$a;)I

    move-result v7

    if-ne v7, v4, :cond_10

    .line 48
    :cond_f
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->e(Landroidx/media3/common/g4$h$a;)Z

    move-result v4

    xor-int/2addr v4, v6

    const-string v6, "isLoading only allowed when not in STATE_IDLE or STATE_ENDED"

    .line 49
    invoke-static {v4, v6}, Lcom/google/common/base/j0;->e(ZLjava/lang/Object;)V

    .line 50
    :cond_10
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->b(Landroidx/media3/common/g4$h$a;)Landroidx/media3/common/g4$g;

    move-result-object v4

    .line 51
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->a(Landroidx/media3/common/g4$h$a;)Ljava/lang/Long;

    move-result-object v6

    const/4 v7, 0x3

    if-eqz v6, :cond_12

    .line 52
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->P(Landroidx/media3/common/g4$h$a;)I

    move-result v4

    if-ne v4, v5, :cond_11

    .line 53
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->f(Landroidx/media3/common/g4$h$a;)Z

    move-result v4

    if-eqz v4, :cond_11

    .line 54
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->O(Landroidx/media3/common/g4$h$a;)I

    move-result v4

    if-ne v4, v7, :cond_11

    .line 55
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->g(Landroidx/media3/common/g4$h$a;)I

    move-result v4

    if-nez v4, :cond_11

    .line 56
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->a(Landroidx/media3/common/g4$h$a;)Ljava/lang/Long;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    move-result-wide v8

    const-wide v10, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v4, v8, v10

    if-eqz v4, :cond_11

    .line 57
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->a(Landroidx/media3/common/g4$h$a;)Ljava/lang/Long;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    move-result-wide v8

    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->h(Landroidx/media3/common/g4$h$a;)Landroidx/media3/common/l1;

    move-result-object v4

    iget v4, v4, Landroidx/media3/common/l1;->a:F

    .line 58
    invoke-static {v8, v9, v4}, Landroidx/media3/common/g4$g;->b(JF)Landroidx/media3/common/g4$g;

    move-result-object v4

    goto :goto_a

    .line 59
    :cond_11
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->a(Landroidx/media3/common/g4$h$a;)Ljava/lang/Long;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    move-result-wide v8

    .line 60
    new-instance v4, Landroidx/media3/common/i4;

    invoke-direct {v4, v8, v9}, Landroidx/media3/common/i4;-><init>(J)V

    .line 61
    :cond_12
    :goto_a
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->i(Landroidx/media3/common/g4$h$a;)Landroidx/media3/common/g4$g;

    move-result-object v6

    .line 62
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->j(Landroidx/media3/common/g4$h$a;)Ljava/lang/Long;

    move-result-object v8

    if-eqz v8, :cond_14

    .line 63
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->P(Landroidx/media3/common/g4$h$a;)I

    move-result v6

    if-eq v6, v5, :cond_13

    .line 64
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->f(Landroidx/media3/common/g4$h$a;)Z

    move-result v5

    if-eqz v5, :cond_13

    .line 65
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->O(Landroidx/media3/common/g4$h$a;)I

    move-result v5

    if-ne v5, v7, :cond_13

    .line 66
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->g(Landroidx/media3/common/g4$h$a;)I

    move-result v5

    if-nez v5, :cond_13

    .line 67
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->j(Landroidx/media3/common/g4$h$a;)Ljava/lang/Long;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    move-result-wide v5

    const/high16 v7, 0x3f800000    # 1.0f

    invoke-static {v5, v6, v7}, Landroidx/media3/common/g4$g;->b(JF)Landroidx/media3/common/g4$g;

    move-result-object v6

    goto :goto_b

    .line 68
    :cond_13
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->j(Landroidx/media3/common/g4$h$a;)Ljava/lang/Long;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    move-result-wide v5

    .line 69
    new-instance v7, Landroidx/media3/common/i4;

    invoke-direct {v7, v5, v6}, Landroidx/media3/common/i4;-><init>(J)V

    move-object v6, v7

    .line 70
    :cond_14
    :goto_b
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->k(Landroidx/media3/common/g4$h$a;)Landroidx/media3/common/m1$c;

    move-result-object v5

    iput-object v5, v0, Landroidx/media3/common/g4$h;->a:Landroidx/media3/common/m1$c;

    .line 71
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->f(Landroidx/media3/common/g4$h$a;)Z

    move-result v5

    iput-boolean v5, v0, Landroidx/media3/common/g4$h;->b:Z

    .line 72
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->l(Landroidx/media3/common/g4$h$a;)I

    move-result v5

    iput v5, v0, Landroidx/media3/common/g4$h;->c:I

    .line 73
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->O(Landroidx/media3/common/g4$h$a;)I

    move-result v5

    iput v5, v0, Landroidx/media3/common/g4$h;->d:I

    .line 74
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->g(Landroidx/media3/common/g4$h$a;)I

    move-result v5

    iput v5, v0, Landroidx/media3/common/g4$h;->e:I

    .line 75
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->d(Landroidx/media3/common/g4$h$a;)Landroidx/media3/common/PlaybackException;

    move-result-object v5

    iput-object v5, v0, Landroidx/media3/common/g4$h;->f:Landroidx/media3/common/PlaybackException;

    .line 76
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->m(Landroidx/media3/common/g4$h$a;)I

    move-result v5

    iput v5, v0, Landroidx/media3/common/g4$h;->g:I

    .line 77
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->n(Landroidx/media3/common/g4$h$a;)Z

    move-result v5

    iput-boolean v5, v0, Landroidx/media3/common/g4$h;->h:Z

    .line 78
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->e(Landroidx/media3/common/g4$h$a;)Z

    move-result v5

    iput-boolean v5, v0, Landroidx/media3/common/g4$h;->i:Z

    .line 79
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->o(Landroidx/media3/common/g4$h$a;)J

    move-result-wide v7

    iput-wide v7, v0, Landroidx/media3/common/g4$h;->j:J

    .line 80
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->p(Landroidx/media3/common/g4$h$a;)J

    move-result-wide v7

    iput-wide v7, v0, Landroidx/media3/common/g4$h;->k:J

    .line 81
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->q(Landroidx/media3/common/g4$h$a;)J

    move-result-wide v7

    iput-wide v7, v0, Landroidx/media3/common/g4$h;->l:J

    .line 82
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->h(Landroidx/media3/common/g4$h$a;)Landroidx/media3/common/l1;

    move-result-object v5

    iput-object v5, v0, Landroidx/media3/common/g4$h;->m:Landroidx/media3/common/l1;

    .line 83
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->r(Landroidx/media3/common/g4$h$a;)Landroidx/media3/common/t4;

    move-result-object v5

    iput-object v5, v0, Landroidx/media3/common/g4$h;->n:Landroidx/media3/common/t4;

    .line 84
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->t(Landroidx/media3/common/g4$h$a;)Landroidx/media3/common/h;

    move-result-object v5

    iput-object v5, v0, Landroidx/media3/common/g4$h;->o:Landroidx/media3/common/h;

    .line 85
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->u(Landroidx/media3/common/g4$h$a;)I

    move-result v5

    iput v5, v0, Landroidx/media3/common/g4$h;->p:I

    .line 86
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->v(Landroidx/media3/common/g4$h$a;)F

    move-result v5

    iput v5, v0, Landroidx/media3/common/g4$h;->q:F

    .line 87
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->w(Landroidx/media3/common/g4$h$a;)F

    move-result v5

    iput v5, v0, Landroidx/media3/common/g4$h;->r:F

    .line 88
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->x(Landroidx/media3/common/g4$h$a;)Landroidx/media3/common/b5;

    move-result-object v5

    iput-object v5, v0, Landroidx/media3/common/g4$h;->s:Landroidx/media3/common/b5;

    .line 89
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->y(Landroidx/media3/common/g4$h$a;)Landroidx/media3/common/text/e;

    move-result-object v5

    iput-object v5, v0, Landroidx/media3/common/g4$h;->t:Landroidx/media3/common/text/e;

    .line 90
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->z(Landroidx/media3/common/g4$h$a;)Landroidx/media3/common/e0;

    move-result-object v5

    iput-object v5, v0, Landroidx/media3/common/g4$h;->u:Landroidx/media3/common/e0;

    .line 91
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->A(Landroidx/media3/common/g4$h$a;)I

    move-result v5

    iput v5, v0, Landroidx/media3/common/g4$h;->v:I

    .line 92
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->B(Landroidx/media3/common/g4$h$a;)Z

    move-result v5

    iput-boolean v5, v0, Landroidx/media3/common/g4$h;->w:Z

    .line 93
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->C(Landroidx/media3/common/g4$h$a;)Landroidx/media3/common/util/v0;

    move-result-object v5

    iput-object v5, v0, Landroidx/media3/common/g4$h;->x:Landroidx/media3/common/util/v0;

    .line 94
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->E(Landroidx/media3/common/g4$h$a;)Z

    move-result v5

    iput-boolean v5, v0, Landroidx/media3/common/g4$h;->y:Z

    .line 95
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->F(Landroidx/media3/common/g4$h$a;)Landroidx/media3/common/g1;

    move-result-object v5

    iput-object v5, v0, Landroidx/media3/common/g4$h;->z:Landroidx/media3/common/g1;

    .line 96
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->N(Landroidx/media3/common/g4$h$a;)Landroidx/media3/common/o4;

    move-result-object v5

    iput-object v5, v0, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 97
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 98
    iput-object v1, v0, Landroidx/media3/common/g4$h;->B:Landroidx/media3/common/x4;

    .line 99
    iput-object v2, v0, Landroidx/media3/common/g4$h;->C:Landroidx/media3/common/f1;

    .line 100
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->G(Landroidx/media3/common/g4$h$a;)Landroidx/media3/common/f1;

    move-result-object v1

    iput-object v1, v0, Landroidx/media3/common/g4$h;->D:Landroidx/media3/common/f1;

    .line 101
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->R(Landroidx/media3/common/g4$h$a;)I

    move-result v1

    iput v1, v0, Landroidx/media3/common/g4$h;->E:I

    .line 102
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->P(Landroidx/media3/common/g4$h$a;)I

    move-result v1

    iput v1, v0, Landroidx/media3/common/g4$h;->F:I

    .line 103
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->Q(Landroidx/media3/common/g4$h$a;)I

    move-result v1

    iput v1, v0, Landroidx/media3/common/g4$h;->G:I

    .line 104
    iput-object v4, v0, Landroidx/media3/common/g4$h;->H:Landroidx/media3/common/g4$g;

    .line 105
    iput-object v6, v0, Landroidx/media3/common/g4$h;->I:Landroidx/media3/common/g4$g;

    .line 106
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->H(Landroidx/media3/common/g4$h$a;)Landroidx/media3/common/g4$g;

    move-result-object v1

    iput-object v1, v0, Landroidx/media3/common/g4$h;->J:Landroidx/media3/common/g4$g;

    .line 107
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->I(Landroidx/media3/common/g4$h$a;)Landroidx/media3/common/g4$g;

    move-result-object v1

    iput-object v1, v0, Landroidx/media3/common/g4$h;->K:Landroidx/media3/common/g4$g;

    .line 108
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->J(Landroidx/media3/common/g4$h$a;)Landroidx/media3/common/g4$g;

    move-result-object v1

    iput-object v1, v0, Landroidx/media3/common/g4$h;->L:Landroidx/media3/common/g4$g;

    .line 109
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->K(Landroidx/media3/common/g4$h$a;)Z

    move-result v1

    iput-boolean v1, v0, Landroidx/media3/common/g4$h;->M:Z

    .line 110
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->L(Landroidx/media3/common/g4$h$a;)I

    move-result v1

    iput v1, v0, Landroidx/media3/common/g4$h;->N:I

    .line 111
    invoke-static/range {p1 .. p1}, Landroidx/media3/common/g4$h$a;->M(Landroidx/media3/common/g4$h$a;)J

    move-result-wide v1

    iput-wide v1, v0, Landroidx/media3/common/g4$h;->O:J

    .line 112
    iput-boolean v3, v0, Landroidx/media3/common/g4$h;->P:Z

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/common/g4$h$a;Landroidx/media3/common/g4$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/common/g4$h;-><init>(Landroidx/media3/common/g4$h$a;)V

    return-void
.end method

.method static synthetic a(Landroidx/media3/common/g4$h;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/common/g4$h;->P:Z

    .line 3
    return p0
.end method


# virtual methods
.method public b()Landroidx/media3/common/g4$h$a;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/g4$h$a;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Landroidx/media3/common/g4$h$a;-><init>(Landroidx/media3/common/g4$h;Landroidx/media3/common/g4$a;)V

    .line 7
    return-object v0
.end method

.method public c()Lcom/google/common/collect/k6;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/common/collect/k6<",
            "Landroidx/media3/common/g4$c;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 3
    instance-of v1, v0, Landroidx/media3/common/g4$f;

    .line 5
    if-eqz v1, :cond_0

    .line 7
    check-cast v0, Landroidx/media3/common/g4$f;

    .line 9
    invoke-static {v0}, Landroidx/media3/common/g4$f;->D(Landroidx/media3/common/g4$f;)Lcom/google/common/collect/k6;

    .line 12
    move-result-object v0

    .line 13
    return-object v0

    .line 14
    :cond_0
    new-instance v0, Landroidx/media3/common/o4$d;

    .line 16
    invoke-direct {v0}, Landroidx/media3/common/o4$d;-><init>()V

    .line 19
    new-instance v1, Landroidx/media3/common/o4$b;

    .line 21
    invoke-direct {v1}, Landroidx/media3/common/o4$b;-><init>()V

    .line 24
    iget-object v2, p0, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 26
    invoke-virtual {v2}, Landroidx/media3/common/o4;->y()I

    .line 29
    move-result v2

    .line 30
    invoke-static {v2}, Lcom/google/common/collect/k6;->t(I)Lcom/google/common/collect/k6$a;

    .line 33
    move-result-object v2

    .line 34
    const/4 v3, 0x0

    .line 35
    :goto_0
    iget-object v4, p0, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 37
    invoke-virtual {v4}, Landroidx/media3/common/o4;->y()I

    .line 40
    move-result v4

    .line 41
    if-ge v3, v4, :cond_1

    .line 43
    invoke-static {p0, v3, v1, v0}, Landroidx/media3/common/g4$c;->a(Landroidx/media3/common/g4$h;ILandroidx/media3/common/o4$b;Landroidx/media3/common/o4$d;)Landroidx/media3/common/g4$c;

    .line 46
    move-result-object v4

    .line 47
    invoke-virtual {v2, v4}, Lcom/google/common/collect/k6$a;->j(Ljava/lang/Object;)Lcom/google/common/collect/k6$a;

    .line 50
    add-int/lit8 v3, v3, 0x1

    .line 52
    goto :goto_0

    .line 53
    :cond_1
    invoke-virtual {v2}, Lcom/google/common/collect/k6$a;->n()Lcom/google/common/collect/k6;

    .line 56
    move-result-object v0

    .line 57
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7
    .param p1    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Landroidx/media3/common/g4$h;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Landroidx/media3/common/g4$h;

    .line 13
    iget-boolean v1, p0, Landroidx/media3/common/g4$h;->b:Z

    .line 15
    iget-boolean v3, p1, Landroidx/media3/common/g4$h;->b:Z

    .line 17
    if-ne v1, v3, :cond_2

    .line 19
    iget v1, p0, Landroidx/media3/common/g4$h;->c:I

    .line 21
    iget v3, p1, Landroidx/media3/common/g4$h;->c:I

    .line 23
    if-ne v1, v3, :cond_2

    .line 25
    iget-object v1, p0, Landroidx/media3/common/g4$h;->a:Landroidx/media3/common/m1$c;

    .line 27
    iget-object v3, p1, Landroidx/media3/common/g4$h;->a:Landroidx/media3/common/m1$c;

    .line 29
    invoke-virtual {v1, v3}, Landroidx/media3/common/m1$c;->equals(Ljava/lang/Object;)Z

    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_2

    .line 35
    iget v1, p0, Landroidx/media3/common/g4$h;->d:I

    .line 37
    iget v3, p1, Landroidx/media3/common/g4$h;->d:I

    .line 39
    if-ne v1, v3, :cond_2

    .line 41
    iget v1, p0, Landroidx/media3/common/g4$h;->e:I

    .line 43
    iget v3, p1, Landroidx/media3/common/g4$h;->e:I

    .line 45
    if-ne v1, v3, :cond_2

    .line 47
    iget-object v1, p0, Landroidx/media3/common/g4$h;->f:Landroidx/media3/common/PlaybackException;

    .line 49
    iget-object v3, p1, Landroidx/media3/common/g4$h;->f:Landroidx/media3/common/PlaybackException;

    .line 51
    invoke-static {v1, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_2

    .line 57
    iget v1, p0, Landroidx/media3/common/g4$h;->g:I

    .line 59
    iget v3, p1, Landroidx/media3/common/g4$h;->g:I

    .line 61
    if-ne v1, v3, :cond_2

    .line 63
    iget-boolean v1, p0, Landroidx/media3/common/g4$h;->h:Z

    .line 65
    iget-boolean v3, p1, Landroidx/media3/common/g4$h;->h:Z

    .line 67
    if-ne v1, v3, :cond_2

    .line 69
    iget-boolean v1, p0, Landroidx/media3/common/g4$h;->i:Z

    .line 71
    iget-boolean v3, p1, Landroidx/media3/common/g4$h;->i:Z

    .line 73
    if-ne v1, v3, :cond_2

    .line 75
    iget-wide v3, p0, Landroidx/media3/common/g4$h;->j:J

    .line 77
    iget-wide v5, p1, Landroidx/media3/common/g4$h;->j:J

    .line 79
    cmp-long v1, v3, v5

    .line 81
    if-nez v1, :cond_2

    .line 83
    iget-wide v3, p0, Landroidx/media3/common/g4$h;->k:J

    .line 85
    iget-wide v5, p1, Landroidx/media3/common/g4$h;->k:J

    .line 87
    cmp-long v1, v3, v5

    .line 89
    if-nez v1, :cond_2

    .line 91
    iget-wide v3, p0, Landroidx/media3/common/g4$h;->l:J

    .line 93
    iget-wide v5, p1, Landroidx/media3/common/g4$h;->l:J

    .line 95
    cmp-long v1, v3, v5

    .line 97
    if-nez v1, :cond_2

    .line 99
    iget-object v1, p0, Landroidx/media3/common/g4$h;->m:Landroidx/media3/common/l1;

    .line 101
    iget-object v3, p1, Landroidx/media3/common/g4$h;->m:Landroidx/media3/common/l1;

    .line 103
    invoke-virtual {v1, v3}, Landroidx/media3/common/l1;->equals(Ljava/lang/Object;)Z

    .line 106
    move-result v1

    .line 107
    if-eqz v1, :cond_2

    .line 109
    iget-object v1, p0, Landroidx/media3/common/g4$h;->n:Landroidx/media3/common/t4;

    .line 111
    iget-object v3, p1, Landroidx/media3/common/g4$h;->n:Landroidx/media3/common/t4;

    .line 113
    invoke-virtual {v1, v3}, Landroidx/media3/common/t4;->equals(Ljava/lang/Object;)Z

    .line 116
    move-result v1

    .line 117
    if-eqz v1, :cond_2

    .line 119
    iget-object v1, p0, Landroidx/media3/common/g4$h;->o:Landroidx/media3/common/h;

    .line 121
    iget-object v3, p1, Landroidx/media3/common/g4$h;->o:Landroidx/media3/common/h;

    .line 123
    invoke-virtual {v1, v3}, Landroidx/media3/common/h;->equals(Ljava/lang/Object;)Z

    .line 126
    move-result v1

    .line 127
    if-eqz v1, :cond_2

    .line 129
    iget v1, p0, Landroidx/media3/common/g4$h;->q:F

    .line 131
    iget v3, p1, Landroidx/media3/common/g4$h;->q:F

    .line 133
    cmpl-float v1, v1, v3

    .line 135
    if-nez v1, :cond_2

    .line 137
    iget v1, p0, Landroidx/media3/common/g4$h;->r:F

    .line 139
    iget v3, p1, Landroidx/media3/common/g4$h;->r:F

    .line 141
    cmpl-float v1, v1, v3

    .line 143
    if-nez v1, :cond_2

    .line 145
    iget-object v1, p0, Landroidx/media3/common/g4$h;->s:Landroidx/media3/common/b5;

    .line 147
    iget-object v3, p1, Landroidx/media3/common/g4$h;->s:Landroidx/media3/common/b5;

    .line 149
    invoke-virtual {v1, v3}, Landroidx/media3/common/b5;->equals(Ljava/lang/Object;)Z

    .line 152
    move-result v1

    .line 153
    if-eqz v1, :cond_2

    .line 155
    iget-object v1, p0, Landroidx/media3/common/g4$h;->t:Landroidx/media3/common/text/e;

    .line 157
    iget-object v3, p1, Landroidx/media3/common/g4$h;->t:Landroidx/media3/common/text/e;

    .line 159
    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 162
    move-result v1

    .line 163
    if-eqz v1, :cond_2

    .line 165
    iget-object v1, p0, Landroidx/media3/common/g4$h;->u:Landroidx/media3/common/e0;

    .line 167
    iget-object v3, p1, Landroidx/media3/common/g4$h;->u:Landroidx/media3/common/e0;

    .line 169
    invoke-virtual {v1, v3}, Landroidx/media3/common/e0;->equals(Ljava/lang/Object;)Z

    .line 172
    move-result v1

    .line 173
    if-eqz v1, :cond_2

    .line 175
    iget v1, p0, Landroidx/media3/common/g4$h;->v:I

    .line 177
    iget v3, p1, Landroidx/media3/common/g4$h;->v:I

    .line 179
    if-ne v1, v3, :cond_2

    .line 181
    iget-boolean v1, p0, Landroidx/media3/common/g4$h;->w:Z

    .line 183
    iget-boolean v3, p1, Landroidx/media3/common/g4$h;->w:Z

    .line 185
    if-ne v1, v3, :cond_2

    .line 187
    iget-object v1, p0, Landroidx/media3/common/g4$h;->x:Landroidx/media3/common/util/v0;

    .line 189
    iget-object v3, p1, Landroidx/media3/common/g4$h;->x:Landroidx/media3/common/util/v0;

    .line 191
    invoke-virtual {v1, v3}, Landroidx/media3/common/util/v0;->equals(Ljava/lang/Object;)Z

    .line 194
    move-result v1

    .line 195
    if-eqz v1, :cond_2

    .line 197
    iget-boolean v1, p0, Landroidx/media3/common/g4$h;->y:Z

    .line 199
    iget-boolean v3, p1, Landroidx/media3/common/g4$h;->y:Z

    .line 201
    if-ne v1, v3, :cond_2

    .line 203
    iget-object v1, p0, Landroidx/media3/common/g4$h;->z:Landroidx/media3/common/g1;

    .line 205
    iget-object v3, p1, Landroidx/media3/common/g4$h;->z:Landroidx/media3/common/g1;

    .line 207
    invoke-virtual {v1, v3}, Landroidx/media3/common/g1;->equals(Ljava/lang/Object;)Z

    .line 210
    move-result v1

    .line 211
    if-eqz v1, :cond_2

    .line 213
    iget-object v1, p0, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 215
    iget-object v3, p1, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 217
    invoke-virtual {v1, v3}, Landroidx/media3/common/o4;->equals(Ljava/lang/Object;)Z

    .line 220
    move-result v1

    .line 221
    if-eqz v1, :cond_2

    .line 223
    iget-object v1, p0, Landroidx/media3/common/g4$h;->B:Landroidx/media3/common/x4;

    .line 225
    iget-object v3, p1, Landroidx/media3/common/g4$h;->B:Landroidx/media3/common/x4;

    .line 227
    invoke-virtual {v1, v3}, Landroidx/media3/common/x4;->equals(Ljava/lang/Object;)Z

    .line 230
    move-result v1

    .line 231
    if-eqz v1, :cond_2

    .line 233
    iget-object v1, p0, Landroidx/media3/common/g4$h;->C:Landroidx/media3/common/f1;

    .line 235
    iget-object v3, p1, Landroidx/media3/common/g4$h;->C:Landroidx/media3/common/f1;

    .line 237
    invoke-virtual {v1, v3}, Landroidx/media3/common/f1;->equals(Ljava/lang/Object;)Z

    .line 240
    move-result v1

    .line 241
    if-eqz v1, :cond_2

    .line 243
    iget-object v1, p0, Landroidx/media3/common/g4$h;->D:Landroidx/media3/common/f1;

    .line 245
    iget-object v3, p1, Landroidx/media3/common/g4$h;->D:Landroidx/media3/common/f1;

    .line 247
    invoke-virtual {v1, v3}, Landroidx/media3/common/f1;->equals(Ljava/lang/Object;)Z

    .line 250
    move-result v1

    .line 251
    if-eqz v1, :cond_2

    .line 253
    iget v1, p0, Landroidx/media3/common/g4$h;->E:I

    .line 255
    iget v3, p1, Landroidx/media3/common/g4$h;->E:I

    .line 257
    if-ne v1, v3, :cond_2

    .line 259
    iget v1, p0, Landroidx/media3/common/g4$h;->F:I

    .line 261
    iget v3, p1, Landroidx/media3/common/g4$h;->F:I

    .line 263
    if-ne v1, v3, :cond_2

    .line 265
    iget v1, p0, Landroidx/media3/common/g4$h;->G:I

    .line 267
    iget v3, p1, Landroidx/media3/common/g4$h;->G:I

    .line 269
    if-ne v1, v3, :cond_2

    .line 271
    iget-object v1, p0, Landroidx/media3/common/g4$h;->H:Landroidx/media3/common/g4$g;

    .line 273
    iget-object v3, p1, Landroidx/media3/common/g4$h;->H:Landroidx/media3/common/g4$g;

    .line 275
    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 278
    move-result v1

    .line 279
    if-eqz v1, :cond_2

    .line 281
    iget-object v1, p0, Landroidx/media3/common/g4$h;->I:Landroidx/media3/common/g4$g;

    .line 283
    iget-object v3, p1, Landroidx/media3/common/g4$h;->I:Landroidx/media3/common/g4$g;

    .line 285
    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 288
    move-result v1

    .line 289
    if-eqz v1, :cond_2

    .line 291
    iget-object v1, p0, Landroidx/media3/common/g4$h;->J:Landroidx/media3/common/g4$g;

    .line 293
    iget-object v3, p1, Landroidx/media3/common/g4$h;->J:Landroidx/media3/common/g4$g;

    .line 295
    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 298
    move-result v1

    .line 299
    if-eqz v1, :cond_2

    .line 301
    iget-object v1, p0, Landroidx/media3/common/g4$h;->K:Landroidx/media3/common/g4$g;

    .line 303
    iget-object v3, p1, Landroidx/media3/common/g4$h;->K:Landroidx/media3/common/g4$g;

    .line 305
    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 308
    move-result v1

    .line 309
    if-eqz v1, :cond_2

    .line 311
    iget-object v1, p0, Landroidx/media3/common/g4$h;->L:Landroidx/media3/common/g4$g;

    .line 313
    iget-object v3, p1, Landroidx/media3/common/g4$h;->L:Landroidx/media3/common/g4$g;

    .line 315
    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 318
    move-result v1

    .line 319
    if-eqz v1, :cond_2

    .line 321
    iget-boolean v1, p0, Landroidx/media3/common/g4$h;->M:Z

    .line 323
    iget-boolean v3, p1, Landroidx/media3/common/g4$h;->M:Z

    .line 325
    if-ne v1, v3, :cond_2

    .line 327
    iget v1, p0, Landroidx/media3/common/g4$h;->N:I

    .line 329
    iget v3, p1, Landroidx/media3/common/g4$h;->N:I

    .line 331
    if-ne v1, v3, :cond_2

    .line 333
    iget-wide v3, p0, Landroidx/media3/common/g4$h;->O:J

    .line 335
    iget-wide v5, p1, Landroidx/media3/common/g4$h;->O:J

    .line 337
    cmp-long p1, v3, v5

    .line 339
    if-nez p1, :cond_2

    .line 341
    return v0

    .line 342
    :cond_2
    return v2
.end method

.method public hashCode()I
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/g4$h;->a:Landroidx/media3/common/m1$c;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/common/m1$c;->hashCode()I

    .line 6
    move-result v0

    .line 7
    add-int/lit16 v0, v0, 0xd9

    .line 9
    mul-int/lit8 v0, v0, 0x1f

    .line 11
    iget-boolean v1, p0, Landroidx/media3/common/g4$h;->b:Z

    .line 13
    add-int/2addr v0, v1

    .line 14
    mul-int/lit8 v0, v0, 0x1f

    .line 16
    iget v1, p0, Landroidx/media3/common/g4$h;->c:I

    .line 18
    add-int/2addr v0, v1

    .line 19
    mul-int/lit8 v0, v0, 0x1f

    .line 21
    iget v1, p0, Landroidx/media3/common/g4$h;->d:I

    .line 23
    add-int/2addr v0, v1

    .line 24
    mul-int/lit8 v0, v0, 0x1f

    .line 26
    iget v1, p0, Landroidx/media3/common/g4$h;->e:I

    .line 28
    add-int/2addr v0, v1

    .line 29
    mul-int/lit8 v0, v0, 0x1f

    .line 31
    iget-object v1, p0, Landroidx/media3/common/g4$h;->f:Landroidx/media3/common/PlaybackException;

    .line 33
    if-nez v1, :cond_0

    .line 35
    const/4 v1, 0x0

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 40
    move-result v1

    .line 41
    :goto_0
    add-int/2addr v0, v1

    .line 42
    mul-int/lit8 v0, v0, 0x1f

    .line 44
    iget v1, p0, Landroidx/media3/common/g4$h;->g:I

    .line 46
    add-int/2addr v0, v1

    .line 47
    mul-int/lit8 v0, v0, 0x1f

    .line 49
    iget-boolean v1, p0, Landroidx/media3/common/g4$h;->h:Z

    .line 51
    add-int/2addr v0, v1

    .line 52
    mul-int/lit8 v0, v0, 0x1f

    .line 54
    iget-boolean v1, p0, Landroidx/media3/common/g4$h;->i:Z

    .line 56
    add-int/2addr v0, v1

    .line 57
    mul-int/lit8 v0, v0, 0x1f

    .line 59
    iget-wide v1, p0, Landroidx/media3/common/g4$h;->j:J

    .line 61
    const/16 v3, 0x20

    .line 63
    ushr-long v4, v1, v3

    .line 65
    xor-long/2addr v1, v4

    .line 66
    long-to-int v1, v1

    .line 67
    add-int/2addr v0, v1

    .line 68
    mul-int/lit8 v0, v0, 0x1f

    .line 70
    iget-wide v1, p0, Landroidx/media3/common/g4$h;->k:J

    .line 72
    ushr-long v4, v1, v3

    .line 74
    xor-long/2addr v1, v4

    .line 75
    long-to-int v1, v1

    .line 76
    add-int/2addr v0, v1

    .line 77
    mul-int/lit8 v0, v0, 0x1f

    .line 79
    iget-wide v1, p0, Landroidx/media3/common/g4$h;->l:J

    .line 81
    ushr-long v4, v1, v3

    .line 83
    xor-long/2addr v1, v4

    .line 84
    long-to-int v1, v1

    .line 85
    add-int/2addr v0, v1

    .line 86
    mul-int/lit8 v0, v0, 0x1f

    .line 88
    iget-object v1, p0, Landroidx/media3/common/g4$h;->m:Landroidx/media3/common/l1;

    .line 90
    invoke-virtual {v1}, Landroidx/media3/common/l1;->hashCode()I

    .line 93
    move-result v1

    .line 94
    add-int/2addr v1, v0

    .line 95
    mul-int/lit8 v1, v1, 0x1f

    .line 97
    iget-object v0, p0, Landroidx/media3/common/g4$h;->n:Landroidx/media3/common/t4;

    .line 99
    invoke-virtual {v0}, Landroidx/media3/common/t4;->hashCode()I

    .line 102
    move-result v0

    .line 103
    add-int/2addr v0, v1

    .line 104
    mul-int/lit8 v0, v0, 0x1f

    .line 106
    iget-object v1, p0, Landroidx/media3/common/g4$h;->o:Landroidx/media3/common/h;

    .line 108
    invoke-virtual {v1}, Landroidx/media3/common/h;->hashCode()I

    .line 111
    move-result v1

    .line 112
    add-int/2addr v1, v0

    .line 113
    mul-int/lit8 v1, v1, 0x1f

    .line 115
    iget v0, p0, Landroidx/media3/common/g4$h;->q:F

    .line 117
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 120
    move-result v0

    .line 121
    add-int/2addr v0, v1

    .line 122
    mul-int/lit8 v0, v0, 0x1f

    .line 124
    iget v1, p0, Landroidx/media3/common/g4$h;->r:F

    .line 126
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 129
    move-result v1

    .line 130
    add-int/2addr v1, v0

    .line 131
    mul-int/lit8 v1, v1, 0x1f

    .line 133
    iget-object v0, p0, Landroidx/media3/common/g4$h;->s:Landroidx/media3/common/b5;

    .line 135
    invoke-virtual {v0}, Landroidx/media3/common/b5;->hashCode()I

    .line 138
    move-result v0

    .line 139
    add-int/2addr v0, v1

    .line 140
    mul-int/lit8 v0, v0, 0x1f

    .line 142
    iget-object v1, p0, Landroidx/media3/common/g4$h;->t:Landroidx/media3/common/text/e;

    .line 144
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 147
    move-result v1

    .line 148
    add-int/2addr v1, v0

    .line 149
    mul-int/lit8 v1, v1, 0x1f

    .line 151
    iget-object v0, p0, Landroidx/media3/common/g4$h;->u:Landroidx/media3/common/e0;

    .line 153
    invoke-virtual {v0}, Landroidx/media3/common/e0;->hashCode()I

    .line 156
    move-result v0

    .line 157
    add-int/2addr v0, v1

    .line 158
    mul-int/lit8 v0, v0, 0x1f

    .line 160
    iget v1, p0, Landroidx/media3/common/g4$h;->v:I

    .line 162
    add-int/2addr v0, v1

    .line 163
    mul-int/lit8 v0, v0, 0x1f

    .line 165
    iget-boolean v1, p0, Landroidx/media3/common/g4$h;->w:Z

    .line 167
    add-int/2addr v0, v1

    .line 168
    mul-int/lit8 v0, v0, 0x1f

    .line 170
    iget-object v1, p0, Landroidx/media3/common/g4$h;->x:Landroidx/media3/common/util/v0;

    .line 172
    invoke-virtual {v1}, Landroidx/media3/common/util/v0;->hashCode()I

    .line 175
    move-result v1

    .line 176
    add-int/2addr v1, v0

    .line 177
    mul-int/lit8 v1, v1, 0x1f

    .line 179
    iget-boolean v0, p0, Landroidx/media3/common/g4$h;->y:Z

    .line 181
    add-int/2addr v1, v0

    .line 182
    mul-int/lit8 v1, v1, 0x1f

    .line 184
    iget-object v0, p0, Landroidx/media3/common/g4$h;->z:Landroidx/media3/common/g1;

    .line 186
    invoke-virtual {v0}, Landroidx/media3/common/g1;->hashCode()I

    .line 189
    move-result v0

    .line 190
    add-int/2addr v0, v1

    .line 191
    mul-int/lit8 v0, v0, 0x1f

    .line 193
    iget-object v1, p0, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 195
    invoke-virtual {v1}, Landroidx/media3/common/o4;->hashCode()I

    .line 198
    move-result v1

    .line 199
    add-int/2addr v1, v0

    .line 200
    mul-int/lit8 v1, v1, 0x1f

    .line 202
    iget-object v0, p0, Landroidx/media3/common/g4$h;->B:Landroidx/media3/common/x4;

    .line 204
    invoke-virtual {v0}, Landroidx/media3/common/x4;->hashCode()I

    .line 207
    move-result v0

    .line 208
    add-int/2addr v0, v1

    .line 209
    mul-int/lit8 v0, v0, 0x1f

    .line 211
    iget-object v1, p0, Landroidx/media3/common/g4$h;->C:Landroidx/media3/common/f1;

    .line 213
    invoke-virtual {v1}, Landroidx/media3/common/f1;->hashCode()I

    .line 216
    move-result v1

    .line 217
    add-int/2addr v1, v0

    .line 218
    mul-int/lit8 v1, v1, 0x1f

    .line 220
    iget-object v0, p0, Landroidx/media3/common/g4$h;->D:Landroidx/media3/common/f1;

    .line 222
    invoke-virtual {v0}, Landroidx/media3/common/f1;->hashCode()I

    .line 225
    move-result v0

    .line 226
    add-int/2addr v0, v1

    .line 227
    mul-int/lit8 v0, v0, 0x1f

    .line 229
    iget v1, p0, Landroidx/media3/common/g4$h;->E:I

    .line 231
    add-int/2addr v0, v1

    .line 232
    mul-int/lit8 v0, v0, 0x1f

    .line 234
    iget v1, p0, Landroidx/media3/common/g4$h;->F:I

    .line 236
    add-int/2addr v0, v1

    .line 237
    mul-int/lit8 v0, v0, 0x1f

    .line 239
    iget v1, p0, Landroidx/media3/common/g4$h;->G:I

    .line 241
    add-int/2addr v0, v1

    .line 242
    mul-int/lit8 v0, v0, 0x1f

    .line 244
    iget-object v1, p0, Landroidx/media3/common/g4$h;->H:Landroidx/media3/common/g4$g;

    .line 246
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 249
    move-result v1

    .line 250
    add-int/2addr v1, v0

    .line 251
    mul-int/lit8 v1, v1, 0x1f

    .line 253
    iget-object v0, p0, Landroidx/media3/common/g4$h;->I:Landroidx/media3/common/g4$g;

    .line 255
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 258
    move-result v0

    .line 259
    add-int/2addr v0, v1

    .line 260
    mul-int/lit8 v0, v0, 0x1f

    .line 262
    iget-object v1, p0, Landroidx/media3/common/g4$h;->J:Landroidx/media3/common/g4$g;

    .line 264
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 267
    move-result v1

    .line 268
    add-int/2addr v1, v0

    .line 269
    mul-int/lit8 v1, v1, 0x1f

    .line 271
    iget-object v0, p0, Landroidx/media3/common/g4$h;->K:Landroidx/media3/common/g4$g;

    .line 273
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 276
    move-result v0

    .line 277
    add-int/2addr v0, v1

    .line 278
    mul-int/lit8 v0, v0, 0x1f

    .line 280
    iget-object v1, p0, Landroidx/media3/common/g4$h;->L:Landroidx/media3/common/g4$g;

    .line 282
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 285
    move-result v1

    .line 286
    add-int/2addr v1, v0

    .line 287
    mul-int/lit8 v1, v1, 0x1f

    .line 289
    iget-boolean v0, p0, Landroidx/media3/common/g4$h;->M:Z

    .line 291
    add-int/2addr v1, v0

    .line 292
    mul-int/lit8 v1, v1, 0x1f

    .line 294
    iget v0, p0, Landroidx/media3/common/g4$h;->N:I

    .line 296
    add-int/2addr v1, v0

    .line 297
    mul-int/lit8 v1, v1, 0x1f

    .line 299
    iget-wide v4, p0, Landroidx/media3/common/g4$h;->O:J

    .line 301
    ushr-long v2, v4, v3

    .line 303
    xor-long/2addr v2, v4

    .line 304
    long-to-int v0, v2

    .line 305
    add-int/2addr v1, v0

    .line 306
    return v1
.end method
