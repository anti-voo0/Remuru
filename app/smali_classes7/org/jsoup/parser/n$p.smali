.class final enum Lorg/jsoup/parser/n$p;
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
    .locals 7

    .prologue
    .line 1
    sget-object v0, Lorg/jsoup/parser/n$q;->a:[I

    .line 3
    iget-object v1, p1, Lorg/jsoup/parser/j0;->a:Lorg/jsoup/parser/j0$j;

    .line 5
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 8
    move-result v1

    .line 9
    aget v0, v0, v1

    .line 11
    const/4 v1, 0x0

    .line 12
    const-string v2, "script"

    .line 14
    const/4 v3, 0x1

    .line 15
    packed-switch v0, :pswitch_data_0

    .line 18
    new-instance p2, Ljava/lang/StringBuilder;

    .line 20
    const-string v0, "Unexpected state: "

    .line 22
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 25
    iget-object p1, p1, Lorg/jsoup/parser/j0;->a:Lorg/jsoup/parser/j0$j;

    .line 27
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 30
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    move-result-object p1

    .line 34
    invoke-static {p1}, Lorg/jsoup/helper/k;->t(Ljava/lang/String;)V

    .line 37
    throw v1

    .line 38
    :pswitch_0
    check-cast p1, Lorg/jsoup/parser/j0$c;

    .line 40
    invoke-virtual {p1}, Lorg/jsoup/parser/j0$c;->v()Ljava/lang/String;

    .line 43
    move-result-object v0

    .line 44
    invoke-static {}, Lorg/jsoup/parser/n;->e()Ljava/lang/String;

    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 51
    move-result v0

    .line 52
    if-eqz v0, :cond_0

    .line 54
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/m;->P(Lorg/jsoup/parser/n;)V

    .line 57
    return v3

    .line 58
    :cond_0
    invoke-static {p1}, Lorg/jsoup/parser/n;->c(Lorg/jsoup/parser/j0;)Z

    .line 61
    move-result v0

    .line 62
    if-eqz v0, :cond_1

    .line 64
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/m;->m0(Lorg/jsoup/parser/j0$c;)V

    .line 67
    return v3

    .line 68
    :cond_1
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/m;->m0(Lorg/jsoup/parser/j0$c;)V

    .line 71
    const/4 p1, 0x0

    .line 72
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/m;->Q(Z)V

    .line 75
    return v3

    .line 76
    :pswitch_1
    move-object v0, p1

    .line 77
    check-cast v0, Lorg/jsoup/parser/j0$g;

    .line 79
    iget-object v4, v0, Lorg/jsoup/parser/j0$i;->f:Ljava/lang/String;

    .line 81
    const-string v5, "br"

    .line 83
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 86
    move-result v4

    .line 87
    if-nez v4, :cond_7

    .line 89
    iget-object v4, v0, Lorg/jsoup/parser/j0$i;->f:Ljava/lang/String;

    .line 91
    const-string v5, "p"

    .line 93
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 96
    move-result v4

    .line 97
    if-eqz v4, :cond_2

    .line 99
    goto :goto_0

    .line 100
    :cond_2
    iget-object v4, v0, Lorg/jsoup/parser/j0$i;->f:Ljava/lang/String;

    .line 102
    invoke-virtual {v4, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 105
    move-result v4

    .line 106
    if-eqz v4, :cond_3

    .line 108
    const-string v4, "http://www.w3.org/2000/svg"

    .line 110
    invoke-virtual {p2, v2, v4}, Lorg/jsoup/parser/p0;->e(Ljava/lang/String;Ljava/lang/String;)Z

    .line 113
    move-result v2

    .line 114
    if-eqz v2, :cond_3

    .line 116
    invoke-virtual {p2}, Lorg/jsoup/parser/p0;->s()Lorg/jsoup/nodes/o;

    .line 119
    return v3

    .line 120
    :cond_3
    invoke-virtual {p2}, Lorg/jsoup/parser/m;->c0()Ljava/util/ArrayList;

    .line 123
    move-result-object v2

    .line 124
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 127
    move-result v4

    .line 128
    if-nez v4, :cond_6

    .line 130
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 133
    move-result v1

    .line 134
    sub-int/2addr v1, v3

    .line 135
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 138
    move-result-object v4

    .line 139
    check-cast v4, Lorg/jsoup/nodes/o;

    .line 141
    iget-object v5, v0, Lorg/jsoup/parser/j0$i;->f:Ljava/lang/String;

    .line 143
    invoke-virtual {v4, v5}, Lorg/jsoup/nodes/v;->o0(Ljava/lang/String;)Z

    .line 146
    move-result v5

    .line 147
    if-nez v5, :cond_4

    .line 149
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/m;->P(Lorg/jsoup/parser/n;)V

    .line 152
    :cond_4
    if-eqz v1, :cond_c

    .line 154
    iget-object v5, v0, Lorg/jsoup/parser/j0$i;->f:Ljava/lang/String;

    .line 156
    invoke-virtual {v4, v5}, Lorg/jsoup/nodes/v;->o0(Ljava/lang/String;)Z

    .line 159
    move-result v5

    .line 160
    if-eqz v5, :cond_5

    .line 162
    invoke-virtual {v4}, Lorg/jsoup/nodes/o;->w0()Ljava/lang/String;

    .line 165
    move-result-object p1

    .line 166
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/m;->O0(Ljava/lang/String;)Lorg/jsoup/nodes/o;

    .line 169
    return v3

    .line 170
    :cond_5
    add-int/lit8 v1, v1, -0x1

    .line 172
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 175
    move-result-object v4

    .line 176
    check-cast v4, Lorg/jsoup/nodes/o;

    .line 178
    invoke-virtual {v4}, Lorg/jsoup/nodes/o;->W3()Lorg/jsoup/parser/t;

    .line 181
    move-result-object v5

    .line 182
    invoke-virtual {v5}, Lorg/jsoup/parser/t;->p()Ljava/lang/String;

    .line 185
    move-result-object v5

    .line 186
    const-string v6, "http://www.w3.org/1999/xhtml"

    .line 188
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 191
    move-result v5

    .line 192
    if-eqz v5, :cond_4

    .line 194
    invoke-virtual {p2}, Lorg/jsoup/parser/m;->i1()Lorg/jsoup/parser/n;

    .line 197
    move-result-object v0

    .line 198
    invoke-virtual {v0, p1, p2}, Lorg/jsoup/parser/n;->i(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/m;)Z

    .line 201
    move-result p1

    .line 202
    return p1

    .line 203
    :cond_6
    const-string p1, "Stack unexpectedly empty"

    .line 205
    invoke-static {p1}, Lorg/jsoup/helper/k;->t(Ljava/lang/String;)V

    .line 208
    throw v1

    .line 209
    :cond_7
    :goto_0
    invoke-virtual {p0, p1, p2}, Lorg/jsoup/parser/n$p;->j(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/m;)Z

    .line 212
    move-result p1

    .line 213
    return p1

    .line 214
    :pswitch_2
    move-object v0, p1

    .line 215
    check-cast v0, Lorg/jsoup/parser/j0$h;

    .line 217
    iget-object v1, v0, Lorg/jsoup/parser/j0$i;->f:Ljava/lang/String;

    .line 219
    sget-object v4, Lorg/jsoup/parser/n$z;->M:[Ljava/lang/String;

    .line 221
    invoke-static {v1, v4}, Lorg/jsoup/internal/w;->f(Ljava/lang/String;[Ljava/lang/String;)Z

    .line 224
    move-result v1

    .line 225
    if-eqz v1, :cond_8

    .line 227
    invoke-virtual {p0, p1, p2}, Lorg/jsoup/parser/n$p;->j(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/m;)Z

    .line 230
    move-result p1

    .line 231
    return p1

    .line 232
    :cond_8
    iget-object v1, v0, Lorg/jsoup/parser/j0$i;->f:Ljava/lang/String;

    .line 234
    const-string v4, "font"

    .line 236
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 239
    move-result v1

    .line 240
    if-eqz v1, :cond_a

    .line 242
    const-string v1, "color"

    .line 244
    invoke-virtual {v0, v1}, Lorg/jsoup/parser/j0$i;->D(Ljava/lang/String;)Z

    .line 247
    move-result v1

    .line 248
    if-nez v1, :cond_9

    .line 250
    const-string v1, "face"

    .line 252
    invoke-virtual {v0, v1}, Lorg/jsoup/parser/j0$i;->D(Ljava/lang/String;)Z

    .line 255
    move-result v1

    .line 256
    if-nez v1, :cond_9

    .line 258
    const-string v1, "size"

    .line 260
    invoke-virtual {v0, v1}, Lorg/jsoup/parser/j0$i;->D(Ljava/lang/String;)Z

    .line 263
    move-result v1

    .line 264
    if-eqz v1, :cond_a

    .line 266
    :cond_9
    invoke-virtual {p0, p1, p2}, Lorg/jsoup/parser/n$p;->j(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/m;)Z

    .line 269
    move-result p1

    .line 270
    return p1

    .line 271
    :cond_a
    invoke-virtual {p2}, Lorg/jsoup/parser/p0;->c()Lorg/jsoup/nodes/o;

    .line 274
    move-result-object p1

    .line 275
    invoke-virtual {p1}, Lorg/jsoup/nodes/o;->W3()Lorg/jsoup/parser/t;

    .line 278
    move-result-object p1

    .line 279
    invoke-virtual {p1}, Lorg/jsoup/parser/t;->p()Ljava/lang/String;

    .line 282
    move-result-object p1

    .line 283
    invoke-virtual {p2, v0, p1}, Lorg/jsoup/parser/m;->r0(Lorg/jsoup/parser/j0$h;Ljava/lang/String;)Lorg/jsoup/nodes/o;

    .line 286
    iget-object v1, v0, Lorg/jsoup/parser/j0$i;->e:Lorg/jsoup/parser/k0;

    .line 288
    invoke-virtual {v1}, Lorg/jsoup/parser/k0;->h()Ljava/lang/String;

    .line 291
    move-result-object v1

    .line 292
    iget-object v4, v0, Lorg/jsoup/parser/j0$i;->f:Ljava/lang/String;

    .line 294
    iget-object v5, p2, Lorg/jsoup/parser/p0;->h:Lorg/jsoup/parser/q;

    .line 296
    invoke-virtual {p2, v1, v4, p1, v5}, Lorg/jsoup/parser/p0;->A(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/jsoup/parser/q;)Lorg/jsoup/parser/t;

    .line 299
    move-result-object p1

    .line 300
    invoke-virtual {p1}, Lorg/jsoup/parser/t;->w()Lorg/jsoup/parser/o0;

    .line 303
    move-result-object p1

    .line 304
    if-eqz p1, :cond_c

    .line 306
    iget-object v0, v0, Lorg/jsoup/parser/j0$i;->f:Ljava/lang/String;

    .line 308
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 311
    move-result v0

    .line 312
    if-eqz v0, :cond_b

    .line 314
    iget-object p1, p2, Lorg/jsoup/parser/p0;->c:Lorg/jsoup/parser/n0;

    .line 316
    sget-object v0, Lorg/jsoup/parser/o0;->ScriptData:Lorg/jsoup/parser/o0;

    .line 318
    invoke-virtual {p1, v0}, Lorg/jsoup/parser/n0;->y(Lorg/jsoup/parser/o0;)V

    .line 321
    goto :goto_1

    .line 322
    :cond_b
    iget-object v0, p2, Lorg/jsoup/parser/p0;->c:Lorg/jsoup/parser/n0;

    .line 324
    invoke-virtual {v0, p1}, Lorg/jsoup/parser/n0;->y(Lorg/jsoup/parser/o0;)V

    .line 327
    :goto_1
    invoke-virtual {p2}, Lorg/jsoup/parser/m;->E0()V

    .line 330
    sget-object p1, Lorg/jsoup/parser/n;->Text:Lorg/jsoup/parser/n;

    .line 332
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/m;->k1(Lorg/jsoup/parser/n;)V

    .line 335
    :cond_c
    :pswitch_3
    return v3

    .line 336
    :pswitch_4
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/m;->P(Lorg/jsoup/parser/n;)V

    .line 339
    return v3

    .line 340
    :pswitch_5
    check-cast p1, Lorg/jsoup/parser/j0$d;

    .line 342
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/m;->o0(Lorg/jsoup/parser/j0$d;)V

    .line 345
    return v3

    .line 15
    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_3
    .end packed-switch
.end method

.method j(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/m;)Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p2}, Lorg/jsoup/parser/m;->i1()Lorg/jsoup/parser/n;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p2}, Lorg/jsoup/parser/n;->i(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/m;)Z

    .line 8
    move-result p1

    .line 9
    return p1
.end method
