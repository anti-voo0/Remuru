.class public final Lnet/time4j/calendar/IndianCalendar;
.super Lnet/time4j/engine/n;
.source "IndianCalendar.java"

# interfaces
.implements Lnet/time4j/format/h;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lnet/time4j/calendar/IndianCalendar$SPX;,
        Lnet/time4j/calendar/IndianCalendar$d;,
        Lnet/time4j/calendar/IndianCalendar$f;,
        Lnet/time4j/calendar/IndianCalendar$c;,
        Lnet/time4j/calendar/IndianCalendar$g;,
        Lnet/time4j/calendar/IndianCalendar$e;,
        Lnet/time4j/calendar/IndianCalendar$h;,
        Lnet/time4j/calendar/IndianCalendar$i;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lnet/time4j/engine/n<",
        "Lnet/time4j/calendar/IndianCalendar$i;",
        "Lnet/time4j/calendar/IndianCalendar;",
        ">;",
        "Lnet/time4j/format/h;"
    }
.end annotation

.annotation runtime Lnet/time4j/format/c;
    value = "indian"
.end annotation


# static fields
.field private static final d:I = 0x3b9ac9b1

.field private static final e:I = 0x0

.field private static final f:I = 0x2

.field private static final g:I = 0x3

.field public static final h:Lnet/time4j/engine/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/engine/q<",
            "Lnet/time4j/calendar/a0;",
            ">;"
        }
    .end annotation

    .annotation runtime Lnet/time4j/engine/d0;
        format = "G"
    .end annotation
.end field

.field public static final i:Lnet/time4j/calendar/o0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/calendar/o0<",
            "Ljava/lang/Integer;",
            "Lnet/time4j/calendar/IndianCalendar;",
            ">;"
        }
    .end annotation

    .annotation runtime Lnet/time4j/engine/d0;
        format = "y"
    .end annotation
.end field

.field public static final j:Lnet/time4j/calendar/o0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/calendar/o0<",
            "Lnet/time4j/calendar/b0;",
            "Lnet/time4j/calendar/IndianCalendar;",
            ">;"
        }
    .end annotation

    .annotation runtime Lnet/time4j/engine/d0;
        alt = "L"
        format = "M"
    .end annotation
.end field

.field public static final k:Lnet/time4j/calendar/o0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/calendar/o0<",
            "Ljava/lang/Integer;",
            "Lnet/time4j/calendar/IndianCalendar;",
            ">;"
        }
    .end annotation

    .annotation runtime Lnet/time4j/engine/d0;
        format = "d"
    .end annotation
.end field

.field public static final l:Lnet/time4j/calendar/o0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/calendar/o0<",
            "Ljava/lang/Integer;",
            "Lnet/time4j/calendar/IndianCalendar;",
            ">;"
        }
    .end annotation

    .annotation runtime Lnet/time4j/engine/d0;
        format = "D"
    .end annotation
.end field

.field public static final m:Lnet/time4j/calendar/o0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/calendar/o0<",
            "Lnet/time4j/g1;",
            "Lnet/time4j/calendar/IndianCalendar;",
            ">;"
        }
    .end annotation

    .annotation runtime Lnet/time4j/engine/d0;
        format = "E"
    .end annotation
.end field

.field private static final n:Lnet/time4j/calendar/r0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/calendar/r0<",
            "Lnet/time4j/calendar/IndianCalendar;",
            ">;"
        }
    .end annotation
.end field

.field public static final o:Lnet/time4j/calendar/g0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/calendar/g0<",
            "Lnet/time4j/calendar/IndianCalendar;",
            ">;"
        }
    .end annotation

    .annotation runtime Lnet/time4j/engine/d0;
        format = "F"
    .end annotation
.end field

.field private static final p:Lnet/time4j/calendar/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/calendar/o<",
            "Lnet/time4j/calendar/IndianCalendar;",
            ">;"
        }
    .end annotation
.end field

.field private static final q:Lnet/time4j/engine/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/engine/j0<",
            "Lnet/time4j/calendar/IndianCalendar$i;",
            "Lnet/time4j/calendar/IndianCalendar;",
            ">;"
        }
    .end annotation
.end field

.field private static final serialVersionUID:J = 0x67d6229224cd4deeL


# instance fields
.field private final transient a:I

.field private final transient b:I

.field private final transient c:I


# direct methods
.method static constructor <clinit>()V
    .locals 17

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/calendar/service/i;

    .line 3
    const-string v1, "ERA"

    .line 5
    const-class v2, Lnet/time4j/calendar/IndianCalendar;

    .line 7
    const-class v3, Lnet/time4j/calendar/a0;

    .line 9
    const/16 v4, 0x47

    .line 11
    invoke-direct {v0, v1, v2, v3, v4}, Lnet/time4j/calendar/service/i;-><init>(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;C)V

    .line 14
    sput-object v0, Lnet/time4j/calendar/IndianCalendar;->h:Lnet/time4j/engine/q;

    .line 16
    new-instance v5, Lnet/time4j/calendar/service/j;

    .line 18
    const v9, 0x3b9ac9b1

    .line 21
    const/16 v10, 0x79

    .line 23
    const-string v6, "YEAR_OF_ERA"

    .line 25
    const-class v7, Lnet/time4j/calendar/IndianCalendar;

    .line 27
    const/4 v8, 0x1

    .line 28
    const/4 v11, 0x0

    .line 29
    const/4 v12, 0x0

    .line 30
    invoke-direct/range {v5 .. v12}, Lnet/time4j/calendar/service/j;-><init>(Ljava/lang/String;Ljava/lang/Class;IICLnet/time4j/engine/v;Lnet/time4j/engine/v;)V

    .line 33
    sput-object v5, Lnet/time4j/calendar/IndianCalendar;->i:Lnet/time4j/calendar/o0;

    .line 35
    new-instance v1, Lnet/time4j/calendar/service/i;

    .line 37
    const/16 v3, 0x4d

    .line 39
    const-string v4, "MONTH_OF_YEAR"

    .line 41
    const-class v6, Lnet/time4j/calendar/b0;

    .line 43
    invoke-direct {v1, v4, v2, v6, v3}, Lnet/time4j/calendar/service/i;-><init>(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;C)V

    .line 46
    sput-object v1, Lnet/time4j/calendar/IndianCalendar;->j:Lnet/time4j/calendar/o0;

    .line 48
    new-instance v7, Lnet/time4j/calendar/service/j;

    .line 50
    const-class v9, Lnet/time4j/calendar/IndianCalendar;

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
    sput-object v7, Lnet/time4j/calendar/IndianCalendar;->k:Lnet/time4j/calendar/o0;

    .line 64
    new-instance v8, Lnet/time4j/calendar/service/j;

    .line 66
    const-class v10, Lnet/time4j/calendar/IndianCalendar;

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
    sput-object v8, Lnet/time4j/calendar/IndianCalendar;->l:Lnet/time4j/calendar/o0;

    .line 80
    new-instance v3, Lnet/time4j/calendar/service/k;

    .line 82
    invoke-static {}, Lnet/time4j/calendar/IndianCalendar;->B0()Lnet/time4j/i1;

    .line 85
    move-result-object v4

    .line 86
    invoke-direct {v3, v2, v4}, Lnet/time4j/calendar/service/k;-><init>(Ljava/lang/Class;Lnet/time4j/i1;)V

    .line 89
    sput-object v3, Lnet/time4j/calendar/IndianCalendar;->m:Lnet/time4j/calendar/o0;

    .line 91
    new-instance v4, Lnet/time4j/calendar/r0;

    .line 93
    invoke-direct {v4, v2, v7, v3}, Lnet/time4j/calendar/r0;-><init>(Ljava/lang/Class;Lnet/time4j/engine/q;Lnet/time4j/engine/q;)V

    .line 96
    sput-object v4, Lnet/time4j/calendar/IndianCalendar;->n:Lnet/time4j/calendar/r0;

    .line 98
    sput-object v4, Lnet/time4j/calendar/IndianCalendar;->o:Lnet/time4j/calendar/g0;

    .line 100
    new-instance v6, Lnet/time4j/calendar/IndianCalendar$h;

    .line 102
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 105
    sput-object v6, Lnet/time4j/calendar/IndianCalendar;->p:Lnet/time4j/calendar/o;

    .line 107
    new-instance v9, Lnet/time4j/calendar/IndianCalendar$f;

    .line 109
    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    .line 112
    const-class v10, Lnet/time4j/calendar/IndianCalendar$i;

    .line 114
    invoke-static {v10, v2, v9, v6}, Lnet/time4j/engine/j0$c;->m(Ljava/lang/Class;Ljava/lang/Class;Lnet/time4j/engine/u;Lnet/time4j/engine/l;)Lnet/time4j/engine/j0$c;

    .line 117
    move-result-object v11

    .line 118
    new-instance v9, Lnet/time4j/calendar/IndianCalendar$c;

    .line 120
    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    .line 123
    invoke-virtual {v11, v0, v9}, Lnet/time4j/engine/j0$c;->f(Lnet/time4j/engine/q;Lnet/time4j/engine/a0;)Lnet/time4j/engine/j0$c;

    .line 126
    new-instance v0, Lnet/time4j/calendar/IndianCalendar$e;

    .line 128
    const/4 v9, 0x0

    .line 129
    invoke-direct {v0, v9}, Lnet/time4j/calendar/IndianCalendar$e;-><init>(I)V

    .line 132
    sget-object v12, Lnet/time4j/calendar/IndianCalendar$i;->YEARS:Lnet/time4j/calendar/IndianCalendar$i;

    .line 134
    invoke-virtual {v11, v5, v0, v12}, Lnet/time4j/engine/j0$c;->g(Lnet/time4j/engine/q;Lnet/time4j/engine/a0;Ljava/lang/Object;)Lnet/time4j/engine/j0$c;

    .line 137
    new-instance v0, Lnet/time4j/calendar/IndianCalendar$g;

    .line 139
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 142
    sget-object v5, Lnet/time4j/calendar/IndianCalendar$i;->MONTHS:Lnet/time4j/calendar/IndianCalendar$i;

    .line 144
    invoke-virtual {v11, v1, v0, v5}, Lnet/time4j/engine/j0$c;->g(Lnet/time4j/engine/q;Lnet/time4j/engine/a0;Ljava/lang/Object;)Lnet/time4j/engine/j0$c;

    .line 147
    new-instance v0, Lnet/time4j/calendar/IndianCalendar$e;

    .line 149
    const/4 v1, 0x2

    .line 150
    invoke-direct {v0, v1}, Lnet/time4j/calendar/IndianCalendar$e;-><init>(I)V

    .line 153
    sget-object v1, Lnet/time4j/calendar/IndianCalendar$i;->DAYS:Lnet/time4j/calendar/IndianCalendar$i;

    .line 155
    invoke-virtual {v11, v7, v0, v1}, Lnet/time4j/engine/j0$c;->g(Lnet/time4j/engine/q;Lnet/time4j/engine/a0;Ljava/lang/Object;)Lnet/time4j/engine/j0$c;

    .line 158
    new-instance v0, Lnet/time4j/calendar/IndianCalendar$e;

    .line 160
    const/4 v9, 0x3

    .line 161
    invoke-direct {v0, v9}, Lnet/time4j/calendar/IndianCalendar$e;-><init>(I)V

    .line 164
    invoke-virtual {v11, v8, v0, v1}, Lnet/time4j/engine/j0$c;->g(Lnet/time4j/engine/q;Lnet/time4j/engine/a0;Ljava/lang/Object;)Lnet/time4j/engine/j0$c;

    .line 167
    new-instance v0, Lnet/time4j/calendar/s0;

    .line 169
    invoke-static {}, Lnet/time4j/calendar/IndianCalendar;->B0()Lnet/time4j/i1;

    .line 172
    move-result-object v9

    .line 173
    new-instance v10, Lnet/time4j/calendar/IndianCalendar$a;

    .line 175
    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    .line 178
    invoke-direct {v0, v9, v10}, Lnet/time4j/calendar/s0;-><init>(Lnet/time4j/i1;Lnet/time4j/engine/t;)V

    .line 181
    invoke-virtual {v11, v3, v0, v1}, Lnet/time4j/engine/j0$c;->g(Lnet/time4j/engine/q;Lnet/time4j/engine/a0;Ljava/lang/Object;)Lnet/time4j/engine/j0$c;

    .line 184
    new-instance v0, Lnet/time4j/calendar/r0$a;

    .line 186
    invoke-direct {v0, v4}, Lnet/time4j/calendar/r0$a;-><init>(Lnet/time4j/calendar/r0;)V

    .line 189
    invoke-virtual {v11, v4, v0}, Lnet/time4j/engine/j0$c;->f(Lnet/time4j/engine/q;Lnet/time4j/engine/a0;)Lnet/time4j/engine/j0$c;

    .line 192
    sget-object v0, Lnet/time4j/calendar/d;->a:Lnet/time4j/engine/q;

    .line 194
    new-instance v3, Lnet/time4j/calendar/l0;

    .line 196
    invoke-direct {v3, v6, v8}, Lnet/time4j/calendar/l0;-><init>(Lnet/time4j/engine/l;Lnet/time4j/engine/q;)V

    .line 199
    invoke-virtual {v11, v0, v3}, Lnet/time4j/engine/j0$c;->f(Lnet/time4j/engine/q;Lnet/time4j/engine/a0;)Lnet/time4j/engine/j0$c;

    .line 202
    new-instance v13, Lnet/time4j/calendar/IndianCalendar$d;

    .line 204
    invoke-direct {v13, v12}, Lnet/time4j/calendar/IndianCalendar$d;-><init>(Lnet/time4j/calendar/IndianCalendar$i;)V

    .line 207
    invoke-virtual {v12}, Lnet/time4j/calendar/IndianCalendar$i;->getLength()D

    .line 210
    move-result-wide v14

    .line 211
    invoke-static {v5}, Ljava/util/Collections;->singleton(Ljava/lang/Object;)Ljava/util/Set;

    .line 214
    move-result-object v16

    .line 215
    invoke-virtual/range {v11 .. v16}, Lnet/time4j/engine/j0$c;->j(Ljava/lang/Object;Lnet/time4j/engine/o0;DLjava/util/Set;)Lnet/time4j/engine/j0$c;

    .line 218
    new-instance v13, Lnet/time4j/calendar/IndianCalendar$d;

    .line 220
    invoke-direct {v13, v5}, Lnet/time4j/calendar/IndianCalendar$d;-><init>(Lnet/time4j/calendar/IndianCalendar$i;)V

    .line 223
    invoke-virtual {v5}, Lnet/time4j/calendar/IndianCalendar$i;->getLength()D

    .line 226
    move-result-wide v14

    .line 227
    invoke-static {v12}, Ljava/util/Collections;->singleton(Ljava/lang/Object;)Ljava/util/Set;

    .line 230
    move-result-object v16

    .line 231
    move-object v12, v5

    .line 232
    invoke-virtual/range {v11 .. v16}, Lnet/time4j/engine/j0$c;->j(Ljava/lang/Object;Lnet/time4j/engine/o0;DLjava/util/Set;)Lnet/time4j/engine/j0$c;

    .line 235
    sget-object v12, Lnet/time4j/calendar/IndianCalendar$i;->WEEKS:Lnet/time4j/calendar/IndianCalendar$i;

    .line 237
    new-instance v13, Lnet/time4j/calendar/IndianCalendar$d;

    .line 239
    invoke-direct {v13, v12}, Lnet/time4j/calendar/IndianCalendar$d;-><init>(Lnet/time4j/calendar/IndianCalendar$i;)V

    .line 242
    invoke-virtual {v12}, Lnet/time4j/calendar/IndianCalendar$i;->getLength()D

    .line 245
    move-result-wide v14

    .line 246
    invoke-static {v1}, Ljava/util/Collections;->singleton(Ljava/lang/Object;)Ljava/util/Set;

    .line 249
    move-result-object v16

    .line 250
    invoke-virtual/range {v11 .. v16}, Lnet/time4j/engine/j0$c;->j(Ljava/lang/Object;Lnet/time4j/engine/o0;DLjava/util/Set;)Lnet/time4j/engine/j0$c;

    .line 253
    new-instance v13, Lnet/time4j/calendar/IndianCalendar$d;

    .line 255
    invoke-direct {v13, v1}, Lnet/time4j/calendar/IndianCalendar$d;-><init>(Lnet/time4j/calendar/IndianCalendar$i;)V

    .line 258
    invoke-virtual {v1}, Lnet/time4j/calendar/IndianCalendar$i;->getLength()D

    .line 261
    move-result-wide v14

    .line 262
    invoke-static {v12}, Ljava/util/Collections;->singleton(Ljava/lang/Object;)Ljava/util/Set;

    .line 265
    move-result-object v16

    .line 266
    move-object v12, v1

    .line 267
    invoke-virtual/range {v11 .. v16}, Lnet/time4j/engine/j0$c;->j(Ljava/lang/Object;Lnet/time4j/engine/o0;DLjava/util/Set;)Lnet/time4j/engine/j0$c;

    .line 270
    new-instance v0, Lnet/time4j/calendar/d$h;

    .line 272
    invoke-static {}, Lnet/time4j/calendar/IndianCalendar;->B0()Lnet/time4j/i1;

    .line 275
    move-result-object v1

    .line 276
    invoke-direct {v0, v2, v7, v8, v1}, Lnet/time4j/calendar/d$h;-><init>(Ljava/lang/Class;Lnet/time4j/engine/q;Lnet/time4j/engine/q;Lnet/time4j/i1;)V

    .line 279
    invoke-virtual {v11, v0}, Lnet/time4j/engine/j0$c;->h(Lnet/time4j/engine/s;)Lnet/time4j/engine/j0$c;

    .line 282
    invoke-virtual {v11}, Lnet/time4j/engine/j0$c;->k()Lnet/time4j/engine/j0;

    .line 285
    move-result-object v0

    .line 286
    sput-object v0, Lnet/time4j/calendar/IndianCalendar;->q:Lnet/time4j/engine/j0;

    .line 288
    return-void
.end method

.method private constructor <init>(III)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Lnet/time4j/engine/n;-><init>()V

    .line 3
    iput p1, p0, Lnet/time4j/calendar/IndianCalendar;->a:I

    .line 4
    iput p2, p0, Lnet/time4j/calendar/IndianCalendar;->b:I

    .line 5
    iput p3, p0, Lnet/time4j/calendar/IndianCalendar;->c:I

    return-void
.end method

.method synthetic constructor <init>(IIILnet/time4j/calendar/IndianCalendar$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Lnet/time4j/calendar/IndianCalendar;-><init>(III)V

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
    invoke-static {v0, v1, v0, v0}, Lnet/time4j/i1;->m(Lnet/time4j/g1;ILnet/time4j/g1;Lnet/time4j/g1;)Lnet/time4j/i1;

    .line 7
    move-result-object v0

    .line 8
    return-object v0
.end method

.method public static F0(III)Z
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/IndianCalendar;->p:Lnet/time4j/calendar/o;

    .line 3
    sget-object v1, Lnet/time4j/calendar/a0;->SAKA:Lnet/time4j/calendar/a0;

    .line 5
    invoke-interface {v0, v1, p0, p1, p2}, Lnet/time4j/calendar/o;->d(Lnet/time4j/engine/j;III)Z

    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static I0()Lnet/time4j/calendar/IndianCalendar;
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Lnet/time4j/w0;->g()Lnet/time4j/k1;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lnet/time4j/calendar/IndianCalendar;->q:Lnet/time4j/engine/j0;

    .line 7
    invoke-virtual {v0, v1}, Lnet/time4j/k1;->f(Lnet/time4j/engine/x;)Lnet/time4j/engine/r;

    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lnet/time4j/calendar/IndianCalendar;

    .line 13
    return-object v0
.end method

.method public static J0(III)Lnet/time4j/calendar/IndianCalendar;
    .locals 4

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/IndianCalendar;->p:Lnet/time4j/calendar/o;

    .line 3
    sget-object v1, Lnet/time4j/calendar/a0;->SAKA:Lnet/time4j/calendar/a0;

    .line 5
    invoke-interface {v0, v1, p0, p1, p2}, Lnet/time4j/calendar/o;->d(Lnet/time4j/engine/j;III)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    new-instance v0, Lnet/time4j/calendar/IndianCalendar;

    .line 13
    invoke-direct {v0, p0, p1, p2}, Lnet/time4j/calendar/IndianCalendar;-><init>(III)V

    .line 16
    return-object v0

    .line 17
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 19
    const-string v1, "Invalid Indian date: year="

    .line 21
    const-string v2, ", month="

    .line 23
    const-string v3, ", day="

    .line 25
    invoke-static {v1, p0, v2, p1, v3}, Landroidx/camera/camera2/internal/i1;->a(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    move-result-object p0

    .line 29
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 32
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    move-result-object p0

    .line 36
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 39
    throw v0
.end method

.method public static K0(ILnet/time4j/calendar/b0;I)Lnet/time4j/calendar/IndianCalendar;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Lnet/time4j/calendar/b0;->c()I

    .line 4
    move-result p1

    .line 5
    invoke-static {p0, p1, p2}, Lnet/time4j/calendar/IndianCalendar;->J0(III)Lnet/time4j/calendar/IndianCalendar;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method static synthetic k0()Lnet/time4j/calendar/o;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/IndianCalendar;->p:Lnet/time4j/calendar/o;

    .line 3
    return-object v0
.end method

.method static synthetic q0(Lnet/time4j/calendar/IndianCalendar;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lnet/time4j/calendar/IndianCalendar;->a:I

    .line 3
    return p0
.end method

.method static synthetic r0(Lnet/time4j/calendar/IndianCalendar;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lnet/time4j/calendar/IndianCalendar;->b:I

    .line 3
    return p0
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

.method static synthetic s0(Lnet/time4j/calendar/IndianCalendar;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lnet/time4j/calendar/IndianCalendar;->c:I

    .line 3
    return p0
.end method

.method static synthetic t0()Lnet/time4j/engine/j0;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/IndianCalendar;->q:Lnet/time4j/engine/j0;

    .line 3
    return-object v0
.end method

.method private writeReplace()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/calendar/IndianCalendar$SPX;

    .line 3
    invoke-direct {v0, p0}, Lnet/time4j/calendar/IndianCalendar$SPX;-><init>(Ljava/lang/Object;)V

    .line 6
    return-object v0
.end method

.method public static x0()Lnet/time4j/engine/j0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lnet/time4j/engine/j0<",
            "Lnet/time4j/calendar/IndianCalendar$i;",
            "Lnet/time4j/calendar/IndianCalendar;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/IndianCalendar;->q:Lnet/time4j/engine/j0;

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
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/IndianCalendar;->l:Lnet/time4j/calendar/o0;

    .line 3
    invoke-virtual {p0, v0}, Lnet/time4j/engine/r;->v(Lnet/time4j/engine/q;)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Integer;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public C0()Lnet/time4j/calendar/a0;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/a0;->SAKA:Lnet/time4j/calendar/a0;

    .line 3
    return-object v0
.end method

.method public D0()Lnet/time4j/calendar/b0;
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lnet/time4j/calendar/IndianCalendar;->b:I

    .line 3
    invoke-static {v0}, Lnet/time4j/calendar/b0;->f(I)Lnet/time4j/calendar/b0;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public E0()Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lnet/time4j/calendar/IndianCalendar;->a:I

    .line 3
    add-int/lit8 v0, v0, 0x4e

    .line 5
    invoke-static {v0}, Lnet/time4j/base/b;->e(I)Z

    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public G0()I
    .locals 4

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/IndianCalendar;->p:Lnet/time4j/calendar/o;

    .line 3
    sget-object v1, Lnet/time4j/calendar/a0;->SAKA:Lnet/time4j/calendar/a0;

    .line 5
    iget v2, p0, Lnet/time4j/calendar/IndianCalendar;->a:I

    .line 7
    iget v3, p0, Lnet/time4j/calendar/IndianCalendar;->b:I

    .line 9
    invoke-interface {v0, v1, v2, v3}, Lnet/time4j/calendar/o;->c(Lnet/time4j/engine/j;II)I

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public H0()I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lnet/time4j/calendar/IndianCalendar;->E0()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/16 v0, 0x16e

    .line 9
    return v0

    .line 10
    :cond_0
    const/16 v0, 0x16d

    .line 12
    return v0
.end method

.method protected M()Lnet/time4j/engine/j0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lnet/time4j/engine/j0<",
            "Lnet/time4j/calendar/IndianCalendar$i;",
            "Lnet/time4j/calendar/IndianCalendar;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/IndianCalendar;->q:Lnet/time4j/engine/j0;

    .line 3
    return-object v0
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
    instance-of v1, p1, Lnet/time4j/calendar/IndianCalendar;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_1

    .line 10
    check-cast p1, Lnet/time4j/calendar/IndianCalendar;

    .line 12
    iget v1, p0, Lnet/time4j/calendar/IndianCalendar;->c:I

    .line 14
    iget v3, p1, Lnet/time4j/calendar/IndianCalendar;->c:I

    .line 16
    if-ne v1, v3, :cond_1

    .line 18
    iget v1, p0, Lnet/time4j/calendar/IndianCalendar;->b:I

    .line 20
    iget v3, p1, Lnet/time4j/calendar/IndianCalendar;->b:I

    .line 22
    if-ne v1, v3, :cond_1

    .line 24
    iget v1, p0, Lnet/time4j/calendar/IndianCalendar;->a:I

    .line 26
    iget p1, p1, Lnet/time4j/calendar/IndianCalendar;->a:I

    .line 28
    if-ne v1, p1, :cond_1

    .line 30
    return v0

    .line 31
    :cond_1
    return v2
.end method

.method public hashCode()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lnet/time4j/calendar/IndianCalendar;->c:I

    .line 3
    mul-int/lit8 v0, v0, 0x11

    .line 5
    iget v1, p0, Lnet/time4j/calendar/IndianCalendar;->b:I

    .line 7
    mul-int/lit8 v1, v1, 0x1f

    .line 9
    add-int/2addr v1, v0

    .line 10
    iget v0, p0, Lnet/time4j/calendar/IndianCalendar;->a:I

    .line 12
    mul-int/lit8 v0, v0, 0x25

    .line 14
    add-int/2addr v0, v1

    .line 15
    return v0
.end method

.method public l()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lnet/time4j/calendar/IndianCalendar;->a:I

    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    .prologue
    .line 1
    const/16 v0, 0x20

    .line 3
    const-string v1, "Saka-"

    .line 5
    invoke-static {v0, v1}, Landroidx/fragment/app/a;->a(ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 8
    move-result-object v0

    .line 9
    iget v1, p0, Lnet/time4j/calendar/IndianCalendar;->a:I

    .line 11
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 18
    move-result v2

    .line 19
    :goto_0
    const/4 v3, 0x4

    .line 20
    const/16 v4, 0x30

    .line 22
    if-ge v2, v3, :cond_0

    .line 24
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 27
    add-int/lit8 v2, v2, 0x1

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    const/16 v1, 0x2d

    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 38
    iget v2, p0, Lnet/time4j/calendar/IndianCalendar;->b:I

    .line 40
    const/16 v3, 0xa

    .line 42
    if-ge v2, v3, :cond_1

    .line 44
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 47
    :cond_1
    iget v2, p0, Lnet/time4j/calendar/IndianCalendar;->b:I

    .line 49
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 52
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 55
    iget v1, p0, Lnet/time4j/calendar/IndianCalendar;->c:I

    .line 57
    if-ge v1, v3, :cond_2

    .line 59
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 62
    :cond_2
    iget v1, p0, Lnet/time4j/calendar/IndianCalendar;->c:I

    .line 64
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
            "Lnet/time4j/calendar/IndianCalendar;",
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
            "Lnet/time4j/calendar/IndianCalendar;",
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
    iget v0, p0, Lnet/time4j/calendar/IndianCalendar;->c:I

    .line 3
    return v0
.end method

.method protected y0()Lnet/time4j/calendar/IndianCalendar;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method protected z()Lnet/time4j/engine/x;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/IndianCalendar;->q:Lnet/time4j/engine/j0;

    .line 3
    return-object v0
.end method

.method public z0()Lnet/time4j/g1;
    .locals 4

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/IndianCalendar;->p:Lnet/time4j/calendar/o;

    .line 3
    invoke-interface {v0, p0}, Lnet/time4j/engine/l;->a(Ljava/lang/Object;)J

    .line 6
    move-result-wide v0

    .line 7
    const-wide/16 v2, 0x5

    .line 9
    add-long/2addr v0, v2

    .line 10
    const/4 v2, 0x7

    .line 11
    invoke-static {v0, v1, v2}, Lnet/time4j/base/c;->d(JI)I

    .line 14
    move-result v0

    .line 15
    add-int/lit8 v0, v0, 0x1

    .line 17
    invoke-static {v0}, Lnet/time4j/g1;->k(I)Lnet/time4j/g1;

    .line 20
    move-result-object v0

    .line 21
    return-object v0
.end method
