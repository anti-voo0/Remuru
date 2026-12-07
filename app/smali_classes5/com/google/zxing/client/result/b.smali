.class public final Lcom/google/zxing/client/result/b;
.super Lcom/google/zxing/client/result/u;
.source "AddressBookAUResultParser.java"


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method private static q(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;
    .locals 7

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    move-object v3, v0

    .line 4
    move v2, v1

    .line 5
    :goto_0
    const/4 v4, 0x3

    .line 6
    if-gt v2, v4, :cond_1

    .line 8
    new-instance v5, Ljava/lang/StringBuilder;

    .line 10
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    invoke-virtual {v5, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 19
    const/16 v6, 0x3a

    .line 21
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 24
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    move-result-object v5

    .line 28
    const/16 v6, 0xd

    .line 30
    invoke-static {v5, p1, v6, v1}, Lcom/google/zxing/client/result/u;->g(Ljava/lang/String;Ljava/lang/String;CZ)Ljava/lang/String;

    .line 33
    move-result-object v5

    .line 34
    if-eqz v5, :cond_1

    .line 36
    if-nez v3, :cond_0

    .line 38
    new-instance v3, Ljava/util/ArrayList;

    .line 40
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 43
    :cond_0
    invoke-interface {v3, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 46
    add-int/lit8 v2, v2, 0x1

    .line 48
    goto :goto_0

    .line 49
    :cond_1
    if-nez v3, :cond_2

    .line 51
    return-object v0

    .line 52
    :cond_2
    sget-object p0, Lcom/google/zxing/client/result/u;->f:[Ljava/lang/String;

    .line 54
    invoke-interface {v3, p0}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 57
    move-result-object p0

    .line 58
    check-cast p0, [Ljava/lang/String;

    .line 60
    return-object p0
.end method


# virtual methods
.method public bridge synthetic k(Lcom/google/zxing/n;)Lcom/google/zxing/client/result/q;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/google/zxing/client/result/b;->r(Lcom/google/zxing/n;)Lcom/google/zxing/client/result/d;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public r(Lcom/google/zxing/n;)Lcom/google/zxing/client/result/d;
    .locals 24

    .prologue
    .line 1
    invoke-static/range {p1 .. p1}, Lcom/google/zxing/client/result/u;->c(Lcom/google/zxing/n;)Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    const-string v1, "MEMORY"

    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_6

    .line 14
    const-string v1, "\r\n"

    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 19
    move-result v1

    .line 20
    if-nez v1, :cond_0

    .line 22
    goto/16 :goto_6

    .line 24
    :cond_0
    const-string v1, "NAME1:"

    .line 26
    const/16 v3, 0xd

    .line 28
    const/4 v4, 0x1

    .line 29
    invoke-static {v1, v0, v3, v4}, Lcom/google/zxing/client/result/u;->f(Ljava/lang/String;Ljava/lang/String;CZ)[Ljava/lang/String;

    .line 32
    move-result-object v1

    .line 33
    const/4 v5, 0x0

    .line 34
    if-nez v1, :cond_1

    .line 36
    move-object v1, v2

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    aget-object v1, v1, v5

    .line 40
    :goto_0
    const-string v6, "NAME2:"

    .line 42
    invoke-static {v6, v0, v3, v4}, Lcom/google/zxing/client/result/u;->f(Ljava/lang/String;Ljava/lang/String;CZ)[Ljava/lang/String;

    .line 45
    move-result-object v6

    .line 46
    if-nez v6, :cond_2

    .line 48
    move-object v10, v2

    .line 49
    goto :goto_1

    .line 50
    :cond_2
    aget-object v6, v6, v5

    .line 52
    move-object v10, v6

    .line 53
    :goto_1
    const-string v6, "TEL"

    .line 55
    invoke-static {v6, v0}, Lcom/google/zxing/client/result/b;->q(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;

    .line 58
    move-result-object v11

    .line 59
    const-string v6, "MAIL"

    .line 61
    invoke-static {v6, v0}, Lcom/google/zxing/client/result/b;->q(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;

    .line 64
    move-result-object v13

    .line 65
    const-string v6, "MEMORY:"

    .line 67
    invoke-static {v6, v0, v3, v5}, Lcom/google/zxing/client/result/u;->f(Ljava/lang/String;Ljava/lang/String;CZ)[Ljava/lang/String;

    .line 70
    move-result-object v6

    .line 71
    if-nez v6, :cond_3

    .line 73
    move-object/from16 v16, v2

    .line 75
    goto :goto_2

    .line 76
    :cond_3
    aget-object v6, v6, v5

    .line 78
    move-object/from16 v16, v6

    .line 80
    :goto_2
    const-string v6, "ADD:"

    .line 82
    invoke-static {v6, v0, v3, v4}, Lcom/google/zxing/client/result/u;->f(Ljava/lang/String;Ljava/lang/String;CZ)[Ljava/lang/String;

    .line 85
    move-result-object v0

    .line 86
    if-nez v0, :cond_4

    .line 88
    move-object v0, v2

    .line 89
    goto :goto_3

    .line 90
    :cond_4
    aget-object v0, v0, v5

    .line 92
    :goto_3
    if-nez v0, :cond_5

    .line 94
    :goto_4
    move-object/from16 v17, v2

    .line 96
    goto :goto_5

    .line 97
    :cond_5
    new-array v2, v4, [Ljava/lang/String;

    .line 99
    aput-object v0, v2, v5

    .line 101
    goto :goto_4

    .line 102
    :goto_5
    new-instance v7, Lcom/google/zxing/client/result/d;

    .line 104
    invoke-static {v1}, Lcom/google/zxing/client/result/u;->j(Ljava/lang/String;)[Ljava/lang/String;

    .line 107
    move-result-object v8

    .line 108
    const/16 v22, 0x0

    .line 110
    const/16 v23, 0x0

    .line 112
    const/4 v9, 0x0

    .line 113
    const/4 v12, 0x0

    .line 114
    const/4 v14, 0x0

    .line 115
    const/4 v15, 0x0

    .line 116
    const/16 v18, 0x0

    .line 118
    const/16 v19, 0x0

    .line 120
    const/16 v20, 0x0

    .line 122
    const/16 v21, 0x0

    .line 124
    invoke-direct/range {v7 .. v23}, Lcom/google/zxing/client/result/d;-><init>([Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;)V

    .line 127
    return-object v7

    .line 128
    :cond_6
    :goto_6
    return-object v2
.end method
