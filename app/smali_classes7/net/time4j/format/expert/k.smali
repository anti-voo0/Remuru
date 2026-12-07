.class final Lnet/time4j/format/expert/k;
.super Ljava/lang/Object;
.source "FractionProcessor.java"

# interfaces
.implements Lnet/time4j/format/expert/i;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lnet/time4j/format/expert/i<",
        "Ljava/lang/Integer;",
        ">;"
    }
.end annotation


# static fields
.field private static final h:I = 0x3b9ac9ff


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
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final c:I

.field private final d:I

.field private final e:Z

.field private final f:C

.field private final g:Lnet/time4j/format/g;


# direct methods
.method constructor <init>(Lnet/time4j/engine/q;IIZ)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/q<",
            "Ljava/lang/Integer;",
            ">;IIZ)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lnet/time4j/format/expert/k;->b:Lnet/time4j/engine/q;

    .line 3
    iput p2, p0, Lnet/time4j/format/expert/k;->c:I

    .line 4
    iput p3, p0, Lnet/time4j/format/expert/k;->d:I

    if-nez p4, :cond_0

    if-ne p2, p3, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 5
    :goto_0
    iput-boolean v0, p0, Lnet/time4j/format/expert/k;->e:Z

    if-eqz p4, :cond_1

    .line 6
    new-instance p4, Lnet/time4j/format/expert/o;

    sget-object v0, Lnet/time4j/format/a;->o:Lnet/time4j/engine/c;

    invoke-direct {p4, v0}, Lnet/time4j/format/expert/o;-><init>(Lnet/time4j/engine/c;)V

    goto :goto_1

    :cond_1
    const/4 p4, 0x0

    :goto_1
    iput-object p4, p0, Lnet/time4j/format/expert/k;->a:Lnet/time4j/format/expert/i;

    if-eqz p1, :cond_6

    if-ltz p2, :cond_5

    if-gt p2, p3, :cond_4

    const/16 p1, 0x9

    if-gt p2, p1, :cond_3

    if-gt p3, p1, :cond_2

    const/16 p1, 0x30

    .line 7
    iput-char p1, p0, Lnet/time4j/format/expert/k;->f:C

    .line 8
    sget-object p1, Lnet/time4j/format/g;->SMART:Lnet/time4j/format/g;

    iput-object p1, p0, Lnet/time4j/format/expert/k;->g:Lnet/time4j/format/g;

    return-void

    .line 9
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Max digits out of range: "

    .line 10
    invoke-static {p2, p3}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p2

    .line 11
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 12
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p3, "Min digits out of range: "

    .line 13
    invoke-static {p3, p2}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p2

    .line 14
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 15
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p4, "Max smaller than min: "

    const-string v0, " < "

    .line 16
    invoke-static {p4, p3, v0, p2}, Landroidx/compose/foundation/text/input/j;->a(Ljava/lang/String;ILjava/lang/String;I)Ljava/lang/String;

    move-result-object p2

    .line 17
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 18
    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p3, "Negative min digits: "

    .line 19
    invoke-static {p3, p2}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p2

    .line 20
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 21
    :cond_6
    new-instance p1, Ljava/lang/NullPointerException;

    const-string p2, "Missing element."

    invoke-direct {p1, p2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private constructor <init>(Lnet/time4j/format/expert/i;Lnet/time4j/engine/q;IIZCLnet/time4j/format/g;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/format/expert/i<",
            "Ljava/lang/Void;",
            ">;",
            "Lnet/time4j/engine/q<",
            "Ljava/lang/Integer;",
            ">;IIZC",
            "Lnet/time4j/format/g;",
            ")V"
        }
    .end annotation

    .prologue
    .line 40
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 41
    iput-object p1, p0, Lnet/time4j/format/expert/k;->a:Lnet/time4j/format/expert/i;

    .line 42
    iput-object p2, p0, Lnet/time4j/format/expert/k;->b:Lnet/time4j/engine/q;

    .line 43
    iput p3, p0, Lnet/time4j/format/expert/k;->c:I

    .line 44
    iput p4, p0, Lnet/time4j/format/expert/k;->d:I

    .line 45
    iput-boolean p5, p0, Lnet/time4j/format/expert/k;->e:Z

    .line 46
    iput-char p6, p0, Lnet/time4j/format/expert/k;->f:C

    .line 47
    iput-object p7, p0, Lnet/time4j/format/expert/k;->g:Lnet/time4j/format/g;

    return-void
.end method

.method private g(Ljava/math/BigDecimal;II)I
    .locals 2

    .prologue
    .line 1
    int-to-long v0, p2

    .line 2
    invoke-static {v0, v1}, Ljava/math/BigDecimal;->valueOf(J)Ljava/math/BigDecimal;

    .line 5
    move-result-object p2

    .line 6
    int-to-long v0, p3

    .line 7
    invoke-static {v0, v1}, Ljava/math/BigDecimal;->valueOf(J)Ljava/math/BigDecimal;

    .line 10
    move-result-object p3

    .line 11
    invoke-virtual {p3, p2}, Ljava/math/BigDecimal;->subtract(Ljava/math/BigDecimal;)Ljava/math/BigDecimal;

    .line 14
    move-result-object p3

    .line 15
    sget-object v0, Ljava/math/BigDecimal;->ONE:Ljava/math/BigDecimal;

    .line 17
    invoke-virtual {p3, v0}, Ljava/math/BigDecimal;->add(Ljava/math/BigDecimal;)Ljava/math/BigDecimal;

    .line 20
    move-result-object p3

    .line 21
    invoke-virtual {p1, p3}, Ljava/math/BigDecimal;->multiply(Ljava/math/BigDecimal;)Ljava/math/BigDecimal;

    .line 24
    move-result-object p1

    .line 25
    const/4 p3, 0x0

    .line 26
    sget-object v0, Ljava/math/RoundingMode;->FLOOR:Ljava/math/RoundingMode;

    .line 28
    invoke-virtual {p1, p3, v0}, Ljava/math/BigDecimal;->setScale(ILjava/math/RoundingMode;)Ljava/math/BigDecimal;

    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p1, p2}, Ljava/math/BigDecimal;->add(Ljava/math/BigDecimal;)Ljava/math/BigDecimal;

    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p1}, Ljava/math/BigDecimal;->intValueExact()I

    .line 39
    move-result p1

    .line 40
    return p1
.end method

.method private h()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/format/expert/k;->a:Lnet/time4j/format/expert/i;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method private static i(Ljava/lang/Number;)Ljava/math/BigDecimal;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Number;->longValue()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Ljava/math/BigDecimal;->valueOf(J)Ljava/math/BigDecimal;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method


# virtual methods
.method public a()Lnet/time4j/engine/q;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lnet/time4j/engine/q<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/format/expert/k;->b:Lnet/time4j/engine/q;

    .line 3
    return-object v0
.end method

.method public b(Lnet/time4j/engine/q;)Lnet/time4j/format/expert/i;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/q<",
            "Ljava/lang/Integer;",
            ">;)",
            "Lnet/time4j/format/expert/i<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/format/expert/k;->b:Lnet/time4j/engine/q;

    .line 3
    if-ne v0, p1, :cond_0

    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, Lnet/time4j/format/expert/k;

    .line 8
    iget v1, p0, Lnet/time4j/format/expert/k;->c:I

    .line 10
    iget v2, p0, Lnet/time4j/format/expert/k;->d:I

    .line 12
    invoke-direct {p0}, Lnet/time4j/format/expert/k;->h()Z

    .line 15
    move-result v3

    .line 16
    invoke-direct {v0, p1, v1, v2, v3}, Lnet/time4j/format/expert/k;-><init>(Lnet/time4j/engine/q;IIZ)V

    .line 19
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
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/format/expert/k;

    .line 3
    iget-object v1, p0, Lnet/time4j/format/expert/k;->a:Lnet/time4j/format/expert/i;

    .line 5
    iget-object v2, p0, Lnet/time4j/format/expert/k;->b:Lnet/time4j/engine/q;

    .line 7
    iget v3, p0, Lnet/time4j/format/expert/k;->c:I

    .line 9
    iget v4, p0, Lnet/time4j/format/expert/k;->d:I

    .line 11
    iget-boolean v5, p0, Lnet/time4j/format/expert/k;->e:Z

    .line 13
    sget-object p1, Lnet/time4j/format/a;->m:Lnet/time4j/engine/c;

    .line 15
    const/16 p3, 0x30

    .line 17
    invoke-static {p3}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 20
    move-result-object p3

    .line 21
    invoke-interface {p2, p1, p3}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Ljava/lang/Character;

    .line 27
    invoke-virtual {p1}, Ljava/lang/Character;->charValue()C

    .line 30
    move-result v6

    .line 31
    sget-object p1, Lnet/time4j/format/a;->f:Lnet/time4j/engine/c;

    .line 33
    sget-object p3, Lnet/time4j/format/g;->SMART:Lnet/time4j/format/g;

    .line 35
    invoke-interface {p2, p1, p3}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    move-result-object p1

    .line 39
    move-object v7, p1

    .line 40
    check-cast v7, Lnet/time4j/format/g;

    .line 42
    invoke-direct/range {v0 .. v7}, Lnet/time4j/format/expert/k;-><init>(Lnet/time4j/format/expert/i;Lnet/time4j/engine/q;IIZCLnet/time4j/format/g;)V

    .line 45
    return-object v0
.end method

.method public d(Ljava/lang/CharSequence;Lnet/time4j/format/expert/w;Lnet/time4j/engine/d;Lnet/time4j/format/expert/x;Z)V
    .locals 19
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
    move-object/from16 v3, p2

    .line 5
    move-object/from16 v4, p3

    .line 7
    move-object/from16 v7, p4

    .line 9
    if-eqz p5, :cond_0

    .line 11
    iget-object v1, v0, Lnet/time4j/format/expert/k;->g:Lnet/time4j/format/g;

    .line 13
    :goto_0
    move-object v8, v1

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    sget-object v1, Lnet/time4j/format/a;->f:Lnet/time4j/engine/c;

    .line 17
    sget-object v2, Lnet/time4j/format/g;->SMART:Lnet/time4j/format/g;

    .line 19
    invoke-interface {v4, v1, v2}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Lnet/time4j/format/g;

    .line 25
    goto :goto_0

    .line 26
    :goto_1
    invoke-virtual {v8}, Lnet/time4j/format/g;->a()Z

    .line 29
    move-result v1

    .line 30
    const/16 v9, 0x9

    .line 32
    if-eqz v1, :cond_2

    .line 34
    iget-boolean v1, v0, Lnet/time4j/format/expert/k;->e:Z

    .line 36
    if-eqz v1, :cond_1

    .line 38
    goto :goto_2

    .line 39
    :cond_1
    move v12, v9

    .line 40
    const/4 v11, 0x0

    .line 41
    goto :goto_3

    .line 42
    :cond_2
    :goto_2
    iget v1, v0, Lnet/time4j/format/expert/k;->c:I

    .line 44
    iget v2, v0, Lnet/time4j/format/expert/k;->d:I

    .line 46
    move v11, v1

    .line 47
    move v12, v2

    .line 48
    :goto_3
    invoke-interface/range {p1 .. p1}, Ljava/lang/CharSequence;->length()I

    .line 51
    move-result v13

    .line 52
    invoke-virtual {v3}, Lnet/time4j/format/expert/w;->f()I

    .line 55
    move-result v1

    .line 56
    if-lt v1, v13, :cond_3

    .line 58
    if-lez v11, :cond_4

    .line 60
    invoke-virtual {v3}, Lnet/time4j/format/expert/w;->f()I

    .line 63
    move-result v1

    .line 64
    new-instance v2, Ljava/lang/StringBuilder;

    .line 66
    const-string v4, "Expected fraction digits not found for: "

    .line 68
    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 71
    iget-object v4, v0, Lnet/time4j/format/expert/k;->b:Lnet/time4j/engine/q;

    .line 73
    invoke-interface {v4}, Lnet/time4j/engine/q;->name()Ljava/lang/String;

    .line 76
    move-result-object v4

    .line 77
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 83
    move-result-object v2

    .line 84
    invoke-virtual {v3, v1, v2}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 87
    return-void

    .line 88
    :cond_3
    invoke-direct {v0}, Lnet/time4j/format/expert/k;->h()Z

    .line 91
    move-result v1

    .line 92
    if-eqz v1, :cond_5

    .line 94
    iget-object v1, v0, Lnet/time4j/format/expert/k;->a:Lnet/time4j/format/expert/i;

    .line 96
    const/4 v5, 0x0

    .line 97
    move-object/from16 v2, p1

    .line 99
    move/from16 v6, p5

    .line 101
    invoke-interface/range {v1 .. v6}, Lnet/time4j/format/expert/i;->d(Ljava/lang/CharSequence;Lnet/time4j/format/expert/w;Lnet/time4j/engine/d;Lnet/time4j/format/expert/x;Z)V

    .line 104
    invoke-virtual {v3}, Lnet/time4j/format/expert/w;->i()Z

    .line 107
    move-result v1

    .line 108
    if-eqz v1, :cond_5

    .line 110
    if-nez v11, :cond_4

    .line 112
    invoke-virtual {v3}, Lnet/time4j/format/expert/w;->a()V

    .line 115
    :cond_4
    return-void

    .line 116
    :cond_5
    invoke-virtual {v3}, Lnet/time4j/format/expert/w;->f()I

    .line 119
    move-result v1

    .line 120
    add-int v2, v1, v11

    .line 122
    add-int/2addr v12, v1

    .line 123
    invoke-static {v12, v13}, Ljava/lang/Math;->min(II)I

    .line 126
    move-result v5

    .line 127
    const-string v6, " digits."

    .line 129
    const-string v12, "Expected at least "

    .line 131
    if-le v2, v13, :cond_6

    .line 133
    invoke-virtual {v8}, Lnet/time4j/format/g;->c()Z

    .line 136
    move-result v13

    .line 137
    if-eqz v13, :cond_6

    .line 139
    invoke-virtual {v3}, Lnet/time4j/format/expert/w;->f()I

    .line 142
    move-result v1

    .line 143
    new-instance v2, Ljava/lang/StringBuilder;

    .line 145
    invoke-direct {v2, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 148
    invoke-virtual {v2, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 151
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 154
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 157
    move-result-object v2

    .line 158
    invoke-virtual {v3, v1, v2}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 161
    return-void

    .line 162
    :cond_6
    if-eqz p5, :cond_7

    .line 164
    iget-char v4, v0, Lnet/time4j/format/expert/k;->f:C

    .line 166
    goto :goto_4

    .line 167
    :cond_7
    sget-object v13, Lnet/time4j/format/a;->m:Lnet/time4j/engine/c;

    .line 169
    const/16 v14, 0x30

    .line 171
    invoke-static {v14}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 174
    move-result-object v14

    .line 175
    invoke-interface {v4, v13, v14}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 178
    move-result-object v4

    .line 179
    check-cast v4, Ljava/lang/Character;

    .line 181
    invoke-virtual {v4}, Ljava/lang/Character;->charValue()C

    .line 184
    move-result v4

    .line 185
    :goto_4
    const-wide/16 v13, 0x0

    .line 187
    :goto_5
    if-ge v1, v5, :cond_9

    .line 189
    move-object/from16 v15, p1

    .line 191
    invoke-interface {v15, v1}, Ljava/lang/CharSequence;->charAt(I)C

    .line 194
    move-result v16

    .line 195
    sub-int v10, v16, v4

    .line 197
    if-ltz v10, :cond_8

    .line 199
    if-gt v10, v9, :cond_8

    .line 201
    const-wide/16 v17, 0xa

    .line 203
    mul-long v13, v13, v17

    .line 205
    int-to-long v9, v10

    .line 206
    add-long/2addr v13, v9

    .line 207
    add-int/lit8 v1, v1, 0x1

    .line 209
    const/16 v9, 0x9

    .line 211
    goto :goto_5

    .line 212
    :cond_8
    if-ge v1, v2, :cond_9

    .line 214
    invoke-virtual {v8}, Lnet/time4j/format/g;->c()Z

    .line 217
    move-result v2

    .line 218
    if-eqz v2, :cond_9

    .line 220
    invoke-virtual {v3}, Lnet/time4j/format/expert/w;->f()I

    .line 223
    move-result v1

    .line 224
    new-instance v2, Ljava/lang/StringBuilder;

    .line 226
    invoke-direct {v2, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 229
    invoke-virtual {v2, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 232
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 235
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 238
    move-result-object v2

    .line 239
    invoke-virtual {v3, v1, v2}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 242
    return-void

    .line 243
    :cond_9
    new-instance v2, Ljava/math/BigDecimal;

    .line 245
    invoke-direct {v2, v13, v14}, Ljava/math/BigDecimal;-><init>(J)V

    .line 248
    invoke-virtual {v3}, Lnet/time4j/format/expert/w;->f()I

    .line 251
    move-result v4

    .line 252
    sub-int v4, v1, v4

    .line 254
    invoke-virtual {v2, v4}, Ljava/math/BigDecimal;->movePointLeft(I)Ljava/math/BigDecimal;

    .line 257
    move-result-object v2

    .line 258
    iget-object v4, v0, Lnet/time4j/format/expert/k;->b:Lnet/time4j/engine/q;

    .line 260
    invoke-interface {v4}, Lnet/time4j/engine/q;->name()Ljava/lang/String;

    .line 263
    move-result-object v4

    .line 264
    const-string v5, "NANO_OF_SECOND"

    .line 266
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 269
    move-result v4

    .line 270
    if-eqz v4, :cond_a

    .line 272
    const v4, 0x3b9ac9ff

    .line 275
    const/4 v5, 0x0

    .line 276
    invoke-direct {v0, v2, v5, v4}, Lnet/time4j/format/expert/k;->g(Ljava/math/BigDecimal;II)I

    .line 279
    move-result v2

    .line 280
    iget-object v4, v0, Lnet/time4j/format/expert/k;->b:Lnet/time4j/engine/q;

    .line 282
    invoke-virtual {v7, v4, v2}, Lnet/time4j/format/expert/x;->M(Lnet/time4j/engine/q;I)V

    .line 285
    goto :goto_6

    .line 286
    :cond_a
    sget-object v4, Lnet/time4j/format/expert/l;->FRACTION:Lnet/time4j/format/expert/l;

    .line 288
    invoke-virtual {v7, v4, v2}, Lnet/time4j/format/expert/x;->N(Lnet/time4j/engine/q;Ljava/lang/Object;)V

    .line 291
    iget-object v2, v0, Lnet/time4j/format/expert/k;->b:Lnet/time4j/engine/q;

    .line 293
    invoke-interface {v2}, Lnet/time4j/engine/q;->Y0()Ljava/lang/Object;

    .line 296
    move-result-object v4

    .line 297
    invoke-virtual {v7, v2, v4}, Lnet/time4j/format/expert/x;->N(Lnet/time4j/engine/q;Ljava/lang/Object;)V

    .line 300
    :goto_6
    invoke-virtual {v3, v1}, Lnet/time4j/format/expert/w;->m(I)V

    .line 303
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
    instance-of v1, p1, Lnet/time4j/format/expert/k;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_1

    .line 10
    check-cast p1, Lnet/time4j/format/expert/k;

    .line 12
    iget-object v1, p0, Lnet/time4j/format/expert/k;->b:Lnet/time4j/engine/q;

    .line 14
    iget-object v3, p1, Lnet/time4j/format/expert/k;->b:Lnet/time4j/engine/q;

    .line 16
    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

    .line 22
    iget v1, p0, Lnet/time4j/format/expert/k;->c:I

    .line 24
    iget v3, p1, Lnet/time4j/format/expert/k;->c:I

    .line 26
    if-ne v1, v3, :cond_1

    .line 28
    iget v1, p0, Lnet/time4j/format/expert/k;->d:I

    .line 30
    iget v3, p1, Lnet/time4j/format/expert/k;->d:I

    .line 32
    if-ne v1, v3, :cond_1

    .line 34
    invoke-direct {p0}, Lnet/time4j/format/expert/k;->h()Z

    .line 37
    move-result v1

    .line 38
    invoke-direct {p1}, Lnet/time4j/format/expert/k;->h()Z

    .line 41
    move-result p1

    .line 42
    if-ne v1, p1, :cond_1

    .line 44
    return v0

    .line 45
    :cond_1
    return v2
.end method

.method public f(Lnet/time4j/engine/p;Ljava/lang/Appendable;Lnet/time4j/engine/d;Ljava/util/Set;Z)I
    .locals 14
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
    move-object/from16 v2, p2

    .line 3
    iget-object v0, p0, Lnet/time4j/format/expert/k;->b:Lnet/time4j/engine/q;

    .line 5
    invoke-interface {p1, v0}, Lnet/time4j/engine/p;->v(Lnet/time4j/engine/q;)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/lang/Number;

    .line 11
    invoke-static {v0}, Lnet/time4j/format/expert/k;->i(Ljava/lang/Number;)Ljava/math/BigDecimal;

    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, Lnet/time4j/format/expert/k;->b:Lnet/time4j/engine/q;

    .line 17
    invoke-interface {p1, v1}, Lnet/time4j/engine/p;->i(Lnet/time4j/engine/q;)Ljava/lang/Object;

    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Ljava/lang/Number;

    .line 23
    invoke-static {v1}, Lnet/time4j/format/expert/k;->i(Ljava/lang/Number;)Ljava/math/BigDecimal;

    .line 26
    move-result-object v1

    .line 27
    iget-object v3, p0, Lnet/time4j/format/expert/k;->b:Lnet/time4j/engine/q;

    .line 29
    invoke-interface {p1, v3}, Lnet/time4j/engine/p;->p(Lnet/time4j/engine/q;)Ljava/lang/Object;

    .line 32
    move-result-object v3

    .line 33
    check-cast v3, Ljava/lang/Number;

    .line 35
    invoke-static {v3}, Lnet/time4j/format/expert/k;->i(Ljava/lang/Number;)Ljava/math/BigDecimal;

    .line 38
    move-result-object v3

    .line 39
    invoke-virtual {v0, v3}, Ljava/math/BigDecimal;->compareTo(Ljava/math/BigDecimal;)I

    .line 42
    move-result v4

    .line 43
    if-lez v4, :cond_0

    .line 45
    move-object v0, v3

    .line 46
    :cond_0
    invoke-virtual {v0, v1}, Ljava/math/BigDecimal;->subtract(Ljava/math/BigDecimal;)Ljava/math/BigDecimal;

    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {v3, v1}, Ljava/math/BigDecimal;->subtract(Ljava/math/BigDecimal;)Ljava/math/BigDecimal;

    .line 53
    move-result-object v1

    .line 54
    sget-object v3, Ljava/math/BigDecimal;->ONE:Ljava/math/BigDecimal;

    .line 56
    invoke-virtual {v1, v3}, Ljava/math/BigDecimal;->add(Ljava/math/BigDecimal;)Ljava/math/BigDecimal;

    .line 59
    move-result-object v1

    .line 60
    sget-object v6, Ljava/math/RoundingMode;->FLOOR:Ljava/math/RoundingMode;

    .line 62
    const/16 v3, 0x9

    .line 64
    invoke-virtual {v0, v1, v3, v6}, Ljava/math/BigDecimal;->divide(Ljava/math/BigDecimal;ILjava/math/RoundingMode;)Ljava/math/BigDecimal;

    .line 67
    move-result-object v0

    .line 68
    sget-object v1, Ljava/math/BigDecimal;->ZERO:Ljava/math/BigDecimal;

    .line 70
    invoke-virtual {v0, v1}, Ljava/math/BigDecimal;->compareTo(Ljava/math/BigDecimal;)I

    .line 73
    move-result v3

    .line 74
    if-nez v3, :cond_1

    .line 76
    :goto_0
    move-object v7, v1

    .line 77
    goto :goto_1

    .line 78
    :cond_1
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/b;->a(Ljava/math/BigDecimal;)Ljava/math/BigDecimal;

    .line 81
    move-result-object v1

    .line 82
    goto :goto_0

    .line 83
    :goto_1
    const/16 v8, 0x30

    .line 85
    if-eqz p5, :cond_2

    .line 87
    iget-char v0, p0, Lnet/time4j/format/expert/k;->f:C

    .line 89
    move-object/from16 v3, p3

    .line 91
    :goto_2
    move v9, v0

    .line 92
    goto :goto_3

    .line 93
    :cond_2
    sget-object v0, Lnet/time4j/format/a;->m:Lnet/time4j/engine/c;

    .line 95
    invoke-static {v8}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 98
    move-result-object v1

    .line 99
    move-object/from16 v3, p3

    .line 101
    invoke-interface {v3, v0, v1}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    move-result-object v0

    .line 105
    check-cast v0, Ljava/lang/Character;

    .line 107
    invoke-virtual {v0}, Ljava/lang/Character;->charValue()C

    .line 110
    move-result v0

    .line 111
    goto :goto_2

    .line 112
    :goto_3
    instance-of v0, v2, Ljava/lang/CharSequence;

    .line 114
    const/4 v10, -0x1

    .line 115
    if-eqz v0, :cond_3

    .line 117
    move-object v0, v2

    .line 118
    check-cast v0, Ljava/lang/CharSequence;

    .line 120
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 123
    move-result v0

    .line 124
    move v11, v0

    .line 125
    goto :goto_4

    .line 126
    :cond_3
    move v11, v10

    .line 127
    :goto_4
    invoke-virtual {v7}, Ljava/math/BigDecimal;->scale()I

    .line 130
    move-result v0

    .line 131
    const/4 v12, 0x1

    .line 132
    const/4 v13, 0x0

    .line 133
    if-nez v0, :cond_7

    .line 135
    iget v0, p0, Lnet/time4j/format/expert/k;->c:I

    .line 137
    if-lez v0, :cond_6

    .line 139
    invoke-direct {p0}, Lnet/time4j/format/expert/k;->h()Z

    .line 142
    move-result v0

    .line 143
    if-eqz v0, :cond_4

    .line 145
    iget-object v0, p0, Lnet/time4j/format/expert/k;->a:Lnet/time4j/format/expert/i;

    .line 147
    move-object v1, p1

    .line 148
    move-object/from16 v4, p4

    .line 150
    move/from16 v5, p5

    .line 152
    invoke-interface/range {v0 .. v5}, Lnet/time4j/format/expert/i;->f(Lnet/time4j/engine/p;Ljava/lang/Appendable;Lnet/time4j/engine/d;Ljava/util/Set;Z)I

    .line 155
    move p1, v12

    .line 156
    goto :goto_5

    .line 157
    :cond_4
    move p1, v13

    .line 158
    :goto_5
    iget v0, p0, Lnet/time4j/format/expert/k;->c:I

    .line 160
    if-ge v13, v0, :cond_5

    .line 162
    invoke-interface {v2, v9}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 165
    add-int/lit8 v13, v13, 0x1

    .line 167
    goto :goto_5

    .line 168
    :cond_5
    add-int v13, p1, v0

    .line 170
    :cond_6
    move-object/from16 v4, p4

    .line 172
    goto :goto_8

    .line 173
    :cond_7
    invoke-direct {p0}, Lnet/time4j/format/expert/k;->h()Z

    .line 176
    move-result v0

    .line 177
    if-eqz v0, :cond_8

    .line 179
    iget-object v0, p0, Lnet/time4j/format/expert/k;->a:Lnet/time4j/format/expert/i;

    .line 181
    move-object v1, p1

    .line 182
    move-object/from16 v3, p3

    .line 184
    move-object/from16 v4, p4

    .line 186
    move/from16 v5, p5

    .line 188
    invoke-interface/range {v0 .. v5}, Lnet/time4j/format/expert/i;->f(Lnet/time4j/engine/p;Ljava/lang/Appendable;Lnet/time4j/engine/d;Ljava/util/Set;Z)I

    .line 191
    move v13, v12

    .line 192
    goto :goto_6

    .line 193
    :cond_8
    move-object/from16 v4, p4

    .line 195
    :goto_6
    invoke-virtual {v7}, Ljava/math/BigDecimal;->scale()I

    .line 198
    move-result p1

    .line 199
    iget v0, p0, Lnet/time4j/format/expert/k;->c:I

    .line 201
    invoke-static {p1, v0}, Ljava/lang/Math;->max(II)I

    .line 204
    move-result p1

    .line 205
    iget v0, p0, Lnet/time4j/format/expert/k;->d:I

    .line 207
    invoke-static {p1, v0}, Ljava/lang/Math;->min(II)I

    .line 210
    move-result p1

    .line 211
    invoke-virtual {v7, p1, v6}, Ljava/math/BigDecimal;->setScale(ILjava/math/RoundingMode;)Ljava/math/BigDecimal;

    .line 214
    move-result-object p1

    .line 215
    invoke-virtual {p1}, Ljava/math/BigDecimal;->toPlainString()Ljava/lang/String;

    .line 218
    move-result-object p1

    .line 219
    sub-int/2addr v9, v8

    .line 220
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 223
    move-result v0

    .line 224
    const/4 v1, 0x2

    .line 225
    :goto_7
    if-ge v1, v0, :cond_9

    .line 227
    invoke-virtual {p1, v1}, Ljava/lang/String;->charAt(I)C

    .line 230
    move-result v3

    .line 231
    add-int/2addr v3, v9

    .line 232
    int-to-char v3, v3

    .line 233
    invoke-interface {v2, v3}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 236
    add-int/lit8 v13, v13, 0x1

    .line 238
    add-int/lit8 v1, v1, 0x1

    .line 240
    goto :goto_7

    .line 241
    :cond_9
    :goto_8
    if-eq v11, v10, :cond_a

    .line 243
    if-le v13, v12, :cond_a

    .line 245
    if-eqz v4, :cond_a

    .line 247
    new-instance p1, Lnet/time4j/format/expert/h;

    .line 249
    iget-object v0, p0, Lnet/time4j/format/expert/k;->b:Lnet/time4j/engine/q;

    .line 251
    add-int/lit8 v1, v11, 0x1

    .line 253
    add-int/2addr v11, v13

    .line 254
    invoke-direct {p1, v0, v1, v11}, Lnet/time4j/format/expert/h;-><init>(Lnet/time4j/engine/q;II)V

    .line 257
    invoke-interface {v4, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 260
    :cond_a
    return v13
.end method

.method public hashCode()I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/format/expert/k;->b:Lnet/time4j/engine/q;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x7

    .line 9
    iget v1, p0, Lnet/time4j/format/expert/k;->c:I

    .line 11
    iget v2, p0, Lnet/time4j/format/expert/k;->d:I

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

.method j(Lnet/time4j/engine/r;Lnet/time4j/engine/r;)Lnet/time4j/engine/r;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/r<",
            "*>;",
            "Lnet/time4j/engine/r<",
            "*>;)",
            "Lnet/time4j/engine/r<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/format/expert/l;->FRACTION:Lnet/time4j/format/expert/l;

    .line 3
    invoke-virtual {p2, v0}, Lnet/time4j/engine/r;->o(Lnet/time4j/engine/q;)Z

    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_0

    .line 9
    return-object p1

    .line 10
    :cond_0
    invoke-virtual {p2, v0}, Lnet/time4j/engine/r;->v(Lnet/time4j/engine/q;)Ljava/lang/Object;

    .line 13
    move-result-object v1

    .line 14
    check-cast v1, Ljava/math/BigDecimal;

    .line 16
    iget-object v2, p0, Lnet/time4j/format/expert/k;->b:Lnet/time4j/engine/q;

    .line 18
    invoke-virtual {p1, v2}, Lnet/time4j/engine/r;->i(Lnet/time4j/engine/q;)Ljava/lang/Object;

    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Ljava/lang/Integer;

    .line 24
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 27
    move-result v2

    .line 28
    iget-object v3, p0, Lnet/time4j/format/expert/k;->b:Lnet/time4j/engine/q;

    .line 30
    invoke-virtual {p1, v3}, Lnet/time4j/engine/r;->p(Lnet/time4j/engine/q;)Ljava/lang/Object;

    .line 33
    move-result-object v3

    .line 34
    check-cast v3, Ljava/lang/Integer;

    .line 36
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 39
    move-result v3

    .line 40
    invoke-direct {p0, v1, v2, v3}, Lnet/time4j/format/expert/k;->g(Ljava/math/BigDecimal;II)I

    .line 43
    move-result v1

    .line 44
    const/4 v2, 0x0

    .line 45
    invoke-virtual {p2, v0, v2}, Lnet/time4j/engine/r;->J(Lnet/time4j/engine/q;Ljava/lang/Object;)Lnet/time4j/engine/r;

    .line 48
    iget-object v0, p0, Lnet/time4j/format/expert/k;->b:Lnet/time4j/engine/q;

    .line 50
    invoke-virtual {p2, v0, v1}, Lnet/time4j/engine/r;->H(Lnet/time4j/engine/q;I)Lnet/time4j/engine/r;

    .line 53
    iget-object p2, p0, Lnet/time4j/format/expert/k;->b:Lnet/time4j/engine/q;

    .line 55
    invoke-virtual {p1, p2, v1}, Lnet/time4j/engine/r;->H(Lnet/time4j/engine/q;I)Lnet/time4j/engine/r;

    .line 58
    move-result-object p1

    .line 59
    return-object p1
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
    const-class v1, Lnet/time4j/format/expert/k;

    .line 10
    const-string v2, "[element="

    .line 12
    invoke-static {v1, v0, v2}, Landroidx/datastore/preferences/protobuf/m2;->a(Ljava/lang/Class;Ljava/lang/StringBuilder;Ljava/lang/String;)V

    .line 15
    iget-object v1, p0, Lnet/time4j/format/expert/k;->b:Lnet/time4j/engine/q;

    .line 17
    invoke-interface {v1}, Lnet/time4j/engine/q;->name()Ljava/lang/String;

    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    const-string v1, ", min-digits="

    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    iget v1, p0, Lnet/time4j/format/expert/k;->c:I

    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 34
    const-string v1, ", max-digits="

    .line 36
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    iget v1, p0, Lnet/time4j/format/expert/k;->d:I

    .line 41
    const/16 v2, 0x5d

    .line 43
    invoke-static {v0, v1, v2}, Landroidx/collection/j0;->a(Ljava/lang/StringBuilder;IC)Ljava/lang/String;

    .line 46
    move-result-object v0

    .line 47
    return-object v0
.end method
