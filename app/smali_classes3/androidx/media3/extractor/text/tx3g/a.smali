.class public final Landroidx/media3/extractor/text/tx3g/a;
.super Ljava/lang/Object;
.source "Tx3gParser.java"

# interfaces
.implements Landroidx/media3/extractor/text/q;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# static fields
.field public static final h:I = 0x2

.field private static final i:Ljava/lang/String;

.field private static final j:I = 0x7374796c

.field private static final k:I = 0x74626f78

.field private static final l:Ljava/lang/String;

.field private static final m:I = 0x8

.field private static final n:I = 0x2

.field private static final o:I = 0xc

.field private static final p:I = 0x1

.field private static final q:I = 0x2

.field private static final r:I = 0x4

.field private static final s:I = 0xff0000

.field private static final t:I = 0x0

.field private static final u:I = 0x0

.field private static final v:I = -0x1

.field private static final w:Ljava/lang/String;

.field private static final x:F = 0.85f


# instance fields
.field private final a:Landroidx/media3/common/util/s0;

.field private final b:Z

.field private final c:I

.field private final d:I

.field private final e:Ljava/lang/String;

.field private final f:F

.field private final g:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "sans-serif"

    sput-object v0, Landroidx/media3/extractor/text/tx3g/a;->w:Ljava/lang/String;

    const-string v0, "Tx3gParser"

    sput-object v0, Landroidx/media3/extractor/text/tx3g/a;->i:Ljava/lang/String;

    const-string v0, "Serif"

    sput-object v0, Landroidx/media3/extractor/text/tx3g/a;->l:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/util/List;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "[B>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroidx/media3/common/util/s0;

    .line 6
    invoke-direct {v0}, Landroidx/media3/common/util/s0;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/media3/extractor/text/tx3g/a;->a:Landroidx/media3/common/util/s0;

    .line 11
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 14
    move-result v0

    .line 15
    const v1, 0x3f59999a    # 0.85f

    .line 18
    const-string v2, "sans-serif"

    .line 20
    const/4 v3, 0x0

    .line 21
    const/4 v4, 0x1

    .line 22
    if-ne v0, v4, :cond_4

    .line 24
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 27
    move-result-object v0

    .line 28
    check-cast v0, [B

    .line 30
    array-length v0, v0

    .line 31
    const/16 v5, 0x30

    .line 33
    if-eq v0, v5, :cond_0

    .line 35
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 38
    move-result-object v0

    .line 39
    check-cast v0, [B

    .line 41
    array-length v0, v0

    .line 42
    const/16 v5, 0x35

    .line 44
    if-ne v0, v5, :cond_4

    .line 46
    :cond_0
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 49
    move-result-object p1

    .line 50
    check-cast p1, [B

    .line 52
    const/16 v0, 0x18

    .line 54
    aget-byte v5, p1, v0

    .line 56
    iput v5, p0, Landroidx/media3/extractor/text/tx3g/a;->c:I

    .line 58
    const/16 v5, 0x1a

    .line 60
    aget-byte v5, p1, v5

    .line 62
    and-int/lit16 v5, v5, 0xff

    .line 64
    shl-int/lit8 v0, v5, 0x18

    .line 66
    const/16 v5, 0x1b

    .line 68
    aget-byte v5, p1, v5

    .line 70
    and-int/lit16 v5, v5, 0xff

    .line 72
    shl-int/lit8 v5, v5, 0x10

    .line 74
    or-int/2addr v0, v5

    .line 75
    const/16 v5, 0x1c

    .line 77
    aget-byte v5, p1, v5

    .line 79
    and-int/lit16 v5, v5, 0xff

    .line 81
    shl-int/lit8 v5, v5, 0x8

    .line 83
    or-int/2addr v0, v5

    .line 84
    const/16 v5, 0x1d

    .line 86
    aget-byte v5, p1, v5

    .line 88
    and-int/lit16 v5, v5, 0xff

    .line 90
    or-int/2addr v0, v5

    .line 91
    iput v0, p0, Landroidx/media3/extractor/text/tx3g/a;->d:I

    .line 93
    array-length v0, p1

    .line 94
    const/16 v5, 0x2b

    .line 96
    sub-int/2addr v0, v5

    .line 97
    invoke-static {p1, v5, v0}, Landroidx/media3/common/util/r1;->X([BII)Ljava/lang/String;

    .line 100
    move-result-object v0

    .line 101
    const-string v5, "Serif"

    .line 103
    invoke-virtual {v5, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 106
    move-result v0

    .line 107
    if-eqz v0, :cond_1

    .line 109
    const-string v2, "serif"

    .line 111
    :cond_1
    iput-object v2, p0, Landroidx/media3/extractor/text/tx3g/a;->e:Ljava/lang/String;

    .line 113
    const/16 v0, 0x19

    .line 115
    aget-byte v0, p1, v0

    .line 117
    mul-int/lit8 v0, v0, 0x14

    .line 119
    iput v0, p0, Landroidx/media3/extractor/text/tx3g/a;->g:I

    .line 121
    aget-byte v2, p1, v3

    .line 123
    and-int/lit8 v2, v2, 0x20

    .line 125
    if-eqz v2, :cond_2

    .line 127
    move v3, v4

    .line 128
    :cond_2
    iput-boolean v3, p0, Landroidx/media3/extractor/text/tx3g/a;->b:Z

    .line 130
    if-eqz v3, :cond_3

    .line 132
    const/16 v1, 0xa

    .line 134
    aget-byte v1, p1, v1

    .line 136
    and-int/lit16 v1, v1, 0xff

    .line 138
    shl-int/lit8 v1, v1, 0x8

    .line 140
    const/16 v2, 0xb

    .line 142
    aget-byte p1, p1, v2

    .line 144
    and-int/lit16 p1, p1, 0xff

    .line 146
    or-int/2addr p1, v1

    .line 147
    int-to-float p1, p1

    .line 148
    int-to-float v0, v0

    .line 149
    div-float/2addr p1, v0

    .line 150
    const/4 v0, 0x0

    .line 151
    const v1, 0x3f733333    # 0.95f

    .line 154
    invoke-static {p1, v0, v1}, Landroidx/media3/common/util/r1;->w(FFF)F

    .line 157
    move-result p1

    .line 158
    iput p1, p0, Landroidx/media3/extractor/text/tx3g/a;->f:F

    .line 160
    return-void

    .line 161
    :cond_3
    iput v1, p0, Landroidx/media3/extractor/text/tx3g/a;->f:F

    .line 163
    return-void

    .line 164
    :cond_4
    iput v3, p0, Landroidx/media3/extractor/text/tx3g/a;->c:I

    .line 166
    const/4 p1, -0x1

    .line 167
    iput p1, p0, Landroidx/media3/extractor/text/tx3g/a;->d:I

    .line 169
    iput-object v2, p0, Landroidx/media3/extractor/text/tx3g/a;->e:Ljava/lang/String;

    .line 171
    iput-boolean v3, p0, Landroidx/media3/extractor/text/tx3g/a;->b:Z

    .line 173
    iput v1, p0, Landroidx/media3/extractor/text/tx3g/a;->f:F

    .line 175
    iput p1, p0, Landroidx/media3/extractor/text/tx3g/a;->g:I

    .line 177
    return-void
.end method

.method private e(Landroidx/media3/common/util/s0;Landroid/text/SpannableStringBuilder;)V
    .locals 9

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->a()I

    .line 4
    move-result v0

    .line 5
    const/16 v1, 0xc

    .line 7
    const/4 v2, 0x1

    .line 8
    if-lt v0, v1, :cond_0

    .line 10
    move v0, v2

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 16
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->c0()I

    .line 19
    move-result v6

    .line 20
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->c0()I

    .line 23
    move-result v0

    .line 24
    const/4 v1, 0x2

    .line 25
    invoke-virtual {p1, v1}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 28
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->U()I

    .line 31
    move-result v4

    .line 32
    invoke-virtual {p1, v2}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 35
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->B()I

    .line 38
    move-result p1

    .line 39
    invoke-virtual {p2}, Landroid/text/SpannableStringBuilder;->length()I

    .line 42
    move-result v1

    .line 43
    const-string v2, ")."

    .line 45
    const-string v3, "Tx3gParser"

    .line 47
    if-le v0, v1, :cond_1

    .line 49
    const-string v1, "Truncating styl end ("

    .line 51
    const-string v5, ") to cueText.length() ("

    .line 53
    invoke-static {v1, v0, v5}, Landroidx/camera/camera2/internal/o3;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {p2}, Landroid/text/SpannableStringBuilder;->length()I

    .line 60
    move-result v1

    .line 61
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 64
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    move-result-object v0

    .line 71
    invoke-static {v3, v0}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 74
    invoke-virtual {p2}, Landroid/text/SpannableStringBuilder;->length()I

    .line 77
    move-result v0

    .line 78
    :cond_1
    move v7, v0

    .line 79
    if-lt v6, v7, :cond_2

    .line 81
    const-string p1, "Ignoring styl with start ("

    .line 83
    const-string p2, ") >= end ("

    .line 85
    invoke-static {p1, v6, p2, v7, v2}, Landroidx/compose/runtime/collection/e;->a(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 88
    move-result-object p1

    .line 89
    invoke-static {v3, p1}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 92
    return-void

    .line 93
    :cond_2
    iget v5, p0, Landroidx/media3/extractor/text/tx3g/a;->c:I

    .line 95
    const/4 v8, 0x0

    .line 96
    move-object v3, p2

    .line 97
    invoke-static/range {v3 .. v8}, Landroidx/media3/extractor/text/tx3g/a;->g(Landroid/text/SpannableStringBuilder;IIIII)V

    .line 100
    iget v5, p0, Landroidx/media3/extractor/text/tx3g/a;->d:I

    .line 102
    move v4, p1

    .line 103
    invoke-static/range {v3 .. v8}, Landroidx/media3/extractor/text/tx3g/a;->f(Landroid/text/SpannableStringBuilder;IIIII)V

    .line 106
    return-void
.end method

.method private static f(Landroid/text/SpannableStringBuilder;IIIII)V
    .locals 0

    .prologue
    .line 1
    if-eq p1, p2, :cond_0

    .line 3
    and-int/lit16 p2, p1, 0xff

    .line 5
    shl-int/lit8 p2, p2, 0x18

    .line 7
    ushr-int/lit8 p1, p1, 0x8

    .line 9
    or-int/2addr p1, p2

    .line 10
    new-instance p2, Landroid/text/style/ForegroundColorSpan;

    .line 12
    invoke-direct {p2, p1}, Landroid/text/style/ForegroundColorSpan;-><init>(I)V

    .line 15
    or-int/lit8 p1, p5, 0x21

    .line 17
    invoke-virtual {p0, p2, p3, p4, p1}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 20
    :cond_0
    return-void
.end method

.method private static g(Landroid/text/SpannableStringBuilder;IIIII)V
    .locals 5

    .prologue
    .line 1
    if-eq p1, p2, :cond_7

    .line 3
    or-int/lit8 p2, p5, 0x21

    .line 5
    and-int/lit8 p5, p1, 0x1

    .line 7
    const/4 v0, 0x0

    .line 8
    const/4 v1, 0x1

    .line 9
    if-eqz p5, :cond_0

    .line 11
    move p5, v1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move p5, v0

    .line 14
    :goto_0
    and-int/lit8 v2, p1, 0x2

    .line 16
    if-eqz v2, :cond_1

    .line 18
    move v2, v1

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    move v2, v0

    .line 21
    :goto_1
    if-eqz p5, :cond_3

    .line 23
    if-eqz v2, :cond_2

    .line 25
    new-instance v3, Landroid/text/style/StyleSpan;

    .line 27
    const/4 v4, 0x3

    .line 28
    invoke-direct {v3, v4}, Landroid/text/style/StyleSpan;-><init>(I)V

    .line 31
    invoke-virtual {p0, v3, p3, p4, p2}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 34
    goto :goto_2

    .line 35
    :cond_2
    new-instance v3, Landroid/text/style/StyleSpan;

    .line 37
    invoke-direct {v3, v1}, Landroid/text/style/StyleSpan;-><init>(I)V

    .line 40
    invoke-virtual {p0, v3, p3, p4, p2}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 43
    goto :goto_2

    .line 44
    :cond_3
    if-eqz v2, :cond_4

    .line 46
    new-instance v3, Landroid/text/style/StyleSpan;

    .line 48
    const/4 v4, 0x2

    .line 49
    invoke-direct {v3, v4}, Landroid/text/style/StyleSpan;-><init>(I)V

    .line 52
    invoke-virtual {p0, v3, p3, p4, p2}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 55
    :cond_4
    :goto_2
    and-int/lit8 p1, p1, 0x4

    .line 57
    if-eqz p1, :cond_5

    .line 59
    goto :goto_3

    .line 60
    :cond_5
    move v1, v0

    .line 61
    :goto_3
    if-eqz v1, :cond_6

    .line 63
    new-instance p1, Landroid/text/style/UnderlineSpan;

    .line 65
    invoke-direct {p1}, Landroid/text/style/UnderlineSpan;-><init>()V

    .line 68
    invoke-virtual {p0, p1, p3, p4, p2}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 71
    :cond_6
    if-nez v1, :cond_7

    .line 73
    if-nez p5, :cond_7

    .line 75
    if-nez v2, :cond_7

    .line 77
    new-instance p1, Landroid/text/style/StyleSpan;

    .line 79
    invoke-direct {p1, v0}, Landroid/text/style/StyleSpan;-><init>(I)V

    .line 82
    invoke-virtual {p0, p1, p3, p4, p2}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 85
    :cond_7
    return-void
.end method

.method private static h(Landroid/text/SpannableStringBuilder;Ljava/lang/String;II)V
    .locals 1

    .prologue
    .line 1
    const-string v0, "sans-serif"

    .line 3
    if-eq p1, v0, :cond_0

    .line 5
    new-instance v0, Landroid/text/style/TypefaceSpan;

    .line 7
    invoke-direct {v0, p1}, Landroid/text/style/TypefaceSpan;-><init>(Ljava/lang/String;)V

    .line 10
    const p1, 0xff0021

    .line 13
    invoke-virtual {p0, v0, p2, p3, p1}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 16
    :cond_0
    return-void
.end method

.method private static i(Landroidx/media3/common/util/s0;)Ljava/lang/String;
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->a()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x2

    .line 6
    if-lt v0, v1, :cond_0

    .line 8
    const/4 v0, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 14
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->c0()I

    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_1

    .line 20
    const-string p0, ""

    .line 22
    return-object p0

    .line 23
    :cond_1
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->g()I

    .line 26
    move-result v1

    .line 27
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->e0()Ljava/nio/charset/Charset;

    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->g()I

    .line 34
    move-result v3

    .line 35
    sub-int/2addr v3, v1

    .line 36
    sub-int/2addr v0, v3

    .line 37
    if-eqz v2, :cond_2

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    sget-object v2, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 42
    :goto_1
    invoke-virtual {p0, v0, v2}, Landroidx/media3/common/util/s0;->S(ILjava/nio/charset/Charset;)Ljava/lang/String;

    .line 45
    move-result-object p0

    .line 46
    return-object p0
.end method


# virtual methods
.method public a([BIILandroidx/media3/extractor/text/q$b;Landroidx/media3/common/util/r;)V
    .locals 7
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
    iget-object p4, p0, Landroidx/media3/extractor/text/tx3g/a;->a:Landroidx/media3/common/util/s0;

    .line 3
    add-int/2addr p3, p2

    .line 4
    invoke-virtual {p4, p1, p3}, Landroidx/media3/common/util/s0;->h0([BI)V

    .line 7
    iget-object p1, p0, Landroidx/media3/extractor/text/tx3g/a;->a:Landroidx/media3/common/util/s0;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 12
    iget-object p1, p0, Landroidx/media3/extractor/text/tx3g/a;->a:Landroidx/media3/common/util/s0;

    .line 14
    invoke-static {p1}, Landroidx/media3/extractor/text/tx3g/a;->i(Landroidx/media3/common/util/s0;)Ljava/lang/String;

    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 21
    move-result p2

    .line 22
    if-eqz p2, :cond_0

    .line 24
    new-instance v0, Landroidx/media3/extractor/text/d;

    .line 26
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    .line 29
    move-result-object v1

    .line 30
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 35
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 40
    invoke-direct/range {v0 .. v5}, Landroidx/media3/extractor/text/d;-><init>(Ljava/util/List;JJ)V

    .line 43
    invoke-interface {p5, v0}, Landroidx/media3/common/util/r;->accept(Ljava/lang/Object;)V

    .line 46
    return-void

    .line 47
    :cond_0
    new-instance v1, Landroid/text/SpannableStringBuilder;

    .line 49
    invoke-direct {v1, p1}, Landroid/text/SpannableStringBuilder;-><init>(Ljava/lang/CharSequence;)V

    .line 52
    iget v2, p0, Landroidx/media3/extractor/text/tx3g/a;->c:I

    .line 54
    invoke-virtual {v1}, Landroid/text/SpannableStringBuilder;->length()I

    .line 57
    move-result v5

    .line 58
    const/high16 v6, 0xff0000

    .line 60
    const/4 v3, 0x0

    .line 61
    const/4 v4, 0x0

    .line 62
    invoke-static/range {v1 .. v6}, Landroidx/media3/extractor/text/tx3g/a;->g(Landroid/text/SpannableStringBuilder;IIIII)V

    .line 65
    iget v2, p0, Landroidx/media3/extractor/text/tx3g/a;->d:I

    .line 67
    invoke-virtual {v1}, Landroid/text/SpannableStringBuilder;->length()I

    .line 70
    move-result v5

    .line 71
    const/4 v3, -0x1

    .line 72
    invoke-static/range {v1 .. v6}, Landroidx/media3/extractor/text/tx3g/a;->f(Landroid/text/SpannableStringBuilder;IIIII)V

    .line 75
    iget-object p1, p0, Landroidx/media3/extractor/text/tx3g/a;->e:Ljava/lang/String;

    .line 77
    invoke-virtual {v1}, Landroid/text/SpannableStringBuilder;->length()I

    .line 80
    move-result p2

    .line 81
    const/4 p3, 0x0

    .line 82
    invoke-static {v1, p1, p3, p2}, Landroidx/media3/extractor/text/tx3g/a;->h(Landroid/text/SpannableStringBuilder;Ljava/lang/String;II)V

    .line 85
    iget p1, p0, Landroidx/media3/extractor/text/tx3g/a;->f:F

    .line 87
    :goto_0
    iget-object p2, p0, Landroidx/media3/extractor/text/tx3g/a;->a:Landroidx/media3/common/util/s0;

    .line 89
    invoke-virtual {p2}, Landroidx/media3/common/util/s0;->a()I

    .line 92
    move-result p2

    .line 93
    const/16 p4, 0x8

    .line 95
    if-lt p2, p4, :cond_5

    .line 97
    iget-object p2, p0, Landroidx/media3/extractor/text/tx3g/a;->a:Landroidx/media3/common/util/s0;

    .line 99
    invoke-virtual {p2}, Landroidx/media3/common/util/s0;->g()I

    .line 102
    move-result p2

    .line 103
    iget-object p4, p0, Landroidx/media3/extractor/text/tx3g/a;->a:Landroidx/media3/common/util/s0;

    .line 105
    invoke-virtual {p4}, Landroidx/media3/common/util/s0;->B()I

    .line 108
    move-result p4

    .line 109
    iget-object v0, p0, Landroidx/media3/extractor/text/tx3g/a;->a:Landroidx/media3/common/util/s0;

    .line 111
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->B()I

    .line 114
    move-result v0

    .line 115
    const v2, 0x7374796c

    .line 118
    const/4 v3, 0x2

    .line 119
    const/4 v4, 0x1

    .line 120
    if-ne v0, v2, :cond_2

    .line 122
    iget-object v0, p0, Landroidx/media3/extractor/text/tx3g/a;->a:Landroidx/media3/common/util/s0;

    .line 124
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->a()I

    .line 127
    move-result v0

    .line 128
    if-lt v0, v3, :cond_1

    .line 130
    goto :goto_1

    .line 131
    :cond_1
    move v4, p3

    .line 132
    :goto_1
    invoke-static {v4}, Lcom/google/common/base/j0;->d(Z)V

    .line 135
    iget-object v0, p0, Landroidx/media3/extractor/text/tx3g/a;->a:Landroidx/media3/common/util/s0;

    .line 137
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->c0()I

    .line 140
    move-result v0

    .line 141
    move v2, p3

    .line 142
    :goto_2
    if-ge v2, v0, :cond_4

    .line 144
    iget-object v3, p0, Landroidx/media3/extractor/text/tx3g/a;->a:Landroidx/media3/common/util/s0;

    .line 146
    invoke-direct {p0, v3, v1}, Landroidx/media3/extractor/text/tx3g/a;->e(Landroidx/media3/common/util/s0;Landroid/text/SpannableStringBuilder;)V

    .line 149
    add-int/lit8 v2, v2, 0x1

    .line 151
    goto :goto_2

    .line 152
    :cond_2
    const v2, 0x74626f78

    .line 155
    if-ne v0, v2, :cond_4

    .line 157
    iget-boolean v0, p0, Landroidx/media3/extractor/text/tx3g/a;->b:Z

    .line 159
    if-eqz v0, :cond_4

    .line 161
    iget-object p1, p0, Landroidx/media3/extractor/text/tx3g/a;->a:Landroidx/media3/common/util/s0;

    .line 163
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->a()I

    .line 166
    move-result p1

    .line 167
    if-lt p1, v3, :cond_3

    .line 169
    goto :goto_3

    .line 170
    :cond_3
    move v4, p3

    .line 171
    :goto_3
    invoke-static {v4}, Lcom/google/common/base/j0;->d(Z)V

    .line 174
    iget-object p1, p0, Landroidx/media3/extractor/text/tx3g/a;->a:Landroidx/media3/common/util/s0;

    .line 176
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->c0()I

    .line 179
    move-result p1

    .line 180
    int-to-float p1, p1

    .line 181
    iget v0, p0, Landroidx/media3/extractor/text/tx3g/a;->g:I

    .line 183
    int-to-float v0, v0

    .line 184
    div-float/2addr p1, v0

    .line 185
    const/4 v0, 0x0

    .line 186
    const v2, 0x3f733333    # 0.95f

    .line 189
    invoke-static {p1, v0, v2}, Landroidx/media3/common/util/r1;->w(FFF)F

    .line 192
    move-result p1

    .line 193
    :cond_4
    iget-object v0, p0, Landroidx/media3/extractor/text/tx3g/a;->a:Landroidx/media3/common/util/s0;

    .line 195
    add-int/2addr p2, p4

    .line 196
    invoke-virtual {v0, p2}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 199
    goto :goto_0

    .line 200
    :cond_5
    new-instance p2, Landroidx/media3/common/text/a$c;

    .line 202
    invoke-direct {p2}, Landroidx/media3/common/text/a$c;-><init>()V

    .line 205
    invoke-virtual {p2, v1}, Landroidx/media3/common/text/a$c;->B(Ljava/lang/CharSequence;)Landroidx/media3/common/text/a$c;

    .line 208
    invoke-virtual {p2, p1, p3}, Landroidx/media3/common/text/a$c;->u(FI)Landroidx/media3/common/text/a$c;

    .line 211
    invoke-virtual {p2, p3}, Landroidx/media3/common/text/a$c;->v(I)Landroidx/media3/common/text/a$c;

    .line 214
    invoke-virtual {p2}, Landroidx/media3/common/text/a$c;->a()Landroidx/media3/common/text/a;

    .line 217
    move-result-object p1

    .line 218
    new-instance v0, Landroidx/media3/extractor/text/d;

    .line 220
    invoke-static {p1}, Lcom/google/common/collect/k6;->J(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 223
    move-result-object v1

    .line 224
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 229
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 234
    invoke-direct/range {v0 .. v5}, Landroidx/media3/extractor/text/d;-><init>(Ljava/util/List;JJ)V

    .line 237
    invoke-interface {p5, v0}, Landroidx/media3/common/util/r;->accept(Ljava/lang/Object;)V

    .line 240
    return-void
.end method

.method public b()I
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    return v0
.end method
