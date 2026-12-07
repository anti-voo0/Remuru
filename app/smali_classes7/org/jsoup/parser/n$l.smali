.class final enum Lorg/jsoup/parser/n$l;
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


# virtual methods
.method i(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/m;)Z
    .locals 7

    .prologue
    .line 1
    const-string v0, "html"

    .line 3
    const-string v1, "frameset"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-static {p1}, Lorg/jsoup/parser/n;->c(Lorg/jsoup/parser/j0;)Z

    .line 9
    move-result v3

    .line 10
    const/4 v4, 0x1

    .line 11
    if-eqz v3, :cond_0

    .line 13
    check-cast p1, Lorg/jsoup/parser/j0$c;

    .line 15
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/m;->m0(Lorg/jsoup/parser/j0$c;)V

    .line 18
    return v4

    .line 19
    :cond_0
    invoke-virtual {p1}, Lorg/jsoup/parser/j0;->k()Z

    .line 22
    move-result v3

    .line 23
    if-eqz v3, :cond_1

    .line 25
    check-cast p1, Lorg/jsoup/parser/j0$d;

    .line 27
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/m;->o0(Lorg/jsoup/parser/j0$d;)V

    .line 30
    return v4

    .line 31
    :cond_1
    invoke-virtual {p1}, Lorg/jsoup/parser/j0;->l()Z

    .line 34
    move-result v3

    .line 35
    if-eqz v3, :cond_2

    .line 37
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/m;->P(Lorg/jsoup/parser/n;)V

    .line 40
    return v2

    .line 41
    :cond_2
    invoke-virtual {p1}, Lorg/jsoup/parser/j0;->o()Z

    .line 44
    move-result v3

    .line 45
    if-eqz v3, :cond_7

    .line 47
    check-cast p1, Lorg/jsoup/parser/j0$h;

    .line 49
    invoke-virtual {p1}, Lorg/jsoup/parser/j0$i;->J()Ljava/lang/String;

    .line 52
    move-result-object v3

    .line 53
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    const/4 v5, -0x1

    .line 57
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 60
    move-result v6

    .line 61
    sparse-switch v6, :sswitch_data_0

    .line 64
    goto :goto_0

    .line 65
    :sswitch_0
    const-string v0, "noframes"

    .line 67
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    move-result v0

    .line 71
    if-nez v0, :cond_3

    .line 73
    goto :goto_0

    .line 74
    :cond_3
    const/4 v5, 0x3

    .line 75
    goto :goto_0

    .line 76
    :sswitch_1
    const-string v0, "frame"

    .line 78
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 81
    move-result v0

    .line 82
    if-nez v0, :cond_4

    .line 84
    goto :goto_0

    .line 85
    :cond_4
    const/4 v5, 0x2

    .line 86
    goto :goto_0

    .line 87
    :sswitch_2
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 90
    move-result v0

    .line 91
    if-nez v0, :cond_5

    .line 93
    goto :goto_0

    .line 94
    :cond_5
    move v5, v4

    .line 95
    goto :goto_0

    .line 96
    :sswitch_3
    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 99
    move-result v0

    .line 100
    if-nez v0, :cond_6

    .line 102
    goto :goto_0

    .line 103
    :cond_6
    move v5, v2

    .line 104
    :goto_0
    packed-switch v5, :pswitch_data_0

    .line 107
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/m;->P(Lorg/jsoup/parser/n;)V

    .line 110
    return v2

    .line 111
    :pswitch_0
    sget-object v0, Lorg/jsoup/parser/n;->InHead:Lorg/jsoup/parser/n;

    .line 113
    invoke-virtual {p2, p1, v0}, Lorg/jsoup/parser/m;->R0(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/n;)Z

    .line 116
    move-result p1

    .line 117
    return p1

    .line 118
    :pswitch_1
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/m;->q0(Lorg/jsoup/parser/j0$h;)Lorg/jsoup/nodes/o;

    .line 121
    return v4

    .line 122
    :pswitch_2
    sget-object v0, Lorg/jsoup/parser/n;->InBody:Lorg/jsoup/parser/n;

    .line 124
    invoke-virtual {p2, p1, v0}, Lorg/jsoup/parser/m;->R0(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/n;)Z

    .line 127
    move-result p1

    .line 128
    return p1

    .line 129
    :pswitch_3
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/m;->p0(Lorg/jsoup/parser/j0$h;)Lorg/jsoup/nodes/o;

    .line 132
    return v4

    .line 133
    :cond_7
    invoke-virtual {p1}, Lorg/jsoup/parser/j0;->n()Z

    .line 136
    move-result v3

    .line 137
    if-eqz v3, :cond_9

    .line 139
    move-object v3, p1

    .line 140
    check-cast v3, Lorg/jsoup/parser/j0$g;

    .line 142
    invoke-virtual {v3}, Lorg/jsoup/parser/j0$i;->J()Ljava/lang/String;

    .line 145
    move-result-object v3

    .line 146
    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 149
    move-result v3

    .line 150
    if-eqz v3, :cond_9

    .line 152
    invoke-virtual {p2, v0}, Lorg/jsoup/parser/p0;->d(Ljava/lang/String;)Z

    .line 155
    move-result p1

    .line 156
    if-eqz p1, :cond_8

    .line 158
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/m;->P(Lorg/jsoup/parser/n;)V

    .line 161
    return v2

    .line 162
    :cond_8
    invoke-virtual {p2}, Lorg/jsoup/parser/p0;->s()Lorg/jsoup/nodes/o;

    .line 165
    invoke-virtual {p2}, Lorg/jsoup/parser/m;->x0()Z

    .line 168
    move-result p1

    .line 169
    if-nez p1, :cond_a

    .line 171
    invoke-virtual {p2, v1}, Lorg/jsoup/parser/p0;->d(Ljava/lang/String;)Z

    .line 174
    move-result p1

    .line 175
    if-nez p1, :cond_a

    .line 177
    sget-object p1, Lorg/jsoup/parser/n;->AfterFrameset:Lorg/jsoup/parser/n;

    .line 179
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/m;->k1(Lorg/jsoup/parser/n;)V

    .line 182
    return v4

    .line 183
    :cond_9
    invoke-virtual {p1}, Lorg/jsoup/parser/j0;->m()Z

    .line 186
    move-result p1

    .line 187
    if-eqz p1, :cond_b

    .line 189
    invoke-virtual {p2, v0}, Lorg/jsoup/parser/p0;->d(Ljava/lang/String;)Z

    .line 192
    move-result p1

    .line 193
    if-nez p1, :cond_a

    .line 195
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/m;->P(Lorg/jsoup/parser/n;)V

    .line 198
    :cond_a
    return v4

    .line 199
    :cond_b
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/m;->P(Lorg/jsoup/parser/n;)V

    .line 202
    return v2

    .line 61
    :sswitch_data_0
    .sparse-switch
        -0x620c002b -> :sswitch_3
        0x3107ab -> :sswitch_2
        0x5d2a96d -> :sswitch_1
        0x47177da7 -> :sswitch_0
    .end sparse-switch

    .line 104
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
