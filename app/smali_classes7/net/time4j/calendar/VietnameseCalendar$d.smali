.class public final enum Lnet/time4j/calendar/VietnameseCalendar$d;
.super Ljava/lang/Enum;
.source "VietnameseCalendar.java"

# interfaces
.implements Lnet/time4j/engine/w;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lnet/time4j/calendar/VietnameseCalendar;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lnet/time4j/calendar/VietnameseCalendar$d;",
        ">;",
        "Lnet/time4j/engine/w;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lnet/time4j/calendar/VietnameseCalendar$d;

.field public static final enum CYCLES:Lnet/time4j/calendar/VietnameseCalendar$d;

.field public static final enum DAYS:Lnet/time4j/calendar/VietnameseCalendar$d;

.field public static final enum MONTHS:Lnet/time4j/calendar/VietnameseCalendar$d;

.field public static final enum WEEKS:Lnet/time4j/calendar/VietnameseCalendar$d;

.field public static final enum YEARS:Lnet/time4j/calendar/VietnameseCalendar$d;


# instance fields
.field private final transient length:D


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/calendar/VietnameseCalendar$d;

    .line 3
    const/4 v1, 0x0

    .line 4
    const-wide v2, 0x41dc36ce94f1a9fcL    # 1.893415507776E9

    .line 9
    const-string v4, "CYCLES"

    .line 11
    invoke-direct {v0, v4, v1, v2, v3}, Lnet/time4j/calendar/VietnameseCalendar$d;-><init>(Ljava/lang/String;ID)V

    .line 14
    sput-object v0, Lnet/time4j/calendar/VietnameseCalendar$d;->CYCLES:Lnet/time4j/calendar/VietnameseCalendar$d;

    .line 16
    new-instance v1, Lnet/time4j/calendar/VietnameseCalendar$d;

    .line 18
    const/4 v2, 0x1

    .line 19
    const-wide v3, 0x417e1853d212d773L    # 3.15569251296E7

    .line 24
    const-string v5, "YEARS"

    .line 26
    invoke-direct {v1, v5, v2, v3, v4}, Lnet/time4j/calendar/VietnameseCalendar$d;-><init>(Ljava/lang/String;ID)V

    .line 29
    sput-object v1, Lnet/time4j/calendar/VietnameseCalendar$d;->YEARS:Lnet/time4j/calendar/VietnameseCalendar$d;

    .line 31
    new-instance v2, Lnet/time4j/calendar/VietnameseCalendar$d;

    .line 33
    const/4 v3, 0x2

    .line 34
    const-wide v4, 0x414377497054e1d9L    # 2551442.8775903997

    .line 39
    const-string v6, "MONTHS"

    .line 41
    invoke-direct {v2, v6, v3, v4, v5}, Lnet/time4j/calendar/VietnameseCalendar$d;-><init>(Ljava/lang/String;ID)V

    .line 44
    sput-object v2, Lnet/time4j/calendar/VietnameseCalendar$d;->MONTHS:Lnet/time4j/calendar/VietnameseCalendar$d;

    .line 46
    new-instance v3, Lnet/time4j/calendar/VietnameseCalendar$d;

    .line 48
    const/4 v4, 0x3

    .line 49
    const-wide v5, 0x4122750000000000L    # 604800.0

    .line 54
    const-string v7, "WEEKS"

    .line 56
    invoke-direct {v3, v7, v4, v5, v6}, Lnet/time4j/calendar/VietnameseCalendar$d;-><init>(Ljava/lang/String;ID)V

    .line 59
    sput-object v3, Lnet/time4j/calendar/VietnameseCalendar$d;->WEEKS:Lnet/time4j/calendar/VietnameseCalendar$d;

    .line 61
    new-instance v4, Lnet/time4j/calendar/VietnameseCalendar$d;

    .line 63
    const/4 v5, 0x4

    .line 64
    const-wide v6, 0x40f5180000000000L    # 86400.0

    .line 69
    const-string v8, "DAYS"

    .line 71
    invoke-direct {v4, v8, v5, v6, v7}, Lnet/time4j/calendar/VietnameseCalendar$d;-><init>(Ljava/lang/String;ID)V

    .line 74
    sput-object v4, Lnet/time4j/calendar/VietnameseCalendar$d;->DAYS:Lnet/time4j/calendar/VietnameseCalendar$d;

    .line 76
    filled-new-array {v0, v1, v2, v3, v4}, [Lnet/time4j/calendar/VietnameseCalendar$d;

    .line 79
    move-result-object v0

    .line 80
    sput-object v0, Lnet/time4j/calendar/VietnameseCalendar$d;->$VALUES:[Lnet/time4j/calendar/VietnameseCalendar$d;

    .line 82
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ID)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(D)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 4
    iput-wide p3, p0, Lnet/time4j/calendar/VietnameseCalendar$d;->length:D

    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lnet/time4j/calendar/VietnameseCalendar$d;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lnet/time4j/calendar/VietnameseCalendar$d;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lnet/time4j/calendar/VietnameseCalendar$d;

    .line 9
    return-object p0
.end method

.method public static values()[Lnet/time4j/calendar/VietnameseCalendar$d;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/VietnameseCalendar$d;->$VALUES:[Lnet/time4j/calendar/VietnameseCalendar$d;

    .line 3
    invoke-virtual {v0}, [Lnet/time4j/calendar/VietnameseCalendar$d;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lnet/time4j/calendar/VietnameseCalendar$d;

    .line 9
    return-object v0
.end method


# virtual methods
.method public a(Lnet/time4j/calendar/VietnameseCalendar;Lnet/time4j/calendar/VietnameseCalendar;)I
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1, p2, p0}, Lnet/time4j/engine/m0;->U(Lnet/time4j/engine/m0;Ljava/lang/Object;)J

    .line 4
    move-result-wide p1

    .line 5
    long-to-int p1, p1

    .line 6
    return p1
.end method

.method public getLength()D
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lnet/time4j/calendar/VietnameseCalendar$d;->length:D

    .line 3
    return-wide v0
.end method

.method public o()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method
