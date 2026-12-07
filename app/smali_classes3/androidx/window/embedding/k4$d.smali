.class public final Landroidx/window/embedding/k4$d;
.super Ljava/lang/Object;
.source "SplitRule.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/window/embedding/k4;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/window/embedding/k4$d$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\r\u0018\u0000 \u00102\u00020\u0001:\u0001\u000cB\u0019\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\u0008\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\u000f\u001a\u0004\u0008\u000e\u0010\u000b\u00a8\u0006\u0011"
    }
    d2 = {
        "Landroidx/window/embedding/k4$d;",
        "",
        "",
        "description",
        "",
        "value",
        "<init>",
        "(Ljava/lang/String;I)V",
        "toString",
        "()Ljava/lang/String;",
        "hashCode",
        "()I",
        "a",
        "Ljava/lang/String;",
        "b",
        "I",
        "c",
        "window_release"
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
.field public static final c:Landroidx/window/embedding/k4$d$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final d:Landroidx/window/embedding/k4$d;
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final e:Landroidx/window/embedding/k4$d;
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final f:Landroidx/window/embedding/k4$d;
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/k4$d$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/window/embedding/k4$d;->c:Landroidx/window/embedding/k4$d$a;

    .line 8
    new-instance v0, Landroidx/window/embedding/k4$d;

    .line 10
    const-string v1, "NEVER"

    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-direct {v0, v1, v2}, Landroidx/window/embedding/k4$d;-><init>(Ljava/lang/String;I)V

    .line 16
    sput-object v0, Landroidx/window/embedding/k4$d;->d:Landroidx/window/embedding/k4$d;

    .line 18
    new-instance v0, Landroidx/window/embedding/k4$d;

    .line 20
    const-string v1, "ALWAYS"

    .line 22
    const/4 v2, 0x1

    .line 23
    invoke-direct {v0, v1, v2}, Landroidx/window/embedding/k4$d;-><init>(Ljava/lang/String;I)V

    .line 26
    sput-object v0, Landroidx/window/embedding/k4$d;->e:Landroidx/window/embedding/k4$d;

    .line 28
    new-instance v0, Landroidx/window/embedding/k4$d;

    .line 30
    const-string v1, "ADJACENT"

    .line 32
    const/4 v2, 0x2

    .line 33
    invoke-direct {v0, v1, v2}, Landroidx/window/embedding/k4$d;-><init>(Ljava/lang/String;I)V

    .line 36
    sput-object v0, Landroidx/window/embedding/k4$d;->f:Landroidx/window/embedding/k4$d;

    .line 38
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/window/embedding/k4$d;->a:Ljava/lang/String;

    .line 6
    iput p2, p0, Landroidx/window/embedding/k4$d;->b:I

    .line 8
    return-void
.end method

.method public static final a(I)Landroidx/window/embedding/k4$d;
    .locals 1
    .param p0    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
            to = 0x2L
        .end annotation
    .end param
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/window/embedding/k4$d;->c:Landroidx/window/embedding/k4$d$a;

    .line 3
    invoke-virtual {v0, p0}, Landroidx/window/embedding/k4$d$a;->a(I)Landroidx/window/embedding/k4$d;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method


# virtual methods
.method public final b()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/window/embedding/k4$d;->b:I

    .line 3
    return v0
.end method

.method public hashCode()I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/embedding/k4$d;->a:Ljava/lang/String;

    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 9
    iget v1, p0, Landroidx/window/embedding/k4$d;->b:I

    .line 11
    add-int/2addr v0, v1

    .line 12
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/embedding/k4$d;->a:Ljava/lang/String;

    .line 3
    return-object v0
.end method
