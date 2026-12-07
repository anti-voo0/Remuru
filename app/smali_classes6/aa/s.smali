.class public final enum Laa/s;
.super Ljava/lang/Enum;
.source "SnapshotDataEntity.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Laa/s;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0008\n\u0002\u0008\t\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008j\u0002\u0008\tj\u0002\u0008\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Laa/s;",
        "",
        "",
        "value",
        "<init>",
        "(Ljava/lang/String;II)V",
        "I",
        "c",
        "()I",
        "CameraSnapshot",
        "ScreenSnapshot",
        "AirDroid_Kids_1.8.7.0_intlRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lkotlin/enums/EnumEntries;

.field private static final synthetic $VALUES:[Laa/s;

.field public static final enum CameraSnapshot:Laa/s;

.field public static final enum ScreenSnapshot:Laa/s;


# instance fields
.field private final value:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    new-instance v0, Laa/s;

    .line 3
    const-string v1, "CameraSnapshot"

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    invoke-direct {v0, v1, v2, v3}, Laa/s;-><init>(Ljava/lang/String;II)V

    .line 10
    sput-object v0, Laa/s;->CameraSnapshot:Laa/s;

    .line 12
    new-instance v0, Laa/s;

    .line 14
    const-string v1, "ScreenSnapshot"

    .line 16
    const/4 v2, 0x2

    .line 17
    invoke-direct {v0, v1, v3, v2}, Laa/s;-><init>(Ljava/lang/String;II)V

    .line 20
    sput-object v0, Laa/s;->ScreenSnapshot:Laa/s;

    .line 22
    invoke-static {}, Laa/s;->a()[Laa/s;

    .line 25
    move-result-object v0

    .line 26
    sput-object v0, Laa/s;->$VALUES:[Laa/s;

    .line 28
    invoke-static {v0}, Lkotlin/enums/EnumEntriesKt;->c([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;

    .line 31
    move-result-object v0

    .line 32
    sput-object v0, Laa/s;->$ENTRIES:Lkotlin/enums/EnumEntries;

    .line 34
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 4
    iput p3, p0, Laa/s;->value:I

    .line 6
    return-void
.end method

.method private static final synthetic a()[Laa/s;
    .locals 2

    .prologue
    .line 1
    sget-object v0, Laa/s;->CameraSnapshot:Laa/s;

    .line 3
    sget-object v1, Laa/s;->ScreenSnapshot:Laa/s;

    .line 5
    filled-new-array {v0, v1}, [Laa/s;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public static b()Lkotlin/enums/EnumEntries;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/enums/EnumEntries<",
            "Laa/s;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Laa/s;->$ENTRIES:Lkotlin/enums/EnumEntries;

    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Laa/s;
    .locals 1

    .prologue
    .line 1
    const-class v0, Laa/s;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Laa/s;

    .line 9
    return-object p0
.end method

.method public static values()[Laa/s;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Laa/s;->$VALUES:[Laa/s;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Laa/s;

    .line 9
    return-object v0
.end method


# virtual methods
.method public final c()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Laa/s;->value:I

    .line 3
    return v0
.end method
