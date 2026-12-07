.class final Lcom/google/crypto/tink/shaded/protobuf/w0;
.super Lcom/google/crypto/tink/shaded/protobuf/v0;
.source "ExtensionSchemaLite.java"


# annotations
.annotation runtime Lcom/google/crypto/tink/shaded/protobuf/y;
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/crypto/tink/shaded/protobuf/v0<",
        "Lcom/google/crypto/tink/shaded/protobuf/k1$g;",
        ">;"
    }
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/v0;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method a(Ljava/util/Map$Entry;)I
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "extension"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map$Entry<",
            "**>;)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/google/crypto/tink/shaded/protobuf/k1$g;

    .line 7
    iget p1, p1, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->b:I

    .line 9
    return p1
.end method

.method b(Lcom/google/crypto/tink/shaded/protobuf/u0;Lcom/google/crypto/tink/shaded/protobuf/o2;I)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "extensionRegistry",
            "defaultInstance",
            "number"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/u0;->c(Lcom/google/crypto/tink/shaded/protobuf/o2;I)Lcom/google/crypto/tink/shaded/protobuf/k1$h;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method c(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/e1;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "message"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")",
            "Lcom/google/crypto/tink/shaded/protobuf/e1<",
            "Lcom/google/crypto/tink/shaded/protobuf/k1$g;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Lcom/google/crypto/tink/shaded/protobuf/k1$e;

    .line 3
    iget-object p1, p1, Lcom/google/crypto/tink/shaded/protobuf/k1$e;->extensions:Lcom/google/crypto/tink/shaded/protobuf/e1;

    .line 5
    return-object p1
.end method

.method d(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/e1;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "message"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")",
            "Lcom/google/crypto/tink/shaded/protobuf/e1<",
            "Lcom/google/crypto/tink/shaded/protobuf/k1$g;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Lcom/google/crypto/tink/shaded/protobuf/k1$e;

    .line 3
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/k1$e;->Q9()Lcom/google/crypto/tink/shaded/protobuf/e1;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method e(Lcom/google/crypto/tink/shaded/protobuf/o2;)Z
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "prototype"
        }
    .end annotation

    .prologue
    .line 1
    instance-of p1, p1, Lcom/google/crypto/tink/shaded/protobuf/k1$e;

    .line 3
    return p1
.end method

.method f(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "message"
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Lcom/google/crypto/tink/shaded/protobuf/k1$e;

    .line 3
    iget-object p1, p1, Lcom/google/crypto/tink/shaded/protobuf/k1$e;->extensions:Lcom/google/crypto/tink/shaded/protobuf/e1;

    .line 5
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/e1;->J()V

    .line 8
    return-void
.end method

.method g(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/m3;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/u0;Lcom/google/crypto/tink/shaded/protobuf/e1;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/n4;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "containerMessage",
            "reader",
            "extensionObject",
            "extensionRegistry",
            "extensions",
            "unknownFields",
            "unknownFieldSchema"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<UT:",
            "Ljava/lang/Object;",
            "UB:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Object;",
            "Lcom/google/crypto/tink/shaded/protobuf/m3;",
            "Ljava/lang/Object;",
            "Lcom/google/crypto/tink/shaded/protobuf/u0;",
            "Lcom/google/crypto/tink/shaded/protobuf/e1<",
            "Lcom/google/crypto/tink/shaded/protobuf/k1$g;",
            ">;TUB;",
            "Lcom/google/crypto/tink/shaded/protobuf/n4<",
            "TUT;TUB;>;)TUB;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    check-cast p3, Lcom/google/crypto/tink/shaded/protobuf/k1$h;

    .line 3
    invoke-virtual {p3}, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->d()I

    .line 6
    move-result v1

    .line 7
    iget-object v0, p3, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->d:Lcom/google/crypto/tink/shaded/protobuf/k1$g;

    .line 9
    iget-boolean v2, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->d:Z

    .line 11
    if-eqz v2, :cond_0

    .line 13
    iget-boolean v0, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->e:Z

    .line 15
    if-eqz v0, :cond_0

    .line 17
    sget-object p4, Lcom/google/crypto/tink/shaded/protobuf/w0$a;->a:[I

    .line 19
    invoke-virtual {p3}, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->b()Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 26
    move-result v0

    .line 27
    aget p4, p4, v0

    .line 29
    packed-switch p4, :pswitch_data_0

    .line 32
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 34
    new-instance p2, Ljava/lang/StringBuilder;

    .line 36
    const-string p4, "Type cannot be packed: "

    .line 38
    invoke-direct {p2, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 41
    iget-object p3, p3, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->d:Lcom/google/crypto/tink/shaded/protobuf/k1$g;

    .line 43
    iget-object p3, p3, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->c:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 45
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 48
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    move-result-object p2

    .line 52
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 55
    throw p1

    .line 56
    :pswitch_0
    new-instance v2, Ljava/util/ArrayList;

    .line 58
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 61
    invoke-interface {p2, v2}, Lcom/google/crypto/tink/shaded/protobuf/m3;->z(Ljava/util/List;)V

    .line 64
    iget-object p2, p3, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->d:Lcom/google/crypto/tink/shaded/protobuf/k1$g;

    .line 66
    iget-object v3, p2, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->a:Lcom/google/crypto/tink/shaded/protobuf/r1$d;

    .line 68
    move-object v0, p1

    .line 69
    move-object v4, p6

    .line 70
    move-object v5, p7

    .line 71
    invoke-static/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/q3;->B(Ljava/lang/Object;ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/r1$d;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/n4;)Ljava/lang/Object;

    .line 74
    move-result-object p6

    .line 75
    goto/16 :goto_0

    .line 77
    :pswitch_1
    move-object v4, p6

    .line 78
    new-instance v2, Ljava/util/ArrayList;

    .line 80
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 83
    invoke-interface {p2, v2}, Lcom/google/crypto/tink/shaded/protobuf/m3;->a(Ljava/util/List;)V

    .line 86
    goto/16 :goto_0

    .line 88
    :pswitch_2
    move-object v4, p6

    .line 89
    new-instance v2, Ljava/util/ArrayList;

    .line 91
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 94
    invoke-interface {p2, v2}, Lcom/google/crypto/tink/shaded/protobuf/m3;->h(Ljava/util/List;)V

    .line 97
    goto/16 :goto_0

    .line 99
    :pswitch_3
    move-object v4, p6

    .line 100
    new-instance v2, Ljava/util/ArrayList;

    .line 102
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 105
    invoke-interface {p2, v2}, Lcom/google/crypto/tink/shaded/protobuf/m3;->j(Ljava/util/List;)V

    .line 108
    goto/16 :goto_0

    .line 110
    :pswitch_4
    move-object v4, p6

    .line 111
    new-instance v2, Ljava/util/ArrayList;

    .line 113
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 116
    invoke-interface {p2, v2}, Lcom/google/crypto/tink/shaded/protobuf/m3;->v(Ljava/util/List;)V

    .line 119
    goto :goto_0

    .line 120
    :pswitch_5
    move-object v4, p6

    .line 121
    new-instance v2, Ljava/util/ArrayList;

    .line 123
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 126
    invoke-interface {p2, v2}, Lcom/google/crypto/tink/shaded/protobuf/m3;->D(Ljava/util/List;)V

    .line 129
    goto :goto_0

    .line 130
    :pswitch_6
    move-object v4, p6

    .line 131
    new-instance v2, Ljava/util/ArrayList;

    .line 133
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 136
    invoke-interface {p2, v2}, Lcom/google/crypto/tink/shaded/protobuf/m3;->f(Ljava/util/List;)V

    .line 139
    goto :goto_0

    .line 140
    :pswitch_7
    move-object v4, p6

    .line 141
    new-instance v2, Ljava/util/ArrayList;

    .line 143
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 146
    invoke-interface {p2, v2}, Lcom/google/crypto/tink/shaded/protobuf/m3;->l(Ljava/util/List;)V

    .line 149
    goto :goto_0

    .line 150
    :pswitch_8
    move-object v4, p6

    .line 151
    new-instance v2, Ljava/util/ArrayList;

    .line 153
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 156
    invoke-interface {p2, v2}, Lcom/google/crypto/tink/shaded/protobuf/m3;->C(Ljava/util/List;)V

    .line 159
    goto :goto_0

    .line 160
    :pswitch_9
    move-object v4, p6

    .line 161
    new-instance v2, Ljava/util/ArrayList;

    .line 163
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 166
    invoke-interface {p2, v2}, Lcom/google/crypto/tink/shaded/protobuf/m3;->k(Ljava/util/List;)V

    .line 169
    goto :goto_0

    .line 170
    :pswitch_a
    move-object v4, p6

    .line 171
    new-instance v2, Ljava/util/ArrayList;

    .line 173
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 176
    invoke-interface {p2, v2}, Lcom/google/crypto/tink/shaded/protobuf/m3;->x(Ljava/util/List;)V

    .line 179
    goto :goto_0

    .line 180
    :pswitch_b
    move-object v4, p6

    .line 181
    new-instance v2, Ljava/util/ArrayList;

    .line 183
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 186
    invoke-interface {p2, v2}, Lcom/google/crypto/tink/shaded/protobuf/m3;->y(Ljava/util/List;)V

    .line 189
    goto :goto_0

    .line 190
    :pswitch_c
    move-object v4, p6

    .line 191
    new-instance v2, Ljava/util/ArrayList;

    .line 193
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 196
    invoke-interface {p2, v2}, Lcom/google/crypto/tink/shaded/protobuf/m3;->o(Ljava/util/List;)V

    .line 199
    goto :goto_0

    .line 200
    :pswitch_d
    move-object v4, p6

    .line 201
    new-instance v2, Ljava/util/ArrayList;

    .line 203
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 206
    invoke-interface {p2, v2}, Lcom/google/crypto/tink/shaded/protobuf/m3;->s(Ljava/util/List;)V

    .line 209
    :goto_0
    iget-object p1, p3, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->d:Lcom/google/crypto/tink/shaded/protobuf/k1$g;

    .line 211
    invoke-virtual {p5, p1, v2}, Lcom/google/crypto/tink/shaded/protobuf/e1;->P(Lcom/google/crypto/tink/shaded/protobuf/e1$c;Ljava/lang/Object;)V

    .line 214
    return-object p6

    .line 215
    :cond_0
    move-object v0, p1

    .line 216
    move-object v4, p6

    .line 217
    move-object v5, p7

    .line 218
    invoke-virtual {p3}, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->b()Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 221
    move-result-object p1

    .line 222
    sget-object p6, Lcom/google/crypto/tink/shaded/protobuf/w4$b;->ENUM:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 224
    if-ne p1, p6, :cond_2

    .line 226
    invoke-interface {p2}, Lcom/google/crypto/tink/shaded/protobuf/m3;->B()I

    .line 229
    move-result p1

    .line 230
    iget-object p2, p3, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->d:Lcom/google/crypto/tink/shaded/protobuf/k1$g;

    .line 232
    iget-object p2, p2, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->a:Lcom/google/crypto/tink/shaded/protobuf/r1$d;

    .line 234
    invoke-interface {p2, p1}, Lcom/google/crypto/tink/shaded/protobuf/r1$d;->a(I)Lcom/google/crypto/tink/shaded/protobuf/r1$c;

    .line 237
    move-result-object p2

    .line 238
    if-nez p2, :cond_1

    .line 240
    invoke-static {v0, v1, p1, v4, v5}, Lcom/google/crypto/tink/shaded/protobuf/q3;->O(Ljava/lang/Object;IILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/n4;)Ljava/lang/Object;

    .line 243
    move-result-object p1

    .line 244
    return-object p1

    .line 245
    :cond_1
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 248
    move-result-object p1

    .line 249
    goto/16 :goto_1

    .line 251
    :cond_2
    sget-object p1, Lcom/google/crypto/tink/shaded/protobuf/w0$a;->a:[I

    .line 253
    invoke-virtual {p3}, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->b()Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 256
    move-result-object p6

    .line 257
    invoke-virtual {p6}, Ljava/lang/Enum;->ordinal()I

    .line 260
    move-result p6

    .line 261
    aget p1, p1, p6

    .line 263
    packed-switch p1, :pswitch_data_1

    .line 266
    const/4 p1, 0x0

    .line 267
    goto/16 :goto_1

    .line 269
    :pswitch_e
    invoke-virtual {p3}, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->f()Z

    .line 272
    move-result p1

    .line 273
    if-nez p1, :cond_4

    .line 275
    iget-object p1, p3, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->d:Lcom/google/crypto/tink/shaded/protobuf/k1$g;

    .line 277
    invoke-virtual {p5, p1}, Lcom/google/crypto/tink/shaded/protobuf/e1;->u(Lcom/google/crypto/tink/shaded/protobuf/e1$c;)Ljava/lang/Object;

    .line 280
    move-result-object p1

    .line 281
    instance-of p6, p1, Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 283
    if-eqz p6, :cond_4

    .line 285
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/i3;->a()Lcom/google/crypto/tink/shaded/protobuf/i3;

    .line 288
    move-result-object p6

    .line 289
    invoke-virtual {p6, p1}, Lcom/google/crypto/tink/shaded/protobuf/i3;->j(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/o3;

    .line 292
    move-result-object p6

    .line 293
    move-object p7, p1

    .line 294
    check-cast p7, Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 296
    invoke-virtual {p7}, Lcom/google/crypto/tink/shaded/protobuf/k1;->d9()Z

    .line 299
    move-result p7

    .line 300
    if-nez p7, :cond_3

    .line 302
    invoke-interface {p6}, Lcom/google/crypto/tink/shaded/protobuf/o3;->e()Ljava/lang/Object;

    .line 305
    move-result-object p7

    .line 306
    invoke-interface {p6, p7, p1}, Lcom/google/crypto/tink/shaded/protobuf/o3;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 309
    iget-object p1, p3, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->d:Lcom/google/crypto/tink/shaded/protobuf/k1$g;

    .line 311
    invoke-virtual {p5, p1, p7}, Lcom/google/crypto/tink/shaded/protobuf/e1;->P(Lcom/google/crypto/tink/shaded/protobuf/e1$c;Ljava/lang/Object;)V

    .line 314
    move-object p1, p7

    .line 315
    :cond_3
    invoke-interface {p2, p1, p6, p4}, Lcom/google/crypto/tink/shaded/protobuf/m3;->Q(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)V

    .line 318
    return-object v4

    .line 319
    :cond_4
    invoke-virtual {p3}, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->c()Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 322
    move-result-object p1

    .line 323
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 326
    move-result-object p1

    .line 327
    invoke-interface {p2, p1, p4}, Lcom/google/crypto/tink/shaded/protobuf/m3;->R(Ljava/lang/Class;Lcom/google/crypto/tink/shaded/protobuf/u0;)Ljava/lang/Object;

    .line 330
    move-result-object p1

    .line 331
    goto/16 :goto_1

    .line 333
    :pswitch_f
    invoke-virtual {p3}, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->f()Z

    .line 336
    move-result p1

    .line 337
    if-nez p1, :cond_6

    .line 339
    iget-object p1, p3, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->d:Lcom/google/crypto/tink/shaded/protobuf/k1$g;

    .line 341
    invoke-virtual {p5, p1}, Lcom/google/crypto/tink/shaded/protobuf/e1;->u(Lcom/google/crypto/tink/shaded/protobuf/e1$c;)Ljava/lang/Object;

    .line 344
    move-result-object p1

    .line 345
    instance-of p6, p1, Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 347
    if-eqz p6, :cond_6

    .line 349
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/i3;->a()Lcom/google/crypto/tink/shaded/protobuf/i3;

    .line 352
    move-result-object p6

    .line 353
    invoke-virtual {p6, p1}, Lcom/google/crypto/tink/shaded/protobuf/i3;->j(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/o3;

    .line 356
    move-result-object p6

    .line 357
    move-object p7, p1

    .line 358
    check-cast p7, Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 360
    invoke-virtual {p7}, Lcom/google/crypto/tink/shaded/protobuf/k1;->d9()Z

    .line 363
    move-result p7

    .line 364
    if-nez p7, :cond_5

    .line 366
    invoke-interface {p6}, Lcom/google/crypto/tink/shaded/protobuf/o3;->e()Ljava/lang/Object;

    .line 369
    move-result-object p7

    .line 370
    invoke-interface {p6, p7, p1}, Lcom/google/crypto/tink/shaded/protobuf/o3;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 373
    iget-object p1, p3, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->d:Lcom/google/crypto/tink/shaded/protobuf/k1$g;

    .line 375
    invoke-virtual {p5, p1, p7}, Lcom/google/crypto/tink/shaded/protobuf/e1;->P(Lcom/google/crypto/tink/shaded/protobuf/e1$c;Ljava/lang/Object;)V

    .line 378
    move-object p1, p7

    .line 379
    :cond_5
    invoke-interface {p2, p1, p6, p4}, Lcom/google/crypto/tink/shaded/protobuf/m3;->J(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)V

    .line 382
    return-object v4

    .line 383
    :cond_6
    invoke-virtual {p3}, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->c()Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 386
    move-result-object p1

    .line 387
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 390
    move-result-object p1

    .line 391
    invoke-interface {p2, p1, p4}, Lcom/google/crypto/tink/shaded/protobuf/m3;->L(Ljava/lang/Class;Lcom/google/crypto/tink/shaded/protobuf/u0;)Ljava/lang/Object;

    .line 394
    move-result-object p1

    .line 395
    goto/16 :goto_1

    .line 397
    :pswitch_10
    invoke-interface {p2}, Lcom/google/crypto/tink/shaded/protobuf/m3;->G()Ljava/lang/String;

    .line 400
    move-result-object p1

    .line 401
    goto/16 :goto_1

    .line 403
    :pswitch_11
    invoke-interface {p2}, Lcom/google/crypto/tink/shaded/protobuf/m3;->g()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 406
    move-result-object p1

    .line 407
    goto/16 :goto_1

    .line 409
    :pswitch_12
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 411
    const-string p2, "Shouldn\'t reach here."

    .line 413
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 416
    throw p1

    .line 417
    :pswitch_13
    invoke-interface {p2}, Lcom/google/crypto/tink/shaded/protobuf/m3;->F()J

    .line 420
    move-result-wide p1

    .line 421
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 424
    move-result-object p1

    .line 425
    goto/16 :goto_1

    .line 427
    :pswitch_14
    invoke-interface {p2}, Lcom/google/crypto/tink/shaded/protobuf/m3;->e()I

    .line 430
    move-result p1

    .line 431
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 434
    move-result-object p1

    .line 435
    goto :goto_1

    .line 436
    :pswitch_15
    invoke-interface {p2}, Lcom/google/crypto/tink/shaded/protobuf/m3;->b()J

    .line 439
    move-result-wide p1

    .line 440
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 443
    move-result-object p1

    .line 444
    goto :goto_1

    .line 445
    :pswitch_16
    invoke-interface {p2}, Lcom/google/crypto/tink/shaded/protobuf/m3;->H()I

    .line 448
    move-result p1

    .line 449
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 452
    move-result-object p1

    .line 453
    goto :goto_1

    .line 454
    :pswitch_17
    invoke-interface {p2}, Lcom/google/crypto/tink/shaded/protobuf/m3;->c()I

    .line 457
    move-result p1

    .line 458
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 461
    move-result-object p1

    .line 462
    goto :goto_1

    .line 463
    :pswitch_18
    invoke-interface {p2}, Lcom/google/crypto/tink/shaded/protobuf/m3;->w()Z

    .line 466
    move-result p1

    .line 467
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 470
    move-result-object p1

    .line 471
    goto :goto_1

    .line 472
    :pswitch_19
    invoke-interface {p2}, Lcom/google/crypto/tink/shaded/protobuf/m3;->E()I

    .line 475
    move-result p1

    .line 476
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 479
    move-result-object p1

    .line 480
    goto :goto_1

    .line 481
    :pswitch_1a
    invoke-interface {p2}, Lcom/google/crypto/tink/shaded/protobuf/m3;->u()J

    .line 484
    move-result-wide p1

    .line 485
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 488
    move-result-object p1

    .line 489
    goto :goto_1

    .line 490
    :pswitch_1b
    invoke-interface {p2}, Lcom/google/crypto/tink/shaded/protobuf/m3;->B()I

    .line 493
    move-result p1

    .line 494
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 497
    move-result-object p1

    .line 498
    goto :goto_1

    .line 499
    :pswitch_1c
    invoke-interface {p2}, Lcom/google/crypto/tink/shaded/protobuf/m3;->i()J

    .line 502
    move-result-wide p1

    .line 503
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 506
    move-result-object p1

    .line 507
    goto :goto_1

    .line 508
    :pswitch_1d
    invoke-interface {p2}, Lcom/google/crypto/tink/shaded/protobuf/m3;->t()J

    .line 511
    move-result-wide p1

    .line 512
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 515
    move-result-object p1

    .line 516
    goto :goto_1

    .line 517
    :pswitch_1e
    invoke-interface {p2}, Lcom/google/crypto/tink/shaded/protobuf/m3;->readFloat()F

    .line 520
    move-result p1

    .line 521
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 524
    move-result-object p1

    .line 525
    goto :goto_1

    .line 526
    :pswitch_1f
    invoke-interface {p2}, Lcom/google/crypto/tink/shaded/protobuf/m3;->readDouble()D

    .line 529
    move-result-wide p1

    .line 530
    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 533
    move-result-object p1

    .line 534
    :goto_1
    invoke-virtual {p3}, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->f()Z

    .line 537
    move-result p2

    .line 538
    if-eqz p2, :cond_7

    .line 540
    iget-object p2, p3, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->d:Lcom/google/crypto/tink/shaded/protobuf/k1$g;

    .line 542
    invoke-virtual {p5, p2, p1}, Lcom/google/crypto/tink/shaded/protobuf/e1;->h(Lcom/google/crypto/tink/shaded/protobuf/e1$c;Ljava/lang/Object;)V

    .line 545
    return-object v4

    .line 546
    :cond_7
    sget-object p2, Lcom/google/crypto/tink/shaded/protobuf/w0$a;->a:[I

    .line 548
    invoke-virtual {p3}, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->b()Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 551
    move-result-object p4

    .line 552
    invoke-virtual {p4}, Ljava/lang/Enum;->ordinal()I

    .line 555
    move-result p4

    .line 556
    aget p2, p2, p4

    .line 558
    const/16 p4, 0x11

    .line 560
    if-eq p2, p4, :cond_8

    .line 562
    const/16 p4, 0x12

    .line 564
    if-eq p2, p4, :cond_8

    .line 566
    goto :goto_2

    .line 567
    :cond_8
    iget-object p2, p3, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->d:Lcom/google/crypto/tink/shaded/protobuf/k1$g;

    .line 569
    invoke-virtual {p5, p2}, Lcom/google/crypto/tink/shaded/protobuf/e1;->u(Lcom/google/crypto/tink/shaded/protobuf/e1$c;)Ljava/lang/Object;

    .line 572
    move-result-object p2

    .line 573
    if-eqz p2, :cond_9

    .line 575
    invoke-static {p2, p1}, Lcom/google/crypto/tink/shaded/protobuf/r1;->v(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 578
    move-result-object p1

    .line 579
    :cond_9
    :goto_2
    iget-object p2, p3, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->d:Lcom/google/crypto/tink/shaded/protobuf/k1$g;

    .line 581
    invoke-virtual {p5, p2, p1}, Lcom/google/crypto/tink/shaded/protobuf/e1;->P(Lcom/google/crypto/tink/shaded/protobuf/e1$c;Ljava/lang/Object;)V

    .line 584
    return-object v4

    .line 29
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 263
    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
    .end packed-switch
.end method

.method h(Lcom/google/crypto/tink/shaded/protobuf/m3;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/u0;Lcom/google/crypto/tink/shaded/protobuf/e1;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "reader",
            "extensionObject",
            "extensionRegistry",
            "extensions"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/crypto/tink/shaded/protobuf/m3;",
            "Ljava/lang/Object;",
            "Lcom/google/crypto/tink/shaded/protobuf/u0;",
            "Lcom/google/crypto/tink/shaded/protobuf/e1<",
            "Lcom/google/crypto/tink/shaded/protobuf/k1$g;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    check-cast p2, Lcom/google/crypto/tink/shaded/protobuf/k1$h;

    .line 3
    invoke-virtual {p2}, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->c()Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    move-result-object v0

    .line 11
    invoke-interface {p1, v0, p3}, Lcom/google/crypto/tink/shaded/protobuf/m3;->R(Ljava/lang/Class;Lcom/google/crypto/tink/shaded/protobuf/u0;)Ljava/lang/Object;

    .line 14
    move-result-object p1

    .line 15
    iget-object p2, p2, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->d:Lcom/google/crypto/tink/shaded/protobuf/k1$g;

    .line 17
    invoke-virtual {p4, p2, p1}, Lcom/google/crypto/tink/shaded/protobuf/e1;->P(Lcom/google/crypto/tink/shaded/protobuf/e1$c;Ljava/lang/Object;)V

    .line 20
    return-void
.end method

.method i(Lcom/google/crypto/tink/shaded/protobuf/u;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/u0;Lcom/google/crypto/tink/shaded/protobuf/e1;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "data",
            "extensionObject",
            "extensionRegistry",
            "extensions"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/crypto/tink/shaded/protobuf/u;",
            "Ljava/lang/Object;",
            "Lcom/google/crypto/tink/shaded/protobuf/u0;",
            "Lcom/google/crypto/tink/shaded/protobuf/e1<",
            "Lcom/google/crypto/tink/shaded/protobuf/k1$g;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    check-cast p2, Lcom/google/crypto/tink/shaded/protobuf/k1$h;

    .line 3
    invoke-virtual {p2}, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->c()Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lcom/google/crypto/tink/shaded/protobuf/o2;->N1()Lcom/google/crypto/tink/shaded/protobuf/o2$a;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/u;->c0()Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 14
    move-result-object p1

    .line 15
    invoke-interface {v0, p1, p3}, Lcom/google/crypto/tink/shaded/protobuf/o2$a;->r7(Lcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/u0;)Lcom/google/crypto/tink/shaded/protobuf/o2$a;

    .line 18
    iget-object p2, p2, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->d:Lcom/google/crypto/tink/shaded/protobuf/k1$g;

    .line 20
    invoke-interface {v0}, Lcom/google/crypto/tink/shaded/protobuf/o2$a;->J1()Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 23
    move-result-object p3

    .line 24
    invoke-virtual {p4, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/e1;->P(Lcom/google/crypto/tink/shaded/protobuf/e1$c;Ljava/lang/Object;)V

    .line 27
    const/4 p2, 0x0

    .line 28
    invoke-virtual {p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/z;->a(I)V

    .line 31
    return-void
.end method

.method j(Lcom/google/crypto/tink/shaded/protobuf/y4;Ljava/util/Map$Entry;)V
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "writer",
            "extension"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/crypto/tink/shaded/protobuf/y4;",
            "Ljava/util/Map$Entry<",
            "**>;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;

    .line 7
    iget-boolean v1, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->d:Z

    .line 9
    if-eqz v1, :cond_0

    .line 11
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/w0$a;->a:[I

    .line 13
    iget-object v2, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->c:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 15
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 18
    move-result v2

    .line 19
    aget v1, v1, v2

    .line 21
    const/4 v2, 0x0

    .line 22
    packed-switch v1, :pswitch_data_0

    .line 25
    goto/16 :goto_0

    .line 27
    :pswitch_0
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Ljava/util/List;

    .line 33
    if-eqz v1, :cond_1

    .line 35
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 38
    move-result v3

    .line 39
    if-nez v3, :cond_1

    .line 41
    iget v0, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->b:I

    .line 43
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 46
    move-result-object p2

    .line 47
    check-cast p2, Ljava/util/List;

    .line 49
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/i3;->a()Lcom/google/crypto/tink/shaded/protobuf/i3;

    .line 52
    move-result-object v3

    .line 53
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {v3, v1}, Lcom/google/crypto/tink/shaded/protobuf/i3;->i(Ljava/lang/Class;)Lcom/google/crypto/tink/shaded/protobuf/o3;

    .line 64
    move-result-object v1

    .line 65
    invoke-static {v0, p2, p1, v1}, Lcom/google/crypto/tink/shaded/protobuf/q3;->p0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Lcom/google/crypto/tink/shaded/protobuf/o3;)V

    .line 68
    return-void

    .line 69
    :pswitch_1
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 72
    move-result-object v1

    .line 73
    check-cast v1, Ljava/util/List;

    .line 75
    if-eqz v1, :cond_1

    .line 77
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 80
    move-result v3

    .line 81
    if-nez v3, :cond_1

    .line 83
    iget v0, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->b:I

    .line 85
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 88
    move-result-object p2

    .line 89
    check-cast p2, Ljava/util/List;

    .line 91
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/i3;->a()Lcom/google/crypto/tink/shaded/protobuf/i3;

    .line 94
    move-result-object v3

    .line 95
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 98
    move-result-object v1

    .line 99
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 102
    move-result-object v1

    .line 103
    invoke-virtual {v3, v1}, Lcom/google/crypto/tink/shaded/protobuf/i3;->i(Ljava/lang/Class;)Lcom/google/crypto/tink/shaded/protobuf/o3;

    .line 106
    move-result-object v1

    .line 107
    invoke-static {v0, p2, p1, v1}, Lcom/google/crypto/tink/shaded/protobuf/q3;->h0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Lcom/google/crypto/tink/shaded/protobuf/o3;)V

    .line 110
    return-void

    .line 111
    :pswitch_2
    iget v0, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->b:I

    .line 113
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 116
    move-result-object p2

    .line 117
    check-cast p2, Ljava/util/List;

    .line 119
    invoke-static {v0, p2, p1}, Lcom/google/crypto/tink/shaded/protobuf/q3;->A0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;)V

    .line 122
    return-void

    .line 123
    :pswitch_3
    iget v0, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->b:I

    .line 125
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 128
    move-result-object p2

    .line 129
    check-cast p2, Ljava/util/List;

    .line 131
    invoke-static {v0, p2, p1}, Lcom/google/crypto/tink/shaded/protobuf/q3;->V(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;)V

    .line 134
    return-void

    .line 135
    :pswitch_4
    iget v1, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->b:I

    .line 137
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 140
    move-result-object p2

    .line 141
    check-cast p2, Ljava/util/List;

    .line 143
    iget-boolean v0, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->e:Z

    .line 145
    invoke-static {v1, p2, p1, v0}, Lcom/google/crypto/tink/shaded/protobuf/q3;->j0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 148
    return-void

    .line 149
    :pswitch_5
    iget v1, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->b:I

    .line 151
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 154
    move-result-object p2

    .line 155
    check-cast p2, Ljava/util/List;

    .line 157
    iget-boolean v0, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->e:Z

    .line 159
    invoke-static {v1, p2, p1, v0}, Lcom/google/crypto/tink/shaded/protobuf/q3;->x0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 162
    return-void

    .line 163
    :pswitch_6
    iget v1, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->b:I

    .line 165
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 168
    move-result-object p2

    .line 169
    check-cast p2, Ljava/util/List;

    .line 171
    iget-boolean v0, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->e:Z

    .line 173
    invoke-static {v1, p2, p1, v0}, Lcom/google/crypto/tink/shaded/protobuf/q3;->v0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 176
    return-void

    .line 177
    :pswitch_7
    iget v1, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->b:I

    .line 179
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 182
    move-result-object p2

    .line 183
    check-cast p2, Ljava/util/List;

    .line 185
    iget-boolean v0, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->e:Z

    .line 187
    invoke-static {v1, p2, p1, v0}, Lcom/google/crypto/tink/shaded/protobuf/q3;->t0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 190
    return-void

    .line 191
    :pswitch_8
    iget v1, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->b:I

    .line 193
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 196
    move-result-object p2

    .line 197
    check-cast p2, Ljava/util/List;

    .line 199
    iget-boolean v0, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->e:Z

    .line 201
    invoke-static {v1, p2, p1, v0}, Lcom/google/crypto/tink/shaded/protobuf/q3;->r0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 204
    return-void

    .line 205
    :pswitch_9
    iget v1, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->b:I

    .line 207
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 210
    move-result-object p2

    .line 211
    check-cast p2, Ljava/util/List;

    .line 213
    iget-boolean v0, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->e:Z

    .line 215
    invoke-static {v1, p2, p1, v0}, Lcom/google/crypto/tink/shaded/protobuf/q3;->C0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 218
    return-void

    .line 219
    :pswitch_a
    iget v1, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->b:I

    .line 221
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 224
    move-result-object p2

    .line 225
    check-cast p2, Ljava/util/List;

    .line 227
    iget-boolean v0, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->e:Z

    .line 229
    invoke-static {v1, p2, p1, v0}, Lcom/google/crypto/tink/shaded/protobuf/q3;->T(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 232
    return-void

    .line 233
    :pswitch_b
    iget v1, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->b:I

    .line 235
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 238
    move-result-object p2

    .line 239
    check-cast p2, Ljava/util/List;

    .line 241
    iget-boolean v0, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->e:Z

    .line 243
    invoke-static {v1, p2, p1, v0}, Lcom/google/crypto/tink/shaded/protobuf/q3;->b0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 246
    return-void

    .line 247
    :pswitch_c
    iget v1, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->b:I

    .line 249
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 252
    move-result-object p2

    .line 253
    check-cast p2, Ljava/util/List;

    .line 255
    iget-boolean v0, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->e:Z

    .line 257
    invoke-static {v1, p2, p1, v0}, Lcom/google/crypto/tink/shaded/protobuf/q3;->d0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 260
    return-void

    .line 261
    :pswitch_d
    iget v1, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->b:I

    .line 263
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 266
    move-result-object p2

    .line 267
    check-cast p2, Ljava/util/List;

    .line 269
    iget-boolean v0, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->e:Z

    .line 271
    invoke-static {v1, p2, p1, v0}, Lcom/google/crypto/tink/shaded/protobuf/q3;->j0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 274
    return-void

    .line 275
    :pswitch_e
    iget v1, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->b:I

    .line 277
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 280
    move-result-object p2

    .line 281
    check-cast p2, Ljava/util/List;

    .line 283
    iget-boolean v0, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->e:Z

    .line 285
    invoke-static {v1, p2, p1, v0}, Lcom/google/crypto/tink/shaded/protobuf/q3;->E0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 288
    return-void

    .line 289
    :pswitch_f
    iget v1, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->b:I

    .line 291
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 294
    move-result-object p2

    .line 295
    check-cast p2, Ljava/util/List;

    .line 297
    iget-boolean v0, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->e:Z

    .line 299
    invoke-static {v1, p2, p1, v0}, Lcom/google/crypto/tink/shaded/protobuf/q3;->l0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 302
    return-void

    .line 303
    :pswitch_10
    iget v1, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->b:I

    .line 305
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 308
    move-result-object p2

    .line 309
    check-cast p2, Ljava/util/List;

    .line 311
    iget-boolean v0, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->e:Z

    .line 313
    invoke-static {v1, p2, p1, v0}, Lcom/google/crypto/tink/shaded/protobuf/q3;->f0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 316
    return-void

    .line 317
    :pswitch_11
    iget v1, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->b:I

    .line 319
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 322
    move-result-object p2

    .line 323
    check-cast p2, Ljava/util/List;

    .line 325
    iget-boolean v0, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->e:Z

    .line 327
    invoke-static {v1, p2, p1, v0}, Lcom/google/crypto/tink/shaded/protobuf/q3;->X(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 330
    return-void

    .line 331
    :cond_0
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/w0$a;->a:[I

    .line 333
    iget-object v2, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->c:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 335
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 338
    move-result v2

    .line 339
    aget v1, v1, v2

    .line 341
    packed-switch v1, :pswitch_data_1

    .line 344
    :cond_1
    :goto_0
    return-void

    .line 345
    :pswitch_12
    iget v0, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->b:I

    .line 347
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 350
    move-result-object v1

    .line 351
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/i3;->a()Lcom/google/crypto/tink/shaded/protobuf/i3;

    .line 354
    move-result-object v2

    .line 355
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 358
    move-result-object p2

    .line 359
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 362
    move-result-object p2

    .line 363
    invoke-virtual {v2, p2}, Lcom/google/crypto/tink/shaded/protobuf/i3;->i(Ljava/lang/Class;)Lcom/google/crypto/tink/shaded/protobuf/o3;

    .line 366
    move-result-object p2

    .line 367
    invoke-interface {p1, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/y4;->Q(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/o3;)V

    .line 370
    return-void

    .line 371
    :pswitch_13
    iget v0, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->b:I

    .line 373
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 376
    move-result-object v1

    .line 377
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/i3;->a()Lcom/google/crypto/tink/shaded/protobuf/i3;

    .line 380
    move-result-object v2

    .line 381
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 384
    move-result-object p2

    .line 385
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 388
    move-result-object p2

    .line 389
    invoke-virtual {v2, p2}, Lcom/google/crypto/tink/shaded/protobuf/i3;->i(Ljava/lang/Class;)Lcom/google/crypto/tink/shaded/protobuf/o3;

    .line 392
    move-result-object p2

    .line 393
    invoke-interface {p1, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/y4;->O(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/o3;)V

    .line 396
    return-void

    .line 397
    :pswitch_14
    iget v0, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->b:I

    .line 399
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 402
    move-result-object p2

    .line 403
    check-cast p2, Ljava/lang/String;

    .line 405
    invoke-interface {p1, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/y4;->e(ILjava/lang/String;)V

    .line 408
    return-void

    .line 409
    :pswitch_15
    iget v0, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->b:I

    .line 411
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 414
    move-result-object p2

    .line 415
    check-cast p2, Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 417
    invoke-interface {p1, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/y4;->S(ILcom/google/crypto/tink/shaded/protobuf/u;)V

    .line 420
    return-void

    .line 421
    :pswitch_16
    iget v0, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->b:I

    .line 423
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 426
    move-result-object p2

    .line 427
    check-cast p2, Ljava/lang/Integer;

    .line 429
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 432
    move-result p2

    .line 433
    invoke-interface {p1, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/y4;->h(II)V

    .line 436
    return-void

    .line 437
    :pswitch_17
    iget v0, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->b:I

    .line 439
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 442
    move-result-object p2

    .line 443
    check-cast p2, Ljava/lang/Long;

    .line 445
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 448
    move-result-wide v1

    .line 449
    invoke-interface {p1, v0, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/y4;->k(IJ)V

    .line 452
    return-void

    .line 453
    :pswitch_18
    iget v0, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->b:I

    .line 455
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 458
    move-result-object p2

    .line 459
    check-cast p2, Ljava/lang/Integer;

    .line 461
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 464
    move-result p2

    .line 465
    invoke-interface {p1, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/y4;->M(II)V

    .line 468
    return-void

    .line 469
    :pswitch_19
    iget v0, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->b:I

    .line 471
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 474
    move-result-object p2

    .line 475
    check-cast p2, Ljava/lang/Long;

    .line 477
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 480
    move-result-wide v1

    .line 481
    invoke-interface {p1, v0, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/y4;->y(IJ)V

    .line 484
    return-void

    .line 485
    :pswitch_1a
    iget v0, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->b:I

    .line 487
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 490
    move-result-object p2

    .line 491
    check-cast p2, Ljava/lang/Integer;

    .line 493
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 496
    move-result p2

    .line 497
    invoke-interface {p1, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/y4;->q(II)V

    .line 500
    return-void

    .line 501
    :pswitch_1b
    iget v0, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->b:I

    .line 503
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 506
    move-result-object p2

    .line 507
    check-cast p2, Ljava/lang/Integer;

    .line 509
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 512
    move-result p2

    .line 513
    invoke-interface {p1, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/y4;->l(II)V

    .line 516
    return-void

    .line 517
    :pswitch_1c
    iget v0, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->b:I

    .line 519
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 522
    move-result-object p2

    .line 523
    check-cast p2, Ljava/lang/Boolean;

    .line 525
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 528
    move-result p2

    .line 529
    invoke-interface {p1, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/y4;->p(IZ)V

    .line 532
    return-void

    .line 533
    :pswitch_1d
    iget v0, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->b:I

    .line 535
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 538
    move-result-object p2

    .line 539
    check-cast p2, Ljava/lang/Integer;

    .line 541
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 544
    move-result p2

    .line 545
    invoke-interface {p1, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/y4;->c(II)V

    .line 548
    return-void

    .line 549
    :pswitch_1e
    iget v0, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->b:I

    .line 551
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 554
    move-result-object p2

    .line 555
    check-cast p2, Ljava/lang/Long;

    .line 557
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 560
    move-result-wide v1

    .line 561
    invoke-interface {p1, v0, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/y4;->n(IJ)V

    .line 564
    return-void

    .line 565
    :pswitch_1f
    iget v0, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->b:I

    .line 567
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 570
    move-result-object p2

    .line 571
    check-cast p2, Ljava/lang/Integer;

    .line 573
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 576
    move-result p2

    .line 577
    invoke-interface {p1, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/y4;->h(II)V

    .line 580
    return-void

    .line 581
    :pswitch_20
    iget v0, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->b:I

    .line 583
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 586
    move-result-object p2

    .line 587
    check-cast p2, Ljava/lang/Long;

    .line 589
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 592
    move-result-wide v1

    .line 593
    invoke-interface {p1, v0, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/y4;->f(IJ)V

    .line 596
    return-void

    .line 597
    :pswitch_21
    iget v0, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->b:I

    .line 599
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 602
    move-result-object p2

    .line 603
    check-cast p2, Ljava/lang/Long;

    .line 605
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 608
    move-result-wide v1

    .line 609
    invoke-interface {p1, v0, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/y4;->F(IJ)V

    .line 612
    return-void

    .line 613
    :pswitch_22
    iget v0, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->b:I

    .line 615
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 618
    move-result-object p2

    .line 619
    check-cast p2, Ljava/lang/Float;

    .line 621
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 624
    move-result p2

    .line 625
    invoke-interface {p1, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/y4;->J(IF)V

    .line 628
    return-void

    .line 629
    :pswitch_23
    iget v0, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->b:I

    .line 631
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 634
    move-result-object p2

    .line 635
    check-cast p2, Ljava/lang/Double;

    .line 637
    invoke-virtual {p2}, Ljava/lang/Double;->doubleValue()D

    .line 640
    move-result-wide v1

    .line 641
    invoke-interface {p1, v0, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/y4;->B(ID)V

    .line 644
    return-void

    .line 22
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 341
    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
    .end packed-switch
.end method

.method k(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/e1;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "message",
            "extensions"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcom/google/crypto/tink/shaded/protobuf/e1<",
            "Lcom/google/crypto/tink/shaded/protobuf/k1$g;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Lcom/google/crypto/tink/shaded/protobuf/k1$e;

    .line 3
    iput-object p2, p1, Lcom/google/crypto/tink/shaded/protobuf/k1$e;->extensions:Lcom/google/crypto/tink/shaded/protobuf/e1;

    .line 5
    return-void
.end method
