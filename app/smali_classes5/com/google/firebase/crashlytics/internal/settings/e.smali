.class final enum Lcom/google/firebase/crashlytics/internal/settings/e;
.super Ljava/lang/Enum;
.source "SettingsCacheBehavior.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/google/firebase/crashlytics/internal/settings/e;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/google/firebase/crashlytics/internal/settings/e;

.field public static final enum IGNORE_CACHE_EXPIRATION:Lcom/google/firebase/crashlytics/internal/settings/e;

.field public static final enum SKIP_CACHE_LOOKUP:Lcom/google/firebase/crashlytics/internal/settings/e;

.field public static final enum USE_CACHE:Lcom/google/firebase/crashlytics/internal/settings/e;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lcom/google/firebase/crashlytics/internal/settings/e;

    .line 3
    const-string v1, "USE_CACHE"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Lcom/google/firebase/crashlytics/internal/settings/e;->USE_CACHE:Lcom/google/firebase/crashlytics/internal/settings/e;

    .line 11
    new-instance v0, Lcom/google/firebase/crashlytics/internal/settings/e;

    .line 13
    const-string v1, "SKIP_CACHE_LOOKUP"

    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 19
    sput-object v0, Lcom/google/firebase/crashlytics/internal/settings/e;->SKIP_CACHE_LOOKUP:Lcom/google/firebase/crashlytics/internal/settings/e;

    .line 21
    new-instance v0, Lcom/google/firebase/crashlytics/internal/settings/e;

    .line 23
    const-string v1, "IGNORE_CACHE_EXPIRATION"

    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 29
    sput-object v0, Lcom/google/firebase/crashlytics/internal/settings/e;->IGNORE_CACHE_EXPIRATION:Lcom/google/firebase/crashlytics/internal/settings/e;

    .line 31
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/settings/e;->a()[Lcom/google/firebase/crashlytics/internal/settings/e;

    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Lcom/google/firebase/crashlytics/internal/settings/e;->$VALUES:[Lcom/google/firebase/crashlytics/internal/settings/e;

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

.method private static synthetic a()[Lcom/google/firebase/crashlytics/internal/settings/e;
    .locals 3

    .prologue
    .line 1
    sget-object v0, Lcom/google/firebase/crashlytics/internal/settings/e;->USE_CACHE:Lcom/google/firebase/crashlytics/internal/settings/e;

    .line 3
    sget-object v1, Lcom/google/firebase/crashlytics/internal/settings/e;->SKIP_CACHE_LOOKUP:Lcom/google/firebase/crashlytics/internal/settings/e;

    .line 5
    sget-object v2, Lcom/google/firebase/crashlytics/internal/settings/e;->IGNORE_CACHE_EXPIRATION:Lcom/google/firebase/crashlytics/internal/settings/e;

    .line 7
    filled-new-array {v0, v1, v2}, [Lcom/google/firebase/crashlytics/internal/settings/e;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/google/firebase/crashlytics/internal/settings/e;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lcom/google/firebase/crashlytics/internal/settings/e;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/google/firebase/crashlytics/internal/settings/e;

    .line 9
    return-object p0
.end method

.method public static values()[Lcom/google/firebase/crashlytics/internal/settings/e;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/firebase/crashlytics/internal/settings/e;->$VALUES:[Lcom/google/firebase/crashlytics/internal/settings/e;

    .line 3
    invoke-virtual {v0}, [Lcom/google/firebase/crashlytics/internal/settings/e;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/google/firebase/crashlytics/internal/settings/e;

    .line 9
    return-object v0
.end method
