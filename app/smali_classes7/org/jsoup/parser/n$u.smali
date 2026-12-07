.class final enum Lorg/jsoup/parser/n$u;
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
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/m;->P(Lorg/jsoup/parser/n;)V

    .line 4
    new-instance v0, Lorg/jsoup/parser/j0$c;

    .line 6
    invoke-direct {v0}, Lorg/jsoup/parser/j0$c;-><init>()V

    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 12
    move-result-object p1

    .line 13
    iget-object v1, v0, Lorg/jsoup/parser/j0$c;->e:Lorg/jsoup/parser/k0;

    .line 15
    invoke-virtual {v1, p1}, Lorg/jsoup/parser/k0;->g(Ljava/lang/String;)V

    .line 18
    invoke-virtual {p2, v0}, Lorg/jsoup/parser/m;->m0(Lorg/jsoup/parser/j0$c;)V

    .line 21
    const/4 p1, 0x1

    .line 22
    return p1
.end method


# virtual methods
.method i(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/m;)Z
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p1}, Lorg/jsoup/parser/j0;->l()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/m;->P(Lorg/jsoup/parser/n;)V

    .line 11
    return v1

    .line 12
    :cond_0
    invoke-virtual {p1}, Lorg/jsoup/parser/j0;->o()Z

    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 18
    move-object v0, p1

    .line 19
    check-cast v0, Lorg/jsoup/parser/j0$h;

    .line 21
    invoke-virtual {v0}, Lorg/jsoup/parser/j0$i;->J()Ljava/lang/String;

    .line 24
    move-result-object v0

    .line 25
    const-string v2, "html"

    .line 27
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 33
    sget-object v0, Lorg/jsoup/parser/n;->InBody:Lorg/jsoup/parser/n;

    .line 35
    invoke-virtual {p2, p1, v0}, Lorg/jsoup/parser/m;->R0(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/n;)Z

    .line 38
    move-result p1

    .line 39
    return p1

    .line 40
    :cond_1
    invoke-virtual {p1}, Lorg/jsoup/parser/j0;->n()Z

    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_2

    .line 46
    move-object v0, p1

    .line 47
    check-cast v0, Lorg/jsoup/parser/j0$g;

    .line 49
    invoke-virtual {v0}, Lorg/jsoup/parser/j0$i;->J()Ljava/lang/String;

    .line 52
    move-result-object v0

    .line 53
    const-string v2, "noscript"

    .line 55
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_2

    .line 61
    invoke-virtual {p2}, Lorg/jsoup/parser/p0;->s()Lorg/jsoup/nodes/o;

    .line 64
    sget-object p1, Lorg/jsoup/parser/n;->InHead:Lorg/jsoup/parser/n;

    .line 66
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/m;->k1(Lorg/jsoup/parser/n;)V

    .line 69
    return v1

    .line 70
    :cond_2
    invoke-static {p1}, Lorg/jsoup/parser/n;->c(Lorg/jsoup/parser/j0;)Z

    .line 73
    move-result v0

    .line 74
    if-nez v0, :cond_8

    .line 76
    invoke-virtual {p1}, Lorg/jsoup/parser/j0;->k()Z

    .line 79
    move-result v0

    .line 80
    if-nez v0, :cond_8

    .line 82
    invoke-virtual {p1}, Lorg/jsoup/parser/j0;->o()Z

    .line 85
    move-result v0

    .line 86
    if-eqz v0, :cond_3

    .line 88
    move-object v0, p1

    .line 89
    check-cast v0, Lorg/jsoup/parser/j0$h;

    .line 91
    invoke-virtual {v0}, Lorg/jsoup/parser/j0$i;->J()Ljava/lang/String;

    .line 94
    move-result-object v0

    .line 95
    sget-object v2, Lorg/jsoup/parser/n$z;->f:[Ljava/lang/String;

    .line 97
    invoke-static {v0, v2}, Lorg/jsoup/internal/w;->g(Ljava/lang/String;[Ljava/lang/String;)Z

    .line 100
    move-result v0

    .line 101
    if-eqz v0, :cond_3

    .line 103
    goto :goto_0

    .line 104
    :cond_3
    invoke-virtual {p1}, Lorg/jsoup/parser/j0;->n()Z

    .line 107
    move-result v0

    .line 108
    if-eqz v0, :cond_4

    .line 110
    move-object v0, p1

    .line 111
    check-cast v0, Lorg/jsoup/parser/j0$g;

    .line 113
    invoke-virtual {v0}, Lorg/jsoup/parser/j0$i;->J()Ljava/lang/String;

    .line 116
    move-result-object v0

    .line 117
    const-string v2, "br"

    .line 119
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 122
    move-result v0

    .line 123
    if-eqz v0, :cond_4

    .line 125
    invoke-direct {p0, p1, p2}, Lorg/jsoup/parser/n$u;->j(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/m;)Z

    .line 128
    return v1

    .line 129
    :cond_4
    invoke-virtual {p1}, Lorg/jsoup/parser/j0;->o()Z

    .line 132
    move-result v0

    .line 133
    if-eqz v0, :cond_5

    .line 135
    move-object v0, p1

    .line 136
    check-cast v0, Lorg/jsoup/parser/j0$h;

    .line 138
    invoke-virtual {v0}, Lorg/jsoup/parser/j0$i;->J()Ljava/lang/String;

    .line 141
    move-result-object v0

    .line 142
    sget-object v2, Lorg/jsoup/parser/n$z;->I:[Ljava/lang/String;

    .line 144
    invoke-static {v0, v2}, Lorg/jsoup/internal/w;->g(Ljava/lang/String;[Ljava/lang/String;)Z

    .line 147
    move-result v0

    .line 148
    if-nez v0, :cond_6

    .line 150
    :cond_5
    invoke-virtual {p1}, Lorg/jsoup/parser/j0;->n()Z

    .line 153
    move-result v0

    .line 154
    if-eqz v0, :cond_7

    .line 156
    :cond_6
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/m;->P(Lorg/jsoup/parser/n;)V

    .line 159
    const/4 p1, 0x0

    .line 160
    return p1

    .line 161
    :cond_7
    invoke-direct {p0, p1, p2}, Lorg/jsoup/parser/n$u;->j(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/m;)Z

    .line 164
    return v1

    .line 165
    :cond_8
    :goto_0
    sget-object v0, Lorg/jsoup/parser/n;->InHead:Lorg/jsoup/parser/n;

    .line 167
    invoke-virtual {p2, p1, v0}, Lorg/jsoup/parser/m;->R0(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/n;)Z

    .line 170
    move-result p1

    .line 171
    return p1
.end method
