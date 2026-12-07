.class public final Lcom/google/zxing/client/result/k0;
.super Lcom/google/zxing/client/result/u;
.source "WifiResultParser.java"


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
.method public bridge synthetic k(Lcom/google/zxing/n;)Lcom/google/zxing/client/result/q;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/google/zxing/client/result/k0;->q(Lcom/google/zxing/n;)Lcom/google/zxing/client/result/j0;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public q(Lcom/google/zxing/n;)Lcom/google/zxing/client/result/j0;
    .locals 13

    .prologue
    .line 1
    invoke-static {p1}, Lcom/google/zxing/client/result/u;->c(Lcom/google/zxing/n;)Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    const-string v0, "WIFI:"

    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-nez v0, :cond_0

    .line 14
    return-object v1

    .line 15
    :cond_0
    const/4 v0, 0x5

    .line 16
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 19
    move-result-object p1

    .line 20
    const-string v0, "S:"

    .line 22
    const/16 v2, 0x3b

    .line 24
    const/4 v3, 0x0

    .line 25
    invoke-static {v0, p1, v2, v3}, Lcom/google/zxing/client/result/u;->g(Ljava/lang/String;Ljava/lang/String;CZ)Ljava/lang/String;

    .line 28
    move-result-object v6

    .line 29
    if-eqz v6, :cond_d

    .line 31
    invoke-virtual {v6}, Ljava/lang/String;->isEmpty()Z

    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_1

    .line 37
    goto/16 :goto_a

    .line 39
    :cond_1
    const-string v0, "P:"

    .line 41
    invoke-static {v0, p1, v2, v3}, Lcom/google/zxing/client/result/u;->f(Ljava/lang/String;Ljava/lang/String;CZ)[Ljava/lang/String;

    .line 44
    move-result-object v0

    .line 45
    if-nez v0, :cond_2

    .line 47
    move-object v7, v1

    .line 48
    goto :goto_0

    .line 49
    :cond_2
    aget-object v0, v0, v3

    .line 51
    move-object v7, v0

    .line 52
    :goto_0
    const-string v0, "T:"

    .line 54
    invoke-static {v0, p1, v2, v3}, Lcom/google/zxing/client/result/u;->f(Ljava/lang/String;Ljava/lang/String;CZ)[Ljava/lang/String;

    .line 57
    move-result-object v0

    .line 58
    if-nez v0, :cond_3

    .line 60
    move-object v0, v1

    .line 61
    goto :goto_1

    .line 62
    :cond_3
    aget-object v0, v0, v3

    .line 64
    :goto_1
    if-nez v0, :cond_4

    .line 66
    const-string v0, "nopass"

    .line 68
    :cond_4
    move-object v5, v0

    .line 69
    const-string v0, "PH2:"

    .line 71
    invoke-static {v0, p1, v2, v3}, Lcom/google/zxing/client/result/u;->f(Ljava/lang/String;Ljava/lang/String;CZ)[Ljava/lang/String;

    .line 74
    move-result-object v0

    .line 75
    if-nez v0, :cond_5

    .line 77
    move-object v0, v1

    .line 78
    goto :goto_2

    .line 79
    :cond_5
    aget-object v0, v0, v3

    .line 81
    :goto_2
    const-string v4, "H:"

    .line 83
    invoke-static {v4, p1, v2, v3}, Lcom/google/zxing/client/result/u;->f(Ljava/lang/String;Ljava/lang/String;CZ)[Ljava/lang/String;

    .line 86
    move-result-object v4

    .line 87
    if-nez v4, :cond_6

    .line 89
    move-object v4, v1

    .line 90
    goto :goto_3

    .line 91
    :cond_6
    aget-object v4, v4, v3

    .line 93
    :goto_3
    if-eqz v4, :cond_9

    .line 95
    if-nez v0, :cond_8

    .line 97
    const-string v8, "true"

    .line 99
    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 102
    move-result v8

    .line 103
    if-nez v8, :cond_8

    .line 105
    const-string v8, "false"

    .line 107
    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 110
    move-result v8

    .line 111
    if-eqz v8, :cond_7

    .line 113
    goto :goto_4

    .line 114
    :cond_7
    move v8, v3

    .line 115
    move-object v12, v4

    .line 116
    goto :goto_5

    .line 117
    :cond_8
    :goto_4
    invoke-static {v4}, Ljava/lang/Boolean;->parseBoolean(Ljava/lang/String;)Z

    .line 120
    move-result v4

    .line 121
    move-object v12, v0

    .line 122
    move v8, v4

    .line 123
    goto :goto_5

    .line 124
    :cond_9
    move-object v12, v0

    .line 125
    move v8, v3

    .line 126
    :goto_5
    const-string v0, "I:"

    .line 128
    invoke-static {v0, p1, v2, v3}, Lcom/google/zxing/client/result/u;->f(Ljava/lang/String;Ljava/lang/String;CZ)[Ljava/lang/String;

    .line 131
    move-result-object v0

    .line 132
    if-nez v0, :cond_a

    .line 134
    move-object v9, v1

    .line 135
    goto :goto_6

    .line 136
    :cond_a
    aget-object v0, v0, v3

    .line 138
    move-object v9, v0

    .line 139
    :goto_6
    const-string v0, "A:"

    .line 141
    invoke-static {v0, p1, v2, v3}, Lcom/google/zxing/client/result/u;->f(Ljava/lang/String;Ljava/lang/String;CZ)[Ljava/lang/String;

    .line 144
    move-result-object v0

    .line 145
    if-nez v0, :cond_b

    .line 147
    move-object v10, v1

    .line 148
    goto :goto_7

    .line 149
    :cond_b
    aget-object v0, v0, v3

    .line 151
    move-object v10, v0

    .line 152
    :goto_7
    const-string v0, "E:"

    .line 154
    invoke-static {v0, p1, v2, v3}, Lcom/google/zxing/client/result/u;->f(Ljava/lang/String;Ljava/lang/String;CZ)[Ljava/lang/String;

    .line 157
    move-result-object p1

    .line 158
    if-nez p1, :cond_c

    .line 160
    :goto_8
    move-object v11, v1

    .line 161
    goto :goto_9

    .line 162
    :cond_c
    aget-object v1, p1, v3

    .line 164
    goto :goto_8

    .line 165
    :goto_9
    new-instance v4, Lcom/google/zxing/client/result/j0;

    .line 167
    invoke-direct/range {v4 .. v12}, Lcom/google/zxing/client/result/j0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 170
    return-object v4

    .line 171
    :cond_d
    :goto_a
    return-object v1
.end method
