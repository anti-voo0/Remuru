.class final enum Lorg/jsoup/parser/n$j;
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
    const-string v0, "html"

    .line 3
    invoke-virtual {p2, v0}, Lorg/jsoup/parser/m;->Z(Ljava/lang/String;)Lorg/jsoup/nodes/o;

    .line 6
    move-result-object v1

    .line 7
    invoke-static {p1}, Lorg/jsoup/parser/n;->c(Lorg/jsoup/parser/j0;)Z

    .line 10
    move-result v2

    .line 11
    if-eqz v2, :cond_1

    .line 13
    if-eqz v1, :cond_0

    .line 15
    check-cast p1, Lorg/jsoup/parser/j0$c;

    .line 17
    invoke-virtual {p2, p1, v1}, Lorg/jsoup/parser/m;->n0(Lorg/jsoup/parser/j0$c;Lorg/jsoup/nodes/o;)V

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    sget-object v0, Lorg/jsoup/parser/n;->InBody:Lorg/jsoup/parser/n;

    .line 23
    invoke-virtual {p2, p1, v0}, Lorg/jsoup/parser/m;->R0(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/n;)Z

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    invoke-virtual {p1}, Lorg/jsoup/parser/j0;->k()Z

    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_2

    .line 33
    check-cast p1, Lorg/jsoup/parser/j0$d;

    .line 35
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/m;->o0(Lorg/jsoup/parser/j0$d;)V

    .line 38
    goto :goto_0

    .line 39
    :cond_2
    invoke-virtual {p1}, Lorg/jsoup/parser/j0;->l()Z

    .line 42
    move-result v2

    .line 43
    const/4 v3, 0x0

    .line 44
    if-eqz v2, :cond_3

    .line 46
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/m;->P(Lorg/jsoup/parser/n;)V

    .line 49
    return v3

    .line 50
    :cond_3
    invoke-virtual {p1}, Lorg/jsoup/parser/j0;->o()Z

    .line 53
    move-result v2

    .line 54
    if-eqz v2, :cond_4

    .line 56
    move-object v2, p1

    .line 57
    check-cast v2, Lorg/jsoup/parser/j0$h;

    .line 59
    invoke-virtual {v2}, Lorg/jsoup/parser/j0$i;->J()Ljava/lang/String;

    .line 62
    move-result-object v2

    .line 63
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 66
    move-result v2

    .line 67
    if-eqz v2, :cond_4

    .line 69
    sget-object v0, Lorg/jsoup/parser/n;->InBody:Lorg/jsoup/parser/n;

    .line 71
    invoke-virtual {p2, p1, v0}, Lorg/jsoup/parser/m;->R0(Lorg/jsoup/parser/j0;Lorg/jsoup/parser/n;)Z

    .line 74
    move-result p1

    .line 75
    return p1

    .line 76
    :cond_4
    invoke-virtual {p1}, Lorg/jsoup/parser/j0;->n()Z

    .line 79
    move-result v2

    .line 80
    if-eqz v2, :cond_7

    .line 82
    move-object v2, p1

    .line 83
    check-cast v2, Lorg/jsoup/parser/j0$g;

    .line 85
    invoke-virtual {v2}, Lorg/jsoup/parser/j0$i;->J()Ljava/lang/String;

    .line 88
    move-result-object v2

    .line 89
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 92
    move-result v0

    .line 93
    if-eqz v0, :cond_7

    .line 95
    invoke-virtual {p2}, Lorg/jsoup/parser/m;->x0()Z

    .line 98
    move-result p1

    .line 99
    if-eqz p1, :cond_5

    .line 101
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/m;->P(Lorg/jsoup/parser/n;)V

    .line 104
    return v3

    .line 105
    :cond_5
    if-eqz v1, :cond_6

    .line 107
    invoke-virtual {p2, v1, v3}, Lorg/jsoup/parser/p0;->C(Lorg/jsoup/nodes/v;Z)V

    .line 110
    :cond_6
    sget-object p1, Lorg/jsoup/parser/n;->AfterAfterBody:Lorg/jsoup/parser/n;

    .line 112
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/m;->k1(Lorg/jsoup/parser/n;)V

    .line 115
    goto :goto_0

    .line 116
    :cond_7
    invoke-virtual {p1}, Lorg/jsoup/parser/j0;->m()Z

    .line 119
    move-result v0

    .line 120
    if-eqz v0, :cond_8

    .line 122
    :goto_0
    const/4 p1, 0x1

    .line 123
    return p1

    .line 124
    :cond_8
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/m;->P(Lorg/jsoup/parser/n;)V

    .line 127
    invoke-virtual {p2}, Lorg/jsoup/parser/m;->c1()V

    .line 130
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/m;->t(Lorg/jsoup/parser/j0;)Z

    .line 133
    move-result p1

    .line 134
    return p1
.end method
