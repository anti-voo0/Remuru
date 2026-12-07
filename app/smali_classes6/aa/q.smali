.class public final enum Laa/q;
.super Ljava/lang/Enum;
.source "SnapshotDataEntity.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Laa/q;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0008\n\u0002\u0008\u0012\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008j\u0002\u0008\tj\u0002\u0008\nj\u0002\u0008\u000bj\u0002\u0008\u000cj\u0002\u0008\rj\u0002\u0008\u000ej\u0002\u0008\u000fj\u0002\u0008\u0010j\u0002\u0008\u0011j\u0002\u0008\u0012j\u0002\u0008\u0013\u00a8\u0006\u0014"
    }
    d2 = {
        "Laa/q;",
        "",
        "",
        "code",
        "<init>",
        "(Ljava/lang/String;II)V",
        "I",
        "b",
        "()I",
        "ScreenLocked",
        "MissingAccessibility",
        "AccessibilityError",
        "MissingBackgroundPopup",
        "MissingScreenshotPermission",
        "ScreenshotPermissionOccupied",
        "MissingCameraPermission",
        "CameraOccupied",
        "UploadFailed",
        "Other",
        "MissingOverlayPermission",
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

.field private static final synthetic $VALUES:[Laa/q;

.field public static final enum AccessibilityError:Laa/q;

.field public static final enum CameraOccupied:Laa/q;

.field public static final enum MissingAccessibility:Laa/q;

.field public static final enum MissingBackgroundPopup:Laa/q;

.field public static final enum MissingCameraPermission:Laa/q;

.field public static final enum MissingOverlayPermission:Laa/q;

.field public static final enum MissingScreenshotPermission:Laa/q;

.field public static final enum Other:Laa/q;

.field public static final enum ScreenLocked:Laa/q;

.field public static final enum ScreenshotPermissionOccupied:Laa/q;

.field public static final enum UploadFailed:Laa/q;


# instance fields
.field private final code:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    new-instance v0, Laa/q;

    .line 3
    const-string v1, "ScreenLocked"

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    invoke-direct {v0, v1, v2, v3}, Laa/q;-><init>(Ljava/lang/String;II)V

    .line 10
    sput-object v0, Laa/q;->ScreenLocked:Laa/q;

    .line 12
    new-instance v0, Laa/q;

    .line 14
    const-string v1, "MissingAccessibility"

    .line 16
    const/4 v2, 0x2

    .line 17
    invoke-direct {v0, v1, v3, v2}, Laa/q;-><init>(Ljava/lang/String;II)V

    .line 20
    sput-object v0, Laa/q;->MissingAccessibility:Laa/q;

    .line 22
    new-instance v0, Laa/q;

    .line 24
    const-string v1, "AccessibilityError"

    .line 26
    const/4 v3, 0x3

    .line 27
    invoke-direct {v0, v1, v2, v3}, Laa/q;-><init>(Ljava/lang/String;II)V

    .line 30
    sput-object v0, Laa/q;->AccessibilityError:Laa/q;

    .line 32
    new-instance v0, Laa/q;

    .line 34
    const-string v1, "MissingBackgroundPopup"

    .line 36
    const/4 v2, 0x4

    .line 37
    invoke-direct {v0, v1, v3, v2}, Laa/q;-><init>(Ljava/lang/String;II)V

    .line 40
    sput-object v0, Laa/q;->MissingBackgroundPopup:Laa/q;

    .line 42
    new-instance v0, Laa/q;

    .line 44
    const-string v1, "MissingScreenshotPermission"

    .line 46
    const/4 v3, 0x5

    .line 47
    invoke-direct {v0, v1, v2, v3}, Laa/q;-><init>(Ljava/lang/String;II)V

    .line 50
    sput-object v0, Laa/q;->MissingScreenshotPermission:Laa/q;

    .line 52
    new-instance v0, Laa/q;

    .line 54
    const-string v1, "ScreenshotPermissionOccupied"

    .line 56
    const/4 v2, 0x6

    .line 57
    invoke-direct {v0, v1, v3, v2}, Laa/q;-><init>(Ljava/lang/String;II)V

    .line 60
    sput-object v0, Laa/q;->ScreenshotPermissionOccupied:Laa/q;

    .line 62
    new-instance v0, Laa/q;

    .line 64
    const-string v1, "MissingCameraPermission"

    .line 66
    const/4 v3, 0x7

    .line 67
    invoke-direct {v0, v1, v2, v3}, Laa/q;-><init>(Ljava/lang/String;II)V

    .line 70
    sput-object v0, Laa/q;->MissingCameraPermission:Laa/q;

    .line 72
    new-instance v0, Laa/q;

    .line 74
    const-string v1, "CameraOccupied"

    .line 76
    const/16 v2, 0x8

    .line 78
    invoke-direct {v0, v1, v3, v2}, Laa/q;-><init>(Ljava/lang/String;II)V

    .line 81
    sput-object v0, Laa/q;->CameraOccupied:Laa/q;

    .line 83
    new-instance v0, Laa/q;

    .line 85
    const-string v1, "UploadFailed"

    .line 87
    const/16 v3, 0x9

    .line 89
    invoke-direct {v0, v1, v2, v3}, Laa/q;-><init>(Ljava/lang/String;II)V

    .line 92
    sput-object v0, Laa/q;->UploadFailed:Laa/q;

    .line 94
    new-instance v0, Laa/q;

    .line 96
    const-string v1, "Other"

    .line 98
    const/16 v2, 0xa

    .line 100
    invoke-direct {v0, v1, v3, v2}, Laa/q;-><init>(Ljava/lang/String;II)V

    .line 103
    sput-object v0, Laa/q;->Other:Laa/q;

    .line 105
    new-instance v0, Laa/q;

    .line 107
    const-string v1, "MissingOverlayPermission"

    .line 109
    const/16 v3, 0xb

    .line 111
    invoke-direct {v0, v1, v2, v3}, Laa/q;-><init>(Ljava/lang/String;II)V

    .line 114
    sput-object v0, Laa/q;->MissingOverlayPermission:Laa/q;

    .line 116
    invoke-static {}, Laa/q;->a()[Laa/q;

    .line 119
    move-result-object v0

    .line 120
    sput-object v0, Laa/q;->$VALUES:[Laa/q;

    .line 122
    invoke-static {v0}, Lkotlin/enums/EnumEntriesKt;->c([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;

    .line 125
    move-result-object v0

    .line 126
    sput-object v0, Laa/q;->$ENTRIES:Lkotlin/enums/EnumEntries;

    .line 128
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
    iput p3, p0, Laa/q;->code:I

    .line 6
    return-void
.end method

.method private static final synthetic a()[Laa/q;
    .locals 11

    .prologue
    .line 1
    sget-object v0, Laa/q;->ScreenLocked:Laa/q;

    .line 3
    sget-object v1, Laa/q;->MissingAccessibility:Laa/q;

    .line 5
    sget-object v2, Laa/q;->AccessibilityError:Laa/q;

    .line 7
    sget-object v3, Laa/q;->MissingBackgroundPopup:Laa/q;

    .line 9
    sget-object v4, Laa/q;->MissingScreenshotPermission:Laa/q;

    .line 11
    sget-object v5, Laa/q;->ScreenshotPermissionOccupied:Laa/q;

    .line 13
    sget-object v6, Laa/q;->MissingCameraPermission:Laa/q;

    .line 15
    sget-object v7, Laa/q;->CameraOccupied:Laa/q;

    .line 17
    sget-object v8, Laa/q;->UploadFailed:Laa/q;

    .line 19
    sget-object v9, Laa/q;->Other:Laa/q;

    .line 21
    sget-object v10, Laa/q;->MissingOverlayPermission:Laa/q;

    .line 23
    filled-new-array/range {v0 .. v10}, [Laa/q;

    .line 26
    move-result-object v0

    .line 27
    return-object v0
.end method

.method public static c()Lkotlin/enums/EnumEntries;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/enums/EnumEntries<",
            "Laa/q;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Laa/q;->$ENTRIES:Lkotlin/enums/EnumEntries;

    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Laa/q;
    .locals 1

    .prologue
    .line 1
    const-class v0, Laa/q;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Laa/q;

    .line 9
    return-object p0
.end method

.method public static values()[Laa/q;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Laa/q;->$VALUES:[Laa/q;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Laa/q;

    .line 9
    return-object v0
.end method


# virtual methods
.method public final b()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Laa/q;->code:I

    .line 3
    return v0
.end method
