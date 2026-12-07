.class final Lnet/time4j/format/expert/i0;
.super Ljava/lang/Object;
.source "TimezoneNameProcessor.java"

# interfaces
.implements Lnet/time4j/format/expert/i;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lnet/time4j/format/expert/i0$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lnet/time4j/format/expert/i<",
        "Lnet/time4j/tz/k;",
        ">;"
    }
.end annotation


# static fields
.field private static final g:Ljava/util/concurrent/ConcurrentMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentMap<",
            "Ljava/util/Locale;",
            "Lnet/time4j/format/expert/i0$a;",
            ">;"
        }
    .end annotation
.end field

.field private static final h:Ljava/util/concurrent/ConcurrentMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentMap<",
            "Ljava/util/Locale;",
            "Lnet/time4j/format/expert/i0$a;",
            ">;"
        }
    .end annotation
.end field

.field private static final i:I = 0x19

.field private static final j:Ljava/lang/String;


# instance fields
.field private final a:Z

.field private final b:Lnet/time4j/format/expert/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/format/expert/i<",
            "Lnet/time4j/tz/k;",
            ">;"
        }
    .end annotation
.end field

.field private final c:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lnet/time4j/tz/k;",
            ">;"
        }
    .end annotation
.end field

.field private final d:Lnet/time4j/format/g;

.field private final e:Ljava/util/Locale;

.field private final f:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "DEFAULT"

    sput-object v0, Lnet/time4j/format/expert/i0;->j:Ljava/lang/String;

    .line 1
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 3
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 6
    sput-object v0, Lnet/time4j/format/expert/i0;->g:Ljava/util/concurrent/ConcurrentMap;

    .line 8
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 10
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 13
    sput-object v0, Lnet/time4j/format/expert/i0;->h:Ljava/util/concurrent/ConcurrentMap;

    .line 15
    return-void
.end method

.method constructor <init>(Z)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-boolean p1, p0, Lnet/time4j/format/expert/i0;->a:Z

    .line 3
    new-instance v0, Lnet/time4j/format/expert/p;

    invoke-direct {v0, p1}, Lnet/time4j/format/expert/p;-><init>(Z)V

    iput-object v0, p0, Lnet/time4j/format/expert/i0;->b:Lnet/time4j/format/expert/i;

    const/4 p1, 0x0

    .line 4
    iput-object p1, p0, Lnet/time4j/format/expert/i0;->c:Ljava/util/Set;

    .line 5
    sget-object p1, Lnet/time4j/format/g;->SMART:Lnet/time4j/format/g;

    iput-object p1, p0, Lnet/time4j/format/expert/i0;->d:Lnet/time4j/format/g;

    .line 6
    sget-object p1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    iput-object p1, p0, Lnet/time4j/format/expert/i0;->e:Ljava/util/Locale;

    const/4 p1, 0x0

    .line 7
    iput p1, p0, Lnet/time4j/format/expert/i0;->f:I

    return-void
.end method

.method constructor <init>(ZLjava/util/Set;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Ljava/util/Set<",
            "Lnet/time4j/tz/k;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-boolean p1, p0, Lnet/time4j/format/expert/i0;->a:Z

    .line 10
    new-instance v0, Lnet/time4j/format/expert/p;

    invoke-direct {v0, p1}, Lnet/time4j/format/expert/p;-><init>(Z)V

    iput-object v0, p0, Lnet/time4j/format/expert/i0;->b:Lnet/time4j/format/expert/i;

    .line 11
    new-instance p1, Ljava/util/LinkedHashSet;

    invoke-direct {p1, p2}, Ljava/util/LinkedHashSet;-><init>(Ljava/util/Collection;)V

    invoke-static {p1}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    move-result-object p1

    iput-object p1, p0, Lnet/time4j/format/expert/i0;->c:Ljava/util/Set;

    .line 12
    sget-object p1, Lnet/time4j/format/g;->SMART:Lnet/time4j/format/g;

    iput-object p1, p0, Lnet/time4j/format/expert/i0;->d:Lnet/time4j/format/g;

    .line 13
    sget-object p1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    iput-object p1, p0, Lnet/time4j/format/expert/i0;->e:Ljava/util/Locale;

    const/4 p1, 0x0

    .line 14
    iput p1, p0, Lnet/time4j/format/expert/i0;->f:I

    return-void
.end method

.method private constructor <init>(ZLnet/time4j/format/expert/i;Ljava/util/Set;Lnet/time4j/format/g;Ljava/util/Locale;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lnet/time4j/format/expert/i<",
            "Lnet/time4j/tz/k;",
            ">;",
            "Ljava/util/Set<",
            "Lnet/time4j/tz/k;",
            ">;",
            "Lnet/time4j/format/g;",
            "Ljava/util/Locale;",
            "I)V"
        }
    .end annotation

    .prologue
    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    iput-boolean p1, p0, Lnet/time4j/format/expert/i0;->a:Z

    .line 17
    iput-object p2, p0, Lnet/time4j/format/expert/i0;->b:Lnet/time4j/format/expert/i;

    .line 18
    iput-object p3, p0, Lnet/time4j/format/expert/i0;->c:Ljava/util/Set;

    .line 19
    iput-object p4, p0, Lnet/time4j/format/expert/i0;->d:Lnet/time4j/format/g;

    .line 20
    iput-object p5, p0, Lnet/time4j/format/expert/i0;->e:Ljava/util/Locale;

    .line 21
    iput p6, p0, Lnet/time4j/format/expert/i0;->f:I

    return-void
.end method

.method private g(Ljava/util/Locale;Z)Lnet/time4j/format/expert/l0;
    .locals 5

    .prologue
    .line 1
    invoke-direct {p0, p2}, Lnet/time4j/format/expert/i0;->j(Z)Lnet/time4j/tz/d;

    .line 4
    move-result-object p2

    .line 5
    invoke-static {}, Lnet/time4j/tz/l;->z()Ljava/util/List;

    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 12
    move-result-object v0

    .line 13
    const/4 v1, 0x0

    .line 14
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_1

    .line 20
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Lnet/time4j/tz/k;

    .line 26
    invoke-static {v2, p2, p1}, Lnet/time4j/tz/l;->E(Lnet/time4j/tz/k;Lnet/time4j/tz/d;Ljava/util/Locale;)Ljava/lang/String;

    .line 29
    move-result-object v3

    .line 30
    invoke-interface {v2}, Lnet/time4j/tz/k;->b()Ljava/lang/String;

    .line 33
    move-result-object v4

    .line 34
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    move-result v4

    .line 38
    if-eqz v4, :cond_0

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-static {v1, v3, v2}, Lnet/time4j/format/expert/l0;->d(Lnet/time4j/format/expert/l0$b;Ljava/lang/String;Lnet/time4j/tz/k;)Lnet/time4j/format/expert/l0$b;

    .line 44
    move-result-object v1

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    new-instance p1, Lnet/time4j/format/expert/l0;

    .line 48
    invoke-direct {p1, v1}, Lnet/time4j/format/expert/l0;-><init>(Lnet/time4j/format/expert/l0$b;)V

    .line 51
    return-object p1
.end method

.method private static h(Ljava/util/List;)Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lnet/time4j/tz/k;",
            ">;)",
            "Ljava/util/List<",
            "Lnet/time4j/tz/k;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-le v0, v1, :cond_2

    .line 8
    new-instance v0, Ljava/util/ArrayList;

    .line 10
    invoke-direct {v0, p0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 13
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 16
    move-result v2

    .line 17
    :goto_0
    if-ge v1, v2, :cond_1

    .line 19
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 22
    move-result-object v3

    .line 23
    check-cast v3, Lnet/time4j/tz/k;

    .line 25
    invoke-interface {v3}, Lnet/time4j/tz/k;->b()Ljava/lang/String;

    .line 28
    move-result-object v4

    .line 29
    const-string v5, "WINDOWS~"

    .line 31
    invoke-virtual {v4, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 34
    move-result v4

    .line 35
    if-eqz v4, :cond_0

    .line 37
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 40
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 46
    move-result v1

    .line 47
    if-nez v1, :cond_2

    .line 49
    return-object v0

    .line 50
    :cond_2
    return-object p0
.end method

.method private i(Ljava/lang/CharSequence;II)Ljava/lang/String;
    .locals 4

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    move v1, p2

    .line 7
    :goto_0
    if-ge v1, p3, :cond_1

    .line 9
    invoke-interface {p1, v1}, Ljava/lang/CharSequence;->charAt(I)C

    .line 12
    move-result v2

    .line 13
    invoke-static {v2}, Ljava/lang/Character;->isLetter(C)Z

    .line 16
    move-result v3

    .line 17
    if-nez v3, :cond_0

    .line 19
    iget-boolean v3, p0, Lnet/time4j/format/expert/i0;->a:Z

    .line 21
    if-nez v3, :cond_1

    .line 23
    if-le v1, p2, :cond_1

    .line 25
    invoke-static {v2}, Ljava/lang/Character;->isDigit(C)Z

    .line 28
    move-result v3

    .line 29
    if-nez v3, :cond_1

    .line 31
    :cond_0
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 34
    add-int/lit8 v1, v1, 0x1

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 44
    move-result-object p1

    .line 45
    return-object p1
.end method

.method private j(Z)Lnet/time4j/tz/d;
    .locals 0

    .prologue
    .line 1
    if-eqz p1, :cond_1

    .line 3
    iget-boolean p1, p0, Lnet/time4j/format/expert/i0;->a:Z

    .line 5
    if-eqz p1, :cond_0

    .line 7
    sget-object p1, Lnet/time4j/tz/d;->SHORT_DAYLIGHT_TIME:Lnet/time4j/tz/d;

    .line 9
    return-object p1

    .line 10
    :cond_0
    sget-object p1, Lnet/time4j/tz/d;->LONG_DAYLIGHT_TIME:Lnet/time4j/tz/d;

    .line 12
    return-object p1

    .line 13
    :cond_1
    iget-boolean p1, p0, Lnet/time4j/format/expert/i0;->a:Z

    .line 15
    if-eqz p1, :cond_2

    .line 17
    sget-object p1, Lnet/time4j/tz/d;->SHORT_STANDARD_TIME:Lnet/time4j/tz/d;

    .line 19
    return-object p1

    .line 20
    :cond_2
    sget-object p1, Lnet/time4j/tz/d;->LONG_STANDARD_TIME:Lnet/time4j/tz/d;

    .line 22
    return-object p1
.end method

.method private k(Ljava/util/List;Ljava/util/Locale;Lnet/time4j/format/g;)Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lnet/time4j/tz/k;",
            ">;",
            "Ljava/util/Locale;",
            "Lnet/time4j/format/g;",
            ")",
            "Ljava/util/List<",
            "Lnet/time4j/tz/k;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 6
    new-instance v1, Ljava/util/ArrayList;

    .line 8
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 11
    const-string v2, "DEFAULT"

    .line 13
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 19
    move-result-object v1

    .line 20
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    move-result v3

    .line 24
    const/4 v4, 0x0

    .line 25
    if-eqz v3, :cond_5

    .line 27
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    move-result-object v3

    .line 31
    check-cast v3, Lnet/time4j/tz/k;

    .line 33
    invoke-interface {v3}, Lnet/time4j/tz/k;->b()Ljava/lang/String;

    .line 36
    move-result-object v3

    .line 37
    iget-object v5, p0, Lnet/time4j/format/expert/i0;->c:Ljava/util/Set;

    .line 39
    const/16 v6, 0x7e

    .line 41
    invoke-virtual {v3, v6}, Ljava/lang/String;->indexOf(I)I

    .line 44
    move-result v6

    .line 45
    if-ltz v6, :cond_1

    .line 47
    invoke-virtual {v3, v4, v6}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 50
    move-result-object v4

    .line 51
    goto :goto_1

    .line 52
    :cond_1
    move-object v4, v2

    .line 53
    :goto_1
    if-nez v5, :cond_2

    .line 55
    invoke-virtual {p3}, Lnet/time4j/format/g;->b()Z

    .line 58
    move-result v5

    .line 59
    invoke-static {p2, v5, v4}, Lnet/time4j/tz/l;->J(Ljava/util/Locale;ZLjava/lang/String;)Ljava/util/Set;

    .line 62
    move-result-object v5

    .line 63
    :cond_2
    invoke-interface {v5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 66
    move-result-object v5

    .line 67
    :cond_3
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 70
    move-result v6

    .line 71
    if-eqz v6, :cond_0

    .line 73
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 76
    move-result-object v6

    .line 77
    check-cast v6, Lnet/time4j/tz/k;

    .line 79
    invoke-interface {v6}, Lnet/time4j/tz/k;->b()Ljava/lang/String;

    .line 82
    move-result-object v7

    .line 83
    invoke-virtual {v7, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 86
    move-result v7

    .line 87
    if-eqz v7, :cond_3

    .line 89
    invoke-virtual {v0, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 92
    move-result-object v3

    .line 93
    check-cast v3, Ljava/util/List;

    .line 95
    if-nez v3, :cond_4

    .line 97
    new-instance v3, Ljava/util/ArrayList;

    .line 99
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 102
    invoke-virtual {v0, v4, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 105
    :cond_4
    invoke-interface {v3, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 108
    goto :goto_0

    .line 109
    :cond_5
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    move-result-object p2

    .line 113
    check-cast p2, Ljava/util/List;

    .line 115
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 118
    move-result p3

    .line 119
    if-eqz p3, :cond_9

    .line 121
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 124
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 127
    move-result-object p2

    .line 128
    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 131
    move-result-object p2

    .line 132
    :cond_6
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 135
    move-result p3

    .line 136
    if-eqz p3, :cond_7

    .line 138
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 141
    move-result-object p3

    .line 142
    check-cast p3, Ljava/lang/String;

    .line 144
    invoke-virtual {v0, p3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 147
    move-result-object p3

    .line 148
    check-cast p3, Ljava/util/List;

    .line 150
    invoke-interface {p3}, Ljava/util/List;->isEmpty()Z

    .line 153
    move-result v1

    .line 154
    if-nez v1, :cond_6

    .line 156
    const/4 v4, 0x1

    .line 157
    move-object p1, p3

    .line 158
    :cond_7
    if-nez v4, :cond_8

    .line 160
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 162
    :cond_8
    return-object p1

    .line 163
    :cond_9
    return-object p2
.end method

.method private static l(Ljava/util/List;)Ljava/lang/String;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lnet/time4j/tz/k;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 6
    move-result v1

    .line 7
    mul-int/lit8 v1, v1, 0x10

    .line 9
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 12
    const/16 v1, 0x7b

    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 17
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 20
    move-result-object p0

    .line 21
    const/4 v1, 0x1

    .line 22
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_1

    .line 28
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    move-result-object v2

    .line 32
    check-cast v2, Lnet/time4j/tz/k;

    .line 34
    if-eqz v1, :cond_0

    .line 36
    const/4 v1, 0x0

    .line 37
    goto :goto_1

    .line 38
    :cond_0
    const/16 v3, 0x2c

    .line 40
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 43
    :goto_1
    invoke-interface {v2}, Lnet/time4j/tz/k;->b()Ljava/lang/String;

    .line 46
    move-result-object v2

    .line 47
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    goto :goto_0

    .line 51
    :cond_1
    const/16 p0, 0x7d

    .line 53
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 56
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    move-result-object p0

    .line 60
    return-object p0
.end method


# virtual methods
.method public a()Lnet/time4j/engine/q;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lnet/time4j/engine/q<",
            "Lnet/time4j/tz/k;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/format/expert/f0;->TIMEZONE_ID:Lnet/time4j/format/expert/f0;

    .line 3
    return-object v0
.end method

.method public b(Lnet/time4j/engine/q;)Lnet/time4j/format/expert/i;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/q<",
            "Lnet/time4j/tz/k;",
            ">;)",
            "Lnet/time4j/format/expert/i<",
            "Lnet/time4j/tz/k;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    return-object p0
.end method

.method public c(Lnet/time4j/format/expert/c;Lnet/time4j/engine/d;I)Lnet/time4j/format/expert/i;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/format/expert/c<",
            "*>;",
            "Lnet/time4j/engine/d;",
            "I)",
            "Lnet/time4j/format/expert/i<",
            "Lnet/time4j/tz/k;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/format/expert/i0;

    .line 3
    iget-boolean v1, p0, Lnet/time4j/format/expert/i0;->a:Z

    .line 5
    iget-object v2, p0, Lnet/time4j/format/expert/i0;->b:Lnet/time4j/format/expert/i;

    .line 7
    iget-object v3, p0, Lnet/time4j/format/expert/i0;->c:Ljava/util/Set;

    .line 9
    sget-object p1, Lnet/time4j/format/a;->f:Lnet/time4j/engine/c;

    .line 11
    sget-object p3, Lnet/time4j/format/g;->SMART:Lnet/time4j/format/g;

    .line 13
    invoke-interface {p2, p1, p3}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    move-result-object p1

    .line 17
    move-object v4, p1

    .line 18
    check-cast v4, Lnet/time4j/format/g;

    .line 20
    sget-object p1, Lnet/time4j/format/a;->c:Lnet/time4j/engine/c;

    .line 22
    sget-object p3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 24
    invoke-interface {p2, p1, p3}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    move-result-object p1

    .line 28
    move-object v5, p1

    .line 29
    check-cast v5, Ljava/util/Locale;

    .line 31
    sget-object p1, Lnet/time4j/format/a;->s:Lnet/time4j/engine/c;

    .line 33
    const/4 p3, 0x0

    .line 34
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    move-result-object p3

    .line 38
    invoke-interface {p2, p1, p3}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    move-result-object p1

    .line 42
    check-cast p1, Ljava/lang/Integer;

    .line 44
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 47
    move-result v6

    .line 48
    invoke-direct/range {v0 .. v6}, Lnet/time4j/format/expert/i0;-><init>(ZLnet/time4j/format/expert/i;Ljava/util/Set;Lnet/time4j/format/g;Ljava/util/Locale;I)V

    .line 51
    return-object v0
.end method

.method public d(Ljava/lang/CharSequence;Lnet/time4j/format/expert/w;Lnet/time4j/engine/d;Lnet/time4j/format/expert/x;Z)V
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/CharSequence;",
            "Lnet/time4j/format/expert/w;",
            "Lnet/time4j/engine/d;",
            "Lnet/time4j/format/expert/x<",
            "*>;Z)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v2, p1

    .line 5
    move-object/from16 v3, p2

    .line 7
    move-object/from16 v4, p3

    .line 9
    move-object/from16 v5, p4

    .line 11
    invoke-virtual {v3}, Lnet/time4j/format/expert/w;->f()I

    .line 14
    move-result v8

    .line 15
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 18
    move-result v1

    .line 19
    const/4 v12, 0x0

    .line 20
    if-eqz p5, :cond_0

    .line 22
    iget v6, v0, Lnet/time4j/format/expert/i0;->f:I

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    sget-object v6, Lnet/time4j/format/a;->s:Lnet/time4j/engine/c;

    .line 27
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 30
    move-result-object v7

    .line 31
    invoke-interface {v4, v6, v7}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    move-result-object v6

    .line 35
    check-cast v6, Ljava/lang/Integer;

    .line 37
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 40
    move-result v6

    .line 41
    :goto_0
    if-lez v6, :cond_1

    .line 43
    sub-int/2addr v1, v6

    .line 44
    :cond_1
    if-lt v8, v1, :cond_2

    .line 46
    const-string v1, "Missing timezone name."

    .line 48
    invoke-virtual {v3, v8, v1}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 51
    return-void

    .line 52
    :cond_2
    if-eqz p5, :cond_3

    .line 54
    iget-object v6, v0, Lnet/time4j/format/expert/i0;->e:Ljava/util/Locale;

    .line 56
    :goto_1
    move-object v13, v6

    .line 57
    goto :goto_2

    .line 58
    :cond_3
    sget-object v6, Lnet/time4j/format/a;->c:Lnet/time4j/engine/c;

    .line 60
    sget-object v7, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 62
    invoke-interface {v4, v6, v7}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    move-result-object v6

    .line 66
    check-cast v6, Ljava/util/Locale;

    .line 68
    goto :goto_1

    .line 69
    :goto_2
    if-eqz p5, :cond_4

    .line 71
    iget-object v6, v0, Lnet/time4j/format/expert/i0;->d:Lnet/time4j/format/g;

    .line 73
    :goto_3
    move-object v14, v6

    .line 74
    goto :goto_4

    .line 75
    :cond_4
    sget-object v6, Lnet/time4j/format/a;->f:Lnet/time4j/engine/c;

    .line 77
    sget-object v7, Lnet/time4j/format/g;->SMART:Lnet/time4j/format/g;

    .line 79
    invoke-interface {v4, v6, v7}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    move-result-object v6

    .line 83
    check-cast v6, Lnet/time4j/format/g;

    .line 85
    goto :goto_3

    .line 86
    :goto_4
    invoke-direct {v0, v2, v8, v1}, Lnet/time4j/format/expert/i0;->i(Ljava/lang/CharSequence;II)Ljava/lang/String;

    .line 89
    move-result-object v15

    .line 90
    const-string v6, "GMT"

    .line 92
    invoke-virtual {v15, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 95
    move-result v6

    .line 96
    if-nez v6, :cond_1b

    .line 98
    const-string v6, "UT"

    .line 100
    invoke-virtual {v15, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 103
    move-result v6

    .line 104
    if-eqz v6, :cond_5

    .line 106
    goto/16 :goto_11

    .line 108
    :cond_5
    iget-boolean v6, v0, Lnet/time4j/format/expert/i0;->a:Z

    .line 110
    if-eqz v6, :cond_6

    .line 112
    sget-object v6, Lnet/time4j/format/expert/i0;->g:Ljava/util/concurrent/ConcurrentMap;

    .line 114
    goto :goto_5

    .line 115
    :cond_6
    sget-object v6, Lnet/time4j/format/expert/i0;->h:Ljava/util/concurrent/ConcurrentMap;

    .line 117
    :goto_5
    invoke-interface {v6, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 120
    move-result-object v7

    .line 121
    check-cast v7, Lnet/time4j/format/expert/i0$a;

    .line 123
    const/4 v9, 0x1

    .line 124
    if-nez v7, :cond_7

    .line 126
    invoke-direct {v0, v13, v12}, Lnet/time4j/format/expert/i0;->g(Ljava/util/Locale;Z)Lnet/time4j/format/expert/l0;

    .line 129
    move-result-object v7

    .line 130
    invoke-direct {v0, v13, v9}, Lnet/time4j/format/expert/i0;->g(Ljava/util/Locale;Z)Lnet/time4j/format/expert/l0;

    .line 133
    move-result-object v10

    .line 134
    new-instance v11, Lnet/time4j/format/expert/i0$a;

    .line 136
    invoke-direct {v11, v7, v10}, Lnet/time4j/format/expert/i0$a;-><init>(Lnet/time4j/format/expert/l0;Lnet/time4j/format/expert/l0;)V

    .line 139
    invoke-interface {v6}, Ljava/util/Map;->size()I

    .line 142
    move-result v7

    .line 143
    const/16 v10, 0x19

    .line 145
    if-ge v7, v10, :cond_8

    .line 147
    invoke-interface {v6, v13, v11}, Ljava/util/concurrent/ConcurrentMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 150
    move-result-object v6

    .line 151
    move-object v7, v6

    .line 152
    check-cast v7, Lnet/time4j/format/expert/i0$a;

    .line 154
    if-eqz v7, :cond_8

    .line 156
    :cond_7
    move-object v6, v7

    .line 157
    move v7, v9

    .line 158
    goto :goto_6

    .line 159
    :cond_8
    move v7, v9

    .line 160
    move-object v6, v11

    .line 161
    :goto_6
    new-instance v9, Ljava/util/ArrayList;

    .line 163
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 166
    new-instance v10, Ljava/util/ArrayList;

    .line 168
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 171
    const/4 v11, 0x2

    .line 172
    move v7, v11

    .line 173
    new-array v11, v7, [I

    .line 175
    invoke-interface {v2, v12, v1}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    .line 178
    move-result-object v1

    .line 179
    move v2, v7

    .line 180
    move-object v7, v1

    .line 181
    const/4 v1, 0x1

    .line 182
    invoke-virtual/range {v6 .. v11}, Lnet/time4j/format/expert/i0$a;->a(Ljava/lang/CharSequence;ILjava/util/List;Ljava/util/List;[I)V

    .line 185
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 188
    move-result v6

    .line 189
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 192
    move-result v7

    .line 193
    add-int/2addr v7, v6

    .line 194
    if-nez v7, :cond_9

    .line 196
    new-instance v1, Ljava/lang/StringBuilder;

    .line 198
    const-string v2, "\""

    .line 200
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 203
    invoke-virtual {v1, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 206
    const-string v2, "\" does not match any known timezone name."

    .line 208
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 211
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 214
    move-result-object v1

    .line 215
    invoke-virtual {v3, v8, v1}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 218
    return-void

    .line 219
    :cond_9
    if-le v7, v1, :cond_a

    .line 221
    invoke-virtual {v14}, Lnet/time4j/format/g;->c()Z

    .line 224
    move-result v6

    .line 225
    if-nez v6, :cond_a

    .line 227
    invoke-static {v9}, Lnet/time4j/format/expert/i0;->h(Ljava/util/List;)Ljava/util/List;

    .line 230
    move-result-object v9

    .line 231
    invoke-static {v10}, Lnet/time4j/format/expert/i0;->h(Ljava/util/List;)Ljava/util/List;

    .line 234
    move-result-object v10

    .line 235
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 238
    move-result v6

    .line 239
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 242
    move-result v7

    .line 243
    add-int/2addr v7, v6

    .line 244
    :cond_a
    if-le v7, v1, :cond_11

    .line 246
    invoke-virtual {v14}, Lnet/time4j/format/g;->a()Z

    .line 249
    move-result v6

    .line 250
    if-nez v6, :cond_11

    .line 252
    sget-object v6, Lnet/time4j/format/a;->d:Lnet/time4j/engine/c;

    .line 254
    sget-object v7, Lnet/time4j/tz/p;->k:Lnet/time4j/tz/p;

    .line 256
    invoke-interface {v4, v6, v7}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 259
    move-result-object v4

    .line 260
    check-cast v4, Lnet/time4j/tz/k;

    .line 262
    instance-of v6, v4, Lnet/time4j/tz/p;

    .line 264
    if-nez v6, :cond_f

    .line 266
    invoke-interface {v9}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 269
    move-result-object v6

    .line 270
    :goto_7
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 273
    move-result v7

    .line 274
    if-eqz v7, :cond_c

    .line 276
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 279
    move-result-object v7

    .line 280
    check-cast v7, Lnet/time4j/tz/k;

    .line 282
    invoke-interface {v7}, Lnet/time4j/tz/k;->b()Ljava/lang/String;

    .line 285
    move-result-object v12

    .line 286
    invoke-interface {v4}, Lnet/time4j/tz/k;->b()Ljava/lang/String;

    .line 289
    move-result-object v1

    .line 290
    invoke-virtual {v12, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 293
    move-result v1

    .line 294
    if-eqz v1, :cond_b

    .line 296
    invoke-static {v7}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 299
    move-result-object v1

    .line 300
    sget-object v6, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 302
    const/4 v7, 0x1

    .line 303
    goto :goto_8

    .line 304
    :cond_b
    const/4 v1, 0x1

    .line 305
    const/4 v12, 0x0

    .line 306
    goto :goto_7

    .line 307
    :cond_c
    move-object v1, v9

    .line 308
    move-object v6, v10

    .line 309
    const/4 v7, 0x0

    .line 310
    :goto_8
    if-nez v7, :cond_e

    .line 312
    invoke-interface {v6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 315
    move-result-object v12

    .line 316
    :goto_9
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    .line 319
    move-result v16

    .line 320
    if-eqz v16, :cond_e

    .line 322
    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 325
    move-result-object v16

    .line 326
    check-cast v16, Lnet/time4j/tz/k;

    .line 328
    invoke-interface/range {v16 .. v16}, Lnet/time4j/tz/k;->b()Ljava/lang/String;

    .line 331
    move-result-object v2

    .line 332
    move-object/from16 p3, v1

    .line 334
    invoke-interface {v4}, Lnet/time4j/tz/k;->b()Ljava/lang/String;

    .line 337
    move-result-object v1

    .line 338
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 341
    move-result v1

    .line 342
    if-eqz v1, :cond_d

    .line 344
    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 346
    invoke-static/range {v16 .. v16}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 349
    move-result-object v6

    .line 350
    const/4 v7, 0x1

    .line 351
    goto :goto_a

    .line 352
    :cond_d
    move-object/from16 v1, p3

    .line 354
    const/4 v2, 0x2

    .line 355
    goto :goto_9

    .line 356
    :cond_e
    move-object/from16 p3, v1

    .line 358
    move-object/from16 v1, p3

    .line 360
    goto :goto_a

    .line 361
    :cond_f
    move-object v1, v9

    .line 362
    move-object v6, v10

    .line 363
    const/4 v7, 0x0

    .line 364
    :goto_a
    if-nez v7, :cond_12

    .line 366
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 369
    move-result v2

    .line 370
    if-lez v2, :cond_10

    .line 372
    invoke-direct {v0, v1, v13, v14}, Lnet/time4j/format/expert/i0;->k(Ljava/util/List;Ljava/util/Locale;Lnet/time4j/format/g;)Ljava/util/List;

    .line 375
    move-result-object v1

    .line 376
    :cond_10
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 379
    move-result v2

    .line 380
    if-lez v2, :cond_12

    .line 382
    invoke-direct {v0, v6, v13, v14}, Lnet/time4j/format/expert/i0;->k(Ljava/util/List;Ljava/util/Locale;Lnet/time4j/format/g;)Ljava/util/List;

    .line 385
    move-result-object v6

    .line 386
    goto :goto_b

    .line 387
    :cond_11
    move-object v1, v9

    .line 388
    move-object v6, v10

    .line 389
    :cond_12
    :goto_b
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 392
    move-result v2

    .line 393
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 396
    move-result v4

    .line 397
    add-int/2addr v4, v2

    .line 398
    if-nez v4, :cond_15

    .line 400
    new-instance v1, Ljava/util/ArrayList;

    .line 402
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 405
    invoke-interface {v9}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 408
    move-result-object v2

    .line 409
    :goto_c
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 412
    move-result v4

    .line 413
    if-eqz v4, :cond_13

    .line 415
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 418
    move-result-object v4

    .line 419
    check-cast v4, Lnet/time4j/tz/k;

    .line 421
    invoke-interface {v4}, Lnet/time4j/tz/k;->b()Ljava/lang/String;

    .line 424
    move-result-object v4

    .line 425
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 428
    goto :goto_c

    .line 429
    :cond_13
    invoke-interface {v10}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 432
    move-result-object v2

    .line 433
    :goto_d
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 436
    move-result v4

    .line 437
    if-eqz v4, :cond_14

    .line 439
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 442
    move-result-object v4

    .line 443
    check-cast v4, Lnet/time4j/tz/k;

    .line 445
    invoke-interface {v4}, Lnet/time4j/tz/k;->b()Ljava/lang/String;

    .line 448
    move-result-object v4

    .line 449
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 452
    goto :goto_d

    .line 453
    :cond_14
    new-instance v2, Ljava/lang/StringBuilder;

    .line 455
    const-string v4, "Time zone name \""

    .line 457
    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 460
    invoke-virtual {v2, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 463
    const-string v4, "\" not found among preferred timezones in locale "

    .line 465
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 468
    invoke-virtual {v2, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 471
    const-string v4, ", candidates="

    .line 473
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 476
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 479
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 482
    move-result-object v1

    .line 483
    invoke-virtual {v3, v8, v1}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 486
    return-void

    .line 487
    :cond_15
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 490
    move-result v2

    .line 491
    if-lez v2, :cond_18

    .line 493
    const/4 v2, 0x2

    .line 494
    if-ne v4, v2, :cond_16

    .line 496
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 499
    move-result v2

    .line 500
    const/4 v7, 0x1

    .line 501
    if-ne v2, v7, :cond_16

    .line 503
    const/4 v2, 0x0

    .line 504
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 507
    move-result-object v4

    .line 508
    check-cast v4, Lnet/time4j/tz/k;

    .line 510
    invoke-interface {v4}, Lnet/time4j/tz/k;->b()Ljava/lang/String;

    .line 513
    move-result-object v4

    .line 514
    invoke-interface {v6, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 517
    move-result-object v7

    .line 518
    check-cast v7, Lnet/time4j/tz/k;

    .line 520
    invoke-interface {v7}, Lnet/time4j/tz/k;->b()Ljava/lang/String;

    .line 523
    move-result-object v2

    .line 524
    invoke-virtual {v4, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 527
    move-result v2

    .line 528
    if-eqz v2, :cond_16

    .line 530
    goto :goto_e

    .line 531
    :cond_16
    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    .line 534
    move-result v2

    .line 535
    if-nez v2, :cond_17

    .line 537
    new-instance v2, Ljava/util/ArrayList;

    .line 539
    invoke-direct {v2, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 542
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 545
    move-object v1, v2

    .line 546
    :cond_17
    :goto_e
    const/4 v9, 0x0

    .line 547
    goto :goto_f

    .line 548
    :cond_18
    move-object v1, v6

    .line 549
    const/4 v9, 0x1

    .line 550
    :goto_f
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 553
    move-result v2

    .line 554
    const/4 v7, 0x1

    .line 555
    if-eq v2, v7, :cond_1a

    .line 557
    invoke-virtual {v14}, Lnet/time4j/format/g;->a()Z

    .line 560
    move-result v2

    .line 561
    if-eqz v2, :cond_19

    .line 563
    goto :goto_10

    .line 564
    :cond_19
    const-string v2, "Time zone name is not unique: \""

    .line 566
    const-string v4, "\" in "

    .line 568
    invoke-static {v2, v15, v4}, Landroidx/appcompat/view/g;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 571
    move-result-object v2

    .line 572
    invoke-static {v1}, Lnet/time4j/format/expert/i0;->l(Ljava/util/List;)Ljava/lang/String;

    .line 575
    move-result-object v1

    .line 576
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 579
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 582
    move-result-object v1

    .line 583
    invoke-virtual {v3, v8, v1}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 586
    return-void

    .line 587
    :cond_1a
    :goto_10
    sget-object v2, Lnet/time4j/format/expert/f0;->TIMEZONE_ID:Lnet/time4j/format/expert/f0;

    .line 589
    const/4 v4, 0x0

    .line 590
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 593
    move-result-object v1

    .line 594
    invoke-virtual {v5, v2, v1}, Lnet/time4j/format/expert/x;->N(Lnet/time4j/engine/q;Ljava/lang/Object;)V

    .line 597
    sget-object v1, Lnet/time4j/engine/c0;->DAYLIGHT_SAVING:Lnet/time4j/engine/c0;

    .line 599
    invoke-static {v9}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 602
    move-result-object v2

    .line 603
    invoke-virtual {v5, v1, v2}, Lnet/time4j/format/expert/x;->N(Lnet/time4j/engine/q;Ljava/lang/Object;)V

    .line 606
    aget v1, v11, v9

    .line 608
    invoke-virtual {v3, v1}, Lnet/time4j/format/expert/w;->m(I)V

    .line 611
    return-void

    .line 612
    :cond_1b
    :goto_11
    iget-object v1, v0, Lnet/time4j/format/expert/i0;->b:Lnet/time4j/format/expert/i;

    .line 614
    move/from16 v6, p5

    .line 616
    invoke-interface/range {v1 .. v6}, Lnet/time4j/format/expert/i;->d(Ljava/lang/CharSequence;Lnet/time4j/format/expert/w;Lnet/time4j/engine/d;Lnet/time4j/format/expert/x;Z)V

    .line 619
    return-void
.end method

.method public e()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lnet/time4j/format/expert/i0;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_2

    .line 10
    check-cast p1, Lnet/time4j/format/expert/i0;

    .line 12
    iget-boolean v1, p0, Lnet/time4j/format/expert/i0;->a:Z

    .line 14
    iget-boolean v3, p1, Lnet/time4j/format/expert/i0;->a:Z

    .line 16
    if-ne v1, v3, :cond_2

    .line 18
    iget-object v1, p0, Lnet/time4j/format/expert/i0;->c:Ljava/util/Set;

    .line 20
    iget-object p1, p1, Lnet/time4j/format/expert/i0;->c:Ljava/util/Set;

    .line 22
    if-nez v1, :cond_1

    .line 24
    if-nez p1, :cond_2

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    invoke-interface {v1, p1}, Ljava/util/Set;->equals(Ljava/lang/Object;)Z

    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_2

    .line 33
    :goto_0
    return v0

    .line 34
    :cond_2
    return v2
.end method

.method public f(Lnet/time4j/engine/p;Ljava/lang/Appendable;Lnet/time4j/engine/d;Ljava/util/Set;Z)I
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/p;",
            "Ljava/lang/Appendable;",
            "Lnet/time4j/engine/d;",
            "Ljava/util/Set<",
            "Lnet/time4j/format/expert/h;",
            ">;Z)I"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Lnet/time4j/engine/p;->f()Z

    .line 4
    move-result v0

    .line 5
    const-string v1, "Cannot extract timezone name from: "

    .line 7
    if-eqz v0, :cond_5

    .line 9
    invoke-interface {p1}, Lnet/time4j/engine/p;->x()Lnet/time4j/tz/k;

    .line 12
    move-result-object v0

    .line 13
    instance-of v2, v0, Lnet/time4j/tz/p;

    .line 15
    if-eqz v2, :cond_0

    .line 17
    iget-object v3, p0, Lnet/time4j/format/expert/i0;->b:Lnet/time4j/format/expert/i;

    .line 19
    move-object v4, p1

    .line 20
    move-object v5, p2

    .line 21
    move-object v6, p3

    .line 22
    move-object v7, p4

    .line 23
    move v8, p5

    .line 24
    invoke-interface/range {v3 .. v8}, Lnet/time4j/format/expert/i;->f(Lnet/time4j/engine/p;Ljava/lang/Appendable;Lnet/time4j/engine/d;Ljava/util/Set;Z)I

    .line 27
    move-result p1

    .line 28
    return p1

    .line 29
    :cond_0
    move-object v4, p1

    .line 30
    move-object v5, p2

    .line 31
    move-object v6, p3

    .line 32
    move-object v7, p4

    .line 33
    move v8, p5

    .line 34
    instance-of p1, v4, Lnet/time4j/base/f;

    .line 36
    if-eqz p1, :cond_4

    .line 38
    invoke-static {v0}, Lnet/time4j/tz/l;->c0(Lnet/time4j/tz/k;)Lnet/time4j/tz/l;

    .line 41
    move-result-object p1

    .line 42
    const-class p2, Lnet/time4j/base/f;

    .line 44
    invoke-virtual {p2, v4}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    move-result-object p2

    .line 48
    check-cast p2, Lnet/time4j/base/f;

    .line 50
    invoke-virtual {p1, p2}, Lnet/time4j/tz/l;->T(Lnet/time4j/base/f;)Z

    .line 53
    move-result p2

    .line 54
    invoke-direct {p0, p2}, Lnet/time4j/format/expert/i0;->j(Z)Lnet/time4j/tz/d;

    .line 57
    move-result-object p2

    .line 58
    if-eqz v8, :cond_1

    .line 60
    iget-object p3, p0, Lnet/time4j/format/expert/i0;->e:Ljava/util/Locale;

    .line 62
    goto :goto_0

    .line 63
    :cond_1
    sget-object p3, Lnet/time4j/format/a;->c:Lnet/time4j/engine/c;

    .line 65
    sget-object p4, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 67
    invoke-interface {v6, p3, p4}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    move-result-object p3

    .line 71
    check-cast p3, Ljava/util/Locale;

    .line 73
    :goto_0
    invoke-virtual {p1, p2, p3}, Lnet/time4j/tz/l;->D(Lnet/time4j/tz/d;Ljava/util/Locale;)Ljava/lang/String;

    .line 76
    move-result-object p1

    .line 77
    instance-of p2, v5, Ljava/lang/CharSequence;

    .line 79
    const/4 p3, -0x1

    .line 80
    if-eqz p2, :cond_2

    .line 82
    move-object p2, v5

    .line 83
    check-cast p2, Ljava/lang/CharSequence;

    .line 85
    invoke-interface {p2}, Ljava/lang/CharSequence;->length()I

    .line 88
    move-result p2

    .line 89
    goto :goto_1

    .line 90
    :cond_2
    move p2, p3

    .line 91
    :goto_1
    invoke-interface {v5, p1}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 94
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 97
    move-result p1

    .line 98
    if-eq p2, p3, :cond_3

    .line 100
    if-lez p1, :cond_3

    .line 102
    if-eqz v7, :cond_3

    .line 104
    new-instance p3, Lnet/time4j/format/expert/h;

    .line 106
    sget-object p4, Lnet/time4j/format/expert/f0;->TIMEZONE_ID:Lnet/time4j/format/expert/f0;

    .line 108
    add-int p5, p2, p1

    .line 110
    invoke-direct {p3, p4, p2, p5}, Lnet/time4j/format/expert/h;-><init>(Lnet/time4j/engine/q;II)V

    .line 113
    invoke-interface {v7, p3}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 116
    :cond_3
    return p1

    .line 117
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 119
    new-instance p2, Ljava/lang/StringBuilder;

    .line 121
    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 124
    invoke-virtual {p2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 127
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 130
    move-result-object p2

    .line 131
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 134
    throw p1

    .line 135
    :cond_5
    move-object v4, p1

    .line 136
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 138
    new-instance p2, Ljava/lang/StringBuilder;

    .line 140
    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 143
    invoke-virtual {p2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 146
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 149
    move-result-object p2

    .line 150
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 153
    throw p1
.end method

.method public hashCode()I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/format/expert/i0;->c:Ljava/util/Set;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/Set;->hashCode()I

    .line 10
    move-result v0

    .line 11
    :goto_0
    iget-boolean v1, p0, Lnet/time4j/format/expert/i0;->a:Z

    .line 13
    add-int/2addr v0, v1

    .line 14
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const/16 v1, 0x40

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 8
    const-class v1, Lnet/time4j/format/expert/i0;

    .line 10
    const-string v2, "[abbreviated="

    .line 12
    invoke-static {v1, v0, v2}, Landroidx/datastore/preferences/protobuf/m2;->a(Ljava/lang/Class;Ljava/lang/StringBuilder;Ljava/lang/String;)V

    .line 15
    iget-boolean v1, p0, Lnet/time4j/format/expert/i0;->a:Z

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 20
    const-string v1, ", preferredZones="

    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    iget-object v1, p0, Lnet/time4j/format/expert/i0;->c:Ljava/util/Set;

    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 30
    const/16 v1, 0x5d

    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 35
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    move-result-object v0

    .line 39
    return-object v0
.end method
