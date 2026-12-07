.class public final Lnet/time4j/calendar/CopticCalendar;
.super Lnet/time4j/engine/n;
.source "CopticCalendar.java"

# interfaces
.implements Lnet/time4j/format/h;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lnet/time4j/calendar/CopticCalendar$SPX;,
        Lnet/time4j/calendar/CopticCalendar$c;,
        Lnet/time4j/calendar/CopticCalendar$f;,
        Lnet/time4j/calendar/CopticCalendar$d;,
        Lnet/time4j/calendar/CopticCalendar$g;,
        Lnet/time4j/calendar/CopticCalendar$e;,
        Lnet/time4j/calendar/CopticCalendar$h;,
        Lnet/time4j/calendar/CopticCalendar$i;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lnet/time4j/engine/n<",
        "Lnet/time4j/calendar/CopticCalendar$i;",
        "Lnet/time4j/calendar/CopticCalendar;",
        ">;",
        "Lnet/time4j/format/h;"
    }
.end annotation

.annotation runtime Lnet/time4j/format/c;
    value = "coptic"
.end annotation


# static fields
.field private static final d:J

.field private static final e:I = 0x0

.field private static final f:I = 0x2

.field private static final g:I = 0x3

.field public static final h:Lnet/time4j/engine/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/engine/q<",
            "Lnet/time4j/calendar/e;",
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
            "Lnet/time4j/calendar/CopticCalendar;",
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
            "Lnet/time4j/calendar/f;",
            "Lnet/time4j/calendar/CopticCalendar;",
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
            "Lnet/time4j/calendar/CopticCalendar;",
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
            "Lnet/time4j/calendar/CopticCalendar;",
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
            "Lnet/time4j/calendar/CopticCalendar;",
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
            "Lnet/time4j/calendar/CopticCalendar;",
            ">;"
        }
    .end annotation
.end field

.field public static final o:Lnet/time4j/calendar/g0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/calendar/g0<",
            "Lnet/time4j/calendar/CopticCalendar;",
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
            "Lnet/time4j/calendar/CopticCalendar;",
            ">;"
        }
    .end annotation
.end field

.field private static final q:Lnet/time4j/engine/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/engine/j0<",
            "Lnet/time4j/calendar/CopticCalendar$i;",
            "Lnet/time4j/calendar/CopticCalendar;",
            ">;"
        }
    .end annotation
.end field

.field private static final serialVersionUID:J = -0x7279c9bbc3e83a0eL


# instance fields
.field private final transient a:I

.field private final transient b:I

.field private final transient c:I


# direct methods
.method static constructor <clinit>()V
    .locals 17

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/history/d;->r:Lnet/time4j/history/d;

    .line 3
    sget-object v1, Lnet/time4j/history/j;->AD:Lnet/time4j/history/j;

    .line 5
    const/16 v2, 0x1d

    .line 7
    const/16 v3, 0x11c

    .line 9
    const/16 v4, 0x8

    .line 11
    invoke-static {v1, v3, v4, v2}, Lnet/time4j/history/h;->g(Lnet/time4j/history/j;III)Lnet/time4j/history/h;

    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Lnet/time4j/history/d;->d(Lnet/time4j/history/h;)Lnet/time4j/l0;

    .line 18
    move-result-object v0

    .line 19
    sget-object v1, Lnet/time4j/engine/b0;->UTC:Lnet/time4j/engine/b0;

    .line 21
    invoke-virtual {v0, v1}, Lnet/time4j/engine/r;->v(Lnet/time4j/engine/q;)Ljava/lang/Object;

    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Ljava/lang/Long;

    .line 27
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 30
    move-result-wide v0

    .line 31
    sput-wide v0, Lnet/time4j/calendar/CopticCalendar;->d:J

    .line 33
    new-instance v0, Lnet/time4j/calendar/service/i;

    .line 35
    const-string v1, "ERA"

    .line 37
    const-class v2, Lnet/time4j/calendar/CopticCalendar;

    .line 39
    const-class v3, Lnet/time4j/calendar/e;

    .line 41
    const/16 v4, 0x47

    .line 43
    invoke-direct {v0, v1, v2, v3, v4}, Lnet/time4j/calendar/service/i;-><init>(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;C)V

    .line 46
    sput-object v0, Lnet/time4j/calendar/CopticCalendar;->h:Lnet/time4j/engine/q;

    .line 48
    new-instance v5, Lnet/time4j/calendar/service/j;

    .line 50
    const/16 v9, 0x270f

    .line 52
    const/16 v10, 0x79

    .line 54
    const-string v6, "YEAR_OF_ERA"

    .line 56
    const-class v7, Lnet/time4j/calendar/CopticCalendar;

    .line 58
    const/4 v8, 0x1

    .line 59
    const/4 v11, 0x0

    .line 60
    const/4 v12, 0x0

    .line 61
    invoke-direct/range {v5 .. v12}, Lnet/time4j/calendar/service/j;-><init>(Ljava/lang/String;Ljava/lang/Class;IICLnet/time4j/engine/v;Lnet/time4j/engine/v;)V

    .line 64
    sput-object v5, Lnet/time4j/calendar/CopticCalendar;->i:Lnet/time4j/calendar/o0;

    .line 66
    new-instance v1, Lnet/time4j/calendar/service/i;

    .line 68
    const/16 v3, 0x4d

    .line 70
    const-string v4, "MONTH_OF_YEAR"

    .line 72
    const-class v6, Lnet/time4j/calendar/f;

    .line 74
    invoke-direct {v1, v4, v2, v6, v3}, Lnet/time4j/calendar/service/i;-><init>(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;C)V

    .line 77
    sput-object v1, Lnet/time4j/calendar/CopticCalendar;->j:Lnet/time4j/calendar/o0;

    .line 79
    new-instance v7, Lnet/time4j/calendar/service/j;

    .line 81
    const-class v9, Lnet/time4j/calendar/CopticCalendar;

    .line 83
    const/4 v10, 0x1

    .line 84
    const-string v8, "DAY_OF_MONTH"

    .line 86
    const/16 v11, 0x1e

    .line 88
    const/16 v12, 0x64

    .line 90
    invoke-direct/range {v7 .. v12}, Lnet/time4j/calendar/service/j;-><init>(Ljava/lang/String;Ljava/lang/Class;IIC)V

    .line 93
    sput-object v7, Lnet/time4j/calendar/CopticCalendar;->k:Lnet/time4j/calendar/o0;

    .line 95
    new-instance v8, Lnet/time4j/calendar/service/j;

    .line 97
    const-class v10, Lnet/time4j/calendar/CopticCalendar;

    .line 99
    const/4 v11, 0x1

    .line 100
    const-string v9, "DAY_OF_YEAR"

    .line 102
    const/16 v12, 0x16d

    .line 104
    const/16 v13, 0x44

    .line 106
    invoke-direct/range {v8 .. v13}, Lnet/time4j/calendar/service/j;-><init>(Ljava/lang/String;Ljava/lang/Class;IIC)V

    .line 109
    sput-object v8, Lnet/time4j/calendar/CopticCalendar;->l:Lnet/time4j/calendar/o0;

    .line 111
    new-instance v3, Lnet/time4j/calendar/service/k;

    .line 113
    invoke-static {}, Lnet/time4j/calendar/CopticCalendar;->C0()Lnet/time4j/i1;

    .line 116
    move-result-object v4

    .line 117
    invoke-direct {v3, v2, v4}, Lnet/time4j/calendar/service/k;-><init>(Ljava/lang/Class;Lnet/time4j/i1;)V

    .line 120
    sput-object v3, Lnet/time4j/calendar/CopticCalendar;->m:Lnet/time4j/calendar/o0;

    .line 122
    new-instance v4, Lnet/time4j/calendar/r0;

    .line 124
    invoke-direct {v4, v2, v7, v3}, Lnet/time4j/calendar/r0;-><init>(Ljava/lang/Class;Lnet/time4j/engine/q;Lnet/time4j/engine/q;)V

    .line 127
    sput-object v4, Lnet/time4j/calendar/CopticCalendar;->n:Lnet/time4j/calendar/r0;

    .line 129
    sput-object v4, Lnet/time4j/calendar/CopticCalendar;->o:Lnet/time4j/calendar/g0;

    .line 131
    new-instance v6, Lnet/time4j/calendar/CopticCalendar$h;

    .line 133
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 136
    sput-object v6, Lnet/time4j/calendar/CopticCalendar;->p:Lnet/time4j/calendar/o;

    .line 138
    new-instance v9, Lnet/time4j/calendar/CopticCalendar$f;

    .line 140
    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    .line 143
    const-class v10, Lnet/time4j/calendar/CopticCalendar$i;

    .line 145
    invoke-static {v10, v2, v9, v6}, Lnet/time4j/engine/j0$c;->m(Ljava/lang/Class;Ljava/lang/Class;Lnet/time4j/engine/u;Lnet/time4j/engine/l;)Lnet/time4j/engine/j0$c;

    .line 148
    move-result-object v11

    .line 149
    new-instance v9, Lnet/time4j/calendar/CopticCalendar$d;

    .line 151
    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    .line 154
    invoke-virtual {v11, v0, v9}, Lnet/time4j/engine/j0$c;->f(Lnet/time4j/engine/q;Lnet/time4j/engine/a0;)Lnet/time4j/engine/j0$c;

    .line 157
    new-instance v0, Lnet/time4j/calendar/CopticCalendar$e;

    .line 159
    const/4 v9, 0x0

    .line 160
    invoke-direct {v0, v9}, Lnet/time4j/calendar/CopticCalendar$e;-><init>(I)V

    .line 163
    sget-object v12, Lnet/time4j/calendar/CopticCalendar$i;->YEARS:Lnet/time4j/calendar/CopticCalendar$i;

    .line 165
    invoke-virtual {v11, v5, v0, v12}, Lnet/time4j/engine/j0$c;->g(Lnet/time4j/engine/q;Lnet/time4j/engine/a0;Ljava/lang/Object;)Lnet/time4j/engine/j0$c;

    .line 168
    new-instance v0, Lnet/time4j/calendar/CopticCalendar$g;

    .line 170
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 173
    sget-object v5, Lnet/time4j/calendar/CopticCalendar$i;->MONTHS:Lnet/time4j/calendar/CopticCalendar$i;

    .line 175
    invoke-virtual {v11, v1, v0, v5}, Lnet/time4j/engine/j0$c;->g(Lnet/time4j/engine/q;Lnet/time4j/engine/a0;Ljava/lang/Object;)Lnet/time4j/engine/j0$c;

    .line 178
    new-instance v0, Lnet/time4j/calendar/CopticCalendar$e;

    .line 180
    const/4 v1, 0x2

    .line 181
    invoke-direct {v0, v1}, Lnet/time4j/calendar/CopticCalendar$e;-><init>(I)V

    .line 184
    sget-object v1, Lnet/time4j/calendar/CopticCalendar$i;->DAYS:Lnet/time4j/calendar/CopticCalendar$i;

    .line 186
    invoke-virtual {v11, v7, v0, v1}, Lnet/time4j/engine/j0$c;->g(Lnet/time4j/engine/q;Lnet/time4j/engine/a0;Ljava/lang/Object;)Lnet/time4j/engine/j0$c;

    .line 189
    new-instance v0, Lnet/time4j/calendar/CopticCalendar$e;

    .line 191
    const/4 v9, 0x3

    .line 192
    invoke-direct {v0, v9}, Lnet/time4j/calendar/CopticCalendar$e;-><init>(I)V

    .line 195
    invoke-virtual {v11, v8, v0, v1}, Lnet/time4j/engine/j0$c;->g(Lnet/time4j/engine/q;Lnet/time4j/engine/a0;Ljava/lang/Object;)Lnet/time4j/engine/j0$c;

    .line 198
    new-instance v0, Lnet/time4j/calendar/s0;

    .line 200
    invoke-static {}, Lnet/time4j/calendar/CopticCalendar;->C0()Lnet/time4j/i1;

    .line 203
    move-result-object v9

    .line 204
    new-instance v10, Lnet/time4j/calendar/CopticCalendar$a;

    .line 206
    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    .line 209
    invoke-direct {v0, v9, v10}, Lnet/time4j/calendar/s0;-><init>(Lnet/time4j/i1;Lnet/time4j/engine/t;)V

    .line 212
    invoke-virtual {v11, v3, v0, v1}, Lnet/time4j/engine/j0$c;->g(Lnet/time4j/engine/q;Lnet/time4j/engine/a0;Ljava/lang/Object;)Lnet/time4j/engine/j0$c;

    .line 215
    new-instance v0, Lnet/time4j/calendar/r0$a;

    .line 217
    invoke-direct {v0, v4}, Lnet/time4j/calendar/r0$a;-><init>(Lnet/time4j/calendar/r0;)V

    .line 220
    invoke-virtual {v11, v4, v0}, Lnet/time4j/engine/j0$c;->f(Lnet/time4j/engine/q;Lnet/time4j/engine/a0;)Lnet/time4j/engine/j0$c;

    .line 223
    sget-object v0, Lnet/time4j/calendar/d;->a:Lnet/time4j/engine/q;

    .line 225
    new-instance v3, Lnet/time4j/calendar/l0;

    .line 227
    invoke-direct {v3, v6, v8}, Lnet/time4j/calendar/l0;-><init>(Lnet/time4j/engine/l;Lnet/time4j/engine/q;)V

    .line 230
    invoke-virtual {v11, v0, v3}, Lnet/time4j/engine/j0$c;->f(Lnet/time4j/engine/q;Lnet/time4j/engine/a0;)Lnet/time4j/engine/j0$c;

    .line 233
    new-instance v13, Lnet/time4j/calendar/CopticCalendar$c;

    .line 235
    invoke-direct {v13, v12}, Lnet/time4j/calendar/CopticCalendar$c;-><init>(Lnet/time4j/calendar/CopticCalendar$i;)V

    .line 238
    invoke-virtual {v12}, Lnet/time4j/calendar/CopticCalendar$i;->getLength()D

    .line 241
    move-result-wide v14

    .line 242
    invoke-static {v5}, Ljava/util/Collections;->singleton(Ljava/lang/Object;)Ljava/util/Set;

    .line 245
    move-result-object v16

    .line 246
    invoke-virtual/range {v11 .. v16}, Lnet/time4j/engine/j0$c;->j(Ljava/lang/Object;Lnet/time4j/engine/o0;DLjava/util/Set;)Lnet/time4j/engine/j0$c;

    .line 249
    new-instance v13, Lnet/time4j/calendar/CopticCalendar$c;

    .line 251
    invoke-direct {v13, v5}, Lnet/time4j/calendar/CopticCalendar$c;-><init>(Lnet/time4j/calendar/CopticCalendar$i;)V

    .line 254
    invoke-virtual {v5}, Lnet/time4j/calendar/CopticCalendar$i;->getLength()D

    .line 257
    move-result-wide v14

    .line 258
    invoke-static {v12}, Ljava/util/Collections;->singleton(Ljava/lang/Object;)Ljava/util/Set;

    .line 261
    move-result-object v16

    .line 262
    move-object v12, v5

    .line 263
    invoke-virtual/range {v11 .. v16}, Lnet/time4j/engine/j0$c;->j(Ljava/lang/Object;Lnet/time4j/engine/o0;DLjava/util/Set;)Lnet/time4j/engine/j0$c;

    .line 266
    sget-object v12, Lnet/time4j/calendar/CopticCalendar$i;->WEEKS:Lnet/time4j/calendar/CopticCalendar$i;

    .line 268
    new-instance v13, Lnet/time4j/calendar/CopticCalendar$c;

    .line 270
    invoke-direct {v13, v12}, Lnet/time4j/calendar/CopticCalendar$c;-><init>(Lnet/time4j/calendar/CopticCalendar$i;)V

    .line 273
    invoke-virtual {v12}, Lnet/time4j/calendar/CopticCalendar$i;->getLength()D

    .line 276
    move-result-wide v14

    .line 277
    invoke-static {v1}, Ljava/util/Collections;->singleton(Ljava/lang/Object;)Ljava/util/Set;

    .line 280
    move-result-object v16

    .line 281
    invoke-virtual/range {v11 .. v16}, Lnet/time4j/engine/j0$c;->j(Ljava/lang/Object;Lnet/time4j/engine/o0;DLjava/util/Set;)Lnet/time4j/engine/j0$c;

    .line 284
    new-instance v13, Lnet/time4j/calendar/CopticCalendar$c;

    .line 286
    invoke-direct {v13, v1}, Lnet/time4j/calendar/CopticCalendar$c;-><init>(Lnet/time4j/calendar/CopticCalendar$i;)V

    .line 289
    invoke-virtual {v1}, Lnet/time4j/calendar/CopticCalendar$i;->getLength()D

    .line 292
    move-result-wide v14

    .line 293
    invoke-static {v12}, Ljava/util/Collections;->singleton(Ljava/lang/Object;)Ljava/util/Set;

    .line 296
    move-result-object v16

    .line 297
    move-object v12, v1

    .line 298
    invoke-virtual/range {v11 .. v16}, Lnet/time4j/engine/j0$c;->j(Ljava/lang/Object;Lnet/time4j/engine/o0;DLjava/util/Set;)Lnet/time4j/engine/j0$c;

    .line 301
    new-instance v0, Lnet/time4j/calendar/d$h;

    .line 303
    invoke-static {}, Lnet/time4j/calendar/CopticCalendar;->C0()Lnet/time4j/i1;

    .line 306
    move-result-object v1

    .line 307
    invoke-direct {v0, v2, v7, v8, v1}, Lnet/time4j/calendar/d$h;-><init>(Ljava/lang/Class;Lnet/time4j/engine/q;Lnet/time4j/engine/q;Lnet/time4j/i1;)V

    .line 310
    invoke-virtual {v11, v0}, Lnet/time4j/engine/j0$c;->h(Lnet/time4j/engine/s;)Lnet/time4j/engine/j0$c;

    .line 313
    invoke-virtual {v11}, Lnet/time4j/engine/j0$c;->k()Lnet/time4j/engine/j0;

    .line 316
    move-result-object v0

    .line 317
    sput-object v0, Lnet/time4j/calendar/CopticCalendar;->q:Lnet/time4j/engine/j0;

    .line 319
    return-void
.end method

.method private constructor <init>(III)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Lnet/time4j/engine/n;-><init>()V

    .line 3
    iput p1, p0, Lnet/time4j/calendar/CopticCalendar;->a:I

    .line 4
    iput p2, p0, Lnet/time4j/calendar/CopticCalendar;->b:I

    .line 5
    iput p3, p0, Lnet/time4j/calendar/CopticCalendar;->c:I

    return-void
.end method

.method synthetic constructor <init>(IIILnet/time4j/calendar/CopticCalendar$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Lnet/time4j/calendar/CopticCalendar;-><init>(III)V

    return-void
.end method

.method public static C0()Lnet/time4j/i1;
    .locals 3

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/g1;->SATURDAY:Lnet/time4j/g1;

    .line 3
    const/4 v1, 0x1

    .line 4
    sget-object v2, Lnet/time4j/g1;->FRIDAY:Lnet/time4j/g1;

    .line 6
    invoke-static {v0, v1, v2, v0}, Lnet/time4j/i1;->m(Lnet/time4j/g1;ILnet/time4j/g1;Lnet/time4j/g1;)Lnet/time4j/i1;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public static G0(III)Z
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/CopticCalendar;->p:Lnet/time4j/calendar/o;

    .line 3
    sget-object v1, Lnet/time4j/calendar/e;->ANNO_MARTYRUM:Lnet/time4j/calendar/e;

    .line 5
    invoke-interface {v0, v1, p0, p1, p2}, Lnet/time4j/calendar/o;->d(Lnet/time4j/engine/j;III)Z

    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static J0()Lnet/time4j/calendar/CopticCalendar;
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Lnet/time4j/w0;->g()Lnet/time4j/k1;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lnet/time4j/calendar/CopticCalendar;->q:Lnet/time4j/engine/j0;

    .line 7
    invoke-virtual {v0, v1}, Lnet/time4j/k1;->f(Lnet/time4j/engine/x;)Lnet/time4j/engine/r;

    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lnet/time4j/calendar/CopticCalendar;

    .line 13
    return-object v0
.end method

.method public static K0(III)Lnet/time4j/calendar/CopticCalendar;
    .locals 4

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/CopticCalendar;->p:Lnet/time4j/calendar/o;

    .line 3
    sget-object v1, Lnet/time4j/calendar/e;->ANNO_MARTYRUM:Lnet/time4j/calendar/e;

    .line 5
    invoke-interface {v0, v1, p0, p1, p2}, Lnet/time4j/calendar/o;->d(Lnet/time4j/engine/j;III)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    new-instance v0, Lnet/time4j/calendar/CopticCalendar;

    .line 13
    invoke-direct {v0, p0, p1, p2}, Lnet/time4j/calendar/CopticCalendar;-><init>(III)V

    .line 16
    return-object v0

    .line 17
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 19
    const-string v1, "Invalid Coptic date: year="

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

.method public static L0(ILnet/time4j/calendar/f;I)Lnet/time4j/calendar/CopticCalendar;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Lnet/time4j/calendar/f;->c()I

    .line 4
    move-result p1

    .line 5
    invoke-static {p0, p1, p2}, Lnet/time4j/calendar/CopticCalendar;->K0(III)Lnet/time4j/calendar/CopticCalendar;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method static synthetic k0()Lnet/time4j/calendar/o;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/CopticCalendar;->p:Lnet/time4j/calendar/o;

    .line 3
    return-object v0
.end method

.method static synthetic q0()Lnet/time4j/engine/j0;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/CopticCalendar;->q:Lnet/time4j/engine/j0;

    .line 3
    return-object v0
.end method

.method static synthetic r0()J
    .locals 2

    .prologue
    .line 1
    sget-wide v0, Lnet/time4j/calendar/CopticCalendar;->d:J

    .line 3
    return-wide v0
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

.method static synthetic s0(Lnet/time4j/calendar/CopticCalendar;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lnet/time4j/calendar/CopticCalendar;->a:I

    .line 3
    return p0
.end method

.method static synthetic t0(Lnet/time4j/calendar/CopticCalendar;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lnet/time4j/calendar/CopticCalendar;->b:I

    .line 3
    return p0
.end method

.method static synthetic u0(Lnet/time4j/calendar/CopticCalendar;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lnet/time4j/calendar/CopticCalendar;->c:I

    .line 3
    return p0
.end method

.method private writeReplace()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/calendar/CopticCalendar$SPX;

    .line 3
    invoke-direct {v0, p0}, Lnet/time4j/calendar/CopticCalendar$SPX;-><init>(Ljava/lang/Object;)V

    .line 6
    return-object v0
.end method

.method public static y0()Lnet/time4j/engine/j0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lnet/time4j/engine/j0<",
            "Lnet/time4j/calendar/CopticCalendar$i;",
            "Lnet/time4j/calendar/CopticCalendar;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/CopticCalendar;->q:Lnet/time4j/engine/j0;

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

.method public A0()Lnet/time4j/g1;
    .locals 4

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/CopticCalendar;->p:Lnet/time4j/calendar/o;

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

.method public B0()I
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/CopticCalendar;->l:Lnet/time4j/calendar/o0;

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

.method public D0()Lnet/time4j/calendar/e;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/e;->ANNO_MARTYRUM:Lnet/time4j/calendar/e;

    .line 3
    return-object v0
.end method

.method public E0()Lnet/time4j/calendar/f;
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lnet/time4j/calendar/CopticCalendar;->b:I

    .line 3
    invoke-static {v0}, Lnet/time4j/calendar/f;->e(I)Lnet/time4j/calendar/f;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public F0()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lnet/time4j/calendar/CopticCalendar;->a:I

    .line 3
    rem-int/lit8 v0, v0, 0x4

    .line 5
    const/4 v1, 0x3

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    const/4 v0, 0x1

    .line 9
    return v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return v0
.end method

.method public H0()I
    .locals 4

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/CopticCalendar;->p:Lnet/time4j/calendar/o;

    .line 3
    sget-object v1, Lnet/time4j/calendar/e;->ANNO_MARTYRUM:Lnet/time4j/calendar/e;

    .line 5
    iget v2, p0, Lnet/time4j/calendar/CopticCalendar;->a:I

    .line 7
    iget v3, p0, Lnet/time4j/calendar/CopticCalendar;->b:I

    .line 9
    invoke-interface {v0, v1, v2, v3}, Lnet/time4j/calendar/o;->c(Lnet/time4j/engine/j;II)I

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public I0()I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lnet/time4j/calendar/CopticCalendar;->F0()Z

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
            "Lnet/time4j/calendar/CopticCalendar$i;",
            "Lnet/time4j/calendar/CopticCalendar;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/CopticCalendar;->q:Lnet/time4j/engine/j0;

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
    instance-of v1, p1, Lnet/time4j/calendar/CopticCalendar;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_1

    .line 10
    check-cast p1, Lnet/time4j/calendar/CopticCalendar;

    .line 12
    iget v1, p0, Lnet/time4j/calendar/CopticCalendar;->c:I

    .line 14
    iget v3, p1, Lnet/time4j/calendar/CopticCalendar;->c:I

    .line 16
    if-ne v1, v3, :cond_1

    .line 18
    iget v1, p0, Lnet/time4j/calendar/CopticCalendar;->b:I

    .line 20
    iget v3, p1, Lnet/time4j/calendar/CopticCalendar;->b:I

    .line 22
    if-ne v1, v3, :cond_1

    .line 24
    iget v1, p0, Lnet/time4j/calendar/CopticCalendar;->a:I

    .line 26
    iget p1, p1, Lnet/time4j/calendar/CopticCalendar;->a:I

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
    iget v0, p0, Lnet/time4j/calendar/CopticCalendar;->c:I

    .line 3
    mul-int/lit8 v0, v0, 0x11

    .line 5
    iget v1, p0, Lnet/time4j/calendar/CopticCalendar;->b:I

    .line 7
    mul-int/lit8 v1, v1, 0x1f

    .line 9
    add-int/2addr v1, v0

    .line 10
    iget v0, p0, Lnet/time4j/calendar/CopticCalendar;->a:I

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
    iget v0, p0, Lnet/time4j/calendar/CopticCalendar;->a:I

    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    .prologue
    .line 1
    const/16 v0, 0x20

    .line 3
    const-string v1, "A.M.-"

    .line 5
    invoke-static {v0, v1}, Landroidx/fragment/app/a;->a(ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 8
    move-result-object v0

    .line 9
    iget v1, p0, Lnet/time4j/calendar/CopticCalendar;->a:I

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
    iget v2, p0, Lnet/time4j/calendar/CopticCalendar;->b:I

    .line 40
    const/16 v3, 0xa

    .line 42
    if-ge v2, v3, :cond_1

    .line 44
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 47
    :cond_1
    iget v2, p0, Lnet/time4j/calendar/CopticCalendar;->b:I

    .line 49
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 52
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 55
    iget v1, p0, Lnet/time4j/calendar/CopticCalendar;->c:I

    .line 57
    if-ge v1, v3, :cond_2

    .line 59
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 62
    :cond_2
    iget v1, p0, Lnet/time4j/calendar/CopticCalendar;->c:I

    .line 64
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 67
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    move-result-object v0

    .line 71
    return-object v0
.end method

.method public v0(Lnet/time4j/m0;)Lnet/time4j/u;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/m0;",
            ")",
            "Lnet/time4j/u<",
            "Lnet/time4j/calendar/CopticCalendar;",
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

.method public w()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lnet/time4j/calendar/CopticCalendar;->c:I

    .line 3
    return v0
.end method

.method public x0(II)Lnet/time4j/u;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Lnet/time4j/u<",
            "Lnet/time4j/calendar/CopticCalendar;",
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

.method protected z()Lnet/time4j/engine/x;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/CopticCalendar;->q:Lnet/time4j/engine/j0;

    .line 3
    return-object v0
.end method

.method protected z0()Lnet/time4j/calendar/CopticCalendar;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method
