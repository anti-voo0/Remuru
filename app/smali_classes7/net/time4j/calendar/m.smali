.class Lnet/time4j/calendar/m;
.super Ljava/lang/Object;
.source "EastAsianST.java"

# interfaces
.implements Lnet/time4j/format/v;
.implements Lnet/time4j/engine/a0;
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<D:",
        "Lnet/time4j/calendar/j<",
        "*TD;>;>",
        "Ljava/lang/Object;",
        "Lnet/time4j/format/v<",
        "Lnet/time4j/calendar/n0;",
        ">;",
        "Lnet/time4j/engine/a0<",
        "TD;",
        "Lnet/time4j/calendar/n0;",
        ">;",
        "Ljava/io/Serializable;"
    }
.end annotation


# static fields
.field private static final a:Lnet/time4j/calendar/m;

.field private static final serialVersionUID:J = 0x3f74f5c682feb07aL


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/calendar/m;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Lnet/time4j/calendar/m;->a:Lnet/time4j/calendar/m;

    .line 8
    return-void
.end method

.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method static H()Lnet/time4j/calendar/m;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<D:",
            "Lnet/time4j/calendar/j<",
            "*TD;>;>()",
            "Lnet/time4j/calendar/m<",
            "TD;>;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/m;->a:Lnet/time4j/calendar/m;

    .line 3
    return-object v0
.end method


# virtual methods
.method public A(Lnet/time4j/calendar/j;)Lnet/time4j/engine/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TD;)",
            "Lnet/time4j/engine/q<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance p1, Ljava/lang/AbstractMethodError;

    .line 3
    invoke-direct {p1}, Ljava/lang/AbstractMethodError;-><init>()V

    .line 6
    throw p1
.end method

.method public C()Lnet/time4j/calendar/n0;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/n0;->MAJOR_12_DAHAN_300:Lnet/time4j/calendar/n0;

    .line 3
    return-object v0
.end method

.method public D()Lnet/time4j/calendar/n0;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/n0;->MINOR_01_LICHUN_315:Lnet/time4j/calendar/n0;

    .line 3
    return-object v0
.end method

.method public F0(Lnet/time4j/engine/p;Lnet/time4j/engine/p;)I
    .locals 0

    .prologue
    .line 1
    invoke-interface {p1, p0}, Lnet/time4j/engine/p;->v(Lnet/time4j/engine/q;)Ljava/lang/Object;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lnet/time4j/calendar/n0;

    .line 7
    invoke-interface {p2, p0}, Lnet/time4j/engine/p;->v(Lnet/time4j/engine/q;)Ljava/lang/Object;

    .line 10
    move-result-object p2

    .line 11
    check-cast p2, Ljava/lang/Enum;

    .line 13
    invoke-virtual {p1, p2}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public J0(Lnet/time4j/engine/p;Ljava/lang/Appendable;Lnet/time4j/engine/d;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lnet/time4j/engine/ChronoException;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/format/a;->c:Lnet/time4j/engine/c;

    .line 3
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 5
    invoke-interface {p3, v0, v1}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    move-result-object p3

    .line 9
    check-cast p3, Ljava/util/Locale;

    .line 11
    invoke-interface {p1, p0}, Lnet/time4j/engine/p;->v(Lnet/time4j/engine/q;)Ljava/lang/Object;

    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Lnet/time4j/calendar/n0;

    .line 17
    invoke-virtual {p1, p3}, Lnet/time4j/calendar/n0;->c(Ljava/util/Locale;)Ljava/lang/String;

    .line 20
    move-result-object p1

    .line 21
    invoke-interface {p2, p1}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 24
    return-void
.end method

.method public K(Lnet/time4j/calendar/j;)Lnet/time4j/calendar/n0;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TD;)",
            "Lnet/time4j/calendar/n0;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Lnet/time4j/calendar/j;->s0()Lnet/time4j/calendar/h;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Lnet/time4j/calendar/j;->t0()I

    .line 8
    move-result v1

    .line 9
    invoke-virtual {p1}, Lnet/time4j/calendar/j;->J0()Lnet/time4j/calendar/g;

    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v2}, Lnet/time4j/calendar/m0;->getNumber()I

    .line 16
    move-result v2

    .line 17
    invoke-virtual {v0, v1, v2}, Lnet/time4j/calendar/h;->v(II)J

    .line 20
    move-result-wide v1

    .line 21
    invoke-virtual {p1}, Lnet/time4j/calendar/j;->P0()I

    .line 24
    move-result p1

    .line 25
    int-to-long v3, p1

    .line 26
    add-long/2addr v1, v3

    .line 27
    invoke-virtual {v0, v1, v2}, Lnet/time4j/calendar/h;->s(J)Lnet/time4j/d0;

    .line 30
    move-result-object p1

    .line 31
    invoke-static {p1}, Lnet/time4j/calendar/n0;->l(Lnet/time4j/d0;)Lnet/time4j/calendar/n0;

    .line 34
    move-result-object p1

    .line 35
    return-object p1
.end method

.method public L(Lnet/time4j/calendar/j;)Lnet/time4j/calendar/n0;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TD;)",
            "Lnet/time4j/calendar/n0;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Lnet/time4j/calendar/j;->s0()Lnet/time4j/calendar/h;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Lnet/time4j/calendar/j;->t0()I

    .line 8
    move-result v1

    .line 9
    invoke-virtual {p1}, Lnet/time4j/calendar/j;->J0()Lnet/time4j/calendar/g;

    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1}, Lnet/time4j/calendar/m0;->getNumber()I

    .line 16
    move-result p1

    .line 17
    invoke-virtual {v0, v1, p1}, Lnet/time4j/calendar/h;->v(II)J

    .line 20
    move-result-wide v1

    .line 21
    const-wide/16 v3, 0x1

    .line 23
    add-long/2addr v1, v3

    .line 24
    invoke-virtual {v0, v1, v2}, Lnet/time4j/calendar/h;->s(J)Lnet/time4j/d0;

    .line 27
    move-result-object p1

    .line 28
    invoke-static {p1}, Lnet/time4j/calendar/n0;->l(Lnet/time4j/d0;)Lnet/time4j/calendar/n0;

    .line 31
    move-result-object p1

    .line 32
    return-object p1
.end method

.method public N(Lnet/time4j/calendar/j;)Lnet/time4j/calendar/n0;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TD;)",
            "Lnet/time4j/calendar/n0;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Lnet/time4j/calendar/j;->s0()Lnet/time4j/calendar/h;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Lnet/time4j/calendar/j;->d()J

    .line 8
    move-result-wide v1

    .line 9
    const-wide/16 v3, 0x1

    .line 11
    add-long/2addr v1, v3

    .line 12
    invoke-virtual {v0, v1, v2}, Lnet/time4j/calendar/h;->s(J)Lnet/time4j/d0;

    .line 15
    move-result-object p1

    .line 16
    invoke-static {p1}, Lnet/time4j/calendar/n0;->l(Lnet/time4j/d0;)Lnet/time4j/calendar/n0;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public P(Lnet/time4j/calendar/j;Lnet/time4j/calendar/n0;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TD;",
            "Lnet/time4j/calendar/n0;",
            ")Z"
        }
    .end annotation

    .prologue
    .line 1
    if-eqz p2, :cond_0

    .line 3
    const/4 p1, 0x1

    .line 4
    return p1

    .line 5
    :cond_0
    const/4 p1, 0x0

    .line 6
    return p1
.end method

.method public Q(Ljava/lang/CharSequence;Ljava/text/ParsePosition;Lnet/time4j/engine/d;)Lnet/time4j/calendar/n0;
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/format/a;->c:Lnet/time4j/engine/c;

    .line 3
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 5
    invoke-interface {p3, v0, v1}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    move-result-object p3

    .line 9
    check-cast p3, Ljava/util/Locale;

    .line 11
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 14
    move-result v0

    .line 15
    invoke-virtual {p2}, Ljava/text/ParsePosition;->getIndex()I

    .line 18
    move-result v1

    .line 19
    if-lt v1, v0, :cond_0

    .line 21
    invoke-virtual {p2, v0}, Ljava/text/ParsePosition;->setErrorIndex(I)V

    .line 24
    const/4 p1, 0x0

    .line 25
    return-object p1

    .line 26
    :cond_0
    invoke-static {p1, p3, p2}, Lnet/time4j/calendar/n0;->q(Ljava/lang/CharSequence;Ljava/util/Locale;Ljava/text/ParsePosition;)Lnet/time4j/calendar/n0;

    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method

.method public R(Lnet/time4j/calendar/j;Lnet/time4j/calendar/n0;Z)Lnet/time4j/calendar/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TD;",
            "Lnet/time4j/calendar/n0;",
            "Z)TD;"
        }
    .end annotation

    .prologue
    .line 1
    if-eqz p2, :cond_0

    .line 3
    new-instance p3, Lnet/time4j/calendar/n0$b;

    .line 5
    invoke-direct {p3, p2}, Lnet/time4j/calendar/n0$b;-><init>(Lnet/time4j/calendar/n0;)V

    .line 8
    invoke-virtual {p1, p3}, Lnet/time4j/engine/r;->K(Lnet/time4j/engine/v;)Lnet/time4j/engine/r;

    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Lnet/time4j/calendar/j;

    .line 14
    return-object p1

    .line 15
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 17
    const-string p2, "Missing solar term."

    .line 19
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 22
    throw p1
.end method

.method public S(Ljava/util/Locale;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    const-string v1, "zh"

    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 13
    invoke-virtual {p1}, Ljava/util/Locale;->getCountry()Ljava/lang/String;

    .line 16
    move-result-object p1

    .line 17
    const-string v0, "TW"

    .line 19
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_0

    .line 25
    const-string p1, "\u7bc0\u6c23"

    .line 27
    return-object p1

    .line 28
    :cond_0
    const-string p1, "\u8282\u6c14"

    .line 30
    return-object p1

    .line 31
    :cond_1
    const-string p1, "ko"

    .line 33
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 36
    move-result p1

    .line 37
    if-eqz p1, :cond_2

    .line 39
    const-string p1, "\uc808\uae30"

    .line 41
    return-object p1

    .line 42
    :cond_2
    const-string p1, "vi"

    .line 44
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    move-result p1

    .line 48
    if-eqz p1, :cond_3

    .line 50
    const-string p1, "ti\u1ebft kh\u00ed"

    .line 52
    return-object p1

    .line 53
    :cond_3
    const-string p1, "ja"

    .line 55
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    move-result p1

    .line 59
    if-eqz p1, :cond_4

    .line 61
    const-string p1, "\u7bc0\u6c17"

    .line 63
    return-object p1

    .line 64
    :cond_4
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 67
    move-result p1

    .line 68
    if-eqz p1, :cond_5

    .line 70
    const-string p1, "jieqi"

    .line 72
    return-object p1

    .line 73
    :cond_5
    const-string p1, "ji\u00e9q\u00ec"

    .line 75
    return-object p1
.end method

.method public bridge synthetic Y0()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lnet/time4j/calendar/m;->D()Lnet/time4j/calendar/n0;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public Z0()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public bridge synthetic a(Ljava/lang/Object;)Lnet/time4j/engine/q;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/j;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/calendar/m;->A(Lnet/time4j/calendar/j;)Lnet/time4j/engine/q;

    .line 6
    const/4 p1, 0x0

    .line 7
    throw p1
.end method

.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/engine/p;

    .line 3
    check-cast p2, Lnet/time4j/engine/p;

    .line 5
    invoke-virtual {p0, p1, p2}, Lnet/time4j/calendar/m;->F0(Lnet/time4j/engine/p;Lnet/time4j/engine/p;)I

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public bridge synthetic g(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/j;

    .line 3
    check-cast p2, Lnet/time4j/calendar/n0;

    .line 5
    invoke-virtual {p0, p1, p2}, Lnet/time4j/calendar/m;->P(Lnet/time4j/calendar/j;Lnet/time4j/calendar/n0;)Z

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public getType()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "Lnet/time4j/calendar/n0;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const-class v0, Lnet/time4j/calendar/n0;

    .line 3
    return-object v0
.end method

.method public bridge synthetic h(Ljava/lang/Object;Ljava/lang/Object;Z)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/j;

    .line 3
    check-cast p2, Lnet/time4j/calendar/n0;

    .line 5
    invoke-virtual {p0, p1, p2, p3}, Lnet/time4j/calendar/m;->R(Lnet/time4j/calendar/j;Lnet/time4j/calendar/n0;Z)Lnet/time4j/calendar/j;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public l()C
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public name()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "SOLAR_TERM"

    .line 3
    return-object v0
.end method

.method public bridge synthetic p(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/j;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/calendar/m;->N(Lnet/time4j/calendar/j;)Lnet/time4j/calendar/n0;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic r(Ljava/lang/Object;)Lnet/time4j/engine/q;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/j;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/calendar/m;->y(Lnet/time4j/calendar/j;)Lnet/time4j/engine/q;

    .line 6
    const/4 p1, 0x0

    .line 7
    throw p1
.end method

.method protected readResolve()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/ObjectStreamException;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/m;->a:Lnet/time4j/calendar/m;

    .line 3
    return-object v0
.end method

.method public s0()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public bridge synthetic u(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/j;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/calendar/m;->K(Lnet/time4j/calendar/j;)Lnet/time4j/calendar/n0;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic v(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/j;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/calendar/m;->L(Lnet/time4j/calendar/j;)Lnet/time4j/calendar/n0;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public x()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public y(Lnet/time4j/calendar/j;)Lnet/time4j/engine/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TD;)",
            "Lnet/time4j/engine/q<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance p1, Ljava/lang/AbstractMethodError;

    .line 3
    invoke-direct {p1}, Ljava/lang/AbstractMethodError;-><init>()V

    .line 6
    throw p1
.end method

.method public bridge synthetic y0()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lnet/time4j/calendar/m;->C()Lnet/time4j/calendar/n0;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic z(Ljava/lang/CharSequence;Ljava/text/ParsePosition;Lnet/time4j/engine/d;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lnet/time4j/calendar/m;->Q(Ljava/lang/CharSequence;Ljava/text/ParsePosition;Lnet/time4j/engine/d;)Lnet/time4j/calendar/n0;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
