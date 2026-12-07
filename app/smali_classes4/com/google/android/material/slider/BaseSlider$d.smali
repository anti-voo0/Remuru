.class final enum Lcom/google/android/material/slider/BaseSlider$d;
.super Ljava/lang/Enum;
.source "BaseSlider.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/slider/BaseSlider;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x401a
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/google/android/material/slider/BaseSlider$d;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/google/android/material/slider/BaseSlider$d;

.field public static final enum BOTH:Lcom/google/android/material/slider/BaseSlider$d;

.field public static final enum LEFT:Lcom/google/android/material/slider/BaseSlider$d;

.field public static final enum NONE:Lcom/google/android/material/slider/BaseSlider$d;

.field public static final enum RIGHT:Lcom/google/android/material/slider/BaseSlider$d;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/slider/BaseSlider$d;

    .line 3
    const-string v1, "BOTH"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Lcom/google/android/material/slider/BaseSlider$d;->BOTH:Lcom/google/android/material/slider/BaseSlider$d;

    .line 11
    new-instance v0, Lcom/google/android/material/slider/BaseSlider$d;

    .line 13
    const-string v1, "LEFT"

    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 19
    sput-object v0, Lcom/google/android/material/slider/BaseSlider$d;->LEFT:Lcom/google/android/material/slider/BaseSlider$d;

    .line 21
    new-instance v0, Lcom/google/android/material/slider/BaseSlider$d;

    .line 23
    const-string v1, "RIGHT"

    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 29
    sput-object v0, Lcom/google/android/material/slider/BaseSlider$d;->RIGHT:Lcom/google/android/material/slider/BaseSlider$d;

    .line 31
    new-instance v0, Lcom/google/android/material/slider/BaseSlider$d;

    .line 33
    const-string v1, "NONE"

    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 39
    sput-object v0, Lcom/google/android/material/slider/BaseSlider$d;->NONE:Lcom/google/android/material/slider/BaseSlider$d;

    .line 41
    invoke-static {}, Lcom/google/android/material/slider/BaseSlider$d;->a()[Lcom/google/android/material/slider/BaseSlider$d;

    .line 44
    move-result-object v0

    .line 45
    sput-object v0, Lcom/google/android/material/slider/BaseSlider$d;->$VALUES:[Lcom/google/android/material/slider/BaseSlider$d;

    .line 47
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
            null,
            null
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

.method private static synthetic a()[Lcom/google/android/material/slider/BaseSlider$d;
    .locals 4

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/material/slider/BaseSlider$d;->BOTH:Lcom/google/android/material/slider/BaseSlider$d;

    .line 3
    sget-object v1, Lcom/google/android/material/slider/BaseSlider$d;->LEFT:Lcom/google/android/material/slider/BaseSlider$d;

    .line 5
    sget-object v2, Lcom/google/android/material/slider/BaseSlider$d;->RIGHT:Lcom/google/android/material/slider/BaseSlider$d;

    .line 7
    sget-object v3, Lcom/google/android/material/slider/BaseSlider$d;->NONE:Lcom/google/android/material/slider/BaseSlider$d;

    .line 9
    filled-new-array {v0, v1, v2, v3}, [Lcom/google/android/material/slider/BaseSlider$d;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/google/android/material/slider/BaseSlider$d;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8000
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    const-class v0, Lcom/google/android/material/slider/BaseSlider$d;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/google/android/material/slider/BaseSlider$d;

    .line 9
    return-object p0
.end method

.method public static values()[Lcom/google/android/material/slider/BaseSlider$d;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/material/slider/BaseSlider$d;->$VALUES:[Lcom/google/android/material/slider/BaseSlider$d;

    .line 3
    invoke-virtual {v0}, [Lcom/google/android/material/slider/BaseSlider$d;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/google/android/material/slider/BaseSlider$d;

    .line 9
    return-object v0
.end method
