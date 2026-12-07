.class public final Lkotlin/text/StringsKt;
.super Lkotlin/text/StringsKt___StringsKt;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "kotlin/text/h",
        "kotlin/text/l",
        "kotlin/text/m",
        "kotlin/text/n",
        "kotlin/text/o",
        "kotlin/text/p",
        "kotlin/text/q",
        "kotlin/text/r",
        "kotlin/text/s",
        "kotlin/text/StringsKt__StringsKt",
        "kotlin/text/z",
        "kotlin/text/StringsKt___StringsKt"
    }
    d2 = {}
    k = 0x4
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x31
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lkotlin/text/StringsKt___StringsKt;-><init>()V

    .line 4
    return-void
.end method

.method public static bridge synthetic i2(Lkotlin/jvm/internal/StringCompanionObject;)Ljava/util/Comparator;
    .locals 0
    .param p0    # Lkotlin/jvm/internal/StringCompanionObject;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lkotlin/text/s;->i2(Lkotlin/jvm/internal/StringCompanionObject;)Ljava/util/Comparator;

    .line 4
    sget-object p0, Ljava/lang/String;->CASE_INSENSITIVE_ORDER:Ljava/util/Comparator;

    .line 6
    return-object p0
.end method
