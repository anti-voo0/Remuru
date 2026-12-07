.class final synthetic Landroidx/savedstate/i;
.super Ljava/lang/Object;
.source "SavedStateReader.android.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u001a#\u0010\u0004\u001a\u00020\u0003*\u00060\u0000j\u0002`\u00012\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u0001H\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u001a\u0017\u0010\u0007\u001a\u00020\u0006*\u00060\u0000j\u0002`\u0001H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u001a5\u0010\u000f\u001a\u00020\u000e*\u00060\u0000j\u0002`\u00012\n\u0010\u000b\u001a\u00060\tj\u0002`\n2\u0010\u0010\r\u001a\u000c\u0012\u0008\u0012\u00060\u0000j\u0002`\u00010\u000cH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u0011"
    }
    d2 = {
        "Landroid/os/Bundle;",
        "Landroidx/savedstate/SavedState;",
        "other",
        "",
        "d",
        "(Landroid/os/Bundle;Landroid/os/Bundle;)Z",
        "",
        "e",
        "(Landroid/os/Bundle;)I",
        "Ljava/lang/StringBuilder;",
        "Lkotlin/text/StringBuilder;",
        "result",
        "",
        "processed",
        "",
        "f",
        "(Landroid/os/Bundle;Ljava/lang/StringBuilder;Ljava/util/List;)V",
        "savedstate_release"
    }
    k = 0x5
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
    xs = "androidx/savedstate/SavedStateReaderKt"
.end annotation


# direct methods
.method public static final synthetic a(Landroid/os/Bundle;Landroid/os/Bundle;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/savedstate/i;->d(Landroid/os/Bundle;Landroid/os/Bundle;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic b(Landroid/os/Bundle;)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/savedstate/i;->e(Landroid/os/Bundle;)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic c(Landroid/os/Bundle;Ljava/lang/StringBuilder;Ljava/util/List;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/savedstate/i;->f(Landroid/os/Bundle;Ljava/lang/StringBuilder;Ljava/util/List;)V

    .line 4
    return-void
.end method

.method private static final d(Landroid/os/Bundle;Landroid/os/Bundle;)Z
    .locals 6

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    invoke-virtual {p0}, Landroid/os/BaseBundle;->size()I

    .line 8
    move-result v1

    .line 9
    invoke-virtual {p1}, Landroid/os/BaseBundle;->size()I

    .line 12
    move-result v2

    .line 13
    const/4 v3, 0x0

    .line 14
    if-eq v1, v2, :cond_1

    .line 16
    return v3

    .line 17
    :cond_1
    invoke-virtual {p0}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 20
    move-result-object v1

    .line 21
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 24
    move-result-object v1

    .line 25
    :cond_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_f

    .line 31
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    move-result-object v2

    .line 35
    check-cast v2, Ljava/lang/String;

    .line 37
    invoke-virtual {p0, v2}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 40
    move-result-object v4

    .line 41
    invoke-virtual {p1, v2}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 44
    move-result-object v2

    .line 45
    if-eq v4, v2, :cond_2

    .line 47
    invoke-static {v4, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 50
    move-result v5

    .line 51
    if-nez v5, :cond_2

    .line 53
    if-eqz v4, :cond_e

    .line 55
    if-nez v2, :cond_3

    .line 57
    goto/16 :goto_0

    .line 59
    :cond_3
    instance-of v5, v4, Landroid/os/Bundle;

    .line 61
    if-eqz v5, :cond_4

    .line 63
    instance-of v5, v2, Landroid/os/Bundle;

    .line 65
    if-eqz v5, :cond_4

    .line 67
    check-cast v4, Landroid/os/Bundle;

    .line 69
    check-cast v2, Landroid/os/Bundle;

    .line 71
    invoke-static {v4, v2}, Landroidx/savedstate/i;->d(Landroid/os/Bundle;Landroid/os/Bundle;)Z

    .line 74
    move-result v2

    .line 75
    if-nez v2, :cond_2

    .line 77
    return v3

    .line 78
    :cond_4
    instance-of v5, v4, [Ljava/lang/Object;

    .line 80
    if-eqz v5, :cond_5

    .line 82
    instance-of v5, v2, [Ljava/lang/Object;

    .line 84
    if-eqz v5, :cond_5

    .line 86
    check-cast v4, [Ljava/lang/Object;

    .line 88
    check-cast v2, [Ljava/lang/Object;

    .line 90
    invoke-static {v4, v2}, Lkotlin/collections/ArraysKt;->g([Ljava/lang/Object;[Ljava/lang/Object;)Z

    .line 93
    move-result v2

    .line 94
    if-nez v2, :cond_2

    .line 96
    return v3

    .line 97
    :cond_5
    instance-of v5, v4, [B

    .line 99
    if-eqz v5, :cond_6

    .line 101
    instance-of v5, v2, [B

    .line 103
    if-eqz v5, :cond_6

    .line 105
    check-cast v4, [B

    .line 107
    check-cast v2, [B

    .line 109
    invoke-static {v4, v2}, Ljava/util/Arrays;->equals([B[B)Z

    .line 112
    move-result v2

    .line 113
    if-nez v2, :cond_2

    .line 115
    return v3

    .line 116
    :cond_6
    instance-of v5, v4, [S

    .line 118
    if-eqz v5, :cond_7

    .line 120
    instance-of v5, v2, [S

    .line 122
    if-eqz v5, :cond_7

    .line 124
    check-cast v4, [S

    .line 126
    check-cast v2, [S

    .line 128
    invoke-static {v4, v2}, Ljava/util/Arrays;->equals([S[S)Z

    .line 131
    move-result v2

    .line 132
    if-nez v2, :cond_2

    .line 134
    return v3

    .line 135
    :cond_7
    instance-of v5, v4, [I

    .line 137
    if-eqz v5, :cond_8

    .line 139
    instance-of v5, v2, [I

    .line 141
    if-eqz v5, :cond_8

    .line 143
    check-cast v4, [I

    .line 145
    check-cast v2, [I

    .line 147
    invoke-static {v4, v2}, Ljava/util/Arrays;->equals([I[I)Z

    .line 150
    move-result v2

    .line 151
    if-nez v2, :cond_2

    .line 153
    return v3

    .line 154
    :cond_8
    instance-of v5, v4, [J

    .line 156
    if-eqz v5, :cond_9

    .line 158
    instance-of v5, v2, [J

    .line 160
    if-eqz v5, :cond_9

    .line 162
    check-cast v4, [J

    .line 164
    check-cast v2, [J

    .line 166
    invoke-static {v4, v2}, Ljava/util/Arrays;->equals([J[J)Z

    .line 169
    move-result v2

    .line 170
    if-nez v2, :cond_2

    .line 172
    return v3

    .line 173
    :cond_9
    instance-of v5, v4, [F

    .line 175
    if-eqz v5, :cond_a

    .line 177
    instance-of v5, v2, [F

    .line 179
    if-eqz v5, :cond_a

    .line 181
    check-cast v4, [F

    .line 183
    check-cast v2, [F

    .line 185
    invoke-static {v4, v2}, Ljava/util/Arrays;->equals([F[F)Z

    .line 188
    move-result v2

    .line 189
    if-nez v2, :cond_2

    .line 191
    return v3

    .line 192
    :cond_a
    instance-of v5, v4, [D

    .line 194
    if-eqz v5, :cond_b

    .line 196
    instance-of v5, v2, [D

    .line 198
    if-eqz v5, :cond_b

    .line 200
    check-cast v4, [D

    .line 202
    check-cast v2, [D

    .line 204
    invoke-static {v4, v2}, Ljava/util/Arrays;->equals([D[D)Z

    .line 207
    move-result v2

    .line 208
    if-nez v2, :cond_2

    .line 210
    return v3

    .line 211
    :cond_b
    instance-of v5, v4, [C

    .line 213
    if-eqz v5, :cond_c

    .line 215
    instance-of v5, v2, [C

    .line 217
    if-eqz v5, :cond_c

    .line 219
    check-cast v4, [C

    .line 221
    check-cast v2, [C

    .line 223
    invoke-static {v4, v2}, Ljava/util/Arrays;->equals([C[C)Z

    .line 226
    move-result v2

    .line 227
    if-nez v2, :cond_2

    .line 229
    return v3

    .line 230
    :cond_c
    instance-of v5, v4, [Z

    .line 232
    if-eqz v5, :cond_d

    .line 234
    instance-of v5, v2, [Z

    .line 236
    if-eqz v5, :cond_d

    .line 238
    check-cast v4, [Z

    .line 240
    check-cast v2, [Z

    .line 242
    invoke-static {v4, v2}, Ljava/util/Arrays;->equals([Z[Z)Z

    .line 245
    move-result v2

    .line 246
    if-nez v2, :cond_2

    .line 248
    return v3

    .line 249
    :cond_d
    invoke-virtual {v4, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 252
    move-result v2

    .line 253
    if-nez v2, :cond_2

    .line 255
    :cond_e
    :goto_0
    return v3

    .line 256
    :cond_f
    return v0
.end method

.method private static final e(Landroid/os/Bundle;)I
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x1

    .line 10
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_b

    .line 16
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    move-result-object v2

    .line 20
    check-cast v2, Ljava/lang/String;

    .line 22
    invoke-virtual {p0, v2}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 25
    move-result-object v2

    .line 26
    instance-of v3, v2, Landroid/os/Bundle;

    .line 28
    if-eqz v3, :cond_0

    .line 30
    check-cast v2, Landroid/os/Bundle;

    .line 32
    invoke-static {v2}, Landroidx/savedstate/i;->e(Landroid/os/Bundle;)I

    .line 35
    move-result v2

    .line 36
    goto/16 :goto_1

    .line 38
    :cond_0
    instance-of v3, v2, [Ljava/lang/Object;

    .line 40
    if-eqz v3, :cond_1

    .line 42
    check-cast v2, [Ljava/lang/Object;

    .line 44
    invoke-static {v2}, Ljava/util/Arrays;->deepHashCode([Ljava/lang/Object;)I

    .line 47
    move-result v2

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    instance-of v3, v2, [B

    .line 51
    if-eqz v3, :cond_2

    .line 53
    check-cast v2, [B

    .line 55
    invoke-static {v2}, Ljava/util/Arrays;->hashCode([B)I

    .line 58
    move-result v2

    .line 59
    goto :goto_1

    .line 60
    :cond_2
    instance-of v3, v2, [S

    .line 62
    if-eqz v3, :cond_3

    .line 64
    check-cast v2, [S

    .line 66
    invoke-static {v2}, Ljava/util/Arrays;->hashCode([S)I

    .line 69
    move-result v2

    .line 70
    goto :goto_1

    .line 71
    :cond_3
    instance-of v3, v2, [I

    .line 73
    if-eqz v3, :cond_4

    .line 75
    check-cast v2, [I

    .line 77
    invoke-static {v2}, Ljava/util/Arrays;->hashCode([I)I

    .line 80
    move-result v2

    .line 81
    goto :goto_1

    .line 82
    :cond_4
    instance-of v3, v2, [J

    .line 84
    if-eqz v3, :cond_5

    .line 86
    check-cast v2, [J

    .line 88
    invoke-static {v2}, Ljava/util/Arrays;->hashCode([J)I

    .line 91
    move-result v2

    .line 92
    goto :goto_1

    .line 93
    :cond_5
    instance-of v3, v2, [F

    .line 95
    if-eqz v3, :cond_6

    .line 97
    check-cast v2, [F

    .line 99
    invoke-static {v2}, Ljava/util/Arrays;->hashCode([F)I

    .line 102
    move-result v2

    .line 103
    goto :goto_1

    .line 104
    :cond_6
    instance-of v3, v2, [D

    .line 106
    if-eqz v3, :cond_7

    .line 108
    check-cast v2, [D

    .line 110
    invoke-static {v2}, Ljava/util/Arrays;->hashCode([D)I

    .line 113
    move-result v2

    .line 114
    goto :goto_1

    .line 115
    :cond_7
    instance-of v3, v2, [C

    .line 117
    if-eqz v3, :cond_8

    .line 119
    check-cast v2, [C

    .line 121
    invoke-static {v2}, Ljava/util/Arrays;->hashCode([C)I

    .line 124
    move-result v2

    .line 125
    goto :goto_1

    .line 126
    :cond_8
    instance-of v3, v2, [Z

    .line 128
    if-eqz v3, :cond_9

    .line 130
    check-cast v2, [Z

    .line 132
    invoke-static {v2}, Ljava/util/Arrays;->hashCode([Z)I

    .line 135
    move-result v2

    .line 136
    goto :goto_1

    .line 137
    :cond_9
    if-eqz v2, :cond_a

    .line 139
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 142
    move-result v2

    .line 143
    goto :goto_1

    .line 144
    :cond_a
    const/4 v2, 0x0

    .line 145
    :goto_1
    mul-int/lit8 v1, v1, 0x1f

    .line 147
    add-int/2addr v1, v2

    .line 148
    goto/16 :goto_0

    .line 150
    :cond_b
    return v1
.end method

.method private static final f(Landroid/os/Bundle;Ljava/lang/StringBuilder;Ljava/util/List;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/os/Bundle;",
            "Ljava/lang/StringBuilder;",
            "Ljava/util/List<",
            "Landroid/os/Bundle;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p2, p0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const-string p0, "[...]"

    .line 9
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    return-void

    .line 13
    :cond_0
    move-object v0, p2

    .line 14
    check-cast v0, Ljava/util/Collection;

    .line 16
    invoke-interface {v0, p0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 19
    const/16 v0, 0x5b

    .line 21
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 24
    invoke-virtual {p0}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Ljava/lang/Iterable;

    .line 30
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 33
    move-result-object v0

    .line 34
    const/4 v1, 0x0

    .line 35
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 38
    move-result v2

    .line 39
    if-eqz v2, :cond_d

    .line 41
    add-int/lit8 v2, v1, 0x1

    .line 43
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 46
    move-result-object v3

    .line 47
    check-cast v3, Ljava/lang/String;

    .line 49
    if-eqz v1, :cond_1

    .line 51
    const-string v1, ", "

    .line 53
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    :cond_1
    new-instance v1, Ljava/lang/StringBuilder;

    .line 58
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 61
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    const/16 v4, 0x3d

    .line 66
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 69
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 72
    move-result-object v1

    .line 73
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    invoke-virtual {p0, v3}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 79
    move-result-object v1

    .line 80
    if-nez v1, :cond_2

    .line 82
    const-string v1, "null"

    .line 84
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    goto/16 :goto_1

    .line 89
    :cond_2
    instance-of v3, v1, Landroid/os/Bundle;

    .line 91
    if-eqz v3, :cond_3

    .line 93
    check-cast v1, Landroid/os/Bundle;

    .line 95
    invoke-static {v1, p1, p2}, Landroidx/savedstate/i;->f(Landroid/os/Bundle;Ljava/lang/StringBuilder;Ljava/util/List;)V

    .line 98
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 100
    goto/16 :goto_1

    .line 102
    :cond_3
    instance-of v3, v1, [Ljava/lang/Object;

    .line 104
    if-eqz v3, :cond_4

    .line 106
    check-cast v1, [Ljava/lang/Object;

    .line 108
    invoke-static {v1}, Lkotlin/collections/ArraysKt;->h([Ljava/lang/Object;)Ljava/lang/String;

    .line 111
    move-result-object v1

    .line 112
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    goto/16 :goto_1

    .line 117
    :cond_4
    instance-of v3, v1, [B

    .line 119
    const-string v4, "toString(...)"

    .line 121
    if-eqz v3, :cond_5

    .line 123
    check-cast v1, [B

    .line 125
    invoke-static {v1}, Ljava/util/Arrays;->toString([B)Ljava/lang/String;

    .line 128
    move-result-object v1

    .line 129
    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 132
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    goto/16 :goto_1

    .line 137
    :cond_5
    instance-of v3, v1, [S

    .line 139
    if-eqz v3, :cond_6

    .line 141
    check-cast v1, [S

    .line 143
    invoke-static {v1}, Ljava/util/Arrays;->toString([S)Ljava/lang/String;

    .line 146
    move-result-object v1

    .line 147
    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 150
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 153
    goto/16 :goto_1

    .line 155
    :cond_6
    instance-of v3, v1, [I

    .line 157
    if-eqz v3, :cond_7

    .line 159
    check-cast v1, [I

    .line 161
    invoke-static {v1}, Ljava/util/Arrays;->toString([I)Ljava/lang/String;

    .line 164
    move-result-object v1

    .line 165
    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 168
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 171
    goto :goto_1

    .line 172
    :cond_7
    instance-of v3, v1, [J

    .line 174
    if-eqz v3, :cond_8

    .line 176
    check-cast v1, [J

    .line 178
    invoke-static {v1}, Ljava/util/Arrays;->toString([J)Ljava/lang/String;

    .line 181
    move-result-object v1

    .line 182
    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 185
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 188
    goto :goto_1

    .line 189
    :cond_8
    instance-of v3, v1, [F

    .line 191
    if-eqz v3, :cond_9

    .line 193
    check-cast v1, [F

    .line 195
    invoke-static {v1}, Ljava/util/Arrays;->toString([F)Ljava/lang/String;

    .line 198
    move-result-object v1

    .line 199
    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 202
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 205
    goto :goto_1

    .line 206
    :cond_9
    instance-of v3, v1, [D

    .line 208
    if-eqz v3, :cond_a

    .line 210
    check-cast v1, [D

    .line 212
    invoke-static {v1}, Ljava/util/Arrays;->toString([D)Ljava/lang/String;

    .line 215
    move-result-object v1

    .line 216
    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 219
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 222
    goto :goto_1

    .line 223
    :cond_a
    instance-of v3, v1, [C

    .line 225
    if-eqz v3, :cond_b

    .line 227
    check-cast v1, [C

    .line 229
    invoke-static {v1}, Ljava/util/Arrays;->toString([C)Ljava/lang/String;

    .line 232
    move-result-object v1

    .line 233
    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 236
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 239
    goto :goto_1

    .line 240
    :cond_b
    instance-of v3, v1, [Z

    .line 242
    if-eqz v3, :cond_c

    .line 244
    check-cast v1, [Z

    .line 246
    invoke-static {v1}, Ljava/util/Arrays;->toString([Z)Ljava/lang/String;

    .line 249
    move-result-object v1

    .line 250
    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 253
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 256
    goto :goto_1

    .line 257
    :cond_c
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 260
    move-result-object v1

    .line 261
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 264
    :goto_1
    move v1, v2

    .line 265
    goto/16 :goto_0

    .line 267
    :cond_d
    const/16 p0, 0x5d

    .line 269
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 272
    invoke-static {p2}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 275
    move-result p0

    .line 276
    invoke-interface {p2, p0}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 279
    return-void
.end method
