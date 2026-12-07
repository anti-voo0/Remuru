.class public final Landroidx/media3/extractor/metadata/scte35/f$c;
.super Ljava/lang/Object;
.source "SpliceScheduleCommand.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/extractor/metadata/scte35/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# instance fields
.field public final a:J

.field public final b:Z

.field public final c:Z

.field public final d:Z

.field public final e:J

.field public final f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/media3/extractor/metadata/scte35/f$b;",
            ">;"
        }
    .end annotation
.end field

.field public final g:Z

.field public final h:J

.field public final i:I

.field public final j:I

.field public final k:I


# direct methods
.method private constructor <init>(JZZZLjava/util/List;JZJIII)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JZZZ",
            "Ljava/util/List<",
            "Landroidx/media3/extractor/metadata/scte35/f$b;",
            ">;JZJIII)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p1, p0, Landroidx/media3/extractor/metadata/scte35/f$c;->a:J

    .line 6
    iput-boolean p3, p0, Landroidx/media3/extractor/metadata/scte35/f$c;->b:Z

    .line 8
    iput-boolean p4, p0, Landroidx/media3/extractor/metadata/scte35/f$c;->c:Z

    .line 10
    iput-boolean p5, p0, Landroidx/media3/extractor/metadata/scte35/f$c;->d:Z

    .line 12
    invoke-static {p6}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, Landroidx/media3/extractor/metadata/scte35/f$c;->f:Ljava/util/List;

    .line 18
    iput-wide p7, p0, Landroidx/media3/extractor/metadata/scte35/f$c;->e:J

    .line 20
    iput-boolean p9, p0, Landroidx/media3/extractor/metadata/scte35/f$c;->g:Z

    .line 22
    iput-wide p10, p0, Landroidx/media3/extractor/metadata/scte35/f$c;->h:J

    .line 24
    iput p12, p0, Landroidx/media3/extractor/metadata/scte35/f$c;->i:I

    .line 26
    iput p13, p0, Landroidx/media3/extractor/metadata/scte35/f$c;->j:I

    .line 28
    iput p14, p0, Landroidx/media3/extractor/metadata/scte35/f$c;->k:I

    .line 30
    return-void
.end method

.method static synthetic a(Landroidx/media3/common/util/s0;)Landroidx/media3/extractor/metadata/scte35/f$c;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/extractor/metadata/scte35/f$c;->b(Landroidx/media3/common/util/s0;)Landroidx/media3/extractor/metadata/scte35/f$c;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static b(Landroidx/media3/common/util/s0;)Landroidx/media3/extractor/metadata/scte35/f$c;
    .locals 23

    .prologue
    .line 1
    invoke-virtual/range {p0 .. p0}, Landroidx/media3/common/util/s0;->W()J

    .line 4
    move-result-wide v1

    .line 5
    invoke-virtual/range {p0 .. p0}, Landroidx/media3/common/util/s0;->U()I

    .line 8
    move-result v0

    .line 9
    and-int/lit16 v0, v0, 0x80

    .line 11
    const/4 v3, 0x1

    .line 12
    if-eqz v0, :cond_0

    .line 14
    move v0, v3

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move v0, v3

    .line 17
    const/4 v3, 0x0

    .line 18
    :goto_0
    new-instance v5, Ljava/util/ArrayList;

    .line 20
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 23
    if-nez v3, :cond_9

    .line 25
    invoke-virtual/range {p0 .. p0}, Landroidx/media3/common/util/s0;->U()I

    .line 28
    move-result v8

    .line 29
    and-int/lit16 v9, v8, 0x80

    .line 31
    if-eqz v9, :cond_1

    .line 33
    move v9, v0

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    const/4 v9, 0x0

    .line 36
    :goto_1
    and-int/lit8 v10, v8, 0x40

    .line 38
    if-eqz v10, :cond_2

    .line 40
    move v10, v0

    .line 41
    goto :goto_2

    .line 42
    :cond_2
    const/4 v10, 0x0

    .line 43
    :goto_2
    const/16 v11, 0x20

    .line 45
    and-int/2addr v8, v11

    .line 46
    if-eqz v8, :cond_3

    .line 48
    move v8, v0

    .line 49
    goto :goto_3

    .line 50
    :cond_3
    const/4 v8, 0x0

    .line 51
    :goto_3
    if-eqz v10, :cond_4

    .line 53
    invoke-virtual/range {p0 .. p0}, Landroidx/media3/common/util/s0;->W()J

    .line 56
    move-result-wide v12

    .line 57
    goto :goto_4

    .line 58
    :cond_4
    const-wide v12, -0x7fffffffffffffffL    # -4.9E-324

    .line 63
    :goto_4
    if-nez v10, :cond_6

    .line 65
    invoke-virtual/range {p0 .. p0}, Landroidx/media3/common/util/s0;->U()I

    .line 68
    move-result v5

    .line 69
    new-instance v14, Ljava/util/ArrayList;

    .line 71
    invoke-direct {v14, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 74
    const/4 v15, 0x0

    .line 75
    :goto_5
    if-ge v15, v5, :cond_5

    .line 77
    invoke-virtual/range {p0 .. p0}, Landroidx/media3/common/util/s0;->U()I

    .line 80
    move-result v0

    .line 81
    move/from16 v17, v5

    .line 83
    invoke-virtual/range {p0 .. p0}, Landroidx/media3/common/util/s0;->W()J

    .line 86
    move-result-wide v4

    .line 87
    new-instance v6, Landroidx/media3/extractor/metadata/scte35/f$b;

    .line 89
    const/4 v7, 0x0

    .line 90
    invoke-direct {v6, v0, v4, v5, v7}, Landroidx/media3/extractor/metadata/scte35/f$b;-><init>(IJLandroidx/media3/extractor/metadata/scte35/f$a;)V

    .line 93
    invoke-virtual {v14, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 96
    add-int/lit8 v15, v15, 0x1

    .line 98
    move/from16 v5, v17

    .line 100
    const/4 v0, 0x1

    .line 101
    goto :goto_5

    .line 102
    :cond_5
    move-object v5, v14

    .line 103
    :cond_6
    if-eqz v8, :cond_8

    .line 105
    invoke-virtual/range {p0 .. p0}, Landroidx/media3/common/util/s0;->U()I

    .line 108
    move-result v0

    .line 109
    int-to-long v6, v0

    .line 110
    const-wide/16 v14, 0x80

    .line 112
    and-long/2addr v14, v6

    .line 113
    const-wide/16 v17, 0x0

    .line 115
    cmp-long v0, v14, v17

    .line 117
    if-eqz v0, :cond_7

    .line 119
    const/16 v16, 0x1

    .line 121
    goto :goto_6

    .line 122
    :cond_7
    const/16 v16, 0x0

    .line 124
    :goto_6
    const-wide/16 v14, 0x1

    .line 126
    and-long/2addr v6, v14

    .line 127
    shl-long/2addr v6, v11

    .line 128
    invoke-virtual/range {p0 .. p0}, Landroidx/media3/common/util/s0;->W()J

    .line 131
    move-result-wide v14

    .line 132
    or-long/2addr v6, v14

    .line 133
    const-wide/16 v14, 0x3e8

    .line 135
    mul-long/2addr v6, v14

    .line 136
    const-wide/16 v14, 0x5a

    .line 138
    div-long/2addr v6, v14

    .line 139
    move/from16 v4, v16

    .line 141
    goto :goto_7

    .line 142
    :cond_8
    const/4 v4, 0x0

    .line 143
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 148
    :goto_7
    invoke-virtual/range {p0 .. p0}, Landroidx/media3/common/util/s0;->c0()I

    .line 151
    move-result v0

    .line 152
    invoke-virtual/range {p0 .. p0}, Landroidx/media3/common/util/s0;->U()I

    .line 155
    move-result v8

    .line 156
    invoke-virtual/range {p0 .. p0}, Landroidx/media3/common/util/s0;->U()I

    .line 159
    move-result v11

    .line 160
    move v14, v9

    .line 161
    move v9, v4

    .line 162
    move v4, v14

    .line 163
    move v14, v11

    .line 164
    move-wide/from16 v19, v12

    .line 166
    move v12, v0

    .line 167
    move v13, v8

    .line 168
    move-wide/from16 v21, v6

    .line 170
    move-object v6, v5

    .line 171
    move v5, v10

    .line 172
    move-wide/from16 v7, v19

    .line 174
    move-wide/from16 v10, v21

    .line 176
    goto :goto_8

    .line 177
    :cond_9
    move-object v6, v5

    .line 178
    const/4 v4, 0x0

    .line 179
    const/4 v5, 0x0

    .line 180
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 185
    const/4 v9, 0x0

    .line 186
    const-wide v10, -0x7fffffffffffffffL    # -4.9E-324

    .line 191
    const/4 v12, 0x0

    .line 192
    const/4 v13, 0x0

    .line 193
    const/4 v14, 0x0

    .line 194
    :goto_8
    new-instance v0, Landroidx/media3/extractor/metadata/scte35/f$c;

    .line 196
    invoke-direct/range {v0 .. v14}, Landroidx/media3/extractor/metadata/scte35/f$c;-><init>(JZZZLjava/util/List;JZJIII)V

    .line 199
    return-object v0
.end method
