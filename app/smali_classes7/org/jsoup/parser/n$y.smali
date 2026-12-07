.class final enum Lorg/jsoup/parser/n$y;
.super Lorg/jsoup/parser/n;
.source "HtmlTreeBuilderState.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/jsoup/parser/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4010
    name = null
.end annotation


# direct methods
.method constructor <init>(Ljava/lang/String;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 4
    return-void
.end method


# virtual methods
.method i(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/m;)Z
    .locals 8

    .prologue
    .line 1
    invoke-virtual {p1}, Lorg/jsoup/parser/j0;->j()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p2}, Lorg/jsoup/parser/p0;->c()Lorg/jsoup/nodes/o;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lorg/jsoup/nodes/o;->w0()Ljava/lang/String;

    .line 14
    move-result-object v0

    .line 15
    sget-object v1, Lorg/jsoup/parser/n$z;->A:[Ljava/lang/String;

    .line 17
    invoke-static {v0, v1}, Lorg/jsoup/internal/w;->g(Ljava/lang/String;[Ljava/lang/String;)Z

    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 23
    invoke-virtual {p2}, Lorg/jsoup/parser/m;->e1()V

    .line 26
    invoke-virtual {p2}, Lorg/jsoup/parser/m;->E0()V

    .line 29
    sget-object v0, Lorg/jsoup/parser/n;->InTableText:Lorg/jsoup/parser/n;

    .line 31
    invoke-virtual {p2, v0}, Lorg/jsoup/parser/m;->k1(Lorg/jsoup/parser/n;)V

    .line 34
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/m;->t(Lorg/jsoup/parser/j0;)Z

    .line 37
    move-result p1

    .line 38
    return p1

    .line 39
    :cond_0
    invoke-virtual {p1}, Lorg/jsoup/parser/j0;->k()Z

    .line 42
    move-result v0

    .line 43
    const/4 v1, 0x1

    .line 44
    if-eqz v0, :cond_1

    .line 46
    check-cast p1, Lorg/jsoup/parser/j0$d;

    .line 48
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/m;->o0(Lorg/jsoup/parser/j0$d;)V

    .line 51
    return v1

    .line 52
    :cond_1
    invoke-virtual {p1}, Lorg/jsoup/parser/j0;->l()Z

    .line 55
    move-result v0

    .line 56
    const/4 v2, 0x0

    .line 57
    if-eqz v0, :cond_2

    .line 59
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/m;->P(Lorg/jsoup/parser/n;)V

    .line 62
    return v2

    .line 63
    :cond_2
    invoke-virtual {p1}, Lorg/jsoup/parser/j0;->o()Z

    .line 66
    move-result v0

    .line 67
    const-string v3, "template"

    .line 69
    const-string v4, "table"

    .line 71
    if-eqz v0, :cond_12

    .line 73
    move-object v0, p1

    .line 74
    check-cast v0, Lorg/jsoup/parser/j0$h;

    .line 76
    invoke-virtual {v0}, Lorg/jsoup/parser/j0$i;->J()Ljava/lang/String;

    .line 79
    move-result-object v5

    .line 80
    const-string v6, "caption"

    .line 82
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 85
    move-result v6

    .line 86
    if-eqz v6, :cond_3

    .line 88
    invoke-virtual {p2}, Lorg/jsoup/parser/m;->J()V

    .line 91
    invoke-virtual {p2}, Lorg/jsoup/parser/m;->u0()V

    .line 94
    invoke-virtual {p2, v0}, Lorg/jsoup/parser/m;->p0(Lorg/jsoup/parser/j0$h;)Lorg/jsoup/nodes/o;

    .line 97
    sget-object p1, Lorg/jsoup/parser/n;->InCaption:Lorg/jsoup/parser/n;

    .line 99
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/m;->k1(Lorg/jsoup/parser/n;)V

    .line 102
    return v1

    .line 103
    :cond_3
    const-string v6, "colgroup"

    .line 105
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 108
    move-result v7

    .line 109
    if-eqz v7, :cond_4

    .line 111
    invoke-virtual {p2}, Lorg/jsoup/parser/m;->J()V

    .line 114
    invoke-virtual {p2, v0}, Lorg/jsoup/parser/m;->p0(Lorg/jsoup/parser/j0$h;)Lorg/jsoup/nodes/o;

    .line 117
    sget-object p1, Lorg/jsoup/parser/n;->InColumnGroup:Lorg/jsoup/parser/n;

    .line 119
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/m;->k1(Lorg/jsoup/parser/n;)V

    .line 122
    return v1

    .line 123
    :cond_4
    const-string v7, "col"

    .line 125
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 128
    move-result v7

    .line 129
    if-eqz v7, :cond_5

    .line 131
    invoke-virtual {p2}, Lorg/jsoup/parser/m;->J()V

    .line 134
    invoke-virtual {p2, v6}, Lorg/jsoup/parser/p0;->v(Ljava/lang/String;)Z

    .line 137
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/m;->t(Lorg/jsoup/parser/j0;)Z

    .line 140
    move-result p1

    .line 141
    return p1

    .line 142
    :cond_5
    sget-object v6, Lorg/jsoup/parser/n$z;->s:[Ljava/lang/String;

    .line 144
    invoke-static {v5, v6}, Lorg/jsoup/internal/w;->g(Ljava/lang/String;[Ljava/lang/String;)Z

    .line 147
    move-result v6

    .line 148
    if-eqz v6, :cond_6

    .line 150
    invoke-virtual {p2}, Lorg/jsoup/parser/m;->J()V

    .line 153
    invoke-virtual {p2, v0}, Lorg/jsoup/parser/m;->p0(Lorg/jsoup/parser/j0$h;)Lorg/jsoup/nodes/o;

    .line 156
    sget-object p1, Lorg/jsoup/parser/n;->InTableBody:Lorg/jsoup/parser/n;

    .line 158
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/m;->k1(Lorg/jsoup/parser/n;)V

    .line 161
    return v1

    .line 162
    :cond_6
    sget-object v6, Lorg/jsoup/parser/n$z;->t:[Ljava/lang/String;

    .line 164
    invoke-static {v5, v6}, Lorg/jsoup/internal/w;->g(Ljava/lang/String;[Ljava/lang/String;)Z

    .line 167
    move-result v6

    .line 168
    if-eqz v6, :cond_7

    .line 170
    invoke-virtual {p2}, Lorg/jsoup/parser/m;->J()V

    .line 173
    const-string v0, "tbody"

    .line 175
    invoke-virtual {p2, v0}, Lorg/jsoup/parser/p0;->v(Ljava/lang/String;)Z

    .line 178
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/m;->t(Lorg/jsoup/parser/j0;)Z

    .line 181
    move-result p1

    .line 182
    return p1

    .line 183
    :cond_7
    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 186
    move-result v4

    .line 187
    if-eqz v4, :cond_a

    .line 189
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/m;->P(Lorg/jsoup/parser/n;)V

    .line 192
    invoke-virtual {p2, v5}, Lorg/jsoup/parser/m;->l0(Ljava/lang/String;)Z

    .line 195
    move-result v3

    .line 196
    if-nez v3, :cond_8

    .line 198
    goto :goto_1

    .line 199
    :cond_8
    invoke-virtual {p2, v5}, Lorg/jsoup/parser/m;->M0(Ljava/lang/String;)Lorg/jsoup/nodes/o;

    .line 202
    invoke-virtual {p2}, Lorg/jsoup/parser/m;->d1()Z

    .line 205
    move-result v2

    .line 206
    if-nez v2, :cond_9

    .line 208
    invoke-virtual {p2, v0}, Lorg/jsoup/parser/m;->p0(Lorg/jsoup/parser/j0$h;)Lorg/jsoup/nodes/o;

    .line 211
    return v1

    .line 212
    :cond_9
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/m;->t(Lorg/jsoup/parser/j0;)Z

    .line 215
    move-result p1

    .line 216
    return p1

    .line 217
    :cond_a
    sget-object v4, Lorg/jsoup/parser/n$z;->u:[Ljava/lang/String;

    .line 219
    invoke-static {v5, v4}, Lorg/jsoup/internal/w;->g(Ljava/lang/String;[Ljava/lang/String;)Z

    .line 222
    move-result v4

    .line 223
    if-eqz v4, :cond_b

    .line 225
    sget-object v0, Lorg/jsoup/parser/n;->InHead:Lorg/jsoup/parser/n;

    .line 227
    invoke-virtual {p2, p1, v0}, Lorg/jsoup/parser/m;->R0(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/n;)Z

    .line 230
    move-result p1

    .line 231
    return p1

    .line 232
    :cond_b
    const-string v4, "input"

    .line 234
    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 237
    move-result v4

    .line 238
    if-eqz v4, :cond_e

    .line 240
    invoke-virtual {v0}, Lorg/jsoup/parser/j0$i;->E()Z

    .line 243
    move-result v2

    .line 244
    if-eqz v2, :cond_d

    .line 246
    iget-object v2, v0, Lorg/jsoup/parser/j0$i;->h:Lorg/jsoup/nodes/b;

    .line 248
    const-string v3, "type"

    .line 250
    invoke-virtual {v2, v3}, Lorg/jsoup/nodes/b;->x(Ljava/lang/String;)Ljava/lang/String;

    .line 253
    move-result-object v2

    .line 254
    const-string v3, "hidden"

    .line 256
    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 259
    move-result v2

    .line 260
    if-nez v2, :cond_c

    .line 262
    goto :goto_0

    .line 263
    :cond_c
    invoke-virtual {p2, v0}, Lorg/jsoup/parser/m;->q0(Lorg/jsoup/parser/j0$h;)Lorg/jsoup/nodes/o;

    .line 266
    return v1

    .line 267
    :cond_d
    :goto_0
    invoke-virtual {p0, p1, p2}, Lorg/jsoup/parser/n$y;->j(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/m;)Z

    .line 270
    return v1

    .line 271
    :cond_e
    const-string v4, "form"

    .line 273
    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 276
    move-result v4

    .line 277
    if-eqz v4, :cond_11

    .line 279
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/m;->P(Lorg/jsoup/parser/n;)V

    .line 282
    invoke-virtual {p2}, Lorg/jsoup/parser/m;->Y()Lorg/jsoup/nodes/t;

    .line 285
    move-result-object p1

    .line 286
    if-nez p1, :cond_10

    .line 288
    invoke-virtual {p2, v3}, Lorg/jsoup/parser/m;->H0(Ljava/lang/String;)Z

    .line 291
    move-result p1

    .line 292
    if-eqz p1, :cond_f

    .line 294
    goto :goto_1

    .line 295
    :cond_f
    invoke-virtual {p2, v0, v2, v2}, Lorg/jsoup/parser/m;->s0(Lorg/jsoup/parser/j0$h;ZZ)Lorg/jsoup/nodes/t;

    .line 298
    return v1

    .line 299
    :cond_10
    :goto_1
    return v2

    .line 300
    :cond_11
    invoke-virtual {p0, p1, p2}, Lorg/jsoup/parser/n$y;->j(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/m;)Z

    .line 303
    return v1

    .line 304
    :cond_12
    invoke-virtual {p1}, Lorg/jsoup/parser/j0;->n()Z

    .line 307
    move-result v0

    .line 308
    if-eqz v0, :cond_17

    .line 310
    move-object v0, p1

    .line 311
    check-cast v0, Lorg/jsoup/parser/j0$g;

    .line 313
    invoke-virtual {v0}, Lorg/jsoup/parser/j0$i;->J()Ljava/lang/String;

    .line 316
    move-result-object v0

    .line 317
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 320
    move-result v5

    .line 321
    if-eqz v5, :cond_14

    .line 323
    invoke-virtual {p2, v0}, Lorg/jsoup/parser/m;->l0(Ljava/lang/String;)Z

    .line 326
    move-result p1

    .line 327
    if-nez p1, :cond_13

    .line 329
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/m;->P(Lorg/jsoup/parser/n;)V

    .line 332
    return v2

    .line 333
    :cond_13
    invoke-virtual {p2, v4}, Lorg/jsoup/parser/m;->M0(Ljava/lang/String;)Lorg/jsoup/nodes/o;

    .line 336
    invoke-virtual {p2}, Lorg/jsoup/parser/m;->d1()Z

    .line 339
    return v1

    .line 340
    :cond_14
    sget-object v4, Lorg/jsoup/parser/n$z;->z:[Ljava/lang/String;

    .line 342
    invoke-static {v0, v4}, Lorg/jsoup/internal/w;->g(Ljava/lang/String;[Ljava/lang/String;)Z

    .line 345
    move-result v4

    .line 346
    if-eqz v4, :cond_15

    .line 348
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/m;->P(Lorg/jsoup/parser/n;)V

    .line 351
    return v2

    .line 352
    :cond_15
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 355
    move-result v0

    .line 356
    if-eqz v0, :cond_16

    .line 358
    sget-object v0, Lorg/jsoup/parser/n;->InHead:Lorg/jsoup/parser/n;

    .line 360
    invoke-virtual {p2, p1, v0}, Lorg/jsoup/parser/m;->R0(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/n;)Z

    .line 363
    return v1

    .line 364
    :cond_16
    invoke-virtual {p0, p1, p2}, Lorg/jsoup/parser/n$y;->j(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/m;)Z

    .line 367
    return v1

    .line 368
    :cond_17
    invoke-virtual {p1}, Lorg/jsoup/parser/j0;->m()Z

    .line 371
    move-result v0

    .line 372
    if-eqz v0, :cond_19

    .line 374
    const-string p1, "html"

    .line 376
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/p0;->d(Ljava/lang/String;)Z

    .line 379
    move-result p1

    .line 380
    if-eqz p1, :cond_18

    .line 382
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/m;->P(Lorg/jsoup/parser/n;)V

    .line 385
    :cond_18
    return v1

    .line 386
    :cond_19
    invoke-virtual {p0, p1, p2}, Lorg/jsoup/parser/n$y;->j(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/m;)Z

    .line 389
    return v1
.end method

.method j(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/m;)Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/m;->P(Lorg/jsoup/parser/n;)V

    .line 4
    const/4 v0, 0x1

    .line 5
    invoke-virtual {p2, v0}, Lorg/jsoup/parser/m;->g1(Z)V

    .line 8
    sget-object v1, Lorg/jsoup/parser/n;->InBody:Lorg/jsoup/parser/n;

    .line 10
    invoke-virtual {p2, p1, v1}, Lorg/jsoup/parser/m;->R0(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/n;)Z

    .line 13
    const/4 p1, 0x0

    .line 14
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/m;->g1(Z)V

    .line 17
    return v0
.end method
