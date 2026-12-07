.class public final enum Laa/r;
.super Ljava/lang/Enum;
.source "SnapshotDataEntity.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Laa/r;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0008\n\u0002\u0008\u000c\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008j\u0002\u0008\tj\u0002\u0008\nj\u0002\u0008\u000bj\u0002\u0008\u000cj\u0002\u0008\r\u00a8\u0006\u000e"
    }
    d2 = {
        "Laa/r;",
        "",
        "",
        "value",
        "<init>",
        "(Ljava/lang/String;II)V",
        "I",
        "c",
        "()I",
        "Init",
        "CapturingSnapshot",
        "UploadingSnapshot",
        "Success",
        "Failure",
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

.field private static final synthetic $VALUES:[Laa/r;

.field public static final enum CapturingSnapshot:Laa/r;

.field public static final enum Failure:Laa/r;

.field public static final enum Init:Laa/r;

.field public static final enum Success:Laa/r;

.field public static final enum UploadingSnapshot:Laa/r;


# instance fields
.field private final value:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Laa/r;

    .line 3
    const-string v1, "Init"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Laa/r;-><init>(Ljava/lang/String;II)V

    .line 9
    sput-object v0, Laa/r;->Init:Laa/r;

    .line 11
    new-instance v0, Laa/r;

    .line 13
    const-string v1, "CapturingSnapshot"

    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2, v2}, Laa/r;-><init>(Ljava/lang/String;II)V

    .line 19
    sput-object v0, Laa/r;->CapturingSnapshot:Laa/r;

    .line 21
    new-instance v0, Laa/r;

    .line 23
    const-string v1, "UploadingSnapshot"

    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2, v2}, Laa/r;-><init>(Ljava/lang/String;II)V

    .line 29
    sput-object v0, Laa/r;->UploadingSnapshot:Laa/r;

    .line 31
    new-instance v0, Laa/r;

    .line 33
    const-string v1, "Success"

    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2, v2}, Laa/r;-><init>(Ljava/lang/String;II)V

    .line 39
    sput-object v0, Laa/r;->Success:Laa/r;

    .line 41
    new-instance v0, Laa/r;

    .line 43
    const-string v1, "Failure"

    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2, v2}, Laa/r;-><init>(Ljava/lang/String;II)V

    .line 49
    sput-object v0, Laa/r;->Failure:Laa/r;

    .line 51
    invoke-static {}, Laa/r;->a()[Laa/r;

    .line 54
    move-result-object v0

    .line 55
    sput-object v0, Laa/r;->$VALUES:[Laa/r;

    .line 57
    invoke-static {v0}, Lkotlin/enums/EnumEntriesKt;->c([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;

    .line 60
    move-result-object v0

    .line 61
    sput-object v0, Laa/r;->$ENTRIES:Lkotlin/enums/EnumEntries;

    .line 63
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
    iput p3, p0, Laa/r;->value:I

    .line 6
    return-void
.end method

.method private static final synthetic a()[Laa/r;
    .locals 5

    .prologue
    .line 1
    sget-object v0, Laa/r;->Init:Laa/r;

    .line 3
    sget-object v1, Laa/r;->CapturingSnapshot:Laa/r;

    .line 5
    sget-object v2, Laa/r;->UploadingSnapshot:Laa/r;

    .line 7
    sget-object v3, Laa/r;->Success:Laa/r;

    .line 9
    sget-object v4, Laa/r;->Failure:Laa/r;

    .line 11
    filled-new-array {v0, v1, v2, v3, v4}, [Laa/r;

    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method public static b()Lkotlin/enums/EnumEntries;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/enums/EnumEntries<",
            "Laa/r;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Laa/r;->$ENTRIES:Lkotlin/enums/EnumEntries;

    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Laa/r;
    .locals 1

    .prologue
    .line 1
    const-class v0, Laa/r;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Laa/r;

    .line 9
    return-object p0
.end method

.method public static values()[Laa/r;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Laa/r;->$VALUES:[Laa/r;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Laa/r;

    .line 9
    return-object v0
.end method


# virtual methods
.method public final c()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Laa/r;->value:I

    .line 3
    return v0
.end method
