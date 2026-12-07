.class Lorg/ocpsoft/prettytime/i18n/Resources_ru$TimeFormatAided;
.super Ljava/lang/Object;
.source "Resources_ru.java"

# interfaces
.implements Lorg/ocpsoft/prettytime/TimeFormat;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/ocpsoft/prettytime/i18n/Resources_ru;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "TimeFormatAided"
.end annotation


# instance fields
.field private final a:[Ljava/lang/String;


# direct methods
.method public varargs constructor <init>([Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    array-length v0, p1

    .line 5
    const/4 v1, 0x3

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    iput-object p1, p0, Lorg/ocpsoft/prettytime/i18n/Resources_ru$TimeFormatAided;->a:[Ljava/lang/String;

    .line 10
    return-void

    .line 11
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 13
    const-string v0, "Wrong plural forms number for russian language!"

    .line 15
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 18
    throw p1
.end method

.method private e(ZZJLjava/lang/String;)Ljava/lang/String;
    .locals 11

    .prologue
    .line 1
    const-wide/16 v0, 0xa

    .line 3
    rem-long v2, p3, v0

    .line 5
    const-wide/16 v4, 0x1

    .line 7
    cmp-long v4, v2, v4

    .line 9
    const-wide/16 v5, 0x64

    .line 11
    if-nez v4, :cond_0

    .line 13
    rem-long v7, p3, v5

    .line 15
    const-wide/16 v9, 0xb

    .line 17
    cmp-long v4, v7, v9

    .line 19
    if-eqz v4, :cond_0

    .line 21
    const/4 p3, 0x0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const-wide/16 v7, 0x2

    .line 25
    cmp-long v4, v2, v7

    .line 27
    if-ltz v4, :cond_2

    .line 29
    const-wide/16 v7, 0x4

    .line 31
    cmp-long v2, v2, v7

    .line 33
    if-gtz v2, :cond_2

    .line 35
    rem-long/2addr p3, v5

    .line 36
    cmp-long v0, p3, v0

    .line 38
    if-ltz v0, :cond_1

    .line 40
    const-wide/16 v0, 0x14

    .line 42
    cmp-long p3, p3, v0

    .line 44
    if-ltz p3, :cond_2

    .line 46
    :cond_1
    const/4 p3, 0x1

    .line 47
    goto :goto_0

    .line 48
    :cond_2
    const/4 p3, 0x2

    .line 49
    :goto_0
    const/4 p4, 0x3

    .line 50
    if-gt p3, p4, :cond_5

    .line 52
    new-instance p4, Ljava/lang/StringBuilder;

    .line 54
    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    .line 57
    if-eqz p2, :cond_3

    .line 59
    const-string p2, "\u0447\u0435\u0440\u0435\u0437 "

    .line 61
    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    :cond_3
    move-object/from16 p2, p5

    .line 66
    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    const/16 p2, 0x20

    .line 71
    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 74
    iget-object p2, p0, Lorg/ocpsoft/prettytime/i18n/Resources_ru$TimeFormatAided;->a:[Ljava/lang/String;

    .line 76
    aget-object p2, p2, p3

    .line 78
    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    if-eqz p1, :cond_4

    .line 83
    const-string p1, " \u043d\u0430\u0437\u0430\u0434"

    .line 85
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    :cond_4
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 91
    move-result-object p1

    .line 92
    return-object p1

    .line 93
    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 95
    const-string p2, "Wrong plural index was calculated somehow for russian language"

    .line 97
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 100
    throw p1
.end method


# virtual methods
.method public a(Lorg/ocpsoft/prettytime/Duration;Ljava/lang/String;)Ljava/lang/String;
    .locals 6

    .prologue
    .line 1
    invoke-interface {p1}, Lorg/ocpsoft/prettytime/Duration;->e()Z

    .line 4
    move-result v1

    .line 5
    invoke-interface {p1}, Lorg/ocpsoft/prettytime/Duration;->b()Z

    .line 8
    move-result v2

    .line 9
    const/16 v0, 0x32

    .line 11
    invoke-interface {p1, v0}, Lorg/ocpsoft/prettytime/Duration;->d(I)J

    .line 14
    move-result-wide v3

    .line 15
    move-object v0, p0

    .line 16
    move-object v5, p2

    .line 17
    invoke-direct/range {v0 .. v5}, Lorg/ocpsoft/prettytime/i18n/Resources_ru$TimeFormatAided;->e(ZZJLjava/lang/String;)Ljava/lang/String;

    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method

.method public b(Lorg/ocpsoft/prettytime/Duration;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0x32

    .line 3
    invoke-interface {p1, v0}, Lorg/ocpsoft/prettytime/Duration;->d(I)J

    .line 6
    move-result-wide v0

    .line 7
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public c(Lorg/ocpsoft/prettytime/Duration;Ljava/lang/String;)Ljava/lang/String;
    .locals 6

    .prologue
    .line 1
    invoke-interface {p1}, Lorg/ocpsoft/prettytime/Duration;->e()Z

    .line 4
    move-result v1

    .line 5
    invoke-interface {p1}, Lorg/ocpsoft/prettytime/Duration;->b()Z

    .line 8
    move-result v2

    .line 9
    invoke-interface {p1}, Lorg/ocpsoft/prettytime/Duration;->f()J

    .line 12
    move-result-wide v3

    .line 13
    invoke-static {v3, v4}, Ljava/lang/Math;->abs(J)J

    .line 16
    move-result-wide v3

    .line 17
    move-object v0, p0

    .line 18
    move-object v5, p2

    .line 19
    invoke-direct/range {v0 .. v5}, Lorg/ocpsoft/prettytime/i18n/Resources_ru$TimeFormatAided;->e(ZZJLjava/lang/String;)Ljava/lang/String;

    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method

.method public d(Lorg/ocpsoft/prettytime/Duration;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    invoke-interface {p1}, Lorg/ocpsoft/prettytime/Duration;->f()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Ljava/lang/Math;->abs(J)J

    .line 8
    move-result-wide v0

    .line 9
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
