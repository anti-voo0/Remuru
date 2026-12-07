.class public final Landroidx/camera/core/h1$d;
.super Ljava/lang/Object;
.source "ImageAnalysis.java"

# interfaces
.implements Landroidx/camera/core/impl/x0;


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/camera/core/h1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/camera/core/impl/x0<",
        "Landroidx/camera/core/impl/p1;",
        ">;"
    }
.end annotation


# static fields
.field private static final a:Landroid/util/Size;

.field private static final b:I = 0x1

.field private static final c:I

.field private static final d:Landroidx/camera/core/m0;

.field private static final e:Landroidx/camera/core/resolutionselector/c;

.field private static final f:Landroidx/camera/core/impl/p1;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .prologue
    .line 1
    new-instance v0, Landroid/util/Size;

    .line 3
    const/16 v1, 0x280

    .line 5
    const/16 v2, 0x1e0

    .line 7
    invoke-direct {v0, v1, v2}, Landroid/util/Size;-><init>(II)V

    .line 10
    sput-object v0, Landroidx/camera/core/h1$d;->a:Landroid/util/Size;

    .line 12
    sget-object v1, Landroidx/camera/core/m0;->n:Landroidx/camera/core/m0;

    .line 14
    sput-object v1, Landroidx/camera/core/h1$d;->d:Landroidx/camera/core/m0;

    .line 16
    new-instance v2, Landroidx/camera/core/resolutionselector/c$b;

    .line 18
    invoke-direct {v2}, Landroidx/camera/core/resolutionselector/c$b;-><init>()V

    .line 21
    sget-object v3, Landroidx/camera/core/resolutionselector/a;->e:Landroidx/camera/core/resolutionselector/a;

    .line 23
    invoke-virtual {v2, v3}, Landroidx/camera/core/resolutionselector/c$b;->d(Landroidx/camera/core/resolutionselector/a;)Landroidx/camera/core/resolutionselector/c$b;

    .line 26
    new-instance v3, Landroidx/camera/core/resolutionselector/d;

    .line 28
    sget-object v4, Landroidx/camera/core/internal/utils/c;->c:Landroid/util/Size;

    .line 30
    const/4 v5, 0x1

    .line 31
    invoke-direct {v3, v4, v5}, Landroidx/camera/core/resolutionselector/d;-><init>(Landroid/util/Size;I)V

    .line 34
    invoke-virtual {v2, v3}, Landroidx/camera/core/resolutionselector/c$b;->f(Landroidx/camera/core/resolutionselector/d;)Landroidx/camera/core/resolutionselector/c$b;

    .line 37
    invoke-virtual {v2}, Landroidx/camera/core/resolutionselector/c$b;->a()Landroidx/camera/core/resolutionselector/c;

    .line 40
    move-result-object v2

    .line 41
    sput-object v2, Landroidx/camera/core/h1$d;->e:Landroidx/camera/core/resolutionselector/c;

    .line 43
    new-instance v3, Landroidx/camera/core/h1$c;

    .line 45
    invoke-direct {v3}, Landroidx/camera/core/h1$c;-><init>()V

    .line 48
    invoke-virtual {v3, v0}, Landroidx/camera/core/h1$c;->H(Landroid/util/Size;)Landroidx/camera/core/h1$c;

    .line 51
    invoke-virtual {v3, v5}, Landroidx/camera/core/h1$c;->V(I)Landroidx/camera/core/h1$c;

    .line 54
    const/4 v0, 0x0

    .line 55
    invoke-virtual {v3, v0}, Landroidx/camera/core/h1$c;->W(I)Landroidx/camera/core/h1$c;

    .line 58
    invoke-virtual {v3, v2}, Landroidx/camera/core/h1$c;->S(Landroidx/camera/core/resolutionselector/c;)Landroidx/camera/core/h1$c;

    .line 61
    invoke-virtual {v3, v1}, Landroidx/camera/core/h1$c;->J(Landroidx/camera/core/m0;)Landroidx/camera/core/h1$c;

    .line 64
    invoke-virtual {v3}, Landroidx/camera/core/h1$c;->A()Landroidx/camera/core/impl/p1;

    .line 67
    move-result-object v0

    .line 68
    sput-object v0, Landroidx/camera/core/h1$d;->f:Landroidx/camera/core/impl/p1;

    .line 70
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public a()Landroidx/camera/core/impl/p1;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/camera/core/h1$d;->f:Landroidx/camera/core/impl/p1;

    .line 3
    return-object v0
.end method

.method public getConfig()Landroidx/camera/core/impl/w0;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/camera/core/h1$d;->f:Landroidx/camera/core/impl/p1;

    .line 3
    return-object v0
.end method
