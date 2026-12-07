.class public final Landroidx/compose/foundation/style/a;
.super Landroidx/compose/foundation/style/d0;
.source "StyleState.kt"

# interfaces
.implements Landroidx/compose/foundation/style/f;


# annotations
.annotation build Landroidx/compose/foundation/style/c;
.end annotation

.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/compose/foundation/style/d0<",
        "Ljava/lang/Boolean;",
        ">;",
        "Landroidx/compose/foundation/style/f;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nStyleState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StyleState.kt\nandroidx/compose/foundation/style/BooleanPredefinedKey\n+ 2 StyleState.kt\nandroidx/compose/foundation/style/StyleStateKt\n*L\n1#1,685:1\n182#2:686\n*S KotlinDebug\n*F\n+ 1 StyleState.kt\nandroidx/compose/foundation/style/BooleanPredefinedKey\n*L\n194#1:686\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0007\u0008\u0001\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0010\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0010\u00a2\u0006\u0004\u0008\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\u0012\u001a\u0004\u0008\u0013\u0010\u0014\u00a8\u0006\u0015"
    }
    d2 = {
        "Landroidx/compose/foundation/style/a;",
        "Landroidx/compose/foundation/style/d0;",
        "",
        "Landroidx/compose/foundation/style/f;",
        "",
        "mask",
        "defaultValue",
        "<init>",
        "(IZ)V",
        "Landroidx/compose/foundation/style/e;",
        "state",
        "m",
        "(Landroidx/compose/foundation/style/e;)Ljava/lang/Boolean;",
        "value",
        "",
        "n",
        "(ZLandroidx/compose/foundation/style/e;)V",
        "i",
        "I",
        "l",
        "()I",
        "foundation"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nStyleState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StyleState.kt\nandroidx/compose/foundation/style/BooleanPredefinedKey\n+ 2 StyleState.kt\nandroidx/compose/foundation/style/StyleStateKt\n*L\n1#1,685:1\n182#2:686\n*S KotlinDebug\n*F\n+ 1 StyleState.kt\nandroidx/compose/foundation/style/BooleanPredefinedKey\n*L\n194#1:686\n*E\n"
    }
.end annotation


# static fields
.field public static final j:I = 0x8


# instance fields
.field private final i:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(IZ)V
    .locals 0

    .prologue
    .line 2
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p2

    .line 3
    invoke-direct {p0, p2}, Landroidx/compose/foundation/style/d0;-><init>(Ljava/lang/Object;)V

    .line 4
    iput p1, p0, Landroidx/compose/foundation/style/a;->i:I

    return-void
.end method

.method public synthetic constructor <init>(IZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    .line 1
    :cond_0
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/style/a;-><init>(IZ)V

    return-void
.end method


# virtual methods
.method public bridge synthetic g(Landroidx/compose/foundation/style/e;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/style/a;->m(Landroidx/compose/foundation/style/e;)Ljava/lang/Boolean;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic k(Ljava/lang/Object;Landroidx/compose/foundation/style/e;)V
    .locals 0

    .prologue
    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 6
    move-result p1

    .line 7
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/style/a;->n(ZLandroidx/compose/foundation/style/e;)V

    .line 10
    return-void
.end method

.method public final l()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/style/a;->i:I

    .line 3
    return v0
.end method

.method public m(Landroidx/compose/foundation/style/e;)Ljava/lang/Boolean;
    .locals 1
    .param p1    # Landroidx/compose/foundation/style/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/foundation/style/e;->m()I

    .line 4
    move-result p1

    .line 5
    iget v0, p0, Landroidx/compose/foundation/style/a;->i:I

    .line 7
    and-int/2addr p1, v0

    .line 8
    if-eqz p1, :cond_0

    .line 10
    const/4 p1, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    :goto_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public n(ZLandroidx/compose/foundation/style/e;)V
    .locals 3
    .param p2    # Landroidx/compose/foundation/style/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/style/a;->i:I

    .line 3
    invoke-virtual {p2}, Landroidx/compose/foundation/style/e;->m()I

    .line 6
    move-result v1

    .line 7
    not-int v2, v1

    .line 8
    and-int/2addr v0, v2

    .line 9
    if-eqz p1, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v1, 0x0

    .line 13
    :goto_0
    or-int p1, v0, v1

    .line 15
    invoke-virtual {p2, p1}, Landroidx/compose/foundation/style/e;->v(I)V

    .line 18
    return-void
.end method
