.class Lnet/time4j/a1$b;
.super Ljava/lang/Object;
.source "UnitPatterns.java"

# interfaces
.implements Lnet/time4j/format/z;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lnet/time4j/a1;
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

.method constructor <init>(Lnet/time4j/a1$a;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static F(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/time4j/format/x;Lnet/time4j/format/n;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/a1$a;->a:[I

    .line 3
    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    .line 6
    move-result v1

    .line 7
    aget v0, v0, v1

    .line 9
    const/4 v1, 0x1

    .line 10
    if-eq v0, v1, :cond_2

    .line 12
    const/4 p0, 0x2

    .line 13
    if-eq v0, p0, :cond_1

    .line 15
    const/4 p0, 0x3

    .line 16
    if-eq v0, p0, :cond_1

    .line 18
    const/4 p0, 0x4

    .line 19
    if-ne v0, p0, :cond_0

    .line 21
    const-string p0, "{0}"

    .line 23
    invoke-static {p0, p2}, Landroidx/camera/camera2/internal/q2;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 26
    move-result-object p0

    .line 27
    return-object p0

    .line 28
    :cond_0
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 30
    invoke-virtual {p3}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 33
    move-result-object p1

    .line 34
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 37
    throw p0

    .line 38
    :cond_1
    invoke-static {p1, p4}, Lnet/time4j/a1$b;->G(Ljava/lang/String;Lnet/time4j/format/n;)Ljava/lang/String;

    .line 41
    move-result-object p0

    .line 42
    return-object p0

    .line 43
    :cond_2
    invoke-static {p0, p4}, Lnet/time4j/a1$b;->G(Ljava/lang/String;Lnet/time4j/format/n;)Ljava/lang/String;

    .line 46
    move-result-object p0

    .line 47
    return-object p0
.end method

.method private static G(Ljava/lang/String;Lnet/time4j/format/n;)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/format/n;->ONE:Lnet/time4j/format/n;

    .line 3
    if-ne p1, v0, :cond_0

    .line 5
    const-string p1, ""

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const-string p1, "s"

    .line 10
    :goto_0
    const-string v0, "{0} "

    .line 12
    invoke-static {v0, p0, p1}, Landroid/support/v4/media/d;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method private static H(Ljava/lang/String;ZLnet/time4j/format/n;)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/format/n;->ONE:Lnet/time4j/format/n;

    .line 3
    if-ne p2, v0, :cond_0

    .line 5
    const-string p2, ""

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const-string p2, "s"

    .line 10
    :goto_0
    if-eqz p1, :cond_1

    .line 12
    const-string p1, "in {0} "

    .line 14
    invoke-static {p1, p0, p2}, Landroid/support/v4/media/d;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :cond_1
    const-string p1, "{0} "

    .line 21
    const-string v0, " ago"

    .line 23
    invoke-static {p1, p0, p2, v0}, Landroidx/camera/core/impl/utils/m;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 26
    move-result-object p0

    .line 27
    return-object p0
.end method

.method private static I(Ljava/lang/String;Z)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    if-eqz p1, :cond_0

    .line 8
    const-string p1, "+"

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const-string p1, "-"

    .line 13
    :goto_0
    const-string v1, "{0} "

    .line 15
    invoke-static {v0, p1, v1, p0}, Landroidx/fragment/app/v0;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method private static J(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "{0} "

    .line 3
    invoke-static {v0, p0}, Landroidx/camera/camera2/internal/q2;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method


# virtual methods
.method public A(Ljava/util/Locale;Lnet/time4j/format/x;Lnet/time4j/format/n;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    const-string v0, "en"

    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    move-result p1

    .line 11
    const-string v0, "w"

    .line 13
    if-eqz p1, :cond_0

    .line 15
    const-string p1, "week"

    .line 17
    const-string v1, "wk"

    .line 19
    invoke-static {p1, v1, v0, p2, p3}, Lnet/time4j/a1$b;->F(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/time4j/format/x;Lnet/time4j/format/n;)Ljava/lang/String;

    .line 22
    move-result-object p1

    .line 23
    return-object p1

    .line 24
    :cond_0
    invoke-static {v0}, Lnet/time4j/a1$b;->J(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public C(Ljava/util/Locale;ZLnet/time4j/format/n;)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    const-string v0, "en"

    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 13
    const-string p1, "year"

    .line 15
    invoke-static {p1, p2, p3}, Lnet/time4j/a1$b;->H(Ljava/lang/String;ZLnet/time4j/format/n;)Ljava/lang/String;

    .line 18
    move-result-object p1

    .line 19
    return-object p1

    .line 20
    :cond_0
    const-string p1, "y"

    .line 22
    invoke-static {p1, p2}, Lnet/time4j/a1$b;->I(Ljava/lang/String;Z)Ljava/lang/String;

    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public D(Ljava/util/Locale;ZLnet/time4j/format/n;)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    const-string v0, "en"

    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 13
    const-string p1, "minute"

    .line 15
    invoke-static {p1, p2, p3}, Lnet/time4j/a1$b;->H(Ljava/lang/String;ZLnet/time4j/format/n;)Ljava/lang/String;

    .line 18
    move-result-object p1

    .line 19
    return-object p1

    .line 20
    :cond_0
    const-string p1, "min"

    .line 22
    invoke-static {p1, p2}, Lnet/time4j/a1$b;->I(Ljava/lang/String;Z)Ljava/lang/String;

    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public b(Ljava/util/Locale;)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    const-string p1, "now"

    .line 3
    return-object p1
.end method

.method public c(Ljava/util/Locale;ZLnet/time4j/format/n;)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    const-string v0, "en"

    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 13
    const-string p1, "second"

    .line 15
    invoke-static {p1, p2, p3}, Lnet/time4j/a1$b;->H(Ljava/lang/String;ZLnet/time4j/format/n;)Ljava/lang/String;

    .line 18
    move-result-object p1

    .line 19
    return-object p1

    .line 20
    :cond_0
    const-string p1, "s"

    .line 22
    invoke-static {p1, p2}, Lnet/time4j/a1$b;->I(Ljava/lang/String;Z)Ljava/lang/String;

    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public d(Ljava/util/Locale;Lnet/time4j/format/x;Lnet/time4j/format/n;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    const-string v0, "en"

    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    move-result p1

    .line 11
    const-string v0, "min"

    .line 13
    if-eqz p1, :cond_0

    .line 15
    const-string p1, "minute"

    .line 17
    const-string v1, "m"

    .line 19
    invoke-static {p1, v0, v1, p2, p3}, Lnet/time4j/a1$b;->F(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/time4j/format/x;Lnet/time4j/format/n;)Ljava/lang/String;

    .line 22
    move-result-object p1

    .line 23
    return-object p1

    .line 24
    :cond_0
    invoke-static {v0}, Lnet/time4j/a1$b;->J(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public e(Ljava/util/Locale;ZLnet/time4j/format/n;)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    const-string v0, "en"

    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 13
    const-string p1, "month"

    .line 15
    invoke-static {p1, p2, p3}, Lnet/time4j/a1$b;->H(Ljava/lang/String;ZLnet/time4j/format/n;)Ljava/lang/String;

    .line 18
    move-result-object p1

    .line 19
    return-object p1

    .line 20
    :cond_0
    const-string p1, "m"

    .line 22
    invoke-static {p1, p2}, Lnet/time4j/a1$b;->I(Ljava/lang/String;Z)Ljava/lang/String;

    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public h(Ljava/util/Locale;Lnet/time4j/format/x;Lnet/time4j/format/n;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    const-string v0, "en"

    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    move-result p1

    .line 11
    const-string v0, "m"

    .line 13
    if-eqz p1, :cond_0

    .line 15
    const-string p1, "month"

    .line 17
    const-string v1, "mth"

    .line 19
    invoke-static {p1, v1, v0, p2, p3}, Lnet/time4j/a1$b;->F(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/time4j/format/x;Lnet/time4j/format/n;)Ljava/lang/String;

    .line 22
    move-result-object p1

    .line 23
    return-object p1

    .line 24
    :cond_0
    invoke-static {v0}, Lnet/time4j/a1$b;->J(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public i(Ljava/util/Locale;Lnet/time4j/format/x;Lnet/time4j/format/n;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    const-string v0, "en"

    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    move-result p1

    .line 11
    const-string v0, "ns"

    .line 13
    if-eqz p1, :cond_0

    .line 15
    const-string p1, "nanosecond"

    .line 17
    const-string v1, "nsec"

    .line 19
    invoke-static {p1, v1, v0, p2, p3}, Lnet/time4j/a1$b;->F(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/time4j/format/x;Lnet/time4j/format/n;)Ljava/lang/String;

    .line 22
    move-result-object p1

    .line 23
    return-object p1

    .line 24
    :cond_0
    invoke-static {v0}, Lnet/time4j/a1$b;->J(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public k(Ljava/util/Locale;Lnet/time4j/format/x;Lnet/time4j/format/n;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    const-string v0, "en"

    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    move-result p1

    .line 11
    const-string v0, "ms"

    .line 13
    if-eqz p1, :cond_0

    .line 15
    const-string p1, "millisecond"

    .line 17
    const-string v1, "msec"

    .line 19
    invoke-static {p1, v1, v0, p2, p3}, Lnet/time4j/a1$b;->F(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/time4j/format/x;Lnet/time4j/format/n;)Ljava/lang/String;

    .line 22
    move-result-object p1

    .line 23
    return-object p1

    .line 24
    :cond_0
    invoke-static {v0}, Lnet/time4j/a1$b;->J(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public m(Ljava/util/Locale;Lnet/time4j/format/x;I)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const/4 p1, 0x2

    .line 2
    if-lt p3, p1, :cond_2

    .line 4
    new-instance p1, Ljava/lang/StringBuilder;

    .line 6
    mul-int/lit8 p2, p3, 0x5

    .line 8
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 11
    const/4 p2, 0x0

    .line 12
    :goto_0
    if-ge p2, p3, :cond_1

    .line 14
    const/16 v0, 0x7b

    .line 16
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 19
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 22
    const/16 v0, 0x7d

    .line 24
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 27
    add-int/lit8 v0, p3, -0x1

    .line 29
    if-ge p2, v0, :cond_0

    .line 31
    const-string v0, ", "

    .line 33
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    :cond_0
    add-int/lit8 p2, p2, 0x1

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    move-result-object p1

    .line 43
    return-object p1

    .line 44
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 46
    const-string p2, "Size must be greater than 1."

    .line 48
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 51
    throw p1
.end method

.method public n(Ljava/util/Locale;ZLnet/time4j/format/n;)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    const-string v0, "en"

    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 13
    const-string p1, "day"

    .line 15
    invoke-static {p1, p2, p3}, Lnet/time4j/a1$b;->H(Ljava/lang/String;ZLnet/time4j/format/n;)Ljava/lang/String;

    .line 18
    move-result-object p1

    .line 19
    return-object p1

    .line 20
    :cond_0
    const-string p1, "d"

    .line 22
    invoke-static {p1, p2}, Lnet/time4j/a1$b;->I(Ljava/lang/String;Z)Ljava/lang/String;

    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public r(Ljava/util/Locale;Lnet/time4j/format/x;Lnet/time4j/format/n;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    const-string v0, "en"

    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    move-result p1

    .line 11
    const-string v0, "\u00b5s"

    .line 13
    if-eqz p1, :cond_0

    .line 15
    const-string p1, "microsecond"

    .line 17
    const-string v1, "\u00b5sec"

    .line 19
    invoke-static {p1, v1, v0, p2, p3}, Lnet/time4j/a1$b;->F(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/time4j/format/x;Lnet/time4j/format/n;)Ljava/lang/String;

    .line 22
    move-result-object p1

    .line 23
    return-object p1

    .line 24
    :cond_0
    invoke-static {v0}, Lnet/time4j/a1$b;->J(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public u(Ljava/util/Locale;Lnet/time4j/format/x;Lnet/time4j/format/n;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    const-string v0, "en"

    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    move-result p1

    .line 11
    const-string v0, "h"

    .line 13
    if-eqz p1, :cond_0

    .line 15
    const-string p1, "hour"

    .line 17
    const-string v1, "hr"

    .line 19
    invoke-static {p1, v1, v0, p2, p3}, Lnet/time4j/a1$b;->F(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/time4j/format/x;Lnet/time4j/format/n;)Ljava/lang/String;

    .line 22
    move-result-object p1

    .line 23
    return-object p1

    .line 24
    :cond_0
    invoke-static {v0}, Lnet/time4j/a1$b;->J(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public v(Ljava/util/Locale;ZLnet/time4j/format/n;)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    const-string v0, "en"

    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 13
    const-string p1, "week"

    .line 15
    invoke-static {p1, p2, p3}, Lnet/time4j/a1$b;->H(Ljava/lang/String;ZLnet/time4j/format/n;)Ljava/lang/String;

    .line 18
    move-result-object p1

    .line 19
    return-object p1

    .line 20
    :cond_0
    const-string p1, "w"

    .line 22
    invoke-static {p1, p2}, Lnet/time4j/a1$b;->I(Ljava/lang/String;Z)Ljava/lang/String;

    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public w(Ljava/util/Locale;Lnet/time4j/format/x;Lnet/time4j/format/n;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    const-string v0, "en"

    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    move-result p1

    .line 11
    const-string v0, "y"

    .line 13
    if-eqz p1, :cond_0

    .line 15
    const-string p1, "year"

    .line 17
    const-string v1, "yr"

    .line 19
    invoke-static {p1, v1, v0, p2, p3}, Lnet/time4j/a1$b;->F(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/time4j/format/x;Lnet/time4j/format/n;)Ljava/lang/String;

    .line 22
    move-result-object p1

    .line 23
    return-object p1

    .line 24
    :cond_0
    invoke-static {v0}, Lnet/time4j/a1$b;->J(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public x(Ljava/util/Locale;Lnet/time4j/format/x;Lnet/time4j/format/n;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    const-string v0, "en"

    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    move-result p1

    .line 11
    const-string v0, "s"

    .line 13
    if-eqz p1, :cond_0

    .line 15
    const-string p1, "second"

    .line 17
    const-string v1, "sec"

    .line 19
    invoke-static {p1, v1, v0, p2, p3}, Lnet/time4j/a1$b;->F(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/time4j/format/x;Lnet/time4j/format/n;)Ljava/lang/String;

    .line 22
    move-result-object p1

    .line 23
    return-object p1

    .line 24
    :cond_0
    invoke-static {v0}, Lnet/time4j/a1$b;->J(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public y(Ljava/util/Locale;ZLnet/time4j/format/n;)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    const-string v0, "en"

    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 13
    const-string p1, "hour"

    .line 15
    invoke-static {p1, p2, p3}, Lnet/time4j/a1$b;->H(Ljava/lang/String;ZLnet/time4j/format/n;)Ljava/lang/String;

    .line 18
    move-result-object p1

    .line 19
    return-object p1

    .line 20
    :cond_0
    const-string p1, "h"

    .line 22
    invoke-static {p1, p2}, Lnet/time4j/a1$b;->I(Ljava/lang/String;Z)Ljava/lang/String;

    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public z(Ljava/util/Locale;Lnet/time4j/format/x;Lnet/time4j/format/n;)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    const-string v0, "en"

    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    move-result p1

    .line 11
    const-string v0, "d"

    .line 13
    if-eqz p1, :cond_0

    .line 15
    const-string p1, "day"

    .line 17
    invoke-static {p1, p1, v0, p2, p3}, Lnet/time4j/a1$b;->F(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/time4j/format/x;Lnet/time4j/format/n;)Ljava/lang/String;

    .line 20
    move-result-object p1

    .line 21
    return-object p1

    .line 22
    :cond_0
    invoke-static {v0}, Lnet/time4j/a1$b;->J(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method
