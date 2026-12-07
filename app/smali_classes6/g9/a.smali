.class public final enum Lg9/a;
.super Ljava/lang/Enum;
.source "KidMainActivityScreen.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lg9/a$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lg9/a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0008\n\u0002\u0008\u000b\u0008\u0086\u0081\u0002\u0018\u0000 \t2\u0008\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008j\u0002\u0008\u000bj\u0002\u0008\u000c\u00a8\u0006\r"
    }
    d2 = {
        "Lg9/a;",
        "",
        "",
        "index",
        "<init>",
        "(Ljava/lang/String;II)V",
        "I",
        "c",
        "()I",
        "Companion",
        "a",
        "KidMainPage",
        "ChatRoomListPage",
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

.field private static final synthetic $VALUES:[Lg9/a;

.field public static final enum ChatRoomListPage:Lg9/a;

.field public static final Companion:Lg9/a$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final enum KidMainPage:Lg9/a;


# instance fields
.field private final index:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lg9/a;

    .line 3
    const-string v1, "KidMainPage"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lg9/a;-><init>(Ljava/lang/String;II)V

    .line 9
    sput-object v0, Lg9/a;->KidMainPage:Lg9/a;

    .line 11
    new-instance v0, Lg9/a;

    .line 13
    const-string v1, "ChatRoomListPage"

    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2, v2}, Lg9/a;-><init>(Ljava/lang/String;II)V

    .line 19
    sput-object v0, Lg9/a;->ChatRoomListPage:Lg9/a;

    .line 21
    invoke-static {}, Lg9/a;->a()[Lg9/a;

    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Lg9/a;->$VALUES:[Lg9/a;

    .line 27
    invoke-static {v0}, Lkotlin/enums/EnumEntriesKt;->c([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;

    .line 30
    move-result-object v0

    .line 31
    sput-object v0, Lg9/a;->$ENTRIES:Lkotlin/enums/EnumEntries;

    .line 33
    new-instance v0, Lg9/a$a;

    .line 35
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 38
    sput-object v0, Lg9/a;->Companion:Lg9/a$a;

    .line 40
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
    iput p3, p0, Lg9/a;->index:I

    .line 6
    return-void
.end method

.method private static final synthetic a()[Lg9/a;
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lg9/a;->KidMainPage:Lg9/a;

    .line 3
    sget-object v1, Lg9/a;->ChatRoomListPage:Lg9/a;

    .line 5
    filled-new-array {v0, v1}, [Lg9/a;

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
            "Lg9/a;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lg9/a;->$ENTRIES:Lkotlin/enums/EnumEntries;

    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lg9/a;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lg9/a;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lg9/a;

    .line 9
    return-object p0
.end method

.method public static values()[Lg9/a;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lg9/a;->$VALUES:[Lg9/a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lg9/a;

    .line 9
    return-object v0
.end method


# virtual methods
.method public final c()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lg9/a;->index:I

    .line 3
    return v0
.end method
