.class final enum Lnet/time4j/format/expert/h0;
.super Ljava/lang/Enum;
.source "TimezoneIDProcessor.java"

# interfaces
.implements Lnet/time4j/format/expert/i;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lnet/time4j/format/expert/h0;",
        ">;",
        "Lnet/time4j/format/expert/i<",
        "Lnet/time4j/tz/k;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lnet/time4j/format/expert/h0;

.field public static final enum INSTANCE:Lnet/time4j/format/expert/h0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/format/expert/h0;

    .line 3
    const-string v1, "INSTANCE"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Lnet/time4j/format/expert/h0;->INSTANCE:Lnet/time4j/format/expert/h0;

    .line 11
    filled-new-array {v0}, [Lnet/time4j/format/expert/h0;

    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lnet/time4j/format/expert/h0;->$VALUES:[Lnet/time4j/format/expert/h0;

    .line 17
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 4
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lnet/time4j/format/expert/h0;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lnet/time4j/format/expert/h0;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lnet/time4j/format/expert/h0;

    .line 9
    return-object p0
.end method

.method public static values()[Lnet/time4j/format/expert/h0;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/format/expert/h0;->$VALUES:[Lnet/time4j/format/expert/h0;

    .line 3
    invoke-virtual {v0}, [Lnet/time4j/format/expert/h0;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lnet/time4j/format/expert/h0;

    .line 9
    return-object v0
.end method


# virtual methods
.method public a()Lnet/time4j/engine/q;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lnet/time4j/engine/q<",
            "Lnet/time4j/tz/k;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/format/expert/f0;->TIMEZONE_ID:Lnet/time4j/format/expert/f0;

    .line 3
    return-object v0
.end method

.method public b(Lnet/time4j/engine/q;)Lnet/time4j/format/expert/i;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/q<",
            "Lnet/time4j/tz/k;",
            ">;)",
            "Lnet/time4j/format/expert/i<",
            "Lnet/time4j/tz/k;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object p1, Lnet/time4j/format/expert/h0;->INSTANCE:Lnet/time4j/format/expert/h0;

    .line 3
    return-object p1
.end method

.method public c(Lnet/time4j/format/expert/c;Lnet/time4j/engine/d;I)Lnet/time4j/format/expert/i;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/format/expert/c<",
            "*>;",
            "Lnet/time4j/engine/d;",
            "I)",
            "Lnet/time4j/format/expert/i<",
            "Lnet/time4j/tz/k;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object p1, Lnet/time4j/format/expert/h0;->INSTANCE:Lnet/time4j/format/expert/h0;

    .line 3
    return-object p1
.end method

.method public d(Ljava/lang/CharSequence;Lnet/time4j/format/expert/w;Lnet/time4j/engine/d;Lnet/time4j/format/expert/x;Z)V
    .locals 11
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
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p2}, Lnet/time4j/format/expert/w;->f()I

    .line 8
    move-result v1

    .line 9
    if-lt v1, v0, :cond_0

    .line 11
    const-string p1, "Missing timezone name."

    .line 13
    invoke-virtual {p2, v1, p1}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 16
    return-void

    .line 17
    :cond_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 19
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    move v3, v1

    .line 23
    :goto_0
    const/16 v4, 0x2d

    .line 25
    if-ge v3, v0, :cond_4

    .line 27
    invoke-interface {p1, v3}, Ljava/lang/CharSequence;->charAt(I)C

    .line 30
    move-result v5

    .line 31
    const/16 v6, 0x61

    .line 33
    if-lt v5, v6, :cond_1

    .line 35
    const/16 v6, 0x7a

    .line 37
    if-le v5, v6, :cond_3

    .line 39
    :cond_1
    const/16 v6, 0x41

    .line 41
    if-lt v5, v6, :cond_2

    .line 43
    const/16 v6, 0x5a

    .line 45
    if-le v5, v6, :cond_3

    .line 47
    :cond_2
    if-eq v5, v4, :cond_3

    .line 49
    const/16 v6, 0x5f

    .line 51
    if-eq v5, v6, :cond_3

    .line 53
    const/16 v6, 0x2f

    .line 55
    if-ne v5, v6, :cond_4

    .line 57
    :cond_3
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 60
    add-int/lit8 v3, v3, 0x1

    .line 62
    goto :goto_0

    .line 63
    :cond_4
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->length()I

    .line 66
    move-result v5

    .line 67
    add-int/lit8 v5, v5, -0x1

    .line 69
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->charAt(I)C

    .line 72
    move-result v5

    .line 73
    invoke-static {v5}, Ljava/lang/Character;->isLetter(C)Z

    .line 76
    move-result v5

    .line 77
    if-nez v5, :cond_5

    .line 79
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->length()I

    .line 82
    move-result v5

    .line 83
    add-int/lit8 v5, v5, -0x1

    .line 85
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->deleteCharAt(I)Ljava/lang/StringBuilder;

    .line 88
    add-int/lit8 v3, v3, -0x1

    .line 90
    :cond_5
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 93
    move-result-object v2

    .line 94
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 97
    move-result v5

    .line 98
    if-eqz v5, :cond_6

    .line 100
    const-string p1, "Missing valid timezone id."

    .line 102
    invoke-virtual {p2, v1, p1}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 105
    return-void

    .line 106
    :cond_6
    const-string v5, "Etc/GMT"

    .line 108
    invoke-virtual {v2, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 111
    move-result v5

    .line 112
    if-eqz v5, :cond_7

    .line 114
    const-string p1, "Inverse Etc/GMT-Offsets are not supported, use UTC-Offsets instead."

    .line 116
    invoke-virtual {p2, v1, p1}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 119
    return-void

    .line 120
    :cond_7
    const-string v5, "Z"

    .line 122
    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 125
    move-result v5

    .line 126
    if-eqz v5, :cond_8

    .line 128
    sget-object p1, Lnet/time4j/format/expert/f0;->TIMEZONE_OFFSET:Lnet/time4j/format/expert/f0;

    .line 130
    sget-object p3, Lnet/time4j/tz/p;->k:Lnet/time4j/tz/p;

    .line 132
    invoke-virtual {p4, p1, p3}, Lnet/time4j/format/expert/x;->N(Lnet/time4j/engine/q;Ljava/lang/Object;)V

    .line 135
    invoke-virtual {p2, v3}, Lnet/time4j/format/expert/w;->m(I)V

    .line 138
    return-void

    .line 139
    :cond_8
    const-string v5, "UTC"

    .line 141
    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 144
    move-result v5

    .line 145
    if-nez v5, :cond_d

    .line 147
    const-string v5, "GMT"

    .line 149
    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 152
    move-result v5

    .line 153
    if-nez v5, :cond_d

    .line 155
    const-string v5, "UT"

    .line 157
    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 160
    move-result v5

    .line 161
    if-eqz v5, :cond_9

    .line 163
    goto :goto_2

    .line 164
    :cond_9
    const-string p1, "INCLUDE_ALIAS"

    .line 166
    invoke-static {p1}, Lnet/time4j/tz/l;->A(Ljava/lang/String;)Ljava/util/List;

    .line 169
    move-result-object p1

    .line 170
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 173
    move-result p3

    .line 174
    add-int/lit8 p3, p3, -0x1

    .line 176
    const/4 v0, 0x0

    .line 177
    :goto_1
    if-gt v0, p3, :cond_c

    .line 179
    add-int v4, v0, p3

    .line 181
    ushr-int/lit8 v4, v4, 0x1

    .line 183
    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 186
    move-result-object v5

    .line 187
    check-cast v5, Lnet/time4j/tz/k;

    .line 189
    invoke-interface {v5}, Lnet/time4j/tz/k;->b()Ljava/lang/String;

    .line 192
    move-result-object v6

    .line 193
    invoke-virtual {v6, v2}, Ljava/lang/String;->compareTo(Ljava/lang/String;)I

    .line 196
    move-result v6

    .line 197
    if-gez v6, :cond_a

    .line 199
    add-int/lit8 v4, v4, 0x1

    .line 201
    move v0, v4

    .line 202
    goto :goto_1

    .line 203
    :cond_a
    if-lez v6, :cond_b

    .line 205
    add-int/lit8 v4, v4, -0x1

    .line 207
    move p3, v4

    .line 208
    goto :goto_1

    .line 209
    :cond_b
    sget-object p1, Lnet/time4j/format/expert/f0;->TIMEZONE_ID:Lnet/time4j/format/expert/f0;

    .line 211
    invoke-virtual {p4, p1, v5}, Lnet/time4j/format/expert/x;->N(Lnet/time4j/engine/q;Ljava/lang/Object;)V

    .line 214
    invoke-virtual {p2, v3}, Lnet/time4j/format/expert/w;->m(I)V

    .line 217
    return-void

    .line 218
    :cond_c
    const-string p1, "Cannot parse to timezone id: "

    .line 220
    invoke-virtual {p1, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 223
    move-result-object p1

    .line 224
    invoke-virtual {p2, v1, p1}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 227
    return-void

    .line 228
    :cond_d
    :goto_2
    if-le v0, v3, :cond_f

    .line 230
    invoke-interface {p1, v3}, Ljava/lang/CharSequence;->charAt(I)C

    .line 233
    move-result v0

    .line 234
    const/16 v1, 0x2b

    .line 236
    if-eq v0, v1, :cond_e

    .line 238
    if-ne v0, v4, :cond_f

    .line 240
    :cond_e
    invoke-virtual {p2, v3}, Lnet/time4j/format/expert/w;->m(I)V

    .line 243
    sget-object v5, Lnet/time4j/format/expert/j0;->f:Lnet/time4j/format/expert/j0;

    .line 245
    move-object v6, p1

    .line 246
    move-object v7, p2

    .line 247
    move-object v8, p3

    .line 248
    move-object v9, p4

    .line 249
    move/from16 v10, p5

    .line 251
    invoke-virtual/range {v5 .. v10}, Lnet/time4j/format/expert/j0;->d(Ljava/lang/CharSequence;Lnet/time4j/format/expert/w;Lnet/time4j/engine/d;Lnet/time4j/format/expert/x;Z)V

    .line 254
    return-void

    .line 255
    :cond_f
    sget-object p1, Lnet/time4j/format/expert/f0;->TIMEZONE_OFFSET:Lnet/time4j/format/expert/f0;

    .line 257
    sget-object p3, Lnet/time4j/tz/p;->k:Lnet/time4j/tz/p;

    .line 259
    invoke-virtual {p4, p1, p3}, Lnet/time4j/format/expert/x;->N(Lnet/time4j/engine/q;Ljava/lang/Object;)V

    .line 262
    invoke-virtual {p2, v3}, Lnet/time4j/format/expert/w;->m(I)V

    .line 265
    return-void
.end method

.method public e()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public f(Lnet/time4j/engine/p;Ljava/lang/Appendable;Lnet/time4j/engine/d;Ljava/util/Set;Z)I
    .locals 1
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
    invoke-interface {p1}, Lnet/time4j/engine/p;->f()Z

    .line 4
    move-result p3

    .line 5
    if-eqz p3, :cond_2

    .line 7
    instance-of p3, p2, Ljava/lang/CharSequence;

    .line 9
    const/4 p5, -0x1

    .line 10
    if-eqz p3, :cond_0

    .line 12
    move-object p3, p2

    .line 13
    check-cast p3, Ljava/lang/CharSequence;

    .line 15
    invoke-interface {p3}, Ljava/lang/CharSequence;->length()I

    .line 18
    move-result p3

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move p3, p5

    .line 21
    :goto_0
    invoke-interface {p1}, Lnet/time4j/engine/p;->x()Lnet/time4j/tz/k;

    .line 24
    move-result-object p1

    .line 25
    invoke-interface {p1}, Lnet/time4j/tz/k;->b()Ljava/lang/String;

    .line 28
    move-result-object p1

    .line 29
    invoke-interface {p2, p1}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 32
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 35
    move-result p1

    .line 36
    if-eq p3, p5, :cond_1

    .line 38
    if-lez p1, :cond_1

    .line 40
    if-eqz p4, :cond_1

    .line 42
    new-instance p2, Lnet/time4j/format/expert/h;

    .line 44
    sget-object p5, Lnet/time4j/format/expert/f0;->TIMEZONE_ID:Lnet/time4j/format/expert/f0;

    .line 46
    add-int v0, p3, p1

    .line 48
    invoke-direct {p2, p5, p3, v0}, Lnet/time4j/format/expert/h;-><init>(Lnet/time4j/engine/q;II)V

    .line 51
    invoke-interface {p4, p2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 54
    :cond_1
    return p1

    .line 55
    :cond_2
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 57
    new-instance p3, Ljava/lang/StringBuilder;

    .line 59
    const-string p4, "Cannot extract timezone id from: "

    .line 61
    invoke-direct {p3, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 64
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 67
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    move-result-object p1

    .line 71
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 74
    throw p2
.end method
