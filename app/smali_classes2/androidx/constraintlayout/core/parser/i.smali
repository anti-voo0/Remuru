.class public Landroidx/constraintlayout/core/parser/i;
.super Ljava/lang/Object;
.source "CLParser.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/constraintlayout/core/parser/i$a;
    }
.end annotation


# static fields
.field static d:Z


# instance fields
.field private a:Ljava/lang/String;

.field private b:Z

.field private c:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Landroidx/constraintlayout/core/parser/i;->b:Z

    .line 7
    iput-object p1, p0, Landroidx/constraintlayout/core/parser/i;->a:Ljava/lang/String;

    .line 9
    return-void
.end method

.method private a(Landroidx/constraintlayout/core/parser/e;ILandroidx/constraintlayout/core/parser/i$a;Z[C)Landroidx/constraintlayout/core/parser/e;
    .locals 3

    .prologue
    .line 1
    sget-boolean v0, Landroidx/constraintlayout/core/parser/i;->d:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 9
    const-string v2, "CREATE "

    .line 11
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 14
    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 17
    const-string v2, " at "

    .line 19
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    aget-char v2, p5, p2

    .line 24
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 27
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 34
    :cond_0
    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    .line 37
    move-result p3

    .line 38
    const/4 v0, 0x0

    .line 39
    packed-switch p3, :pswitch_data_0

    .line 42
    move-object p3, v0

    .line 43
    goto :goto_1

    .line 44
    :pswitch_0
    new-instance p3, Landroidx/constraintlayout/core/parser/k;

    .line 46
    invoke-direct {p3, p5}, Landroidx/constraintlayout/core/parser/k;-><init>([C)V

    .line 49
    goto :goto_1

    .line 50
    :pswitch_1
    invoke-static {p5}, Landroidx/constraintlayout/core/parser/f;->S([C)Landroidx/constraintlayout/core/parser/e;

    .line 53
    move-result-object p3

    .line 54
    goto :goto_1

    .line 55
    :pswitch_2
    new-instance p3, Landroidx/constraintlayout/core/parser/j;

    .line 57
    invoke-direct {p3, p5}, Landroidx/constraintlayout/core/parser/e;-><init>([C)V

    .line 60
    goto :goto_1

    .line 61
    :pswitch_3
    new-instance p3, Landroidx/constraintlayout/core/parser/g;

    .line 63
    invoke-direct {p3, p5}, Landroidx/constraintlayout/core/parser/g;-><init>([C)V

    .line 66
    goto :goto_1

    .line 67
    :pswitch_4
    new-instance p3, Landroidx/constraintlayout/core/parser/a;

    .line 69
    invoke-direct {p3, p5}, Landroidx/constraintlayout/core/parser/c;-><init>([C)V

    .line 72
    :goto_0
    add-int/lit8 p2, p2, 0x1

    .line 74
    goto :goto_1

    .line 75
    :pswitch_5
    new-instance p3, Landroidx/constraintlayout/core/parser/h;

    .line 77
    invoke-direct {p3, p5}, Landroidx/constraintlayout/core/parser/c;-><init>([C)V

    .line 80
    goto :goto_0

    .line 81
    :goto_1
    if-nez p3, :cond_1

    .line 83
    return-object v0

    .line 84
    :cond_1
    iget p5, p0, Landroidx/constraintlayout/core/parser/i;->c:I

    .line 86
    invoke-virtual {p3, p5}, Landroidx/constraintlayout/core/parser/e;->G(I)V

    .line 89
    if-eqz p4, :cond_2

    .line 91
    int-to-long p4, p2

    .line 92
    invoke-virtual {p3, p4, p5}, Landroidx/constraintlayout/core/parser/e;->J(J)V

    .line 95
    :cond_2
    instance-of p2, p1, Landroidx/constraintlayout/core/parser/c;

    .line 97
    if-eqz p2, :cond_3

    .line 99
    check-cast p1, Landroidx/constraintlayout/core/parser/c;

    .line 101
    invoke-virtual {p3, p1}, Landroidx/constraintlayout/core/parser/e;->B(Landroidx/constraintlayout/core/parser/c;)V

    .line 104
    :cond_3
    return-object p3

    .line 39
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private b(ICLandroidx/constraintlayout/core/parser/e;[C)Landroidx/constraintlayout/core/parser/e;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/constraintlayout/core/parser/CLParsingException;
        }
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x9

    .line 3
    if-eq p2, v0, :cond_2

    .line 5
    const/16 v0, 0xa

    .line 7
    if-eq p2, v0, :cond_2

    .line 9
    const/16 v0, 0xd

    .line 11
    if-eq p2, v0, :cond_2

    .line 13
    const/16 v0, 0x20

    .line 15
    if-eq p2, v0, :cond_2

    .line 17
    const/16 v0, 0x22

    .line 19
    if-eq p2, v0, :cond_6

    .line 21
    const/16 v0, 0x27

    .line 23
    if-eq p2, v0, :cond_6

    .line 25
    const/16 v0, 0x5b

    .line 27
    if-eq p2, v0, :cond_5

    .line 29
    const/16 v0, 0x5d

    .line 31
    if-eq p2, v0, :cond_3

    .line 33
    const/16 v0, 0x7b

    .line 35
    if-eq p2, v0, :cond_4

    .line 37
    const/16 v0, 0x7d

    .line 39
    if-eq p2, v0, :cond_3

    .line 41
    packed-switch p2, :pswitch_data_0

    .line 44
    instance-of v0, p3, Landroidx/constraintlayout/core/parser/c;

    .line 46
    if-eqz v0, :cond_1

    .line 48
    instance-of v0, p3, Landroidx/constraintlayout/core/parser/h;

    .line 50
    if-nez v0, :cond_1

    .line 52
    sget-object v4, Landroidx/constraintlayout/core/parser/i$a;->TOKEN:Landroidx/constraintlayout/core/parser/i$a;

    .line 54
    const/4 v5, 0x1

    .line 55
    move-object v1, p0

    .line 56
    move v3, p1

    .line 57
    move-object v2, p3

    .line 58
    move-object v6, p4

    .line 59
    invoke-direct/range {v1 .. v6}, Landroidx/constraintlayout/core/parser/i;->a(Landroidx/constraintlayout/core/parser/e;ILandroidx/constraintlayout/core/parser/i$a;Z[C)Landroidx/constraintlayout/core/parser/e;

    .line 62
    move-result-object p1

    .line 63
    move-object v0, v1

    .line 64
    move v2, v3

    .line 65
    move-object p3, p1

    .line 66
    check-cast p3, Landroidx/constraintlayout/core/parser/k;

    .line 68
    int-to-long v1, v2

    .line 69
    invoke-virtual {p3, p2, v1, v2}, Landroidx/constraintlayout/core/parser/k;->X(CJ)Z

    .line 72
    move-result p4

    .line 73
    if-eqz p4, :cond_0

    .line 75
    return-object p1

    .line 76
    :cond_0
    new-instance p1, Landroidx/constraintlayout/core/parser/CLParsingException;

    .line 78
    new-instance p4, Ljava/lang/StringBuilder;

    .line 80
    const-string v1, "incorrect token <"

    .line 82
    invoke-direct {p4, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 85
    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 88
    const-string p2, "> at line "

    .line 90
    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    iget p2, v0, Landroidx/constraintlayout/core/parser/i;->c:I

    .line 95
    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 98
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 101
    move-result-object p2

    .line 102
    invoke-direct {p1, p2, p3}, Landroidx/constraintlayout/core/parser/CLParsingException;-><init>(Ljava/lang/String;Landroidx/constraintlayout/core/parser/e;)V

    .line 105
    throw p1

    .line 106
    :cond_1
    move-object v0, p0

    .line 107
    move v2, p1

    .line 108
    move-object v1, p3

    .line 109
    move-object v5, p4

    .line 110
    sget-object v3, Landroidx/constraintlayout/core/parser/i$a;->KEY:Landroidx/constraintlayout/core/parser/i$a;

    .line 112
    const/4 v4, 0x1

    .line 113
    invoke-direct/range {v0 .. v5}, Landroidx/constraintlayout/core/parser/i;->a(Landroidx/constraintlayout/core/parser/e;ILandroidx/constraintlayout/core/parser/i$a;Z[C)Landroidx/constraintlayout/core/parser/e;

    .line 116
    move-result-object p1

    .line 117
    return-object p1

    .line 118
    :pswitch_0
    move-object v0, p0

    .line 119
    move v2, p1

    .line 120
    move-object v1, p3

    .line 121
    move-object v5, p4

    .line 122
    const/4 p1, 0x1

    .line 123
    add-int/lit8 p2, v2, 0x1

    .line 125
    array-length p3, v5

    .line 126
    if-ge p2, p3, :cond_8

    .line 128
    aget-char p2, v5, p2

    .line 130
    const/16 p3, 0x2f

    .line 132
    if-ne p2, p3, :cond_8

    .line 134
    iput-boolean p1, v0, Landroidx/constraintlayout/core/parser/i;->b:Z

    .line 136
    return-object v1

    .line 137
    :pswitch_1
    move-object v0, p0

    .line 138
    :cond_2
    move-object v1, p3

    .line 139
    goto :goto_1

    .line 140
    :pswitch_2
    move-object v0, p0

    .line 141
    move v2, p1

    .line 142
    move-object v1, p3

    .line 143
    move-object v5, p4

    .line 144
    sget-object v3, Landroidx/constraintlayout/core/parser/i$a;->NUMBER:Landroidx/constraintlayout/core/parser/i$a;

    .line 146
    const/4 v4, 0x1

    .line 147
    invoke-direct/range {v0 .. v5}, Landroidx/constraintlayout/core/parser/i;->a(Landroidx/constraintlayout/core/parser/e;ILandroidx/constraintlayout/core/parser/i$a;Z[C)Landroidx/constraintlayout/core/parser/e;

    .line 150
    move-result-object p1

    .line 151
    return-object p1

    .line 152
    :cond_3
    move v2, p1

    .line 153
    move-object v1, p3

    .line 154
    goto :goto_0

    .line 155
    :cond_4
    move v2, p1

    .line 156
    move-object v1, p3

    .line 157
    move-object v5, p4

    .line 158
    sget-object v3, Landroidx/constraintlayout/core/parser/i$a;->OBJECT:Landroidx/constraintlayout/core/parser/i$a;

    .line 160
    const/4 v4, 0x1

    .line 161
    move-object v0, p0

    .line 162
    invoke-direct/range {v0 .. v5}, Landroidx/constraintlayout/core/parser/i;->a(Landroidx/constraintlayout/core/parser/e;ILandroidx/constraintlayout/core/parser/i$a;Z[C)Landroidx/constraintlayout/core/parser/e;

    .line 165
    move-result-object p1

    .line 166
    return-object p1

    .line 167
    :goto_0
    add-int/lit8 p1, v2, -0x1

    .line 169
    int-to-long p1, p1

    .line 170
    invoke-virtual {v1, p1, p2}, Landroidx/constraintlayout/core/parser/e;->E(J)V

    .line 173
    invoke-virtual {v1}, Landroidx/constraintlayout/core/parser/e;->f()Landroidx/constraintlayout/core/parser/e;

    .line 176
    move-result-object p1

    .line 177
    int-to-long p2, v2

    .line 178
    invoke-virtual {p1, p2, p3}, Landroidx/constraintlayout/core/parser/e;->E(J)V

    .line 181
    return-object p1

    .line 182
    :cond_5
    move v2, p1

    .line 183
    move-object v1, p3

    .line 184
    move-object v5, p4

    .line 185
    sget-object v3, Landroidx/constraintlayout/core/parser/i$a;->ARRAY:Landroidx/constraintlayout/core/parser/i$a;

    .line 187
    const/4 v4, 0x1

    .line 188
    move-object v0, p0

    .line 189
    invoke-direct/range {v0 .. v5}, Landroidx/constraintlayout/core/parser/i;->a(Landroidx/constraintlayout/core/parser/e;ILandroidx/constraintlayout/core/parser/i$a;Z[C)Landroidx/constraintlayout/core/parser/e;

    .line 192
    move-result-object p1

    .line 193
    return-object p1

    .line 194
    :cond_6
    move v2, p1

    .line 195
    move-object v1, p3

    .line 196
    move-object v5, p4

    .line 197
    instance-of p1, v1, Landroidx/constraintlayout/core/parser/h;

    .line 199
    if-eqz p1, :cond_7

    .line 201
    sget-object v3, Landroidx/constraintlayout/core/parser/i$a;->KEY:Landroidx/constraintlayout/core/parser/i$a;

    .line 203
    const/4 v4, 0x1

    .line 204
    move-object v0, p0

    .line 205
    invoke-direct/range {v0 .. v5}, Landroidx/constraintlayout/core/parser/i;->a(Landroidx/constraintlayout/core/parser/e;ILandroidx/constraintlayout/core/parser/i$a;Z[C)Landroidx/constraintlayout/core/parser/e;

    .line 208
    move-result-object p1

    .line 209
    return-object p1

    .line 210
    :cond_7
    sget-object v3, Landroidx/constraintlayout/core/parser/i$a;->STRING:Landroidx/constraintlayout/core/parser/i$a;

    .line 212
    const/4 v4, 0x1

    .line 213
    move-object v0, p0

    .line 214
    invoke-direct/range {v0 .. v5}, Landroidx/constraintlayout/core/parser/i;->a(Landroidx/constraintlayout/core/parser/e;ILandroidx/constraintlayout/core/parser/i$a;Z[C)Landroidx/constraintlayout/core/parser/e;

    .line 217
    move-result-object p1

    .line 218
    return-object p1

    .line 219
    :cond_8
    :goto_1
    return-object v1

    .line 41
    nop

    :pswitch_data_0
    .packed-switch 0x2b
        :pswitch_2
        :pswitch_1
        :pswitch_2
        :pswitch_2
        :pswitch_0
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public static d(Ljava/lang/String;)Landroidx/constraintlayout/core/parser/h;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/constraintlayout/core/parser/CLParsingException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/core/parser/i;

    .line 3
    invoke-direct {v0, p0}, Landroidx/constraintlayout/core/parser/i;-><init>(Ljava/lang/String;)V

    .line 6
    invoke-virtual {v0}, Landroidx/constraintlayout/core/parser/i;->c()Landroidx/constraintlayout/core/parser/h;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method


# virtual methods
.method public c()Landroidx/constraintlayout/core/parser/h;
    .locals 17
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/constraintlayout/core/parser/CLParsingException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/constraintlayout/core/parser/i;->a:Ljava/lang/String;

    .line 5
    invoke-virtual {v1}, Ljava/lang/String;->toCharArray()[C

    .line 8
    move-result-object v1

    .line 9
    array-length v2, v1

    .line 10
    const/4 v3, 0x1

    .line 11
    iput v3, v0, Landroidx/constraintlayout/core/parser/i;->c:I

    .line 13
    const/4 v4, 0x0

    .line 14
    move v5, v4

    .line 15
    :goto_0
    const/16 v6, 0xa

    .line 17
    const/4 v7, -0x1

    .line 18
    if-ge v5, v2, :cond_2

    .line 20
    aget-char v8, v1, v5

    .line 22
    const/16 v9, 0x7b

    .line 24
    if-ne v8, v9, :cond_0

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    if-ne v8, v6, :cond_1

    .line 29
    iget v6, v0, Landroidx/constraintlayout/core/parser/i;->c:I

    .line 31
    add-int/2addr v6, v3

    .line 32
    iput v6, v0, Landroidx/constraintlayout/core/parser/i;->c:I

    .line 34
    :cond_1
    add-int/lit8 v5, v5, 0x1

    .line 36
    goto :goto_0

    .line 37
    :cond_2
    move v5, v7

    .line 38
    :goto_1
    if-eq v5, v7, :cond_1c

    .line 40
    new-instance v7, Landroidx/constraintlayout/core/parser/h;

    .line 42
    invoke-direct {v7, v1}, Landroidx/constraintlayout/core/parser/c;-><init>([C)V

    .line 45
    iget v8, v0, Landroidx/constraintlayout/core/parser/i;->c:I

    .line 47
    invoke-virtual {v7, v8}, Landroidx/constraintlayout/core/parser/e;->G(I)V

    .line 50
    int-to-long v8, v5

    .line 51
    iput-wide v8, v7, Landroidx/constraintlayout/core/parser/e;->b:J

    .line 53
    add-int/2addr v5, v3

    .line 54
    move-object v8, v7

    .line 55
    :goto_2
    if-ge v5, v2, :cond_6

    .line 57
    aget-char v9, v1, v5

    .line 59
    if-ne v9, v6, :cond_3

    .line 61
    iget v10, v0, Landroidx/constraintlayout/core/parser/i;->c:I

    .line 63
    add-int/2addr v10, v3

    .line 64
    iput v10, v0, Landroidx/constraintlayout/core/parser/i;->c:I

    .line 66
    :cond_3
    iget-boolean v10, v0, Landroidx/constraintlayout/core/parser/i;->b:Z

    .line 68
    if-eqz v10, :cond_5

    .line 70
    if-ne v9, v6, :cond_4

    .line 72
    iput-boolean v4, v0, Landroidx/constraintlayout/core/parser/i;->b:Z

    .line 74
    goto :goto_3

    .line 75
    :cond_4
    move/from16 v16, v3

    .line 77
    goto/16 :goto_7

    .line 79
    :cond_5
    :goto_3
    if-nez v8, :cond_7

    .line 81
    :cond_6
    move/from16 v16, v3

    .line 83
    goto/16 :goto_8

    .line 85
    :cond_7
    invoke-virtual {v8}, Landroidx/constraintlayout/core/parser/e;->t()Z

    .line 88
    move-result v10

    .line 89
    if-eqz v10, :cond_9

    .line 91
    invoke-direct {v0, v5, v9, v8, v1}, Landroidx/constraintlayout/core/parser/i;->b(ICLandroidx/constraintlayout/core/parser/e;[C)Landroidx/constraintlayout/core/parser/e;

    .line 94
    move-result-object v8

    .line 95
    :cond_8
    :goto_4
    move/from16 v16, v3

    .line 97
    goto/16 :goto_6

    .line 99
    :cond_9
    instance-of v10, v8, Landroidx/constraintlayout/core/parser/h;

    .line 101
    const/16 v11, 0x7d

    .line 103
    if-eqz v10, :cond_b

    .line 105
    if-ne v9, v11, :cond_a

    .line 107
    add-int/lit8 v9, v5, -0x1

    .line 109
    int-to-long v9, v9

    .line 110
    invoke-virtual {v8, v9, v10}, Landroidx/constraintlayout/core/parser/e;->E(J)V

    .line 113
    goto :goto_4

    .line 114
    :cond_a
    invoke-direct {v0, v5, v9, v8, v1}, Landroidx/constraintlayout/core/parser/i;->b(ICLandroidx/constraintlayout/core/parser/e;[C)Landroidx/constraintlayout/core/parser/e;

    .line 117
    move-result-object v8

    .line 118
    goto :goto_4

    .line 119
    :cond_b
    instance-of v10, v8, Landroidx/constraintlayout/core/parser/a;

    .line 121
    const/16 v12, 0x5d

    .line 123
    if-eqz v10, :cond_d

    .line 125
    if-ne v9, v12, :cond_c

    .line 127
    add-int/lit8 v9, v5, -0x1

    .line 129
    int-to-long v9, v9

    .line 130
    invoke-virtual {v8, v9, v10}, Landroidx/constraintlayout/core/parser/e;->E(J)V

    .line 133
    goto :goto_4

    .line 134
    :cond_c
    invoke-direct {v0, v5, v9, v8, v1}, Landroidx/constraintlayout/core/parser/i;->b(ICLandroidx/constraintlayout/core/parser/e;[C)Landroidx/constraintlayout/core/parser/e;

    .line 137
    move-result-object v8

    .line 138
    goto :goto_4

    .line 139
    :cond_d
    instance-of v10, v8, Landroidx/constraintlayout/core/parser/j;

    .line 141
    const-wide/16 v13, 0x1

    .line 143
    if-eqz v10, :cond_e

    .line 145
    iget-wide v10, v8, Landroidx/constraintlayout/core/parser/e;->b:J

    .line 147
    long-to-int v12, v10

    .line 148
    aget-char v12, v1, v12

    .line 150
    if-ne v12, v9, :cond_8

    .line 152
    add-long/2addr v10, v13

    .line 153
    invoke-virtual {v8, v10, v11}, Landroidx/constraintlayout/core/parser/e;->J(J)V

    .line 156
    add-int/lit8 v9, v5, -0x1

    .line 158
    int-to-long v9, v9

    .line 159
    invoke-virtual {v8, v9, v10}, Landroidx/constraintlayout/core/parser/e;->E(J)V

    .line 162
    goto :goto_4

    .line 163
    :cond_e
    instance-of v15, v8, Landroidx/constraintlayout/core/parser/k;

    .line 165
    if-eqz v15, :cond_10

    .line 167
    move-object v15, v8

    .line 168
    check-cast v15, Landroidx/constraintlayout/core/parser/k;

    .line 170
    move/from16 v16, v3

    .line 172
    int-to-long v3, v5

    .line 173
    invoke-virtual {v15, v9, v3, v4}, Landroidx/constraintlayout/core/parser/k;->X(CJ)Z

    .line 176
    move-result v3

    .line 177
    if-eqz v3, :cond_f

    .line 179
    goto :goto_5

    .line 180
    :cond_f
    new-instance v1, Landroidx/constraintlayout/core/parser/CLParsingException;

    .line 182
    new-instance v2, Ljava/lang/StringBuilder;

    .line 184
    const-string v3, "parsing incorrect token "

    .line 186
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 189
    invoke-virtual {v15}, Landroidx/constraintlayout/core/parser/e;->e()Ljava/lang/String;

    .line 192
    move-result-object v3

    .line 193
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 196
    const-string v3, " at line "

    .line 198
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 201
    iget v3, v0, Landroidx/constraintlayout/core/parser/i;->c:I

    .line 203
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 206
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 209
    move-result-object v2

    .line 210
    invoke-direct {v1, v2, v15}, Landroidx/constraintlayout/core/parser/CLParsingException;-><init>(Ljava/lang/String;Landroidx/constraintlayout/core/parser/e;)V

    .line 213
    throw v1

    .line 214
    :cond_10
    move/from16 v16, v3

    .line 216
    :goto_5
    instance-of v3, v8, Landroidx/constraintlayout/core/parser/f;

    .line 218
    if-nez v3, :cond_11

    .line 220
    if-eqz v10, :cond_13

    .line 222
    :cond_11
    iget-wide v3, v8, Landroidx/constraintlayout/core/parser/e;->b:J

    .line 224
    long-to-int v10, v3

    .line 225
    aget-char v10, v1, v10

    .line 227
    const/16 v15, 0x27

    .line 229
    if-eq v10, v15, :cond_12

    .line 231
    const/16 v15, 0x22

    .line 233
    if-ne v10, v15, :cond_13

    .line 235
    :cond_12
    if-ne v10, v9, :cond_13

    .line 237
    add-long/2addr v3, v13

    .line 238
    invoke-virtual {v8, v3, v4}, Landroidx/constraintlayout/core/parser/e;->J(J)V

    .line 241
    add-int/lit8 v3, v5, -0x1

    .line 243
    int-to-long v3, v3

    .line 244
    invoke-virtual {v8, v3, v4}, Landroidx/constraintlayout/core/parser/e;->E(J)V

    .line 247
    :cond_13
    invoke-virtual {v8}, Landroidx/constraintlayout/core/parser/e;->t()Z

    .line 250
    move-result v3

    .line 251
    if-nez v3, :cond_16

    .line 253
    if-eq v9, v11, :cond_14

    .line 255
    if-eq v9, v12, :cond_14

    .line 257
    const/16 v3, 0x2c

    .line 259
    if-eq v9, v3, :cond_14

    .line 261
    const/16 v3, 0x20

    .line 263
    if-eq v9, v3, :cond_14

    .line 265
    const/16 v3, 0x9

    .line 267
    if-eq v9, v3, :cond_14

    .line 269
    const/16 v3, 0xd

    .line 271
    if-eq v9, v3, :cond_14

    .line 273
    if-eq v9, v6, :cond_14

    .line 275
    const/16 v3, 0x3a

    .line 277
    if-ne v9, v3, :cond_16

    .line 279
    :cond_14
    add-int/lit8 v3, v5, -0x1

    .line 281
    int-to-long v3, v3

    .line 282
    invoke-virtual {v8, v3, v4}, Landroidx/constraintlayout/core/parser/e;->E(J)V

    .line 285
    if-eq v9, v11, :cond_15

    .line 287
    if-ne v9, v12, :cond_16

    .line 289
    :cond_15
    invoke-virtual {v8}, Landroidx/constraintlayout/core/parser/e;->f()Landroidx/constraintlayout/core/parser/e;

    .line 292
    move-result-object v8

    .line 293
    invoke-virtual {v8, v3, v4}, Landroidx/constraintlayout/core/parser/e;->E(J)V

    .line 296
    instance-of v9, v8, Landroidx/constraintlayout/core/parser/f;

    .line 298
    if-eqz v9, :cond_16

    .line 300
    invoke-virtual {v8}, Landroidx/constraintlayout/core/parser/e;->f()Landroidx/constraintlayout/core/parser/e;

    .line 303
    move-result-object v8

    .line 304
    invoke-virtual {v8, v3, v4}, Landroidx/constraintlayout/core/parser/e;->E(J)V

    .line 307
    :cond_16
    :goto_6
    invoke-virtual {v8}, Landroidx/constraintlayout/core/parser/e;->t()Z

    .line 310
    move-result v3

    .line 311
    if-eqz v3, :cond_18

    .line 313
    instance-of v3, v8, Landroidx/constraintlayout/core/parser/f;

    .line 315
    if-eqz v3, :cond_17

    .line 317
    move-object v3, v8

    .line 318
    check-cast v3, Landroidx/constraintlayout/core/parser/f;

    .line 320
    iget-object v3, v3, Landroidx/constraintlayout/core/parser/c;->h:Ljava/util/ArrayList;

    .line 322
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 325
    move-result v3

    .line 326
    if-lez v3, :cond_18

    .line 328
    :cond_17
    invoke-virtual {v8}, Landroidx/constraintlayout/core/parser/e;->f()Landroidx/constraintlayout/core/parser/e;

    .line 331
    move-result-object v8

    .line 332
    :cond_18
    :goto_7
    add-int/lit8 v5, v5, 0x1

    .line 334
    move/from16 v3, v16

    .line 336
    const/4 v4, 0x0

    .line 337
    goto/16 :goto_2

    .line 339
    :goto_8
    if-eqz v8, :cond_1a

    .line 341
    invoke-virtual {v8}, Landroidx/constraintlayout/core/parser/e;->t()Z

    .line 344
    move-result v1

    .line 345
    if-nez v1, :cond_1a

    .line 347
    instance-of v1, v8, Landroidx/constraintlayout/core/parser/j;

    .line 349
    if-eqz v1, :cond_19

    .line 351
    iget-wide v3, v8, Landroidx/constraintlayout/core/parser/e;->b:J

    .line 353
    long-to-int v1, v3

    .line 354
    add-int/lit8 v1, v1, 0x1

    .line 356
    int-to-long v3, v1

    .line 357
    invoke-virtual {v8, v3, v4}, Landroidx/constraintlayout/core/parser/e;->J(J)V

    .line 360
    :cond_19
    add-int/lit8 v1, v2, -0x1

    .line 362
    int-to-long v3, v1

    .line 363
    invoke-virtual {v8, v3, v4}, Landroidx/constraintlayout/core/parser/e;->E(J)V

    .line 366
    invoke-virtual {v8}, Landroidx/constraintlayout/core/parser/e;->f()Landroidx/constraintlayout/core/parser/e;

    .line 369
    move-result-object v8

    .line 370
    goto :goto_8

    .line 371
    :cond_1a
    sget-boolean v1, Landroidx/constraintlayout/core/parser/i;->d:Z

    .line 373
    if-eqz v1, :cond_1b

    .line 375
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 377
    new-instance v2, Ljava/lang/StringBuilder;

    .line 379
    const-string v3, "Root: "

    .line 381
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 384
    invoke-virtual {v7}, Landroidx/constraintlayout/core/parser/h;->O()Ljava/lang/String;

    .line 387
    move-result-object v3

    .line 388
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 391
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 394
    move-result-object v2

    .line 395
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 398
    :cond_1b
    return-object v7

    .line 399
    :cond_1c
    new-instance v1, Landroidx/constraintlayout/core/parser/CLParsingException;

    .line 401
    const-string v2, "invalid json content"

    .line 403
    const/4 v3, 0x0

    .line 404
    invoke-direct {v1, v2, v3}, Landroidx/constraintlayout/core/parser/CLParsingException;-><init>(Ljava/lang/String;Landroidx/constraintlayout/core/parser/e;)V

    .line 407
    throw v1
.end method
