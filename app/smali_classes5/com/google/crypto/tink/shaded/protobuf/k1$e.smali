.class public abstract Lcom/google/crypto/tink/shaded/protobuf/k1$e;
.super Lcom/google/crypto/tink/shaded/protobuf/k1;
.source "GeneratedMessageLite.java"

# interfaces
.implements Lcom/google/crypto/tink/shaded/protobuf/k1$f;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/crypto/tink/shaded/protobuf/k1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "e"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/crypto/tink/shaded/protobuf/k1$e$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<MessageType:",
        "Lcom/google/crypto/tink/shaded/protobuf/k1$e<",
        "TMessageType;TBuilderType;>;BuilderType:",
        "Lcom/google/crypto/tink/shaded/protobuf/k1$d<",
        "TMessageType;TBuilderType;>;>",
        "Lcom/google/crypto/tink/shaded/protobuf/k1<",
        "TMessageType;TBuilderType;>;",
        "Lcom/google/crypto/tink/shaded/protobuf/k1$f<",
        "TMessageType;TBuilderType;>;"
    }
.end annotation


# instance fields
.field protected extensions:Lcom/google/crypto/tink/shaded/protobuf/e1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/crypto/tink/shaded/protobuf/e1<",
            "Lcom/google/crypto/tink/shaded/protobuf/k1$g;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/k1;-><init>()V

    .line 4
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/e1;->s()Lcom/google/crypto/tink/shaded/protobuf/e1;

    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/k1$e;->extensions:Lcom/google/crypto/tink/shaded/protobuf/e1;

    .line 10
    return-void
.end method

.method private P9(Lcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/k1$h;Lcom/google/crypto/tink/shaded/protobuf/u0;I)V
    .locals 7
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "input",
            "extension",
            "extensionRegistry",
            "typeId"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/crypto/tink/shaded/protobuf/z;",
            "Lcom/google/crypto/tink/shaded/protobuf/k1$h<",
            "**>;",
            "Lcom/google/crypto/tink/shaded/protobuf/u0;",
            "I)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    shl-int/lit8 v0, p4, 0x3

    .line 3
    or-int/lit8 v5, v0, 0x2

    .line 5
    move-object v1, p0

    .line 6
    move-object v2, p1

    .line 7
    move-object v4, p2

    .line 8
    move-object v3, p3

    .line 9
    move v6, p4

    .line 10
    invoke-direct/range {v1 .. v6}, Lcom/google/crypto/tink/shaded/protobuf/k1$e;->Z9(Lcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/u0;Lcom/google/crypto/tink/shaded/protobuf/k1$h;II)Z

    .line 13
    return-void
.end method

.method private V9(Lcom/google/crypto/tink/shaded/protobuf/u;Lcom/google/crypto/tink/shaded/protobuf/u0;Lcom/google/crypto/tink/shaded/protobuf/k1$h;)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "rawBytes",
            "extensionRegistry",
            "extension"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/crypto/tink/shaded/protobuf/u;",
            "Lcom/google/crypto/tink/shaded/protobuf/u0;",
            "Lcom/google/crypto/tink/shaded/protobuf/k1$h<",
            "**>;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/k1$e;->extensions:Lcom/google/crypto/tink/shaded/protobuf/e1;

    .line 3
    iget-object v1, p3, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->d:Lcom/google/crypto/tink/shaded/protobuf/k1$g;

    .line 5
    invoke-virtual {v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/e1;->u(Lcom/google/crypto/tink/shaded/protobuf/e1$c;)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-interface {v0}, Lcom/google/crypto/tink/shaded/protobuf/o2;->u1()Lcom/google/crypto/tink/shaded/protobuf/o2$a;

    .line 16
    move-result-object v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    :goto_0
    if-nez v0, :cond_1

    .line 21
    invoke-virtual {p3}, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->c()Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 24
    move-result-object v0

    .line 25
    invoke-interface {v0}, Lcom/google/crypto/tink/shaded/protobuf/o2;->N1()Lcom/google/crypto/tink/shaded/protobuf/o2$a;

    .line 28
    move-result-object v0

    .line 29
    :cond_1
    invoke-interface {v0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/o2$a;->v5(Lcom/google/crypto/tink/shaded/protobuf/u;Lcom/google/crypto/tink/shaded/protobuf/u0;)Lcom/google/crypto/tink/shaded/protobuf/o2$a;

    .line 32
    invoke-interface {v0}, Lcom/google/crypto/tink/shaded/protobuf/o2$a;->build()Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/k1$e;->Q9()Lcom/google/crypto/tink/shaded/protobuf/e1;

    .line 39
    move-result-object p2

    .line 40
    iget-object v0, p3, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->d:Lcom/google/crypto/tink/shaded/protobuf/k1$g;

    .line 42
    invoke-virtual {p3, p1}, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->j(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {p2, v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/e1;->P(Lcom/google/crypto/tink/shaded/protobuf/e1$c;Ljava/lang/Object;)V

    .line 49
    return-void
.end method

.method private W9(Lcom/google/crypto/tink/shaded/protobuf/o2;Lcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/u0;)V
    .locals 6
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "defaultInstance",
            "input",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<MessageType::",
            "Lcom/google/crypto/tink/shaded/protobuf/o2;",
            ">(TMessageType;",
            "Lcom/google/crypto/tink/shaded/protobuf/z;",
            "Lcom/google/crypto/tink/shaded/protobuf/u0;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    move-object v2, v1

    .line 4
    move-object v3, v2

    .line 5
    :cond_0
    :goto_0
    invoke-virtual {p2}, Lcom/google/crypto/tink/shaded/protobuf/z;->Z()I

    .line 8
    move-result v4

    .line 9
    if-nez v4, :cond_1

    .line 11
    goto :goto_1

    .line 12
    :cond_1
    sget v5, Lcom/google/crypto/tink/shaded/protobuf/w4;->s:I

    .line 14
    if-ne v4, v5, :cond_2

    .line 16
    invoke-virtual {p2}, Lcom/google/crypto/tink/shaded/protobuf/z;->a0()I

    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 22
    invoke-virtual {p3, p1, v0}, Lcom/google/crypto/tink/shaded/protobuf/u0;->c(Lcom/google/crypto/tink/shaded/protobuf/o2;I)Lcom/google/crypto/tink/shaded/protobuf/k1$h;

    .line 25
    move-result-object v3

    .line 26
    goto :goto_0

    .line 27
    :cond_2
    sget v5, Lcom/google/crypto/tink/shaded/protobuf/w4;->t:I

    .line 29
    if-ne v4, v5, :cond_4

    .line 31
    if-eqz v0, :cond_3

    .line 33
    if-eqz v3, :cond_3

    .line 35
    invoke-direct {p0, p2, v3, p3, v0}, Lcom/google/crypto/tink/shaded/protobuf/k1$e;->P9(Lcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/k1$h;Lcom/google/crypto/tink/shaded/protobuf/u0;I)V

    .line 38
    move-object v2, v1

    .line 39
    goto :goto_0

    .line 40
    :cond_3
    invoke-virtual {p2}, Lcom/google/crypto/tink/shaded/protobuf/z;->y()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 43
    move-result-object v2

    .line 44
    goto :goto_0

    .line 45
    :cond_4
    invoke-virtual {p2, v4}, Lcom/google/crypto/tink/shaded/protobuf/z;->h0(I)Z

    .line 48
    move-result v4

    .line 49
    if-nez v4, :cond_0

    .line 51
    :goto_1
    sget p1, Lcom/google/crypto/tink/shaded/protobuf/w4;->r:I

    .line 53
    invoke-virtual {p2, p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->a(I)V

    .line 56
    if-eqz v2, :cond_6

    .line 58
    if-eqz v0, :cond_6

    .line 60
    if-eqz v3, :cond_5

    .line 62
    invoke-direct {p0, v2, p3, v3}, Lcom/google/crypto/tink/shaded/protobuf/k1$e;->V9(Lcom/google/crypto/tink/shaded/protobuf/u;Lcom/google/crypto/tink/shaded/protobuf/u0;Lcom/google/crypto/tink/shaded/protobuf/k1$h;)V

    .line 65
    return-void

    .line 66
    :cond_5
    invoke-virtual {p0, v0, v2}, Lcom/google/crypto/tink/shaded/protobuf/k1;->g9(ILcom/google/crypto/tink/shaded/protobuf/u;)V

    .line 69
    :cond_6
    return-void
.end method

.method private Z9(Lcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/u0;Lcom/google/crypto/tink/shaded/protobuf/k1$h;II)Z
    .locals 6
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "input",
            "extensionRegistry",
            "extension",
            "tag",
            "fieldNumber"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/crypto/tink/shaded/protobuf/z;",
            "Lcom/google/crypto/tink/shaded/protobuf/u0;",
            "Lcom/google/crypto/tink/shaded/protobuf/k1$h<",
            "**>;II)Z"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p4, 0x7

    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x1

    .line 6
    if-nez p3, :cond_1

    .line 8
    :cond_0
    move v4, v2

    .line 9
    move v0, v3

    .line 10
    goto :goto_0

    .line 11
    :cond_1
    iget-object v4, p3, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->d:Lcom/google/crypto/tink/shaded/protobuf/k1$g;

    .line 13
    iget-object v4, v4, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->c:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 15
    invoke-static {v4, v2}, Lcom/google/crypto/tink/shaded/protobuf/e1;->A(Lcom/google/crypto/tink/shaded/protobuf/w4$b;Z)I

    .line 18
    move-result v4

    .line 19
    if-ne v0, v4, :cond_2

    .line 21
    move v0, v2

    .line 22
    move v4, v0

    .line 23
    goto :goto_0

    .line 24
    :cond_2
    iget-object v4, p3, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->d:Lcom/google/crypto/tink/shaded/protobuf/k1$g;

    .line 26
    iget-boolean v5, v4, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->d:Z

    .line 28
    if-eqz v5, :cond_0

    .line 30
    iget-object v4, v4, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->c:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 32
    invoke-virtual {v4}, Lcom/google/crypto/tink/shaded/protobuf/w4$b;->c()Z

    .line 35
    move-result v4

    .line 36
    if-eqz v4, :cond_0

    .line 38
    iget-object v4, p3, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->d:Lcom/google/crypto/tink/shaded/protobuf/k1$g;

    .line 40
    iget-object v4, v4, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->c:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 42
    if-ne v0, v1, :cond_0

    .line 44
    move v0, v2

    .line 45
    move v4, v3

    .line 46
    :goto_0
    if-eqz v0, :cond_3

    .line 48
    invoke-virtual {p0, p4, p1}, Lcom/google/crypto/tink/shaded/protobuf/k1;->L9(ILcom/google/crypto/tink/shaded/protobuf/z;)Z

    .line 51
    move-result p1

    .line 52
    return p1

    .line 53
    :cond_3
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/k1$e;->Q9()Lcom/google/crypto/tink/shaded/protobuf/e1;

    .line 56
    if-eqz v4, :cond_7

    .line 58
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->O()I

    .line 61
    move-result p2

    .line 62
    invoke-virtual {p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/z;->u(I)I

    .line 65
    move-result p2

    .line 66
    iget-object p4, p3, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->d:Lcom/google/crypto/tink/shaded/protobuf/k1$g;

    .line 68
    iget-object p4, p4, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->c:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 70
    sget-object p5, Lcom/google/crypto/tink/shaded/protobuf/w4$b;->ENUM:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 72
    if-ne p4, p5, :cond_5

    .line 74
    :goto_1
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->g()I

    .line 77
    move-result p4

    .line 78
    if-lez p4, :cond_6

    .line 80
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->A()I

    .line 83
    move-result p4

    .line 84
    iget-object p5, p3, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->d:Lcom/google/crypto/tink/shaded/protobuf/k1$g;

    .line 86
    iget-object p5, p5, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->a:Lcom/google/crypto/tink/shaded/protobuf/r1$d;

    .line 88
    invoke-interface {p5, p4}, Lcom/google/crypto/tink/shaded/protobuf/r1$d;->a(I)Lcom/google/crypto/tink/shaded/protobuf/r1$c;

    .line 91
    move-result-object p4

    .line 92
    if-nez p4, :cond_4

    .line 94
    return v3

    .line 95
    :cond_4
    iget-object p5, p0, Lcom/google/crypto/tink/shaded/protobuf/k1$e;->extensions:Lcom/google/crypto/tink/shaded/protobuf/e1;

    .line 97
    iget-object v0, p3, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->d:Lcom/google/crypto/tink/shaded/protobuf/k1$g;

    .line 99
    invoke-virtual {p3, p4}, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->j(Ljava/lang/Object;)Ljava/lang/Object;

    .line 102
    move-result-object p4

    .line 103
    invoke-virtual {p5, v0, p4}, Lcom/google/crypto/tink/shaded/protobuf/e1;->h(Lcom/google/crypto/tink/shaded/protobuf/e1$c;Ljava/lang/Object;)V

    .line 106
    goto :goto_1

    .line 107
    :cond_5
    :goto_2
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->g()I

    .line 110
    move-result p4

    .line 111
    if-lez p4, :cond_6

    .line 113
    iget-object p4, p3, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->d:Lcom/google/crypto/tink/shaded/protobuf/k1$g;

    .line 115
    iget-object p4, p4, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->c:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 117
    invoke-static {p1, p4, v2}, Lcom/google/crypto/tink/shaded/protobuf/e1;->O(Lcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/w4$b;Z)Ljava/lang/Object;

    .line 120
    move-result-object p4

    .line 121
    iget-object p5, p0, Lcom/google/crypto/tink/shaded/protobuf/k1$e;->extensions:Lcom/google/crypto/tink/shaded/protobuf/e1;

    .line 123
    iget-object v0, p3, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->d:Lcom/google/crypto/tink/shaded/protobuf/k1$g;

    .line 125
    invoke-virtual {p5, v0, p4}, Lcom/google/crypto/tink/shaded/protobuf/e1;->h(Lcom/google/crypto/tink/shaded/protobuf/e1$c;Ljava/lang/Object;)V

    .line 128
    goto :goto_2

    .line 129
    :cond_6
    invoke-virtual {p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/z;->t(I)V

    .line 132
    return v3

    .line 133
    :cond_7
    sget-object p4, Lcom/google/crypto/tink/shaded/protobuf/k1$a;->a:[I

    .line 135
    iget-object v0, p3, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->d:Lcom/google/crypto/tink/shaded/protobuf/k1$g;

    .line 137
    iget-object v0, v0, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->c:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 139
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/w4$b;->a()Lcom/google/crypto/tink/shaded/protobuf/w4$c;

    .line 142
    move-result-object v0

    .line 143
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 146
    move-result v0

    .line 147
    aget p4, p4, v0

    .line 149
    if-eq p4, v3, :cond_a

    .line 151
    if-eq p4, v1, :cond_8

    .line 153
    iget-object p2, p3, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->d:Lcom/google/crypto/tink/shaded/protobuf/k1$g;

    .line 155
    iget-object p2, p2, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->c:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 157
    invoke-static {p1, p2, v2}, Lcom/google/crypto/tink/shaded/protobuf/e1;->O(Lcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/w4$b;Z)Ljava/lang/Object;

    .line 160
    move-result-object p1

    .line 161
    goto :goto_5

    .line 162
    :cond_8
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->A()I

    .line 165
    move-result p1

    .line 166
    iget-object p2, p3, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->d:Lcom/google/crypto/tink/shaded/protobuf/k1$g;

    .line 168
    iget-object p2, p2, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->a:Lcom/google/crypto/tink/shaded/protobuf/r1$d;

    .line 170
    invoke-interface {p2, p1}, Lcom/google/crypto/tink/shaded/protobuf/r1$d;->a(I)Lcom/google/crypto/tink/shaded/protobuf/r1$c;

    .line 173
    move-result-object p2

    .line 174
    if-nez p2, :cond_9

    .line 176
    invoke-virtual {p0, p5, p1}, Lcom/google/crypto/tink/shaded/protobuf/k1;->i9(II)V

    .line 179
    return v3

    .line 180
    :cond_9
    move-object p1, p2

    .line 181
    goto :goto_5

    .line 182
    :cond_a
    iget-object p4, p3, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->d:Lcom/google/crypto/tink/shaded/protobuf/k1$g;

    .line 184
    iget-boolean p5, p4, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->d:Z

    .line 186
    if-nez p5, :cond_b

    .line 188
    iget-object p5, p0, Lcom/google/crypto/tink/shaded/protobuf/k1$e;->extensions:Lcom/google/crypto/tink/shaded/protobuf/e1;

    .line 190
    invoke-virtual {p5, p4}, Lcom/google/crypto/tink/shaded/protobuf/e1;->u(Lcom/google/crypto/tink/shaded/protobuf/e1$c;)Ljava/lang/Object;

    .line 193
    move-result-object p4

    .line 194
    check-cast p4, Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 196
    if-eqz p4, :cond_b

    .line 198
    invoke-interface {p4}, Lcom/google/crypto/tink/shaded/protobuf/o2;->u1()Lcom/google/crypto/tink/shaded/protobuf/o2$a;

    .line 201
    move-result-object p4

    .line 202
    goto :goto_3

    .line 203
    :cond_b
    const/4 p4, 0x0

    .line 204
    :goto_3
    if-nez p4, :cond_c

    .line 206
    invoke-virtual {p3}, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->c()Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 209
    move-result-object p4

    .line 210
    invoke-interface {p4}, Lcom/google/crypto/tink/shaded/protobuf/o2;->N1()Lcom/google/crypto/tink/shaded/protobuf/o2$a;

    .line 213
    move-result-object p4

    .line 214
    :cond_c
    iget-object p5, p3, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->d:Lcom/google/crypto/tink/shaded/protobuf/k1$g;

    .line 216
    iget-object p5, p5, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->c:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 218
    sget-object v0, Lcom/google/crypto/tink/shaded/protobuf/w4$b;->GROUP:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 220
    if-ne p5, v0, :cond_d

    .line 222
    invoke-virtual {p3}, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->d()I

    .line 225
    move-result p5

    .line 226
    invoke-virtual {p1, p5, p4, p2}, Lcom/google/crypto/tink/shaded/protobuf/z;->F(ILcom/google/crypto/tink/shaded/protobuf/o2$a;Lcom/google/crypto/tink/shaded/protobuf/u0;)V

    .line 229
    goto :goto_4

    .line 230
    :cond_d
    invoke-virtual {p1, p4, p2}, Lcom/google/crypto/tink/shaded/protobuf/z;->J(Lcom/google/crypto/tink/shaded/protobuf/o2$a;Lcom/google/crypto/tink/shaded/protobuf/u0;)V

    .line 233
    :goto_4
    invoke-interface {p4}, Lcom/google/crypto/tink/shaded/protobuf/o2$a;->build()Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 236
    move-result-object p1

    .line 237
    :goto_5
    iget-object p2, p3, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->d:Lcom/google/crypto/tink/shaded/protobuf/k1$g;

    .line 239
    iget-boolean p4, p2, Lcom/google/crypto/tink/shaded/protobuf/k1$g;->d:Z

    .line 241
    if-eqz p4, :cond_e

    .line 243
    iget-object p4, p0, Lcom/google/crypto/tink/shaded/protobuf/k1$e;->extensions:Lcom/google/crypto/tink/shaded/protobuf/e1;

    .line 245
    invoke-virtual {p3, p1}, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->j(Ljava/lang/Object;)Ljava/lang/Object;

    .line 248
    move-result-object p1

    .line 249
    invoke-virtual {p4, p2, p1}, Lcom/google/crypto/tink/shaded/protobuf/e1;->h(Lcom/google/crypto/tink/shaded/protobuf/e1$c;Ljava/lang/Object;)V

    .line 252
    return v3

    .line 253
    :cond_e
    iget-object p4, p0, Lcom/google/crypto/tink/shaded/protobuf/k1$e;->extensions:Lcom/google/crypto/tink/shaded/protobuf/e1;

    .line 255
    invoke-virtual {p3, p1}, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->j(Ljava/lang/Object;)Ljava/lang/Object;

    .line 258
    move-result-object p1

    .line 259
    invoke-virtual {p4, p2, p1}, Lcom/google/crypto/tink/shaded/protobuf/e1;->P(Lcom/google/crypto/tink/shaded/protobuf/e1$c;Ljava/lang/Object;)V

    .line 262
    return v3
.end method

.method private ca(Lcom/google/crypto/tink/shaded/protobuf/k1$h;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "extension"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/crypto/tink/shaded/protobuf/k1$h<",
            "TMessageType;*>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->h()Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/k1;->X8()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 8
    move-result-object v0

    .line 9
    if-ne p1, v0, :cond_0

    .line 11
    return-void

    .line 12
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 14
    const-string v0, "This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings."

    .line 16
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 19
    throw p1
.end method


# virtual methods
.method public final I7(Lcom/google/crypto/tink/shaded/protobuf/s0;)I
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "extension"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<Type:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/google/crypto/tink/shaded/protobuf/s0<",
            "TMessageType;",
            "Ljava/util/List<",
            "TType;>;>;)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    check-cast p1, Lcom/google/crypto/tink/shaded/protobuf/k1$h;

    .line 6
    invoke-direct {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/k1$e;->ca(Lcom/google/crypto/tink/shaded/protobuf/k1$h;)V

    .line 9
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/k1$e;->extensions:Lcom/google/crypto/tink/shaded/protobuf/e1;

    .line 11
    iget-object p1, p1, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->d:Lcom/google/crypto/tink/shaded/protobuf/k1$g;

    .line 13
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/e1;->y(Lcom/google/crypto/tink/shaded/protobuf/e1$c;)I

    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public bridge synthetic N1()Lcom/google/crypto/tink/shaded/protobuf/o2$a;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/k1;->p9()Lcom/google/crypto/tink/shaded/protobuf/k1$b;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final N3(Lcom/google/crypto/tink/shaded/protobuf/s0;I)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10,
            0x10
        }
        names = {
            "extension",
            "index"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<Type:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/google/crypto/tink/shaded/protobuf/s0<",
            "TMessageType;",
            "Ljava/util/List<",
            "TType;>;>;I)TType;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    check-cast p1, Lcom/google/crypto/tink/shaded/protobuf/k1$h;

    .line 6
    invoke-direct {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/k1$e;->ca(Lcom/google/crypto/tink/shaded/protobuf/k1$h;)V

    .line 9
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/k1$e;->extensions:Lcom/google/crypto/tink/shaded/protobuf/e1;

    .line 11
    iget-object v1, p1, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->d:Lcom/google/crypto/tink/shaded/protobuf/k1$g;

    .line 13
    invoke-virtual {v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/e1;->x(Lcom/google/crypto/tink/shaded/protobuf/e1$c;I)Ljava/lang/Object;

    .line 16
    move-result-object p2

    .line 17
    invoke-virtual {p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->i(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method

.method Q9()Lcom/google/crypto/tink/shaded/protobuf/e1;
    .locals 1
    .annotation build Lcom/google/crypto/tink/shaded/protobuf/x;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/crypto/tink/shaded/protobuf/e1<",
            "Lcom/google/crypto/tink/shaded/protobuf/k1$g;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/k1$e;->extensions:Lcom/google/crypto/tink/shaded/protobuf/e1;

    .line 3
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/e1;->D()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/k1$e;->extensions:Lcom/google/crypto/tink/shaded/protobuf/e1;

    .line 11
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/e1;->k()Lcom/google/crypto/tink/shaded/protobuf/e1;

    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/k1$e;->extensions:Lcom/google/crypto/tink/shaded/protobuf/e1;

    .line 17
    :cond_0
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/k1$e;->extensions:Lcom/google/crypto/tink/shaded/protobuf/e1;

    .line 19
    return-object v0
.end method

.method protected R9()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/k1$e;->extensions:Lcom/google/crypto/tink/shaded/protobuf/e1;

    .line 3
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/e1;->E()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method protected S9()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/k1$e;->extensions:Lcom/google/crypto/tink/shaded/protobuf/e1;

    .line 3
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/e1;->z()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method protected T9()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/k1$e;->extensions:Lcom/google/crypto/tink/shaded/protobuf/e1;

    .line 3
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/e1;->v()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public bridge synthetic U0()Lcom/google/crypto/tink/shaded/protobuf/o2;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/k1;->X8()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method protected final U9(Lcom/google/crypto/tink/shaded/protobuf/k1$e;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "other"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TMessageType;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/k1$e;->extensions:Lcom/google/crypto/tink/shaded/protobuf/e1;

    .line 3
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/e1;->D()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/k1$e;->extensions:Lcom/google/crypto/tink/shaded/protobuf/e1;

    .line 11
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/e1;->k()Lcom/google/crypto/tink/shaded/protobuf/e1;

    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/k1$e;->extensions:Lcom/google/crypto/tink/shaded/protobuf/e1;

    .line 17
    :cond_0
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/k1$e;->extensions:Lcom/google/crypto/tink/shaded/protobuf/e1;

    .line 19
    iget-object p1, p1, Lcom/google/crypto/tink/shaded/protobuf/k1$e;->extensions:Lcom/google/crypto/tink/shaded/protobuf/e1;

    .line 21
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/e1;->K(Lcom/google/crypto/tink/shaded/protobuf/e1;)V

    .line 24
    return-void
.end method

.method protected X9()Lcom/google/crypto/tink/shaded/protobuf/k1$e$a;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/crypto/tink/shaded/protobuf/k1$e<",
            "TMessageType;TBuilderType;>.a;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/crypto/tink/shaded/protobuf/k1$e$a;

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-direct {v0, p0, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/k1$e$a;-><init>(Lcom/google/crypto/tink/shaded/protobuf/k1$e;ZLcom/google/crypto/tink/shaded/protobuf/k1$a;)V

    .line 8
    return-object v0
.end method

.method protected Y9()Lcom/google/crypto/tink/shaded/protobuf/k1$e$a;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/crypto/tink/shaded/protobuf/k1$e<",
            "TMessageType;TBuilderType;>.a;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/crypto/tink/shaded/protobuf/k1$e$a;

    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-direct {v0, p0, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/k1$e$a;-><init>(Lcom/google/crypto/tink/shaded/protobuf/k1$e;ZLcom/google/crypto/tink/shaded/protobuf/k1$a;)V

    .line 8
    return-object v0
.end method

.method protected aa(Lcom/google/crypto/tink/shaded/protobuf/o2;Lcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/u0;I)Z
    .locals 6
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "defaultInstance",
            "input",
            "extensionRegistry",
            "tag"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<MessageType::",
            "Lcom/google/crypto/tink/shaded/protobuf/o2;",
            ">(TMessageType;",
            "Lcom/google/crypto/tink/shaded/protobuf/z;",
            "Lcom/google/crypto/tink/shaded/protobuf/u0;",
            "I)Z"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    ushr-int/lit8 v5, p4, 0x3

    .line 3
    invoke-virtual {p3, p1, v5}, Lcom/google/crypto/tink/shaded/protobuf/u0;->c(Lcom/google/crypto/tink/shaded/protobuf/o2;I)Lcom/google/crypto/tink/shaded/protobuf/k1$h;

    .line 6
    move-result-object v3

    .line 7
    move-object v0, p0

    .line 8
    move-object v1, p2

    .line 9
    move-object v2, p3

    .line 10
    move v4, p4

    .line 11
    invoke-direct/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/k1$e;->Z9(Lcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/u0;Lcom/google/crypto/tink/shaded/protobuf/k1$h;II)Z

    .line 14
    move-result p1

    .line 15
    return p1
.end method

.method protected ba(Lcom/google/crypto/tink/shaded/protobuf/o2;Lcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/u0;I)Z
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "defaultInstance",
            "input",
            "extensionRegistry",
            "tag"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<MessageType::",
            "Lcom/google/crypto/tink/shaded/protobuf/o2;",
            ">(TMessageType;",
            "Lcom/google/crypto/tink/shaded/protobuf/z;",
            "Lcom/google/crypto/tink/shaded/protobuf/u0;",
            "I)Z"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    sget v0, Lcom/google/crypto/tink/shaded/protobuf/w4;->q:I

    .line 3
    if-ne p4, v0, :cond_0

    .line 5
    invoke-direct {p0, p1, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/k1$e;->W9(Lcom/google/crypto/tink/shaded/protobuf/o2;Lcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/u0;)V

    .line 8
    const/4 p1, 0x1

    .line 9
    return p1

    .line 10
    :cond_0
    and-int/lit8 v0, p4, 0x7

    .line 12
    const/4 v1, 0x2

    .line 13
    if-ne v0, v1, :cond_1

    .line 15
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/google/crypto/tink/shaded/protobuf/k1$e;->aa(Lcom/google/crypto/tink/shaded/protobuf/o2;Lcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/u0;I)Z

    .line 18
    move-result p1

    .line 19
    return p1

    .line 20
    :cond_1
    invoke-virtual {p2, p4}, Lcom/google/crypto/tink/shaded/protobuf/z;->h0(I)Z

    .line 23
    move-result p1

    .line 24
    return p1
.end method

.method public final f3(Lcom/google/crypto/tink/shaded/protobuf/s0;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "extension"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<Type:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/google/crypto/tink/shaded/protobuf/s0<",
            "TMessageType;TType;>;)TType;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    check-cast p1, Lcom/google/crypto/tink/shaded/protobuf/k1$h;

    .line 6
    invoke-direct {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/k1$e;->ca(Lcom/google/crypto/tink/shaded/protobuf/k1$h;)V

    .line 9
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/k1$e;->extensions:Lcom/google/crypto/tink/shaded/protobuf/e1;

    .line 11
    iget-object v1, p1, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->d:Lcom/google/crypto/tink/shaded/protobuf/k1$g;

    .line 13
    invoke-virtual {v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/e1;->u(Lcom/google/crypto/tink/shaded/protobuf/e1$c;)Ljava/lang/Object;

    .line 16
    move-result-object v0

    .line 17
    if-nez v0, :cond_0

    .line 19
    iget-object p1, p1, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->b:Ljava/lang/Object;

    .line 21
    return-object p1

    .line 22
    :cond_0
    invoke-virtual {p1, v0}, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public final n4(Lcom/google/crypto/tink/shaded/protobuf/s0;)Z
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "extension"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<Type:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/google/crypto/tink/shaded/protobuf/s0<",
            "TMessageType;TType;>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    check-cast p1, Lcom/google/crypto/tink/shaded/protobuf/k1$h;

    .line 6
    invoke-direct {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/k1$e;->ca(Lcom/google/crypto/tink/shaded/protobuf/k1$h;)V

    .line 9
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/k1$e;->extensions:Lcom/google/crypto/tink/shaded/protobuf/e1;

    .line 11
    iget-object p1, p1, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->d:Lcom/google/crypto/tink/shaded/protobuf/k1$g;

    .line 13
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/e1;->B(Lcom/google/crypto/tink/shaded/protobuf/e1$c;)Z

    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public bridge synthetic u1()Lcom/google/crypto/tink/shaded/protobuf/o2$a;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/k1;->O9()Lcom/google/crypto/tink/shaded/protobuf/k1$b;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
