.class final Lcom/google/firebase/crashlytics/internal/model/i;
.super Lcom/google/firebase/crashlytics/internal/model/g0$f;
.source "AutoValue_CrashlyticsReport_Session.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/firebase/crashlytics/internal/model/i$b;
    }
.end annotation


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:Ljava/lang/String;

.field private final c:Ljava/lang/String;

.field private final d:J

.field private final e:Ljava/lang/Long;

.field private final f:Z

.field private final g:Lcom/google/firebase/crashlytics/internal/model/g0$f$a;

.field private final h:Lcom/google/firebase/crashlytics/internal/model/g0$f$f;

.field private final i:Lcom/google/firebase/crashlytics/internal/model/g0$f$e;

.field private final j:Lcom/google/firebase/crashlytics/internal/model/g0$f$c;

.field private final k:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/google/firebase/crashlytics/internal/model/g0$f$d;",
            ">;"
        }
    .end annotation
.end field

.field private final l:I


# direct methods
.method private constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;ZLcom/google/firebase/crashlytics/internal/model/g0$f$a;Lcom/google/firebase/crashlytics/internal/model/g0$f$f;Lcom/google/firebase/crashlytics/internal/model/g0$f$e;Lcom/google/firebase/crashlytics/internal/model/g0$f$c;Ljava/util/List;I)V
    .locals 0
    .param p3    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p6    # Ljava/lang/Long;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p9    # Lcom/google/firebase/crashlytics/internal/model/g0$f$f;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p10    # Lcom/google/firebase/crashlytics/internal/model/g0$f$e;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p11    # Lcom/google/firebase/crashlytics/internal/model/g0$f$c;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p12    # Ljava/util/List;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "J",
            "Ljava/lang/Long;",
            "Z",
            "Lcom/google/firebase/crashlytics/internal/model/g0$f$a;",
            "Lcom/google/firebase/crashlytics/internal/model/g0$f$f;",
            "Lcom/google/firebase/crashlytics/internal/model/g0$f$e;",
            "Lcom/google/firebase/crashlytics/internal/model/g0$f$c;",
            "Ljava/util/List<",
            "Lcom/google/firebase/crashlytics/internal/model/g0$f$d;",
            ">;I)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Lcom/google/firebase/crashlytics/internal/model/g0$f;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/google/firebase/crashlytics/internal/model/i;->a:Ljava/lang/String;

    .line 4
    iput-object p2, p0, Lcom/google/firebase/crashlytics/internal/model/i;->b:Ljava/lang/String;

    .line 5
    iput-object p3, p0, Lcom/google/firebase/crashlytics/internal/model/i;->c:Ljava/lang/String;

    .line 6
    iput-wide p4, p0, Lcom/google/firebase/crashlytics/internal/model/i;->d:J

    .line 7
    iput-object p6, p0, Lcom/google/firebase/crashlytics/internal/model/i;->e:Ljava/lang/Long;

    .line 8
    iput-boolean p7, p0, Lcom/google/firebase/crashlytics/internal/model/i;->f:Z

    .line 9
    iput-object p8, p0, Lcom/google/firebase/crashlytics/internal/model/i;->g:Lcom/google/firebase/crashlytics/internal/model/g0$f$a;

    .line 10
    iput-object p9, p0, Lcom/google/firebase/crashlytics/internal/model/i;->h:Lcom/google/firebase/crashlytics/internal/model/g0$f$f;

    .line 11
    iput-object p10, p0, Lcom/google/firebase/crashlytics/internal/model/i;->i:Lcom/google/firebase/crashlytics/internal/model/g0$f$e;

    .line 12
    iput-object p11, p0, Lcom/google/firebase/crashlytics/internal/model/i;->j:Lcom/google/firebase/crashlytics/internal/model/g0$f$c;

    .line 13
    iput-object p12, p0, Lcom/google/firebase/crashlytics/internal/model/i;->k:Ljava/util/List;

    .line 14
    iput p13, p0, Lcom/google/firebase/crashlytics/internal/model/i;->l:I

    return-void
.end method

.method synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;ZLcom/google/firebase/crashlytics/internal/model/g0$f$a;Lcom/google/firebase/crashlytics/internal/model/g0$f$f;Lcom/google/firebase/crashlytics/internal/model/g0$f$e;Lcom/google/firebase/crashlytics/internal/model/g0$f$c;Ljava/util/List;ILcom/google/firebase/crashlytics/internal/model/i$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p13}, Lcom/google/firebase/crashlytics/internal/model/i;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;ZLcom/google/firebase/crashlytics/internal/model/g0$f$a;Lcom/google/firebase/crashlytics/internal/model/g0$f$f;Lcom/google/firebase/crashlytics/internal/model/g0$f$e;Lcom/google/firebase/crashlytics/internal/model/g0$f$c;Ljava/util/List;I)V

    return-void
.end method


# virtual methods
.method public b()Lcom/google/firebase/crashlytics/internal/model/g0$f$a;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/model/i;->g:Lcom/google/firebase/crashlytics/internal/model/g0$f$a;

    .line 3
    return-object v0
.end method

.method public c()Ljava/lang/String;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/model/i;->c:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public d()Lcom/google/firebase/crashlytics/internal/model/g0$f$c;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/model/i;->j:Lcom/google/firebase/crashlytics/internal/model/g0$f$c;

    .line 3
    return-object v0
.end method

.method public e()Ljava/lang/Long;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/model/i;->e:Ljava/lang/Long;

    .line 3
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .prologue
    .line 1
    if-ne p1, p0, :cond_0

    .line 3
    goto/16 :goto_6

    .line 5
    :cond_0
    instance-of v0, p1, Lcom/google/firebase/crashlytics/internal/model/g0$f;

    .line 7
    if-eqz v0, :cond_7

    .line 9
    check-cast p1, Lcom/google/firebase/crashlytics/internal/model/g0$f;

    .line 11
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/model/i;->a:Ljava/lang/String;

    .line 13
    invoke-virtual {p1}, Lcom/google/firebase/crashlytics/internal/model/g0$f;->g()Ljava/lang/String;

    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_7

    .line 23
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/model/i;->b:Ljava/lang/String;

    .line 25
    invoke-virtual {p1}, Lcom/google/firebase/crashlytics/internal/model/g0$f;->i()Ljava/lang/String;

    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_7

    .line 35
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/model/i;->c:Ljava/lang/String;

    .line 37
    if-nez v0, :cond_1

    .line 39
    invoke-virtual {p1}, Lcom/google/firebase/crashlytics/internal/model/g0$f;->c()Ljava/lang/String;

    .line 42
    move-result-object v0

    .line 43
    if-nez v0, :cond_7

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    invoke-virtual {p1}, Lcom/google/firebase/crashlytics/internal/model/g0$f;->c()Ljava/lang/String;

    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_7

    .line 56
    :goto_0
    iget-wide v0, p0, Lcom/google/firebase/crashlytics/internal/model/i;->d:J

    .line 58
    invoke-virtual {p1}, Lcom/google/firebase/crashlytics/internal/model/g0$f;->l()J

    .line 61
    move-result-wide v2

    .line 62
    cmp-long v0, v0, v2

    .line 64
    if-nez v0, :cond_7

    .line 66
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/model/i;->e:Ljava/lang/Long;

    .line 68
    if-nez v0, :cond_2

    .line 70
    invoke-virtual {p1}, Lcom/google/firebase/crashlytics/internal/model/g0$f;->e()Ljava/lang/Long;

    .line 73
    move-result-object v0

    .line 74
    if-nez v0, :cond_7

    .line 76
    goto :goto_1

    .line 77
    :cond_2
    invoke-virtual {p1}, Lcom/google/firebase/crashlytics/internal/model/g0$f;->e()Ljava/lang/Long;

    .line 80
    move-result-object v1

    .line 81
    invoke-virtual {v0, v1}, Ljava/lang/Long;->equals(Ljava/lang/Object;)Z

    .line 84
    move-result v0

    .line 85
    if-eqz v0, :cond_7

    .line 87
    :goto_1
    iget-boolean v0, p0, Lcom/google/firebase/crashlytics/internal/model/i;->f:Z

    .line 89
    invoke-virtual {p1}, Lcom/google/firebase/crashlytics/internal/model/g0$f;->n()Z

    .line 92
    move-result v1

    .line 93
    if-ne v0, v1, :cond_7

    .line 95
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/model/i;->g:Lcom/google/firebase/crashlytics/internal/model/g0$f$a;

    .line 97
    invoke-virtual {p1}, Lcom/google/firebase/crashlytics/internal/model/g0$f;->b()Lcom/google/firebase/crashlytics/internal/model/g0$f$a;

    .line 100
    move-result-object v1

    .line 101
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 104
    move-result v0

    .line 105
    if-eqz v0, :cond_7

    .line 107
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/model/i;->h:Lcom/google/firebase/crashlytics/internal/model/g0$f$f;

    .line 109
    if-nez v0, :cond_3

    .line 111
    invoke-virtual {p1}, Lcom/google/firebase/crashlytics/internal/model/g0$f;->m()Lcom/google/firebase/crashlytics/internal/model/g0$f$f;

    .line 114
    move-result-object v0

    .line 115
    if-nez v0, :cond_7

    .line 117
    goto :goto_2

    .line 118
    :cond_3
    invoke-virtual {p1}, Lcom/google/firebase/crashlytics/internal/model/g0$f;->m()Lcom/google/firebase/crashlytics/internal/model/g0$f$f;

    .line 121
    move-result-object v1

    .line 122
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 125
    move-result v0

    .line 126
    if-eqz v0, :cond_7

    .line 128
    :goto_2
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/model/i;->i:Lcom/google/firebase/crashlytics/internal/model/g0$f$e;

    .line 130
    if-nez v0, :cond_4

    .line 132
    invoke-virtual {p1}, Lcom/google/firebase/crashlytics/internal/model/g0$f;->k()Lcom/google/firebase/crashlytics/internal/model/g0$f$e;

    .line 135
    move-result-object v0

    .line 136
    if-nez v0, :cond_7

    .line 138
    goto :goto_3

    .line 139
    :cond_4
    invoke-virtual {p1}, Lcom/google/firebase/crashlytics/internal/model/g0$f;->k()Lcom/google/firebase/crashlytics/internal/model/g0$f$e;

    .line 142
    move-result-object v1

    .line 143
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 146
    move-result v0

    .line 147
    if-eqz v0, :cond_7

    .line 149
    :goto_3
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/model/i;->j:Lcom/google/firebase/crashlytics/internal/model/g0$f$c;

    .line 151
    if-nez v0, :cond_5

    .line 153
    invoke-virtual {p1}, Lcom/google/firebase/crashlytics/internal/model/g0$f;->d()Lcom/google/firebase/crashlytics/internal/model/g0$f$c;

    .line 156
    move-result-object v0

    .line 157
    if-nez v0, :cond_7

    .line 159
    goto :goto_4

    .line 160
    :cond_5
    invoke-virtual {p1}, Lcom/google/firebase/crashlytics/internal/model/g0$f;->d()Lcom/google/firebase/crashlytics/internal/model/g0$f$c;

    .line 163
    move-result-object v1

    .line 164
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 167
    move-result v0

    .line 168
    if-eqz v0, :cond_7

    .line 170
    :goto_4
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/model/i;->k:Ljava/util/List;

    .line 172
    if-nez v0, :cond_6

    .line 174
    invoke-virtual {p1}, Lcom/google/firebase/crashlytics/internal/model/g0$f;->f()Ljava/util/List;

    .line 177
    move-result-object v0

    .line 178
    if-nez v0, :cond_7

    .line 180
    goto :goto_5

    .line 181
    :cond_6
    invoke-virtual {p1}, Lcom/google/firebase/crashlytics/internal/model/g0$f;->f()Ljava/util/List;

    .line 184
    move-result-object v1

    .line 185
    invoke-interface {v0, v1}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    .line 188
    move-result v0

    .line 189
    if-eqz v0, :cond_7

    .line 191
    :goto_5
    iget v0, p0, Lcom/google/firebase/crashlytics/internal/model/i;->l:I

    .line 193
    invoke-virtual {p1}, Lcom/google/firebase/crashlytics/internal/model/g0$f;->h()I

    .line 196
    move-result p1

    .line 197
    if-ne v0, p1, :cond_7

    .line 199
    :goto_6
    const/4 p1, 0x1

    .line 200
    return p1

    .line 201
    :cond_7
    const/4 p1, 0x0

    .line 202
    return p1
.end method

.method public f()Ljava/util/List;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/google/firebase/crashlytics/internal/model/g0$f$d;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/model/i;->k:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public g()Ljava/lang/String;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/model/i;->a:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public h()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/firebase/crashlytics/internal/model/i;->l:I

    .line 3
    return v0
.end method

.method public hashCode()I
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/model/i;->a:Ljava/lang/String;

    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 6
    move-result v0

    .line 7
    const v1, 0xf4243

    .line 10
    xor-int/2addr v0, v1

    .line 11
    mul-int/2addr v0, v1

    .line 12
    iget-object v2, p0, Lcom/google/firebase/crashlytics/internal/model/i;->b:Ljava/lang/String;

    .line 14
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 17
    move-result v2

    .line 18
    xor-int/2addr v0, v2

    .line 19
    mul-int/2addr v0, v1

    .line 20
    iget-object v2, p0, Lcom/google/firebase/crashlytics/internal/model/i;->c:Ljava/lang/String;

    .line 22
    const/4 v3, 0x0

    .line 23
    if-nez v2, :cond_0

    .line 25
    move v2, v3

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 30
    move-result v2

    .line 31
    :goto_0
    xor-int/2addr v0, v2

    .line 32
    mul-int/2addr v0, v1

    .line 33
    iget-wide v4, p0, Lcom/google/firebase/crashlytics/internal/model/i;->d:J

    .line 35
    const/16 v2, 0x20

    .line 37
    ushr-long v6, v4, v2

    .line 39
    xor-long/2addr v4, v6

    .line 40
    long-to-int v2, v4

    .line 41
    xor-int/2addr v0, v2

    .line 42
    mul-int/2addr v0, v1

    .line 43
    iget-object v2, p0, Lcom/google/firebase/crashlytics/internal/model/i;->e:Ljava/lang/Long;

    .line 45
    if-nez v2, :cond_1

    .line 47
    move v2, v3

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    invoke-virtual {v2}, Ljava/lang/Long;->hashCode()I

    .line 52
    move-result v2

    .line 53
    :goto_1
    xor-int/2addr v0, v2

    .line 54
    mul-int/2addr v0, v1

    .line 55
    iget-boolean v2, p0, Lcom/google/firebase/crashlytics/internal/model/i;->f:Z

    .line 57
    if-eqz v2, :cond_2

    .line 59
    const/16 v2, 0x4cf

    .line 61
    goto :goto_2

    .line 62
    :cond_2
    const/16 v2, 0x4d5

    .line 64
    :goto_2
    xor-int/2addr v0, v2

    .line 65
    mul-int/2addr v0, v1

    .line 66
    iget-object v2, p0, Lcom/google/firebase/crashlytics/internal/model/i;->g:Lcom/google/firebase/crashlytics/internal/model/g0$f$a;

    .line 68
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 71
    move-result v2

    .line 72
    xor-int/2addr v0, v2

    .line 73
    mul-int/2addr v0, v1

    .line 74
    iget-object v2, p0, Lcom/google/firebase/crashlytics/internal/model/i;->h:Lcom/google/firebase/crashlytics/internal/model/g0$f$f;

    .line 76
    if-nez v2, :cond_3

    .line 78
    move v2, v3

    .line 79
    goto :goto_3

    .line 80
    :cond_3
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 83
    move-result v2

    .line 84
    :goto_3
    xor-int/2addr v0, v2

    .line 85
    mul-int/2addr v0, v1

    .line 86
    iget-object v2, p0, Lcom/google/firebase/crashlytics/internal/model/i;->i:Lcom/google/firebase/crashlytics/internal/model/g0$f$e;

    .line 88
    if-nez v2, :cond_4

    .line 90
    move v2, v3

    .line 91
    goto :goto_4

    .line 92
    :cond_4
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 95
    move-result v2

    .line 96
    :goto_4
    xor-int/2addr v0, v2

    .line 97
    mul-int/2addr v0, v1

    .line 98
    iget-object v2, p0, Lcom/google/firebase/crashlytics/internal/model/i;->j:Lcom/google/firebase/crashlytics/internal/model/g0$f$c;

    .line 100
    if-nez v2, :cond_5

    .line 102
    move v2, v3

    .line 103
    goto :goto_5

    .line 104
    :cond_5
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 107
    move-result v2

    .line 108
    :goto_5
    xor-int/2addr v0, v2

    .line 109
    mul-int/2addr v0, v1

    .line 110
    iget-object v2, p0, Lcom/google/firebase/crashlytics/internal/model/i;->k:Ljava/util/List;

    .line 112
    if-nez v2, :cond_6

    .line 114
    goto :goto_6

    .line 115
    :cond_6
    invoke-interface {v2}, Ljava/util/List;->hashCode()I

    .line 118
    move-result v3

    .line 119
    :goto_6
    xor-int/2addr v0, v3

    .line 120
    mul-int/2addr v0, v1

    .line 121
    iget v1, p0, Lcom/google/firebase/crashlytics/internal/model/i;->l:I

    .line 123
    xor-int/2addr v0, v1

    .line 124
    return v0
.end method

.method public i()Ljava/lang/String;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation runtime Lm6/a$b;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/model/i;->b:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public k()Lcom/google/firebase/crashlytics/internal/model/g0$f$e;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/model/i;->i:Lcom/google/firebase/crashlytics/internal/model/g0$f$e;

    .line 3
    return-object v0
.end method

.method public l()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/google/firebase/crashlytics/internal/model/i;->d:J

    .line 3
    return-wide v0
.end method

.method public m()Lcom/google/firebase/crashlytics/internal/model/g0$f$f;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/model/i;->h:Lcom/google/firebase/crashlytics/internal/model/g0$f$f;

    .line 3
    return-object v0
.end method

.method public n()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/firebase/crashlytics/internal/model/i;->f:Z

    .line 3
    return v0
.end method

.method public o()Lcom/google/firebase/crashlytics/internal/model/g0$f$b;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/google/firebase/crashlytics/internal/model/i$b;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/google/firebase/crashlytics/internal/model/i$b;-><init>(Lcom/google/firebase/crashlytics/internal/model/g0$f;Lcom/google/firebase/crashlytics/internal/model/i$a;)V

    .line 7
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "Session{generator="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Lcom/google/firebase/crashlytics/internal/model/i;->a:Ljava/lang/String;

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, ", identifier="

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    iget-object v1, p0, Lcom/google/firebase/crashlytics/internal/model/i;->b:Ljava/lang/String;

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    const-string v1, ", appQualitySessionId="

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    iget-object v1, p0, Lcom/google/firebase/crashlytics/internal/model/i;->c:Ljava/lang/String;

    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    const-string v1, ", startedAt="

    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    iget-wide v1, p0, Lcom/google/firebase/crashlytics/internal/model/i;->d:J

    .line 40
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 43
    const-string v1, ", endedAt="

    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    iget-object v1, p0, Lcom/google/firebase/crashlytics/internal/model/i;->e:Ljava/lang/Long;

    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 53
    const-string v1, ", crashed="

    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    iget-boolean v1, p0, Lcom/google/firebase/crashlytics/internal/model/i;->f:Z

    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 63
    const-string v1, ", app="

    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    iget-object v1, p0, Lcom/google/firebase/crashlytics/internal/model/i;->g:Lcom/google/firebase/crashlytics/internal/model/g0$f$a;

    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 73
    const-string v1, ", user="

    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    iget-object v1, p0, Lcom/google/firebase/crashlytics/internal/model/i;->h:Lcom/google/firebase/crashlytics/internal/model/g0$f$f;

    .line 80
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 83
    const-string v1, ", os="

    .line 85
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    iget-object v1, p0, Lcom/google/firebase/crashlytics/internal/model/i;->i:Lcom/google/firebase/crashlytics/internal/model/g0$f$e;

    .line 90
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 93
    const-string v1, ", device="

    .line 95
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    iget-object v1, p0, Lcom/google/firebase/crashlytics/internal/model/i;->j:Lcom/google/firebase/crashlytics/internal/model/g0$f$c;

    .line 100
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 103
    const-string v1, ", events="

    .line 105
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    iget-object v1, p0, Lcom/google/firebase/crashlytics/internal/model/i;->k:Ljava/util/List;

    .line 110
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 113
    const-string v1, ", generatorType="

    .line 115
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    iget v1, p0, Lcom/google/firebase/crashlytics/internal/model/i;->l:I

    .line 120
    const-string v2, "}"

    .line 122
    invoke-static {v0, v1, v2}, Landroid/support/v4/media/b;->a(Ljava/lang/StringBuilder;ILjava/lang/String;)Ljava/lang/String;

    .line 125
    move-result-object v0

    .line 126
    return-object v0
.end method
