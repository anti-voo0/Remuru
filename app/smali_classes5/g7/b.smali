.class public final Lg7/b;
.super Ljava/lang/Object;
.source "AztecReader.java"

# interfaces
.implements Lcom/google/zxing/m;


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public a(Lcom/google/zxing/c;Ljava/util/Map;)Lcom/google/zxing/n;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/zxing/c;",
            "Ljava/util/Map<",
            "Lcom/google/zxing/d;",
            "*>;)",
            "Lcom/google/zxing/n;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/zxing/NotFoundException;,
            Lcom/google/zxing/FormatException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v1, Lcom/google/zxing/aztec/detector/a;

    .line 3
    invoke-virtual {p1}, Lcom/google/zxing/c;->b()Lcom/google/zxing/common/b;

    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v1, p1}, Lcom/google/zxing/aztec/detector/a;-><init>(Lcom/google/zxing/common/b;)V

    .line 10
    const/4 p1, 0x0

    .line 11
    const/4 v2, 0x0

    .line 12
    :try_start_0
    invoke-virtual {v1, p1}, Lcom/google/zxing/aztec/detector/a;->b(Z)Lg7/a;

    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Lcom/google/zxing/common/g;->b()[Lcom/google/zxing/p;

    .line 19
    move-result-object v3
    :try_end_0
    .catch Lcom/google/zxing/NotFoundException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Lcom/google/zxing/FormatException; {:try_start_0 .. :try_end_0} :catch_2

    .line 20
    :try_start_1
    new-instance v4, Lcom/google/zxing/aztec/decoder/a;

    .line 22
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 25
    invoke-virtual {v4, v0}, Lcom/google/zxing/aztec/decoder/a;->c(Lg7/a;)Lcom/google/zxing/common/e;

    .line 28
    move-result-object v0
    :try_end_1
    .catch Lcom/google/zxing/NotFoundException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Lcom/google/zxing/FormatException; {:try_start_1 .. :try_end_1} :catch_0

    .line 29
    move-object v4, v2

    .line 30
    move-object v2, v0

    .line 31
    move-object v0, v3

    .line 32
    move-object v3, v4

    .line 33
    goto :goto_2

    .line 34
    :catch_0
    move-exception v0

    .line 35
    goto :goto_0

    .line 36
    :catch_1
    move-exception v0

    .line 37
    goto :goto_1

    .line 38
    :catch_2
    move-exception v0

    .line 39
    move-object v3, v2

    .line 40
    goto :goto_0

    .line 41
    :catch_3
    move-exception v0

    .line 42
    move-object v3, v2

    .line 43
    goto :goto_1

    .line 44
    :goto_0
    move-object v4, v0

    .line 45
    move-object v0, v3

    .line 46
    move-object v3, v2

    .line 47
    goto :goto_2

    .line 48
    :goto_1
    move-object v4, v3

    .line 49
    move-object v3, v0

    .line 50
    move-object v0, v4

    .line 51
    move-object v4, v2

    .line 52
    :goto_2
    if-nez v2, :cond_2

    .line 54
    const/4 v0, 0x1

    .line 55
    :try_start_2
    invoke-virtual {v1, v0}, Lcom/google/zxing/aztec/detector/a;->b(Z)Lg7/a;

    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {v0}, Lcom/google/zxing/common/g;->b()[Lcom/google/zxing/p;

    .line 62
    move-result-object v1

    .line 63
    new-instance v2, Lcom/google/zxing/aztec/decoder/a;

    .line 65
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 68
    invoke-virtual {v2, v0}, Lcom/google/zxing/aztec/decoder/a;->c(Lg7/a;)Lcom/google/zxing/common/e;

    .line 71
    move-result-object v2
    :try_end_2
    .catch Lcom/google/zxing/NotFoundException; {:try_start_2 .. :try_end_2} :catch_5
    .catch Lcom/google/zxing/FormatException; {:try_start_2 .. :try_end_2} :catch_4

    .line 72
    move-object v9, v1

    .line 73
    goto :goto_5

    .line 74
    :catch_4
    move-exception v0

    .line 75
    :goto_3
    move-object p1, v0

    .line 76
    goto :goto_4

    .line 77
    :catch_5
    move-exception v0

    .line 78
    goto :goto_3

    .line 79
    :goto_4
    if-nez v3, :cond_1

    .line 81
    if-eqz v4, :cond_0

    .line 83
    throw v4

    .line 84
    :cond_0
    throw p1

    .line 85
    :cond_1
    throw v3

    .line 86
    :cond_2
    move-object v9, v0

    .line 87
    :goto_5
    if-eqz p2, :cond_3

    .line 89
    sget-object v0, Lcom/google/zxing/d;->NEED_RESULT_POINT_CALLBACK:Lcom/google/zxing/d;

    .line 91
    invoke-interface {p2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    move-result-object p2

    .line 95
    check-cast p2, Lcom/google/zxing/q;

    .line 97
    if-eqz p2, :cond_3

    .line 99
    array-length v0, v9

    .line 100
    :goto_6
    if-ge p1, v0, :cond_3

    .line 102
    aget-object v1, v9, p1

    .line 104
    invoke-interface {p2, v1}, Lcom/google/zxing/q;->a(Lcom/google/zxing/p;)V

    .line 107
    add-int/lit8 p1, p1, 0x1

    .line 109
    goto :goto_6

    .line 110
    :cond_3
    new-instance v5, Lcom/google/zxing/n;

    .line 112
    invoke-virtual {v2}, Lcom/google/zxing/common/e;->j()Ljava/lang/String;

    .line 115
    move-result-object v6

    .line 116
    invoke-virtual {v2}, Lcom/google/zxing/common/e;->g()[B

    .line 119
    move-result-object v7

    .line 120
    invoke-virtual {v2}, Lcom/google/zxing/common/e;->e()I

    .line 123
    move-result v8

    .line 124
    sget-object v10, Lcom/google/zxing/a;->AZTEC:Lcom/google/zxing/a;

    .line 126
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 129
    move-result-wide v11

    .line 130
    invoke-direct/range {v5 .. v12}, Lcom/google/zxing/n;-><init>(Ljava/lang/String;[BI[Lcom/google/zxing/p;Lcom/google/zxing/a;J)V

    .line 133
    invoke-virtual {v2}, Lcom/google/zxing/common/e;->a()Ljava/util/List;

    .line 136
    move-result-object p1

    .line 137
    if-eqz p1, :cond_4

    .line 139
    sget-object p2, Lcom/google/zxing/o;->BYTE_SEGMENTS:Lcom/google/zxing/o;

    .line 141
    invoke-virtual {v5, p2, p1}, Lcom/google/zxing/n;->j(Lcom/google/zxing/o;Ljava/lang/Object;)V

    .line 144
    :cond_4
    invoke-virtual {v2}, Lcom/google/zxing/common/e;->b()Ljava/lang/String;

    .line 147
    move-result-object p1

    .line 148
    if-eqz p1, :cond_5

    .line 150
    sget-object p2, Lcom/google/zxing/o;->ERROR_CORRECTION_LEVEL:Lcom/google/zxing/o;

    .line 152
    invoke-virtual {v5, p2, p1}, Lcom/google/zxing/n;->j(Lcom/google/zxing/o;Ljava/lang/Object;)V

    .line 155
    :cond_5
    return-object v5
.end method

.method public c(Lcom/google/zxing/c;)Lcom/google/zxing/n;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/zxing/NotFoundException;,
            Lcom/google/zxing/FormatException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lg7/b;->a(Lcom/google/zxing/c;Ljava/util/Map;)Lcom/google/zxing/n;

    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public reset()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method
