.class public final enum Lcom/google/firebase/installations/local/c$a;
.super Ljava/lang/Enum;
.source "PersistedInstallation.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/firebase/installations/local/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/google/firebase/installations/local/c$a;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/google/firebase/installations/local/c$a;

.field public static final enum ATTEMPT_MIGRATION:Lcom/google/firebase/installations/local/c$a;

.field public static final enum NOT_GENERATED:Lcom/google/firebase/installations/local/c$a;

.field public static final enum REGISTERED:Lcom/google/firebase/installations/local/c$a;

.field public static final enum REGISTER_ERROR:Lcom/google/firebase/installations/local/c$a;

.field public static final enum UNREGISTERED:Lcom/google/firebase/installations/local/c$a;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lcom/google/firebase/installations/local/c$a;

    .line 3
    const-string v1, "ATTEMPT_MIGRATION"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Lcom/google/firebase/installations/local/c$a;->ATTEMPT_MIGRATION:Lcom/google/firebase/installations/local/c$a;

    .line 11
    new-instance v0, Lcom/google/firebase/installations/local/c$a;

    .line 13
    const-string v1, "NOT_GENERATED"

    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 19
    sput-object v0, Lcom/google/firebase/installations/local/c$a;->NOT_GENERATED:Lcom/google/firebase/installations/local/c$a;

    .line 21
    new-instance v0, Lcom/google/firebase/installations/local/c$a;

    .line 23
    const-string v1, "UNREGISTERED"

    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 29
    sput-object v0, Lcom/google/firebase/installations/local/c$a;->UNREGISTERED:Lcom/google/firebase/installations/local/c$a;

    .line 31
    new-instance v0, Lcom/google/firebase/installations/local/c$a;

    .line 33
    const-string v1, "REGISTERED"

    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 39
    sput-object v0, Lcom/google/firebase/installations/local/c$a;->REGISTERED:Lcom/google/firebase/installations/local/c$a;

    .line 41
    new-instance v0, Lcom/google/firebase/installations/local/c$a;

    .line 43
    const-string v1, "REGISTER_ERROR"

    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 49
    sput-object v0, Lcom/google/firebase/installations/local/c$a;->REGISTER_ERROR:Lcom/google/firebase/installations/local/c$a;

    .line 51
    invoke-static {}, Lcom/google/firebase/installations/local/c$a;->a()[Lcom/google/firebase/installations/local/c$a;

    .line 54
    move-result-object v0

    .line 55
    sput-object v0, Lcom/google/firebase/installations/local/c$a;->$VALUES:[Lcom/google/firebase/installations/local/c$a;

    .line 57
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

.method private static synthetic a()[Lcom/google/firebase/installations/local/c$a;
    .locals 5

    .prologue
    .line 1
    sget-object v0, Lcom/google/firebase/installations/local/c$a;->ATTEMPT_MIGRATION:Lcom/google/firebase/installations/local/c$a;

    .line 3
    sget-object v1, Lcom/google/firebase/installations/local/c$a;->NOT_GENERATED:Lcom/google/firebase/installations/local/c$a;

    .line 5
    sget-object v2, Lcom/google/firebase/installations/local/c$a;->UNREGISTERED:Lcom/google/firebase/installations/local/c$a;

    .line 7
    sget-object v3, Lcom/google/firebase/installations/local/c$a;->REGISTERED:Lcom/google/firebase/installations/local/c$a;

    .line 9
    sget-object v4, Lcom/google/firebase/installations/local/c$a;->REGISTER_ERROR:Lcom/google/firebase/installations/local/c$a;

    .line 11
    filled-new-array {v0, v1, v2, v3, v4}, [Lcom/google/firebase/installations/local/c$a;

    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/google/firebase/installations/local/c$a;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lcom/google/firebase/installations/local/c$a;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/google/firebase/installations/local/c$a;

    .line 9
    return-object p0
.end method

.method public static values()[Lcom/google/firebase/installations/local/c$a;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/firebase/installations/local/c$a;->$VALUES:[Lcom/google/firebase/installations/local/c$a;

    .line 3
    invoke-virtual {v0}, [Lcom/google/firebase/installations/local/c$a;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/google/firebase/installations/local/c$a;

    .line 9
    return-object v0
.end method
