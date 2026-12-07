.class final Lnet/time4j/tz/n;
.super Ljava/lang/Object;
.source "TransitionResolver.java"

# interfaces
.implements Lnet/time4j/tz/o;
.implements Ljava/io/Serializable;


# static fields
.field private static final c:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lnet/time4j/tz/n;",
            ">;"
        }
    .end annotation
.end field

.field private static final d:Ljava/lang/String;

.field private static final serialVersionUID:J = 0x18d8e68000b7a496L


# instance fields
.field private final transient a:Lnet/time4j/tz/b;

.field private final transient b:Lnet/time4j/tz/g;


# direct methods
.method static constructor <clinit>()V
    .locals 11

    .prologue
    const-string v0, "Timezone provider does not expose its transition history."

    sput-object v0, Lnet/time4j/tz/n;->d:Ljava/lang/String;

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 6
    sput-object v0, Lnet/time4j/tz/n;->c:Ljava/util/Map;

    .line 8
    invoke-static {}, Lnet/time4j/tz/b;->values()[Lnet/time4j/tz/b;

    .line 11
    move-result-object v0

    .line 12
    array-length v1, v0

    .line 13
    const/4 v2, 0x0

    .line 14
    move v3, v2

    .line 15
    :goto_0
    if-ge v3, v1, :cond_1

    .line 17
    aget-object v4, v0, v3

    .line 19
    invoke-static {}, Lnet/time4j/tz/g;->values()[Lnet/time4j/tz/g;

    .line 22
    move-result-object v5

    .line 23
    array-length v6, v5

    .line 24
    move v7, v2

    .line 25
    :goto_1
    if-ge v7, v6, :cond_0

    .line 27
    aget-object v8, v5, v7

    .line 29
    new-instance v9, Lnet/time4j/tz/n;

    .line 31
    invoke-direct {v9, v4, v8}, Lnet/time4j/tz/n;-><init>(Lnet/time4j/tz/b;Lnet/time4j/tz/g;)V

    .line 34
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 37
    move-result v10

    .line 38
    mul-int/lit8 v10, v10, 0x2

    .line 40
    invoke-virtual {v8}, Ljava/lang/Enum;->ordinal()I

    .line 43
    move-result v8

    .line 44
    add-int/2addr v8, v10

    .line 45
    sget-object v10, Lnet/time4j/tz/n;->c:Ljava/util/Map;

    .line 47
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    move-result-object v8

    .line 51
    invoke-interface {v10, v8, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    add-int/lit8 v7, v7, 0x1

    .line 56
    goto :goto_1

    .line 57
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 59
    goto :goto_0

    .line 60
    :cond_1
    return-void
.end method

.method private constructor <init>(Lnet/time4j/tz/b;Lnet/time4j/tz/g;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lnet/time4j/tz/n;->a:Lnet/time4j/tz/b;

    .line 6
    iput-object p2, p0, Lnet/time4j/tz/n;->b:Lnet/time4j/tz/g;

    .line 8
    return-void
.end method

.method static e(Lnet/time4j/tz/b;Lnet/time4j/tz/g;)Lnet/time4j/tz/n;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 4
    move-result p0

    .line 5
    mul-int/lit8 p0, p0, 0x2

    .line 7
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 10
    move-result p1

    .line 11
    add-int/2addr p1, p0

    .line 12
    sget-object p0, Lnet/time4j/tz/n;->c:Ljava/util/Map;

    .line 14
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    move-result-object p1

    .line 18
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    move-result-object p0

    .line 22
    check-cast p0, Lnet/time4j/tz/n;

    .line 24
    return-object p0
.end method

.method private static f(Lnet/time4j/base/a;Lnet/time4j/base/g;Lnet/time4j/tz/l;)V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 5
    const-string v2, "Invalid local timestamp due to timezone transition: local-date="

    .line 7
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 13
    const-string p0, ", local-time="

    .line 15
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    const-string p0, " ["

    .line 23
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    invoke-virtual {p2}, Lnet/time4j/tz/l;->G()Lnet/time4j/tz/k;

    .line 29
    move-result-object p0

    .line 30
    invoke-interface {p0}, Lnet/time4j/tz/k;->b()Ljava/lang/String;

    .line 33
    move-result-object p0

    .line 34
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    const-string p0, "]"

    .line 39
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    move-result-object p0

    .line 46
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 49
    throw v0
.end method

.method private static g(IIIIII)J
    .locals 2

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Lnet/time4j/base/b;->j(III)J

    .line 4
    move-result-wide p0

    .line 5
    const-wide/32 v0, 0x9e8b

    .line 8
    invoke-static {p0, p1, v0, v1}, Lnet/time4j/base/c;->m(JJ)J

    .line 11
    move-result-wide p0

    .line 12
    const-wide/32 v0, 0x15180

    .line 15
    invoke-static {p0, p1, v0, v1}, Lnet/time4j/base/c;->i(JJ)J

    .line 18
    move-result-wide p0

    .line 19
    mul-int/lit16 p3, p3, 0xe10

    .line 21
    const/16 p2, 0x3c

    .line 23
    invoke-static {p4, p2, p3, p5}, Landroidx/compose/runtime/composer/gapbuffer/b;->a(IIII)I

    .line 26
    move-result p2

    .line 27
    int-to-long p2, p2

    .line 28
    add-long/2addr p0, p2

    .line 29
    return-wide p0
.end method

.method private readObject(Ljava/io/ObjectInputStream;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/InvalidObjectException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance p1, Ljava/io/InvalidObjectException;

    .line 3
    const-string v0, "Serialization proxy required."

    .line 5
    invoke-direct {p1, v0}, Ljava/io/InvalidObjectException;-><init>(Ljava/lang/String;)V

    .line 8
    throw p1
.end method

.method private writeReplace()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/tz/SPX;

    .line 3
    const/16 v1, 0xd

    .line 5
    invoke-direct {v0, p0, v1}, Lnet/time4j/tz/SPX;-><init>(Ljava/lang/Object;I)V

    .line 8
    return-object v0
.end method


# virtual methods
.method public a(Lnet/time4j/base/a;Lnet/time4j/base/g;Lnet/time4j/tz/l;)Lnet/time4j/tz/p;
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p3}, Lnet/time4j/tz/l;->F()Lnet/time4j/tz/m;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_3

    .line 8
    iget-object v2, p0, Lnet/time4j/tz/n;->b:Lnet/time4j/tz/g;

    .line 10
    sget-object v3, Lnet/time4j/tz/g;->LATER_OFFSET:Lnet/time4j/tz/g;

    .line 12
    if-ne v2, v3, :cond_3

    .line 14
    iget-object v2, p0, Lnet/time4j/tz/n;->a:Lnet/time4j/tz/b;

    .line 16
    sget-object v3, Lnet/time4j/tz/b;->PUSH_FORWARD:Lnet/time4j/tz/b;

    .line 18
    if-eq v2, v3, :cond_0

    .line 20
    sget-object v3, Lnet/time4j/tz/b;->ABORT:Lnet/time4j/tz/b;

    .line 22
    if-ne v2, v3, :cond_3

    .line 24
    :cond_0
    sget-object v0, Lnet/time4j/tz/b;->ABORT:Lnet/time4j/tz/b;

    .line 26
    if-ne v2, v0, :cond_2

    .line 28
    invoke-virtual {p3, p1, p2}, Lnet/time4j/tz/l;->V(Lnet/time4j/base/a;Lnet/time4j/base/g;)Z

    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_1

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    invoke-static {p1, p2, p3}, Lnet/time4j/tz/n;->f(Lnet/time4j/base/a;Lnet/time4j/base/g;Lnet/time4j/tz/l;)V

    .line 38
    throw v1

    .line 39
    :cond_2
    :goto_0
    invoke-virtual {p3, p1, p2}, Lnet/time4j/tz/l;->H(Lnet/time4j/base/a;Lnet/time4j/base/g;)Lnet/time4j/tz/p;

    .line 42
    move-result-object p1

    .line 43
    return-object p1

    .line 44
    :cond_3
    if-eqz v0, :cond_8

    .line 46
    invoke-interface {v0, p1, p2}, Lnet/time4j/tz/m;->e(Lnet/time4j/base/a;Lnet/time4j/base/g;)Lnet/time4j/tz/q;

    .line 49
    move-result-object v2

    .line 50
    if-eqz v2, :cond_7

    .line 52
    invoke-virtual {v2}, Lnet/time4j/tz/q;->i()I

    .line 55
    move-result v3

    .line 56
    invoke-virtual {v2}, Lnet/time4j/tz/q;->j()Z

    .line 59
    move-result v4

    .line 60
    if-eqz v4, :cond_5

    .line 62
    iget-object v0, p0, Lnet/time4j/tz/n;->a:Lnet/time4j/tz/b;

    .line 64
    sget-object v2, Lnet/time4j/tz/b;->ABORT:Lnet/time4j/tz/b;

    .line 66
    if-eq v0, v2, :cond_4

    .line 68
    invoke-static {v3}, Lnet/time4j/tz/p;->s(I)Lnet/time4j/tz/p;

    .line 71
    move-result-object p1

    .line 72
    return-object p1

    .line 73
    :cond_4
    invoke-static {p1, p2, p3}, Lnet/time4j/tz/n;->f(Lnet/time4j/base/a;Lnet/time4j/base/g;Lnet/time4j/tz/l;)V

    .line 76
    throw v1

    .line 77
    :cond_5
    invoke-virtual {v2}, Lnet/time4j/tz/q;->k()Z

    .line 80
    move-result p3

    .line 81
    if-eqz p3, :cond_7

    .line 83
    iget-object p1, p0, Lnet/time4j/tz/n;->b:Lnet/time4j/tz/g;

    .line 85
    sget-object p2, Lnet/time4j/tz/g;->EARLIER_OFFSET:Lnet/time4j/tz/g;

    .line 87
    if-ne p1, p2, :cond_6

    .line 89
    invoke-virtual {v2}, Lnet/time4j/tz/q;->f()I

    .line 92
    move-result v3

    .line 93
    :cond_6
    invoke-static {v3}, Lnet/time4j/tz/p;->s(I)Lnet/time4j/tz/p;

    .line 96
    move-result-object p1

    .line 97
    return-object p1

    .line 98
    :cond_7
    invoke-interface {v0, p1, p2}, Lnet/time4j/tz/m;->h(Lnet/time4j/base/a;Lnet/time4j/base/g;)Ljava/util/List;

    .line 101
    move-result-object p1

    .line 102
    const/4 p2, 0x0

    .line 103
    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 106
    move-result-object p1

    .line 107
    check-cast p1, Lnet/time4j/tz/p;

    .line 109
    return-object p1

    .line 110
    :cond_8
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 112
    const-string p2, "Timezone provider does not expose its transition history."

    .line 114
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 117
    throw p1
.end method

.method public b(Lnet/time4j/base/a;Lnet/time4j/base/g;Lnet/time4j/tz/l;)J
    .locals 23

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    move-object/from16 v2, p2

    .line 7
    invoke-interface {v1}, Lnet/time4j/base/a;->l()I

    .line 10
    move-result v3

    .line 11
    invoke-interface {v1}, Lnet/time4j/base/a;->u()I

    .line 14
    move-result v10

    .line 15
    invoke-interface {v1}, Lnet/time4j/base/a;->w()I

    .line 18
    move-result v5

    .line 19
    invoke-interface {v2}, Lnet/time4j/base/g;->b()I

    .line 22
    move-result v6

    .line 23
    invoke-interface {v2}, Lnet/time4j/base/g;->c()I

    .line 26
    move-result v7

    .line 27
    invoke-interface {v2}, Lnet/time4j/base/g;->q()I

    .line 30
    move-result v8

    .line 31
    invoke-virtual/range {p3 .. p3}, Lnet/time4j/tz/l;->F()Lnet/time4j/tz/m;

    .line 34
    move-result-object v9

    .line 35
    const/4 v13, 0x0

    .line 36
    const/4 v14, 0x1

    .line 37
    if-nez v9, :cond_0

    .line 39
    iget-object v4, v0, Lnet/time4j/tz/n;->b:Lnet/time4j/tz/g;

    .line 41
    sget-object v15, Lnet/time4j/tz/g;->LATER_OFFSET:Lnet/time4j/tz/g;

    .line 43
    if-ne v4, v15, :cond_0

    .line 45
    iget-object v4, v0, Lnet/time4j/tz/n;->a:Lnet/time4j/tz/b;

    .line 47
    sget-object v15, Lnet/time4j/tz/b;->PUSH_FORWARD:Lnet/time4j/tz/b;

    .line 49
    if-eq v4, v15, :cond_1

    .line 51
    sget-object v15, Lnet/time4j/tz/b;->ABORT:Lnet/time4j/tz/b;

    .line 53
    if-ne v4, v15, :cond_0

    .line 55
    goto :goto_0

    .line 56
    :cond_0
    move-object/from16 v0, p3

    .line 58
    move v4, v6

    .line 59
    const/16 v16, 0x0

    .line 61
    goto/16 :goto_3

    .line 63
    :cond_1
    :goto_0
    invoke-virtual/range {p3 .. p3}, Lnet/time4j/tz/l;->G()Lnet/time4j/tz/k;

    .line 66
    move-result-object v4

    .line 67
    invoke-interface {v4}, Lnet/time4j/tz/k;->b()Ljava/lang/String;

    .line 70
    move-result-object v4

    .line 71
    invoke-static {v4}, Ljava/util/TimeZone;->getTimeZone(Ljava/lang/String;)Ljava/util/TimeZone;

    .line 74
    move-result-object v4

    .line 75
    move v9, v3

    .line 76
    new-instance v3, Ljava/util/GregorianCalendar;

    .line 78
    invoke-direct {v3, v4}, Ljava/util/GregorianCalendar;-><init>(Ljava/util/TimeZone;)V

    .line 81
    new-instance v4, Ljava/util/Date;

    .line 83
    const/4 v15, 0x0

    .line 84
    const-wide/high16 v11, -0x8000000000000000L

    .line 86
    invoke-direct {v4, v11, v12}, Ljava/util/Date;-><init>(J)V

    .line 89
    invoke-virtual {v3, v4}, Ljava/util/GregorianCalendar;->setGregorianChange(Ljava/util/Date;)V

    .line 92
    const/16 v4, 0xe

    .line 94
    invoke-virtual {v3, v4, v13}, Ljava/util/Calendar;->set(II)V

    .line 97
    move v4, v6

    .line 98
    move v6, v5

    .line 99
    add-int/lit8 v5, v10, -0x1

    .line 101
    move/from16 v22, v7

    .line 103
    move v7, v4

    .line 104
    move v4, v9

    .line 105
    move v9, v8

    .line 106
    move/from16 v8, v22

    .line 108
    invoke-virtual/range {v3 .. v9}, Ljava/util/Calendar;->set(IIIIII)V

    .line 111
    move v5, v6

    .line 112
    move-object v6, v3

    .line 113
    move v3, v4

    .line 114
    move v4, v7

    .line 115
    move v7, v8

    .line 116
    move v8, v9

    .line 117
    invoke-virtual {v6, v14}, Ljava/util/Calendar;->get(I)I

    .line 120
    move-result v9

    .line 121
    const/4 v11, 0x2

    .line 122
    invoke-virtual {v6, v11}, Ljava/util/Calendar;->get(I)I

    .line 125
    move-result v11

    .line 126
    add-int/2addr v11, v14

    .line 127
    const/4 v12, 0x5

    .line 128
    invoke-virtual {v6, v12}, Ljava/util/Calendar;->get(I)I

    .line 131
    move-result v12

    .line 132
    const/16 v13, 0xb

    .line 134
    invoke-virtual {v6, v13}, Ljava/util/Calendar;->get(I)I

    .line 137
    move-result v13

    .line 138
    const/16 v14, 0xc

    .line 140
    invoke-virtual {v6, v14}, Ljava/util/Calendar;->get(I)I

    .line 143
    move-result v14

    .line 144
    move-object/from16 v16, v15

    .line 146
    const/16 v15, 0xd

    .line 148
    invoke-virtual {v6, v15}, Ljava/util/Calendar;->get(I)I

    .line 151
    move-result v6

    .line 152
    iget-object v15, v0, Lnet/time4j/tz/n;->a:Lnet/time4j/tz/b;

    .line 154
    sget-object v0, Lnet/time4j/tz/b;->ABORT:Lnet/time4j/tz/b;

    .line 156
    if-ne v15, v0, :cond_2

    .line 158
    if-ne v3, v9, :cond_3

    .line 160
    if-ne v10, v11, :cond_3

    .line 162
    if-ne v5, v12, :cond_3

    .line 164
    if-ne v4, v13, :cond_3

    .line 166
    if-ne v7, v14, :cond_3

    .line 168
    if-ne v8, v6, :cond_3

    .line 170
    :cond_2
    move/from16 v21, v6

    .line 172
    move/from16 v16, v9

    .line 174
    move/from16 v17, v11

    .line 176
    move/from16 v18, v12

    .line 178
    move/from16 v19, v13

    .line 180
    move/from16 v20, v14

    .line 182
    goto :goto_1

    .line 183
    :cond_3
    invoke-static/range {p1 .. p3}, Lnet/time4j/tz/n;->f(Lnet/time4j/base/a;Lnet/time4j/base/g;Lnet/time4j/tz/l;)V

    .line 186
    throw v16

    .line 187
    :goto_1
    invoke-static/range {v16 .. v21}, Lnet/time4j/tz/n;->g(IIIIII)J

    .line 190
    move-result-wide v3

    .line 191
    move-object/from16 v0, p3

    .line 193
    invoke-virtual {v0, v1, v2}, Lnet/time4j/tz/l;->H(Lnet/time4j/base/a;Lnet/time4j/base/g;)Lnet/time4j/tz/p;

    .line 196
    move-result-object v0

    .line 197
    invoke-virtual {v0}, Lnet/time4j/tz/p;->m()I

    .line 200
    move-result v0

    .line 201
    :goto_2
    int-to-long v0, v0

    .line 202
    sub-long/2addr v3, v0

    .line 203
    return-wide v3

    .line 204
    :goto_3
    if-eqz v9, :cond_b

    .line 206
    invoke-interface {v9, v1, v2}, Lnet/time4j/tz/m;->e(Lnet/time4j/base/a;Lnet/time4j/base/g;)Lnet/time4j/tz/q;

    .line 209
    move-result-object v11

    .line 210
    if-eqz v11, :cond_9

    .line 212
    invoke-virtual {v11}, Lnet/time4j/tz/q;->j()Z

    .line 215
    move-result v6

    .line 216
    if-eqz v6, :cond_8

    .line 218
    sget-object v6, Lnet/time4j/tz/n$a;->a:[I

    .line 220
    move-object/from16 v12, p0

    .line 222
    iget-object v9, v12, Lnet/time4j/tz/n;->a:Lnet/time4j/tz/b;

    .line 224
    invoke-virtual {v9}, Ljava/lang/Enum;->ordinal()I

    .line 227
    move-result v9

    .line 228
    aget v6, v6, v9

    .line 230
    if-eq v6, v14, :cond_6

    .line 232
    const/4 v9, 0x2

    .line 233
    if-eq v6, v9, :cond_5

    .line 235
    const/4 v3, 0x3

    .line 236
    if-eq v6, v3, :cond_4

    .line 238
    iget-object v0, v12, Lnet/time4j/tz/n;->a:Lnet/time4j/tz/b;

    .line 240
    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 243
    move-result-object v0

    .line 244
    new-instance v1, Ljava/lang/UnsupportedOperationException;

    .line 246
    invoke-direct {v1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 249
    throw v1

    .line 250
    :cond_4
    invoke-static/range {p1 .. p3}, Lnet/time4j/tz/n;->f(Lnet/time4j/base/a;Lnet/time4j/base/g;Lnet/time4j/tz/l;)V

    .line 253
    throw v16

    .line 254
    :cond_5
    invoke-virtual {v11}, Lnet/time4j/tz/q;->e()J

    .line 257
    move-result-wide v0

    .line 258
    return-wide v0

    .line 259
    :cond_6
    move v1, v3

    .line 260
    move v3, v5

    .line 261
    move v5, v7

    .line 262
    move v6, v8

    .line 263
    move v2, v10

    .line 264
    invoke-static/range {v1 .. v6}, Lnet/time4j/tz/n;->g(IIIIII)J

    .line 267
    move-result-wide v0

    .line 268
    invoke-virtual {v11}, Lnet/time4j/tz/q;->g()I

    .line 271
    move-result v2

    .line 272
    int-to-long v2, v2

    .line 273
    add-long/2addr v0, v2

    .line 274
    invoke-virtual {v11}, Lnet/time4j/tz/q;->i()I

    .line 277
    move-result v2

    .line 278
    :cond_7
    :goto_4
    int-to-long v2, v2

    .line 279
    sub-long/2addr v0, v2

    .line 280
    return-wide v0

    .line 281
    :cond_8
    move-object/from16 v12, p0

    .line 283
    move v6, v4

    .line 284
    move v4, v10

    .line 285
    invoke-virtual {v11}, Lnet/time4j/tz/q;->k()Z

    .line 288
    move-result v0

    .line 289
    if-eqz v0, :cond_a

    .line 291
    invoke-static/range {v3 .. v8}, Lnet/time4j/tz/n;->g(IIIIII)J

    .line 294
    move-result-wide v0

    .line 295
    invoke-virtual {v11}, Lnet/time4j/tz/q;->i()I

    .line 298
    move-result v2

    .line 299
    iget-object v3, v12, Lnet/time4j/tz/n;->b:Lnet/time4j/tz/g;

    .line 301
    sget-object v4, Lnet/time4j/tz/g;->EARLIER_OFFSET:Lnet/time4j/tz/g;

    .line 303
    if-ne v3, v4, :cond_7

    .line 305
    invoke-virtual {v11}, Lnet/time4j/tz/q;->f()I

    .line 308
    move-result v2

    .line 309
    goto :goto_4

    .line 310
    :cond_9
    move-object/from16 v12, p0

    .line 312
    move v6, v4

    .line 313
    move v4, v10

    .line 314
    :cond_a
    invoke-static/range {v3 .. v8}, Lnet/time4j/tz/n;->g(IIIIII)J

    .line 317
    move-result-wide v3

    .line 318
    invoke-interface {v9, v1, v2}, Lnet/time4j/tz/m;->h(Lnet/time4j/base/a;Lnet/time4j/base/g;)Ljava/util/List;

    .line 321
    move-result-object v0

    .line 322
    invoke-interface {v0, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 325
    move-result-object v0

    .line 326
    check-cast v0, Lnet/time4j/tz/p;

    .line 328
    invoke-virtual {v0}, Lnet/time4j/tz/p;->m()I

    .line 331
    move-result v0

    .line 332
    goto/16 :goto_2

    .line 334
    :cond_b
    move-object/from16 v12, p0

    .line 336
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 338
    const-string v1, "Timezone provider does not expose its transition history."

    .line 340
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 343
    throw v0
.end method

.method public c(Lnet/time4j/tz/g;)Lnet/time4j/tz/o;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/tz/n;->b:Lnet/time4j/tz/g;

    .line 3
    if-ne p1, v0, :cond_0

    .line 5
    return-object p0

    .line 6
    :cond_0
    iget-object v0, p0, Lnet/time4j/tz/n;->a:Lnet/time4j/tz/b;

    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    invoke-static {v0, p1}, Lnet/time4j/tz/n;->e(Lnet/time4j/tz/b;Lnet/time4j/tz/g;)Lnet/time4j/tz/n;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method d()I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/tz/n;->a:Lnet/time4j/tz/b;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x2

    .line 9
    iget-object v1, p0, Lnet/time4j/tz/n;->b:Lnet/time4j/tz/g;

    .line 11
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 14
    move-result v1

    .line 15
    add-int/2addr v1, v0

    .line 16
    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const/16 v1, 0x20

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 8
    const-class v1, Lnet/time4j/tz/n;

    .line 10
    const-string v2, ":[gap="

    .line 12
    invoke-static {v1, v0, v2}, Landroidx/datastore/preferences/protobuf/m2;->a(Ljava/lang/Class;Ljava/lang/StringBuilder;Ljava/lang/String;)V

    .line 15
    iget-object v1, p0, Lnet/time4j/tz/n;->a:Lnet/time4j/tz/b;

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 20
    const-string v1, ",overlap="

    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    iget-object v1, p0, Lnet/time4j/tz/n;->b:Lnet/time4j/tz/g;

    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 30
    const/16 v1, 0x5d

    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 35
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    move-result-object v0

    .line 39
    return-object v0
.end method
