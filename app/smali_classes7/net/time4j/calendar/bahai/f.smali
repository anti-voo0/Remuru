.class public abstract enum Lnet/time4j/calendar/bahai/f;
.super Ljava/lang/Enum;
.source "FormattedContent.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lnet/time4j/calendar/bahai/f;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lnet/time4j/calendar/bahai/f;

.field public static final enum HTML:Lnet/time4j/calendar/bahai/f;

.field public static final enum MEANING:Lnet/time4j/calendar/bahai/f;

.field public static final enum TRANSCRIPTION:Lnet/time4j/calendar/bahai/f;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/calendar/bahai/f$a;

    .line 3
    const-string v1, "TRANSCRIPTION"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lnet/time4j/calendar/bahai/f$a;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Lnet/time4j/calendar/bahai/f;->TRANSCRIPTION:Lnet/time4j/calendar/bahai/f;

    .line 11
    new-instance v1, Lnet/time4j/calendar/bahai/f$b;

    .line 13
    const-string v3, "MEANING"

    .line 15
    const/4 v4, 0x1

    .line 16
    invoke-direct {v1, v3, v4}, Lnet/time4j/calendar/bahai/f$b;-><init>(Ljava/lang/String;I)V

    .line 19
    sput-object v1, Lnet/time4j/calendar/bahai/f;->MEANING:Lnet/time4j/calendar/bahai/f;

    .line 21
    new-instance v3, Lnet/time4j/calendar/bahai/f$c;

    .line 23
    const-string v5, "HTML"

    .line 25
    const/4 v6, 0x2

    .line 26
    invoke-direct {v3, v5, v6}, Lnet/time4j/calendar/bahai/f$c;-><init>(Ljava/lang/String;I)V

    .line 29
    sput-object v3, Lnet/time4j/calendar/bahai/f;->HTML:Lnet/time4j/calendar/bahai/f;

    .line 31
    const/4 v5, 0x3

    .line 32
    new-array v5, v5, [Lnet/time4j/calendar/bahai/f;

    .line 34
    aput-object v0, v5, v2

    .line 36
    aput-object v1, v5, v4

    .line 38
    aput-object v3, v5, v6

    .line 40
    sput-object v5, Lnet/time4j/calendar/bahai/f;->$VALUES:[Lnet/time4j/calendar/bahai/f;

    .line 42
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

    return-void
.end method

.method constructor <init>(Ljava/lang/String;ILnet/time4j/calendar/bahai/f$a;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lnet/time4j/calendar/bahai/f;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lnet/time4j/calendar/bahai/f;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lnet/time4j/calendar/bahai/f;

    .line 9
    return-object p0
.end method

.method public static values()[Lnet/time4j/calendar/bahai/f;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/bahai/f;->$VALUES:[Lnet/time4j/calendar/bahai/f;

    .line 3
    invoke-virtual {v0}, [Lnet/time4j/calendar/bahai/f;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lnet/time4j/calendar/bahai/f;

    .line 9
    return-object v0
.end method


# virtual methods
.method abstract a()Ljava/lang/String;
.end method
