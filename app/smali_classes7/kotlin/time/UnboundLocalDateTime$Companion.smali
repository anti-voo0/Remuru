.class public final Lkotlin/time/UnboundLocalDateTime$Companion;
.super Ljava/lang/Object;
.source "Instant.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lkotlin/time/UnboundLocalDateTime;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Lkotlin/time/UnboundLocalDateTime$Companion;",
        "",
        "<init>",
        "()V",
        "Lkotlin/time/Instant;",
        "instant",
        "Lkotlin/time/UnboundLocalDateTime;",
        "a",
        "(Lkotlin/time/Instant;)Lkotlin/time/UnboundLocalDateTime;",
        "kotlin-stdlib"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lkotlin/time/UnboundLocalDateTime$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lkotlin/time/Instant;)Lkotlin/time/UnboundLocalDateTime;
    .locals 24
    .param p1    # Lkotlin/time/Instant;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "instant"

    .line 3
    move-object/from16 v1, p1

    .line 5
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    invoke-virtual {v1}, Lkotlin/time/Instant;->d()J

    .line 11
    move-result-wide v2

    .line 12
    const-wide/32 v4, 0x15180

    .line 15
    div-long v6, v2, v4

    .line 17
    xor-long v8, v2, v4

    .line 19
    const-wide/16 v10, 0x0

    .line 21
    cmp-long v0, v8, v10

    .line 23
    const-wide/16 v8, -0x1

    .line 25
    if-gez v0, :cond_0

    .line 27
    mul-long v12, v6, v4

    .line 29
    cmp-long v0, v12, v2

    .line 31
    if-eqz v0, :cond_0

    .line 33
    add-long/2addr v6, v8

    .line 34
    :cond_0
    rem-long/2addr v2, v4

    .line 35
    xor-long v12, v2, v4

    .line 37
    neg-long v14, v2

    .line 38
    or-long/2addr v14, v2

    .line 39
    and-long/2addr v12, v14

    .line 40
    const/16 v0, 0x3f

    .line 42
    shr-long/2addr v12, v0

    .line 43
    and-long/2addr v4, v12

    .line 44
    add-long/2addr v2, v4

    .line 45
    long-to-int v0, v2

    .line 46
    const v2, 0xafaa8

    .line 49
    int-to-long v2, v2

    .line 50
    add-long/2addr v6, v2

    .line 51
    const/16 v2, 0x3c

    .line 53
    int-to-long v2, v2

    .line 54
    sub-long/2addr v6, v2

    .line 55
    cmp-long v2, v6, v10

    .line 57
    const/16 v3, 0x190

    .line 59
    const v4, 0x23ab1

    .line 62
    if-gez v2, :cond_1

    .line 64
    const-wide/16 v12, 0x1

    .line 66
    add-long v14, v6, v12

    .line 68
    move-wide/from16 v16, v8

    .line 70
    int-to-long v8, v4

    .line 71
    div-long/2addr v14, v8

    .line 72
    sub-long/2addr v14, v12

    .line 73
    int-to-long v12, v3

    .line 74
    mul-long/2addr v12, v14

    .line 75
    neg-long v14, v14

    .line 76
    mul-long/2addr v14, v8

    .line 77
    add-long/2addr v6, v14

    .line 78
    goto :goto_0

    .line 79
    :cond_1
    move-wide/from16 v16, v8

    .line 81
    move-wide v12, v10

    .line 82
    :goto_0
    int-to-long v2, v3

    .line 83
    mul-long v8, v2, v6

    .line 85
    const/16 v5, 0x24f

    .line 87
    int-to-long v14, v5

    .line 88
    add-long/2addr v8, v14

    .line 89
    int-to-long v4, v4

    .line 90
    div-long/2addr v8, v4

    .line 91
    const/16 v4, 0x16d

    .line 93
    int-to-long v4, v4

    .line 94
    mul-long v14, v4, v8

    .line 96
    move-wide/from16 v18, v10

    .line 98
    const/4 v10, 0x4

    .line 99
    int-to-long v10, v10

    .line 100
    div-long v20, v8, v10

    .line 102
    add-long v20, v20, v14

    .line 104
    const/16 v14, 0x64

    .line 106
    int-to-long v14, v14

    .line 107
    div-long v22, v8, v14

    .line 109
    sub-long v20, v20, v22

    .line 111
    div-long v22, v8, v2

    .line 113
    add-long v22, v22, v20

    .line 115
    sub-long v20, v6, v22

    .line 117
    cmp-long v18, v20, v18

    .line 119
    if-gez v18, :cond_2

    .line 121
    add-long v8, v8, v16

    .line 123
    mul-long/2addr v4, v8

    .line 124
    div-long v10, v8, v10

    .line 126
    add-long/2addr v10, v4

    .line 127
    div-long v4, v8, v14

    .line 129
    sub-long/2addr v10, v4

    .line 130
    div-long v2, v8, v2

    .line 132
    add-long/2addr v2, v10

    .line 133
    sub-long v20, v6, v2

    .line 135
    :cond_2
    move-wide/from16 v2, v20

    .line 137
    add-long/2addr v8, v12

    .line 138
    long-to-int v2, v2

    .line 139
    mul-int/lit8 v3, v2, 0x5

    .line 141
    add-int/lit8 v3, v3, 0x2

    .line 143
    div-int/lit16 v3, v3, 0x99

    .line 145
    add-int/lit8 v4, v3, 0x2

    .line 147
    rem-int/lit8 v4, v4, 0xc

    .line 149
    add-int/lit8 v12, v4, 0x1

    .line 151
    mul-int/lit16 v4, v3, 0x132

    .line 153
    add-int/lit8 v4, v4, 0x5

    .line 155
    div-int/lit8 v4, v4, 0xa

    .line 157
    sub-int/2addr v2, v4

    .line 158
    add-int/lit8 v13, v2, 0x1

    .line 160
    div-int/lit8 v3, v3, 0xa

    .line 162
    int-to-long v2, v3

    .line 163
    add-long/2addr v8, v2

    .line 164
    long-to-int v11, v8

    .line 165
    div-int/lit16 v14, v0, 0xe10

    .line 167
    mul-int/lit16 v2, v14, 0xe10

    .line 169
    sub-int/2addr v0, v2

    .line 170
    div-int/lit8 v15, v0, 0x3c

    .line 172
    mul-int/lit8 v2, v15, 0x3c

    .line 174
    sub-int v16, v0, v2

    .line 176
    new-instance v10, Lkotlin/time/UnboundLocalDateTime;

    .line 178
    invoke-virtual {v1}, Lkotlin/time/Instant;->e()I

    .line 181
    move-result v17

    .line 182
    invoke-direct/range {v10 .. v17}, Lkotlin/time/UnboundLocalDateTime;-><init>(IIIIIII)V

    .line 185
    return-object v10
.end method
