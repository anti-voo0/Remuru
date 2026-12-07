.class public final Lnet/time4j/calendar/MinguoCalendar;
.super Lnet/time4j/engine/n;
.source "MinguoCalendar.java"

# interfaces
.implements Lnet/time4j/format/h;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lnet/time4j/calendar/MinguoCalendar$SPX;,
        Lnet/time4j/calendar/MinguoCalendar$c;,
        Lnet/time4j/calendar/MinguoCalendar$d;,
        Lnet/time4j/calendar/MinguoCalendar$b;,
        Lnet/time4j/calendar/MinguoCalendar$e;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lnet/time4j/engine/n<",
        "Lnet/time4j/h;",
        "Lnet/time4j/calendar/MinguoCalendar;",
        ">;",
        "Lnet/time4j/format/h;"
    }
.end annotation

.annotation runtime Lnet/time4j/format/c;
    value = "roc"
.end annotation


# static fields
.field public static final a:Lnet/time4j/engine/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/engine/q<",
            "Lnet/time4j/calendar/e0;",
            ">;"
        }
    .end annotation

    .annotation runtime Lnet/time4j/engine/d0;
        format = "G"
    .end annotation
.end field

.field public static final b:Lnet/time4j/calendar/o0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/calendar/o0<",
            "Ljava/lang/Integer;",
            "Lnet/time4j/calendar/MinguoCalendar;",
            ">;"
        }
    .end annotation

    .annotation runtime Lnet/time4j/engine/d0;
        format = "y"
    .end annotation
.end field

.field public static final c:Lnet/time4j/calendar/o0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/calendar/o0<",
            "Lnet/time4j/e0;",
            "Lnet/time4j/calendar/MinguoCalendar;",
            ">;"
        }
    .end annotation

    .annotation runtime Lnet/time4j/engine/d0;
        alt = "L"
        format = "M"
    .end annotation
.end field

.field public static final d:Lnet/time4j/calendar/o0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/calendar/o0<",
            "Ljava/lang/Integer;",
            "Lnet/time4j/calendar/MinguoCalendar;",
            ">;"
        }
    .end annotation

    .annotation runtime Lnet/time4j/engine/d0;
        format = "d"
    .end annotation
.end field

.field public static final e:Lnet/time4j/calendar/o0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/calendar/o0<",
            "Ljava/lang/Integer;",
            "Lnet/time4j/calendar/MinguoCalendar;",
            ">;"
        }
    .end annotation

    .annotation runtime Lnet/time4j/engine/d0;
        format = "D"
    .end annotation
.end field

.field public static final f:Lnet/time4j/calendar/o0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/calendar/o0<",
            "Lnet/time4j/g1;",
            "Lnet/time4j/calendar/MinguoCalendar;",
            ">;"
        }
    .end annotation

    .annotation runtime Lnet/time4j/engine/d0;
        format = "E"
    .end annotation
.end field

.field private static final g:Lnet/time4j/calendar/r0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/calendar/r0<",
            "Lnet/time4j/calendar/MinguoCalendar;",
            ">;"
        }
    .end annotation
.end field

.field public static final h:Lnet/time4j/calendar/g0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/calendar/g0<",
            "Lnet/time4j/calendar/MinguoCalendar;",
            ">;"
        }
    .end annotation

    .annotation runtime Lnet/time4j/engine/d0;
        format = "F"
    .end annotation
.end field

.field private static final i:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Object;",
            "Lnet/time4j/engine/q<",
            "*>;>;"
        }
    .end annotation
.end field

.field private static final j:Lnet/time4j/calendar/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/calendar/o<",
            "Lnet/time4j/calendar/MinguoCalendar;",
            ">;"
        }
    .end annotation
.end field

.field private static final k:Lnet/time4j/engine/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/engine/j0<",
            "Lnet/time4j/h;",
            "Lnet/time4j/calendar/MinguoCalendar;",
            ">;"
        }
    .end annotation
.end field

.field private static final serialVersionUID:J = -0x5bfc0fcc27089a3aL


# instance fields
.field private final iso:Lnet/time4j/l0;


# direct methods
.method static constructor <clinit>()V
    .locals 14

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/calendar/service/i;

    .line 3
    const-string v1, "ERA"

    .line 5
    const-class v2, Lnet/time4j/calendar/MinguoCalendar;

    .line 7
    const-class v3, Lnet/time4j/calendar/e0;

    .line 9
    const/16 v4, 0x47

    .line 11
    invoke-direct {v0, v1, v2, v3, v4}, Lnet/time4j/calendar/service/i;-><init>(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;C)V

    .line 14
    sput-object v0, Lnet/time4j/calendar/MinguoCalendar;->a:Lnet/time4j/engine/q;

    .line 16
    new-instance v5, Lnet/time4j/calendar/service/j;

    .line 18
    const v9, 0x3b9ac288

    .line 21
    const/16 v10, 0x79

    .line 23
    const-string v6, "YEAR_OF_ERA"

    .line 25
    const-class v7, Lnet/time4j/calendar/MinguoCalendar;

    .line 27
    const/4 v8, 0x1

    .line 28
    const/4 v11, 0x0

    .line 29
    const/4 v12, 0x0

    .line 30
    invoke-direct/range {v5 .. v12}, Lnet/time4j/calendar/service/j;-><init>(Ljava/lang/String;Ljava/lang/Class;IICLnet/time4j/engine/v;Lnet/time4j/engine/v;)V

    .line 33
    sput-object v5, Lnet/time4j/calendar/MinguoCalendar;->b:Lnet/time4j/calendar/o0;

    .line 35
    new-instance v1, Lnet/time4j/calendar/service/i;

    .line 37
    const/16 v3, 0x4d

    .line 39
    const-string v4, "MONTH_OF_YEAR"

    .line 41
    const-class v6, Lnet/time4j/e0;

    .line 43
    invoke-direct {v1, v4, v2, v6, v3}, Lnet/time4j/calendar/service/i;-><init>(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;C)V

    .line 46
    sput-object v1, Lnet/time4j/calendar/MinguoCalendar;->c:Lnet/time4j/calendar/o0;

    .line 48
    new-instance v7, Lnet/time4j/calendar/service/j;

    .line 50
    const-class v9, Lnet/time4j/calendar/MinguoCalendar;

    .line 52
    const/4 v10, 0x1

    .line 53
    const-string v8, "DAY_OF_MONTH"

    .line 55
    const/16 v11, 0x1f

    .line 57
    const/16 v12, 0x64

    .line 59
    invoke-direct/range {v7 .. v12}, Lnet/time4j/calendar/service/j;-><init>(Ljava/lang/String;Ljava/lang/Class;IIC)V

    .line 62
    sput-object v7, Lnet/time4j/calendar/MinguoCalendar;->d:Lnet/time4j/calendar/o0;

    .line 64
    new-instance v8, Lnet/time4j/calendar/service/j;

    .line 66
    const-class v10, Lnet/time4j/calendar/MinguoCalendar;

    .line 68
    const/4 v11, 0x1

    .line 69
    const-string v9, "DAY_OF_YEAR"

    .line 71
    const/16 v12, 0x16d

    .line 73
    const/16 v13, 0x44

    .line 75
    invoke-direct/range {v8 .. v13}, Lnet/time4j/calendar/service/j;-><init>(Ljava/lang/String;Ljava/lang/Class;IIC)V

    .line 78
    sput-object v8, Lnet/time4j/calendar/MinguoCalendar;->e:Lnet/time4j/calendar/o0;

    .line 80
    new-instance v3, Lnet/time4j/calendar/service/k;

    .line 82
    invoke-static {}, Lnet/time4j/calendar/MinguoCalendar;->B0()Lnet/time4j/i1;

    .line 85
    move-result-object v4

    .line 86
    invoke-direct {v3, v2, v4}, Lnet/time4j/calendar/service/k;-><init>(Ljava/lang/Class;Lnet/time4j/i1;)V

    .line 89
    sput-object v3, Lnet/time4j/calendar/MinguoCalendar;->f:Lnet/time4j/calendar/o0;

    .line 91
    new-instance v4, Lnet/time4j/calendar/r0;

    .line 93
    invoke-direct {v4, v2, v7, v3}, Lnet/time4j/calendar/r0;-><init>(Ljava/lang/Class;Lnet/time4j/engine/q;Lnet/time4j/engine/q;)V

    .line 96
    sput-object v4, Lnet/time4j/calendar/MinguoCalendar;->g:Lnet/time4j/calendar/r0;

    .line 98
    sput-object v4, Lnet/time4j/calendar/MinguoCalendar;->h:Lnet/time4j/calendar/g0;

    .line 100
    new-instance v6, Ljava/util/HashMap;

    .line 102
    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    .line 105
    invoke-virtual {v6, v0, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 108
    invoke-virtual {v6, v5, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 111
    invoke-virtual {v6, v1, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    invoke-static {v6}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 117
    move-result-object v6

    .line 118
    sput-object v6, Lnet/time4j/calendar/MinguoCalendar;->i:Ljava/util/Map;

    .line 120
    new-instance v6, Lnet/time4j/calendar/MinguoCalendar$e;

    .line 122
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 125
    sput-object v6, Lnet/time4j/calendar/MinguoCalendar;->j:Lnet/time4j/calendar/o;

    .line 127
    new-instance v9, Lnet/time4j/calendar/MinguoCalendar$c;

    .line 129
    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    .line 132
    const-class v10, Lnet/time4j/h;

    .line 134
    invoke-static {v10, v2, v9, v6}, Lnet/time4j/engine/j0$c;->m(Ljava/lang/Class;Ljava/lang/Class;Lnet/time4j/engine/u;Lnet/time4j/engine/l;)Lnet/time4j/engine/j0$c;

    .line 137
    move-result-object v9

    .line 138
    invoke-static {v0}, Lnet/time4j/calendar/MinguoCalendar$b;->l(Lnet/time4j/engine/q;)Lnet/time4j/calendar/MinguoCalendar$b;

    .line 141
    move-result-object v10

    .line 142
    invoke-virtual {v9, v0, v10}, Lnet/time4j/engine/j0$c;->f(Lnet/time4j/engine/q;Lnet/time4j/engine/a0;)Lnet/time4j/engine/j0$c;

    .line 145
    invoke-static {v5}, Lnet/time4j/calendar/MinguoCalendar$b;->l(Lnet/time4j/engine/q;)Lnet/time4j/calendar/MinguoCalendar$b;

    .line 148
    move-result-object v0

    .line 149
    sget-object v10, Lnet/time4j/h;->YEARS:Lnet/time4j/h;

    .line 151
    invoke-virtual {v9, v5, v0, v10}, Lnet/time4j/engine/j0$c;->g(Lnet/time4j/engine/q;Lnet/time4j/engine/a0;Ljava/lang/Object;)Lnet/time4j/engine/j0$c;

    .line 154
    invoke-static {v1}, Lnet/time4j/calendar/MinguoCalendar$b;->l(Lnet/time4j/engine/q;)Lnet/time4j/calendar/MinguoCalendar$b;

    .line 157
    move-result-object v0

    .line 158
    sget-object v5, Lnet/time4j/h;->MONTHS:Lnet/time4j/h;

    .line 160
    invoke-virtual {v9, v1, v0, v5}, Lnet/time4j/engine/j0$c;->g(Lnet/time4j/engine/q;Lnet/time4j/engine/a0;Ljava/lang/Object;)Lnet/time4j/engine/j0$c;

    .line 163
    sget-object v0, Lnet/time4j/calendar/d;->a:Lnet/time4j/engine/q;

    .line 165
    new-instance v1, Lnet/time4j/calendar/l0;

    .line 167
    invoke-direct {v1, v6, v8}, Lnet/time4j/calendar/l0;-><init>(Lnet/time4j/engine/l;Lnet/time4j/engine/q;)V

    .line 170
    invoke-virtual {v9, v0, v1}, Lnet/time4j/engine/j0$c;->f(Lnet/time4j/engine/q;Lnet/time4j/engine/a0;)Lnet/time4j/engine/j0$c;

    .line 173
    invoke-static {v7}, Lnet/time4j/calendar/MinguoCalendar$b;->l(Lnet/time4j/engine/q;)Lnet/time4j/calendar/MinguoCalendar$b;

    .line 176
    move-result-object v0

    .line 177
    sget-object v1, Lnet/time4j/h;->DAYS:Lnet/time4j/h;

    .line 179
    invoke-virtual {v9, v7, v0, v1}, Lnet/time4j/engine/j0$c;->g(Lnet/time4j/engine/q;Lnet/time4j/engine/a0;Ljava/lang/Object;)Lnet/time4j/engine/j0$c;

    .line 182
    invoke-static {v8}, Lnet/time4j/calendar/MinguoCalendar$b;->l(Lnet/time4j/engine/q;)Lnet/time4j/calendar/MinguoCalendar$b;

    .line 185
    move-result-object v0

    .line 186
    invoke-virtual {v9, v8, v0, v1}, Lnet/time4j/engine/j0$c;->g(Lnet/time4j/engine/q;Lnet/time4j/engine/a0;Ljava/lang/Object;)Lnet/time4j/engine/j0$c;

    .line 189
    new-instance v0, Lnet/time4j/calendar/s0;

    .line 191
    invoke-static {}, Lnet/time4j/calendar/MinguoCalendar;->B0()Lnet/time4j/i1;

    .line 194
    move-result-object v5

    .line 195
    new-instance v6, Lnet/time4j/calendar/MinguoCalendar$a;

    .line 197
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 200
    invoke-direct {v0, v5, v6}, Lnet/time4j/calendar/s0;-><init>(Lnet/time4j/i1;Lnet/time4j/engine/t;)V

    .line 203
    invoke-virtual {v9, v3, v0, v1}, Lnet/time4j/engine/j0$c;->g(Lnet/time4j/engine/q;Lnet/time4j/engine/a0;Ljava/lang/Object;)Lnet/time4j/engine/j0$c;

    .line 206
    new-instance v0, Lnet/time4j/calendar/r0$a;

    .line 208
    invoke-direct {v0, v4}, Lnet/time4j/calendar/r0$a;-><init>(Lnet/time4j/calendar/r0;)V

    .line 211
    invoke-virtual {v9, v4, v0}, Lnet/time4j/engine/j0$c;->f(Lnet/time4j/engine/q;Lnet/time4j/engine/a0;)Lnet/time4j/engine/j0$c;

    .line 214
    new-instance v0, Lnet/time4j/calendar/d$h;

    .line 216
    invoke-static {}, Lnet/time4j/calendar/MinguoCalendar;->B0()Lnet/time4j/i1;

    .line 219
    move-result-object v1

    .line 220
    invoke-direct {v0, v2, v7, v8, v1}, Lnet/time4j/calendar/d$h;-><init>(Ljava/lang/Class;Lnet/time4j/engine/q;Lnet/time4j/engine/q;Lnet/time4j/i1;)V

    .line 223
    invoke-virtual {v9, v0}, Lnet/time4j/engine/j0$c;->h(Lnet/time4j/engine/s;)Lnet/time4j/engine/j0$c;

    .line 226
    invoke-static {v9}, Lnet/time4j/calendar/MinguoCalendar;->L0(Lnet/time4j/engine/j0$c;)V

    .line 229
    invoke-virtual {v9}, Lnet/time4j/engine/j0$c;->k()Lnet/time4j/engine/j0;

    .line 232
    move-result-object v0

    .line 233
    sput-object v0, Lnet/time4j/calendar/MinguoCalendar;->k:Lnet/time4j/engine/j0;

    .line 235
    return-void
.end method

.method private constructor <init>(Lnet/time4j/l0;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Lnet/time4j/engine/n;-><init>()V

    .line 3
    iput-object p1, p0, Lnet/time4j/calendar/MinguoCalendar;->iso:Lnet/time4j/l0;

    return-void
.end method

.method synthetic constructor <init>(Lnet/time4j/l0;Lnet/time4j/calendar/MinguoCalendar$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lnet/time4j/calendar/MinguoCalendar;-><init>(Lnet/time4j/l0;)V

    return-void
.end method

.method public static B0()Lnet/time4j/i1;
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/g1;->SUNDAY:Lnet/time4j/g1;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Lnet/time4j/i1;->l(Lnet/time4j/g1;I)Lnet/time4j/i1;

    .line 7
    move-result-object v0

    .line 8
    return-object v0
.end method

.method public static F0(Lnet/time4j/calendar/e0;III)Z
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/MinguoCalendar;->j:Lnet/time4j/calendar/o;

    .line 3
    invoke-interface {v0, p0, p1, p2, p3}, Lnet/time4j/calendar/o;->d(Lnet/time4j/engine/j;III)Z

    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public static I0()Lnet/time4j/calendar/MinguoCalendar;
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Lnet/time4j/w0;->g()Lnet/time4j/k1;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lnet/time4j/calendar/MinguoCalendar;->k:Lnet/time4j/engine/j0;

    .line 7
    invoke-virtual {v0, v1}, Lnet/time4j/k1;->f(Lnet/time4j/engine/x;)Lnet/time4j/engine/r;

    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lnet/time4j/calendar/MinguoCalendar;

    .line 13
    return-object v0
.end method

.method public static J0(Lnet/time4j/calendar/e0;III)Lnet/time4j/calendar/MinguoCalendar;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Lnet/time4j/calendar/MinguoCalendar;->P0(Lnet/time4j/calendar/e0;I)I

    .line 4
    move-result p0

    .line 5
    invoke-static {p0, p2, p3}, Lnet/time4j/l0;->x1(III)Lnet/time4j/l0;

    .line 8
    move-result-object p0

    .line 9
    new-instance p1, Lnet/time4j/calendar/MinguoCalendar;

    .line 11
    invoke-direct {p1, p0}, Lnet/time4j/calendar/MinguoCalendar;-><init>(Lnet/time4j/l0;)V

    .line 14
    return-object p1
.end method

.method public static K0(Lnet/time4j/calendar/e0;ILnet/time4j/e0;I)Lnet/time4j/calendar/MinguoCalendar;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p2}, Lnet/time4j/e0;->h()I

    .line 4
    move-result p2

    .line 5
    invoke-static {p0, p1, p2, p3}, Lnet/time4j/calendar/MinguoCalendar;->J0(Lnet/time4j/calendar/e0;III)Lnet/time4j/calendar/MinguoCalendar;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method private static L0(Lnet/time4j/engine/j0$c;)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/j0$c<",
            "Lnet/time4j/h;",
            "Lnet/time4j/calendar/MinguoCalendar;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/h;->MILLENNIA:Lnet/time4j/h;

    .line 3
    sget-object v1, Lnet/time4j/h;->MONTHS:Lnet/time4j/h;

    .line 5
    invoke-static {v0, v1}, Ljava/util/EnumSet;->range(Ljava/lang/Enum;Ljava/lang/Enum;)Ljava/util/EnumSet;

    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Lnet/time4j/h;->WEEKS:Lnet/time4j/h;

    .line 11
    sget-object v2, Lnet/time4j/h;->DAYS:Lnet/time4j/h;

    .line 13
    invoke-static {v1, v2}, Ljava/util/EnumSet;->range(Ljava/lang/Enum;Ljava/lang/Enum;)Ljava/util/EnumSet;

    .line 16
    move-result-object v1

    .line 17
    invoke-static {}, Lnet/time4j/h;->values()[Lnet/time4j/h;

    .line 20
    move-result-object v2

    .line 21
    array-length v3, v2

    .line 22
    const/4 v4, 0x0

    .line 23
    :goto_0
    if-ge v4, v3, :cond_1

    .line 25
    aget-object v6, v2, v4

    .line 27
    new-instance v7, Lnet/time4j/calendar/MinguoCalendar$d;

    .line 29
    invoke-direct {v7, v6}, Lnet/time4j/calendar/MinguoCalendar$d;-><init>(Lnet/time4j/h;)V

    .line 32
    invoke-interface {v6}, Lnet/time4j/engine/w;->getLength()D

    .line 35
    move-result-wide v8

    .line 36
    sget-object v5, Lnet/time4j/h;->WEEKS:Lnet/time4j/h;

    .line 38
    invoke-virtual {v6, v5}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 41
    move-result v5

    .line 42
    if-gez v5, :cond_0

    .line 44
    move-object v10, v0

    .line 45
    :goto_1
    move-object v5, p0

    .line 46
    goto :goto_2

    .line 47
    :cond_0
    move-object v10, v1

    .line 48
    goto :goto_1

    .line 49
    :goto_2
    invoke-virtual/range {v5 .. v10}, Lnet/time4j/engine/j0$c;->j(Ljava/lang/Object;Lnet/time4j/engine/o0;DLjava/util/Set;)Lnet/time4j/engine/j0$c;

    .line 52
    add-int/lit8 v4, v4, 0x1

    .line 54
    move-object p0, v5

    .line 55
    goto :goto_0

    .line 56
    :cond_1
    return-void
.end method

.method private static P0(Lnet/time4j/calendar/e0;I)I
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/e0;->ROC:Lnet/time4j/calendar/e0;

    .line 3
    if-ne p0, v0, :cond_0

    .line 5
    const/16 p0, 0x777

    .line 7
    invoke-static {p1, p0}, Lnet/time4j/base/c;->e(II)I

    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    const/16 p0, 0x778

    .line 14
    invoke-static {p0, p1}, Lnet/time4j/base/c;->l(II)I

    .line 17
    move-result p0

    .line 18
    return p0
.end method

.method static synthetic k0()Lnet/time4j/calendar/o;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/MinguoCalendar;->j:Lnet/time4j/calendar/o;

    .line 3
    return-object v0
.end method

.method static synthetic q0(Lnet/time4j/calendar/e0;I)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Lnet/time4j/calendar/MinguoCalendar;->P0(Lnet/time4j/calendar/e0;I)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static synthetic r0(Lnet/time4j/calendar/MinguoCalendar;)Lnet/time4j/l0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lnet/time4j/calendar/MinguoCalendar;->iso:Lnet/time4j/l0;

    .line 3
    return-object p0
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

.method static synthetic s0()Ljava/util/Map;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/MinguoCalendar;->i:Ljava/util/Map;

    .line 3
    return-object v0
.end method

.method static synthetic t0()Lnet/time4j/engine/j0;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/MinguoCalendar;->k:Lnet/time4j/engine/j0;

    .line 3
    return-object v0
.end method

.method private writeReplace()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/calendar/MinguoCalendar$SPX;

    .line 3
    invoke-direct {v0, p0}, Lnet/time4j/calendar/MinguoCalendar$SPX;-><init>(Ljava/lang/Object;)V

    .line 6
    return-object v0
.end method

.method public static x0()Lnet/time4j/engine/j0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lnet/time4j/engine/j0<",
            "Lnet/time4j/h;",
            "Lnet/time4j/calendar/MinguoCalendar;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/MinguoCalendar;->k:Lnet/time4j/engine/j0;

    .line 3
    return-object v0
.end method


# virtual methods
.method protected A()Lnet/time4j/engine/r;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method public A0()I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/calendar/MinguoCalendar;->iso:Lnet/time4j/l0;

    .line 3
    sget-object v1, Lnet/time4j/l0;->x:Lnet/time4j/q0;

    .line 5
    invoke-virtual {v0, v1}, Lnet/time4j/engine/r;->v(Lnet/time4j/engine/q;)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/lang/Integer;

    .line 11
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 14
    move-result v0

    .line 15
    return v0
.end method

.method public C0()Lnet/time4j/calendar/e0;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/calendar/MinguoCalendar;->iso:Lnet/time4j/l0;

    .line 3
    invoke-virtual {v0}, Lnet/time4j/l0;->l()I

    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x778

    .line 9
    if-ge v0, v1, :cond_0

    .line 11
    sget-object v0, Lnet/time4j/calendar/e0;->BEFORE_ROC:Lnet/time4j/calendar/e0;

    .line 13
    return-object v0

    .line 14
    :cond_0
    sget-object v0, Lnet/time4j/calendar/e0;->ROC:Lnet/time4j/calendar/e0;

    .line 16
    return-object v0
.end method

.method public D0()Lnet/time4j/e0;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/calendar/MinguoCalendar;->iso:Lnet/time4j/l0;

    .line 3
    invoke-virtual {v0}, Lnet/time4j/l0;->u()I

    .line 6
    move-result v0

    .line 7
    invoke-static {v0}, Lnet/time4j/e0;->n(I)Lnet/time4j/e0;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public E0()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/calendar/MinguoCalendar;->iso:Lnet/time4j/l0;

    .line 3
    invoke-virtual {v0}, Lnet/time4j/l0;->n1()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public G0()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/calendar/MinguoCalendar;->iso:Lnet/time4j/l0;

    .line 3
    invoke-virtual {v0}, Lnet/time4j/l0;->q1()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public H0()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/calendar/MinguoCalendar;->iso:Lnet/time4j/l0;

    .line 3
    invoke-virtual {v0}, Lnet/time4j/l0;->s1()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method protected M()Lnet/time4j/engine/j0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lnet/time4j/engine/j0<",
            "Lnet/time4j/h;",
            "Lnet/time4j/calendar/MinguoCalendar;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/MinguoCalendar;->k:Lnet/time4j/engine/j0;

    .line 3
    return-object v0
.end method

.method O0()Lnet/time4j/l0;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/calendar/MinguoCalendar;->iso:Lnet/time4j/l0;

    .line 3
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .prologue
    .line 1
    if-ne p0, p1, :cond_0

    .line 3
    const/4 p1, 0x1

    .line 4
    return p1

    .line 5
    :cond_0
    instance-of v0, p1, Lnet/time4j/calendar/MinguoCalendar;

    .line 7
    if-eqz v0, :cond_1

    .line 9
    check-cast p1, Lnet/time4j/calendar/MinguoCalendar;

    .line 11
    iget-object v0, p0, Lnet/time4j/calendar/MinguoCalendar;->iso:Lnet/time4j/l0;

    .line 13
    iget-object p1, p1, Lnet/time4j/calendar/MinguoCalendar;->iso:Lnet/time4j/l0;

    .line 15
    invoke-virtual {v0, p1}, Lnet/time4j/l0;->equals(Ljava/lang/Object;)Z

    .line 18
    move-result p1

    .line 19
    return p1

    .line 20
    :cond_1
    const/4 p1, 0x0

    .line 21
    return p1
.end method

.method public hashCode()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/calendar/MinguoCalendar;->iso:Lnet/time4j/l0;

    .line 3
    invoke-virtual {v0}, Lnet/time4j/l0;->hashCode()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public l()I
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lnet/time4j/calendar/MinguoCalendar;->C0()Lnet/time4j/calendar/e0;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lnet/time4j/calendar/e0;->ROC:Lnet/time4j/calendar/e0;

    .line 7
    if-ne v0, v1, :cond_0

    .line 9
    iget-object v0, p0, Lnet/time4j/calendar/MinguoCalendar;->iso:Lnet/time4j/l0;

    .line 11
    invoke-virtual {v0}, Lnet/time4j/l0;->l()I

    .line 14
    move-result v0

    .line 15
    add-int/lit16 v0, v0, -0x777

    .line 17
    return v0

    .line 18
    :cond_0
    iget-object v0, p0, Lnet/time4j/calendar/MinguoCalendar;->iso:Lnet/time4j/l0;

    .line 20
    invoke-virtual {v0}, Lnet/time4j/l0;->l()I

    .line 23
    move-result v0

    .line 24
    rsub-int v0, v0, 0x778

    .line 26
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const/16 v1, 0x20

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 8
    invoke-virtual {p0}, Lnet/time4j/calendar/MinguoCalendar;->C0()Lnet/time4j/calendar/e0;

    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 15
    const/16 v1, 0x2d

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 20
    invoke-virtual {p0}, Lnet/time4j/calendar/MinguoCalendar;->l()I

    .line 23
    move-result v2

    .line 24
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 30
    invoke-virtual {p0}, Lnet/time4j/calendar/MinguoCalendar;->D0()Lnet/time4j/e0;

    .line 33
    move-result-object v2

    .line 34
    invoke-virtual {v2}, Lnet/time4j/e0;->h()I

    .line 37
    move-result v2

    .line 38
    const/16 v3, 0x30

    .line 40
    const/16 v4, 0xa

    .line 42
    if-ge v2, v4, :cond_0

    .line 44
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 47
    :cond_0
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 53
    iget-object v1, p0, Lnet/time4j/calendar/MinguoCalendar;->iso:Lnet/time4j/l0;

    .line 55
    invoke-virtual {v1}, Lnet/time4j/l0;->w()I

    .line 58
    move-result v1

    .line 59
    if-ge v1, v4, :cond_1

    .line 61
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 64
    :cond_1
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 67
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    move-result-object v0

    .line 71
    return-object v0
.end method

.method public u0(Lnet/time4j/m0;)Lnet/time4j/u;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/m0;",
            ")",
            "Lnet/time4j/u<",
            "Lnet/time4j/calendar/MinguoCalendar;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Lnet/time4j/u;->g(Lnet/time4j/engine/n;Lnet/time4j/m0;)Lnet/time4j/u;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public v0(II)Lnet/time4j/u;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Lnet/time4j/u<",
            "Lnet/time4j/calendar/MinguoCalendar;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1, p2}, Lnet/time4j/m0;->g1(II)Lnet/time4j/m0;

    .line 4
    move-result-object p1

    .line 5
    invoke-static {p0, p1}, Lnet/time4j/u;->g(Lnet/time4j/engine/n;Lnet/time4j/m0;)Lnet/time4j/u;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public w()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/calendar/MinguoCalendar;->iso:Lnet/time4j/l0;

    .line 3
    invoke-virtual {v0}, Lnet/time4j/l0;->w()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method protected y0()Lnet/time4j/calendar/MinguoCalendar;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method protected z()Lnet/time4j/engine/x;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/MinguoCalendar;->k:Lnet/time4j/engine/j0;

    .line 3
    return-object v0
.end method

.method public z0()Lnet/time4j/g1;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/calendar/MinguoCalendar;->iso:Lnet/time4j/l0;

    .line 3
    sget-object v1, Lnet/time4j/l0;->w:Lnet/time4j/f0;

    .line 5
    invoke-virtual {v0, v1}, Lnet/time4j/engine/r;->v(Lnet/time4j/engine/q;)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lnet/time4j/g1;

    .line 11
    return-object v0
.end method
