.class public final Landroidx/compose/material3/gk;
.super Ljava/lang/Object;
.source "ModalBottomSheet.android.kt"


# annotations
.annotation build Landroidx/compose/material3/af;
.end annotation

.annotation build Landroidx/compose/runtime/z2;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J-\u0010\n\u001a\u00020\t2\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0006H\u0007\u00a2\u0006\u0004\u0008\n\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\u000c\u001a\u0004\u0008\r\u0010\u000e\u00a8\u0006\u0010"
    }
    d2 = {
        "Landroidx/compose/material3/gk;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/ui/window/x;",
        "securePolicy",
        "",
        "isFocusable",
        "shouldDismissOnBackPress",
        "Landroidx/compose/material3/nl;",
        "b",
        "(Landroidx/compose/ui/window/x;ZZ)Landroidx/compose/material3/nl;",
        "Landroidx/compose/material3/nl;",
        "a",
        "()Landroidx/compose/material3/nl;",
        "properties",
        "material3"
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
.field public static final a:Landroidx/compose/material3/gk;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:Landroidx/compose/material3/nl;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final c:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/gk;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material3/gk;->a:Landroidx/compose/material3/gk;

    .line 8
    new-instance v0, Landroidx/compose/material3/nl;

    .line 10
    invoke-direct {v0}, Landroidx/compose/material3/nl;-><init>()V

    .line 13
    sput-object v0, Landroidx/compose/material3/gk;->b:Landroidx/compose/material3/nl;

    .line 15
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static synthetic c(Landroidx/compose/material3/gk;Landroidx/compose/ui/window/x;ZZILjava/lang/Object;)Landroidx/compose/material3/nl;
    .locals 1

    .prologue
    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 3
    if-eqz p5, :cond_0

    .line 5
    sget-object p1, Landroidx/compose/ui/window/x;->Inherit:Landroidx/compose/ui/window/x;

    .line 7
    :cond_0
    and-int/lit8 p5, p4, 0x2

    .line 9
    const/4 v0, 0x1

    .line 10
    if-eqz p5, :cond_1

    .line 12
    move p2, v0

    .line 13
    :cond_1
    and-int/lit8 p4, p4, 0x4

    .line 15
    if-eqz p4, :cond_2

    .line 17
    move p3, v0

    .line 18
    :cond_2
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/material3/gk;->b(Landroidx/compose/ui/window/x;ZZ)Landroidx/compose/material3/nl;

    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method


# virtual methods
.method public final a()Landroidx/compose/material3/nl;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material3/gk;->b:Landroidx/compose/material3/nl;

    .line 3
    return-object v0
.end method

.method public final b(Landroidx/compose/ui/window/x;ZZ)Landroidx/compose/material3/nl;
    .locals 6
    .param p1    # Landroidx/compose/ui/window/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->WARNING:Lkotlin/DeprecationLevel;
        message = "\'isFocusable\' param is no longer used. Use value without this parameter."
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "properties"
            imports = {}
        .end subannotation
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/nl;

    .line 3
    const/4 v4, 0x4

    .line 4
    const/4 v5, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    move-object v1, p1

    .line 7
    move v2, p3

    .line 8
    invoke-direct/range {v0 .. v5}, Landroidx/compose/material3/nl;-><init>(Landroidx/compose/ui/window/x;ZZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 11
    return-object v0
.end method
