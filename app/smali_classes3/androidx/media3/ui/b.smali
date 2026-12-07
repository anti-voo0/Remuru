.class final Landroidx/media3/ui/b;
.super Ljava/lang/Object;
.source "BidiUtils.java"


# static fields
.field private static final a:Lcom/google/common/base/o0;

.field private static final b:Lcom/google/common/base/o0;

.field private static final c:Lcom/google/common/base/a0;

.field private static final d:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    const-string v0, "BidiUtils"

    sput-object v0, Landroidx/media3/ui/b;->d:Ljava/lang/String;

    .line 1
    const-string v0, "\n"

    .line 3
    invoke-static {v0}, Lcom/google/common/base/o0;->j(Ljava/lang/String;)Lcom/google/common/base/o0;

    .line 6
    move-result-object v1

    .line 7
    sput-object v1, Landroidx/media3/ui/b;->a:Lcom/google/common/base/o0;

    .line 9
    const-string v1, "\r\n"

    .line 11
    invoke-static {v1}, Lcom/google/common/base/o0;->j(Ljava/lang/String;)Lcom/google/common/base/o0;

    .line 14
    move-result-object v1

    .line 15
    sput-object v1, Landroidx/media3/ui/b;->b:Lcom/google/common/base/o0;

    .line 17
    invoke-static {v0}, Lcom/google/common/base/a0;->p(Ljava/lang/String;)Lcom/google/common/base/a0;

    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Landroidx/media3/ui/b;->c:Lcom/google/common/base/a0;

    .line 23
    return-void
.end method

.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method static a(Ljava/lang/CharSequence;)Z
    .locals 7
    .param p0    # Ljava/lang/CharSequence;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation runtime Lxc/e;
        expression = {
            "#1"
        }
        result = true
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 8
    move-result v1

    .line 9
    move v2, v0

    .line 10
    :goto_0
    if-ge v2, v1, :cond_3

    .line 12
    invoke-static {p0, v2}, Ljava/lang/Character;->codePointAt(Ljava/lang/CharSequence;I)I

    .line 15
    move-result v3

    .line 16
    invoke-static {v3}, Ljava/lang/Character;->getDirectionality(I)B

    .line 19
    move-result v4

    .line 20
    const/4 v5, 0x1

    .line 21
    if-eq v4, v5, :cond_2

    .line 23
    const/4 v6, 0x2

    .line 24
    if-eq v4, v6, :cond_2

    .line 26
    const/16 v6, 0x10

    .line 28
    if-eq v4, v6, :cond_2

    .line 30
    const/16 v6, 0x11

    .line 32
    if-ne v4, v6, :cond_1

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    invoke-static {v3}, Ljava/lang/Character;->charCount(I)I

    .line 38
    move-result v3

    .line 39
    add-int/2addr v2, v3

    .line 40
    goto :goto_0

    .line 41
    :cond_2
    :goto_1
    return v5

    .line 42
    :cond_3
    return v0
.end method

.method public static b(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;
    .locals 18

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    invoke-static {}, Landroid/text/BidiFormatter;->getInstance()Landroid/text/BidiFormatter;

    .line 6
    move-result-object v1

    .line 7
    instance-of v2, v0, Landroid/text/Spanned;

    .line 9
    const/4 v3, 0x0

    .line 10
    if-eqz v2, :cond_0

    .line 12
    move-object v2, v0

    .line 13
    check-cast v2, Landroid/text/Spanned;

    .line 15
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 18
    move-result v4

    .line 19
    const-class v5, Ljava/lang/Object;

    .line 21
    invoke-interface {v2, v3, v4, v5}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    .line 24
    move-result-object v4

    .line 25
    array-length v5, v4

    .line 26
    new-array v5, v5, [I

    .line 28
    array-length v6, v4

    .line 29
    new-array v6, v6, [I

    .line 31
    const/4 v7, -0x1

    .line 32
    invoke-static {v5, v7}, Ljava/util/Arrays;->fill([II)V

    .line 35
    invoke-static {v6, v7}, Ljava/util/Arrays;->fill([II)V

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    const/4 v2, 0x0

    .line 40
    move-object v4, v2

    .line 41
    move-object v5, v4

    .line 42
    move-object v6, v5

    .line 43
    :goto_0
    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 46
    move-result-object v7

    .line 47
    const-string v8, "\r\n"

    .line 49
    invoke-virtual {v7, v8}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 52
    move-result v7

    .line 53
    if-eqz v7, :cond_1

    .line 55
    sget-object v7, Landroidx/media3/ui/b;->b:Lcom/google/common/base/o0;

    .line 57
    invoke-virtual {v7, v0}, Lcom/google/common/base/o0;->o(Ljava/lang/CharSequence;)Ljava/util/List;

    .line 60
    move-result-object v0

    .line 61
    const/4 v7, 0x2

    .line 62
    goto :goto_1

    .line 63
    :cond_1
    sget-object v7, Landroidx/media3/ui/b;->a:Lcom/google/common/base/o0;

    .line 65
    invoke-virtual {v7, v0}, Lcom/google/common/base/o0;->o(Ljava/lang/CharSequence;)Ljava/util/List;

    .line 68
    move-result-object v0

    .line 69
    const/4 v7, 0x1

    .line 70
    :goto_1
    new-instance v9, Ljava/util/ArrayList;

    .line 72
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 75
    move-result v10

    .line 76
    invoke-direct {v9, v10}, Ljava/util/ArrayList;-><init>(I)V

    .line 79
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 82
    move-result-object v0

    .line 83
    move v10, v3

    .line 84
    move v11, v10

    .line 85
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 88
    move-result v12

    .line 89
    if-eqz v12, :cond_9

    .line 91
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 94
    move-result-object v12

    .line 95
    check-cast v12, Ljava/lang/String;

    .line 97
    sget-object v13, Landroid/text/TextDirectionHeuristics;->LTR:Landroid/text/TextDirectionHeuristic;

    .line 99
    invoke-virtual {v1, v12, v13}, Landroid/text/BidiFormatter;->unicodeWrap(Ljava/lang/String;Landroid/text/TextDirectionHeuristic;)Ljava/lang/String;

    .line 102
    move-result-object v13

    .line 103
    if-eqz v4, :cond_7

    .line 105
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 108
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 111
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 114
    invoke-virtual {v13}, Ljava/lang/String;->length()I

    .line 117
    move-result v14

    .line 118
    invoke-virtual {v12}, Ljava/lang/String;->length()I

    .line 121
    move-result v15

    .line 122
    sub-int/2addr v14, v15

    .line 123
    if-lez v14, :cond_2

    .line 125
    add-int/lit8 v10, v10, 0x1

    .line 127
    :cond_2
    move v15, v3

    .line 128
    :goto_3
    array-length v3, v4

    .line 129
    if-ge v15, v3, :cond_6

    .line 131
    aget v3, v5, v15

    .line 133
    if-gez v3, :cond_3

    .line 135
    aget-object v3, v4, v15

    .line 137
    invoke-interface {v2, v3}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    .line 140
    move-result v3

    .line 141
    if-lt v3, v11, :cond_3

    .line 143
    aget-object v3, v4, v15

    .line 145
    invoke-interface {v2, v3}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    .line 148
    move-result v3

    .line 149
    invoke-virtual {v12}, Ljava/lang/String;->length()I

    .line 152
    move-result v16

    .line 153
    const/16 v17, 0x1

    .line 155
    add-int v8, v16, v11

    .line 157
    if-ge v3, v8, :cond_4

    .line 159
    aput v10, v5, v15

    .line 161
    goto :goto_4

    .line 162
    :cond_3
    const/16 v17, 0x1

    .line 164
    :cond_4
    :goto_4
    aget v3, v6, v15

    .line 166
    if-gez v3, :cond_5

    .line 168
    aget-object v3, v4, v15

    .line 170
    invoke-interface {v2, v3}, Landroid/text/Spanned;->getSpanEnd(Ljava/lang/Object;)I

    .line 173
    move-result v3

    .line 174
    add-int/lit8 v3, v3, -0x1

    .line 176
    if-lt v3, v11, :cond_5

    .line 178
    aget-object v3, v4, v15

    .line 180
    invoke-interface {v2, v3}, Landroid/text/Spanned;->getSpanEnd(Ljava/lang/Object;)I

    .line 183
    move-result v3

    .line 184
    add-int/lit8 v3, v3, -0x1

    .line 186
    invoke-virtual {v12}, Ljava/lang/String;->length()I

    .line 189
    move-result v8

    .line 190
    add-int/2addr v8, v11

    .line 191
    if-ge v3, v8, :cond_5

    .line 193
    aput v10, v6, v15

    .line 195
    :cond_5
    add-int/lit8 v15, v15, 0x1

    .line 197
    goto :goto_3

    .line 198
    :cond_6
    const/16 v17, 0x1

    .line 200
    invoke-static {v12, v7, v11}, Landroidx/media3/ui/a;->a(Ljava/lang/String;II)I

    .line 203
    move-result v11

    .line 204
    if-lez v14, :cond_8

    .line 206
    add-int/lit8 v10, v10, 0x1

    .line 208
    goto :goto_5

    .line 209
    :cond_7
    const/16 v17, 0x1

    .line 211
    :cond_8
    :goto_5
    invoke-virtual {v9, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 214
    const/4 v3, 0x0

    .line 215
    goto/16 :goto_2

    .line 217
    :cond_9
    new-instance v0, Landroid/text/SpannableStringBuilder;

    .line 219
    sget-object v1, Landroidx/media3/ui/b;->c:Lcom/google/common/base/a0;

    .line 221
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 224
    invoke-virtual {v9}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 227
    move-result-object v3

    .line 228
    invoke-virtual {v1, v3}, Lcom/google/common/base/a0;->m(Ljava/util/Iterator;)Ljava/lang/String;

    .line 231
    move-result-object v1

    .line 232
    invoke-direct {v0, v1}, Landroid/text/SpannableStringBuilder;-><init>(Ljava/lang/CharSequence;)V

    .line 235
    if-eqz v4, :cond_b

    .line 237
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 240
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 243
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 246
    const/4 v3, 0x0

    .line 247
    :goto_6
    array-length v1, v4

    .line 248
    if-ge v3, v1, :cond_b

    .line 250
    aget-object v1, v4, v3

    .line 252
    invoke-interface {v2, v1}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    .line 255
    move-result v1

    .line 256
    aget v7, v5, v3

    .line 258
    add-int/2addr v1, v7

    .line 259
    aget-object v7, v4, v3

    .line 261
    invoke-interface {v2, v7}, Landroid/text/Spanned;->getSpanEnd(Ljava/lang/Object;)I

    .line 264
    move-result v7

    .line 265
    aget v8, v6, v3

    .line 267
    add-int/2addr v7, v8

    .line 268
    aget-object v8, v4, v3

    .line 270
    invoke-interface {v2, v8}, Landroid/text/Spanned;->getSpanFlags(Ljava/lang/Object;)I

    .line 273
    move-result v8

    .line 274
    if-ltz v1, :cond_a

    .line 276
    invoke-virtual {v0}, Landroid/text/SpannableStringBuilder;->length()I

    .line 279
    move-result v9

    .line 280
    if-ge v1, v9, :cond_a

    .line 282
    if-ltz v7, :cond_a

    .line 284
    invoke-virtual {v0}, Landroid/text/SpannableStringBuilder;->length()I

    .line 287
    move-result v9

    .line 288
    if-gt v7, v9, :cond_a

    .line 290
    aget-object v9, v4, v3

    .line 292
    invoke-virtual {v0, v9, v1, v7, v8}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 295
    goto :goto_7

    .line 296
    :cond_a
    const-string v8, "Span out of bounds: start="

    .line 298
    const-string v9, ",end="

    .line 300
    const-string v10, ",len="

    .line 302
    invoke-static {v8, v1, v9, v7, v10}, Landroidx/camera/camera2/internal/i1;->a(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 305
    move-result-object v1

    .line 306
    invoke-virtual {v0}, Landroid/text/SpannableStringBuilder;->length()I

    .line 309
    move-result v7

    .line 310
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 313
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 316
    move-result-object v1

    .line 317
    const-string v7, "BidiUtils"

    .line 319
    invoke-static {v7, v1}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 322
    :goto_7
    add-int/lit8 v3, v3, 0x1

    .line 324
    goto :goto_6

    .line 325
    :cond_b
    return-object v0
.end method
