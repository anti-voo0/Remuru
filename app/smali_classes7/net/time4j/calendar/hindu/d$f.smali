.class Lnet/time4j/calendar/hindu/d$f;
.super Lnet/time4j/format/d;
.source "HinduCalendar.java"

# interfaces
.implements Lnet/time4j/calendar/hindu/a;
.implements Lnet/time4j/engine/a0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lnet/time4j/calendar/hindu/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "f"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lnet/time4j/format/d<",
        "Lnet/time4j/calendar/hindu/g;",
        ">;",
        "Lnet/time4j/calendar/hindu/a<",
        "Lnet/time4j/calendar/hindu/g;",
        ">;",
        "Lnet/time4j/engine/a0<",
        "Lnet/time4j/calendar/hindu/d;",
        "Lnet/time4j/calendar/hindu/g;",
        ">;"
    }
.end annotation


# static fields
.field static final b:Lnet/time4j/calendar/hindu/d$f;

.field private static final serialVersionUID:J = 0x6790e5e0ead0f515L


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/calendar/hindu/d$f;

    .line 3
    invoke-direct {v0}, Lnet/time4j/calendar/hindu/d$f;-><init>()V

    .line 6
    sput-object v0, Lnet/time4j/calendar/hindu/d$f;->b:Lnet/time4j/calendar/hindu/d$f;

    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 1

    .prologue
    .line 1
    const-string v0, "MONTH_OF_YEAR"

    .line 3
    invoke-direct {p0, v0}, Lnet/time4j/engine/e;-><init>(Ljava/lang/String;)V

    .line 6
    return-void
.end method


# virtual methods
.method public J0(Lnet/time4j/engine/p;Ljava/lang/Appendable;Lnet/time4j/engine/d;)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lnet/time4j/engine/ChronoException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1, p3}, Lnet/time4j/calendar/hindu/d;->s0(Lnet/time4j/engine/p;Lnet/time4j/engine/d;)Lnet/time4j/calendar/hindu/j;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lnet/time4j/format/a;->c:Lnet/time4j/engine/c;

    .line 7
    sget-object v2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 9
    invoke-interface {p3, v1, v2}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Ljava/util/Locale;

    .line 15
    sget-object v2, Lec/a;->W1:Lnet/time4j/engine/c;

    .line 17
    const/4 v3, 0x0

    .line 18
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    move-result-object v4

    .line 22
    invoke-interface {p3, v2, v4}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Ljava/lang/Integer;

    .line 28
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 31
    move-result v2

    .line 32
    sget-object v4, Lnet/time4j/calendar/hindu/d;->l:Lnet/time4j/calendar/hindu/a;

    .line 34
    invoke-interface {p1, v4}, Lnet/time4j/engine/p;->v(Lnet/time4j/engine/q;)Ljava/lang/Object;

    .line 37
    move-result-object p1

    .line 38
    check-cast p1, Lnet/time4j/calendar/hindu/g;

    .line 40
    invoke-virtual {p1}, Lnet/time4j/calendar/hindu/g;->a()Z

    .line 43
    move-result v4

    .line 44
    if-eqz v4, :cond_0

    .line 46
    const-string v4, "generic"

    .line 48
    invoke-static {v4, v1}, Lnet/time4j/format/b;->d(Ljava/lang/String;Ljava/util/Locale;)Lnet/time4j/format/b;

    .line 51
    move-result-object v4

    .line 52
    invoke-virtual {v4}, Lnet/time4j/format/b;->o()Ljava/util/Map;

    .line 55
    move-result-object v4

    .line 56
    sget-object v5, Lnet/time4j/calendar/hindu/h;->b:Lnet/time4j/engine/c;

    .line 58
    const-string v6, "leap-alignment"

    .line 60
    invoke-interface {v4, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    move-result-object v6

    .line 64
    const-string v7, "R"

    .line 66
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 69
    move-result v6

    .line 70
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 73
    move-result-object v6

    .line 74
    invoke-interface {p3, v5, v6}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    move-result-object v5

    .line 78
    check-cast v5, Ljava/lang/Boolean;

    .line 80
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 83
    move-result v5

    .line 84
    sget-object v6, Lnet/time4j/calendar/hindu/h;->a:Lnet/time4j/engine/c;

    .line 86
    const-string v7, "leap-indicator"

    .line 88
    invoke-interface {v4, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 91
    move-result-object v4

    .line 92
    check-cast v4, Ljava/lang/String;

    .line 94
    invoke-virtual {v4, v3}, Ljava/lang/String;->charAt(I)C

    .line 97
    move-result v4

    .line 98
    invoke-static {v4}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 101
    move-result-object v4

    .line 102
    invoke-interface {p3, v6, v4}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 105
    move-result-object v4

    .line 106
    check-cast v4, Ljava/lang/Character;

    .line 108
    invoke-virtual {v4}, Ljava/lang/Character;->charValue()C

    .line 111
    move-result v4

    .line 112
    const-string v6, "hindu"

    .line 114
    invoke-static {v6, v1}, Lnet/time4j/format/b;->d(Ljava/lang/String;Ljava/util/Locale;)Lnet/time4j/format/b;

    .line 117
    move-result-object v6

    .line 118
    invoke-virtual {v6}, Lnet/time4j/format/b;->o()Ljava/util/Map;

    .line 121
    move-result-object v6

    .line 122
    const-string v7, "adhika"

    .line 124
    invoke-interface {v6, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 127
    move-result-object v6

    .line 128
    check-cast v6, Ljava/lang/String;

    .line 130
    goto :goto_0

    .line 131
    :cond_0
    const/16 v4, 0x2a

    .line 133
    const-string v6, ""

    .line 135
    move v5, v3

    .line 136
    :goto_0
    if-nez v2, :cond_5

    .line 138
    invoke-virtual {v0}, Lnet/time4j/calendar/hindu/j;->o()Z

    .line 141
    move-result v2

    .line 142
    if-eqz v2, :cond_1

    .line 144
    sget-object v2, Lnet/time4j/calendar/hindu/g;->c:Lnet/time4j/engine/c;

    .line 146
    invoke-virtual {v0}, Lnet/time4j/calendar/hindu/j;->q()Z

    .line 149
    move-result v0

    .line 150
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 153
    move-result-object v0

    .line 154
    invoke-interface {p3, v2, v0}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 157
    move-result-object v0

    .line 158
    check-cast v0, Ljava/lang/Boolean;

    .line 160
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 163
    move-result v0

    .line 164
    if-eqz v0, :cond_1

    .line 166
    invoke-virtual {p1, v1}, Lnet/time4j/calendar/hindu/g;->g(Ljava/util/Locale;)Ljava/lang/String;

    .line 169
    move-result-object p1

    .line 170
    invoke-interface {p2, p1}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 173
    return-void

    .line 174
    :cond_1
    sget-object v0, Lnet/time4j/format/a;->g:Lnet/time4j/engine/c;

    .line 176
    sget-object v2, Lnet/time4j/format/x;->WIDE:Lnet/time4j/format/x;

    .line 178
    invoke-interface {p3, v0, v2}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 181
    move-result-object v0

    .line 182
    check-cast v0, Lnet/time4j/format/x;

    .line 184
    sget-object v3, Lnet/time4j/format/a;->h:Lnet/time4j/engine/c;

    .line 186
    sget-object v7, Lnet/time4j/format/m;->FORMAT:Lnet/time4j/format/m;

    .line 188
    invoke-interface {p3, v3, v7}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 191
    move-result-object p3

    .line 192
    check-cast p3, Lnet/time4j/format/m;

    .line 194
    invoke-virtual {p1}, Lnet/time4j/calendar/hindu/g;->a()Z

    .line 197
    move-result v3

    .line 198
    const/16 v7, 0x20

    .line 200
    if-eqz v3, :cond_3

    .line 202
    if-nez v5, :cond_3

    .line 204
    if-ne v0, v2, :cond_2

    .line 206
    invoke-interface {p2, v6}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 209
    invoke-interface {p2, v7}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 212
    goto :goto_1

    .line 213
    :cond_2
    invoke-interface {p2, v4}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 216
    :goto_1
    invoke-virtual {p1}, Lnet/time4j/calendar/hindu/g;->h()Lnet/time4j/calendar/b0;

    .line 219
    move-result-object p1

    .line 220
    invoke-static {p1}, Lnet/time4j/calendar/hindu/g;->i(Lnet/time4j/calendar/b0;)Lnet/time4j/calendar/hindu/g;

    .line 223
    move-result-object p1

    .line 224
    :cond_3
    invoke-virtual {p1, v1, v0, p3}, Lnet/time4j/calendar/hindu/g;->e(Ljava/util/Locale;Lnet/time4j/format/x;Lnet/time4j/format/m;)Ljava/lang/String;

    .line 227
    move-result-object p1

    .line 228
    invoke-interface {p2, p1}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 231
    if-eqz v5, :cond_9

    .line 233
    if-ne v0, v2, :cond_4

    .line 235
    invoke-interface {p2, v7}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 238
    invoke-interface {p2, v6}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 241
    return-void

    .line 242
    :cond_4
    invoke-interface {p2, v4}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 245
    return-void

    .line 246
    :cond_5
    invoke-virtual {p1}, Lnet/time4j/calendar/hindu/g;->a()Z

    .line 249
    move-result v1

    .line 250
    if-eqz v1, :cond_6

    .line 252
    if-nez v5, :cond_6

    .line 254
    invoke-interface {p2, v4}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 257
    :cond_6
    invoke-virtual {v0}, Lnet/time4j/calendar/hindu/j;->o()Z

    .line 260
    move-result v1

    .line 261
    if-eqz v1, :cond_7

    .line 263
    invoke-virtual {p1}, Lnet/time4j/calendar/hindu/g;->f()I

    .line 266
    move-result p1

    .line 267
    goto :goto_2

    .line 268
    :cond_7
    invoke-virtual {p1}, Lnet/time4j/calendar/hindu/g;->h()Lnet/time4j/calendar/b0;

    .line 271
    move-result-object p1

    .line 272
    invoke-virtual {p1}, Lnet/time4j/calendar/b0;->c()I

    .line 275
    move-result p1

    .line 276
    :goto_2
    sget-object v1, Lnet/time4j/format/a;->l:Lnet/time4j/engine/c;

    .line 278
    sget-object v6, Lnet/time4j/format/j;->ARABIC:Lnet/time4j/format/j;

    .line 280
    invoke-interface {p3, v1, v6}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 283
    move-result-object v1

    .line 284
    check-cast v1, Lnet/time4j/format/j;

    .line 286
    sget-object v6, Lnet/time4j/format/a;->m:Lnet/time4j/engine/c;

    .line 288
    invoke-virtual {v1}, Lnet/time4j/format/j;->j()Ljava/lang/String;

    .line 291
    move-result-object v7

    .line 292
    invoke-virtual {v7, v3}, Ljava/lang/String;->charAt(I)C

    .line 295
    move-result v3

    .line 296
    invoke-static {v3}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 299
    move-result-object v3

    .line 300
    invoke-interface {p3, v6, v3}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 303
    move-result-object p3

    .line 304
    check-cast p3, Ljava/lang/Character;

    .line 306
    invoke-virtual {p3}, Ljava/lang/Character;->charValue()C

    .line 309
    move-result p3

    .line 310
    invoke-static {v1, p3, p1}, Lec/b;->a(Lnet/time4j/format/j;CI)Ljava/lang/String;

    .line 313
    move-result-object p1

    .line 314
    invoke-virtual {v0}, Lnet/time4j/calendar/hindu/j;->o()Z

    .line 317
    move-result v0

    .line 318
    if-eqz v0, :cond_8

    .line 320
    invoke-virtual {v1}, Lnet/time4j/format/j;->l()Z

    .line 323
    move-result v0

    .line 324
    if-eqz v0, :cond_8

    .line 326
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 329
    move-result v0

    .line 330
    sub-int/2addr v2, v0

    .line 331
    :goto_3
    if-lez v2, :cond_8

    .line 333
    invoke-interface {p2, p3}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 336
    add-int/lit8 v2, v2, -0x1

    .line 338
    goto :goto_3

    .line 339
    :cond_8
    invoke-interface {p2, p1}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 342
    if-eqz v5, :cond_9

    .line 344
    invoke-interface {p2, v4}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 347
    :cond_9
    return-void
.end method

.method protected K()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public L(Lnet/time4j/calendar/hindu/d;)Lnet/time4j/engine/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/calendar/hindu/d;",
            ")",
            "Lnet/time4j/engine/q<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object p1, Lnet/time4j/calendar/hindu/d;->m:Lnet/time4j/calendar/hindu/a;

    .line 3
    return-object p1
.end method

.method public N(Lnet/time4j/calendar/hindu/d;)Lnet/time4j/engine/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/calendar/hindu/d;",
            ")",
            "Lnet/time4j/engine/q<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object p1, Lnet/time4j/calendar/hindu/d;->m:Lnet/time4j/calendar/hindu/a;

    .line 3
    return-object p1
.end method

.method public P()Lnet/time4j/calendar/hindu/g;
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0xc

    .line 3
    invoke-static {v0}, Lnet/time4j/calendar/hindu/g;->j(I)Lnet/time4j/calendar/hindu/g;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public Q()Lnet/time4j/calendar/hindu/g;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {v0}, Lnet/time4j/calendar/hindu/g;->j(I)Lnet/time4j/calendar/hindu/g;

    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method

.method public R(Lnet/time4j/calendar/hindu/d;)Lnet/time4j/calendar/hindu/g;
    .locals 5

    .prologue
    .line 1
    invoke-static {p1}, Lnet/time4j/calendar/hindu/d;->h0(Lnet/time4j/calendar/hindu/d;)Lnet/time4j/calendar/hindu/j;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lnet/time4j/calendar/hindu/j;->o()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    const/16 p1, 0xc

    .line 13
    invoke-static {p1}, Lnet/time4j/calendar/hindu/g;->k(I)Lnet/time4j/calendar/hindu/g;

    .line 16
    move-result-object p1

    .line 17
    return-object p1

    .line 18
    :cond_0
    invoke-static {p1}, Lnet/time4j/calendar/hindu/d;->h0(Lnet/time4j/calendar/hindu/d;)Lnet/time4j/calendar/hindu/j;

    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lnet/time4j/calendar/hindu/j;->f()Lnet/time4j/calendar/hindu/c;

    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {p1}, Lnet/time4j/calendar/hindu/d;->e1()Lnet/time4j/calendar/hindu/d;

    .line 29
    move-result-object p1

    .line 30
    invoke-static {p1}, Lnet/time4j/calendar/hindu/d;->q0(Lnet/time4j/calendar/hindu/d;)J

    .line 33
    move-result-wide v1

    .line 34
    const-wide/16 v3, 0x14

    .line 36
    sub-long/2addr v1, v3

    .line 37
    invoke-virtual {v0, v1, v2}, Lnet/time4j/calendar/hindu/c;->j(J)Lnet/time4j/calendar/hindu/d;

    .line 40
    move-result-object p1

    .line 41
    invoke-static {p1}, Lnet/time4j/calendar/hindu/d;->j0(Lnet/time4j/calendar/hindu/d;)Lnet/time4j/calendar/hindu/g;

    .line 44
    move-result-object p1

    .line 45
    return-object p1
.end method

.method public V(Lnet/time4j/calendar/hindu/d;)Lnet/time4j/calendar/hindu/g;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Lnet/time4j/calendar/hindu/d;->e1()Lnet/time4j/calendar/hindu/d;

    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, Lnet/time4j/calendar/hindu/d;->j0(Lnet/time4j/calendar/hindu/d;)Lnet/time4j/calendar/hindu/g;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public W(Lnet/time4j/calendar/hindu/d;)Lnet/time4j/calendar/hindu/g;
    .locals 0

    .prologue
    .line 1
    invoke-static {p1}, Lnet/time4j/calendar/hindu/d;->j0(Lnet/time4j/calendar/hindu/d;)Lnet/time4j/calendar/hindu/g;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic Y0()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lnet/time4j/calendar/hindu/d$f;->Q()Lnet/time4j/calendar/hindu/g;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public Z(Lnet/time4j/calendar/hindu/d;Lnet/time4j/calendar/hindu/g;)Z
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p2, :cond_4

    .line 4
    invoke-virtual {p2}, Lnet/time4j/calendar/hindu/g;->a()Z

    .line 7
    move-result v1

    .line 8
    if-eqz v1, :cond_0

    .line 10
    invoke-static {p1}, Lnet/time4j/calendar/hindu/d;->h0(Lnet/time4j/calendar/hindu/d;)Lnet/time4j/calendar/hindu/j;

    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1}, Lnet/time4j/calendar/hindu/j;->o()Z

    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    invoke-virtual {p2}, Lnet/time4j/calendar/hindu/g;->a()Z

    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_2

    .line 27
    invoke-virtual {p1}, Lnet/time4j/calendar/hindu/d;->e1()Lnet/time4j/calendar/hindu/d;

    .line 30
    move-result-object v1

    .line 31
    move v2, v0

    .line 32
    :goto_0
    invoke-static {v1}, Lnet/time4j/calendar/hindu/d;->j0(Lnet/time4j/calendar/hindu/d;)Lnet/time4j/calendar/hindu/g;

    .line 35
    move-result-object v3

    .line 36
    invoke-virtual {v3, p2}, Lnet/time4j/calendar/hindu/g;->equals(Ljava/lang/Object;)Z

    .line 39
    move-result v3

    .line 40
    if-nez v3, :cond_2

    .line 42
    invoke-static {v1}, Lnet/time4j/calendar/hindu/d;->j0(Lnet/time4j/calendar/hindu/d;)Lnet/time4j/calendar/hindu/g;

    .line 45
    move-result-object v3

    .line 46
    invoke-virtual {v3}, Lnet/time4j/calendar/hindu/g;->a()Z

    .line 49
    move-result v3

    .line 50
    if-nez v3, :cond_1

    .line 52
    add-int/lit8 v2, v2, 0x1

    .line 54
    const/16 v3, 0xc

    .line 56
    if-lt v2, v3, :cond_1

    .line 58
    goto :goto_1

    .line 59
    :cond_1
    invoke-virtual {v1}, Lnet/time4j/calendar/hindu/d;->L0()Lnet/time4j/calendar/hindu/d;

    .line 62
    move-result-object v1

    .line 63
    goto :goto_0

    .line 64
    :cond_2
    invoke-static {p1}, Lnet/time4j/calendar/hindu/d;->h0(Lnet/time4j/calendar/hindu/d;)Lnet/time4j/calendar/hindu/j;

    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {v0}, Lnet/time4j/calendar/hindu/j;->l()Z

    .line 71
    move-result v0

    .line 72
    const/4 v1, 0x1

    .line 73
    if-eqz v0, :cond_3

    .line 75
    invoke-static {p1}, Lnet/time4j/calendar/hindu/d;->h0(Lnet/time4j/calendar/hindu/d;)Lnet/time4j/calendar/hindu/j;

    .line 78
    move-result-object v0

    .line 79
    invoke-virtual {v0}, Lnet/time4j/calendar/hindu/j;->m()Z

    .line 82
    move-result v0

    .line 83
    if-nez v0, :cond_3

    .line 85
    invoke-static {p1}, Lnet/time4j/calendar/hindu/d;->h0(Lnet/time4j/calendar/hindu/d;)Lnet/time4j/calendar/hindu/j;

    .line 88
    move-result-object v0

    .line 89
    invoke-virtual {v0}, Lnet/time4j/calendar/hindu/j;->f()Lnet/time4j/calendar/hindu/c;

    .line 92
    move-result-object v0

    .line 93
    invoke-static {p1}, Lnet/time4j/calendar/hindu/d;->i0(Lnet/time4j/calendar/hindu/d;)I

    .line 96
    move-result p1

    .line 97
    invoke-virtual {v0, p1, p2}, Lnet/time4j/calendar/hindu/c;->k(ILnet/time4j/calendar/hindu/g;)Z

    .line 100
    move-result p1

    .line 101
    xor-int/2addr p1, v1

    .line 102
    return p1

    .line 103
    :cond_3
    return v1

    .line 104
    :cond_4
    :goto_1
    return v0
.end method

.method public Z0()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public bridge synthetic a(Ljava/lang/Object;)Lnet/time4j/engine/q;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/hindu/d;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/calendar/hindu/d$f;->N(Lnet/time4j/calendar/hindu/d;)Lnet/time4j/engine/q;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public a0(Ljava/lang/CharSequence;Ljava/text/ParsePosition;Lnet/time4j/engine/d;)Lnet/time4j/calendar/hindu/g;
    .locals 20

    .prologue
    .line 1
    move-object/from16 v7, p2

    .line 3
    move-object/from16 v8, p3

    .line 5
    invoke-virtual {v7}, Ljava/text/ParsePosition;->getIndex()I

    .line 8
    move-result v1

    .line 9
    invoke-interface/range {p1 .. p1}, Ljava/lang/CharSequence;->length()I

    .line 12
    move-result v2

    .line 13
    const/4 v9, 0x0

    .line 14
    if-lt v1, v2, :cond_0

    .line 16
    invoke-virtual {v7, v1}, Ljava/text/ParsePosition;->setErrorIndex(I)V

    .line 19
    return-object v9

    .line 20
    :cond_0
    invoke-static {v9, v8}, Lnet/time4j/calendar/hindu/d;->s0(Lnet/time4j/engine/p;Lnet/time4j/engine/d;)Lnet/time4j/calendar/hindu/j;

    .line 23
    move-result-object v0

    .line 24
    sget-object v3, Lnet/time4j/format/a;->c:Lnet/time4j/engine/c;

    .line 26
    sget-object v4, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 28
    invoke-interface {v8, v3, v4}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    move-result-object v3

    .line 32
    move-object v6, v3

    .line 33
    check-cast v6, Ljava/util/Locale;

    .line 35
    sget-object v3, Lec/a;->W1:Lnet/time4j/engine/c;

    .line 37
    const/4 v10, 0x0

    .line 38
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 41
    move-result-object v4

    .line 42
    invoke-interface {v8, v3, v4}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    move-result-object v3

    .line 46
    check-cast v3, Ljava/lang/Integer;

    .line 48
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 51
    move-result v11

    .line 52
    sget-object v3, Lnet/time4j/format/a;->i:Lnet/time4j/engine/c;

    .line 54
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 56
    invoke-interface {v8, v3, v4}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    move-result-object v3

    .line 60
    check-cast v3, Ljava/lang/Boolean;

    .line 62
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 65
    move-result v3

    .line 66
    invoke-virtual {v0}, Lnet/time4j/calendar/hindu/j;->o()Z

    .line 69
    move-result v12

    .line 70
    const-string v13, "hindu"

    .line 72
    const-string v14, "R"

    .line 74
    const/4 v15, -0x1

    .line 75
    if-nez v12, :cond_2

    .line 77
    const-string v4, "generic"

    .line 79
    invoke-static {v4, v6}, Lnet/time4j/format/b;->d(Ljava/lang/String;Ljava/util/Locale;)Lnet/time4j/format/b;

    .line 82
    move-result-object v4

    .line 83
    invoke-virtual {v4}, Lnet/time4j/format/b;->o()Ljava/util/Map;

    .line 86
    move-result-object v4

    .line 87
    sget-object v5, Lnet/time4j/calendar/hindu/h;->b:Lnet/time4j/engine/c;

    .line 89
    const-string v0, "leap-alignment"

    .line 91
    invoke-interface {v4, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    move-result-object v0

    .line 95
    invoke-virtual {v14, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 98
    move-result v0

    .line 99
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 102
    move-result-object v0

    .line 103
    invoke-interface {v8, v5, v0}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    move-result-object v0

    .line 107
    check-cast v0, Ljava/lang/Boolean;

    .line 109
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 112
    move-result v16

    .line 113
    sget-object v0, Lnet/time4j/calendar/hindu/h;->a:Lnet/time4j/engine/c;

    .line 115
    const-string v5, "leap-indicator"

    .line 117
    invoke-interface {v4, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 120
    move-result-object v4

    .line 121
    check-cast v4, Ljava/lang/String;

    .line 123
    invoke-virtual {v4, v10}, Ljava/lang/String;->charAt(I)C

    .line 126
    move-result v4

    .line 127
    invoke-static {v4}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 130
    move-result-object v4

    .line 131
    invoke-interface {v8, v0, v4}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 134
    move-result-object v0

    .line 135
    check-cast v0, Ljava/lang/Character;

    .line 137
    invoke-virtual {v0}, Ljava/lang/Character;->charValue()C

    .line 140
    move-result v5

    .line 141
    invoke-static {v13, v6}, Lnet/time4j/format/b;->d(Ljava/lang/String;Ljava/util/Locale;)Lnet/time4j/format/b;

    .line 144
    move-result-object v0

    .line 145
    invoke-virtual {v0}, Lnet/time4j/format/b;->o()Ljava/util/Map;

    .line 148
    move-result-object v0

    .line 149
    const-string v4, "adhika"

    .line 151
    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 154
    move-result-object v0

    .line 155
    move-object v4, v0

    .line 156
    check-cast v4, Ljava/lang/String;

    .line 158
    move-object/from16 v0, p1

    .line 160
    move-object/from16 v17, v9

    .line 162
    if-nez v16, :cond_1

    .line 164
    invoke-static/range {v0 .. v6}, Lnet/time4j/calendar/hindu/d;->Z(Ljava/lang/CharSequence;IIZLjava/lang/String;CLjava/util/Locale;)I

    .line 167
    move-result v9

    .line 168
    if-eq v9, v15, :cond_1

    .line 170
    move/from16 v18, v16

    .line 172
    move/from16 v16, v5

    .line 174
    move-object v5, v4

    .line 175
    move v4, v9

    .line 176
    const/4 v9, 0x1

    .line 177
    goto :goto_1

    .line 178
    :cond_1
    move v9, v10

    .line 179
    move/from16 v18, v16

    .line 181
    move/from16 v16, v5

    .line 183
    :goto_0
    move-object v5, v4

    .line 184
    move v4, v1

    .line 185
    goto :goto_1

    .line 186
    :cond_2
    move-object/from16 v0, p1

    .line 188
    move-object/from16 v17, v9

    .line 190
    const/16 v5, 0x2a

    .line 192
    const-string v4, ""

    .line 194
    move/from16 v16, v5

    .line 196
    move v9, v10

    .line 197
    move/from16 v18, v9

    .line 199
    goto :goto_0

    .line 200
    :goto_1
    if-lt v4, v2, :cond_3

    .line 202
    invoke-virtual {v7, v1}, Ljava/text/ParsePosition;->setErrorIndex(I)V

    .line 205
    return-object v17

    .line 206
    :cond_3
    if-nez v11, :cond_6

    .line 208
    invoke-virtual {v7, v4}, Ljava/text/ParsePosition;->setIndex(I)V

    .line 211
    sget-object v11, Lnet/time4j/format/a;->g:Lnet/time4j/engine/c;

    .line 213
    sget-object v10, Lnet/time4j/format/x;->WIDE:Lnet/time4j/format/x;

    .line 215
    invoke-interface {v8, v11, v10}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 218
    move-result-object v10

    .line 219
    check-cast v10, Lnet/time4j/format/x;

    .line 221
    sget-object v11, Lnet/time4j/format/a;->h:Lnet/time4j/engine/c;

    .line 223
    sget-object v15, Lnet/time4j/format/m;->FORMAT:Lnet/time4j/format/m;

    .line 225
    invoke-interface {v8, v11, v15}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 228
    move-result-object v11

    .line 229
    check-cast v11, Lnet/time4j/format/m;

    .line 231
    const-string v15, "indian"

    .line 233
    invoke-static {v15, v6}, Lnet/time4j/format/b;->d(Ljava/lang/String;Ljava/util/Locale;)Lnet/time4j/format/b;

    .line 236
    move-result-object v15

    .line 237
    invoke-virtual {v15, v10, v11}, Lnet/time4j/format/b;->n(Lnet/time4j/format/x;Lnet/time4j/format/m;)Lnet/time4j/format/u;

    .line 240
    move-result-object v10

    .line 241
    const-class v11, Lnet/time4j/calendar/b0;

    .line 243
    invoke-virtual {v10, v0, v7, v11, v8}, Lnet/time4j/format/u;->d(Ljava/lang/CharSequence;Ljava/text/ParsePosition;Ljava/lang/Class;Lnet/time4j/engine/d;)Ljava/lang/Enum;

    .line 246
    move-result-object v10

    .line 247
    check-cast v10, Lnet/time4j/calendar/b0;

    .line 249
    if-nez v10, :cond_4

    .line 251
    if-eqz v12, :cond_4

    .line 253
    invoke-virtual {v7, v4}, Ljava/text/ParsePosition;->setIndex(I)V

    .line 256
    const/4 v4, -0x1

    .line 257
    invoke-virtual {v7, v4}, Ljava/text/ParsePosition;->setErrorIndex(I)V

    .line 260
    invoke-static {v13, v6}, Lnet/time4j/format/b;->d(Ljava/lang/String;Ljava/util/Locale;)Lnet/time4j/format/b;

    .line 263
    move-result-object v4

    .line 264
    const/4 v10, 0x0

    .line 265
    new-array v10, v10, [Ljava/lang/String;

    .line 267
    invoke-virtual {v4, v14, v11, v10}, Lnet/time4j/format/b;->p(Ljava/lang/String;Ljava/lang/Class;[Ljava/lang/String;)Lnet/time4j/format/u;

    .line 270
    move-result-object v4

    .line 271
    invoke-virtual {v4, v0, v7, v11, v8}, Lnet/time4j/format/u;->d(Ljava/lang/CharSequence;Ljava/text/ParsePosition;Ljava/lang/Class;Lnet/time4j/engine/d;)Ljava/lang/Enum;

    .line 274
    move-result-object v4

    .line 275
    check-cast v4, Lnet/time4j/calendar/b0;

    .line 277
    invoke-virtual {v4}, Lnet/time4j/calendar/b0;->c()I

    .line 280
    move-result v4

    .line 281
    invoke-static {v4}, Lnet/time4j/calendar/hindu/g;->k(I)Lnet/time4j/calendar/hindu/g;

    .line 284
    move-result-object v4

    .line 285
    invoke-virtual {v4}, Lnet/time4j/calendar/hindu/g;->h()Lnet/time4j/calendar/b0;

    .line 288
    move-result-object v10

    .line 289
    :cond_4
    if-nez v10, :cond_5

    .line 291
    invoke-virtual {v7, v1}, Ljava/text/ParsePosition;->setErrorIndex(I)V

    .line 294
    return-object v17

    .line 295
    :cond_5
    invoke-static {v10}, Lnet/time4j/calendar/hindu/g;->i(Lnet/time4j/calendar/b0;)Lnet/time4j/calendar/hindu/g;

    .line 298
    move-result-object v1

    .line 299
    invoke-virtual {v7}, Ljava/text/ParsePosition;->getIndex()I

    .line 302
    move-result v4

    .line 303
    move-object v8, v1

    .line 304
    move/from16 v19, v3

    .line 306
    move v1, v4

    .line 307
    goto/16 :goto_8

    .line 309
    :cond_6
    sget-object v10, Lnet/time4j/format/a;->l:Lnet/time4j/engine/c;

    .line 311
    sget-object v11, Lnet/time4j/format/j;->ARABIC:Lnet/time4j/format/j;

    .line 313
    invoke-interface {v8, v10, v11}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 316
    move-result-object v10

    .line 317
    check-cast v10, Lnet/time4j/format/j;

    .line 319
    sget-object v11, Lnet/time4j/format/a;->m:Lnet/time4j/engine/c;

    .line 321
    invoke-virtual {v10}, Lnet/time4j/format/j;->j()Ljava/lang/String;

    .line 324
    move-result-object v13

    .line 325
    const/4 v14, 0x0

    .line 326
    invoke-virtual {v13, v14}, Ljava/lang/String;->charAt(I)C

    .line 329
    move-result v13

    .line 330
    invoke-static {v13}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 333
    move-result-object v13

    .line 334
    invoke-interface {v8, v11, v13}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 337
    move-result-object v8

    .line 338
    check-cast v8, Ljava/lang/Character;

    .line 340
    invoke-virtual {v8}, Ljava/lang/Character;->charValue()C

    .line 343
    move-result v8

    .line 344
    if-eqz v12, :cond_7

    .line 346
    invoke-virtual {v10}, Lnet/time4j/format/j;->l()Z

    .line 349
    move-result v11

    .line 350
    if-eqz v11, :cond_7

    .line 352
    :goto_2
    if-ge v4, v2, :cond_7

    .line 354
    invoke-interface {v0, v4}, Ljava/lang/CharSequence;->charAt(I)C

    .line 357
    move-result v11

    .line 358
    if-ne v11, v8, :cond_7

    .line 360
    add-int/lit8 v4, v4, 0x1

    .line 362
    goto :goto_2

    .line 363
    :cond_7
    const/16 v11, 0xc

    .line 365
    move v13, v11

    .line 366
    move v11, v14

    .line 367
    :goto_3
    const/4 v15, 0x1

    .line 368
    if-lt v13, v15, :cond_a

    .line 370
    if-nez v11, :cond_a

    .line 372
    invoke-static {v10, v8, v13}, Lec/b;->a(Lnet/time4j/format/j;CI)Ljava/lang/String;

    .line 375
    move-result-object v14

    .line 376
    invoke-virtual {v14}, Ljava/lang/String;->length()I

    .line 379
    move-result v15

    .line 380
    move/from16 v19, v3

    .line 382
    move/from16 p3, v4

    .line 384
    const/4 v3, 0x0

    .line 385
    :goto_4
    add-int v4, p3, v3

    .line 387
    if-le v2, v4, :cond_8

    .line 389
    invoke-interface {v0, v4}, Ljava/lang/CharSequence;->charAt(I)C

    .line 392
    move-result v4

    .line 393
    invoke-virtual {v14, v3}, Ljava/lang/String;->charAt(I)C

    .line 396
    move-result v0

    .line 397
    if-eq v4, v0, :cond_8

    .line 399
    move/from16 v4, p3

    .line 401
    goto :goto_5

    .line 402
    :cond_8
    add-int/lit8 v3, v3, 0x1

    .line 404
    if-ne v3, v15, :cond_9

    .line 406
    add-int v4, p3, v15

    .line 408
    move v11, v13

    .line 409
    :goto_5
    add-int/lit8 v13, v13, -0x1

    .line 411
    move-object/from16 v0, p1

    .line 413
    move/from16 v3, v19

    .line 415
    const/4 v14, 0x0

    .line 416
    goto :goto_3

    .line 417
    :cond_9
    move-object/from16 v0, p1

    .line 419
    goto :goto_4

    .line 420
    :cond_a
    move/from16 v19, v3

    .line 422
    move/from16 p3, v4

    .line 424
    if-nez v11, :cond_b

    .line 426
    invoke-virtual {v7, v1}, Ljava/text/ParsePosition;->setErrorIndex(I)V

    .line 429
    return-object v17

    .line 430
    :cond_b
    if-eqz v12, :cond_c

    .line 432
    invoke-static {v11}, Lnet/time4j/calendar/hindu/g;->k(I)Lnet/time4j/calendar/hindu/g;

    .line 435
    move-result-object v0

    .line 436
    :goto_6
    move-object v1, v0

    .line 437
    goto :goto_7

    .line 438
    :cond_c
    invoke-static {v11}, Lnet/time4j/calendar/hindu/g;->j(I)Lnet/time4j/calendar/hindu/g;

    .line 441
    move-result-object v0

    .line 442
    goto :goto_6

    .line 443
    :goto_7
    move-object v8, v1

    .line 444
    move/from16 v1, p3

    .line 446
    :goto_8
    if-eqz v18, :cond_d

    .line 448
    move-object/from16 v0, p1

    .line 450
    move-object v4, v5

    .line 451
    move/from16 v5, v16

    .line 453
    move/from16 v3, v19

    .line 455
    invoke-static/range {v0 .. v6}, Lnet/time4j/calendar/hindu/d;->b0(Ljava/lang/CharSequence;IIZLjava/lang/String;CLjava/util/Locale;)I

    .line 458
    move-result v0

    .line 459
    const/4 v4, -0x1

    .line 460
    if-eq v0, v4, :cond_d

    .line 462
    move v1, v0

    .line 463
    const/4 v0, 0x1

    .line 464
    goto :goto_9

    .line 465
    :cond_d
    move v0, v9

    .line 466
    :goto_9
    if-eqz v0, :cond_e

    .line 468
    invoke-virtual {v8}, Lnet/time4j/calendar/hindu/g;->m()Lnet/time4j/calendar/hindu/g;

    .line 471
    move-result-object v8

    .line 472
    :cond_e
    invoke-virtual {v7, v1}, Ljava/text/ParsePosition;->setIndex(I)V

    .line 475
    return-object v8
.end method

.method public b()Lnet/time4j/engine/v;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lnet/time4j/engine/v<",
            "Lnet/time4j/calendar/hindu/d;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/calendar/hindu/d$f$a;

    .line 3
    invoke-direct {v0, p0}, Lnet/time4j/calendar/hindu/d$f$a;-><init>(Lnet/time4j/calendar/hindu/d$f;)V

    .line 6
    return-object v0
.end method

.method public b0(Lnet/time4j/calendar/hindu/d;Lnet/time4j/calendar/hindu/g;Z)Lnet/time4j/calendar/hindu/d;
    .locals 3

    .prologue
    .line 1
    const-string p3, "Invalid month: "

    .line 3
    if-eqz p2, :cond_4

    .line 5
    invoke-virtual {p2}, Lnet/time4j/calendar/hindu/g;->a()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-static {p1}, Lnet/time4j/calendar/hindu/d;->h0(Lnet/time4j/calendar/hindu/d;)Lnet/time4j/calendar/hindu/j;

    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lnet/time4j/calendar/hindu/j;->o()Z

    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_4

    .line 21
    :cond_0
    invoke-virtual {p1}, Lnet/time4j/calendar/hindu/d;->e1()Lnet/time4j/calendar/hindu/d;

    .line 24
    move-result-object v0

    .line 25
    const/4 v1, 0x0

    .line 26
    :goto_0
    invoke-static {v0}, Lnet/time4j/calendar/hindu/d;->j0(Lnet/time4j/calendar/hindu/d;)Lnet/time4j/calendar/hindu/g;

    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v2, p2}, Lnet/time4j/calendar/hindu/g;->equals(Ljava/lang/Object;)Z

    .line 33
    move-result v2

    .line 34
    if-nez v2, :cond_3

    .line 36
    invoke-static {v0}, Lnet/time4j/calendar/hindu/d;->j0(Lnet/time4j/calendar/hindu/d;)Lnet/time4j/calendar/hindu/g;

    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {v2}, Lnet/time4j/calendar/hindu/g;->a()Z

    .line 43
    move-result v2

    .line 44
    if-nez v2, :cond_2

    .line 46
    add-int/lit8 v1, v1, 0x1

    .line 48
    const/16 v2, 0xc

    .line 50
    if-ge v1, v2, :cond_1

    .line 52
    goto :goto_1

    .line 53
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 55
    new-instance v0, Ljava/lang/StringBuilder;

    .line 57
    invoke-direct {v0, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 60
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 63
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    move-result-object p2

    .line 67
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 70
    throw p1

    .line 71
    :cond_2
    :goto_1
    invoke-virtual {v0}, Lnet/time4j/calendar/hindu/d;->L0()Lnet/time4j/calendar/hindu/d;

    .line 74
    move-result-object v0

    .line 75
    goto :goto_0

    .line 76
    :cond_3
    invoke-static {p1}, Lnet/time4j/calendar/hindu/d;->k0(Lnet/time4j/calendar/hindu/d;)Lnet/time4j/calendar/hindu/e;

    .line 79
    move-result-object p1

    .line 80
    invoke-static {v0, p1}, Lnet/time4j/calendar/hindu/d;->r0(Lnet/time4j/calendar/hindu/d;Lnet/time4j/calendar/hindu/e;)Lnet/time4j/calendar/hindu/d;

    .line 83
    move-result-object p1

    .line 84
    return-object p1

    .line 85
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 87
    new-instance v0, Ljava/lang/StringBuilder;

    .line 89
    invoke-direct {v0, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 92
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 95
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 98
    move-result-object p2

    .line 99
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 102
    throw p1
.end method

.method public c()Lnet/time4j/engine/v;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lnet/time4j/engine/v<",
            "Lnet/time4j/calendar/hindu/d;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/calendar/hindu/d$f$b;

    .line 3
    invoke-direct {v0, p0}, Lnet/time4j/calendar/hindu/d$f$b;-><init>(Lnet/time4j/calendar/hindu/d$f;)V

    .line 6
    return-object v0
.end method

.method public bridge synthetic g(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/hindu/d;

    .line 3
    check-cast p2, Lnet/time4j/calendar/hindu/g;

    .line 5
    invoke-virtual {p0, p1, p2}, Lnet/time4j/calendar/hindu/d$f;->Z(Lnet/time4j/calendar/hindu/d;Lnet/time4j/calendar/hindu/g;)Z

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public getType()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "Lnet/time4j/calendar/hindu/g;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const-class v0, Lnet/time4j/calendar/hindu/g;

    .line 3
    return-object v0
.end method

.method public bridge synthetic h(Ljava/lang/Object;Ljava/lang/Object;Z)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/hindu/d;

    .line 3
    check-cast p2, Lnet/time4j/calendar/hindu/g;

    .line 5
    invoke-virtual {p0, p1, p2, p3}, Lnet/time4j/calendar/hindu/d$f;->b0(Lnet/time4j/calendar/hindu/d;Lnet/time4j/calendar/hindu/g;Z)Lnet/time4j/calendar/hindu/d;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public l()C
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x4d

    .line 3
    return v0
.end method

.method public bridge synthetic p(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/hindu/d;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/calendar/hindu/d$f;->W(Lnet/time4j/calendar/hindu/d;)Lnet/time4j/calendar/hindu/g;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic r(Ljava/lang/Object;)Lnet/time4j/engine/q;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/hindu/d;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/calendar/hindu/d$f;->L(Lnet/time4j/calendar/hindu/d;)Lnet/time4j/engine/q;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method protected readResolve()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/ObjectStreamException;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/hindu/d$f;->b:Lnet/time4j/calendar/hindu/d$f;

    .line 3
    return-object v0
.end method

.method public s0()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public bridge synthetic u(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/hindu/d;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/calendar/hindu/d$f;->R(Lnet/time4j/calendar/hindu/d;)Lnet/time4j/calendar/hindu/g;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic v(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/hindu/d;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/calendar/hindu/d$f;->V(Lnet/time4j/calendar/hindu/d;)Lnet/time4j/calendar/hindu/g;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic y0()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lnet/time4j/calendar/hindu/d$f;->P()Lnet/time4j/calendar/hindu/g;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic z(Ljava/lang/CharSequence;Ljava/text/ParsePosition;Lnet/time4j/engine/d;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lnet/time4j/calendar/hindu/d$f;->a0(Ljava/lang/CharSequence;Ljava/text/ParsePosition;Lnet/time4j/engine/d;)Lnet/time4j/calendar/hindu/g;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
