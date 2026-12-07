.class Lnet/time4j/calendar/f0$b;
.super Ljava/lang/Object;
.source "Nengo.java"

# interfaces
.implements Lnet/time4j/format/v;
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lnet/time4j/calendar/f0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lnet/time4j/format/v<",
        "Lnet/time4j/calendar/f0;",
        ">;",
        "Ljava/io/Serializable;"
    }
.end annotation


# static fields
.field static final a:Lnet/time4j/calendar/f0$b;

.field static final synthetic b:Z = false

.field private static final serialVersionUID:J = -0xf4192b70637e210L


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/calendar/f0$b;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Lnet/time4j/calendar/f0$b;->a:Lnet/time4j/calendar/f0$b;

    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method private readResolve()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/ObjectStreamException;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/f0$b;->a:Lnet/time4j/calendar/f0$b;

    .line 3
    return-object v0
.end method


# virtual methods
.method public F0(Lnet/time4j/engine/p;Lnet/time4j/engine/p;)I
    .locals 6

    .prologue
    .line 1
    invoke-interface {p1, p0}, Lnet/time4j/engine/p;->v(Lnet/time4j/engine/q;)Ljava/lang/Object;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lnet/time4j/calendar/f0;

    .line 7
    invoke-interface {p2, p0}, Lnet/time4j/engine/p;->v(Lnet/time4j/engine/q;)Ljava/lang/Object;

    .line 10
    move-result-object p2

    .line 11
    check-cast p2, Lnet/time4j/calendar/f0;

    .line 13
    invoke-static {p1}, Lnet/time4j/calendar/f0;->d(Lnet/time4j/calendar/f0;)J

    .line 16
    move-result-wide v0

    .line 17
    invoke-static {p2}, Lnet/time4j/calendar/f0;->d(Lnet/time4j/calendar/f0;)J

    .line 20
    move-result-wide v2

    .line 21
    cmp-long v0, v0, v2

    .line 23
    const/4 v1, -0x1

    .line 24
    if-gez v0, :cond_0

    .line 26
    return v1

    .line 27
    :cond_0
    invoke-static {p1}, Lnet/time4j/calendar/f0;->d(Lnet/time4j/calendar/f0;)J

    .line 30
    move-result-wide v2

    .line 31
    invoke-static {p2}, Lnet/time4j/calendar/f0;->d(Lnet/time4j/calendar/f0;)J

    .line 34
    move-result-wide v4

    .line 35
    cmp-long v0, v2, v4

    .line 37
    const/4 v2, 0x1

    .line 38
    if-lez v0, :cond_1

    .line 40
    return v2

    .line 41
    :cond_1
    invoke-static {p1}, Lnet/time4j/calendar/f0;->f(Lnet/time4j/calendar/f0;)B

    .line 44
    move-result p1

    .line 45
    const/4 v0, 0x0

    .line 46
    if-ne p1, v2, :cond_3

    .line 48
    invoke-static {p2}, Lnet/time4j/calendar/f0;->f(Lnet/time4j/calendar/f0;)B

    .line 51
    move-result p1

    .line 52
    if-ne p1, v2, :cond_2

    .line 54
    return v0

    .line 55
    :cond_2
    return v2

    .line 56
    :cond_3
    invoke-static {p2}, Lnet/time4j/calendar/f0;->f(Lnet/time4j/calendar/f0;)B

    .line 59
    move-result p1

    .line 60
    if-ne p1, v2, :cond_4

    .line 62
    return v1

    .line 63
    :cond_4
    return v0
.end method

.method public J0(Lnet/time4j/engine/p;Ljava/lang/Appendable;Lnet/time4j/engine/d;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lnet/time4j/engine/ChronoException;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/format/a;->c:Lnet/time4j/engine/c;

    .line 3
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 5
    invoke-interface {p3, v0, v1}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/util/Locale;

    .line 11
    sget-object v1, Lnet/time4j/format/a;->g:Lnet/time4j/engine/c;

    .line 13
    sget-object v2, Lnet/time4j/format/x;->WIDE:Lnet/time4j/format/x;

    .line 15
    invoke-interface {p3, v1, v2}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    move-result-object p3

    .line 19
    check-cast p3, Lnet/time4j/format/x;

    .line 21
    invoke-interface {p1, p0}, Lnet/time4j/engine/p;->v(Lnet/time4j/engine/q;)Ljava/lang/Object;

    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Lnet/time4j/calendar/f0;

    .line 27
    invoke-virtual {p1, v0, p3}, Lnet/time4j/calendar/f0;->r(Ljava/util/Locale;Lnet/time4j/format/x;)Ljava/lang/String;

    .line 30
    move-result-object p1

    .line 31
    invoke-interface {p2, p1}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 34
    return-void
.end method

.method public S(Ljava/util/Locale;)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    invoke-static {p1}, Lnet/time4j/format/b;->f(Ljava/util/Locale;)Lnet/time4j/format/b;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lnet/time4j/format/b;->o()Ljava/util/Map;

    .line 8
    move-result-object p1

    .line 9
    const-string v0, "L_era"

    .line 11
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Ljava/lang/String;

    .line 17
    if-nez p1, :cond_0

    .line 19
    const-string p1, "ERA"

    .line 21
    :cond_0
    return-object p1
.end method

.method public bridge synthetic Y0()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lnet/time4j/calendar/f0$b;->d()Lnet/time4j/calendar/f0;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public Z0()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public a()Lnet/time4j/calendar/f0;
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Lnet/time4j/calendar/f0;->e()[Lnet/time4j/calendar/f0;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lnet/time4j/calendar/f0;->e()[Lnet/time4j/calendar/f0;

    .line 8
    move-result-object v1

    .line 9
    array-length v1, v1

    .line 10
    add-int/lit8 v1, v1, -0x1

    .line 12
    aget-object v0, v0, v1

    .line 14
    return-object v0
.end method

.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/engine/p;

    .line 3
    check-cast p2, Lnet/time4j/engine/p;

    .line 5
    invoke-virtual {p0, p1, p2}, Lnet/time4j/calendar/f0$b;->F0(Lnet/time4j/engine/p;Lnet/time4j/engine/p;)I

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public d()Lnet/time4j/calendar/f0;
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Lnet/time4j/calendar/f0;->e()[Lnet/time4j/calendar/f0;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    aget-object v0, v0, v1

    .line 8
    return-object v0
.end method

.method public g(Ljava/lang/CharSequence;Ljava/text/ParsePosition;Lnet/time4j/engine/d;)Lnet/time4j/calendar/f0;
    .locals 16

    .prologue
    move-object/from16 v0, p1

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    .line 1
    sget-object v3, Lnet/time4j/format/a;->c:Lnet/time4j/engine/c;

    sget-object v4, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-interface {v2, v3, v4}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Locale;

    .line 2
    sget-object v4, Lnet/time4j/format/a;->g:Lnet/time4j/engine/c;

    sget-object v5, Lnet/time4j/format/x;->WIDE:Lnet/time4j/format/x;

    invoke-interface {v2, v4, v5}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lnet/time4j/format/x;

    .line 3
    const-string v5, "japanese"

    invoke-static {v5, v3}, Lnet/time4j/format/b;->d(Ljava/lang/String;Ljava/util/Locale;)Lnet/time4j/format/b;

    move-result-object v5

    invoke-virtual {v5}, Lnet/time4j/format/b;->o()Ljava/util/Map;

    move-result-object v5

    .line 4
    invoke-virtual {v1}, Ljava/text/ParsePosition;->getIndex()I

    move-result v6

    .line 5
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v7

    const/4 v8, 0x0

    if-lt v6, v7, :cond_0

    .line 6
    invoke-virtual {v1, v6}, Ljava/text/ParsePosition;->setErrorIndex(I)V

    return-object v8

    .line 7
    :cond_0
    invoke-virtual {v3}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    move-result-object v7

    const-string v9, "ru"

    invoke-virtual {v7, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_1

    invoke-static {v0, v6}, Lnet/time4j/calendar/f0;->i(Ljava/lang/CharSequence;I)Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_1
    invoke-static {v0, v6}, Lnet/time4j/calendar/f0;->z(Ljava/lang/CharSequence;I)Ljava/lang/String;

    move-result-object v0

    :goto_0
    const/4 v7, 0x0

    move v10, v7

    .line 8
    :goto_1
    invoke-static {}, Lnet/time4j/calendar/f0;->j()[Ljava/lang/String;

    move-result-object v11

    array-length v11, v11

    if-ge v10, v11, :cond_4

    .line 9
    invoke-static {}, Lnet/time4j/calendar/f0;->j()[Ljava/lang/String;

    move-result-object v11

    aget-object v11, v11, v10

    .line 10
    sget-object v12, Lnet/time4j/format/x;->NARROW:Lnet/time4j/format/x;

    if-ne v4, v12, :cond_2

    .line 11
    const-string v13, "_n"

    .line 12
    invoke-static {v11, v13}, Landroidx/camera/core/k;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    .line 13
    :cond_2
    invoke-interface {v5, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/String;

    .line 14
    invoke-virtual {v0, v11}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v13

    if-eqz v13, :cond_3

    .line 15
    invoke-static {}, Lnet/time4j/calendar/f0;->k()[Lnet/time4j/calendar/f0;

    move-result-object v5

    aget-object v5, v5, v10

    .line 16
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    move-result v10

    if-eq v4, v12, :cond_5

    .line 17
    sget-object v4, Lnet/time4j/calendar/f0;->w:Lnet/time4j/calendar/f0;

    if-eq v5, v4, :cond_5

    add-int/2addr v6, v10

    .line 18
    invoke-virtual {v1, v6}, Ljava/text/ParsePosition;->setIndex(I)V

    return-object v5

    :cond_3
    add-int/lit8 v10, v10, 0x1

    goto :goto_1

    :cond_4
    move v10, v7

    move-object v5, v8

    .line 19
    :cond_5
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v4

    const/4 v11, 0x1

    const/4 v12, 0x2

    if-ge v4, v12, :cond_7

    if-eqz v5, :cond_6

    add-int/2addr v6, v11

    .line 20
    invoke-virtual {v1, v6}, Ljava/text/ParsePosition;->setIndex(I)V

    :cond_6
    return-object v5

    .line 21
    :cond_7
    sget-object v4, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 22
    invoke-virtual {v3}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    move-result-object v13

    const-string v14, "ja"

    invoke-virtual {v13, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v13

    const/4 v14, 0x4

    if-eqz v13, :cond_c

    .line 23
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v3

    if-lt v3, v14, :cond_8

    move v3, v14

    goto :goto_2

    :cond_8
    move v3, v12

    .line 24
    :goto_2
    invoke-virtual {v0, v7, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v9

    .line 25
    invoke-static {}, Lnet/time4j/calendar/f0;->l()Ljava/util/Map;

    move-result-object v13

    invoke-interface {v13, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lnet/time4j/calendar/f0;

    if-nez v13, :cond_9

    if-ne v3, v14, :cond_9

    .line 26
    invoke-virtual {v0, v7, v12}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v9

    .line 27
    invoke-static {}, Lnet/time4j/calendar/f0;->l()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v13, v0

    check-cast v13, Lnet/time4j/calendar/f0;

    :cond_9
    if-eqz v13, :cond_b

    if-ne v13, v5, :cond_a

    move-object v5, v8

    .line 28
    :cond_a
    invoke-static {v13}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    goto :goto_3

    :cond_b
    move-object v9, v8

    :goto_3
    move v3, v7

    goto/16 :goto_6

    .line 29
    :cond_c
    invoke-virtual {v3}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    move-result-object v13

    const-string v15, "zh"

    invoke-virtual {v13, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_10

    .line 30
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v3

    if-lt v3, v14, :cond_d

    move v3, v14

    goto :goto_4

    :cond_d
    move v3, v12

    .line 31
    :goto_4
    invoke-virtual {v0, v7, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v9

    .line 32
    invoke-static {}, Lnet/time4j/calendar/f0;->m()Ljava/util/Map;

    move-result-object v13

    invoke-interface {v13, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lnet/time4j/calendar/f0;

    if-nez v13, :cond_e

    if-ne v3, v14, :cond_e

    .line 33
    invoke-virtual {v0, v7, v12}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v9

    .line 34
    invoke-static {}, Lnet/time4j/calendar/f0;->m()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v13, v0

    check-cast v13, Lnet/time4j/calendar/f0;

    :cond_e
    if-eqz v13, :cond_b

    if-ne v13, v5, :cond_f

    move-object v5, v8

    .line 35
    :cond_f
    invoke-static {v13}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    goto :goto_3

    .line 36
    :cond_10
    invoke-virtual {v3}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    move-result-object v4

    const-string v12, "ko"

    invoke-virtual {v4, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_11

    .line 37
    invoke-static {}, Lnet/time4j/calendar/f0;->a()Lnet/time4j/calendar/f0$e;

    move-result-object v3

    invoke-virtual {v3, v0, v6}, Lnet/time4j/calendar/f0$e;->e(Ljava/lang/CharSequence;I)Ljava/lang/String;

    move-result-object v9

    .line 38
    invoke-static {}, Lnet/time4j/calendar/f0;->a()Lnet/time4j/calendar/f0$e;

    move-result-object v0

    invoke-virtual {v0, v9}, Lnet/time4j/calendar/f0$e;->a(Ljava/lang/String;)Ljava/util/List;

    move-result-object v4

    goto :goto_3

    .line 39
    :cond_11
    invoke-virtual {v3}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_13

    .line 40
    const-string v3, "\u041f\u0435\u0440\u0438\u043e\u0434 "

    invoke-virtual {v0, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_12

    const/4 v3, 0x7

    .line 41
    invoke-virtual {v0, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v0

    goto :goto_5

    :cond_12
    move v3, v7

    .line 42
    :goto_5
    invoke-static {}, Lnet/time4j/calendar/f0;->b()Lnet/time4j/calendar/f0$e;

    move-result-object v4

    invoke-virtual {v4, v0, v6}, Lnet/time4j/calendar/f0$e;->e(Ljava/lang/CharSequence;I)Ljava/lang/String;

    move-result-object v9

    .line 43
    invoke-static {}, Lnet/time4j/calendar/f0;->b()Lnet/time4j/calendar/f0$e;

    move-result-object v0

    invoke-virtual {v0, v9}, Lnet/time4j/calendar/f0$e;->a(Ljava/lang/String;)Ljava/util/List;

    move-result-object v4

    goto :goto_6

    .line 44
    :cond_13
    invoke-static {}, Lnet/time4j/calendar/f0;->c()Lnet/time4j/calendar/f0$e;

    move-result-object v3

    invoke-virtual {v3, v0, v6}, Lnet/time4j/calendar/f0$e;->e(Ljava/lang/CharSequence;I)Ljava/lang/String;

    move-result-object v9

    .line 45
    invoke-static {}, Lnet/time4j/calendar/f0;->c()Lnet/time4j/calendar/f0$e;

    move-result-object v0

    invoke-virtual {v0, v9}, Lnet/time4j/calendar/f0$e;->a(Ljava/lang/String;)Ljava/util/List;

    move-result-object v4

    goto/16 :goto_3

    .line 46
    :goto_6
    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v0

    if-eqz v0, :cond_14

    if-nez v9, :cond_15

    :cond_14
    move-object/from16 v12, p0

    goto/16 :goto_9

    .line 47
    :cond_15
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v9

    add-int/2addr v9, v3

    if-ge v10, v9, :cond_16

    move-object v5, v8

    goto :goto_7

    :cond_16
    if-le v10, v9, :cond_17

    add-int/2addr v6, v10

    .line 48
    invoke-virtual {v1, v6}, Ljava/text/ParsePosition;->setIndex(I)V

    return-object v5

    :cond_17
    :goto_7
    if-ne v0, v11, :cond_19

    .line 49
    invoke-interface {v4, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lnet/time4j/calendar/f0;

    if-eqz v5, :cond_18

    if-ne v0, v5, :cond_19

    :cond_18
    add-int/2addr v6, v9

    .line 50
    invoke-virtual {v1, v6}, Ljava/text/ParsePosition;->setIndex(I)V

    return-object v0

    .line 51
    :cond_19
    sget-object v0, Lnet/time4j/calendar/f0;->A:Lnet/time4j/engine/c;

    sget-object v3, Lnet/time4j/calendar/f0$d;->OFFICIAL:Lnet/time4j/calendar/f0$d;

    invoke-interface {v2, v0, v3}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lnet/time4j/calendar/f0$d;

    .line 52
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    if-eqz v5, :cond_1a

    .line 53
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_1a

    .line 54
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 55
    :cond_1a
    new-instance v4, Lnet/time4j/calendar/f0$b$a;

    move-object/from16 v12, p0

    invoke-direct {v4, v12}, Lnet/time4j/calendar/f0$b$a;-><init>(Lnet/time4j/calendar/f0$b;)V

    invoke-static {v3, v4}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 56
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    .line 57
    :cond_1b
    :goto_8
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_1c

    .line 58
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lnet/time4j/calendar/f0;

    .line 59
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    invoke-interface {v0, v5}, Lnet/time4j/engine/o;->test(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_1b

    .line 61
    invoke-interface {v4}, Ljava/util/Iterator;->remove()V

    goto :goto_8

    .line 62
    :cond_1c
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-ne v0, v11, :cond_1d

    add-int/2addr v6, v9

    .line 63
    invoke-virtual {v1, v6}, Ljava/text/ParsePosition;->setIndex(I)V

    .line 64
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lnet/time4j/calendar/f0;

    return-object v0

    .line 65
    :cond_1d
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-le v0, v11, :cond_1e

    sget-object v0, Lnet/time4j/format/a;->f:Lnet/time4j/engine/c;

    sget-object v4, Lnet/time4j/format/g;->SMART:Lnet/time4j/format/g;

    invoke-interface {v2, v0, v4}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lnet/time4j/format/g;

    invoke-virtual {v0}, Lnet/time4j/format/g;->c()Z

    move-result v0

    if-nez v0, :cond_1e

    add-int/2addr v6, v9

    .line 66
    invoke-virtual {v1, v6}, Ljava/text/ParsePosition;->setIndex(I)V

    .line 67
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lnet/time4j/calendar/f0;

    return-object v0

    :goto_9
    if-nez v5, :cond_1f

    :cond_1e
    return-object v8

    :cond_1f
    add-int/2addr v6, v10

    .line 68
    invoke-virtual {v1, v6}, Ljava/text/ParsePosition;->setIndex(I)V

    return-object v5
.end method

.method public getType()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "Lnet/time4j/calendar/f0;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const-class v0, Lnet/time4j/calendar/f0;

    .line 3
    return-object v0
.end method

.method public l()C
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x47

    .line 3
    return v0
.end method

.method public name()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "ERA"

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

.method public x()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public bridge synthetic y0()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lnet/time4j/calendar/f0$b;->a()Lnet/time4j/calendar/f0;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic z(Ljava/lang/CharSequence;Ljava/text/ParsePosition;Lnet/time4j/engine/d;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lnet/time4j/calendar/f0$b;->g(Ljava/lang/CharSequence;Ljava/text/ParsePosition;Lnet/time4j/engine/d;)Lnet/time4j/calendar/f0;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
