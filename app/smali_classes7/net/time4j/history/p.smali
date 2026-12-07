.class public final enum Lnet/time4j/history/p;
.super Ljava/lang/Enum;
.source "YearDefinition.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lnet/time4j/history/p;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lnet/time4j/history/p;

.field public static final enum AFTER_NEW_YEAR:Lnet/time4j/history/p;

.field public static final enum BEFORE_NEW_YEAR:Lnet/time4j/history/p;

.field public static final enum DUAL_DATING:Lnet/time4j/history/p;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/history/p;

    .line 3
    const-string v1, "DUAL_DATING"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Lnet/time4j/history/p;->DUAL_DATING:Lnet/time4j/history/p;

    .line 11
    new-instance v1, Lnet/time4j/history/p;

    .line 13
    const-string v2, "AFTER_NEW_YEAR"

    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 19
    sput-object v1, Lnet/time4j/history/p;->AFTER_NEW_YEAR:Lnet/time4j/history/p;

    .line 21
    new-instance v2, Lnet/time4j/history/p;

    .line 23
    const-string v3, "BEFORE_NEW_YEAR"

    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 29
    sput-object v2, Lnet/time4j/history/p;->BEFORE_NEW_YEAR:Lnet/time4j/history/p;

    .line 31
    filled-new-array {v0, v1, v2}, [Lnet/time4j/history/p;

    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Lnet/time4j/history/p;->$VALUES:[Lnet/time4j/history/p;

    .line 37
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

.method public static valueOf(Ljava/lang/String;)Lnet/time4j/history/p;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lnet/time4j/history/p;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lnet/time4j/history/p;

    .line 9
    return-object p0
.end method

.method public static values()[Lnet/time4j/history/p;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/history/p;->$VALUES:[Lnet/time4j/history/p;

    .line 3
    invoke-virtual {v0}, [Lnet/time4j/history/p;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lnet/time4j/history/p;

    .line 9
    return-object v0
.end method
