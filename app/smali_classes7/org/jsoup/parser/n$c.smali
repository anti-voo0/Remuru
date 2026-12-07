.class final enum Lorg/jsoup/parser/n$c;
.super Lorg/jsoup/parser/n;
.source "HtmlTreeBuilderState.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/jsoup/parser/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4010
    name = null
.end annotation


# direct methods
.method constructor <init>(Ljava/lang/String;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 4
    return-void
.end method

.method private j(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/m;)Z
    .locals 1

    .prologue
    .line 1
    const-string v0, "colgroup"

    .line 3
    invoke-virtual {p2, v0}, Lorg/jsoup/parser/p0;->d(Ljava/lang/String;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/m;->P(Lorg/jsoup/parser/n;)V

    .line 12
    const/4 p1, 0x0

    .line 13
    return p1

    .line 14
    :cond_0
    invoke-virtual {p2}, Lorg/jsoup/parser/p0;->s()Lorg/jsoup/nodes/o;

    .line 17
    sget-object v0, Lorg/jsoup/parser/n;->InTable:Lorg/jsoup/parser/n;

    .line 19
    invoke-virtual {p2, v0}, Lorg/jsoup/parser/m;->k1(Lorg/jsoup/parser/n;)V

    .line 22
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/m;->t(Lorg/jsoup/parser/j0;)Z

    .line 25
    const/4 p1, 0x1

    .line 26
    return p1
.end method


# virtual methods
.method i(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/m;)Z
    .locals 9

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const-string v1, "template"

    .line 4
    const-string v2, "html"

    .line 6
    const/4 v3, 0x2

    .line 7
    invoke-static {p1}, Lorg/jsoup/parser/n;->c(Lorg/jsoup/parser/j0;)Z

    .line 10
    move-result v4

    .line 11
    const/4 v5, 0x1

    .line 12
    if-eqz v4, :cond_0

    .line 14
    check-cast p1, Lorg/jsoup/parser/j0$c;

    .line 16
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/m;->m0(Lorg/jsoup/parser/j0$c;)V

    .line 19
    return v5

    .line 20
    :cond_0
    sget-object v4, Lorg/jsoup/parser/n$q;->a:[I

    .line 22
    iget-object v6, p1, Lorg/jsoup/parser/j0;->a:Lorg/jsoup/parser/j0$j;

    .line 24
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 27
    move-result v6

    .line 28
    aget v4, v4, v6

    .line 30
    if-eq v4, v5, :cond_c

    .line 32
    if-eq v4, v3, :cond_b

    .line 34
    const/4 v6, 0x3

    .line 35
    if-eq v4, v6, :cond_7

    .line 37
    const/4 v3, 0x4

    .line 38
    if-eq v4, v3, :cond_3

    .line 40
    const/4 v0, 0x6

    .line 41
    if-eq v4, v0, :cond_1

    .line 43
    invoke-direct {p0, p1, p2}, Lorg/jsoup/parser/n$c;->j(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/m;)Z

    .line 46
    move-result p1

    .line 47
    return p1

    .line 48
    :cond_1
    invoke-virtual {p2, v2}, Lorg/jsoup/parser/p0;->d(Ljava/lang/String;)Z

    .line 51
    move-result v0

    .line 52
    if-eqz v0, :cond_2

    .line 54
    return v5

    .line 55
    :cond_2
    invoke-direct {p0, p1, p2}, Lorg/jsoup/parser/n$c;->j(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/m;)Z

    .line 58
    move-result p1

    .line 59
    return p1

    .line 60
    :cond_3
    move-object v2, p1

    .line 61
    check-cast v2, Lorg/jsoup/parser/j0$g;

    .line 63
    invoke-virtual {v2}, Lorg/jsoup/parser/j0$i;->J()Ljava/lang/String;

    .line 66
    move-result-object v2

    .line 67
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    move-result v1

    .line 74
    if-nez v1, :cond_6

    .line 76
    const-string v1, "colgroup"

    .line 78
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 81
    move-result v1

    .line 82
    if-nez v1, :cond_4

    .line 84
    invoke-direct {p0, p1, p2}, Lorg/jsoup/parser/n$c;->j(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/m;)Z

    .line 87
    move-result p1

    .line 88
    return p1

    .line 89
    :cond_4
    invoke-virtual {p2, v2}, Lorg/jsoup/parser/p0;->d(Ljava/lang/String;)Z

    .line 92
    move-result p1

    .line 93
    if-nez p1, :cond_5

    .line 95
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/m;->P(Lorg/jsoup/parser/n;)V

    .line 98
    return v0

    .line 99
    :cond_5
    invoke-virtual {p2}, Lorg/jsoup/parser/p0;->s()Lorg/jsoup/nodes/o;

    .line 102
    sget-object p1, Lorg/jsoup/parser/n;->InTable:Lorg/jsoup/parser/n;

    .line 104
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/m;->k1(Lorg/jsoup/parser/n;)V

    .line 107
    return v5

    .line 108
    :cond_6
    sget-object v0, Lorg/jsoup/parser/n;->InHead:Lorg/jsoup/parser/n;

    .line 110
    invoke-virtual {p2, p1, v0}, Lorg/jsoup/parser/m;->R0(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/n;)Z

    .line 113
    return v5

    .line 114
    :cond_7
    move-object v4, p1

    .line 115
    check-cast v4, Lorg/jsoup/parser/j0$h;

    .line 117
    invoke-virtual {v4}, Lorg/jsoup/parser/j0$i;->J()Ljava/lang/String;

    .line 120
    move-result-object v6

    .line 121
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 124
    const/4 v7, -0x1

    .line 125
    invoke-virtual {v6}, Ljava/lang/String;->hashCode()I

    .line 128
    move-result v8

    .line 129
    sparse-switch v8, :sswitch_data_0

    .line 132
    :goto_0
    move v0, v7

    .line 133
    goto :goto_1

    .line 134
    :sswitch_0
    invoke-virtual {v6, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 137
    move-result v0

    .line 138
    if-nez v0, :cond_8

    .line 140
    goto :goto_0

    .line 141
    :cond_8
    move v0, v3

    .line 142
    goto :goto_1

    .line 143
    :sswitch_1
    const-string v0, "col"

    .line 145
    invoke-virtual {v6, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 148
    move-result v0

    .line 149
    if-nez v0, :cond_9

    .line 151
    goto :goto_0

    .line 152
    :cond_9
    move v0, v5

    .line 153
    goto :goto_1

    .line 154
    :sswitch_2
    invoke-virtual {v6, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 157
    move-result v1

    .line 158
    if-nez v1, :cond_a

    .line 160
    goto :goto_0

    .line 161
    :cond_a
    :goto_1
    packed-switch v0, :pswitch_data_0

    .line 164
    invoke-direct {p0, p1, p2}, Lorg/jsoup/parser/n$c;->j(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/m;)Z

    .line 167
    move-result p1

    .line 168
    return p1

    .line 169
    :pswitch_0
    sget-object v0, Lorg/jsoup/parser/n;->InBody:Lorg/jsoup/parser/n;

    .line 171
    invoke-virtual {p2, p1, v0}, Lorg/jsoup/parser/m;->R0(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/n;)Z

    .line 174
    move-result p1

    .line 175
    return p1

    .line 176
    :pswitch_1
    invoke-virtual {p2, v4}, Lorg/jsoup/parser/m;->q0(Lorg/jsoup/parser/j0$h;)Lorg/jsoup/nodes/o;

    .line 179
    return v5

    .line 180
    :pswitch_2
    sget-object v0, Lorg/jsoup/parser/n;->InHead:Lorg/jsoup/parser/n;

    .line 182
    invoke-virtual {p2, p1, v0}, Lorg/jsoup/parser/m;->R0(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/n;)Z

    .line 185
    return v5

    .line 186
    :cond_b
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/m;->P(Lorg/jsoup/parser/n;)V

    .line 189
    return v5

    .line 190
    :cond_c
    check-cast p1, Lorg/jsoup/parser/j0$d;

    .line 192
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/m;->o0(Lorg/jsoup/parser/j0$d;)V

    .line 195
    return v5

    .line 129
    nop

    :sswitch_data_0
    .sparse-switch
        -0x4ec53386 -> :sswitch_2
        0x18180 -> :sswitch_1
        0x3107ab -> :sswitch_0
    .end sparse-switch

    .line 161
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
