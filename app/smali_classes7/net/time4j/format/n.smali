.class public final enum Lnet/time4j/format/n;
.super Ljava/lang/Enum;
.source "PluralCategory.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lnet/time4j/format/n;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lnet/time4j/format/n;

.field public static final enum FEW:Lnet/time4j/format/n;

.field public static final enum MANY:Lnet/time4j/format/n;

.field public static final enum ONE:Lnet/time4j/format/n;

.field public static final enum OTHER:Lnet/time4j/format/n;

.field public static final enum TWO:Lnet/time4j/format/n;

.field public static final enum ZERO:Lnet/time4j/format/n;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/format/n;

    .line 3
    const-string v1, "ZERO"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Lnet/time4j/format/n;->ZERO:Lnet/time4j/format/n;

    .line 11
    new-instance v1, Lnet/time4j/format/n;

    .line 13
    const-string v2, "ONE"

    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 19
    sput-object v1, Lnet/time4j/format/n;->ONE:Lnet/time4j/format/n;

    .line 21
    new-instance v2, Lnet/time4j/format/n;

    .line 23
    const-string v3, "TWO"

    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 29
    sput-object v2, Lnet/time4j/format/n;->TWO:Lnet/time4j/format/n;

    .line 31
    new-instance v3, Lnet/time4j/format/n;

    .line 33
    const-string v4, "FEW"

    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 39
    sput-object v3, Lnet/time4j/format/n;->FEW:Lnet/time4j/format/n;

    .line 41
    new-instance v4, Lnet/time4j/format/n;

    .line 43
    const-string v5, "MANY"

    .line 45
    const/4 v6, 0x4

    .line 46
    invoke-direct {v4, v5, v6}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 49
    sput-object v4, Lnet/time4j/format/n;->MANY:Lnet/time4j/format/n;

    .line 51
    new-instance v5, Lnet/time4j/format/n;

    .line 53
    const-string v6, "OTHER"

    .line 55
    const/4 v7, 0x5

    .line 56
    invoke-direct {v5, v6, v7}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 59
    sput-object v5, Lnet/time4j/format/n;->OTHER:Lnet/time4j/format/n;

    .line 61
    filled-new-array/range {v0 .. v5}, [Lnet/time4j/format/n;

    .line 64
    move-result-object v0

    .line 65
    sput-object v0, Lnet/time4j/format/n;->$VALUES:[Lnet/time4j/format/n;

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

.method public static valueOf(Ljava/lang/String;)Lnet/time4j/format/n;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lnet/time4j/format/n;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lnet/time4j/format/n;

    .line 9
    return-object p0
.end method

.method public static values()[Lnet/time4j/format/n;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/format/n;->$VALUES:[Lnet/time4j/format/n;

    .line 3
    invoke-virtual {v0}, [Lnet/time4j/format/n;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lnet/time4j/format/n;

    .line 9
    return-object v0
.end method
