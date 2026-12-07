.class final Landroidx/datastore/preferences/protobuf/u0;
.super Landroidx/datastore/preferences/protobuf/t0;
.source "ExtensionSchemaLite.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/datastore/preferences/protobuf/t0<",
        "Landroidx/datastore/preferences/protobuf/i1$g;",
        ">;"
    }
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/datastore/preferences/protobuf/t0;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method a(Ljava/util/Map$Entry;)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map$Entry<",
            "**>;)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/datastore/preferences/protobuf/i1$g;

    .line 7
    iget p1, p1, Landroidx/datastore/preferences/protobuf/i1$g;->b:I

    .line 9
    return p1
.end method

.method b(Landroidx/datastore/preferences/protobuf/s0;Landroidx/datastore/preferences/protobuf/i2;I)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1, p2, p3}, Landroidx/datastore/preferences/protobuf/s0;->c(Landroidx/datastore/preferences/protobuf/i2;I)Landroidx/datastore/preferences/protobuf/i1$h;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method c(Ljava/lang/Object;)Landroidx/datastore/preferences/protobuf/c1;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")",
            "Landroidx/datastore/preferences/protobuf/c1<",
            "Landroidx/datastore/preferences/protobuf/i1$g;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Landroidx/datastore/preferences/protobuf/i1$e;

    .line 3
    iget-object p1, p1, Landroidx/datastore/preferences/protobuf/i1$e;->extensions:Landroidx/datastore/preferences/protobuf/c1;

    .line 5
    return-object p1
.end method

.method d(Ljava/lang/Object;)Landroidx/datastore/preferences/protobuf/c1;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")",
            "Landroidx/datastore/preferences/protobuf/c1<",
            "Landroidx/datastore/preferences/protobuf/i1$g;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Landroidx/datastore/preferences/protobuf/i1$e;

    .line 3
    invoke-virtual {p1}, Landroidx/datastore/preferences/protobuf/i1$e;->C2()Landroidx/datastore/preferences/protobuf/c1;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method e(Landroidx/datastore/preferences/protobuf/i2;)Z
    .locals 0

    .prologue
    .line 1
    instance-of p1, p1, Landroidx/datastore/preferences/protobuf/i1$e;

    .line 3
    return p1
.end method

.method f(Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/datastore/preferences/protobuf/i1$e;

    .line 3
    iget-object p1, p1, Landroidx/datastore/preferences/protobuf/i1$e;->extensions:Landroidx/datastore/preferences/protobuf/c1;

    .line 5
    invoke-virtual {p1}, Landroidx/datastore/preferences/protobuf/c1;->I()V

    .line 8
    return-void
.end method

.method g(Landroidx/datastore/preferences/protobuf/l3;Ljava/lang/Object;Landroidx/datastore/preferences/protobuf/s0;Landroidx/datastore/preferences/protobuf/c1;Ljava/lang/Object;Landroidx/datastore/preferences/protobuf/m4;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<UT:",
            "Ljava/lang/Object;",
            "UB:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/datastore/preferences/protobuf/l3;",
            "Ljava/lang/Object;",
            "Landroidx/datastore/preferences/protobuf/s0;",
            "Landroidx/datastore/preferences/protobuf/c1<",
            "Landroidx/datastore/preferences/protobuf/i1$g;",
            ">;TUB;",
            "Landroidx/datastore/preferences/protobuf/m4<",
            "TUT;TUB;>;)TUB;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    check-cast p2, Landroidx/datastore/preferences/protobuf/i1$h;

    .line 2
    invoke-virtual {p2}, Landroidx/datastore/preferences/protobuf/i1$h;->d()I

    move-result v0

    .line 3
    iget-object v1, p2, Landroidx/datastore/preferences/protobuf/i1$h;->d:Landroidx/datastore/preferences/protobuf/i1$g;

    .line 4
    iget-boolean v2, v1, Landroidx/datastore/preferences/protobuf/i1$g;->d:Z

    if-eqz v2, :cond_0

    .line 5
    iget-boolean v1, v1, Landroidx/datastore/preferences/protobuf/i1$g;->e:Z

    if-eqz v1, :cond_0

    .line 6
    sget-object p3, Landroidx/datastore/preferences/protobuf/u0$a;->a:[I

    invoke-virtual {p2}, Landroidx/datastore/preferences/protobuf/i1$h;->b()Landroidx/datastore/preferences/protobuf/u4$b;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget p3, p3, v1

    packed-switch p3, :pswitch_data_0

    .line 7
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance p3, Ljava/lang/StringBuilder;

    const-string p4, "Type cannot be packed: "

    invoke-direct {p3, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object p2, p2, Landroidx/datastore/preferences/protobuf/i1$h;->d:Landroidx/datastore/preferences/protobuf/i1$g;

    .line 8
    iget-object p2, p2, Landroidx/datastore/preferences/protobuf/i1$g;->c:Landroidx/datastore/preferences/protobuf/u4$b;

    .line 9
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 10
    :pswitch_0
    new-instance p3, Ljava/util/ArrayList;

    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    .line 11
    invoke-interface {p1, p3}, Landroidx/datastore/preferences/protobuf/l3;->z(Ljava/util/List;)V

    .line 12
    iget-object p1, p2, Landroidx/datastore/preferences/protobuf/i1$h;->d:Landroidx/datastore/preferences/protobuf/i1$g;

    .line 13
    iget-object p1, p1, Landroidx/datastore/preferences/protobuf/i1$g;->a:Landroidx/datastore/preferences/protobuf/p1$d;

    .line 14
    invoke-static {v0, p3, p1, p5, p6}, Landroidx/datastore/preferences/protobuf/p3;->B(ILjava/util/List;Landroidx/datastore/preferences/protobuf/p1$d;Ljava/lang/Object;Landroidx/datastore/preferences/protobuf/m4;)Ljava/lang/Object;

    move-result-object p5

    goto/16 :goto_0

    .line 15
    :pswitch_1
    new-instance p3, Ljava/util/ArrayList;

    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    .line 16
    invoke-interface {p1, p3}, Landroidx/datastore/preferences/protobuf/l3;->a(Ljava/util/List;)V

    goto/16 :goto_0

    .line 17
    :pswitch_2
    new-instance p3, Ljava/util/ArrayList;

    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    .line 18
    invoke-interface {p1, p3}, Landroidx/datastore/preferences/protobuf/l3;->h(Ljava/util/List;)V

    goto :goto_0

    .line 19
    :pswitch_3
    new-instance p3, Ljava/util/ArrayList;

    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    .line 20
    invoke-interface {p1, p3}, Landroidx/datastore/preferences/protobuf/l3;->j(Ljava/util/List;)V

    goto :goto_0

    .line 21
    :pswitch_4
    new-instance p3, Ljava/util/ArrayList;

    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    .line 22
    invoke-interface {p1, p3}, Landroidx/datastore/preferences/protobuf/l3;->v(Ljava/util/List;)V

    goto :goto_0

    .line 23
    :pswitch_5
    new-instance p3, Ljava/util/ArrayList;

    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    .line 24
    invoke-interface {p1, p3}, Landroidx/datastore/preferences/protobuf/l3;->D(Ljava/util/List;)V

    goto :goto_0

    .line 25
    :pswitch_6
    new-instance p3, Ljava/util/ArrayList;

    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    .line 26
    invoke-interface {p1, p3}, Landroidx/datastore/preferences/protobuf/l3;->f(Ljava/util/List;)V

    goto :goto_0

    .line 27
    :pswitch_7
    new-instance p3, Ljava/util/ArrayList;

    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    .line 28
    invoke-interface {p1, p3}, Landroidx/datastore/preferences/protobuf/l3;->l(Ljava/util/List;)V

    goto :goto_0

    .line 29
    :pswitch_8
    new-instance p3, Ljava/util/ArrayList;

    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    .line 30
    invoke-interface {p1, p3}, Landroidx/datastore/preferences/protobuf/l3;->C(Ljava/util/List;)V

    goto :goto_0

    .line 31
    :pswitch_9
    new-instance p3, Ljava/util/ArrayList;

    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    .line 32
    invoke-interface {p1, p3}, Landroidx/datastore/preferences/protobuf/l3;->k(Ljava/util/List;)V

    goto :goto_0

    .line 33
    :pswitch_a
    new-instance p3, Ljava/util/ArrayList;

    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    .line 34
    invoke-interface {p1, p3}, Landroidx/datastore/preferences/protobuf/l3;->x(Ljava/util/List;)V

    goto :goto_0

    .line 35
    :pswitch_b
    new-instance p3, Ljava/util/ArrayList;

    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    .line 36
    invoke-interface {p1, p3}, Landroidx/datastore/preferences/protobuf/l3;->y(Ljava/util/List;)V

    goto :goto_0

    .line 37
    :pswitch_c
    new-instance p3, Ljava/util/ArrayList;

    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    .line 38
    invoke-interface {p1, p3}, Landroidx/datastore/preferences/protobuf/l3;->o(Ljava/util/List;)V

    goto :goto_0

    .line 39
    :pswitch_d
    new-instance p3, Ljava/util/ArrayList;

    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    .line 40
    invoke-interface {p1, p3}, Landroidx/datastore/preferences/protobuf/l3;->s(Ljava/util/List;)V

    .line 41
    :goto_0
    iget-object p1, p2, Landroidx/datastore/preferences/protobuf/i1$h;->d:Landroidx/datastore/preferences/protobuf/i1$g;

    invoke-virtual {p4, p1, p3}, Landroidx/datastore/preferences/protobuf/c1;->O(Landroidx/datastore/preferences/protobuf/c1$c;Ljava/lang/Object;)V

    return-object p5

    .line 42
    :cond_0
    invoke-virtual {p2}, Landroidx/datastore/preferences/protobuf/i1$h;->b()Landroidx/datastore/preferences/protobuf/u4$b;

    move-result-object v1

    sget-object v2, Landroidx/datastore/preferences/protobuf/u4$b;->ENUM:Landroidx/datastore/preferences/protobuf/u4$b;

    if-ne v1, v2, :cond_2

    .line 43
    invoke-interface {p1}, Landroidx/datastore/preferences/protobuf/l3;->B()I

    move-result p1

    .line 44
    iget-object p3, p2, Landroidx/datastore/preferences/protobuf/i1$h;->d:Landroidx/datastore/preferences/protobuf/i1$g;

    .line 45
    iget-object p3, p3, Landroidx/datastore/preferences/protobuf/i1$g;->a:Landroidx/datastore/preferences/protobuf/p1$d;

    .line 46
    invoke-interface {p3, p1}, Landroidx/datastore/preferences/protobuf/p1$d;->a(I)Landroidx/datastore/preferences/protobuf/p1$c;

    move-result-object p3

    if-nez p3, :cond_1

    .line 47
    invoke-static {v0, p1, p5, p6}, Landroidx/datastore/preferences/protobuf/p3;->Q(IILjava/lang/Object;Landroidx/datastore/preferences/protobuf/m4;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    .line 48
    :cond_1
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    goto/16 :goto_1

    .line 49
    :cond_2
    sget-object p6, Landroidx/datastore/preferences/protobuf/u0$a;->a:[I

    invoke-virtual {p2}, Landroidx/datastore/preferences/protobuf/i1$h;->b()Landroidx/datastore/preferences/protobuf/u4$b;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    aget p6, p6, v0

    packed-switch p6, :pswitch_data_1

    const/4 p1, 0x0

    goto/16 :goto_1

    .line 50
    :pswitch_e
    invoke-virtual {p2}, Landroidx/datastore/preferences/protobuf/i1$h;->c()Landroidx/datastore/preferences/protobuf/i2;

    move-result-object p6

    invoke-virtual {p6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p6

    .line 51
    invoke-interface {p1, p6, p3}, Landroidx/datastore/preferences/protobuf/l3;->K(Ljava/lang/Class;Landroidx/datastore/preferences/protobuf/s0;)Ljava/lang/Object;

    move-result-object p1

    goto/16 :goto_1

    .line 52
    :pswitch_f
    invoke-virtual {p2}, Landroidx/datastore/preferences/protobuf/i1$h;->c()Landroidx/datastore/preferences/protobuf/i2;

    move-result-object p6

    invoke-virtual {p6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p6

    .line 53
    invoke-interface {p1, p6, p3}, Landroidx/datastore/preferences/protobuf/l3;->O(Ljava/lang/Class;Landroidx/datastore/preferences/protobuf/s0;)Ljava/lang/Object;

    move-result-object p1

    goto/16 :goto_1

    .line 54
    :pswitch_10
    invoke-interface {p1}, Landroidx/datastore/preferences/protobuf/l3;->G()Ljava/lang/String;

    move-result-object p1

    goto/16 :goto_1

    .line 55
    :pswitch_11
    invoke-interface {p1}, Landroidx/datastore/preferences/protobuf/l3;->g()Landroidx/datastore/preferences/protobuf/w;

    move-result-object p1

    goto/16 :goto_1

    .line 56
    :pswitch_12
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Shouldn\'t reach here."

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 57
    :pswitch_13
    invoke-interface {p1}, Landroidx/datastore/preferences/protobuf/l3;->F()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    goto/16 :goto_1

    .line 58
    :pswitch_14
    invoke-interface {p1}, Landroidx/datastore/preferences/protobuf/l3;->e()I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    goto :goto_1

    .line 59
    :pswitch_15
    invoke-interface {p1}, Landroidx/datastore/preferences/protobuf/l3;->b()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    goto :goto_1

    .line 60
    :pswitch_16
    invoke-interface {p1}, Landroidx/datastore/preferences/protobuf/l3;->H()I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    goto :goto_1

    .line 61
    :pswitch_17
    invoke-interface {p1}, Landroidx/datastore/preferences/protobuf/l3;->c()I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    goto :goto_1

    .line 62
    :pswitch_18
    invoke-interface {p1}, Landroidx/datastore/preferences/protobuf/l3;->w()Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    goto :goto_1

    .line 63
    :pswitch_19
    invoke-interface {p1}, Landroidx/datastore/preferences/protobuf/l3;->E()I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    goto :goto_1

    .line 64
    :pswitch_1a
    invoke-interface {p1}, Landroidx/datastore/preferences/protobuf/l3;->u()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    goto :goto_1

    .line 65
    :pswitch_1b
    invoke-interface {p1}, Landroidx/datastore/preferences/protobuf/l3;->B()I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    goto :goto_1

    .line 66
    :pswitch_1c
    invoke-interface {p1}, Landroidx/datastore/preferences/protobuf/l3;->i()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    goto :goto_1

    .line 67
    :pswitch_1d
    invoke-interface {p1}, Landroidx/datastore/preferences/protobuf/l3;->t()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    goto :goto_1

    .line 68
    :pswitch_1e
    invoke-interface {p1}, Landroidx/datastore/preferences/protobuf/l3;->readFloat()F

    move-result p1

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    goto :goto_1

    .line 69
    :pswitch_1f
    invoke-interface {p1}, Landroidx/datastore/preferences/protobuf/l3;->readDouble()D

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p1

    .line 70
    :goto_1
    invoke-virtual {p2}, Landroidx/datastore/preferences/protobuf/i1$h;->f()Z

    move-result p3

    if-eqz p3, :cond_3

    .line 71
    iget-object p2, p2, Landroidx/datastore/preferences/protobuf/i1$h;->d:Landroidx/datastore/preferences/protobuf/i1$g;

    invoke-virtual {p4, p2, p1}, Landroidx/datastore/preferences/protobuf/c1;->h(Landroidx/datastore/preferences/protobuf/c1$c;Ljava/lang/Object;)V

    return-object p5

    .line 72
    :cond_3
    sget-object p3, Landroidx/datastore/preferences/protobuf/u0$a;->a:[I

    invoke-virtual {p2}, Landroidx/datastore/preferences/protobuf/i1$h;->b()Landroidx/datastore/preferences/protobuf/u4$b;

    move-result-object p6

    invoke-virtual {p6}, Ljava/lang/Enum;->ordinal()I

    move-result p6

    aget p3, p3, p6

    const/16 p6, 0x11

    if-eq p3, p6, :cond_4

    const/16 p6, 0x12

    if-eq p3, p6, :cond_4

    goto :goto_2

    .line 73
    :cond_4
    iget-object p3, p2, Landroidx/datastore/preferences/protobuf/i1$h;->d:Landroidx/datastore/preferences/protobuf/i1$g;

    invoke-virtual {p4, p3}, Landroidx/datastore/preferences/protobuf/c1;->u(Landroidx/datastore/preferences/protobuf/c1$c;)Ljava/lang/Object;

    move-result-object p3

    if-eqz p3, :cond_5

    .line 74
    invoke-static {p3, p1}, Landroidx/datastore/preferences/protobuf/p1;->v(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    .line 75
    :cond_5
    :goto_2
    iget-object p2, p2, Landroidx/datastore/preferences/protobuf/i1$h;->d:Landroidx/datastore/preferences/protobuf/i1$g;

    invoke-virtual {p4, p2, p1}, Landroidx/datastore/preferences/protobuf/c1;->O(Landroidx/datastore/preferences/protobuf/c1$c;Ljava/lang/Object;)V

    return-object p5

    .line 6
    nop

    :pswitch_data_0
    .packed-switch 0x1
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

    .line 49
    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
    .end packed-switch
.end method

.method h(Landroidx/datastore/preferences/protobuf/l3;Ljava/lang/Object;Landroidx/datastore/preferences/protobuf/s0;Landroidx/datastore/preferences/protobuf/c1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/datastore/preferences/protobuf/l3;",
            "Ljava/lang/Object;",
            "Landroidx/datastore/preferences/protobuf/s0;",
            "Landroidx/datastore/preferences/protobuf/c1<",
            "Landroidx/datastore/preferences/protobuf/i1$g;",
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
    check-cast p2, Landroidx/datastore/preferences/protobuf/i1$h;

    .line 3
    invoke-virtual {p2}, Landroidx/datastore/preferences/protobuf/i1$h;->c()Landroidx/datastore/preferences/protobuf/i2;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    move-result-object v0

    .line 11
    invoke-interface {p1, v0, p3}, Landroidx/datastore/preferences/protobuf/l3;->K(Ljava/lang/Class;Landroidx/datastore/preferences/protobuf/s0;)Ljava/lang/Object;

    .line 14
    move-result-object p1

    .line 15
    iget-object p2, p2, Landroidx/datastore/preferences/protobuf/i1$h;->d:Landroidx/datastore/preferences/protobuf/i1$g;

    .line 17
    invoke-virtual {p4, p2, p1}, Landroidx/datastore/preferences/protobuf/c1;->O(Landroidx/datastore/preferences/protobuf/c1$c;Ljava/lang/Object;)V

    .line 20
    return-void
.end method

.method i(Landroidx/datastore/preferences/protobuf/w;Ljava/lang/Object;Landroidx/datastore/preferences/protobuf/s0;Landroidx/datastore/preferences/protobuf/c1;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/datastore/preferences/protobuf/w;",
            "Ljava/lang/Object;",
            "Landroidx/datastore/preferences/protobuf/s0;",
            "Landroidx/datastore/preferences/protobuf/c1<",
            "Landroidx/datastore/preferences/protobuf/i1$g;",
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
    check-cast p2, Landroidx/datastore/preferences/protobuf/i1$h;

    .line 3
    invoke-virtual {p2}, Landroidx/datastore/preferences/protobuf/i1$h;->c()Landroidx/datastore/preferences/protobuf/i2;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Landroidx/datastore/preferences/protobuf/i2;->N1()Landroidx/datastore/preferences/protobuf/i2$a;

    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Landroidx/datastore/preferences/protobuf/i2$a;->J1()Landroidx/datastore/preferences/protobuf/i2;

    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p1}, Landroidx/datastore/preferences/protobuf/w;->p0()[B

    .line 18
    move-result-object p1

    .line 19
    invoke-static {p1}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 22
    move-result-object p1

    .line 23
    const/4 v1, 0x1

    .line 24
    invoke-static {p1, v1}, Landroidx/datastore/preferences/protobuf/m;->T(Ljava/nio/ByteBuffer;Z)Landroidx/datastore/preferences/protobuf/m;

    .line 27
    move-result-object p1

    .line 28
    invoke-static {}, Landroidx/datastore/preferences/protobuf/g3;->a()Landroidx/datastore/preferences/protobuf/g3;

    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v1, v0, p1, p3}, Landroidx/datastore/preferences/protobuf/g3;->f(Ljava/lang/Object;Landroidx/datastore/preferences/protobuf/l3;Landroidx/datastore/preferences/protobuf/s0;)V

    .line 35
    iget-object p2, p2, Landroidx/datastore/preferences/protobuf/i1$h;->d:Landroidx/datastore/preferences/protobuf/i1$g;

    .line 37
    invoke-virtual {p4, p2, v0}, Landroidx/datastore/preferences/protobuf/c1;->O(Landroidx/datastore/preferences/protobuf/c1$c;Ljava/lang/Object;)V

    .line 40
    check-cast p1, Landroidx/datastore/preferences/protobuf/m$b;

    .line 42
    invoke-virtual {p1}, Landroidx/datastore/preferences/protobuf/m$b;->m()I

    .line 45
    move-result p1

    .line 46
    const p2, 0x7fffffff

    .line 49
    if-ne p1, p2, :cond_0

    .line 51
    return-void

    .line 52
    :cond_0
    invoke-static {}, Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException;->b()Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException;

    .line 55
    move-result-object p1

    .line 56
    throw p1
.end method

.method j(Landroidx/datastore/preferences/protobuf/w4;Ljava/util/Map$Entry;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/datastore/preferences/protobuf/w4;",
            "Ljava/util/Map$Entry<",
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
    invoke-interface {p2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroidx/datastore/preferences/protobuf/i1$g;

    .line 7
    iget-boolean v1, v0, Landroidx/datastore/preferences/protobuf/i1$g;->d:Z

    .line 9
    if-eqz v1, :cond_0

    .line 11
    sget-object v1, Landroidx/datastore/preferences/protobuf/u0$a;->a:[I

    .line 13
    iget-object v2, v0, Landroidx/datastore/preferences/protobuf/i1$g;->c:Landroidx/datastore/preferences/protobuf/u4$b;

    .line 15
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 18
    move-result v2

    .line 19
    aget v1, v1, v2

    .line 21
    const/4 v2, 0x0

    .line 22
    packed-switch v1, :pswitch_data_0

    .line 25
    goto/16 :goto_0

    .line 27
    :pswitch_0
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Ljava/util/List;

    .line 33
    if-eqz v1, :cond_1

    .line 35
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 38
    move-result v3

    .line 39
    if-nez v3, :cond_1

    .line 41
    iget v0, v0, Landroidx/datastore/preferences/protobuf/i1$g;->b:I

    .line 43
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 46
    move-result-object p2

    .line 47
    check-cast p2, Ljava/util/List;

    .line 49
    invoke-static {}, Landroidx/datastore/preferences/protobuf/g3;->a()Landroidx/datastore/preferences/protobuf/g3;

    .line 52
    move-result-object v3

    .line 53
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {v3, v1}, Landroidx/datastore/preferences/protobuf/g3;->i(Ljava/lang/Class;)Landroidx/datastore/preferences/protobuf/n3;

    .line 64
    move-result-object v1

    .line 65
    invoke-static {v0, p2, p1, v1}, Landroidx/datastore/preferences/protobuf/p3;->q0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Landroidx/datastore/preferences/protobuf/n3;)V

    .line 68
    return-void

    .line 69
    :pswitch_1
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 72
    move-result-object v1

    .line 73
    check-cast v1, Ljava/util/List;

    .line 75
    if-eqz v1, :cond_1

    .line 77
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 80
    move-result v3

    .line 81
    if-nez v3, :cond_1

    .line 83
    iget v0, v0, Landroidx/datastore/preferences/protobuf/i1$g;->b:I

    .line 85
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 88
    move-result-object p2

    .line 89
    check-cast p2, Ljava/util/List;

    .line 91
    invoke-static {}, Landroidx/datastore/preferences/protobuf/g3;->a()Landroidx/datastore/preferences/protobuf/g3;

    .line 94
    move-result-object v3

    .line 95
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 98
    move-result-object v1

    .line 99
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 102
    move-result-object v1

    .line 103
    invoke-virtual {v3, v1}, Landroidx/datastore/preferences/protobuf/g3;->i(Ljava/lang/Class;)Landroidx/datastore/preferences/protobuf/n3;

    .line 106
    move-result-object v1

    .line 107
    invoke-static {v0, p2, p1, v1}, Landroidx/datastore/preferences/protobuf/p3;->i0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Landroidx/datastore/preferences/protobuf/n3;)V

    .line 110
    return-void

    .line 111
    :pswitch_2
    iget v0, v0, Landroidx/datastore/preferences/protobuf/i1$g;->b:I

    .line 113
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 116
    move-result-object p2

    .line 117
    check-cast p2, Ljava/util/List;

    .line 119
    invoke-static {v0, p2, p1}, Landroidx/datastore/preferences/protobuf/p3;->B0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;)V

    .line 122
    return-void

    .line 123
    :pswitch_3
    iget v0, v0, Landroidx/datastore/preferences/protobuf/i1$g;->b:I

    .line 125
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 128
    move-result-object p2

    .line 129
    check-cast p2, Ljava/util/List;

    .line 131
    invoke-static {v0, p2, p1}, Landroidx/datastore/preferences/protobuf/p3;->W(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;)V

    .line 134
    return-void

    .line 135
    :pswitch_4
    iget v1, v0, Landroidx/datastore/preferences/protobuf/i1$g;->b:I

    .line 137
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 140
    move-result-object p2

    .line 141
    check-cast p2, Ljava/util/List;

    .line 143
    iget-boolean v0, v0, Landroidx/datastore/preferences/protobuf/i1$g;->e:Z

    .line 145
    invoke-static {v1, p2, p1, v0}, Landroidx/datastore/preferences/protobuf/p3;->k0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 148
    return-void

    .line 149
    :pswitch_5
    iget v1, v0, Landroidx/datastore/preferences/protobuf/i1$g;->b:I

    .line 151
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 154
    move-result-object p2

    .line 155
    check-cast p2, Ljava/util/List;

    .line 157
    iget-boolean v0, v0, Landroidx/datastore/preferences/protobuf/i1$g;->e:Z

    .line 159
    invoke-static {v1, p2, p1, v0}, Landroidx/datastore/preferences/protobuf/p3;->y0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 162
    return-void

    .line 163
    :pswitch_6
    iget v1, v0, Landroidx/datastore/preferences/protobuf/i1$g;->b:I

    .line 165
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 168
    move-result-object p2

    .line 169
    check-cast p2, Ljava/util/List;

    .line 171
    iget-boolean v0, v0, Landroidx/datastore/preferences/protobuf/i1$g;->e:Z

    .line 173
    invoke-static {v1, p2, p1, v0}, Landroidx/datastore/preferences/protobuf/p3;->w0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 176
    return-void

    .line 177
    :pswitch_7
    iget v1, v0, Landroidx/datastore/preferences/protobuf/i1$g;->b:I

    .line 179
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 182
    move-result-object p2

    .line 183
    check-cast p2, Ljava/util/List;

    .line 185
    iget-boolean v0, v0, Landroidx/datastore/preferences/protobuf/i1$g;->e:Z

    .line 187
    invoke-static {v1, p2, p1, v0}, Landroidx/datastore/preferences/protobuf/p3;->u0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 190
    return-void

    .line 191
    :pswitch_8
    iget v1, v0, Landroidx/datastore/preferences/protobuf/i1$g;->b:I

    .line 193
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 196
    move-result-object p2

    .line 197
    check-cast p2, Ljava/util/List;

    .line 199
    iget-boolean v0, v0, Landroidx/datastore/preferences/protobuf/i1$g;->e:Z

    .line 201
    invoke-static {v1, p2, p1, v0}, Landroidx/datastore/preferences/protobuf/p3;->s0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 204
    return-void

    .line 205
    :pswitch_9
    iget v1, v0, Landroidx/datastore/preferences/protobuf/i1$g;->b:I

    .line 207
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 210
    move-result-object p2

    .line 211
    check-cast p2, Ljava/util/List;

    .line 213
    iget-boolean v0, v0, Landroidx/datastore/preferences/protobuf/i1$g;->e:Z

    .line 215
    invoke-static {v1, p2, p1, v0}, Landroidx/datastore/preferences/protobuf/p3;->D0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 218
    return-void

    .line 219
    :pswitch_a
    iget v1, v0, Landroidx/datastore/preferences/protobuf/i1$g;->b:I

    .line 221
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 224
    move-result-object p2

    .line 225
    check-cast p2, Ljava/util/List;

    .line 227
    iget-boolean v0, v0, Landroidx/datastore/preferences/protobuf/i1$g;->e:Z

    .line 229
    invoke-static {v1, p2, p1, v0}, Landroidx/datastore/preferences/protobuf/p3;->U(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 232
    return-void

    .line 233
    :pswitch_b
    iget v1, v0, Landroidx/datastore/preferences/protobuf/i1$g;->b:I

    .line 235
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 238
    move-result-object p2

    .line 239
    check-cast p2, Ljava/util/List;

    .line 241
    iget-boolean v0, v0, Landroidx/datastore/preferences/protobuf/i1$g;->e:Z

    .line 243
    invoke-static {v1, p2, p1, v0}, Landroidx/datastore/preferences/protobuf/p3;->c0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 246
    return-void

    .line 247
    :pswitch_c
    iget v1, v0, Landroidx/datastore/preferences/protobuf/i1$g;->b:I

    .line 249
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 252
    move-result-object p2

    .line 253
    check-cast p2, Ljava/util/List;

    .line 255
    iget-boolean v0, v0, Landroidx/datastore/preferences/protobuf/i1$g;->e:Z

    .line 257
    invoke-static {v1, p2, p1, v0}, Landroidx/datastore/preferences/protobuf/p3;->e0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 260
    return-void

    .line 261
    :pswitch_d
    iget v1, v0, Landroidx/datastore/preferences/protobuf/i1$g;->b:I

    .line 263
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 266
    move-result-object p2

    .line 267
    check-cast p2, Ljava/util/List;

    .line 269
    iget-boolean v0, v0, Landroidx/datastore/preferences/protobuf/i1$g;->e:Z

    .line 271
    invoke-static {v1, p2, p1, v0}, Landroidx/datastore/preferences/protobuf/p3;->k0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 274
    return-void

    .line 275
    :pswitch_e
    iget v1, v0, Landroidx/datastore/preferences/protobuf/i1$g;->b:I

    .line 277
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 280
    move-result-object p2

    .line 281
    check-cast p2, Ljava/util/List;

    .line 283
    iget-boolean v0, v0, Landroidx/datastore/preferences/protobuf/i1$g;->e:Z

    .line 285
    invoke-static {v1, p2, p1, v0}, Landroidx/datastore/preferences/protobuf/p3;->F0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 288
    return-void

    .line 289
    :pswitch_f
    iget v1, v0, Landroidx/datastore/preferences/protobuf/i1$g;->b:I

    .line 291
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 294
    move-result-object p2

    .line 295
    check-cast p2, Ljava/util/List;

    .line 297
    iget-boolean v0, v0, Landroidx/datastore/preferences/protobuf/i1$g;->e:Z

    .line 299
    invoke-static {v1, p2, p1, v0}, Landroidx/datastore/preferences/protobuf/p3;->m0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 302
    return-void

    .line 303
    :pswitch_10
    iget v1, v0, Landroidx/datastore/preferences/protobuf/i1$g;->b:I

    .line 305
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 308
    move-result-object p2

    .line 309
    check-cast p2, Ljava/util/List;

    .line 311
    iget-boolean v0, v0, Landroidx/datastore/preferences/protobuf/i1$g;->e:Z

    .line 313
    invoke-static {v1, p2, p1, v0}, Landroidx/datastore/preferences/protobuf/p3;->g0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 316
    return-void

    .line 317
    :pswitch_11
    iget v1, v0, Landroidx/datastore/preferences/protobuf/i1$g;->b:I

    .line 319
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 322
    move-result-object p2

    .line 323
    check-cast p2, Ljava/util/List;

    .line 325
    iget-boolean v0, v0, Landroidx/datastore/preferences/protobuf/i1$g;->e:Z

    .line 327
    invoke-static {v1, p2, p1, v0}, Landroidx/datastore/preferences/protobuf/p3;->Y(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 330
    return-void

    .line 331
    :cond_0
    sget-object v1, Landroidx/datastore/preferences/protobuf/u0$a;->a:[I

    .line 333
    iget-object v2, v0, Landroidx/datastore/preferences/protobuf/i1$g;->c:Landroidx/datastore/preferences/protobuf/u4$b;

    .line 335
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 338
    move-result v2

    .line 339
    aget v1, v1, v2

    .line 341
    packed-switch v1, :pswitch_data_1

    .line 344
    :cond_1
    :goto_0
    return-void

    .line 345
    :pswitch_12
    iget v0, v0, Landroidx/datastore/preferences/protobuf/i1$g;->b:I

    .line 347
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 350
    move-result-object v1

    .line 351
    invoke-static {}, Landroidx/datastore/preferences/protobuf/g3;->a()Landroidx/datastore/preferences/protobuf/g3;

    .line 354
    move-result-object v2

    .line 355
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 358
    move-result-object p2

    .line 359
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 362
    move-result-object p2

    .line 363
    invoke-virtual {v2, p2}, Landroidx/datastore/preferences/protobuf/g3;->i(Ljava/lang/Class;)Landroidx/datastore/preferences/protobuf/n3;

    .line 366
    move-result-object p2

    .line 367
    invoke-interface {p1, v0, v1, p2}, Landroidx/datastore/preferences/protobuf/w4;->O(ILjava/lang/Object;Landroidx/datastore/preferences/protobuf/n3;)V

    .line 370
    return-void

    .line 371
    :pswitch_13
    iget v0, v0, Landroidx/datastore/preferences/protobuf/i1$g;->b:I

    .line 373
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 376
    move-result-object v1

    .line 377
    invoke-static {}, Landroidx/datastore/preferences/protobuf/g3;->a()Landroidx/datastore/preferences/protobuf/g3;

    .line 380
    move-result-object v2

    .line 381
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 384
    move-result-object p2

    .line 385
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 388
    move-result-object p2

    .line 389
    invoke-virtual {v2, p2}, Landroidx/datastore/preferences/protobuf/g3;->i(Ljava/lang/Class;)Landroidx/datastore/preferences/protobuf/n3;

    .line 392
    move-result-object p2

    .line 393
    invoke-interface {p1, v0, v1, p2}, Landroidx/datastore/preferences/protobuf/w4;->R(ILjava/lang/Object;Landroidx/datastore/preferences/protobuf/n3;)V

    .line 396
    return-void

    .line 397
    :pswitch_14
    iget v0, v0, Landroidx/datastore/preferences/protobuf/i1$g;->b:I

    .line 399
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 402
    move-result-object p2

    .line 403
    check-cast p2, Ljava/lang/String;

    .line 405
    invoke-interface {p1, v0, p2}, Landroidx/datastore/preferences/protobuf/w4;->e(ILjava/lang/String;)V

    .line 408
    return-void

    .line 409
    :pswitch_15
    iget v0, v0, Landroidx/datastore/preferences/protobuf/i1$g;->b:I

    .line 411
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 414
    move-result-object p2

    .line 415
    check-cast p2, Landroidx/datastore/preferences/protobuf/w;

    .line 417
    invoke-interface {p1, v0, p2}, Landroidx/datastore/preferences/protobuf/w4;->N(ILandroidx/datastore/preferences/protobuf/w;)V

    .line 420
    return-void

    .line 421
    :pswitch_16
    iget v0, v0, Landroidx/datastore/preferences/protobuf/i1$g;->b:I

    .line 423
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 426
    move-result-object p2

    .line 427
    check-cast p2, Ljava/lang/Integer;

    .line 429
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 432
    move-result p2

    .line 433
    invoke-interface {p1, v0, p2}, Landroidx/datastore/preferences/protobuf/w4;->h(II)V

    .line 436
    return-void

    .line 437
    :pswitch_17
    iget v0, v0, Landroidx/datastore/preferences/protobuf/i1$g;->b:I

    .line 439
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 442
    move-result-object p2

    .line 443
    check-cast p2, Ljava/lang/Long;

    .line 445
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 448
    move-result-wide v1

    .line 449
    invoke-interface {p1, v0, v1, v2}, Landroidx/datastore/preferences/protobuf/w4;->k(IJ)V

    .line 452
    return-void

    .line 453
    :pswitch_18
    iget v0, v0, Landroidx/datastore/preferences/protobuf/i1$g;->b:I

    .line 455
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 458
    move-result-object p2

    .line 459
    check-cast p2, Ljava/lang/Integer;

    .line 461
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 464
    move-result p2

    .line 465
    invoke-interface {p1, v0, p2}, Landroidx/datastore/preferences/protobuf/w4;->M(II)V

    .line 468
    return-void

    .line 469
    :pswitch_19
    iget v0, v0, Landroidx/datastore/preferences/protobuf/i1$g;->b:I

    .line 471
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 474
    move-result-object p2

    .line 475
    check-cast p2, Ljava/lang/Long;

    .line 477
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 480
    move-result-wide v1

    .line 481
    invoke-interface {p1, v0, v1, v2}, Landroidx/datastore/preferences/protobuf/w4;->y(IJ)V

    .line 484
    return-void

    .line 485
    :pswitch_1a
    iget v0, v0, Landroidx/datastore/preferences/protobuf/i1$g;->b:I

    .line 487
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 490
    move-result-object p2

    .line 491
    check-cast p2, Ljava/lang/Integer;

    .line 493
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 496
    move-result p2

    .line 497
    invoke-interface {p1, v0, p2}, Landroidx/datastore/preferences/protobuf/w4;->q(II)V

    .line 500
    return-void

    .line 501
    :pswitch_1b
    iget v0, v0, Landroidx/datastore/preferences/protobuf/i1$g;->b:I

    .line 503
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 506
    move-result-object p2

    .line 507
    check-cast p2, Ljava/lang/Integer;

    .line 509
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 512
    move-result p2

    .line 513
    invoke-interface {p1, v0, p2}, Landroidx/datastore/preferences/protobuf/w4;->l(II)V

    .line 516
    return-void

    .line 517
    :pswitch_1c
    iget v0, v0, Landroidx/datastore/preferences/protobuf/i1$g;->b:I

    .line 519
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 522
    move-result-object p2

    .line 523
    check-cast p2, Ljava/lang/Boolean;

    .line 525
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 528
    move-result p2

    .line 529
    invoke-interface {p1, v0, p2}, Landroidx/datastore/preferences/protobuf/w4;->p(IZ)V

    .line 532
    return-void

    .line 533
    :pswitch_1d
    iget v0, v0, Landroidx/datastore/preferences/protobuf/i1$g;->b:I

    .line 535
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 538
    move-result-object p2

    .line 539
    check-cast p2, Ljava/lang/Integer;

    .line 541
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 544
    move-result p2

    .line 545
    invoke-interface {p1, v0, p2}, Landroidx/datastore/preferences/protobuf/w4;->c(II)V

    .line 548
    return-void

    .line 549
    :pswitch_1e
    iget v0, v0, Landroidx/datastore/preferences/protobuf/i1$g;->b:I

    .line 551
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 554
    move-result-object p2

    .line 555
    check-cast p2, Ljava/lang/Long;

    .line 557
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 560
    move-result-wide v1

    .line 561
    invoke-interface {p1, v0, v1, v2}, Landroidx/datastore/preferences/protobuf/w4;->n(IJ)V

    .line 564
    return-void

    .line 565
    :pswitch_1f
    iget v0, v0, Landroidx/datastore/preferences/protobuf/i1$g;->b:I

    .line 567
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 570
    move-result-object p2

    .line 571
    check-cast p2, Ljava/lang/Integer;

    .line 573
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 576
    move-result p2

    .line 577
    invoke-interface {p1, v0, p2}, Landroidx/datastore/preferences/protobuf/w4;->h(II)V

    .line 580
    return-void

    .line 581
    :pswitch_20
    iget v0, v0, Landroidx/datastore/preferences/protobuf/i1$g;->b:I

    .line 583
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 586
    move-result-object p2

    .line 587
    check-cast p2, Ljava/lang/Long;

    .line 589
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 592
    move-result-wide v1

    .line 593
    invoke-interface {p1, v0, v1, v2}, Landroidx/datastore/preferences/protobuf/w4;->f(IJ)V

    .line 596
    return-void

    .line 597
    :pswitch_21
    iget v0, v0, Landroidx/datastore/preferences/protobuf/i1$g;->b:I

    .line 599
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 602
    move-result-object p2

    .line 603
    check-cast p2, Ljava/lang/Long;

    .line 605
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 608
    move-result-wide v1

    .line 609
    invoke-interface {p1, v0, v1, v2}, Landroidx/datastore/preferences/protobuf/w4;->F(IJ)V

    .line 612
    return-void

    .line 613
    :pswitch_22
    iget v0, v0, Landroidx/datastore/preferences/protobuf/i1$g;->b:I

    .line 615
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 618
    move-result-object p2

    .line 619
    check-cast p2, Ljava/lang/Float;

    .line 621
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 624
    move-result p2

    .line 625
    invoke-interface {p1, v0, p2}, Landroidx/datastore/preferences/protobuf/w4;->J(IF)V

    .line 628
    return-void

    .line 629
    :pswitch_23
    iget v0, v0, Landroidx/datastore/preferences/protobuf/i1$g;->b:I

    .line 631
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 634
    move-result-object p2

    .line 635
    check-cast p2, Ljava/lang/Double;

    .line 637
    invoke-virtual {p2}, Ljava/lang/Double;->doubleValue()D

    .line 640
    move-result-wide v1

    .line 641
    invoke-interface {p1, v0, v1, v2}, Landroidx/datastore/preferences/protobuf/w4;->B(ID)V

    .line 644
    return-void

    .line 22
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_11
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

    .line 341
    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
    .end packed-switch
.end method

.method k(Ljava/lang/Object;Landroidx/datastore/preferences/protobuf/c1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Landroidx/datastore/preferences/protobuf/c1<",
            "Landroidx/datastore/preferences/protobuf/i1$g;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Landroidx/datastore/preferences/protobuf/i1$e;

    .line 3
    iput-object p2, p1, Landroidx/datastore/preferences/protobuf/i1$e;->extensions:Landroidx/datastore/preferences/protobuf/c1;

    .line 5
    return-void
.end method
