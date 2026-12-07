.class public final enum Lh9/a$b;
.super Ljava/lang/Enum;
.source "ConfigPref.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lh9/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lh9/a$b$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lh9/a$b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0010\u0008\u0086\u0081\u0002\u0018\u0000 \u000e2\u0008\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u0019\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0008\u001a\u0004\u0008\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u000b\u001a\u0004\u0008\u000c\u0010\rj\u0002\u0008\u0010j\u0002\u0008\u0011j\u0002\u0008\u0012j\u0002\u0008\u0013\u00a8\u0006\u0014"
    }
    d2 = {
        "Lh9/a$b;",
        "",
        "",
        "value",
        "",
        "content",
        "<init>",
        "(Ljava/lang/String;IILjava/lang/String;)V",
        "I",
        "d",
        "()I",
        "Ljava/lang/String;",
        "b",
        "()Ljava/lang/String;",
        "Companion",
        "a",
        "TEST",
        "RELEASE",
        "DEFAULT",
        "PRE_RELEASE",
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

.field private static final synthetic $VALUES:[Lh9/a$b;

.field public static final Companion:Lh9/a$b$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final enum DEFAULT:Lh9/a$b;

.field public static final enum PRE_RELEASE:Lh9/a$b;

.field public static final enum RELEASE:Lh9/a$b;

.field public static final enum TEST:Lh9/a$b;


# instance fields
.field private final content:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final value:I


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .prologue
    .line 1
    new-instance v0, Lh9/a$b;

    .line 3
    const-string v1, "Test Url"

    .line 5
    const-string v2, "TEST"

    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x1

    .line 9
    invoke-direct {v0, v2, v3, v4, v1}, Lh9/a$b;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 12
    sput-object v0, Lh9/a$b;->TEST:Lh9/a$b;

    .line 14
    new-instance v0, Lh9/a$b;

    .line 16
    const-string v1, "Release Url"

    .line 18
    const-string v2, "RELEASE"

    .line 20
    const/4 v3, 0x2

    .line 21
    invoke-direct {v0, v2, v4, v3, v1}, Lh9/a$b;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 24
    sput-object v0, Lh9/a$b;->RELEASE:Lh9/a$b;

    .line 26
    new-instance v0, Lh9/a$b;

    .line 28
    const-string v1, "Default Url"

    .line 30
    const-string v2, "DEFAULT"

    .line 32
    const/4 v4, 0x3

    .line 33
    invoke-direct {v0, v2, v3, v4, v1}, Lh9/a$b;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 36
    sput-object v0, Lh9/a$b;->DEFAULT:Lh9/a$b;

    .line 38
    new-instance v0, Lh9/a$b;

    .line 40
    const/4 v1, 0x4

    .line 41
    const-string v2, "Pre-Release Url"

    .line 43
    const-string v3, "PRE_RELEASE"

    .line 45
    invoke-direct {v0, v3, v4, v1, v2}, Lh9/a$b;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 48
    sput-object v0, Lh9/a$b;->PRE_RELEASE:Lh9/a$b;

    .line 50
    invoke-static {}, Lh9/a$b;->a()[Lh9/a$b;

    .line 53
    move-result-object v0

    .line 54
    sput-object v0, Lh9/a$b;->$VALUES:[Lh9/a$b;

    .line 56
    invoke-static {v0}, Lkotlin/enums/EnumEntriesKt;->c([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;

    .line 59
    move-result-object v0

    .line 60
    sput-object v0, Lh9/a$b;->$ENTRIES:Lkotlin/enums/EnumEntries;

    .line 62
    new-instance v0, Lh9/a$b$a;

    .line 64
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 67
    sput-object v0, Lh9/a$b;->Companion:Lh9/a$b$a;

    .line 69
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;IILjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 4
    iput p3, p0, Lh9/a$b;->value:I

    .line 6
    iput-object p4, p0, Lh9/a$b;->content:Ljava/lang/String;

    .line 8
    return-void
.end method

.method private static final synthetic a()[Lh9/a$b;
    .locals 4

    .prologue
    .line 1
    sget-object v0, Lh9/a$b;->TEST:Lh9/a$b;

    .line 3
    sget-object v1, Lh9/a$b;->RELEASE:Lh9/a$b;

    .line 5
    sget-object v2, Lh9/a$b;->DEFAULT:Lh9/a$b;

    .line 7
    sget-object v3, Lh9/a$b;->PRE_RELEASE:Lh9/a$b;

    .line 9
    filled-new-array {v0, v1, v2, v3}, [Lh9/a$b;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public static c()Lkotlin/enums/EnumEntries;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/enums/EnumEntries<",
            "Lh9/a$b;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lh9/a$b;->$ENTRIES:Lkotlin/enums/EnumEntries;

    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lh9/a$b;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lh9/a$b;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lh9/a$b;

    .line 9
    return-object p0
.end method

.method public static values()[Lh9/a$b;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lh9/a$b;->$VALUES:[Lh9/a$b;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lh9/a$b;

    .line 9
    return-object v0
.end method


# virtual methods
.method public final b()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lh9/a$b;->content:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final d()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lh9/a$b;->value:I

    .line 3
    return v0
.end method
