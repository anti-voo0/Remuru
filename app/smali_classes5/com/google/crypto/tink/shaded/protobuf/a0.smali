.class final Lcom/google/crypto/tink/shaded/protobuf/a0;
.super Ljava/lang/Object;
.source "CodedInputStreamReader.java"

# interfaces
.implements Lcom/google/crypto/tink/shaded/protobuf/m3;


# annotations
.annotation runtime Lcom/google/crypto/tink/shaded/protobuf/y;
.end annotation


# static fields
.field private static final g:I = 0x3

.field private static final h:I = 0x7

.field private static final i:I


# instance fields
.field private final c:Lcom/google/crypto/tink/shaded/protobuf/z;

.field private d:I

.field private e:I

.field private f:I


# direct methods
.method private constructor <init>(Lcom/google/crypto/tink/shaded/protobuf/z;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "input"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->f:I

    .line 7
    const-string v0, "input"

    .line 9
    invoke-static {p1, v0}, Lcom/google/crypto/tink/shaded/protobuf/r1;->e(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    iput-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 14
    iput-object p0, p1, Lcom/google/crypto/tink/shaded/protobuf/z;->d:Lcom/google/crypto/tink/shaded/protobuf/a0;

    .line 16
    return-void
.end method

.method public static U(Lcom/google/crypto/tink/shaded/protobuf/z;)Lcom/google/crypto/tink/shaded/protobuf/a0;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "input"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z;->d:Lcom/google/crypto/tink/shaded/protobuf/a0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Lcom/google/crypto/tink/shaded/protobuf/a0;

    .line 8
    invoke-direct {v0, p0}, Lcom/google/crypto/tink/shaded/protobuf/a0;-><init>(Lcom/google/crypto/tink/shaded/protobuf/z;)V

    .line 11
    return-object v0
.end method

.method private V(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "target",
            "schema",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;",
            "Lcom/google/crypto/tink/shaded/protobuf/o3<",
            "TT;>;",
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
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->e:I

    .line 3
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 5
    ushr-int/lit8 v1, v1, 0x3

    .line 7
    shl-int/lit8 v1, v1, 0x3

    .line 9
    or-int/lit8 v1, v1, 0x4

    .line 11
    iput v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->e:I

    .line 13
    :try_start_0
    invoke-interface {p2, p1, p0, p3}, Lcom/google/crypto/tink/shaded/protobuf/o3;->g(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/m3;Lcom/google/crypto/tink/shaded/protobuf/u0;)V

    .line 16
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 18
    iget p2, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->e:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    if-ne p1, p2, :cond_0

    .line 22
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->e:I

    .line 24
    return-void

    .line 25
    :cond_0
    :try_start_1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->i()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 28
    move-result-object p1

    .line 29
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->e:I

    .line 33
    throw p1
.end method

.method private W(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)V
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "target",
            "schema",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;",
            "Lcom/google/crypto/tink/shaded/protobuf/o3<",
            "TT;>;",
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
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 3
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->a0()I

    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 9
    iget v2, v1, Lcom/google/crypto/tink/shaded/protobuf/z;->a:I

    .line 11
    iget v3, v1, Lcom/google/crypto/tink/shaded/protobuf/z;->b:I

    .line 13
    if-ge v2, v3, :cond_0

    .line 15
    invoke-virtual {v1, v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->u(I)I

    .line 18
    move-result v0

    .line 19
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 21
    iget v2, v1, Lcom/google/crypto/tink/shaded/protobuf/z;->a:I

    .line 23
    add-int/lit8 v2, v2, 0x1

    .line 25
    iput v2, v1, Lcom/google/crypto/tink/shaded/protobuf/z;->a:I

    .line 27
    invoke-interface {p2, p1, p0, p3}, Lcom/google/crypto/tink/shaded/protobuf/o3;->g(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/m3;Lcom/google/crypto/tink/shaded/protobuf/u0;)V

    .line 30
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 32
    const/4 p2, 0x0

    .line 33
    invoke-virtual {p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/z;->a(I)V

    .line 36
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 38
    iget p2, p1, Lcom/google/crypto/tink/shaded/protobuf/z;->a:I

    .line 40
    add-int/lit8 p2, p2, -0x1

    .line 42
    iput p2, p1, Lcom/google/crypto/tink/shaded/protobuf/z;->a:I

    .line 44
    invoke-virtual {p1, v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->t(I)V

    .line 47
    return-void

    .line 48
    :cond_0
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->j()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 51
    move-result-object p1

    .line 52
    throw p1
.end method

.method private X(Lcom/google/crypto/tink/shaded/protobuf/w4$b;Ljava/lang/Class;Lcom/google/crypto/tink/shaded/protobuf/u0;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "fieldType",
            "messageType",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/crypto/tink/shaded/protobuf/w4$b;",
            "Ljava/lang/Class<",
            "*>;",
            "Lcom/google/crypto/tink/shaded/protobuf/u0;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/google/crypto/tink/shaded/protobuf/a0$a;->a:[I

    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 9
    packed-switch p1, :pswitch_data_0

    .line 12
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 14
    const-string p2, "unsupported field type."

    .line 16
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 19
    throw p1

    .line 20
    :pswitch_0
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->i()J

    .line 23
    move-result-wide p1

    .line 24
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 27
    move-result-object p1

    .line 28
    return-object p1

    .line 29
    :pswitch_1
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->c()I

    .line 32
    move-result p1

    .line 33
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 36
    move-result-object p1

    .line 37
    return-object p1

    .line 38
    :pswitch_2
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->I()Ljava/lang/String;

    .line 41
    move-result-object p1

    .line 42
    return-object p1

    .line 43
    :pswitch_3
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->F()J

    .line 46
    move-result-wide p1

    .line 47
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 50
    move-result-object p1

    .line 51
    return-object p1

    .line 52
    :pswitch_4
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->e()I

    .line 55
    move-result p1

    .line 56
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 59
    move-result-object p1

    .line 60
    return-object p1

    .line 61
    :pswitch_5
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->b()J

    .line 64
    move-result-wide p1

    .line 65
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 68
    move-result-object p1

    .line 69
    return-object p1

    .line 70
    :pswitch_6
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->H()I

    .line 73
    move-result p1

    .line 74
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 77
    move-result-object p1

    .line 78
    return-object p1

    .line 79
    :pswitch_7
    invoke-virtual {p0, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/a0;->R(Ljava/lang/Class;Lcom/google/crypto/tink/shaded/protobuf/u0;)Ljava/lang/Object;

    .line 82
    move-result-object p1

    .line 83
    return-object p1

    .line 84
    :pswitch_8
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->t()J

    .line 87
    move-result-wide p1

    .line 88
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 91
    move-result-object p1

    .line 92
    return-object p1

    .line 93
    :pswitch_9
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->B()I

    .line 96
    move-result p1

    .line 97
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 100
    move-result-object p1

    .line 101
    return-object p1

    .line 102
    :pswitch_a
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->readFloat()F

    .line 105
    move-result p1

    .line 106
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 109
    move-result-object p1

    .line 110
    return-object p1

    .line 111
    :pswitch_b
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->u()J

    .line 114
    move-result-wide p1

    .line 115
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 118
    move-result-object p1

    .line 119
    return-object p1

    .line 120
    :pswitch_c
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->E()I

    .line 123
    move-result p1

    .line 124
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 127
    move-result-object p1

    .line 128
    return-object p1

    .line 129
    :pswitch_d
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->d()I

    .line 132
    move-result p1

    .line 133
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 136
    move-result-object p1

    .line 137
    return-object p1

    .line 138
    :pswitch_e
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->readDouble()D

    .line 141
    move-result-wide p1

    .line 142
    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 145
    move-result-object p1

    .line 146
    return-object p1

    .line 147
    :pswitch_f
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->g()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 150
    move-result-object p1

    .line 151
    return-object p1

    .line 152
    :pswitch_10
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->w()Z

    .line 155
    move-result p1

    .line 156
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 159
    move-result-object p1

    .line 160
    return-object p1

    .line 9
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private Y(Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "schema",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/google/crypto/tink/shaded/protobuf/o3<",
            "TT;>;",
            "Lcom/google/crypto/tink/shaded/protobuf/u0;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/google/crypto/tink/shaded/protobuf/o3;->e()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/a0;->V(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)V

    .line 8
    invoke-interface {p1, v0}, Lcom/google/crypto/tink/shaded/protobuf/o3;->c(Ljava/lang/Object;)V

    .line 11
    return-object v0
.end method

.method private Z(Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "schema",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/google/crypto/tink/shaded/protobuf/o3<",
            "TT;>;",
            "Lcom/google/crypto/tink/shaded/protobuf/u0;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/google/crypto/tink/shaded/protobuf/o3;->e()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/a0;->W(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)V

    .line 8
    invoke-interface {p1, v0}, Lcom/google/crypto/tink/shaded/protobuf/o3;->c(Ljava/lang/Object;)V

    .line 11
    return-object v0
.end method

.method private b0(I)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "expectedPosition"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 3
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 6
    move-result v0

    .line 7
    if-ne v0, p1, :cond_0

    .line 9
    return-void

    .line 10
    :cond_0
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->n()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 13
    move-result-object p1

    .line 14
    throw p1
.end method

.method private c0(I)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "requiredWireType"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 3
    and-int/lit8 v0, v0, 0x7

    .line 5
    if-ne v0, p1, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 11
    move-result-object p1

    .line 12
    throw p1
.end method

.method private d0(I)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "bytes"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    and-int/lit8 p1, p1, 0x3

    .line 3
    if-nez p1, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->i()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 9
    move-result-object p1

    .line 10
    throw p1
.end method

.method private e0(I)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "bytes"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    and-int/lit8 p1, p1, 0x7

    .line 3
    if-nez p1, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->i()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 9
    move-result-object p1

    .line 10
    throw p1
.end method


# virtual methods
.method public A(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "target"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->a0(Ljava/util/List;Z)V

    .line 5
    return-void
.end method

.method public B()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->c0(I)V

    .line 5
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 7
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->G()I

    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public C(Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "target"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/f2;

    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz v0, :cond_4

    .line 7
    move-object v0, p1

    .line 8
    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/f2;

    .line 10
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 12
    and-int/lit8 p1, p1, 0x7

    .line 14
    if-eq p1, v2, :cond_2

    .line 16
    if-ne p1, v1, :cond_1

    .line 18
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 20
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->a0()I

    .line 23
    move-result p1

    .line 24
    invoke-direct {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/a0;->e0(I)V

    .line 27
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 29
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 32
    move-result v1

    .line 33
    add-int/2addr v1, p1

    .line 34
    :cond_0
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 36
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->C()J

    .line 39
    move-result-wide v2

    .line 40
    invoke-virtual {v0, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/f2;->H(J)V

    .line 43
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 45
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 48
    move-result p1

    .line 49
    if-lt p1, v1, :cond_0

    .line 51
    goto :goto_0

    .line 52
    :cond_1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 55
    move-result-object p1

    .line 56
    throw p1

    .line 57
    :cond_2
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 59
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->C()J

    .line 62
    move-result-wide v1

    .line 63
    invoke-virtual {v0, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/f2;->H(J)V

    .line 66
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 68
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->j()Z

    .line 71
    move-result p1

    .line 72
    if-eqz p1, :cond_3

    .line 74
    goto :goto_0

    .line 75
    :cond_3
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 77
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->Z()I

    .line 80
    move-result p1

    .line 81
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 83
    if-eq p1, v1, :cond_2

    .line 85
    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->f:I

    .line 87
    return-void

    .line 88
    :cond_4
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 90
    and-int/lit8 v0, v0, 0x7

    .line 92
    if-eq v0, v2, :cond_7

    .line 94
    if-ne v0, v1, :cond_6

    .line 96
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 98
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->a0()I

    .line 101
    move-result v0

    .line 102
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->e0(I)V

    .line 105
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 107
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 110
    move-result v1

    .line 111
    add-int/2addr v1, v0

    .line 112
    :cond_5
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 114
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->C()J

    .line 117
    move-result-wide v2

    .line 118
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 121
    move-result-object v0

    .line 122
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 125
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 127
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 130
    move-result v0

    .line 131
    if-lt v0, v1, :cond_5

    .line 133
    goto :goto_0

    .line 134
    :cond_6
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 137
    move-result-object p1

    .line 138
    throw p1

    .line 139
    :cond_7
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 141
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->C()J

    .line 144
    move-result-wide v0

    .line 145
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 148
    move-result-object v0

    .line 149
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 152
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 154
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->j()Z

    .line 157
    move-result v0

    .line 158
    if-eqz v0, :cond_8

    .line 160
    :goto_0
    return-void

    .line 161
    :cond_8
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 163
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->Z()I

    .line 166
    move-result v0

    .line 167
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 169
    if-eq v0, v1, :cond_7

    .line 171
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->f:I

    .line 173
    return-void
.end method

.method public D(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "target"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/q1;

    .line 3
    const/4 v1, 0x2

    .line 4
    if-eqz v0, :cond_4

    .line 6
    move-object v0, p1

    .line 7
    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/q1;

    .line 9
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 11
    and-int/lit8 p1, p1, 0x7

    .line 13
    if-eqz p1, :cond_2

    .line 15
    if-ne p1, v1, :cond_1

    .line 17
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 19
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->a0()I

    .line 22
    move-result p1

    .line 23
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 25
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 28
    move-result v1

    .line 29
    add-int/2addr v1, p1

    .line 30
    :cond_0
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 32
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->a0()I

    .line 35
    move-result p1

    .line 36
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/q1;->d0(I)V

    .line 39
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 41
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 44
    move-result p1

    .line 45
    if-lt p1, v1, :cond_0

    .line 47
    invoke-direct {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/a0;->b0(I)V

    .line 50
    return-void

    .line 51
    :cond_1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 54
    move-result-object p1

    .line 55
    throw p1

    .line 56
    :cond_2
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 58
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->a0()I

    .line 61
    move-result p1

    .line 62
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/q1;->d0(I)V

    .line 65
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 67
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->j()Z

    .line 70
    move-result p1

    .line 71
    if-eqz p1, :cond_3

    .line 73
    goto :goto_0

    .line 74
    :cond_3
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 76
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->Z()I

    .line 79
    move-result p1

    .line 80
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 82
    if-eq p1, v1, :cond_2

    .line 84
    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->f:I

    .line 86
    return-void

    .line 87
    :cond_4
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 89
    and-int/lit8 v0, v0, 0x7

    .line 91
    if-eqz v0, :cond_7

    .line 93
    if-ne v0, v1, :cond_6

    .line 95
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 97
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->a0()I

    .line 100
    move-result v0

    .line 101
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 103
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 106
    move-result v1

    .line 107
    add-int/2addr v1, v0

    .line 108
    :cond_5
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 110
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->a0()I

    .line 113
    move-result v0

    .line 114
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 117
    move-result-object v0

    .line 118
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 121
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 123
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 126
    move-result v0

    .line 127
    if-lt v0, v1, :cond_5

    .line 129
    invoke-direct {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/a0;->b0(I)V

    .line 132
    return-void

    .line 133
    :cond_6
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 136
    move-result-object p1

    .line 137
    throw p1

    .line 138
    :cond_7
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 140
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->a0()I

    .line 143
    move-result v0

    .line 144
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 147
    move-result-object v0

    .line 148
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 151
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 153
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->j()Z

    .line 156
    move-result v0

    .line 157
    if-eqz v0, :cond_8

    .line 159
    :goto_0
    return-void

    .line 160
    :cond_8
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 162
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->Z()I

    .line 165
    move-result v0

    .line 166
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 168
    if-eq v0, v1, :cond_7

    .line 170
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->f:I

    .line 172
    return-void
.end method

.method public E()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x5

    .line 2
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->c0(I)V

    .line 5
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 7
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->B()I

    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public F()J
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->c0(I)V

    .line 5
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 7
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->W()J

    .line 10
    move-result-wide v0

    .line 11
    return-wide v0
.end method

.method public G()Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->c0(I)V

    .line 5
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 7
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->X()Ljava/lang/String;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public H()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x5

    .line 2
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->c0(I)V

    .line 5
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 7
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->T()I

    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public I()Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->c0(I)V

    .line 5
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 7
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->Y()Ljava/lang/String;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public J(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "target",
            "schema",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;",
            "Lcom/google/crypto/tink/shaded/protobuf/o3<",
            "TT;>;",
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
    const/4 v0, 0x3

    .line 2
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->c0(I)V

    .line 5
    invoke-direct {p0, p1, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/a0;->V(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)V

    .line 8
    return-void
.end method

.method public K(Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "schema",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/google/crypto/tink/shaded/protobuf/o3<",
            "TT;>;",
            "Lcom/google/crypto/tink/shaded/protobuf/u0;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->c0(I)V

    .line 5
    invoke-direct {p0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/a0;->Y(Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public L(Ljava/lang/Class;Lcom/google/crypto/tink/shaded/protobuf/u0;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "clazz",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Lcom/google/crypto/tink/shaded/protobuf/u0;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->c0(I)V

    .line 5
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/i3;->a()Lcom/google/crypto/tink/shaded/protobuf/i3;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/i3;->i(Ljava/lang/Class;)Lcom/google/crypto/tink/shaded/protobuf/o3;

    .line 12
    move-result-object p1

    .line 13
    invoke-interface {p1}, Lcom/google/crypto/tink/shaded/protobuf/o3;->e()Ljava/lang/Object;

    .line 16
    move-result-object v0

    .line 17
    invoke-direct {p0, v0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/a0;->V(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)V

    .line 20
    invoke-interface {p1, v0}, Lcom/google/crypto/tink/shaded/protobuf/o3;->c(Ljava/lang/Object;)V

    .line 23
    return-object v0
.end method

.method public M(Ljava/util/Map;Lcom/google/crypto/tink/shaded/protobuf/h2$b;Lcom/google/crypto/tink/shaded/protobuf/u0;)V
    .locals 7
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "target",
            "metadata",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/Map<",
            "TK;TV;>;",
            "Lcom/google/crypto/tink/shaded/protobuf/h2$b<",
            "TK;TV;>;",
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
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->c0(I)V

    .line 5
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 7
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/z;->a0()I

    .line 10
    move-result v1

    .line 11
    iget-object v2, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 13
    invoke-virtual {v2, v1}, Lcom/google/crypto/tink/shaded/protobuf/z;->u(I)I

    .line 16
    move-result v1

    .line 17
    iget-object v2, p2, Lcom/google/crypto/tink/shaded/protobuf/h2$b;->b:Ljava/lang/Object;

    .line 19
    iget-object v3, p2, Lcom/google/crypto/tink/shaded/protobuf/h2$b;->d:Ljava/lang/Object;

    .line 21
    :goto_0
    :try_start_0
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->m()I

    .line 24
    move-result v4

    .line 25
    const v5, 0x7fffffff

    .line 28
    if-eq v4, v5, :cond_5

    .line 30
    iget-object v5, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 32
    invoke-virtual {v5}, Lcom/google/crypto/tink/shaded/protobuf/z;->j()Z

    .line 35
    move-result v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    if-eqz v5, :cond_0

    .line 38
    goto :goto_1

    .line 39
    :cond_0
    const/4 v5, 0x1

    .line 40
    const-string v6, "Unable to parse map entry."

    .line 42
    if-eq v4, v5, :cond_3

    .line 44
    if-eq v4, v0, :cond_2

    .line 46
    :try_start_1
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->q()Z

    .line 49
    move-result v4

    .line 50
    if-eqz v4, :cond_1

    .line 52
    goto :goto_0

    .line 53
    :cond_1
    new-instance v4, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 55
    invoke-direct {v4, v6}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;-><init>(Ljava/lang/String;)V

    .line 58
    throw v4

    .line 59
    :catchall_0
    move-exception p1

    .line 60
    goto :goto_2

    .line 61
    :cond_2
    iget-object v4, p2, Lcom/google/crypto/tink/shaded/protobuf/h2$b;->c:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 63
    iget-object v5, p2, Lcom/google/crypto/tink/shaded/protobuf/h2$b;->d:Ljava/lang/Object;

    .line 65
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 68
    move-result-object v5

    .line 69
    invoke-direct {p0, v4, v5, p3}, Lcom/google/crypto/tink/shaded/protobuf/a0;->X(Lcom/google/crypto/tink/shaded/protobuf/w4$b;Ljava/lang/Class;Lcom/google/crypto/tink/shaded/protobuf/u0;)Ljava/lang/Object;

    .line 72
    move-result-object v3

    .line 73
    goto :goto_0

    .line 74
    :cond_3
    iget-object v4, p2, Lcom/google/crypto/tink/shaded/protobuf/h2$b;->a:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 76
    const/4 v5, 0x0

    .line 77
    invoke-direct {p0, v4, v5, v5}, Lcom/google/crypto/tink/shaded/protobuf/a0;->X(Lcom/google/crypto/tink/shaded/protobuf/w4$b;Ljava/lang/Class;Lcom/google/crypto/tink/shaded/protobuf/u0;)Ljava/lang/Object;

    .line 80
    move-result-object v2
    :try_end_1
    .catch Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 81
    goto :goto_0

    .line 82
    :catch_0
    :try_start_2
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->q()Z

    .line 85
    move-result v4

    .line 86
    if-eqz v4, :cond_4

    .line 88
    goto :goto_0

    .line 89
    :cond_4
    new-instance p1, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 91
    invoke-direct {p1, v6}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;-><init>(Ljava/lang/String;)V

    .line 94
    throw p1

    .line 95
    :cond_5
    :goto_1
    invoke-interface {p1, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 98
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 100
    invoke-virtual {p1, v1}, Lcom/google/crypto/tink/shaded/protobuf/z;->t(I)V

    .line 103
    return-void

    .line 104
    :goto_2
    iget-object p2, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 106
    invoke-virtual {p2, v1}, Lcom/google/crypto/tink/shaded/protobuf/z;->t(I)V

    .line 109
    throw p1
.end method

.method public N(Ljava/util/List;Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)V
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "target",
            "schema",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/List<",
            "TT;>;",
            "Lcom/google/crypto/tink/shaded/protobuf/o3<",
            "TT;>;",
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
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 3
    and-int/lit8 v1, v0, 0x7

    .line 5
    const/4 v2, 0x2

    .line 6
    if-ne v1, v2, :cond_3

    .line 8
    :cond_0
    invoke-direct {p0, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/a0;->Z(Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)Ljava/lang/Object;

    .line 11
    move-result-object v1

    .line 12
    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 17
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/z;->j()Z

    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 23
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->f:I

    .line 25
    if-eqz v1, :cond_1

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 30
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/z;->Z()I

    .line 33
    move-result v1

    .line 34
    if-eq v1, v0, :cond_0

    .line 36
    iput v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->f:I

    .line 38
    :cond_2
    :goto_0
    return-void

    .line 39
    :cond_3
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 42
    move-result-object p1

    .line 43
    throw p1
.end method

.method public O(Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "schema",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/google/crypto/tink/shaded/protobuf/o3<",
            "TT;>;",
            "Lcom/google/crypto/tink/shaded/protobuf/u0;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->c0(I)V

    .line 5
    invoke-direct {p0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/a0;->Z(Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public P(Ljava/util/List;Ljava/lang/Class;Lcom/google/crypto/tink/shaded/protobuf/u0;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "target",
            "targetType",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/List<",
            "TT;>;",
            "Ljava/lang/Class<",
            "TT;>;",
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
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/i3;->a()Lcom/google/crypto/tink/shaded/protobuf/i3;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/i3;->i(Ljava/lang/Class;)Lcom/google/crypto/tink/shaded/protobuf/o3;

    .line 8
    move-result-object p2

    .line 9
    invoke-virtual {p0, p1, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/a0;->N(Ljava/util/List;Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)V

    .line 12
    return-void
.end method

.method public Q(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "target",
            "schema",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;",
            "Lcom/google/crypto/tink/shaded/protobuf/o3<",
            "TT;>;",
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
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->c0(I)V

    .line 5
    invoke-direct {p0, p1, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/a0;->W(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)V

    .line 8
    return-void
.end method

.method public R(Ljava/lang/Class;Lcom/google/crypto/tink/shaded/protobuf/u0;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "clazz",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Lcom/google/crypto/tink/shaded/protobuf/u0;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->c0(I)V

    .line 5
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/i3;->a()Lcom/google/crypto/tink/shaded/protobuf/i3;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/i3;->i(Ljava/lang/Class;)Lcom/google/crypto/tink/shaded/protobuf/o3;

    .line 12
    move-result-object p1

    .line 13
    invoke-interface {p1}, Lcom/google/crypto/tink/shaded/protobuf/o3;->e()Ljava/lang/Object;

    .line 16
    move-result-object v0

    .line 17
    invoke-direct {p0, v0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/a0;->W(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)V

    .line 20
    invoke-interface {p1, v0}, Lcom/google/crypto/tink/shaded/protobuf/o3;->c(Ljava/lang/Object;)V

    .line 23
    return-object v0
.end method

.method public S(Ljava/util/List;Ljava/lang/Class;Lcom/google/crypto/tink/shaded/protobuf/u0;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "target",
            "targetType",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/List<",
            "TT;>;",
            "Ljava/lang/Class<",
            "TT;>;",
            "Lcom/google/crypto/tink/shaded/protobuf/u0;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/i3;->a()Lcom/google/crypto/tink/shaded/protobuf/i3;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/i3;->i(Ljava/lang/Class;)Lcom/google/crypto/tink/shaded/protobuf/o3;

    .line 8
    move-result-object p2

    .line 9
    invoke-virtual {p0, p1, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/a0;->T(Ljava/util/List;Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)V

    .line 12
    return-void
.end method

.method public T(Ljava/util/List;Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)V
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "target",
            "schema",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/List<",
            "TT;>;",
            "Lcom/google/crypto/tink/shaded/protobuf/o3<",
            "TT;>;",
            "Lcom/google/crypto/tink/shaded/protobuf/u0;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 3
    and-int/lit8 v1, v0, 0x7

    .line 5
    const/4 v2, 0x3

    .line 6
    if-ne v1, v2, :cond_3

    .line 8
    :cond_0
    invoke-direct {p0, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/a0;->Y(Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)Ljava/lang/Object;

    .line 11
    move-result-object v1

    .line 12
    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 17
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/z;->j()Z

    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 23
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->f:I

    .line 25
    if-eqz v1, :cond_1

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 30
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/z;->Z()I

    .line 33
    move-result v1

    .line 34
    if-eq v1, v0, :cond_0

    .line 36
    iput v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->f:I

    .line 38
    :cond_2
    :goto_0
    return-void

    .line 39
    :cond_3
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 42
    move-result-object p1

    .line 43
    throw p1
.end method

.method public a(Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "target"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/f2;

    .line 3
    const/4 v1, 0x2

    .line 4
    if-eqz v0, :cond_4

    .line 6
    move-object v0, p1

    .line 7
    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/f2;

    .line 9
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 11
    and-int/lit8 p1, p1, 0x7

    .line 13
    if-eqz p1, :cond_2

    .line 15
    if-ne p1, v1, :cond_1

    .line 17
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 19
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->a0()I

    .line 22
    move-result p1

    .line 23
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 25
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 28
    move-result v1

    .line 29
    add-int/2addr v1, p1

    .line 30
    :cond_0
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 32
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->W()J

    .line 35
    move-result-wide v2

    .line 36
    invoke-virtual {v0, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/f2;->H(J)V

    .line 39
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 41
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 44
    move-result p1

    .line 45
    if-lt p1, v1, :cond_0

    .line 47
    invoke-direct {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/a0;->b0(I)V

    .line 50
    return-void

    .line 51
    :cond_1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 54
    move-result-object p1

    .line 55
    throw p1

    .line 56
    :cond_2
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 58
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->W()J

    .line 61
    move-result-wide v1

    .line 62
    invoke-virtual {v0, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/f2;->H(J)V

    .line 65
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 67
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->j()Z

    .line 70
    move-result p1

    .line 71
    if-eqz p1, :cond_3

    .line 73
    goto :goto_0

    .line 74
    :cond_3
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 76
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->Z()I

    .line 79
    move-result p1

    .line 80
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 82
    if-eq p1, v1, :cond_2

    .line 84
    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->f:I

    .line 86
    return-void

    .line 87
    :cond_4
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 89
    and-int/lit8 v0, v0, 0x7

    .line 91
    if-eqz v0, :cond_7

    .line 93
    if-ne v0, v1, :cond_6

    .line 95
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 97
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->a0()I

    .line 100
    move-result v0

    .line 101
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 103
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 106
    move-result v1

    .line 107
    add-int/2addr v1, v0

    .line 108
    :cond_5
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 110
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->W()J

    .line 113
    move-result-wide v2

    .line 114
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 117
    move-result-object v0

    .line 118
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 121
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 123
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 126
    move-result v0

    .line 127
    if-lt v0, v1, :cond_5

    .line 129
    invoke-direct {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/a0;->b0(I)V

    .line 132
    return-void

    .line 133
    :cond_6
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 136
    move-result-object p1

    .line 137
    throw p1

    .line 138
    :cond_7
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 140
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->W()J

    .line 143
    move-result-wide v0

    .line 144
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 147
    move-result-object v0

    .line 148
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 151
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 153
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->j()Z

    .line 156
    move-result v0

    .line 157
    if-eqz v0, :cond_8

    .line 159
    :goto_0
    return-void

    .line 160
    :cond_8
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 162
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->Z()I

    .line 165
    move-result v0

    .line 166
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 168
    if-eq v0, v1, :cond_7

    .line 170
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->f:I

    .line 172
    return-void
.end method

.method public a0(Ljava/util/List;Z)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "target",
            "requireUtf8"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;Z)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 3
    and-int/lit8 v0, v0, 0x7

    .line 5
    const/4 v1, 0x2

    .line 6
    if-ne v0, v1, :cond_5

    .line 8
    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/z1;

    .line 10
    if-eqz v0, :cond_2

    .line 12
    if-nez p2, :cond_2

    .line 14
    move-object v0, p1

    .line 15
    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/z1;

    .line 17
    :cond_0
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->g()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 20
    move-result-object p1

    .line 21
    invoke-interface {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/z1;->p2(Lcom/google/crypto/tink/shaded/protobuf/u;)V

    .line 24
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 26
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->j()Z

    .line 29
    move-result p1

    .line 30
    if-eqz p1, :cond_1

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 35
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->Z()I

    .line 38
    move-result p1

    .line 39
    iget p2, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 41
    if-eq p1, p2, :cond_0

    .line 43
    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->f:I

    .line 45
    return-void

    .line 46
    :cond_2
    if-eqz p2, :cond_3

    .line 48
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->I()Ljava/lang/String;

    .line 51
    move-result-object v0

    .line 52
    goto :goto_0

    .line 53
    :cond_3
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->G()Ljava/lang/String;

    .line 56
    move-result-object v0

    .line 57
    :goto_0
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 60
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 62
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->j()Z

    .line 65
    move-result v0

    .line 66
    if-eqz v0, :cond_4

    .line 68
    :goto_1
    return-void

    .line 69
    :cond_4
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 71
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->Z()I

    .line 74
    move-result v0

    .line 75
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 77
    if-eq v0, v1, :cond_2

    .line 79
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->f:I

    .line 81
    return-void

    .line 82
    :cond_5
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 85
    move-result-object p1

    .line 86
    throw p1
.end method

.method public b()J
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->c0(I)V

    .line 5
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 7
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->U()J

    .line 10
    move-result-wide v0

    .line 11
    return-wide v0
.end method

.method public c()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->c0(I)V

    .line 5
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 7
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->a0()I

    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public d()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->c0(I)V

    .line 5
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 7
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->A()I

    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public e()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->c0(I)V

    .line 5
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 7
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->V()I

    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public f(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "target"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/q;

    .line 3
    const/4 v1, 0x2

    .line 4
    if-eqz v0, :cond_4

    .line 6
    move-object v0, p1

    .line 7
    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/q;

    .line 9
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 11
    and-int/lit8 p1, p1, 0x7

    .line 13
    if-eqz p1, :cond_2

    .line 15
    if-ne p1, v1, :cond_1

    .line 17
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 19
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->a0()I

    .line 22
    move-result p1

    .line 23
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 25
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 28
    move-result v1

    .line 29
    add-int/2addr v1, p1

    .line 30
    :cond_0
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 32
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->v()Z

    .line 35
    move-result p1

    .line 36
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/q;->C(Z)V

    .line 39
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 41
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 44
    move-result p1

    .line 45
    if-lt p1, v1, :cond_0

    .line 47
    invoke-direct {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/a0;->b0(I)V

    .line 50
    return-void

    .line 51
    :cond_1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 54
    move-result-object p1

    .line 55
    throw p1

    .line 56
    :cond_2
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 58
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->v()Z

    .line 61
    move-result p1

    .line 62
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/q;->C(Z)V

    .line 65
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 67
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->j()Z

    .line 70
    move-result p1

    .line 71
    if-eqz p1, :cond_3

    .line 73
    goto :goto_0

    .line 74
    :cond_3
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 76
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->Z()I

    .line 79
    move-result p1

    .line 80
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 82
    if-eq p1, v1, :cond_2

    .line 84
    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->f:I

    .line 86
    return-void

    .line 87
    :cond_4
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 89
    and-int/lit8 v0, v0, 0x7

    .line 91
    if-eqz v0, :cond_7

    .line 93
    if-ne v0, v1, :cond_6

    .line 95
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 97
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->a0()I

    .line 100
    move-result v0

    .line 101
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 103
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 106
    move-result v1

    .line 107
    add-int/2addr v1, v0

    .line 108
    :cond_5
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 110
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->v()Z

    .line 113
    move-result v0

    .line 114
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 117
    move-result-object v0

    .line 118
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 121
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 123
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 126
    move-result v0

    .line 127
    if-lt v0, v1, :cond_5

    .line 129
    invoke-direct {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/a0;->b0(I)V

    .line 132
    return-void

    .line 133
    :cond_6
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 136
    move-result-object p1

    .line 137
    throw p1

    .line 138
    :cond_7
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 140
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->v()Z

    .line 143
    move-result v0

    .line 144
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 147
    move-result-object v0

    .line 148
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 151
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 153
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->j()Z

    .line 156
    move-result v0

    .line 157
    if-eqz v0, :cond_8

    .line 159
    :goto_0
    return-void

    .line 160
    :cond_8
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 162
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->Z()I

    .line 165
    move-result v0

    .line 166
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 168
    if-eq v0, v1, :cond_7

    .line 170
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->f:I

    .line 172
    return-void
.end method

.method public g()Lcom/google/crypto/tink/shaded/protobuf/u;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->c0(I)V

    .line 5
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 7
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->y()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public getTag()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 3
    return v0
.end method

.method public h(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "target"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/q1;

    .line 3
    const/4 v1, 0x2

    .line 4
    if-eqz v0, :cond_4

    .line 6
    move-object v0, p1

    .line 7
    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/q1;

    .line 9
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 11
    and-int/lit8 p1, p1, 0x7

    .line 13
    if-eqz p1, :cond_2

    .line 15
    if-ne p1, v1, :cond_1

    .line 17
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 19
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->a0()I

    .line 22
    move-result p1

    .line 23
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 25
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 28
    move-result v1

    .line 29
    add-int/2addr v1, p1

    .line 30
    :cond_0
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 32
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->V()I

    .line 35
    move-result p1

    .line 36
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/q1;->d0(I)V

    .line 39
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 41
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 44
    move-result p1

    .line 45
    if-lt p1, v1, :cond_0

    .line 47
    invoke-direct {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/a0;->b0(I)V

    .line 50
    return-void

    .line 51
    :cond_1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 54
    move-result-object p1

    .line 55
    throw p1

    .line 56
    :cond_2
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 58
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->V()I

    .line 61
    move-result p1

    .line 62
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/q1;->d0(I)V

    .line 65
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 67
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->j()Z

    .line 70
    move-result p1

    .line 71
    if-eqz p1, :cond_3

    .line 73
    goto :goto_0

    .line 74
    :cond_3
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 76
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->Z()I

    .line 79
    move-result p1

    .line 80
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 82
    if-eq p1, v1, :cond_2

    .line 84
    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->f:I

    .line 86
    return-void

    .line 87
    :cond_4
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 89
    and-int/lit8 v0, v0, 0x7

    .line 91
    if-eqz v0, :cond_7

    .line 93
    if-ne v0, v1, :cond_6

    .line 95
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 97
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->a0()I

    .line 100
    move-result v0

    .line 101
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 103
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 106
    move-result v1

    .line 107
    add-int/2addr v1, v0

    .line 108
    :cond_5
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 110
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->V()I

    .line 113
    move-result v0

    .line 114
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 117
    move-result-object v0

    .line 118
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 121
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 123
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 126
    move-result v0

    .line 127
    if-lt v0, v1, :cond_5

    .line 129
    invoke-direct {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/a0;->b0(I)V

    .line 132
    return-void

    .line 133
    :cond_6
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 136
    move-result-object p1

    .line 137
    throw p1

    .line 138
    :cond_7
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 140
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->V()I

    .line 143
    move-result v0

    .line 144
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 147
    move-result-object v0

    .line 148
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 151
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 153
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->j()Z

    .line 156
    move-result v0

    .line 157
    if-eqz v0, :cond_8

    .line 159
    :goto_0
    return-void

    .line 160
    :cond_8
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 162
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->Z()I

    .line 165
    move-result v0

    .line 166
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 168
    if-eq v0, v1, :cond_7

    .line 170
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->f:I

    .line 172
    return-void
.end method

.method public i()J
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->c0(I)V

    .line 5
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 7
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->b0()J

    .line 10
    move-result-wide v0

    .line 11
    return-wide v0
.end method

.method public j(Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "target"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/f2;

    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz v0, :cond_4

    .line 7
    move-object v0, p1

    .line 8
    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/f2;

    .line 10
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 12
    and-int/lit8 p1, p1, 0x7

    .line 14
    if-eq p1, v2, :cond_2

    .line 16
    if-ne p1, v1, :cond_1

    .line 18
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 20
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->a0()I

    .line 23
    move-result p1

    .line 24
    invoke-direct {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/a0;->e0(I)V

    .line 27
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 29
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 32
    move-result v1

    .line 33
    add-int/2addr v1, p1

    .line 34
    :cond_0
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 36
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->U()J

    .line 39
    move-result-wide v2

    .line 40
    invoke-virtual {v0, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/f2;->H(J)V

    .line 43
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 45
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 48
    move-result p1

    .line 49
    if-lt p1, v1, :cond_0

    .line 51
    goto :goto_0

    .line 52
    :cond_1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 55
    move-result-object p1

    .line 56
    throw p1

    .line 57
    :cond_2
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 59
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->U()J

    .line 62
    move-result-wide v1

    .line 63
    invoke-virtual {v0, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/f2;->H(J)V

    .line 66
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 68
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->j()Z

    .line 71
    move-result p1

    .line 72
    if-eqz p1, :cond_3

    .line 74
    goto :goto_0

    .line 75
    :cond_3
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 77
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->Z()I

    .line 80
    move-result p1

    .line 81
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 83
    if-eq p1, v1, :cond_2

    .line 85
    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->f:I

    .line 87
    return-void

    .line 88
    :cond_4
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 90
    and-int/lit8 v0, v0, 0x7

    .line 92
    if-eq v0, v2, :cond_7

    .line 94
    if-ne v0, v1, :cond_6

    .line 96
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 98
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->a0()I

    .line 101
    move-result v0

    .line 102
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->e0(I)V

    .line 105
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 107
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 110
    move-result v1

    .line 111
    add-int/2addr v1, v0

    .line 112
    :cond_5
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 114
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->U()J

    .line 117
    move-result-wide v2

    .line 118
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 121
    move-result-object v0

    .line 122
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 125
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 127
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 130
    move-result v0

    .line 131
    if-lt v0, v1, :cond_5

    .line 133
    goto :goto_0

    .line 134
    :cond_6
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 137
    move-result-object p1

    .line 138
    throw p1

    .line 139
    :cond_7
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 141
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->U()J

    .line 144
    move-result-wide v0

    .line 145
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 148
    move-result-object v0

    .line 149
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 152
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 154
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->j()Z

    .line 157
    move-result v0

    .line 158
    if-eqz v0, :cond_8

    .line 160
    :goto_0
    return-void

    .line 161
    :cond_8
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 163
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->Z()I

    .line 166
    move-result v0

    .line 167
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 169
    if-eq v0, v1, :cond_7

    .line 171
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->f:I

    .line 173
    return-void
.end method

.method public k(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "target"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/q1;

    .line 3
    const/4 v1, 0x2

    .line 4
    if-eqz v0, :cond_4

    .line 6
    move-object v0, p1

    .line 7
    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/q1;

    .line 9
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 11
    and-int/lit8 p1, p1, 0x7

    .line 13
    if-eqz p1, :cond_2

    .line 15
    if-ne p1, v1, :cond_1

    .line 17
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 19
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->a0()I

    .line 22
    move-result p1

    .line 23
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 25
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 28
    move-result v1

    .line 29
    add-int/2addr v1, p1

    .line 30
    :cond_0
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 32
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->G()I

    .line 35
    move-result p1

    .line 36
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/q1;->d0(I)V

    .line 39
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 41
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 44
    move-result p1

    .line 45
    if-lt p1, v1, :cond_0

    .line 47
    invoke-direct {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/a0;->b0(I)V

    .line 50
    return-void

    .line 51
    :cond_1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 54
    move-result-object p1

    .line 55
    throw p1

    .line 56
    :cond_2
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 58
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->G()I

    .line 61
    move-result p1

    .line 62
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/q1;->d0(I)V

    .line 65
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 67
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->j()Z

    .line 70
    move-result p1

    .line 71
    if-eqz p1, :cond_3

    .line 73
    goto :goto_0

    .line 74
    :cond_3
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 76
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->Z()I

    .line 79
    move-result p1

    .line 80
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 82
    if-eq p1, v1, :cond_2

    .line 84
    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->f:I

    .line 86
    return-void

    .line 87
    :cond_4
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 89
    and-int/lit8 v0, v0, 0x7

    .line 91
    if-eqz v0, :cond_7

    .line 93
    if-ne v0, v1, :cond_6

    .line 95
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 97
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->a0()I

    .line 100
    move-result v0

    .line 101
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 103
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 106
    move-result v1

    .line 107
    add-int/2addr v1, v0

    .line 108
    :cond_5
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 110
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->G()I

    .line 113
    move-result v0

    .line 114
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 117
    move-result-object v0

    .line 118
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 121
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 123
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 126
    move-result v0

    .line 127
    if-lt v0, v1, :cond_5

    .line 129
    invoke-direct {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/a0;->b0(I)V

    .line 132
    return-void

    .line 133
    :cond_6
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 136
    move-result-object p1

    .line 137
    throw p1

    .line 138
    :cond_7
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 140
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->G()I

    .line 143
    move-result v0

    .line 144
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 147
    move-result-object v0

    .line 148
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 151
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 153
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->j()Z

    .line 156
    move-result v0

    .line 157
    if-eqz v0, :cond_8

    .line 159
    :goto_0
    return-void

    .line 160
    :cond_8
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 162
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->Z()I

    .line 165
    move-result v0

    .line 166
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 168
    if-eq v0, v1, :cond_7

    .line 170
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->f:I

    .line 172
    return-void
.end method

.method public l(Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "target"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/q1;

    .line 3
    const/4 v1, 0x5

    .line 4
    const/4 v2, 0x2

    .line 5
    if-eqz v0, :cond_5

    .line 7
    move-object v0, p1

    .line 8
    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/q1;

    .line 10
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 12
    and-int/lit8 p1, p1, 0x7

    .line 14
    if-eq p1, v2, :cond_3

    .line 16
    if-ne p1, v1, :cond_2

    .line 18
    :cond_0
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 20
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->B()I

    .line 23
    move-result p1

    .line 24
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/q1;->d0(I)V

    .line 27
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 29
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->j()Z

    .line 32
    move-result p1

    .line 33
    if-eqz p1, :cond_1

    .line 35
    goto/16 :goto_0

    .line 37
    :cond_1
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 39
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->Z()I

    .line 42
    move-result p1

    .line 43
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 45
    if-eq p1, v1, :cond_0

    .line 47
    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->f:I

    .line 49
    return-void

    .line 50
    :cond_2
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 53
    move-result-object p1

    .line 54
    throw p1

    .line 55
    :cond_3
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 57
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->a0()I

    .line 60
    move-result p1

    .line 61
    invoke-direct {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/a0;->d0(I)V

    .line 64
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 66
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 69
    move-result v1

    .line 70
    add-int v3, v1, p1

    .line 72
    :cond_4
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 74
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->B()I

    .line 77
    move-result p1

    .line 78
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/q1;->d0(I)V

    .line 81
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 83
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 86
    move-result p1

    .line 87
    if-lt p1, v3, :cond_4

    .line 89
    goto :goto_0

    .line 90
    :cond_5
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 92
    and-int/lit8 v0, v0, 0x7

    .line 94
    if-eq v0, v2, :cond_9

    .line 96
    if-ne v0, v1, :cond_8

    .line 98
    :cond_6
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 100
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->B()I

    .line 103
    move-result v0

    .line 104
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 107
    move-result-object v0

    .line 108
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 111
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 113
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->j()Z

    .line 116
    move-result v0

    .line 117
    if-eqz v0, :cond_7

    .line 119
    goto :goto_0

    .line 120
    :cond_7
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 122
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->Z()I

    .line 125
    move-result v0

    .line 126
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 128
    if-eq v0, v1, :cond_6

    .line 130
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->f:I

    .line 132
    return-void

    .line 133
    :cond_8
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 136
    move-result-object p1

    .line 137
    throw p1

    .line 138
    :cond_9
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 140
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->a0()I

    .line 143
    move-result v0

    .line 144
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->d0(I)V

    .line 147
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 149
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 152
    move-result v1

    .line 153
    add-int/2addr v1, v0

    .line 154
    :cond_a
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 156
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->B()I

    .line 159
    move-result v0

    .line 160
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 163
    move-result-object v0

    .line 164
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 167
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 169
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 172
    move-result v0

    .line 173
    if-lt v0, v1, :cond_a

    .line 175
    :goto_0
    return-void
.end method

.method public m()I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->f:I

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->f:I

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 13
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->Z()I

    .line 16
    move-result v0

    .line 17
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 19
    :goto_0
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 21
    if-eqz v0, :cond_2

    .line 23
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->e:I

    .line 25
    if-ne v0, v1, :cond_1

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    ushr-int/lit8 v0, v0, 0x3

    .line 30
    return v0

    .line 31
    :cond_2
    :goto_1
    const v0, 0x7fffffff

    .line 34
    return v0
.end method

.method public n(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "target"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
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
    invoke-virtual {p0, p1, v0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->a0(Ljava/util/List;Z)V

    .line 5
    return-void
.end method

.method public o(Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "target"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/g1;

    .line 3
    const/4 v1, 0x5

    .line 4
    const/4 v2, 0x2

    .line 5
    if-eqz v0, :cond_5

    .line 7
    move-object v0, p1

    .line 8
    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/g1;

    .line 10
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 12
    and-int/lit8 p1, p1, 0x7

    .line 14
    if-eq p1, v2, :cond_3

    .line 16
    if-ne p1, v1, :cond_2

    .line 18
    :cond_0
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 20
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->D()F

    .line 23
    move-result p1

    .line 24
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/g1;->P(F)V

    .line 27
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 29
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->j()Z

    .line 32
    move-result p1

    .line 33
    if-eqz p1, :cond_1

    .line 35
    goto/16 :goto_0

    .line 37
    :cond_1
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 39
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->Z()I

    .line 42
    move-result p1

    .line 43
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 45
    if-eq p1, v1, :cond_0

    .line 47
    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->f:I

    .line 49
    return-void

    .line 50
    :cond_2
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 53
    move-result-object p1

    .line 54
    throw p1

    .line 55
    :cond_3
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 57
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->a0()I

    .line 60
    move-result p1

    .line 61
    invoke-direct {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/a0;->d0(I)V

    .line 64
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 66
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 69
    move-result v1

    .line 70
    add-int v3, v1, p1

    .line 72
    :cond_4
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 74
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->D()F

    .line 77
    move-result p1

    .line 78
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/g1;->P(F)V

    .line 81
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 83
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 86
    move-result p1

    .line 87
    if-lt p1, v3, :cond_4

    .line 89
    goto :goto_0

    .line 90
    :cond_5
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 92
    and-int/lit8 v0, v0, 0x7

    .line 94
    if-eq v0, v2, :cond_9

    .line 96
    if-ne v0, v1, :cond_8

    .line 98
    :cond_6
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 100
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->D()F

    .line 103
    move-result v0

    .line 104
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 107
    move-result-object v0

    .line 108
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 111
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 113
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->j()Z

    .line 116
    move-result v0

    .line 117
    if-eqz v0, :cond_7

    .line 119
    goto :goto_0

    .line 120
    :cond_7
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 122
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->Z()I

    .line 125
    move-result v0

    .line 126
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 128
    if-eq v0, v1, :cond_6

    .line 130
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->f:I

    .line 132
    return-void

    .line 133
    :cond_8
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 136
    move-result-object p1

    .line 137
    throw p1

    .line 138
    :cond_9
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 140
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->a0()I

    .line 143
    move-result v0

    .line 144
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->d0(I)V

    .line 147
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 149
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 152
    move-result v1

    .line 153
    add-int/2addr v1, v0

    .line 154
    :cond_a
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 156
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->D()F

    .line 159
    move-result v0

    .line 160
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 163
    move-result-object v0

    .line 164
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 167
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 169
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 172
    move-result v0

    .line 173
    if-lt v0, v1, :cond_a

    .line 175
    :goto_0
    return-void
.end method

.method public p()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 3
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->g0()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public q()Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 3
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->j()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 9
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 11
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->e:I

    .line 13
    if-ne v0, v1, :cond_0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 18
    invoke-virtual {v1, v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->h0(I)Z

    .line 21
    move-result v0

    .line 22
    return v0

    .line 23
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 24
    return v0
.end method

.method public r(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "target"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/google/crypto/tink/shaded/protobuf/u;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 3
    and-int/lit8 v0, v0, 0x7

    .line 5
    const/4 v1, 0x2

    .line 6
    if-ne v0, v1, :cond_2

    .line 8
    :cond_0
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->g()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 11
    move-result-object v0

    .line 12
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 17
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->j()Z

    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 23
    return-void

    .line 24
    :cond_1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 26
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->Z()I

    .line 29
    move-result v0

    .line 30
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 32
    if-eq v0, v1, :cond_0

    .line 34
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->f:I

    .line 36
    return-void

    .line 37
    :cond_2
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 40
    move-result-object p1

    .line 41
    throw p1
.end method

.method public readDouble()D
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->c0(I)V

    .line 5
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 7
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->z()D

    .line 10
    move-result-wide v0

    .line 11
    return-wide v0
.end method

.method public readFloat()F
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x5

    .line 2
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->c0(I)V

    .line 5
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 7
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->D()F

    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public s(Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "target"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Double;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/e0;

    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz v0, :cond_4

    .line 7
    move-object v0, p1

    .line 8
    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/e0;

    .line 10
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 12
    and-int/lit8 p1, p1, 0x7

    .line 14
    if-eq p1, v2, :cond_2

    .line 16
    if-ne p1, v1, :cond_1

    .line 18
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 20
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->a0()I

    .line 23
    move-result p1

    .line 24
    invoke-direct {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/a0;->e0(I)V

    .line 27
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 29
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 32
    move-result v1

    .line 33
    add-int/2addr v1, p1

    .line 34
    :cond_0
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 36
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->z()D

    .line 39
    move-result-wide v2

    .line 40
    invoke-virtual {v0, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/e0;->L(D)V

    .line 43
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 45
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 48
    move-result p1

    .line 49
    if-lt p1, v1, :cond_0

    .line 51
    goto :goto_0

    .line 52
    :cond_1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 55
    move-result-object p1

    .line 56
    throw p1

    .line 57
    :cond_2
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 59
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->z()D

    .line 62
    move-result-wide v1

    .line 63
    invoke-virtual {v0, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/e0;->L(D)V

    .line 66
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 68
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->j()Z

    .line 71
    move-result p1

    .line 72
    if-eqz p1, :cond_3

    .line 74
    goto :goto_0

    .line 75
    :cond_3
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 77
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->Z()I

    .line 80
    move-result p1

    .line 81
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 83
    if-eq p1, v1, :cond_2

    .line 85
    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->f:I

    .line 87
    return-void

    .line 88
    :cond_4
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 90
    and-int/lit8 v0, v0, 0x7

    .line 92
    if-eq v0, v2, :cond_7

    .line 94
    if-ne v0, v1, :cond_6

    .line 96
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 98
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->a0()I

    .line 101
    move-result v0

    .line 102
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->e0(I)V

    .line 105
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 107
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 110
    move-result v1

    .line 111
    add-int/2addr v1, v0

    .line 112
    :cond_5
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 114
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->z()D

    .line 117
    move-result-wide v2

    .line 118
    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 121
    move-result-object v0

    .line 122
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 125
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 127
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 130
    move-result v0

    .line 131
    if-lt v0, v1, :cond_5

    .line 133
    goto :goto_0

    .line 134
    :cond_6
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 137
    move-result-object p1

    .line 138
    throw p1

    .line 139
    :cond_7
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 141
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->z()D

    .line 144
    move-result-wide v0

    .line 145
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 148
    move-result-object v0

    .line 149
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 152
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 154
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->j()Z

    .line 157
    move-result v0

    .line 158
    if-eqz v0, :cond_8

    .line 160
    :goto_0
    return-void

    .line 161
    :cond_8
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 163
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->Z()I

    .line 166
    move-result v0

    .line 167
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 169
    if-eq v0, v1, :cond_7

    .line 171
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->f:I

    .line 173
    return-void
.end method

.method public t()J
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->c0(I)V

    .line 5
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 7
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->H()J

    .line 10
    move-result-wide v0

    .line 11
    return-wide v0
.end method

.method public u()J
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->c0(I)V

    .line 5
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 7
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->C()J

    .line 10
    move-result-wide v0

    .line 11
    return-wide v0
.end method

.method public v(Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "target"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/q1;

    .line 3
    const/4 v1, 0x5

    .line 4
    const/4 v2, 0x2

    .line 5
    if-eqz v0, :cond_5

    .line 7
    move-object v0, p1

    .line 8
    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/q1;

    .line 10
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 12
    and-int/lit8 p1, p1, 0x7

    .line 14
    if-eq p1, v2, :cond_3

    .line 16
    if-ne p1, v1, :cond_2

    .line 18
    :cond_0
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 20
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->T()I

    .line 23
    move-result p1

    .line 24
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/q1;->d0(I)V

    .line 27
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 29
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->j()Z

    .line 32
    move-result p1

    .line 33
    if-eqz p1, :cond_1

    .line 35
    goto/16 :goto_0

    .line 37
    :cond_1
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 39
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->Z()I

    .line 42
    move-result p1

    .line 43
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 45
    if-eq p1, v1, :cond_0

    .line 47
    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->f:I

    .line 49
    return-void

    .line 50
    :cond_2
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 53
    move-result-object p1

    .line 54
    throw p1

    .line 55
    :cond_3
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 57
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->a0()I

    .line 60
    move-result p1

    .line 61
    invoke-direct {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/a0;->d0(I)V

    .line 64
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 66
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 69
    move-result v1

    .line 70
    add-int v3, v1, p1

    .line 72
    :cond_4
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 74
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->T()I

    .line 77
    move-result p1

    .line 78
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/q1;->d0(I)V

    .line 81
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 83
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 86
    move-result p1

    .line 87
    if-lt p1, v3, :cond_4

    .line 89
    goto :goto_0

    .line 90
    :cond_5
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 92
    and-int/lit8 v0, v0, 0x7

    .line 94
    if-eq v0, v2, :cond_9

    .line 96
    if-ne v0, v1, :cond_8

    .line 98
    :cond_6
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 100
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->T()I

    .line 103
    move-result v0

    .line 104
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 107
    move-result-object v0

    .line 108
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 111
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 113
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->j()Z

    .line 116
    move-result v0

    .line 117
    if-eqz v0, :cond_7

    .line 119
    goto :goto_0

    .line 120
    :cond_7
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 122
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->Z()I

    .line 125
    move-result v0

    .line 126
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 128
    if-eq v0, v1, :cond_6

    .line 130
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->f:I

    .line 132
    return-void

    .line 133
    :cond_8
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 136
    move-result-object p1

    .line 137
    throw p1

    .line 138
    :cond_9
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 140
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->a0()I

    .line 143
    move-result v0

    .line 144
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->d0(I)V

    .line 147
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 149
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 152
    move-result v1

    .line 153
    add-int/2addr v1, v0

    .line 154
    :cond_a
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 156
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->T()I

    .line 159
    move-result v0

    .line 160
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 163
    move-result-object v0

    .line 164
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 167
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 169
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 172
    move-result v0

    .line 173
    if-lt v0, v1, :cond_a

    .line 175
    :goto_0
    return-void
.end method

.method public w()Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/a0;->c0(I)V

    .line 5
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 7
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->v()Z

    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public x(Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "target"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/f2;

    .line 3
    const/4 v1, 0x2

    .line 4
    if-eqz v0, :cond_4

    .line 6
    move-object v0, p1

    .line 7
    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/f2;

    .line 9
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 11
    and-int/lit8 p1, p1, 0x7

    .line 13
    if-eqz p1, :cond_2

    .line 15
    if-ne p1, v1, :cond_1

    .line 17
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 19
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->a0()I

    .line 22
    move-result p1

    .line 23
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 25
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 28
    move-result v1

    .line 29
    add-int/2addr v1, p1

    .line 30
    :cond_0
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 32
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->b0()J

    .line 35
    move-result-wide v2

    .line 36
    invoke-virtual {v0, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/f2;->H(J)V

    .line 39
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 41
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 44
    move-result p1

    .line 45
    if-lt p1, v1, :cond_0

    .line 47
    invoke-direct {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/a0;->b0(I)V

    .line 50
    return-void

    .line 51
    :cond_1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 54
    move-result-object p1

    .line 55
    throw p1

    .line 56
    :cond_2
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 58
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->b0()J

    .line 61
    move-result-wide v1

    .line 62
    invoke-virtual {v0, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/f2;->H(J)V

    .line 65
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 67
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->j()Z

    .line 70
    move-result p1

    .line 71
    if-eqz p1, :cond_3

    .line 73
    goto :goto_0

    .line 74
    :cond_3
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 76
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->Z()I

    .line 79
    move-result p1

    .line 80
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 82
    if-eq p1, v1, :cond_2

    .line 84
    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->f:I

    .line 86
    return-void

    .line 87
    :cond_4
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 89
    and-int/lit8 v0, v0, 0x7

    .line 91
    if-eqz v0, :cond_7

    .line 93
    if-ne v0, v1, :cond_6

    .line 95
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 97
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->a0()I

    .line 100
    move-result v0

    .line 101
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 103
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 106
    move-result v1

    .line 107
    add-int/2addr v1, v0

    .line 108
    :cond_5
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 110
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->b0()J

    .line 113
    move-result-wide v2

    .line 114
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 117
    move-result-object v0

    .line 118
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 121
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 123
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 126
    move-result v0

    .line 127
    if-lt v0, v1, :cond_5

    .line 129
    invoke-direct {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/a0;->b0(I)V

    .line 132
    return-void

    .line 133
    :cond_6
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 136
    move-result-object p1

    .line 137
    throw p1

    .line 138
    :cond_7
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 140
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->b0()J

    .line 143
    move-result-wide v0

    .line 144
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 147
    move-result-object v0

    .line 148
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 151
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 153
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->j()Z

    .line 156
    move-result v0

    .line 157
    if-eqz v0, :cond_8

    .line 159
    :goto_0
    return-void

    .line 160
    :cond_8
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 162
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->Z()I

    .line 165
    move-result v0

    .line 166
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 168
    if-eq v0, v1, :cond_7

    .line 170
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->f:I

    .line 172
    return-void
.end method

.method public y(Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "target"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/f2;

    .line 3
    const/4 v1, 0x2

    .line 4
    if-eqz v0, :cond_4

    .line 6
    move-object v0, p1

    .line 7
    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/f2;

    .line 9
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 11
    and-int/lit8 p1, p1, 0x7

    .line 13
    if-eqz p1, :cond_2

    .line 15
    if-ne p1, v1, :cond_1

    .line 17
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 19
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->a0()I

    .line 22
    move-result p1

    .line 23
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 25
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 28
    move-result v1

    .line 29
    add-int/2addr v1, p1

    .line 30
    :cond_0
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 32
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->H()J

    .line 35
    move-result-wide v2

    .line 36
    invoke-virtual {v0, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/f2;->H(J)V

    .line 39
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 41
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 44
    move-result p1

    .line 45
    if-lt p1, v1, :cond_0

    .line 47
    invoke-direct {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/a0;->b0(I)V

    .line 50
    return-void

    .line 51
    :cond_1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 54
    move-result-object p1

    .line 55
    throw p1

    .line 56
    :cond_2
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 58
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->H()J

    .line 61
    move-result-wide v1

    .line 62
    invoke-virtual {v0, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/f2;->H(J)V

    .line 65
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 67
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->j()Z

    .line 70
    move-result p1

    .line 71
    if-eqz p1, :cond_3

    .line 73
    goto :goto_0

    .line 74
    :cond_3
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 76
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->Z()I

    .line 79
    move-result p1

    .line 80
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 82
    if-eq p1, v1, :cond_2

    .line 84
    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->f:I

    .line 86
    return-void

    .line 87
    :cond_4
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 89
    and-int/lit8 v0, v0, 0x7

    .line 91
    if-eqz v0, :cond_7

    .line 93
    if-ne v0, v1, :cond_6

    .line 95
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 97
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->a0()I

    .line 100
    move-result v0

    .line 101
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 103
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 106
    move-result v1

    .line 107
    add-int/2addr v1, v0

    .line 108
    :cond_5
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 110
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->H()J

    .line 113
    move-result-wide v2

    .line 114
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 117
    move-result-object v0

    .line 118
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 121
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 123
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 126
    move-result v0

    .line 127
    if-lt v0, v1, :cond_5

    .line 129
    invoke-direct {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/a0;->b0(I)V

    .line 132
    return-void

    .line 133
    :cond_6
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 136
    move-result-object p1

    .line 137
    throw p1

    .line 138
    :cond_7
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 140
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->H()J

    .line 143
    move-result-wide v0

    .line 144
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 147
    move-result-object v0

    .line 148
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 151
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 153
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->j()Z

    .line 156
    move-result v0

    .line 157
    if-eqz v0, :cond_8

    .line 159
    :goto_0
    return-void

    .line 160
    :cond_8
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 162
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->Z()I

    .line 165
    move-result v0

    .line 166
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 168
    if-eq v0, v1, :cond_7

    .line 170
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->f:I

    .line 172
    return-void
.end method

.method public z(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "target"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/q1;

    .line 3
    const/4 v1, 0x2

    .line 4
    if-eqz v0, :cond_4

    .line 6
    move-object v0, p1

    .line 7
    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/q1;

    .line 9
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 11
    and-int/lit8 p1, p1, 0x7

    .line 13
    if-eqz p1, :cond_2

    .line 15
    if-ne p1, v1, :cond_1

    .line 17
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 19
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->a0()I

    .line 22
    move-result p1

    .line 23
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 25
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 28
    move-result v1

    .line 29
    add-int/2addr v1, p1

    .line 30
    :cond_0
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 32
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->A()I

    .line 35
    move-result p1

    .line 36
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/q1;->d0(I)V

    .line 39
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 41
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 44
    move-result p1

    .line 45
    if-lt p1, v1, :cond_0

    .line 47
    invoke-direct {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/a0;->b0(I)V

    .line 50
    return-void

    .line 51
    :cond_1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 54
    move-result-object p1

    .line 55
    throw p1

    .line 56
    :cond_2
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 58
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->A()I

    .line 61
    move-result p1

    .line 62
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/q1;->d0(I)V

    .line 65
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 67
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->j()Z

    .line 70
    move-result p1

    .line 71
    if-eqz p1, :cond_3

    .line 73
    goto :goto_0

    .line 74
    :cond_3
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 76
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->Z()I

    .line 79
    move-result p1

    .line 80
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 82
    if-eq p1, v1, :cond_2

    .line 84
    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->f:I

    .line 86
    return-void

    .line 87
    :cond_4
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 89
    and-int/lit8 v0, v0, 0x7

    .line 91
    if-eqz v0, :cond_7

    .line 93
    if-ne v0, v1, :cond_6

    .line 95
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 97
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->a0()I

    .line 100
    move-result v0

    .line 101
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 103
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 106
    move-result v1

    .line 107
    add-int/2addr v1, v0

    .line 108
    :cond_5
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 110
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->A()I

    .line 113
    move-result v0

    .line 114
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 117
    move-result-object v0

    .line 118
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 121
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 123
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->i()I

    .line 126
    move-result v0

    .line 127
    if-lt v0, v1, :cond_5

    .line 129
    invoke-direct {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/a0;->b0(I)V

    .line 132
    return-void

    .line 133
    :cond_6
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 136
    move-result-object p1

    .line 137
    throw p1

    .line 138
    :cond_7
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 140
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->A()I

    .line 143
    move-result v0

    .line 144
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 147
    move-result-object v0

    .line 148
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 151
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 153
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->j()Z

    .line 156
    move-result v0

    .line 157
    if-eqz v0, :cond_8

    .line 159
    :goto_0
    return-void

    .line 160
    :cond_8
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 162
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->Z()I

    .line 165
    move-result v0

    .line 166
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->d:I

    .line 168
    if-eq v0, v1, :cond_7

    .line 170
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/a0;->f:I

    .line 172
    return-void
.end method
