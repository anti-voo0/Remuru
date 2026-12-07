.class public final enum Lkotlinx/serialization/f$a;
.super Ljava/lang/Enum;
.source "Annotations.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lkotlinx/serialization/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lkotlinx/serialization/f$a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0008\u0005\u0008\u0087\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003j\u0002\u0008\u0004j\u0002\u0008\u0005\u00a8\u0006\u0006"
    }
    d2 = {
        "Lkotlinx/serialization/f$a;",
        "",
        "<init>",
        "(Ljava/lang/String;I)V",
        "ALWAYS",
        "NEVER",
        "kotlinx-serialization-core"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lkotlinx/serialization/g;
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lkotlin/enums/EnumEntries;

.field private static final synthetic $VALUES:[Lkotlinx/serialization/f$a;

.field public static final enum ALWAYS:Lkotlinx/serialization/f$a;

.field public static final enum NEVER:Lkotlinx/serialization/f$a;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lkotlinx/serialization/f$a;

    .line 3
    const-string v1, "ALWAYS"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Lkotlinx/serialization/f$a;->ALWAYS:Lkotlinx/serialization/f$a;

    .line 11
    new-instance v0, Lkotlinx/serialization/f$a;

    .line 13
    const-string v1, "NEVER"

    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 19
    sput-object v0, Lkotlinx/serialization/f$a;->NEVER:Lkotlinx/serialization/f$a;

    .line 21
    invoke-static {}, Lkotlinx/serialization/f$a;->a()[Lkotlinx/serialization/f$a;

    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Lkotlinx/serialization/f$a;->$VALUES:[Lkotlinx/serialization/f$a;

    .line 27
    invoke-static {v0}, Lkotlin/enums/EnumEntriesKt;->c([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;

    .line 30
    move-result-object v0

    .line 31
    sput-object v0, Lkotlinx/serialization/f$a;->$ENTRIES:Lkotlin/enums/EnumEntries;

    .line 33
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

.method private static final synthetic a()[Lkotlinx/serialization/f$a;
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lkotlinx/serialization/f$a;->ALWAYS:Lkotlinx/serialization/f$a;

    .line 3
    sget-object v1, Lkotlinx/serialization/f$a;->NEVER:Lkotlinx/serialization/f$a;

    .line 5
    filled-new-array {v0, v1}, [Lkotlinx/serialization/f$a;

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
            "Lkotlinx/serialization/f$a;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lkotlinx/serialization/f$a;->$ENTRIES:Lkotlin/enums/EnumEntries;

    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lkotlinx/serialization/f$a;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lkotlinx/serialization/f$a;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lkotlinx/serialization/f$a;

    .line 9
    return-object p0
.end method

.method public static values()[Lkotlinx/serialization/f$a;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lkotlinx/serialization/f$a;->$VALUES:[Lkotlinx/serialization/f$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lkotlinx/serialization/f$a;

    .line 9
    return-object v0
.end method
