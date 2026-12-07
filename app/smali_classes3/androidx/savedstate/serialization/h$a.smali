.class public final Landroidx/savedstate/serialization/h$a;
.super Ljava/lang/Object;
.source "SavedStateConfiguration.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/savedstate/serialization/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000b\n\u0002\u0008\t\n\u0002\u0010\u0008\n\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0011\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0000\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\"\u0010\u000e\u001a\u00020\u00088\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0006\u0010\t\u001a\u0004\u0008\n\u0010\u000b\"\u0004\u0008\u000c\u0010\rR(\u0010\u0018\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0004\u0008\u0010\u0010\u0011\u0012\u0004\u0008\u0016\u0010\u0017\u001a\u0004\u0008\u0012\u0010\u0013\"\u0004\u0008\u0014\u0010\u0015R(\u0010\u001f\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0004\u0008\u001a\u0010\u001b\u0012\u0004\u0008\u001a\u0010\u0017\u001a\u0004\u0008\u0010\u0010\u001c\"\u0004\u0008\u001d\u0010\u001e\u00a8\u0006 "
    }
    d2 = {
        "Landroidx/savedstate/serialization/h$a;",
        "",
        "Landroidx/savedstate/serialization/h;",
        "configuration",
        "<init>",
        "(Landroidx/savedstate/serialization/h;)V",
        "a",
        "()Landroidx/savedstate/serialization/h;",
        "Lkotlinx/serialization/modules/f;",
        "Lkotlinx/serialization/modules/f;",
        "f",
        "()Lkotlinx/serialization/modules/f;",
        "i",
        "(Lkotlinx/serialization/modules/f;)V",
        "serializersModule",
        "",
        "b",
        "Z",
        "d",
        "()Z",
        "h",
        "(Z)V",
        "e",
        "()V",
        "encodeDefaults",
        "",
        "c",
        "I",
        "()I",
        "g",
        "(I)V",
        "classDiscriminatorMode",
        "savedstate_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private a:Lkotlinx/serialization/modules/f;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Z

.field private c:I


# direct methods
.method public constructor <init>(Landroidx/savedstate/serialization/h;)V
    .locals 1
    .param p1    # Landroidx/savedstate/serialization/h;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "configuration"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    invoke-virtual {p1}, Landroidx/savedstate/serialization/h;->c()Lkotlinx/serialization/modules/f;

    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Landroidx/savedstate/serialization/h$a;->a:Lkotlinx/serialization/modules/f;

    .line 15
    invoke-virtual {p1}, Landroidx/savedstate/serialization/h;->b()Z

    .line 18
    move-result v0

    .line 19
    iput-boolean v0, p0, Landroidx/savedstate/serialization/h$a;->b:Z

    .line 21
    invoke-virtual {p1}, Landroidx/savedstate/serialization/h;->a()I

    .line 24
    move-result p1

    .line 25
    iput p1, p0, Landroidx/savedstate/serialization/h$a;->c:I

    .line 27
    return-void
.end method

.method public static synthetic c()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic e()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method


# virtual methods
.method public final a()Landroidx/savedstate/serialization/h;
    .locals 5
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/savedstate/serialization/h;

    .line 3
    invoke-static {}, Landroidx/savedstate/serialization/i;->d()Lkotlinx/serialization/modules/f;

    .line 6
    move-result-object v1

    .line 7
    iget-object v2, p0, Landroidx/savedstate/serialization/h$a;->a:Lkotlinx/serialization/modules/f;

    .line 9
    invoke-static {v1, v2}, Lkotlinx/serialization/modules/k;->c(Lkotlinx/serialization/modules/f;Lkotlinx/serialization/modules/f;)Lkotlinx/serialization/modules/f;

    .line 12
    move-result-object v1

    .line 13
    iget v2, p0, Landroidx/savedstate/serialization/h$a;->c:I

    .line 15
    iget-boolean v3, p0, Landroidx/savedstate/serialization/h$a;->b:Z

    .line 17
    const/4 v4, 0x0

    .line 18
    invoke-direct {v0, v1, v2, v3, v4}, Landroidx/savedstate/serialization/h;-><init>(Lkotlinx/serialization/modules/f;IZLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 21
    return-object v0
.end method

.method public final b()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/savedstate/serialization/h$a;->c:I

    .line 3
    return v0
.end method

.method public final d()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/savedstate/serialization/h$a;->b:Z

    .line 3
    return v0
.end method

.method public final f()Lkotlinx/serialization/modules/f;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/h$a;->a:Lkotlinx/serialization/modules/f;

    .line 3
    return-object v0
.end method

.method public final g(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/savedstate/serialization/h$a;->c:I

    .line 3
    return-void
.end method

.method public final h(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/savedstate/serialization/h$a;->b:Z

    .line 3
    return-void
.end method

.method public final i(Lkotlinx/serialization/modules/f;)V
    .locals 1
    .param p1    # Lkotlinx/serialization/modules/f;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "<set-?>"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, Landroidx/savedstate/serialization/h$a;->a:Lkotlinx/serialization/modules/f;

    .line 8
    return-void
.end method
