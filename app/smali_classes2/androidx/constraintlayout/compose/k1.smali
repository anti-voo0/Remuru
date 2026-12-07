.class public final Landroidx/constraintlayout/compose/k1;
.super Landroidx/constraintlayout/compose/e;
.source "TransitionScope.kt"


# annotations
.annotation runtime Landroidx/compose/foundation/layout/f7;
.end annotation

.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation build Landroidx/constraintlayout/compose/s0;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0014\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0007\u0018\u00002\u00020\u0001B\t\u0008\u0000\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R+\u0010\u000c\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\u0006\u0010\u0007\u001a\u0004\u0008\u0008\u0010\t\"\u0004\u0008\n\u0010\u000bR+\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\r\u0010\u0007\u001a\u0004\u0008\u000e\u0010\t\"\u0004\u0008\u000f\u0010\u000bR+\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\u0011\u0010\u0007\u001a\u0004\u0008\u0012\u0010\t\"\u0004\u0008\u0013\u0010\u000bR+\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\u0015\u0010\u0007\u001a\u0004\u0008\u0016\u0010\t\"\u0004\u0008\u0017\u0010\u000bR/\u0010\u001f\u001a\u0004\u0018\u00010\u00192\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u00198F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\u001a\u0010\u0007\u001a\u0004\u0008\u001b\u0010\u001c\"\u0004\u0008\u001d\u0010\u001e\u00a8\u0006 "
    }
    d2 = {
        "Landroidx/constraintlayout/compose/k1;",
        "Landroidx/constraintlayout/compose/e;",
        "<init>",
        "()V",
        "",
        "<set-?>",
        "d",
        "Lkotlin/properties/ObservableProperty;",
        "l",
        "()F",
        "q",
        "(F)V",
        "percentX",
        "e",
        "m",
        "r",
        "percentY",
        "f",
        "k",
        "p",
        "percentWidth",
        "g",
        "j",
        "o",
        "percentHeight",
        "Landroidx/constraintlayout/compose/g0;",
        "h",
        "i",
        "()Landroidx/constraintlayout/compose/g0;",
        "n",
        "(Landroidx/constraintlayout/compose/g0;)V",
        "curveFit",
        "constraintlayout-compose_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field static final synthetic i:[Lkotlin/reflect/KProperty;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lkotlin/reflect/KProperty<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public static final j:I


# instance fields
.field private final d:Lkotlin/properties/ObservableProperty;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Lkotlin/properties/ObservableProperty;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Lkotlin/properties/ObservableProperty;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final g:Lkotlin/properties/ObservableProperty;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final h:Lkotlin/properties/ObservableProperty;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .prologue
    .line 1
    const-class v0, Landroidx/constraintlayout/compose/k1;

    .line 3
    const-string v1, "percentX"

    .line 5
    const-string v2, "getPercentX()F"

    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-static {v0, v1, v2, v3}, Landroidx/constraintlayout/compose/f;->a(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)Lkotlin/reflect/KMutableProperty1;

    .line 11
    move-result-object v1

    .line 12
    const-string v2, "percentY"

    .line 14
    const-string v4, "getPercentY()F"

    .line 16
    invoke-static {v0, v2, v4, v3}, Landroidx/constraintlayout/compose/f;->a(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)Lkotlin/reflect/KMutableProperty1;

    .line 19
    move-result-object v2

    .line 20
    const-string v4, "percentWidth"

    .line 22
    const-string v5, "getPercentWidth()F"

    .line 24
    invoke-static {v0, v4, v5, v3}, Landroidx/constraintlayout/compose/f;->a(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)Lkotlin/reflect/KMutableProperty1;

    .line 27
    move-result-object v4

    .line 28
    const-string v5, "percentHeight"

    .line 30
    const-string v6, "getPercentHeight()F"

    .line 32
    invoke-static {v0, v5, v6, v3}, Landroidx/constraintlayout/compose/f;->a(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)Lkotlin/reflect/KMutableProperty1;

    .line 35
    move-result-object v5

    .line 36
    const-string v6, "curveFit"

    .line 38
    const-string v7, "getCurveFit()Landroidx/constraintlayout/compose/CurveFit;"

    .line 40
    invoke-static {v0, v6, v7, v3}, Landroidx/constraintlayout/compose/f;->a(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)Lkotlin/reflect/KMutableProperty1;

    .line 43
    move-result-object v0

    .line 44
    const/4 v6, 0x5

    .line 45
    new-array v6, v6, [Lkotlin/reflect/KProperty;

    .line 47
    aput-object v1, v6, v3

    .line 49
    const/4 v1, 0x1

    .line 50
    aput-object v2, v6, v1

    .line 52
    const/4 v1, 0x2

    .line 53
    aput-object v4, v6, v1

    .line 55
    const/4 v1, 0x3

    .line 56
    aput-object v5, v6, v1

    .line 58
    const/4 v1, 0x4

    .line 59
    aput-object v0, v6, v1

    .line 61
    sput-object v6, Landroidx/constraintlayout/compose/k1;->i:[Lkotlin/reflect/KProperty;

    .line 63
    const/16 v0, 0x8

    .line 65
    sput v0, Landroidx/constraintlayout/compose/k1;->j:I

    .line 67
    return-void
.end method

.method public constructor <init>()V
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Landroidx/constraintlayout/compose/e;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    const/high16 v1, 0x3f800000    # 1.0f

    .line 7
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 10
    move-result-object v1

    .line 11
    const/4 v2, 0x2

    .line 12
    invoke-static {p0, v1, v0, v2, v0}, Landroidx/constraintlayout/compose/e;->e(Landroidx/constraintlayout/compose/e;Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Lkotlin/properties/ObservableProperty;

    .line 15
    move-result-object v3

    .line 16
    iput-object v3, p0, Landroidx/constraintlayout/compose/k1;->d:Lkotlin/properties/ObservableProperty;

    .line 18
    invoke-static {p0, v1, v0, v2, v0}, Landroidx/constraintlayout/compose/e;->e(Landroidx/constraintlayout/compose/e;Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Lkotlin/properties/ObservableProperty;

    .line 21
    move-result-object v3

    .line 22
    iput-object v3, p0, Landroidx/constraintlayout/compose/k1;->e:Lkotlin/properties/ObservableProperty;

    .line 24
    invoke-static {p0, v1, v0, v2, v0}, Landroidx/constraintlayout/compose/e;->e(Landroidx/constraintlayout/compose/e;Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Lkotlin/properties/ObservableProperty;

    .line 27
    move-result-object v1

    .line 28
    iput-object v1, p0, Landroidx/constraintlayout/compose/k1;->f:Lkotlin/properties/ObservableProperty;

    .line 30
    const/4 v1, 0x0

    .line 31
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 34
    move-result-object v1

    .line 35
    invoke-static {p0, v1, v0, v2, v0}, Landroidx/constraintlayout/compose/e;->e(Landroidx/constraintlayout/compose/e;Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Lkotlin/properties/ObservableProperty;

    .line 38
    move-result-object v1

    .line 39
    iput-object v1, p0, Landroidx/constraintlayout/compose/k1;->g:Lkotlin/properties/ObservableProperty;

    .line 41
    invoke-static {p0, v0, v0, v2, v0}, Landroidx/constraintlayout/compose/e;->c(Landroidx/constraintlayout/compose/e;Landroidx/constraintlayout/compose/n2;Ljava/lang/String;ILjava/lang/Object;)Lkotlin/properties/ObservableProperty;

    .line 44
    move-result-object v0

    .line 45
    iput-object v0, p0, Landroidx/constraintlayout/compose/k1;->h:Lkotlin/properties/ObservableProperty;

    .line 47
    return-void
.end method


# virtual methods
.method public final i()Landroidx/constraintlayout/compose/g0;
    .locals 3
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/k1;->h:Lkotlin/properties/ObservableProperty;

    .line 3
    sget-object v1, Landroidx/constraintlayout/compose/k1;->i:[Lkotlin/reflect/KProperty;

    .line 5
    const/4 v2, 0x4

    .line 6
    aget-object v1, v1, v2

    .line 8
    invoke-virtual {v0, p0, v1}, Lkotlin/properties/ObservableProperty;->a(Ljava/lang/Object;Lkotlin/reflect/KProperty;)Ljava/lang/Object;

    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Landroidx/constraintlayout/compose/g0;

    .line 14
    return-object v0
.end method

.method public final j()F
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/k1;->g:Lkotlin/properties/ObservableProperty;

    .line 3
    sget-object v1, Landroidx/constraintlayout/compose/k1;->i:[Lkotlin/reflect/KProperty;

    .line 5
    const/4 v2, 0x3

    .line 6
    aget-object v1, v1, v2

    .line 8
    invoke-virtual {v0, p0, v1}, Lkotlin/properties/ObservableProperty;->a(Ljava/lang/Object;Lkotlin/reflect/KProperty;)Ljava/lang/Object;

    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ljava/lang/Number;

    .line 14
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 17
    move-result v0

    .line 18
    return v0
.end method

.method public final k()F
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/k1;->f:Lkotlin/properties/ObservableProperty;

    .line 3
    sget-object v1, Landroidx/constraintlayout/compose/k1;->i:[Lkotlin/reflect/KProperty;

    .line 5
    const/4 v2, 0x2

    .line 6
    aget-object v1, v1, v2

    .line 8
    invoke-virtual {v0, p0, v1}, Lkotlin/properties/ObservableProperty;->a(Ljava/lang/Object;Lkotlin/reflect/KProperty;)Ljava/lang/Object;

    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ljava/lang/Number;

    .line 14
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 17
    move-result v0

    .line 18
    return v0
.end method

.method public final l()F
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/k1;->d:Lkotlin/properties/ObservableProperty;

    .line 3
    sget-object v1, Landroidx/constraintlayout/compose/k1;->i:[Lkotlin/reflect/KProperty;

    .line 5
    const/4 v2, 0x0

    .line 6
    aget-object v1, v1, v2

    .line 8
    invoke-virtual {v0, p0, v1}, Lkotlin/properties/ObservableProperty;->a(Ljava/lang/Object;Lkotlin/reflect/KProperty;)Ljava/lang/Object;

    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ljava/lang/Number;

    .line 14
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 17
    move-result v0

    .line 18
    return v0
.end method

.method public final m()F
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/k1;->e:Lkotlin/properties/ObservableProperty;

    .line 3
    sget-object v1, Landroidx/constraintlayout/compose/k1;->i:[Lkotlin/reflect/KProperty;

    .line 5
    const/4 v2, 0x1

    .line 6
    aget-object v1, v1, v2

    .line 8
    invoke-virtual {v0, p0, v1}, Lkotlin/properties/ObservableProperty;->a(Ljava/lang/Object;Lkotlin/reflect/KProperty;)Ljava/lang/Object;

    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ljava/lang/Number;

    .line 14
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 17
    move-result v0

    .line 18
    return v0
.end method

.method public final n(Landroidx/constraintlayout/compose/g0;)V
    .locals 3
    .param p1    # Landroidx/constraintlayout/compose/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/k1;->h:Lkotlin/properties/ObservableProperty;

    .line 3
    sget-object v1, Landroidx/constraintlayout/compose/k1;->i:[Lkotlin/reflect/KProperty;

    .line 5
    const/4 v2, 0x4

    .line 6
    aget-object v1, v1, v2

    .line 8
    invoke-virtual {v0, p0, v1, p1}, Lkotlin/properties/ObservableProperty;->b(Ljava/lang/Object;Lkotlin/reflect/KProperty;Ljava/lang/Object;)V

    .line 11
    return-void
.end method

.method public final o(F)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/k1;->g:Lkotlin/properties/ObservableProperty;

    .line 3
    sget-object v1, Landroidx/constraintlayout/compose/k1;->i:[Lkotlin/reflect/KProperty;

    .line 5
    const/4 v2, 0x3

    .line 6
    aget-object v1, v1, v2

    .line 8
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {v0, p0, v1, p1}, Lkotlin/properties/ObservableProperty;->b(Ljava/lang/Object;Lkotlin/reflect/KProperty;Ljava/lang/Object;)V

    .line 15
    return-void
.end method

.method public final p(F)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/k1;->f:Lkotlin/properties/ObservableProperty;

    .line 3
    sget-object v1, Landroidx/constraintlayout/compose/k1;->i:[Lkotlin/reflect/KProperty;

    .line 5
    const/4 v2, 0x2

    .line 6
    aget-object v1, v1, v2

    .line 8
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {v0, p0, v1, p1}, Lkotlin/properties/ObservableProperty;->b(Ljava/lang/Object;Lkotlin/reflect/KProperty;Ljava/lang/Object;)V

    .line 15
    return-void
.end method

.method public final q(F)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/k1;->d:Lkotlin/properties/ObservableProperty;

    .line 3
    sget-object v1, Landroidx/constraintlayout/compose/k1;->i:[Lkotlin/reflect/KProperty;

    .line 5
    const/4 v2, 0x0

    .line 6
    aget-object v1, v1, v2

    .line 8
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {v0, p0, v1, p1}, Lkotlin/properties/ObservableProperty;->b(Ljava/lang/Object;Lkotlin/reflect/KProperty;Ljava/lang/Object;)V

    .line 15
    return-void
.end method

.method public final r(F)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/k1;->e:Lkotlin/properties/ObservableProperty;

    .line 3
    sget-object v1, Landroidx/constraintlayout/compose/k1;->i:[Lkotlin/reflect/KProperty;

    .line 5
    const/4 v2, 0x1

    .line 6
    aget-object v1, v1, v2

    .line 8
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {v0, p0, v1, p1}, Lkotlin/properties/ObservableProperty;->b(Ljava/lang/Object;Lkotlin/reflect/KProperty;Ljava/lang/Object;)V

    .line 15
    return-void
.end method
