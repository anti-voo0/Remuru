.class final enum Lorg/jsoup/parser/o0$h;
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
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p2}, Lorg/jsoup/parser/l;->u()C

    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x21

    .line 7
    if-eq v0, v1, :cond_2

    .line 9
    const/16 v1, 0x2f

    .line 11
    if-eq v0, v1, :cond_1

    .line 13
    const v1, 0xffff

    .line 16
    const/16 v2, 0x3c

    .line 18
    if-eq v0, v1, :cond_0

    .line 20
    invoke-virtual {p1, v2}, Lorg/jsoup/parser/n0;->l(C)V

    .line 23
    invoke-virtual {p2}, Lorg/jsoup/parser/l;->W0()V

    .line 26
    sget-object p2, Lorg/jsoup/parser/o0;->ScriptData:Lorg/jsoup/parser/o0;

    .line 28
    invoke-virtual {p1, p2}, Lorg/jsoup/parser/n0;->y(Lorg/jsoup/parser/o0;)V

    .line 31
    return-void

    .line 32
    :cond_0
    invoke-virtual {p1, v2}, Lorg/jsoup/parser/n0;->l(C)V

    .line 35
    invoke-virtual {p1, p0}, Lorg/jsoup/parser/n0;->s(Lorg/jsoup/parser/o0;)V

    .line 38
    sget-object p2, Lorg/jsoup/parser/o0;->Data:Lorg/jsoup/parser/o0;

    .line 40
    invoke-virtual {p1, p2}, Lorg/jsoup/parser/n0;->y(Lorg/jsoup/parser/o0;)V

    .line 43
    return-void

    .line 44
    :cond_1
    invoke-virtual {p1}, Lorg/jsoup/parser/n0;->j()V

    .line 47
    sget-object p2, Lorg/jsoup/parser/o0;->ScriptDataEndTagOpen:Lorg/jsoup/parser/o0;

    .line 49
    invoke-virtual {p1, p2}, Lorg/jsoup/parser/n0;->y(Lorg/jsoup/parser/o0;)V

    .line 52
    return-void

    .line 53
    :cond_2
    const-string p2, "<!"

    .line 55
    invoke-virtual {p1, p2}, Lorg/jsoup/parser/n0;->m(Ljava/lang/String;)V

    .line 58
    sget-object p2, Lorg/jsoup/parser/o0;->ScriptDataEscapeStart:Lorg/jsoup/parser/o0;

    .line 60
    invoke-virtual {p1, p2}, Lorg/jsoup/parser/n0;->y(Lorg/jsoup/parser/o0;)V

    .line 63
    return-void
.end method
