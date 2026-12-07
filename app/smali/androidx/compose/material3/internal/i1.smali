.class public final Landroidx/compose/material3/internal/i1;
.super Landroidx/compose/material3/internal/h1;
.source "CalendarModelImpl.android.kt"


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x1a
.end annotation

.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/material3/internal/i1$a;,
        Landroidx/compose/material3/internal/i1$b;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nCalendarModelImpl.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CalendarModelImpl.android.kt\nandroidx/compose/material3/internal/CalendarModelImpl\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,232:1\n150#2,3:233\n34#2,6:236\n153#2:242\n*S KotlinDebug\n*F\n+ 1 CalendarModelImpl.android.kt\nandroidx/compose/material3/internal/CalendarModelImpl\n*L\n69#1:233,3\n69#1:236,6\n69#1:242\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0008\n\u0002\u0010\u0008\n\u0002\u0008\r\n\u0002\u0010\u000e\n\u0002\u0008\u000c\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u0001\u0018\u0000 \u00162\u00020\u0001:\u0001-B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0008\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0013\u0010\u000c\u001a\u00020\u0007*\u00020\tH\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0013\u0010\u000f\u001a\u00020\u0007*\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\u00020\u00112\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001dH\u0016\u00a2\u0006\u0004\u0008 \u0010!J\u0017\u0010\"\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\"\u0010#J\u001f\u0010&\u001a\u00020\t2\u0006\u0010$\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u001dH\u0016\u00a2\u0006\u0004\u0008&\u0010\'J\u001f\u0010)\u001a\u00020\t2\u0006\u0010$\u001a\u00020\t2\u0006\u0010(\u001a\u00020\u001dH\u0016\u00a2\u0006\u0004\u0008)\u0010\'J+\u0010-\u001a\u00020+2\u0006\u0010*\u001a\u00020\u00142\u0006\u0010,\u001a\u00020+2\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016\u00a2\u0006\u0004\u0008-\u0010.J-\u0010/\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001a\u001a\u00020+2\u0006\u0010,\u001a\u00020+2\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016\u00a2\u0006\u0004\u0008/\u00100J\u000f\u00101\u001a\u00020+H\u0016\u00a2\u0006\u0004\u00081\u00102R\u001a\u00107\u001a\u00020\u001d8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u00083\u00104\u001a\u0004\u00085\u00106R,\u0010>\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020+09088\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008:\u0010;\u001a\u0004\u0008<\u0010=R\u0014\u0010A\u001a\u00020\u000e8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008?\u0010@\u00a8\u0006B"
    }
    d2 = {
        "Landroidx/compose/material3/internal/i1;",
        "Landroidx/compose/material3/internal/h1;",
        "Ljava/util/Locale;",
        "Landroidx/compose/material3/CalendarLocale;",
        "locale",
        "<init>",
        "(Ljava/util/Locale;)V",
        "Ljava/time/LocalDate;",
        "firstDayLocalDate",
        "Landroidx/compose/material3/internal/l1;",
        "v",
        "(Ljava/time/LocalDate;)Landroidx/compose/material3/internal/l1;",
        "x",
        "(Landroidx/compose/material3/internal/l1;)Ljava/time/LocalDate;",
        "Landroidx/compose/material3/internal/g1;",
        "w",
        "(Landroidx/compose/material3/internal/g1;)Ljava/time/LocalDate;",
        "Landroidx/compose/material3/internal/t1;",
        "g",
        "(Ljava/util/Locale;)Landroidx/compose/material3/internal/t1;",
        "",
        "timeInMillis",
        "f",
        "(J)Landroidx/compose/material3/internal/g1;",
        "n",
        "(J)Landroidx/compose/material3/internal/l1;",
        "date",
        "o",
        "(Landroidx/compose/material3/internal/g1;)Landroidx/compose/material3/internal/l1;",
        "",
        "year",
        "month",
        "m",
        "(II)Landroidx/compose/material3/internal/l1;",
        "i",
        "(Landroidx/compose/material3/internal/g1;)I",
        "from",
        "addedMonthsCount",
        "t",
        "(Landroidx/compose/material3/internal/l1;I)Landroidx/compose/material3/internal/l1;",
        "subtractedMonthsCount",
        "r",
        "utcTimeMillis",
        "",
        "pattern",
        "a",
        "(JLjava/lang/String;Ljava/util/Locale;)Ljava/lang/String;",
        "s",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;)Landroidx/compose/material3/internal/g1;",
        "toString",
        "()Ljava/lang/String;",
        "d",
        "I",
        "j",
        "()I",
        "firstDayOfWeek",
        "",
        "Lkotlin/Pair;",
        "e",
        "Ljava/util/List;",
        "q",
        "()Ljava/util/List;",
        "weekdayNames",
        "p",
        "()Landroidx/compose/material3/internal/g1;",
        "today",
        "material3"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nCalendarModelImpl.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CalendarModelImpl.android.kt\nandroidx/compose/material3/internal/CalendarModelImpl\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,232:1\n150#2,3:233\n34#2,6:236\n153#2:242\n*S KotlinDebug\n*F\n+ 1 CalendarModelImpl.android.kt\nandroidx/compose/material3/internal/CalendarModelImpl\n*L\n69#1:233,3\n69#1:236,6\n69#1:242\n*E\n"
    }
.end annotation


# static fields
.field public static final f:Landroidx/compose/material3/internal/i1$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final g:I = 0x8

.field private static final h:Ljava/time/ZoneId;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final d:I

.field private final e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/internal/i1$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material3/internal/i1;->f:Landroidx/compose/material3/internal/i1$a;

    .line 8
    const-string v0, "UTC"

    .line 10
    invoke-static {v0}, Ljava/time/ZoneId;->of(Ljava/lang/String;)Ljava/time/ZoneId;

    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Landroidx/compose/material3/internal/i1;->h:Ljava/time/ZoneId;

    .line 16
    return-void
.end method

.method public constructor <init>(Ljava/util/Locale;)V
    .locals 7
    .param p1    # Ljava/util/Locale;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/material3/internal/h1;-><init>(Ljava/util/Locale;)V

    .line 4
    invoke-static {p1}, Ljava/time/temporal/WeekFields;->of(Ljava/util/Locale;)Ljava/time/temporal/WeekFields;

    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Ljava/time/temporal/WeekFields;->getFirstDayOfWeek()Ljava/time/DayOfWeek;

    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Ljava/time/DayOfWeek;->getValue()I

    .line 15
    move-result v0

    .line 16
    iput v0, p0, Landroidx/compose/material3/internal/i1;->d:I

    .line 18
    sget-object v0, Landroidx/compose/material3/internal/i1$b;->a:Lkotlin/enums/EnumEntries;

    .line 20
    new-instance v1, Ljava/util/ArrayList;

    .line 22
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 25
    move-result v2

    .line 26
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 29
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 32
    move-result v2

    .line 33
    const/4 v3, 0x0

    .line 34
    :goto_0
    if-ge v3, v2, :cond_0

    .line 36
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 39
    move-result-object v4

    .line 40
    check-cast v4, Ljava/time/DayOfWeek;

    .line 42
    sget-object v5, Ljava/time/format/TextStyle;->FULL_STANDALONE:Ljava/time/format/TextStyle;

    .line 44
    invoke-virtual {v4, v5, p1}, Ljava/time/DayOfWeek;->getDisplayName(Ljava/time/format/TextStyle;Ljava/util/Locale;)Ljava/lang/String;

    .line 47
    move-result-object v5

    .line 48
    sget-object v6, Ljava/time/format/TextStyle;->NARROW_STANDALONE:Ljava/time/format/TextStyle;

    .line 50
    invoke-virtual {v4, v6, p1}, Ljava/time/DayOfWeek;->getDisplayName(Ljava/time/format/TextStyle;Ljava/util/Locale;)Ljava/lang/String;

    .line 53
    move-result-object v4

    .line 54
    new-instance v6, Lkotlin/Pair;

    .line 56
    invoke-direct {v6, v5, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 59
    invoke-interface {v1, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 62
    add-int/lit8 v3, v3, 0x1

    .line 64
    goto :goto_0

    .line 65
    :cond_0
    iput-object v1, p0, Landroidx/compose/material3/internal/i1;->e:Ljava/util/List;

    .line 67
    return-void
.end method

.method public static final synthetic u()Ljava/time/ZoneId;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material3/internal/i1;->h:Ljava/time/ZoneId;

    .line 3
    return-object v0
.end method

.method private final v(Ljava/time/LocalDate;)Landroidx/compose/material3/internal/l1;
    .locals 8

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/time/LocalDate;->getDayOfWeek()Ljava/time/DayOfWeek;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/time/DayOfWeek;->getValue()I

    .line 8
    move-result v0

    .line 9
    iget v1, p0, Landroidx/compose/material3/internal/i1;->d:I

    .line 11
    sub-int/2addr v0, v1

    .line 12
    if-gez v0, :cond_0

    .line 14
    add-int/lit8 v0, v0, 0x7

    .line 16
    :cond_0
    move v5, v0

    .line 17
    sget-object v0, Ljava/time/LocalTime;->MIDNIGHT:Ljava/time/LocalTime;

    .line 19
    invoke-virtual {p1, v0}, Ljava/time/LocalDate;->atTime(Ljava/time/LocalTime;)Ljava/time/LocalDateTime;

    .line 22
    move-result-object v0

    .line 23
    sget-object v1, Landroidx/compose/material3/internal/i1;->h:Ljava/time/ZoneId;

    .line 25
    invoke-virtual {v0, v1}, Ljava/time/LocalDateTime;->atZone(Ljava/time/ZoneId;)Ljava/time/ZonedDateTime;

    .line 28
    move-result-object v0

    .line 29
    invoke-interface {v0}, Ljava/time/chrono/ChronoZonedDateTime;->toInstant()Ljava/time/Instant;

    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Ljava/time/Instant;->toEpochMilli()J

    .line 36
    move-result-wide v6

    .line 37
    new-instance v1, Landroidx/compose/material3/internal/l1;

    .line 39
    invoke-virtual {p1}, Ljava/time/LocalDate;->getYear()I

    .line 42
    move-result v2

    .line 43
    invoke-virtual {p1}, Ljava/time/LocalDate;->getMonthValue()I

    .line 46
    move-result v3

    .line 47
    invoke-virtual {p1}, Ljava/time/LocalDate;->lengthOfMonth()I

    .line 50
    move-result v4

    .line 51
    invoke-direct/range {v1 .. v7}, Landroidx/compose/material3/internal/l1;-><init>(IIIIJ)V

    .line 54
    return-object v1
.end method

.method private final w(Landroidx/compose/material3/internal/g1;)Ljava/time/LocalDate;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/material3/internal/g1;->l()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroidx/compose/material3/internal/g1;->j()I

    .line 8
    move-result v1

    .line 9
    invoke-virtual {p1}, Landroidx/compose/material3/internal/g1;->i()I

    .line 12
    move-result p1

    .line 13
    invoke-static {v0, v1, p1}, Ljava/time/LocalDate;->of(III)Ljava/time/LocalDate;

    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method private final x(Landroidx/compose/material3/internal/l1;)Ljava/time/LocalDate;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/material3/internal/l1;->m()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Ljava/time/Instant;->ofEpochMilli(J)Ljava/time/Instant;

    .line 8
    move-result-object p1

    .line 9
    sget-object v0, Landroidx/compose/material3/internal/i1;->h:Ljava/time/ZoneId;

    .line 11
    invoke-virtual {p1, v0}, Ljava/time/Instant;->atZone(Ljava/time/ZoneId;)Ljava/time/ZonedDateTime;

    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, Ljava/time/ZonedDateTime;->toLocalDate()Ljava/time/LocalDate;

    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method


# virtual methods
.method public a(JLjava/lang/String;Ljava/util/Locale;)Ljava/lang/String;
    .locals 6
    .param p3    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Ljava/util/Locale;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material3/internal/i1;->f:Landroidx/compose/material3/internal/i1$a;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/material3/internal/h1;->k()Ljava/util/Map;

    .line 6
    move-result-object v5

    .line 7
    move-wide v1, p1

    .line 8
    move-object v3, p3

    .line 9
    move-object v4, p4

    .line 10
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/material3/internal/i1$a;->b(JLjava/lang/String;Ljava/util/Locale;Ljava/util/Map;)Ljava/lang/String;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public f(J)Landroidx/compose/material3/internal/g1;
    .locals 6
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1, p2}, Ljava/time/Instant;->ofEpochMilli(J)Ljava/time/Instant;

    .line 4
    move-result-object p1

    .line 5
    sget-object p2, Landroidx/compose/material3/internal/i1;->h:Ljava/time/ZoneId;

    .line 7
    invoke-virtual {p1, p2}, Ljava/time/Instant;->atZone(Ljava/time/ZoneId;)Ljava/time/ZonedDateTime;

    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Ljava/time/ZonedDateTime;->toLocalDate()Ljava/time/LocalDate;

    .line 14
    move-result-object p1

    .line 15
    new-instance v0, Landroidx/compose/material3/internal/g1;

    .line 17
    invoke-virtual {p1}, Ljava/time/LocalDate;->getYear()I

    .line 20
    move-result v1

    .line 21
    invoke-virtual {p1}, Ljava/time/LocalDate;->getMonthValue()I

    .line 24
    move-result v2

    .line 25
    invoke-virtual {p1}, Ljava/time/LocalDate;->getDayOfMonth()I

    .line 28
    move-result v3

    .line 29
    invoke-virtual {p1}, Ljava/time/LocalDate;->atStartOfDay()Ljava/time/LocalDateTime;

    .line 32
    move-result-object p1

    .line 33
    sget-object p2, Ljava/time/ZoneOffset;->UTC:Ljava/time/ZoneOffset;

    .line 35
    invoke-interface {p1, p2}, Ljava/time/chrono/ChronoLocalDateTime;->toEpochSecond(Ljava/time/ZoneOffset;)J

    .line 38
    move-result-wide p1

    .line 39
    const/16 v4, 0x3e8

    .line 41
    int-to-long v4, v4

    .line 42
    mul-long/2addr v4, p1

    .line 43
    invoke-direct/range {v0 .. v5}, Landroidx/compose/material3/internal/g1;-><init>(IIIJ)V

    .line 46
    return-object v0
.end method

.method public g(Ljava/util/Locale;)Landroidx/compose/material3/internal/t1;
    .locals 3
    .param p1    # Ljava/util/Locale;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Ljava/time/format/FormatStyle;->SHORT:Ljava/time/format/FormatStyle;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {p1}, Ljava/time/chrono/Chronology;->ofLocale(Ljava/util/Locale;)Ljava/time/chrono/Chronology;

    .line 7
    move-result-object v2

    .line 8
    invoke-static {v0, v1, v2, p1}, Ljava/time/format/DateTimeFormatterBuilder;->getLocalizedDateTimePattern(Ljava/time/format/FormatStyle;Ljava/time/format/FormatStyle;Ljava/time/chrono/Chronology;Ljava/util/Locale;)Ljava/lang/String;

    .line 11
    move-result-object p1

    .line 12
    invoke-static {p1}, Landroidx/compose/material3/internal/j1;->a(Ljava/lang/String;)Landroidx/compose/material3/internal/t1;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public i(Landroidx/compose/material3/internal/g1;)I
    .locals 0
    .param p1    # Landroidx/compose/material3/internal/g1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/material3/internal/i1;->w(Landroidx/compose/material3/internal/g1;)Ljava/time/LocalDate;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Ljava/time/LocalDate;->getDayOfWeek()Ljava/time/DayOfWeek;

    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Ljava/time/DayOfWeek;->getValue()I

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public j()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material3/internal/i1;->d:I

    .line 3
    return v0
.end method

.method public m(II)Landroidx/compose/material3/internal/l1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p1, p2, v0}, Ljava/time/LocalDate;->of(III)Ljava/time/LocalDate;

    .line 5
    move-result-object p1

    .line 6
    invoke-direct {p0, p1}, Landroidx/compose/material3/internal/i1;->v(Ljava/time/LocalDate;)Landroidx/compose/material3/internal/l1;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public n(J)Landroidx/compose/material3/internal/l1;
    .locals 0
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1, p2}, Ljava/time/Instant;->ofEpochMilli(J)Ljava/time/Instant;

    .line 4
    move-result-object p1

    .line 5
    sget-object p2, Landroidx/compose/material3/internal/i1;->h:Ljava/time/ZoneId;

    .line 7
    invoke-virtual {p1, p2}, Ljava/time/Instant;->atZone(Ljava/time/ZoneId;)Ljava/time/ZonedDateTime;

    .line 10
    move-result-object p1

    .line 11
    const/4 p2, 0x1

    .line 12
    invoke-virtual {p1, p2}, Ljava/time/ZonedDateTime;->withDayOfMonth(I)Ljava/time/ZonedDateTime;

    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p1}, Ljava/time/ZonedDateTime;->toLocalDate()Ljava/time/LocalDate;

    .line 19
    move-result-object p1

    .line 20
    invoke-direct {p0, p1}, Landroidx/compose/material3/internal/i1;->v(Ljava/time/LocalDate;)Landroidx/compose/material3/internal/l1;

    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method

.method public o(Landroidx/compose/material3/internal/g1;)Landroidx/compose/material3/internal/l1;
    .locals 2
    .param p1    # Landroidx/compose/material3/internal/g1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/material3/internal/g1;->l()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroidx/compose/material3/internal/g1;->j()I

    .line 8
    move-result p1

    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-static {v0, p1, v1}, Ljava/time/LocalDate;->of(III)Ljava/time/LocalDate;

    .line 13
    move-result-object p1

    .line 14
    invoke-direct {p0, p1}, Landroidx/compose/material3/internal/i1;->v(Ljava/time/LocalDate;)Landroidx/compose/material3/internal/l1;

    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public p()Landroidx/compose/material3/internal/g1;
    .locals 7
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Ljava/time/LocalDate;->now()Ljava/time/LocalDate;

    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Landroidx/compose/material3/internal/g1;

    .line 7
    invoke-virtual {v0}, Ljava/time/LocalDate;->getYear()I

    .line 10
    move-result v2

    .line 11
    invoke-virtual {v0}, Ljava/time/LocalDate;->getMonthValue()I

    .line 14
    move-result v3

    .line 15
    invoke-virtual {v0}, Ljava/time/LocalDate;->getDayOfMonth()I

    .line 18
    move-result v4

    .line 19
    sget-object v5, Ljava/time/LocalTime;->MIDNIGHT:Ljava/time/LocalTime;

    .line 21
    invoke-virtual {v0, v5}, Ljava/time/LocalDate;->atTime(Ljava/time/LocalTime;)Ljava/time/LocalDateTime;

    .line 24
    move-result-object v0

    .line 25
    sget-object v5, Landroidx/compose/material3/internal/i1;->h:Ljava/time/ZoneId;

    .line 27
    invoke-virtual {v0, v5}, Ljava/time/LocalDateTime;->atZone(Ljava/time/ZoneId;)Ljava/time/ZonedDateTime;

    .line 30
    move-result-object v0

    .line 31
    invoke-interface {v0}, Ljava/time/chrono/ChronoZonedDateTime;->toInstant()Ljava/time/Instant;

    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0}, Ljava/time/Instant;->toEpochMilli()J

    .line 38
    move-result-wide v5

    .line 39
    invoke-direct/range {v1 .. v6}, Landroidx/compose/material3/internal/g1;-><init>(IIIJ)V

    .line 42
    return-object v1
.end method

.method public q()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/i1;->e:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public r(Landroidx/compose/material3/internal/l1;I)Landroidx/compose/material3/internal/l1;
    .locals 2
    .param p1    # Landroidx/compose/material3/internal/l1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    if-gtz p2, :cond_0

    .line 3
    return-object p1

    .line 4
    :cond_0
    invoke-direct {p0, p1}, Landroidx/compose/material3/internal/i1;->x(Landroidx/compose/material3/internal/l1;)Ljava/time/LocalDate;

    .line 7
    move-result-object p1

    .line 8
    int-to-long v0, p2

    .line 9
    invoke-virtual {p1, v0, v1}, Ljava/time/LocalDate;->minusMonths(J)Ljava/time/LocalDate;

    .line 12
    move-result-object p1

    .line 13
    invoke-direct {p0, p1}, Landroidx/compose/material3/internal/i1;->v(Ljava/time/LocalDate;)Landroidx/compose/material3/internal/l1;

    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public s(Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;)Landroidx/compose/material3/internal/g1;
    .locals 6
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Ljava/util/Locale;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material3/internal/i1;->f:Landroidx/compose/material3/internal/i1$a;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/material3/internal/h1;->k()Ljava/util/Map;

    .line 6
    move-result-object v1

    .line 7
    invoke-static {v0, p2, p3, v1}, Landroidx/compose/material3/internal/i1$a;->a(Landroidx/compose/material3/internal/i1$a;Ljava/lang/String;Ljava/util/Locale;Ljava/util/Map;)Ljava/time/format/DateTimeFormatter;

    .line 10
    move-result-object p2

    .line 11
    :try_start_0
    invoke-static {p1, p2}, Ljava/time/LocalDate;->parse(Ljava/lang/CharSequence;Ljava/time/format/DateTimeFormatter;)Ljava/time/LocalDate;

    .line 14
    move-result-object p1

    .line 15
    new-instance v0, Landroidx/compose/material3/internal/g1;

    .line 17
    invoke-virtual {p1}, Ljava/time/LocalDate;->getYear()I

    .line 20
    move-result v1

    .line 21
    invoke-virtual {p1}, Ljava/time/LocalDate;->getMonth()Ljava/time/Month;

    .line 24
    move-result-object p2

    .line 25
    invoke-virtual {p2}, Ljava/time/Month;->getValue()I

    .line 28
    move-result v2

    .line 29
    invoke-virtual {p1}, Ljava/time/LocalDate;->getDayOfMonth()I

    .line 32
    move-result v3

    .line 33
    sget-object p2, Ljava/time/LocalTime;->MIDNIGHT:Ljava/time/LocalTime;

    .line 35
    invoke-virtual {p1, p2}, Ljava/time/LocalDate;->atTime(Ljava/time/LocalTime;)Ljava/time/LocalDateTime;

    .line 38
    move-result-object p1

    .line 39
    sget-object p2, Landroidx/compose/material3/internal/i1;->h:Ljava/time/ZoneId;

    .line 41
    invoke-virtual {p1, p2}, Ljava/time/LocalDateTime;->atZone(Ljava/time/ZoneId;)Ljava/time/ZonedDateTime;

    .line 44
    move-result-object p1

    .line 45
    invoke-interface {p1}, Ljava/time/chrono/ChronoZonedDateTime;->toInstant()Ljava/time/Instant;

    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {p1}, Ljava/time/Instant;->toEpochMilli()J

    .line 52
    move-result-wide v4

    .line 53
    invoke-direct/range {v0 .. v5}, Landroidx/compose/material3/internal/g1;-><init>(IIIJ)V
    :try_end_0
    .catch Ljava/time/format/DateTimeParseException; {:try_start_0 .. :try_end_0} :catch_0

    .line 56
    return-object v0

    .line 57
    :catch_0
    const/4 p1, 0x0

    .line 58
    return-object p1
.end method

.method public t(Landroidx/compose/material3/internal/l1;I)Landroidx/compose/material3/internal/l1;
    .locals 2
    .param p1    # Landroidx/compose/material3/internal/l1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    if-gtz p2, :cond_0

    .line 3
    return-object p1

    .line 4
    :cond_0
    invoke-direct {p0, p1}, Landroidx/compose/material3/internal/i1;->x(Landroidx/compose/material3/internal/l1;)Ljava/time/LocalDate;

    .line 7
    move-result-object p1

    .line 8
    int-to-long v0, p2

    .line 9
    invoke-virtual {p1, v0, v1}, Ljava/time/LocalDate;->plusMonths(J)Ljava/time/LocalDate;

    .line 12
    move-result-object p1

    .line 13
    invoke-direct {p0, p1}, Landroidx/compose/material3/internal/i1;->v(Ljava/time/LocalDate;)Landroidx/compose/material3/internal/l1;

    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "CalendarModel"

    .line 3
    return-object v0
.end method
