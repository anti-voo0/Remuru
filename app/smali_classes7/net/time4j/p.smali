.class public final Lnet/time4j/p;
.super Lnet/time4j/engine/a;
.source "Duration.java"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lnet/time4j/p$c;,
        Lnet/time4j/p$f;,
        Lnet/time4j/p$g;,
        Lnet/time4j/p$e;,
        Lnet/time4j/p$h;,
        Lnet/time4j/p$d;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<U::",
        "Lnet/time4j/z;",
        ">",
        "Lnet/time4j/engine/a<",
        "TU;>;",
        "Ljava/io/Serializable;"
    }
.end annotation


# static fields
.field private static final A:I = 0x2

.field static final synthetic B:Z = false

.field private static final d:C

.field private static final e:J = 0x3b9aca00L

.field private static final f:J = 0xf4240L

.field private static final g:Lnet/time4j/p;

.field private static final h:Lnet/time4j/p$e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/p$e<",
            "Lnet/time4j/h;",
            ">;"
        }
    .end annotation
.end field

.field private static final i:Lnet/time4j/p$e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/p$e<",
            "Lnet/time4j/h;",
            ">;"
        }
    .end annotation
.end field

.field private static final j:Lnet/time4j/p$e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/p$e<",
            "Lnet/time4j/h;",
            ">;"
        }
    .end annotation
.end field

.field private static final k:Lnet/time4j/p$e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/p$e<",
            "Lnet/time4j/h;",
            ">;"
        }
    .end annotation
.end field

.field private static final l:Lnet/time4j/p$e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/p$e<",
            "Lnet/time4j/j;",
            ">;"
        }
    .end annotation
.end field

.field private static final m:Lnet/time4j/p$e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/p$e<",
            "Lnet/time4j/j;",
            ">;"
        }
    .end annotation
.end field

.field private static final n:Ljava/util/Comparator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Comparator<",
            "Lnet/time4j/engine/n0$a<",
            "+",
            "Lnet/time4j/engine/w;",
            ">;>;"
        }
    .end annotation
.end field

.field public static o:Lnet/time4j/engine/f0; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/engine/f0<",
            "Lnet/time4j/z;",
            ">;"
        }
    .end annotation
.end field

.field public static p:Lnet/time4j/engine/f0; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/engine/f0<",
            "Lnet/time4j/h;",
            ">;"
        }
    .end annotation
.end field

.field public static q:Lnet/time4j/engine/f0; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/engine/f0<",
            "Lnet/time4j/j;",
            ">;"
        }
    .end annotation
.end field

.field private static final r:I = 0x0

.field private static final s:I = 0x1

.field private static final serialVersionUID:J = -0x57b9749b9756044bL

.field private static final t:I = 0x2

.field private static final u:Lnet/time4j/engine/l0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/engine/l0<",
            "Lnet/time4j/h;",
            "Lnet/time4j/p<",
            "Lnet/time4j/h;",
            ">;>;"
        }
    .end annotation
.end field

.field private static final v:Lnet/time4j/engine/l0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/engine/l0<",
            "Lnet/time4j/j;",
            "Lnet/time4j/p<",
            "Lnet/time4j/j;",
            ">;>;"
        }
    .end annotation
.end field

.field private static final w:Lnet/time4j/engine/l0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/engine/l0<",
            "Lnet/time4j/x;",
            "Lnet/time4j/p<",
            "Lnet/time4j/x;",
            ">;>;"
        }
    .end annotation
.end field

.field private static final x:I = -0x1

.field private static final y:I = 0x0

.field private static final z:I = 0x1


# instance fields
.field private final transient b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lnet/time4j/engine/n0$a<",
            "TU;>;>;"
        }
    .end annotation
.end field

.field private final transient c:Z


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const-string v2, "net.time4j.format.iso.decimal.dot"

    .line 5
    invoke-static {v2}, Ljava/lang/Boolean;->getBoolean(Ljava/lang/String;)Z

    .line 8
    move-result v2

    .line 9
    if-eqz v2, :cond_0

    .line 11
    const/16 v2, 0x2e

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/16 v2, 0x2c

    .line 16
    :goto_0
    sput-char v2, Lnet/time4j/p;->d:C

    .line 18
    new-instance v2, Lnet/time4j/p;

    .line 20
    invoke-direct {v2}, Lnet/time4j/p;-><init>()V

    .line 23
    sput-object v2, Lnet/time4j/p;->g:Lnet/time4j/p;

    .line 25
    invoke-static {v1, v0}, Lnet/time4j/p;->C(ZZ)Lnet/time4j/p$e;

    .line 28
    move-result-object v2

    .line 29
    sput-object v2, Lnet/time4j/p;->h:Lnet/time4j/p$e;

    .line 31
    invoke-static {v1, v1}, Lnet/time4j/p;->C(ZZ)Lnet/time4j/p$e;

    .line 34
    move-result-object v2

    .line 35
    sput-object v2, Lnet/time4j/p;->i:Lnet/time4j/p$e;

    .line 37
    const-class v2, Lnet/time4j/h;

    .line 39
    const-string v3, "YYYYMMDD"

    .line 41
    invoke-static {v2, v3}, Lnet/time4j/p$e;->u(Ljava/lang/Class;Ljava/lang/String;)Lnet/time4j/p$e;

    .line 44
    move-result-object v2

    .line 45
    sput-object v2, Lnet/time4j/p;->j:Lnet/time4j/p$e;

    .line 47
    invoke-static {v0, v1}, Lnet/time4j/p;->C(ZZ)Lnet/time4j/p$e;

    .line 50
    move-result-object v2

    .line 51
    sput-object v2, Lnet/time4j/p;->k:Lnet/time4j/p$e;

    .line 53
    invoke-static {v1}, Lnet/time4j/p;->D(Z)Lnet/time4j/p$e;

    .line 56
    move-result-object v2

    .line 57
    sput-object v2, Lnet/time4j/p;->l:Lnet/time4j/p$e;

    .line 59
    const-class v2, Lnet/time4j/j;

    .line 61
    const-string v3, "hh[mm[ss[,fffffffff]]]"

    .line 63
    invoke-static {v2, v3}, Lnet/time4j/p$e;->u(Ljava/lang/Class;Ljava/lang/String;)Lnet/time4j/p$e;

    .line 66
    move-result-object v2

    .line 67
    sput-object v2, Lnet/time4j/p;->m:Lnet/time4j/p$e;

    .line 69
    invoke-static {}, Lnet/time4j/v0;->a()Ljava/util/Comparator;

    .line 72
    move-result-object v2

    .line 73
    sput-object v2, Lnet/time4j/p;->n:Ljava/util/Comparator;

    .line 75
    invoke-static {}, Lnet/time4j/v0;->u()Lnet/time4j/v0;

    .line 78
    move-result-object v2

    .line 79
    sput-object v2, Lnet/time4j/p;->o:Lnet/time4j/engine/f0;

    .line 81
    invoke-static {}, Lnet/time4j/v0;->p()Lnet/time4j/v0;

    .line 84
    move-result-object v2

    .line 85
    sput-object v2, Lnet/time4j/p;->p:Lnet/time4j/engine/f0;

    .line 87
    invoke-static {}, Lnet/time4j/v0;->r()Lnet/time4j/v0;

    .line 90
    move-result-object v2

    .line 91
    sput-object v2, Lnet/time4j/p;->q:Lnet/time4j/engine/f0;

    .line 93
    sget-object v2, Lnet/time4j/h;->YEARS:Lnet/time4j/h;

    .line 95
    sget-object v3, Lnet/time4j/h;->MONTHS:Lnet/time4j/h;

    .line 97
    sget-object v4, Lnet/time4j/h;->DAYS:Lnet/time4j/h;

    .line 99
    filled-new-array {v2, v3, v4}, [Lnet/time4j/h;

    .line 102
    move-result-object v2

    .line 103
    new-instance v3, Lnet/time4j/p$g;

    .line 105
    const/4 v5, 0x0

    .line 106
    invoke-direct {v3, v2, v5}, Lnet/time4j/p$g;-><init>([Lnet/time4j/z;Lnet/time4j/p$a;)V

    .line 109
    sput-object v3, Lnet/time4j/p;->u:Lnet/time4j/engine/l0;

    .line 111
    sget-object v2, Lnet/time4j/j;->HOURS:Lnet/time4j/j;

    .line 113
    sget-object v3, Lnet/time4j/j;->MINUTES:Lnet/time4j/j;

    .line 115
    sget-object v6, Lnet/time4j/j;->SECONDS:Lnet/time4j/j;

    .line 117
    sget-object v7, Lnet/time4j/j;->NANOS:Lnet/time4j/j;

    .line 119
    filled-new-array {v2, v3, v6, v7}, [Lnet/time4j/j;

    .line 122
    move-result-object v2

    .line 123
    new-instance v3, Lnet/time4j/p$g;

    .line 125
    invoke-direct {v3, v2, v5}, Lnet/time4j/p$g;-><init>([Lnet/time4j/z;Lnet/time4j/p$a;)V

    .line 128
    sput-object v3, Lnet/time4j/p;->v:Lnet/time4j/engine/l0;

    .line 130
    const/4 v2, 0x3

    .line 131
    new-array v2, v2, [Lnet/time4j/x;

    .line 133
    sget-object v3, Lnet/time4j/f1;->a:Lnet/time4j/f1;

    .line 135
    aput-object v3, v2, v0

    .line 137
    sget-object v0, Lnet/time4j/h;->WEEKS:Lnet/time4j/h;

    .line 139
    aput-object v0, v2, v1

    .line 141
    const/4 v0, 0x2

    .line 142
    aput-object v4, v2, v0

    .line 144
    new-instance v0, Lnet/time4j/p$g;

    .line 146
    invoke-direct {v0, v2, v5}, Lnet/time4j/p$g;-><init>([Lnet/time4j/z;Lnet/time4j/p$a;)V

    .line 149
    sput-object v0, Lnet/time4j/p;->w:Lnet/time4j/engine/l0;

    .line 151
    return-void
.end method

.method private constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v0, p0, Lnet/time4j/p;->b:Ljava/util/List;

    const/4 v0, 0x0

    .line 3
    iput-boolean v0, p0, Lnet/time4j/p;->c:Z

    return-void
.end method

.method constructor <init>(Ljava/util/List;Z)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lnet/time4j/engine/n0$a<",
            "TU;>;>;Z)V"
        }
    .end annotation

    .prologue
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 6
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object p1, p0, Lnet/time4j/p;->b:Ljava/util/List;

    goto :goto_0

    .line 7
    :cond_0
    sget-object v1, Lnet/time4j/p;->n:Ljava/util/Comparator;

    invoke-static {p1, v1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 8
    invoke-static {p1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, Lnet/time4j/p;->b:Ljava/util/List;

    :goto_0
    if-nez v0, :cond_1

    if-eqz p2, :cond_1

    const/4 p1, 0x1

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    .line 9
    :goto_1
    iput-boolean p1, p0, Lnet/time4j/p;->c:Z

    return-void
.end method

.method private constructor <init>(Lnet/time4j/p;Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/p<",
            "TU;>;Z)V"
        }
    .end annotation

    .prologue
    .line 10
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 11
    iget-object v0, p1, Lnet/time4j/p;->b:Ljava/util/List;

    iput-object v0, p0, Lnet/time4j/p;->b:Ljava/util/List;

    .line 12
    iget-boolean p1, p1, Lnet/time4j/p;->c:Z

    if-eqz p2, :cond_1

    if-nez p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :cond_1
    :goto_0
    iput-boolean p1, p0, Lnet/time4j/p;->c:Z

    return-void
.end method

.method private A()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/p;->b:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method private static B(Ljava/util/Map;Z)Lnet/time4j/p;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U::",
            "Lnet/time4j/z;",
            ">(",
            "Ljava/util/Map<",
            "TU;",
            "Ljava/lang/Long;",
            ">;Z)",
            "Lnet/time4j/p<",
            "TU;>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Ljava/util/Map;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    sget-object p0, Lnet/time4j/p;->g:Lnet/time4j/p;

    .line 9
    return-object p0

    .line 10
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    invoke-interface {p0}, Ljava/util/Map;->size()I

    .line 15
    move-result v1

    .line 16
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 19
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 22
    move-result-object p0

    .line 23
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 26
    move-result-object p0

    .line 27
    const-wide/16 v1, 0x0

    .line 29
    move-wide v3, v1

    .line 30
    :cond_1
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 33
    move-result v5

    .line 34
    if-eqz v5, :cond_5

    .line 36
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 39
    move-result-object v5

    .line 40
    check-cast v5, Ljava/util/Map$Entry;

    .line 42
    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 45
    move-result-object v6

    .line 46
    check-cast v6, Ljava/lang/Long;

    .line 48
    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    .line 51
    move-result-wide v6

    .line 52
    cmp-long v8, v6, v1

    .line 54
    if-eqz v8, :cond_1

    .line 56
    invoke-interface {v5}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 59
    move-result-object v5

    .line 60
    check-cast v5, Lnet/time4j/z;

    .line 62
    sget-object v8, Lnet/time4j/j;->MILLIS:Lnet/time4j/j;

    .line 64
    if-ne v5, v8, :cond_2

    .line 66
    const-wide/32 v8, 0xf4240

    .line 69
    invoke-static {v6, v7, v8, v9}, Lnet/time4j/base/c;->i(JJ)J

    .line 72
    move-result-wide v5

    .line 73
    invoke-static {v3, v4, v5, v6}, Lnet/time4j/base/c;->f(JJ)J

    .line 76
    move-result-wide v3

    .line 77
    goto :goto_0

    .line 78
    :cond_2
    sget-object v8, Lnet/time4j/j;->MICROS:Lnet/time4j/j;

    .line 80
    if-ne v5, v8, :cond_3

    .line 82
    const-wide/16 v8, 0x3e8

    .line 84
    invoke-static {v6, v7, v8, v9}, Lnet/time4j/base/c;->i(JJ)J

    .line 87
    move-result-wide v5

    .line 88
    invoke-static {v3, v4, v5, v6}, Lnet/time4j/base/c;->f(JJ)J

    .line 91
    move-result-wide v3

    .line 92
    goto :goto_0

    .line 93
    :cond_3
    sget-object v8, Lnet/time4j/j;->NANOS:Lnet/time4j/j;

    .line 95
    if-ne v5, v8, :cond_4

    .line 97
    invoke-static {v3, v4, v6, v7}, Lnet/time4j/base/c;->f(JJ)J

    .line 100
    move-result-wide v3

    .line 101
    goto :goto_0

    .line 102
    :cond_4
    invoke-static {v6, v7, v5}, Lnet/time4j/engine/n0$a;->c(JLjava/lang/Object;)Lnet/time4j/engine/n0$a;

    .line 105
    move-result-object v5

    .line 106
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 109
    goto :goto_0

    .line 110
    :cond_5
    cmp-long p0, v3, v1

    .line 112
    if-eqz p0, :cond_6

    .line 114
    sget-object p0, Lnet/time4j/j;->NANOS:Lnet/time4j/j;

    .line 116
    invoke-static {v3, v4, p0}, Lnet/time4j/engine/n0$a;->c(JLjava/lang/Object;)Lnet/time4j/engine/n0$a;

    .line 119
    move-result-object p0

    .line 120
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 123
    goto :goto_1

    .line 124
    :cond_6
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 127
    move-result p0

    .line 128
    if-eqz p0, :cond_7

    .line 130
    sget-object p0, Lnet/time4j/p;->g:Lnet/time4j/p;

    .line 132
    return-object p0

    .line 133
    :cond_7
    :goto_1
    new-instance p0, Lnet/time4j/p;

    .line 135
    invoke-direct {p0, v0, p1}, Lnet/time4j/p;-><init>(Ljava/util/List;Z)V

    .line 138
    return-object p0
.end method

.method private static C(ZZ)Lnet/time4j/p$e;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZZ)",
            "Lnet/time4j/p$e<",
            "Lnet/time4j/h;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    if-eqz p0, :cond_1

    .line 3
    if-eqz p1, :cond_0

    .line 5
    const-string p0, "YYYY-DDD"

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const-string p0, "YYYY-MM-DD"

    .line 10
    goto :goto_0

    .line 11
    :cond_1
    if-eqz p1, :cond_2

    .line 13
    const-string p0, "YYYYDDD"

    .line 15
    goto :goto_0

    .line 16
    :cond_2
    const-string p0, "YYYYMMDD"

    .line 18
    :goto_0
    const-class p1, Lnet/time4j/h;

    .line 20
    invoke-static {p1, p0}, Lnet/time4j/p$e;->u(Ljava/lang/Class;Ljava/lang/String;)Lnet/time4j/p$e;

    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method private static D(Z)Lnet/time4j/p$e;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "Lnet/time4j/p$e<",
            "Lnet/time4j/j;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    const-string p0, "hh[:mm[:ss[,fffffffff]]]"

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const-string p0, "hh[mm[ss[,fffffffff]]]"

    .line 8
    :goto_0
    const-class v0, Lnet/time4j/j;

    .line 10
    invoke-static {v0, p0}, Lnet/time4j/p$e;->u(Ljava/lang/Class;Ljava/lang/String;)Lnet/time4j/p$e;

    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static E(Ljava/lang/Class;Ljava/lang/String;)Lnet/time4j/p$e;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U::",
            "Lnet/time4j/z;",
            ">(",
            "Ljava/lang/Class<",
            "TU;>;",
            "Ljava/lang/String;",
            ")",
            "Lnet/time4j/p$e<",
            "TU;>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Lnet/time4j/p$e;->u(Ljava/lang/Class;Ljava/lang/String;)Lnet/time4j/p$e;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static F(Ljava/lang/String;)Lnet/time4j/p$e;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lnet/time4j/p$e<",
            "Lnet/time4j/z;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lnet/time4j/p$e;->v(Ljava/lang/String;)Lnet/time4j/p$e;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static G(ZZ)Lnet/time4j/p$e;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZZ)",
            "Lnet/time4j/p$e<",
            "Lnet/time4j/h;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    if-eqz p0, :cond_1

    .line 3
    if-eqz p1, :cond_0

    .line 5
    sget-object p0, Lnet/time4j/p;->i:Lnet/time4j/p$e;

    .line 7
    return-object p0

    .line 8
    :cond_0
    sget-object p0, Lnet/time4j/p;->h:Lnet/time4j/p$e;

    .line 10
    return-object p0

    .line 11
    :cond_1
    if-eqz p1, :cond_2

    .line 13
    sget-object p0, Lnet/time4j/p;->k:Lnet/time4j/p$e;

    .line 15
    return-object p0

    .line 16
    :cond_2
    sget-object p0, Lnet/time4j/p;->j:Lnet/time4j/p$e;

    .line 18
    return-object p0
.end method

.method private static H(Z)Lnet/time4j/p$e;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "Lnet/time4j/p$e<",
            "Lnet/time4j/j;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    sget-object p0, Lnet/time4j/p;->l:Lnet/time4j/p$e;

    .line 5
    return-object p0

    .line 6
    :cond_0
    sget-object p0, Lnet/time4j/p;->m:Lnet/time4j/p$e;

    .line 8
    return-object p0
.end method

.method private I(Lnet/time4j/engine/w;)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/p;->b:Ljava/util/List;

    .line 3
    invoke-static {p1, v0}, Lnet/time4j/p;->J(Lnet/time4j/engine/w;Ljava/util/List;)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method private static J(Lnet/time4j/engine/w;Ljava/util/List;)I
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U::",
            "Lnet/time4j/engine/w;",
            ">(",
            "Lnet/time4j/engine/w;",
            "Ljava/util/List<",
            "Lnet/time4j/engine/n0$a<",
            "TU;>;>;)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 4
    move-result v0

    .line 5
    add-int/lit8 v0, v0, -0x1

    .line 7
    const/4 v1, 0x0

    .line 8
    :goto_0
    if-gt v1, v0, :cond_2

    .line 10
    add-int v2, v1, v0

    .line 12
    ushr-int/lit8 v2, v2, 0x1

    .line 14
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 17
    move-result-object v3

    .line 18
    check-cast v3, Lnet/time4j/engine/n0$a;

    .line 20
    invoke-virtual {v3}, Lnet/time4j/engine/n0$a;->b()Ljava/lang/Object;

    .line 23
    move-result-object v3

    .line 24
    check-cast v3, Lnet/time4j/engine/w;

    .line 26
    invoke-static {v3, p0}, Lnet/time4j/v0;->d(Lnet/time4j/engine/w;Lnet/time4j/engine/w;)I

    .line 29
    move-result v3

    .line 30
    if-gez v3, :cond_0

    .line 32
    add-int/lit8 v2, v2, 0x1

    .line 34
    move v1, v2

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    if-lez v3, :cond_1

    .line 38
    add-int/lit8 v2, v2, -0x1

    .line 40
    move v0, v2

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    return v2

    .line 43
    :cond_2
    const/4 p0, -0x1

    .line 44
    return p0
.end method

.method private static L(JJ)Z
    .locals 2

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    cmp-long p0, p0, v0

    .line 5
    if-gez p0, :cond_0

    .line 7
    cmp-long p1, p2, v0

    .line 9
    if-gtz p1, :cond_1

    .line 11
    :cond_0
    if-lez p0, :cond_2

    .line 13
    cmp-long p0, p2, v0

    .line 15
    if-gez p0, :cond_2

    .line 17
    :cond_1
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_2
    const/4 p0, 0x0

    .line 20
    return p0
.end method

.method public static M(Ljava/util/Collection;)Lnet/time4j/engine/l0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U::",
            "Lnet/time4j/z;",
            ">(",
            "Ljava/util/Collection<",
            "+TU;>;)",
            "Lnet/time4j/engine/l0<",
            "TU;",
            "Lnet/time4j/p<",
            "TU;>;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/p$g;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lnet/time4j/p$g;-><init>(Ljava/util/Collection;Lnet/time4j/p$a;)V

    .line 7
    return-object v0
.end method

.method public static varargs N(Lnet/time4j/tz/l;[Lnet/time4j/z;)Lnet/time4j/engine/l0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/tz/l;",
            "[",
            "Lnet/time4j/z;",
            ")",
            "Lnet/time4j/engine/l0<",
            "Lnet/time4j/z;",
            "Lnet/time4j/p<",
            "Lnet/time4j/z;",
            ">;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/p$h;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, p1, v1}, Lnet/time4j/p$h;-><init>(Lnet/time4j/tz/l;[Lnet/time4j/z;Lnet/time4j/p$a;)V

    .line 7
    return-object v0
.end method

.method public static varargs O([Lnet/time4j/z;)Lnet/time4j/engine/l0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U::",
            "Lnet/time4j/z;",
            ">([TU;)",
            "Lnet/time4j/engine/l0<",
            "TU;",
            "Lnet/time4j/p<",
            "TU;>;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/p$g;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lnet/time4j/p$g;-><init>([Lnet/time4j/z;Lnet/time4j/p$a;)V

    .line 7
    return-object v0
.end method

.method public static P()Lnet/time4j/engine/l0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lnet/time4j/engine/l0<",
            "Lnet/time4j/j;",
            "Lnet/time4j/p<",
            "Lnet/time4j/j;",
            ">;>;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/p;->v:Lnet/time4j/engine/l0;

    .line 3
    return-object v0
.end method

.method public static Q()Lnet/time4j/engine/l0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lnet/time4j/engine/l0<",
            "Lnet/time4j/x;",
            "Lnet/time4j/p<",
            "Lnet/time4j/x;",
            ">;>;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/p;->w:Lnet/time4j/engine/l0;

    .line 3
    return-object v0
.end method

.method public static R()Lnet/time4j/engine/l0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lnet/time4j/engine/l0<",
            "Lnet/time4j/h;",
            "Lnet/time4j/p<",
            "Lnet/time4j/h;",
            ">;>;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/p;->u:Lnet/time4j/engine/l0;

    .line 3
    return-object v0
.end method

.method private static T(Lnet/time4j/engine/n0;)Z
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lnet/time4j/engine/n0<",
            "TU;>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Lnet/time4j/engine/n0;->f()Ljava/util/List;

    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    move v2, v1

    .line 11
    :goto_0
    if-ge v2, v0, :cond_1

    .line 13
    invoke-interface {p0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    move-result-object v3

    .line 17
    check-cast v3, Lnet/time4j/engine/n0$a;

    .line 19
    invoke-virtual {v3}, Lnet/time4j/engine/n0$a;->a()J

    .line 22
    move-result-wide v3

    .line 23
    const-wide/16 v5, 0x0

    .line 25
    cmp-long v3, v3, v5

    .line 27
    if-lez v3, :cond_0

    .line 29
    return v1

    .line 30
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 p0, 0x1

    .line 34
    return p0
.end method

.method private U(Lnet/time4j/z;)Z
    .locals 1

    .prologue
    .line 1
    invoke-interface {p1}, Lnet/time4j/z;->l()C

    .line 4
    move-result p1

    .line 5
    const/16 v0, 0x31

    .line 7
    if-lt p1, v0, :cond_0

    .line 9
    const/16 v0, 0x39

    .line 11
    if-gt p1, v0, :cond_0

    .line 13
    const/4 p1, 0x1

    .line 14
    return p1

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    return p1
.end method

.method private static V(Lnet/time4j/p;)J
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/p<",
            "Lnet/time4j/j;",
            ">;)J"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/j;->HOURS:Lnet/time4j/j;

    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-virtual {p0, v0}, Lnet/time4j/p;->K(Lnet/time4j/z;)J

    .line 9
    move-result-wide v0

    .line 10
    const-wide/16 v2, 0xe10

    .line 12
    invoke-static {v0, v1, v2, v3}, Lnet/time4j/base/c;->i(JJ)J

    .line 15
    move-result-wide v0

    .line 16
    sget-object v2, Lnet/time4j/j;->MINUTES:Lnet/time4j/j;

    .line 18
    invoke-virtual {p0, v2}, Lnet/time4j/p;->K(Lnet/time4j/z;)J

    .line 21
    move-result-wide v2

    .line 22
    const-wide/16 v4, 0x3c

    .line 24
    invoke-static {v2, v3, v4, v5}, Lnet/time4j/base/c;->i(JJ)J

    .line 27
    move-result-wide v2

    .line 28
    invoke-static {v0, v1, v2, v3}, Lnet/time4j/base/c;->f(JJ)J

    .line 31
    move-result-wide v0

    .line 32
    sget-object v2, Lnet/time4j/j;->SECONDS:Lnet/time4j/j;

    .line 34
    invoke-virtual {p0, v2}, Lnet/time4j/p;->K(Lnet/time4j/z;)J

    .line 37
    move-result-wide v2

    .line 38
    invoke-static {v0, v1, v2, v3}, Lnet/time4j/base/c;->f(JJ)J

    .line 41
    move-result-wide v0

    .line 42
    sget-object v2, Lnet/time4j/j;->NANOS:Lnet/time4j/j;

    .line 44
    invoke-virtual {p0, v2}, Lnet/time4j/p;->K(Lnet/time4j/z;)J

    .line 47
    move-result-wide v2

    .line 48
    const-wide/32 v4, 0x3b9aca00

    .line 51
    div-long/2addr v2, v4

    .line 52
    invoke-static {v0, v1, v2, v3}, Lnet/time4j/base/c;->f(JJ)J

    .line 55
    move-result-wide v0

    .line 56
    iget-boolean p0, p0, Lnet/time4j/p;->c:Z

    .line 58
    if-eqz p0, :cond_0

    .line 60
    invoke-static {v0, v1}, Lnet/time4j/base/c;->k(J)J

    .line 63
    move-result-wide v0

    .line 64
    :cond_0
    return-wide v0
.end method

.method private static W(Lnet/time4j/p;Lnet/time4j/engine/n0;)Lnet/time4j/p;
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U::",
            "Lnet/time4j/z;",
            ">(",
            "Lnet/time4j/p<",
            "TU;>;",
            "Lnet/time4j/engine/n0<",
            "+TU;>;)",
            "Lnet/time4j/p<",
            "TU;>;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    invoke-virtual {v0}, Lnet/time4j/engine/a;->isEmpty()Z

    .line 8
    move-result v2

    .line 9
    if-eqz v2, :cond_1

    .line 11
    invoke-static {v1}, Lnet/time4j/p;->T(Lnet/time4j/engine/n0;)Z

    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_0

    .line 17
    return-object v0

    .line 18
    :cond_0
    instance-of v2, v1, Lnet/time4j/p;

    .line 20
    if-eqz v2, :cond_1

    .line 22
    move-object v0, v1

    .line 23
    check-cast v0, Lnet/time4j/p;

    .line 25
    return-object v0

    .line 26
    :cond_1
    new-instance v2, Ljava/util/HashMap;

    .line 28
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 31
    iget-object v3, v0, Lnet/time4j/p;->b:Ljava/util/List;

    .line 33
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 36
    move-result v3

    .line 37
    const/4 v5, 0x0

    .line 38
    :goto_0
    const/4 v6, -0x1

    .line 39
    const/4 v7, 0x1

    .line 40
    if-ge v5, v3, :cond_3

    .line 42
    iget-object v8, v0, Lnet/time4j/p;->b:Ljava/util/List;

    .line 44
    invoke-interface {v8, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 47
    move-result-object v8

    .line 48
    check-cast v8, Lnet/time4j/engine/n0$a;

    .line 50
    invoke-virtual {v8}, Lnet/time4j/engine/n0$a;->b()Ljava/lang/Object;

    .line 53
    move-result-object v9

    .line 54
    invoke-virtual {v8}, Lnet/time4j/engine/n0$a;->a()J

    .line 57
    move-result-wide v10

    .line 58
    iget-boolean v8, v0, Lnet/time4j/p;->c:Z

    .line 60
    if-eqz v8, :cond_2

    .line 62
    goto :goto_1

    .line 63
    :cond_2
    move v6, v7

    .line 64
    :goto_1
    int-to-long v6, v6

    .line 65
    invoke-static {v10, v11, v6, v7}, Lnet/time4j/base/c;->i(JJ)J

    .line 68
    move-result-wide v6

    .line 69
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 72
    move-result-object v6

    .line 73
    invoke-virtual {v2, v9, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    add-int/lit8 v5, v5, 0x1

    .line 78
    goto :goto_0

    .line 79
    :cond_3
    invoke-interface {v1}, Lnet/time4j/engine/n0;->d()Z

    .line 82
    move-result v3

    .line 83
    invoke-interface {v1}, Lnet/time4j/engine/n0;->f()Ljava/util/List;

    .line 86
    move-result-object v5

    .line 87
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 90
    move-result v5

    .line 91
    const/4 v8, 0x0

    .line 92
    :goto_2
    if-ge v8, v5, :cond_8

    .line 94
    invoke-interface {v1}, Lnet/time4j/engine/n0;->f()Ljava/util/List;

    .line 97
    move-result-object v9

    .line 98
    invoke-interface {v9, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 101
    move-result-object v9

    .line 102
    check-cast v9, Lnet/time4j/engine/n0$a;

    .line 104
    invoke-virtual {v9}, Lnet/time4j/engine/n0$a;->b()Ljava/lang/Object;

    .line 107
    move-result-object v10

    .line 108
    check-cast v10, Lnet/time4j/z;

    .line 110
    invoke-virtual {v9}, Lnet/time4j/engine/n0$a;->a()J

    .line 113
    move-result-wide v11

    .line 114
    invoke-static {v11, v12, v10}, Lnet/time4j/p;->t0(JLnet/time4j/z;)Lnet/time4j/engine/n0$a;

    .line 117
    move-result-object v9

    .line 118
    if-eqz v9, :cond_4

    .line 120
    invoke-virtual {v9}, Lnet/time4j/engine/n0$a;->a()J

    .line 123
    move-result-wide v11

    .line 124
    invoke-virtual {v9}, Lnet/time4j/engine/n0$a;->b()Ljava/lang/Object;

    .line 127
    move-result-object v9

    .line 128
    move-object v10, v9

    .line 129
    check-cast v10, Lnet/time4j/z;

    .line 131
    :cond_4
    invoke-virtual {v2, v10}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 134
    move-result v9

    .line 135
    if-eqz v9, :cond_6

    .line 137
    invoke-virtual {v2, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 140
    move-result-object v9

    .line 141
    check-cast v9, Ljava/lang/Long;

    .line 143
    invoke-virtual {v9}, Ljava/lang/Long;->longValue()J

    .line 146
    move-result-wide v13

    .line 147
    if-eqz v3, :cond_5

    .line 149
    move v9, v6

    .line 150
    :goto_3
    move v15, v5

    .line 151
    goto :goto_4

    .line 152
    :cond_5
    move v9, v7

    .line 153
    goto :goto_3

    .line 154
    :goto_4
    int-to-long v4, v9

    .line 155
    invoke-static {v11, v12, v4, v5}, Lnet/time4j/base/c;->i(JJ)J

    .line 158
    move-result-wide v4

    .line 159
    invoke-static {v13, v14, v4, v5}, Lnet/time4j/base/c;->f(JJ)J

    .line 162
    move-result-wide v4

    .line 163
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 166
    move-result-object v4

    .line 167
    invoke-virtual {v2, v10, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 170
    goto :goto_6

    .line 171
    :cond_6
    move v15, v5

    .line 172
    if-eqz v3, :cond_7

    .line 174
    move v4, v6

    .line 175
    goto :goto_5

    .line 176
    :cond_7
    move v4, v7

    .line 177
    :goto_5
    int-to-long v4, v4

    .line 178
    invoke-static {v11, v12, v4, v5}, Lnet/time4j/base/c;->i(JJ)J

    .line 181
    move-result-wide v4

    .line 182
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 185
    move-result-object v4

    .line 186
    invoke-virtual {v2, v10, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 189
    :goto_6
    add-int/lit8 v8, v8, 0x1

    .line 191
    move v5, v15

    .line 192
    goto :goto_2

    .line 193
    :cond_8
    iget-boolean v0, v0, Lnet/time4j/p;->c:Z

    .line 195
    const-wide/16 v4, 0x0

    .line 197
    if-ne v0, v3, :cond_9

    .line 199
    goto :goto_9

    .line 200
    :cond_9
    invoke-virtual {v2}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 203
    move-result-object v0

    .line 204
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 207
    move-result-object v0

    .line 208
    move v1, v7

    .line 209
    const/4 v3, 0x0

    .line 210
    :cond_a
    :goto_7
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 213
    move-result v6

    .line 214
    if-eqz v6, :cond_d

    .line 216
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 219
    move-result-object v6

    .line 220
    check-cast v6, Ljava/util/Map$Entry;

    .line 222
    invoke-interface {v6}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 225
    move-result-object v6

    .line 226
    check-cast v6, Ljava/lang/Long;

    .line 228
    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    .line 231
    move-result-wide v8

    .line 232
    cmp-long v6, v8, v4

    .line 234
    if-gez v6, :cond_b

    .line 236
    move v6, v7

    .line 237
    goto :goto_8

    .line 238
    :cond_b
    const/4 v6, 0x0

    .line 239
    :goto_8
    if-eqz v1, :cond_c

    .line 241
    move v3, v6

    .line 242
    const/4 v1, 0x0

    .line 243
    goto :goto_7

    .line 244
    :cond_c
    if-eq v3, v6, :cond_a

    .line 246
    const/4 v0, 0x0

    .line 247
    return-object v0

    .line 248
    :cond_d
    :goto_9
    if-eqz v3, :cond_f

    .line 250
    invoke-virtual {v2}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 253
    move-result-object v0

    .line 254
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 257
    move-result-object v0

    .line 258
    :goto_a
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 261
    move-result v1

    .line 262
    if-eqz v1, :cond_f

    .line 264
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 267
    move-result-object v1

    .line 268
    check-cast v1, Ljava/util/Map$Entry;

    .line 270
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 273
    move-result-object v6

    .line 274
    check-cast v6, Ljava/lang/Long;

    .line 276
    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    .line 279
    move-result-wide v6

    .line 280
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 283
    move-result-object v1

    .line 284
    cmp-long v8, v6, v4

    .line 286
    if-gez v8, :cond_e

    .line 288
    invoke-static {v6, v7}, Lnet/time4j/base/c;->k(J)J

    .line 291
    move-result-wide v6

    .line 292
    :cond_e
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 295
    move-result-object v6

    .line 296
    invoke-virtual {v2, v1, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 299
    goto :goto_a

    .line 300
    :cond_f
    invoke-static {v2, v3}, Lnet/time4j/p;->B(Ljava/util/Map;Z)Lnet/time4j/p;

    .line 303
    move-result-object v0

    .line 304
    return-object v0
.end method

.method public static Y(JLnet/time4j/z;)Lnet/time4j/p;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U::",
            "Lnet/time4j/z;",
            ">(JTU;)",
            "Lnet/time4j/p<",
            "TU;>;"
        }
    .end annotation

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    cmp-long v0, p0, v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    sget-object p0, Lnet/time4j/p;->g:Lnet/time4j/p;

    .line 9
    return-object p0

    .line 10
    :cond_0
    if-gez v0, :cond_1

    .line 12
    invoke-static {p0, p1}, Lnet/time4j/base/c;->k(J)J

    .line 15
    move-result-wide p0

    .line 16
    :cond_1
    instance-of v1, p2, Lnet/time4j/j;

    .line 18
    if-eqz v1, :cond_4

    .line 20
    invoke-interface {p2}, Lnet/time4j/z;->l()C

    .line 23
    move-result v1

    .line 24
    const/16 v2, 0x33

    .line 26
    if-eq v1, v2, :cond_3

    .line 28
    const/16 v2, 0x36

    .line 30
    if-eq v1, v2, :cond_2

    .line 32
    goto :goto_0

    .line 33
    :cond_2
    sget-object p2, Lnet/time4j/j;->NANOS:Lnet/time4j/j;

    .line 35
    const-wide/16 v1, 0x3e8

    .line 37
    invoke-static {p0, p1, v1, v2}, Lnet/time4j/base/c;->i(JJ)J

    .line 40
    move-result-wide p0

    .line 41
    goto :goto_0

    .line 42
    :cond_3
    sget-object p2, Lnet/time4j/j;->NANOS:Lnet/time4j/j;

    .line 44
    const-wide/32 v1, 0xf4240

    .line 47
    invoke-static {p0, p1, v1, v2}, Lnet/time4j/base/c;->i(JJ)J

    .line 50
    move-result-wide p0

    .line 51
    :cond_4
    :goto_0
    new-instance v1, Ljava/util/ArrayList;

    .line 53
    const/4 v2, 0x1

    .line 54
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 57
    invoke-static {p0, p1, p2}, Lnet/time4j/engine/n0$a;->c(JLjava/lang/Object;)Lnet/time4j/engine/n0$a;

    .line 60
    move-result-object p0

    .line 61
    invoke-virtual {v1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 64
    new-instance p0, Lnet/time4j/p;

    .line 66
    if-gez v0, :cond_5

    .line 68
    goto :goto_1

    .line 69
    :cond_5
    const/4 v2, 0x0

    .line 70
    :goto_1
    invoke-direct {p0, v1, v2}, Lnet/time4j/p;-><init>(Ljava/util/List;Z)V

    .line 73
    return-object p0
.end method

.method public static Z(III)Lnet/time4j/p;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(III)",
            "Lnet/time4j/p<",
            "Lnet/time4j/h;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    int-to-long v0, p0

    .line 2
    int-to-long v2, p1

    .line 3
    int-to-long v4, p2

    .line 4
    const/4 v6, 0x0

    .line 5
    invoke-static/range {v0 .. v6}, Lnet/time4j/p;->a0(JJJZ)Lnet/time4j/p;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method private static a0(JJJZ)Lnet/time4j/p;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJJZ)",
            "Lnet/time4j/p<",
            "Lnet/time4j/h;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 7
    const-wide/16 v1, 0x0

    .line 9
    cmp-long v3, p0, v1

    .line 11
    if-eqz v3, :cond_0

    .line 13
    sget-object v3, Lnet/time4j/h;->YEARS:Lnet/time4j/h;

    .line 15
    invoke-static {p0, p1, v3}, Lnet/time4j/engine/n0$a;->c(JLjava/lang/Object;)Lnet/time4j/engine/n0$a;

    .line 18
    move-result-object p0

    .line 19
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 22
    :cond_0
    cmp-long p0, p2, v1

    .line 24
    if-eqz p0, :cond_1

    .line 26
    sget-object p0, Lnet/time4j/h;->MONTHS:Lnet/time4j/h;

    .line 28
    invoke-static {p2, p3, p0}, Lnet/time4j/engine/n0$a;->c(JLjava/lang/Object;)Lnet/time4j/engine/n0$a;

    .line 31
    move-result-object p0

    .line 32
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 35
    :cond_1
    cmp-long p0, p4, v1

    .line 37
    if-eqz p0, :cond_2

    .line 39
    sget-object p0, Lnet/time4j/h;->DAYS:Lnet/time4j/h;

    .line 41
    invoke-static {p4, p5, p0}, Lnet/time4j/engine/n0$a;->c(JLjava/lang/Object;)Lnet/time4j/engine/n0$a;

    .line 44
    move-result-object p0

    .line 45
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 48
    :cond_2
    new-instance p0, Lnet/time4j/p;

    .line 50
    invoke-direct {p0, v0, p6}, Lnet/time4j/p;-><init>(Ljava/util/List;Z)V

    .line 53
    return-object p0
.end method

.method public static b0(III)Lnet/time4j/p;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(III)",
            "Lnet/time4j/p<",
            "Lnet/time4j/j;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    int-to-long v0, p0

    .line 2
    int-to-long v2, p1

    .line 3
    int-to-long v4, p2

    .line 4
    const-wide/16 v6, 0x0

    .line 6
    const/4 v8, 0x0

    .line 7
    invoke-static/range {v0 .. v8}, Lnet/time4j/p;->c0(JJJJZ)Lnet/time4j/p;

    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method private static c0(JJJJZ)Lnet/time4j/p;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJJJZ)",
            "Lnet/time4j/p<",
            "Lnet/time4j/j;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    const/4 v1, 0x4

    .line 4
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 7
    const-wide/16 v1, 0x0

    .line 9
    cmp-long v3, p0, v1

    .line 11
    if-eqz v3, :cond_0

    .line 13
    sget-object v3, Lnet/time4j/j;->HOURS:Lnet/time4j/j;

    .line 15
    invoke-static {p0, p1, v3}, Lnet/time4j/engine/n0$a;->c(JLjava/lang/Object;)Lnet/time4j/engine/n0$a;

    .line 18
    move-result-object p0

    .line 19
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 22
    :cond_0
    cmp-long p0, p2, v1

    .line 24
    if-eqz p0, :cond_1

    .line 26
    sget-object p0, Lnet/time4j/j;->MINUTES:Lnet/time4j/j;

    .line 28
    invoke-static {p2, p3, p0}, Lnet/time4j/engine/n0$a;->c(JLjava/lang/Object;)Lnet/time4j/engine/n0$a;

    .line 31
    move-result-object p0

    .line 32
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 35
    :cond_1
    cmp-long p0, p4, v1

    .line 37
    if-eqz p0, :cond_2

    .line 39
    sget-object p0, Lnet/time4j/j;->SECONDS:Lnet/time4j/j;

    .line 41
    invoke-static {p4, p5, p0}, Lnet/time4j/engine/n0$a;->c(JLjava/lang/Object;)Lnet/time4j/engine/n0$a;

    .line 44
    move-result-object p0

    .line 45
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 48
    :cond_2
    cmp-long p0, p6, v1

    .line 50
    if-eqz p0, :cond_3

    .line 52
    sget-object p0, Lnet/time4j/j;->NANOS:Lnet/time4j/j;

    .line 54
    invoke-static {p6, p7, p0}, Lnet/time4j/engine/n0$a;->c(JLjava/lang/Object;)Lnet/time4j/engine/n0$a;

    .line 57
    move-result-object p0

    .line 58
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 61
    :cond_3
    new-instance p0, Lnet/time4j/p;

    .line 63
    invoke-direct {p0, v0, p8}, Lnet/time4j/p;-><init>(Ljava/util/List;Z)V

    .line 66
    return-object p0
.end method

.method public static d0()Lnet/time4j/p$d;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/p$d;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Lnet/time4j/p$d;-><init>(Z)V

    .line 7
    return-object v0
.end method

.method public static e0()Lnet/time4j/p$d;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/p$d;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lnet/time4j/p$d;-><init>(Z)V

    .line 7
    return-object v0
.end method

.method public static f0()Lnet/time4j/p;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U::",
            "Lnet/time4j/z;",
            ">()",
            "Lnet/time4j/p<",
            "TU;>;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/p;->g:Lnet/time4j/p;

    .line 3
    return-object v0
.end method

.method private static g0(Ljava/lang/String;IIILjava/util/List;)Z
    .locals 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U::",
            "Lnet/time4j/engine/w;",
            ">(",
            "Ljava/lang/String;",
            "III",
            "Ljava/util/List<",
            "Lnet/time4j/engine/n0$a<",
            "TU;>;>;)Z"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v4, p0

    .line 3
    move/from16 v0, p1

    .line 5
    move/from16 v7, p2

    .line 7
    move/from16 v8, p3

    .line 9
    add-int/lit8 v1, v7, -0x1

    .line 11
    invoke-virtual {v4, v1}, Ljava/lang/String;->charAt(I)C

    .line 14
    move-result v1

    .line 15
    const/4 v9, 0x2

    .line 16
    const/16 v10, 0x39

    .line 18
    const/4 v12, 0x1

    .line 19
    const/16 v13, 0x30

    .line 21
    if-lt v1, v13, :cond_1

    .line 23
    if-gt v1, v10, :cond_1

    .line 25
    if-eq v8, v9, :cond_1

    .line 27
    if-nez v8, :cond_0

    .line 29
    move v11, v12

    .line 30
    :goto_0
    move-object/from16 v6, p4

    .line 32
    goto :goto_1

    .line 33
    :cond_0
    const/4 v11, 0x0

    .line 34
    goto :goto_0

    .line 35
    :goto_1
    invoke-static {v4, v0, v7, v11, v6}, Lnet/time4j/p;->h0(Ljava/lang/String;IIZLjava/util/List;)V

    .line 38
    return v12

    .line 39
    :cond_1
    move-object/from16 v6, p4

    .line 41
    if-eq v0, v7, :cond_12

    .line 43
    const/4 v14, 0x0

    .line 44
    move v5, v0

    .line 45
    move v15, v5

    .line 46
    move-object v1, v14

    .line 47
    move-object v2, v1

    .line 48
    const/4 v0, 0x0

    .line 49
    const/16 v16, 0x0

    .line 51
    :goto_2
    if-ge v5, v7, :cond_10

    .line 53
    invoke-virtual {v4, v5}, Ljava/lang/String;->charAt(I)C

    .line 56
    move-result v3

    .line 57
    if-lt v3, v13, :cond_3

    .line 59
    if-gt v3, v10, :cond_3

    .line 61
    if-nez v1, :cond_2

    .line 63
    new-instance v1, Ljava/lang/StringBuilder;

    .line 65
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 68
    move v15, v5

    .line 69
    const/4 v0, 0x0

    .line 70
    :cond_2
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 73
    const/16 v17, 0x0

    .line 75
    goto/16 :goto_a

    .line 77
    :cond_3
    const/16 v10, 0x2c

    .line 79
    const/16 v17, 0x0

    .line 81
    const-string v11, "Decimal separator misplaced: "

    .line 83
    if-eq v3, v10, :cond_4

    .line 85
    const/16 v10, 0x2e

    .line 87
    if-ne v3, v10, :cond_5

    .line 89
    :cond_4
    move-object v0, v1

    .line 90
    move-object v1, v2

    .line 91
    goto/16 :goto_9

    .line 93
    :cond_5
    if-nez v0, :cond_e

    .line 95
    if-eqz v16, :cond_a

    .line 97
    const/16 v0, 0x53

    .line 99
    if-ne v3, v0, :cond_9

    .line 101
    if-eqz v1, :cond_8

    .line 103
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->length()I

    .line 106
    move-result v0

    .line 107
    const/16 v3, 0x9

    .line 109
    if-le v0, v3, :cond_6

    .line 111
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->length()I

    .line 114
    move-result v0

    .line 115
    invoke-virtual {v1, v3, v0}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    .line 118
    :cond_6
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->length()I

    .line 121
    move-result v0

    .line 122
    :goto_3
    if-ge v0, v3, :cond_7

    .line 124
    invoke-virtual {v1, v13}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 127
    add-int/lit8 v0, v0, 0x1

    .line 129
    goto :goto_3

    .line 130
    :cond_7
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 133
    move-result-object v0

    .line 134
    invoke-static {v4, v0, v15}, Lnet/time4j/p;->i0(Ljava/lang/String;Ljava/lang/String;I)J

    .line 137
    move-result-wide v0

    .line 138
    move-wide/from16 v18, v0

    .line 140
    move-object v1, v2

    .line 141
    move-wide/from16 v2, v18

    .line 143
    sget-object v0, Lnet/time4j/j;->NANOS:Lnet/time4j/j;

    .line 145
    invoke-static/range {v0 .. v6}, Lnet/time4j/p;->o(Lnet/time4j/engine/w;Lnet/time4j/engine/w;JLjava/lang/String;ILjava/util/List;)Lnet/time4j/engine/w;

    .line 148
    :goto_4
    move-object v2, v0

    .line 149
    move v0, v12

    .line 150
    :goto_5
    move-object v1, v14

    .line 151
    goto/16 :goto_a

    .line 153
    :cond_8
    new-instance v0, Ljava/text/ParseException;

    .line 155
    invoke-virtual {v11, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 158
    move-result-object v1

    .line 159
    sub-int/2addr v5, v12

    .line 160
    invoke-direct {v0, v1, v5}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 163
    throw v0

    .line 164
    :cond_9
    new-instance v0, Ljava/text/ParseException;

    .line 166
    const-string v1, "Second symbol expected: "

    .line 168
    invoke-virtual {v1, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 171
    move-result-object v1

    .line 172
    invoke-direct {v0, v1, v5}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 175
    throw v0

    .line 176
    :cond_a
    move-object v0, v1

    .line 177
    move-object v1, v2

    .line 178
    if-nez v0, :cond_b

    .line 180
    invoke-static {v3}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 183
    move-result-object v0

    .line 184
    goto :goto_6

    .line 185
    :cond_b
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 188
    move-result-object v0

    .line 189
    :goto_6
    invoke-static {v4, v0, v15}, Lnet/time4j/p;->i0(Ljava/lang/String;Ljava/lang/String;I)J

    .line 192
    move-result-wide v10

    .line 193
    if-ne v8, v12, :cond_c

    .line 195
    invoke-static {v3, v4, v5}, Lnet/time4j/p;->o0(CLjava/lang/String;I)Lnet/time4j/j;

    .line 198
    move-result-object v0

    .line 199
    :goto_7
    move-object/from16 v6, p4

    .line 201
    move-wide v2, v10

    .line 202
    goto :goto_8

    .line 203
    :cond_c
    if-ne v8, v9, :cond_d

    .line 205
    invoke-static {v3, v4, v5}, Lnet/time4j/p;->q0(CLjava/lang/String;I)Lnet/time4j/x;

    .line 208
    move-result-object v0

    .line 209
    goto :goto_7

    .line 210
    :cond_d
    invoke-static {v3, v4, v5}, Lnet/time4j/p;->l0(CLjava/lang/String;I)Lnet/time4j/h;

    .line 213
    move-result-object v0

    .line 214
    goto :goto_7

    .line 215
    :goto_8
    invoke-static/range {v0 .. v6}, Lnet/time4j/p;->o(Lnet/time4j/engine/w;Lnet/time4j/engine/w;JLjava/lang/String;ILjava/util/List;)Lnet/time4j/engine/w;

    .line 218
    goto :goto_4

    .line 219
    :cond_e
    new-instance v0, Ljava/text/ParseException;

    .line 221
    new-instance v1, Ljava/lang/StringBuilder;

    .line 223
    const-string v2, "Unexpected char \'"

    .line 225
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 228
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 231
    const-string v2, "\' found: "

    .line 233
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 236
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 239
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 242
    move-result-object v1

    .line 243
    invoke-direct {v0, v1, v5}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 246
    throw v0

    .line 247
    :goto_9
    if-eqz v0, :cond_f

    .line 249
    if-ne v8, v12, :cond_f

    .line 251
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 254
    move-result-object v0

    .line 255
    invoke-static {v4, v0, v15}, Lnet/time4j/p;->i0(Ljava/lang/String;Ljava/lang/String;I)J

    .line 258
    move-result-wide v2

    .line 259
    sget-object v0, Lnet/time4j/j;->SECONDS:Lnet/time4j/j;

    .line 261
    move-object/from16 v6, p4

    .line 263
    invoke-static/range {v0 .. v6}, Lnet/time4j/p;->o(Lnet/time4j/engine/w;Lnet/time4j/engine/w;JLjava/lang/String;ILjava/util/List;)Lnet/time4j/engine/w;

    .line 266
    move-object v2, v0

    .line 267
    move v0, v12

    .line 268
    move/from16 v16, v0

    .line 270
    goto :goto_5

    .line 271
    :goto_a
    add-int/lit8 v5, v5, 0x1

    .line 273
    move-object/from16 v6, p4

    .line 275
    const/16 v10, 0x39

    .line 277
    goto/16 :goto_2

    .line 279
    :cond_f
    new-instance v0, Ljava/text/ParseException;

    .line 281
    invoke-virtual {v11, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 284
    move-result-object v1

    .line 285
    invoke-direct {v0, v1, v5}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 288
    throw v0

    .line 289
    :cond_10
    const/16 v17, 0x0

    .line 291
    if-eqz v0, :cond_11

    .line 293
    return v17

    .line 294
    :cond_11
    new-instance v0, Ljava/text/ParseException;

    .line 296
    const-string v1, "Unit symbol expected: "

    .line 298
    invoke-virtual {v1, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 301
    move-result-object v1

    .line 302
    invoke-direct {v0, v1, v7}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 305
    throw v0

    .line 306
    :cond_12
    new-instance v1, Ljava/text/ParseException;

    .line 308
    invoke-direct {v1, v4, v0}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 311
    throw v1
.end method

.method private static h0(Ljava/lang/String;IIZLjava/util/List;)V
    .locals 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U::",
            "Lnet/time4j/engine/w;",
            ">(",
            "Ljava/lang/String;",
            "IIZ",
            "Ljava/util/List<",
            "Lnet/time4j/engine/n0$a<",
            "TU;>;>;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v1, p1

    .line 5
    move/from16 v2, p2

    .line 7
    move-object/from16 v3, p4

    .line 9
    const/4 v4, 0x2

    .line 10
    const/4 v5, 0x1

    .line 11
    const-wide/16 v6, 0x0

    .line 13
    const/4 v8, 0x0

    .line 14
    if-eqz p3, :cond_9

    .line 16
    add-int/lit8 v9, v1, 0x4

    .line 18
    if-ge v9, v2, :cond_0

    .line 20
    invoke-virtual {v0, v9}, Ljava/lang/String;->charAt(I)C

    .line 23
    move-result v10

    .line 24
    const/16 v11, 0x2d

    .line 26
    if-ne v10, v11, :cond_0

    .line 28
    move v10, v5

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move v10, v8

    .line 31
    :goto_0
    if-eqz v10, :cond_2

    .line 33
    add-int/lit8 v11, v1, 0x8

    .line 35
    if-ne v11, v2, :cond_1

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    move v5, v8

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    add-int/lit8 v11, v1, 0x7

    .line 42
    if-ne v11, v2, :cond_1

    .line 44
    :goto_1
    invoke-static {v10, v5}, Lnet/time4j/p;->G(ZZ)Lnet/time4j/p$e;

    .line 47
    move-result-object v2

    .line 48
    invoke-virtual {v2, v0, v1}, Lnet/time4j/format/y;->o(Ljava/lang/CharSequence;I)Lnet/time4j/engine/n0;

    .line 51
    move-result-object v2

    .line 52
    check-cast v2, Lnet/time4j/p;

    .line 54
    sget-object v11, Lnet/time4j/h;->YEARS:Lnet/time4j/h;

    .line 56
    invoke-virtual {v2, v11}, Lnet/time4j/p;->K(Lnet/time4j/z;)J

    .line 59
    move-result-wide v12

    .line 60
    if-eqz v5, :cond_3

    .line 62
    sget-object v0, Lnet/time4j/h;->DAYS:Lnet/time4j/h;

    .line 64
    invoke-virtual {v2, v0}, Lnet/time4j/p;->K(Lnet/time4j/z;)J

    .line 67
    move-result-wide v0

    .line 68
    move-wide v14, v6

    .line 69
    goto :goto_3

    .line 70
    :cond_3
    sget-object v5, Lnet/time4j/h;->MONTHS:Lnet/time4j/h;

    .line 72
    invoke-virtual {v2, v5}, Lnet/time4j/p;->K(Lnet/time4j/z;)J

    .line 75
    move-result-wide v14

    .line 76
    sget-object v5, Lnet/time4j/h;->DAYS:Lnet/time4j/h;

    .line 78
    invoke-virtual {v2, v5}, Lnet/time4j/p;->K(Lnet/time4j/z;)J

    .line 81
    move-result-wide v16

    .line 82
    const-wide/16 v18, 0xc

    .line 84
    cmp-long v2, v14, v18

    .line 86
    if-gtz v2, :cond_8

    .line 88
    const-wide/16 v18, 0x1e

    .line 90
    cmp-long v2, v16, v18

    .line 92
    if-lez v2, :cond_5

    .line 94
    new-instance v2, Ljava/text/ParseException;

    .line 96
    const-string v3, "ISO-8601 prohibits days-part > 30: "

    .line 98
    invoke-virtual {v3, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 101
    move-result-object v0

    .line 102
    add-int/lit8 v1, v1, 0x6

    .line 104
    if-eqz v10, :cond_4

    .line 106
    goto :goto_2

    .line 107
    :cond_4
    move v4, v8

    .line 108
    :goto_2
    add-int/2addr v1, v4

    .line 109
    invoke-direct {v2, v0, v1}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 112
    throw v2

    .line 113
    :cond_5
    move-wide/from16 v0, v16

    .line 115
    :goto_3
    cmp-long v2, v12, v6

    .line 117
    if-lez v2, :cond_6

    .line 119
    invoke-static {v12, v13, v11}, Lnet/time4j/engine/n0$a;->c(JLjava/lang/Object;)Lnet/time4j/engine/n0$a;

    .line 122
    move-result-object v2

    .line 123
    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 126
    :cond_6
    cmp-long v2, v14, v6

    .line 128
    if-lez v2, :cond_7

    .line 130
    sget-object v2, Lnet/time4j/h;->MONTHS:Lnet/time4j/h;

    .line 132
    invoke-static {v14, v15, v2}, Lnet/time4j/engine/n0$a;->c(JLjava/lang/Object;)Lnet/time4j/engine/n0$a;

    .line 135
    move-result-object v2

    .line 136
    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 139
    :cond_7
    cmp-long v2, v0, v6

    .line 141
    if-lez v2, :cond_12

    .line 143
    sget-object v2, Lnet/time4j/h;->DAYS:Lnet/time4j/h;

    .line 145
    invoke-static {v0, v1, v2}, Lnet/time4j/engine/n0$a;->c(JLjava/lang/Object;)Lnet/time4j/engine/n0$a;

    .line 148
    move-result-object v0

    .line 149
    invoke-interface {v3, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 152
    return-void

    .line 153
    :cond_8
    new-instance v1, Ljava/text/ParseException;

    .line 155
    const-string v2, "ISO-8601 prohibits months-part > 12: "

    .line 157
    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 160
    move-result-object v0

    .line 161
    add-int/2addr v9, v10

    .line 162
    invoke-direct {v1, v0, v9}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 165
    throw v1

    .line 166
    :cond_9
    add-int/lit8 v9, v1, 0x2

    .line 168
    if-ge v9, v2, :cond_a

    .line 170
    invoke-virtual {v0, v9}, Ljava/lang/String;->charAt(I)C

    .line 173
    move-result v2

    .line 174
    const/16 v10, 0x3a

    .line 176
    if-ne v2, v10, :cond_a

    .line 178
    goto :goto_4

    .line 179
    :cond_a
    move v5, v8

    .line 180
    :goto_4
    invoke-static {v5}, Lnet/time4j/p;->H(Z)Lnet/time4j/p$e;

    .line 183
    move-result-object v2

    .line 184
    invoke-virtual {v2, v0, v1}, Lnet/time4j/format/y;->o(Ljava/lang/CharSequence;I)Lnet/time4j/engine/n0;

    .line 187
    move-result-object v2

    .line 188
    check-cast v2, Lnet/time4j/p;

    .line 190
    sget-object v10, Lnet/time4j/j;->HOURS:Lnet/time4j/j;

    .line 192
    invoke-virtual {v2, v10}, Lnet/time4j/p;->K(Lnet/time4j/z;)J

    .line 195
    move-result-wide v11

    .line 196
    cmp-long v13, v11, v6

    .line 198
    if-lez v13, :cond_c

    .line 200
    const-wide/16 v13, 0x18

    .line 202
    cmp-long v13, v11, v13

    .line 204
    if-gtz v13, :cond_b

    .line 206
    invoke-static {v11, v12, v10}, Lnet/time4j/engine/n0$a;->c(JLjava/lang/Object;)Lnet/time4j/engine/n0$a;

    .line 209
    move-result-object v10

    .line 210
    invoke-interface {v3, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 213
    goto :goto_5

    .line 214
    :cond_b
    new-instance v2, Ljava/text/ParseException;

    .line 216
    const-string v3, "ISO-8601 prohibits hours-part > 24: "

    .line 218
    invoke-virtual {v3, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 221
    move-result-object v0

    .line 222
    invoke-direct {v2, v0, v1}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 225
    throw v2

    .line 226
    :cond_c
    :goto_5
    sget-object v10, Lnet/time4j/j;->MINUTES:Lnet/time4j/j;

    .line 228
    invoke-virtual {v2, v10}, Lnet/time4j/p;->K(Lnet/time4j/z;)J

    .line 231
    move-result-wide v11

    .line 232
    cmp-long v13, v11, v6

    .line 234
    const-wide/16 v14, 0x3c

    .line 236
    if-lez v13, :cond_e

    .line 238
    cmp-long v13, v11, v14

    .line 240
    if-gtz v13, :cond_d

    .line 242
    invoke-static {v11, v12, v10}, Lnet/time4j/engine/n0$a;->c(JLjava/lang/Object;)Lnet/time4j/engine/n0$a;

    .line 245
    move-result-object v9

    .line 246
    invoke-interface {v3, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 249
    goto :goto_6

    .line 250
    :cond_d
    new-instance v1, Ljava/text/ParseException;

    .line 252
    const-string v2, "ISO-8601 prohibits minutes-part > 60: "

    .line 254
    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 257
    move-result-object v0

    .line 258
    add-int/2addr v9, v5

    .line 259
    invoke-direct {v1, v0, v9}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 262
    throw v1

    .line 263
    :cond_e
    :goto_6
    sget-object v9, Lnet/time4j/j;->SECONDS:Lnet/time4j/j;

    .line 265
    invoke-virtual {v2, v9}, Lnet/time4j/p;->K(Lnet/time4j/z;)J

    .line 268
    move-result-wide v10

    .line 269
    cmp-long v12, v10, v6

    .line 271
    if-lez v12, :cond_11

    .line 273
    cmp-long v12, v10, v14

    .line 275
    if-lez v12, :cond_10

    .line 277
    new-instance v2, Ljava/text/ParseException;

    .line 279
    const-string v3, "ISO-8601 prohibits seconds-part > 60: "

    .line 281
    invoke-virtual {v3, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 284
    move-result-object v0

    .line 285
    add-int/lit8 v1, v1, 0x4

    .line 287
    if-eqz v5, :cond_f

    .line 289
    goto :goto_7

    .line 290
    :cond_f
    move v4, v8

    .line 291
    :goto_7
    add-int/2addr v1, v4

    .line 292
    invoke-direct {v2, v0, v1}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 295
    throw v2

    .line 296
    :cond_10
    invoke-static {v10, v11, v9}, Lnet/time4j/engine/n0$a;->c(JLjava/lang/Object;)Lnet/time4j/engine/n0$a;

    .line 299
    move-result-object v0

    .line 300
    invoke-interface {v3, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 303
    :cond_11
    sget-object v0, Lnet/time4j/j;->NANOS:Lnet/time4j/j;

    .line 305
    invoke-virtual {v2, v0}, Lnet/time4j/p;->K(Lnet/time4j/z;)J

    .line 308
    move-result-wide v1

    .line 309
    cmp-long v4, v1, v6

    .line 311
    if-lez v4, :cond_12

    .line 313
    invoke-static {v1, v2, v0}, Lnet/time4j/engine/n0$a;->c(JLjava/lang/Object;)Lnet/time4j/engine/n0$a;

    .line 316
    move-result-object v0

    .line 317
    invoke-interface {v3, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 320
    :cond_12
    return-void
.end method

.method private static i0(Ljava/lang/String;Ljava/lang/String;I)J
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    invoke-static {p1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 4
    move-result-wide p0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    return-wide p0

    .line 6
    :catch_0
    move-exception p1

    .line 7
    new-instance v0, Ljava/text/ParseException;

    .line 9
    invoke-direct {v0, p0, p2}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 12
    invoke-virtual {v0, p1}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 15
    throw v0
.end method

.method public static j0(Ljava/lang/String;)Lnet/time4j/p;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lnet/time4j/p<",
            "Lnet/time4j/h;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .prologue
    .line 1
    const-class v0, Lnet/time4j/h;

    .line 3
    invoke-static {p0, v0}, Lnet/time4j/p;->n0(Ljava/lang/String;Ljava/lang/Class;)Lnet/time4j/p;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static k0(Ljava/lang/String;)Lnet/time4j/p;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lnet/time4j/p<",
            "Lnet/time4j/j;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .prologue
    .line 1
    const-class v0, Lnet/time4j/j;

    .line 3
    invoke-static {p0, v0}, Lnet/time4j/p;->n0(Ljava/lang/String;Ljava/lang/Class;)Lnet/time4j/p;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private static l0(CLjava/lang/String;I)Lnet/time4j/h;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x49

    .line 3
    if-eq p0, v0, :cond_4

    .line 5
    const/16 v0, 0x4d

    .line 7
    if-eq p0, v0, :cond_3

    .line 9
    const/16 v0, 0x51

    .line 11
    if-eq p0, v0, :cond_2

    .line 13
    const/16 v0, 0x57

    .line 15
    if-eq p0, v0, :cond_1

    .line 17
    const/16 v0, 0x59

    .line 19
    if-eq p0, v0, :cond_0

    .line 21
    packed-switch p0, :pswitch_data_0

    .line 24
    new-instance v0, Ljava/text/ParseException;

    .line 26
    new-instance v1, Ljava/lang/StringBuilder;

    .line 28
    const-string v2, "Symbol \'"

    .line 30
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 33
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 36
    const-string p0, "\' not supported: "

    .line 38
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    move-result-object p0

    .line 48
    invoke-direct {v0, p0, p2}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 51
    throw v0

    .line 52
    :pswitch_0
    sget-object p0, Lnet/time4j/h;->DECADES:Lnet/time4j/h;

    .line 54
    return-object p0

    .line 55
    :pswitch_1
    sget-object p0, Lnet/time4j/h;->DAYS:Lnet/time4j/h;

    .line 57
    return-object p0

    .line 58
    :pswitch_2
    sget-object p0, Lnet/time4j/h;->CENTURIES:Lnet/time4j/h;

    .line 60
    return-object p0

    .line 61
    :cond_0
    sget-object p0, Lnet/time4j/h;->YEARS:Lnet/time4j/h;

    .line 63
    return-object p0

    .line 64
    :cond_1
    sget-object p0, Lnet/time4j/h;->WEEKS:Lnet/time4j/h;

    .line 66
    return-object p0

    .line 67
    :cond_2
    sget-object p0, Lnet/time4j/h;->QUARTERS:Lnet/time4j/h;

    .line 69
    return-object p0

    .line 70
    :cond_3
    sget-object p0, Lnet/time4j/h;->MONTHS:Lnet/time4j/h;

    .line 72
    return-object p0

    .line 73
    :cond_4
    sget-object p0, Lnet/time4j/h;->MILLENNIA:Lnet/time4j/h;

    .line 75
    return-object p0

    .line 21
    nop

    :pswitch_data_0
    .packed-switch 0x43
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method static synthetic m(Lnet/time4j/p;)J
    .locals 2

    .prologue
    .line 1
    invoke-static {p0}, Lnet/time4j/p;->V(Lnet/time4j/p;)J

    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public static m0(Ljava/lang/String;)Lnet/time4j/p;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lnet/time4j/p<",
            "Lnet/time4j/z;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .prologue
    .line 1
    const-class v0, Lnet/time4j/z;

    .line 3
    invoke-static {p0, v0}, Lnet/time4j/p;->n0(Ljava/lang/String;Ljava/lang/Class;)Lnet/time4j/p;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method static synthetic n(Ljava/util/Map;Z)Lnet/time4j/p;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Lnet/time4j/p;->B(Ljava/util/Map;Z)Lnet/time4j/p;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static n0(Ljava/lang/String;Ljava/lang/Class;)Lnet/time4j/p;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U::",
            "Lnet/time4j/z;",
            ">(",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "TU;>;)",
            "Lnet/time4j/p<",
            "TU;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "Unexpected time component found: "

    .line 3
    const-string v1, "Unexpected date component found: "

    .line 5
    const-string v2, "Format symbol \'T\' expected: "

    .line 7
    const-string v3, "Format symbol \'P\' expected: "

    .line 9
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 12
    move-result v4

    .line 13
    const/4 v5, 0x0

    .line 14
    if-eqz v4, :cond_d

    .line 16
    invoke-virtual {p0, v5}, Ljava/lang/String;->charAt(I)C

    .line 19
    move-result v4

    .line 20
    const/16 v6, 0x2d

    .line 22
    const/4 v7, 0x1

    .line 23
    if-ne v4, v6, :cond_0

    .line 25
    move v4, v7

    .line 26
    :goto_0
    move v6, v4

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    move v4, v5

    .line 29
    goto :goto_0

    .line 30
    :goto_1
    :try_start_0
    invoke-virtual {p0, v4}, Ljava/lang/String;->charAt(I)C

    .line 33
    move-result v8

    .line 34
    const/16 v9, 0x50

    .line 36
    if-ne v8, v9, :cond_c

    .line 38
    add-int/lit8 v4, v4, 0x1

    .line 40
    new-instance v3, Ljava/util/ArrayList;

    .line 42
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 45
    const/16 v8, 0x54

    .line 47
    invoke-virtual {p0, v8, v4}, Ljava/lang/String;->indexOf(II)I

    .line 50
    move-result v8
    :try_end_0
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    .line 51
    const/4 v9, -0x1

    .line 52
    if-ne v8, v9, :cond_1

    .line 54
    move v10, v7

    .line 55
    goto :goto_2

    .line 56
    :cond_1
    move v10, v5

    .line 57
    :goto_2
    const-class v11, Lnet/time4j/h;

    .line 59
    if-ne p1, v11, :cond_2

    .line 61
    move v12, v5

    .line 62
    goto :goto_3

    .line 63
    :cond_2
    :try_start_1
    const-class v12, Lnet/time4j/j;

    .line 65
    if-ne p1, v12, :cond_3

    .line 67
    move v12, v7

    .line 68
    goto :goto_3

    .line 69
    :cond_3
    const-class v12, Lnet/time4j/x;

    .line 71
    if-ne p1, v12, :cond_4

    .line 73
    const/4 v12, 0x2

    .line 74
    goto :goto_3

    .line 75
    :cond_4
    move v12, v9

    .line 76
    :goto_3
    if-eqz v10, :cond_7

    .line 78
    if-eq v12, v7, :cond_6

    .line 80
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 83
    move-result p1

    .line 84
    if-ne v12, v9, :cond_5

    .line 86
    goto :goto_4

    .line 87
    :cond_5
    move v5, v12

    .line 88
    :goto_4
    invoke-static {p0, v4, p1, v5, v3}, Lnet/time4j/p;->g0(Ljava/lang/String;IIILjava/util/List;)Z

    .line 91
    goto :goto_6

    .line 92
    :catch_0
    move-exception p1

    .line 93
    goto :goto_7

    .line 94
    :cond_6
    new-instance p1, Ljava/text/ParseException;

    .line 96
    invoke-virtual {v2, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 99
    move-result-object v0

    .line 100
    invoke-direct {p1, v0, v4}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 103
    throw p1

    .line 104
    :cond_7
    if-le v8, v4, :cond_9

    .line 106
    if-eq v12, v7, :cond_8

    .line 108
    invoke-virtual {p0, v5, v8}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 111
    move-result-object v1

    .line 112
    invoke-static {v1, v4, v8, v5, v3}, Lnet/time4j/p;->g0(Ljava/lang/String;IIILjava/util/List;)Z

    .line 115
    move-result v1

    .line 116
    goto :goto_5

    .line 117
    :cond_8
    new-instance p1, Ljava/text/ParseException;

    .line 119
    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 122
    move-result-object v0

    .line 123
    invoke-direct {p1, v0, v4}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 126
    throw p1

    .line 127
    :cond_9
    move v1, v5

    .line 128
    :goto_5
    if-eq p1, v11, :cond_b

    .line 130
    if-eqz v1, :cond_a

    .line 132
    add-int/2addr v8, v7

    .line 133
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 136
    move-result p1

    .line 137
    invoke-static {p0, v8, p1, v5, v3}, Lnet/time4j/p;->h0(Ljava/lang/String;IIZLjava/util/List;)V

    .line 140
    goto :goto_6

    .line 141
    :cond_a
    add-int/2addr v8, v7

    .line 142
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 145
    move-result p1

    .line 146
    invoke-static {p0, v8, p1, v7, v3}, Lnet/time4j/p;->g0(Ljava/lang/String;IIILjava/util/List;)Z

    .line 149
    :goto_6
    new-instance p1, Lnet/time4j/p;

    .line 151
    invoke-direct {p1, v3, v6}, Lnet/time4j/p;-><init>(Ljava/util/List;Z)V

    .line 154
    return-object p1

    .line 155
    :cond_b
    new-instance p1, Ljava/text/ParseException;

    .line 157
    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 160
    move-result-object v0

    .line 161
    invoke-direct {p1, v0, v8}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 164
    throw p1

    .line 165
    :cond_c
    new-instance p1, Ljava/text/ParseException;

    .line 167
    invoke-virtual {v3, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 170
    move-result-object v0

    .line 171
    invoke-direct {p1, v0, v4}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 174
    throw p1
    :try_end_1
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_1 .. :try_end_1} :catch_0

    .line 175
    :goto_7
    new-instance v0, Ljava/text/ParseException;

    .line 177
    const-string v1, "Unexpected termination of period string: "

    .line 179
    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 182
    move-result-object p0

    .line 183
    invoke-direct {v0, p0, v4}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 186
    invoke-virtual {v0, p1}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 189
    throw v0

    .line 190
    :cond_d
    new-instance p0, Ljava/text/ParseException;

    .line 192
    const-string p1, "Empty period string."

    .line 194
    invoke-direct {p0, p1, v5}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 197
    throw p0
.end method

.method private static o(Lnet/time4j/engine/w;Lnet/time4j/engine/w;JLjava/lang/String;ILjava/util/List;)Lnet/time4j/engine/w;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U::",
            "Lnet/time4j/engine/w;",
            ">(",
            "Lnet/time4j/engine/w;",
            "Lnet/time4j/engine/w;",
            "J",
            "Ljava/lang/String;",
            "I",
            "Ljava/util/List<",
            "Lnet/time4j/engine/n0$a<",
            "TU;>;>;)",
            "Lnet/time4j/engine/w;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .prologue
    .line 1
    if-eqz p1, :cond_2

    .line 3
    invoke-interface {p0}, Lnet/time4j/engine/w;->getLength()D

    .line 6
    move-result-wide v0

    .line 7
    invoke-interface {p1}, Lnet/time4j/engine/w;->getLength()D

    .line 10
    move-result-wide v2

    .line 11
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Double;->compare(DD)I

    .line 14
    move-result v0

    .line 15
    if-gez v0, :cond_0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-interface {p0}, Lnet/time4j/engine/w;->getLength()D

    .line 21
    move-result-wide p2

    .line 22
    invoke-interface {p1}, Lnet/time4j/engine/w;->getLength()D

    .line 25
    move-result-wide p0

    .line 26
    invoke-static {p2, p3, p0, p1}, Ljava/lang/Double;->compare(DD)I

    .line 29
    move-result p0

    .line 30
    if-nez p0, :cond_1

    .line 32
    new-instance p0, Ljava/text/ParseException;

    .line 34
    const-string p1, "Duplicate unit items: "

    .line 36
    invoke-static {p1, p4}, Landroidx/camera/camera2/internal/q2;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 39
    move-result-object p1

    .line 40
    invoke-direct {p0, p1, p5}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 43
    throw p0

    .line 44
    :cond_1
    new-instance p0, Ljava/text/ParseException;

    .line 46
    const-string p1, "Wrong order of unit items: "

    .line 48
    invoke-static {p1, p4}, Landroidx/camera/camera2/internal/q2;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 51
    move-result-object p1

    .line 52
    invoke-direct {p0, p1, p5}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 55
    throw p0

    .line 56
    :cond_2
    :goto_0
    const-wide/16 p4, 0x0

    .line 58
    cmp-long p1, p2, p4

    .line 60
    if-eqz p1, :cond_3

    .line 62
    invoke-static {p2, p3, p0}, Lnet/time4j/engine/n0$a;->c(JLjava/lang/Object;)Lnet/time4j/engine/n0$a;

    .line 65
    move-result-object p1

    .line 66
    invoke-interface {p6, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 69
    :cond_3
    return-object p0
.end method

.method private static o0(CLjava/lang/String;I)Lnet/time4j/j;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x48

    .line 3
    if-eq p0, v0, :cond_2

    .line 5
    const/16 v0, 0x4d

    .line 7
    if-eq p0, v0, :cond_1

    .line 9
    const/16 v0, 0x53

    .line 11
    if-ne p0, v0, :cond_0

    .line 13
    sget-object p0, Lnet/time4j/j;->SECONDS:Lnet/time4j/j;

    .line 15
    return-object p0

    .line 16
    :cond_0
    new-instance v0, Ljava/text/ParseException;

    .line 18
    new-instance v1, Ljava/lang/StringBuilder;

    .line 20
    const-string v2, "Symbol \'"

    .line 22
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 25
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 28
    const-string p0, "\' not supported: "

    .line 30
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    move-result-object p0

    .line 40
    invoke-direct {v0, p0, p2}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 43
    throw v0

    .line 44
    :cond_1
    sget-object p0, Lnet/time4j/j;->MINUTES:Lnet/time4j/j;

    .line 46
    return-object p0

    .line 47
    :cond_2
    sget-object p0, Lnet/time4j/j;->HOURS:Lnet/time4j/j;

    .line 49
    return-object p0
.end method

.method public static p(I)Lnet/time4j/engine/f0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lnet/time4j/engine/f0<",
            "Lnet/time4j/z;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/p$c;

    .line 3
    sget-object v1, Lnet/time4j/j;->HOURS:Lnet/time4j/j;

    .line 5
    invoke-direct {v0, p0, v1}, Lnet/time4j/p$c;-><init>(ILnet/time4j/j;)V

    .line 8
    return-object v0
.end method

.method public static p0(Ljava/lang/String;)Lnet/time4j/p;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lnet/time4j/p<",
            "Lnet/time4j/x;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .prologue
    .line 1
    const-class v0, Lnet/time4j/x;

    .line 3
    invoke-static {p0, v0}, Lnet/time4j/p;->n0(Ljava/lang/String;Ljava/lang/Class;)Lnet/time4j/p;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static q()Lnet/time4j/engine/f0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lnet/time4j/engine/f0<",
            "Lnet/time4j/z;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/p$c;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lnet/time4j/p$c;-><init>(Z)V

    .line 7
    return-object v0
.end method

.method private static q0(CLjava/lang/String;I)Lnet/time4j/x;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x44

    .line 3
    if-eq p0, v0, :cond_2

    .line 5
    const/16 v0, 0x57

    .line 7
    if-eq p0, v0, :cond_1

    .line 9
    const/16 v0, 0x59

    .line 11
    if-ne p0, v0, :cond_0

    .line 13
    invoke-static {}, Lnet/time4j/h;->f()Lnet/time4j/x;

    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_0
    new-instance v0, Ljava/text/ParseException;

    .line 20
    new-instance v1, Ljava/lang/StringBuilder;

    .line 22
    const-string v2, "Symbol \'"

    .line 24
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 27
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 30
    const-string p0, "\' not supported: "

    .line 32
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    move-result-object p0

    .line 42
    invoke-direct {v0, p0, p2}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 45
    throw v0

    .line 46
    :cond_1
    sget-object p0, Lnet/time4j/h;->WEEKS:Lnet/time4j/h;

    .line 48
    return-object p0

    .line 49
    :cond_2
    sget-object p0, Lnet/time4j/h;->DAYS:Lnet/time4j/h;

    .line 51
    return-object p0
.end method

.method public static r()Lnet/time4j/engine/f0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lnet/time4j/engine/f0<",
            "Lnet/time4j/z;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/p$c;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Lnet/time4j/p$c;-><init>(Z)V

    .line 7
    return-object v0
.end method

.method private readObject(Ljava/io/ObjectInputStream;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance p1, Ljava/io/InvalidObjectException;

    .line 3
    const-string v0, "Serialization proxy required."

    .line 5
    invoke-direct {p1, v0}, Ljava/io/InvalidObjectException;-><init>(Ljava/lang/String;)V

    .line 8
    throw p1
.end method

.method public static s(I)Lnet/time4j/engine/f0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lnet/time4j/engine/f0<",
            "Lnet/time4j/z;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/p$c;

    .line 3
    sget-object v1, Lnet/time4j/j;->MINUTES:Lnet/time4j/j;

    .line 5
    invoke-direct {v0, p0, v1}, Lnet/time4j/p$c;-><init>(ILnet/time4j/j;)V

    .line 8
    return-object v0
.end method

.method public static t(I)Lnet/time4j/engine/f0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lnet/time4j/engine/f0<",
            "Lnet/time4j/z;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/p$c;

    .line 3
    sget-object v1, Lnet/time4j/j;->SECONDS:Lnet/time4j/j;

    .line 5
    invoke-direct {v0, p0, v1}, Lnet/time4j/p$c;-><init>(ILnet/time4j/j;)V

    .line 8
    return-object v0
.end method

.method private static t0(JLnet/time4j/z;)Lnet/time4j/engine/n0$a;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U::",
            "Lnet/time4j/z;",
            ">(JTU;)",
            "Lnet/time4j/engine/n0$a<",
            "TU;>;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/j;->MILLIS:Lnet/time4j/j;

    .line 3
    invoke-virtual {p2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    const-wide/32 v0, 0xf4240

    .line 12
    invoke-static {p0, p1, v0, v1}, Lnet/time4j/base/c;->i(JJ)J

    .line 15
    move-result-wide p0

    .line 16
    sget-object p2, Lnet/time4j/j;->NANOS:Lnet/time4j/j;

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    sget-object v0, Lnet/time4j/j;->MICROS:Lnet/time4j/j;

    .line 21
    invoke-virtual {p2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 24
    move-result p2

    .line 25
    if-eqz p2, :cond_1

    .line 27
    const-wide/16 v0, 0x3e8

    .line 29
    invoke-static {p0, p1, v0, v1}, Lnet/time4j/base/c;->i(JJ)J

    .line 32
    move-result-wide p0

    .line 33
    sget-object p2, Lnet/time4j/j;->NANOS:Lnet/time4j/j;

    .line 35
    :goto_0
    invoke-static {p0, p1, p2}, Lnet/time4j/engine/n0$a;->c(JLjava/lang/Object;)Lnet/time4j/engine/n0$a;

    .line 38
    move-result-object p0

    .line 39
    return-object p0

    .line 40
    :cond_1
    const/4 p0, 0x0

    .line 41
    return-object p0
.end method

.method private static u(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Object;",
            ")TT;"
        }
    .end annotation

    .prologue
    .line 1
    return-object p0
.end method

.method private static u0(Lnet/time4j/engine/n0;[J)Z
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U::",
            "Lnet/time4j/z;",
            ">(",
            "Lnet/time4j/engine/n0<",
            "+TU;>;[J)Z"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    aget-wide v1, p1, v0

    .line 4
    const/4 v3, 0x1

    .line 5
    aget-wide v4, p1, v3

    .line 7
    const/4 v6, 0x2

    .line 8
    aget-wide v7, p1, v6

    .line 10
    const/4 v9, 0x3

    .line 11
    aget-wide v10, p1, v9

    .line 13
    invoke-interface/range {p0 .. p0}, Lnet/time4j/engine/n0;->f()Ljava/util/List;

    .line 16
    move-result-object v12

    .line 17
    invoke-interface {v12}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 20
    move-result-object v12

    .line 21
    :goto_0
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    move-result v13

    .line 25
    if-eqz v13, :cond_3

    .line 27
    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    move-result-object v13

    .line 31
    check-cast v13, Lnet/time4j/engine/n0$a;

    .line 33
    invoke-virtual {v13}, Lnet/time4j/engine/n0$a;->b()Ljava/lang/Object;

    .line 36
    move-result-object v14

    .line 37
    check-cast v14, Lnet/time4j/z;

    .line 39
    invoke-virtual {v13}, Lnet/time4j/engine/n0$a;->a()J

    .line 42
    move-result-wide v15

    .line 43
    invoke-interface/range {p0 .. p0}, Lnet/time4j/engine/n0;->d()Z

    .line 46
    move-result v13

    .line 47
    if-eqz v13, :cond_0

    .line 49
    invoke-static/range {v15 .. v16}, Lnet/time4j/base/c;->k(J)J

    .line 52
    move-result-wide v15

    .line 53
    :cond_0
    move v13, v6

    .line 54
    move-wide/from16 v17, v7

    .line 56
    move-wide v6, v15

    .line 57
    instance-of v8, v14, Lnet/time4j/h;

    .line 59
    if-eqz v8, :cond_1

    .line 61
    const-class v8, Lnet/time4j/h;

    .line 63
    invoke-virtual {v8, v14}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    move-result-object v8

    .line 67
    check-cast v8, Lnet/time4j/h;

    .line 69
    sget-object v14, Lnet/time4j/p$b;->a:[I

    .line 71
    invoke-virtual {v8}, Ljava/lang/Enum;->ordinal()I

    .line 74
    move-result v15

    .line 75
    aget v14, v14, v15

    .line 77
    packed-switch v14, :pswitch_data_0

    .line 80
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 82
    invoke-virtual {v8}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 85
    move-result-object v1

    .line 86
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 89
    throw v0

    .line 90
    :pswitch_0
    invoke-static {v4, v5, v6, v7}, Lnet/time4j/base/c;->f(JJ)J

    .line 93
    move-result-wide v4

    .line 94
    goto :goto_1

    .line 95
    :pswitch_1
    const-wide/16 v14, 0x7

    .line 97
    invoke-static {v6, v7, v14, v15}, Lnet/time4j/base/c;->i(JJ)J

    .line 100
    move-result-wide v6

    .line 101
    invoke-static {v4, v5, v6, v7}, Lnet/time4j/base/c;->f(JJ)J

    .line 104
    move-result-wide v4

    .line 105
    goto :goto_1

    .line 106
    :pswitch_2
    invoke-static {v1, v2, v6, v7}, Lnet/time4j/base/c;->f(JJ)J

    .line 109
    move-result-wide v1

    .line 110
    goto :goto_1

    .line 111
    :pswitch_3
    const-wide/16 v14, 0x3

    .line 113
    invoke-static {v6, v7, v14, v15}, Lnet/time4j/base/c;->i(JJ)J

    .line 116
    move-result-wide v6

    .line 117
    invoke-static {v1, v2, v6, v7}, Lnet/time4j/base/c;->f(JJ)J

    .line 120
    move-result-wide v1

    .line 121
    goto :goto_1

    .line 122
    :pswitch_4
    const-wide/16 v14, 0xc

    .line 124
    invoke-static {v6, v7, v14, v15}, Lnet/time4j/base/c;->i(JJ)J

    .line 127
    move-result-wide v6

    .line 128
    invoke-static {v1, v2, v6, v7}, Lnet/time4j/base/c;->f(JJ)J

    .line 131
    move-result-wide v1

    .line 132
    goto :goto_1

    .line 133
    :pswitch_5
    const-wide/16 v14, 0x78

    .line 135
    invoke-static {v6, v7, v14, v15}, Lnet/time4j/base/c;->i(JJ)J

    .line 138
    move-result-wide v6

    .line 139
    invoke-static {v1, v2, v6, v7}, Lnet/time4j/base/c;->f(JJ)J

    .line 142
    move-result-wide v1

    .line 143
    goto :goto_1

    .line 144
    :pswitch_6
    const-wide/16 v14, 0x4b0

    .line 146
    invoke-static {v6, v7, v14, v15}, Lnet/time4j/base/c;->i(JJ)J

    .line 149
    move-result-wide v6

    .line 150
    invoke-static {v1, v2, v6, v7}, Lnet/time4j/base/c;->f(JJ)J

    .line 153
    move-result-wide v1

    .line 154
    goto :goto_1

    .line 155
    :pswitch_7
    const-wide/16 v14, 0x2ee0

    .line 157
    invoke-static {v6, v7, v14, v15}, Lnet/time4j/base/c;->i(JJ)J

    .line 160
    move-result-wide v6

    .line 161
    invoke-static {v1, v2, v6, v7}, Lnet/time4j/base/c;->f(JJ)J

    .line 164
    move-result-wide v1

    .line 165
    :goto_1
    move v8, v0

    .line 166
    goto/16 :goto_5

    .line 168
    :cond_1
    instance-of v8, v14, Lnet/time4j/j;

    .line 170
    if-eqz v8, :cond_2

    .line 172
    const-class v8, Lnet/time4j/j;

    .line 174
    invoke-virtual {v8, v14}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 177
    move-result-object v8

    .line 178
    check-cast v8, Lnet/time4j/j;

    .line 180
    sget-object v14, Lnet/time4j/p$b;->b:[I

    .line 182
    invoke-virtual {v8}, Ljava/lang/Enum;->ordinal()I

    .line 185
    move-result v15

    .line 186
    aget v14, v14, v15

    .line 188
    packed-switch v14, :pswitch_data_1

    .line 191
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 193
    invoke-virtual {v8}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 196
    move-result-object v1

    .line 197
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 200
    throw v0

    .line 201
    :pswitch_8
    invoke-static {v10, v11, v6, v7}, Lnet/time4j/base/c;->f(JJ)J

    .line 204
    move-result-wide v10

    .line 205
    :goto_2
    move v8, v0

    .line 206
    move-wide/from16 v19, v17

    .line 208
    move-wide/from16 v16, v1

    .line 210
    :goto_3
    move-wide/from16 v0, v19

    .line 212
    goto :goto_4

    .line 213
    :pswitch_9
    const-wide/16 v14, 0x3e8

    .line 215
    invoke-static {v6, v7, v14, v15}, Lnet/time4j/base/c;->i(JJ)J

    .line 218
    move-result-wide v6

    .line 219
    invoke-static {v10, v11, v6, v7}, Lnet/time4j/base/c;->f(JJ)J

    .line 222
    move-result-wide v10

    .line 223
    goto :goto_2

    .line 224
    :pswitch_a
    const-wide/32 v14, 0xf4240

    .line 227
    invoke-static {v6, v7, v14, v15}, Lnet/time4j/base/c;->i(JJ)J

    .line 230
    move-result-wide v6

    .line 231
    invoke-static {v10, v11, v6, v7}, Lnet/time4j/base/c;->f(JJ)J

    .line 234
    move-result-wide v10

    .line 235
    goto :goto_2

    .line 236
    :pswitch_b
    move-wide/from16 v14, v17

    .line 238
    invoke-static {v14, v15, v6, v7}, Lnet/time4j/base/c;->f(JJ)J

    .line 241
    move-result-wide v7

    .line 242
    move-wide/from16 v16, v1

    .line 244
    move-wide/from16 v19, v7

    .line 246
    move v8, v0

    .line 247
    goto :goto_3

    .line 248
    :pswitch_c
    move v8, v0

    .line 249
    move-wide/from16 v14, v17

    .line 251
    move-wide/from16 v16, v1

    .line 253
    const-wide/16 v0, 0x3c

    .line 255
    invoke-static {v6, v7, v0, v1}, Lnet/time4j/base/c;->i(JJ)J

    .line 258
    move-result-wide v0

    .line 259
    invoke-static {v14, v15, v0, v1}, Lnet/time4j/base/c;->f(JJ)J

    .line 262
    move-result-wide v0

    .line 263
    goto :goto_4

    .line 264
    :pswitch_d
    move v8, v0

    .line 265
    move-wide/from16 v14, v17

    .line 267
    move-wide/from16 v16, v1

    .line 269
    const-wide/16 v0, 0xe10

    .line 271
    invoke-static {v6, v7, v0, v1}, Lnet/time4j/base/c;->i(JJ)J

    .line 274
    move-result-wide v0

    .line 275
    invoke-static {v14, v15, v0, v1}, Lnet/time4j/base/c;->f(JJ)J

    .line 278
    move-result-wide v0

    .line 279
    :goto_4
    move-wide/from16 v19, v16

    .line 281
    move-wide/from16 v17, v0

    .line 283
    move-wide/from16 v1, v19

    .line 285
    :goto_5
    move v0, v8

    .line 286
    move v6, v13

    .line 287
    move-wide/from16 v7, v17

    .line 289
    goto/16 :goto_0

    .line 291
    :cond_2
    move v8, v0

    .line 292
    return v8

    .line 293
    :cond_3
    move-wide/from16 v16, v1

    .line 295
    move v13, v6

    .line 296
    move-wide v14, v7

    .line 297
    move v8, v0

    .line 298
    const-wide/16 v0, 0x0

    .line 300
    cmp-long v2, v10, v0

    .line 302
    if-eqz v2, :cond_4

    .line 304
    const-wide v6, 0x4e94914f0000L

    .line 309
    invoke-static {v4, v5, v6, v7}, Lnet/time4j/base/c;->i(JJ)J

    .line 312
    move-result-wide v4

    .line 313
    invoke-static {v10, v11, v4, v5}, Lnet/time4j/base/c;->f(JJ)J

    .line 316
    move-result-wide v4

    .line 317
    const-wide/32 v6, 0x3b9aca00

    .line 320
    invoke-static {v14, v15, v6, v7}, Lnet/time4j/base/c;->i(JJ)J

    .line 323
    move-result-wide v6

    .line 324
    invoke-static {v4, v5, v6, v7}, Lnet/time4j/base/c;->f(JJ)J

    .line 327
    move-result-wide v10

    .line 328
    move-wide v4, v0

    .line 329
    move-wide v14, v4

    .line 330
    goto :goto_6

    .line 331
    :cond_4
    cmp-long v2, v14, v0

    .line 333
    if-eqz v2, :cond_5

    .line 335
    const-wide/32 v6, 0x15180

    .line 338
    invoke-static {v4, v5, v6, v7}, Lnet/time4j/base/c;->i(JJ)J

    .line 341
    move-result-wide v4

    .line 342
    invoke-static {v14, v15, v4, v5}, Lnet/time4j/base/c;->f(JJ)J

    .line 345
    move-result-wide v4

    .line 346
    move-wide v14, v4

    .line 347
    move-wide v4, v0

    .line 348
    :cond_5
    :goto_6
    aput-wide v16, p1, v8

    .line 350
    aput-wide v4, p1, v3

    .line 352
    aput-wide v14, p1, v13

    .line 354
    aput-wide v10, p1, v9

    .line 356
    return v3

    .line 77
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 188
    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
    .end packed-switch
.end method

.method public static v(Lnet/time4j/engine/m0;)Ljava/util/Comparator;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U::",
            "Lnet/time4j/z;",
            "T:",
            "Lnet/time4j/engine/m0<",
            "TU;TT;>;>(TT;)",
            "Ljava/util/Comparator<",
            "Lnet/time4j/p<",
            "+TU;>;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/p$f;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lnet/time4j/p$f;-><init>(Lnet/time4j/engine/m0;Lnet/time4j/p$a;)V

    .line 7
    return-object v0
.end method

.method public static w()Ljava/util/Comparator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Comparator<",
            "Lnet/time4j/p<",
            "Lnet/time4j/j;",
            ">;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/p$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-object v0
.end method

.method private writeReplace()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/SPX;

    .line 3
    const/4 v1, 0x6

    .line 4
    invoke-direct {v0, p0, v1}, Lnet/time4j/SPX;-><init>(Ljava/lang/Object;I)V

    .line 7
    return-object v0
.end method

.method public static x(Lnet/time4j/p;Lnet/time4j/p;)Lnet/time4j/p;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/p<",
            "Lnet/time4j/h;",
            ">;",
            "Lnet/time4j/p<",
            "Lnet/time4j/j;",
            ">;)",
            "Lnet/time4j/p<",
            "Lnet/time4j/z;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/p;->g:Lnet/time4j/p;

    .line 3
    invoke-virtual {v0, p0}, Lnet/time4j/p;->s0(Lnet/time4j/engine/n0;)Lnet/time4j/p;

    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0, p1}, Lnet/time4j/p;->s0(Lnet/time4j/engine/n0;)Lnet/time4j/p;

    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method private static z(Lnet/time4j/engine/n0;)Lnet/time4j/p;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U::",
            "Lnet/time4j/z;",
            ">(",
            "Lnet/time4j/engine/n0<",
            "TU;>;)",
            "Lnet/time4j/p<",
            "TU;>;"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p0, Lnet/time4j/p;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p0, Lnet/time4j/p;

    .line 7
    return-object p0

    .line 8
    :cond_0
    sget-object v0, Lnet/time4j/p;->g:Lnet/time4j/p;

    .line 10
    invoke-virtual {v0, p0}, Lnet/time4j/p;->s0(Lnet/time4j/engine/n0;)Lnet/time4j/p;

    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method private z0(I)Ljava/lang/String;
    .locals 22

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v1, p1

    .line 5
    const/4 v2, 0x1

    .line 6
    if-ne v1, v2, :cond_1

    .line 8
    iget-boolean v3, v0, Lnet/time4j/p;->c:Z

    .line 10
    if-nez v3, :cond_0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    new-instance v1, Lnet/time4j/engine/ChronoException;

    .line 15
    const-string v2, "Negative sign not allowed in ISO-8601."

    .line 17
    invoke-direct {v1, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 20
    throw v1

    .line 21
    :cond_1
    :goto_0
    invoke-virtual {v0}, Lnet/time4j/engine/a;->isEmpty()Z

    .line 24
    move-result v3

    .line 25
    if-eqz v3, :cond_2

    .line 27
    const-string v1, "PT0S"

    .line 29
    return-object v1

    .line 30
    :cond_2
    const/4 v3, 0x2

    .line 31
    if-ne v1, v3, :cond_3

    .line 33
    move v3, v2

    .line 34
    goto :goto_1

    .line 35
    :cond_3
    const/4 v3, 0x0

    .line 36
    :goto_1
    new-instance v5, Ljava/lang/StringBuilder;

    .line 38
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 41
    iget-boolean v6, v0, Lnet/time4j/p;->c:Z

    .line 43
    if-eqz v6, :cond_4

    .line 45
    const/16 v6, 0x2d

    .line 47
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 50
    :cond_4
    const/16 v6, 0x50

    .line 52
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 55
    iget-object v6, v0, Lnet/time4j/p;->b:Ljava/util/List;

    .line 57
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 60
    move-result v6

    .line 61
    const-wide/16 v7, 0x0

    .line 63
    const/4 v9, 0x0

    .line 64
    const-wide/16 v10, 0x0

    .line 66
    const/4 v12, 0x0

    .line 67
    const-wide/16 v13, 0x0

    .line 69
    const/4 v15, 0x0

    .line 70
    const-wide/16 v16, 0x0

    .line 72
    :goto_2
    if-ge v9, v6, :cond_15

    .line 74
    iget-object v2, v0, Lnet/time4j/p;->b:Ljava/util/List;

    .line 76
    invoke-interface {v2, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 79
    move-result-object v2

    .line 80
    check-cast v2, Lnet/time4j/engine/n0$a;

    .line 82
    invoke-virtual {v2}, Lnet/time4j/engine/n0$a;->b()Ljava/lang/Object;

    .line 85
    move-result-object v18

    .line 86
    move-object/from16 v4, v18

    .line 88
    check-cast v4, Lnet/time4j/z;

    .line 90
    if-nez v12, :cond_5

    .line 92
    invoke-interface {v4}, Lnet/time4j/engine/w;->o()Z

    .line 95
    move-result v18

    .line 96
    if-nez v18, :cond_5

    .line 98
    const/16 v12, 0x54

    .line 100
    invoke-virtual {v5, v12}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 103
    const/4 v12, 0x1

    .line 104
    :cond_5
    move/from16 v18, v3

    .line 106
    invoke-virtual {v2}, Lnet/time4j/engine/n0$a;->a()J

    .line 109
    move-result-wide v2

    .line 110
    move/from16 v19, v9

    .line 112
    invoke-interface {v4}, Lnet/time4j/z;->l()C

    .line 115
    move-result v9

    .line 116
    move-wide/from16 v20, v10

    .line 118
    sget-object v10, Lnet/time4j/f1;->a:Lnet/time4j/f1;

    .line 120
    if-ne v4, v10, :cond_6

    .line 122
    const/4 v15, 0x1

    .line 123
    :cond_6
    const/16 v10, 0x30

    .line 125
    if-le v9, v10, :cond_7

    .line 127
    const/16 v10, 0x39

    .line 129
    if-gt v9, v10, :cond_7

    .line 131
    move-wide v10, v2

    .line 132
    goto/16 :goto_9

    .line 134
    :cond_7
    const/16 v10, 0x53

    .line 136
    if-ne v9, v10, :cond_8

    .line 138
    move-wide v13, v2

    .line 139
    :goto_3
    move-wide/from16 v10, v20

    .line 141
    goto/16 :goto_9

    .line 143
    :cond_8
    if-nez v18, :cond_a

    .line 145
    const/4 v10, 0x1

    .line 146
    if-ne v1, v10, :cond_9

    .line 148
    goto :goto_4

    .line 149
    :cond_9
    invoke-virtual {v5, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 152
    goto/16 :goto_8

    .line 154
    :cond_a
    :goto_4
    const/16 v10, 0x48

    .line 156
    if-eq v9, v10, :cond_13

    .line 158
    const/16 v10, 0x49

    .line 160
    const/16 v11, 0x59

    .line 162
    if-eq v9, v10, :cond_12

    .line 164
    const/16 v10, 0x4d

    .line 166
    if-eq v9, v10, :cond_13

    .line 168
    const/16 v10, 0x51

    .line 170
    if-eq v9, v10, :cond_11

    .line 172
    const/16 v10, 0x57

    .line 174
    if-eq v9, v10, :cond_d

    .line 176
    if-eq v9, v11, :cond_13

    .line 178
    packed-switch v9, :pswitch_data_0

    .line 181
    if-eqz v18, :cond_b

    .line 183
    const-string v1, "XML"

    .line 185
    goto :goto_5

    .line 186
    :cond_b
    const-string v1, "ISO"

    .line 188
    :goto_5
    new-instance v2, Lnet/time4j/engine/ChronoException;

    .line 190
    const-string v3, "Special units cannot be output in "

    .line 192
    const-string v4, "-mode: "

    .line 194
    invoke-static {v3, v1, v4}, Landroidx/appcompat/view/g;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 197
    move-result-object v1

    .line 198
    const/4 v10, 0x0

    .line 199
    invoke-direct {v0, v10}, Lnet/time4j/p;->z0(I)Ljava/lang/String;

    .line 202
    move-result-object v3

    .line 203
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 206
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 209
    move-result-object v1

    .line 210
    invoke-direct {v2, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 213
    throw v2

    .line 214
    :pswitch_0
    const-wide/16 v10, 0xa

    .line 216
    invoke-static {v2, v3, v10, v11}, Lnet/time4j/base/c;->i(JJ)J

    .line 219
    move-result-wide v2

    .line 220
    invoke-virtual {v5, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 223
    :goto_6
    const/16 v9, 0x59

    .line 225
    goto :goto_8

    .line 226
    :pswitch_1
    cmp-long v10, v7, v16

    .line 228
    if-eqz v10, :cond_c

    .line 230
    invoke-static {v2, v3, v7, v8}, Lnet/time4j/base/c;->f(JJ)J

    .line 233
    move-result-wide v2

    .line 234
    move-wide/from16 v7, v16

    .line 236
    :cond_c
    invoke-virtual {v5, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 239
    goto :goto_8

    .line 240
    :pswitch_2
    const-wide/16 v9, 0x64

    .line 242
    invoke-static {v2, v3, v9, v10}, Lnet/time4j/base/c;->i(JJ)J

    .line 245
    move-result-wide v2

    .line 246
    invoke-virtual {v5, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 249
    goto :goto_6

    .line 250
    :cond_d
    const/4 v10, 0x1

    .line 251
    if-ne v6, v10, :cond_f

    .line 253
    if-eqz v18, :cond_e

    .line 255
    const-wide/16 v10, 0x7

    .line 257
    invoke-static {v2, v3, v10, v11}, Lnet/time4j/base/c;->i(JJ)J

    .line 260
    move-result-wide v2

    .line 261
    invoke-virtual {v5, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 264
    :goto_7
    const/16 v9, 0x44

    .line 266
    goto :goto_8

    .line 267
    :cond_e
    invoke-virtual {v5, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 270
    goto :goto_8

    .line 271
    :cond_f
    const-wide/16 v10, 0x7

    .line 273
    invoke-static {v2, v3, v10, v11}, Lnet/time4j/base/c;->i(JJ)J

    .line 276
    move-result-wide v7

    .line 277
    sget-object v2, Lnet/time4j/h;->DAYS:Lnet/time4j/h;

    .line 279
    invoke-virtual {v0, v2}, Lnet/time4j/p;->y(Lnet/time4j/z;)Z

    .line 282
    move-result v2

    .line 283
    if-eqz v2, :cond_10

    .line 285
    goto/16 :goto_3

    .line 287
    :cond_10
    invoke-virtual {v5, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 290
    move-wide/from16 v7, v16

    .line 292
    goto :goto_7

    .line 293
    :cond_11
    const-wide/16 v9, 0x3

    .line 295
    invoke-static {v2, v3, v9, v10}, Lnet/time4j/base/c;->i(JJ)J

    .line 298
    move-result-wide v2

    .line 299
    invoke-virtual {v5, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 302
    const/16 v9, 0x4d

    .line 304
    goto :goto_8

    .line 305
    :cond_12
    const-wide/16 v9, 0x3e8

    .line 307
    invoke-static {v2, v3, v9, v10}, Lnet/time4j/base/c;->i(JJ)J

    .line 310
    move-result-wide v2

    .line 311
    invoke-virtual {v5, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 314
    goto :goto_6

    .line 315
    :cond_13
    invoke-virtual {v5, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 318
    :goto_8
    if-nez v9, :cond_14

    .line 320
    const/16 v2, 0x7b

    .line 322
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 325
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 328
    const/16 v2, 0x7d

    .line 330
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 333
    goto/16 :goto_3

    .line 335
    :cond_14
    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 338
    goto/16 :goto_3

    .line 340
    :goto_9
    add-int/lit8 v9, v19, 0x1

    .line 342
    move/from16 v3, v18

    .line 344
    const/4 v2, 0x1

    .line 345
    goto/16 :goto_2

    .line 347
    :cond_15
    move/from16 v18, v3

    .line 349
    move-wide/from16 v20, v10

    .line 351
    cmp-long v1, v20, v16

    .line 353
    if-eqz v1, :cond_18

    .line 355
    const-wide/32 v1, 0x3b9aca00

    .line 358
    div-long v10, v20, v1

    .line 360
    invoke-static {v13, v14, v10, v11}, Lnet/time4j/base/c;->f(JJ)J

    .line 363
    move-result-wide v3

    .line 364
    invoke-virtual {v5, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 367
    if-eqz v18, :cond_16

    .line 369
    const/16 v3, 0x2e

    .line 371
    goto :goto_a

    .line 372
    :cond_16
    sget-char v3, Lnet/time4j/p;->d:C

    .line 374
    :goto_a
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 377
    rem-long v10, v20, v1

    .line 379
    invoke-static {v10, v11}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 382
    move-result-object v1

    .line 383
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 386
    move-result v2

    .line 387
    rsub-int/lit8 v2, v2, 0x9

    .line 389
    const/4 v3, 0x0

    .line 390
    :goto_b
    if-ge v3, v2, :cond_17

    .line 392
    const/16 v10, 0x30

    .line 394
    invoke-virtual {v5, v10}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 397
    add-int/lit8 v3, v3, 0x1

    .line 399
    goto :goto_b

    .line 400
    :cond_17
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 403
    const/16 v10, 0x53

    .line 405
    invoke-virtual {v5, v10}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 408
    goto :goto_c

    .line 409
    :cond_18
    const/16 v10, 0x53

    .line 411
    cmp-long v1, v13, v16

    .line 413
    if-eqz v1, :cond_19

    .line 415
    invoke-virtual {v5, v13, v14}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 418
    invoke-virtual {v5, v10}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 421
    :cond_19
    :goto_c
    if-eqz v15, :cond_1c

    .line 423
    xor-int/lit8 v1, v12, 0x1

    .line 425
    if-nez v12, :cond_1b

    .line 427
    iget-object v2, v0, Lnet/time4j/p;->b:Ljava/util/List;

    .line 429
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 432
    move-result v2

    .line 433
    const/4 v3, 0x0

    .line 434
    :goto_d
    if-ge v3, v2, :cond_1b

    .line 436
    iget-object v4, v0, Lnet/time4j/p;->b:Ljava/util/List;

    .line 438
    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 441
    move-result-object v4

    .line 442
    check-cast v4, Lnet/time4j/engine/n0$a;

    .line 444
    invoke-virtual {v4}, Lnet/time4j/engine/n0$a;->b()Ljava/lang/Object;

    .line 447
    move-result-object v4

    .line 448
    sget-object v6, Lnet/time4j/f1;->a:Lnet/time4j/f1;

    .line 450
    if-eq v4, v6, :cond_1a

    .line 452
    sget-object v6, Lnet/time4j/h;->WEEKS:Lnet/time4j/h;

    .line 454
    if-eq v4, v6, :cond_1a

    .line 456
    sget-object v6, Lnet/time4j/h;->DAYS:Lnet/time4j/h;

    .line 458
    if-eq v4, v6, :cond_1a

    .line 460
    const/4 v4, 0x0

    .line 461
    goto :goto_e

    .line 462
    :cond_1a
    add-int/lit8 v3, v3, 0x1

    .line 464
    goto :goto_d

    .line 465
    :cond_1b
    move v4, v1

    .line 466
    :goto_e
    if-nez v4, :cond_1c

    .line 468
    const-string v1, "Y"

    .line 470
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->indexOf(Ljava/lang/String;)I

    .line 473
    move-result v1

    .line 474
    add-int/lit8 v2, v1, 0x1

    .line 476
    const-string v3, "{WEEK_BASED_YEARS}"

    .line 478
    invoke-virtual {v5, v1, v2, v3}, Ljava/lang/StringBuilder;->replace(IILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 481
    :cond_1c
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 484
    move-result-object v1

    .line 485
    return-object v1

    .line 178
    nop

    :pswitch_data_0
    .packed-switch 0x43
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public A0()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lnet/time4j/p;->z0(I)Ljava/lang/String;

    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method

.method public B0()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, v0}, Lnet/time4j/p;->z0(I)Ljava/lang/String;

    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method

.method public C0(Lnet/time4j/z;)Lnet/time4j/p;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TU;)",
            "Lnet/time4j/p<",
            "TU;>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lnet/time4j/engine/a;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    sget-object p1, Lnet/time4j/p;->g:Lnet/time4j/p;

    .line 9
    return-object p1

    .line 10
    :cond_0
    invoke-interface {p1}, Lnet/time4j/engine/w;->getLength()D

    .line 13
    move-result-wide v0

    .line 14
    new-instance p1, Ljava/util/ArrayList;

    .line 16
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 19
    iget-object v2, p0, Lnet/time4j/p;->b:Ljava/util/List;

    .line 21
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 24
    move-result-object v2

    .line 25
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 28
    move-result v3

    .line 29
    if-eqz v3, :cond_1

    .line 31
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    move-result-object v3

    .line 35
    check-cast v3, Lnet/time4j/engine/n0$a;

    .line 37
    invoke-virtual {v3}, Lnet/time4j/engine/n0$a;->b()Ljava/lang/Object;

    .line 40
    move-result-object v4

    .line 41
    check-cast v4, Lnet/time4j/z;

    .line 43
    invoke-interface {v4}, Lnet/time4j/engine/w;->getLength()D

    .line 46
    move-result-wide v4

    .line 47
    invoke-static {v4, v5, v0, v1}, Ljava/lang/Double;->compare(DD)I

    .line 50
    move-result v4

    .line 51
    if-ltz v4, :cond_1

    .line 53
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 56
    goto :goto_0

    .line 57
    :cond_1
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 60
    move-result v0

    .line 61
    if-eqz v0, :cond_2

    .line 63
    sget-object p1, Lnet/time4j/p;->g:Lnet/time4j/p;

    .line 65
    return-object p1

    .line 66
    :cond_2
    new-instance v0, Lnet/time4j/p;

    .line 68
    iget-boolean v1, p0, Lnet/time4j/p;->c:Z

    .line 70
    invoke-direct {v0, p1, v1}, Lnet/time4j/p;-><init>(Ljava/util/List;Z)V

    .line 73
    return-object v0
.end method

.method public D0(Lnet/time4j/engine/n0;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/n0<",
            "+TU;>;)",
            "Ljava/util/List<",
            "Lnet/time4j/p<",
            "TU;>;>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Lnet/time4j/p;->W(Lnet/time4j/p;Lnet/time4j/engine/n0;)Lnet/time4j/p;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 9
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 12
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 15
    sget-object v1, Lnet/time4j/p;->g:Lnet/time4j/p;

    .line 17
    invoke-virtual {v1, p1}, Lnet/time4j/p;->s0(Lnet/time4j/engine/n0;)Lnet/time4j/p;

    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 24
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 27
    move-result-object p1

    .line 28
    return-object p1

    .line 29
    :cond_0
    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 32
    move-result-object p1

    .line 33
    return-object p1
.end method

.method public E0(JLnet/time4j/z;)Lnet/time4j/p;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JTU;)",
            "Lnet/time4j/p<",
            "TU;>;"
        }
    .end annotation

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    cmp-long v0, p1, v0

    .line 5
    if-gez v0, :cond_0

    .line 7
    invoke-static {p1, p2}, Lnet/time4j/base/c;->k(J)J

    .line 10
    move-result-wide p1

    .line 11
    :cond_0
    invoke-static {p1, p2, p3}, Lnet/time4j/p;->t0(JLnet/time4j/z;)Lnet/time4j/engine/n0$a;

    .line 14
    move-result-object v1

    .line 15
    if-eqz v1, :cond_1

    .line 17
    invoke-virtual {v1}, Lnet/time4j/engine/n0$a;->a()J

    .line 20
    move-result-wide p1

    .line 21
    invoke-virtual {v1}, Lnet/time4j/engine/n0$a;->b()Ljava/lang/Object;

    .line 24
    move-result-object p3

    .line 25
    check-cast p3, Lnet/time4j/z;

    .line 27
    :cond_1
    invoke-virtual {p0, p3}, Lnet/time4j/p;->K(Lnet/time4j/z;)J

    .line 30
    move-result-wide v1

    .line 31
    const-wide/16 v3, 0x1

    .line 33
    const-wide/16 v5, -0x1

    .line 35
    if-gez v0, :cond_2

    .line 37
    move-wide v7, v5

    .line 38
    goto :goto_0

    .line 39
    :cond_2
    move-wide v7, v3

    .line 40
    :goto_0
    invoke-static {p1, p2, v7, v8}, Lnet/time4j/base/c;->i(JJ)J

    .line 43
    move-result-wide p1

    .line 44
    iget-boolean v0, p0, Lnet/time4j/p;->c:Z

    .line 46
    if-eqz v0, :cond_3

    .line 48
    move-wide v3, v5

    .line 49
    :cond_3
    invoke-static {v1, v2, v3, v4}, Lnet/time4j/base/c;->i(JJ)J

    .line 52
    move-result-wide v0

    .line 53
    invoke-static {p1, p2, v0, v1}, Lnet/time4j/base/c;->m(JJ)J

    .line 56
    move-result-wide p1

    .line 57
    invoke-virtual {p0, p1, p2, p3}, Lnet/time4j/p;->r0(JLnet/time4j/z;)Lnet/time4j/p;

    .line 60
    move-result-object p1

    .line 61
    return-object p1
.end method

.method public F0(Lnet/time4j/engine/f0;)Lnet/time4j/p;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/f0<",
            "TU;>;)",
            "Lnet/time4j/p<",
            "TU;>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1, p0}, Lnet/time4j/engine/f0;->g(Lnet/time4j/engine/n0;)Lnet/time4j/engine/n0;

    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, Lnet/time4j/p;->z(Lnet/time4j/engine/n0;)Lnet/time4j/p;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public K(Lnet/time4j/z;)J
    .locals 7

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    goto :goto_2

    .line 4
    :cond_0
    invoke-direct {p0, p1}, Lnet/time4j/p;->U(Lnet/time4j/z;)Z

    .line 7
    move-result v0

    .line 8
    iget-object v1, p0, Lnet/time4j/p;->b:Ljava/util/List;

    .line 10
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 13
    move-result v1

    .line 14
    const/4 v2, 0x0

    .line 15
    move v3, v2

    .line 16
    :goto_0
    if-ge v3, v1, :cond_5

    .line 18
    iget-object v4, p0, Lnet/time4j/p;->b:Ljava/util/List;

    .line 20
    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    move-result-object v4

    .line 24
    check-cast v4, Lnet/time4j/engine/n0$a;

    .line 26
    invoke-virtual {v4}, Lnet/time4j/engine/n0$a;->b()Ljava/lang/Object;

    .line 29
    move-result-object v5

    .line 30
    check-cast v5, Lnet/time4j/z;

    .line 32
    invoke-virtual {v5, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 35
    move-result v6

    .line 36
    if-eqz v6, :cond_1

    .line 38
    invoke-virtual {v4}, Lnet/time4j/engine/n0$a;->a()J

    .line 41
    move-result-wide v0

    .line 42
    return-wide v0

    .line 43
    :cond_1
    if-eqz v0, :cond_4

    .line 45
    invoke-direct {p0, v5}, Lnet/time4j/p;->U(Lnet/time4j/z;)Z

    .line 48
    move-result v6

    .line 49
    if-eqz v6, :cond_4

    .line 51
    invoke-interface {v5}, Lnet/time4j/z;->l()C

    .line 54
    move-result v0

    .line 55
    add-int/lit8 v0, v0, -0x30

    .line 57
    invoke-interface {p1}, Lnet/time4j/z;->l()C

    .line 60
    move-result p1

    .line 61
    add-int/lit8 p1, p1, -0x30

    .line 63
    sub-int v1, v0, p1

    .line 65
    invoke-static {v1}, Ljava/lang/Math;->abs(I)I

    .line 68
    move-result v1

    .line 69
    const/4 v3, 0x1

    .line 70
    :goto_1
    if-ge v2, v1, :cond_2

    .line 72
    mul-int/lit8 v3, v3, 0xa

    .line 74
    add-int/lit8 v2, v2, 0x1

    .line 76
    goto :goto_1

    .line 77
    :cond_2
    if-lt v0, p1, :cond_3

    .line 79
    invoke-virtual {v4}, Lnet/time4j/engine/n0$a;->a()J

    .line 82
    move-result-wide v0

    .line 83
    int-to-long v2, v3

    .line 84
    div-long/2addr v0, v2

    .line 85
    return-wide v0

    .line 86
    :cond_3
    invoke-virtual {v4}, Lnet/time4j/engine/n0$a;->a()J

    .line 89
    move-result-wide v0

    .line 90
    int-to-long v2, v3

    .line 91
    mul-long/2addr v0, v2

    .line 92
    return-wide v0

    .line 93
    :cond_4
    add-int/lit8 v3, v3, 0x1

    .line 95
    goto :goto_0

    .line 96
    :cond_5
    :goto_2
    const-wide/16 v0, 0x0

    .line 98
    return-wide v0
.end method

.method public S()Lnet/time4j/p;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lnet/time4j/p<",
            "TU;>;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    invoke-virtual {p0, v0}, Lnet/time4j/p;->X(I)Lnet/time4j/p;

    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method

.method public X(I)Lnet/time4j/p;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lnet/time4j/p<",
            "TU;>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lnet/time4j/engine/a;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_6

    .line 7
    const/4 v0, 0x1

    .line 8
    if-ne p1, v0, :cond_0

    .line 10
    goto :goto_2

    .line 11
    :cond_0
    if-nez p1, :cond_1

    .line 13
    sget-object p1, Lnet/time4j/p;->g:Lnet/time4j/p;

    .line 15
    return-object p1

    .line 16
    :cond_1
    const/4 v1, -0x1

    .line 17
    if-ne p1, v1, :cond_2

    .line 19
    new-instance p1, Lnet/time4j/p;

    .line 21
    invoke-direct {p1, p0, v0}, Lnet/time4j/p;-><init>(Lnet/time4j/p;Z)V

    .line 24
    return-object p1

    .line 25
    :cond_2
    new-instance v1, Ljava/util/ArrayList;

    .line 27
    iget-object v2, p0, Lnet/time4j/p;->b:Ljava/util/List;

    .line 29
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 32
    move-result v2

    .line 33
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 36
    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    .line 39
    move-result v2

    .line 40
    iget-object v3, p0, Lnet/time4j/p;->b:Ljava/util/List;

    .line 42
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 45
    move-result v3

    .line 46
    const/4 v4, 0x0

    .line 47
    move v5, v4

    .line 48
    :goto_0
    if-ge v5, v3, :cond_3

    .line 50
    iget-object v6, p0, Lnet/time4j/p;->b:Ljava/util/List;

    .line 52
    invoke-interface {v6, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 55
    move-result-object v6

    .line 56
    check-cast v6, Lnet/time4j/engine/n0$a;

    .line 58
    invoke-virtual {v6}, Lnet/time4j/engine/n0$a;->a()J

    .line 61
    move-result-wide v7

    .line 62
    int-to-long v9, v2

    .line 63
    invoke-static {v7, v8, v9, v10}, Lnet/time4j/base/c;->i(JJ)J

    .line 66
    move-result-wide v7

    .line 67
    invoke-virtual {v6}, Lnet/time4j/engine/n0$a;->b()Ljava/lang/Object;

    .line 70
    move-result-object v6

    .line 71
    invoke-static {v7, v8, v6}, Lnet/time4j/engine/n0$a;->c(JLjava/lang/Object;)Lnet/time4j/engine/n0$a;

    .line 74
    move-result-object v6

    .line 75
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 78
    add-int/lit8 v5, v5, 0x1

    .line 80
    goto :goto_0

    .line 81
    :cond_3
    new-instance v2, Lnet/time4j/p;

    .line 83
    if-gez p1, :cond_5

    .line 85
    iget-boolean p1, p0, Lnet/time4j/p;->c:Z

    .line 87
    if-nez p1, :cond_4

    .line 89
    goto :goto_1

    .line 90
    :cond_4
    move v0, v4

    .line 91
    goto :goto_1

    .line 92
    :cond_5
    iget-boolean v0, p0, Lnet/time4j/p;->c:Z

    .line 94
    :goto_1
    invoke-direct {v2, v1, v0}, Lnet/time4j/p;-><init>(Ljava/util/List;Z)V

    .line 97
    return-object v2

    .line 98
    :cond_6
    :goto_2
    return-object p0
.end method

.method public bridge synthetic contains(Ljava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/z;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/p;->y(Lnet/time4j/z;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public d()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lnet/time4j/p;->c:Z

    .line 3
    return v0
.end method

.method public bridge synthetic e(Ljava/lang/Object;)J
    .locals 2

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/z;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/p;->K(Lnet/time4j/z;)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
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
    instance-of v1, p1, Lnet/time4j/p;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_1

    .line 10
    const-class v1, Lnet/time4j/p;

    .line 12
    invoke-virtual {v1, p1}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lnet/time4j/p;

    .line 18
    iget-boolean v1, p0, Lnet/time4j/p;->c:Z

    .line 20
    iget-boolean v3, p1, Lnet/time4j/p;->c:Z

    .line 22
    if-ne v1, v3, :cond_1

    .line 24
    iget-object v1, p0, Lnet/time4j/p;->b:Ljava/util/List;

    .line 26
    iget-object p1, p1, Lnet/time4j/p;->b:Ljava/util/List;

    .line 28
    invoke-interface {v1, p1}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    .line 31
    move-result p1

    .line 32
    if-eqz p1, :cond_1

    .line 34
    return v0

    .line 35
    :cond_1
    return v2
.end method

.method public f()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lnet/time4j/engine/n0$a<",
            "TU;>;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/p;->b:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public bridge synthetic h(Lnet/time4j/engine/w;)Z
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/z;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/p;->y(Lnet/time4j/z;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public hashCode()I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/p;->b:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->hashCode()I

    .line 6
    move-result v0

    .line 7
    iget-boolean v1, p0, Lnet/time4j/p;->c:Z

    .line 9
    if-eqz v1, :cond_0

    .line 11
    const/4 v0, 0x0

    .line 12
    :cond_0
    return v0
.end method

.method public bridge synthetic j(Lnet/time4j/engine/w;)J
    .locals 2

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/z;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/p;->K(Lnet/time4j/z;)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public k()Lnet/time4j/engine/a;
    .locals 1

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    invoke-virtual {p0, v0}, Lnet/time4j/p;->X(I)Lnet/time4j/p;

    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method

.method public l()Lnet/time4j/p;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lnet/time4j/p<",
            "TU;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lnet/time4j/p;->c:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, -0x1

    .line 6
    invoke-virtual {p0, v0}, Lnet/time4j/p;->X(I)Lnet/time4j/p;

    .line 9
    move-result-object v0

    .line 10
    return-object v0

    .line 11
    :cond_0
    return-object p0
.end method

.method public r0(JLnet/time4j/z;)Lnet/time4j/p;
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JTU;)",
            "Lnet/time4j/p<",
            "TU;>;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p3

    .line 5
    if-eqz v1, :cond_f

    .line 7
    const-wide/16 v2, 0x0

    .line 9
    cmp-long v4, p1, v2

    .line 11
    if-nez v4, :cond_0

    .line 13
    return-object v0

    .line 14
    :cond_0
    const/4 v5, 0x0

    .line 15
    const/4 v6, 0x1

    .line 16
    if-gez v4, :cond_1

    .line 18
    invoke-static/range {p1 .. p2}, Lnet/time4j/base/c;->k(J)J

    .line 21
    move-result-wide v7

    .line 22
    move v4, v6

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    move-wide/from16 v7, p1

    .line 26
    move v4, v5

    .line 27
    :goto_0
    new-instance v9, Ljava/util/ArrayList;

    .line 29
    iget-object v10, v0, Lnet/time4j/p;->b:Ljava/util/List;

    .line 31
    invoke-direct {v9, v10}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 34
    invoke-static {v7, v8, v1}, Lnet/time4j/p;->t0(JLnet/time4j/z;)Lnet/time4j/engine/n0$a;

    .line 37
    move-result-object v10

    .line 38
    if-eqz v10, :cond_2

    .line 40
    invoke-virtual {v10}, Lnet/time4j/engine/n0$a;->a()J

    .line 43
    move-result-wide v7

    .line 44
    invoke-virtual {v10}, Lnet/time4j/engine/n0$a;->b()Ljava/lang/Object;

    .line 47
    move-result-object v11

    .line 48
    check-cast v11, Lnet/time4j/z;

    .line 50
    goto :goto_1

    .line 51
    :cond_2
    move-object v11, v1

    .line 52
    :goto_1
    invoke-virtual {v0}, Lnet/time4j/engine/a;->isEmpty()Z

    .line 55
    move-result v12

    .line 56
    if-eqz v12, :cond_4

    .line 58
    if-nez v10, :cond_3

    .line 60
    invoke-static {v7, v8, v11}, Lnet/time4j/engine/n0$a;->c(JLjava/lang/Object;)Lnet/time4j/engine/n0$a;

    .line 63
    move-result-object v10

    .line 64
    :cond_3
    invoke-virtual {v9, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 67
    new-instance v1, Lnet/time4j/p;

    .line 69
    invoke-direct {v1, v9, v4}, Lnet/time4j/p;-><init>(Ljava/util/List;Z)V

    .line 72
    return-object v1

    .line 73
    :cond_4
    iget-object v10, v0, Lnet/time4j/p;->b:Ljava/util/List;

    .line 75
    invoke-static {v11, v10}, Lnet/time4j/p;->J(Lnet/time4j/engine/w;Ljava/util/List;)I

    .line 78
    move-result v10

    .line 79
    iget-boolean v12, v0, Lnet/time4j/p;->c:Z

    .line 81
    if-gez v10, :cond_6

    .line 83
    if-ne v12, v4, :cond_5

    .line 85
    invoke-static {v7, v8, v11}, Lnet/time4j/engine/n0$a;->c(JLjava/lang/Object;)Lnet/time4j/engine/n0$a;

    .line 88
    move-result-object v1

    .line 89
    invoke-virtual {v9, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 92
    goto/16 :goto_7

    .line 94
    :cond_5
    invoke-static/range {p1 .. p3}, Lnet/time4j/p;->Y(JLnet/time4j/z;)Lnet/time4j/p;

    .line 97
    move-result-object v1

    .line 98
    invoke-virtual {v0, v1}, Lnet/time4j/p;->s0(Lnet/time4j/engine/n0;)Lnet/time4j/p;

    .line 101
    move-result-object v1

    .line 102
    return-object v1

    .line 103
    :cond_6
    invoke-virtual {v9, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 106
    move-result-object v13

    .line 107
    check-cast v13, Lnet/time4j/engine/n0$a;

    .line 109
    invoke-virtual {v13}, Lnet/time4j/engine/n0$a;->a()J

    .line 112
    move-result-wide v13

    .line 113
    iget-boolean v15, v0, Lnet/time4j/p;->c:Z

    .line 115
    const/16 v16, -0x1

    .line 117
    if-eqz v15, :cond_7

    .line 119
    move/from16 v15, v16

    .line 121
    :goto_2
    move-wide/from16 v17, v2

    .line 123
    goto :goto_3

    .line 124
    :cond_7
    move v15, v6

    .line 125
    goto :goto_2

    .line 126
    :goto_3
    int-to-long v2, v15

    .line 127
    invoke-static {v13, v14, v2, v3}, Lnet/time4j/base/c;->i(JJ)J

    .line 130
    move-result-wide v2

    .line 131
    if-eqz v4, :cond_8

    .line 133
    move/from16 v4, v16

    .line 135
    goto :goto_4

    .line 136
    :cond_8
    move v4, v6

    .line 137
    :goto_4
    int-to-long v13, v4

    .line 138
    invoke-static {v7, v8, v13, v14}, Lnet/time4j/base/c;->i(JJ)J

    .line 141
    move-result-wide v7

    .line 142
    invoke-static {v2, v3, v7, v8}, Lnet/time4j/base/c;->f(JJ)J

    .line 145
    move-result-wide v2

    .line 146
    cmp-long v4, v2, v17

    .line 148
    if-nez v4, :cond_9

    .line 150
    invoke-virtual {v9, v10}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 153
    goto :goto_7

    .line 154
    :cond_9
    iget-object v7, v0, Lnet/time4j/p;->b:Ljava/util/List;

    .line 156
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 159
    move-result v7

    .line 160
    if-eq v7, v6, :cond_c

    .line 162
    iget-boolean v7, v0, Lnet/time4j/p;->c:Z

    .line 164
    if-gez v4, :cond_a

    .line 166
    move v8, v6

    .line 167
    goto :goto_5

    .line 168
    :cond_a
    move v8, v5

    .line 169
    :goto_5
    if-ne v7, v8, :cond_b

    .line 171
    goto :goto_6

    .line 172
    :cond_b
    invoke-static/range {p1 .. p3}, Lnet/time4j/p;->Y(JLnet/time4j/z;)Lnet/time4j/p;

    .line 175
    move-result-object v1

    .line 176
    invoke-virtual {v0, v1}, Lnet/time4j/p;->s0(Lnet/time4j/engine/n0;)Lnet/time4j/p;

    .line 179
    move-result-object v1

    .line 180
    return-object v1

    .line 181
    :cond_c
    :goto_6
    if-gez v4, :cond_d

    .line 183
    invoke-static {v2, v3}, Lnet/time4j/base/c;->k(J)J

    .line 186
    move-result-wide v2

    .line 187
    :cond_d
    invoke-static {v2, v3, v11}, Lnet/time4j/engine/n0$a;->c(JLjava/lang/Object;)Lnet/time4j/engine/n0$a;

    .line 190
    move-result-object v1

    .line 191
    invoke-virtual {v9, v10, v1}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 194
    if-gez v4, :cond_e

    .line 196
    move v5, v6

    .line 197
    :cond_e
    move v12, v5

    .line 198
    :goto_7
    new-instance v1, Lnet/time4j/p;

    .line 200
    invoke-direct {v1, v9, v12}, Lnet/time4j/p;-><init>(Ljava/util/List;Z)V

    .line 203
    return-object v1

    .line 204
    :cond_f
    new-instance v1, Ljava/lang/NullPointerException;

    .line 206
    const-string v2, "Missing chronological unit."

    .line 208
    invoke-direct {v1, v2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 211
    throw v1
.end method

.method public s0(Lnet/time4j/engine/n0;)Lnet/time4j/p;
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/n0<",
            "+TU;>;)",
            "Lnet/time4j/p<",
            "TU;>;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    const-wide/16 v2, 0x0

    .line 7
    invoke-static/range {p0 .. p1}, Lnet/time4j/p;->W(Lnet/time4j/p;Lnet/time4j/engine/n0;)Lnet/time4j/p;

    .line 10
    move-result-object v4

    .line 11
    if-nez v4, :cond_7

    .line 13
    const/4 v4, 0x4

    .line 14
    new-array v4, v4, [J

    .line 16
    fill-array-data v4, :array_0

    .line 19
    invoke-static {v0, v4}, Lnet/time4j/p;->u0(Lnet/time4j/engine/n0;[J)Z

    .line 22
    move-result v5

    .line 23
    if-eqz v5, :cond_6

    .line 25
    invoke-static {v1, v4}, Lnet/time4j/p;->u0(Lnet/time4j/engine/n0;[J)Z

    .line 28
    move-result v5

    .line 29
    if-eqz v5, :cond_6

    .line 31
    const/4 v5, 0x0

    .line 32
    aget-wide v6, v4, v5

    .line 34
    const/4 v8, 0x1

    .line 35
    aget-wide v9, v4, v8

    .line 37
    const/4 v11, 0x2

    .line 38
    aget-wide v11, v4, v11

    .line 40
    const/4 v13, 0x3

    .line 41
    aget-wide v13, v4, v13

    .line 43
    cmp-long v4, v13, v2

    .line 45
    if-eqz v4, :cond_0

    .line 47
    move-wide v15, v2

    .line 48
    move-wide v2, v13

    .line 49
    goto :goto_0

    .line 50
    :cond_0
    cmp-long v4, v11, v2

    .line 52
    if-eqz v4, :cond_1

    .line 54
    move-wide v15, v2

    .line 55
    move-wide v2, v11

    .line 56
    goto :goto_0

    .line 57
    :cond_1
    move-wide v15, v2

    .line 58
    move-wide v2, v9

    .line 59
    :goto_0
    invoke-static {v6, v7, v2, v3}, Lnet/time4j/p;->L(JJ)Z

    .line 62
    move-result v4

    .line 63
    if-nez v4, :cond_6

    .line 65
    cmp-long v1, v6, v15

    .line 67
    if-ltz v1, :cond_2

    .line 69
    cmp-long v1, v2, v15

    .line 71
    if-gez v1, :cond_3

    .line 73
    :cond_2
    move v5, v8

    .line 74
    :cond_3
    if-eqz v5, :cond_4

    .line 76
    invoke-static {v6, v7}, Lnet/time4j/base/c;->k(J)J

    .line 79
    move-result-wide v6

    .line 80
    invoke-static {v9, v10}, Lnet/time4j/base/c;->k(J)J

    .line 83
    move-result-wide v9

    .line 84
    invoke-static {v11, v12}, Lnet/time4j/base/c;->k(J)J

    .line 87
    move-result-wide v11

    .line 88
    invoke-static {v13, v14}, Lnet/time4j/base/c;->k(J)J

    .line 91
    move-result-wide v13

    .line 92
    :cond_4
    const-wide/16 v1, 0xc

    .line 94
    div-long v3, v6, v1

    .line 96
    rem-long/2addr v6, v1

    .line 97
    cmp-long v1, v13, v15

    .line 99
    if-eqz v1, :cond_5

    .line 101
    const-wide/32 v1, 0x3b9aca00

    .line 104
    rem-long v11, v13, v1

    .line 106
    div-long v1, v13, v1

    .line 108
    move-wide v15, v11

    .line 109
    move-wide v11, v1

    .line 110
    :cond_5
    const-wide/16 v1, 0xe10

    .line 112
    div-long v13, v11, v1

    .line 114
    rem-long/2addr v11, v1

    .line 115
    const-wide/16 v1, 0x3c

    .line 117
    div-long v17, v11, v1

    .line 119
    rem-long/2addr v11, v1

    .line 120
    new-instance v1, Ljava/util/HashMap;

    .line 122
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 125
    sget-object v2, Lnet/time4j/h;->YEARS:Lnet/time4j/h;

    .line 127
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 130
    move-result-object v3

    .line 131
    invoke-virtual {v1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 134
    sget-object v2, Lnet/time4j/h;->MONTHS:Lnet/time4j/h;

    .line 136
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 139
    move-result-object v3

    .line 140
    invoke-virtual {v1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 143
    sget-object v2, Lnet/time4j/h;->DAYS:Lnet/time4j/h;

    .line 145
    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 148
    move-result-object v3

    .line 149
    invoke-virtual {v1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 152
    sget-object v2, Lnet/time4j/j;->HOURS:Lnet/time4j/j;

    .line 154
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 157
    move-result-object v3

    .line 158
    invoke-virtual {v1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 161
    sget-object v2, Lnet/time4j/j;->MINUTES:Lnet/time4j/j;

    .line 163
    invoke-static/range {v17 .. v18}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 166
    move-result-object v3

    .line 167
    invoke-virtual {v1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 170
    sget-object v2, Lnet/time4j/j;->SECONDS:Lnet/time4j/j;

    .line 172
    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 175
    move-result-object v3

    .line 176
    invoke-virtual {v1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 179
    sget-object v2, Lnet/time4j/j;->NANOS:Lnet/time4j/j;

    .line 181
    invoke-static/range {v15 .. v16}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 184
    move-result-object v3

    .line 185
    invoke-virtual {v1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 188
    invoke-static {v1, v5}, Lnet/time4j/p;->B(Ljava/util/Map;Z)Lnet/time4j/p;

    .line 191
    move-result-object v1

    .line 192
    return-object v1

    .line 193
    :cond_6
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 195
    new-instance v3, Ljava/lang/StringBuilder;

    .line 197
    const-string v4, "Mixed signs in result time span not allowed: "

    .line 199
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 202
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 205
    const-string v4, " PLUS "

    .line 207
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 210
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 213
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 216
    move-result-object v1

    .line 217
    invoke-direct {v2, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 220
    throw v2

    .line 221
    :cond_7
    return-object v4

    .line 16
    nop

    :array_0
    .array-data 8
        0x0
        0x0
        0x0
        0x0
    .end array-data
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lnet/time4j/p;->z0(I)Ljava/lang/String;

    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method

.method public v0()Lnet/time4j/p;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lnet/time4j/p<",
            "Lnet/time4j/h;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lnet/time4j/engine/a;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    sget-object v0, Lnet/time4j/p;->g:Lnet/time4j/p;

    .line 9
    return-object v0

    .line 10
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 15
    iget-object v1, p0, Lnet/time4j/p;->b:Ljava/util/List;

    .line 17
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 20
    move-result-object v1

    .line 21
    :cond_1
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    move-result v2

    .line 25
    if-eqz v2, :cond_2

    .line 27
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    move-result-object v2

    .line 31
    check-cast v2, Lnet/time4j/engine/n0$a;

    .line 33
    invoke-virtual {v2}, Lnet/time4j/engine/n0$a;->b()Ljava/lang/Object;

    .line 36
    move-result-object v3

    .line 37
    instance-of v3, v3, Lnet/time4j/h;

    .line 39
    if-eqz v3, :cond_1

    .line 41
    invoke-virtual {v2}, Lnet/time4j/engine/n0$a;->a()J

    .line 44
    move-result-wide v3

    .line 45
    const-class v5, Lnet/time4j/h;

    .line 47
    invoke-virtual {v2}, Lnet/time4j/engine/n0$a;->b()Ljava/lang/Object;

    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {v5, v2}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    move-result-object v2

    .line 55
    invoke-static {v3, v4, v2}, Lnet/time4j/engine/n0$a;->c(JLjava/lang/Object;)Lnet/time4j/engine/n0$a;

    .line 58
    move-result-object v2

    .line 59
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 62
    goto :goto_0

    .line 63
    :cond_2
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 66
    move-result v1

    .line 67
    if-eqz v1, :cond_3

    .line 69
    sget-object v0, Lnet/time4j/p;->g:Lnet/time4j/p;

    .line 71
    return-object v0

    .line 72
    :cond_3
    new-instance v1, Lnet/time4j/p;

    .line 74
    iget-boolean v2, p0, Lnet/time4j/p;->c:Z

    .line 76
    invoke-direct {v1, v0, v2}, Lnet/time4j/p;-><init>(Ljava/util/List;Z)V

    .line 79
    return-object v1
.end method

.method public x0()Lnet/time4j/p;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lnet/time4j/p<",
            "Lnet/time4j/j;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lnet/time4j/engine/a;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    sget-object v0, Lnet/time4j/p;->g:Lnet/time4j/p;

    .line 9
    return-object v0

    .line 10
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 15
    iget-object v1, p0, Lnet/time4j/p;->b:Ljava/util/List;

    .line 17
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 20
    move-result-object v1

    .line 21
    :cond_1
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    move-result v2

    .line 25
    if-eqz v2, :cond_2

    .line 27
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    move-result-object v2

    .line 31
    check-cast v2, Lnet/time4j/engine/n0$a;

    .line 33
    invoke-virtual {v2}, Lnet/time4j/engine/n0$a;->b()Ljava/lang/Object;

    .line 36
    move-result-object v3

    .line 37
    instance-of v3, v3, Lnet/time4j/j;

    .line 39
    if-eqz v3, :cond_1

    .line 41
    invoke-virtual {v2}, Lnet/time4j/engine/n0$a;->a()J

    .line 44
    move-result-wide v3

    .line 45
    const-class v5, Lnet/time4j/j;

    .line 47
    invoke-virtual {v2}, Lnet/time4j/engine/n0$a;->b()Ljava/lang/Object;

    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {v5, v2}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    move-result-object v2

    .line 55
    invoke-static {v3, v4, v2}, Lnet/time4j/engine/n0$a;->c(JLjava/lang/Object;)Lnet/time4j/engine/n0$a;

    .line 58
    move-result-object v2

    .line 59
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 62
    goto :goto_0

    .line 63
    :cond_2
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 66
    move-result v1

    .line 67
    if-eqz v1, :cond_3

    .line 69
    sget-object v0, Lnet/time4j/p;->g:Lnet/time4j/p;

    .line 71
    return-object v0

    .line 72
    :cond_3
    new-instance v1, Lnet/time4j/p;

    .line 74
    iget-boolean v2, p0, Lnet/time4j/p;->c:Z

    .line 76
    invoke-direct {v1, v0, v2}, Lnet/time4j/p;-><init>(Ljava/util/List;Z)V

    .line 79
    return-object v1
.end method

.method public y(Lnet/time4j/z;)Z
    .locals 7

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    invoke-direct {p0, p1}, Lnet/time4j/p;->U(Lnet/time4j/z;)Z

    .line 8
    move-result v1

    .line 9
    iget-object v2, p0, Lnet/time4j/p;->b:Ljava/util/List;

    .line 11
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 14
    move-result v2

    .line 15
    move v3, v0

    .line 16
    :goto_0
    if-ge v3, v2, :cond_3

    .line 18
    iget-object v4, p0, Lnet/time4j/p;->b:Ljava/util/List;

    .line 20
    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    move-result-object v4

    .line 24
    check-cast v4, Lnet/time4j/engine/n0$a;

    .line 26
    invoke-virtual {v4}, Lnet/time4j/engine/n0$a;->b()Ljava/lang/Object;

    .line 29
    move-result-object v5

    .line 30
    check-cast v5, Lnet/time4j/z;

    .line 32
    invoke-virtual {v5, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 35
    move-result v6

    .line 36
    if-nez v6, :cond_2

    .line 38
    if-eqz v1, :cond_1

    .line 40
    invoke-direct {p0, v5}, Lnet/time4j/p;->U(Lnet/time4j/z;)Z

    .line 43
    move-result v5

    .line 44
    if-eqz v5, :cond_1

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 49
    goto :goto_0

    .line 50
    :cond_2
    :goto_1
    invoke-virtual {v4}, Lnet/time4j/engine/n0$a;->a()J

    .line 53
    move-result-wide v1

    .line 54
    const-wide/16 v3, 0x0

    .line 56
    cmp-long p1, v1, v3

    .line 58
    if-lez p1, :cond_3

    .line 60
    const/4 p1, 0x1

    .line 61
    return p1

    .line 62
    :cond_3
    return v0
.end method

.method public y0()Lnet/time4j/p;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lnet/time4j/p<",
            "Lnet/time4j/j;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lnet/time4j/engine/a;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    sget-object v0, Lnet/time4j/p;->g:Lnet/time4j/p;

    .line 9
    return-object v0

    .line 10
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 15
    iget-object v1, p0, Lnet/time4j/p;->b:Ljava/util/List;

    .line 17
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 20
    move-result-object v1

    .line 21
    const-wide/16 v2, 0x0

    .line 23
    move-wide v4, v2

    .line 24
    :cond_1
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    move-result v6

    .line 28
    if-eqz v6, :cond_3

    .line 30
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    move-result-object v6

    .line 34
    check-cast v6, Lnet/time4j/engine/n0$a;

    .line 36
    invoke-virtual {v6}, Lnet/time4j/engine/n0$a;->b()Ljava/lang/Object;

    .line 39
    move-result-object v7

    .line 40
    instance-of v7, v7, Lnet/time4j/j;

    .line 42
    if-eqz v7, :cond_2

    .line 44
    invoke-virtual {v6}, Lnet/time4j/engine/n0$a;->a()J

    .line 47
    move-result-wide v7

    .line 48
    const-class v9, Lnet/time4j/j;

    .line 50
    invoke-virtual {v6}, Lnet/time4j/engine/n0$a;->b()Ljava/lang/Object;

    .line 53
    move-result-object v6

    .line 54
    invoke-virtual {v9, v6}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    move-result-object v6

    .line 58
    invoke-static {v7, v8, v6}, Lnet/time4j/engine/n0$a;->c(JLjava/lang/Object;)Lnet/time4j/engine/n0$a;

    .line 61
    move-result-object v6

    .line 62
    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 65
    goto :goto_0

    .line 66
    :cond_2
    invoke-virtual {v6}, Lnet/time4j/engine/n0$a;->b()Ljava/lang/Object;

    .line 69
    move-result-object v7

    .line 70
    check-cast v7, Lnet/time4j/z;

    .line 72
    sget-object v8, Lnet/time4j/h;->DAYS:Lnet/time4j/h;

    .line 74
    invoke-virtual {v7, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 77
    move-result v7

    .line 78
    if-eqz v7, :cond_1

    .line 80
    invoke-virtual {v6}, Lnet/time4j/engine/n0$a;->a()J

    .line 83
    move-result-wide v4

    .line 84
    const-wide/16 v6, 0x18

    .line 86
    invoke-static {v4, v5, v6, v7}, Lnet/time4j/base/c;->i(JJ)J

    .line 89
    move-result-wide v4

    .line 90
    goto :goto_0

    .line 91
    :cond_3
    cmp-long v1, v4, v2

    .line 93
    if-eqz v1, :cond_6

    .line 95
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 98
    move-result v1

    .line 99
    const/4 v2, 0x0

    .line 100
    :goto_1
    if-ge v2, v1, :cond_5

    .line 102
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 105
    move-result-object v3

    .line 106
    check-cast v3, Lnet/time4j/engine/n0$a;

    .line 108
    invoke-virtual {v3}, Lnet/time4j/engine/n0$a;->b()Ljava/lang/Object;

    .line 111
    move-result-object v6

    .line 112
    sget-object v7, Lnet/time4j/j;->HOURS:Lnet/time4j/j;

    .line 114
    if-ne v6, v7, :cond_4

    .line 116
    invoke-virtual {v3}, Lnet/time4j/engine/n0$a;->a()J

    .line 119
    move-result-wide v8

    .line 120
    invoke-static {v8, v9, v4, v5}, Lnet/time4j/base/c;->f(JJ)J

    .line 123
    move-result-wide v3

    .line 124
    invoke-static {v3, v4, v7}, Lnet/time4j/engine/n0$a;->c(JLjava/lang/Object;)Lnet/time4j/engine/n0$a;

    .line 127
    move-result-object v1

    .line 128
    invoke-virtual {v0, v2, v1}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 131
    goto :goto_2

    .line 132
    :cond_4
    add-int/lit8 v2, v2, 0x1

    .line 134
    goto :goto_1

    .line 135
    :cond_5
    sget-object v1, Lnet/time4j/j;->HOURS:Lnet/time4j/j;

    .line 137
    invoke-static {v4, v5, v1}, Lnet/time4j/engine/n0$a;->c(JLjava/lang/Object;)Lnet/time4j/engine/n0$a;

    .line 140
    move-result-object v1

    .line 141
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 144
    goto :goto_2

    .line 145
    :cond_6
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 148
    move-result v1

    .line 149
    if-eqz v1, :cond_7

    .line 151
    sget-object v0, Lnet/time4j/p;->g:Lnet/time4j/p;

    .line 153
    return-object v0

    .line 154
    :cond_7
    :goto_2
    new-instance v1, Lnet/time4j/p;

    .line 156
    iget-boolean v2, p0, Lnet/time4j/p;->c:Z

    .line 158
    invoke-direct {v1, v0, v2}, Lnet/time4j/p;-><init>(Ljava/util/List;Z)V

    .line 161
    return-object v1
.end method
