.class public abstract Lnet/time4j/format/d;
.super Lnet/time4j/engine/e;
.source "DisplayElement.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<V::",
        "Ljava/lang/Comparable<",
        "TV;>;>",
        "Lnet/time4j/engine/e<",
        "TV;>;"
    }
.end annotation


# static fields
.field private static final a:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    const-string v0, "YEAR_OF_DISPLAY"

    .line 3
    const-string v1, "L_year"

    .line 5
    const-string v2, "MONTH_AS_NUMBER"

    .line 7
    const-string v3, "L_month"

    .line 9
    invoke-static {v0, v1, v2, v3}, Lcom/amap/api/col/s/b0;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    .line 12
    move-result-object v0

    .line 13
    const-string v1, "HOUR_FROM_0_TO_24"

    .line 15
    const-string v2, "L_hour"

    .line 17
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    const-string v1, "DAY_OF_MONTH"

    .line 22
    const-string v2, "L_day"

    .line 24
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    const-string v1, "DAY_OF_DIVISION"

    .line 29
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 35
    move-result-object v0

    .line 36
    sput-object v0, Lnet/time4j/format/d;->a:Ljava/util/Map;

    .line 38
    return-void
.end method

.method protected constructor <init>(Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lnet/time4j/engine/e;-><init>(Ljava/lang/String;)V

    .line 4
    return-void
.end method


# virtual methods
.method public S(Ljava/util/Locale;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lnet/time4j/engine/e;->l()C

    .line 4
    move-result v0

    .line 5
    sparse-switch v0, :sswitch_data_0

    .line 8
    invoke-virtual {p0}, Lnet/time4j/engine/e;->name()Ljava/lang/String;

    .line 11
    move-result-object v0

    .line 12
    sget-object v1, Lnet/time4j/format/d;->a:Ljava/util/Map;

    .line 14
    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Ljava/lang/String;

    .line 20
    if-nez v1, :cond_0

    .line 22
    return-object v0

    .line 23
    :sswitch_0
    const-string v1, "L_second"

    .line 25
    goto :goto_0

    .line 26
    :sswitch_1
    const-string v1, "L_minute"

    .line 28
    goto :goto_0

    .line 29
    :sswitch_2
    const-string v1, "L_day"

    .line 31
    goto :goto_0

    .line 32
    :sswitch_3
    const-string v1, "L_year"

    .line 34
    goto :goto_0

    .line 35
    :sswitch_4
    const-string v1, "L_week"

    .line 37
    goto :goto_0

    .line 38
    :sswitch_5
    const-string v1, "L_quarter"

    .line 40
    goto :goto_0

    .line 41
    :sswitch_6
    const-string v1, "L_month"

    .line 43
    goto :goto_0

    .line 44
    :sswitch_7
    const-string v1, "L_hour"

    .line 46
    goto :goto_0

    .line 47
    :sswitch_8
    const-string v1, "L_era"

    .line 49
    goto :goto_0

    .line 50
    :sswitch_9
    const-string v1, "L_weekday"

    .line 52
    :cond_0
    :goto_0
    invoke-static {p1}, Lnet/time4j/format/b;->f(Ljava/util/Locale;)Lnet/time4j/format/b;

    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {p1}, Lnet/time4j/format/b;->o()Ljava/util/Map;

    .line 59
    move-result-object p1

    .line 60
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    move-result-object p1

    .line 64
    check-cast p1, Ljava/lang/String;

    .line 66
    if-nez p1, :cond_1

    .line 68
    invoke-virtual {p0}, Lnet/time4j/engine/e;->name()Ljava/lang/String;

    .line 71
    move-result-object p1

    .line 72
    :cond_1
    return-object p1

    .line 5
    :sswitch_data_0
    .sparse-switch
        0x45 -> :sswitch_9
        0x47 -> :sswitch_8
        0x48 -> :sswitch_7
        0x4b -> :sswitch_7
        0x4d -> :sswitch_6
        0x51 -> :sswitch_5
        0x57 -> :sswitch_4
        0x59 -> :sswitch_3
        0x64 -> :sswitch_2
        0x65 -> :sswitch_9
        0x68 -> :sswitch_7
        0x6b -> :sswitch_7
        0x6d -> :sswitch_1
        0x73 -> :sswitch_0
        0x75 -> :sswitch_3
        0x77 -> :sswitch_4
        0x79 -> :sswitch_3
    .end sparse-switch
.end method
