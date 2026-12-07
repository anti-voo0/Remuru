.class public final enum Lcom/google/android/datatransport/cct/internal/o$b;
.super Ljava/lang/Enum;
.source "ClientInfo.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/datatransport/cct/internal/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/google/android/datatransport/cct/internal/o$b;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/google/android/datatransport/cct/internal/o$b;

.field public static final enum ANDROID_FIREBASE:Lcom/google/android/datatransport/cct/internal/o$b;

.field public static final enum UNKNOWN:Lcom/google/android/datatransport/cct/internal/o$b;


# instance fields
.field private final value:I


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/datatransport/cct/internal/o$b;

    .line 3
    const-string v1, "UNKNOWN"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/google/android/datatransport/cct/internal/o$b;-><init>(Ljava/lang/String;II)V

    .line 9
    sput-object v0, Lcom/google/android/datatransport/cct/internal/o$b;->UNKNOWN:Lcom/google/android/datatransport/cct/internal/o$b;

    .line 11
    new-instance v1, Lcom/google/android/datatransport/cct/internal/o$b;

    .line 13
    const/4 v2, 0x1

    .line 14
    const/16 v3, 0x17

    .line 16
    const-string v4, "ANDROID_FIREBASE"

    .line 18
    invoke-direct {v1, v4, v2, v3}, Lcom/google/android/datatransport/cct/internal/o$b;-><init>(Ljava/lang/String;II)V

    .line 21
    sput-object v1, Lcom/google/android/datatransport/cct/internal/o$b;->ANDROID_FIREBASE:Lcom/google/android/datatransport/cct/internal/o$b;

    .line 23
    filled-new-array {v0, v1}, [Lcom/google/android/datatransport/cct/internal/o$b;

    .line 26
    move-result-object v0

    .line 27
    sput-object v0, Lcom/google/android/datatransport/cct/internal/o$b;->$VALUES:[Lcom/google/android/datatransport/cct/internal/o$b;

    .line 29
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
    iput p3, p0, Lcom/google/android/datatransport/cct/internal/o$b;->value:I

    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/google/android/datatransport/cct/internal/o$b;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lcom/google/android/datatransport/cct/internal/o$b;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/google/android/datatransport/cct/internal/o$b;

    .line 9
    return-object p0
.end method

.method public static values()[Lcom/google/android/datatransport/cct/internal/o$b;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/datatransport/cct/internal/o$b;->$VALUES:[Lcom/google/android/datatransport/cct/internal/o$b;

    .line 3
    invoke-virtual {v0}, [Lcom/google/android/datatransport/cct/internal/o$b;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/google/android/datatransport/cct/internal/o$b;

    .line 9
    return-object v0
.end method
