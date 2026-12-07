.class final Lnet/time4j/format/expert/g;
.super Ljava/lang/Object;
.source "DecimalProcessor.java"

# interfaces
.implements Lnet/time4j/format/expert/i;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lnet/time4j/format/expert/i<",
        "Ljava/math/BigDecimal;",
        ">;"
    }
.end annotation


# instance fields
.field private final a:Lnet/time4j/format/expert/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/format/expert/i<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation
.end field

.field private final b:Lnet/time4j/engine/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/engine/q<",
            "Ljava/math/BigDecimal;",
            ">;"
        }
    .end annotation
.end field

.field private final c:I

.field private final d:I

.field private final e:C

.field private final f:Lnet/time4j/format/g;

.field private final g:I


# direct methods
.method constructor <init>(Lnet/time4j/engine/q;II)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/q<",
            "Ljava/math/BigDecimal;",
            ">;II)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Lnet/time4j/format/expert/o;

    sget-object v1, Lnet/time4j/format/a;->o:Lnet/time4j/engine/c;

    invoke-direct {v0, v1}, Lnet/time4j/format/expert/o;-><init>(Lnet/time4j/engine/c;)V

    iput-object v0, p0, Lnet/time4j/format/expert/g;->a:Lnet/time4j/format/expert/i;

    .line 3
    iput-object p1, p0, Lnet/time4j/format/expert/g;->b:Lnet/time4j/engine/q;

    .line 4
    iput p2, p0, Lnet/time4j/format/expert/g;->c:I

    .line 5
    iput p3, p0, Lnet/time4j/format/expert/g;->d:I

    if-eqz p1, :cond_3

    const/4 p1, 0x2

    if-lt p2, p1, :cond_2

    if-ge p3, p2, :cond_1

    const/4 p1, 0x1

    if-lt p3, p1, :cond_0

    const/16 p1, 0x30

    .line 6
    iput-char p1, p0, Lnet/time4j/format/expert/g;->e:C

    .line 7
    sget-object p1, Lnet/time4j/format/g;->SMART:Lnet/time4j/format/g;

    iput-object p1, p0, Lnet/time4j/format/expert/g;->f:Lnet/time4j/format/g;

    const/4 p1, 0x0

    .line 8
    iput p1, p0, Lnet/time4j/format/expert/g;->g:I

    return-void

    .line 9
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Scale must be bigger than zero."

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 10
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Precision must be bigger than scale: "

    const-string v1, ","

    .line 11
    invoke-static {v0, p2, v1, p3}, Landroidx/compose/foundation/text/input/j;->a(Ljava/lang/String;ILjava/lang/String;I)Ljava/lang/String;

    move-result-object p2

    .line 12
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 13
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p3, "Precision must be >= 2: "

    .line 14
    invoke-static {p3, p2}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p2

    .line 15
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 16
    :cond_3
    new-instance p1, Ljava/lang/NullPointerException;

    const-string p2, "Missing element."

    invoke-direct {p1, p2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private constructor <init>(Lnet/time4j/format/expert/i;Lnet/time4j/engine/q;IICLnet/time4j/format/g;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/format/expert/i<",
            "Ljava/lang/Void;",
            ">;",
            "Lnet/time4j/engine/q<",
            "Ljava/math/BigDecimal;",
            ">;IIC",
            "Lnet/time4j/format/g;",
            "I)V"
        }
    .end annotation

    .prologue
    .line 27
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 28
    iput-object p1, p0, Lnet/time4j/format/expert/g;->a:Lnet/time4j/format/expert/i;

    .line 29
    iput-object p2, p0, Lnet/time4j/format/expert/g;->b:Lnet/time4j/engine/q;

    .line 30
    iput p3, p0, Lnet/time4j/format/expert/g;->c:I

    .line 31
    iput p4, p0, Lnet/time4j/format/expert/g;->d:I

    .line 32
    iput-char p5, p0, Lnet/time4j/format/expert/g;->e:C

    .line 33
    iput-object p6, p0, Lnet/time4j/format/expert/g;->f:Lnet/time4j/format/g;

    .line 34
    iput p7, p0, Lnet/time4j/format/expert/g;->g:I

    return-void
.end method


# virtual methods
.method public a()Lnet/time4j/engine/q;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lnet/time4j/engine/q<",
            "Ljava/math/BigDecimal;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/format/expert/g;->b:Lnet/time4j/engine/q;

    .line 3
    return-object v0
.end method

.method public b(Lnet/time4j/engine/q;)Lnet/time4j/format/expert/i;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/q<",
            "Ljava/math/BigDecimal;",
            ">;)",
            "Lnet/time4j/format/expert/i<",
            "Ljava/math/BigDecimal;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/format/expert/g;->b:Lnet/time4j/engine/q;

    .line 3
    if-ne v0, p1, :cond_0

    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, Lnet/time4j/format/expert/g;

    .line 8
    iget v1, p0, Lnet/time4j/format/expert/g;->c:I

    .line 10
    iget v2, p0, Lnet/time4j/format/expert/g;->d:I

    .line 12
    invoke-direct {v0, p1, v1, v2}, Lnet/time4j/format/expert/g;-><init>(Lnet/time4j/engine/q;II)V

    .line 15
    return-object v0
.end method

.method public c(Lnet/time4j/format/expert/c;Lnet/time4j/engine/d;I)Lnet/time4j/format/expert/i;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/format/expert/c<",
            "*>;",
            "Lnet/time4j/engine/d;",
            "I)",
            "Lnet/time4j/format/expert/i<",
            "Ljava/math/BigDecimal;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/format/expert/g;

    .line 3
    iget-object v1, p0, Lnet/time4j/format/expert/g;->a:Lnet/time4j/format/expert/i;

    .line 5
    iget-object v2, p0, Lnet/time4j/format/expert/g;->b:Lnet/time4j/engine/q;

    .line 7
    iget v3, p0, Lnet/time4j/format/expert/g;->c:I

    .line 9
    iget v4, p0, Lnet/time4j/format/expert/g;->d:I

    .line 11
    sget-object p1, Lnet/time4j/format/a;->m:Lnet/time4j/engine/c;

    .line 13
    const/16 p3, 0x30

    .line 15
    invoke-static {p3}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 18
    move-result-object p3

    .line 19
    invoke-interface {p2, p1, p3}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Ljava/lang/Character;

    .line 25
    invoke-virtual {p1}, Ljava/lang/Character;->charValue()C

    .line 28
    move-result v5

    .line 29
    sget-object p1, Lnet/time4j/format/a;->f:Lnet/time4j/engine/c;

    .line 31
    sget-object p3, Lnet/time4j/format/g;->SMART:Lnet/time4j/format/g;

    .line 33
    invoke-interface {p2, p1, p3}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    move-result-object p1

    .line 37
    move-object v6, p1

    .line 38
    check-cast v6, Lnet/time4j/format/g;

    .line 40
    sget-object p1, Lnet/time4j/format/a;->s:Lnet/time4j/engine/c;

    .line 42
    const/4 p3, 0x0

    .line 43
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 46
    move-result-object p3

    .line 47
    invoke-interface {p2, p1, p3}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    move-result-object p1

    .line 51
    check-cast p1, Ljava/lang/Integer;

    .line 53
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 56
    move-result v7

    .line 57
    invoke-direct/range {v0 .. v7}, Lnet/time4j/format/expert/g;-><init>(Lnet/time4j/format/expert/i;Lnet/time4j/engine/q;IICLnet/time4j/format/g;I)V

    .line 60
    return-object v0
.end method

.method public d(Ljava/lang/CharSequence;Lnet/time4j/format/expert/w;Lnet/time4j/engine/d;Lnet/time4j/format/expert/x;Z)V
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/CharSequence;",
            "Lnet/time4j/format/expert/w;",
            "Lnet/time4j/engine/d;",
            "Lnet/time4j/format/expert/x<",
            "*>;Z)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v2, p1

    .line 5
    move-object/from16 v3, p2

    .line 7
    move-object/from16 v4, p3

    .line 9
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 12
    move-result v1

    .line 13
    invoke-virtual {v3}, Lnet/time4j/format/expert/w;->f()I

    .line 16
    move-result v5

    .line 17
    const/4 v7, 0x0

    .line 18
    if-eqz p5, :cond_0

    .line 20
    iget v6, v0, Lnet/time4j/format/expert/g;->g:I

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    sget-object v6, Lnet/time4j/format/a;->s:Lnet/time4j/engine/c;

    .line 25
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 28
    move-result-object v8

    .line 29
    invoke-interface {v4, v6, v8}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    move-result-object v6

    .line 33
    check-cast v6, Ljava/lang/Integer;

    .line 35
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 38
    move-result v6

    .line 39
    :goto_0
    if-lez v6, :cond_1

    .line 41
    sub-int/2addr v1, v6

    .line 42
    :cond_1
    move v8, v1

    .line 43
    if-lt v5, v8, :cond_2

    .line 45
    new-instance v1, Ljava/lang/StringBuilder;

    .line 47
    const-string v2, "Missing digits for: "

    .line 49
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 52
    iget-object v2, v0, Lnet/time4j/format/expert/g;->b:Lnet/time4j/engine/q;

    .line 54
    invoke-interface {v2}, Lnet/time4j/engine/q;->name()Ljava/lang/String;

    .line 57
    move-result-object v2

    .line 58
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    move-result-object v1

    .line 65
    invoke-virtual {v3, v5, v1}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 68
    invoke-virtual {v3}, Lnet/time4j/format/expert/w;->o()V

    .line 71
    return-void

    .line 72
    :cond_2
    if-eqz p5, :cond_3

    .line 74
    iget-char v1, v0, Lnet/time4j/format/expert/g;->e:C

    .line 76
    :goto_1
    move v9, v1

    .line 77
    goto :goto_2

    .line 78
    :cond_3
    sget-object v1, Lnet/time4j/format/a;->m:Lnet/time4j/engine/c;

    .line 80
    const/16 v6, 0x30

    .line 82
    invoke-static {v6}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 85
    move-result-object v6

    .line 86
    invoke-interface {v4, v1, v6}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    move-result-object v1

    .line 90
    check-cast v1, Ljava/lang/Character;

    .line 92
    invoke-virtual {v1}, Ljava/lang/Character;->charValue()C

    .line 95
    move-result v1

    .line 96
    goto :goto_1

    .line 97
    :goto_2
    add-int/lit8 v1, v5, 0x12

    .line 99
    invoke-static {v8, v1}, Ljava/lang/Math;->min(II)I

    .line 102
    move-result v1

    .line 103
    const/4 v6, 0x1

    .line 104
    move v12, v7

    .line 105
    const-wide/16 v13, 0x0

    .line 107
    :goto_3
    add-int v15, v5, v12

    .line 109
    const-wide/16 v16, 0xa

    .line 111
    const/16 v7, 0x9

    .line 113
    if-ge v15, v1, :cond_5

    .line 115
    invoke-interface {v2, v15}, Ljava/lang/CharSequence;->charAt(I)C

    .line 118
    move-result v18

    .line 119
    sub-int v10, v18, v9

    .line 121
    if-ltz v10, :cond_4

    .line 123
    if-gt v10, v7, :cond_4

    .line 125
    mul-long v13, v13, v16

    .line 127
    int-to-long v6, v10

    .line 128
    add-long/2addr v13, v6

    .line 129
    add-int/lit8 v12, v12, 0x1

    .line 131
    const/4 v6, 0x0

    .line 132
    const/4 v7, 0x0

    .line 133
    goto :goto_3

    .line 134
    :cond_4
    if-eqz v6, :cond_5

    .line 136
    const-string v1, "Digit expected."

    .line 138
    invoke-virtual {v3, v5, v1}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 141
    return-void

    .line 142
    :cond_5
    if-eqz p5, :cond_6

    .line 144
    iget-object v1, v0, Lnet/time4j/format/expert/g;->f:Lnet/time4j/format/g;

    .line 146
    :goto_4
    move-object v10, v1

    .line 147
    goto :goto_5

    .line 148
    :cond_6
    sget-object v1, Lnet/time4j/format/a;->f:Lnet/time4j/engine/c;

    .line 150
    sget-object v6, Lnet/time4j/format/g;->SMART:Lnet/time4j/format/g;

    .line 152
    invoke-interface {v4, v1, v6}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 155
    move-result-object v1

    .line 156
    check-cast v1, Lnet/time4j/format/g;

    .line 158
    goto :goto_4

    .line 159
    :goto_5
    invoke-virtual {v10}, Lnet/time4j/format/g;->a()Z

    .line 162
    move-result v1

    .line 163
    if-nez v1, :cond_7

    .line 165
    iget v1, v0, Lnet/time4j/format/expert/g;->c:I

    .line 167
    iget v6, v0, Lnet/time4j/format/expert/g;->d:I

    .line 169
    sub-int/2addr v1, v6

    .line 170
    if-eq v12, v1, :cond_7

    .line 172
    const-string v1, "Integer part of decimal element does not match expected width."

    .line 174
    invoke-virtual {v3, v5, v1}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 177
    return-void

    .line 178
    :cond_7
    invoke-virtual {v3, v15}, Lnet/time4j/format/expert/w;->m(I)V

    .line 181
    iget-object v1, v0, Lnet/time4j/format/expert/g;->a:Lnet/time4j/format/expert/i;

    .line 183
    const/4 v5, 0x0

    .line 184
    move/from16 v6, p5

    .line 186
    invoke-interface/range {v1 .. v6}, Lnet/time4j/format/expert/i;->d(Ljava/lang/CharSequence;Lnet/time4j/format/expert/w;Lnet/time4j/engine/d;Lnet/time4j/format/expert/x;Z)V

    .line 189
    invoke-virtual {v3}, Lnet/time4j/format/expert/w;->i()Z

    .line 192
    move-result v1

    .line 193
    if-eqz v1, :cond_8

    .line 195
    return-void

    .line 196
    :cond_8
    add-int/lit8 v1, v15, 0x1

    .line 198
    add-int/lit8 v15, v15, 0x13

    .line 200
    invoke-static {v8, v15}, Ljava/lang/Math;->min(II)I

    .line 203
    move-result v4

    .line 204
    const/4 v5, 0x0

    .line 205
    const-wide/16 v19, 0x0

    .line 207
    :goto_6
    add-int v6, v1, v5

    .line 209
    if-ge v6, v4, :cond_9

    .line 211
    invoke-interface {v2, v6}, Ljava/lang/CharSequence;->charAt(I)C

    .line 214
    move-result v8

    .line 215
    sub-int/2addr v8, v9

    .line 216
    if-ltz v8, :cond_9

    .line 218
    if-gt v8, v7, :cond_9

    .line 220
    mul-long v19, v19, v16

    .line 222
    int-to-long v11, v8

    .line 223
    add-long v19, v19, v11

    .line 225
    add-int/lit8 v5, v5, 0x1

    .line 227
    goto :goto_6

    .line 228
    :cond_9
    if-nez v5, :cond_a

    .line 230
    const-string v2, "Fraction part expected."

    .line 232
    invoke-virtual {v3, v1, v2}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 235
    return-void

    .line 236
    :cond_a
    invoke-virtual {v10}, Lnet/time4j/format/g;->c()Z

    .line 239
    move-result v2

    .line 240
    if-eqz v2, :cond_b

    .line 242
    iget v2, v0, Lnet/time4j/format/expert/g;->d:I

    .line 244
    if-eq v5, v2, :cond_b

    .line 246
    const-string v2, "Fraction part of decimal element does not match expected width."

    .line 248
    invoke-virtual {v3, v1, v2}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 251
    return-void

    .line 252
    :cond_b
    invoke-virtual {v3, v6}, Lnet/time4j/format/expert/w;->m(I)V

    .line 255
    new-instance v1, Ljava/math/BigDecimal;

    .line 257
    invoke-direct {v1, v13, v14}, Ljava/math/BigDecimal;-><init>(J)V

    .line 260
    new-instance v2, Ljava/math/BigDecimal;

    .line 262
    invoke-static/range {v19 .. v20}, Ljava/math/BigInteger;->valueOf(J)Ljava/math/BigInteger;

    .line 265
    move-result-object v3

    .line 266
    invoke-direct {v2, v3, v5}, Ljava/math/BigDecimal;-><init>(Ljava/math/BigInteger;I)V

    .line 269
    invoke-virtual {v1, v2}, Ljava/math/BigDecimal;->add(Ljava/math/BigDecimal;)Ljava/math/BigDecimal;

    .line 272
    move-result-object v1

    .line 273
    invoke-static {v1}, Lcom/google/android/gms/internal/measurement/b;->a(Ljava/math/BigDecimal;)Ljava/math/BigDecimal;

    .line 276
    move-result-object v1

    .line 277
    iget-object v2, v0, Lnet/time4j/format/expert/g;->b:Lnet/time4j/engine/q;

    .line 279
    move-object/from16 v3, p4

    .line 281
    invoke-virtual {v3, v2, v1}, Lnet/time4j/format/expert/x;->N(Lnet/time4j/engine/q;Ljava/lang/Object;)V

    .line 284
    return-void
.end method

.method public e()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lnet/time4j/format/expert/g;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_1

    .line 10
    check-cast p1, Lnet/time4j/format/expert/g;

    .line 12
    iget-object v1, p0, Lnet/time4j/format/expert/g;->b:Lnet/time4j/engine/q;

    .line 14
    iget-object v3, p1, Lnet/time4j/format/expert/g;->b:Lnet/time4j/engine/q;

    .line 16
    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

    .line 22
    iget v1, p0, Lnet/time4j/format/expert/g;->c:I

    .line 24
    iget v3, p1, Lnet/time4j/format/expert/g;->c:I

    .line 26
    if-ne v1, v3, :cond_1

    .line 28
    iget v1, p0, Lnet/time4j/format/expert/g;->d:I

    .line 30
    iget p1, p1, Lnet/time4j/format/expert/g;->d:I

    .line 32
    if-ne v1, p1, :cond_1

    .line 34
    return v0

    .line 35
    :cond_1
    return v2
.end method

.method public f(Lnet/time4j/engine/p;Ljava/lang/Appendable;Lnet/time4j/engine/d;Ljava/util/Set;Z)I
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/p;",
            "Ljava/lang/Appendable;",
            "Lnet/time4j/engine/d;",
            "Ljava/util/Set<",
            "Lnet/time4j/format/expert/h;",
            ">;Z)I"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/format/expert/g;->b:Lnet/time4j/engine/q;

    .line 3
    invoke-interface {p1, v0}, Lnet/time4j/engine/p;->v(Lnet/time4j/engine/q;)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/math/BigDecimal;

    .line 9
    iget v1, p0, Lnet/time4j/format/expert/g;->d:I

    .line 11
    sget-object v2, Ljava/math/RoundingMode;->FLOOR:Ljava/math/RoundingMode;

    .line 13
    invoke-virtual {v0, v1, v2}, Ljava/math/BigDecimal;->setScale(ILjava/math/RoundingMode;)Ljava/math/BigDecimal;

    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Ljava/math/BigDecimal;->toPlainString()Ljava/lang/String;

    .line 20
    move-result-object v6

    .line 21
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 24
    move-result v0

    .line 25
    const/4 v7, 0x0

    .line 26
    const/4 v8, -0x1

    .line 27
    move v1, v7

    .line 28
    move v9, v1

    .line 29
    move v10, v9

    .line 30
    move v2, v8

    .line 31
    :goto_0
    if-ge v1, v0, :cond_2

    .line 33
    invoke-virtual {v6, v1}, Ljava/lang/String;->charAt(I)C

    .line 36
    move-result v3

    .line 37
    const/16 v4, 0x2e

    .line 39
    if-ne v3, v4, :cond_0

    .line 41
    move v2, v1

    .line 42
    goto :goto_1

    .line 43
    :cond_0
    if-ltz v2, :cond_1

    .line 45
    add-int/lit8 v10, v10, 0x1

    .line 47
    goto :goto_1

    .line 48
    :cond_1
    add-int/lit8 v9, v9, 0x1

    .line 50
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 52
    goto :goto_0

    .line 53
    :cond_2
    iget v0, p0, Lnet/time4j/format/expert/g;->c:I

    .line 55
    iget v1, p0, Lnet/time4j/format/expert/g;->d:I

    .line 57
    sub-int v1, v0, v1

    .line 59
    sub-int/2addr v1, v9

    .line 60
    if-ltz v1, :cond_d

    .line 62
    new-instance v2, Ljava/lang/StringBuilder;

    .line 64
    add-int/lit8 v0, v0, 0x1

    .line 66
    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 69
    move v0, v7

    .line 70
    :goto_2
    const/16 v11, 0x30

    .line 72
    if-ge v0, v1, :cond_3

    .line 74
    invoke-virtual {v2, v11}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 77
    add-int/lit8 v0, v0, 0x1

    .line 79
    goto :goto_2

    .line 80
    :cond_3
    move v0, v7

    .line 81
    :goto_3
    if-ge v0, v9, :cond_4

    .line 83
    invoke-virtual {v6, v0}, Ljava/lang/String;->charAt(I)C

    .line 86
    move-result v1

    .line 87
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 90
    add-int/lit8 v0, v0, 0x1

    .line 92
    goto :goto_3

    .line 93
    :cond_4
    iget-object v0, p0, Lnet/time4j/format/expert/g;->a:Lnet/time4j/format/expert/i;

    .line 95
    move-object v1, p1

    .line 96
    move-object v3, p3

    .line 97
    move-object/from16 v4, p4

    .line 99
    move/from16 v5, p5

    .line 101
    invoke-interface/range {v0 .. v5}, Lnet/time4j/format/expert/i;->f(Lnet/time4j/engine/p;Ljava/lang/Appendable;Lnet/time4j/engine/d;Ljava/util/Set;Z)I

    .line 104
    move p1, v7

    .line 105
    :goto_4
    if-ge p1, v10, :cond_5

    .line 107
    add-int/lit8 v0, v9, 0x1

    .line 109
    add-int/2addr v0, p1

    .line 110
    invoke-virtual {v6, v0}, Ljava/lang/String;->charAt(I)C

    .line 113
    move-result v0

    .line 114
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 117
    add-int/lit8 p1, p1, 0x1

    .line 119
    goto :goto_4

    .line 120
    :cond_5
    move p1, v7

    .line 121
    :goto_5
    iget v0, p0, Lnet/time4j/format/expert/g;->d:I

    .line 123
    sub-int/2addr v0, v10

    .line 124
    if-ge p1, v0, :cond_6

    .line 126
    invoke-virtual {v2, v11}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 129
    add-int/lit8 p1, p1, 0x1

    .line 131
    goto :goto_5

    .line 132
    :cond_6
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 135
    move-result-object p1

    .line 136
    if-eqz p5, :cond_7

    .line 138
    iget-char v0, p0, Lnet/time4j/format/expert/g;->e:C

    .line 140
    goto :goto_6

    .line 141
    :cond_7
    sget-object v0, Lnet/time4j/format/a;->m:Lnet/time4j/engine/c;

    .line 143
    invoke-static {v11}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 146
    move-result-object v1

    .line 147
    invoke-interface {p3, v0, v1}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 150
    move-result-object v0

    .line 151
    check-cast v0, Ljava/lang/Character;

    .line 153
    invoke-virtual {v0}, Ljava/lang/Character;->charValue()C

    .line 156
    move-result v0

    .line 157
    :goto_6
    if-eq v0, v11, :cond_a

    .line 159
    sub-int/2addr v0, v11

    .line 160
    invoke-virtual {p1}, Ljava/lang/String;->toCharArray()[C

    .line 163
    move-result-object p1

    .line 164
    :goto_7
    array-length v1, p1

    .line 165
    if-ge v7, v1, :cond_9

    .line 167
    aget-char v1, p1, v7

    .line 169
    if-lt v1, v11, :cond_8

    .line 171
    const/16 v2, 0x39

    .line 173
    if-gt v1, v2, :cond_8

    .line 175
    add-int/2addr v1, v0

    .line 176
    int-to-char v1, v1

    .line 177
    aput-char v1, p1, v7

    .line 179
    :cond_8
    add-int/lit8 v7, v7, 0x1

    .line 181
    goto :goto_7

    .line 182
    :cond_9
    new-instance v0, Ljava/lang/String;

    .line 184
    invoke-direct {v0, p1}, Ljava/lang/String;-><init>([C)V

    .line 187
    move-object p1, v0

    .line 188
    :cond_a
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 191
    move-result v0

    .line 192
    instance-of v1, p2, Ljava/lang/CharSequence;

    .line 194
    if-eqz v1, :cond_b

    .line 196
    move-object v1, p2

    .line 197
    check-cast v1, Ljava/lang/CharSequence;

    .line 199
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 202
    move-result v1

    .line 203
    goto :goto_8

    .line 204
    :cond_b
    move v1, v8

    .line 205
    :goto_8
    invoke-interface {p2, p1}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 208
    if-eq v1, v8, :cond_c

    .line 210
    if-lez v0, :cond_c

    .line 212
    if-eqz v4, :cond_c

    .line 214
    new-instance p1, Lnet/time4j/format/expert/h;

    .line 216
    iget-object p2, p0, Lnet/time4j/format/expert/g;->b:Lnet/time4j/engine/q;

    .line 218
    add-int v2, v1, v0

    .line 220
    invoke-direct {p1, p2, v1, v2}, Lnet/time4j/format/expert/h;-><init>(Lnet/time4j/engine/q;II)V

    .line 223
    invoke-interface {v4, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 226
    :cond_c
    return v0

    .line 227
    :cond_d
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 229
    const-string p2, "Integer part of element value exceeds fixed format width: "

    .line 231
    invoke-virtual {p2, v6}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 234
    move-result-object p2

    .line 235
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 238
    throw p1
.end method

.method public hashCode()I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/format/expert/g;->b:Lnet/time4j/engine/q;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x7

    .line 9
    iget v1, p0, Lnet/time4j/format/expert/g;->d:I

    .line 11
    iget v2, p0, Lnet/time4j/format/expert/g;->c:I

    .line 13
    mul-int/lit8 v2, v2, 0xa

    .line 15
    add-int/2addr v2, v1

    .line 16
    mul-int/lit8 v2, v2, 0x1f

    .line 18
    add-int/2addr v2, v0

    .line 19
    return v2
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const/16 v1, 0x40

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 8
    const-class v1, Lnet/time4j/format/expert/g;

    .line 10
    const-string v2, "[element="

    .line 12
    invoke-static {v1, v0, v2}, Landroidx/datastore/preferences/protobuf/m2;->a(Ljava/lang/Class;Ljava/lang/StringBuilder;Ljava/lang/String;)V

    .line 15
    iget-object v1, p0, Lnet/time4j/format/expert/g;->b:Lnet/time4j/engine/q;

    .line 17
    invoke-interface {v1}, Lnet/time4j/engine/q;->name()Ljava/lang/String;

    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    const-string v1, ", precision="

    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    iget v1, p0, Lnet/time4j/format/expert/g;->c:I

    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 34
    const-string v1, ", scale="

    .line 36
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    iget v1, p0, Lnet/time4j/format/expert/g;->d:I

    .line 41
    const/16 v2, 0x5d

    .line 43
    invoke-static {v0, v1, v2}, Landroidx/collection/j0;->a(Ljava/lang/StringBuilder;IC)Ljava/lang/String;

    .line 46
    move-result-object v0

    .line 47
    return-object v0
.end method
