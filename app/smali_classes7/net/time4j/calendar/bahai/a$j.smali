.class Lnet/time4j/calendar/bahai/a$j;
.super Ljava/lang/Object;
.source "BadiCalendar.java"

# interfaces
.implements Lnet/time4j/engine/u;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lnet/time4j/calendar/bahai/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "j"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lnet/time4j/engine/u<",
        "Lnet/time4j/calendar/bahai/a;",
        ">;"
    }
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method constructor <init>(Lnet/time4j/calendar/bahai/a$a;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Lnet/time4j/engine/x;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lnet/time4j/engine/x<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public b(Lnet/time4j/base/e;Lnet/time4j/engine/d;)Lnet/time4j/calendar/bahai/a;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/base/e<",
            "*>;",
            "Lnet/time4j/engine/d;",
            ")",
            "Lnet/time4j/calendar/bahai/a;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/format/a;->d:Lnet/time4j/engine/c;

    .line 3
    invoke-interface {p2, v0}, Lnet/time4j/engine/d;->c(Lnet/time4j/engine/c;)Z

    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 9
    invoke-interface {p2, v0}, Lnet/time4j/engine/d;->a(Lnet/time4j/engine/c;)Ljava/lang/Object;

    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lnet/time4j/tz/k;

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    sget-object v0, Lnet/time4j/format/a;->f:Lnet/time4j/engine/c;

    .line 18
    sget-object v1, Lnet/time4j/format/g;->SMART:Lnet/time4j/format/g;

    .line 20
    invoke-interface {p2, v0, v1}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Lnet/time4j/format/g;

    .line 26
    invoke-virtual {v0}, Lnet/time4j/format/g;->a()Z

    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_1

    .line 32
    invoke-static {}, Lnet/time4j/tz/l;->e0()Lnet/time4j/tz/l;

    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Lnet/time4j/tz/l;->G()Lnet/time4j/tz/k;

    .line 39
    move-result-object v0

    .line 40
    :goto_0
    sget-object v1, Lnet/time4j/format/a;->u:Lnet/time4j/engine/c;

    .line 42
    invoke-virtual {p0}, Lnet/time4j/calendar/bahai/a$j;->p()Lnet/time4j/engine/g0;

    .line 45
    move-result-object v2

    .line 46
    invoke-interface {p2, v1, v2}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    move-result-object p2

    .line 50
    check-cast p2, Lnet/time4j/engine/g0;

    .line 52
    invoke-interface {p1}, Lnet/time4j/base/e;->a()Lnet/time4j/base/f;

    .line 55
    move-result-object p1

    .line 56
    invoke-static {p1}, Lnet/time4j/d0;->B0(Lnet/time4j/base/f;)Lnet/time4j/d0;

    .line 59
    move-result-object p1

    .line 60
    invoke-static {}, Lnet/time4j/calendar/bahai/a;->x0()Lnet/time4j/engine/j0;

    .line 63
    move-result-object v1

    .line 64
    invoke-virtual {p1, v1, v0, p2}, Lnet/time4j/d0;->i1(Lnet/time4j/engine/x;Lnet/time4j/tz/k;Lnet/time4j/engine/g0;)Lnet/time4j/u;

    .line 67
    move-result-object p1

    .line 68
    invoke-virtual {p1}, Lnet/time4j/u;->k()Ljava/lang/Object;

    .line 71
    move-result-object p1

    .line 72
    check-cast p1, Lnet/time4j/calendar/bahai/a;

    .line 74
    return-object p1

    .line 75
    :cond_1
    const/4 p1, 0x0

    .line 76
    return-object p1
.end method

.method public c(Lnet/time4j/engine/r;Lnet/time4j/engine/d;ZZ)Lnet/time4j/calendar/bahai/a;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/r<",
            "*>;",
            "Lnet/time4j/engine/d;",
            "ZZ)",
            "Lnet/time4j/calendar/bahai/a;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object p2, Lnet/time4j/calendar/bahai/a;->q:Lnet/time4j/engine/q;

    .line 3
    invoke-virtual {p1, p2}, Lnet/time4j/engine/r;->s(Lnet/time4j/engine/q;)I

    .line 6
    move-result p2

    .line 7
    const/4 p3, 0x0

    .line 8
    const/4 p4, 0x1

    .line 9
    const/high16 v0, -0x80000000

    .line 11
    if-ne p2, v0, :cond_0

    .line 13
    move p2, p4

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    if-lt p2, p4, :cond_16

    .line 17
    const/4 v1, 0x3

    .line 18
    if-le p2, v1, :cond_1

    .line 20
    goto/16 :goto_8

    .line 22
    :cond_1
    :goto_0
    sget-object v1, Lnet/time4j/calendar/bahai/a;->r:Lnet/time4j/calendar/o0;

    .line 24
    invoke-virtual {p1, v1}, Lnet/time4j/engine/r;->s(Lnet/time4j/engine/q;)I

    .line 27
    move-result v1

    .line 28
    const/16 v2, 0x13

    .line 30
    const/4 v3, 0x0

    .line 31
    if-ne v1, v0, :cond_2

    .line 33
    move v4, v3

    .line 34
    goto :goto_1

    .line 35
    :cond_2
    if-lt v1, p4, :cond_15

    .line 37
    if-le v1, v2, :cond_3

    .line 39
    goto/16 :goto_7

    .line 41
    :cond_3
    move v4, p4

    .line 42
    :goto_1
    sget-object v5, Lnet/time4j/calendar/bahai/a;->s:Lnet/time4j/format/v;

    .line 44
    invoke-virtual {p1, v5}, Lnet/time4j/engine/r;->s(Lnet/time4j/engine/q;)I

    .line 47
    move-result v5

    .line 48
    if-ne v5, v0, :cond_5

    .line 50
    sget-object p2, Lnet/time4j/calendar/bahai/a;->p:Lnet/time4j/calendar/o0;

    .line 52
    invoke-virtual {p1, p2}, Lnet/time4j/engine/r;->o(Lnet/time4j/engine/q;)Z

    .line 55
    move-result v1

    .line 56
    if-eqz v1, :cond_4

    .line 58
    invoke-static {}, Lnet/time4j/calendar/bahai/a;->G0()Lnet/time4j/engine/j0;

    .line 61
    move-result-object v1

    .line 62
    invoke-virtual {v1}, Lnet/time4j/engine/j0;->n0()Lnet/time4j/engine/m0;

    .line 65
    move-result-object v1

    .line 66
    check-cast v1, Lnet/time4j/calendar/bahai/a;

    .line 68
    invoke-virtual {p1, p2}, Lnet/time4j/engine/r;->s(Lnet/time4j/engine/q;)I

    .line 71
    move-result v4

    .line 72
    invoke-virtual {v1, p2, v4}, Lnet/time4j/engine/r;->H(Lnet/time4j/engine/q;I)Lnet/time4j/engine/r;

    .line 75
    move-result-object p2

    .line 76
    check-cast p2, Lnet/time4j/calendar/bahai/a;

    .line 78
    invoke-virtual {p2}, Lnet/time4j/calendar/bahai/a;->Q0()I

    .line 81
    move-result v1

    .line 82
    invoke-virtual {p2}, Lnet/time4j/calendar/bahai/a;->W0()I

    .line 85
    move-result v4

    .line 86
    invoke-virtual {p2}, Lnet/time4j/calendar/bahai/a;->Y0()I

    .line 89
    move-result v5

    .line 90
    move p2, v2

    .line 91
    move v2, v4

    .line 92
    goto :goto_2

    .line 93
    :cond_4
    sget-object p2, Lnet/time4j/engine/p0;->ERROR_MESSAGE:Lnet/time4j/engine/p0;

    .line 95
    const-string p4, "Missing year-of-vahid."

    .line 97
    invoke-virtual {p1, p2, p4}, Lnet/time4j/engine/r;->J(Lnet/time4j/engine/q;Ljava/lang/Object;)Lnet/time4j/engine/r;

    .line 100
    return-object p3

    .line 101
    :cond_5
    if-nez v4, :cond_6

    .line 103
    sget-object p2, Lnet/time4j/engine/p0;->ERROR_MESSAGE:Lnet/time4j/engine/p0;

    .line 105
    const-string p4, "Missing vahid cycle."

    .line 107
    invoke-virtual {p1, p2, p4}, Lnet/time4j/engine/r;->J(Lnet/time4j/engine/q;Ljava/lang/Object;)Lnet/time4j/engine/r;

    .line 110
    return-object p3

    .line 111
    :cond_6
    if-lt v5, p4, :cond_14

    .line 113
    if-le v5, v2, :cond_7

    .line 115
    goto/16 :goto_6

    .line 117
    :cond_7
    move v10, v1

    .line 118
    move v1, p2

    .line 119
    move p2, v2

    .line 120
    move v2, v10

    .line 121
    :goto_2
    sget-object v4, Lnet/time4j/calendar/bahai/a;->t:Lnet/time4j/calendar/o0;

    .line 123
    invoke-virtual {p1, v4}, Lnet/time4j/engine/r;->o(Lnet/time4j/engine/q;)Z

    .line 126
    move-result v6

    .line 127
    const-string v7, "Invalid Badi date."

    .line 129
    if-eqz v6, :cond_9

    .line 131
    invoke-virtual {p1, v4}, Lnet/time4j/engine/r;->v(Lnet/time4j/engine/q;)Ljava/lang/Object;

    .line 134
    move-result-object v0

    .line 135
    check-cast v0, Lnet/time4j/calendar/bahai/e;

    .line 137
    invoke-virtual {v0}, Lnet/time4j/calendar/bahai/e;->d()I

    .line 140
    move-result v4

    .line 141
    sget-object v0, Lnet/time4j/calendar/bahai/a;->v:Lnet/time4j/calendar/o0;

    .line 143
    invoke-virtual {p1, v0}, Lnet/time4j/engine/r;->s(Lnet/time4j/engine/q;)I

    .line 146
    move-result v0

    .line 147
    if-lt v0, p4, :cond_8

    .line 149
    if-gt v0, p2, :cond_8

    .line 151
    move v3, v5

    .line 152
    move v5, v0

    .line 153
    new-instance v0, Lnet/time4j/calendar/bahai/a;

    .line 155
    const/4 v6, 0x0

    .line 156
    invoke-direct/range {v0 .. v6}, Lnet/time4j/calendar/bahai/a;-><init>(IIIIILnet/time4j/calendar/bahai/a$a;)V

    .line 159
    return-object v0

    .line 160
    :cond_8
    sget-object p2, Lnet/time4j/engine/p0;->ERROR_MESSAGE:Lnet/time4j/engine/p0;

    .line 162
    invoke-virtual {p1, p2, v7}, Lnet/time4j/engine/r;->J(Lnet/time4j/engine/q;Ljava/lang/Object;)Lnet/time4j/engine/r;

    .line 165
    return-object p3

    .line 166
    :cond_9
    move v4, v3

    .line 167
    move v3, v5

    .line 168
    sget-object v5, Lnet/time4j/calendar/bahai/a;->u:Lnet/time4j/engine/q;

    .line 170
    invoke-virtual {p1, v5}, Lnet/time4j/engine/r;->o(Lnet/time4j/engine/q;)Z

    .line 173
    move-result v5

    .line 174
    const/4 v6, 0x4

    .line 175
    const/4 v8, 0x5

    .line 176
    if-eqz v5, :cond_c

    .line 178
    sget-object p2, Lnet/time4j/calendar/bahai/a;->v:Lnet/time4j/calendar/o0;

    .line 180
    invoke-virtual {p1, p2}, Lnet/time4j/engine/r;->s(Lnet/time4j/engine/q;)I

    .line 183
    move-result v5

    .line 184
    if-lt v5, p4, :cond_b

    .line 186
    invoke-static {v1, v2, v3}, Lnet/time4j/calendar/bahai/a;->d1(III)Z

    .line 189
    move-result p2

    .line 190
    if-eqz p2, :cond_a

    .line 192
    move v6, v8

    .line 193
    :cond_a
    if-gt v5, v6, :cond_b

    .line 195
    new-instance v0, Lnet/time4j/calendar/bahai/a;

    .line 197
    const/4 v4, 0x0

    .line 198
    const/4 v6, 0x0

    .line 199
    invoke-direct/range {v0 .. v6}, Lnet/time4j/calendar/bahai/a;-><init>(IIIIILnet/time4j/calendar/bahai/a$a;)V

    .line 202
    return-object v0

    .line 203
    :cond_b
    sget-object p2, Lnet/time4j/engine/p0;->ERROR_MESSAGE:Lnet/time4j/engine/p0;

    .line 205
    invoke-virtual {p1, p2, v7}, Lnet/time4j/engine/r;->J(Lnet/time4j/engine/q;Ljava/lang/Object;)Lnet/time4j/engine/r;

    .line 208
    return-object p3

    .line 209
    :cond_c
    sget-object v5, Lnet/time4j/calendar/bahai/a;->w:Lnet/time4j/calendar/o0;

    .line 211
    invoke-virtual {p1, v5}, Lnet/time4j/engine/r;->s(Lnet/time4j/engine/q;)I

    .line 214
    move-result v5

    .line 215
    invoke-static {v1, v2, v3}, Lnet/time4j/calendar/bahai/a;->d1(III)Z

    .line 218
    move-result v9

    .line 219
    if-eq v5, v0, :cond_13

    .line 221
    if-lt v5, p4, :cond_12

    .line 223
    if-eqz v9, :cond_d

    .line 225
    const/16 v0, 0x16e

    .line 227
    goto :goto_3

    .line 228
    :cond_d
    const/16 v0, 0x16d

    .line 230
    :goto_3
    if-gt v5, v0, :cond_12

    .line 232
    const/16 p1, 0x156

    .line 234
    if-gt v5, p1, :cond_e

    .line 236
    sub-int/2addr v5, p4

    .line 237
    div-int/lit8 p1, v5, 0x13

    .line 239
    add-int/2addr p1, p4

    .line 240
    rem-int/2addr v5, p2

    .line 241
    add-int/2addr v5, p4

    .line 242
    move v4, p1

    .line 243
    goto :goto_5

    .line 244
    :cond_e
    if-eqz v9, :cond_f

    .line 246
    move p3, v8

    .line 247
    goto :goto_4

    .line 248
    :cond_f
    move p3, v6

    .line 249
    :goto_4
    add-int/2addr p3, p1

    .line 250
    if-gt v5, p3, :cond_10

    .line 252
    sub-int/2addr v5, p1

    .line 253
    goto :goto_5

    .line 254
    :cond_10
    if-eqz v9, :cond_11

    .line 256
    move v6, v8

    .line 257
    :cond_11
    sub-int/2addr v5, v6

    .line 258
    sub-int/2addr v5, p1

    .line 259
    move v4, p2

    .line 260
    :goto_5
    new-instance v0, Lnet/time4j/calendar/bahai/a;

    .line 262
    const/4 v6, 0x0

    .line 263
    invoke-direct/range {v0 .. v6}, Lnet/time4j/calendar/bahai/a;-><init>(IIIIILnet/time4j/calendar/bahai/a$a;)V

    .line 266
    return-object v0

    .line 267
    :cond_12
    sget-object p2, Lnet/time4j/engine/p0;->ERROR_MESSAGE:Lnet/time4j/engine/p0;

    .line 269
    invoke-virtual {p1, p2, v7}, Lnet/time4j/engine/r;->J(Lnet/time4j/engine/q;Ljava/lang/Object;)Lnet/time4j/engine/r;

    .line 272
    :cond_13
    return-object p3

    .line 273
    :cond_14
    :goto_6
    sget-object p2, Lnet/time4j/engine/p0;->ERROR_MESSAGE:Lnet/time4j/engine/p0;

    .line 275
    new-instance p4, Ljava/lang/StringBuilder;

    .line 277
    const-string v0, "Badi year-of-vahid out of range: "

    .line 279
    invoke-direct {p4, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 282
    invoke-virtual {p4, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 285
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 288
    move-result-object p4

    .line 289
    invoke-virtual {p1, p2, p4}, Lnet/time4j/engine/r;->J(Lnet/time4j/engine/q;Ljava/lang/Object;)Lnet/time4j/engine/r;

    .line 292
    return-object p3

    .line 293
    :cond_15
    :goto_7
    sget-object p2, Lnet/time4j/engine/p0;->ERROR_MESSAGE:Lnet/time4j/engine/p0;

    .line 295
    new-instance p4, Ljava/lang/StringBuilder;

    .line 297
    const-string v0, "Vahid cycle out of range: "

    .line 299
    invoke-direct {p4, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 302
    invoke-virtual {p4, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 305
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 308
    move-result-object p4

    .line 309
    invoke-virtual {p1, p2, p4}, Lnet/time4j/engine/r;->J(Lnet/time4j/engine/q;Ljava/lang/Object;)Lnet/time4j/engine/r;

    .line 312
    return-object p3

    .line 313
    :cond_16
    :goto_8
    sget-object p4, Lnet/time4j/engine/p0;->ERROR_MESSAGE:Lnet/time4j/engine/p0;

    .line 315
    new-instance v0, Ljava/lang/StringBuilder;

    .line 317
    const-string v1, "Major cycle out of range: "

    .line 319
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 322
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 325
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 328
    move-result-object p2

    .line 329
    invoke-virtual {p1, p4, p2}, Lnet/time4j/engine/r;->J(Lnet/time4j/engine/q;Ljava/lang/Object;)Lnet/time4j/engine/r;

    .line 332
    return-object p3
.end method

.method public bridge synthetic d(Lnet/time4j/engine/r;Lnet/time4j/engine/d;ZZ)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lnet/time4j/calendar/bahai/a$j;->c(Lnet/time4j/engine/r;Lnet/time4j/engine/d;ZZ)Lnet/time4j/calendar/bahai/a;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public e(Lnet/time4j/calendar/bahai/a;Lnet/time4j/engine/d;)Lnet/time4j/engine/p;
    .locals 0

    .prologue
    .line 1
    return-object p1
.end method

.method public g()I
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Lnet/time4j/l0;->Y0()Lnet/time4j/engine/j0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lnet/time4j/engine/x;->g()I

    .line 8
    move-result v0

    .line 9
    add-int/lit16 v0, v0, -0x734

    .line 11
    return v0
.end method

.method public bridge synthetic h(Ljava/lang/Object;Lnet/time4j/engine/d;)Lnet/time4j/engine/p;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/bahai/a;

    .line 3
    invoke-virtual {p0, p1, p2}, Lnet/time4j/calendar/bahai/a$j;->e(Lnet/time4j/calendar/bahai/a;Lnet/time4j/engine/d;)Lnet/time4j/engine/p;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic k(Lnet/time4j/base/e;Lnet/time4j/engine/d;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lnet/time4j/calendar/bahai/a$j;->b(Lnet/time4j/base/e;Lnet/time4j/engine/d;)Lnet/time4j/calendar/bahai/a;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public p()Lnet/time4j/engine/g0;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Lnet/time4j/calendar/bahai/a;->y0()Lnet/time4j/calendar/astro/j;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lnet/time4j/calendar/astro/j;->L()Lnet/time4j/engine/t;

    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lnet/time4j/engine/g0;->a(Lnet/time4j/engine/t;)Lnet/time4j/engine/g0;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public r(Lnet/time4j/engine/z;Ljava/util/Locale;)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 3
    const-string p2, "Localized format patterns are not available."

    .line 5
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 8
    throw p1
.end method
