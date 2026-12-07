.class public final enum Lnet/time4j/tz/olson/ATLANTIC;
.super Ljava/lang/Enum;
.source "ATLANTIC.java"

# interfaces
.implements Lfc/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lnet/time4j/tz/olson/ATLANTIC;",
        ">;",
        "Lfc/a;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lnet/time4j/tz/olson/ATLANTIC;

.field public static final enum AZORES:Lnet/time4j/tz/olson/ATLANTIC;

.field public static final enum BERMUDA:Lnet/time4j/tz/olson/ATLANTIC;

.field public static final enum CANARY:Lnet/time4j/tz/olson/ATLANTIC;

.field public static final enum CAPE_VERDE:Lnet/time4j/tz/olson/ATLANTIC;

.field public static final enum FAROE:Lnet/time4j/tz/olson/ATLANTIC;

.field public static final enum MADEIRA:Lnet/time4j/tz/olson/ATLANTIC;

.field public static final enum REYKJAVIK:Lnet/time4j/tz/olson/ATLANTIC;

.field public static final enum SOUTH_GEORGIA:Lnet/time4j/tz/olson/ATLANTIC;

.field public static final enum STANLEY:Lnet/time4j/tz/olson/ATLANTIC;

.field public static final enum ST_HELENA:Lnet/time4j/tz/olson/ATLANTIC;


# instance fields
.field private final city:Ljava/lang/String;

.field private final country:Ljava/lang/String;

.field private final id:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 14

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/tz/olson/ATLANTIC;

    .line 3
    const-string v1, "AZORES"

    .line 5
    const/4 v2, 0x0

    .line 6
    const-string v3, "Azores"

    .line 8
    const-string v4, "PT"

    .line 10
    invoke-direct {v0, v1, v2, v3, v4}, Lnet/time4j/tz/olson/ATLANTIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 13
    sput-object v0, Lnet/time4j/tz/olson/ATLANTIC;->AZORES:Lnet/time4j/tz/olson/ATLANTIC;

    .line 15
    new-instance v1, Lnet/time4j/tz/olson/ATLANTIC;

    .line 17
    const-string v2, "Bermuda"

    .line 19
    const-string v3, "BM"

    .line 21
    const-string v5, "BERMUDA"

    .line 23
    const/4 v6, 0x1

    .line 24
    invoke-direct {v1, v5, v6, v2, v3}, Lnet/time4j/tz/olson/ATLANTIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 27
    sput-object v1, Lnet/time4j/tz/olson/ATLANTIC;->BERMUDA:Lnet/time4j/tz/olson/ATLANTIC;

    .line 29
    new-instance v2, Lnet/time4j/tz/olson/ATLANTIC;

    .line 31
    const-string v3, "Canary"

    .line 33
    const-string v5, "ES"

    .line 35
    const-string v6, "CANARY"

    .line 37
    const/4 v7, 0x2

    .line 38
    invoke-direct {v2, v6, v7, v3, v5}, Lnet/time4j/tz/olson/ATLANTIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 41
    sput-object v2, Lnet/time4j/tz/olson/ATLANTIC;->CANARY:Lnet/time4j/tz/olson/ATLANTIC;

    .line 43
    new-instance v3, Lnet/time4j/tz/olson/ATLANTIC;

    .line 45
    const-string v5, "Cape_Verde"

    .line 47
    const-string v6, "CV"

    .line 49
    const-string v7, "CAPE_VERDE"

    .line 51
    const/4 v8, 0x3

    .line 52
    invoke-direct {v3, v7, v8, v5, v6}, Lnet/time4j/tz/olson/ATLANTIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 55
    sput-object v3, Lnet/time4j/tz/olson/ATLANTIC;->CAPE_VERDE:Lnet/time4j/tz/olson/ATLANTIC;

    .line 57
    move-object v5, v4

    .line 58
    new-instance v4, Lnet/time4j/tz/olson/ATLANTIC;

    .line 60
    const-string v6, "Faroe"

    .line 62
    const-string v7, "FO"

    .line 64
    const-string v8, "FAROE"

    .line 66
    const/4 v9, 0x4

    .line 67
    invoke-direct {v4, v8, v9, v6, v7}, Lnet/time4j/tz/olson/ATLANTIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 70
    sput-object v4, Lnet/time4j/tz/olson/ATLANTIC;->FAROE:Lnet/time4j/tz/olson/ATLANTIC;

    .line 72
    move-object v6, v5

    .line 73
    new-instance v5, Lnet/time4j/tz/olson/ATLANTIC;

    .line 75
    const/4 v7, 0x5

    .line 76
    const-string v8, "Madeira"

    .line 78
    const-string v9, "MADEIRA"

    .line 80
    invoke-direct {v5, v9, v7, v8, v6}, Lnet/time4j/tz/olson/ATLANTIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 83
    sput-object v5, Lnet/time4j/tz/olson/ATLANTIC;->MADEIRA:Lnet/time4j/tz/olson/ATLANTIC;

    .line 85
    new-instance v6, Lnet/time4j/tz/olson/ATLANTIC;

    .line 87
    const-string v7, "Reykjavik"

    .line 89
    const-string v8, "IS"

    .line 91
    const-string v9, "REYKJAVIK"

    .line 93
    const/4 v10, 0x6

    .line 94
    invoke-direct {v6, v9, v10, v7, v8}, Lnet/time4j/tz/olson/ATLANTIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 97
    sput-object v6, Lnet/time4j/tz/olson/ATLANTIC;->REYKJAVIK:Lnet/time4j/tz/olson/ATLANTIC;

    .line 99
    new-instance v7, Lnet/time4j/tz/olson/ATLANTIC;

    .line 101
    const-string v8, "South_Georgia"

    .line 103
    const-string v9, "GS"

    .line 105
    const-string v10, "SOUTH_GEORGIA"

    .line 107
    const/4 v11, 0x7

    .line 108
    invoke-direct {v7, v10, v11, v8, v9}, Lnet/time4j/tz/olson/ATLANTIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 111
    sput-object v7, Lnet/time4j/tz/olson/ATLANTIC;->SOUTH_GEORGIA:Lnet/time4j/tz/olson/ATLANTIC;

    .line 113
    new-instance v8, Lnet/time4j/tz/olson/ATLANTIC;

    .line 115
    const-string v9, "St_Helena"

    .line 117
    const-string v10, "SH"

    .line 119
    const-string v11, "ST_HELENA"

    .line 121
    const/16 v12, 0x8

    .line 123
    invoke-direct {v8, v11, v12, v9, v10}, Lnet/time4j/tz/olson/ATLANTIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 126
    sput-object v8, Lnet/time4j/tz/olson/ATLANTIC;->ST_HELENA:Lnet/time4j/tz/olson/ATLANTIC;

    .line 128
    new-instance v9, Lnet/time4j/tz/olson/ATLANTIC;

    .line 130
    const-string v10, "Stanley"

    .line 132
    const-string v11, "FK"

    .line 134
    const-string v12, "STANLEY"

    .line 136
    const/16 v13, 0x9

    .line 138
    invoke-direct {v9, v12, v13, v10, v11}, Lnet/time4j/tz/olson/ATLANTIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 141
    sput-object v9, Lnet/time4j/tz/olson/ATLANTIC;->STANLEY:Lnet/time4j/tz/olson/ATLANTIC;

    .line 143
    filled-new-array/range {v0 .. v9}, [Lnet/time4j/tz/olson/ATLANTIC;

    .line 146
    move-result-object v0

    .line 147
    sput-object v0, Lnet/time4j/tz/olson/ATLANTIC;->$VALUES:[Lnet/time4j/tz/olson/ATLANTIC;

    .line 149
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
    const-string p1, "Atlantic/"

    .line 6
    invoke-static {p1, p3}, Landroidx/camera/camera2/internal/q2;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Lnet/time4j/tz/olson/ATLANTIC;->id:Ljava/lang/String;

    .line 12
    iput-object p3, p0, Lnet/time4j/tz/olson/ATLANTIC;->city:Ljava/lang/String;

    .line 14
    iput-object p4, p0, Lnet/time4j/tz/olson/ATLANTIC;->country:Ljava/lang/String;

    .line 16
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lnet/time4j/tz/olson/ATLANTIC;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lnet/time4j/tz/olson/ATLANTIC;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lnet/time4j/tz/olson/ATLANTIC;

    .line 9
    return-object p0
.end method

.method public static values()[Lnet/time4j/tz/olson/ATLANTIC;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/tz/olson/ATLANTIC;->$VALUES:[Lnet/time4j/tz/olson/ATLANTIC;

    .line 3
    invoke-virtual {v0}, [Lnet/time4j/tz/olson/ATLANTIC;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lnet/time4j/tz/olson/ATLANTIC;

    .line 9
    return-object v0
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/tz/olson/ATLANTIC;->city:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public b()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/tz/olson/ATLANTIC;->id:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public c()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/tz/olson/ATLANTIC;->country:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public d()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "Atlantic"

    .line 3
    return-object v0
.end method
