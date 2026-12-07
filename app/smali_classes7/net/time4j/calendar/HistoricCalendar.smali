.class public final Lnet/time4j/calendar/HistoricCalendar;
.super Lnet/time4j/engine/m;
.source "HistoricCalendar.java"

# interfaces
.implements Lnet/time4j/format/h;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lnet/time4j/calendar/HistoricCalendar$SPX;,
        Lnet/time4j/calendar/HistoricCalendar$g;,
        Lnet/time4j/calendar/HistoricCalendar$h;,
        Lnet/time4j/calendar/HistoricCalendar$m;,
        Lnet/time4j/calendar/HistoricCalendar$j;,
        Lnet/time4j/calendar/HistoricCalendar$c;,
        Lnet/time4j/calendar/HistoricCalendar$d;,
        Lnet/time4j/calendar/HistoricCalendar$e;,
        Lnet/time4j/calendar/HistoricCalendar$i;,
        Lnet/time4j/calendar/HistoricCalendar$f;,
        Lnet/time4j/calendar/HistoricCalendar$l;,
        Lnet/time4j/calendar/HistoricCalendar$k;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lnet/time4j/engine/m<",
        "Lnet/time4j/calendar/HistoricCalendar;",
        ">;",
        "Lnet/time4j/format/h;"
    }
.end annotation

.annotation runtime Lnet/time4j/format/c;
    value = "historic"
.end annotation


# static fields
.field private static final b:I = 0x0

.field private static final c:I = 0x2

.field private static final d:I = 0x3

.field private static final e:I = 0x4

.field private static final f:I = 0x5

.field public static final g:Lnet/time4j/engine/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/engine/q<",
            "Lnet/time4j/history/j;",
            ">;"
        }
    .end annotation

    .annotation runtime Lnet/time4j/engine/d0;
        format = "G"
    .end annotation
.end field

.field public static final h:Lnet/time4j/engine/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/engine/q<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public static final i:Lnet/time4j/format/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/format/v<",
            "Ljava/lang/Integer;",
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
            "Lnet/time4j/e0;",
            "Lnet/time4j/calendar/HistoricCalendar;",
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
            "Lnet/time4j/calendar/HistoricCalendar;",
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
            "Lnet/time4j/calendar/HistoricCalendar;",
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
            "Lnet/time4j/calendar/HistoricCalendar;",
            ">;"
        }
    .end annotation

    .annotation runtime Lnet/time4j/engine/d0;
        format = "E"
    .end annotation
.end field

.field private static final n:Lnet/time4j/engine/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/engine/q<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private static final o:Lnet/time4j/calendar/r0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/calendar/r0<",
            "Lnet/time4j/calendar/HistoricCalendar;",
            ">;"
        }
    .end annotation
.end field

.field public static final p:Lnet/time4j/calendar/g0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/calendar/g0<",
            "Lnet/time4j/calendar/HistoricCalendar;",
            ">;"
        }
    .end annotation

    .annotation runtime Lnet/time4j/engine/d0;
        format = "F"
    .end annotation
.end field

.field private static final q:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lnet/time4j/engine/l<",
            "Lnet/time4j/calendar/HistoricCalendar;",
            ">;>;"
        }
    .end annotation
.end field

.field private static final r:Lnet/time4j/engine/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/engine/k<",
            "Lnet/time4j/calendar/HistoricCalendar;",
            ">;"
        }
    .end annotation
.end field

.field private static final serialVersionUID:J = 0x6b2fe2ea422da031L


# instance fields
.field private final transient a:Lnet/time4j/history/h;

.field private final gregorian:Lnet/time4j/l0;

.field private final history:Lnet/time4j/history/d;


# direct methods
.method static constructor <clinit>()V
    .locals 15

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/calendar/HistoricCalendar$c;

    .line 3
    invoke-direct {v0}, Lnet/time4j/calendar/HistoricCalendar$c;-><init>()V

    .line 6
    sput-object v0, Lnet/time4j/calendar/HistoricCalendar;->g:Lnet/time4j/engine/q;

    .line 8
    new-instance v1, Lnet/time4j/calendar/HistoricCalendar$j;

    .line 10
    invoke-static {}, Lnet/time4j/history/d;->E()Lnet/time4j/history/d;

    .line 13
    move-result-object v2

    .line 14
    invoke-virtual {v2}, Lnet/time4j/history/d;->b()Lnet/time4j/engine/q;

    .line 17
    move-result-object v2

    .line 18
    invoke-interface {v2}, Lnet/time4j/engine/q;->Y0()Ljava/lang/Object;

    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Ljava/lang/Integer;

    .line 24
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 27
    move-result v2

    .line 28
    invoke-static {}, Lnet/time4j/history/d;->E()Lnet/time4j/history/d;

    .line 31
    move-result-object v3

    .line 32
    invoke-virtual {v3}, Lnet/time4j/history/d;->b()Lnet/time4j/engine/q;

    .line 35
    move-result-object v3

    .line 36
    invoke-interface {v3}, Lnet/time4j/engine/q;->y0()Ljava/lang/Object;

    .line 39
    move-result-object v3

    .line 40
    check-cast v3, Ljava/lang/Integer;

    .line 42
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 45
    move-result v3

    .line 46
    const-string v4, "CENTURY_OF_ERA"

    .line 48
    const/4 v5, 0x0

    .line 49
    invoke-direct {v1, v4, v2, v3, v5}, Lnet/time4j/calendar/HistoricCalendar$j;-><init>(Ljava/lang/String;IILnet/time4j/calendar/HistoricCalendar$a;)V

    .line 52
    sput-object v1, Lnet/time4j/calendar/HistoricCalendar;->h:Lnet/time4j/engine/q;

    .line 54
    new-instance v2, Lnet/time4j/calendar/HistoricCalendar$m;

    .line 56
    invoke-direct {v2, v5}, Lnet/time4j/calendar/HistoricCalendar$m;-><init>(Lnet/time4j/calendar/HistoricCalendar$a;)V

    .line 59
    sput-object v2, Lnet/time4j/calendar/HistoricCalendar;->i:Lnet/time4j/format/v;

    .line 61
    new-instance v6, Lnet/time4j/calendar/HistoricCalendar$a;

    .line 63
    new-instance v11, Lnet/time4j/calendar/HistoricCalendar$h;

    .line 65
    const/4 v3, 0x1

    .line 66
    invoke-direct {v11, v3}, Lnet/time4j/calendar/HistoricCalendar$h;-><init>(Z)V

    .line 69
    new-instance v12, Lnet/time4j/calendar/HistoricCalendar$h;

    .line 71
    const/4 v4, 0x0

    .line 72
    invoke-direct {v12, v4}, Lnet/time4j/calendar/HistoricCalendar$h;-><init>(Z)V

    .line 75
    const-class v9, Lnet/time4j/e0;

    .line 77
    const/16 v10, 0x4d

    .line 79
    const-string v7, "MONTH_OF_YEAR"

    .line 81
    const-class v8, Lnet/time4j/calendar/HistoricCalendar;

    .line 83
    invoke-direct/range {v6 .. v12}, Lnet/time4j/calendar/service/i;-><init>(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;CLnet/time4j/engine/v;Lnet/time4j/engine/v;)V

    .line 86
    sput-object v6, Lnet/time4j/calendar/HistoricCalendar;->j:Lnet/time4j/calendar/o0;

    .line 88
    new-instance v7, Lnet/time4j/calendar/service/j;

    .line 90
    const-class v9, Lnet/time4j/calendar/HistoricCalendar;

    .line 92
    const/4 v10, 0x1

    .line 93
    const-string v8, "DAY_OF_MONTH"

    .line 95
    const/16 v11, 0x1f

    .line 97
    const/16 v12, 0x64

    .line 99
    invoke-direct/range {v7 .. v12}, Lnet/time4j/calendar/service/j;-><init>(Ljava/lang/String;Ljava/lang/Class;IIC)V

    .line 102
    sput-object v7, Lnet/time4j/calendar/HistoricCalendar;->k:Lnet/time4j/calendar/o0;

    .line 104
    new-instance v8, Lnet/time4j/calendar/service/j;

    .line 106
    const-class v10, Lnet/time4j/calendar/HistoricCalendar;

    .line 108
    const/4 v11, 0x1

    .line 109
    const-string v9, "DAY_OF_YEAR"

    .line 111
    const/16 v12, 0x16d

    .line 113
    const/16 v13, 0x44

    .line 115
    invoke-direct/range {v8 .. v13}, Lnet/time4j/calendar/service/j;-><init>(Ljava/lang/String;Ljava/lang/Class;IIC)V

    .line 118
    sput-object v8, Lnet/time4j/calendar/HistoricCalendar;->l:Lnet/time4j/calendar/o0;

    .line 120
    new-instance v9, Lnet/time4j/calendar/service/k;

    .line 122
    invoke-static {}, Lnet/time4j/calendar/HistoricCalendar;->t0()Lnet/time4j/i1;

    .line 125
    move-result-object v10

    .line 126
    const-class v11, Lnet/time4j/calendar/HistoricCalendar;

    .line 128
    invoke-direct {v9, v11, v10}, Lnet/time4j/calendar/service/k;-><init>(Ljava/lang/Class;Lnet/time4j/i1;)V

    .line 131
    sput-object v9, Lnet/time4j/calendar/HistoricCalendar;->m:Lnet/time4j/calendar/o0;

    .line 133
    new-instance v10, Lnet/time4j/calendar/HistoricCalendar$j;

    .line 135
    const-string v12, "HC_CONTINUOUS_DOM"

    .line 137
    const/16 v13, 0x1f

    .line 139
    invoke-direct {v10, v12, v3, v13, v5}, Lnet/time4j/calendar/HistoricCalendar$j;-><init>(Ljava/lang/String;IILnet/time4j/calendar/HistoricCalendar$a;)V

    .line 142
    sput-object v10, Lnet/time4j/calendar/HistoricCalendar;->n:Lnet/time4j/engine/q;

    .line 144
    new-instance v3, Lnet/time4j/calendar/r0;

    .line 146
    invoke-direct {v3, v11, v10, v9}, Lnet/time4j/calendar/r0;-><init>(Ljava/lang/Class;Lnet/time4j/engine/q;Lnet/time4j/engine/q;)V

    .line 149
    sput-object v3, Lnet/time4j/calendar/HistoricCalendar;->o:Lnet/time4j/calendar/r0;

    .line 151
    sput-object v3, Lnet/time4j/calendar/HistoricCalendar;->p:Lnet/time4j/calendar/g0;

    .line 153
    new-instance v5, Lnet/time4j/calendar/HistoricCalendar$l;

    .line 155
    invoke-direct {v5}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 158
    invoke-static {}, Lnet/time4j/history/d;->E()Lnet/time4j/history/d;

    .line 161
    move-result-object v12

    .line 162
    invoke-virtual {v12}, Lnet/time4j/history/d;->t()Ljava/lang/String;

    .line 165
    move-result-object v13

    .line 166
    new-instance v14, Lnet/time4j/calendar/HistoricCalendar$k;

    .line 168
    invoke-direct {v14, v12}, Lnet/time4j/calendar/HistoricCalendar$k;-><init>(Lnet/time4j/history/d;)V

    .line 171
    invoke-virtual {v5, v13, v14}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 174
    sput-object v5, Lnet/time4j/calendar/HistoricCalendar;->q:Ljava/util/Map;

    .line 176
    new-instance v12, Lnet/time4j/calendar/HistoricCalendar$g;

    .line 178
    invoke-direct {v12}, Ljava/lang/Object;-><init>()V

    .line 181
    invoke-static {v11, v12, v5}, Lnet/time4j/engine/k$b;->i(Ljava/lang/Class;Lnet/time4j/engine/u;Ljava/util/Map;)Lnet/time4j/engine/k$b;

    .line 184
    move-result-object v12

    .line 185
    sget-object v13, Lnet/time4j/l0;->p:Lnet/time4j/f;

    .line 187
    new-instance v14, Lnet/time4j/calendar/HistoricCalendar$e;

    .line 189
    invoke-direct {v14}, Ljava/lang/Object;-><init>()V

    .line 192
    invoke-virtual {v12, v13, v14}, Lnet/time4j/engine/k$b;->f(Lnet/time4j/engine/q;Lnet/time4j/engine/a0;)Lnet/time4j/engine/k$b;

    .line 195
    new-instance v13, Lnet/time4j/calendar/HistoricCalendar$d;

    .line 197
    invoke-direct {v13}, Ljava/lang/Object;-><init>()V

    .line 200
    invoke-virtual {v12, v0, v13}, Lnet/time4j/engine/k$b;->f(Lnet/time4j/engine/q;Lnet/time4j/engine/a0;)Lnet/time4j/engine/k$b;

    .line 203
    new-instance v0, Lnet/time4j/calendar/HistoricCalendar$f;

    .line 205
    const/4 v13, 0x4

    .line 206
    invoke-direct {v0, v13}, Lnet/time4j/calendar/HistoricCalendar$f;-><init>(I)V

    .line 209
    invoke-virtual {v12, v1, v0}, Lnet/time4j/engine/k$b;->f(Lnet/time4j/engine/q;Lnet/time4j/engine/a0;)Lnet/time4j/engine/k$b;

    .line 212
    new-instance v0, Lnet/time4j/calendar/HistoricCalendar$f;

    .line 214
    invoke-direct {v0, v4}, Lnet/time4j/calendar/HistoricCalendar$f;-><init>(I)V

    .line 217
    invoke-virtual {v12, v2, v0}, Lnet/time4j/engine/k$b;->f(Lnet/time4j/engine/q;Lnet/time4j/engine/a0;)Lnet/time4j/engine/k$b;

    .line 220
    new-instance v0, Lnet/time4j/calendar/HistoricCalendar$i;

    .line 222
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 225
    invoke-virtual {v12, v6, v0}, Lnet/time4j/engine/k$b;->f(Lnet/time4j/engine/q;Lnet/time4j/engine/a0;)Lnet/time4j/engine/k$b;

    .line 228
    sget-object v0, Lnet/time4j/calendar/d;->a:Lnet/time4j/engine/q;

    .line 230
    new-instance v1, Lnet/time4j/calendar/l0;

    .line 232
    invoke-direct {v1, v5, v8}, Lnet/time4j/calendar/l0;-><init>(Ljava/util/Map;Lnet/time4j/engine/q;)V

    .line 235
    invoke-virtual {v12, v0, v1}, Lnet/time4j/engine/k$b;->f(Lnet/time4j/engine/q;Lnet/time4j/engine/a0;)Lnet/time4j/engine/k$b;

    .line 238
    new-instance v0, Lnet/time4j/calendar/HistoricCalendar$f;

    .line 240
    const/4 v1, 0x5

    .line 241
    invoke-direct {v0, v1}, Lnet/time4j/calendar/HistoricCalendar$f;-><init>(I)V

    .line 244
    invoke-virtual {v12, v10, v0}, Lnet/time4j/engine/k$b;->f(Lnet/time4j/engine/q;Lnet/time4j/engine/a0;)Lnet/time4j/engine/k$b;

    .line 247
    new-instance v0, Lnet/time4j/calendar/HistoricCalendar$f;

    .line 249
    const/4 v1, 0x2

    .line 250
    invoke-direct {v0, v1}, Lnet/time4j/calendar/HistoricCalendar$f;-><init>(I)V

    .line 253
    invoke-virtual {v12, v7, v0}, Lnet/time4j/engine/k$b;->f(Lnet/time4j/engine/q;Lnet/time4j/engine/a0;)Lnet/time4j/engine/k$b;

    .line 256
    new-instance v0, Lnet/time4j/calendar/HistoricCalendar$f;

    .line 258
    const/4 v1, 0x3

    .line 259
    invoke-direct {v0, v1}, Lnet/time4j/calendar/HistoricCalendar$f;-><init>(I)V

    .line 262
    invoke-virtual {v12, v8, v0}, Lnet/time4j/engine/k$b;->f(Lnet/time4j/engine/q;Lnet/time4j/engine/a0;)Lnet/time4j/engine/k$b;

    .line 265
    new-instance v0, Lnet/time4j/calendar/s0;

    .line 267
    invoke-static {}, Lnet/time4j/calendar/HistoricCalendar;->t0()Lnet/time4j/i1;

    .line 270
    move-result-object v1

    .line 271
    new-instance v2, Lnet/time4j/calendar/HistoricCalendar$b;

    .line 273
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 276
    invoke-direct {v0, v1, v2}, Lnet/time4j/calendar/s0;-><init>(Lnet/time4j/i1;Lnet/time4j/engine/t;)V

    .line 279
    invoke-virtual {v12, v9, v0}, Lnet/time4j/engine/k$b;->f(Lnet/time4j/engine/q;Lnet/time4j/engine/a0;)Lnet/time4j/engine/k$b;

    .line 282
    new-instance v0, Lnet/time4j/calendar/r0$a;

    .line 284
    invoke-direct {v0, v3}, Lnet/time4j/calendar/r0$a;-><init>(Lnet/time4j/calendar/r0;)V

    .line 287
    invoke-virtual {v12, v3, v0}, Lnet/time4j/engine/k$b;->f(Lnet/time4j/engine/q;Lnet/time4j/engine/a0;)Lnet/time4j/engine/k$b;

    .line 290
    new-instance v0, Lnet/time4j/calendar/d$h;

    .line 292
    invoke-static {}, Lnet/time4j/calendar/HistoricCalendar;->t0()Lnet/time4j/i1;

    .line 295
    move-result-object v1

    .line 296
    invoke-direct {v0, v11, v7, v8, v1}, Lnet/time4j/calendar/d$h;-><init>(Ljava/lang/Class;Lnet/time4j/engine/q;Lnet/time4j/engine/q;Lnet/time4j/i1;)V

    .line 299
    invoke-virtual {v12, v0}, Lnet/time4j/engine/k$b;->g(Lnet/time4j/engine/s;)Lnet/time4j/engine/k$b;

    .line 302
    invoke-virtual {v12}, Lnet/time4j/engine/k$b;->h()Lnet/time4j/engine/k;

    .line 305
    move-result-object v0

    .line 306
    sput-object v0, Lnet/time4j/calendar/HistoricCalendar;->r:Lnet/time4j/engine/k;

    .line 308
    return-void
.end method

.method private constructor <init>(Lnet/time4j/history/d;Lnet/time4j/history/h;)V
    .locals 1

    .prologue
    .line 3
    invoke-direct {p0}, Lnet/time4j/engine/m;-><init>()V

    .line 4
    invoke-virtual {p1, p2}, Lnet/time4j/history/d;->d(Lnet/time4j/history/h;)Lnet/time4j/l0;

    move-result-object v0

    iput-object v0, p0, Lnet/time4j/calendar/HistoricCalendar;->gregorian:Lnet/time4j/l0;

    .line 5
    iput-object p2, p0, Lnet/time4j/calendar/HistoricCalendar;->a:Lnet/time4j/history/h;

    .line 6
    iput-object p1, p0, Lnet/time4j/calendar/HistoricCalendar;->history:Lnet/time4j/history/d;

    return-void
.end method

.method synthetic constructor <init>(Lnet/time4j/history/d;Lnet/time4j/history/h;Lnet/time4j/calendar/HistoricCalendar$a;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1, p2}, Lnet/time4j/calendar/HistoricCalendar;-><init>(Lnet/time4j/history/d;Lnet/time4j/history/h;)V

    return-void
.end method

.method private constructor <init>(Lnet/time4j/history/d;Lnet/time4j/l0;)V
    .locals 1

    .prologue
    .line 7
    invoke-direct {p0}, Lnet/time4j/engine/m;-><init>()V

    .line 8
    invoke-virtual {p1, p2}, Lnet/time4j/history/d;->e(Lnet/time4j/l0;)Lnet/time4j/history/h;

    move-result-object v0

    iput-object v0, p0, Lnet/time4j/calendar/HistoricCalendar;->a:Lnet/time4j/history/h;

    .line 9
    iput-object p2, p0, Lnet/time4j/calendar/HistoricCalendar;->gregorian:Lnet/time4j/l0;

    .line 10
    iput-object p1, p0, Lnet/time4j/calendar/HistoricCalendar;->history:Lnet/time4j/history/d;

    return-void
.end method

.method synthetic constructor <init>(Lnet/time4j/history/d;Lnet/time4j/l0;Lnet/time4j/calendar/HistoricCalendar$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lnet/time4j/calendar/HistoricCalendar;-><init>(Lnet/time4j/history/d;Lnet/time4j/l0;)V

    return-void
.end method

.method public static C0(Lnet/time4j/history/d;)Lnet/time4j/calendar/HistoricCalendar;
    .locals 3

    .prologue
    .line 1
    invoke-static {}, Lnet/time4j/w0;->g()Lnet/time4j/k1;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lnet/time4j/calendar/HistoricCalendar;->r:Lnet/time4j/engine/k;

    .line 7
    sget-object v2, Lnet/time4j/engine/g0;->a:Lnet/time4j/engine/g0;

    .line 9
    invoke-virtual {v0, v1, p0, v2}, Lnet/time4j/k1;->d(Lnet/time4j/engine/k;Lnet/time4j/engine/q0;Lnet/time4j/engine/g0;)Lnet/time4j/u;

    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0}, Lnet/time4j/u;->k()Ljava/lang/Object;

    .line 16
    move-result-object p0

    .line 17
    check-cast p0, Lnet/time4j/calendar/HistoricCalendar;

    .line 19
    return-object p0
.end method

.method private static D0(Lnet/time4j/history/d;Lnet/time4j/history/h;)Lnet/time4j/calendar/HistoricCalendar;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lnet/time4j/history/d;->B(Lnet/time4j/history/h;)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    new-instance v0, Lnet/time4j/calendar/HistoricCalendar;

    .line 9
    invoke-direct {v0, p0, p1}, Lnet/time4j/calendar/HistoricCalendar;-><init>(Lnet/time4j/history/d;Lnet/time4j/history/h;)V

    .line 12
    return-object v0

    .line 13
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 15
    new-instance v1, Ljava/lang/StringBuilder;

    .line 17
    const-string v2, "Historic date \""

    .line 19
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 22
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 25
    const-string p1, "\" invalid in history: "

    .line 27
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 33
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    move-result-object p0

    .line 37
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 40
    throw v0
.end method

.method public static E0(Lnet/time4j/history/d;Lnet/time4j/history/j;III)Lnet/time4j/calendar/HistoricCalendar;
    .locals 6

    .prologue
    .line 1
    sget-object v3, Lnet/time4j/history/p;->DUAL_DATING:Lnet/time4j/history/p;

    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p1

    .line 5
    move v2, p2

    .line 6
    move v4, p3

    .line 7
    move v5, p4

    .line 8
    invoke-static/range {v0 .. v5}, Lnet/time4j/calendar/HistoricCalendar;->F0(Lnet/time4j/history/d;Lnet/time4j/history/j;ILnet/time4j/history/p;II)Lnet/time4j/calendar/HistoricCalendar;

    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static F0(Lnet/time4j/history/d;Lnet/time4j/history/j;ILnet/time4j/history/p;II)Lnet/time4j/calendar/HistoricCalendar;
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Lnet/time4j/history/d;->w()Lnet/time4j/history/o;

    .line 4
    move-result-object v5

    .line 5
    move-object v0, p1

    .line 6
    move v1, p2

    .line 7
    move-object v4, p3

    .line 8
    move v2, p4

    .line 9
    move v3, p5

    .line 10
    invoke-static/range {v0 .. v5}, Lnet/time4j/history/h;->h(Lnet/time4j/history/j;IIILnet/time4j/history/p;Lnet/time4j/history/o;)Lnet/time4j/history/h;

    .line 13
    move-result-object p1

    .line 14
    invoke-static {p0, p1}, Lnet/time4j/calendar/HistoricCalendar;->D0(Lnet/time4j/history/d;Lnet/time4j/history/h;)Lnet/time4j/calendar/HistoricCalendar;

    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method static synthetic Z(Lnet/time4j/calendar/HistoricCalendar;)Lnet/time4j/history/d;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lnet/time4j/calendar/HistoricCalendar;->history:Lnet/time4j/history/d;

    .line 3
    return-object p0
.end method

.method static synthetic b0(Lnet/time4j/engine/d;)Lnet/time4j/history/d;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lnet/time4j/calendar/HistoricCalendar;->x0(Lnet/time4j/engine/d;)Lnet/time4j/history/d;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic c0()Lnet/time4j/engine/q;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/HistoricCalendar;->n:Lnet/time4j/engine/q;

    .line 3
    return-object v0
.end method

.method static synthetic d0()Lnet/time4j/engine/k;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/HistoricCalendar;->r:Lnet/time4j/engine/k;

    .line 3
    return-object v0
.end method

.method static synthetic f0(Lnet/time4j/calendar/HistoricCalendar;)Lnet/time4j/l0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lnet/time4j/calendar/HistoricCalendar;->gregorian:Lnet/time4j/l0;

    .line 3
    return-object p0
.end method

.method static synthetic g0(Lnet/time4j/calendar/HistoricCalendar;)Lnet/time4j/history/h;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lnet/time4j/calendar/HistoricCalendar;->a:Lnet/time4j/history/h;

    .line 3
    return-object p0
.end method

.method public static j0()Lnet/time4j/engine/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lnet/time4j/engine/k<",
            "Lnet/time4j/calendar/HistoricCalendar;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/HistoricCalendar;->r:Lnet/time4j/engine/k;

    .line 3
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

.method public static t0()Lnet/time4j/i1;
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

.method private writeReplace()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/calendar/HistoricCalendar$SPX;

    .line 3
    invoke-direct {v0, p0}, Lnet/time4j/calendar/HistoricCalendar$SPX;-><init>(Ljava/lang/Object;)V

    .line 6
    return-object v0
.end method

.method private static x0(Lnet/time4j/engine/d;)Lnet/time4j/history/d;
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/history/internal/a;->a:Lnet/time4j/engine/c;

    .line 3
    invoke-interface {p0, v0}, Lnet/time4j/engine/d;->c(Lnet/time4j/engine/c;)Z

    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 9
    invoke-interface {p0, v0}, Lnet/time4j/engine/d;->a(Lnet/time4j/engine/c;)Ljava/lang/Object;

    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Lnet/time4j/history/d;

    .line 15
    return-object p0

    .line 16
    :cond_0
    sget-object v0, Lnet/time4j/format/a;->b:Lnet/time4j/engine/c;

    .line 18
    const-string v1, "iso8601"

    .line 20
    invoke-interface {p0, v0, v1}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Ljava/lang/String;

    .line 26
    const-string v1, "historic"

    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_1

    .line 34
    sget-object v0, Lnet/time4j/format/a;->t:Lnet/time4j/engine/c;

    .line 36
    invoke-interface {p0, v0}, Lnet/time4j/engine/d;->c(Lnet/time4j/engine/c;)Z

    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_1

    .line 42
    invoke-interface {p0, v0}, Lnet/time4j/engine/d;->a(Lnet/time4j/engine/c;)Ljava/lang/Object;

    .line 45
    move-result-object p0

    .line 46
    check-cast p0, Ljava/lang/String;

    .line 48
    invoke-static {p0}, Lnet/time4j/history/d;->j(Ljava/lang/String;)Lnet/time4j/history/d;

    .line 51
    move-result-object p0

    .line 52
    return-object p0

    .line 53
    :cond_1
    sget-object v0, Lnet/time4j/format/a;->f:Lnet/time4j/engine/c;

    .line 55
    sget-object v1, Lnet/time4j/format/g;->SMART:Lnet/time4j/format/g;

    .line 57
    invoke-interface {p0, v0, v1}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    move-result-object v0

    .line 61
    check-cast v0, Lnet/time4j/format/g;

    .line 63
    invoke-virtual {v0}, Lnet/time4j/format/g;->c()Z

    .line 66
    move-result v0

    .line 67
    if-nez v0, :cond_2

    .line 69
    sget-object v0, Lnet/time4j/format/a;->c:Lnet/time4j/engine/c;

    .line 71
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 73
    invoke-interface {p0, v0, v1}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    move-result-object p0

    .line 77
    check-cast p0, Ljava/util/Locale;

    .line 79
    invoke-static {p0}, Lnet/time4j/history/d;->D(Ljava/util/Locale;)Lnet/time4j/history/d;

    .line 82
    move-result-object p0

    .line 83
    return-object p0

    .line 84
    :cond_2
    const/4 p0, 0x0

    .line 85
    return-object p0
.end method


# virtual methods
.method protected A()Lnet/time4j/engine/r;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method public A0()I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/calendar/HistoricCalendar;->history:Lnet/time4j/history/d;

    .line 3
    iget-object v1, p0, Lnet/time4j/calendar/HistoricCalendar;->a:Lnet/time4j/history/h;

    .line 5
    invoke-virtual {v1}, Lnet/time4j/history/h;->c()Lnet/time4j/history/j;

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0}, Lnet/time4j/calendar/HistoricCalendar;->l()I

    .line 12
    move-result v2

    .line 13
    invoke-virtual {v0, v1, v2}, Lnet/time4j/history/d;->v(Lnet/time4j/history/j;I)I

    .line 16
    move-result v0

    .line 17
    return v0
.end method

.method public B0()Lnet/time4j/calendar/HistoricCalendar;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/HistoricCalendar;->k:Lnet/time4j/calendar/o0;

    .line 3
    invoke-interface {v0}, Lnet/time4j/calendar/o0;->m()Lnet/time4j/engine/v;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0, v0}, Lnet/time4j/engine/r;->K(Lnet/time4j/engine/v;)Lnet/time4j/engine/r;

    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lnet/time4j/calendar/HistoricCalendar;

    .line 13
    return-object v0
.end method

.method public G0()Lnet/time4j/calendar/HistoricCalendar;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/calendar/HistoricCalendar;->history:Lnet/time4j/history/d;

    .line 3
    iget-object v1, p0, Lnet/time4j/calendar/HistoricCalendar;->a:Lnet/time4j/history/h;

    .line 5
    invoke-virtual {v1}, Lnet/time4j/history/h;->c()Lnet/time4j/history/j;

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0}, Lnet/time4j/calendar/HistoricCalendar;->l()I

    .line 12
    move-result v2

    .line 13
    invoke-virtual {v0, v1, v2}, Lnet/time4j/history/d;->m(Lnet/time4j/history/j;I)Lnet/time4j/history/h;

    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Lnet/time4j/calendar/HistoricCalendar;->history:Lnet/time4j/history/d;

    .line 19
    invoke-static {v1, v0}, Lnet/time4j/calendar/HistoricCalendar;->D0(Lnet/time4j/history/d;Lnet/time4j/history/h;)Lnet/time4j/calendar/HistoricCalendar;

    .line 22
    move-result-object v0

    .line 23
    return-object v0
.end method

.method protected N()Lnet/time4j/engine/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lnet/time4j/engine/k<",
            "Lnet/time4j/calendar/HistoricCalendar;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/HistoricCalendar;->r:Lnet/time4j/engine/k;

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
    instance-of v1, p1, Lnet/time4j/calendar/HistoricCalendar;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_1

    .line 10
    check-cast p1, Lnet/time4j/calendar/HistoricCalendar;

    .line 12
    iget-object v1, p0, Lnet/time4j/calendar/HistoricCalendar;->gregorian:Lnet/time4j/l0;

    .line 14
    iget-object v3, p1, Lnet/time4j/calendar/HistoricCalendar;->gregorian:Lnet/time4j/l0;

    .line 16
    invoke-virtual {v1, v3}, Lnet/time4j/l0;->equals(Ljava/lang/Object;)Z

    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

    .line 22
    iget-object v1, p0, Lnet/time4j/calendar/HistoricCalendar;->history:Lnet/time4j/history/d;

    .line 24
    iget-object v3, p1, Lnet/time4j/calendar/HistoricCalendar;->history:Lnet/time4j/history/d;

    .line 26
    invoke-virtual {v1, v3}, Lnet/time4j/history/d;->equals(Ljava/lang/Object;)Z

    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_1

    .line 32
    iget-object v1, p0, Lnet/time4j/calendar/HistoricCalendar;->a:Lnet/time4j/history/h;

    .line 34
    iget-object p1, p1, Lnet/time4j/calendar/HistoricCalendar;->a:Lnet/time4j/history/h;

    .line 36
    invoke-virtual {v1, p1}, Lnet/time4j/history/h;->equals(Ljava/lang/Object;)Z

    .line 39
    move-result p1

    .line 40
    if-eqz p1, :cond_1

    .line 42
    return v0

    .line 43
    :cond_1
    return v2
.end method

.method public h0(Lnet/time4j/m0;)Lnet/time4j/u;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/m0;",
            ")",
            "Lnet/time4j/u<",
            "Lnet/time4j/calendar/HistoricCalendar;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Lnet/time4j/u;->e(Lnet/time4j/engine/m;Lnet/time4j/m0;)Lnet/time4j/u;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public hashCode()I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/calendar/HistoricCalendar;->gregorian:Lnet/time4j/l0;

    .line 3
    invoke-virtual {v0}, Lnet/time4j/l0;->hashCode()I

    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x11

    .line 9
    iget-object v1, p0, Lnet/time4j/calendar/HistoricCalendar;->history:Lnet/time4j/history/d;

    .line 11
    invoke-virtual {v1}, Lnet/time4j/history/d;->hashCode()I

    .line 14
    move-result v1

    .line 15
    mul-int/lit8 v1, v1, 0x1f

    .line 17
    add-int/2addr v1, v0

    .line 18
    return v1
.end method

.method public i0(II)Lnet/time4j/u;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Lnet/time4j/u<",
            "Lnet/time4j/calendar/HistoricCalendar;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1, p2}, Lnet/time4j/m0;->g1(II)Lnet/time4j/m0;

    .line 4
    move-result-object p1

    .line 5
    invoke-static {p0, p1}, Lnet/time4j/u;->e(Lnet/time4j/engine/m;Lnet/time4j/m0;)Lnet/time4j/u;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public k0()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/calendar/HistoricCalendar;->history:Lnet/time4j/history/d;

    .line 3
    invoke-virtual {v0}, Lnet/time4j/history/d;->b()Lnet/time4j/engine/q;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0, v0}, Lnet/time4j/engine/r;->s(Lnet/time4j/engine/q;)I

    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public l()I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/calendar/HistoricCalendar;->a:Lnet/time4j/history/h;

    .line 3
    iget-object v1, p0, Lnet/time4j/calendar/HistoricCalendar;->history:Lnet/time4j/history/d;

    .line 5
    invoke-virtual {v1}, Lnet/time4j/history/d;->w()Lnet/time4j/history/o;

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Lnet/time4j/history/h;->f(Lnet/time4j/history/o;)I

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method protected q0()Lnet/time4j/calendar/HistoricCalendar;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method public r0()Lnet/time4j/g1;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/calendar/HistoricCalendar;->gregorian:Lnet/time4j/l0;

    .line 3
    invoke-virtual {v0}, Lnet/time4j/engine/n;->d()J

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

.method public s0()I
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/HistoricCalendar;->l:Lnet/time4j/calendar/o0;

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

.method public t()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/calendar/HistoricCalendar;->history:Lnet/time4j/history/d;

    .line 3
    invoke-virtual {v0}, Lnet/time4j/history/d;->t()Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const/16 v1, 0x20

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 8
    iget-object v1, p0, Lnet/time4j/calendar/HistoricCalendar;->a:Lnet/time4j/history/h;

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 13
    const/16 v1, 0x5b

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 18
    iget-object v1, p0, Lnet/time4j/calendar/HistoricCalendar;->history:Lnet/time4j/history/d;

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    const/16 v1, 0x5d

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 28
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    move-result-object v0

    .line 32
    return-object v0
.end method

.method public u0()Lnet/time4j/history/j;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/calendar/HistoricCalendar;->a:Lnet/time4j/history/h;

    .line 3
    invoke-virtual {v0}, Lnet/time4j/history/h;->c()Lnet/time4j/history/j;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public v0()Lnet/time4j/history/d;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/calendar/HistoricCalendar;->history:Lnet/time4j/history/d;

    .line 3
    return-object v0
.end method

.method public w()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/calendar/HistoricCalendar;->a:Lnet/time4j/history/h;

    .line 3
    invoke-virtual {v0}, Lnet/time4j/history/h;->b()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public y0()Lnet/time4j/e0;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/calendar/HistoricCalendar;->a:Lnet/time4j/history/h;

    .line 3
    invoke-virtual {v0}, Lnet/time4j/history/h;->d()I

    .line 6
    move-result v0

    .line 7
    invoke-static {v0}, Lnet/time4j/e0;->n(I)Lnet/time4j/e0;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method protected z()Lnet/time4j/engine/x;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/HistoricCalendar;->r:Lnet/time4j/engine/k;

    .line 3
    return-object v0
.end method

.method public z0()I
    .locals 3

    .prologue
    .line 1
    :try_start_0
    sget-object v0, Lnet/time4j/calendar/HistoricCalendar;->k:Lnet/time4j/calendar/o0;

    .line 3
    invoke-virtual {p0, v0}, Lnet/time4j/engine/r;->i(Lnet/time4j/engine/q;)Ljava/lang/Object;

    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Ljava/lang/Integer;

    .line 9
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 12
    move-result v1

    .line 13
    invoke-virtual {p0, v0, v1}, Lnet/time4j/engine/r;->H(Lnet/time4j/engine/q;I)Lnet/time4j/engine/r;

    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lnet/time4j/calendar/HistoricCalendar;

    .line 19
    iget-object v1, v1, Lnet/time4j/calendar/HistoricCalendar;->gregorian:Lnet/time4j/l0;

    .line 21
    invoke-virtual {p0, v0}, Lnet/time4j/engine/r;->p(Lnet/time4j/engine/q;)Ljava/lang/Object;

    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Ljava/lang/Integer;

    .line 27
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 30
    move-result v2

    .line 31
    invoke-virtual {p0, v0, v2}, Lnet/time4j/engine/r;->H(Lnet/time4j/engine/q;I)Lnet/time4j/engine/r;

    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Lnet/time4j/calendar/HistoricCalendar;

    .line 37
    iget-object v0, v0, Lnet/time4j/calendar/HistoricCalendar;->gregorian:Lnet/time4j/l0;

    .line 39
    invoke-static {v1, v0}, Lnet/time4j/engine/i;->b(Lnet/time4j/engine/h;Lnet/time4j/engine/h;)Lnet/time4j/engine/i;

    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {v0}, Lnet/time4j/engine/i;->d()J

    .line 46
    move-result-wide v0
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 47
    long-to-int v0, v0

    .line 48
    add-int/lit8 v0, v0, 0x1

    .line 50
    return v0

    .line 51
    :catch_0
    const/4 v0, -0x1

    .line 52
    return v0
.end method
