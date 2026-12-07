.class public final enum Lcom/tencent/mmkv/f;
.super Ljava/lang/Enum;
.source "MMKVRecoverStrategic.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/tencent/mmkv/f;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/tencent/mmkv/f;

.field public static final enum OnErrorDiscard:Lcom/tencent/mmkv/f;

.field public static final enum OnErrorRecover:Lcom/tencent/mmkv/f;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    new-instance v0, Lcom/tencent/mmkv/f;

    .line 3
    const-string v1, "OnErrorDiscard"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Lcom/tencent/mmkv/f;->OnErrorDiscard:Lcom/tencent/mmkv/f;

    .line 11
    new-instance v1, Lcom/tencent/mmkv/f;

    .line 13
    const-string v2, "OnErrorRecover"

    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 19
    sput-object v1, Lcom/tencent/mmkv/f;->OnErrorRecover:Lcom/tencent/mmkv/f;

    .line 21
    filled-new-array {v0, v1}, [Lcom/tencent/mmkv/f;

    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Lcom/tencent/mmkv/f;->$VALUES:[Lcom/tencent/mmkv/f;

    .line 27
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000
        }
        names = {
            "$enum$name",
            "$enum$ordinal"
        }
    .end annotation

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

.method public static valueOf(Ljava/lang/String;)Lcom/tencent/mmkv/f;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8000
        }
        names = {
            "name"
        }
    .end annotation

    .prologue
    .line 1
    const-class v0, Lcom/tencent/mmkv/f;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/tencent/mmkv/f;

    .line 9
    return-object p0
.end method

.method public static values()[Lcom/tencent/mmkv/f;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/tencent/mmkv/f;->$VALUES:[Lcom/tencent/mmkv/f;

    .line 3
    invoke-virtual {v0}, [Lcom/tencent/mmkv/f;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/tencent/mmkv/f;

    .line 9
    return-object v0
.end method
