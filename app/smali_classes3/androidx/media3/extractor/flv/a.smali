.class final Landroidx/media3/extractor/flv/a;
.super Landroidx/media3/extractor/flv/TagPayloadReader;
.source "AudioTagPayloadReader.java"


# static fields
.field private static final e:I = 0x2

.field private static final f:I = 0x7

.field private static final g:I = 0x8

.field private static final h:I = 0xa

.field private static final i:I = 0x0

.field private static final j:I = 0x1

.field private static final k:[I


# instance fields
.field private b:Z

.field private c:Z

.field private d:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    const/16 v0, 0x5622

    .line 3
    const v1, 0xac44

    .line 6
    const/16 v2, 0x1588

    .line 8
    const/16 v3, 0x2b11

    .line 10
    filled-new-array {v2, v3, v0, v1}, [I

    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Landroidx/media3/extractor/flv/a;->k:[I

    .line 16
    return-void
.end method

.method public constructor <init>(Landroidx/media3/extractor/a1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/extractor/flv/TagPayloadReader;-><init>(Landroidx/media3/extractor/a1;)V

    .line 4
    return-void
.end method


# virtual methods
.method protected b(Landroidx/media3/common/util/s0;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/extractor/flv/TagPayloadReader$UnsupportedFormatException;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/extractor/flv/a;->b:Z

    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_5

    .line 6
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->U()I

    .line 9
    move-result p1

    .line 10
    shr-int/lit8 v0, p1, 0x4

    .line 12
    and-int/lit8 v0, v0, 0xf

    .line 14
    iput v0, p0, Landroidx/media3/extractor/flv/a;->d:I

    .line 16
    const-string v2, "video/x-flv"

    .line 18
    const/4 v3, 0x2

    .line 19
    if-ne v0, v3, :cond_0

    .line 21
    shr-int/2addr p1, v3

    .line 22
    and-int/lit8 p1, p1, 0x3

    .line 24
    sget-object v0, Landroidx/media3/extractor/flv/a;->k:[I

    .line 26
    aget p1, v0, p1

    .line 28
    new-instance v0, Landroidx/media3/common/m0$b;

    .line 30
    invoke-direct {v0}, Landroidx/media3/common/m0$b;-><init>()V

    .line 33
    invoke-virtual {v0, v2}, Landroidx/media3/common/m0$b;->X(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 36
    const-string v2, "audio/mpeg"

    .line 38
    invoke-virtual {v0, v2}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 41
    invoke-virtual {v0, v1}, Landroidx/media3/common/m0$b;->U(I)Landroidx/media3/common/m0$b;

    .line 44
    invoke-virtual {v0, p1}, Landroidx/media3/common/m0$b;->B0(I)Landroidx/media3/common/m0$b;

    .line 47
    invoke-virtual {v0}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 50
    move-result-object p1

    .line 51
    iget-object v0, p0, Landroidx/media3/extractor/flv/TagPayloadReader;->a:Landroidx/media3/extractor/a1;

    .line 53
    invoke-interface {v0, p1}, Landroidx/media3/extractor/a1;->e(Landroidx/media3/common/m0;)V

    .line 56
    iput-boolean v1, p0, Landroidx/media3/extractor/flv/a;->c:Z

    .line 58
    goto :goto_2

    .line 59
    :cond_0
    const/4 p1, 0x7

    .line 60
    if-eq v0, p1, :cond_3

    .line 62
    const/16 v3, 0x8

    .line 64
    if-ne v0, v3, :cond_1

    .line 66
    goto :goto_0

    .line 67
    :cond_1
    const/16 p1, 0xa

    .line 69
    if-ne v0, p1, :cond_2

    .line 71
    goto :goto_2

    .line 72
    :cond_2
    new-instance p1, Landroidx/media3/extractor/flv/TagPayloadReader$UnsupportedFormatException;

    .line 74
    new-instance v0, Ljava/lang/StringBuilder;

    .line 76
    const-string v1, "Audio format not supported: "

    .line 78
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 81
    iget v1, p0, Landroidx/media3/extractor/flv/a;->d:I

    .line 83
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 86
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 89
    move-result-object v0

    .line 90
    invoke-direct {p1, v0}, Landroidx/media3/extractor/flv/TagPayloadReader$UnsupportedFormatException;-><init>(Ljava/lang/String;)V

    .line 93
    throw p1

    .line 94
    :cond_3
    :goto_0
    if-ne v0, p1, :cond_4

    .line 96
    const-string p1, "audio/g711-alaw"

    .line 98
    goto :goto_1

    .line 99
    :cond_4
    const-string p1, "audio/g711-mlaw"

    .line 101
    :goto_1
    new-instance v0, Landroidx/media3/common/m0$b;

    .line 103
    invoke-direct {v0}, Landroidx/media3/common/m0$b;-><init>()V

    .line 106
    invoke-virtual {v0, v2}, Landroidx/media3/common/m0$b;->X(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 109
    invoke-virtual {v0, p1}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 112
    invoke-virtual {v0, v1}, Landroidx/media3/common/m0$b;->U(I)Landroidx/media3/common/m0$b;

    .line 115
    const/16 p1, 0x1f40

    .line 117
    invoke-virtual {v0, p1}, Landroidx/media3/common/m0$b;->B0(I)Landroidx/media3/common/m0$b;

    .line 120
    invoke-virtual {v0}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 123
    move-result-object p1

    .line 124
    iget-object v0, p0, Landroidx/media3/extractor/flv/TagPayloadReader;->a:Landroidx/media3/extractor/a1;

    .line 126
    invoke-interface {v0, p1}, Landroidx/media3/extractor/a1;->e(Landroidx/media3/common/m0;)V

    .line 129
    iput-boolean v1, p0, Landroidx/media3/extractor/flv/a;->c:Z

    .line 131
    :goto_2
    iput-boolean v1, p0, Landroidx/media3/extractor/flv/a;->b:Z

    .line 133
    goto :goto_3

    .line 134
    :cond_5
    invoke-virtual {p1, v1}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 137
    :goto_3
    return v1
.end method

.method protected c(Landroidx/media3/common/util/s0;J)Z
    .locals 19
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    iget v2, v0, Landroidx/media3/extractor/flv/a;->d:I

    .line 7
    const/4 v3, 0x2

    .line 8
    const/4 v4, 0x1

    .line 9
    if-ne v2, v3, :cond_0

    .line 11
    invoke-virtual {v1}, Landroidx/media3/common/util/s0;->a()I

    .line 14
    move-result v9

    .line 15
    iget-object v2, v0, Landroidx/media3/extractor/flv/TagPayloadReader;->a:Landroidx/media3/extractor/a1;

    .line 17
    invoke-interface {v2, v1, v9}, Landroidx/media3/extractor/a1;->b(Landroidx/media3/common/util/s0;I)V

    .line 20
    iget-object v5, v0, Landroidx/media3/extractor/flv/TagPayloadReader;->a:Landroidx/media3/extractor/a1;

    .line 22
    const/4 v10, 0x0

    .line 23
    const/4 v11, 0x0

    .line 24
    const/4 v8, 0x1

    .line 25
    move-wide/from16 v6, p2

    .line 27
    invoke-interface/range {v5 .. v11}, Landroidx/media3/extractor/a1;->g(JIIILandroidx/media3/extractor/a1$a;)V

    .line 30
    return v4

    .line 31
    :cond_0
    invoke-virtual {v1}, Landroidx/media3/common/util/s0;->U()I

    .line 34
    move-result v2

    .line 35
    const/4 v3, 0x0

    .line 36
    if-nez v2, :cond_1

    .line 38
    iget-boolean v5, v0, Landroidx/media3/extractor/flv/a;->c:Z

    .line 40
    if-nez v5, :cond_1

    .line 42
    invoke-virtual {v1}, Landroidx/media3/common/util/s0;->a()I

    .line 45
    move-result v2

    .line 46
    new-array v5, v2, [B

    .line 48
    invoke-virtual {v1, v5, v3, v2}, Landroidx/media3/common/util/s0;->w([BII)V

    .line 51
    invoke-static {v5}, Landroidx/media3/extractor/a;->f([B)Landroidx/media3/extractor/a$c;

    .line 54
    move-result-object v1

    .line 55
    new-instance v2, Landroidx/media3/common/m0$b;

    .line 57
    invoke-direct {v2}, Landroidx/media3/common/m0$b;-><init>()V

    .line 60
    const-string v6, "video/x-flv"

    .line 62
    invoke-virtual {v2, v6}, Landroidx/media3/common/m0$b;->X(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 65
    const-string v6, "audio/mp4a-latm"

    .line 67
    invoke-virtual {v2, v6}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 70
    iget-object v6, v1, Landroidx/media3/extractor/a$c;->c:Ljava/lang/String;

    .line 72
    invoke-virtual {v2, v6}, Landroidx/media3/common/m0$b;->V(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 75
    iget v6, v1, Landroidx/media3/extractor/a$c;->b:I

    .line 77
    invoke-virtual {v2, v6}, Landroidx/media3/common/m0$b;->U(I)Landroidx/media3/common/m0$b;

    .line 80
    iget v1, v1, Landroidx/media3/extractor/a$c;->a:I

    .line 82
    invoke-virtual {v2, v1}, Landroidx/media3/common/m0$b;->B0(I)Landroidx/media3/common/m0$b;

    .line 85
    invoke-static {v5}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 88
    move-result-object v1

    .line 89
    invoke-virtual {v2, v1}, Landroidx/media3/common/m0$b;->l0(Ljava/util/List;)Landroidx/media3/common/m0$b;

    .line 92
    invoke-virtual {v2}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 95
    move-result-object v1

    .line 96
    iget-object v2, v0, Landroidx/media3/extractor/flv/TagPayloadReader;->a:Landroidx/media3/extractor/a1;

    .line 98
    invoke-interface {v2, v1}, Landroidx/media3/extractor/a1;->e(Landroidx/media3/common/m0;)V

    .line 101
    iput-boolean v4, v0, Landroidx/media3/extractor/flv/a;->c:Z

    .line 103
    return v3

    .line 104
    :cond_1
    iget v5, v0, Landroidx/media3/extractor/flv/a;->d:I

    .line 106
    const/16 v6, 0xa

    .line 108
    if-ne v5, v6, :cond_3

    .line 110
    if-ne v2, v4, :cond_2

    .line 112
    goto :goto_0

    .line 113
    :cond_2
    return v3

    .line 114
    :cond_3
    :goto_0
    invoke-virtual {v1}, Landroidx/media3/common/util/s0;->a()I

    .line 117
    move-result v2

    .line 118
    iget-object v3, v0, Landroidx/media3/extractor/flv/TagPayloadReader;->a:Landroidx/media3/extractor/a1;

    .line 120
    invoke-interface {v3, v1, v2}, Landroidx/media3/extractor/a1;->b(Landroidx/media3/common/util/s0;I)V

    .line 123
    iget-object v12, v0, Landroidx/media3/extractor/flv/TagPayloadReader;->a:Landroidx/media3/extractor/a1;

    .line 125
    const/16 v17, 0x0

    .line 127
    const/16 v18, 0x0

    .line 129
    const/4 v15, 0x1

    .line 130
    move-wide/from16 v13, p2

    .line 132
    move/from16 v16, v2

    .line 134
    invoke-interface/range {v12 .. v18}, Landroidx/media3/extractor/a1;->g(JIIILandroidx/media3/extractor/a1$a;)V

    .line 137
    return v4
.end method

.method public d()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method
