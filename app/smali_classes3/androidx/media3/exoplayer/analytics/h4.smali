.class public final Landroidx/media3/exoplayer/analytics/h4;
.super Ljava/lang/Object;
.source "PlaybackStats.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/analytics/h4$c;,
        Landroidx/media3/exoplayer/analytics/h4$a;,
        Landroidx/media3/exoplayer/analytics/h4$b;
    }
.end annotation


# static fields
.field public static final O:I = 0x0

.field public static final P:I = 0x1

.field public static final Q:I = 0x2

.field public static final R:I = 0x3

.field public static final S:I = 0x4

.field public static final T:I = 0x5

.field public static final U:I = 0x6

.field public static final V:I = 0x7

.field public static final W:I = 0x9

.field public static final X:I = 0xa

.field public static final Y:I = 0xb

.field public static final Z:I = 0xc

.field public static final a0:I = 0xd

.field public static final b0:I = 0xe

.field public static final c0:I = 0xf

.field static final d0:I = 0x10

.field public static final e0:Landroidx/media3/exoplayer/analytics/h4;


# instance fields
.field public final A:I

.field public final B:J

.field public final C:I

.field public final D:J

.field public final E:J

.field public final F:J

.field public final G:J

.field public final H:J

.field public final I:I

.field public final J:I

.field public final K:I

.field public final L:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/analytics/h4$a;",
            ">;"
        }
    .end annotation
.end field

.field public final M:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/analytics/h4$a;",
            ">;"
        }
    .end annotation
.end field

.field private final N:[J

.field public final a:I

.field public final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/analytics/h4$c;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "[J>;"
        }
    .end annotation
.end field

.field public final d:J

.field public final e:I

.field public final f:I

.field public final g:I

.field public final h:I

.field public final i:J

.field public final j:I

.field public final k:I

.field public final l:I

.field public final m:I

.field public final n:I

.field public final o:J

.field public final p:I

.field public final q:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/analytics/h4$b;",
            ">;"
        }
    .end annotation
.end field

.field public final r:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/analytics/h4$b;",
            ">;"
        }
    .end annotation
.end field

.field public final s:J

.field public final t:J

.field public final u:J

.field public final v:J

.field public final w:J

.field public final x:J

.field public final y:I

.field public final z:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Landroidx/media3/exoplayer/analytics/h4;

    .line 4
    invoke-static {v0}, Landroidx/media3/exoplayer/analytics/h4;->W([Landroidx/media3/exoplayer/analytics/h4;)Landroidx/media3/exoplayer/analytics/h4;

    .line 7
    move-result-object v0

    .line 8
    sput-object v0, Landroidx/media3/exoplayer/analytics/h4;->e0:Landroidx/media3/exoplayer/analytics/h4;

    .line 10
    return-void
.end method

.method constructor <init>(I[JLjava/util/List;Ljava/util/List;JIIIIJIIIIIJILjava/util/List;Ljava/util/List;JJJJJJIIIJIJJJJJIIILjava/util/List;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I[J",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/analytics/h4$c;",
            ">;",
            "Ljava/util/List<",
            "[J>;JIIIIJIIIIIJI",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/analytics/h4$b;",
            ">;",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/analytics/h4$b;",
            ">;JJJJJJIIIJIJJJJJIII",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/analytics/h4$a;",
            ">;",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/analytics/h4$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput p1, p0, Landroidx/media3/exoplayer/analytics/h4;->a:I

    .line 3
    iput-object p2, p0, Landroidx/media3/exoplayer/analytics/h4;->N:[J

    .line 4
    invoke-static {p3}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/analytics/h4;->b:Ljava/util/List;

    .line 5
    invoke-static {p4}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/analytics/h4;->c:Ljava/util/List;

    .line 6
    iput-wide p5, p0, Landroidx/media3/exoplayer/analytics/h4;->d:J

    .line 7
    iput p7, p0, Landroidx/media3/exoplayer/analytics/h4;->e:I

    .line 8
    iput p8, p0, Landroidx/media3/exoplayer/analytics/h4;->f:I

    .line 9
    iput p9, p0, Landroidx/media3/exoplayer/analytics/h4;->g:I

    .line 10
    iput p10, p0, Landroidx/media3/exoplayer/analytics/h4;->h:I

    .line 11
    iput-wide p11, p0, Landroidx/media3/exoplayer/analytics/h4;->i:J

    .line 12
    iput p13, p0, Landroidx/media3/exoplayer/analytics/h4;->j:I

    .line 13
    iput p14, p0, Landroidx/media3/exoplayer/analytics/h4;->k:I

    .line 14
    iput p15, p0, Landroidx/media3/exoplayer/analytics/h4;->l:I

    move/from16 p1, p16

    .line 15
    iput p1, p0, Landroidx/media3/exoplayer/analytics/h4;->m:I

    move/from16 p1, p17

    .line 16
    iput p1, p0, Landroidx/media3/exoplayer/analytics/h4;->n:I

    move-wide/from16 p1, p18

    .line 17
    iput-wide p1, p0, Landroidx/media3/exoplayer/analytics/h4;->o:J

    move/from16 p1, p20

    .line 18
    iput p1, p0, Landroidx/media3/exoplayer/analytics/h4;->p:I

    .line 19
    invoke-static/range {p21 .. p21}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/analytics/h4;->q:Ljava/util/List;

    .line 20
    invoke-static/range {p22 .. p22}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/analytics/h4;->r:Ljava/util/List;

    move-wide/from16 p1, p23

    .line 21
    iput-wide p1, p0, Landroidx/media3/exoplayer/analytics/h4;->s:J

    move-wide/from16 p1, p25

    .line 22
    iput-wide p1, p0, Landroidx/media3/exoplayer/analytics/h4;->t:J

    move-wide/from16 p1, p27

    .line 23
    iput-wide p1, p0, Landroidx/media3/exoplayer/analytics/h4;->u:J

    move-wide/from16 p1, p29

    .line 24
    iput-wide p1, p0, Landroidx/media3/exoplayer/analytics/h4;->v:J

    move-wide/from16 p1, p31

    .line 25
    iput-wide p1, p0, Landroidx/media3/exoplayer/analytics/h4;->w:J

    move-wide/from16 p1, p33

    .line 26
    iput-wide p1, p0, Landroidx/media3/exoplayer/analytics/h4;->x:J

    move/from16 p1, p35

    .line 27
    iput p1, p0, Landroidx/media3/exoplayer/analytics/h4;->y:I

    move/from16 p1, p36

    .line 28
    iput p1, p0, Landroidx/media3/exoplayer/analytics/h4;->z:I

    move/from16 p1, p37

    .line 29
    iput p1, p0, Landroidx/media3/exoplayer/analytics/h4;->A:I

    move-wide/from16 p1, p38

    .line 30
    iput-wide p1, p0, Landroidx/media3/exoplayer/analytics/h4;->B:J

    move/from16 p1, p40

    .line 31
    iput p1, p0, Landroidx/media3/exoplayer/analytics/h4;->C:I

    move-wide/from16 p1, p41

    .line 32
    iput-wide p1, p0, Landroidx/media3/exoplayer/analytics/h4;->D:J

    move-wide/from16 p1, p43

    .line 33
    iput-wide p1, p0, Landroidx/media3/exoplayer/analytics/h4;->E:J

    move-wide/from16 p1, p45

    .line 34
    iput-wide p1, p0, Landroidx/media3/exoplayer/analytics/h4;->F:J

    move-wide/from16 p1, p47

    .line 35
    iput-wide p1, p0, Landroidx/media3/exoplayer/analytics/h4;->G:J

    move-wide/from16 p1, p49

    .line 36
    iput-wide p1, p0, Landroidx/media3/exoplayer/analytics/h4;->H:J

    move/from16 p1, p51

    .line 37
    iput p1, p0, Landroidx/media3/exoplayer/analytics/h4;->I:I

    move/from16 p1, p52

    .line 38
    iput p1, p0, Landroidx/media3/exoplayer/analytics/h4;->J:I

    move/from16 p1, p53

    .line 39
    iput p1, p0, Landroidx/media3/exoplayer/analytics/h4;->K:I

    .line 40
    invoke-static/range {p54 .. p54}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/analytics/h4;->L:Ljava/util/List;

    .line 41
    invoke-static/range {p55 .. p55}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/analytics/h4;->M:Ljava/util/List;

    return-void
.end method

.method public static varargs W([Landroidx/media3/exoplayer/analytics/h4;)Landroidx/media3/exoplayer/analytics/h4;
    .locals 65

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    const/16 v1, 0x10

    .line 5
    new-array v4, v1, [J

    .line 7
    array-length v2, v0

    .line 8
    const/4 v3, 0x0

    .line 9
    const-wide/16 v7, 0x0

    .line 11
    const-wide/16 v10, -0x1

    .line 13
    move v14, v3

    .line 14
    move/from16 v17, v14

    .line 16
    move/from16 v20, v17

    .line 18
    move/from16 v21, v20

    .line 20
    move/from16 v22, v21

    .line 22
    move/from16 v23, v22

    .line 24
    move/from16 v24, v23

    .line 26
    move/from16 v39, v24

    .line 28
    move/from16 v40, v39

    .line 30
    move/from16 v41, v40

    .line 32
    move/from16 v53, v41

    .line 34
    move/from16 v56, v53

    .line 36
    move/from16 v57, v56

    .line 38
    move/from16 v58, v57

    .line 40
    move-wide/from16 v25, v7

    .line 42
    move-wide/from16 v27, v25

    .line 44
    move-wide/from16 v29, v27

    .line 46
    move-wide/from16 v31, v29

    .line 48
    move-wide/from16 v33, v31

    .line 50
    move-wide/from16 v35, v33

    .line 52
    move-wide/from16 v45, v35

    .line 54
    move-wide/from16 v47, v45

    .line 56
    move-wide/from16 v49, v47

    .line 58
    move-wide/from16 v51, v49

    .line 60
    move-wide v15, v10

    .line 61
    move-wide/from16 v43, v15

    .line 63
    move-wide/from16 v54, v43

    .line 65
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 70
    const/4 v8, -0x1

    .line 71
    const-wide v12, -0x7fffffffffffffffL    # -4.9E-324

    .line 76
    const-wide v18, -0x7fffffffffffffffL    # -4.9E-324

    .line 81
    const-wide v37, -0x7fffffffffffffffL    # -4.9E-324

    .line 86
    move/from16 v7, v58

    .line 88
    move v10, v7

    .line 89
    move v11, v10

    .line 90
    :goto_0
    if-ge v7, v2, :cond_d

    .line 92
    move-wide/from16 v59, v15

    .line 94
    aget-object v15, v0, v7

    .line 96
    iget v9, v15, Landroidx/media3/exoplayer/analytics/h4;->a:I

    .line 98
    add-int/2addr v3, v9

    .line 99
    const/4 v9, 0x0

    .line 100
    :goto_1
    if-ge v9, v1, :cond_0

    .line 102
    aget-wide v61, v4, v9

    .line 104
    iget-object v1, v15, Landroidx/media3/exoplayer/analytics/h4;->N:[J

    .line 106
    aget-wide v63, v1, v9

    .line 108
    add-long v61, v61, v63

    .line 110
    aput-wide v61, v4, v9

    .line 112
    add-int/lit8 v9, v9, 0x1

    .line 114
    const/16 v1, 0x10

    .line 116
    goto :goto_1

    .line 117
    :cond_0
    cmp-long v1, v12, v37

    .line 119
    if-nez v1, :cond_1

    .line 121
    iget-wide v12, v15, Landroidx/media3/exoplayer/analytics/h4;->d:J

    .line 123
    goto :goto_2

    .line 124
    :cond_1
    iget-wide v0, v15, Landroidx/media3/exoplayer/analytics/h4;->d:J

    .line 126
    cmp-long v9, v0, v37

    .line 128
    if-eqz v9, :cond_2

    .line 130
    invoke-static {v12, v13, v0, v1}, Ljava/lang/Math;->min(JJ)J

    .line 133
    move-result-wide v12

    .line 134
    :cond_2
    :goto_2
    iget v0, v15, Landroidx/media3/exoplayer/analytics/h4;->e:I

    .line 136
    add-int/2addr v14, v0

    .line 137
    iget v0, v15, Landroidx/media3/exoplayer/analytics/h4;->f:I

    .line 139
    add-int/2addr v10, v0

    .line 140
    iget v0, v15, Landroidx/media3/exoplayer/analytics/h4;->g:I

    .line 142
    add-int/2addr v11, v0

    .line 143
    iget v0, v15, Landroidx/media3/exoplayer/analytics/h4;->h:I

    .line 145
    add-int v17, v17, v0

    .line 147
    cmp-long v0, v18, v37

    .line 149
    if-nez v0, :cond_3

    .line 151
    iget-wide v0, v15, Landroidx/media3/exoplayer/analytics/h4;->i:J

    .line 153
    move-wide/from16 v18, v0

    .line 155
    goto :goto_3

    .line 156
    :cond_3
    iget-wide v0, v15, Landroidx/media3/exoplayer/analytics/h4;->i:J

    .line 158
    cmp-long v9, v0, v37

    .line 160
    if-eqz v9, :cond_4

    .line 162
    add-long v18, v18, v0

    .line 164
    :cond_4
    :goto_3
    iget v0, v15, Landroidx/media3/exoplayer/analytics/h4;->j:I

    .line 166
    add-int v20, v20, v0

    .line 168
    iget v0, v15, Landroidx/media3/exoplayer/analytics/h4;->k:I

    .line 170
    add-int v21, v21, v0

    .line 172
    iget v0, v15, Landroidx/media3/exoplayer/analytics/h4;->l:I

    .line 174
    add-int v22, v22, v0

    .line 176
    iget v0, v15, Landroidx/media3/exoplayer/analytics/h4;->m:I

    .line 178
    add-int v23, v23, v0

    .line 180
    iget v0, v15, Landroidx/media3/exoplayer/analytics/h4;->n:I

    .line 182
    add-int v24, v24, v0

    .line 184
    cmp-long v0, v5, v37

    .line 186
    if-nez v0, :cond_5

    .line 188
    iget-wide v5, v15, Landroidx/media3/exoplayer/analytics/h4;->o:J

    .line 190
    goto :goto_4

    .line 191
    :cond_5
    iget-wide v0, v15, Landroidx/media3/exoplayer/analytics/h4;->o:J

    .line 193
    cmp-long v9, v0, v37

    .line 195
    if-eqz v9, :cond_6

    .line 197
    invoke-static {v5, v6, v0, v1}, Ljava/lang/Math;->max(JJ)J

    .line 200
    move-result-wide v5

    .line 201
    :cond_6
    :goto_4
    iget v0, v15, Landroidx/media3/exoplayer/analytics/h4;->p:I

    .line 203
    add-int v39, v39, v0

    .line 205
    iget-wide v0, v15, Landroidx/media3/exoplayer/analytics/h4;->s:J

    .line 207
    add-long v25, v25, v0

    .line 209
    iget-wide v0, v15, Landroidx/media3/exoplayer/analytics/h4;->t:J

    .line 211
    add-long v27, v27, v0

    .line 213
    iget-wide v0, v15, Landroidx/media3/exoplayer/analytics/h4;->u:J

    .line 215
    add-long v29, v29, v0

    .line 217
    iget-wide v0, v15, Landroidx/media3/exoplayer/analytics/h4;->v:J

    .line 219
    add-long v31, v31, v0

    .line 221
    iget-wide v0, v15, Landroidx/media3/exoplayer/analytics/h4;->w:J

    .line 223
    add-long v33, v33, v0

    .line 225
    iget-wide v0, v15, Landroidx/media3/exoplayer/analytics/h4;->x:J

    .line 227
    add-long v35, v35, v0

    .line 229
    iget v0, v15, Landroidx/media3/exoplayer/analytics/h4;->y:I

    .line 231
    add-int v40, v40, v0

    .line 233
    iget v0, v15, Landroidx/media3/exoplayer/analytics/h4;->z:I

    .line 235
    add-int v41, v41, v0

    .line 237
    const/4 v0, -0x1

    .line 238
    if-ne v8, v0, :cond_7

    .line 240
    iget v8, v15, Landroidx/media3/exoplayer/analytics/h4;->A:I

    .line 242
    goto :goto_5

    .line 243
    :cond_7
    iget v1, v15, Landroidx/media3/exoplayer/analytics/h4;->A:I

    .line 245
    if-eq v1, v0, :cond_8

    .line 247
    add-int/2addr v8, v1

    .line 248
    :cond_8
    :goto_5
    cmp-long v1, v43, v59

    .line 250
    if-nez v1, :cond_9

    .line 252
    iget-wide v0, v15, Landroidx/media3/exoplayer/analytics/h4;->B:J

    .line 254
    move-wide/from16 v43, v0

    .line 256
    goto :goto_6

    .line 257
    :cond_9
    iget-wide v0, v15, Landroidx/media3/exoplayer/analytics/h4;->B:J

    .line 259
    cmp-long v9, v0, v59

    .line 261
    if-eqz v9, :cond_a

    .line 263
    add-long v43, v43, v0

    .line 265
    :cond_a
    :goto_6
    iget v0, v15, Landroidx/media3/exoplayer/analytics/h4;->C:I

    .line 267
    add-int v53, v53, v0

    .line 269
    cmp-long v0, v54, v59

    .line 271
    if-nez v0, :cond_b

    .line 273
    iget-wide v0, v15, Landroidx/media3/exoplayer/analytics/h4;->D:J

    .line 275
    move-wide/from16 v54, v0

    .line 277
    goto :goto_7

    .line 278
    :cond_b
    iget-wide v0, v15, Landroidx/media3/exoplayer/analytics/h4;->D:J

    .line 280
    cmp-long v9, v0, v59

    .line 282
    if-eqz v9, :cond_c

    .line 284
    add-long v54, v54, v0

    .line 286
    :cond_c
    :goto_7
    iget-wide v0, v15, Landroidx/media3/exoplayer/analytics/h4;->E:J

    .line 288
    add-long v45, v45, v0

    .line 290
    iget-wide v0, v15, Landroidx/media3/exoplayer/analytics/h4;->F:J

    .line 292
    add-long v47, v47, v0

    .line 294
    iget-wide v0, v15, Landroidx/media3/exoplayer/analytics/h4;->G:J

    .line 296
    add-long v49, v49, v0

    .line 298
    iget-wide v0, v15, Landroidx/media3/exoplayer/analytics/h4;->H:J

    .line 300
    add-long v51, v51, v0

    .line 302
    iget v0, v15, Landroidx/media3/exoplayer/analytics/h4;->I:I

    .line 304
    add-int v56, v56, v0

    .line 306
    iget v0, v15, Landroidx/media3/exoplayer/analytics/h4;->J:I

    .line 308
    add-int v57, v57, v0

    .line 310
    iget v0, v15, Landroidx/media3/exoplayer/analytics/h4;->K:I

    .line 312
    add-int v58, v58, v0

    .line 314
    add-int/lit8 v7, v7, 0x1

    .line 316
    move-object/from16 v0, p0

    .line 318
    move-wide/from16 v15, v59

    .line 320
    const/16 v1, 0x10

    .line 322
    goto/16 :goto_0

    .line 324
    :cond_d
    new-instance v2, Landroidx/media3/exoplayer/analytics/h4;

    .line 326
    move/from16 v15, v20

    .line 328
    move/from16 v16, v21

    .line 330
    move-wide/from16 v20, v5

    .line 332
    sget-object v5, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 334
    move-object v6, v5

    .line 335
    move/from16 v9, v39

    .line 337
    move/from16 v39, v8

    .line 339
    move-wide v7, v12

    .line 340
    move/from16 v12, v17

    .line 342
    move/from16 v17, v22

    .line 344
    move/from16 v22, v9

    .line 346
    move v9, v14

    .line 347
    move-wide/from16 v13, v18

    .line 349
    move/from16 v18, v23

    .line 351
    move-object/from16 v23, v5

    .line 353
    move/from16 v19, v24

    .line 355
    move-object/from16 v24, v5

    .line 357
    move/from16 v42, v53

    .line 359
    move/from16 v53, v56

    .line 361
    move-object/from16 v56, v5

    .line 363
    move/from16 v37, v40

    .line 365
    move/from16 v38, v41

    .line 367
    move-wide/from16 v40, v43

    .line 369
    move-wide/from16 v43, v54

    .line 371
    move/from16 v54, v57

    .line 373
    move-object/from16 v57, v5

    .line 375
    move/from16 v55, v58

    .line 377
    invoke-direct/range {v2 .. v57}, Landroidx/media3/exoplayer/analytics/h4;-><init>(I[JLjava/util/List;Ljava/util/List;JIIIIJIIIIIJILjava/util/List;Ljava/util/List;JJJJJJIIIJIJJJJJIIILjava/util/List;Ljava/util/List;)V

    .line 380
    return-object v2
.end method


# virtual methods
.method public A()F
    .locals 2

    .prologue
    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 3
    invoke-virtual {p0}, Landroidx/media3/exoplayer/analytics/h4;->e()F

    .line 6
    move-result v1

    .line 7
    div-float/2addr v0, v1

    .line 8
    return v0
.end method

.method public B()F
    .locals 2

    .prologue
    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 3
    invoke-virtual {p0}, Landroidx/media3/exoplayer/analytics/h4;->H()F

    .line 6
    move-result v1

    .line 7
    div-float/2addr v0, v1

    .line 8
    return v0
.end method

.method public C()F
    .locals 2

    .prologue
    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 3
    invoke-virtual {p0}, Landroidx/media3/exoplayer/analytics/h4;->K()F

    .line 6
    move-result v1

    .line 7
    div-float/2addr v0, v1

    .line 8
    return v0
.end method

.method public D()I
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/analytics/h4;->u:J

    .line 3
    const-wide/16 v2, 0x0

    .line 5
    cmp-long v2, v0, v2

    .line 7
    if-nez v2, :cond_0

    .line 9
    const/4 v0, -0x1

    .line 10
    return v0

    .line 11
    :cond_0
    iget-wide v2, p0, Landroidx/media3/exoplayer/analytics/h4;->v:J

    .line 13
    div-long/2addr v2, v0

    .line 14
    long-to-int v0, v2

    .line 15
    return v0
.end method

.method public E()I
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/analytics/h4;->s:J

    .line 3
    const-wide/16 v2, 0x0

    .line 5
    cmp-long v2, v0, v2

    .line 7
    if-nez v2, :cond_0

    .line 9
    const/4 v0, -0x1

    .line 10
    return v0

    .line 11
    :cond_0
    iget-wide v2, p0, Landroidx/media3/exoplayer/analytics/h4;->t:J

    .line 13
    div-long/2addr v2, v0

    .line 14
    long-to-int v0, v2

    .line 15
    return v0
.end method

.method public F()J
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/analytics/h4;->e:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 10
    return-wide v0

    .line 11
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/exoplayer/analytics/h4;->U()J

    .line 14
    move-result-wide v0

    .line 15
    iget v2, p0, Landroidx/media3/exoplayer/analytics/h4;->e:I

    .line 17
    int-to-long v2, v2

    .line 18
    div-long/2addr v0, v2

    .line 19
    return-wide v0
.end method

.method public G(J)J
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/h4;->c:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 14
    return-wide p1

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    move v1, v0

    .line 17
    :goto_0
    iget-object v2, p0, Landroidx/media3/exoplayer/analytics/h4;->c:Ljava/util/List;

    .line 19
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 22
    move-result v2

    .line 23
    if-ge v1, v2, :cond_1

    .line 25
    iget-object v2, p0, Landroidx/media3/exoplayer/analytics/h4;->c:Ljava/util/List;

    .line 27
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 30
    move-result-object v2

    .line 31
    check-cast v2, [J

    .line 33
    aget-wide v3, v2, v0

    .line 35
    cmp-long v2, v3, p1

    .line 37
    if-gtz v2, :cond_1

    .line 39
    add-int/lit8 v1, v1, 0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    const/4 v2, 0x1

    .line 43
    if-nez v1, :cond_2

    .line 45
    iget-object p1, p0, Landroidx/media3/exoplayer/analytics/h4;->c:Ljava/util/List;

    .line 47
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 50
    move-result-object p1

    .line 51
    check-cast p1, [J

    .line 53
    aget-wide v0, p1, v2

    .line 55
    return-wide v0

    .line 56
    :cond_2
    iget-object v3, p0, Landroidx/media3/exoplayer/analytics/h4;->c:Ljava/util/List;

    .line 58
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 61
    move-result v3

    .line 62
    if-ne v1, v3, :cond_3

    .line 64
    iget-object p1, p0, Landroidx/media3/exoplayer/analytics/h4;->c:Ljava/util/List;

    .line 66
    invoke-static {p1, v2}, Landroidx/appcompat/view/menu/d;->a(Ljava/util/List;I)Ljava/lang/Object;

    .line 69
    move-result-object p1

    .line 70
    check-cast p1, [J

    .line 72
    aget-wide v0, p1, v2

    .line 74
    return-wide v0

    .line 75
    :cond_3
    iget-object v3, p0, Landroidx/media3/exoplayer/analytics/h4;->c:Ljava/util/List;

    .line 77
    add-int/lit8 v4, v1, -0x1

    .line 79
    invoke-interface {v3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 82
    move-result-object v3

    .line 83
    check-cast v3, [J

    .line 85
    aget-wide v5, v3, v0

    .line 87
    iget-object v3, p0, Landroidx/media3/exoplayer/analytics/h4;->c:Ljava/util/List;

    .line 89
    invoke-interface {v3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 92
    move-result-object v3

    .line 93
    check-cast v3, [J

    .line 95
    aget-wide v7, v3, v2

    .line 97
    iget-object v3, p0, Landroidx/media3/exoplayer/analytics/h4;->c:Ljava/util/List;

    .line 99
    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 102
    move-result-object v3

    .line 103
    check-cast v3, [J

    .line 105
    aget-wide v9, v3, v0

    .line 107
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/h4;->c:Ljava/util/List;

    .line 109
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 112
    move-result-object v0

    .line 113
    check-cast v0, [J

    .line 115
    aget-wide v1, v0, v2

    .line 117
    sub-long/2addr v9, v5

    .line 118
    const-wide/16 v3, 0x0

    .line 120
    cmp-long v0, v9, v3

    .line 122
    if-nez v0, :cond_4

    .line 124
    return-wide v7

    .line 125
    :cond_4
    sub-long/2addr p1, v5

    .line 126
    long-to-float p1, p1

    .line 127
    long-to-float p2, v9

    .line 128
    div-float/2addr p1, p2

    .line 129
    sub-long/2addr v1, v7

    .line 130
    long-to-float p2, v1

    .line 131
    mul-float/2addr p2, p1

    .line 132
    float-to-long p1, p2

    .line 133
    add-long/2addr v7, p1

    .line 134
    return-wide v7
.end method

.method public H()F
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/h4;->N:[J

    .line 3
    const/4 v1, 0x3

    .line 4
    aget-wide v1, v0, v1

    .line 6
    const-wide/16 v3, 0x0

    .line 8
    cmp-long v0, v1, v3

    .line 10
    if-nez v0, :cond_0

    .line 12
    const/4 v0, 0x0

    .line 13
    return v0

    .line 14
    :cond_0
    iget v0, p0, Landroidx/media3/exoplayer/analytics/h4;->K:I

    .line 16
    int-to-float v0, v0

    .line 17
    const/high16 v3, 0x447a0000    # 1000.0f

    .line 19
    mul-float/2addr v0, v3

    .line 20
    long-to-float v1, v1

    .line 21
    div-float/2addr v0, v1

    .line 22
    return v0
.end method

.method public I(J)I
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/h4;->b:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    move-result v2

    .line 12
    if-eqz v2, :cond_1

    .line 14
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    move-result-object v2

    .line 18
    check-cast v2, Landroidx/media3/exoplayer/analytics/h4$c;

    .line 20
    iget-object v3, v2, Landroidx/media3/exoplayer/analytics/h4$c;->a:Landroidx/media3/exoplayer/analytics/b$b;

    .line 22
    iget-wide v3, v3, Landroidx/media3/exoplayer/analytics/b$b;->a:J

    .line 24
    cmp-long v3, v3, p1

    .line 26
    if-lez v3, :cond_0

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    iget v1, v2, Landroidx/media3/exoplayer/analytics/h4$c;->b:I

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    :goto_1
    return v1
.end method

.method public J(I)J
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/h4;->N:[J

    .line 3
    aget-wide v1, v0, p1

    .line 5
    return-wide v1
.end method

.method public K()F
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/h4;->N:[J

    .line 3
    const/4 v1, 0x3

    .line 4
    aget-wide v1, v0, v1

    .line 6
    const-wide/16 v3, 0x0

    .line 8
    cmp-long v0, v1, v3

    .line 10
    if-nez v0, :cond_0

    .line 12
    const/4 v0, 0x0

    .line 13
    return v0

    .line 14
    :cond_0
    iget v0, p0, Landroidx/media3/exoplayer/analytics/h4;->n:I

    .line 16
    int-to-float v0, v0

    .line 17
    const/high16 v3, 0x447a0000    # 1000.0f

    .line 19
    mul-float/2addr v0, v3

    .line 20
    long-to-float v1, v1

    .line 21
    div-float/2addr v0, v1

    .line 22
    return v0
.end method

.method public L()F
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/analytics/h4;->Q()J

    .line 4
    move-result-wide v0

    .line 5
    const-wide/16 v2, 0x0

    .line 7
    cmp-long v2, v0, v2

    .line 9
    if-nez v2, :cond_0

    .line 11
    const/4 v0, 0x0

    .line 12
    return v0

    .line 13
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/exoplayer/analytics/h4;->S()J

    .line 16
    move-result-wide v2

    .line 17
    long-to-float v2, v2

    .line 18
    long-to-float v0, v0

    .line 19
    div-float/2addr v2, v0

    .line 20
    return v2
.end method

.method public M()F
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/analytics/h4;->Q()J

    .line 4
    move-result-wide v0

    .line 5
    const-wide/16 v2, 0x0

    .line 7
    cmp-long v2, v0, v2

    .line 9
    if-nez v2, :cond_0

    .line 11
    const/4 v0, 0x0

    .line 12
    return v0

    .line 13
    :cond_0
    iget-object v2, p0, Landroidx/media3/exoplayer/analytics/h4;->N:[J

    .line 15
    const/4 v3, 0x5

    .line 16
    aget-wide v3, v2, v3

    .line 18
    long-to-float v2, v3

    .line 19
    long-to-float v0, v0

    .line 20
    div-float/2addr v2, v0

    .line 21
    return v2
.end method

.method public N()J
    .locals 6

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    :goto_0
    const/16 v3, 0x10

    .line 6
    if-ge v2, v3, :cond_0

    .line 8
    iget-object v3, p0, Landroidx/media3/exoplayer/analytics/h4;->N:[J

    .line 10
    aget-wide v4, v3, v2

    .line 12
    add-long/2addr v0, v4

    .line 13
    add-int/lit8 v2, v2, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    return-wide v0
.end method

.method public O()J
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/h4;->N:[J

    .line 3
    const/4 v1, 0x2

    .line 4
    aget-wide v1, v0, v1

    .line 6
    return-wide v1
.end method

.method public P()J
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/h4;->N:[J

    .line 3
    const/4 v1, 0x4

    .line 4
    aget-wide v1, v0, v1

    .line 6
    const/4 v3, 0x7

    .line 7
    aget-wide v3, v0, v3

    .line 9
    add-long/2addr v1, v3

    .line 10
    return-wide v1
.end method

.method public Q()J
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/h4;->N:[J

    .line 3
    const/4 v1, 0x3

    .line 4
    aget-wide v1, v0, v1

    .line 6
    invoke-virtual {p0}, Landroidx/media3/exoplayer/analytics/h4;->U()J

    .line 9
    move-result-wide v3

    .line 10
    add-long/2addr v3, v1

    .line 11
    return-wide v3
.end method

.method public R()J
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/h4;->N:[J

    .line 3
    const/4 v1, 0x3

    .line 4
    aget-wide v1, v0, v1

    .line 6
    return-wide v1
.end method

.method public S()J
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/h4;->N:[J

    .line 3
    const/4 v1, 0x6

    .line 4
    aget-wide v1, v0, v1

    .line 6
    return-wide v1
.end method

.method public T()J
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/h4;->N:[J

    .line 3
    const/4 v1, 0x5

    .line 4
    aget-wide v1, v0, v1

    .line 6
    return-wide v1
.end method

.method public U()J
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/h4;->N:[J

    .line 3
    const/4 v1, 0x2

    .line 4
    aget-wide v1, v0, v1

    .line 6
    const/4 v3, 0x6

    .line 7
    aget-wide v3, v0, v3

    .line 9
    add-long/2addr v1, v3

    .line 10
    const/4 v3, 0x5

    .line 11
    aget-wide v3, v0, v3

    .line 13
    add-long/2addr v1, v3

    .line 14
    return-wide v1
.end method

.method public V()F
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/analytics/h4;->Q()J

    .line 4
    move-result-wide v0

    .line 5
    const-wide/16 v2, 0x0

    .line 7
    cmp-long v2, v0, v2

    .line 9
    if-nez v2, :cond_0

    .line 11
    const/4 v0, 0x0

    .line 12
    return v0

    .line 13
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/exoplayer/analytics/h4;->U()J

    .line 16
    move-result-wide v2

    .line 17
    long-to-float v2, v2

    .line 18
    long-to-float v0, v0

    .line 19
    div-float/2addr v2, v0

    .line 20
    return v2
.end method

.method public a()F
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/analytics/h4;->f:I

    .line 3
    iget v1, p0, Landroidx/media3/exoplayer/analytics/h4;->a:I

    .line 5
    iget v2, p0, Landroidx/media3/exoplayer/analytics/h4;->e:I

    .line 7
    sub-int/2addr v1, v2

    .line 8
    sub-int/2addr v0, v1

    .line 9
    if-nez v2, :cond_0

    .line 11
    const/4 v0, 0x0

    .line 12
    return v0

    .line 13
    :cond_0
    int-to-float v0, v0

    .line 14
    int-to-float v1, v2

    .line 15
    div-float/2addr v0, v1

    .line 16
    return v0
.end method

.method public b()F
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/h4;->N:[J

    .line 3
    const/4 v1, 0x3

    .line 4
    aget-wide v1, v0, v1

    .line 6
    const-wide/16 v3, 0x0

    .line 8
    cmp-long v0, v1, v3

    .line 10
    if-nez v0, :cond_0

    .line 12
    const/4 v0, 0x0

    .line 13
    return v0

    .line 14
    :cond_0
    iget-wide v3, p0, Landroidx/media3/exoplayer/analytics/h4;->H:J

    .line 16
    long-to-float v0, v3

    .line 17
    const/high16 v3, 0x447a0000    # 1000.0f

    .line 19
    mul-float/2addr v0, v3

    .line 20
    long-to-float v1, v1

    .line 21
    div-float/2addr v0, v1

    .line 22
    return v0
.end method

.method public c()F
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/h4;->N:[J

    .line 3
    const/4 v1, 0x3

    .line 4
    aget-wide v1, v0, v1

    .line 6
    const-wide/16 v3, 0x0

    .line 8
    cmp-long v0, v1, v3

    .line 10
    if-nez v0, :cond_0

    .line 12
    const/4 v0, 0x0

    .line 13
    return v0

    .line 14
    :cond_0
    iget-wide v3, p0, Landroidx/media3/exoplayer/analytics/h4;->G:J

    .line 16
    long-to-float v0, v3

    .line 17
    const/high16 v3, 0x447a0000    # 1000.0f

    .line 19
    mul-float/2addr v0, v3

    .line 20
    long-to-float v1, v1

    .line 21
    div-float/2addr v0, v1

    .line 22
    return v0
.end method

.method public d()F
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/analytics/h4;->e:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    iget v1, p0, Landroidx/media3/exoplayer/analytics/h4;->g:I

    .line 9
    int-to-float v1, v1

    .line 10
    int-to-float v0, v0

    .line 11
    div-float/2addr v1, v0

    .line 12
    return v1
.end method

.method public e()F
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/h4;->N:[J

    .line 3
    const/4 v1, 0x3

    .line 4
    aget-wide v1, v0, v1

    .line 6
    const-wide/16 v3, 0x0

    .line 8
    cmp-long v0, v1, v3

    .line 10
    if-nez v0, :cond_0

    .line 12
    const/4 v0, 0x0

    .line 13
    return v0

    .line 14
    :cond_0
    iget v0, p0, Landroidx/media3/exoplayer/analytics/h4;->J:I

    .line 16
    int-to-float v0, v0

    .line 17
    const/high16 v3, 0x447a0000    # 1000.0f

    .line 19
    mul-float/2addr v0, v3

    .line 20
    long-to-float v1, v1

    .line 21
    div-float/2addr v0, v1

    .line 22
    return v0
.end method

.method public f()F
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/analytics/h4;->e:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    iget v1, p0, Landroidx/media3/exoplayer/analytics/h4;->I:I

    .line 9
    int-to-float v1, v1

    .line 10
    int-to-float v0, v0

    .line 11
    div-float/2addr v1, v0

    .line 12
    return v1
.end method

.method public g()F
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/analytics/h4;->Q()J

    .line 4
    move-result-wide v0

    .line 5
    const-wide/16 v2, 0x0

    .line 7
    cmp-long v2, v0, v2

    .line 9
    if-nez v2, :cond_0

    .line 11
    const/4 v0, 0x0

    .line 12
    return v0

    .line 13
    :cond_0
    iget-object v2, p0, Landroidx/media3/exoplayer/analytics/h4;->N:[J

    .line 15
    const/4 v3, 0x2

    .line 16
    aget-wide v3, v2, v3

    .line 18
    long-to-float v2, v3

    .line 19
    long-to-float v0, v0

    .line 20
    div-float/2addr v2, v0

    .line 21
    return v2
.end method

.method public h()I
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/analytics/h4;->w:J

    .line 3
    const-wide/16 v2, 0x0

    .line 5
    cmp-long v2, v0, v2

    .line 7
    if-nez v2, :cond_0

    .line 9
    const/4 v0, -0x1

    .line 10
    return v0

    .line 11
    :cond_0
    iget-wide v2, p0, Landroidx/media3/exoplayer/analytics/h4;->x:J

    .line 13
    div-long/2addr v2, v0

    .line 14
    long-to-int v0, v2

    .line 15
    return v0
.end method

.method public i()I
    .locals 6

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/analytics/h4;->E:J

    .line 3
    const-wide/16 v2, 0x0

    .line 5
    cmp-long v2, v0, v2

    .line 7
    if-nez v2, :cond_0

    .line 9
    const/4 v0, -0x1

    .line 10
    return v0

    .line 11
    :cond_0
    iget-wide v2, p0, Landroidx/media3/exoplayer/analytics/h4;->F:J

    .line 13
    const-wide/16 v4, 0x1f40

    .line 15
    mul-long/2addr v2, v4

    .line 16
    div-long/2addr v2, v0

    .line 17
    long-to-int v0, v2

    .line 18
    return v0
.end method

.method public j()J
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/analytics/h4;->a:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 10
    return-wide v0

    .line 11
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/exoplayer/analytics/h4;->N()J

    .line 14
    move-result-wide v0

    .line 15
    iget v2, p0, Landroidx/media3/exoplayer/analytics/h4;->a:I

    .line 17
    int-to-long v2, v2

    .line 18
    div-long/2addr v0, v2

    .line 19
    return-wide v0
.end method

.method public k()I
    .locals 5

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/analytics/h4;->C:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, -0x1

    .line 6
    return v0

    .line 7
    :cond_0
    iget-wide v1, p0, Landroidx/media3/exoplayer/analytics/h4;->D:J

    .line 9
    int-to-long v3, v0

    .line 10
    div-long/2addr v1, v3

    .line 11
    long-to-int v0, v1

    .line 12
    return v0
.end method

.method public l()I
    .locals 5

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/analytics/h4;->z:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, -0x1

    .line 6
    return v0

    .line 7
    :cond_0
    iget-wide v1, p0, Landroidx/media3/exoplayer/analytics/h4;->B:J

    .line 9
    int-to-long v3, v0

    .line 10
    div-long/2addr v1, v3

    .line 11
    long-to-int v0, v1

    .line 12
    return v0
.end method

.method public m()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/analytics/h4;->y:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, -0x1

    .line 6
    return v0

    .line 7
    :cond_0
    iget v1, p0, Landroidx/media3/exoplayer/analytics/h4;->A:I

    .line 9
    div-int/2addr v1, v0

    .line 10
    return v1
.end method

.method public n()J
    .locals 5

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/analytics/h4;->j:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 10
    return-wide v0

    .line 11
    :cond_0
    iget-wide v1, p0, Landroidx/media3/exoplayer/analytics/h4;->i:J

    .line 13
    int-to-long v3, v0

    .line 14
    div-long/2addr v1, v3

    .line 15
    return-wide v1
.end method

.method public o()F
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/analytics/h4;->e:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    iget v1, p0, Landroidx/media3/exoplayer/analytics/h4;->K:I

    .line 9
    int-to-float v1, v1

    .line 10
    int-to-float v0, v0

    .line 11
    div-float/2addr v1, v0

    .line 12
    return v1
.end method

.method public p()F
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/analytics/h4;->e:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    iget v1, p0, Landroidx/media3/exoplayer/analytics/h4;->l:I

    .line 9
    int-to-float v1, v1

    .line 10
    int-to-float v0, v0

    .line 11
    div-float/2addr v1, v0

    .line 12
    return v1
.end method

.method public q()F
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/analytics/h4;->e:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    iget v1, p0, Landroidx/media3/exoplayer/analytics/h4;->k:I

    .line 9
    int-to-float v1, v1

    .line 10
    int-to-float v0, v0

    .line 11
    div-float/2addr v1, v0

    .line 12
    return v1
.end method

.method public r()J
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/analytics/h4;->e:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 10
    return-wide v0

    .line 11
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/exoplayer/analytics/h4;->P()J

    .line 14
    move-result-wide v0

    .line 15
    iget v2, p0, Landroidx/media3/exoplayer/analytics/h4;->e:I

    .line 17
    int-to-long v2, v2

    .line 18
    div-long/2addr v0, v2

    .line 19
    return-wide v0
.end method

.method public s()J
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/analytics/h4;->e:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 10
    return-wide v0

    .line 11
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/exoplayer/analytics/h4;->Q()J

    .line 14
    move-result-wide v0

    .line 15
    iget v2, p0, Landroidx/media3/exoplayer/analytics/h4;->e:I

    .line 17
    int-to-long v2, v2

    .line 18
    div-long/2addr v0, v2

    .line 19
    return-wide v0
.end method

.method public t()J
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/analytics/h4;->e:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 10
    return-wide v0

    .line 11
    :cond_0
    iget-object v1, p0, Landroidx/media3/exoplayer/analytics/h4;->N:[J

    .line 13
    const/4 v2, 0x3

    .line 14
    aget-wide v2, v1, v2

    .line 16
    int-to-long v0, v0

    .line 17
    div-long/2addr v2, v0

    .line 18
    return-wide v2
.end method

.method public u()F
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/analytics/h4;->e:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    iget v1, p0, Landroidx/media3/exoplayer/analytics/h4;->n:I

    .line 9
    int-to-float v1, v1

    .line 10
    int-to-float v0, v0

    .line 11
    div-float/2addr v1, v0

    .line 12
    return v1
.end method

.method public v()J
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/analytics/h4;->e:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 10
    return-wide v0

    .line 11
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/exoplayer/analytics/h4;->S()J

    .line 14
    move-result-wide v0

    .line 15
    iget v2, p0, Landroidx/media3/exoplayer/analytics/h4;->e:I

    .line 17
    int-to-long v2, v2

    .line 18
    div-long/2addr v0, v2

    .line 19
    return-wide v0
.end method

.method public w()F
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/analytics/h4;->e:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    iget v1, p0, Landroidx/media3/exoplayer/analytics/h4;->m:I

    .line 9
    int-to-float v1, v1

    .line 10
    int-to-float v0, v0

    .line 11
    div-float/2addr v1, v0

    .line 12
    return v1
.end method

.method public x()J
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/analytics/h4;->e:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 10
    return-wide v0

    .line 11
    :cond_0
    iget-object v1, p0, Landroidx/media3/exoplayer/analytics/h4;->N:[J

    .line 13
    const/4 v2, 0x5

    .line 14
    aget-wide v2, v1, v2

    .line 16
    int-to-long v0, v0

    .line 17
    div-long/2addr v2, v0

    .line 18
    return-wide v2
.end method

.method public y()J
    .locals 6

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/analytics/h4;->n:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 10
    return-wide v0

    .line 11
    :cond_0
    iget-object v1, p0, Landroidx/media3/exoplayer/analytics/h4;->N:[J

    .line 13
    const/4 v2, 0x6

    .line 14
    aget-wide v2, v1, v2

    .line 16
    const/4 v4, 0x7

    .line 17
    aget-wide v4, v1, v4

    .line 19
    add-long/2addr v2, v4

    .line 20
    int-to-long v0, v0

    .line 21
    div-long/2addr v2, v0

    .line 22
    return-wide v2
.end method

.method public z()J
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/analytics/h4;->m:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 10
    return-wide v0

    .line 11
    :cond_0
    iget-object v1, p0, Landroidx/media3/exoplayer/analytics/h4;->N:[J

    .line 13
    const/4 v2, 0x5

    .line 14
    aget-wide v2, v1, v2

    .line 16
    int-to-long v0, v0

    .line 17
    div-long/2addr v2, v0

    .line 18
    return-wide v2
.end method
