.class Lnet/time4j/n0$c;
.super Lnet/time4j/n0$d;
.source "PlainTimestamp.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lnet/time4j/n0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lnet/time4j/n0$d<",
        "Ljava/math/BigDecimal;",
        ">;"
    }
.end annotation


# direct methods
.method constructor <init>(Lnet/time4j/engine/q;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/q<",
            "Ljava/math/BigDecimal;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lnet/time4j/n0$d;-><init>(Lnet/time4j/engine/q;Lnet/time4j/n0$a;)V

    .line 5
    return-void
.end method


# virtual methods
.method public bridge synthetic g(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/n0;

    .line 3
    check-cast p2, Ljava/math/BigDecimal;

    .line 5
    invoke-virtual {p0, p1, p2}, Lnet/time4j/n0$c;->q(Lnet/time4j/n0;Ljava/math/BigDecimal;)Z

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public bridge synthetic h(Ljava/lang/Object;Ljava/lang/Object;Z)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/n0;

    .line 3
    check-cast p2, Ljava/math/BigDecimal;

    .line 5
    invoke-virtual {p0, p1, p2, p3}, Lnet/time4j/n0$c;->s(Lnet/time4j/n0;Ljava/math/BigDecimal;Z)Lnet/time4j/n0;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public bridge synthetic l(Lnet/time4j/n0;Ljava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    check-cast p2, Ljava/math/BigDecimal;

    .line 3
    invoke-virtual {p0, p1, p2}, Lnet/time4j/n0$c;->q(Lnet/time4j/n0;Ljava/math/BigDecimal;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public bridge synthetic o(Lnet/time4j/n0;Ljava/lang/Object;Z)Lnet/time4j/n0;
    .locals 0

    .prologue
    .line 1
    check-cast p2, Ljava/math/BigDecimal;

    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lnet/time4j/n0$c;->s(Lnet/time4j/n0;Ljava/math/BigDecimal;Z)Lnet/time4j/n0;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public q(Lnet/time4j/n0;Ljava/math/BigDecimal;)Z
    .locals 1

    .prologue
    .line 1
    if-nez p2, :cond_0

    .line 3
    goto :goto_0

    .line 4
    :cond_0
    invoke-static {p0}, Lnet/time4j/n0$d;->b(Lnet/time4j/n0$d;)Lnet/time4j/engine/q;

    .line 7
    move-result-object p1

    .line 8
    invoke-interface {p1}, Lnet/time4j/engine/q;->Y0()Ljava/lang/Object;

    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Ljava/math/BigDecimal;

    .line 14
    invoke-static {p0}, Lnet/time4j/n0$d;->b(Lnet/time4j/n0$d;)Lnet/time4j/engine/q;

    .line 17
    move-result-object v0

    .line 18
    invoke-interface {v0}, Lnet/time4j/engine/q;->y0()Ljava/lang/Object;

    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Ljava/math/BigDecimal;

    .line 24
    invoke-virtual {p1, p2}, Ljava/math/BigDecimal;->compareTo(Ljava/math/BigDecimal;)I

    .line 27
    move-result p1

    .line 28
    if-gtz p1, :cond_1

    .line 30
    invoke-virtual {p2, v0}, Ljava/math/BigDecimal;->compareTo(Ljava/math/BigDecimal;)I

    .line 33
    move-result p1

    .line 34
    if-gtz p1, :cond_1

    .line 36
    const/4 p1, 0x1

    .line 37
    return p1

    .line 38
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 39
    return p1
.end method

.method public s(Lnet/time4j/n0;Ljava/math/BigDecimal;Z)Lnet/time4j/n0;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lnet/time4j/n0$c;->q(Lnet/time4j/n0;Ljava/math/BigDecimal;)Z

    .line 4
    move-result p3

    .line 5
    if-eqz p3, :cond_0

    .line 7
    invoke-static {p1}, Lnet/time4j/n0;->X(Lnet/time4j/n0;)Lnet/time4j/m0;

    .line 10
    move-result-object p3

    .line 11
    invoke-static {p0}, Lnet/time4j/n0$d;->b(Lnet/time4j/n0$d;)Lnet/time4j/engine/q;

    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p3, v0, p2}, Lnet/time4j/engine/r;->J(Lnet/time4j/engine/q;Ljava/lang/Object;)Lnet/time4j/engine/r;

    .line 18
    move-result-object p2

    .line 19
    check-cast p2, Lnet/time4j/m0;

    .line 21
    invoke-static {p1}, Lnet/time4j/n0;->W(Lnet/time4j/n0;)Lnet/time4j/l0;

    .line 24
    move-result-object p1

    .line 25
    invoke-static {p1, p2}, Lnet/time4j/n0;->E0(Lnet/time4j/l0;Lnet/time4j/m0;)Lnet/time4j/n0;

    .line 28
    move-result-object p1

    .line 29
    return-object p1

    .line 30
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 32
    new-instance p3, Ljava/lang/StringBuilder;

    .line 34
    const-string v0, "Out of range: "

    .line 36
    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 39
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 42
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    move-result-object p2

    .line 46
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 49
    throw p1
.end method
