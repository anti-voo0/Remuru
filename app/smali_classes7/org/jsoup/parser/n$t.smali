.class final enum Lorg/jsoup/parser/n$t;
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

.method private j(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/p0;)Z
    .locals 1

    .prologue
    .line 1
    const-string v0, "head"

    .line 3
    invoke-virtual {p2, v0}, Lorg/jsoup/parser/p0;->u(Ljava/lang/String;)Z

    .line 6
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/p0;->t(Lorg/jsoup/parser/j0;)Z

    .line 9
    move-result p1

    .line 10
    return p1
.end method


# virtual methods
.method i(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/m;)Z
    .locals 7

    .prologue
    .line 1
    invoke-static {p1}, Lorg/jsoup/parser/n;->c(Lorg/jsoup/parser/j0;)Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_0

    .line 8
    check-cast p1, Lorg/jsoup/parser/j0$c;

    .line 10
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/m;->m0(Lorg/jsoup/parser/j0$c;)V

    .line 13
    return v1

    .line 14
    :cond_0
    sget-object v0, Lorg/jsoup/parser/n$q;->a:[I

    .line 16
    iget-object v2, p1, Lorg/jsoup/parser/j0;->a:Lorg/jsoup/parser/j0$j;

    .line 18
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 21
    move-result v2

    .line 22
    aget v0, v0, v2

    .line 24
    if-eq v0, v1, :cond_13

    .line 26
    const/4 v2, 0x2

    .line 27
    const/4 v3, 0x0

    .line 28
    if-eq v0, v2, :cond_12

    .line 30
    const/4 v2, 0x3

    .line 31
    const-string v4, "template"

    .line 33
    const-string v5, "head"

    .line 35
    if-eq v0, v2, :cond_7

    .line 37
    const/4 v2, 0x4

    .line 38
    if-eq v0, v2, :cond_1

    .line 40
    invoke-direct {p0, p1, p2}, Lorg/jsoup/parser/n$t;->j(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/p0;)Z

    .line 43
    move-result p1

    .line 44
    return p1

    .line 45
    :cond_1
    move-object v0, p1

    .line 46
    check-cast v0, Lorg/jsoup/parser/j0$g;

    .line 48
    invoke-virtual {v0}, Lorg/jsoup/parser/j0$i;->J()Ljava/lang/String;

    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 55
    move-result v2

    .line 56
    if-eqz v2, :cond_2

    .line 58
    invoke-virtual {p2}, Lorg/jsoup/parser/p0;->s()Lorg/jsoup/nodes/o;

    .line 61
    sget-object p1, Lorg/jsoup/parser/n;->AfterHead:Lorg/jsoup/parser/n;

    .line 63
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/m;->k1(Lorg/jsoup/parser/n;)V

    .line 66
    return v1

    .line 67
    :cond_2
    sget-object v2, Lorg/jsoup/parser/n$z;->c:[Ljava/lang/String;

    .line 69
    invoke-static {v0, v2}, Lorg/jsoup/internal/w;->g(Ljava/lang/String;[Ljava/lang/String;)Z

    .line 72
    move-result v2

    .line 73
    if-eqz v2, :cond_3

    .line 75
    invoke-direct {p0, p1, p2}, Lorg/jsoup/parser/n$t;->j(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/p0;)Z

    .line 78
    move-result p1

    .line 79
    return p1

    .line 80
    :cond_3
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 83
    move-result p1

    .line 84
    if-eqz p1, :cond_6

    .line 86
    invoke-virtual {p2, v0}, Lorg/jsoup/parser/m;->H0(Ljava/lang/String;)Z

    .line 89
    move-result p1

    .line 90
    if-nez p1, :cond_4

    .line 92
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/m;->P(Lorg/jsoup/parser/n;)V

    .line 95
    return v1

    .line 96
    :cond_4
    invoke-virtual {p2, v1}, Lorg/jsoup/parser/m;->U(Z)V

    .line 99
    invoke-virtual {p2, v0}, Lorg/jsoup/parser/p0;->d(Ljava/lang/String;)Z

    .line 102
    move-result p1

    .line 103
    if-nez p1, :cond_5

    .line 105
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/m;->P(Lorg/jsoup/parser/n;)V

    .line 108
    :cond_5
    invoke-virtual {p2, v0}, Lorg/jsoup/parser/m;->M0(Ljava/lang/String;)Lorg/jsoup/nodes/o;

    .line 111
    invoke-virtual {p2}, Lorg/jsoup/parser/m;->G()V

    .line 114
    invoke-virtual {p2}, Lorg/jsoup/parser/m;->P0()Lorg/jsoup/parser/n;

    .line 117
    invoke-virtual {p2}, Lorg/jsoup/parser/m;->d1()Z

    .line 120
    return v1

    .line 121
    :cond_6
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/m;->P(Lorg/jsoup/parser/n;)V

    .line 124
    return v3

    .line 125
    :cond_7
    move-object v0, p1

    .line 126
    check-cast v0, Lorg/jsoup/parser/j0$h;

    .line 128
    invoke-virtual {v0}, Lorg/jsoup/parser/j0$i;->J()Ljava/lang/String;

    .line 131
    move-result-object v2

    .line 132
    const-string v6, "html"

    .line 134
    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 137
    move-result v6

    .line 138
    if-eqz v6, :cond_8

    .line 140
    sget-object v0, Lorg/jsoup/parser/n;->InBody:Lorg/jsoup/parser/n;

    .line 142
    invoke-virtual {v0, p1, p2}, Lorg/jsoup/parser/n;->i(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/m;)Z

    .line 145
    move-result p1

    .line 146
    return p1

    .line 147
    :cond_8
    sget-object v6, Lorg/jsoup/parser/n$z;->a:[Ljava/lang/String;

    .line 149
    invoke-static {v2, v6}, Lorg/jsoup/internal/w;->g(Ljava/lang/String;[Ljava/lang/String;)Z

    .line 152
    move-result v6

    .line 153
    if-eqz v6, :cond_a

    .line 155
    invoke-virtual {p2, v0}, Lorg/jsoup/parser/m;->q0(Lorg/jsoup/parser/j0$h;)Lorg/jsoup/nodes/o;

    .line 158
    move-result-object p1

    .line 159
    const-string v0, "base"

    .line 161
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 164
    move-result v0

    .line 165
    if-eqz v0, :cond_9

    .line 167
    const-string v0, "href"

    .line 169
    invoke-virtual {p1, v0}, Lorg/jsoup/nodes/v;->e0(Ljava/lang/String;)Z

    .line 172
    move-result v0

    .line 173
    if-eqz v0, :cond_9

    .line 175
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/m;->F0(Lorg/jsoup/nodes/o;)V

    .line 178
    :cond_9
    return v1

    .line 179
    :cond_a
    const-string v6, "meta"

    .line 181
    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 184
    move-result v6

    .line 185
    if-eqz v6, :cond_b

    .line 187
    invoke-virtual {p2, v0}, Lorg/jsoup/parser/m;->q0(Lorg/jsoup/parser/j0$h;)Lorg/jsoup/nodes/o;

    .line 190
    return v1

    .line 191
    :cond_b
    const-string v6, "title"

    .line 193
    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 196
    move-result v6

    .line 197
    if-eqz v6, :cond_c

    .line 199
    invoke-virtual {p2, v0}, Lorg/jsoup/parser/p0;->B(Lorg/jsoup/parser/j0$i;)Lorg/jsoup/parser/t;

    .line 202
    move-result-object p1

    .line 203
    invoke-virtual {p1}, Lorg/jsoup/parser/t;->w()Lorg/jsoup/parser/o0;

    .line 206
    move-result-object p1

    .line 207
    invoke-static {v0, p2, p1}, Lorg/jsoup/parser/n;->d(Lorg/jsoup/parser/j0$h;Lorg/jsoup/parser/m;Lorg/jsoup/parser/o0;)V

    .line 210
    return v1

    .line 211
    :cond_c
    sget-object v6, Lorg/jsoup/parser/n$z;->b:[Ljava/lang/String;

    .line 213
    invoke-static {v2, v6}, Lorg/jsoup/internal/w;->g(Ljava/lang/String;[Ljava/lang/String;)Z

    .line 216
    move-result v6

    .line 217
    if-eqz v6, :cond_d

    .line 219
    invoke-virtual {p2, v0}, Lorg/jsoup/parser/p0;->B(Lorg/jsoup/parser/j0$i;)Lorg/jsoup/parser/t;

    .line 222
    move-result-object p1

    .line 223
    invoke-virtual {p1}, Lorg/jsoup/parser/t;->w()Lorg/jsoup/parser/o0;

    .line 226
    move-result-object p1

    .line 227
    invoke-static {v0, p2, p1}, Lorg/jsoup/parser/n;->d(Lorg/jsoup/parser/j0$h;Lorg/jsoup/parser/m;Lorg/jsoup/parser/o0;)V

    .line 230
    return v1

    .line 231
    :cond_d
    const-string v6, "noscript"

    .line 233
    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 236
    move-result v6

    .line 237
    if-eqz v6, :cond_e

    .line 239
    invoke-virtual {p2, v0}, Lorg/jsoup/parser/m;->p0(Lorg/jsoup/parser/j0$h;)Lorg/jsoup/nodes/o;

    .line 242
    sget-object p1, Lorg/jsoup/parser/n;->InHeadNoscript:Lorg/jsoup/parser/n;

    .line 244
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/m;->k1(Lorg/jsoup/parser/n;)V

    .line 247
    return v1

    .line 248
    :cond_e
    const-string v6, "script"

    .line 250
    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 253
    move-result v6

    .line 254
    if-eqz v6, :cond_f

    .line 256
    iget-object p1, p2, Lorg/jsoup/parser/p0;->c:Lorg/jsoup/parser/n0;

    .line 258
    sget-object v2, Lorg/jsoup/parser/o0;->ScriptData:Lorg/jsoup/parser/o0;

    .line 260
    invoke-virtual {p1, v2}, Lorg/jsoup/parser/n0;->y(Lorg/jsoup/parser/o0;)V

    .line 263
    invoke-virtual {p2}, Lorg/jsoup/parser/m;->E0()V

    .line 266
    sget-object p1, Lorg/jsoup/parser/n;->Text:Lorg/jsoup/parser/n;

    .line 268
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/m;->k1(Lorg/jsoup/parser/n;)V

    .line 271
    invoke-virtual {p2, v0}, Lorg/jsoup/parser/m;->p0(Lorg/jsoup/parser/j0$h;)Lorg/jsoup/nodes/o;

    .line 274
    return v1

    .line 275
    :cond_f
    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 278
    move-result v5

    .line 279
    if-eqz v5, :cond_10

    .line 281
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/m;->P(Lorg/jsoup/parser/n;)V

    .line 284
    return v3

    .line 285
    :cond_10
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 288
    move-result v2

    .line 289
    if-eqz v2, :cond_11

    .line 291
    invoke-virtual {p2, v0}, Lorg/jsoup/parser/m;->p0(Lorg/jsoup/parser/j0$h;)Lorg/jsoup/nodes/o;

    .line 294
    invoke-virtual {p2}, Lorg/jsoup/parser/m;->u0()V

    .line 297
    invoke-virtual {p2, v3}, Lorg/jsoup/parser/m;->Q(Z)V

    .line 300
    sget-object p1, Lorg/jsoup/parser/n;->InTemplate:Lorg/jsoup/parser/n;

    .line 302
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/m;->k1(Lorg/jsoup/parser/n;)V

    .line 305
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/m;->T0(Lorg/jsoup/parser/n;)V

    .line 308
    return v1

    .line 309
    :cond_11
    invoke-direct {p0, p1, p2}, Lorg/jsoup/parser/n$t;->j(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/p0;)Z

    .line 312
    move-result p1

    .line 313
    return p1

    .line 314
    :cond_12
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/m;->P(Lorg/jsoup/parser/n;)V

    .line 317
    return v3

    .line 318
    :cond_13
    check-cast p1, Lorg/jsoup/parser/j0$d;

    .line 320
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/m;->o0(Lorg/jsoup/parser/j0$d;)V

    .line 323
    return v1
.end method
