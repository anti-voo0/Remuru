.class public final Landroidx/media3/extractor/ts/o;
.super Ljava/lang/Object;
.source "H263Reader.java"

# interfaces
.implements Landroidx/media3/extractor/ts/m;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/extractor/ts/o$a;,
        Landroidx/media3/extractor/ts/o$b;
    }
.end annotation


# static fields
.field private static final m:Ljava/lang/String;

.field private static final n:I = 0xb0

.field private static final o:I = 0xb2

.field private static final p:I = 0xb3

.field private static final q:I = 0xb5

.field private static final r:I = 0xb6

.field private static final s:I = 0x1f

.field private static final t:I = -0x1

.field private static final u:[F

.field private static final v:I


# instance fields
.field private final a:Landroidx/media3/extractor/ts/p0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final b:Ljava/lang/String;

.field private final c:Landroidx/media3/common/util/s0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final d:[Z

.field private final e:Landroidx/media3/extractor/ts/o$a;

.field private final f:Landroidx/media3/extractor/ts/w;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private g:Landroidx/media3/extractor/ts/o$b;

.field private h:J

.field private i:Ljava/lang/String;

.field private j:Landroidx/media3/extractor/a1;

.field private k:Z

.field private l:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "H263Reader"

    sput-object v0, Landroidx/media3/extractor/ts/o;->m:Ljava/lang/String;

    .line 1
    const/4 v0, 0x7

    .line 2
    new-array v0, v0, [F

    .line 4
    fill-array-data v0, :array_0

    .line 7
    sput-object v0, Landroidx/media3/extractor/ts/o;->u:[F

    .line 9
    return-void

    .line 4
    nop

    :array_0
    .array-data 4
        0x3f800000    # 1.0f
        0x3f800000    # 1.0f
        0x3f8ba2e9
        0x3f68ba2f
        0x3fba2e8c
        0x3f9b26ca
        0x3f800000    # 1.0f
    .end array-data
.end method

.method constructor <init>(Landroidx/media3/extractor/ts/p0;Ljava/lang/String;)V
    .locals 3
    .param p1    # Landroidx/media3/extractor/ts/p0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/media3/extractor/ts/o;->a:Landroidx/media3/extractor/ts/p0;

    .line 4
    iput-object p2, p0, Landroidx/media3/extractor/ts/o;->b:Ljava/lang/String;

    const/4 p2, 0x4

    .line 5
    new-array p2, p2, [Z

    iput-object p2, p0, Landroidx/media3/extractor/ts/o;->d:[Z

    .line 6
    new-instance p2, Landroidx/media3/extractor/ts/o$a;

    const/16 v0, 0x80

    invoke-direct {p2, v0}, Landroidx/media3/extractor/ts/o$a;-><init>(I)V

    iput-object p2, p0, Landroidx/media3/extractor/ts/o;->e:Landroidx/media3/extractor/ts/o$a;

    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 7
    iput-wide v1, p0, Landroidx/media3/extractor/ts/o;->l:J

    if-eqz p1, :cond_0

    .line 8
    new-instance p1, Landroidx/media3/extractor/ts/w;

    const/16 p2, 0xb2

    invoke-direct {p1, p2, v0}, Landroidx/media3/extractor/ts/w;-><init>(II)V

    iput-object p1, p0, Landroidx/media3/extractor/ts/o;->f:Landroidx/media3/extractor/ts/w;

    .line 9
    new-instance p1, Landroidx/media3/common/util/s0;

    invoke-direct {p1}, Landroidx/media3/common/util/s0;-><init>()V

    iput-object p1, p0, Landroidx/media3/extractor/ts/o;->c:Landroidx/media3/common/util/s0;

    return-void

    :cond_0
    const/4 p1, 0x0

    .line 10
    iput-object p1, p0, Landroidx/media3/extractor/ts/o;->f:Landroidx/media3/extractor/ts/w;

    .line 11
    iput-object p1, p0, Landroidx/media3/extractor/ts/o;->c:Landroidx/media3/common/util/s0;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0, p1}, Landroidx/media3/extractor/ts/o;-><init>(Landroidx/media3/extractor/ts/p0;Ljava/lang/String;)V

    return-void
.end method

.method private static f(Landroidx/media3/extractor/ts/o$a;ILjava/lang/String;Ljava/lang/String;)Landroidx/media3/common/m0;
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/ts/o$a;->e:[B

    .line 3
    iget p0, p0, Landroidx/media3/extractor/ts/o$a;->c:I

    .line 5
    invoke-static {v0, p0}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 8
    move-result-object p0

    .line 9
    new-instance v0, Landroidx/media3/common/util/r0;

    .line 11
    array-length v1, p0

    .line 12
    invoke-direct {v0, p0, v1}, Landroidx/media3/common/util/r0;-><init>([BI)V

    .line 15
    invoke-virtual {v0, p1}, Landroidx/media3/common/util/r0;->t(I)V

    .line 18
    const/4 p1, 0x4

    .line 19
    invoke-virtual {v0, p1}, Landroidx/media3/common/util/r0;->t(I)V

    .line 22
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->r()V

    .line 25
    const/16 v1, 0x8

    .line 27
    invoke-virtual {v0, v1}, Landroidx/media3/common/util/r0;->s(I)V

    .line 30
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->g()Z

    .line 33
    move-result v2

    .line 34
    const/4 v3, 0x3

    .line 35
    if-eqz v2, :cond_0

    .line 37
    invoke-virtual {v0, p1}, Landroidx/media3/common/util/r0;->s(I)V

    .line 40
    invoke-virtual {v0, v3}, Landroidx/media3/common/util/r0;->s(I)V

    .line 43
    :cond_0
    invoke-virtual {v0, p1}, Landroidx/media3/common/util/r0;->h(I)I

    .line 46
    move-result p1

    .line 47
    const/high16 v2, 0x3f800000    # 1.0f

    .line 49
    const-string v4, "Invalid aspect ratio"

    .line 51
    const-string v5, "H263Reader"

    .line 53
    const/16 v6, 0xf

    .line 55
    if-ne p1, v6, :cond_2

    .line 57
    invoke-virtual {v0, v1}, Landroidx/media3/common/util/r0;->h(I)I

    .line 60
    move-result p1

    .line 61
    invoke-virtual {v0, v1}, Landroidx/media3/common/util/r0;->h(I)I

    .line 64
    move-result v1

    .line 65
    if-nez v1, :cond_1

    .line 67
    invoke-static {v5, v4}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 70
    goto :goto_0

    .line 71
    :cond_1
    int-to-float p1, p1

    .line 72
    int-to-float v1, v1

    .line 73
    div-float v2, p1, v1

    .line 75
    goto :goto_0

    .line 76
    :cond_2
    sget-object v1, Landroidx/media3/extractor/ts/o;->u:[F

    .line 78
    array-length v7, v1

    .line 79
    if-ge p1, v7, :cond_3

    .line 81
    aget v2, v1, p1

    .line 83
    goto :goto_0

    .line 84
    :cond_3
    invoke-static {v5, v4}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 87
    :goto_0
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->g()Z

    .line 90
    move-result p1

    .line 91
    const/4 v1, 0x2

    .line 92
    if-eqz p1, :cond_4

    .line 94
    invoke-virtual {v0, v1}, Landroidx/media3/common/util/r0;->s(I)V

    .line 97
    const/4 p1, 0x1

    .line 98
    invoke-virtual {v0, p1}, Landroidx/media3/common/util/r0;->s(I)V

    .line 101
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->g()Z

    .line 104
    move-result p1

    .line 105
    if-eqz p1, :cond_4

    .line 107
    invoke-virtual {v0, v6}, Landroidx/media3/common/util/r0;->s(I)V

    .line 110
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->r()V

    .line 113
    invoke-virtual {v0, v6}, Landroidx/media3/common/util/r0;->s(I)V

    .line 116
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->r()V

    .line 119
    invoke-virtual {v0, v6}, Landroidx/media3/common/util/r0;->s(I)V

    .line 122
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->r()V

    .line 125
    invoke-virtual {v0, v3}, Landroidx/media3/common/util/r0;->s(I)V

    .line 128
    const/16 p1, 0xb

    .line 130
    invoke-virtual {v0, p1}, Landroidx/media3/common/util/r0;->s(I)V

    .line 133
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->r()V

    .line 136
    invoke-virtual {v0, v6}, Landroidx/media3/common/util/r0;->s(I)V

    .line 139
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->r()V

    .line 142
    :cond_4
    invoke-virtual {v0, v1}, Landroidx/media3/common/util/r0;->h(I)I

    .line 145
    move-result p1

    .line 146
    if-eqz p1, :cond_5

    .line 148
    const-string p1, "Unhandled video object layer shape"

    .line 150
    invoke-static {v5, p1}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 153
    :cond_5
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->r()V

    .line 156
    const/16 p1, 0x10

    .line 158
    invoke-virtual {v0, p1}, Landroidx/media3/common/util/r0;->h(I)I

    .line 161
    move-result p1

    .line 162
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->r()V

    .line 165
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->g()Z

    .line 168
    move-result v1

    .line 169
    if-eqz v1, :cond_8

    .line 171
    if-nez p1, :cond_6

    .line 173
    const-string p1, "Invalid vop_increment_time_resolution"

    .line 175
    invoke-static {v5, p1}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 178
    goto :goto_2

    .line 179
    :cond_6
    add-int/lit8 p1, p1, -0x1

    .line 181
    const/4 v1, 0x0

    .line 182
    :goto_1
    if-lez p1, :cond_7

    .line 184
    add-int/lit8 v1, v1, 0x1

    .line 186
    shr-int/lit8 p1, p1, 0x1

    .line 188
    goto :goto_1

    .line 189
    :cond_7
    invoke-virtual {v0, v1}, Landroidx/media3/common/util/r0;->s(I)V

    .line 192
    :cond_8
    :goto_2
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->r()V

    .line 195
    const/16 p1, 0xd

    .line 197
    invoke-virtual {v0, p1}, Landroidx/media3/common/util/r0;->h(I)I

    .line 200
    move-result v1

    .line 201
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->r()V

    .line 204
    invoke-virtual {v0, p1}, Landroidx/media3/common/util/r0;->h(I)I

    .line 207
    move-result p1

    .line 208
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->r()V

    .line 211
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->r()V

    .line 214
    new-instance v0, Landroidx/media3/common/m0$b;

    .line 216
    invoke-direct {v0}, Landroidx/media3/common/m0$b;-><init>()V

    .line 219
    invoke-virtual {v0, p2}, Landroidx/media3/common/m0$b;->k0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 222
    invoke-virtual {v0, p3}, Landroidx/media3/common/m0$b;->X(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 225
    const-string p2, "video/mp4v-es"

    .line 227
    invoke-virtual {v0, p2}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 230
    invoke-virtual {v0, v1}, Landroidx/media3/common/m0$b;->H0(I)Landroidx/media3/common/m0$b;

    .line 233
    invoke-virtual {v0, p1}, Landroidx/media3/common/m0$b;->i0(I)Landroidx/media3/common/m0$b;

    .line 236
    invoke-virtual {v0, v2}, Landroidx/media3/common/m0$b;->v0(F)Landroidx/media3/common/m0$b;

    .line 239
    invoke-static {p0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 242
    move-result-object p0

    .line 243
    invoke-virtual {v0, p0}, Landroidx/media3/common/m0$b;->l0(Ljava/util/List;)Landroidx/media3/common/m0$b;

    .line 246
    invoke-virtual {v0}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 249
    move-result-object p0

    .line 250
    return-object p0
.end method


# virtual methods
.method public a(Landroidx/media3/common/util/s0;)V
    .locals 14

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/ts/o;->g:Landroidx/media3/extractor/ts/o$b;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    iget-object v0, p0, Landroidx/media3/extractor/ts/o;->j:Landroidx/media3/extractor/a1;

    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->g()I

    .line 14
    move-result v0

    .line 15
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->j()I

    .line 18
    move-result v1

    .line 19
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->f()[B

    .line 22
    move-result-object v2

    .line 23
    iget-wide v3, p0, Landroidx/media3/extractor/ts/o;->h:J

    .line 25
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->a()I

    .line 28
    move-result v5

    .line 29
    int-to-long v5, v5

    .line 30
    add-long/2addr v3, v5

    .line 31
    iput-wide v3, p0, Landroidx/media3/extractor/ts/o;->h:J

    .line 33
    iget-object v3, p0, Landroidx/media3/extractor/ts/o;->j:Landroidx/media3/extractor/a1;

    .line 35
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->a()I

    .line 38
    move-result v4

    .line 39
    invoke-interface {v3, p1, v4}, Landroidx/media3/extractor/a1;->b(Landroidx/media3/common/util/s0;I)V

    .line 42
    :goto_0
    iget-object v3, p0, Landroidx/media3/extractor/ts/o;->d:[Z

    .line 44
    invoke-static {v2, v0, v1, v3}, Landroidx/media3/container/h;->f([BII[Z)I

    .line 47
    move-result v3

    .line 48
    if-ne v3, v1, :cond_2

    .line 50
    iget-boolean p1, p0, Landroidx/media3/extractor/ts/o;->k:Z

    .line 52
    if-nez p1, :cond_0

    .line 54
    iget-object p1, p0, Landroidx/media3/extractor/ts/o;->e:Landroidx/media3/extractor/ts/o$a;

    .line 56
    invoke-virtual {p1, v2, v0, v1}, Landroidx/media3/extractor/ts/o$a;->a([BII)V

    .line 59
    :cond_0
    iget-object p1, p0, Landroidx/media3/extractor/ts/o;->g:Landroidx/media3/extractor/ts/o$b;

    .line 61
    invoke-virtual {p1, v2, v0, v1}, Landroidx/media3/extractor/ts/o$b;->a([BII)V

    .line 64
    iget-object p1, p0, Landroidx/media3/extractor/ts/o;->f:Landroidx/media3/extractor/ts/w;

    .line 66
    if-eqz p1, :cond_1

    .line 68
    invoke-virtual {p1, v2, v0, v1}, Landroidx/media3/extractor/ts/w;->a([BII)V

    .line 71
    :cond_1
    return-void

    .line 72
    :cond_2
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->f()[B

    .line 75
    move-result-object v4

    .line 76
    add-int/lit8 v5, v3, 0x3

    .line 78
    aget-byte v4, v4, v5

    .line 80
    and-int/lit16 v4, v4, 0xff

    .line 82
    sub-int v6, v3, v0

    .line 84
    iget-boolean v7, p0, Landroidx/media3/extractor/ts/o;->k:Z

    .line 86
    const/4 v8, 0x1

    .line 87
    const/4 v9, 0x0

    .line 88
    if-nez v7, :cond_5

    .line 90
    if-lez v6, :cond_3

    .line 92
    iget-object v7, p0, Landroidx/media3/extractor/ts/o;->e:Landroidx/media3/extractor/ts/o$a;

    .line 94
    invoke-virtual {v7, v2, v0, v3}, Landroidx/media3/extractor/ts/o$a;->a([BII)V

    .line 97
    :cond_3
    if-gez v6, :cond_4

    .line 99
    neg-int v7, v6

    .line 100
    goto :goto_1

    .line 101
    :cond_4
    move v7, v9

    .line 102
    :goto_1
    iget-object v10, p0, Landroidx/media3/extractor/ts/o;->e:Landroidx/media3/extractor/ts/o$a;

    .line 104
    invoke-virtual {v10, v4, v7}, Landroidx/media3/extractor/ts/o$a;->b(II)Z

    .line 107
    move-result v7

    .line 108
    if-eqz v7, :cond_5

    .line 110
    iget-object v7, p0, Landroidx/media3/extractor/ts/o;->j:Landroidx/media3/extractor/a1;

    .line 112
    iget-object v10, p0, Landroidx/media3/extractor/ts/o;->e:Landroidx/media3/extractor/ts/o$a;

    .line 114
    iget v11, v10, Landroidx/media3/extractor/ts/o$a;->d:I

    .line 116
    iget-object v12, p0, Landroidx/media3/extractor/ts/o;->i:Ljava/lang/String;

    .line 118
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 121
    iget-object v13, p0, Landroidx/media3/extractor/ts/o;->b:Ljava/lang/String;

    .line 123
    invoke-static {v10, v11, v12, v13}, Landroidx/media3/extractor/ts/o;->f(Landroidx/media3/extractor/ts/o$a;ILjava/lang/String;Ljava/lang/String;)Landroidx/media3/common/m0;

    .line 126
    move-result-object v10

    .line 127
    invoke-interface {v7, v10}, Landroidx/media3/extractor/a1;->e(Landroidx/media3/common/m0;)V

    .line 130
    iput-boolean v8, p0, Landroidx/media3/extractor/ts/o;->k:Z

    .line 132
    :cond_5
    iget-object v7, p0, Landroidx/media3/extractor/ts/o;->g:Landroidx/media3/extractor/ts/o$b;

    .line 134
    invoke-virtual {v7, v2, v0, v3}, Landroidx/media3/extractor/ts/o$b;->a([BII)V

    .line 137
    iget-object v7, p0, Landroidx/media3/extractor/ts/o;->f:Landroidx/media3/extractor/ts/w;

    .line 139
    if-eqz v7, :cond_8

    .line 141
    if-lez v6, :cond_6

    .line 143
    invoke-virtual {v7, v2, v0, v3}, Landroidx/media3/extractor/ts/w;->a([BII)V

    .line 146
    goto :goto_2

    .line 147
    :cond_6
    neg-int v9, v6

    .line 148
    :goto_2
    iget-object v0, p0, Landroidx/media3/extractor/ts/o;->f:Landroidx/media3/extractor/ts/w;

    .line 150
    invoke-virtual {v0, v9}, Landroidx/media3/extractor/ts/w;->b(I)Z

    .line 153
    move-result v0

    .line 154
    if-eqz v0, :cond_7

    .line 156
    iget-object v0, p0, Landroidx/media3/extractor/ts/o;->f:Landroidx/media3/extractor/ts/w;

    .line 158
    iget-object v6, v0, Landroidx/media3/extractor/ts/w;->d:[B

    .line 160
    iget v0, v0, Landroidx/media3/extractor/ts/w;->e:I

    .line 162
    invoke-static {v6, v0}, Landroidx/media3/container/h;->P([BI)I

    .line 165
    move-result v0

    .line 166
    iget-object v6, p0, Landroidx/media3/extractor/ts/o;->c:Landroidx/media3/common/util/s0;

    .line 168
    invoke-static {v6}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 171
    iget-object v7, p0, Landroidx/media3/extractor/ts/o;->f:Landroidx/media3/extractor/ts/w;

    .line 173
    iget-object v7, v7, Landroidx/media3/extractor/ts/w;->d:[B

    .line 175
    invoke-virtual {v6, v7, v0}, Landroidx/media3/common/util/s0;->h0([BI)V

    .line 178
    iget-object v0, p0, Landroidx/media3/extractor/ts/o;->a:Landroidx/media3/extractor/ts/p0;

    .line 180
    iget-wide v6, p0, Landroidx/media3/extractor/ts/o;->l:J

    .line 182
    iget-object v9, p0, Landroidx/media3/extractor/ts/o;->c:Landroidx/media3/common/util/s0;

    .line 184
    invoke-virtual {v0, v6, v7, v9}, Landroidx/media3/extractor/ts/p0;->b(JLandroidx/media3/common/util/s0;)V

    .line 187
    :cond_7
    const/16 v0, 0xb2

    .line 189
    if-ne v4, v0, :cond_8

    .line 191
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->f()[B

    .line 194
    move-result-object v0

    .line 195
    add-int/lit8 v6, v3, 0x2

    .line 197
    aget-byte v0, v0, v6

    .line 199
    if-ne v0, v8, :cond_8

    .line 201
    iget-object v0, p0, Landroidx/media3/extractor/ts/o;->f:Landroidx/media3/extractor/ts/w;

    .line 203
    invoke-virtual {v0, v4}, Landroidx/media3/extractor/ts/w;->e(I)V

    .line 206
    :cond_8
    sub-int v0, v1, v3

    .line 208
    iget-wide v6, p0, Landroidx/media3/extractor/ts/o;->h:J

    .line 210
    int-to-long v8, v0

    .line 211
    sub-long/2addr v6, v8

    .line 212
    iget-object v3, p0, Landroidx/media3/extractor/ts/o;->g:Landroidx/media3/extractor/ts/o$b;

    .line 214
    iget-boolean v8, p0, Landroidx/media3/extractor/ts/o;->k:Z

    .line 216
    invoke-virtual {v3, v6, v7, v0, v8}, Landroidx/media3/extractor/ts/o$b;->b(JIZ)V

    .line 219
    iget-object v0, p0, Landroidx/media3/extractor/ts/o;->g:Landroidx/media3/extractor/ts/o$b;

    .line 221
    iget-wide v6, p0, Landroidx/media3/extractor/ts/o;->l:J

    .line 223
    invoke-virtual {v0, v4, v6, v7}, Landroidx/media3/extractor/ts/o$b;->c(IJ)V

    .line 226
    move v0, v5

    .line 227
    goto/16 :goto_0
.end method

.method public b()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/ts/o;->d:[Z

    .line 3
    invoke-static {v0}, Landroidx/media3/container/h;->c([Z)V

    .line 6
    iget-object v0, p0, Landroidx/media3/extractor/ts/o;->e:Landroidx/media3/extractor/ts/o$a;

    .line 8
    invoke-virtual {v0}, Landroidx/media3/extractor/ts/o$a;->c()V

    .line 11
    iget-object v0, p0, Landroidx/media3/extractor/ts/o;->g:Landroidx/media3/extractor/ts/o$b;

    .line 13
    if-eqz v0, :cond_0

    .line 15
    invoke-virtual {v0}, Landroidx/media3/extractor/ts/o$b;->d()V

    .line 18
    :cond_0
    iget-object v0, p0, Landroidx/media3/extractor/ts/o;->f:Landroidx/media3/extractor/ts/w;

    .line 20
    if-eqz v0, :cond_1

    .line 22
    invoke-virtual {v0}, Landroidx/media3/extractor/ts/w;->d()V

    .line 25
    :cond_1
    const-wide/16 v0, 0x0

    .line 27
    iput-wide v0, p0, Landroidx/media3/extractor/ts/o;->h:J

    .line 29
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 34
    iput-wide v0, p0, Landroidx/media3/extractor/ts/o;->l:J

    .line 36
    return-void
.end method

.method public c(Landroidx/media3/extractor/u;Landroidx/media3/extractor/ts/m0$e;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p2}, Landroidx/media3/extractor/ts/m0$e;->a()V

    .line 4
    invoke-virtual {p2}, Landroidx/media3/extractor/ts/m0$e;->b()Ljava/lang/String;

    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Landroidx/media3/extractor/ts/o;->i:Ljava/lang/String;

    .line 10
    invoke-virtual {p2}, Landroidx/media3/extractor/ts/m0$e;->c()I

    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x2

    .line 15
    invoke-interface {p1, v0, v1}, Landroidx/media3/extractor/u;->b(II)Landroidx/media3/extractor/a1;

    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Landroidx/media3/extractor/ts/o;->j:Landroidx/media3/extractor/a1;

    .line 21
    new-instance v1, Landroidx/media3/extractor/ts/o$b;

    .line 23
    invoke-direct {v1, v0}, Landroidx/media3/extractor/ts/o$b;-><init>(Landroidx/media3/extractor/a1;)V

    .line 26
    iput-object v1, p0, Landroidx/media3/extractor/ts/o;->g:Landroidx/media3/extractor/ts/o$b;

    .line 28
    iget-object v0, p0, Landroidx/media3/extractor/ts/o;->a:Landroidx/media3/extractor/ts/p0;

    .line 30
    if-eqz v0, :cond_0

    .line 32
    invoke-virtual {v0, p1, p2}, Landroidx/media3/extractor/ts/p0;->c(Landroidx/media3/extractor/u;Landroidx/media3/extractor/ts/m0$e;)V

    .line 35
    :cond_0
    return-void
.end method

.method public d(JI)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/extractor/ts/o;->l:J

    .line 3
    return-void
.end method

.method public e(Z)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/ts/o;->g:Landroidx/media3/extractor/ts/o$b;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    if-eqz p1, :cond_0

    .line 8
    iget-object p1, p0, Landroidx/media3/extractor/ts/o;->g:Landroidx/media3/extractor/ts/o$b;

    .line 10
    iget-wide v0, p0, Landroidx/media3/extractor/ts/o;->h:J

    .line 12
    const/4 v2, 0x0

    .line 13
    iget-boolean v3, p0, Landroidx/media3/extractor/ts/o;->k:Z

    .line 15
    invoke-virtual {p1, v0, v1, v2, v3}, Landroidx/media3/extractor/ts/o$b;->b(JIZ)V

    .line 18
    iget-object p1, p0, Landroidx/media3/extractor/ts/o;->g:Landroidx/media3/extractor/ts/o$b;

    .line 20
    invoke-virtual {p1}, Landroidx/media3/extractor/ts/o$b;->d()V

    .line 23
    :cond_0
    return-void
.end method
