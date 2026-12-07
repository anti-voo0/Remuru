.class public final enum Lnet/time4j/tz/olson/ANTARCTICA;
.super Ljava/lang/Enum;
.source "ANTARCTICA.java"

# interfaces
.implements Lfc/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lnet/time4j/tz/olson/ANTARCTICA;",
        ">;",
        "Lfc/a;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lnet/time4j/tz/olson/ANTARCTICA;

.field public static final enum CASEY:Lnet/time4j/tz/olson/ANTARCTICA;

.field public static final enum DAVIS:Lnet/time4j/tz/olson/ANTARCTICA;

.field public static final enum DUMONTDURVILLE:Lnet/time4j/tz/olson/ANTARCTICA;

.field public static final enum MACQUARIE:Lnet/time4j/tz/olson/ANTARCTICA;

.field public static final enum MAWSON:Lnet/time4j/tz/olson/ANTARCTICA;

.field public static final enum MCMURDO:Lnet/time4j/tz/olson/ANTARCTICA;

.field public static final enum PALMER:Lnet/time4j/tz/olson/ANTARCTICA;

.field public static final enum ROTHERA:Lnet/time4j/tz/olson/ANTARCTICA;

.field public static final enum SYOWA:Lnet/time4j/tz/olson/ANTARCTICA;

.field public static final enum VOSTOK:Lnet/time4j/tz/olson/ANTARCTICA;


# instance fields
.field private final city:Ljava/lang/String;

.field private final country:Ljava/lang/String;

.field private final id:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 14

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/tz/olson/ANTARCTICA;

    .line 3
    const-string v1, "CASEY"

    .line 5
    const/4 v2, 0x0

    .line 6
    const-string v3, "Casey"

    .line 8
    const-string v4, "AQ"

    .line 10
    invoke-direct {v0, v1, v2, v3, v4}, Lnet/time4j/tz/olson/ANTARCTICA;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 13
    sput-object v0, Lnet/time4j/tz/olson/ANTARCTICA;->CASEY:Lnet/time4j/tz/olson/ANTARCTICA;

    .line 15
    new-instance v1, Lnet/time4j/tz/olson/ANTARCTICA;

    .line 17
    const/4 v2, 0x1

    .line 18
    const-string v3, "Davis"

    .line 20
    const-string v5, "DAVIS"

    .line 22
    invoke-direct {v1, v5, v2, v3, v4}, Lnet/time4j/tz/olson/ANTARCTICA;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 25
    sput-object v1, Lnet/time4j/tz/olson/ANTARCTICA;->DAVIS:Lnet/time4j/tz/olson/ANTARCTICA;

    .line 27
    new-instance v2, Lnet/time4j/tz/olson/ANTARCTICA;

    .line 29
    const/4 v3, 0x2

    .line 30
    const-string v5, "DumontDUrville"

    .line 32
    const-string v6, "DUMONTDURVILLE"

    .line 34
    invoke-direct {v2, v6, v3, v5, v4}, Lnet/time4j/tz/olson/ANTARCTICA;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 37
    sput-object v2, Lnet/time4j/tz/olson/ANTARCTICA;->DUMONTDURVILLE:Lnet/time4j/tz/olson/ANTARCTICA;

    .line 39
    new-instance v3, Lnet/time4j/tz/olson/ANTARCTICA;

    .line 41
    const-string v5, "Macquarie"

    .line 43
    const-string v6, "AU"

    .line 45
    const-string v7, "MACQUARIE"

    .line 47
    const/4 v8, 0x3

    .line 48
    invoke-direct {v3, v7, v8, v5, v6}, Lnet/time4j/tz/olson/ANTARCTICA;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 51
    sput-object v3, Lnet/time4j/tz/olson/ANTARCTICA;->MACQUARIE:Lnet/time4j/tz/olson/ANTARCTICA;

    .line 53
    move-object v5, v4

    .line 54
    new-instance v4, Lnet/time4j/tz/olson/ANTARCTICA;

    .line 56
    const/4 v6, 0x4

    .line 57
    const-string v7, "Mawson"

    .line 59
    const-string v8, "MAWSON"

    .line 61
    invoke-direct {v4, v8, v6, v7, v5}, Lnet/time4j/tz/olson/ANTARCTICA;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 64
    sput-object v4, Lnet/time4j/tz/olson/ANTARCTICA;->MAWSON:Lnet/time4j/tz/olson/ANTARCTICA;

    .line 66
    move-object v6, v5

    .line 67
    new-instance v5, Lnet/time4j/tz/olson/ANTARCTICA;

    .line 69
    const/4 v7, 0x5

    .line 70
    const-string v8, "McMurdo"

    .line 72
    const-string v9, "MCMURDO"

    .line 74
    invoke-direct {v5, v9, v7, v8, v6}, Lnet/time4j/tz/olson/ANTARCTICA;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 77
    sput-object v5, Lnet/time4j/tz/olson/ANTARCTICA;->MCMURDO:Lnet/time4j/tz/olson/ANTARCTICA;

    .line 79
    move-object v7, v6

    .line 80
    new-instance v6, Lnet/time4j/tz/olson/ANTARCTICA;

    .line 82
    const/4 v8, 0x6

    .line 83
    const-string v9, "Palmer"

    .line 85
    const-string v10, "PALMER"

    .line 87
    invoke-direct {v6, v10, v8, v9, v7}, Lnet/time4j/tz/olson/ANTARCTICA;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 90
    sput-object v6, Lnet/time4j/tz/olson/ANTARCTICA;->PALMER:Lnet/time4j/tz/olson/ANTARCTICA;

    .line 92
    move-object v8, v7

    .line 93
    new-instance v7, Lnet/time4j/tz/olson/ANTARCTICA;

    .line 95
    const/4 v9, 0x7

    .line 96
    const-string v10, "Rothera"

    .line 98
    const-string v11, "ROTHERA"

    .line 100
    invoke-direct {v7, v11, v9, v10, v8}, Lnet/time4j/tz/olson/ANTARCTICA;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 103
    sput-object v7, Lnet/time4j/tz/olson/ANTARCTICA;->ROTHERA:Lnet/time4j/tz/olson/ANTARCTICA;

    .line 105
    move-object v9, v8

    .line 106
    new-instance v8, Lnet/time4j/tz/olson/ANTARCTICA;

    .line 108
    const/16 v10, 0x8

    .line 110
    const-string v11, "Syowa"

    .line 112
    const-string v12, "SYOWA"

    .line 114
    invoke-direct {v8, v12, v10, v11, v9}, Lnet/time4j/tz/olson/ANTARCTICA;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 117
    sput-object v8, Lnet/time4j/tz/olson/ANTARCTICA;->SYOWA:Lnet/time4j/tz/olson/ANTARCTICA;

    .line 119
    move-object v10, v9

    .line 120
    new-instance v9, Lnet/time4j/tz/olson/ANTARCTICA;

    .line 122
    const/16 v11, 0x9

    .line 124
    const-string v12, "Vostok"

    .line 126
    const-string v13, "VOSTOK"

    .line 128
    invoke-direct {v9, v13, v11, v12, v10}, Lnet/time4j/tz/olson/ANTARCTICA;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 131
    sput-object v9, Lnet/time4j/tz/olson/ANTARCTICA;->VOSTOK:Lnet/time4j/tz/olson/ANTARCTICA;

    .line 133
    filled-new-array/range {v0 .. v9}, [Lnet/time4j/tz/olson/ANTARCTICA;

    .line 136
    move-result-object v0

    .line 137
    sput-object v0, Lnet/time4j/tz/olson/ANTARCTICA;->$VALUES:[Lnet/time4j/tz/olson/ANTARCTICA;

    .line 139
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 4
    const-string p1, "Antarctica/"

    .line 6
    invoke-static {p1, p3}, Landroidx/camera/camera2/internal/q2;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Lnet/time4j/tz/olson/ANTARCTICA;->id:Ljava/lang/String;

    .line 12
    iput-object p3, p0, Lnet/time4j/tz/olson/ANTARCTICA;->city:Ljava/lang/String;

    .line 14
    iput-object p4, p0, Lnet/time4j/tz/olson/ANTARCTICA;->country:Ljava/lang/String;

    .line 16
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lnet/time4j/tz/olson/ANTARCTICA;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lnet/time4j/tz/olson/ANTARCTICA;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lnet/time4j/tz/olson/ANTARCTICA;

    .line 9
    return-object p0
.end method

.method public static values()[Lnet/time4j/tz/olson/ANTARCTICA;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/tz/olson/ANTARCTICA;->$VALUES:[Lnet/time4j/tz/olson/ANTARCTICA;

    .line 3
    invoke-virtual {v0}, [Lnet/time4j/tz/olson/ANTARCTICA;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lnet/time4j/tz/olson/ANTARCTICA;

    .line 9
    return-object v0
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/tz/olson/ANTARCTICA;->city:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public b()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/tz/olson/ANTARCTICA;->id:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public c()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/tz/olson/ANTARCTICA;->country:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public d()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "Antarctica"

    .line 3
    return-object v0
.end method
