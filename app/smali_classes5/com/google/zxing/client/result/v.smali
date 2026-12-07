.class public final Lcom/google/zxing/client/result/v;
.super Lcom/google/zxing/client/result/u;
.source "SMSMMSResultParser.java"


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method private static q(Ljava/util/Collection;Ljava/util/Collection;Ljava/lang/String;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/Collection<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x3b

    .line 3
    invoke-virtual {p2, v0}, Ljava/lang/String;->indexOf(I)I

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-gez v0, :cond_0

    .line 10
    invoke-interface {p0, p2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 13
    invoke-interface {p1, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 16
    return-void

    .line 17
    :cond_0
    const/4 v2, 0x0

    .line 18
    invoke-virtual {p2, v2, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 21
    move-result-object v2

    .line 22
    invoke-interface {p0, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 25
    add-int/lit8 v0, v0, 0x1

    .line 27
    invoke-virtual {p2, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 30
    move-result-object p0

    .line 31
    const-string p2, "via="

    .line 33
    invoke-virtual {p0, p2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 36
    move-result p2

    .line 37
    if-eqz p2, :cond_1

    .line 39
    const/4 p2, 0x4

    .line 40
    invoke-virtual {p0, p2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 43
    move-result-object v1

    .line 44
    :cond_1
    invoke-interface {p1, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 47
    return-void
.end method


# virtual methods
.method public bridge synthetic k(Lcom/google/zxing/n;)Lcom/google/zxing/client/result/q;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/google/zxing/client/result/v;->r(Lcom/google/zxing/n;)Lcom/google/zxing/client/result/w;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public r(Lcom/google/zxing/n;)Lcom/google/zxing/client/result/w;
    .locals 7

    .prologue
    .line 1
    invoke-static {p1}, Lcom/google/zxing/client/result/u;->c(Lcom/google/zxing/n;)Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    const-string v0, "sms:"

    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-nez v0, :cond_0

    .line 14
    const-string v0, "SMS:"

    .line 16
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_0

    .line 22
    const-string v0, "mms:"

    .line 24
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_0

    .line 30
    const-string v0, "MMS:"

    .line 32
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 35
    move-result v0

    .line 36
    if-nez v0, :cond_0

    .line 38
    return-object v1

    .line 39
    :cond_0
    invoke-static {p1}, Lcom/google/zxing/client/result/u;->m(Ljava/lang/String;)Ljava/util/Map;

    .line 42
    move-result-object v0

    .line 43
    const/4 v2, 0x1

    .line 44
    if-eqz v0, :cond_1

    .line 46
    check-cast v0, Ljava/util/HashMap;

    .line 48
    invoke-virtual {v0}, Ljava/util/HashMap;->isEmpty()Z

    .line 51
    move-result v3

    .line 52
    if-nez v3, :cond_1

    .line 54
    const-string v1, "subject"

    .line 56
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    move-result-object v1

    .line 60
    check-cast v1, Ljava/lang/String;

    .line 62
    const-string v3, "body"

    .line 64
    invoke-virtual {v0, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    move-result-object v0

    .line 68
    check-cast v0, Ljava/lang/String;

    .line 70
    move-object v3, v0

    .line 71
    move v0, v2

    .line 72
    goto :goto_0

    .line 73
    :cond_1
    const/4 v0, 0x0

    .line 74
    move-object v3, v1

    .line 75
    :goto_0
    const/16 v4, 0x3f

    .line 77
    const/4 v5, 0x4

    .line 78
    invoke-virtual {p1, v4, v5}, Ljava/lang/String;->indexOf(II)I

    .line 81
    move-result v4

    .line 82
    if-ltz v4, :cond_3

    .line 84
    if-nez v0, :cond_2

    .line 86
    goto :goto_1

    .line 87
    :cond_2
    invoke-virtual {p1, v5, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 90
    move-result-object p1

    .line 91
    goto :goto_2

    .line 92
    :cond_3
    :goto_1
    invoke-virtual {p1, v5}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 95
    move-result-object p1

    .line 96
    :goto_2
    new-instance v0, Ljava/util/ArrayList;

    .line 98
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 101
    new-instance v4, Ljava/util/ArrayList;

    .line 103
    invoke-direct {v4, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 106
    const/4 v2, -0x1

    .line 107
    :goto_3
    add-int/lit8 v5, v2, 0x1

    .line 109
    const/16 v6, 0x2c

    .line 111
    invoke-virtual {p1, v6, v5}, Ljava/lang/String;->indexOf(II)I

    .line 114
    move-result v6

    .line 115
    if-le v6, v2, :cond_4

    .line 117
    invoke-virtual {p1, v5, v6}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 120
    move-result-object v2

    .line 121
    invoke-static {v0, v4, v2}, Lcom/google/zxing/client/result/v;->q(Ljava/util/Collection;Ljava/util/Collection;Ljava/lang/String;)V

    .line 124
    move v2, v6

    .line 125
    goto :goto_3

    .line 126
    :cond_4
    invoke-virtual {p1, v5}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 129
    move-result-object p1

    .line 130
    invoke-static {v0, v4, p1}, Lcom/google/zxing/client/result/v;->q(Ljava/util/Collection;Ljava/util/Collection;Ljava/lang/String;)V

    .line 133
    new-instance p1, Lcom/google/zxing/client/result/w;

    .line 135
    sget-object v2, Lcom/google/zxing/client/result/u;->f:[Ljava/lang/String;

    .line 137
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 140
    move-result-object v0

    .line 141
    check-cast v0, [Ljava/lang/String;

    .line 143
    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 146
    move-result-object v2

    .line 147
    check-cast v2, [Ljava/lang/String;

    .line 149
    invoke-direct {p1, v0, v2, v1, v3}, Lcom/google/zxing/client/result/w;-><init>([Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 152
    return-object p1
.end method
