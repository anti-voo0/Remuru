.class Lnet/time4j/calendar/d$h;
.super Ljava/lang/Object;
.source "CommonElements.java"

# interfaces
.implements Lnet/time4j/engine/s;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lnet/time4j/calendar/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "h"
.end annotation


# instance fields
.field private final a:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "+",
            "Lnet/time4j/engine/r;",
            ">;"
        }
    .end annotation
.end field

.field private final b:Lnet/time4j/engine/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/engine/q<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final c:Lnet/time4j/engine/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/engine/q<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final d:Lnet/time4j/i1;


# direct methods
.method constructor <init>(Ljava/lang/Class;Lnet/time4j/engine/q;Lnet/time4j/engine/q;Lnet/time4j/i1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Lnet/time4j/engine/r;",
            ">;",
            "Lnet/time4j/engine/q<",
            "Ljava/lang/Integer;",
            ">;",
            "Lnet/time4j/engine/q<",
            "Ljava/lang/Integer;",
            ">;",
            "Lnet/time4j/i1;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lnet/time4j/calendar/d$h;->a:Ljava/lang/Class;

    .line 6
    iput-object p2, p0, Lnet/time4j/calendar/d$h;->b:Lnet/time4j/engine/q;

    .line 8
    iput-object p3, p0, Lnet/time4j/calendar/d$h;->c:Lnet/time4j/engine/q;

    .line 10
    iput-object p4, p0, Lnet/time4j/calendar/d$h;->d:Lnet/time4j/i1;

    .line 12
    return-void
.end method


# virtual methods
.method public a(Lnet/time4j/engine/r;Ljava/util/Locale;Lnet/time4j/engine/d;)Lnet/time4j/engine/r;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/r<",
            "*>;",
            "Ljava/util/Locale;",
            "Lnet/time4j/engine/d;",
            ")",
            "Lnet/time4j/engine/r<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    return-object p1
.end method

.method public b(Ljava/util/Locale;Lnet/time4j/engine/d;)Ljava/util/Set;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Locale;",
            "Lnet/time4j/engine/d;",
            ")",
            "Ljava/util/Set<",
            "Lnet/time4j/engine/q<",
            "*>;>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/util/Locale;->getCountry()Ljava/lang/String;

    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p2}, Ljava/lang/String;->isEmpty()Z

    .line 8
    move-result p2

    .line 9
    if-eqz p2, :cond_0

    .line 11
    iget-object p1, p0, Lnet/time4j/calendar/d$h;->d:Lnet/time4j/i1;

    .line 13
    :goto_0
    move-object v6, p1

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    invoke-static {p1}, Lnet/time4j/i1;->k(Ljava/util/Locale;)Lnet/time4j/i1;

    .line 18
    move-result-object p1

    .line 19
    goto :goto_0

    .line 20
    :goto_1
    new-instance p1, Ljava/util/HashSet;

    .line 22
    invoke-direct {p1}, Ljava/util/HashSet;-><init>()V

    .line 25
    iget-object p2, p0, Lnet/time4j/calendar/d$h;->a:Ljava/lang/Class;

    .line 27
    invoke-static {p2, v6}, Lnet/time4j/calendar/d$f;->o0(Ljava/lang/Class;Lnet/time4j/i1;)Lnet/time4j/calendar/d$f;

    .line 30
    move-result-object p2

    .line 31
    invoke-virtual {p1, p2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 34
    iget-object v1, p0, Lnet/time4j/calendar/d$h;->a:Ljava/lang/Class;

    .line 36
    move-object v5, v6

    .line 37
    iget-object v6, p0, Lnet/time4j/calendar/d$h;->b:Lnet/time4j/engine/q;

    .line 39
    const/4 v7, 0x0

    .line 40
    const-string v0, "WEEK_OF_MONTH"

    .line 42
    const/4 v2, 0x1

    .line 43
    const/4 v3, 0x5

    .line 44
    const/16 v4, 0x57

    .line 46
    invoke-static/range {v0 .. v7}, Lnet/time4j/calendar/d$d;->V(Ljava/lang/String;Ljava/lang/Class;IICLnet/time4j/i1;Lnet/time4j/engine/q;Z)Lnet/time4j/calendar/d$d;

    .line 49
    move-result-object p2

    .line 50
    move-object v6, v5

    .line 51
    invoke-virtual {p1, p2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 54
    iget-object v2, p0, Lnet/time4j/calendar/d$h;->a:Ljava/lang/Class;

    .line 56
    iget-object v7, p0, Lnet/time4j/calendar/d$h;->c:Lnet/time4j/engine/q;

    .line 58
    new-instance v0, Lnet/time4j/calendar/d$d;

    .line 60
    const-string v1, "WEEK_OF_YEAR"

    .line 62
    const/4 v3, 0x1

    .line 63
    const/16 v4, 0x34

    .line 65
    const/16 v5, 0x77

    .line 67
    const/4 v8, 0x0

    .line 68
    invoke-direct/range {v0 .. v8}, Lnet/time4j/calendar/d$d;-><init>(Ljava/lang/String;Ljava/lang/Class;IICLnet/time4j/i1;Lnet/time4j/engine/q;Z)V

    .line 71
    invoke-virtual {p1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 74
    iget-object v2, p0, Lnet/time4j/calendar/d$h;->a:Ljava/lang/Class;

    .line 76
    iget-object v7, p0, Lnet/time4j/calendar/d$h;->b:Lnet/time4j/engine/q;

    .line 78
    new-instance v0, Lnet/time4j/calendar/d$d;

    .line 80
    const-string v1, "BOUNDED_WEEK_OF_MONTH"

    .line 82
    const/4 v3, 0x1

    .line 83
    const/4 v4, 0x5

    .line 84
    const/4 v5, 0x0

    .line 85
    const/4 v8, 0x1

    .line 86
    invoke-direct/range {v0 .. v8}, Lnet/time4j/calendar/d$d;-><init>(Ljava/lang/String;Ljava/lang/Class;IICLnet/time4j/i1;Lnet/time4j/engine/q;Z)V

    .line 89
    invoke-virtual {p1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 92
    iget-object v2, p0, Lnet/time4j/calendar/d$h;->a:Ljava/lang/Class;

    .line 94
    iget-object v7, p0, Lnet/time4j/calendar/d$h;->c:Lnet/time4j/engine/q;

    .line 96
    new-instance v0, Lnet/time4j/calendar/d$d;

    .line 98
    const-string v1, "BOUNDED_WEEK_OF_YEAR"

    .line 100
    const/4 v3, 0x1

    .line 101
    const/16 v4, 0x34

    .line 103
    const/4 v5, 0x0

    .line 104
    const/4 v8, 0x1

    .line 105
    invoke-direct/range {v0 .. v8}, Lnet/time4j/calendar/d$d;-><init>(Ljava/lang/String;Ljava/lang/Class;IICLnet/time4j/i1;Lnet/time4j/engine/q;Z)V

    .line 108
    invoke-virtual {p1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 111
    invoke-static {p1}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    .line 114
    move-result-object p1

    .line 115
    return-object p1
.end method

.method public c(Ljava/lang/Class;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/calendar/d$h;->a:Ljava/lang/Class;

    .line 3
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public d(Lnet/time4j/engine/q;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/q<",
            "*>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method
