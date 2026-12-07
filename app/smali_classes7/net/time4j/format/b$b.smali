.class Lnet/time4j/format/b$b;
.super Ljava/lang/Object;
.source "CalendarText.java"

# interfaces
.implements Lnet/time4j/format/w;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lnet/time4j/format/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "b"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method constructor <init>(Lnet/time4j/format/b$a;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()[Ljava/util/Locale;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 3
    const-string v1, "Never called."

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 8
    throw v0
.end method

.method public c(Ljava/lang/String;Ljava/util/Locale;Lnet/time4j/format/x;Lnet/time4j/format/m;)[Ljava/lang/String;
    .locals 7

    .prologue
    .line 1
    const-string v5, "6"

    .line 3
    const-string v6, "7"

    .line 5
    const-string v0, "1"

    .line 7
    const-string v1, "2"

    .line 9
    const-string v2, "3"

    .line 11
    const-string v3, "4"

    .line 13
    const-string v4, "5"

    .line 15
    filled-new-array/range {v0 .. v6}, [Ljava/lang/String;

    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public d(Ljava/util/Locale;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public e(Ljava/lang/String;Ljava/util/Locale;Lnet/time4j/format/x;Lnet/time4j/format/m;)[Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    sget-object p1, Lnet/time4j/format/x;->NARROW:Lnet/time4j/format/x;

    .line 3
    if-ne p3, p1, :cond_0

    .line 5
    const-string p1, "3"

    .line 7
    const-string p2, "4"

    .line 9
    const-string p3, "1"

    .line 11
    const-string p4, "2"

    .line 13
    filled-new-array {p3, p4, p1, p2}, [Ljava/lang/String;

    .line 16
    move-result-object p1

    .line 17
    return-object p1

    .line 18
    :cond_0
    const-string p1, "Q3"

    .line 20
    const-string p2, "Q4"

    .line 22
    const-string p3, "Q1"

    .line 24
    const-string p4, "Q2"

    .line 26
    filled-new-array {p3, p4, p1, p2}, [Ljava/lang/String;

    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method

.method public f(Ljava/lang/String;Ljava/util/Locale;Lnet/time4j/format/x;Lnet/time4j/format/m;Z)[Ljava/lang/String;
    .locals 13

    .prologue
    .line 1
    sget-object p1, Lnet/time4j/format/x;->WIDE:Lnet/time4j/format/x;

    .line 3
    move-object/from16 v0, p3

    .line 5
    if-ne v0, p1, :cond_0

    .line 7
    const-string v11, "12"

    .line 9
    const-string v12, "13"

    .line 11
    const-string v0, "01"

    .line 13
    const-string v1, "02"

    .line 15
    const-string v2, "03"

    .line 17
    const-string v3, "04"

    .line 19
    const-string v4, "05"

    .line 21
    const-string v5, "06"

    .line 23
    const-string v6, "07"

    .line 25
    const-string v7, "08"

    .line 27
    const-string v8, "09"

    .line 29
    const-string v9, "10"

    .line 31
    const-string v10, "11"

    .line 33
    filled-new-array/range {v0 .. v12}, [Ljava/lang/String;

    .line 36
    move-result-object p1

    .line 37
    return-object p1

    .line 38
    :cond_0
    const-string v11, "12"

    .line 40
    const-string v12, "13"

    .line 42
    const-string v0, "1"

    .line 44
    const-string v1, "2"

    .line 46
    const-string v2, "3"

    .line 48
    const-string v3, "4"

    .line 50
    const-string v4, "5"

    .line 52
    const-string v5, "6"

    .line 54
    const-string v6, "7"

    .line 56
    const-string v7, "8"

    .line 58
    const-string v8, "9"

    .line 60
    const-string v9, "10"

    .line 62
    const-string v10, "11"

    .line 64
    filled-new-array/range {v0 .. v12}, [Ljava/lang/String;

    .line 67
    move-result-object p1

    .line 68
    return-object p1
.end method

.method public h(Ljava/lang/String;Ljava/util/Locale;Lnet/time4j/format/x;)[Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    sget-object p1, Lnet/time4j/format/x;->NARROW:Lnet/time4j/format/x;

    .line 3
    if-ne p3, p1, :cond_0

    .line 5
    const-string p1, "B"

    .line 7
    const-string p2, "A"

    .line 9
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    const-string p1, "BC"

    .line 16
    const-string p2, "AD"

    .line 18
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public i(Ljava/lang/String;Ljava/util/Locale;Lnet/time4j/format/x;Lnet/time4j/format/m;)[Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    sget-object p1, Lnet/time4j/format/x;->NARROW:Lnet/time4j/format/x;

    .line 3
    if-ne p3, p1, :cond_0

    .line 5
    const-string p1, "A"

    .line 7
    const-string p2, "P"

    .line 9
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    const-string p1, "AM"

    .line 16
    const-string p2, "PM"

    .line 18
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public k(Ljava/lang/String;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public l()[Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 3
    const-string v1, "Never called."

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 8
    throw v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "FallbackProvider"

    .line 3
    return-object v0
.end method
