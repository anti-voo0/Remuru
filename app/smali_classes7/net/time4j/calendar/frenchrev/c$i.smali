.class Lnet/time4j/calendar/frenchrev/c$i;
.super Lnet/time4j/engine/e;
.source "FrenchRepublicanCalendar.java"

# interfaces
.implements Lnet/time4j/format/v;
.implements Lnet/time4j/engine/a0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lnet/time4j/calendar/frenchrev/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "i"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lnet/time4j/engine/e<",
        "Lnet/time4j/calendar/frenchrev/f;",
        ">;",
        "Lnet/time4j/format/v<",
        "Lnet/time4j/calendar/frenchrev/f;",
        ">;",
        "Lnet/time4j/engine/a0<",
        "Lnet/time4j/calendar/frenchrev/c;",
        "Lnet/time4j/calendar/frenchrev/f;",
        ">;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = -0x5bd0916a0fd71022L


# direct methods
.method constructor <init>()V
    .locals 1

    .prologue
    .line 1
    const-string v0, "SANSCULOTTIDES"

    .line 3
    invoke-direct {p0, v0}, Lnet/time4j/engine/e;-><init>(Ljava/lang/String;)V

    .line 6
    return-void
.end method

.method private L(Ljava/util/Locale;Lnet/time4j/format/m;)Lnet/time4j/format/u;
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/format/m;->FORMAT:Lnet/time4j/format/m;

    .line 3
    if-ne p2, v0, :cond_0

    .line 5
    const-string p2, "w"

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const-string p2, "W"

    .line 10
    :goto_0
    const-string v0, "frenchrev"

    .line 12
    invoke-static {v0, p1}, Lnet/time4j/format/b;->d(Ljava/lang/String;Ljava/util/Locale;)Lnet/time4j/format/b;

    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p0}, Lnet/time4j/engine/e;->name()Ljava/lang/String;

    .line 19
    move-result-object v0

    .line 20
    const-class v1, Lnet/time4j/calendar/frenchrev/f;

    .line 22
    filled-new-array {p2}, [Ljava/lang/String;

    .line 25
    move-result-object p2

    .line 26
    invoke-virtual {p1, v0, v1, p2}, Lnet/time4j/format/b;->p(Ljava/lang/String;Ljava/lang/Class;[Ljava/lang/String;)Lnet/time4j/format/u;

    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method


# virtual methods
.method public J0(Lnet/time4j/engine/p;Ljava/lang/Appendable;Lnet/time4j/engine/d;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lnet/time4j/engine/ChronoException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1, p0}, Lnet/time4j/engine/p;->v(Lnet/time4j/engine/q;)Ljava/lang/Object;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lnet/time4j/calendar/frenchrev/f;

    .line 7
    sget-object v0, Lnet/time4j/format/a;->c:Lnet/time4j/engine/c;

    .line 9
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 11
    invoke-interface {p3, v0, v1}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Ljava/util/Locale;

    .line 17
    sget-object v1, Lnet/time4j/format/a;->h:Lnet/time4j/engine/c;

    .line 19
    sget-object v2, Lnet/time4j/format/m;->FORMAT:Lnet/time4j/format/m;

    .line 21
    invoke-interface {p3, v1, v2}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    move-result-object p3

    .line 25
    check-cast p3, Lnet/time4j/format/m;

    .line 27
    invoke-direct {p0, v0, p3}, Lnet/time4j/calendar/frenchrev/c$i;->L(Ljava/util/Locale;Lnet/time4j/format/m;)Lnet/time4j/format/u;

    .line 30
    move-result-object p3

    .line 31
    invoke-virtual {p3, p1}, Lnet/time4j/format/u;->g(Ljava/lang/Enum;)Ljava/lang/String;

    .line 34
    move-result-object p1

    .line 35
    invoke-interface {p2, p1}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 38
    return-void
.end method

.method protected K()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public N(Lnet/time4j/calendar/frenchrev/c;)Lnet/time4j/engine/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/calendar/frenchrev/c;",
            ")",
            "Lnet/time4j/engine/q<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public P(Lnet/time4j/calendar/frenchrev/c;)Lnet/time4j/engine/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/calendar/frenchrev/c;",
            ")",
            "Lnet/time4j/engine/q<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public Q()Lnet/time4j/calendar/frenchrev/f;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/frenchrev/f;->COMPLEMENTARY_DAY_5:Lnet/time4j/calendar/frenchrev/f;

    .line 3
    return-object v0
.end method

.method public R()Lnet/time4j/calendar/frenchrev/f;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/frenchrev/f;->COMPLEMENTARY_DAY_1:Lnet/time4j/calendar/frenchrev/f;

    .line 3
    return-object v0
.end method

.method public S(Ljava/util/Locale;)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "frenchrev"

    .line 3
    invoke-static {v0, p1}, Lnet/time4j/format/b;->d(Ljava/lang/String;Ljava/util/Locale;)Lnet/time4j/format/b;

    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lnet/time4j/format/b;->o()Ljava/util/Map;

    .line 10
    move-result-object p1

    .line 11
    const-string v0, "L_sansculottides"

    .line 13
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Ljava/lang/String;

    .line 19
    if-nez p1, :cond_0

    .line 21
    invoke-virtual {p0}, Lnet/time4j/engine/e;->name()Ljava/lang/String;

    .line 24
    move-result-object p1

    .line 25
    :cond_0
    return-object p1
.end method

.method public V(Lnet/time4j/calendar/frenchrev/c;)Lnet/time4j/calendar/frenchrev/f;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Lnet/time4j/calendar/frenchrev/c;->O0()Z

    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    sget-object p1, Lnet/time4j/calendar/frenchrev/f;->LEAP_DAY:Lnet/time4j/calendar/frenchrev/f;

    .line 9
    return-object p1

    .line 10
    :cond_0
    sget-object p1, Lnet/time4j/calendar/frenchrev/f;->COMPLEMENTARY_DAY_5:Lnet/time4j/calendar/frenchrev/f;

    .line 12
    return-object p1
.end method

.method public W(Lnet/time4j/calendar/frenchrev/c;)Lnet/time4j/calendar/frenchrev/f;
    .locals 0

    .prologue
    .line 1
    sget-object p1, Lnet/time4j/calendar/frenchrev/f;->COMPLEMENTARY_DAY_1:Lnet/time4j/calendar/frenchrev/f;

    .line 3
    return-object p1
.end method

.method public bridge synthetic Y0()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lnet/time4j/calendar/frenchrev/c$i;->R()Lnet/time4j/calendar/frenchrev/f;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public Z(Lnet/time4j/calendar/frenchrev/c;)Lnet/time4j/calendar/frenchrev/f;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Lnet/time4j/calendar/frenchrev/c;->I0()Lnet/time4j/calendar/frenchrev/f;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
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
    check-cast p1, Lnet/time4j/calendar/frenchrev/c;

    .line 3
    const/4 p1, 0x0

    .line 4
    return-object p1
.end method

.method public a0(Lnet/time4j/calendar/frenchrev/c;Lnet/time4j/calendar/frenchrev/f;)Z
    .locals 0

    .prologue
    .line 1
    if-eqz p2, :cond_1

    .line 3
    invoke-virtual {p1}, Lnet/time4j/calendar/frenchrev/c;->O0()Z

    .line 6
    move-result p1

    .line 7
    if-nez p1, :cond_0

    .line 9
    sget-object p1, Lnet/time4j/calendar/frenchrev/f;->LEAP_DAY:Lnet/time4j/calendar/frenchrev/f;

    .line 11
    if-eq p2, p1, :cond_1

    .line 13
    :cond_0
    const/4 p1, 0x1

    .line 14
    return p1

    .line 15
    :cond_1
    const/4 p1, 0x0

    .line 16
    return p1
.end method

.method public b0(Ljava/lang/CharSequence;Ljava/text/ParsePosition;Lnet/time4j/engine/d;)Lnet/time4j/calendar/frenchrev/f;
    .locals 8

    .prologue
    .line 1
    invoke-virtual {p2}, Ljava/text/ParsePosition;->getIndex()I

    .line 4
    move-result v0

    .line 5
    sget-object v1, Lnet/time4j/format/a;->c:Lnet/time4j/engine/c;

    .line 7
    sget-object v2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 9
    invoke-interface {p3, v1, v2}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Ljava/util/Locale;

    .line 15
    sget-object v2, Lnet/time4j/format/a;->h:Lnet/time4j/engine/c;

    .line 17
    sget-object v3, Lnet/time4j/format/m;->FORMAT:Lnet/time4j/format/m;

    .line 19
    invoke-interface {p3, v2, v3}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    move-result-object v2

    .line 23
    check-cast v2, Lnet/time4j/format/m;

    .line 25
    invoke-direct {p0, v1, v2}, Lnet/time4j/calendar/frenchrev/c$i;->L(Ljava/util/Locale;Lnet/time4j/format/m;)Lnet/time4j/format/u;

    .line 28
    move-result-object v4

    .line 29
    const-class v5, Lnet/time4j/calendar/frenchrev/f;

    .line 31
    invoke-virtual {v4, p1, p2, v5, p3}, Lnet/time4j/format/u;->d(Ljava/lang/CharSequence;Ljava/text/ParsePosition;Ljava/lang/Class;Lnet/time4j/engine/d;)Ljava/lang/Enum;

    .line 34
    move-result-object v4

    .line 35
    check-cast v4, Lnet/time4j/calendar/frenchrev/f;

    .line 37
    if-nez v4, :cond_1

    .line 39
    sget-object v6, Lnet/time4j/format/a;->k:Lnet/time4j/engine/c;

    .line 41
    sget-object v7, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 43
    invoke-interface {p3, v6, v7}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    move-result-object v6

    .line 47
    check-cast v6, Ljava/lang/Boolean;

    .line 49
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    .line 52
    move-result v6

    .line 53
    if-eqz v6, :cond_1

    .line 55
    const/4 v4, -0x1

    .line 56
    invoke-virtual {p2, v4}, Ljava/text/ParsePosition;->setErrorIndex(I)V

    .line 59
    invoke-virtual {p2, v0}, Ljava/text/ParsePosition;->setIndex(I)V

    .line 62
    if-ne v2, v3, :cond_0

    .line 64
    sget-object v3, Lnet/time4j/format/m;->STANDALONE:Lnet/time4j/format/m;

    .line 66
    :cond_0
    invoke-direct {p0, v1, v3}, Lnet/time4j/calendar/frenchrev/c$i;->L(Ljava/util/Locale;Lnet/time4j/format/m;)Lnet/time4j/format/u;

    .line 69
    move-result-object v0

    .line 70
    invoke-virtual {v0, p1, p2, v5, p3}, Lnet/time4j/format/u;->d(Ljava/lang/CharSequence;Ljava/text/ParsePosition;Ljava/lang/Class;Lnet/time4j/engine/d;)Ljava/lang/Enum;

    .line 73
    move-result-object p1

    .line 74
    check-cast p1, Lnet/time4j/calendar/frenchrev/f;

    .line 76
    return-object p1

    .line 77
    :cond_1
    return-object v4
.end method

.method public c0(Lnet/time4j/calendar/frenchrev/c;Lnet/time4j/calendar/frenchrev/f;Z)Lnet/time4j/calendar/frenchrev/c;
    .locals 0

    .prologue
    .line 1
    if-eqz p2, :cond_0

    .line 3
    invoke-static {p1}, Lnet/time4j/calendar/frenchrev/c;->u0(Lnet/time4j/calendar/frenchrev/c;)I

    .line 6
    move-result p1

    .line 7
    invoke-static {p1, p2}, Lnet/time4j/calendar/frenchrev/c;->V0(ILnet/time4j/calendar/frenchrev/f;)Lnet/time4j/calendar/frenchrev/c;

    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 14
    const-string p2, "Missing sansculottides value."

    .line 16
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 19
    throw p1
.end method

.method public bridge synthetic g(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/frenchrev/c;

    .line 3
    check-cast p2, Lnet/time4j/calendar/frenchrev/f;

    .line 5
    invoke-virtual {p0, p1, p2}, Lnet/time4j/calendar/frenchrev/c$i;->a0(Lnet/time4j/calendar/frenchrev/c;Lnet/time4j/calendar/frenchrev/f;)Z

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
            "Lnet/time4j/calendar/frenchrev/f;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const-class v0, Lnet/time4j/calendar/frenchrev/f;

    .line 3
    return-object v0
.end method

.method public bridge synthetic h(Ljava/lang/Object;Ljava/lang/Object;Z)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/frenchrev/c;

    .line 3
    check-cast p2, Lnet/time4j/calendar/frenchrev/f;

    .line 5
    invoke-virtual {p0, p1, p2, p3}, Lnet/time4j/calendar/frenchrev/c$i;->c0(Lnet/time4j/calendar/frenchrev/c;Lnet/time4j/calendar/frenchrev/f;Z)Lnet/time4j/calendar/frenchrev/c;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public l()C
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x53

    .line 3
    return v0
.end method

.method public bridge synthetic p(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/frenchrev/c;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/calendar/frenchrev/c$i;->Z(Lnet/time4j/calendar/frenchrev/c;)Lnet/time4j/calendar/frenchrev/f;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic r(Ljava/lang/Object;)Lnet/time4j/engine/q;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/frenchrev/c;

    .line 3
    const/4 p1, 0x0

    .line 4
    return-object p1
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
    check-cast p1, Lnet/time4j/calendar/frenchrev/c;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/calendar/frenchrev/c$i;->V(Lnet/time4j/calendar/frenchrev/c;)Lnet/time4j/calendar/frenchrev/f;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic v(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/frenchrev/c;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/calendar/frenchrev/c$i;->W(Lnet/time4j/calendar/frenchrev/c;)Lnet/time4j/calendar/frenchrev/f;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic y0()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lnet/time4j/calendar/frenchrev/c$i;->Q()Lnet/time4j/calendar/frenchrev/f;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic z(Ljava/lang/CharSequence;Ljava/text/ParsePosition;Lnet/time4j/engine/d;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lnet/time4j/calendar/frenchrev/c$i;->b0(Ljava/lang/CharSequence;Ljava/text/ParsePosition;Lnet/time4j/engine/d;)Lnet/time4j/calendar/frenchrev/f;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
