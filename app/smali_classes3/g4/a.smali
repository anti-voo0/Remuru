.class public final Lg4/a;
.super Ljava/lang/Object;
.source "WindowHeightSizeClass.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lg4/a$a;
    }
.end annotation

.annotation runtime Lkotlin/Deprecated;
    message = "WindowHeightSizeClass will not be developed further, use WindowSizeClass instead."
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0008\u0008\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u000fB\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001a\u0010\u000b\u001a\u00020\n2\u0008\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u000f\u0010\r\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u0012"
    }
    d2 = {
        "Lg4/a;",
        "",
        "",
        "rawValue",
        "<init>",
        "(I)V",
        "",
        "toString",
        "()Ljava/lang/String;",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "hashCode",
        "()I",
        "a",
        "I",
        "b",
        "window-core"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final b:Lg4/a$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final c:Lg4/a;
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final d:Lg4/a;
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final e:Lg4/a;
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lg4/a$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Lg4/a;->b:Lg4/a$a;

    .line 8
    new-instance v0, Lg4/a;

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-direct {v0, v1}, Lg4/a;-><init>(I)V

    .line 14
    sput-object v0, Lg4/a;->c:Lg4/a;

    .line 16
    new-instance v0, Lg4/a;

    .line 18
    const/4 v1, 0x1

    .line 19
    invoke-direct {v0, v1}, Lg4/a;-><init>(I)V

    .line 22
    sput-object v0, Lg4/a;->d:Lg4/a;

    .line 24
    new-instance v0, Lg4/a;

    .line 26
    const/4 v1, 0x2

    .line 27
    invoke-direct {v0, v1}, Lg4/a;-><init>(I)V

    .line 30
    sput-object v0, Lg4/a;->e:Lg4/a;

    .line 32
    return-void
.end method

.method private constructor <init>(I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Lg4/a;->a:I

    .line 6
    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 4
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    if-nez p1, :cond_1

    .line 8
    return v1

    .line 9
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    move-result-object v2

    .line 13
    const-class v3, Lg4/a;

    .line 15
    if-eq v3, v2, :cond_2

    .line 17
    return v1

    .line 18
    :cond_2
    check-cast p1, Lg4/a;

    .line 20
    iget v2, p0, Lg4/a;->a:I

    .line 22
    iget p1, p1, Lg4/a;->a:I

    .line 24
    if-ne v2, p1, :cond_3

    .line 26
    return v0

    .line 27
    :cond_3
    return v1
.end method

.method public hashCode()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lg4/a;->a:I

    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lg4/a;->c:Lg4/a;

    .line 3
    invoke-virtual {p0, v0}, Lg4/a;->equals(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    const-string v0, "COMPACT"

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    sget-object v0, Lg4/a;->d:Lg4/a;

    .line 14
    invoke-virtual {p0, v0}, Lg4/a;->equals(Ljava/lang/Object;)Z

    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 20
    const-string v0, "MEDIUM"

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    sget-object v0, Lg4/a;->e:Lg4/a;

    .line 25
    invoke-virtual {p0, v0}, Lg4/a;->equals(Ljava/lang/Object;)Z

    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_2

    .line 31
    const-string v0, "EXPANDED"

    .line 33
    goto :goto_0

    .line 34
    :cond_2
    const-string v0, "UNKNOWN"

    .line 36
    :goto_0
    const-string v1, "WindowHeightSizeClass: "

    .line 38
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 41
    move-result-object v0

    .line 42
    return-object v0
.end method
