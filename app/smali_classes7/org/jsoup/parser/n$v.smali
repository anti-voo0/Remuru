.class final enum Lorg/jsoup/parser/n$v;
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
    const-string v0, "body"

    .line 3
    invoke-virtual {p2, v0}, Lorg/jsoup/parser/p0;->v(Ljava/lang/String;)Z

    .line 6
    const/4 v0, 0x1

    .line 7
    invoke-virtual {p2, v0}, Lorg/jsoup/parser/m;->Q(Z)V

    .line 10
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/m;->t(Lorg/jsoup/parser/j0;)Z

    .line 13
    move-result p1

    .line 14
    return p1
.end method


# virtual methods
.method i(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/m;)Z
    .locals 4

    .prologue
    .line 1
    invoke-static {p1}, Lorg/jsoup/parser/n;->c(Lorg/jsoup/parser/j0;)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    check-cast p1, Lorg/jsoup/parser/j0$c;

    .line 9
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/m;->m0(Lorg/jsoup/parser/j0$c;)V

    .line 12
    goto/16 :goto_0

    .line 14
    :cond_0
    invoke-virtual {p1}, Lorg/jsoup/parser/j0;->k()Z

    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 20
    check-cast p1, Lorg/jsoup/parser/j0$d;

    .line 22
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/m;->o0(Lorg/jsoup/parser/j0$d;)V

    .line 25
    goto/16 :goto_0

    .line 27
    :cond_1
    invoke-virtual {p1}, Lorg/jsoup/parser/j0;->l()Z

    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_2

    .line 33
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/m;->P(Lorg/jsoup/parser/n;)V

    .line 36
    goto/16 :goto_0

    .line 38
    :cond_2
    invoke-virtual {p1}, Lorg/jsoup/parser/j0;->o()Z

    .line 41
    move-result v0

    .line 42
    const/4 v1, 0x0

    .line 43
    if-eqz v0, :cond_8

    .line 45
    move-object v0, p1

    .line 46
    check-cast v0, Lorg/jsoup/parser/j0$h;

    .line 48
    invoke-virtual {v0}, Lorg/jsoup/parser/j0$i;->J()Ljava/lang/String;

    .line 51
    move-result-object v2

    .line 52
    const-string v3, "html"

    .line 54
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    move-result v3

    .line 58
    if-eqz v3, :cond_3

    .line 60
    sget-object v0, Lorg/jsoup/parser/n;->InBody:Lorg/jsoup/parser/n;

    .line 62
    invoke-virtual {p2, p1, v0}, Lorg/jsoup/parser/m;->R0(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/n;)Z

    .line 65
    move-result p1

    .line 66
    return p1

    .line 67
    :cond_3
    const-string v3, "body"

    .line 69
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 72
    move-result v3

    .line 73
    if-eqz v3, :cond_4

    .line 75
    invoke-virtual {p2, v0}, Lorg/jsoup/parser/m;->p0(Lorg/jsoup/parser/j0$h;)Lorg/jsoup/nodes/o;

    .line 78
    invoke-virtual {p2, v1}, Lorg/jsoup/parser/m;->Q(Z)V

    .line 81
    sget-object p1, Lorg/jsoup/parser/n;->InBody:Lorg/jsoup/parser/n;

    .line 83
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/m;->k1(Lorg/jsoup/parser/n;)V

    .line 86
    goto :goto_0

    .line 87
    :cond_4
    const-string v3, "frameset"

    .line 89
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 92
    move-result v3

    .line 93
    if-eqz v3, :cond_5

    .line 95
    invoke-virtual {p2, v0}, Lorg/jsoup/parser/m;->p0(Lorg/jsoup/parser/j0$h;)Lorg/jsoup/nodes/o;

    .line 98
    sget-object p1, Lorg/jsoup/parser/n;->InFrameset:Lorg/jsoup/parser/n;

    .line 100
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/m;->k1(Lorg/jsoup/parser/n;)V

    .line 103
    goto :goto_0

    .line 104
    :cond_5
    sget-object v0, Lorg/jsoup/parser/n$z;->g:[Ljava/lang/String;

    .line 106
    invoke-static {v2, v0}, Lorg/jsoup/internal/w;->g(Ljava/lang/String;[Ljava/lang/String;)Z

    .line 109
    move-result v0

    .line 110
    if-eqz v0, :cond_6

    .line 112
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/m;->P(Lorg/jsoup/parser/n;)V

    .line 115
    invoke-virtual {p2}, Lorg/jsoup/parser/m;->a0()Lorg/jsoup/nodes/o;

    .line 118
    move-result-object v0

    .line 119
    invoke-virtual {p2, v0}, Lorg/jsoup/parser/p0;->x(Lorg/jsoup/nodes/o;)V

    .line 122
    sget-object v1, Lorg/jsoup/parser/n;->InHead:Lorg/jsoup/parser/n;

    .line 124
    invoke-virtual {p2, p1, v1}, Lorg/jsoup/parser/m;->R0(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/n;)Z

    .line 127
    invoke-virtual {p2, v0}, Lorg/jsoup/parser/m;->X0(Lorg/jsoup/nodes/o;)Z

    .line 130
    goto :goto_0

    .line 131
    :cond_6
    const-string v0, "head"

    .line 133
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 136
    move-result v0

    .line 137
    if-eqz v0, :cond_7

    .line 139
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/m;->P(Lorg/jsoup/parser/n;)V

    .line 142
    return v1

    .line 143
    :cond_7
    invoke-direct {p0, p1, p2}, Lorg/jsoup/parser/n$v;->j(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/m;)Z

    .line 146
    goto :goto_0

    .line 147
    :cond_8
    invoke-virtual {p1}, Lorg/jsoup/parser/j0;->n()Z

    .line 150
    move-result v0

    .line 151
    if-eqz v0, :cond_b

    .line 153
    move-object v0, p1

    .line 154
    check-cast v0, Lorg/jsoup/parser/j0$g;

    .line 156
    invoke-virtual {v0}, Lorg/jsoup/parser/j0$i;->J()Ljava/lang/String;

    .line 159
    move-result-object v0

    .line 160
    sget-object v2, Lorg/jsoup/parser/n$z;->d:[Ljava/lang/String;

    .line 162
    invoke-static {v0, v2}, Lorg/jsoup/internal/w;->g(Ljava/lang/String;[Ljava/lang/String;)Z

    .line 165
    move-result v2

    .line 166
    if-eqz v2, :cond_9

    .line 168
    invoke-direct {p0, p1, p2}, Lorg/jsoup/parser/n$v;->j(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/m;)Z

    .line 171
    goto :goto_0

    .line 172
    :cond_9
    const-string v2, "template"

    .line 174
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 177
    move-result v0

    .line 178
    if-eqz v0, :cond_a

    .line 180
    sget-object v0, Lorg/jsoup/parser/n;->InHead:Lorg/jsoup/parser/n;

    .line 182
    invoke-virtual {p2, p1, v0}, Lorg/jsoup/parser/m;->R0(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/n;)Z

    .line 185
    goto :goto_0

    .line 186
    :cond_a
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/m;->P(Lorg/jsoup/parser/n;)V

    .line 189
    return v1

    .line 190
    :cond_b
    invoke-direct {p0, p1, p2}, Lorg/jsoup/parser/n$v;->j(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/m;)Z

    .line 193
    :goto_0
    const/4 p1, 0x1

    .line 194
    return p1
.end method
