.class public final Landroidx/media3/extractor/text/subrip/a;
.super Ljava/lang/Object;
.source "SubripParser.java"

# interfaces
.implements Landroidx/media3/extractor/text/q;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# static fields
.field public static final d:I = 0x1

.field private static final e:F = 0.08f

.field private static final f:F = 0.92f

.field private static final g:F = 0.5f

.field private static final h:Ljava/lang/String;

.field private static final i:Ljava/lang/String;

.field private static final j:Ljava/util/regex/Pattern;

.field private static final k:Ljava/util/regex/Pattern;

.field private static final l:Ljava/lang/String;

.field private static final m:Ljava/lang/String;

.field private static final n:Ljava/lang/String;

.field private static final o:Ljava/lang/String;

.field private static final p:Ljava/lang/String;

.field private static final q:Ljava/lang/String;

.field private static final r:Ljava/lang/String;

.field private static final s:Ljava/lang/String;

.field private static final t:Ljava/lang/String;

.field private static final u:Ljava/lang/String;


# instance fields
.field private final a:Ljava/lang/StringBuilder;

.field private final b:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final c:Landroidx/media3/common/util/s0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "{\\an4}"

    sput-object v0, Landroidx/media3/extractor/text/subrip/a;->p:Ljava/lang/String;

    const-string v0, "{\\an5}"

    sput-object v0, Landroidx/media3/extractor/text/subrip/a;->q:Ljava/lang/String;

    const-string v0, "{\\an6}"

    sput-object v0, Landroidx/media3/extractor/text/subrip/a;->r:Ljava/lang/String;

    const-string v0, "{\\an7}"

    sput-object v0, Landroidx/media3/extractor/text/subrip/a;->s:Ljava/lang/String;

    const-string v0, "{\\an8}"

    sput-object v0, Landroidx/media3/extractor/text/subrip/a;->t:Ljava/lang/String;

    const-string v0, "{\\an9}"

    sput-object v0, Landroidx/media3/extractor/text/subrip/a;->u:Ljava/lang/String;

    const-string v0, "SubripParser"

    sput-object v0, Landroidx/media3/extractor/text/subrip/a;->h:Ljava/lang/String;

    const-string v0, "(?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?"

    sput-object v0, Landroidx/media3/extractor/text/subrip/a;->i:Ljava/lang/String;

    const-string v0, "\\{\\\\an[1-9]\\}"

    sput-object v0, Landroidx/media3/extractor/text/subrip/a;->l:Ljava/lang/String;

    const-string v0, "{\\an1}"

    sput-object v0, Landroidx/media3/extractor/text/subrip/a;->m:Ljava/lang/String;

    const-string v0, "{\\an2}"

    sput-object v0, Landroidx/media3/extractor/text/subrip/a;->n:Ljava/lang/String;

    const-string v0, "{\\an3}"

    sput-object v0, Landroidx/media3/extractor/text/subrip/a;->o:Ljava/lang/String;

    .line 1
    const-string v0, "\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*"

    .line 3
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Landroidx/media3/extractor/text/subrip/a;->j:Ljava/util/regex/Pattern;

    .line 9
    const-string v0, "\\{\\\\.*?\\}"

    .line 11
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Landroidx/media3/extractor/text/subrip/a;->k:Ljava/util/regex/Pattern;

    .line 17
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 6
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/media3/extractor/text/subrip/a;->a:Ljava/lang/StringBuilder;

    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 16
    iput-object v0, p0, Landroidx/media3/extractor/text/subrip/a;->b:Ljava/util/ArrayList;

    .line 18
    new-instance v0, Landroidx/media3/common/util/s0;

    .line 20
    invoke-direct {v0}, Landroidx/media3/common/util/s0;-><init>()V

    .line 23
    iput-object v0, p0, Landroidx/media3/extractor/text/subrip/a;->c:Landroidx/media3/common/util/s0;

    .line 25
    return-void
.end method

.method private e(Landroid/text/Spanned;Ljava/lang/String;)Landroidx/media3/common/text/a;
    .locals 16
    .param p2    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v0, p2

    .line 3
    new-instance v1, Landroidx/media3/common/text/a$c;

    .line 5
    invoke-direct {v1}, Landroidx/media3/common/text/a$c;-><init>()V

    .line 8
    move-object/from16 v2, p1

    .line 10
    invoke-virtual {v1, v2}, Landroidx/media3/common/text/a$c;->B(Ljava/lang/CharSequence;)Landroidx/media3/common/text/a$c;

    .line 13
    if-nez v0, :cond_0

    .line 15
    invoke-virtual {v1}, Landroidx/media3/common/text/a$c;->a()Landroidx/media3/common/text/a;

    .line 18
    move-result-object v0

    .line 19
    return-object v0

    .line 20
    :cond_0
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 23
    move-result v2

    .line 24
    const-string v3, "{\\an1}"

    .line 26
    const-string v5, "{\\an2}"

    .line 28
    const-string v6, "{\\an3}"

    .line 30
    const-string v7, "{\\an4}"

    .line 32
    const-string v9, "{\\an5}"

    .line 34
    const-string v10, "{\\an6}"

    .line 36
    const-string v11, "{\\an7}"

    .line 38
    const-string v13, "{\\an8}"

    .line 40
    const-string v14, "{\\an9}"

    .line 42
    const/4 v4, 0x3

    .line 43
    const/4 v8, 0x4

    .line 44
    const/4 v15, 0x1

    .line 45
    const/4 v12, 0x2

    .line 46
    sparse-switch v2, :sswitch_data_0

    .line 49
    goto :goto_0

    .line 50
    :sswitch_0
    invoke-virtual {v0, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 53
    move-result v2

    .line 54
    if-eqz v2, :cond_1

    .line 56
    const/4 v2, 0x5

    .line 57
    goto :goto_1

    .line 58
    :sswitch_1
    invoke-virtual {v0, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 61
    move-result v2

    .line 62
    if-eqz v2, :cond_1

    .line 64
    const/16 v2, 0x8

    .line 66
    goto :goto_1

    .line 67
    :sswitch_2
    invoke-virtual {v0, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    move-result v2

    .line 71
    if-eqz v2, :cond_1

    .line 73
    move v2, v12

    .line 74
    goto :goto_1

    .line 75
    :sswitch_3
    invoke-virtual {v0, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 78
    move-result v2

    .line 79
    if-eqz v2, :cond_1

    .line 81
    move v2, v8

    .line 82
    goto :goto_1

    .line 83
    :sswitch_4
    invoke-virtual {v0, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 86
    move-result v2

    .line 87
    if-eqz v2, :cond_1

    .line 89
    const/4 v2, 0x7

    .line 90
    goto :goto_1

    .line 91
    :sswitch_5
    invoke-virtual {v0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 94
    move-result v2

    .line 95
    if-eqz v2, :cond_1

    .line 97
    move v2, v15

    .line 98
    goto :goto_1

    .line 99
    :sswitch_6
    invoke-virtual {v0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 102
    move-result v2

    .line 103
    if-eqz v2, :cond_1

    .line 105
    move v2, v4

    .line 106
    goto :goto_1

    .line 107
    :sswitch_7
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 110
    move-result v2

    .line 111
    if-eqz v2, :cond_1

    .line 113
    const/4 v2, 0x6

    .line 114
    goto :goto_1

    .line 115
    :sswitch_8
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 118
    move-result v2

    .line 119
    if-eqz v2, :cond_1

    .line 121
    const/4 v2, 0x0

    .line 122
    goto :goto_1

    .line 123
    :cond_1
    :goto_0
    const/4 v2, -0x1

    .line 124
    :goto_1
    if-eqz v2, :cond_3

    .line 126
    if-eq v2, v15, :cond_3

    .line 128
    if-eq v2, v12, :cond_3

    .line 130
    if-eq v2, v4, :cond_2

    .line 132
    if-eq v2, v8, :cond_2

    .line 134
    const/4 v8, 0x5

    .line 135
    if-eq v2, v8, :cond_2

    .line 137
    invoke-virtual {v1, v15}, Landroidx/media3/common/text/a$c;->y(I)Landroidx/media3/common/text/a$c;

    .line 140
    goto :goto_2

    .line 141
    :cond_2
    invoke-virtual {v1, v12}, Landroidx/media3/common/text/a$c;->y(I)Landroidx/media3/common/text/a$c;

    .line 144
    goto :goto_2

    .line 145
    :cond_3
    const/4 v2, 0x0

    .line 146
    invoke-virtual {v1, v2}, Landroidx/media3/common/text/a$c;->y(I)Landroidx/media3/common/text/a$c;

    .line 149
    :goto_2
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 152
    move-result v2

    .line 153
    sparse-switch v2, :sswitch_data_1

    .line 156
    goto :goto_3

    .line 157
    :sswitch_9
    invoke-virtual {v0, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 160
    move-result v0

    .line 161
    if-eqz v0, :cond_4

    .line 163
    const/4 v0, 0x5

    .line 164
    goto :goto_4

    .line 165
    :sswitch_a
    invoke-virtual {v0, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 168
    move-result v0

    .line 169
    if-eqz v0, :cond_4

    .line 171
    const/4 v0, 0x4

    .line 172
    goto :goto_4

    .line 173
    :sswitch_b
    invoke-virtual {v0, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 176
    move-result v0

    .line 177
    if-eqz v0, :cond_4

    .line 179
    move v0, v4

    .line 180
    goto :goto_4

    .line 181
    :sswitch_c
    invoke-virtual {v0, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 184
    move-result v0

    .line 185
    if-eqz v0, :cond_4

    .line 187
    const/16 v0, 0x8

    .line 189
    goto :goto_4

    .line 190
    :sswitch_d
    invoke-virtual {v0, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 193
    move-result v0

    .line 194
    if-eqz v0, :cond_4

    .line 196
    const/4 v0, 0x7

    .line 197
    goto :goto_4

    .line 198
    :sswitch_e
    invoke-virtual {v0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 201
    move-result v0

    .line 202
    if-eqz v0, :cond_4

    .line 204
    const/4 v0, 0x6

    .line 205
    goto :goto_4

    .line 206
    :sswitch_f
    invoke-virtual {v0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 209
    move-result v0

    .line 210
    if-eqz v0, :cond_4

    .line 212
    move v0, v12

    .line 213
    goto :goto_4

    .line 214
    :sswitch_10
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 217
    move-result v0

    .line 218
    if-eqz v0, :cond_4

    .line 220
    move v0, v15

    .line 221
    goto :goto_4

    .line 222
    :sswitch_11
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 225
    move-result v0

    .line 226
    if-eqz v0, :cond_4

    .line 228
    const/4 v0, 0x0

    .line 229
    goto :goto_4

    .line 230
    :cond_4
    :goto_3
    const/4 v0, -0x1

    .line 231
    :goto_4
    if-eqz v0, :cond_6

    .line 233
    if-eq v0, v15, :cond_6

    .line 235
    if-eq v0, v12, :cond_6

    .line 237
    if-eq v0, v4, :cond_5

    .line 239
    const/4 v2, 0x4

    .line 240
    if-eq v0, v2, :cond_5

    .line 242
    const/4 v8, 0x5

    .line 243
    if-eq v0, v8, :cond_5

    .line 245
    invoke-virtual {v1, v15}, Landroidx/media3/common/text/a$c;->v(I)Landroidx/media3/common/text/a$c;

    .line 248
    goto :goto_5

    .line 249
    :cond_5
    const/4 v2, 0x0

    .line 250
    invoke-virtual {v1, v2}, Landroidx/media3/common/text/a$c;->v(I)Landroidx/media3/common/text/a$c;

    .line 253
    goto :goto_5

    .line 254
    :cond_6
    invoke-virtual {v1, v12}, Landroidx/media3/common/text/a$c;->v(I)Landroidx/media3/common/text/a$c;

    .line 257
    :goto_5
    invoke-virtual {v1}, Landroidx/media3/common/text/a$c;->i()I

    .line 260
    move-result v0

    .line 261
    invoke-static {v0}, Landroidx/media3/extractor/text/subrip/a;->g(I)F

    .line 264
    move-result v0

    .line 265
    invoke-virtual {v1, v0}, Landroidx/media3/common/text/a$c;->x(F)Landroidx/media3/common/text/a$c;

    .line 268
    invoke-virtual {v1}, Landroidx/media3/common/text/a$c;->f()I

    .line 271
    move-result v0

    .line 272
    invoke-static {v0}, Landroidx/media3/extractor/text/subrip/a;->g(I)F

    .line 275
    move-result v0

    .line 276
    const/4 v2, 0x0

    .line 277
    invoke-virtual {v1, v0, v2}, Landroidx/media3/common/text/a$c;->u(FI)Landroidx/media3/common/text/a$c;

    .line 280
    invoke-virtual {v1}, Landroidx/media3/common/text/a$c;->a()Landroidx/media3/common/text/a;

    .line 283
    move-result-object v0

    .line 284
    return-object v0

    .line 46
    :sswitch_data_0
    .sparse-switch
        -0x28ddbde6 -> :sswitch_8
        -0x28ddbdc7 -> :sswitch_7
        -0x28ddbda8 -> :sswitch_6
        -0x28ddbd89 -> :sswitch_5
        -0x28ddbd6a -> :sswitch_4
        -0x28ddbd4b -> :sswitch_3
        -0x28ddbd2c -> :sswitch_2
        -0x28ddbd0d -> :sswitch_1
        -0x28ddbcee -> :sswitch_0
    .end sparse-switch

    .line 153
    :sswitch_data_1
    .sparse-switch
        -0x28ddbde6 -> :sswitch_11
        -0x28ddbdc7 -> :sswitch_10
        -0x28ddbda8 -> :sswitch_f
        -0x28ddbd89 -> :sswitch_e
        -0x28ddbd6a -> :sswitch_d
        -0x28ddbd4b -> :sswitch_c
        -0x28ddbd2c -> :sswitch_b
        -0x28ddbd0d -> :sswitch_a
        -0x28ddbcee -> :sswitch_9
    .end sparse-switch
.end method

.method private f(Landroidx/media3/common/util/s0;)Ljava/nio/charset/Charset;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->e0()Ljava/nio/charset/Charset;

    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    return-object p1

    .line 8
    :cond_0
    sget-object p1, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 10
    return-object p1
.end method

.method public static g(I)F
    .locals 1
    .annotation build Landroidx/annotation/m1;
        otherwise = 0x2
    .end annotation

    .prologue
    .line 1
    if-eqz p0, :cond_2

    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p0, v0, :cond_1

    .line 6
    const/4 v0, 0x2

    .line 7
    if-ne p0, v0, :cond_0

    .line 9
    const p0, 0x3f6b851f    # 0.92f

    .line 12
    return p0

    .line 13
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 15
    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 18
    throw p0

    .line 19
    :cond_1
    const/high16 p0, 0x3f000000    # 0.5f

    .line 21
    return p0

    .line 22
    :cond_2
    const p0, 0x3da3d70a    # 0.08f

    .line 25
    return p0
.end method

.method private static h(Ljava/util/regex/Matcher;I)J
    .locals 6

    .prologue
    .line 1
    add-int/lit8 v0, p1, 0x1

    .line 3
    invoke-virtual {p0, v0}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 12
    move-result-wide v0

    .line 13
    const-wide/32 v2, 0x36ee80

    .line 16
    mul-long/2addr v0, v2

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const-wide/16 v0, 0x0

    .line 20
    :goto_0
    add-int/lit8 v2, p1, 0x2

    .line 22
    invoke-virtual {p0, v2}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    invoke-static {v2}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 32
    move-result-wide v2

    .line 33
    const-wide/32 v4, 0xea60

    .line 36
    mul-long/2addr v2, v4

    .line 37
    add-long/2addr v2, v0

    .line 38
    add-int/lit8 v0, p1, 0x3

    .line 40
    invoke-virtual {p0, v0}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 50
    move-result-wide v0

    .line 51
    const-wide/16 v4, 0x3e8

    .line 53
    mul-long/2addr v0, v4

    .line 54
    add-long/2addr v0, v2

    .line 55
    add-int/lit8 p1, p1, 0x4

    .line 57
    invoke-virtual {p0, p1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 60
    move-result-object p0

    .line 61
    if-eqz p0, :cond_1

    .line 63
    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 66
    move-result-wide p0

    .line 67
    add-long/2addr v0, p0

    .line 68
    :cond_1
    mul-long/2addr v0, v4

    .line 69
    return-wide v0
.end method

.method private i(Ljava/lang/String;Ljava/util/ArrayList;)Ljava/lang/String;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 7
    invoke-direct {v0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    sget-object v1, Landroidx/media3/extractor/text/subrip/a;->k:Ljava/util/regex/Pattern;

    .line 12
    invoke-virtual {v1, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 15
    move-result-object p1

    .line 16
    const/4 v1, 0x0

    .line 17
    :goto_0
    invoke-virtual {p1}, Ljava/util/regex/Matcher;->find()Z

    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_0

    .line 23
    invoke-virtual {p1}, Ljava/util/regex/Matcher;->group()Ljava/lang/String;

    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {p2, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 30
    invoke-virtual {p1}, Ljava/util/regex/Matcher;->start()I

    .line 33
    move-result v3

    .line 34
    sub-int/2addr v3, v1

    .line 35
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 38
    move-result v2

    .line 39
    add-int v4, v3, v2

    .line 41
    const-string v5, ""

    .line 43
    invoke-virtual {v0, v3, v4, v5}, Ljava/lang/StringBuilder;->replace(IILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    add-int/2addr v1, v2

    .line 47
    goto :goto_0

    .line 48
    :cond_0
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    move-result-object p1

    .line 52
    return-object p1
.end method


# virtual methods
.method public a([BIILandroidx/media3/extractor/text/q$b;Landroidx/media3/common/util/r;)V
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([BII",
            "Landroidx/media3/extractor/text/q$b;",
            "Landroidx/media3/common/util/r<",
            "Landroidx/media3/extractor/text/d;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v1, p2

    .line 5
    move-object/from16 v2, p4

    .line 7
    move-object/from16 v3, p5

    .line 9
    const-string v4, "SubripParser"

    .line 11
    iget-object v5, v0, Landroidx/media3/extractor/text/subrip/a;->c:Landroidx/media3/common/util/s0;

    .line 13
    add-int v6, v1, p3

    .line 15
    move-object/from16 v7, p1

    .line 17
    invoke-virtual {v5, v7, v6}, Landroidx/media3/common/util/s0;->h0([BI)V

    .line 20
    iget-object v5, v0, Landroidx/media3/extractor/text/subrip/a;->c:Landroidx/media3/common/util/s0;

    .line 22
    invoke-virtual {v5, v1}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 25
    iget-object v1, v0, Landroidx/media3/extractor/text/subrip/a;->c:Landroidx/media3/common/util/s0;

    .line 27
    invoke-direct {v0, v1}, Landroidx/media3/extractor/text/subrip/a;->f(Landroidx/media3/common/util/s0;)Ljava/nio/charset/Charset;

    .line 30
    move-result-object v1

    .line 31
    iget-wide v5, v2, Landroidx/media3/extractor/text/q$b;->a:J

    .line 33
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 38
    cmp-long v5, v5, v7

    .line 40
    if-eqz v5, :cond_0

    .line 42
    iget-boolean v5, v2, Landroidx/media3/extractor/text/q$b;->b:Z

    .line 44
    if-eqz v5, :cond_0

    .line 46
    new-instance v5, Ljava/util/ArrayList;

    .line 48
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 51
    goto :goto_0

    .line 52
    :cond_0
    const/4 v5, 0x0

    .line 53
    :goto_0
    iget-object v9, v0, Landroidx/media3/extractor/text/subrip/a;->c:Landroidx/media3/common/util/s0;

    .line 55
    invoke-virtual {v9, v1}, Landroidx/media3/common/util/s0;->E(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 58
    move-result-object v9

    .line 59
    const/4 v10, 0x0

    .line 60
    if-eqz v9, :cond_b

    .line 62
    invoke-virtual {v9}, Ljava/lang/String;->isEmpty()Z

    .line 65
    move-result v11

    .line 66
    if-eqz v11, :cond_1

    .line 68
    goto :goto_0

    .line 69
    :cond_1
    :try_start_0
    invoke-static {v9}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 72
    iget-object v9, v0, Landroidx/media3/extractor/text/subrip/a;->c:Landroidx/media3/common/util/s0;

    .line 74
    invoke-virtual {v9, v1}, Landroidx/media3/common/util/s0;->E(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 77
    move-result-object v9

    .line 78
    if-nez v9, :cond_2

    .line 80
    const-string v1, "Unexpected end"

    .line 82
    invoke-static {v4, v1}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 85
    goto/16 :goto_7

    .line 87
    :cond_2
    sget-object v11, Landroidx/media3/extractor/text/subrip/a;->j:Ljava/util/regex/Pattern;

    .line 89
    invoke-virtual {v11, v9}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 92
    move-result-object v11

    .line 93
    invoke-virtual {v11}, Ljava/util/regex/Matcher;->matches()Z

    .line 96
    move-result v12

    .line 97
    if-eqz v12, :cond_a

    .line 99
    const/4 v9, 0x1

    .line 100
    invoke-static {v11, v9}, Landroidx/media3/extractor/text/subrip/a;->h(Ljava/util/regex/Matcher;I)J

    .line 103
    move-result-wide v14

    .line 104
    const/4 v9, 0x6

    .line 105
    invoke-static {v11, v9}, Landroidx/media3/extractor/text/subrip/a;->h(Ljava/util/regex/Matcher;I)J

    .line 108
    move-result-wide v11

    .line 109
    iget-object v9, v0, Landroidx/media3/extractor/text/subrip/a;->a:Ljava/lang/StringBuilder;

    .line 111
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 114
    iget-object v9, v0, Landroidx/media3/extractor/text/subrip/a;->b:Ljava/util/ArrayList;

    .line 116
    invoke-virtual {v9}, Ljava/util/ArrayList;->clear()V

    .line 119
    iget-object v9, v0, Landroidx/media3/extractor/text/subrip/a;->c:Landroidx/media3/common/util/s0;

    .line 121
    invoke-virtual {v9, v1}, Landroidx/media3/common/util/s0;->E(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 124
    move-result-object v9

    .line 125
    :goto_1
    invoke-static {v9}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 128
    move-result v13

    .line 129
    if-nez v13, :cond_4

    .line 131
    iget-object v13, v0, Landroidx/media3/extractor/text/subrip/a;->a:Ljava/lang/StringBuilder;

    .line 133
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->length()I

    .line 136
    move-result v13

    .line 137
    if-lez v13, :cond_3

    .line 139
    iget-object v13, v0, Landroidx/media3/extractor/text/subrip/a;->a:Ljava/lang/StringBuilder;

    .line 141
    const-string v6, "<br>"

    .line 143
    invoke-virtual {v13, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    :cond_3
    iget-object v6, v0, Landroidx/media3/extractor/text/subrip/a;->a:Ljava/lang/StringBuilder;

    .line 148
    iget-object v13, v0, Landroidx/media3/extractor/text/subrip/a;->b:Ljava/util/ArrayList;

    .line 150
    invoke-direct {v0, v9, v13}, Landroidx/media3/extractor/text/subrip/a;->i(Ljava/lang/String;Ljava/util/ArrayList;)Ljava/lang/String;

    .line 153
    move-result-object v9

    .line 154
    invoke-virtual {v6, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 157
    iget-object v6, v0, Landroidx/media3/extractor/text/subrip/a;->c:Landroidx/media3/common/util/s0;

    .line 159
    invoke-virtual {v6, v1}, Landroidx/media3/common/util/s0;->E(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 162
    move-result-object v9

    .line 163
    goto :goto_1

    .line 164
    :cond_4
    iget-object v6, v0, Landroidx/media3/extractor/text/subrip/a;->a:Ljava/lang/StringBuilder;

    .line 166
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 169
    move-result-object v6

    .line 170
    invoke-static {v6}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 173
    move-result-object v6

    .line 174
    :goto_2
    iget-object v9, v0, Landroidx/media3/extractor/text/subrip/a;->b:Ljava/util/ArrayList;

    .line 176
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 179
    move-result v9

    .line 180
    if-ge v10, v9, :cond_6

    .line 182
    iget-object v9, v0, Landroidx/media3/extractor/text/subrip/a;->b:Ljava/util/ArrayList;

    .line 184
    invoke-virtual {v9, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 187
    move-result-object v9

    .line 188
    check-cast v9, Ljava/lang/String;

    .line 190
    const-string v13, "\\{\\\\an[1-9]\\}"

    .line 192
    invoke-virtual {v9, v13}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    .line 195
    move-result v13

    .line 196
    if-eqz v13, :cond_5

    .line 198
    :goto_3
    move-wide/from16 p2, v7

    .line 200
    goto :goto_4

    .line 201
    :cond_5
    add-int/lit8 v10, v10, 0x1

    .line 203
    goto :goto_2

    .line 204
    :cond_6
    const/4 v9, 0x0

    .line 205
    goto :goto_3

    .line 206
    :goto_4
    iget-wide v7, v2, Landroidx/media3/extractor/text/q$b;->a:J

    .line 208
    cmp-long v10, v7, p2

    .line 210
    if-eqz v10, :cond_7

    .line 212
    cmp-long v7, v11, v7

    .line 214
    if-ltz v7, :cond_8

    .line 216
    :cond_7
    move-wide v7, v11

    .line 217
    goto :goto_5

    .line 218
    :cond_8
    if-eqz v5, :cond_9

    .line 220
    move-wide v7, v11

    .line 221
    new-instance v12, Landroidx/media3/extractor/text/d;

    .line 223
    invoke-direct {v0, v6, v9}, Landroidx/media3/extractor/text/subrip/a;->e(Landroid/text/Spanned;Ljava/lang/String;)Landroidx/media3/common/text/a;

    .line 226
    move-result-object v6

    .line 227
    invoke-static {v6}, Lcom/google/common/collect/k6;->J(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 230
    move-result-object v13

    .line 231
    sub-long v16, v7, v14

    .line 233
    invoke-direct/range {v12 .. v17}, Landroidx/media3/extractor/text/d;-><init>(Ljava/util/List;JJ)V

    .line 236
    invoke-interface {v5, v12}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 239
    goto :goto_6

    .line 240
    :goto_5
    new-instance v12, Landroidx/media3/extractor/text/d;

    .line 242
    invoke-direct {v0, v6, v9}, Landroidx/media3/extractor/text/subrip/a;->e(Landroid/text/Spanned;Ljava/lang/String;)Landroidx/media3/common/text/a;

    .line 245
    move-result-object v6

    .line 246
    invoke-static {v6}, Lcom/google/common/collect/k6;->J(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 249
    move-result-object v13

    .line 250
    sub-long v16, v7, v14

    .line 252
    invoke-direct/range {v12 .. v17}, Landroidx/media3/extractor/text/d;-><init>(Ljava/util/List;JJ)V

    .line 255
    invoke-interface {v3, v12}, Landroidx/media3/common/util/r;->accept(Ljava/lang/Object;)V

    .line 258
    :cond_9
    :goto_6
    move-wide/from16 v7, p2

    .line 260
    goto/16 :goto_0

    .line 262
    :cond_a
    move-wide/from16 p2, v7

    .line 264
    const-string v6, "Skipping invalid timing: "

    .line 266
    invoke-virtual {v6, v9}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 269
    move-result-object v6

    .line 270
    invoke-static {v4, v6}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 273
    goto/16 :goto_0

    .line 275
    :catch_0
    move-wide/from16 p2, v7

    .line 277
    const-string v6, "Skipping invalid index: "

    .line 279
    invoke-virtual {v6, v9}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 282
    move-result-object v6

    .line 283
    invoke-static {v4, v6}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 286
    goto/16 :goto_0

    .line 288
    :cond_b
    :goto_7
    if-eqz v5, :cond_c

    .line 290
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 293
    move-result v1

    .line 294
    :goto_8
    if-ge v10, v1, :cond_c

    .line 296
    invoke-virtual {v5, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 299
    move-result-object v2

    .line 300
    add-int/lit8 v10, v10, 0x1

    .line 302
    check-cast v2, Landroidx/media3/extractor/text/d;

    .line 304
    invoke-interface {v3, v2}, Landroidx/media3/common/util/r;->accept(Ljava/lang/Object;)V

    .line 307
    goto :goto_8

    .line 308
    :cond_c
    return-void
.end method

.method public b()I
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method
