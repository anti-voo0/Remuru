.class final Landroidx/media3/extractor/text/ttml/b;
.super Ljava/lang/Object;
.source "TextEmphasis.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/extractor/text/ttml/b$a;
    }
.end annotation


# static fields
.field public static final d:I = -0x1

.field public static final e:I = -0x2

.field private static final f:Ljava/util/regex/Pattern;

.field private static final g:Lcom/google/common/collect/y6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/y6<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private static final h:Lcom/google/common/collect/y6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/y6<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private static final i:Lcom/google/common/collect/y6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/y6<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private static final j:Lcom/google/common/collect/y6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/y6<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final a:I

.field public final b:I

.field public final c:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    const-string v0, "\\s+"

    .line 3
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Landroidx/media3/extractor/text/ttml/b;->f:Ljava/util/regex/Pattern;

    .line 9
    const-string v0, "auto"

    .line 11
    const-string v1, "none"

    .line 13
    invoke-static {v0, v1}, Lcom/google/common/collect/y6;->O(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/y6;

    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Landroidx/media3/extractor/text/ttml/b;->g:Lcom/google/common/collect/y6;

    .line 19
    const-string v0, "sesame"

    .line 21
    const-string v1, "circle"

    .line 23
    const-string v2, "dot"

    .line 25
    invoke-static {v2, v0, v1}, Lcom/google/common/collect/y6;->Q(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/y6;

    .line 28
    move-result-object v0

    .line 29
    sput-object v0, Landroidx/media3/extractor/text/ttml/b;->h:Lcom/google/common/collect/y6;

    .line 31
    const-string v0, "filled"

    .line 33
    const-string v1, "open"

    .line 35
    invoke-static {v0, v1}, Lcom/google/common/collect/y6;->O(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/y6;

    .line 38
    move-result-object v0

    .line 39
    sput-object v0, Landroidx/media3/extractor/text/ttml/b;->i:Lcom/google/common/collect/y6;

    .line 41
    const-string v0, "before"

    .line 43
    const-string v1, "outside"

    .line 45
    const-string v2, "after"

    .line 47
    invoke-static {v2, v0, v1}, Lcom/google/common/collect/y6;->Q(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/y6;

    .line 50
    move-result-object v0

    .line 51
    sput-object v0, Landroidx/media3/extractor/text/ttml/b;->j:Lcom/google/common/collect/y6;

    .line 53
    return-void
.end method

.method private constructor <init>(III)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/media3/extractor/text/ttml/b;->a:I

    .line 6
    iput p2, p0, Landroidx/media3/extractor/text/ttml/b;->b:I

    .line 8
    iput p3, p0, Landroidx/media3/extractor/text/ttml/b;->c:I

    .line 10
    return-void
.end method

.method public static a(Ljava/lang/String;)Landroidx/media3/extractor/text/ttml/b;
    .locals 2
    .param p0    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 4
    return-object v0

    .line 5
    :cond_0
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 8
    move-result-object p0

    .line 9
    invoke-static {p0}, Lcom/google/common/base/c;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_1

    .line 19
    return-object v0

    .line 20
    :cond_1
    sget-object v0, Landroidx/media3/extractor/text/ttml/b;->f:Ljava/util/regex/Pattern;

    .line 22
    invoke-static {p0, v0}, Landroid/text/TextUtils;->split(Ljava/lang/String;Ljava/util/regex/Pattern;)[Ljava/lang/String;

    .line 25
    move-result-object p0

    .line 26
    invoke-static {p0}, Lcom/google/common/collect/y6;->F([Ljava/lang/Object;)Lcom/google/common/collect/y6;

    .line 29
    move-result-object p0

    .line 30
    invoke-static {p0}, Landroidx/media3/extractor/text/ttml/b;->b(Lcom/google/common/collect/y6;)Landroidx/media3/extractor/text/ttml/b;

    .line 33
    move-result-object p0

    .line 34
    return-object p0
.end method

.method private static b(Lcom/google/common/collect/y6;)Landroidx/media3/extractor/text/ttml/b;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/common/collect/y6<",
            "Ljava/lang/String;",
            ">;)",
            "Landroidx/media3/extractor/text/ttml/b;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/extractor/text/ttml/b;->j:Lcom/google/common/collect/y6;

    .line 3
    invoke-static {v0, p0}, Lcom/google/common/collect/y9;->n(Ljava/util/Set;Ljava/util/Set;)Lcom/google/common/collect/y9$m;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 10
    move-result-object v0

    .line 11
    const-string v1, "outside"

    .line 13
    invoke-static {v0, v1}, Lcom/google/common/collect/o7;->I(Ljava/util/Iterator;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Ljava/lang/String;

    .line 19
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 22
    move-result v2

    .line 23
    const v3, -0x5305c081

    .line 26
    const/4 v4, -0x1

    .line 27
    const/4 v5, 0x2

    .line 28
    const/4 v6, 0x0

    .line 29
    const/4 v7, 0x1

    .line 30
    if-eq v2, v3, :cond_2

    .line 32
    const v3, -0x41ecca5b

    .line 35
    if-eq v2, v3, :cond_1

    .line 37
    const v1, 0x58705dc

    .line 40
    if-eq v2, v1, :cond_0

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    const-string v1, "after"

    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_3

    .line 51
    move v0, v6

    .line 52
    goto :goto_1

    .line 53
    :cond_1
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 56
    move-result v0

    .line 57
    if-eqz v0, :cond_3

    .line 59
    move v0, v7

    .line 60
    goto :goto_1

    .line 61
    :cond_2
    const-string v1, "before"

    .line 63
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 66
    move-result v0

    .line 67
    if-eqz v0, :cond_3

    .line 69
    move v0, v5

    .line 70
    goto :goto_1

    .line 71
    :cond_3
    :goto_0
    move v0, v4

    .line 72
    :goto_1
    if-eqz v0, :cond_5

    .line 74
    if-eq v0, v7, :cond_4

    .line 76
    move v0, v7

    .line 77
    goto :goto_2

    .line 78
    :cond_4
    const/4 v0, -0x2

    .line 79
    goto :goto_2

    .line 80
    :cond_5
    move v0, v5

    .line 81
    :goto_2
    sget-object v1, Landroidx/media3/extractor/text/ttml/b;->g:Lcom/google/common/collect/y6;

    .line 83
    invoke-static {v1, p0}, Lcom/google/common/collect/y9;->n(Ljava/util/Set;Ljava/util/Set;)Lcom/google/common/collect/y9$m;

    .line 86
    move-result-object v1

    .line 87
    invoke-interface {v1}, Ljava/util/Set;->isEmpty()Z

    .line 90
    move-result v2

    .line 91
    if-nez v2, :cond_9

    .line 93
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 96
    move-result-object p0

    .line 97
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 100
    move-result-object p0

    .line 101
    check-cast p0, Ljava/lang/String;

    .line 103
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 106
    move-result v1

    .line 107
    const v2, 0x2dddaf

    .line 110
    if-eq v1, v2, :cond_7

    .line 112
    const v2, 0x33af38

    .line 115
    if-eq v1, v2, :cond_6

    .line 117
    goto :goto_3

    .line 118
    :cond_6
    const-string v1, "none"

    .line 120
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 123
    move-result p0

    .line 124
    if-eqz p0, :cond_8

    .line 126
    move v4, v6

    .line 127
    goto :goto_3

    .line 128
    :cond_7
    const-string v1, "auto"

    .line 130
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 133
    move-result p0

    .line 134
    :cond_8
    :goto_3
    new-instance p0, Landroidx/media3/extractor/text/ttml/b;

    .line 136
    invoke-direct {p0, v4, v6, v0}, Landroidx/media3/extractor/text/ttml/b;-><init>(III)V

    .line 139
    return-object p0

    .line 140
    :cond_9
    sget-object v1, Landroidx/media3/extractor/text/ttml/b;->i:Lcom/google/common/collect/y6;

    .line 142
    invoke-static {v1, p0}, Lcom/google/common/collect/y9;->n(Ljava/util/Set;Ljava/util/Set;)Lcom/google/common/collect/y9$m;

    .line 145
    move-result-object v1

    .line 146
    sget-object v2, Landroidx/media3/extractor/text/ttml/b;->h:Lcom/google/common/collect/y6;

    .line 148
    invoke-static {v2, p0}, Lcom/google/common/collect/y9;->n(Ljava/util/Set;Ljava/util/Set;)Lcom/google/common/collect/y9$m;

    .line 151
    move-result-object p0

    .line 152
    invoke-interface {v1}, Ljava/util/Set;->isEmpty()Z

    .line 155
    move-result v2

    .line 156
    if-eqz v2, :cond_a

    .line 158
    invoke-interface {p0}, Ljava/util/Set;->isEmpty()Z

    .line 161
    move-result v2

    .line 162
    if-eqz v2, :cond_a

    .line 164
    new-instance p0, Landroidx/media3/extractor/text/ttml/b;

    .line 166
    invoke-direct {p0, v4, v6, v0}, Landroidx/media3/extractor/text/ttml/b;-><init>(III)V

    .line 169
    return-object p0

    .line 170
    :cond_a
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 173
    move-result-object v1

    .line 174
    const-string v2, "filled"

    .line 176
    invoke-static {v1, v2}, Lcom/google/common/collect/o7;->I(Ljava/util/Iterator;Ljava/lang/Object;)Ljava/lang/Object;

    .line 179
    move-result-object v1

    .line 180
    check-cast v1, Ljava/lang/String;

    .line 182
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 185
    move-result v3

    .line 186
    const v8, -0x4bf7529e

    .line 189
    if-eq v3, v8, :cond_c

    .line 191
    const v2, 0x34264a

    .line 194
    if-eq v3, v2, :cond_b

    .line 196
    goto :goto_4

    .line 197
    :cond_b
    const-string v2, "open"

    .line 199
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 202
    move-result v1

    .line 203
    if-eqz v1, :cond_d

    .line 205
    move v1, v5

    .line 206
    goto :goto_5

    .line 207
    :cond_c
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 210
    move-result v1

    .line 211
    :cond_d
    :goto_4
    move v1, v7

    .line 212
    :goto_5
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 215
    move-result-object p0

    .line 216
    const-string v2, "circle"

    .line 218
    invoke-static {p0, v2}, Lcom/google/common/collect/o7;->I(Ljava/util/Iterator;Ljava/lang/Object;)Ljava/lang/Object;

    .line 221
    move-result-object p0

    .line 222
    check-cast p0, Ljava/lang/String;

    .line 224
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 227
    move-result v3

    .line 228
    const v8, -0x51134330

    .line 231
    if-eq v3, v8, :cond_10

    .line 233
    const v2, -0x35fdaa48    # -2135406.0f

    .line 236
    if-eq v3, v2, :cond_f

    .line 238
    const v2, 0x18549

    .line 241
    if-eq v3, v2, :cond_e

    .line 243
    goto :goto_6

    .line 244
    :cond_e
    const-string v2, "dot"

    .line 246
    invoke-virtual {p0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 249
    move-result p0

    .line 250
    if-eqz p0, :cond_11

    .line 252
    move v4, v6

    .line 253
    goto :goto_6

    .line 254
    :cond_f
    const-string v2, "sesame"

    .line 256
    invoke-virtual {p0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 259
    move-result p0

    .line 260
    if-eqz p0, :cond_11

    .line 262
    move v4, v7

    .line 263
    goto :goto_6

    .line 264
    :cond_10
    invoke-virtual {p0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 267
    move-result p0

    .line 268
    if-eqz p0, :cond_11

    .line 270
    move v4, v5

    .line 271
    :cond_11
    :goto_6
    if-eqz v4, :cond_13

    .line 273
    if-eq v4, v7, :cond_12

    .line 275
    move v5, v7

    .line 276
    goto :goto_7

    .line 277
    :cond_12
    const/4 v5, 0x3

    .line 278
    :cond_13
    :goto_7
    new-instance p0, Landroidx/media3/extractor/text/ttml/b;

    .line 280
    invoke-direct {p0, v5, v1, v0}, Landroidx/media3/extractor/text/ttml/b;-><init>(III)V

    .line 283
    return-object p0
.end method
