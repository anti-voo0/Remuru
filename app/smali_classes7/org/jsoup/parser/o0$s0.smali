.class final enum Lorg/jsoup/parser/o0$s0;
.super Lorg/jsoup/parser/o0;
.source "TokeniserState.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/jsoup/parser/o0;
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
.method j(Lorg/jsoup/parser/n0;Lorg/jsoup/parser/l;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p2}, Lorg/jsoup/parser/l;->u()C

    .line 4
    move-result p2

    .line 5
    const-string v0, "--"

    .line 7
    if-eqz p2, :cond_4

    .line 9
    const/16 v1, 0x21

    .line 11
    if-eq p2, v1, :cond_3

    .line 13
    const/16 v1, 0x2d

    .line 15
    if-eq p2, v1, :cond_2

    .line 17
    const/16 v1, 0x3e

    .line 19
    if-eq p2, v1, :cond_1

    .line 21
    const v1, 0xffff

    .line 24
    if-eq p2, v1, :cond_0

    .line 26
    iget-object v1, p1, Lorg/jsoup/parser/n0;->m:Lorg/jsoup/parser/j0$d;

    .line 28
    invoke-virtual {v1, v0}, Lorg/jsoup/parser/j0$d;->u(Ljava/lang/String;)Lorg/jsoup/parser/j0$d;

    .line 31
    invoke-virtual {v1, p2}, Lorg/jsoup/parser/j0$d;->t(C)Lorg/jsoup/parser/j0$d;

    .line 34
    sget-object p2, Lorg/jsoup/parser/o0;->Comment:Lorg/jsoup/parser/o0;

    .line 36
    invoke-virtual {p1, p2}, Lorg/jsoup/parser/n0;->y(Lorg/jsoup/parser/o0;)V

    .line 39
    return-void

    .line 40
    :cond_0
    invoke-virtual {p1, p0}, Lorg/jsoup/parser/n0;->s(Lorg/jsoup/parser/o0;)V

    .line 43
    invoke-virtual {p1}, Lorg/jsoup/parser/n0;->p()V

    .line 46
    sget-object p2, Lorg/jsoup/parser/o0;->Data:Lorg/jsoup/parser/o0;

    .line 48
    invoke-virtual {p1, p2}, Lorg/jsoup/parser/n0;->y(Lorg/jsoup/parser/o0;)V

    .line 51
    return-void

    .line 52
    :cond_1
    invoke-virtual {p1}, Lorg/jsoup/parser/n0;->p()V

    .line 55
    sget-object p2, Lorg/jsoup/parser/o0;->Data:Lorg/jsoup/parser/o0;

    .line 57
    invoke-virtual {p1, p2}, Lorg/jsoup/parser/n0;->y(Lorg/jsoup/parser/o0;)V

    .line 60
    return-void

    .line 61
    :cond_2
    iget-object p1, p1, Lorg/jsoup/parser/n0;->m:Lorg/jsoup/parser/j0$d;

    .line 63
    invoke-virtual {p1, v1}, Lorg/jsoup/parser/j0$d;->t(C)Lorg/jsoup/parser/j0$d;

    .line 66
    return-void

    .line 67
    :cond_3
    sget-object p2, Lorg/jsoup/parser/o0;->CommentEndBang:Lorg/jsoup/parser/o0;

    .line 69
    invoke-virtual {p1, p2}, Lorg/jsoup/parser/n0;->y(Lorg/jsoup/parser/o0;)V

    .line 72
    return-void

    .line 73
    :cond_4
    invoke-virtual {p1, p0}, Lorg/jsoup/parser/n0;->v(Lorg/jsoup/parser/o0;)V

    .line 76
    iget-object p2, p1, Lorg/jsoup/parser/n0;->m:Lorg/jsoup/parser/j0$d;

    .line 78
    invoke-virtual {p2, v0}, Lorg/jsoup/parser/j0$d;->u(Ljava/lang/String;)Lorg/jsoup/parser/j0$d;

    .line 81
    const v0, 0xfffd

    .line 84
    invoke-virtual {p2, v0}, Lorg/jsoup/parser/j0$d;->t(C)Lorg/jsoup/parser/j0$d;

    .line 87
    sget-object p2, Lorg/jsoup/parser/o0;->Comment:Lorg/jsoup/parser/o0;

    .line 89
    invoke-virtual {p1, p2}, Lorg/jsoup/parser/n0;->y(Lorg/jsoup/parser/o0;)V

    .line 92
    return-void
.end method
