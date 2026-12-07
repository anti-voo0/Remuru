.class final Landroidx/media3/extractor/text/ssa/a;
.super Ljava/lang/Object;
.source "SsaDialogueFormat.java"


# instance fields
.field public final a:I

.field public final b:I

.field public final c:I

.field public final d:I

.field public final e:I

.field public final f:I


# direct methods
.method private constructor <init>(IIIIII)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/media3/extractor/text/ssa/a;->a:I

    .line 6
    iput p2, p0, Landroidx/media3/extractor/text/ssa/a;->b:I

    .line 8
    iput p3, p0, Landroidx/media3/extractor/text/ssa/a;->c:I

    .line 10
    iput p4, p0, Landroidx/media3/extractor/text/ssa/a;->d:I

    .line 12
    iput p5, p0, Landroidx/media3/extractor/text/ssa/a;->e:I

    .line 14
    iput p6, p0, Landroidx/media3/extractor/text/ssa/a;->f:I

    .line 16
    return-void
.end method

.method public static a(Ljava/lang/String;)Landroidx/media3/extractor/text/ssa/a;
    .locals 11
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    const-string v1, "Format:"

    .line 4
    invoke-virtual {p0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 7
    move-result v1

    .line 8
    invoke-static {v1}, Lcom/google/common/base/j0;->d(Z)V

    .line 11
    const/4 v1, 0x7

    .line 12
    invoke-virtual {p0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 15
    move-result-object p0

    .line 16
    const-string v1, ","

    .line 18
    invoke-static {p0, v1}, Landroid/text/TextUtils;->split(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;

    .line 21
    move-result-object p0

    .line 22
    const/4 v1, -0x1

    .line 23
    const/4 v2, 0x0

    .line 24
    move v5, v1

    .line 25
    move v6, v5

    .line 26
    move v7, v6

    .line 27
    move v8, v7

    .line 28
    move v9, v8

    .line 29
    move v3, v2

    .line 30
    :goto_0
    array-length v4, p0

    .line 31
    if-ge v3, v4, :cond_5

    .line 33
    aget-object v4, p0, v3

    .line 35
    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 38
    move-result-object v4

    .line 39
    invoke-static {v4}, Lcom/google/common/base/c;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 42
    move-result-object v4

    .line 43
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    .line 49
    move-result v10

    .line 50
    sparse-switch v10, :sswitch_data_0

    .line 53
    :goto_1
    move v4, v1

    .line 54
    goto :goto_2

    .line 55
    :sswitch_0
    const-string v10, "style"

    .line 57
    invoke-virtual {v4, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 60
    move-result v4

    .line 61
    if-nez v4, :cond_0

    .line 63
    goto :goto_1

    .line 64
    :cond_0
    const/4 v4, 0x4

    .line 65
    goto :goto_2

    .line 66
    :sswitch_1
    const-string v10, "start"

    .line 68
    invoke-virtual {v4, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 71
    move-result v4

    .line 72
    if-nez v4, :cond_1

    .line 74
    goto :goto_1

    .line 75
    :cond_1
    const/4 v4, 0x3

    .line 76
    goto :goto_2

    .line 77
    :sswitch_2
    const-string v10, "layer"

    .line 79
    invoke-virtual {v4, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 82
    move-result v4

    .line 83
    if-nez v4, :cond_2

    .line 85
    goto :goto_1

    .line 86
    :cond_2
    const/4 v4, 0x2

    .line 87
    goto :goto_2

    .line 88
    :sswitch_3
    const-string v10, "text"

    .line 90
    invoke-virtual {v4, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 93
    move-result v4

    .line 94
    if-nez v4, :cond_3

    .line 96
    goto :goto_1

    .line 97
    :cond_3
    move v4, v0

    .line 98
    goto :goto_2

    .line 99
    :sswitch_4
    const-string v10, "end"

    .line 101
    invoke-virtual {v4, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 104
    move-result v4

    .line 105
    if-nez v4, :cond_4

    .line 107
    goto :goto_1

    .line 108
    :cond_4
    move v4, v2

    .line 109
    :goto_2
    packed-switch v4, :pswitch_data_0

    .line 112
    goto :goto_3

    .line 113
    :pswitch_0
    move v8, v3

    .line 114
    goto :goto_3

    .line 115
    :pswitch_1
    move v6, v3

    .line 116
    goto :goto_3

    .line 117
    :pswitch_2
    move v5, v3

    .line 118
    goto :goto_3

    .line 119
    :pswitch_3
    move v9, v3

    .line 120
    goto :goto_3

    .line 121
    :pswitch_4
    move v7, v3

    .line 122
    :goto_3
    add-int/2addr v3, v0

    .line 123
    goto :goto_0

    .line 124
    :cond_5
    if-eq v6, v1, :cond_6

    .line 126
    if-eq v7, v1, :cond_6

    .line 128
    if-eq v9, v1, :cond_6

    .line 130
    new-instance v4, Landroidx/media3/extractor/text/ssa/a;

    .line 132
    array-length v10, p0

    .line 133
    invoke-direct/range {v4 .. v10}, Landroidx/media3/extractor/text/ssa/a;-><init>(IIIIII)V

    .line 136
    return-object v4

    .line 137
    :cond_6
    const/4 p0, 0x0

    .line 138
    return-object p0

    .line 50
    :sswitch_data_0
    .sparse-switch
        0x188db -> :sswitch_4
        0x36452d -> :sswitch_3
        0x61fd551 -> :sswitch_2
        0x68ac462 -> :sswitch_1
        0x68b1db1 -> :sswitch_0
    .end sparse-switch

    .line 109
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
