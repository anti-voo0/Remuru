.class final Lcom/google/crypto/tink/shaded/protobuf/s2;
.super Ljava/lang/Object;
.source "MessageSetSchema.java"

# interfaces
.implements Lcom/google/crypto/tink/shaded/protobuf/o3;


# annotations
.annotation runtime Lcom/google/crypto/tink/shaded/protobuf/y;
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/google/crypto/tink/shaded/protobuf/o3<",
        "TT;>;"
    }
.end annotation


# instance fields
.field private final a:Lcom/google/crypto/tink/shaded/protobuf/o2;

.field private final b:Lcom/google/crypto/tink/shaded/protobuf/n4;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/crypto/tink/shaded/protobuf/n4<",
            "**>;"
        }
    .end annotation
.end field

.field private final c:Z

.field private final d:Lcom/google/crypto/tink/shaded/protobuf/v0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/crypto/tink/shaded/protobuf/v0<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>(Lcom/google/crypto/tink/shaded/protobuf/n4;Lcom/google/crypto/tink/shaded/protobuf/v0;Lcom/google/crypto/tink/shaded/protobuf/o2;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "unknownFieldSchema",
            "extensionSchema",
            "defaultInstance"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/crypto/tink/shaded/protobuf/n4<",
            "**>;",
            "Lcom/google/crypto/tink/shaded/protobuf/v0<",
            "*>;",
            "Lcom/google/crypto/tink/shaded/protobuf/o2;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/s2;->b:Lcom/google/crypto/tink/shaded/protobuf/n4;

    .line 6
    invoke-virtual {p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/v0;->e(Lcom/google/crypto/tink/shaded/protobuf/o2;)Z

    .line 9
    move-result p1

    .line 10
    iput-boolean p1, p0, Lcom/google/crypto/tink/shaded/protobuf/s2;->c:Z

    .line 12
    iput-object p2, p0, Lcom/google/crypto/tink/shaded/protobuf/s2;->d:Lcom/google/crypto/tink/shaded/protobuf/v0;

    .line 14
    iput-object p3, p0, Lcom/google/crypto/tink/shaded/protobuf/s2;->a:Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 16
    return-void
.end method

.method private i(Lcom/google/crypto/tink/shaded/protobuf/n4;Ljava/lang/Object;)I
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "schema",
            "message"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<UT:",
            "Ljava/lang/Object;",
            "UB:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/google/crypto/tink/shaded/protobuf/n4<",
            "TUT;TUB;>;TT;)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/n4;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/n4;->i(Ljava/lang/Object;)I

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method private j(Lcom/google/crypto/tink/shaded/protobuf/n4;Lcom/google/crypto/tink/shaded/protobuf/v0;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/m3;Lcom/google/crypto/tink/shaded/protobuf/u0;)V
    .locals 8
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "unknownFieldSchema",
            "extensionSchema",
            "message",
            "reader",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<UT:",
            "Ljava/lang/Object;",
            "UB:",
            "Ljava/lang/Object;",
            "ET::",
            "Lcom/google/crypto/tink/shaded/protobuf/e1$c<",
            "TET;>;>(",
            "Lcom/google/crypto/tink/shaded/protobuf/n4<",
            "TUT;TUB;>;",
            "Lcom/google/crypto/tink/shaded/protobuf/v0<",
            "TET;>;TT;",
            "Lcom/google/crypto/tink/shaded/protobuf/m3;",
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
    invoke-virtual {p1, p3}, Lcom/google/crypto/tink/shaded/protobuf/n4;->f(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    move-result-object v7

    .line 5
    invoke-virtual {p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/v0;->d(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/e1;

    .line 8
    move-result-object v5

    .line 9
    :goto_0
    :try_start_0
    invoke-interface {p4}, Lcom/google/crypto/tink/shaded/protobuf/m3;->m()I

    .line 12
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 13
    const v1, 0x7fffffff

    .line 16
    if-ne v0, v1, :cond_0

    .line 18
    invoke-virtual {p1, p3, v7}, Lcom/google/crypto/tink/shaded/protobuf/n4;->o(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 21
    return-void

    .line 22
    :cond_0
    move-object v1, p0

    .line 23
    move-object v6, p1

    .line 24
    move-object v4, p2

    .line 25
    move-object v2, p4

    .line 26
    move-object v3, p5

    .line 27
    :try_start_1
    invoke-direct/range {v1 .. v7}, Lcom/google/crypto/tink/shaded/protobuf/s2;->l(Lcom/google/crypto/tink/shaded/protobuf/m3;Lcom/google/crypto/tink/shaded/protobuf/u0;Lcom/google/crypto/tink/shaded/protobuf/v0;Lcom/google/crypto/tink/shaded/protobuf/e1;Lcom/google/crypto/tink/shaded/protobuf/n4;Ljava/lang/Object;)Z

    .line 30
    move-result p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 31
    if-eqz p1, :cond_1

    .line 33
    move-object p4, v2

    .line 34
    move-object p5, v3

    .line 35
    move-object p2, v4

    .line 36
    move-object p1, v6

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    invoke-virtual {v6, p3, v7}, Lcom/google/crypto/tink/shaded/protobuf/n4;->o(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 41
    return-void

    .line 42
    :catchall_0
    move-exception v0

    .line 43
    :goto_1
    move-object p1, v0

    .line 44
    goto :goto_2

    .line 45
    :catchall_1
    move-exception v0

    .line 46
    move-object v6, p1

    .line 47
    goto :goto_1

    .line 48
    :goto_2
    invoke-virtual {v6, p3, v7}, Lcom/google/crypto/tink/shaded/protobuf/n4;->o(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 51
    throw p1
.end method

.method static k(Lcom/google/crypto/tink/shaded/protobuf/n4;Lcom/google/crypto/tink/shaded/protobuf/v0;Lcom/google/crypto/tink/shaded/protobuf/o2;)Lcom/google/crypto/tink/shaded/protobuf/s2;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "unknownFieldSchema",
            "extensionSchema",
            "defaultInstance"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/google/crypto/tink/shaded/protobuf/n4<",
            "**>;",
            "Lcom/google/crypto/tink/shaded/protobuf/v0<",
            "*>;",
            "Lcom/google/crypto/tink/shaded/protobuf/o2;",
            ")",
            "Lcom/google/crypto/tink/shaded/protobuf/s2<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/crypto/tink/shaded/protobuf/s2;

    .line 3
    invoke-direct {v0, p0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/s2;-><init>(Lcom/google/crypto/tink/shaded/protobuf/n4;Lcom/google/crypto/tink/shaded/protobuf/v0;Lcom/google/crypto/tink/shaded/protobuf/o2;)V

    .line 6
    return-object v0
.end method

.method private l(Lcom/google/crypto/tink/shaded/protobuf/m3;Lcom/google/crypto/tink/shaded/protobuf/u0;Lcom/google/crypto/tink/shaded/protobuf/v0;Lcom/google/crypto/tink/shaded/protobuf/e1;Lcom/google/crypto/tink/shaded/protobuf/n4;Ljava/lang/Object;)Z
    .locals 6
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "reader",
            "extensionRegistry",
            "extensionSchema",
            "extensions",
            "unknownFieldSchema",
            "unknownFields"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<UT:",
            "Ljava/lang/Object;",
            "UB:",
            "Ljava/lang/Object;",
            "ET::",
            "Lcom/google/crypto/tink/shaded/protobuf/e1$c<",
            "TET;>;>(",
            "Lcom/google/crypto/tink/shaded/protobuf/m3;",
            "Lcom/google/crypto/tink/shaded/protobuf/u0;",
            "Lcom/google/crypto/tink/shaded/protobuf/v0<",
            "TET;>;",
            "Lcom/google/crypto/tink/shaded/protobuf/e1<",
            "TET;>;",
            "Lcom/google/crypto/tink/shaded/protobuf/n4<",
            "TUT;TUB;>;TUB;)Z"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/google/crypto/tink/shaded/protobuf/m3;->getTag()I

    .line 4
    move-result v0

    .line 5
    sget v1, Lcom/google/crypto/tink/shaded/protobuf/w4;->q:I

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x1

    .line 9
    if-eq v0, v1, :cond_2

    .line 11
    and-int/lit8 v1, v0, 0x7

    .line 13
    const/4 v4, 0x2

    .line 14
    if-ne v1, v4, :cond_1

    .line 16
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/s2;->a:Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 18
    ushr-int/lit8 v0, v0, 0x3

    .line 20
    invoke-virtual {p3, p2, v1, v0}, Lcom/google/crypto/tink/shaded/protobuf/v0;->b(Lcom/google/crypto/tink/shaded/protobuf/u0;Lcom/google/crypto/tink/shaded/protobuf/o2;I)Ljava/lang/Object;

    .line 23
    move-result-object v0

    .line 24
    if-eqz v0, :cond_0

    .line 26
    invoke-virtual {p3, p1, v0, p2, p4}, Lcom/google/crypto/tink/shaded/protobuf/v0;->h(Lcom/google/crypto/tink/shaded/protobuf/m3;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/u0;Lcom/google/crypto/tink/shaded/protobuf/e1;)V

    .line 29
    return v3

    .line 30
    :cond_0
    invoke-virtual {p5, p6, p1, v2}, Lcom/google/crypto/tink/shaded/protobuf/n4;->m(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/m3;I)Z

    .line 33
    move-result p1

    .line 34
    return p1

    .line 35
    :cond_1
    invoke-interface {p1}, Lcom/google/crypto/tink/shaded/protobuf/m3;->q()Z

    .line 38
    move-result p1

    .line 39
    return p1

    .line 40
    :cond_2
    const/4 v0, 0x0

    .line 41
    move-object v1, v0

    .line 42
    :cond_3
    :goto_0
    invoke-interface {p1}, Lcom/google/crypto/tink/shaded/protobuf/m3;->m()I

    .line 45
    move-result v4

    .line 46
    const v5, 0x7fffffff

    .line 49
    if-ne v4, v5, :cond_4

    .line 51
    goto :goto_1

    .line 52
    :cond_4
    invoke-interface {p1}, Lcom/google/crypto/tink/shaded/protobuf/m3;->getTag()I

    .line 55
    move-result v4

    .line 56
    sget v5, Lcom/google/crypto/tink/shaded/protobuf/w4;->s:I

    .line 58
    if-ne v4, v5, :cond_5

    .line 60
    invoke-interface {p1}, Lcom/google/crypto/tink/shaded/protobuf/m3;->c()I

    .line 63
    move-result v2

    .line 64
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/s2;->a:Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 66
    invoke-virtual {p3, p2, v0, v2}, Lcom/google/crypto/tink/shaded/protobuf/v0;->b(Lcom/google/crypto/tink/shaded/protobuf/u0;Lcom/google/crypto/tink/shaded/protobuf/o2;I)Ljava/lang/Object;

    .line 69
    move-result-object v0

    .line 70
    goto :goto_0

    .line 71
    :cond_5
    sget v5, Lcom/google/crypto/tink/shaded/protobuf/w4;->t:I

    .line 73
    if-ne v4, v5, :cond_7

    .line 75
    if-eqz v0, :cond_6

    .line 77
    invoke-virtual {p3, p1, v0, p2, p4}, Lcom/google/crypto/tink/shaded/protobuf/v0;->h(Lcom/google/crypto/tink/shaded/protobuf/m3;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/u0;Lcom/google/crypto/tink/shaded/protobuf/e1;)V

    .line 80
    goto :goto_0

    .line 81
    :cond_6
    invoke-interface {p1}, Lcom/google/crypto/tink/shaded/protobuf/m3;->g()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 84
    move-result-object v1

    .line 85
    goto :goto_0

    .line 86
    :cond_7
    invoke-interface {p1}, Lcom/google/crypto/tink/shaded/protobuf/m3;->q()Z

    .line 89
    move-result v4

    .line 90
    if-nez v4, :cond_3

    .line 92
    :goto_1
    invoke-interface {p1}, Lcom/google/crypto/tink/shaded/protobuf/m3;->getTag()I

    .line 95
    move-result p1

    .line 96
    sget v4, Lcom/google/crypto/tink/shaded/protobuf/w4;->r:I

    .line 98
    if-ne p1, v4, :cond_a

    .line 100
    if-eqz v1, :cond_9

    .line 102
    if-eqz v0, :cond_8

    .line 104
    invoke-virtual {p3, v1, v0, p2, p4}, Lcom/google/crypto/tink/shaded/protobuf/v0;->i(Lcom/google/crypto/tink/shaded/protobuf/u;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/u0;Lcom/google/crypto/tink/shaded/protobuf/e1;)V

    .line 107
    return v3

    .line 108
    :cond_8
    invoke-virtual {p5, p6, v2, v1}, Lcom/google/crypto/tink/shaded/protobuf/n4;->d(Ljava/lang/Object;ILcom/google/crypto/tink/shaded/protobuf/u;)V

    .line 111
    :cond_9
    return v3

    .line 112
    :cond_a
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->c()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 115
    move-result-object p1

    .line 116
    throw p1
.end method

.method private m(Lcom/google/crypto/tink/shaded/protobuf/n4;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/y4;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "unknownFieldSchema",
            "message",
            "writer"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<UT:",
            "Ljava/lang/Object;",
            "UB:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/google/crypto/tink/shaded/protobuf/n4<",
            "TUT;TUB;>;TT;",
            "Lcom/google/crypto/tink/shaded/protobuf/y4;",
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
    invoke-virtual {p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/n4;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p1, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/n4;->t(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/y4;)V

    .line 8
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "message",
            "other"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/s2;->b:Lcom/google/crypto/tink/shaded/protobuf/n4;

    .line 3
    invoke-static {v0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/q3;->J(Lcom/google/crypto/tink/shaded/protobuf/n4;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 6
    iget-boolean v0, p0, Lcom/google/crypto/tink/shaded/protobuf/s2;->c:Z

    .line 8
    if-eqz v0, :cond_0

    .line 10
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/s2;->d:Lcom/google/crypto/tink/shaded/protobuf/v0;

    .line 12
    invoke-static {v0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/q3;->H(Lcom/google/crypto/tink/shaded/protobuf/v0;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 15
    :cond_0
    return-void
.end method

.method public final b(Ljava/lang/Object;)Z
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "message"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)Z"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/s2;->d:Lcom/google/crypto/tink/shaded/protobuf/v0;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/v0;->c(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/e1;

    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/e1;->E()Z

    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public c(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "message"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/s2;->b:Lcom/google/crypto/tink/shaded/protobuf/n4;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/n4;->j(Ljava/lang/Object;)V

    .line 6
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/s2;->d:Lcom/google/crypto/tink/shaded/protobuf/v0;

    .line 8
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/v0;->f(Ljava/lang/Object;)V

    .line 11
    return-void
.end method

.method public d(Ljava/lang/Object;)I
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "message"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)I"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/s2;->b:Lcom/google/crypto/tink/shaded/protobuf/n4;

    .line 3
    invoke-direct {p0, v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/s2;->i(Lcom/google/crypto/tink/shaded/protobuf/n4;Ljava/lang/Object;)I

    .line 6
    move-result v0

    .line 7
    iget-boolean v1, p0, Lcom/google/crypto/tink/shaded/protobuf/s2;->c:Z

    .line 9
    if-eqz v1, :cond_0

    .line 11
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/s2;->d:Lcom/google/crypto/tink/shaded/protobuf/v0;

    .line 13
    invoke-virtual {v1, p1}, Lcom/google/crypto/tink/shaded/protobuf/v0;->c(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/e1;

    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/e1;->v()I

    .line 20
    move-result p1

    .line 21
    add-int/2addr v0, p1

    .line 22
    :cond_0
    return v0
.end method

.method public e()Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/s2;->a:Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 3
    instance-of v1, v0, Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 5
    if-eqz v1, :cond_0

    .line 7
    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 9
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/k1;->r9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 12
    move-result-object v0

    .line 13
    return-object v0

    .line 14
    :cond_0
    invoke-interface {v0}, Lcom/google/crypto/tink/shaded/protobuf/o2;->N1()Lcom/google/crypto/tink/shaded/protobuf/o2$a;

    .line 17
    move-result-object v0

    .line 18
    invoke-interface {v0}, Lcom/google/crypto/tink/shaded/protobuf/o2$a;->J1()Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method

.method public equals(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "message",
            "other"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;TT;)Z"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/s2;->b:Lcom/google/crypto/tink/shaded/protobuf/n4;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/n4;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/s2;->b:Lcom/google/crypto/tink/shaded/protobuf/n4;

    .line 9
    invoke-virtual {v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/n4;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 19
    const/4 p1, 0x0

    .line 20
    return p1

    .line 21
    :cond_0
    iget-boolean v0, p0, Lcom/google/crypto/tink/shaded/protobuf/s2;->c:Z

    .line 23
    if-eqz v0, :cond_1

    .line 25
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/s2;->d:Lcom/google/crypto/tink/shaded/protobuf/v0;

    .line 27
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/v0;->c(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/e1;

    .line 30
    move-result-object p1

    .line 31
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/s2;->d:Lcom/google/crypto/tink/shaded/protobuf/v0;

    .line 33
    invoke-virtual {v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/v0;->c(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/e1;

    .line 36
    move-result-object p2

    .line 37
    invoke-virtual {p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/e1;->equals(Ljava/lang/Object;)Z

    .line 40
    move-result p1

    .line 41
    return p1

    .line 42
    :cond_1
    const/4 p1, 0x1

    .line 43
    return p1
.end method

.method public f(Ljava/lang/Object;[BIILcom/google/crypto/tink/shaded/protobuf/l$b;)V
    .locals 10
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "message",
            "data",
            "position",
            "limit",
            "registers"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;[BII",
            "Lcom/google/crypto/tink/shaded/protobuf/l$b;",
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
    move-object v0, p1

    .line 2
    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 4
    iget-object v1, v0, Lcom/google/crypto/tink/shaded/protobuf/k1;->unknownFields:Lcom/google/crypto/tink/shaded/protobuf/o4;

    .line 6
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/o4;->c()Lcom/google/crypto/tink/shaded/protobuf/o4;

    .line 9
    move-result-object v2

    .line 10
    if-ne v1, v2, :cond_0

    .line 12
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/o4;->o()Lcom/google/crypto/tink/shaded/protobuf/o4;

    .line 15
    move-result-object v1

    .line 16
    iput-object v1, v0, Lcom/google/crypto/tink/shaded/protobuf/k1;->unknownFields:Lcom/google/crypto/tink/shaded/protobuf/o4;

    .line 18
    :cond_0
    move-object v6, v1

    .line 19
    check-cast p1, Lcom/google/crypto/tink/shaded/protobuf/k1$e;

    .line 21
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/k1$e;->Q9()Lcom/google/crypto/tink/shaded/protobuf/e1;

    .line 24
    move-result-object p1

    .line 25
    const/4 v0, 0x0

    .line 26
    move-object v1, v0

    .line 27
    :goto_0
    if-ge p3, p4, :cond_b

    .line 29
    invoke-static {p2, p3, p5}, Lcom/google/crypto/tink/shaded/protobuf/l;->J([BILcom/google/crypto/tink/shaded/protobuf/l$b;)I

    .line 32
    move-result v4

    .line 33
    iget v2, p5, Lcom/google/crypto/tink/shaded/protobuf/l$b;->a:I

    .line 35
    sget p3, Lcom/google/crypto/tink/shaded/protobuf/w4;->q:I

    .line 37
    const/4 v3, 0x2

    .line 38
    if-eq v2, p3, :cond_3

    .line 40
    and-int/lit8 p3, v2, 0x7

    .line 42
    if-ne p3, v3, :cond_2

    .line 44
    iget-object p3, p0, Lcom/google/crypto/tink/shaded/protobuf/s2;->d:Lcom/google/crypto/tink/shaded/protobuf/v0;

    .line 46
    iget-object v1, p5, Lcom/google/crypto/tink/shaded/protobuf/l$b;->d:Lcom/google/crypto/tink/shaded/protobuf/u0;

    .line 48
    iget-object v3, p0, Lcom/google/crypto/tink/shaded/protobuf/s2;->a:Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 50
    ushr-int/lit8 v5, v2, 0x3

    .line 52
    invoke-virtual {p3, v1, v3, v5}, Lcom/google/crypto/tink/shaded/protobuf/v0;->b(Lcom/google/crypto/tink/shaded/protobuf/u0;Lcom/google/crypto/tink/shaded/protobuf/o2;I)Ljava/lang/Object;

    .line 55
    move-result-object p3

    .line 56
    move-object v1, p3

    .line 57
    check-cast v1, Lcom/google/crypto/tink/shaded/protobuf/k1$h;

    .line 59
    if-eqz v1, :cond_1

    .line 61
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/i3;->a()Lcom/google/crypto/tink/shaded/protobuf/i3;

    .line 64
    move-result-object p3

    .line 65
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->c()Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 68
    move-result-object v2

    .line 69
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    move-result-object v2

    .line 73
    invoke-virtual {p3, v2}, Lcom/google/crypto/tink/shaded/protobuf/i3;->i(Ljava/lang/Class;)Lcom/google/crypto/tink/shaded/protobuf/o3;

    .line 76
    move-result-object p3

    .line 77
    invoke-static {p3, p2, v4, p4, p5}, Lcom/google/crypto/tink/shaded/protobuf/l;->q(Lcom/google/crypto/tink/shaded/protobuf/o3;[BIILcom/google/crypto/tink/shaded/protobuf/l$b;)I

    .line 80
    move-result p3

    .line 81
    iget-object v2, v1, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->d:Lcom/google/crypto/tink/shaded/protobuf/k1$g;

    .line 83
    iget-object v3, p5, Lcom/google/crypto/tink/shaded/protobuf/l$b;->c:Ljava/lang/Object;

    .line 85
    invoke-virtual {p1, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/e1;->P(Lcom/google/crypto/tink/shaded/protobuf/e1$c;Ljava/lang/Object;)V

    .line 88
    goto :goto_0

    .line 89
    :cond_1
    move-object v3, p2

    .line 90
    move v5, p4

    .line 91
    move-object v7, p5

    .line 92
    invoke-static/range {v2 .. v7}, Lcom/google/crypto/tink/shaded/protobuf/l;->H(I[BIILcom/google/crypto/tink/shaded/protobuf/o4;Lcom/google/crypto/tink/shaded/protobuf/l$b;)I

    .line 95
    move-result p3

    .line 96
    goto :goto_0

    .line 97
    :cond_2
    move v5, p4

    .line 98
    move-object v7, p5

    .line 99
    invoke-static {v2, p2, v4, v5, v7}, Lcom/google/crypto/tink/shaded/protobuf/l;->R(I[BIILcom/google/crypto/tink/shaded/protobuf/l$b;)I

    .line 102
    move-result p3

    .line 103
    goto :goto_0

    .line 104
    :cond_3
    move v5, p4

    .line 105
    move-object v7, p5

    .line 106
    const/4 p3, 0x0

    .line 107
    move-object p4, v0

    .line 108
    :goto_1
    if-ge v4, v5, :cond_9

    .line 110
    invoke-static {p2, v4, v7}, Lcom/google/crypto/tink/shaded/protobuf/l;->J([BILcom/google/crypto/tink/shaded/protobuf/l$b;)I

    .line 113
    move-result p5

    .line 114
    iget v2, v7, Lcom/google/crypto/tink/shaded/protobuf/l$b;->a:I

    .line 116
    ushr-int/lit8 v4, v2, 0x3

    .line 118
    and-int/lit8 v8, v2, 0x7

    .line 120
    if-eq v4, v3, :cond_6

    .line 122
    const/4 v9, 0x3

    .line 123
    if-eq v4, v9, :cond_4

    .line 125
    goto :goto_2

    .line 126
    :cond_4
    if-eqz v1, :cond_5

    .line 128
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/i3;->a()Lcom/google/crypto/tink/shaded/protobuf/i3;

    .line 131
    move-result-object v2

    .line 132
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->c()Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 135
    move-result-object v4

    .line 136
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 139
    move-result-object v4

    .line 140
    invoke-virtual {v2, v4}, Lcom/google/crypto/tink/shaded/protobuf/i3;->i(Ljava/lang/Class;)Lcom/google/crypto/tink/shaded/protobuf/o3;

    .line 143
    move-result-object v2

    .line 144
    invoke-static {v2, p2, p5, v5, v7}, Lcom/google/crypto/tink/shaded/protobuf/l;->q(Lcom/google/crypto/tink/shaded/protobuf/o3;[BIILcom/google/crypto/tink/shaded/protobuf/l$b;)I

    .line 147
    move-result v4

    .line 148
    iget-object p5, v1, Lcom/google/crypto/tink/shaded/protobuf/k1$h;->d:Lcom/google/crypto/tink/shaded/protobuf/k1$g;

    .line 150
    iget-object v2, v7, Lcom/google/crypto/tink/shaded/protobuf/l$b;->c:Ljava/lang/Object;

    .line 152
    invoke-virtual {p1, p5, v2}, Lcom/google/crypto/tink/shaded/protobuf/e1;->P(Lcom/google/crypto/tink/shaded/protobuf/e1$c;Ljava/lang/Object;)V

    .line 155
    goto :goto_1

    .line 156
    :cond_5
    if-ne v8, v3, :cond_7

    .line 158
    invoke-static {p2, p5, v7}, Lcom/google/crypto/tink/shaded/protobuf/l;->c([BILcom/google/crypto/tink/shaded/protobuf/l$b;)I

    .line 161
    move-result v4

    .line 162
    iget-object p4, v7, Lcom/google/crypto/tink/shaded/protobuf/l$b;->c:Ljava/lang/Object;

    .line 164
    check-cast p4, Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 166
    goto :goto_1

    .line 167
    :cond_6
    if-nez v8, :cond_7

    .line 169
    invoke-static {p2, p5, v7}, Lcom/google/crypto/tink/shaded/protobuf/l;->J([BILcom/google/crypto/tink/shaded/protobuf/l$b;)I

    .line 172
    move-result v4

    .line 173
    iget p3, v7, Lcom/google/crypto/tink/shaded/protobuf/l$b;->a:I

    .line 175
    iget-object p5, p0, Lcom/google/crypto/tink/shaded/protobuf/s2;->d:Lcom/google/crypto/tink/shaded/protobuf/v0;

    .line 177
    iget-object v1, v7, Lcom/google/crypto/tink/shaded/protobuf/l$b;->d:Lcom/google/crypto/tink/shaded/protobuf/u0;

    .line 179
    iget-object v2, p0, Lcom/google/crypto/tink/shaded/protobuf/s2;->a:Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 181
    invoke-virtual {p5, v1, v2, p3}, Lcom/google/crypto/tink/shaded/protobuf/v0;->b(Lcom/google/crypto/tink/shaded/protobuf/u0;Lcom/google/crypto/tink/shaded/protobuf/o2;I)Ljava/lang/Object;

    .line 184
    move-result-object p5

    .line 185
    move-object v1, p5

    .line 186
    check-cast v1, Lcom/google/crypto/tink/shaded/protobuf/k1$h;

    .line 188
    goto :goto_1

    .line 189
    :cond_7
    :goto_2
    sget v4, Lcom/google/crypto/tink/shaded/protobuf/w4;->r:I

    .line 191
    if-ne v2, v4, :cond_8

    .line 193
    goto :goto_3

    .line 194
    :cond_8
    invoke-static {v2, p2, p5, v5, v7}, Lcom/google/crypto/tink/shaded/protobuf/l;->R(I[BIILcom/google/crypto/tink/shaded/protobuf/l$b;)I

    .line 197
    move-result v4

    .line 198
    goto :goto_1

    .line 199
    :cond_9
    move p5, v4

    .line 200
    :goto_3
    if-eqz p4, :cond_a

    .line 202
    shl-int/lit8 p3, p3, 0x3

    .line 204
    or-int/2addr p3, v3

    .line 205
    invoke-virtual {v6, p3, p4}, Lcom/google/crypto/tink/shaded/protobuf/o4;->r(ILjava/lang/Object;)V

    .line 208
    :cond_a
    move p3, p5

    .line 209
    move p4, v5

    .line 210
    move-object p5, v7

    .line 211
    goto/16 :goto_0

    .line 213
    :cond_b
    move v5, p4

    .line 214
    if-ne p3, v5, :cond_c

    .line 216
    return-void

    .line 217
    :cond_c
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->i()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 220
    move-result-object p1

    .line 221
    throw p1
.end method

.method public g(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/m3;Lcom/google/crypto/tink/shaded/protobuf/u0;)V
    .locals 6
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "message",
            "reader",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lcom/google/crypto/tink/shaded/protobuf/m3;",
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
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/s2;->b:Lcom/google/crypto/tink/shaded/protobuf/n4;

    .line 3
    iget-object v2, p0, Lcom/google/crypto/tink/shaded/protobuf/s2;->d:Lcom/google/crypto/tink/shaded/protobuf/v0;

    .line 5
    move-object v0, p0

    .line 6
    move-object v3, p1

    .line 7
    move-object v4, p2

    .line 8
    move-object v5, p3

    .line 9
    invoke-direct/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/s2;->j(Lcom/google/crypto/tink/shaded/protobuf/n4;Lcom/google/crypto/tink/shaded/protobuf/v0;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/m3;Lcom/google/crypto/tink/shaded/protobuf/u0;)V

    .line 12
    return-void
.end method

.method public h(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/y4;)V
    .locals 5
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "message",
            "writer"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lcom/google/crypto/tink/shaded/protobuf/y4;",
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
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/s2;->d:Lcom/google/crypto/tink/shaded/protobuf/v0;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/v0;->c(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/e1;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/e1;->I()Ljava/util/Iterator;

    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_2

    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Ljava/util/Map$Entry;

    .line 23
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 26
    move-result-object v2

    .line 27
    check-cast v2, Lcom/google/crypto/tink/shaded/protobuf/e1$c;

    .line 29
    invoke-interface {v2}, Lcom/google/crypto/tink/shaded/protobuf/e1$c;->n0()Lcom/google/crypto/tink/shaded/protobuf/w4$c;

    .line 32
    move-result-object v3

    .line 33
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/w4$c;->MESSAGE:Lcom/google/crypto/tink/shaded/protobuf/w4$c;

    .line 35
    if-ne v3, v4, :cond_1

    .line 37
    invoke-interface {v2}, Lcom/google/crypto/tink/shaded/protobuf/e1$c;->o0()Z

    .line 40
    move-result v3

    .line 41
    if-nez v3, :cond_1

    .line 43
    invoke-interface {v2}, Lcom/google/crypto/tink/shaded/protobuf/e1$c;->p0()Z

    .line 46
    move-result v3

    .line 47
    if-nez v3, :cond_1

    .line 49
    instance-of v3, v1, Lcom/google/crypto/tink/shaded/protobuf/w1$b;

    .line 51
    if-eqz v3, :cond_0

    .line 53
    invoke-interface {v2}, Lcom/google/crypto/tink/shaded/protobuf/e1$c;->getNumber()I

    .line 56
    move-result v2

    .line 57
    check-cast v1, Lcom/google/crypto/tink/shaded/protobuf/w1$b;

    .line 59
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/w1$b;->a()Lcom/google/crypto/tink/shaded/protobuf/w1;

    .line 62
    move-result-object v1

    .line 63
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/x1;->n()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 66
    move-result-object v1

    .line 67
    invoke-interface {p2, v2, v1}, Lcom/google/crypto/tink/shaded/protobuf/y4;->b(ILjava/lang/Object;)V

    .line 70
    goto :goto_0

    .line 71
    :cond_0
    invoke-interface {v2}, Lcom/google/crypto/tink/shaded/protobuf/e1$c;->getNumber()I

    .line 74
    move-result v2

    .line 75
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 78
    move-result-object v1

    .line 79
    invoke-interface {p2, v2, v1}, Lcom/google/crypto/tink/shaded/protobuf/y4;->b(ILjava/lang/Object;)V

    .line 82
    goto :goto_0

    .line 83
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 85
    const-string p2, "Found invalid MessageSet item."

    .line 87
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 90
    throw p1

    .line 91
    :cond_2
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/s2;->b:Lcom/google/crypto/tink/shaded/protobuf/n4;

    .line 93
    invoke-direct {p0, v0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/s2;->m(Lcom/google/crypto/tink/shaded/protobuf/n4;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/y4;)V

    .line 96
    return-void
.end method

.method public hashCode(Ljava/lang/Object;)I
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "message"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)I"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/s2;->b:Lcom/google/crypto/tink/shaded/protobuf/n4;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/n4;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 10
    move-result v0

    .line 11
    iget-boolean v1, p0, Lcom/google/crypto/tink/shaded/protobuf/s2;->c:Z

    .line 13
    if-eqz v1, :cond_0

    .line 15
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/s2;->d:Lcom/google/crypto/tink/shaded/protobuf/v0;

    .line 17
    invoke-virtual {v1, p1}, Lcom/google/crypto/tink/shaded/protobuf/v0;->c(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/e1;

    .line 20
    move-result-object p1

    .line 21
    mul-int/lit8 v0, v0, 0x35

    .line 23
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/e1;->hashCode()I

    .line 26
    move-result p1

    .line 27
    add-int/2addr v0, p1

    .line 28
    :cond_0
    return v0
.end method
