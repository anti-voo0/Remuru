.class public final enum Lnet/time4j/history/internal/b;
.super Ljava/lang/Enum;
.source "HistoricVariant.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lnet/time4j/history/internal/b;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lnet/time4j/history/internal/b;

.field public static final enum INTRODUCTION_ON_1582_10_15:Lnet/time4j/history/internal/b;

.field public static final enum PROLEPTIC_BYZANTINE:Lnet/time4j/history/internal/b;

.field public static final enum PROLEPTIC_GREGORIAN:Lnet/time4j/history/internal/b;

.field public static final enum PROLEPTIC_JULIAN:Lnet/time4j/history/internal/b;

.field public static final enum SINGLE_CUTOVER_DATE:Lnet/time4j/history/internal/b;

.field public static final enum SWEDEN:Lnet/time4j/history/internal/b;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/history/internal/b;

    .line 3
    const-string v1, "PROLEPTIC_JULIAN"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Lnet/time4j/history/internal/b;->PROLEPTIC_JULIAN:Lnet/time4j/history/internal/b;

    .line 11
    new-instance v1, Lnet/time4j/history/internal/b;

    .line 13
    const-string v2, "PROLEPTIC_GREGORIAN"

    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 19
    sput-object v1, Lnet/time4j/history/internal/b;->PROLEPTIC_GREGORIAN:Lnet/time4j/history/internal/b;

    .line 21
    new-instance v2, Lnet/time4j/history/internal/b;

    .line 23
    const-string v3, "SWEDEN"

    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 29
    sput-object v2, Lnet/time4j/history/internal/b;->SWEDEN:Lnet/time4j/history/internal/b;

    .line 31
    new-instance v3, Lnet/time4j/history/internal/b;

    .line 33
    const-string v4, "INTRODUCTION_ON_1582_10_15"

    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 39
    sput-object v3, Lnet/time4j/history/internal/b;->INTRODUCTION_ON_1582_10_15:Lnet/time4j/history/internal/b;

    .line 41
    new-instance v4, Lnet/time4j/history/internal/b;

    .line 43
    const-string v5, "SINGLE_CUTOVER_DATE"

    .line 45
    const/4 v6, 0x4

    .line 46
    invoke-direct {v4, v5, v6}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 49
    sput-object v4, Lnet/time4j/history/internal/b;->SINGLE_CUTOVER_DATE:Lnet/time4j/history/internal/b;

    .line 51
    new-instance v5, Lnet/time4j/history/internal/b;

    .line 53
    const-string v6, "PROLEPTIC_BYZANTINE"

    .line 55
    const/4 v7, 0x5

    .line 56
    invoke-direct {v5, v6, v7}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 59
    sput-object v5, Lnet/time4j/history/internal/b;->PROLEPTIC_BYZANTINE:Lnet/time4j/history/internal/b;

    .line 61
    filled-new-array/range {v0 .. v5}, [Lnet/time4j/history/internal/b;

    .line 64
    move-result-object v0

    .line 65
    sput-object v0, Lnet/time4j/history/internal/b;->$VALUES:[Lnet/time4j/history/internal/b;

    .line 67
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 4
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lnet/time4j/history/internal/b;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lnet/time4j/history/internal/b;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lnet/time4j/history/internal/b;

    .line 9
    return-object p0
.end method

.method public static values()[Lnet/time4j/history/internal/b;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/history/internal/b;->$VALUES:[Lnet/time4j/history/internal/b;

    .line 3
    invoke-virtual {v0}, [Lnet/time4j/history/internal/b;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lnet/time4j/history/internal/b;

    .line 9
    return-object v0
.end method


# virtual methods
.method public a()I
    .locals 3

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/history/internal/b$a;->a:[I

    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 6
    move-result v1

    .line 7
    aget v0, v0, v1

    .line 9
    const/4 v1, 0x2

    .line 10
    const/4 v2, 0x1

    .line 11
    if-eq v0, v2, :cond_4

    .line 13
    if-eq v0, v1, :cond_3

    .line 15
    const/4 v1, 0x4

    .line 16
    const/4 v2, 0x3

    .line 17
    if-eq v0, v2, :cond_2

    .line 19
    if-eq v0, v1, :cond_1

    .line 21
    const/4 v1, 0x5

    .line 22
    if-eq v0, v1, :cond_0

    .line 24
    const/4 v0, 0x0

    .line 25
    return v0

    .line 26
    :cond_0
    return v2

    .line 27
    :cond_1
    const/4 v0, 0x7

    .line 28
    return v0

    .line 29
    :cond_2
    return v1

    .line 30
    :cond_3
    return v2

    .line 31
    :cond_4
    return v1
.end method
