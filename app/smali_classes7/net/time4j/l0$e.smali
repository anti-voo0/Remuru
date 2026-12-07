.class Lnet/time4j/l0$e;
.super Ljava/lang/Object;
.source "PlainDate.java"

# interfaces
.implements Lnet/time4j/engine/u;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lnet/time4j/l0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "e"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lnet/time4j/engine/u<",
        "Lnet/time4j/l0;",
        ">;"
    }
.end annotation


# static fields
.field private static final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/engine/b0;->MODIFIED_JULIAN_DATE:Lnet/time4j/engine/b0;

    .line 3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 6
    move-result-wide v1

    .line 7
    const v3, 0x5265c00

    .line 10
    invoke-static {v1, v2, v3}, Lnet/time4j/base/c;->b(JI)J

    .line 13
    move-result-wide v1

    .line 14
    sget-object v3, Lnet/time4j/engine/b0;->UNIX:Lnet/time4j/engine/b0;

    .line 16
    invoke-virtual {v0, v1, v2, v3}, Lnet/time4j/engine/b0;->h(JLnet/time4j/engine/b0;)J

    .line 19
    move-result-wide v0

    .line 20
    invoke-static {v0, v1}, Lnet/time4j/base/b;->l(J)J

    .line 23
    move-result-wide v0

    .line 24
    const/16 v2, 0x20

    .line 26
    shr-long/2addr v0, v2

    .line 27
    long-to-int v0, v0

    .line 28
    add-int/lit8 v0, v0, 0x14

    .line 30
    sput v0, Lnet/time4j/l0$e;->a:I

    .line 32
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method constructor <init>(Lnet/time4j/l0$a;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static e(Lnet/time4j/engine/r;Ljava/lang/String;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/r<",
            "*>;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/engine/p0;->ERROR_MESSAGE:Lnet/time4j/engine/p0;

    .line 3
    invoke-virtual {p0, v0, p1}, Lnet/time4j/engine/r;->F(Lnet/time4j/engine/q;Ljava/lang/Object;)Z

    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 9
    invoke-virtual {p0, v0, p1}, Lnet/time4j/engine/r;->J(Lnet/time4j/engine/q;Ljava/lang/Object;)Lnet/time4j/engine/r;

    .line 12
    :cond_0
    return-void
.end method

.method private static i(Lnet/time4j/engine/r;III)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/r<",
            "*>;III)Z"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-lt p3, v0, :cond_1

    .line 4
    const/16 v1, 0x1c

    .line 6
    if-le p3, v1, :cond_0

    .line 8
    invoke-static {p1, p2}, Lnet/time4j/base/b;->d(II)I

    .line 11
    move-result p1

    .line 12
    if-le p3, p1, :cond_0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    return v0

    .line 16
    :cond_1
    :goto_0
    const-string p1, "DAY_OF_MONTH out of range: "

    .line 18
    invoke-static {p1, p3}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 21
    move-result-object p1

    .line 22
    invoke-static {p0, p1}, Lnet/time4j/l0$e;->e(Lnet/time4j/engine/r;Ljava/lang/String;)V

    .line 25
    const/4 p0, 0x0

    .line 26
    return p0
.end method

.method private static j(Lnet/time4j/engine/r;ZLnet/time4j/s0;I)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/r<",
            "*>;Z",
            "Lnet/time4j/s0;",
            "I)Z"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/l0$a;->b:[I

    .line 3
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 6
    move-result p2

    .line 7
    aget p2, v0, p2

    .line 9
    const/16 v0, 0x5b

    .line 11
    const/4 v1, 0x1

    .line 12
    if-eq p2, v1, :cond_0

    .line 14
    const/4 p1, 0x2

    .line 15
    if-eq p2, p1, :cond_2

    .line 17
    const/16 v0, 0x5c

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    if-eqz p1, :cond_1

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    const/16 v0, 0x5a

    .line 25
    :cond_2
    :goto_0
    if-lt p3, v1, :cond_4

    .line 27
    if-le p3, v0, :cond_3

    .line 29
    goto :goto_1

    .line 30
    :cond_3
    return v1

    .line 31
    :cond_4
    :goto_1
    const-string p1, "DAY_OF_QUARTER out of range: "

    .line 33
    invoke-static {p1, p3}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 36
    move-result-object p1

    .line 37
    invoke-static {p0, p1}, Lnet/time4j/l0$e;->e(Lnet/time4j/engine/r;Ljava/lang/String;)V

    .line 40
    const/4 p0, 0x0

    .line 41
    return p0
.end method

.method private static l(Lnet/time4j/engine/r;II)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/r<",
            "*>;II)Z"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-lt p2, v0, :cond_2

    .line 4
    const/16 v1, 0x16d

    .line 6
    if-le p2, v1, :cond_1

    .line 8
    invoke-static {p1}, Lnet/time4j/base/b;->e(I)Z

    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_0

    .line 14
    const/16 v1, 0x16e

    .line 16
    :cond_0
    if-le p2, v1, :cond_1

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    return v0

    .line 20
    :cond_2
    :goto_0
    const-string p1, "DAY_OF_YEAR out of range: "

    .line 22
    invoke-static {p1, p2}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 25
    move-result-object p1

    .line 26
    invoke-static {p0, p1}, Lnet/time4j/l0$e;->e(Lnet/time4j/engine/r;Ljava/lang/String;)V

    .line 29
    const/4 p0, 0x0

    .line 30
    return p0
.end method

.method private static m(Lnet/time4j/engine/r;I)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/r<",
            "*>;I)Z"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-lt p1, v0, :cond_1

    .line 4
    const/16 v1, 0xc

    .line 6
    if-le p1, v1, :cond_0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    return v0

    .line 10
    :cond_1
    :goto_0
    const-string v0, "MONTH_OF_YEAR out of range: "

    .line 12
    invoke-static {v0, p1}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 15
    move-result-object p1

    .line 16
    invoke-static {p0, p1}, Lnet/time4j/l0$e;->e(Lnet/time4j/engine/r;Ljava/lang/String;)V

    .line 19
    const/4 p0, 0x0

    .line 20
    return p0
.end method

.method private static n(Lnet/time4j/engine/r;I)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/r<",
            "*>;I)Z"
        }
    .end annotation

    .prologue
    .line 1
    const v0, -0x3b9ac9ff

    .line 4
    if-lt p1, v0, :cond_1

    .line 6
    const v0, 0x3b9ac9ff

    .line 9
    if-le p1, v0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p0, 0x1

    .line 13
    return p0

    .line 14
    :cond_1
    :goto_0
    const-string v0, "YEAR out of range: "

    .line 16
    invoke-static {v0, p1}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 19
    move-result-object p1

    .line 20
    invoke-static {p0, p1}, Lnet/time4j/l0$e;->e(Lnet/time4j/engine/r;Ljava/lang/String;)V

    .line 23
    const/4 p0, 0x0

    .line 24
    return p0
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

.method public b(Lnet/time4j/base/e;Lnet/time4j/engine/d;)Lnet/time4j/l0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/base/e<",
            "*>;",
            "Lnet/time4j/engine/d;",
            ")",
            "Lnet/time4j/l0;"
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
    move-result-object p2

    .line 13
    check-cast p2, Lnet/time4j/tz/k;

    .line 15
    invoke-static {p2}, Lnet/time4j/tz/l;->c0(Lnet/time4j/tz/k;)Lnet/time4j/tz/l;

    .line 18
    move-result-object p2

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    sget-object v0, Lnet/time4j/format/a;->f:Lnet/time4j/engine/c;

    .line 22
    sget-object v1, Lnet/time4j/format/g;->SMART:Lnet/time4j/format/g;

    .line 24
    invoke-interface {p2, v0, v1}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    move-result-object p2

    .line 28
    check-cast p2, Lnet/time4j/format/g;

    .line 30
    invoke-virtual {p2}, Lnet/time4j/format/g;->a()Z

    .line 33
    move-result p2

    .line 34
    if-eqz p2, :cond_1

    .line 36
    invoke-static {}, Lnet/time4j/tz/l;->e0()Lnet/time4j/tz/l;

    .line 39
    move-result-object p2

    .line 40
    :goto_0
    invoke-interface {p1}, Lnet/time4j/base/e;->a()Lnet/time4j/base/f;

    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {p2, p1}, Lnet/time4j/tz/l;->I(Lnet/time4j/base/f;)Lnet/time4j/tz/p;

    .line 47
    move-result-object p2

    .line 48
    invoke-static {p1, p2}, Lnet/time4j/l0;->e1(Lnet/time4j/base/f;Lnet/time4j/tz/p;)Lnet/time4j/l0;

    .line 51
    move-result-object p1

    .line 52
    return-object p1

    .line 53
    :cond_1
    const/4 p1, 0x0

    .line 54
    return-object p1
.end method

.method public c(Lnet/time4j/engine/r;Lnet/time4j/engine/d;ZZ)Lnet/time4j/l0;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/r<",
            "*>;",
            "Lnet/time4j/engine/d;",
            "ZZ)",
            "Lnet/time4j/l0;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/l0;->o:Lnet/time4j/engine/q;

    .line 3
    invoke-virtual {p1, v0}, Lnet/time4j/engine/r;->o(Lnet/time4j/engine/q;)Z

    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 9
    invoke-virtual {p1, v0}, Lnet/time4j/engine/r;->v(Lnet/time4j/engine/q;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Lnet/time4j/l0;

    .line 15
    return-object p1

    .line 16
    :cond_0
    sget-object v0, Lnet/time4j/l0;->q:Lnet/time4j/c;

    .line 18
    invoke-virtual {p1, v0}, Lnet/time4j/engine/r;->s(Lnet/time4j/engine/q;)I

    .line 21
    move-result v0

    .line 22
    const/4 v1, 0x0

    .line 23
    const/4 v2, 0x0

    .line 24
    const/high16 v3, -0x80000000

    .line 26
    if-eq v0, v3, :cond_b

    .line 28
    sget-object v4, Lnet/time4j/l0;->u:Lnet/time4j/q0;

    .line 30
    invoke-virtual {p1, v4}, Lnet/time4j/engine/r;->s(Lnet/time4j/engine/q;)I

    .line 33
    move-result v5

    .line 34
    if-ne v5, v3, :cond_1

    .line 36
    sget-object v6, Lnet/time4j/l0;->t:Lnet/time4j/f0;

    .line 38
    invoke-virtual {p1, v6}, Lnet/time4j/engine/r;->o(Lnet/time4j/engine/q;)Z

    .line 41
    move-result v7

    .line 42
    if-eqz v7, :cond_1

    .line 44
    invoke-virtual {p1, v6}, Lnet/time4j/engine/r;->v(Lnet/time4j/engine/q;)Ljava/lang/Object;

    .line 47
    move-result-object v5

    .line 48
    check-cast v5, Lnet/time4j/e0;

    .line 50
    invoke-virtual {v5}, Lnet/time4j/e0;->h()I

    .line 53
    move-result v5

    .line 54
    :cond_1
    const/4 v6, 0x1

    .line 55
    if-eq v5, v3, :cond_3

    .line 57
    sget-object v7, Lnet/time4j/l0;->v:Lnet/time4j/q0;

    .line 59
    invoke-virtual {p1, v7}, Lnet/time4j/engine/r;->s(Lnet/time4j/engine/q;)I

    .line 62
    move-result v8

    .line 63
    if-eq v8, v3, :cond_3

    .line 65
    if-eqz p3, :cond_2

    .line 67
    invoke-static {v0, v6, v6}, Lnet/time4j/l0;->x1(III)Lnet/time4j/l0;

    .line 70
    move-result-object p1

    .line 71
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 74
    move-result-object p2

    .line 75
    invoke-interface {v4, p2}, Lnet/time4j/q0;->f0(Ljava/lang/Number;)Lnet/time4j/q;

    .line 78
    move-result-object p2

    .line 79
    invoke-virtual {p1, p2}, Lnet/time4j/engine/r;->K(Lnet/time4j/engine/v;)Lnet/time4j/engine/r;

    .line 82
    move-result-object p1

    .line 83
    check-cast p1, Lnet/time4j/l0;

    .line 85
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 88
    move-result-object p2

    .line 89
    invoke-interface {v7, p2}, Lnet/time4j/q0;->f0(Ljava/lang/Number;)Lnet/time4j/q;

    .line 92
    move-result-object p2

    .line 93
    invoke-virtual {p1, p2}, Lnet/time4j/engine/r;->K(Lnet/time4j/engine/v;)Lnet/time4j/engine/r;

    .line 96
    move-result-object p1

    .line 97
    check-cast p1, Lnet/time4j/l0;

    .line 99
    return-object p1

    .line 100
    :cond_2
    invoke-static {p1, v0}, Lnet/time4j/l0$e;->n(Lnet/time4j/engine/r;I)Z

    .line 103
    move-result p2

    .line 104
    if-eqz p2, :cond_12

    .line 106
    invoke-static {p1, v5}, Lnet/time4j/l0$e;->m(Lnet/time4j/engine/r;I)Z

    .line 109
    move-result p2

    .line 110
    if-eqz p2, :cond_12

    .line 112
    invoke-static {p1, v0, v5, v8}, Lnet/time4j/l0$e;->i(Lnet/time4j/engine/r;III)Z

    .line 115
    move-result p1

    .line 116
    if-eqz p1, :cond_12

    .line 118
    invoke-static {v0, v5, v8, v1}, Lnet/time4j/l0;->C0(IIIZ)Lnet/time4j/l0;

    .line 121
    move-result-object p1

    .line 122
    return-object p1

    .line 123
    :cond_3
    sget-object v4, Lnet/time4j/l0;->x:Lnet/time4j/q0;

    .line 125
    invoke-virtual {p1, v4}, Lnet/time4j/engine/r;->s(Lnet/time4j/engine/q;)I

    .line 128
    move-result v5

    .line 129
    if-eq v5, v3, :cond_5

    .line 131
    if-eqz p3, :cond_4

    .line 133
    invoke-static {v0, v6}, Lnet/time4j/l0;->w1(II)Lnet/time4j/l0;

    .line 136
    move-result-object p1

    .line 137
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 140
    move-result-object p2

    .line 141
    invoke-interface {v4, p2}, Lnet/time4j/q0;->f0(Ljava/lang/Number;)Lnet/time4j/q;

    .line 144
    move-result-object p2

    .line 145
    invoke-virtual {p1, p2}, Lnet/time4j/engine/r;->K(Lnet/time4j/engine/v;)Lnet/time4j/engine/r;

    .line 148
    move-result-object p1

    .line 149
    check-cast p1, Lnet/time4j/l0;

    .line 151
    return-object p1

    .line 152
    :cond_4
    invoke-static {p1, v0}, Lnet/time4j/l0$e;->n(Lnet/time4j/engine/r;I)Z

    .line 155
    move-result p2

    .line 156
    if-eqz p2, :cond_12

    .line 158
    invoke-static {p1, v0, v5}, Lnet/time4j/l0$e;->l(Lnet/time4j/engine/r;II)Z

    .line 161
    move-result p1

    .line 162
    if-eqz p1, :cond_12

    .line 164
    invoke-static {v0, v5}, Lnet/time4j/l0;->w1(II)Lnet/time4j/l0;

    .line 167
    move-result-object p1

    .line 168
    return-object p1

    .line 169
    :cond_5
    sget-object v5, Lnet/time4j/l0;->y:Lnet/time4j/q0;

    .line 171
    invoke-virtual {p1, v5}, Lnet/time4j/engine/r;->s(Lnet/time4j/engine/q;)I

    .line 174
    move-result v5

    .line 175
    if-eq v5, v3, :cond_b

    .line 177
    sget-object v7, Lnet/time4j/l0;->s:Lnet/time4j/f0;

    .line 179
    invoke-virtual {p1, v7}, Lnet/time4j/engine/r;->o(Lnet/time4j/engine/q;)Z

    .line 182
    move-result v8

    .line 183
    if-eqz v8, :cond_b

    .line 185
    invoke-virtual {p1, v7}, Lnet/time4j/engine/r;->v(Lnet/time4j/engine/q;)Ljava/lang/Object;

    .line 188
    move-result-object p2

    .line 189
    check-cast p2, Lnet/time4j/s0;

    .line 191
    invoke-static {v0}, Lnet/time4j/base/b;->e(I)Z

    .line 194
    move-result p4

    .line 195
    if-eqz p4, :cond_6

    .line 197
    const/16 v1, 0x5b

    .line 199
    goto :goto_0

    .line 200
    :cond_6
    const/16 v1, 0x5a

    .line 202
    :goto_0
    add-int/2addr v1, v5

    .line 203
    sget-object v3, Lnet/time4j/s0;->Q1:Lnet/time4j/s0;

    .line 205
    if-ne p2, v3, :cond_7

    .line 207
    move v1, v5

    .line 208
    goto :goto_1

    .line 209
    :cond_7
    sget-object v3, Lnet/time4j/s0;->Q3:Lnet/time4j/s0;

    .line 211
    if-ne p2, v3, :cond_8

    .line 213
    add-int/lit8 v1, v1, 0x5b

    .line 215
    goto :goto_1

    .line 216
    :cond_8
    sget-object v3, Lnet/time4j/s0;->Q4:Lnet/time4j/s0;

    .line 218
    if-ne p2, v3, :cond_9

    .line 220
    add-int/lit16 v1, v1, 0xb7

    .line 222
    :cond_9
    :goto_1
    if-eqz p3, :cond_a

    .line 224
    invoke-static {v0, v6}, Lnet/time4j/l0;->w1(II)Lnet/time4j/l0;

    .line 227
    move-result-object p1

    .line 228
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 231
    move-result-object p2

    .line 232
    invoke-interface {v4, p2}, Lnet/time4j/q0;->f0(Ljava/lang/Number;)Lnet/time4j/q;

    .line 235
    move-result-object p2

    .line 236
    invoke-virtual {p1, p2}, Lnet/time4j/engine/r;->K(Lnet/time4j/engine/v;)Lnet/time4j/engine/r;

    .line 239
    move-result-object p1

    .line 240
    check-cast p1, Lnet/time4j/l0;

    .line 242
    return-object p1

    .line 243
    :cond_a
    invoke-static {p1, v0}, Lnet/time4j/l0$e;->n(Lnet/time4j/engine/r;I)Z

    .line 246
    move-result p3

    .line 247
    if-eqz p3, :cond_12

    .line 249
    invoke-static {p1, p4, p2, v5}, Lnet/time4j/l0$e;->j(Lnet/time4j/engine/r;ZLnet/time4j/s0;I)Z

    .line 252
    move-result p1

    .line 253
    if-eqz p1, :cond_12

    .line 255
    invoke-static {v0, v1}, Lnet/time4j/l0;->w1(II)Lnet/time4j/l0;

    .line 258
    move-result-object p1

    .line 259
    return-object p1

    .line 260
    :cond_b
    sget-object v0, Lnet/time4j/l0;->r:Lnet/time4j/c;

    .line 262
    invoke-virtual {p1, v0}, Lnet/time4j/engine/r;->s(Lnet/time4j/engine/q;)I

    .line 265
    move-result v0

    .line 266
    if-eq v0, v3, :cond_10

    .line 268
    sget-object v3, Lnet/time4j/i1;->q:Lnet/time4j/i1;

    .line 270
    invoke-virtual {v3}, Lnet/time4j/i1;->p()Lnet/time4j/c;

    .line 273
    move-result-object v4

    .line 274
    invoke-virtual {p1, v4}, Lnet/time4j/engine/r;->o(Lnet/time4j/engine/q;)Z

    .line 277
    move-result v4

    .line 278
    if-eqz v4, :cond_10

    .line 280
    invoke-virtual {v3}, Lnet/time4j/i1;->p()Lnet/time4j/c;

    .line 283
    move-result-object p2

    .line 284
    invoke-virtual {p1, p2}, Lnet/time4j/engine/r;->v(Lnet/time4j/engine/q;)Ljava/lang/Object;

    .line 287
    move-result-object p2

    .line 288
    check-cast p2, Ljava/lang/Integer;

    .line 290
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 293
    move-result p2

    .line 294
    sget-object p3, Lnet/time4j/l0;->w:Lnet/time4j/f0;

    .line 296
    invoke-virtual {p1, p3}, Lnet/time4j/engine/r;->o(Lnet/time4j/engine/q;)Z

    .line 299
    move-result p4

    .line 300
    if-eqz p4, :cond_c

    .line 302
    invoke-virtual {p1, p3}, Lnet/time4j/engine/r;->v(Lnet/time4j/engine/q;)Ljava/lang/Object;

    .line 305
    move-result-object p3

    .line 306
    check-cast p3, Lnet/time4j/g1;

    .line 308
    goto :goto_2

    .line 309
    :cond_c
    invoke-virtual {v3}, Lnet/time4j/i1;->j()Lnet/time4j/f0;

    .line 312
    move-result-object p3

    .line 313
    invoke-virtual {p1, p3}, Lnet/time4j/engine/r;->o(Lnet/time4j/engine/q;)Z

    .line 316
    move-result p3

    .line 317
    if-eqz p3, :cond_12

    .line 319
    invoke-virtual {v3}, Lnet/time4j/i1;->j()Lnet/time4j/f0;

    .line 322
    move-result-object p3

    .line 323
    invoke-virtual {p1, p3}, Lnet/time4j/engine/r;->v(Lnet/time4j/engine/q;)Ljava/lang/Object;

    .line 326
    move-result-object p3

    .line 327
    check-cast p3, Lnet/time4j/g1;

    .line 329
    :goto_2
    const p4, -0x3b9ac9ff

    .line 332
    if-lt v0, p4, :cond_f

    .line 334
    const p4, 0x3b9ac9ff

    .line 337
    if-le v0, p4, :cond_d

    .line 339
    goto :goto_3

    .line 340
    :cond_d
    invoke-static {v0, p2, p3, v1}, Lnet/time4j/l0;->E0(IILnet/time4j/g1;Z)Lnet/time4j/l0;

    .line 343
    move-result-object p3

    .line 344
    if-nez p3, :cond_e

    .line 346
    invoke-static {p2}, Lnet/time4j/l0;->F0(I)Ljava/lang/String;

    .line 349
    move-result-object p2

    .line 350
    invoke-static {p1, p2}, Lnet/time4j/l0$e;->e(Lnet/time4j/engine/r;Ljava/lang/String;)V

    .line 353
    :cond_e
    return-object p3

    .line 354
    :cond_f
    :goto_3
    invoke-static {v0}, Lnet/time4j/l0;->D0(I)Ljava/lang/String;

    .line 357
    move-result-object p2

    .line 358
    invoke-static {p1, p2}, Lnet/time4j/l0$e;->e(Lnet/time4j/engine/r;Ljava/lang/String;)V

    .line 361
    return-object v2

    .line 362
    :cond_10
    sget-object v0, Lnet/time4j/engine/b0;->MODIFIED_JULIAN_DATE:Lnet/time4j/engine/b0;

    .line 364
    invoke-virtual {p1, v0}, Lnet/time4j/engine/r;->o(Lnet/time4j/engine/q;)Z

    .line 367
    move-result v1

    .line 368
    if-eqz v1, :cond_11

    .line 370
    invoke-virtual {p1, v0}, Lnet/time4j/engine/r;->v(Lnet/time4j/engine/q;)Ljava/lang/Object;

    .line 373
    move-result-object p1

    .line 374
    check-cast p1, Ljava/lang/Long;

    .line 376
    sget-object p2, Lnet/time4j/engine/b0;->UTC:Lnet/time4j/engine/b0;

    .line 378
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 381
    move-result-wide p3

    .line 382
    invoke-virtual {p2, p3, p4, v0}, Lnet/time4j/engine/b0;->h(JLnet/time4j/engine/b0;)J

    .line 385
    move-result-wide p1

    .line 386
    invoke-static {}, Lnet/time4j/l0;->G0()Lnet/time4j/engine/l;

    .line 389
    move-result-object p3

    .line 390
    invoke-interface {p3, p1, p2}, Lnet/time4j/engine/l;->f(J)Ljava/lang/Object;

    .line 393
    move-result-object p1

    .line 394
    check-cast p1, Lnet/time4j/l0;

    .line 396
    return-object p1

    .line 397
    :cond_11
    instance-of v0, p1, Lnet/time4j/base/f;

    .line 399
    if-eqz v0, :cond_12

    .line 401
    invoke-static {}, Lnet/time4j/n0;->f0()Lnet/time4j/engine/j0;

    .line 404
    move-result-object v0

    .line 405
    invoke-virtual {v0, p1, p2, p3, p4}, Lnet/time4j/engine/j0;->d0(Lnet/time4j/engine/r;Lnet/time4j/engine/d;ZZ)Lnet/time4j/engine/m0;

    .line 408
    move-result-object p1

    .line 409
    check-cast p1, Lnet/time4j/n0;

    .line 411
    invoke-virtual {p1}, Lnet/time4j/n0;->i0()Lnet/time4j/l0;

    .line 414
    move-result-object p1

    .line 415
    return-object p1

    .line 416
    :cond_12
    return-object v2
.end method

.method public bridge synthetic d(Lnet/time4j/engine/r;Lnet/time4j/engine/d;ZZ)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lnet/time4j/l0$e;->c(Lnet/time4j/engine/r;Lnet/time4j/engine/d;ZZ)Lnet/time4j/l0;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public f(Lnet/time4j/l0;Lnet/time4j/engine/d;)Lnet/time4j/engine/p;
    .locals 0

    .prologue
    .line 1
    return-object p1
.end method

.method public g()I
    .locals 1

    .prologue
    .line 1
    sget v0, Lnet/time4j/l0$e;->a:I

    .line 3
    return v0
.end method

.method public bridge synthetic h(Ljava/lang/Object;Lnet/time4j/engine/d;)Lnet/time4j/engine/p;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/l0;

    .line 3
    invoke-virtual {p0, p1, p2}, Lnet/time4j/l0$e;->f(Lnet/time4j/l0;Lnet/time4j/engine/d;)Lnet/time4j/engine/p;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic k(Lnet/time4j/base/e;Lnet/time4j/engine/d;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lnet/time4j/l0$e;->b(Lnet/time4j/base/e;Lnet/time4j/engine/d;)Lnet/time4j/l0;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public p()Lnet/time4j/engine/g0;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/engine/g0;->a:Lnet/time4j/engine/g0;

    .line 3
    return-object v0
.end method

.method public r(Lnet/time4j/engine/z;Ljava/util/Locale;)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p1}, Lnet/time4j/engine/z;->a()I

    .line 4
    move-result p1

    .line 5
    invoke-static {p1}, Lnet/time4j/format/e;->b(I)Lnet/time4j/format/e;

    .line 8
    move-result-object p1

    .line 9
    invoke-static {p1, p2}, Lnet/time4j/format/b;->t(Lnet/time4j/format/e;Ljava/util/Locale;)Ljava/lang/String;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
