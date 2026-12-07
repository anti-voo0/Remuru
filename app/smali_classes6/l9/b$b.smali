.class public final enum Ll9/b$b;
.super Ljava/lang/Enum;
.source "STSResourceDownloadResultRecordHttpData.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ll9/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Ll9/b$b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\u0008\u0008\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008j\u0002\u0008\t\u00a8\u0006\n"
    }
    d2 = {
        "Ll9/b$b;",
        "",
        "",
        "value",
        "<init>",
        "(Ljava/lang/String;ILjava/lang/String;)V",
        "Ljava/lang/String;",
        "c",
        "()Ljava/lang/String;",
        "IMAGE_DETECT_MODEL",
        "common_release"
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

.field private static final synthetic $VALUES:[Ll9/b$b;

.field public static final enum IMAGE_DETECT_MODEL:Ll9/b$b;


# instance fields
.field private final value:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    new-instance v0, Ll9/b$b;

    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "kid_nsfw"

    .line 6
    const-string v3, "IMAGE_DETECT_MODEL"

    .line 8
    invoke-direct {v0, v3, v1, v2}, Ll9/b$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 11
    sput-object v0, Ll9/b$b;->IMAGE_DETECT_MODEL:Ll9/b$b;

    .line 13
    filled-new-array {v0}, [Ll9/b$b;

    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Ll9/b$b;->$VALUES:[Ll9/b$b;

    .line 19
    invoke-static {v0}, Lkotlin/enums/EnumEntriesKt;->c([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;

    .line 22
    move-result-object v0

    .line 23
    sput-object v0, Ll9/b$b;->$ENTRIES:Lkotlin/enums/EnumEntries;

    .line 25
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 4
    iput-object p3, p0, Ll9/b$b;->value:Ljava/lang/String;

    .line 6
    return-void
.end method

.method private static final synthetic a()[Ll9/b$b;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Ll9/b$b;->IMAGE_DETECT_MODEL:Ll9/b$b;

    .line 3
    filled-new-array {v0}, [Ll9/b$b;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public static b()Lkotlin/enums/EnumEntries;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/enums/EnumEntries<",
            "Ll9/b$b;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Ll9/b$b;->$ENTRIES:Lkotlin/enums/EnumEntries;

    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Ll9/b$b;
    .locals 1

    .prologue
    .line 1
    const-class v0, Ll9/b$b;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ll9/b$b;

    .line 9
    return-object p0
.end method

.method public static values()[Ll9/b$b;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Ll9/b$b;->$VALUES:[Ll9/b$b;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Ll9/b$b;

    .line 9
    return-object v0
.end method


# virtual methods
.method public final c()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Ll9/b$b;->value:Ljava/lang/String;

    .line 3
    return-object v0
.end method
