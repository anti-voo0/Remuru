.class public final enum Lcom/amap/api/location/CoordinateConverter$CoordType;
.super Ljava/lang/Enum;
.source "CoordinateConverter.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/amap/api/location/CoordinateConverter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "CoordType"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/amap/api/location/CoordinateConverter$CoordType;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum ALIYUN:Lcom/amap/api/location/CoordinateConverter$CoordType;

.field public static final enum BAIDU:Lcom/amap/api/location/CoordinateConverter$CoordType;

.field public static final enum GOOGLE:Lcom/amap/api/location/CoordinateConverter$CoordType;

.field public static final enum GPS:Lcom/amap/api/location/CoordinateConverter$CoordType;

.field public static final enum MAPABC:Lcom/amap/api/location/CoordinateConverter$CoordType;

.field public static final enum MAPBAR:Lcom/amap/api/location/CoordinateConverter$CoordType;

.field public static final enum SOSOMAP:Lcom/amap/api/location/CoordinateConverter$CoordType;

.field private static final synthetic a:[Lcom/amap/api/location/CoordinateConverter$CoordType;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .prologue
    .line 1
    new-instance v0, Lcom/amap/api/location/CoordinateConverter$CoordType;

    .line 3
    const-string v1, "BAIDU"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lcom/amap/api/location/CoordinateConverter$CoordType;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Lcom/amap/api/location/CoordinateConverter$CoordType;->BAIDU:Lcom/amap/api/location/CoordinateConverter$CoordType;

    .line 11
    new-instance v1, Lcom/amap/api/location/CoordinateConverter$CoordType;

    .line 13
    const-string v2, "MAPBAR"

    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, Lcom/amap/api/location/CoordinateConverter$CoordType;-><init>(Ljava/lang/String;I)V

    .line 19
    sput-object v1, Lcom/amap/api/location/CoordinateConverter$CoordType;->MAPBAR:Lcom/amap/api/location/CoordinateConverter$CoordType;

    .line 21
    new-instance v2, Lcom/amap/api/location/CoordinateConverter$CoordType;

    .line 23
    const-string v3, "MAPABC"

    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4}, Lcom/amap/api/location/CoordinateConverter$CoordType;-><init>(Ljava/lang/String;I)V

    .line 29
    sput-object v2, Lcom/amap/api/location/CoordinateConverter$CoordType;->MAPABC:Lcom/amap/api/location/CoordinateConverter$CoordType;

    .line 31
    new-instance v3, Lcom/amap/api/location/CoordinateConverter$CoordType;

    .line 33
    const-string v4, "SOSOMAP"

    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5}, Lcom/amap/api/location/CoordinateConverter$CoordType;-><init>(Ljava/lang/String;I)V

    .line 39
    sput-object v3, Lcom/amap/api/location/CoordinateConverter$CoordType;->SOSOMAP:Lcom/amap/api/location/CoordinateConverter$CoordType;

    .line 41
    new-instance v4, Lcom/amap/api/location/CoordinateConverter$CoordType;

    .line 43
    const-string v5, "ALIYUN"

    .line 45
    const/4 v6, 0x4

    .line 46
    invoke-direct {v4, v5, v6}, Lcom/amap/api/location/CoordinateConverter$CoordType;-><init>(Ljava/lang/String;I)V

    .line 49
    sput-object v4, Lcom/amap/api/location/CoordinateConverter$CoordType;->ALIYUN:Lcom/amap/api/location/CoordinateConverter$CoordType;

    .line 51
    new-instance v5, Lcom/amap/api/location/CoordinateConverter$CoordType;

    .line 53
    const-string v6, "GOOGLE"

    .line 55
    const/4 v7, 0x5

    .line 56
    invoke-direct {v5, v6, v7}, Lcom/amap/api/location/CoordinateConverter$CoordType;-><init>(Ljava/lang/String;I)V

    .line 59
    sput-object v5, Lcom/amap/api/location/CoordinateConverter$CoordType;->GOOGLE:Lcom/amap/api/location/CoordinateConverter$CoordType;

    .line 61
    new-instance v6, Lcom/amap/api/location/CoordinateConverter$CoordType;

    .line 63
    const-string v7, "GPS"

    .line 65
    const/4 v8, 0x6

    .line 66
    invoke-direct {v6, v7, v8}, Lcom/amap/api/location/CoordinateConverter$CoordType;-><init>(Ljava/lang/String;I)V

    .line 69
    sput-object v6, Lcom/amap/api/location/CoordinateConverter$CoordType;->GPS:Lcom/amap/api/location/CoordinateConverter$CoordType;

    .line 71
    filled-new-array/range {v0 .. v6}, [Lcom/amap/api/location/CoordinateConverter$CoordType;

    .line 74
    move-result-object v0

    .line 75
    sput-object v0, Lcom/amap/api/location/CoordinateConverter$CoordType;->a:[Lcom/amap/api/location/CoordinateConverter$CoordType;

    .line 77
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

.method public static valueOf(Ljava/lang/String;)Lcom/amap/api/location/CoordinateConverter$CoordType;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lcom/amap/api/location/CoordinateConverter$CoordType;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/amap/api/location/CoordinateConverter$CoordType;

    .line 9
    return-object p0
.end method

.method public static values()[Lcom/amap/api/location/CoordinateConverter$CoordType;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/amap/api/location/CoordinateConverter$CoordType;->a:[Lcom/amap/api/location/CoordinateConverter$CoordType;

    .line 3
    invoke-virtual {v0}, [Lcom/amap/api/location/CoordinateConverter$CoordType;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/amap/api/location/CoordinateConverter$CoordType;

    .line 9
    return-object v0
.end method
