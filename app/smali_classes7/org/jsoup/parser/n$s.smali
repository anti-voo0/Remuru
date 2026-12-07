.class final enum Lorg/jsoup/parser/n$s;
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
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {p1}, Lorg/jsoup/parser/j0;->k()Z

    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_1

    .line 19
    check-cast p1, Lorg/jsoup/parser/j0$d;

    .line 21
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/m;->o0(Lorg/jsoup/parser/j0$d;)V

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    invoke-virtual {p1}, Lorg/jsoup/parser/j0;->l()Z

    .line 28
    move-result v0

    .line 29
    const/4 v1, 0x0

    .line 30
    if-eqz v0, :cond_2

    .line 32
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/m;->P(Lorg/jsoup/parser/n;)V

    .line 35
    return v1

    .line 36
    :cond_2
    invoke-virtual {p1}, Lorg/jsoup/parser/j0;->o()Z

    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_3

    .line 42
    move-object v0, p1

    .line 43
    check-cast v0, Lorg/jsoup/parser/j0$h;

    .line 45
    invoke-virtual {v0}, Lorg/jsoup/parser/j0$i;->J()Ljava/lang/String;

    .line 48
    move-result-object v0

    .line 49
    const-string v2, "html"

    .line 51
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 54
    move-result v0

    .line 55
    if-eqz v0, :cond_3

    .line 57
    sget-object v0, Lorg/jsoup/parser/n;->InBody:Lorg/jsoup/parser/n;

    .line 59
    invoke-virtual {v0, p1, p2}, Lorg/jsoup/parser/n;->i(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/m;)Z

    .line 62
    move-result p1

    .line 63
    return p1

    .line 64
    :cond_3
    invoke-virtual {p1}, Lorg/jsoup/parser/j0;->o()Z

    .line 67
    move-result v0

    .line 68
    const-string v2, "head"

    .line 70
    if-eqz v0, :cond_4

    .line 72
    move-object v0, p1

    .line 73
    check-cast v0, Lorg/jsoup/parser/j0$h;

    .line 75
    invoke-virtual {v0}, Lorg/jsoup/parser/j0$i;->J()Ljava/lang/String;

    .line 78
    move-result-object v3

    .line 79
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 82
    move-result v3

    .line 83
    if-eqz v3, :cond_4

    .line 85
    invoke-virtual {p2, v0}, Lorg/jsoup/parser/m;->p0(Lorg/jsoup/parser/j0$h;)Lorg/jsoup/nodes/o;

    .line 88
    move-result-object p1

    .line 89
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/m;->h1(Lorg/jsoup/nodes/o;)V

    .line 92
    sget-object p1, Lorg/jsoup/parser/n;->InHead:Lorg/jsoup/parser/n;

    .line 94
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/m;->k1(Lorg/jsoup/parser/n;)V

    .line 97
    :goto_0
    const/4 p1, 0x1

    .line 98
    return p1

    .line 99
    :cond_4
    invoke-virtual {p1}, Lorg/jsoup/parser/j0;->n()Z

    .line 102
    move-result v0

    .line 103
    if-eqz v0, :cond_5

    .line 105
    move-object v0, p1

    .line 106
    check-cast v0, Lorg/jsoup/parser/j0$g;

    .line 108
    invoke-virtual {v0}, Lorg/jsoup/parser/j0$i;->J()Ljava/lang/String;

    .line 111
    move-result-object v0

    .line 112
    sget-object v3, Lorg/jsoup/parser/n$z;->e:[Ljava/lang/String;

    .line 114
    invoke-static {v0, v3}, Lorg/jsoup/internal/w;->g(Ljava/lang/String;[Ljava/lang/String;)Z

    .line 117
    move-result v0

    .line 118
    if-eqz v0, :cond_5

    .line 120
    invoke-virtual {p2, v2}, Lorg/jsoup/parser/p0;->v(Ljava/lang/String;)Z

    .line 123
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/m;->t(Lorg/jsoup/parser/j0;)Z

    .line 126
    move-result p1

    .line 127
    return p1

    .line 128
    :cond_5
    invoke-virtual {p1}, Lorg/jsoup/parser/j0;->n()Z

    .line 131
    move-result v0

    .line 132
    if-eqz v0, :cond_6

    .line 134
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/m;->P(Lorg/jsoup/parser/n;)V

    .line 137
    return v1

    .line 138
    :cond_6
    invoke-virtual {p2, v2}, Lorg/jsoup/parser/p0;->v(Ljava/lang/String;)Z

    .line 141
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/m;->t(Lorg/jsoup/parser/j0;)Z

    .line 144
    move-result p1

    .line 145
    return p1
.end method
