.class public final Lcom/google/zxing/common/reedsolomon/c;
.super Ljava/lang/Object;
.source "ReedSolomonDecoder.java"


# instance fields
.field private final a:Lcom/google/zxing/common/reedsolomon/a;


# direct methods
.method public constructor <init>(Lcom/google/zxing/common/reedsolomon/a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/zxing/common/reedsolomon/c;->a:Lcom/google/zxing/common/reedsolomon/a;

    .line 6
    return-void
.end method

.method private b(Lcom/google/zxing/common/reedsolomon/b;)[I
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/zxing/common/reedsolomon/ReedSolomonException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/google/zxing/common/reedsolomon/b;->f()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    invoke-virtual {p1, v1}, Lcom/google/zxing/common/reedsolomon/b;->d(I)I

    .line 11
    move-result p1

    .line 12
    filled-new-array {p1}, [I

    .line 15
    move-result-object p1

    .line 16
    return-object p1

    .line 17
    :cond_0
    new-array v2, v0, [I

    .line 19
    const/4 v3, 0x0

    .line 20
    :goto_0
    iget-object v4, p0, Lcom/google/zxing/common/reedsolomon/c;->a:Lcom/google/zxing/common/reedsolomon/a;

    .line 22
    invoke-virtual {v4}, Lcom/google/zxing/common/reedsolomon/a;->f()I

    .line 25
    move-result v4

    .line 26
    if-ge v1, v4, :cond_2

    .line 28
    if-ge v3, v0, :cond_2

    .line 30
    invoke-virtual {p1, v1}, Lcom/google/zxing/common/reedsolomon/b;->c(I)I

    .line 33
    move-result v4

    .line 34
    if-nez v4, :cond_1

    .line 36
    iget-object v4, p0, Lcom/google/zxing/common/reedsolomon/c;->a:Lcom/google/zxing/common/reedsolomon/a;

    .line 38
    invoke-virtual {v4, v1}, Lcom/google/zxing/common/reedsolomon/a;->h(I)I

    .line 41
    move-result v4

    .line 42
    aput v4, v2, v3

    .line 44
    add-int/lit8 v3, v3, 0x1

    .line 46
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 48
    goto :goto_0

    .line 49
    :cond_2
    if-ne v3, v0, :cond_3

    .line 51
    return-object v2

    .line 52
    :cond_3
    new-instance p1, Lcom/google/zxing/common/reedsolomon/ReedSolomonException;

    .line 54
    const-string v0, "Error locator degree does not match number of roots"

    .line 56
    invoke-direct {p1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 59
    throw p1
.end method

.method private c(Lcom/google/zxing/common/reedsolomon/b;[I)[I
    .locals 9

    .prologue
    .line 1
    array-length v0, p2

    .line 2
    new-array v1, v0, [I

    .line 4
    const/4 v2, 0x0

    .line 5
    move v3, v2

    .line 6
    :goto_0
    if-ge v3, v0, :cond_4

    .line 8
    iget-object v4, p0, Lcom/google/zxing/common/reedsolomon/c;->a:Lcom/google/zxing/common/reedsolomon/a;

    .line 10
    aget v5, p2, v3

    .line 12
    invoke-virtual {v4, v5}, Lcom/google/zxing/common/reedsolomon/a;->h(I)I

    .line 15
    move-result v4

    .line 16
    const/4 v5, 0x1

    .line 17
    move v6, v2

    .line 18
    :goto_1
    if-ge v6, v0, :cond_2

    .line 20
    if-eq v3, v6, :cond_1

    .line 22
    iget-object v7, p0, Lcom/google/zxing/common/reedsolomon/c;->a:Lcom/google/zxing/common/reedsolomon/a;

    .line 24
    aget v8, p2, v6

    .line 26
    invoke-virtual {v7, v8, v4}, Lcom/google/zxing/common/reedsolomon/a;->j(II)I

    .line 29
    move-result v7

    .line 30
    and-int/lit8 v8, v7, 0x1

    .line 32
    if-nez v8, :cond_0

    .line 34
    or-int/lit8 v7, v7, 0x1

    .line 36
    goto :goto_2

    .line 37
    :cond_0
    and-int/lit8 v7, v7, -0x2

    .line 39
    :goto_2
    iget-object v8, p0, Lcom/google/zxing/common/reedsolomon/c;->a:Lcom/google/zxing/common/reedsolomon/a;

    .line 41
    invoke-virtual {v8, v5, v7}, Lcom/google/zxing/common/reedsolomon/a;->j(II)I

    .line 44
    move-result v5

    .line 45
    :cond_1
    add-int/lit8 v6, v6, 0x1

    .line 47
    goto :goto_1

    .line 48
    :cond_2
    iget-object v6, p0, Lcom/google/zxing/common/reedsolomon/c;->a:Lcom/google/zxing/common/reedsolomon/a;

    .line 50
    invoke-virtual {p1, v4}, Lcom/google/zxing/common/reedsolomon/b;->c(I)I

    .line 53
    move-result v7

    .line 54
    iget-object v8, p0, Lcom/google/zxing/common/reedsolomon/c;->a:Lcom/google/zxing/common/reedsolomon/a;

    .line 56
    invoke-virtual {v8, v5}, Lcom/google/zxing/common/reedsolomon/a;->h(I)I

    .line 59
    move-result v5

    .line 60
    invoke-virtual {v6, v7, v5}, Lcom/google/zxing/common/reedsolomon/a;->j(II)I

    .line 63
    move-result v5

    .line 64
    aput v5, v1, v3

    .line 66
    iget-object v5, p0, Lcom/google/zxing/common/reedsolomon/c;->a:Lcom/google/zxing/common/reedsolomon/a;

    .line 68
    invoke-virtual {v5}, Lcom/google/zxing/common/reedsolomon/a;->d()I

    .line 71
    move-result v5

    .line 72
    if-eqz v5, :cond_3

    .line 74
    iget-object v5, p0, Lcom/google/zxing/common/reedsolomon/c;->a:Lcom/google/zxing/common/reedsolomon/a;

    .line 76
    aget v6, v1, v3

    .line 78
    invoke-virtual {v5, v6, v4}, Lcom/google/zxing/common/reedsolomon/a;->j(II)I

    .line 81
    move-result v4

    .line 82
    aput v4, v1, v3

    .line 84
    :cond_3
    add-int/lit8 v3, v3, 0x1

    .line 86
    goto :goto_0

    .line 87
    :cond_4
    return-object v1
.end method

.method private d(Lcom/google/zxing/common/reedsolomon/b;Lcom/google/zxing/common/reedsolomon/b;I)[Lcom/google/zxing/common/reedsolomon/b;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/zxing/common/reedsolomon/ReedSolomonException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/google/zxing/common/reedsolomon/b;->f()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p2}, Lcom/google/zxing/common/reedsolomon/b;->f()I

    .line 8
    move-result v1

    .line 9
    if-ge v0, v1, :cond_0

    .line 11
    move-object v7, p2

    .line 12
    move-object p2, p1

    .line 13
    move-object p1, v7

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/google/zxing/common/reedsolomon/c;->a:Lcom/google/zxing/common/reedsolomon/a;

    .line 16
    invoke-virtual {v0}, Lcom/google/zxing/common/reedsolomon/a;->g()Lcom/google/zxing/common/reedsolomon/b;

    .line 19
    move-result-object v0

    .line 20
    iget-object v1, p0, Lcom/google/zxing/common/reedsolomon/c;->a:Lcom/google/zxing/common/reedsolomon/a;

    .line 22
    invoke-virtual {v1}, Lcom/google/zxing/common/reedsolomon/a;->e()Lcom/google/zxing/common/reedsolomon/b;

    .line 25
    move-result-object v1

    .line 26
    :goto_0
    move-object v7, p2

    .line 27
    move-object p2, p1

    .line 28
    move-object p1, v7

    .line 29
    move-object v7, v1

    .line 30
    move-object v1, v0

    .line 31
    move-object v0, v7

    .line 32
    invoke-virtual {p1}, Lcom/google/zxing/common/reedsolomon/b;->f()I

    .line 35
    move-result v2

    .line 36
    div-int/lit8 v3, p3, 0x2

    .line 38
    if-lt v2, v3, :cond_4

    .line 40
    invoke-virtual {p1}, Lcom/google/zxing/common/reedsolomon/b;->g()Z

    .line 43
    move-result v2

    .line 44
    if-nez v2, :cond_3

    .line 46
    iget-object v2, p0, Lcom/google/zxing/common/reedsolomon/c;->a:Lcom/google/zxing/common/reedsolomon/a;

    .line 48
    invoke-virtual {v2}, Lcom/google/zxing/common/reedsolomon/a;->g()Lcom/google/zxing/common/reedsolomon/b;

    .line 51
    move-result-object v2

    .line 52
    invoke-virtual {p1}, Lcom/google/zxing/common/reedsolomon/b;->f()I

    .line 55
    move-result v3

    .line 56
    invoke-virtual {p1, v3}, Lcom/google/zxing/common/reedsolomon/b;->d(I)I

    .line 59
    move-result v3

    .line 60
    iget-object v4, p0, Lcom/google/zxing/common/reedsolomon/c;->a:Lcom/google/zxing/common/reedsolomon/a;

    .line 62
    invoke-virtual {v4, v3}, Lcom/google/zxing/common/reedsolomon/a;->h(I)I

    .line 65
    move-result v3

    .line 66
    :goto_1
    invoke-virtual {p2}, Lcom/google/zxing/common/reedsolomon/b;->f()I

    .line 69
    move-result v4

    .line 70
    invoke-virtual {p1}, Lcom/google/zxing/common/reedsolomon/b;->f()I

    .line 73
    move-result v5

    .line 74
    if-lt v4, v5, :cond_1

    .line 76
    invoke-virtual {p2}, Lcom/google/zxing/common/reedsolomon/b;->g()Z

    .line 79
    move-result v4

    .line 80
    if-nez v4, :cond_1

    .line 82
    invoke-virtual {p2}, Lcom/google/zxing/common/reedsolomon/b;->f()I

    .line 85
    move-result v4

    .line 86
    invoke-virtual {p1}, Lcom/google/zxing/common/reedsolomon/b;->f()I

    .line 89
    move-result v5

    .line 90
    sub-int/2addr v4, v5

    .line 91
    iget-object v5, p0, Lcom/google/zxing/common/reedsolomon/c;->a:Lcom/google/zxing/common/reedsolomon/a;

    .line 93
    invoke-virtual {p2}, Lcom/google/zxing/common/reedsolomon/b;->f()I

    .line 96
    move-result v6

    .line 97
    invoke-virtual {p2, v6}, Lcom/google/zxing/common/reedsolomon/b;->d(I)I

    .line 100
    move-result v6

    .line 101
    invoke-virtual {v5, v6, v3}, Lcom/google/zxing/common/reedsolomon/a;->j(II)I

    .line 104
    move-result v5

    .line 105
    iget-object v6, p0, Lcom/google/zxing/common/reedsolomon/c;->a:Lcom/google/zxing/common/reedsolomon/a;

    .line 107
    invoke-virtual {v6, v4, v5}, Lcom/google/zxing/common/reedsolomon/a;->b(II)Lcom/google/zxing/common/reedsolomon/b;

    .line 110
    move-result-object v6

    .line 111
    invoke-virtual {v2, v6}, Lcom/google/zxing/common/reedsolomon/b;->a(Lcom/google/zxing/common/reedsolomon/b;)Lcom/google/zxing/common/reedsolomon/b;

    .line 114
    move-result-object v2

    .line 115
    invoke-virtual {p1, v4, v5}, Lcom/google/zxing/common/reedsolomon/b;->j(II)Lcom/google/zxing/common/reedsolomon/b;

    .line 118
    move-result-object v4

    .line 119
    invoke-virtual {p2, v4}, Lcom/google/zxing/common/reedsolomon/b;->a(Lcom/google/zxing/common/reedsolomon/b;)Lcom/google/zxing/common/reedsolomon/b;

    .line 122
    move-result-object p2

    .line 123
    goto :goto_1

    .line 124
    :cond_1
    invoke-virtual {v2, v0}, Lcom/google/zxing/common/reedsolomon/b;->i(Lcom/google/zxing/common/reedsolomon/b;)Lcom/google/zxing/common/reedsolomon/b;

    .line 127
    move-result-object v2

    .line 128
    invoke-virtual {v2, v1}, Lcom/google/zxing/common/reedsolomon/b;->a(Lcom/google/zxing/common/reedsolomon/b;)Lcom/google/zxing/common/reedsolomon/b;

    .line 131
    move-result-object v1

    .line 132
    invoke-virtual {p2}, Lcom/google/zxing/common/reedsolomon/b;->f()I

    .line 135
    move-result v2

    .line 136
    invoke-virtual {p1}, Lcom/google/zxing/common/reedsolomon/b;->f()I

    .line 139
    move-result v3

    .line 140
    if-ge v2, v3, :cond_2

    .line 142
    goto :goto_0

    .line 143
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 145
    const-string p2, "Division algorithm failed to reduce polynomial?"

    .line 147
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 150
    throw p1

    .line 151
    :cond_3
    new-instance p1, Lcom/google/zxing/common/reedsolomon/ReedSolomonException;

    .line 153
    const-string p2, "r_{i-1} was zero"

    .line 155
    invoke-direct {p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 158
    throw p1

    .line 159
    :cond_4
    const/4 p2, 0x0

    .line 160
    invoke-virtual {v0, p2}, Lcom/google/zxing/common/reedsolomon/b;->d(I)I

    .line 163
    move-result p2

    .line 164
    if-eqz p2, :cond_5

    .line 166
    iget-object p3, p0, Lcom/google/zxing/common/reedsolomon/c;->a:Lcom/google/zxing/common/reedsolomon/a;

    .line 168
    invoke-virtual {p3, p2}, Lcom/google/zxing/common/reedsolomon/a;->h(I)I

    .line 171
    move-result p2

    .line 172
    invoke-virtual {v0, p2}, Lcom/google/zxing/common/reedsolomon/b;->h(I)Lcom/google/zxing/common/reedsolomon/b;

    .line 175
    move-result-object p3

    .line 176
    invoke-virtual {p1, p2}, Lcom/google/zxing/common/reedsolomon/b;->h(I)Lcom/google/zxing/common/reedsolomon/b;

    .line 179
    move-result-object p1

    .line 180
    filled-new-array {p3, p1}, [Lcom/google/zxing/common/reedsolomon/b;

    .line 183
    move-result-object p1

    .line 184
    return-object p1

    .line 185
    :cond_5
    new-instance p1, Lcom/google/zxing/common/reedsolomon/ReedSolomonException;

    .line 187
    const-string p2, "sigmaTilde(0) was zero"

    .line 189
    invoke-direct {p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 192
    throw p1
.end method


# virtual methods
.method public a([II)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/zxing/common/reedsolomon/ReedSolomonException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/zxing/common/reedsolomon/b;

    .line 3
    iget-object v1, p0, Lcom/google/zxing/common/reedsolomon/c;->a:Lcom/google/zxing/common/reedsolomon/a;

    .line 5
    invoke-direct {v0, v1, p1}, Lcom/google/zxing/common/reedsolomon/b;-><init>(Lcom/google/zxing/common/reedsolomon/a;[I)V

    .line 8
    new-array v1, p2, [I

    .line 10
    const/4 v2, 0x1

    .line 11
    const/4 v3, 0x0

    .line 12
    move v5, v2

    .line 13
    move v4, v3

    .line 14
    :goto_0
    if-ge v4, p2, :cond_1

    .line 16
    iget-object v6, p0, Lcom/google/zxing/common/reedsolomon/c;->a:Lcom/google/zxing/common/reedsolomon/a;

    .line 18
    invoke-virtual {v6}, Lcom/google/zxing/common/reedsolomon/a;->d()I

    .line 21
    move-result v7

    .line 22
    add-int/2addr v7, v4

    .line 23
    invoke-virtual {v6, v7}, Lcom/google/zxing/common/reedsolomon/a;->c(I)I

    .line 26
    move-result v6

    .line 27
    invoke-virtual {v0, v6}, Lcom/google/zxing/common/reedsolomon/b;->c(I)I

    .line 30
    move-result v6

    .line 31
    add-int/lit8 v7, p2, -0x1

    .line 33
    sub-int/2addr v7, v4

    .line 34
    aput v6, v1, v7

    .line 36
    if-eqz v6, :cond_0

    .line 38
    move v5, v3

    .line 39
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    if-eqz v5, :cond_2

    .line 44
    goto :goto_2

    .line 45
    :cond_2
    new-instance v0, Lcom/google/zxing/common/reedsolomon/b;

    .line 47
    iget-object v4, p0, Lcom/google/zxing/common/reedsolomon/c;->a:Lcom/google/zxing/common/reedsolomon/a;

    .line 49
    invoke-direct {v0, v4, v1}, Lcom/google/zxing/common/reedsolomon/b;-><init>(Lcom/google/zxing/common/reedsolomon/a;[I)V

    .line 52
    iget-object v1, p0, Lcom/google/zxing/common/reedsolomon/c;->a:Lcom/google/zxing/common/reedsolomon/a;

    .line 54
    invoke-virtual {v1, p2, v2}, Lcom/google/zxing/common/reedsolomon/a;->b(II)Lcom/google/zxing/common/reedsolomon/b;

    .line 57
    move-result-object v1

    .line 58
    invoke-direct {p0, v1, v0, p2}, Lcom/google/zxing/common/reedsolomon/c;->d(Lcom/google/zxing/common/reedsolomon/b;Lcom/google/zxing/common/reedsolomon/b;I)[Lcom/google/zxing/common/reedsolomon/b;

    .line 61
    move-result-object p2

    .line 62
    aget-object v0, p2, v3

    .line 64
    aget-object p2, p2, v2

    .line 66
    invoke-direct {p0, v0}, Lcom/google/zxing/common/reedsolomon/c;->b(Lcom/google/zxing/common/reedsolomon/b;)[I

    .line 69
    move-result-object v0

    .line 70
    invoke-direct {p0, p2, v0}, Lcom/google/zxing/common/reedsolomon/c;->c(Lcom/google/zxing/common/reedsolomon/b;[I)[I

    .line 73
    move-result-object p2

    .line 74
    :goto_1
    array-length v1, v0

    .line 75
    if-ge v3, v1, :cond_4

    .line 77
    array-length v1, p1

    .line 78
    sub-int/2addr v1, v2

    .line 79
    iget-object v4, p0, Lcom/google/zxing/common/reedsolomon/c;->a:Lcom/google/zxing/common/reedsolomon/a;

    .line 81
    aget v5, v0, v3

    .line 83
    invoke-virtual {v4, v5}, Lcom/google/zxing/common/reedsolomon/a;->i(I)I

    .line 86
    move-result v4

    .line 87
    sub-int/2addr v1, v4

    .line 88
    if-ltz v1, :cond_3

    .line 90
    aget v4, p1, v1

    .line 92
    aget v5, p2, v3

    .line 94
    xor-int/2addr v4, v5

    .line 95
    aput v4, p1, v1

    .line 97
    add-int/lit8 v3, v3, 0x1

    .line 99
    goto :goto_1

    .line 100
    :cond_3
    new-instance p1, Lcom/google/zxing/common/reedsolomon/ReedSolomonException;

    .line 102
    const-string p2, "Bad error location"

    .line 104
    invoke-direct {p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 107
    throw p1

    .line 108
    :cond_4
    :goto_2
    return-void
.end method
