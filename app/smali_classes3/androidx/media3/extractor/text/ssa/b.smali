.class public final Landroidx/media3/extractor/text/ssa/b;
.super Ljava/lang/Object;
.source "SsaParser.java"

# interfaces
.implements Landroidx/media3/extractor/text/q;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# static fields
.field public static final g:I = 0x1

.field private static final h:Ljava/lang/String;

.field private static final i:Ljava/util/regex/Pattern;

.field static final j:Ljava/lang/String;

.field static final k:Ljava/lang/String;

.field private static final l:Ljava/lang/String;

.field private static final m:F = 0.05f


# instance fields
.field private final a:Z

.field private final b:Landroidx/media3/extractor/text/ssa/a;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final c:Landroidx/media3/common/util/s0;

.field private d:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Landroidx/media3/extractor/text/ssa/c;",
            ">;"
        }
    .end annotation
.end field

.field private e:F

.field private f:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "SsaParser"

    sput-object v0, Landroidx/media3/extractor/text/ssa/b;->h:Ljava/lang/String;

    const-string v0, "Format:"

    sput-object v0, Landroidx/media3/extractor/text/ssa/b;->j:Ljava/lang/String;

    const-string v0, "Style:"

    sput-object v0, Landroidx/media3/extractor/text/ssa/b;->k:Ljava/lang/String;

    const-string v0, "Dialogue:"

    sput-object v0, Landroidx/media3/extractor/text/ssa/b;->l:Ljava/lang/String;

    .line 1
    const-string v0, "(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)"

    .line 3
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Landroidx/media3/extractor/text/ssa/b;->i:Ljava/util/regex/Pattern;

    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Landroidx/media3/extractor/text/ssa/b;-><init>(Ljava/util/List;)V

    return-void
.end method

.method public constructor <init>(Ljava/util/List;)V
    .locals 3
    .param p1    # Ljava/util/List;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "[B>;)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const v0, -0x800001

    .line 3
    iput v0, p0, Landroidx/media3/extractor/text/ssa/b;->e:F

    .line 4
    iput v0, p0, Landroidx/media3/extractor/text/ssa/b;->f:F

    .line 5
    new-instance v0, Landroidx/media3/common/util/s0;

    invoke-direct {v0}, Landroidx/media3/common/util/s0;-><init>()V

    iput-object v0, p0, Landroidx/media3/extractor/text/ssa/b;->c:Landroidx/media3/common/util/s0;

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    .line 6
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_0

    const/4 v1, 0x1

    .line 7
    iput-boolean v1, p0, Landroidx/media3/extractor/text/ssa/b;->a:Z

    .line 8
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [B

    invoke-static {v0}, Landroidx/media3/common/util/r1;->W([B)Ljava/lang/String;

    move-result-object v0

    .line 9
    const-string v2, "Format:"

    invoke-virtual {v0, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    invoke-static {v2}, Lcom/google/common/base/j0;->d(Z)V

    .line 10
    invoke-static {v0}, Landroidx/media3/extractor/text/ssa/a;->a(Ljava/lang/String;)Landroidx/media3/extractor/text/ssa/a;

    move-result-object v0

    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    iput-object v0, p0, Landroidx/media3/extractor/text/ssa/b;->b:Landroidx/media3/extractor/text/ssa/a;

    .line 13
    new-instance v0, Landroidx/media3/common/util/s0;

    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [B

    invoke-direct {v0, p1}, Landroidx/media3/common/util/s0;-><init>([B)V

    sget-object p1, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-direct {p0, v0, p1}, Landroidx/media3/extractor/text/ssa/b;->k(Landroidx/media3/common/util/s0;Ljava/nio/charset/Charset;)V

    return-void

    .line 14
    :cond_0
    iput-boolean v0, p0, Landroidx/media3/extractor/text/ssa/b;->a:Z

    const/4 p1, 0x0

    .line 15
    iput-object p1, p0, Landroidx/media3/extractor/text/ssa/b;->b:Landroidx/media3/extractor/text/ssa/a;

    return-void
.end method

.method private static e(JLjava/util/List;Ljava/util/List;)I
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;",
            "Ljava/util/List<",
            "Ljava/util/List<",
            "Landroidx/media3/common/text/a;",
            ">;>;)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 4
    move-result v0

    .line 5
    add-int/lit8 v0, v0, -0x1

    .line 7
    :goto_0
    if-ltz v0, :cond_2

    .line 9
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Ljava/lang/Long;

    .line 15
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 18
    move-result-wide v1

    .line 19
    cmp-long v1, v1, p0

    .line 21
    if-nez v1, :cond_0

    .line 23
    return v0

    .line 24
    :cond_0
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Ljava/lang/Long;

    .line 30
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 33
    move-result-wide v1

    .line 34
    cmp-long v1, v1, p0

    .line 36
    if-gez v1, :cond_1

    .line 38
    add-int/lit8 v0, v0, 0x1

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    add-int/lit8 v0, v0, -0x1

    .line 43
    goto :goto_0

    .line 44
    :cond_2
    const/4 v0, 0x0

    .line 45
    :goto_1
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 48
    move-result-object p0

    .line 49
    invoke-interface {p2, v0, p0}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 52
    new-instance p0, Ljava/util/ArrayList;

    .line 54
    if-nez v0, :cond_3

    .line 56
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 59
    goto :goto_2

    .line 60
    :cond_3
    add-int/lit8 p1, v0, -0x1

    .line 62
    invoke-interface {p3, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 65
    move-result-object p1

    .line 66
    check-cast p1, Ljava/util/Collection;

    .line 68
    invoke-direct {p0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 71
    :goto_2
    invoke-interface {p3, v0, p0}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 74
    return v0
.end method

.method private static f(I)F
    .locals 1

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
    if-eq p0, v0, :cond_0

    .line 9
    const p0, -0x800001

    .line 12
    return p0

    .line 13
    :cond_0
    const p0, 0x3f733333    # 0.95f

    .line 16
    return p0

    .line 17
    :cond_1
    const/high16 p0, 0x3f000000    # 0.5f

    .line 19
    return p0

    .line 20
    :cond_2
    const p0, 0x3d4ccccd    # 0.05f

    .line 23
    return p0
.end method

.method private static g(Ljava/lang/String;ILandroidx/media3/extractor/text/ssa/c;Landroidx/media3/extractor/text/ssa/c$b;FF)Landroidx/media3/common/text/a;
    .locals 7
    .param p2    # Landroidx/media3/extractor/text/ssa/c;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Landroid/text/SpannableString;

    .line 3
    invoke-direct {v0, p0}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 6
    new-instance p0, Landroidx/media3/common/text/a$c;

    .line 8
    invoke-direct {p0}, Landroidx/media3/common/text/a$c;-><init>()V

    .line 11
    invoke-virtual {p0, v0}, Landroidx/media3/common/text/a$c;->B(Ljava/lang/CharSequence;)Landroidx/media3/common/text/a$c;

    .line 14
    invoke-virtual {p0, p1}, Landroidx/media3/common/text/a$c;->G(I)Landroidx/media3/common/text/a$c;

    .line 17
    const p1, -0x800001

    .line 20
    const/4 v1, 0x0

    .line 21
    if-eqz p2, :cond_7

    .line 23
    iget-object v2, p2, Landroidx/media3/extractor/text/ssa/c;->c:Ljava/lang/Integer;

    .line 25
    const/16 v3, 0x21

    .line 27
    if-eqz v2, :cond_0

    .line 29
    new-instance v2, Landroid/text/style/ForegroundColorSpan;

    .line 31
    iget-object v4, p2, Landroidx/media3/extractor/text/ssa/c;->c:Ljava/lang/Integer;

    .line 33
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 36
    move-result v4

    .line 37
    invoke-direct {v2, v4}, Landroid/text/style/ForegroundColorSpan;-><init>(I)V

    .line 40
    invoke-virtual {v0}, Landroid/text/SpannableString;->length()I

    .line 43
    move-result v4

    .line 44
    invoke-virtual {v0, v2, v1, v4, v3}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 47
    :cond_0
    iget v2, p2, Landroidx/media3/extractor/text/ssa/c;->j:I

    .line 49
    const/4 v4, 0x3

    .line 50
    if-ne v2, v4, :cond_1

    .line 52
    iget-object v2, p2, Landroidx/media3/extractor/text/ssa/c;->d:Ljava/lang/Integer;

    .line 54
    if-eqz v2, :cond_1

    .line 56
    new-instance v2, Landroid/text/style/BackgroundColorSpan;

    .line 58
    iget-object v5, p2, Landroidx/media3/extractor/text/ssa/c;->d:Ljava/lang/Integer;

    .line 60
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 63
    move-result v5

    .line 64
    invoke-direct {v2, v5}, Landroid/text/style/BackgroundColorSpan;-><init>(I)V

    .line 67
    invoke-virtual {v0}, Landroid/text/SpannableString;->length()I

    .line 70
    move-result v5

    .line 71
    invoke-virtual {v0, v2, v1, v5, v3}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 74
    :cond_1
    iget v2, p2, Landroidx/media3/extractor/text/ssa/c;->e:F

    .line 76
    cmpl-float v5, v2, p1

    .line 78
    const/4 v6, 0x1

    .line 79
    if-eqz v5, :cond_2

    .line 81
    cmpl-float v5, p5, p1

    .line 83
    if-eqz v5, :cond_2

    .line 85
    div-float/2addr v2, p5

    .line 86
    invoke-virtual {p0, v2, v6}, Landroidx/media3/common/text/a$c;->D(FI)Landroidx/media3/common/text/a$c;

    .line 89
    :cond_2
    iget-boolean v2, p2, Landroidx/media3/extractor/text/ssa/c;->f:Z

    .line 91
    if-eqz v2, :cond_3

    .line 93
    iget-boolean v5, p2, Landroidx/media3/extractor/text/ssa/c;->g:Z

    .line 95
    if-eqz v5, :cond_3

    .line 97
    new-instance v2, Landroid/text/style/StyleSpan;

    .line 99
    invoke-direct {v2, v4}, Landroid/text/style/StyleSpan;-><init>(I)V

    .line 102
    invoke-virtual {v0}, Landroid/text/SpannableString;->length()I

    .line 105
    move-result v4

    .line 106
    invoke-virtual {v0, v2, v1, v4, v3}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 109
    goto :goto_0

    .line 110
    :cond_3
    if-eqz v2, :cond_4

    .line 112
    new-instance v2, Landroid/text/style/StyleSpan;

    .line 114
    invoke-direct {v2, v6}, Landroid/text/style/StyleSpan;-><init>(I)V

    .line 117
    invoke-virtual {v0}, Landroid/text/SpannableString;->length()I

    .line 120
    move-result v4

    .line 121
    invoke-virtual {v0, v2, v1, v4, v3}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 124
    goto :goto_0

    .line 125
    :cond_4
    iget-boolean v2, p2, Landroidx/media3/extractor/text/ssa/c;->g:Z

    .line 127
    if-eqz v2, :cond_5

    .line 129
    new-instance v2, Landroid/text/style/StyleSpan;

    .line 131
    const/4 v4, 0x2

    .line 132
    invoke-direct {v2, v4}, Landroid/text/style/StyleSpan;-><init>(I)V

    .line 135
    invoke-virtual {v0}, Landroid/text/SpannableString;->length()I

    .line 138
    move-result v4

    .line 139
    invoke-virtual {v0, v2, v1, v4, v3}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 142
    :cond_5
    :goto_0
    iget-boolean v2, p2, Landroidx/media3/extractor/text/ssa/c;->h:Z

    .line 144
    if-eqz v2, :cond_6

    .line 146
    new-instance v2, Landroid/text/style/UnderlineSpan;

    .line 148
    invoke-direct {v2}, Landroid/text/style/UnderlineSpan;-><init>()V

    .line 151
    invoke-virtual {v0}, Landroid/text/SpannableString;->length()I

    .line 154
    move-result v4

    .line 155
    invoke-virtual {v0, v2, v1, v4, v3}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 158
    :cond_6
    iget-boolean v2, p2, Landroidx/media3/extractor/text/ssa/c;->i:Z

    .line 160
    if-eqz v2, :cond_7

    .line 162
    new-instance v2, Landroid/text/style/StrikethroughSpan;

    .line 164
    invoke-direct {v2}, Landroid/text/style/StrikethroughSpan;-><init>()V

    .line 167
    invoke-virtual {v0}, Landroid/text/SpannableString;->length()I

    .line 170
    move-result v4

    .line 171
    invoke-virtual {v0, v2, v1, v4, v3}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 174
    :cond_7
    iget v0, p3, Landroidx/media3/extractor/text/ssa/c$b;->a:I

    .line 176
    const/4 v2, -0x1

    .line 177
    if-eq v0, v2, :cond_8

    .line 179
    goto :goto_1

    .line 180
    :cond_8
    if-eqz p2, :cond_9

    .line 182
    iget v0, p2, Landroidx/media3/extractor/text/ssa/c;->b:I

    .line 184
    goto :goto_1

    .line 185
    :cond_9
    move v0, v2

    .line 186
    :goto_1
    invoke-static {v0}, Landroidx/media3/extractor/text/ssa/b;->q(I)Landroid/text/Layout$Alignment;

    .line 189
    move-result-object p2

    .line 190
    invoke-virtual {p0, p2}, Landroidx/media3/common/text/a$c;->C(Landroid/text/Layout$Alignment;)Landroidx/media3/common/text/a$c;

    .line 193
    invoke-static {v0}, Landroidx/media3/extractor/text/ssa/b;->p(I)I

    .line 196
    move-result p2

    .line 197
    invoke-virtual {p0, p2}, Landroidx/media3/common/text/a$c;->y(I)Landroidx/media3/common/text/a$c;

    .line 200
    invoke-static {v0}, Landroidx/media3/extractor/text/ssa/b;->o(I)I

    .line 203
    move-result p2

    .line 204
    invoke-virtual {p0, p2}, Landroidx/media3/common/text/a$c;->v(I)Landroidx/media3/common/text/a$c;

    .line 207
    iget-object p2, p3, Landroidx/media3/extractor/text/ssa/c$b;->b:Landroid/graphics/PointF;

    .line 209
    if-eqz p2, :cond_a

    .line 211
    cmpl-float v0, p5, p1

    .line 213
    if-eqz v0, :cond_a

    .line 215
    cmpl-float p1, p4, p1

    .line 217
    if-eqz p1, :cond_a

    .line 219
    iget p1, p2, Landroid/graphics/PointF;->x:F

    .line 221
    div-float/2addr p1, p4

    .line 222
    invoke-virtual {p0, p1}, Landroidx/media3/common/text/a$c;->x(F)Landroidx/media3/common/text/a$c;

    .line 225
    iget-object p1, p3, Landroidx/media3/extractor/text/ssa/c$b;->b:Landroid/graphics/PointF;

    .line 227
    iget p1, p1, Landroid/graphics/PointF;->y:F

    .line 229
    div-float/2addr p1, p5

    .line 230
    invoke-virtual {p0, p1, v1}, Landroidx/media3/common/text/a$c;->u(FI)Landroidx/media3/common/text/a$c;

    .line 233
    goto :goto_2

    .line 234
    :cond_a
    invoke-virtual {p0}, Landroidx/media3/common/text/a$c;->i()I

    .line 237
    move-result p1

    .line 238
    invoke-static {p1}, Landroidx/media3/extractor/text/ssa/b;->f(I)F

    .line 241
    move-result p1

    .line 242
    invoke-virtual {p0, p1}, Landroidx/media3/common/text/a$c;->x(F)Landroidx/media3/common/text/a$c;

    .line 245
    invoke-virtual {p0}, Landroidx/media3/common/text/a$c;->f()I

    .line 248
    move-result p1

    .line 249
    invoke-static {p1}, Landroidx/media3/extractor/text/ssa/b;->f(I)F

    .line 252
    move-result p1

    .line 253
    invoke-virtual {p0, p1, v1}, Landroidx/media3/common/text/a$c;->u(FI)Landroidx/media3/common/text/a$c;

    .line 256
    :goto_2
    invoke-virtual {p0}, Landroidx/media3/common/text/a$c;->a()Landroidx/media3/common/text/a;

    .line 259
    move-result-object p0

    .line 260
    return-object p0
.end method

.method private h(Landroidx/media3/common/util/s0;)Ljava/nio/charset/Charset;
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

.method private i(Ljava/lang/String;Landroidx/media3/extractor/text/ssa/a;Ljava/util/List;Ljava/util/List;)V
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Landroidx/media3/extractor/text/ssa/a;",
            "Ljava/util/List<",
            "Ljava/util/List<",
            "Landroidx/media3/common/text/a;",
            ">;>;",
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    move-object/from16 v2, p2

    .line 7
    move-object/from16 v3, p3

    .line 9
    move-object/from16 v4, p4

    .line 11
    const-string v5, "Dialogue:"

    .line 13
    invoke-virtual {v1, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 16
    move-result v5

    .line 17
    invoke-static {v5}, Lcom/google/common/base/j0;->d(Z)V

    .line 20
    const/16 v5, 0x9

    .line 22
    invoke-virtual {v1, v5}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 25
    move-result-object v5

    .line 26
    iget v6, v2, Landroidx/media3/extractor/text/ssa/a;->f:I

    .line 28
    const-string v7, ","

    .line 30
    invoke-virtual {v5, v7, v6}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 33
    move-result-object v5

    .line 34
    array-length v6, v5

    .line 35
    iget v7, v2, Landroidx/media3/extractor/text/ssa/a;->f:I

    .line 37
    const-string v8, "SsaParser"

    .line 39
    if-eq v6, v7, :cond_0

    .line 41
    const-string v2, "Skipping dialogue line with fewer columns than format: "

    .line 43
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 46
    move-result-object v1

    .line 47
    invoke-static {v8, v1}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 50
    return-void

    .line 51
    :cond_0
    iget v6, v2, Landroidx/media3/extractor/text/ssa/a;->a:I

    .line 53
    const/4 v7, -0x1

    .line 54
    if-eq v6, v7, :cond_1

    .line 56
    :try_start_0
    aget-object v6, v5, v6

    .line 58
    invoke-virtual {v6}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 61
    move-result-object v6

    .line 62
    invoke-static {v6}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 65
    move-result v6
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 66
    :goto_0
    move v10, v6

    .line 67
    goto :goto_1

    .line 68
    :catch_0
    new-instance v6, Ljava/lang/StringBuilder;

    .line 70
    const-string v9, "Fail to parse layer: "

    .line 72
    invoke-direct {v6, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 75
    iget v9, v2, Landroidx/media3/extractor/text/ssa/a;->a:I

    .line 77
    aget-object v9, v5, v9

    .line 79
    invoke-virtual {v6, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 85
    move-result-object v6

    .line 86
    invoke-static {v8, v6}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 89
    :cond_1
    const/4 v6, 0x0

    .line 90
    goto :goto_0

    .line 91
    :goto_1
    iget v6, v2, Landroidx/media3/extractor/text/ssa/a;->b:I

    .line 93
    aget-object v6, v5, v6

    .line 95
    invoke-static {v6}, Landroidx/media3/extractor/text/ssa/b;->n(Ljava/lang/String;)J

    .line 98
    move-result-wide v11

    .line 99
    const-wide v13, -0x7fffffffffffffffL    # -4.9E-324

    .line 104
    cmp-long v6, v11, v13

    .line 106
    const-string v9, "Skipping invalid timing: "

    .line 108
    if-nez v6, :cond_2

    .line 110
    invoke-virtual {v9, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 113
    move-result-object v1

    .line 114
    invoke-static {v8, v1}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 117
    return-void

    .line 118
    :cond_2
    iget v6, v2, Landroidx/media3/extractor/text/ssa/a;->c:I

    .line 120
    aget-object v6, v5, v6

    .line 122
    move-object v15, v8

    .line 123
    invoke-static {v6}, Landroidx/media3/extractor/text/ssa/b;->n(Ljava/lang/String;)J

    .line 126
    move-result-wide v7

    .line 127
    cmp-long v6, v7, v13

    .line 129
    if-eqz v6, :cond_6

    .line 131
    cmp-long v6, v7, v11

    .line 133
    if-gtz v6, :cond_3

    .line 135
    goto :goto_4

    .line 136
    :cond_3
    iget-object v1, v0, Landroidx/media3/extractor/text/ssa/b;->d:Ljava/util/Map;

    .line 138
    if-eqz v1, :cond_4

    .line 140
    iget v6, v2, Landroidx/media3/extractor/text/ssa/a;->d:I

    .line 142
    const/4 v9, -0x1

    .line 143
    if-eq v6, v9, :cond_4

    .line 145
    aget-object v6, v5, v6

    .line 147
    invoke-virtual {v6}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 150
    move-result-object v6

    .line 151
    invoke-interface {v1, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 154
    move-result-object v1

    .line 155
    check-cast v1, Landroidx/media3/extractor/text/ssa/c;

    .line 157
    goto :goto_2

    .line 158
    :cond_4
    const/4 v1, 0x0

    .line 159
    :goto_2
    iget v2, v2, Landroidx/media3/extractor/text/ssa/a;->e:I

    .line 161
    aget-object v2, v5, v2

    .line 163
    move-wide v5, v11

    .line 164
    invoke-static {v2}, Landroidx/media3/extractor/text/ssa/c$b;->b(Ljava/lang/String;)Landroidx/media3/extractor/text/ssa/c$b;

    .line 167
    move-result-object v12

    .line 168
    invoke-static {v2}, Landroidx/media3/extractor/text/ssa/c$b;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 171
    move-result-object v2

    .line 172
    const-string v9, "\\N"

    .line 174
    const-string v11, "\n"

    .line 176
    invoke-virtual {v2, v9, v11}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 179
    move-result-object v2

    .line 180
    const-string v9, "\\n"

    .line 182
    invoke-virtual {v2, v9, v11}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 185
    move-result-object v2

    .line 186
    const-string v9, "\\h"

    .line 188
    const-string v11, "\u00a0"

    .line 190
    invoke-virtual {v2, v9, v11}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 193
    move-result-object v9

    .line 194
    iget v13, v0, Landroidx/media3/extractor/text/ssa/b;->e:F

    .line 196
    iget v14, v0, Landroidx/media3/extractor/text/ssa/b;->f:F

    .line 198
    move-object v11, v1

    .line 199
    invoke-static/range {v9 .. v14}, Landroidx/media3/extractor/text/ssa/b;->g(Ljava/lang/String;ILandroidx/media3/extractor/text/ssa/c;Landroidx/media3/extractor/text/ssa/c$b;FF)Landroidx/media3/common/text/a;

    .line 202
    move-result-object v1

    .line 203
    invoke-static {v5, v6, v4, v3}, Landroidx/media3/extractor/text/ssa/b;->e(JLjava/util/List;Ljava/util/List;)I

    .line 206
    move-result v2

    .line 207
    invoke-static {v7, v8, v4, v3}, Landroidx/media3/extractor/text/ssa/b;->e(JLjava/util/List;Ljava/util/List;)I

    .line 210
    move-result v4

    .line 211
    :goto_3
    if-ge v2, v4, :cond_5

    .line 213
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 216
    move-result-object v5

    .line 217
    check-cast v5, Ljava/util/List;

    .line 219
    invoke-interface {v5, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 222
    add-int/lit8 v2, v2, 0x1

    .line 224
    goto :goto_3

    .line 225
    :cond_5
    return-void

    .line 226
    :cond_6
    :goto_4
    invoke-virtual {v9, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 229
    move-result-object v1

    .line 230
    invoke-static {v15, v1}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 233
    return-void
.end method

.method private j(Landroidx/media3/common/util/s0;Ljava/util/List;Ljava/util/List;Ljava/nio/charset/Charset;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/common/util/s0;",
            "Ljava/util/List<",
            "Ljava/util/List<",
            "Landroidx/media3/common/text/a;",
            ">;>;",
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;",
            "Ljava/nio/charset/Charset;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/extractor/text/ssa/b;->a:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/media3/extractor/text/ssa/b;->b:Landroidx/media3/extractor/text/ssa/a;

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :cond_1
    :goto_0
    invoke-virtual {p1, p4}, Landroidx/media3/common/util/s0;->E(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 12
    move-result-object v1

    .line 13
    if-eqz v1, :cond_4

    .line 15
    const-string v2, "Format:"

    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_2

    .line 23
    invoke-static {v1}, Landroidx/media3/extractor/text/ssa/a;->a(Ljava/lang/String;)Landroidx/media3/extractor/text/ssa/a;

    .line 26
    move-result-object v0

    .line 27
    goto :goto_0

    .line 28
    :cond_2
    const-string v2, "Dialogue:"

    .line 30
    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_1

    .line 36
    if-nez v0, :cond_3

    .line 38
    const-string v2, "Skipping dialogue line before complete format: "

    .line 40
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 43
    move-result-object v1

    .line 44
    const-string v2, "SsaParser"

    .line 46
    invoke-static {v2, v1}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 49
    goto :goto_0

    .line 50
    :cond_3
    invoke-direct {p0, v1, v0, p2, p3}, Landroidx/media3/extractor/text/ssa/b;->i(Ljava/lang/String;Landroidx/media3/extractor/text/ssa/a;Ljava/util/List;Ljava/util/List;)V

    .line 53
    goto :goto_0

    .line 54
    :cond_4
    return-void
.end method

.method private k(Landroidx/media3/common/util/s0;Ljava/nio/charset/Charset;)V
    .locals 2

    .prologue
    .line 1
    :cond_0
    :goto_0
    invoke-virtual {p1, p2}, Landroidx/media3/common/util/s0;->E(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_4

    .line 7
    const-string v1, "[Script Info]"

    .line 9
    invoke-virtual {v1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_1

    .line 15
    invoke-direct {p0, p1, p2}, Landroidx/media3/extractor/text/ssa/b;->l(Landroidx/media3/common/util/s0;Ljava/nio/charset/Charset;)V

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const-string v1, "[V4+ Styles]"

    .line 21
    invoke-virtual {v1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_2

    .line 27
    invoke-static {p1, p2}, Landroidx/media3/extractor/text/ssa/b;->m(Landroidx/media3/common/util/s0;Ljava/nio/charset/Charset;)Ljava/util/Map;

    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Landroidx/media3/extractor/text/ssa/b;->d:Ljava/util/Map;

    .line 33
    goto :goto_0

    .line 34
    :cond_2
    const-string v1, "[V4 Styles]"

    .line 36
    invoke-virtual {v1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_3

    .line 42
    const-string v0, "SsaParser"

    .line 44
    const-string v1, "[V4 Styles] are not supported"

    .line 46
    invoke-static {v0, v1}, Landroidx/media3/common/util/c0;->h(Ljava/lang/String;Ljava/lang/String;)V

    .line 49
    goto :goto_0

    .line 50
    :cond_3
    const-string v1, "[Events]"

    .line 52
    invoke-virtual {v1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 55
    move-result v0

    .line 56
    if-eqz v0, :cond_0

    .line 58
    :cond_4
    return-void
.end method

.method private l(Landroidx/media3/common/util/s0;Ljava/nio/charset/Charset;)V
    .locals 4

    .prologue
    .line 1
    :catch_0
    :goto_0
    invoke-virtual {p1, p2}, Landroidx/media3/common/util/s0;->E(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_4

    .line 7
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->a()I

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    invoke-virtual {p1, p2}, Landroidx/media3/common/util/s0;->o(Ljava/nio/charset/Charset;)I

    .line 16
    move-result v1

    .line 17
    const/16 v2, 0x5b

    .line 19
    if-eq v1, v2, :cond_4

    .line 21
    :cond_0
    const-string v1, ":"

    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 26
    move-result-object v0

    .line 27
    array-length v1, v0

    .line 28
    const/4 v2, 0x2

    .line 29
    if-eq v1, v2, :cond_1

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/4 v1, 0x0

    .line 33
    aget-object v1, v0, v1

    .line 35
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 38
    move-result-object v1

    .line 39
    invoke-static {v1}, Lcom/google/common/base/c;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    const/4 v2, 0x1

    .line 47
    const-string v3, "playresx"

    .line 49
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 52
    move-result v3

    .line 53
    if-nez v3, :cond_3

    .line 55
    const-string v3, "playresy"

    .line 57
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 60
    move-result v1

    .line 61
    if-nez v1, :cond_2

    .line 63
    goto :goto_0

    .line 64
    :cond_2
    :try_start_0
    aget-object v0, v0, v2

    .line 66
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 69
    move-result-object v0

    .line 70
    invoke-static {v0}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 73
    move-result v0

    .line 74
    iput v0, p0, Landroidx/media3/extractor/text/ssa/b;->f:F

    .line 76
    goto :goto_0

    .line 77
    :cond_3
    aget-object v0, v0, v2

    .line 79
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 82
    move-result-object v0

    .line 83
    invoke-static {v0}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 86
    move-result v0

    .line 87
    iput v0, p0, Landroidx/media3/extractor/text/ssa/b;->e:F
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 89
    goto :goto_0

    .line 90
    :cond_4
    return-void
.end method

.method private static m(Landroidx/media3/common/util/s0;Ljava/nio/charset/Charset;)Ljava/util/Map;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/common/util/s0;",
            "Ljava/nio/charset/Charset;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Landroidx/media3/extractor/text/ssa/c;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 3
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 6
    const/4 v1, 0x0

    .line 7
    :cond_0
    :goto_0
    invoke-virtual {p0, p1}, Landroidx/media3/common/util/s0;->E(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 10
    move-result-object v2

    .line 11
    if-eqz v2, :cond_4

    .line 13
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->a()I

    .line 16
    move-result v3

    .line 17
    if-eqz v3, :cond_1

    .line 19
    invoke-virtual {p0, p1}, Landroidx/media3/common/util/s0;->o(Ljava/nio/charset/Charset;)I

    .line 22
    move-result v3

    .line 23
    const/16 v4, 0x5b

    .line 25
    if-eq v3, v4, :cond_4

    .line 27
    :cond_1
    const-string v3, "Format:"

    .line 29
    invoke-virtual {v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 32
    move-result v3

    .line 33
    if-eqz v3, :cond_2

    .line 35
    invoke-static {v2}, Landroidx/media3/extractor/text/ssa/c$a;->a(Ljava/lang/String;)Landroidx/media3/extractor/text/ssa/c$a;

    .line 38
    move-result-object v1

    .line 39
    goto :goto_0

    .line 40
    :cond_2
    const-string v3, "Style:"

    .line 42
    invoke-virtual {v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 45
    move-result v3

    .line 46
    if-eqz v3, :cond_0

    .line 48
    if-nez v1, :cond_3

    .line 50
    const-string v3, "Skipping \'Style:\' line before \'Format:\' line: "

    .line 52
    invoke-virtual {v3, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 55
    move-result-object v2

    .line 56
    const-string v3, "SsaParser"

    .line 58
    invoke-static {v3, v2}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 61
    goto :goto_0

    .line 62
    :cond_3
    invoke-static {v2, v1}, Landroidx/media3/extractor/text/ssa/c;->b(Ljava/lang/String;Landroidx/media3/extractor/text/ssa/c$a;)Landroidx/media3/extractor/text/ssa/c;

    .line 65
    move-result-object v2

    .line 66
    if-eqz v2, :cond_0

    .line 68
    iget-object v3, v2, Landroidx/media3/extractor/text/ssa/c;->a:Ljava/lang/String;

    .line 70
    invoke-interface {v0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    goto :goto_0

    .line 74
    :cond_4
    return-object v0
.end method

.method private static n(Ljava/lang/String;)J
    .locals 6

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/extractor/text/ssa/b;->i:Ljava/util/regex/Pattern;

    .line 3
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->matches()Z

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 17
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 22
    return-wide v0

    .line 23
    :cond_0
    const/4 v0, 0x1

    .line 24
    invoke-virtual {p0, v0}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 27
    move-result-object v0

    .line 28
    invoke-static {v0}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 34
    move-result-wide v0

    .line 35
    const-wide v2, 0xd693a400L

    .line 40
    mul-long/2addr v0, v2

    .line 41
    const/4 v2, 0x2

    .line 42
    invoke-virtual {p0, v2}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 45
    move-result-object v2

    .line 46
    invoke-static {v2}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 49
    move-result-wide v2

    .line 50
    const-wide/32 v4, 0x3938700

    .line 53
    mul-long/2addr v2, v4

    .line 54
    add-long/2addr v2, v0

    .line 55
    const/4 v0, 0x3

    .line 56
    invoke-virtual {p0, v0}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 59
    move-result-object v0

    .line 60
    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 63
    move-result-wide v0

    .line 64
    const-wide/32 v4, 0xf4240

    .line 67
    mul-long/2addr v0, v4

    .line 68
    add-long/2addr v0, v2

    .line 69
    const/4 v2, 0x4

    .line 70
    invoke-virtual {p0, v2}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 73
    move-result-object p0

    .line 74
    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 77
    move-result-wide v2

    .line 78
    const-wide/16 v4, 0x2710

    .line 80
    mul-long/2addr v2, v4

    .line 81
    add-long/2addr v2, v0

    .line 82
    return-wide v2
.end method

.method private static o(I)I
    .locals 3

    .prologue
    .line 1
    const/high16 v0, -0x80000000

    .line 3
    packed-switch p0, :pswitch_data_0

    .line 6
    :pswitch_0
    const-string v1, "Unknown alignment: "

    .line 8
    const-string v2, "SsaParser"

    .line 10
    invoke-static {v1, p0, v2}, Landroidx/media3/common/audio/g;->a(Ljava/lang/String;ILjava/lang/String;)V

    .line 13
    return v0

    .line 14
    :pswitch_1
    const/4 p0, 0x0

    .line 15
    return p0

    .line 16
    :pswitch_2
    const/4 p0, 0x1

    .line 17
    return p0

    .line 18
    :pswitch_3
    const/4 p0, 0x2

    .line 19
    return p0

    .line 20
    :pswitch_4
    return v0

    .line 3
    :pswitch_data_0
    .packed-switch -0x1
        :pswitch_4
        :pswitch_0
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch
.end method

.method private static p(I)I
    .locals 3

    .prologue
    .line 1
    const/high16 v0, -0x80000000

    .line 3
    packed-switch p0, :pswitch_data_0

    .line 6
    :pswitch_0
    const-string v1, "Unknown alignment: "

    .line 8
    const-string v2, "SsaParser"

    .line 10
    invoke-static {v1, p0, v2}, Landroidx/media3/common/audio/g;->a(Ljava/lang/String;ILjava/lang/String;)V

    .line 13
    return v0

    .line 14
    :pswitch_1
    const/4 p0, 0x2

    .line 15
    return p0

    .line 16
    :pswitch_2
    const/4 p0, 0x1

    .line 17
    return p0

    .line 18
    :pswitch_3
    const/4 p0, 0x0

    .line 19
    return p0

    .line 20
    :pswitch_4
    return v0

    .line 3
    :pswitch_data_0
    .packed-switch -0x1
        :pswitch_4
        :pswitch_0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method private static q(I)Landroid/text/Layout$Alignment;
    .locals 3
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    packed-switch p0, :pswitch_data_0

    .line 5
    :pswitch_0
    const-string v1, "Unknown alignment: "

    .line 7
    const-string v2, "SsaParser"

    .line 9
    invoke-static {v1, p0, v2}, Landroidx/media3/common/audio/g;->a(Ljava/lang/String;ILjava/lang/String;)V

    .line 12
    return-object v0

    .line 13
    :pswitch_1
    sget-object p0, Landroid/text/Layout$Alignment;->ALIGN_OPPOSITE:Landroid/text/Layout$Alignment;

    .line 15
    return-object p0

    .line 16
    :pswitch_2
    sget-object p0, Landroid/text/Layout$Alignment;->ALIGN_CENTER:Landroid/text/Layout$Alignment;

    .line 18
    return-object p0

    .line 19
    :pswitch_3
    sget-object p0, Landroid/text/Layout$Alignment;->ALIGN_NORMAL:Landroid/text/Layout$Alignment;

    .line 21
    return-object p0

    .line 22
    :pswitch_4
    return-object v0

    .line 2
    :pswitch_data_0
    .packed-switch -0x1
        :pswitch_4
        :pswitch_0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method


# virtual methods
.method public a([BIILandroidx/media3/extractor/text/q$b;Landroidx/media3/common/util/r;)V
    .locals 19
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
    new-instance v4, Ljava/util/ArrayList;

    .line 11
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 14
    new-instance v5, Ljava/util/ArrayList;

    .line 16
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 19
    iget-object v6, v0, Landroidx/media3/extractor/text/ssa/b;->c:Landroidx/media3/common/util/s0;

    .line 21
    add-int v7, v1, p3

    .line 23
    move-object/from16 v8, p1

    .line 25
    invoke-virtual {v6, v8, v7}, Landroidx/media3/common/util/s0;->h0([BI)V

    .line 28
    iget-object v6, v0, Landroidx/media3/extractor/text/ssa/b;->c:Landroidx/media3/common/util/s0;

    .line 30
    invoke-virtual {v6, v1}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 33
    iget-object v1, v0, Landroidx/media3/extractor/text/ssa/b;->c:Landroidx/media3/common/util/s0;

    .line 35
    invoke-direct {v0, v1}, Landroidx/media3/extractor/text/ssa/b;->h(Landroidx/media3/common/util/s0;)Ljava/nio/charset/Charset;

    .line 38
    move-result-object v1

    .line 39
    iget-boolean v6, v0, Landroidx/media3/extractor/text/ssa/b;->a:Z

    .line 41
    if-nez v6, :cond_0

    .line 43
    iget-object v6, v0, Landroidx/media3/extractor/text/ssa/b;->c:Landroidx/media3/common/util/s0;

    .line 45
    invoke-direct {v0, v6, v1}, Landroidx/media3/extractor/text/ssa/b;->k(Landroidx/media3/common/util/s0;Ljava/nio/charset/Charset;)V

    .line 48
    :cond_0
    iget-object v6, v0, Landroidx/media3/extractor/text/ssa/b;->c:Landroidx/media3/common/util/s0;

    .line 50
    invoke-direct {v0, v6, v4, v5, v1}, Landroidx/media3/extractor/text/ssa/b;->j(Landroidx/media3/common/util/s0;Ljava/util/List;Ljava/util/List;Ljava/nio/charset/Charset;)V

    .line 53
    iget-wide v6, v2, Landroidx/media3/extractor/text/q$b;->a:J

    .line 55
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 60
    cmp-long v1, v6, v8

    .line 62
    if-eqz v1, :cond_1

    .line 64
    iget-boolean v1, v2, Landroidx/media3/extractor/text/q$b;->b:Z

    .line 66
    if-eqz v1, :cond_1

    .line 68
    new-instance v1, Ljava/util/ArrayList;

    .line 70
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 73
    goto :goto_0

    .line 74
    :cond_1
    const/4 v1, 0x0

    .line 75
    :goto_0
    const/4 v6, 0x0

    .line 76
    move v7, v6

    .line 77
    :goto_1
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 80
    move-result v10

    .line 81
    if-ge v7, v10, :cond_7

    .line 83
    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 86
    move-result-object v10

    .line 87
    move-object v12, v10

    .line 88
    check-cast v12, Ljava/util/List;

    .line 90
    invoke-interface {v12}, Ljava/util/List;->isEmpty()Z

    .line 93
    move-result v10

    .line 94
    if-eqz v10, :cond_2

    .line 96
    if-eqz v7, :cond_2

    .line 98
    goto :goto_3

    .line 99
    :cond_2
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 102
    move-result v10

    .line 103
    add-int/lit8 v10, v10, -0x1

    .line 105
    if-eq v7, v10, :cond_6

    .line 107
    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 110
    move-result-object v10

    .line 111
    check-cast v10, Ljava/lang/Long;

    .line 113
    invoke-virtual {v10}, Ljava/lang/Long;->longValue()J

    .line 116
    move-result-wide v13

    .line 117
    add-int/lit8 v10, v7, 0x1

    .line 119
    invoke-virtual {v5, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 122
    move-result-object v10

    .line 123
    check-cast v10, Ljava/lang/Long;

    .line 125
    invoke-virtual {v10}, Ljava/lang/Long;->longValue()J

    .line 128
    move-result-wide v17

    .line 129
    new-instance v11, Landroidx/media3/extractor/text/d;

    .line 131
    sub-long v15, v17, v13

    .line 133
    invoke-direct/range {v11 .. v16}, Landroidx/media3/extractor/text/d;-><init>(Ljava/util/List;JJ)V

    .line 136
    iget-wide v12, v2, Landroidx/media3/extractor/text/q$b;->a:J

    .line 138
    cmp-long v10, v12, v8

    .line 140
    if-eqz v10, :cond_4

    .line 142
    cmp-long v10, v17, v12

    .line 144
    if-ltz v10, :cond_3

    .line 146
    goto :goto_2

    .line 147
    :cond_3
    if-eqz v1, :cond_5

    .line 149
    invoke-interface {v1, v11}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 152
    goto :goto_3

    .line 153
    :cond_4
    :goto_2
    invoke-interface {v3, v11}, Landroidx/media3/common/util/r;->accept(Ljava/lang/Object;)V

    .line 156
    :cond_5
    :goto_3
    add-int/lit8 v7, v7, 0x1

    .line 158
    goto :goto_1

    .line 159
    :cond_6
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 161
    invoke-direct {v1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 164
    throw v1

    .line 165
    :cond_7
    if-eqz v1, :cond_8

    .line 167
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 170
    move-result v2

    .line 171
    :goto_4
    if-ge v6, v2, :cond_8

    .line 173
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 176
    move-result-object v4

    .line 177
    add-int/lit8 v6, v6, 0x1

    .line 179
    check-cast v4, Landroidx/media3/extractor/text/d;

    .line 181
    invoke-interface {v3, v4}, Landroidx/media3/common/util/r;->accept(Ljava/lang/Object;)V

    .line 184
    goto :goto_4

    .line 185
    :cond_8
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
