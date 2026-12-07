.class Lnet/time4j/n0$b;
.super Ljava/lang/Object;
.source "PlainTimestamp.java"

# interfaces
.implements Lnet/time4j/engine/o0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lnet/time4j/n0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lnet/time4j/engine/o0<",
        "Lnet/time4j/n0;",
        ">;"
    }
.end annotation


# instance fields
.field private final a:Lnet/time4j/h;

.field private final b:Lnet/time4j/j;


# direct methods
.method constructor <init>(Lnet/time4j/h;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lnet/time4j/n0$b;->a:Lnet/time4j/h;

    const/4 p1, 0x0

    .line 3
    iput-object p1, p0, Lnet/time4j/n0$b;->b:Lnet/time4j/j;

    return-void
.end method

.method constructor <init>(Lnet/time4j/j;)V
    .locals 1

    .prologue
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lnet/time4j/n0$b;->a:Lnet/time4j/h;

    .line 6
    iput-object p1, p0, Lnet/time4j/n0$b;->b:Lnet/time4j/j;

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;Ljava/lang/Object;)J
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/n0;

    .line 3
    check-cast p2, Lnet/time4j/n0;

    .line 5
    invoke-virtual {p0, p1, p2}, Lnet/time4j/n0$b;->d(Lnet/time4j/n0;Lnet/time4j/n0;)J

    .line 8
    move-result-wide p1

    .line 9
    return-wide p1
.end method

.method public bridge synthetic b(Ljava/lang/Object;J)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/n0;

    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lnet/time4j/n0$b;->c(Lnet/time4j/n0;J)Lnet/time4j/n0;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public c(Lnet/time4j/n0;J)Lnet/time4j/n0;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/n0$b;->a:Lnet/time4j/h;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {p1}, Lnet/time4j/n0;->W(Lnet/time4j/n0;)Lnet/time4j/l0;

    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lnet/time4j/n0$b;->a:Lnet/time4j/h;

    .line 11
    invoke-virtual {v0, p2, p3, v1}, Lnet/time4j/engine/m0;->S(JLjava/lang/Object;)Lnet/time4j/engine/m0;

    .line 14
    move-result-object p2

    .line 15
    check-cast p2, Lnet/time4j/l0;

    .line 17
    invoke-static {p1}, Lnet/time4j/n0;->X(Lnet/time4j/n0;)Lnet/time4j/m0;

    .line 20
    move-result-object p1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-static {p1}, Lnet/time4j/n0;->X(Lnet/time4j/n0;)Lnet/time4j/m0;

    .line 25
    move-result-object v0

    .line 26
    iget-object v1, p0, Lnet/time4j/n0$b;->b:Lnet/time4j/j;

    .line 28
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    invoke-static {v0, p2, p3, v1}, Lnet/time4j/m0$c;->c(Lnet/time4j/m0;JLnet/time4j/j;)Lnet/time4j/m;

    .line 34
    move-result-object p2

    .line 35
    invoke-static {p1}, Lnet/time4j/n0;->W(Lnet/time4j/n0;)Lnet/time4j/l0;

    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {p2}, Lnet/time4j/m;->a()J

    .line 42
    move-result-wide v0

    .line 43
    sget-object p3, Lnet/time4j/h;->DAYS:Lnet/time4j/h;

    .line 45
    invoke-virtual {p1, v0, v1, p3}, Lnet/time4j/engine/m0;->S(JLjava/lang/Object;)Lnet/time4j/engine/m0;

    .line 48
    move-result-object p1

    .line 49
    check-cast p1, Lnet/time4j/l0;

    .line 51
    invoke-virtual {p2}, Lnet/time4j/m;->b()Lnet/time4j/m0;

    .line 54
    move-result-object p2

    .line 55
    move-object v2, p2

    .line 56
    move-object p2, p1

    .line 57
    move-object p1, v2

    .line 58
    :goto_0
    invoke-static {p2, p1}, Lnet/time4j/n0;->E0(Lnet/time4j/l0;Lnet/time4j/m0;)Lnet/time4j/n0;

    .line 61
    move-result-object p1

    .line 62
    return-object p1
.end method

.method public d(Lnet/time4j/n0;Lnet/time4j/n0;)J
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/n0$b;->a:Lnet/time4j/h;

    .line 3
    const-wide/16 v1, 0x0

    .line 5
    const-wide/16 v3, 0x1

    .line 7
    if-eqz v0, :cond_3

    .line 9
    invoke-static {p1}, Lnet/time4j/n0;->W(Lnet/time4j/n0;)Lnet/time4j/l0;

    .line 12
    move-result-object v5

    .line 13
    invoke-static {p2}, Lnet/time4j/n0;->W(Lnet/time4j/n0;)Lnet/time4j/l0;

    .line 16
    move-result-object v6

    .line 17
    invoke-virtual {v0, v5, v6}, Lnet/time4j/h;->b(Lnet/time4j/engine/m0;Lnet/time4j/engine/m0;)J

    .line 20
    move-result-wide v5

    .line 21
    cmp-long v0, v5, v1

    .line 23
    if-eqz v0, :cond_2

    .line 25
    iget-object v1, p0, Lnet/time4j/n0$b;->a:Lnet/time4j/h;

    .line 27
    sget-object v2, Lnet/time4j/h;->DAYS:Lnet/time4j/h;

    .line 29
    if-ne v1, v2, :cond_0

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-static {p1}, Lnet/time4j/n0;->W(Lnet/time4j/n0;)Lnet/time4j/l0;

    .line 35
    move-result-object v1

    .line 36
    iget-object v2, p0, Lnet/time4j/n0$b;->a:Lnet/time4j/h;

    .line 38
    invoke-virtual {v1, v5, v6, v2}, Lnet/time4j/engine/m0;->S(JLjava/lang/Object;)Lnet/time4j/engine/m0;

    .line 41
    move-result-object v1

    .line 42
    check-cast v1, Lnet/time4j/l0;

    .line 44
    invoke-static {p2}, Lnet/time4j/n0;->W(Lnet/time4j/n0;)Lnet/time4j/l0;

    .line 47
    move-result-object v2

    .line 48
    invoke-virtual {v1, v2}, Lnet/time4j/l0;->W(Lnet/time4j/engine/h;)I

    .line 51
    move-result v1

    .line 52
    if-nez v1, :cond_2

    .line 54
    :goto_0
    invoke-static {p1}, Lnet/time4j/n0;->X(Lnet/time4j/n0;)Lnet/time4j/m0;

    .line 57
    move-result-object p1

    .line 58
    invoke-static {p2}, Lnet/time4j/n0;->X(Lnet/time4j/n0;)Lnet/time4j/m0;

    .line 61
    move-result-object p2

    .line 62
    if-lez v0, :cond_1

    .line 64
    invoke-virtual {p1, p2}, Lnet/time4j/m0;->V0(Lnet/time4j/m0;)Z

    .line 67
    move-result v1

    .line 68
    if-eqz v1, :cond_1

    .line 70
    sub-long/2addr v5, v3

    .line 71
    return-wide v5

    .line 72
    :cond_1
    if-gez v0, :cond_2

    .line 74
    invoke-virtual {p1, p2}, Lnet/time4j/m0;->W0(Lnet/time4j/m0;)Z

    .line 77
    move-result p1

    .line 78
    if-eqz p1, :cond_2

    .line 80
    add-long/2addr v5, v3

    .line 81
    :cond_2
    return-wide v5

    .line 82
    :cond_3
    invoke-static {p1}, Lnet/time4j/n0;->W(Lnet/time4j/n0;)Lnet/time4j/l0;

    .line 85
    move-result-object v0

    .line 86
    invoke-static {p2}, Lnet/time4j/n0;->W(Lnet/time4j/n0;)Lnet/time4j/l0;

    .line 89
    move-result-object v5

    .line 90
    invoke-virtual {v0, v5}, Lnet/time4j/engine/n;->Z(Lnet/time4j/engine/h;)Z

    .line 93
    move-result v0

    .line 94
    if-eqz v0, :cond_4

    .line 96
    invoke-virtual {p0, p2, p1}, Lnet/time4j/n0$b;->d(Lnet/time4j/n0;Lnet/time4j/n0;)J

    .line 99
    move-result-wide p1

    .line 100
    neg-long p1, p1

    .line 101
    return-wide p1

    .line 102
    :cond_4
    invoke-static {p1}, Lnet/time4j/n0;->W(Lnet/time4j/n0;)Lnet/time4j/l0;

    .line 105
    move-result-object v0

    .line 106
    invoke-static {p2}, Lnet/time4j/n0;->W(Lnet/time4j/n0;)Lnet/time4j/l0;

    .line 109
    move-result-object v5

    .line 110
    sget-object v6, Lnet/time4j/h;->DAYS:Lnet/time4j/h;

    .line 112
    invoke-virtual {v0, v5, v6}, Lnet/time4j/engine/m0;->U(Lnet/time4j/engine/m0;Ljava/lang/Object;)J

    .line 115
    move-result-wide v5

    .line 116
    cmp-long v0, v5, v1

    .line 118
    if-nez v0, :cond_5

    .line 120
    iget-object v0, p0, Lnet/time4j/n0$b;->b:Lnet/time4j/j;

    .line 122
    invoke-static {p1}, Lnet/time4j/n0;->X(Lnet/time4j/n0;)Lnet/time4j/m0;

    .line 125
    move-result-object p1

    .line 126
    invoke-static {p2}, Lnet/time4j/n0;->X(Lnet/time4j/n0;)Lnet/time4j/m0;

    .line 129
    move-result-object p2

    .line 130
    invoke-virtual {v0, p1, p2}, Lnet/time4j/j;->a(Lnet/time4j/engine/m0;Lnet/time4j/engine/m0;)J

    .line 133
    move-result-wide p1

    .line 134
    return-wide p1

    .line 135
    :cond_5
    iget-object v0, p0, Lnet/time4j/n0$b;->b:Lnet/time4j/j;

    .line 137
    sget-object v1, Lnet/time4j/j;->SECONDS:Lnet/time4j/j;

    .line 139
    invoke-virtual {v0, v1}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 142
    move-result v0

    .line 143
    if-gtz v0, :cond_6

    .line 145
    const-wide/32 v0, 0x15180

    .line 148
    invoke-static {v5, v6, v0, v1}, Lnet/time4j/base/c;->i(JJ)J

    .line 151
    move-result-wide v0

    .line 152
    invoke-static {p2}, Lnet/time4j/n0;->X(Lnet/time4j/n0;)Lnet/time4j/m0;

    .line 155
    move-result-object v2

    .line 156
    sget-object v5, Lnet/time4j/m0;->C:Lnet/time4j/q0;

    .line 158
    invoke-virtual {v2, v5}, Lnet/time4j/engine/r;->v(Lnet/time4j/engine/q;)Ljava/lang/Object;

    .line 161
    move-result-object v2

    .line 162
    check-cast v2, Ljava/lang/Integer;

    .line 164
    invoke-virtual {v2}, Ljava/lang/Integer;->longValue()J

    .line 167
    move-result-wide v6

    .line 168
    invoke-static {p1}, Lnet/time4j/n0;->X(Lnet/time4j/n0;)Lnet/time4j/m0;

    .line 171
    move-result-object v2

    .line 172
    invoke-virtual {v2, v5}, Lnet/time4j/engine/r;->v(Lnet/time4j/engine/q;)Ljava/lang/Object;

    .line 175
    move-result-object v2

    .line 176
    check-cast v2, Ljava/lang/Integer;

    .line 178
    invoke-virtual {v2}, Ljava/lang/Integer;->longValue()J

    .line 181
    move-result-wide v8

    .line 182
    invoke-static {v6, v7, v8, v9}, Lnet/time4j/base/c;->m(JJ)J

    .line 185
    move-result-wide v5

    .line 186
    invoke-static {v0, v1, v5, v6}, Lnet/time4j/base/c;->f(JJ)J

    .line 189
    move-result-wide v0

    .line 190
    invoke-static {p1}, Lnet/time4j/n0;->X(Lnet/time4j/n0;)Lnet/time4j/m0;

    .line 193
    move-result-object p1

    .line 194
    invoke-virtual {p1}, Lnet/time4j/m0;->a()I

    .line 197
    move-result p1

    .line 198
    invoke-static {p2}, Lnet/time4j/n0;->X(Lnet/time4j/n0;)Lnet/time4j/m0;

    .line 201
    move-result-object p2

    .line 202
    invoke-virtual {p2}, Lnet/time4j/m0;->a()I

    .line 205
    move-result p2

    .line 206
    if-le p1, p2, :cond_7

    .line 208
    sub-long/2addr v0, v3

    .line 209
    goto :goto_1

    .line 210
    :cond_6
    const-wide v0, 0x4e94914f0000L

    .line 215
    invoke-static {v5, v6, v0, v1}, Lnet/time4j/base/c;->i(JJ)J

    .line 218
    move-result-wide v0

    .line 219
    invoke-static {p2}, Lnet/time4j/n0;->X(Lnet/time4j/n0;)Lnet/time4j/m0;

    .line 222
    move-result-object p2

    .line 223
    sget-object v2, Lnet/time4j/m0;->I:Lnet/time4j/q0;

    .line 225
    invoke-virtual {p2, v2}, Lnet/time4j/engine/r;->v(Lnet/time4j/engine/q;)Ljava/lang/Object;

    .line 228
    move-result-object p2

    .line 229
    check-cast p2, Ljava/lang/Long;

    .line 231
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 234
    move-result-wide v3

    .line 235
    invoke-static {p1}, Lnet/time4j/n0;->X(Lnet/time4j/n0;)Lnet/time4j/m0;

    .line 238
    move-result-object p1

    .line 239
    invoke-virtual {p1, v2}, Lnet/time4j/engine/r;->v(Lnet/time4j/engine/q;)Ljava/lang/Object;

    .line 242
    move-result-object p1

    .line 243
    check-cast p1, Ljava/lang/Long;

    .line 245
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 248
    move-result-wide p1

    .line 249
    invoke-static {v3, v4, p1, p2}, Lnet/time4j/base/c;->m(JJ)J

    .line 252
    move-result-wide p1

    .line 253
    invoke-static {v0, v1, p1, p2}, Lnet/time4j/base/c;->f(JJ)J

    .line 256
    move-result-wide v0

    .line 257
    :cond_7
    :goto_1
    sget-object p1, Lnet/time4j/n0$a;->a:[I

    .line 259
    iget-object p2, p0, Lnet/time4j/n0$b;->b:Lnet/time4j/j;

    .line 261
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 264
    move-result p2

    .line 265
    aget p1, p1, p2

    .line 267
    packed-switch p1, :pswitch_data_0

    .line 270
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 272
    iget-object p2, p0, Lnet/time4j/n0$b;->b:Lnet/time4j/j;

    .line 274
    invoke-virtual {p2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 277
    move-result-object p2

    .line 278
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 281
    throw p1

    .line 282
    :pswitch_0
    const-wide/16 p1, 0x3e8

    .line 284
    div-long/2addr v0, p1

    .line 285
    return-wide v0

    .line 286
    :pswitch_1
    const-wide/32 p1, 0xf4240

    .line 289
    div-long/2addr v0, p1

    .line 290
    :pswitch_2
    return-wide v0

    .line 291
    :pswitch_3
    const-wide/16 p1, 0x3c

    .line 293
    div-long/2addr v0, p1

    .line 294
    return-wide v0

    .line 295
    :pswitch_4
    const-wide/16 p1, 0xe10

    .line 297
    div-long/2addr v0, p1

    .line 298
    return-wide v0

    .line 267
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_2
    .end packed-switch
.end method
