.class final Landroidx/media3/extractor/text/webvtt/b;
.super Ljava/lang/Object;
.source "WebvttCssParser.java"


# static fields
.field private static final c:Ljava/lang/String;

.field private static final d:Ljava/lang/String;

.field private static final e:Ljava/lang/String;

.field private static final f:Ljava/lang/String;

.field private static final g:Ljava/lang/String;

.field private static final h:Ljava/lang/String;

.field private static final i:Ljava/lang/String;

.field private static final j:Ljava/lang/String;

.field private static final k:Ljava/lang/String;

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

.field private static final v:Ljava/util/regex/Pattern;

.field private static final w:Ljava/util/regex/Pattern;


# instance fields
.field private final a:Landroidx/media3/common/util/s0;

.field private final b:Ljava/lang/StringBuilder;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "WebvttCssParser"

    sput-object v0, Landroidx/media3/extractor/text/webvtt/b;->c:Ljava/lang/String;

    const-string v0, "{"

    sput-object v0, Landroidx/media3/extractor/text/webvtt/b;->d:Ljava/lang/String;

    const-string v0, "}"

    sput-object v0, Landroidx/media3/extractor/text/webvtt/b;->e:Ljava/lang/String;

    const-string v0, "color"

    sput-object v0, Landroidx/media3/extractor/text/webvtt/b;->f:Ljava/lang/String;

    const-string v0, "background-color"

    sput-object v0, Landroidx/media3/extractor/text/webvtt/b;->g:Ljava/lang/String;

    const-string v0, "font-family"

    sput-object v0, Landroidx/media3/extractor/text/webvtt/b;->h:Ljava/lang/String;

    const-string v0, "font-weight"

    sput-object v0, Landroidx/media3/extractor/text/webvtt/b;->i:Ljava/lang/String;

    const-string v0, "font-size"

    sput-object v0, Landroidx/media3/extractor/text/webvtt/b;->j:Ljava/lang/String;

    const-string v0, "ruby-position"

    sput-object v0, Landroidx/media3/extractor/text/webvtt/b;->k:Ljava/lang/String;

    const-string v0, "over"

    sput-object v0, Landroidx/media3/extractor/text/webvtt/b;->l:Ljava/lang/String;

    const-string v0, "under"

    sput-object v0, Landroidx/media3/extractor/text/webvtt/b;->m:Ljava/lang/String;

    const-string v0, "text-combine-upright"

    sput-object v0, Landroidx/media3/extractor/text/webvtt/b;->n:Ljava/lang/String;

    const-string v0, "all"

    sput-object v0, Landroidx/media3/extractor/text/webvtt/b;->o:Ljava/lang/String;

    const-string v0, "digits"

    sput-object v0, Landroidx/media3/extractor/text/webvtt/b;->p:Ljava/lang/String;

    const-string v0, "text-decoration"

    sput-object v0, Landroidx/media3/extractor/text/webvtt/b;->q:Ljava/lang/String;

    const-string v0, "bold"

    sput-object v0, Landroidx/media3/extractor/text/webvtt/b;->r:Ljava/lang/String;

    const-string v0, "underline"

    sput-object v0, Landroidx/media3/extractor/text/webvtt/b;->s:Ljava/lang/String;

    const-string v0, "font-style"

    sput-object v0, Landroidx/media3/extractor/text/webvtt/b;->t:Ljava/lang/String;

    const-string v0, "italic"

    sput-object v0, Landroidx/media3/extractor/text/webvtt/b;->u:Ljava/lang/String;

    .line 1
    const-string v0, "\\[voice=\"([^\"]*)\"\\]"

    .line 3
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Landroidx/media3/extractor/text/webvtt/b;->v:Ljava/util/regex/Pattern;

    .line 9
    const-string v0, "^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$"

    .line 11
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Landroidx/media3/extractor/text/webvtt/b;->w:Ljava/util/regex/Pattern;

    .line 17
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroidx/media3/common/util/s0;

    .line 6
    invoke-direct {v0}, Landroidx/media3/common/util/s0;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/media3/extractor/text/webvtt/b;->a:Landroidx/media3/common/util/s0;

    .line 11
    new-instance v0, Ljava/lang/StringBuilder;

    .line 13
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    iput-object v0, p0, Landroidx/media3/extractor/text/webvtt/b;->b:Ljava/lang/StringBuilder;

    .line 18
    return-void
.end method

.method private a(Landroidx/media3/extractor/text/webvtt/c;Ljava/lang/String;)V
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p2}, Ljava/lang/String;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    goto :goto_1

    .line 8
    :cond_0
    const/16 v0, 0x5b

    .line 10
    invoke-virtual {p2, v0}, Ljava/lang/String;->indexOf(I)I

    .line 13
    move-result v0

    .line 14
    const/4 v1, -0x1

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x1

    .line 17
    if-eq v0, v1, :cond_2

    .line 19
    sget-object v4, Landroidx/media3/extractor/text/webvtt/b;->v:Ljava/util/regex/Pattern;

    .line 21
    invoke-virtual {p2, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 24
    move-result-object v5

    .line 25
    invoke-virtual {v4, v5}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 28
    move-result-object v4

    .line 29
    invoke-virtual {v4}, Ljava/util/regex/Matcher;->matches()Z

    .line 32
    move-result v5

    .line 33
    if-eqz v5, :cond_1

    .line 35
    invoke-virtual {v4, v3}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 38
    move-result-object v4

    .line 39
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    invoke-virtual {p1, v4}, Landroidx/media3/extractor/text/webvtt/c;->A(Ljava/lang/String;)V

    .line 45
    :cond_1
    invoke-virtual {p2, v2, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 48
    move-result-object p2

    .line 49
    :cond_2
    const-string v0, "\\."

    .line 51
    invoke-static {p2, v0}, Landroidx/media3/common/util/r1;->z2(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;

    .line 54
    move-result-object p2

    .line 55
    aget-object v0, p2, v2

    .line 57
    const/16 v4, 0x23

    .line 59
    invoke-virtual {v0, v4}, Ljava/lang/String;->indexOf(I)I

    .line 62
    move-result v4

    .line 63
    if-eq v4, v1, :cond_3

    .line 65
    invoke-virtual {v0, v2, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {p1, v1}, Landroidx/media3/extractor/text/webvtt/c;->z(Ljava/lang/String;)V

    .line 72
    add-int/2addr v4, v3

    .line 73
    invoke-virtual {v0, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 76
    move-result-object v0

    .line 77
    invoke-virtual {p1, v0}, Landroidx/media3/extractor/text/webvtt/c;->y(Ljava/lang/String;)V

    .line 80
    goto :goto_0

    .line 81
    :cond_3
    invoke-virtual {p1, v0}, Landroidx/media3/extractor/text/webvtt/c;->z(Ljava/lang/String;)V

    .line 84
    :goto_0
    array-length v0, p2

    .line 85
    if-le v0, v3, :cond_4

    .line 87
    array-length v0, p2

    .line 88
    invoke-static {p2, v3, v0}, Landroidx/media3/common/util/r1;->U1([Ljava/lang/Object;II)[Ljava/lang/Object;

    .line 91
    move-result-object p2

    .line 92
    check-cast p2, [Ljava/lang/String;

    .line 94
    invoke-virtual {p1, p2}, Landroidx/media3/extractor/text/webvtt/c;->x([Ljava/lang/String;)V

    .line 97
    :cond_4
    :goto_1
    return-void
.end method

.method private static b(Landroidx/media3/common/util/s0;)Z
    .locals 7

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->g()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->j()I

    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->f()[B

    .line 12
    move-result-object v2

    .line 13
    add-int/lit8 v3, v0, 0x2

    .line 15
    if-gt v3, v1, :cond_2

    .line 17
    add-int/lit8 v3, v0, 0x1

    .line 19
    aget-byte v4, v2, v0

    .line 21
    const/16 v5, 0x2f

    .line 23
    if-ne v4, v5, :cond_2

    .line 25
    add-int/lit8 v0, v0, 0x2

    .line 27
    aget-byte v3, v2, v3

    .line 29
    const/16 v4, 0x2a

    .line 31
    if-ne v3, v4, :cond_2

    .line 33
    :goto_0
    add-int/lit8 v3, v0, 0x1

    .line 35
    if-ge v3, v1, :cond_1

    .line 37
    aget-byte v6, v2, v0

    .line 39
    int-to-char v6, v6

    .line 40
    if-ne v6, v4, :cond_0

    .line 42
    aget-byte v6, v2, v3

    .line 44
    int-to-char v6, v6

    .line 45
    if-ne v6, v5, :cond_0

    .line 47
    add-int/lit8 v0, v0, 0x2

    .line 49
    move v1, v0

    .line 50
    goto :goto_0

    .line 51
    :cond_0
    move v0, v3

    .line 52
    goto :goto_0

    .line 53
    :cond_1
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->g()I

    .line 56
    move-result v0

    .line 57
    sub-int/2addr v1, v0

    .line 58
    invoke-virtual {p0, v1}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 61
    const/4 p0, 0x1

    .line 62
    return p0

    .line 63
    :cond_2
    const/4 p0, 0x0

    .line 64
    return p0
.end method

.method private static c(Landroidx/media3/common/util/s0;)Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->g()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->f()[B

    .line 8
    move-result-object v1

    .line 9
    aget-byte v0, v1, v0

    .line 11
    int-to-char v0, v0

    .line 12
    const/16 v1, 0x9

    .line 14
    if-eq v0, v1, :cond_0

    .line 16
    const/16 v1, 0xa

    .line 18
    if-eq v0, v1, :cond_0

    .line 20
    const/16 v1, 0xc

    .line 22
    if-eq v0, v1, :cond_0

    .line 24
    const/16 v1, 0xd

    .line 26
    if-eq v0, v1, :cond_0

    .line 28
    const/16 v1, 0x20

    .line 30
    if-eq v0, v1, :cond_0

    .line 32
    const/4 p0, 0x0

    .line 33
    return p0

    .line 34
    :cond_0
    const/4 v0, 0x1

    .line 35
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 38
    return v0
.end method

.method private static e(Ljava/lang/String;Landroidx/media3/extractor/text/webvtt/c;)V
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x2

    .line 3
    sget-object v2, Landroidx/media3/extractor/text/webvtt/b;->w:Ljava/util/regex/Pattern;

    .line 5
    invoke-static {p0}, Lcom/google/common/base/c;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    move-result-object v3

    .line 9
    invoke-virtual {v2, v3}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v2}, Ljava/util/regex/Matcher;->matches()Z

    .line 16
    move-result v3

    .line 17
    if-nez v3, :cond_0

    .line 19
    new-instance p1, Ljava/lang/StringBuilder;

    .line 21
    const-string v0, "Invalid font-size: \'"

    .line 23
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 26
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    const-string p0, "\'."

    .line 31
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    move-result-object p0

    .line 38
    const-string p1, "WebvttCssParser"

    .line 40
    invoke-static {p1, p0}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 43
    return-void

    .line 44
    :cond_0
    invoke-virtual {v2, v1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 47
    move-result-object p0

    .line 48
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    const/4 v3, -0x1

    .line 52
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 55
    move-result v4

    .line 56
    sparse-switch v4, :sswitch_data_0

    .line 59
    goto :goto_0

    .line 60
    :sswitch_0
    const-string v4, "px"

    .line 62
    invoke-virtual {p0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 65
    move-result p0

    .line 66
    if-nez p0, :cond_1

    .line 68
    goto :goto_0

    .line 69
    :cond_1
    move v3, v1

    .line 70
    goto :goto_0

    .line 71
    :sswitch_1
    const-string v4, "em"

    .line 73
    invoke-virtual {p0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 76
    move-result p0

    .line 77
    if-nez p0, :cond_2

    .line 79
    goto :goto_0

    .line 80
    :cond_2
    move v3, v0

    .line 81
    goto :goto_0

    .line 82
    :sswitch_2
    const-string v4, "%"

    .line 84
    invoke-virtual {p0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 87
    move-result p0

    .line 88
    if-nez p0, :cond_3

    .line 90
    goto :goto_0

    .line 91
    :cond_3
    const/4 v3, 0x0

    .line 92
    :goto_0
    packed-switch v3, :pswitch_data_0

    .line 95
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 97
    invoke-direct {p0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 100
    throw p0

    .line 101
    :pswitch_0
    invoke-virtual {p1, v0}, Landroidx/media3/extractor/text/webvtt/c;->t(I)Landroidx/media3/extractor/text/webvtt/c;

    .line 104
    goto :goto_1

    .line 105
    :pswitch_1
    invoke-virtual {p1, v1}, Landroidx/media3/extractor/text/webvtt/c;->t(I)Landroidx/media3/extractor/text/webvtt/c;

    .line 108
    goto :goto_1

    .line 109
    :pswitch_2
    const/4 p0, 0x3

    .line 110
    invoke-virtual {p1, p0}, Landroidx/media3/extractor/text/webvtt/c;->t(I)Landroidx/media3/extractor/text/webvtt/c;

    .line 113
    :goto_1
    invoke-virtual {v2, v0}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 116
    move-result-object p0

    .line 117
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 120
    invoke-static {p0}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 123
    move-result p0

    .line 124
    invoke-virtual {p1, p0}, Landroidx/media3/extractor/text/webvtt/c;->s(F)Landroidx/media3/extractor/text/webvtt/c;

    .line 127
    return-void

    .line 56
    nop

    :sswitch_data_0
    .sparse-switch
        0x25 -> :sswitch_2
        0xca8 -> :sswitch_1
        0xe08 -> :sswitch_0
    .end sparse-switch

    .line 92
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private static f(Landroidx/media3/common/util/s0;Ljava/lang/StringBuilder;)Ljava/lang/String;
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 5
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->g()I

    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->j()I

    .line 12
    move-result v2

    .line 13
    :goto_0
    if-ge v1, v2, :cond_5

    .line 15
    if-nez v0, :cond_5

    .line 17
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->f()[B

    .line 20
    move-result-object v3

    .line 21
    aget-byte v3, v3, v1

    .line 23
    int-to-char v3, v3

    .line 24
    const/16 v4, 0x41

    .line 26
    if-lt v3, v4, :cond_0

    .line 28
    const/16 v4, 0x5a

    .line 30
    if-le v3, v4, :cond_4

    .line 32
    :cond_0
    const/16 v4, 0x61

    .line 34
    if-lt v3, v4, :cond_1

    .line 36
    const/16 v4, 0x7a

    .line 38
    if-le v3, v4, :cond_4

    .line 40
    :cond_1
    const/16 v4, 0x30

    .line 42
    if-lt v3, v4, :cond_2

    .line 44
    const/16 v4, 0x39

    .line 46
    if-le v3, v4, :cond_4

    .line 48
    :cond_2
    const/16 v4, 0x23

    .line 50
    if-eq v3, v4, :cond_4

    .line 52
    const/16 v4, 0x2d

    .line 54
    if-eq v3, v4, :cond_4

    .line 56
    const/16 v4, 0x2e

    .line 58
    if-eq v3, v4, :cond_4

    .line 60
    const/16 v4, 0x5f

    .line 62
    if-ne v3, v4, :cond_3

    .line 64
    goto :goto_1

    .line 65
    :cond_3
    const/4 v0, 0x1

    .line 66
    goto :goto_0

    .line 67
    :cond_4
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 69
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 72
    goto :goto_0

    .line 73
    :cond_5
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->g()I

    .line 76
    move-result v0

    .line 77
    sub-int/2addr v1, v0

    .line 78
    invoke-virtual {p0, v1}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 81
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 84
    move-result-object p0

    .line 85
    return-object p0
.end method

.method static g(Landroidx/media3/common/util/s0;Ljava/lang/StringBuilder;)Ljava/lang/String;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/extractor/text/webvtt/b;->n(Landroidx/media3/common/util/s0;)V

    .line 4
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->a()I

    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 10
    const/4 p0, 0x0

    .line 11
    return-object p0

    .line 12
    :cond_0
    invoke-static {p0, p1}, Landroidx/media3/extractor/text/webvtt/b;->f(Landroidx/media3/common/util/s0;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_1

    .line 22
    return-object p1

    .line 23
    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 25
    const-string v0, ""

    .line 27
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 30
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->U()I

    .line 33
    move-result p0

    .line 34
    int-to-char p0, p0

    .line 35
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 38
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    move-result-object p0

    .line 42
    return-object p0
.end method

.method private static h(Landroidx/media3/common/util/s0;Ljava/lang/StringBuilder;)Ljava/lang/String;
    .locals 5
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    if-nez v1, :cond_3

    .line 9
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->g()I

    .line 12
    move-result v2

    .line 13
    invoke-static {p0, p1}, Landroidx/media3/extractor/text/webvtt/b;->g(Landroidx/media3/common/util/s0;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 16
    move-result-object v3

    .line 17
    if-nez v3, :cond_0

    .line 19
    const/4 p0, 0x0

    .line 20
    return-object p0

    .line 21
    :cond_0
    const-string v4, "}"

    .line 23
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    move-result v4

    .line 27
    if-nez v4, :cond_2

    .line 29
    const-string v4, ";"

    .line 31
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    move-result v4

    .line 35
    if-eqz v4, :cond_1

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    goto :goto_0

    .line 42
    :cond_2
    :goto_1
    invoke-virtual {p0, v2}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 45
    const/4 v1, 0x1

    .line 46
    goto :goto_0

    .line 47
    :cond_3
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    move-result-object p0

    .line 51
    return-object p0
.end method

.method private static i(Landroidx/media3/common/util/s0;Ljava/lang/StringBuilder;)Ljava/lang/String;
    .locals 4
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/extractor/text/webvtt/b;->n(Landroidx/media3/common/util/s0;)V

    .line 4
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->a()I

    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x5

    .line 10
    if-ge v0, v2, :cond_0

    .line 12
    return-object v1

    .line 13
    :cond_0
    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 15
    invoke-virtual {p0, v2, v0}, Landroidx/media3/common/util/s0;->S(ILjava/nio/charset/Charset;)Ljava/lang/String;

    .line 18
    move-result-object v0

    .line 19
    const-string v2, "::cue"

    .line 21
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_1

    .line 27
    return-object v1

    .line 28
    :cond_1
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->g()I

    .line 31
    move-result v0

    .line 32
    invoke-static {p0, p1}, Landroidx/media3/extractor/text/webvtt/b;->g(Landroidx/media3/common/util/s0;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 35
    move-result-object v2

    .line 36
    if-nez v2, :cond_2

    .line 38
    return-object v1

    .line 39
    :cond_2
    const-string v3, "{"

    .line 41
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 44
    move-result v3

    .line 45
    if-eqz v3, :cond_3

    .line 47
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 50
    const-string p0, ""

    .line 52
    return-object p0

    .line 53
    :cond_3
    const-string v0, "("

    .line 55
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_4

    .line 61
    invoke-static {p0}, Landroidx/media3/extractor/text/webvtt/b;->l(Landroidx/media3/common/util/s0;)Ljava/lang/String;

    .line 64
    move-result-object v0

    .line 65
    goto :goto_0

    .line 66
    :cond_4
    move-object v0, v1

    .line 67
    :goto_0
    invoke-static {p0, p1}, Landroidx/media3/extractor/text/webvtt/b;->g(Landroidx/media3/common/util/s0;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 70
    move-result-object p0

    .line 71
    const-string p1, ")"

    .line 73
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 76
    move-result p0

    .line 77
    if-nez p0, :cond_5

    .line 79
    return-object v1

    .line 80
    :cond_5
    return-object v0
.end method

.method private static j(Landroidx/media3/common/util/s0;Landroidx/media3/extractor/text/webvtt/c;Ljava/lang/StringBuilder;)V
    .locals 4

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/extractor/text/webvtt/b;->n(Landroidx/media3/common/util/s0;)V

    .line 4
    invoke-static {p0, p2}, Landroidx/media3/extractor/text/webvtt/b;->f(Landroidx/media3/common/util/s0;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 14
    goto/16 :goto_2

    .line 16
    :cond_0
    const-string v1, ":"

    .line 18
    invoke-static {p0, p2}, Landroidx/media3/extractor/text/webvtt/b;->g(Landroidx/media3/common/util/s0;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    move-result v1

    .line 26
    if-nez v1, :cond_1

    .line 28
    goto/16 :goto_2

    .line 30
    :cond_1
    invoke-static {p0}, Landroidx/media3/extractor/text/webvtt/b;->n(Landroidx/media3/common/util/s0;)V

    .line 33
    invoke-static {p0, p2}, Landroidx/media3/extractor/text/webvtt/b;->h(Landroidx/media3/common/util/s0;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 36
    move-result-object v1

    .line 37
    if-eqz v1, :cond_f

    .line 39
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 42
    move-result v2

    .line 43
    if-eqz v2, :cond_2

    .line 45
    goto/16 :goto_2

    .line 47
    :cond_2
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->g()I

    .line 50
    move-result v2

    .line 51
    invoke-static {p0, p2}, Landroidx/media3/extractor/text/webvtt/b;->g(Landroidx/media3/common/util/s0;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 54
    move-result-object p2

    .line 55
    const-string v3, ";"

    .line 57
    invoke-virtual {v3, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 60
    move-result v3

    .line 61
    if-eqz v3, :cond_3

    .line 63
    goto :goto_0

    .line 64
    :cond_3
    const-string v3, "}"

    .line 66
    invoke-virtual {v3, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 69
    move-result p2

    .line 70
    if-eqz p2, :cond_f

    .line 72
    invoke-virtual {p0, v2}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 75
    :goto_0
    const-string p0, "color"

    .line 77
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 80
    move-result p0

    .line 81
    if-eqz p0, :cond_4

    .line 83
    invoke-static {v1}, Landroidx/media3/common/util/o;->b(Ljava/lang/String;)I

    .line 86
    move-result p0

    .line 87
    invoke-virtual {p1, p0}, Landroidx/media3/extractor/text/webvtt/c;->q(I)Landroidx/media3/extractor/text/webvtt/c;

    .line 90
    return-void

    .line 91
    :cond_4
    const-string p0, "background-color"

    .line 93
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 96
    move-result p0

    .line 97
    if-eqz p0, :cond_5

    .line 99
    invoke-static {v1}, Landroidx/media3/common/util/o;->b(Ljava/lang/String;)I

    .line 102
    move-result p0

    .line 103
    invoke-virtual {p1, p0}, Landroidx/media3/extractor/text/webvtt/c;->n(I)Landroidx/media3/extractor/text/webvtt/c;

    .line 106
    return-void

    .line 107
    :cond_5
    const-string p0, "ruby-position"

    .line 109
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 112
    move-result p0

    .line 113
    const/4 p2, 0x1

    .line 114
    if-eqz p0, :cond_7

    .line 116
    const-string p0, "over"

    .line 118
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 121
    move-result p0

    .line 122
    if-eqz p0, :cond_6

    .line 124
    invoke-virtual {p1, p2}, Landroidx/media3/extractor/text/webvtt/c;->w(I)Landroidx/media3/extractor/text/webvtt/c;

    .line 127
    return-void

    .line 128
    :cond_6
    const-string p0, "under"

    .line 130
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 133
    move-result p0

    .line 134
    if-eqz p0, :cond_f

    .line 136
    const/4 p0, 0x2

    .line 137
    invoke-virtual {p1, p0}, Landroidx/media3/extractor/text/webvtt/c;->w(I)Landroidx/media3/extractor/text/webvtt/c;

    .line 140
    return-void

    .line 141
    :cond_7
    const-string p0, "text-combine-upright"

    .line 143
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 146
    move-result p0

    .line 147
    if-eqz p0, :cond_a

    .line 149
    const-string p0, "all"

    .line 151
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 154
    move-result p0

    .line 155
    if-nez p0, :cond_9

    .line 157
    const-string p0, "digits"

    .line 159
    invoke-virtual {v1, p0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 162
    move-result p0

    .line 163
    if-eqz p0, :cond_8

    .line 165
    goto :goto_1

    .line 166
    :cond_8
    const/4 p2, 0x0

    .line 167
    :cond_9
    :goto_1
    invoke-virtual {p1, p2}, Landroidx/media3/extractor/text/webvtt/c;->p(Z)Landroidx/media3/extractor/text/webvtt/c;

    .line 170
    return-void

    .line 171
    :cond_a
    const-string p0, "text-decoration"

    .line 173
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 176
    move-result p0

    .line 177
    if-eqz p0, :cond_b

    .line 179
    const-string p0, "underline"

    .line 181
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 184
    move-result p0

    .line 185
    if-eqz p0, :cond_f

    .line 187
    invoke-virtual {p1, p2}, Landroidx/media3/extractor/text/webvtt/c;->B(Z)Landroidx/media3/extractor/text/webvtt/c;

    .line 190
    return-void

    .line 191
    :cond_b
    const-string p0, "font-family"

    .line 193
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 196
    move-result p0

    .line 197
    if-eqz p0, :cond_c

    .line 199
    invoke-virtual {p1, v1}, Landroidx/media3/extractor/text/webvtt/c;->r(Ljava/lang/String;)Landroidx/media3/extractor/text/webvtt/c;

    .line 202
    return-void

    .line 203
    :cond_c
    const-string p0, "font-weight"

    .line 205
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 208
    move-result p0

    .line 209
    if-eqz p0, :cond_d

    .line 211
    const-string p0, "bold"

    .line 213
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 216
    move-result p0

    .line 217
    if-eqz p0, :cond_f

    .line 219
    invoke-virtual {p1, p2}, Landroidx/media3/extractor/text/webvtt/c;->o(Z)Landroidx/media3/extractor/text/webvtt/c;

    .line 222
    return-void

    .line 223
    :cond_d
    const-string p0, "font-style"

    .line 225
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 228
    move-result p0

    .line 229
    if-eqz p0, :cond_e

    .line 231
    const-string p0, "italic"

    .line 233
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 236
    move-result p0

    .line 237
    if-eqz p0, :cond_f

    .line 239
    invoke-virtual {p1, p2}, Landroidx/media3/extractor/text/webvtt/c;->u(Z)Landroidx/media3/extractor/text/webvtt/c;

    .line 242
    return-void

    .line 243
    :cond_e
    const-string p0, "font-size"

    .line 245
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 248
    move-result p0

    .line 249
    if-eqz p0, :cond_f

    .line 251
    invoke-static {v1, p1}, Landroidx/media3/extractor/text/webvtt/b;->e(Ljava/lang/String;Landroidx/media3/extractor/text/webvtt/c;)V

    .line 254
    :cond_f
    :goto_2
    return-void
.end method

.method private static k(Landroidx/media3/common/util/s0;I)C
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->f()[B

    .line 4
    move-result-object p0

    .line 5
    aget-byte p0, p0, p1

    .line 7
    int-to-char p0, p0

    .line 8
    return p0
.end method

.method private static l(Landroidx/media3/common/util/s0;)Ljava/lang/String;
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->g()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->j()I

    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    move v3, v2

    .line 11
    :goto_0
    if-ge v0, v1, :cond_1

    .line 13
    if-nez v3, :cond_1

    .line 15
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->f()[B

    .line 18
    move-result-object v3

    .line 19
    add-int/lit8 v4, v0, 0x1

    .line 21
    aget-byte v0, v3, v0

    .line 23
    int-to-char v0, v0

    .line 24
    const/16 v3, 0x29

    .line 26
    if-ne v0, v3, :cond_0

    .line 28
    const/4 v0, 0x1

    .line 29
    move v3, v0

    .line 30
    goto :goto_1

    .line 31
    :cond_0
    move v3, v2

    .line 32
    :goto_1
    move v0, v4

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    add-int/lit8 v0, v0, -0x1

    .line 36
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->g()I

    .line 39
    move-result v1

    .line 40
    sub-int/2addr v0, v1

    .line 41
    sget-object v1, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 43
    invoke-virtual {p0, v0, v1}, Landroidx/media3/common/util/s0;->S(ILjava/nio/charset/Charset;)Ljava/lang/String;

    .line 46
    move-result-object p0

    .line 47
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 50
    move-result-object p0

    .line 51
    return-object p0
.end method

.method static m(Landroidx/media3/common/util/s0;)V
    .locals 1

    .prologue
    .line 1
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 6
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->E(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 9
    move-result-object v0

    .line 10
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 16
    return-void
.end method

.method static n(Landroidx/media3/common/util/s0;)V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    :cond_0
    :goto_0
    move v1, v0

    .line 3
    :goto_1
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->a()I

    .line 6
    move-result v2

    .line 7
    if-lez v2, :cond_2

    .line 9
    if-eqz v1, :cond_2

    .line 11
    invoke-static {p0}, Landroidx/media3/extractor/text/webvtt/b;->c(Landroidx/media3/common/util/s0;)Z

    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_0

    .line 17
    invoke-static {p0}, Landroidx/media3/extractor/text/webvtt/b;->b(Landroidx/media3/common/util/s0;)Z

    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_1

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    const/4 v1, 0x0

    .line 25
    goto :goto_1

    .line 26
    :cond_2
    return-void
.end method


# virtual methods
.method public d(Landroidx/media3/common/util/s0;)Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/common/util/s0;",
            ")",
            "Ljava/util/List<",
            "Landroidx/media3/extractor/text/webvtt/c;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/text/webvtt/b;->b:Ljava/lang/StringBuilder;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 7
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->g()I

    .line 10
    move-result v0

    .line 11
    invoke-static {p1}, Landroidx/media3/extractor/text/webvtt/b;->m(Landroidx/media3/common/util/s0;)V

    .line 14
    iget-object v2, p0, Landroidx/media3/extractor/text/webvtt/b;->a:Landroidx/media3/common/util/s0;

    .line 16
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->f()[B

    .line 19
    move-result-object v3

    .line 20
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->g()I

    .line 23
    move-result p1

    .line 24
    invoke-virtual {v2, v3, p1}, Landroidx/media3/common/util/s0;->h0([BI)V

    .line 27
    iget-object p1, p0, Landroidx/media3/extractor/text/webvtt/b;->a:Landroidx/media3/common/util/s0;

    .line 29
    invoke-virtual {p1, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 32
    new-instance p1, Ljava/util/ArrayList;

    .line 34
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 37
    :cond_0
    :goto_0
    iget-object v0, p0, Landroidx/media3/extractor/text/webvtt/b;->a:Landroidx/media3/common/util/s0;

    .line 39
    iget-object v2, p0, Landroidx/media3/extractor/text/webvtt/b;->b:Ljava/lang/StringBuilder;

    .line 41
    invoke-static {v0, v2}, Landroidx/media3/extractor/text/webvtt/b;->i(Landroidx/media3/common/util/s0;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 44
    move-result-object v0

    .line 45
    if-eqz v0, :cond_6

    .line 47
    iget-object v2, p0, Landroidx/media3/extractor/text/webvtt/b;->a:Landroidx/media3/common/util/s0;

    .line 49
    iget-object v3, p0, Landroidx/media3/extractor/text/webvtt/b;->b:Ljava/lang/StringBuilder;

    .line 51
    invoke-static {v2, v3}, Landroidx/media3/extractor/text/webvtt/b;->g(Landroidx/media3/common/util/s0;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 54
    move-result-object v2

    .line 55
    const-string v3, "{"

    .line 57
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 60
    move-result v2

    .line 61
    if-nez v2, :cond_1

    .line 63
    goto :goto_4

    .line 64
    :cond_1
    new-instance v2, Landroidx/media3/extractor/text/webvtt/c;

    .line 66
    invoke-direct {v2}, Landroidx/media3/extractor/text/webvtt/c;-><init>()V

    .line 69
    invoke-direct {p0, v2, v0}, Landroidx/media3/extractor/text/webvtt/b;->a(Landroidx/media3/extractor/text/webvtt/c;Ljava/lang/String;)V

    .line 72
    const/4 v0, 0x0

    .line 73
    move v3, v1

    .line 74
    :goto_1
    const-string v4, "}"

    .line 76
    if-nez v3, :cond_5

    .line 78
    iget-object v0, p0, Landroidx/media3/extractor/text/webvtt/b;->a:Landroidx/media3/common/util/s0;

    .line 80
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->g()I

    .line 83
    move-result v0

    .line 84
    iget-object v3, p0, Landroidx/media3/extractor/text/webvtt/b;->a:Landroidx/media3/common/util/s0;

    .line 86
    iget-object v5, p0, Landroidx/media3/extractor/text/webvtt/b;->b:Ljava/lang/StringBuilder;

    .line 88
    invoke-static {v3, v5}, Landroidx/media3/extractor/text/webvtt/b;->g(Landroidx/media3/common/util/s0;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 91
    move-result-object v3

    .line 92
    if-eqz v3, :cond_3

    .line 94
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 97
    move-result v4

    .line 98
    if-eqz v4, :cond_2

    .line 100
    goto :goto_2

    .line 101
    :cond_2
    move v4, v1

    .line 102
    goto :goto_3

    .line 103
    :cond_3
    :goto_2
    const/4 v4, 0x1

    .line 104
    :goto_3
    if-nez v4, :cond_4

    .line 106
    iget-object v5, p0, Landroidx/media3/extractor/text/webvtt/b;->a:Landroidx/media3/common/util/s0;

    .line 108
    invoke-virtual {v5, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 111
    iget-object v0, p0, Landroidx/media3/extractor/text/webvtt/b;->a:Landroidx/media3/common/util/s0;

    .line 113
    iget-object v5, p0, Landroidx/media3/extractor/text/webvtt/b;->b:Ljava/lang/StringBuilder;

    .line 115
    invoke-static {v0, v2, v5}, Landroidx/media3/extractor/text/webvtt/b;->j(Landroidx/media3/common/util/s0;Landroidx/media3/extractor/text/webvtt/c;Ljava/lang/StringBuilder;)V

    .line 118
    :cond_4
    move-object v0, v3

    .line 119
    move v3, v4

    .line 120
    goto :goto_1

    .line 121
    :cond_5
    invoke-virtual {v4, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 124
    move-result v0

    .line 125
    if-eqz v0, :cond_0

    .line 127
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 130
    goto :goto_0

    .line 131
    :cond_6
    :goto_4
    return-object p1
.end method
