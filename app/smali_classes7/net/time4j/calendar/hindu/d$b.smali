.class Lnet/time4j/calendar/hindu/d$b;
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
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lnet/time4j/format/d<",
        "Lnet/time4j/calendar/hindu/e;",
        ">;",
        "Lnet/time4j/calendar/hindu/a<",
        "Lnet/time4j/calendar/hindu/e;",
        ">;",
        "Lnet/time4j/engine/a0<",
        "Lnet/time4j/calendar/hindu/d;",
        "Lnet/time4j/calendar/hindu/e;",
        ">;"
    }
.end annotation


# static fields
.field static final b:Lnet/time4j/calendar/hindu/d$b;

.field private static final serialVersionUID:J = 0xdc580cbf30ed4fcL


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/calendar/hindu/d$b;

    .line 3
    invoke-direct {v0}, Lnet/time4j/calendar/hindu/d$b;-><init>()V

    .line 6
    sput-object v0, Lnet/time4j/calendar/hindu/d$b;->b:Lnet/time4j/calendar/hindu/d$b;

    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 1

    .prologue
    .line 1
    const-string v0, "DAY_OF_MONTH"

    .line 3
    invoke-direct {p0, v0}, Lnet/time4j/engine/e;-><init>(Ljava/lang/String;)V

    .line 6
    return-void
.end method


# virtual methods
.method public J0(Lnet/time4j/engine/p;Ljava/lang/Appendable;Lnet/time4j/engine/d;)V
    .locals 11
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
    sget-object v4, Lnet/time4j/calendar/hindu/d;->m:Lnet/time4j/calendar/hindu/a;

    .line 34
    invoke-interface {p1, v4}, Lnet/time4j/engine/p;->v(Lnet/time4j/engine/q;)Ljava/lang/Object;

    .line 37
    move-result-object p1

    .line 38
    check-cast p1, Lnet/time4j/calendar/hindu/e;

    .line 40
    invoke-virtual {p1}, Lnet/time4j/calendar/hindu/e;->a()Z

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
    move-result-object v1

    .line 118
    invoke-virtual {v1}, Lnet/time4j/format/b;->o()Ljava/util/Map;

    .line 121
    move-result-object v1

    .line 122
    const-string v6, "adhika"

    .line 124
    invoke-interface {v1, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 127
    move-result-object v1

    .line 128
    check-cast v1, Ljava/lang/String;

    .line 130
    goto :goto_0

    .line 131
    :cond_0
    const/16 v4, 0x2a

    .line 133
    const-string v1, ""

    .line 135
    move v5, v3

    .line 136
    :goto_0
    invoke-virtual {p1}, Lnet/time4j/calendar/hindu/e;->a()Z

    .line 139
    move-result v6

    .line 140
    const/16 v7, 0x20

    .line 142
    const/4 v8, 0x2

    .line 143
    if-eqz v6, :cond_2

    .line 145
    if-nez v5, :cond_2

    .line 147
    if-lt v2, v8, :cond_1

    .line 149
    invoke-interface {p2, v1}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 152
    invoke-interface {p2, v7}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 155
    goto :goto_1

    .line 156
    :cond_1
    invoke-interface {p2, v4}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 159
    :cond_2
    :goto_1
    sget-object v6, Lnet/time4j/format/a;->l:Lnet/time4j/engine/c;

    .line 161
    sget-object v9, Lnet/time4j/format/j;->ARABIC:Lnet/time4j/format/j;

    .line 163
    invoke-interface {p3, v6, v9}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 166
    move-result-object v6

    .line 167
    check-cast v6, Lnet/time4j/format/j;

    .line 169
    sget-object v9, Lnet/time4j/format/a;->m:Lnet/time4j/engine/c;

    .line 171
    invoke-virtual {v6}, Lnet/time4j/format/j;->j()Ljava/lang/String;

    .line 174
    move-result-object v10

    .line 175
    invoke-virtual {v10, v3}, Ljava/lang/String;->charAt(I)C

    .line 178
    move-result v3

    .line 179
    invoke-static {v3}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 182
    move-result-object v3

    .line 183
    invoke-interface {p3, v9, v3}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 186
    move-result-object p3

    .line 187
    check-cast p3, Ljava/lang/Character;

    .line 189
    invoke-virtual {p3}, Ljava/lang/Character;->charValue()C

    .line 192
    move-result p3

    .line 193
    invoke-virtual {p1}, Lnet/time4j/calendar/hindu/e;->c()I

    .line 196
    move-result p1

    .line 197
    invoke-static {v6, p3, p1}, Lec/b;->a(Lnet/time4j/format/j;CI)Ljava/lang/String;

    .line 200
    move-result-object p1

    .line 201
    invoke-virtual {v0}, Lnet/time4j/calendar/hindu/j;->o()Z

    .line 204
    move-result v0

    .line 205
    if-eqz v0, :cond_3

    .line 207
    invoke-virtual {v6}, Lnet/time4j/format/j;->l()Z

    .line 210
    move-result v0

    .line 211
    if-eqz v0, :cond_3

    .line 213
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 216
    move-result v0

    .line 217
    sub-int v0, v2, v0

    .line 219
    :goto_2
    if-lez v0, :cond_3

    .line 221
    invoke-interface {p2, p3}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 224
    add-int/lit8 v0, v0, -0x1

    .line 226
    goto :goto_2

    .line 227
    :cond_3
    invoke-interface {p2, p1}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 230
    if-eqz v5, :cond_5

    .line 232
    if-lt v2, v8, :cond_4

    .line 234
    invoke-interface {p2, v7}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 237
    invoke-interface {p2, v1}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 240
    return-void

    .line 241
    :cond_4
    invoke-interface {p2, v4}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 244
    :cond_5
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
    const/4 p1, 0x0

    .line 2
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
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public P()Lnet/time4j/calendar/hindu/e;
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x20

    .line 3
    invoke-static {v0}, Lnet/time4j/calendar/hindu/e;->e(I)Lnet/time4j/calendar/hindu/e;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public Q()Lnet/time4j/calendar/hindu/e;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {v0}, Lnet/time4j/calendar/hindu/e;->e(I)Lnet/time4j/calendar/hindu/e;

    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method

.method public R(Lnet/time4j/calendar/hindu/d;)Lnet/time4j/calendar/hindu/e;
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p1, v0}, Lnet/time4j/calendar/hindu/d;->c0(Lnet/time4j/calendar/hindu/d;I)Lnet/time4j/calendar/hindu/d;

    .line 5
    move-result-object v0

    .line 6
    invoke-virtual {v0}, Lnet/time4j/calendar/hindu/d;->c1()Lnet/time4j/calendar/hindu/d;

    .line 9
    move-result-object v0

    .line 10
    invoke-static {p1}, Lnet/time4j/calendar/hindu/d;->h0(Lnet/time4j/calendar/hindu/d;)Lnet/time4j/calendar/hindu/j;

    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1}, Lnet/time4j/calendar/hindu/j;->f()Lnet/time4j/calendar/hindu/c;

    .line 17
    move-result-object p1

    .line 18
    invoke-static {v0}, Lnet/time4j/calendar/hindu/d;->q0(Lnet/time4j/calendar/hindu/d;)J

    .line 21
    move-result-wide v0

    .line 22
    const-wide/16 v2, 0x1

    .line 24
    sub-long/2addr v0, v2

    .line 25
    invoke-virtual {p1, v0, v1}, Lnet/time4j/calendar/hindu/c;->j(J)Lnet/time4j/calendar/hindu/d;

    .line 28
    move-result-object p1

    .line 29
    invoke-static {p1}, Lnet/time4j/calendar/hindu/d;->k0(Lnet/time4j/calendar/hindu/d;)Lnet/time4j/calendar/hindu/e;

    .line 32
    move-result-object p1

    .line 33
    return-object p1
.end method

.method public V(Lnet/time4j/calendar/hindu/d;)Lnet/time4j/calendar/hindu/e;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Lnet/time4j/calendar/hindu/d;->c1()Lnet/time4j/calendar/hindu/d;

    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, Lnet/time4j/calendar/hindu/d;->k0(Lnet/time4j/calendar/hindu/d;)Lnet/time4j/calendar/hindu/e;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public W(Lnet/time4j/calendar/hindu/d;)Lnet/time4j/calendar/hindu/e;
    .locals 0

    .prologue
    .line 1
    invoke-static {p1}, Lnet/time4j/calendar/hindu/d;->k0(Lnet/time4j/calendar/hindu/d;)Lnet/time4j/calendar/hindu/e;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic Y0()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lnet/time4j/calendar/hindu/d$b;->Q()Lnet/time4j/calendar/hindu/e;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public Z(Lnet/time4j/calendar/hindu/d;Lnet/time4j/calendar/hindu/e;)Z
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p2, :cond_2

    .line 4
    invoke-virtual {p2}, Lnet/time4j/calendar/hindu/e;->a()Z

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
    goto :goto_0

    .line 21
    :cond_0
    invoke-static {p1}, Lnet/time4j/calendar/hindu/d;->h0(Lnet/time4j/calendar/hindu/d;)Lnet/time4j/calendar/hindu/j;

    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v1}, Lnet/time4j/calendar/hindu/j;->n()Z

    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_1

    .line 31
    invoke-static {p1}, Lnet/time4j/calendar/hindu/d;->d0(Lnet/time4j/calendar/hindu/d;)Z

    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_1

    .line 37
    invoke-virtual {p1}, Lnet/time4j/calendar/hindu/d;->e1()Lnet/time4j/calendar/hindu/d;

    .line 40
    move-result-object v1

    .line 41
    invoke-static {v1}, Lnet/time4j/calendar/hindu/d;->j0(Lnet/time4j/calendar/hindu/d;)Lnet/time4j/calendar/hindu/g;

    .line 44
    move-result-object v1

    .line 45
    invoke-static {p1}, Lnet/time4j/calendar/hindu/d;->j0(Lnet/time4j/calendar/hindu/d;)Lnet/time4j/calendar/hindu/g;

    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {v1, v2}, Lnet/time4j/calendar/hindu/g;->equals(Ljava/lang/Object;)Z

    .line 52
    move-result v1

    .line 53
    if-eqz v1, :cond_1

    .line 55
    const/4 v0, 0x1

    .line 56
    :cond_1
    invoke-static {p1, v0, p2}, Lnet/time4j/calendar/hindu/d;->f0(Lnet/time4j/calendar/hindu/d;ZLnet/time4j/calendar/hindu/e;)I

    .line 59
    move-result v0

    .line 60
    invoke-static {p1}, Lnet/time4j/calendar/hindu/d;->h0(Lnet/time4j/calendar/hindu/d;)Lnet/time4j/calendar/hindu/j;

    .line 63
    move-result-object v1

    .line 64
    invoke-virtual {v1}, Lnet/time4j/calendar/hindu/j;->f()Lnet/time4j/calendar/hindu/c;

    .line 67
    move-result-object v1

    .line 68
    invoke-static {p1}, Lnet/time4j/calendar/hindu/d;->j0(Lnet/time4j/calendar/hindu/d;)Lnet/time4j/calendar/hindu/g;

    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {v1, v0, p1, p2}, Lnet/time4j/calendar/hindu/c;->m(ILnet/time4j/calendar/hindu/g;Lnet/time4j/calendar/hindu/e;)Z

    .line 75
    move-result p1

    .line 76
    return p1

    .line 77
    :cond_2
    :goto_0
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
    const/4 p1, 0x0

    .line 4
    return-object p1
.end method

.method public a0(Ljava/lang/CharSequence;Ljava/text/ParsePosition;Lnet/time4j/engine/d;)Lnet/time4j/calendar/hindu/e;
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
    sget-object v3, Lnet/time4j/format/a;->i:Lnet/time4j/engine/c;

    .line 37
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 39
    invoke-interface {v8, v3, v4}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    move-result-object v3

    .line 43
    check-cast v3, Ljava/lang/Boolean;

    .line 45
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 48
    move-result v3

    .line 49
    invoke-virtual {v0}, Lnet/time4j/calendar/hindu/j;->o()Z

    .line 52
    move-result v10

    .line 53
    const/4 v11, -0x1

    .line 54
    const/4 v13, 0x0

    .line 55
    if-nez v10, :cond_2

    .line 57
    const-string v0, "generic"

    .line 59
    invoke-static {v0, v6}, Lnet/time4j/format/b;->d(Ljava/lang/String;Ljava/util/Locale;)Lnet/time4j/format/b;

    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v0}, Lnet/time4j/format/b;->o()Ljava/util/Map;

    .line 66
    move-result-object v0

    .line 67
    sget-object v4, Lnet/time4j/calendar/hindu/h;->b:Lnet/time4j/engine/c;

    .line 69
    const-string v5, "leap-alignment"

    .line 71
    invoke-interface {v0, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    move-result-object v5

    .line 75
    const-string v14, "R"

    .line 77
    invoke-virtual {v14, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 80
    move-result v5

    .line 81
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 84
    move-result-object v5

    .line 85
    invoke-interface {v8, v4, v5}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    move-result-object v4

    .line 89
    check-cast v4, Ljava/lang/Boolean;

    .line 91
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 94
    move-result v14

    .line 95
    sget-object v4, Lnet/time4j/calendar/hindu/h;->a:Lnet/time4j/engine/c;

    .line 97
    const-string v5, "leap-indicator"

    .line 99
    invoke-interface {v0, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 102
    move-result-object v0

    .line 103
    check-cast v0, Ljava/lang/String;

    .line 105
    invoke-virtual {v0, v13}, Ljava/lang/String;->charAt(I)C

    .line 108
    move-result v0

    .line 109
    invoke-static {v0}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 112
    move-result-object v0

    .line 113
    invoke-interface {v8, v4, v0}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 116
    move-result-object v0

    .line 117
    check-cast v0, Ljava/lang/Character;

    .line 119
    invoke-virtual {v0}, Ljava/lang/Character;->charValue()C

    .line 122
    move-result v5

    .line 123
    const-string v0, "hindu"

    .line 125
    invoke-static {v0, v6}, Lnet/time4j/format/b;->d(Ljava/lang/String;Ljava/util/Locale;)Lnet/time4j/format/b;

    .line 128
    move-result-object v0

    .line 129
    invoke-virtual {v0}, Lnet/time4j/format/b;->o()Ljava/util/Map;

    .line 132
    move-result-object v0

    .line 133
    const-string v4, "adhika"

    .line 135
    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 138
    move-result-object v0

    .line 139
    move-object v4, v0

    .line 140
    check-cast v4, Ljava/lang/String;

    .line 142
    move-object/from16 v0, p1

    .line 144
    if-nez v14, :cond_1

    .line 146
    invoke-static/range {v0 .. v6}, Lnet/time4j/calendar/hindu/d;->Z(Ljava/lang/CharSequence;IIZLjava/lang/String;CLjava/util/Locale;)I

    .line 149
    move-result v15

    .line 150
    if-eq v15, v11, :cond_1

    .line 152
    const/16 v16, 0x1

    .line 154
    goto :goto_0

    .line 155
    :cond_1
    move v15, v1

    .line 156
    move/from16 v16, v13

    .line 158
    goto :goto_0

    .line 159
    :cond_2
    move-object/from16 v0, p1

    .line 161
    const/16 v5, 0x2a

    .line 163
    const-string v4, ""

    .line 165
    move v15, v1

    .line 166
    move v14, v13

    .line 167
    move/from16 v16, v14

    .line 169
    :goto_0
    if-lt v15, v2, :cond_3

    .line 171
    invoke-virtual {v7, v1}, Ljava/text/ParsePosition;->setErrorIndex(I)V

    .line 174
    return-object v9

    .line 175
    :cond_3
    move-object/from16 v17, v9

    .line 177
    sget-object v9, Lnet/time4j/format/a;->l:Lnet/time4j/engine/c;

    .line 179
    sget-object v11, Lnet/time4j/format/j;->ARABIC:Lnet/time4j/format/j;

    .line 181
    invoke-interface {v8, v9, v11}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 184
    move-result-object v9

    .line 185
    check-cast v9, Lnet/time4j/format/j;

    .line 187
    sget-object v11, Lnet/time4j/format/a;->m:Lnet/time4j/engine/c;

    .line 189
    invoke-virtual {v9}, Lnet/time4j/format/j;->j()Ljava/lang/String;

    .line 192
    move-result-object v12

    .line 193
    invoke-virtual {v12, v13}, Ljava/lang/String;->charAt(I)C

    .line 196
    move-result v12

    .line 197
    invoke-static {v12}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 200
    move-result-object v12

    .line 201
    invoke-interface {v8, v11, v12}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 204
    move-result-object v8

    .line 205
    check-cast v8, Ljava/lang/Character;

    .line 207
    invoke-virtual {v8}, Ljava/lang/Character;->charValue()C

    .line 210
    move-result v8

    .line 211
    if-eqz v10, :cond_4

    .line 213
    invoke-virtual {v9}, Lnet/time4j/format/j;->l()Z

    .line 216
    move-result v11

    .line 217
    if-eqz v11, :cond_4

    .line 219
    :goto_1
    if-ge v15, v2, :cond_4

    .line 221
    invoke-interface {v0, v15}, Ljava/lang/CharSequence;->charAt(I)C

    .line 224
    move-result v11

    .line 225
    if-ne v11, v8, :cond_4

    .line 227
    add-int/lit8 v15, v15, 0x1

    .line 229
    goto :goto_1

    .line 230
    :cond_4
    if-eqz v10, :cond_5

    .line 232
    const/16 v10, 0x20

    .line 234
    goto :goto_2

    .line 235
    :cond_5
    const/16 v10, 0x1e

    .line 237
    :goto_2
    move v12, v13

    .line 238
    :goto_3
    const/4 v11, 0x1

    .line 239
    if-lt v10, v11, :cond_8

    .line 241
    if-nez v12, :cond_8

    .line 243
    invoke-static {v9, v8, v10}, Lec/b;->a(Lnet/time4j/format/j;CI)Ljava/lang/String;

    .line 246
    move-result-object v11

    .line 247
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 250
    move-result v13

    .line 251
    move/from16 v18, v3

    .line 253
    move-object/from16 v19, v4

    .line 255
    const/4 v3, 0x0

    .line 256
    :goto_4
    add-int v4, v15, v3

    .line 258
    if-le v2, v4, :cond_6

    .line 260
    invoke-interface {v0, v4}, Ljava/lang/CharSequence;->charAt(I)C

    .line 263
    move-result v4

    .line 264
    invoke-virtual {v11, v3}, Ljava/lang/String;->charAt(I)C

    .line 267
    move-result v0

    .line 268
    if-eq v4, v0, :cond_6

    .line 270
    goto :goto_5

    .line 271
    :cond_6
    add-int/lit8 v3, v3, 0x1

    .line 273
    if-ne v3, v13, :cond_7

    .line 275
    add-int/2addr v15, v13

    .line 276
    move v12, v10

    .line 277
    :goto_5
    add-int/lit8 v10, v10, -0x1

    .line 279
    move-object/from16 v0, p1

    .line 281
    move/from16 v3, v18

    .line 283
    move-object/from16 v4, v19

    .line 285
    const/4 v13, 0x0

    .line 286
    goto :goto_3

    .line 287
    :cond_7
    move-object/from16 v0, p1

    .line 289
    goto :goto_4

    .line 290
    :cond_8
    move/from16 v18, v3

    .line 292
    move-object/from16 v19, v4

    .line 294
    if-nez v12, :cond_9

    .line 296
    invoke-virtual {v7, v1}, Ljava/text/ParsePosition;->setErrorIndex(I)V

    .line 299
    return-object v17

    .line 300
    :cond_9
    invoke-static {v12}, Lnet/time4j/calendar/hindu/e;->e(I)Lnet/time4j/calendar/hindu/e;

    .line 303
    move-result-object v8

    .line 304
    if-eqz v14, :cond_a

    .line 306
    move-object/from16 v0, p1

    .line 308
    move v1, v15

    .line 309
    move/from16 v3, v18

    .line 311
    move-object/from16 v4, v19

    .line 313
    invoke-static/range {v0 .. v6}, Lnet/time4j/calendar/hindu/d;->b0(Ljava/lang/CharSequence;IIZLjava/lang/String;CLjava/util/Locale;)I

    .line 316
    move-result v15

    .line 317
    const/4 v0, -0x1

    .line 318
    if-eq v15, v0, :cond_b

    .line 320
    const/4 v12, 0x1

    .line 321
    goto :goto_6

    .line 322
    :cond_a
    move v1, v15

    .line 323
    :cond_b
    move v15, v1

    .line 324
    move/from16 v12, v16

    .line 326
    :goto_6
    if-eqz v12, :cond_c

    .line 328
    invoke-virtual {v8}, Lnet/time4j/calendar/hindu/e;->f()Lnet/time4j/calendar/hindu/e;

    .line 331
    move-result-object v8

    .line 332
    :cond_c
    invoke-virtual {v7, v15}, Ljava/text/ParsePosition;->setIndex(I)V

    .line 335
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
    new-instance v0, Lnet/time4j/calendar/hindu/d$b$a;

    .line 3
    invoke-direct {v0, p0}, Lnet/time4j/calendar/hindu/d$b$a;-><init>(Lnet/time4j/calendar/hindu/d$b;)V

    .line 6
    return-object v0
.end method

.method public b0(Lnet/time4j/calendar/hindu/d;Lnet/time4j/calendar/hindu/e;Z)Lnet/time4j/calendar/hindu/d;
    .locals 2

    .prologue
    .line 1
    if-eqz p2, :cond_2

    .line 3
    invoke-virtual {p2}, Lnet/time4j/calendar/hindu/e;->a()Z

    .line 6
    move-result p3

    .line 7
    if-eqz p3, :cond_0

    .line 9
    invoke-static {p1}, Lnet/time4j/calendar/hindu/d;->h0(Lnet/time4j/calendar/hindu/d;)Lnet/time4j/calendar/hindu/j;

    .line 12
    move-result-object p3

    .line 13
    invoke-virtual {p3}, Lnet/time4j/calendar/hindu/j;->o()Z

    .line 16
    move-result p3

    .line 17
    if-nez p3, :cond_2

    .line 19
    :cond_0
    invoke-static {p1}, Lnet/time4j/calendar/hindu/d;->h0(Lnet/time4j/calendar/hindu/d;)Lnet/time4j/calendar/hindu/j;

    .line 22
    move-result-object p3

    .line 23
    invoke-virtual {p3}, Lnet/time4j/calendar/hindu/j;->n()Z

    .line 26
    move-result p3

    .line 27
    if-eqz p3, :cond_1

    .line 29
    invoke-static {p1}, Lnet/time4j/calendar/hindu/d;->d0(Lnet/time4j/calendar/hindu/d;)Z

    .line 32
    move-result p3

    .line 33
    if-eqz p3, :cond_1

    .line 35
    invoke-virtual {p1}, Lnet/time4j/calendar/hindu/d;->e1()Lnet/time4j/calendar/hindu/d;

    .line 38
    move-result-object p3

    .line 39
    invoke-static {p3}, Lnet/time4j/calendar/hindu/d;->j0(Lnet/time4j/calendar/hindu/d;)Lnet/time4j/calendar/hindu/g;

    .line 42
    move-result-object p3

    .line 43
    invoke-static {p1}, Lnet/time4j/calendar/hindu/d;->j0(Lnet/time4j/calendar/hindu/d;)Lnet/time4j/calendar/hindu/g;

    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {p3, v0}, Lnet/time4j/calendar/hindu/g;->equals(Ljava/lang/Object;)Z

    .line 50
    move-result p3

    .line 51
    if-eqz p3, :cond_1

    .line 53
    const/4 p3, 0x1

    .line 54
    goto :goto_0

    .line 55
    :cond_1
    const/4 p3, 0x0

    .line 56
    :goto_0
    invoke-static {p1, p3, p2}, Lnet/time4j/calendar/hindu/d;->f0(Lnet/time4j/calendar/hindu/d;ZLnet/time4j/calendar/hindu/e;)I

    .line 59
    move-result p3

    .line 60
    invoke-static {p1}, Lnet/time4j/calendar/hindu/d;->h0(Lnet/time4j/calendar/hindu/d;)Lnet/time4j/calendar/hindu/j;

    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {v0}, Lnet/time4j/calendar/hindu/j;->f()Lnet/time4j/calendar/hindu/c;

    .line 67
    move-result-object v0

    .line 68
    invoke-static {p1}, Lnet/time4j/calendar/hindu/d;->j0(Lnet/time4j/calendar/hindu/d;)Lnet/time4j/calendar/hindu/g;

    .line 71
    move-result-object v1

    .line 72
    invoke-virtual {v0, p3, v1, p2}, Lnet/time4j/calendar/hindu/c;->m(ILnet/time4j/calendar/hindu/g;Lnet/time4j/calendar/hindu/e;)Z

    .line 75
    move-result v1

    .line 76
    if-eqz v1, :cond_2

    .line 78
    invoke-static {p1}, Lnet/time4j/calendar/hindu/d;->j0(Lnet/time4j/calendar/hindu/d;)Lnet/time4j/calendar/hindu/g;

    .line 81
    move-result-object p1

    .line 82
    invoke-virtual {v0, p3, p1, p2}, Lnet/time4j/calendar/hindu/c;->i(ILnet/time4j/calendar/hindu/g;Lnet/time4j/calendar/hindu/e;)Lnet/time4j/calendar/hindu/d;

    .line 85
    move-result-object p1

    .line 86
    return-object p1

    .line 87
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 89
    new-instance p3, Ljava/lang/StringBuilder;

    .line 91
    const-string v0, "Invalid day of month: "

    .line 93
    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 96
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 99
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    move-result-object p2

    .line 103
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 106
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
    new-instance v0, Lnet/time4j/calendar/hindu/d$b$b;

    .line 3
    invoke-direct {v0, p0}, Lnet/time4j/calendar/hindu/d$b$b;-><init>(Lnet/time4j/calendar/hindu/d$b;)V

    .line 6
    return-object v0
.end method

.method public bridge synthetic g(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/hindu/d;

    .line 3
    check-cast p2, Lnet/time4j/calendar/hindu/e;

    .line 5
    invoke-virtual {p0, p1, p2}, Lnet/time4j/calendar/hindu/d$b;->Z(Lnet/time4j/calendar/hindu/d;Lnet/time4j/calendar/hindu/e;)Z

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
            "Lnet/time4j/calendar/hindu/e;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const-class v0, Lnet/time4j/calendar/hindu/e;

    .line 3
    return-object v0
.end method

.method public bridge synthetic h(Ljava/lang/Object;Ljava/lang/Object;Z)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/hindu/d;

    .line 3
    check-cast p2, Lnet/time4j/calendar/hindu/e;

    .line 5
    invoke-virtual {p0, p1, p2, p3}, Lnet/time4j/calendar/hindu/d$b;->b0(Lnet/time4j/calendar/hindu/d;Lnet/time4j/calendar/hindu/e;Z)Lnet/time4j/calendar/hindu/d;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public l()C
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x64

    .line 3
    return v0
.end method

.method public bridge synthetic p(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/hindu/d;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/calendar/hindu/d$b;->W(Lnet/time4j/calendar/hindu/d;)Lnet/time4j/calendar/hindu/e;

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
    const/4 p1, 0x0

    .line 4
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
    sget-object v0, Lnet/time4j/calendar/hindu/d$b;->b:Lnet/time4j/calendar/hindu/d$b;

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
    invoke-virtual {p0, p1}, Lnet/time4j/calendar/hindu/d$b;->R(Lnet/time4j/calendar/hindu/d;)Lnet/time4j/calendar/hindu/e;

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
    invoke-virtual {p0, p1}, Lnet/time4j/calendar/hindu/d$b;->V(Lnet/time4j/calendar/hindu/d;)Lnet/time4j/calendar/hindu/e;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic y0()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lnet/time4j/calendar/hindu/d$b;->P()Lnet/time4j/calendar/hindu/e;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic z(Ljava/lang/CharSequence;Ljava/text/ParsePosition;Lnet/time4j/engine/d;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lnet/time4j/calendar/hindu/d$b;->a0(Ljava/lang/CharSequence;Ljava/text/ParsePosition;Lnet/time4j/engine/d;)Lnet/time4j/calendar/hindu/e;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
